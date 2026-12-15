package io.github.timbersea.spring.wechat.pay;

import io.github.timbersea.pay.core.PemUtils;
import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.pay.core.WeChatPayConfig;
import okhttp3.OkHttpClient;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 把 {@link WeChatPayClient} 交给 Spring 容器管理，配置项与 {@link WeChatPayConfig} 一一对应。
 *
 * <p>私钥、平台证书既可以直接写 PEM 内容（{@code privateKeyPem}），也可以写文件路径
 * （{@code privateKeyLocation}），路径方式更常见于把证书放在资源目录或挂载卷的场景。
 *
 * @author qian
 */
public class WeChatPayClientFactoryBean implements FactoryBean<WeChatPayClient>, InitializingBean {

    private String mchId;

    private String serialNo;

    private String apiV3Key;

    private String privateKeyPem;

    private String privateKeyLocation;

    private String publicKeyId;

    private String publicKeyPem;

    private String publicKeyLocation;

    private List<String> platformCertificateLocations;

    private String baseUrl;

    private boolean verifySignature = true;

    private boolean strictVerify = true;

    private OkHttpClient okHttpClient;

    private WeChatPayClient client;

    @Override
    public void afterPropertiesSet() {
        Assert.hasText(mchId, "Property 'mchId' is required");
        Assert.hasText(serialNo, "Property 'serialNo' is required");
        Assert.hasText(apiV3Key, "Property 'apiV3Key' is required");

        WeChatPayConfig config = WeChatPayConfig.create()
                .mchId(mchId)
                .serialNo(serialNo)
                .apiV3Key(apiV3Key)
                .verifySignature(verifySignature)
                .strictVerify(strictVerify);

        if (StringUtils.hasText(privateKeyPem)) {
            config.privateKeyPem(privateKeyPem);
        } else if (StringUtils.hasText(privateKeyLocation)) {
            config.privateKeyPem(PemUtils.readFile(privateKeyLocation));
        }

        if (StringUtils.hasText(publicKeyId)) {
            config.publicKeyId(publicKeyId);
        }
        if (StringUtils.hasText(publicKeyPem)) {
            config.publicKeyPem(publicKeyPem);
        } else if (StringUtils.hasText(publicKeyLocation)) {
            config.publicKeyPem(PemUtils.readFile(publicKeyLocation));
        }

        if (platformCertificateLocations != null) {
            for (String location : platformCertificateLocations) {
                if (StringUtils.hasText(location)) {
                    config.addPlatformCertificatePem(PemUtils.readFile(location));
                }
            }
        }

        if (StringUtils.hasText(baseUrl)) {
            config.baseUrl(baseUrl);
        }

        this.client = okHttpClient == null
                ? WeChatPayClient.create(config)
                : WeChatPayClient.create(config, okHttpClient);
    }

    @Override
    public WeChatPayClient getObject() {
        return client;
    }

    @Override
    public Class<?> getObjectType() {
        return WeChatPayClient.class;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public void setApiV3Key(String apiV3Key) {
        this.apiV3Key = apiV3Key;
    }

    public void setPrivateKeyPem(String privateKeyPem) {
        this.privateKeyPem = privateKeyPem;
    }

    public void setPrivateKeyLocation(String privateKeyLocation) {
        this.privateKeyLocation = privateKeyLocation;
    }

    public void setPublicKeyId(String publicKeyId) {
        this.publicKeyId = publicKeyId;
    }

    public void setPublicKeyPem(String publicKeyPem) {
        this.publicKeyPem = publicKeyPem;
    }

    public void setPublicKeyLocation(String publicKeyLocation) {
        this.publicKeyLocation = publicKeyLocation;
    }

    public void setPlatformCertificateLocations(List<String> platformCertificateLocations) {
        this.platformCertificateLocations = platformCertificateLocations;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setVerifySignature(boolean verifySignature) {
        this.verifySignature = verifySignature;
    }

    public void setStrictVerify(boolean strictVerify) {
        this.strictVerify = strictVerify;
    }

    public void setOkHttpClient(OkHttpClient okHttpClient) {
        this.okHttpClient = okHttpClient;
    }
}
