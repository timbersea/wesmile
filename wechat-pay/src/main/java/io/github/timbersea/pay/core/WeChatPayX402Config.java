package io.github.timbersea.pay.core;

import java.security.PrivateKey;

/**
 * AI 支付（x402）客户端配置。
 * <p>
 * 该产品不在 api.mch.weixin.qq.com 下，使用独立域名与 SKILLHUB 体系签名，
 * 认证材料为开发者平台分配的 developer_id、公钥 ID 与开发者私钥。
 */
public class WeChatPayX402Config {

    public static final String DEFAULT_BASE_URL = "https://aipay.wxpapp.weixin.qq.com";

    /**
     * 开发者平台标识，默认 SKILLHUB
     */
    private String developerPlatform = "SKILLHUB";
    private String developerId;
    private String pubKeyId;
    private PrivateKey privateKey;
    private String baseUrl = DEFAULT_BASE_URL;

    public static WeChatPayX402Config create() {
        return new WeChatPayX402Config();
    }

    public WeChatPayX402Config developerPlatform(String developerPlatform) {
        if (developerPlatform != null && !developerPlatform.trim().isEmpty()) {
            this.developerPlatform = developerPlatform.trim();
        }
        return this;
    }

    public WeChatPayX402Config developerId(String developerId) {
        this.developerId = developerId;
        return this;
    }

    public WeChatPayX402Config pubKeyId(String pubKeyId) {
        this.pubKeyId = pubKeyId;
        return this;
    }

    public WeChatPayX402Config privateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public WeChatPayX402Config privateKeyPem(String privateKeyPem) {
        this.privateKey = PemUtils.loadPrivateKey(privateKeyPem);
        return this;
    }

    public WeChatPayX402Config baseUrl(String baseUrl) {
        if (baseUrl != null && !baseUrl.trim().isEmpty()) {
            this.baseUrl = baseUrl.trim();
        }
        return this;
    }

    public void validate() {
        if (developerId == null || developerId.trim().isEmpty()) {
            throw new IllegalArgumentException("developerId 不能为空");
        }
        if (pubKeyId == null || pubKeyId.trim().isEmpty()) {
            throw new IllegalArgumentException("pubKeyId 不能为空");
        }
        if (privateKey == null) {
            throw new IllegalArgumentException("privateKey 不能为空");
        }
    }

    public String getDeveloperPlatform() {
        return developerPlatform;
    }

    public String getDeveloperId() {
        return developerId;
    }

    public String getPubKeyId() {
        return pubKeyId;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }
}
