package com.qian.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopCommonServiceTest extends TestBase {

    static WeChatShopCommonService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopCommonService.class);
    }

    @Test
    void getAccessToken() {
        WeChatShopCommonService.WeChatGetAccessTokenResp resp = service.getAccessToken(appid, appsecret,
                "client_credential");
        assertNotNull(resp);
    }

    @Test
    void getStableAccessToken() {
        WeChatShopCommonService.WeChatGetStableAccessTokenReq req =
                new WeChatShopCommonService.WeChatGetStableAccessTokenReq();
        req.setGrantType("client_credential");
        req.setAppid(appid);
        req.setSecret(appsecret);
        WeChatShopCommonService.WeChatGetStableAccessTokenResp resp = service.getStableAccessToken(req);
        assertNotNull(resp);
    }

    @Test
    void getApiQuota() {
        WeChatShopCommonService.WeChatGetApiQuotaReq req = new WeChatShopCommonService.WeChatGetApiQuotaReq();
        req.setCgiPath("test");
        WeChatShopCommonService.WeChatGetApiQuotaResp resp = service.getApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getRidInfo() {
        WeChatShopCommonService.WeChatGetRidInfoReq req = new WeChatShopCommonService.WeChatGetRidInfoReq();
        req.setRid("test");
        WeChatShopCommonService.WeChatGetRidInfoResp resp = service.getRidInfo(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuota() {
        WeChatShopCommonService.WeChatClearQuotaReq req = new WeChatShopCommonService.WeChatClearQuotaReq();
        req.setAppid(appid);
        WeChatShopCommonService.WeChatClearQuotaResp resp = service.clearQuota(req);
        assertNotNull(resp);
    }

    @Test
    void clearApiQuota() {
        WeChatShopCommonService.WeChatClearApiQuotaReq req = new WeChatShopCommonService.WeChatClearApiQuotaReq();
        req.setCgiPath("/channels/ec/basics/info/get");
        WeChatShopCommonService.WeChatClearApiQuotaResp resp = service.clearApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuotaByAppSecret() {
        WeChatShopCommonService.WeChatClearQuotaByAppSecretReq req =
                new WeChatShopCommonService.WeChatClearQuotaByAppSecretReq();
        req.setAppid(appid);
        req.setAppsecret("test");
        WeChatShopCommonService.WeChatClearQuotaByAppSecretResp resp = service.clearQuotaByAppSecret(req);
        assertNotNull(resp);
    }

    @Test
    void callbackCheck() {
        WeChatShopCommonService.WeChatCallbackCheckReq req = new WeChatShopCommonService.WeChatCallbackCheckReq();
        req.setAction("all");
        req.setCheckOperator("DEFAULT");
        WeChatShopCommonService.WeChatCallbackCheckResp resp = service.callbackCheck(req);
        assertNotNull(resp);
    }

    @Test
    void getApiDomainIp() {
        WeChatShopCommonService.WeChatGetApiDomainIpResp resp = service.getApiDomainIp();
        assertNotNull(resp);
    }

    @Test
    void getCallbackIp() {
        WeChatShopCommonService.WeChatGetCallbackIpResp resp = service.getCallbackIp();
        assertNotNull(resp);
    }
}
