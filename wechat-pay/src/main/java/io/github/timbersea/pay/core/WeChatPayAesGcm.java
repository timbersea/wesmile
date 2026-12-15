package io.github.timbersea.pay.core;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * 微信支付 APIv3 回调/证书下载的 AEAD_AES_256_GCM 解密。
 * <p>
 * 密钥为 APIv3 密钥（32 字节），nonce 与 associated_data 取自报文中的 resource/encrypt_certificate 节点，
 * ciphertext 为 Base64（末尾 16 字节为认证标签）。
 */
public final class WeChatPayAesGcm {

    private static final int TAG_LENGTH_BIT = 128;

    private WeChatPayAesGcm() {
    }

    /**
     * 解密为 UTF-8 字符串
     */
    public static String decryptToString(String apiV3Key, String associatedData, String nonce, String ciphertext) {
        return new String(decrypt(apiV3Key, associatedData, nonce, ciphertext), StandardCharsets.UTF_8);
    }

    /**
     * 解密为字节数组
     */
    public static byte[] decrypt(String apiV3Key, String associatedData, String nonce, String ciphertext) {
        if (apiV3Key == null || apiV3Key.getBytes(StandardCharsets.UTF_8).length != 32) {
            throw new IllegalArgumentException("apiV3Key 必须是 32 字节");
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec key = new SecretKeySpec(apiV3Key.getBytes(StandardCharsets.UTF_8), "AES");
            GCMParameterSpec spec = new GCMParameterSpec(TAG_LENGTH_BIT,
                    nonce.getBytes(StandardCharsets.UTF_8));
            cipher.init(Cipher.DECRYPT_MODE, key, spec);
            if (associatedData != null && !associatedData.isEmpty()) {
                cipher.updateAAD(associatedData.getBytes(StandardCharsets.UTF_8));
            }
            return cipher.doFinal(Base64.getDecoder().decode(ciphertext));
        } catch (Exception e) {
            throw new IllegalStateException("微信支付回调解密失败", e);
        }
    }

    /**
     * 便捷方法：使用客户端配置里的 APIv3 密钥解密
     */
    public static String decryptToString(WeChatPayConfig config, String associatedData, String nonce,
                                         String ciphertext) {
        return decryptToString(config.getApiV3Key(), associatedData, nonce, ciphertext);
    }
}
