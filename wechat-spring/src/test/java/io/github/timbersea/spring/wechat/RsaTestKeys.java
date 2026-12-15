package io.github.timbersea.spring.wechat;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * 测试用 RSA 密钥：支付客户端的签名器要求私钥可解析，这里现场生成，避免把私钥提交到仓库。
 *
 * @author qian
 */
public final class RsaTestKeys {

    private RsaTestKeys() {
    }

    public static KeyPair generate() {
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            return generator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("当前 JDK 不支持 RSA", e);
        }
    }

    public static String toPrivateKeyPem(KeyPair keyPair) {
        return toPem("PRIVATE KEY", keyPair.getPrivate().getEncoded());
    }

    public static String toPublicKeyPem(KeyPair keyPair) {
        return toPem("PUBLIC KEY", keyPair.getPublic().getEncoded());
    }

    private static String toPem(String type, byte[] der) {
        String base64 = Base64.getMimeEncoder(64, new byte[]{'\n'}).encodeToString(der);
        return "-----BEGIN " + type + "-----\n" + base64 + "\n-----END " + type + "-----\n";
    }
}
