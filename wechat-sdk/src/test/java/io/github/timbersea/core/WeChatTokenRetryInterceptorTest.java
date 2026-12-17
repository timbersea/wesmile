package io.github.timbersea.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 校验拦截器对“无需 access_token 接口”的白名单判断。
 */
class WeChatTokenRetryInterceptorTest {

    @Test
    void noTokenPathsShouldBeMatched() {
        assertTrue(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/token"));
        assertTrue(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/stable_token"));
        assertTrue(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/clear_quota/v2"));
        assertTrue(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/component/clear_quota/v2"));
        assertTrue(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/component/api_component_token"));
    }

    @Test
    void normalApiPathsShouldNotBeMatched() {
        assertFalse(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/clear_quota"));
        assertFalse(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/openapi/quota/get"));
        assertFalse(WeChatTokenRetryInterceptor.isNoTokenPath("/cgi-bin/message/custom/send"));
        assertFalse(WeChatTokenRetryInterceptor.isNoTokenPath(""));
        assertFalse(WeChatTokenRetryInterceptor.isNoTokenPath(null));
    }
}
