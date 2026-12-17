package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatWebAuthService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatWebAuthServiceTest extends TestBase {

    static WeChatWebAuthService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatWebAuthService.class);
    }

    @Test
    void snsAccessToken() {
        WeChatWebAuthService.WeChatSnsAccessTokenResp resp = service.snsAccessToken(appid, appsecret, "-",
                "client_credential");
        assertNotNull(resp);
    }

    @Test
    void snsAuth() {
        WeChatWebAuthService.WeChatSnsAuthResp resp = service.snsAuth("oTestOpenid");
        assertNotNull(resp);
    }

    @Test
    void snsUserInfo() {
        WeChatWebAuthService.WeChatSnsUserInfoResp resp = service.snsUserInfo("oTestOpenid", "zh_CN");
        assertNotNull(resp);
    }

    @Test
    void snsRefreshToken() {
        WeChatWebAuthService.WeChatSnsRefreshTokenResp resp = service.snsRefreshToken(appid, "client_credential", "-");
        assertNotNull(resp);
    }
}
