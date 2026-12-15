package io.github.timbersea.pay.core;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * 为每个请求追加 APIv3 签名头 Authorization。
 * <p>
 * 签名串使用 path + query（不含域名），请求体按原文参与签名，GET 请求按空串处理。
 */
public class WeChatPayAuthInterceptor implements Interceptor {

    private final WeChatPaySigner signer;
    private final String userAgent;

    public WeChatPayAuthInterceptor(WeChatPaySigner signer) {
        this(signer, "wesmile-wechat-pay/1.0");
    }

    public WeChatPayAuthInterceptor(WeChatPaySigner signer, String userAgent) {
        this.signer = signer;
        this.userAgent = userAgent;
    }

    /**
     * 参与签名的 URL：path + query
     */
    static String buildSignUrl(Request request) {
        String path = request.url().encodedPath();
        String query = request.url().encodedQuery();
        return query == null || query.isEmpty() ? path : path + "?" + query;
    }

    /**
     * 请求体原文，空 body 返回空串
     */
    static String readBody(Request request) throws IOException {
        if (request.body() == null) {
            return "";
        }
        Buffer buffer = new Buffer();
        request.body().writeTo(buffer);
        return buffer.readString(StandardCharsets.UTF_8);
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        String body = readBody(request);
        String url = buildSignUrl(request);
        String authorization = signer.authorization(request.method(), url, body);

        Request signed = request.newBuilder()
                .header("Authorization", authorization)
                .header("Accept", "application/json")
                .header("User-Agent", userAgent)
                .build();
        return chain.proceed(signed);
    }
}
