package io.github.timbersea.spring.boot.autoconfigure;

/**
 * 各功能模块 starter 的公共配置项：appid、appSecret、接口域名、是否打印日志。
 *
 * <p>子类只需标注自己的 {@code @ConfigurationProperties} 前缀，例如
 * {@code @ConfigurationProperties(prefix = "wechat.official-account")}。
 *
 * @author qian
 */
public class WeChatProperties {

    /**
     * 默认接口域名，与 {@code WeChat} 的默认值一致。
     */
    public static final String DEFAULT_API_HOST = "https://api.weixin.qq.com";

    private String appId;

    private String appSecret;

    private String apiHost = DEFAULT_API_HOST;

    private boolean enableLog = true;

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppSecret() {
        return appSecret;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public String getApiHost() {
        return apiHost;
    }

    public void setApiHost(String apiHost) {
        this.apiHost = apiHost;
    }

    public boolean isEnableLog() {
        return enableLog;
    }

    public void setEnableLog(boolean enableLog) {
        this.enableLog = enableLog;
    }
}
