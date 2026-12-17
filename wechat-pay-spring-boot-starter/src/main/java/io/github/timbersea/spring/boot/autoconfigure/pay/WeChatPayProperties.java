package io.github.timbersea.spring.boot.autoconfigure.pay;

import io.github.timbersea.pay.core.PemUtils;
import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.pay.core.WeChatPayConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 微信支付 v3 的配置项，前缀 {@code wechat.pay}。
 *
 * <p>私钥/公钥/平台证书既可以写 PEM 内容，也可以写文件路径，路径方式更适合把证书放在挂载卷里。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.pay")
public class WeChatPayProperties {

    private String mchId;

    private String serialNo;

    private String apiV3Key;

    private String privateKey;

    private String privateKeyPath;

    private String publicKeyId;

    private String publicKey;

    private String publicKeyPath;

    private List<String> platformCertificates = new ArrayList<>();

    private String baseUrl;

    private boolean verifySignature = true;

    private boolean strictVerify = true;

    /**
     * 转成 SDK 的配置对象（不创建客户端）。
     *
     * @return 支付配置
     */
    public WeChatPayConfig toConfig() {
        WeChatPayConfig config = WeChatPayConfig.create()
                .mchId(mchId)
                .serialNo(serialNo)
                .apiV3Key(apiV3Key)
                .verifySignature(verifySignature)
                .strictVerify(strictVerify);

        if (StringUtils.hasText(privateKey)) {
            config.privateKeyPem(privateKey);
        } else if (StringUtils.hasText(privateKeyPath)) {
            config.privateKeyPem(PemUtils.readFile(privateKeyPath));
        }

        if (StringUtils.hasText(publicKeyId)) {
            config.publicKeyId(publicKeyId);
        }
        if (StringUtils.hasText(publicKey)) {
            config.publicKeyPem(publicKey);
        } else if (StringUtils.hasText(publicKeyPath)) {
            config.publicKeyPem(PemUtils.readFile(publicKeyPath));
        }

        if (platformCertificates != null) {
            for (String location : platformCertificates) {
                if (StringUtils.hasText(location)) {
                    config.addPlatformCertificatePem(PemUtils.readFile(location));
                }
            }
        }

        if (StringUtils.hasText(baseUrl)) {
            config.baseUrl(baseUrl);
        }
        return config;
    }

    /**
     * @return 已校验配置的支付客户端
     */
    public WeChatPayClient toClient() {
        return WeChatPayClient.create(toConfig());
    }

    public String getMchId() {
        return mchId;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getApiV3Key() {
        return apiV3Key;
    }

    public void setApiV3Key(String apiV3Key) {
        this.apiV3Key = apiV3Key;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }

    public String getPrivateKeyPath() {
        return privateKeyPath;
    }

    public void setPrivateKeyPath(String privateKeyPath) {
        this.privateKeyPath = privateKeyPath;
    }

    public String getPublicKeyId() {
        return publicKeyId;
    }

    public void setPublicKeyId(String publicKeyId) {
        this.publicKeyId = publicKeyId;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public String getPublicKeyPath() {
        return publicKeyPath;
    }

    public void setPublicKeyPath(String publicKeyPath) {
        this.publicKeyPath = publicKeyPath;
    }

    public List<String> getPlatformCertificates() {
        return platformCertificates;
    }

    public void setPlatformCertificates(List<String> platformCertificates) {
        this.platformCertificates = platformCertificates;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public boolean isVerifySignature() {
        return verifySignature;
    }

    public void setVerifySignature(boolean verifySignature) {
        this.verifySignature = verifySignature;
    }

    public boolean isStrictVerify() {
        return strictVerify;
    }

    public void setStrictVerify(boolean strictVerify) {
        this.strictVerify = strictVerify;
    }
}
