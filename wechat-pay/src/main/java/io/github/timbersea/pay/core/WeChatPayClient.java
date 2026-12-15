package io.github.timbersea.pay.core;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/**
 * 微信支付 APIv3 客户端。
 * <p>
 * 用法：
 * <pre>
 * WeChatPayConfig config = WeChatPayConfig.create()
 *         .mchId("1900000001")
 *         .serialNo("5157F09EFDC096DE15EBE81A47057A7232F1B8E1")
 *         .privateKeyPem(PemUtils.readFile("apiclient_key.pem"))
 *         .apiV3Key("...32位...")
 *         .publicKeyId("PUB_KEY_ID_...")
 *         .publicKeyPem(PemUtils.readFile("pub_key.pem"));
 *
 * WeChatPayClient client = WeChatPayClient.create(config);
 * WeChatPayJsapiService jsapi = client.create(WeChatPayJsapiService.class);
 * </pre>
 */
public class WeChatPayClient {

    private final WeChatPayConfig config;
    private final WeChatPaySigner signer;
    private final Retrofit retrofit;

    private WeChatPayClient(WeChatPayConfig config, OkHttpClient okHttpClient) {
        config.validate();
        this.config = config;
        this.signer = new WeChatPaySigner(config);

        OkHttpClient client = okHttpClient.newBuilder()
                .addInterceptor(new WeChatPayAuthInterceptor(signer))
                .addInterceptor(new WeChatPayResponseInterceptor(config, signer))
                .build();

        this.retrofit = new Retrofit.Builder()
                .baseUrl(config.getBaseUrl())
                .client(client)
                .addConverterFactory(WeChatPayConverterFactory.create())
                .addCallAdapterFactory(SyncCallAdapterFactory.create())
                .build();
    }

    /**
     * 使用默认 OkHttpClient 创建客户端
     */
    public static WeChatPayClient create(WeChatPayConfig config) {
        return create(config, new OkHttpClient());
    }

    /**
     * 复用自定义 OkHttpClient（代理、超时、连接池等）
     */
    public static WeChatPayClient create(WeChatPayConfig config, OkHttpClient okHttpClient) {
        return new WeChatPayClient(config, okHttpClient);
    }

    /**
     * 创建接口代理，例如 {@code client.create(WeChatPayJsapiService.class)}
     */
    public <T> T create(Class<T> api) {
        return retrofit.create(api);
    }

    public WeChatPayConfig getConfig() {
        return config;
    }

    public WeChatPaySigner getSigner() {
        return signer;
    }

    public Retrofit getRetrofit() {
        return retrofit;
    }
}
