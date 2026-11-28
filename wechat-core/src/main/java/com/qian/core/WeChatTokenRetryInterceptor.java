package com.qian.core;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class WeChatTokenRetryInterceptor implements Interceptor {

    private static final int MAX_RETRY = 3;
    /**
     * 未显式指定 host 时的兜底域名
     */
    private static final String DEFAULT_API_HOST = "https://api.weixin.qq.com";
    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private final String appid;
    private final String secret;
    private final WeChatTokenStorage tokenStorage;
    /**
     * 换取 token 的基地址，来自 WeChat 初始化时传入的 apiHost
     */
    private final HttpUrl tokenBaseUrl;
    private final okhttp3.OkHttpClient tokenHttpClient;
    private final Lock refreshLock = new ReentrantLock();

    public WeChatTokenRetryInterceptor(String appid, String secret, WeChatTokenStorage tokenStorage) {
        this(appid, secret, tokenStorage, DEFAULT_API_HOST);
    }

    public WeChatTokenRetryInterceptor(String appid, String secret, WeChatTokenStorage tokenStorage,
                                       String apiHost) {
        this.appid = appid;
        this.secret = secret;
        this.tokenStorage = tokenStorage;
        String host = apiHost == null || apiHost.trim().isEmpty() ? DEFAULT_API_HOST : apiHost.trim();
        HttpUrl parsed = HttpUrl.parse(host);
        if (parsed == null) {
            throw new IllegalArgumentException("非法的 apiHost: " + apiHost);
        }
        this.tokenBaseUrl = parsed;
        this.tokenHttpClient = new okhttp3.OkHttpClient();
    }

    /**
     * 换发 access_token 的地址，由初始化时的 host + 固定子路径拼出。
     */
    HttpUrl buildTokenUrl() {
        return tokenBaseUrl.newBuilder()
                .addPathSegments("cgi-bin/token")
                .addQueryParameter("grant_type", "client_credential")
                .addQueryParameter("appid", appid)
                .addQueryParameter("secret", secret)
                .build();
    }

    @SuppressWarnings("unchecked")
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request originRequest = chain.request();
        String path = originRequest.url().encodedPath();
        if (path.contains("/cgi-bin/token")) {
            return chain.proceed(originRequest);
        }

        int retryCount = 0;
        Request currentRequest = buildRequestWithToken(originRequest, getValidToken());

        while (retryCount < MAX_RETRY) {
            Response response = chain.proceed(currentRequest);
            ResponseBody originBody = response.body();
            if (originBody == null) {
                return response;
            }

            BufferedSource source = originBody.source();
            source.request(Long.MAX_VALUE);
            Buffer buffer = source.getBuffer();
            String respBodyStr = buffer.clone().readUtf8();
            Map<String, Object> respMap;
            try {
                respMap = mapper.readValue(respBodyStr, Map.class);
            } catch (Exception e) {
                return rebuildResponse(response, respBodyStr);
            }

            Object errcodeObj = respMap.get("errcode");
            if (errcodeObj == null) {
                return rebuildResponse(response, respBodyStr);
            }

            int errcode = ((Number) errcodeObj).intValue();
            if (errcode == 40001) {
                retryCount++;
                tokenStorage.clearToken();
                String newToken = getValidToken();
                currentRequest = buildRequestWithToken(originRequest, newToken);
                response.close();
                continue;
            }

            if (errcode != 0) {
                String errmsg = respMap.getOrDefault("errmsg", "").toString();
                throw new WechatApiException(errcode, errmsg,
                        currentRequest.url().toString(),
                        readRequestBody(currentRequest),
                        respBodyStr);
            }

            return rebuildResponse(response, respBodyStr);
        }

        Response finalResp = chain.proceed(currentRequest);
        ResponseBody finalBody = finalResp.body();
        if (finalBody == null) {
            return finalResp;
        }
        BufferedSource source = finalBody.source();
        source.request(Long.MAX_VALUE);
        Buffer buffer = source.getBuffer();
        String respBodyStr = buffer.clone().readUtf8();
        return rebuildResponse(finalResp, respBodyStr);
    }

    private String getValidToken() throws IOException {
        String cached = tokenStorage.getToken();
        if (cached != null) {
            return cached;
        }

        refreshLock.lock();
        try {
            String checkAgain = tokenStorage.getToken();
            if (checkAgain != null) {
                return checkAgain;
            }
            HttpUrl tokenUrl = buildTokenUrl();
            Request tokenReq = new Request.Builder()
                    .url(tokenUrl)
                    .get()
                    .build();
            try (Response resp = tokenHttpClient.newCall(tokenReq).execute()) {
                if (!resp.isSuccessful() || resp.body() == null) {
                    return null;
                }
                String bodyStr = resp.body().string();
                WeChatTokenResp tokenResp = mapper.readValue(bodyStr, WeChatTokenResp.class);
                String newToken = tokenResp.getAccess_token();
                if (newToken == null || newToken.trim().isEmpty()) {
                    // 换 token 失败（appid/secret 不对、IP 白名单等），直接抛出可读异常，不要拿 null 继续跑
                    throw new WechatApiException(tokenResp.getErrcode(),
                            "获取 access_token 失败: " + tokenResp.getErrmsg(),
                            tokenUrl.toString(), null, bodyStr);
                }
                Integer expiresIn = tokenResp.getExpires_in();
                tokenStorage.saveToken(newToken, expiresIn == null ? 7200 : expiresIn);
                return newToken;
            }
        } finally {
            refreshLock.unlock();
        }
    }

    private Request buildRequestWithToken(Request originRequest, String token) {
        if (token == null || token.trim().isEmpty()) {
            return originRequest;
        }
        HttpUrl newUrl = originRequest.url()
                .newBuilder()
                .setQueryParameter("access_token", token)
                .build();
        return originRequest.newBuilder()
                .url(newUrl)
                .build();
    }

    @SuppressWarnings("unchecked")
    private Response rebuildResponse(Response rawResp, String bodyStr) {
        okhttp3.MediaType mediaType = rawResp.body() != null ? rawResp.body().contentType() : null;
        ByteString byteString = ByteString.encodeUtf8(bodyStr);
        ResponseBody newBody = ResponseBody.create(byteString, mediaType);
        return rawResp.newBuilder()
                .body(newBody)
                .build();
    }


    private String readRequestBody(Request request) {
        if (request.body() == null) {
            return null;
        }
        try {
            okio.Buffer buffer = new okio.Buffer();
            request.newBuilder().build().body().writeTo(buffer);
            return buffer.readUtf8();
        } catch (IOException e) {
            return "[read req body error]";
        }
    }
}
