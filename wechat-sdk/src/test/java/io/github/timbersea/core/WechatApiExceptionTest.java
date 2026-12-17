package io.github.timbersea.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 校验异常本身带可读 message，堆栈里不再出现 {@code WechatApiException: null}。
 */
class WechatApiExceptionTest {

    @Test
    void messageShouldContainErrcodeAndErrmsg() {
        WechatApiException e = new WechatApiException(40201, "invalid check url",
                "https://api.weixin.qq.com/cgi-bin/callback/check", "{\"action\":\"all\"}",
                "{\"errcode\":40201,\"errmsg\":\"invalid check url\"}");

        assertNotNull(e.getMessage());
        assertTrue(e.getMessage().contains("errcode=40201"), e.getMessage());
        assertTrue(e.getMessage().contains("invalid check url"), e.getMessage());
        assertTrue(e.getMessage().contains("callback/check"), e.getMessage());
    }

    @Test
    void messageShouldStillBeReadableWhenFieldsMissing() {
        WechatApiException e = new WechatApiException(null, null, null, null, null);

        assertNotNull(e.getMessage());
        assertTrue(e.getMessage().contains("微信接口返回错误"), e.getMessage());
    }

    @Test
    void httpCodeShouldBeCarriedForBusinessErrors() {
        WechatApiException e = new WechatApiException(200, 40201, "invalid check url",
                "https://api.weixin.qq.com/cgi-bin/callback/check?access_token=x", null,
                "{\"errcode\":40201}");

        assertEquals(Integer.valueOf(200), e.getHttpCode());
        assertTrue(e.getMessage().contains("httpCode=200"), e.getMessage());
        assertTrue(e.getMessage().contains("errcode=40201"), e.getMessage());
    }
}
