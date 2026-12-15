package io.github.timbersea.pay.core;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 微信支付 APIv3 客户端配置。
 * <p>
 * 必填项：商户号、商户 API 证书序列号、商户私钥、APIv3 密钥。
 * 验签材料二选一：平台证书（可多张，按序列号索引）或微信支付公钥（公钥 ID + 公钥）。
 */
public class WeChatPayConfig {

    /**
     * 微信支付 APIv3 默认域名
     */
    public static final String DEFAULT_BASE_URL = "https://api.mch.weixin.qq.com";
    /**
     * 平台证书：序列号 -> 证书，支持新旧证书并存（轮换期）
     */
    private final Map<String, X509Certificate> platformCertificates = new LinkedHashMap<String, X509Certificate>();
    private String mchId;
    private String serialNo;
    private PrivateKey privateKey;
    private String apiV3Key;
    /**
     * 微信支付公钥 ID，形如 PUB_KEY_ID_0000000000000000000000000000000000
     */
    private String publicKeyId;
    private PublicKey publicKey;

    private String baseUrl = DEFAULT_BASE_URL;

    /**
     * 是否校验应答与回调签名，默认开启；仅本地联调需要绕过时可关闭
     */
    private boolean verifySignature = true;

    /**
     * 是否把应答/回调的原文签名校验失败当作异常抛出，默认抛出
     */
    private boolean strictVerify = true;

    public static WeChatPayConfig create() {
        return new WeChatPayConfig();
    }

    private static void require(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " 不能为空");
        }
    }

    public WeChatPayConfig mchId(String mchId) {
        this.mchId = mchId;
        return this;
    }

    public WeChatPayConfig serialNo(String serialNo) {
        this.serialNo = serialNo;
        return this;
    }

    public WeChatPayConfig privateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    /**
     * 直接传入 PEM 文本（PKCS#8），内部解析为私钥
     */
    public WeChatPayConfig privateKeyPem(String privateKeyPem) {
        this.privateKey = PemUtils.loadPrivateKey(privateKeyPem);
        return this;
    }

    public WeChatPayConfig apiV3Key(String apiV3Key) {
        this.apiV3Key = apiV3Key;
        return this;
    }

    public WeChatPayConfig addPlatformCertificate(X509Certificate certificate) {
        if (certificate != null) {
            this.platformCertificates.put(certificate.getSerialNumber().toString(16).toUpperCase(), certificate);
        }
        return this;
    }

    public WeChatPayConfig addPlatformCertificatePem(String certificatePem) {
        return addPlatformCertificate(PemUtils.loadCertificate(certificatePem));
    }

    public WeChatPayConfig publicKeyId(String publicKeyId) {
        this.publicKeyId = publicKeyId;
        return this;
    }

    public WeChatPayConfig publicKey(PublicKey publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public WeChatPayConfig publicKeyPem(String publicKeyPem) {
        this.publicKey = PemUtils.loadPublicKey(publicKeyPem);
        return this;
    }

    public WeChatPayConfig baseUrl(String baseUrl) {
        if (baseUrl != null && !baseUrl.trim().isEmpty()) {
            this.baseUrl = baseUrl.trim();
        }
        return this;
    }

    public WeChatPayConfig verifySignature(boolean verifySignature) {
        this.verifySignature = verifySignature;
        return this;
    }

    public WeChatPayConfig strictVerify(boolean strictVerify) {
        this.strictVerify = strictVerify;
        return this;
    }

    /**
     * 校验必填项，构建客户端前调用
     */
    public void validate() {
        require(mchId, "mchId");
        require(serialNo, "serialNo");
        require(apiV3Key, "apiV3Key");
        if (privateKey == null) {
            throw new IllegalArgumentException("privateKey 不能为空");
        }
        if (apiV3Key.getBytes(java.nio.charset.StandardCharsets.UTF_8).length != 32) {
            throw new IllegalArgumentException("apiV3Key 必须是 32 字节");
        }
        if (verifySignature && platformCertificates.isEmpty() && publicKey == null) {
            throw new IllegalArgumentException("开启应答验签时必须配置平台证书或微信支付公钥");
        }
    }

    public String getMchId() {
        return mchId;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public String getApiV3Key() {
        return apiV3Key;
    }

    public Map<String, X509Certificate> getPlatformCertificates() {
        return platformCertificates;
    }

    public String getPublicKeyId() {
        return publicKeyId;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public boolean isVerifySignature() {
        return verifySignature;
    }

    public boolean isStrictVerify() {
        return strictVerify;
    }
}
