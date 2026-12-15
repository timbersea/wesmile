package io.github.timbersea.pay.core;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WeChatPaySignerTest {

    private static KeyPair keyPair;
    private static WeChatPayConfig config;
    private static WeChatPaySigner signer;

    @BeforeAll
    static void setUp() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        keyPair = generator.generateKeyPair();

        config = WeChatPayConfig.create()
                .mchId("1900000001")
                .serialNo("TEST_SERIAL")
                .privateKey(keyPair.getPrivate())
                .apiV3Key("01234567890123456789012345678901")
                .publicKeyId("TEST_SERIAL")
                .publicKey(keyPair.getPublic());
        signer = new WeChatPaySigner(config);
    }

    @Test
    void buildMessageMatchesWechatSpec() {
        String message = WeChatPaySigner.buildMessage("POST", "/v3/pay/transactions/jsapi",
                1700000000L, "abc123", "{\"appid\":\"wx\"}");
        assertEquals("POST\n/v3/pay/transactions/jsapi\n1700000000\nabc123\n{\"appid\":\"wx\"}\n", message);
    }

    @Test
    void buildMessageStripsHost() {
        String message = WeChatPaySigner.buildMessage("GET",
                "https://api.mch.weixin.qq.com/v3/certificates?foo=bar", 1L, "n", "");
        assertEquals("GET\n/v3/certificates?foo=bar\n1\nn\n\n", message);
    }

    @Test
    void authorizationContainsRequiredFields() {
        String authorization = signer.authorization("POST", "/v3/pay/transactions/jsapi", "{}");
        assertTrue(authorization.startsWith(WeChatPaySigner.SCHEMA + " "), authorization);
        assertTrue(authorization.contains("mchid=\"1900000001\""), authorization);
        assertTrue(authorization.contains("serial_no=\"TEST_SERIAL\""), authorization);
        assertTrue(authorization.contains("nonce_str=\""), authorization);
        assertTrue(authorization.contains("timestamp=\""), authorization);
        assertTrue(authorization.contains("signature=\""), authorization);
    }

    @Test
    void signAndVerifyRoundTrip() {
        String body = "{\"mchid\":\"1900000001\"}";
        String signature = signer.sign("1700000000\nnonce\n" + body + "\n");
        assertNotNull(signature);
        assertTrue(signer.verify("1700000000", "nonce", body, signature, "TEST_SERIAL"));
    }

    @Test
    void verifyRejectsTamperedBody() {
        String body = "{\"amount\":100}";
        String signature = signer.sign("1700000000\nnonce\n" + body + "\n");
        assertFalse(signer.verify("1700000000", "nonce", "{\"amount\":999}", signature, "TEST_SERIAL"));
    }

    @Test
    void verifyWithUnknownSerialThrows() {
        String body = "{}";
        String signature = Base64.getEncoder().encodeToString(new byte[]{1, 2, 3});
        assertThrows(IllegalStateException.class,
                () -> signer.verify("1", "n", body, signature, "UNKNOWN_SERIAL"));
    }

    @Test
    void configValidationRejectsMissingApiV3Key() {
        WeChatPayConfig invalid = WeChatPayConfig.create()
                .mchId("1900000001")
                .serialNo("S")
                .privateKey(keyPair.getPrivate())
                .publicKeyId("S")
                .publicKey(keyPair.getPublic());
        assertThrows(IllegalArgumentException.class, invalid::validate);
    }

    @Test
    void configValidationRejectsBadApiV3KeyLength() {
        WeChatPayConfig invalid = WeChatPayConfig.create()
                .mchId("1900000001")
                .serialNo("S")
                .privateKey(keyPair.getPrivate())
                .apiV3Key("short")
                .publicKeyId("S")
                .publicKey(keyPair.getPublic());
        assertThrows(IllegalArgumentException.class, invalid::validate);
    }
}
