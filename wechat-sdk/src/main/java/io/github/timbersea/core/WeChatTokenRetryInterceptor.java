package io.github.timbersea.core;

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
    /**
     * 不需要 access_token 的接口路径后缀。
     * 这类接口用 appid/appsecret 或第三方平台凭证自行鉴权，拦截器不再注入 access_token，
     * 也避免为它们多做一次换 token 的请求。
     */
    private static final String[] NO_TOKEN_PATH_SUFFIXES = {
            "/cgi-bin/token",
            "/cgi-bin/stable_token",
            "/cgi-bin/clear_quota/v2",
            "/cgi-bin/component/clear_quota/v2",
            "/cgi-bin/component/api_component_token",
    };
    /**
     * 当前线程最后一次真正发出的请求。
     * 解析响应体失败时（此时异常里没有 URL），调用适配器可据此拿到带 access_token 的真实 URL。
     */
    private static final ThreadLocal<Request> LAST_SENT_REQUEST = new ThreadLocal<>();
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
     * 取当前线程最后一次真正发出的请求（已含拦截器追加的 access_token）。
     * 仅用于日志与异常描述，调用结束后由调用适配器清理。
     */
    static Request lastSentRequest() {
        return LAST_SENT_REQUEST.get();
    }

    /**
     * 清理线程上的请求引用，避免线程复用时的内存泄漏与误用。
     */
    static void clearLastSentRequest() {
        LAST_SENT_REQUEST.remove();
    }

    /**
     * 判断该路径是否属于“自身不需要 access_token”的接口。
     *
     * @param path 请求路径，如 /cgi-bin/clear_quota/v2
     * @return true 表示拦截器不注入 access_token
     */
    static boolean isNoTokenPath(String path) {
        if (path == null || path.isEmpty()) {
            return false;
        }
        for (String suffix : NO_TOKEN_PATH_SUFFIXES) {
            if (path.endsWith(suffix)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 统一出口：记录真正发出的请求后再交给后续责任链。
     */
    private Response proceed(Chain chain, Request request) throws IOException {
        LAST_SENT_REQUEST.set(request);
        return chain.proceed(request);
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
        if (isNoTokenPath(path)) {
            return proceed(chain, originRequest);
        }

        int retryCount = 0;
        Request currentRequest = buildRequestWithToken(originRequest, getValidToken());

        while (retryCount < MAX_RETRY) {
            Response response = proceed(chain, currentRequest);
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
                // 业务错误通常也是 HTTP 200，这里把真实状态码一并带出，日志才不会打成“无”
                throw new WechatApiException(response.code(), errcode, errmsg,
                        currentRequest.url().toString(),
                        readRequestBody(currentRequest),
                        respBodyStr);
            }

            return rebuildResponse(response, respBodyStr);
        }

        Response finalResp = proceed(chain, currentRequest);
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
                    throw new WechatApiException(resp.code(), tokenResp.getErrcode(),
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
