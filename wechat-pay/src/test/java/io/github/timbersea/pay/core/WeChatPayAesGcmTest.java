package io.github.timbersea.pay.core;

import org.junit.jupiter.api.Test;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WeChatPayAesGcmTest {

    private static final String API_V3_KEY = "01234567890123456789012345678901";

    private static String encrypt(String plain, String nonce, String aad) throws Exception {
        return encryptBytes(plain.getBytes(StandardCharsets.UTF_8), nonce, aad);
    }

    private static String encryptBytes(byte[] plain, String nonce, String aad) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        SecretKeySpec key = new SecretKeySpec(API_V3_KEY.getBytes(StandardCharsets.UTF_8), "AES");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, nonce.getBytes(StandardCharsets.UTF_8)));
        if (aad != null && !aad.isEmpty()) {
            cipher.updateAAD(aad.getBytes(StandardCharsets.UTF_8));
        }
        return Base64.getEncoder().encodeToString(cipher.doFinal(plain));
    }

    @Test
    void decryptCallbackResource() throws Exception {
        String plain = "{\"out_refund_no\":\"50000000382019052709732678859\"}";
        String nonce = "fdasflkja";
        String aad = "refund";
        String ciphertext = encrypt(plain, nonce, aad);

        assertEquals(plain, WeChatPayAesGcm.decryptToString(API_V3_KEY, aad, nonce, ciphertext));
    }

    @Test
    void decryptToBytes() throws Exception {
        byte[] plain = "中文与二进制\u0000内容".getBytes(StandardCharsets.UTF_8);
        String nonce = "123456789012";
        String aad = "certificate";
        String ciphertext = encryptBytes(plain, nonce, aad);

        assertArrayEquals(plain, WeChatPayAesGcm.decrypt(API_V3_KEY, aad, nonce, ciphertext));
    }

    @Test
    void decryptWithEmptyAssociatedData() throws Exception {
        String plain = "{}";
        String nonce = "abcdefghijkl";
        String ciphertext = encrypt(plain, nonce, null);

        assertEquals(plain, WeChatPayAesGcm.decryptToString(API_V3_KEY, null, nonce, ciphertext));
    }

    @Test
    void rejectsInvalidApiV3Key() {
        assertThrows(IllegalArgumentException.class,
                () -> WeChatPayAesGcm.decryptToString("too-short", "aad", "nonce", "cipher"));
    }

    @Test
    void rejectsTamperedCiphertext() throws Exception {
        String ciphertext = encrypt("{}", "abcdefghijkl", "aad");
        byte[] raw = Base64.getDecoder().decode(ciphertext);
        raw[0] ^= 0x01;
        String tampered = Base64.getEncoder().encodeToString(raw);
        assertThrows(IllegalStateException.class,
                () -> WeChatPayAesGcm.decryptToString(API_V3_KEY, "aad", "abcdefghijkl", tampered));
    }
}
