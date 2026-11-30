package com.qian.pay.core;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.util.Base64;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

/**
 * AI 支付（x402）客户端。
 * <p>
 * 与普通 APIv3 客户端的差异仅在域名与签名头：
 * <pre>
 * SKILLHUB-SHA256-RSA2048 developer_platform="SKILLHUB",developer_id="...",pub_key_id="...",
 *     nonce_str="...",timestamp="...",signature="..."
 * </pre>
 * 签名串沿用「方法\nURL\n时间戳\n随机串\n报文主体\n」。若平台后续调整字段，只需改本类的
 * {@link SkillHubAuthInterceptor}。
 */
public class WeChatPayX402Client {

    private final WeChatPayX402Config config;
    private final Retrofit retrofit;

    private WeChatPayX402Client(WeChatPayX402Config config, OkHttpClient okHttpClient) {
        config.validate();
        this.config = config;
        OkHttpClient client = okHttpClient.newBuilder()
                .addInterceptor(new SkillHubAuthInterceptor(config))
                .build();
        this.retrofit = new Retrofit.Builder()
                .baseUrl(config.getBaseUrl())
                .client(client)
                .addConverterFactory(WeChatPayConverterFactory.create())
                .addCallAdapterFactory(SyncCallAdapterFactory.create())
                .build();
    }

    public static WeChatPayX402Client create(WeChatPayX402Config config) {
        return create(config, new OkHttpClient());
    }

    public static WeChatPayX402Client create(WeChatPayX402Config config, OkHttpClient okHttpClient) {
        return new WeChatPayX402Client(config, okHttpClient);
    }

    public <T> T create(Class<T> api) {
        return retrofit.create(api);
    }

    public WeChatPayX402Config getConfig() {
        return config;
    }

    /**
     * SKILLHUB 体系签名拦截器
     */
    static class SkillHubAuthInterceptor implements Interceptor {

        private static final String SCHEMA = "SKILLHUB-SHA256-RSA2048";

        private final WeChatPayX402Config config;

        SkillHubAuthInterceptor(WeChatPayX402Config config) {
            this.config = config;
        }

        @Override
        public Response intercept(Chain chain) throws IOException {
            Request request = chain.request();
            String body = WeChatPayAuthInterceptor.readBody(request);
            long timestamp = System.currentTimeMillis() / 1000;
            String nonce = WeChatPaySigner.nonce();
            String url = WeChatPayAuthInterceptor.buildSignUrl(request);
            String message = WeChatPaySigner.buildMessage(request.method(), url, timestamp, nonce, body);

            Request signed = request.newBuilder()
                    .header("Authorization", SCHEMA
                            + " developer_platform=\"" + config.getDeveloperPlatform() + "\","
                            + "developer_id=\"" + config.getDeveloperId() + "\","
                            + "pub_key_id=\"" + config.getPubKeyId() + "\","
                            + "nonce_str=\"" + nonce + "\","
                            + "timestamp=\"" + timestamp + "\","
                            + "signature=\"" + sign(message) + "\"")
                    .header("Accept", "application/json")
                    .header("User-Agent", "wesmile-wechat-pay-x402/1.0")
                    .build();
            return chain.proceed(signed);
        }

        private String sign(String message) {
            try {
                Signature signer = Signature.getInstance("SHA256withRSA");
                signer.initSign(config.getPrivateKey());
                signer.update(message.getBytes(StandardCharsets.UTF_8));
                return Base64.getEncoder().encodeToString(signer.sign());
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException("x402 请求签名失败", e);
            }
        }
    }
}
