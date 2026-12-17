package io.github.timbersea;

import io.github.timbersea.official.account.WeChatBaseService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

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
        WeChatBaseService.WeChatCallbackCheckResp resp = service.callbackCheck(req);
        assertNotNull(resp);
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
