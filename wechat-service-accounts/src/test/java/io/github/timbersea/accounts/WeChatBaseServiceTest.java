package io.github.timbersea.accounts;

import io.github.timbersea.core.WechatApiException;
import io.github.timbersea.service.accounts.WeChatBaseService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

class WeChatBaseServiceTest extends TestBase {

    static WeChatBaseService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatBaseService.class);
    }

    @Test
    void getAccessToken() {
        WeChatBaseService.WeChatGetAccessTokenResp resp = service.getAccessToken(appid, appsecret, "client_credential");
        assertNotNull(resp);
    }

    @Test
    void getStableAccessToken() {
        WeChatBaseService.WeChatGetStableAccessTokenReq req = new WeChatBaseService.WeChatGetStableAccessTokenReq();
        req.setGrantType("client_credential");
        req.setAppid(appid);
        req.setSecret(appsecret);
        WeChatBaseService.WeChatGetStableAccessTokenResp resp = service.getStableAccessToken(req);
        assertNotNull(resp);
    }

    @Test
    void callbackCheck() {
        WeChatBaseService.WeChatCallbackCheckReq req = new WeChatBaseService.WeChatCallbackCheckReq();
        req.setAction("all");
        req.setCheckOperator("DEFAULT");
        //这里我回调没配置，必然是exception，可自行配置
        assertThrowsExactly(WechatApiException.class, () -> {
            service.callbackCheck(req);
        });
    }

    @Test
    void getApiDomainIp() {
        WeChatBaseService.WeChatGetApiDomainIpResp resp = service.getApiDomainIp();
        assertNotNull(resp);
    }

    @Test
    void getCallbackIp() {
        WeChatBaseService.WeChatGetCallbackIpResp resp = service.getCallbackIp();
        assertNotNull(resp);
    }
}
