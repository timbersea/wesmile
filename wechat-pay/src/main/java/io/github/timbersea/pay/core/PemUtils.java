package io.github.timbersea.pay.core;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * PEM 文本/文件解析工具：商户私钥（PKCS#8）、平台证书、微信支付公钥。
 */
public final class PemUtils {

    private PemUtils() {
    }

    /**
     * 读取 PEM 文件内容
     */
    public static String readFile(String path) {
        Path p = Paths.get(path);
        try {
            return new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalArgumentException("读取 PEM 文件失败: " + path, e);
        }
    }

    /**
     * 解析 PKCS#8 私钥（-----BEGIN PRIVATE KEY-----）
     */
    public static PrivateKey loadPrivateKey(String pem) {
        try {
            byte[] der = base64Body(pem, "PRIVATE KEY");
            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(der);
            return KeyFactory.getInstance("RSA").generatePrivate(spec);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalArgumentException("解析商户私钥失败", e);
        }
    }

    /**
     * 解析 X.509 证书（-----BEGIN CERTIFICATE-----）
     */
    public static X509Certificate loadCertificate(String pem) {
        try {
            CertificateFactory factory = CertificateFactory.getInstance("X509");
            return (X509Certificate) factory.generateCertificate(
                    new java.io.ByteArrayInputStream(pem.getBytes(StandardCharsets.UTF_8)));
        } catch (CertificateException e) {
            throw new IllegalArgumentException("解析证书失败", e);
        }
    }

    /**
     * 解析微信支付公钥（-----BEGIN PUBLIC KEY-----）
     */
    public static PublicKey loadPublicKey(String pem) {
        try {
            byte[] der = base64Body(pem, "PUBLIC KEY");
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(der));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalArgumentException("解析微信支付公钥失败", e);
        }
    }

    private static byte[] base64Body(String pem, String type) {
        String normalized = pem
                .replace("-----BEGIN " + type + "-----", "")
                .replace("-----END " + type + "-----", "")
                .replaceAll("\\s", "");
        return Base64.getDecoder().decode(normalized);
    }
}
