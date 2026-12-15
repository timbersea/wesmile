package io.github.timbersea.pay.core;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.UUID;

/**
 * 微信支付 APIv3 请求签名器。
 * <p>
 * 签名串（每行以 \n 结尾）：
 * <pre>
 * HTTP请求方法\n
 * URL（path + query）\n
 * 时间戳\n
 * 随机串\n
 * 请求报文主体\n
 * </pre>
 * Authorization 头格式：
 * <pre>
 * WECHATPAY2-SHA256-RSA2048 mchid="...",nonce_str="...",signature="...",timestamp="...",serial_no="..."
 * </pre>
 */
public class WeChatPaySigner {

    public static final String SCHEMA = "WECHATPAY2-SHA256-RSA2048";

    private final WeChatPayConfig config;

    public WeChatPaySigner(WeChatPayConfig config) {
        this.config = config;
    }

    /**
     * 构造待签名串
     */
    public static String buildMessage(String method, String url, long timestamp, String nonce, String body) {
        String normalizedUrl = url == null ? "" : url;
        int idx = normalizedUrl.indexOf("://");
        if (idx > 0) {
            // 传入了完整地址时，只取 path + query
            int slash = normalizedUrl.indexOf('/', idx + 3);
            normalizedUrl = slash < 0 ? "/" : normalizedUrl.substring(slash);
        }
        if (normalizedUrl.isEmpty()) {
            normalizedUrl = "/";
        }
        return method.toUpperCase() + "\n"
                + normalizedUrl + "\n"
                + timestamp + "\n"
                + nonce + "\n"
                + (body == null ? "" : body) + "\n";
    }

    /**
     * 32 位随机串
     */
    public static String nonce() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成 Authorization 头
     *
     * @param method HTTP 方法，如 GET、POST
     * @param url    path + query，必须以 / 开头
     * @param body   请求体 JSON，GET 或空 body 传 ""
     */
    public String authorization(String method, String url, String body) {
        long timestamp = System.currentTimeMillis() / 1000;
        String nonce = nonce();
        String message = buildMessage(method, url, timestamp, nonce, body);
        String signature = sign(message);
        return SCHEMA + " "
                + "mchid=\"" + config.getMchId() + "\","
                + "nonce_str=\"" + nonce + "\","
                + "signature=\"" + signature + "\","
                + "timestamp=\"" + timestamp + "\","
                + "serial_no=\"" + config.getSerialNo() + "\"";
    }

    /**
     * RSA-SHA256 签名并 Base64 编码
     */
    public String sign(String message) {
        try {
            Signature signer = Signature.getInstance("SHA256withRSA");
            signer.initSign(config.getPrivateKey());
            signer.update(message.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(signer.sign());
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("微信支付请求签名失败", e);
        }
    }

    // region 验签

    /**
     * 校验应答/回调签名
     *
     * @param timestamp 头 Wechatpay-Timestamp
     * @param nonce     头 Wechatpay-Nonce
     * @param body      报文主体原文
     * @param signature 头 Wechatpay-Signature（Base64）
     * @param serial    头 Wechatpay-Serial，平台证书序列号或微信支付公钥 ID
     */
    public boolean verify(String timestamp, String nonce, String body, String signature, String serial) {
        PublicKey key = resolvePublicKey(serial);
        if (key == null) {
            throw new IllegalStateException("找不到验签材料，serial=" + serial);
        }
        String message = timestamp + "\n" + nonce + "\n" + (body == null ? "" : body) + "\n";
        try {
            Signature verifier = Signature.getInstance("SHA256withRSA");
            verifier.initVerify(key);
            verifier.update(message.getBytes(StandardCharsets.UTF_8));
            return verifier.verify(Base64.getDecoder().decode(signature));
        } catch (GeneralSecurityException e) {
            return false;
        }
    }

    private PublicKey resolvePublicKey(String serial) {
        if (serial == null) {
            return null;
        }
        String normalized = serial.trim().toUpperCase();
        X509Certificate cert = config.getPlatformCertificates().get(normalized);
        if (cert != null) {
            return cert.getPublicKey();
        }
        if (config.getPublicKey() != null && config.getPublicKeyId() != null
                && config.getPublicKeyId().equalsIgnoreCase(serial.trim())) {
            return config.getPublicKey();
        }
        return null;
    }
    // endregion
}
