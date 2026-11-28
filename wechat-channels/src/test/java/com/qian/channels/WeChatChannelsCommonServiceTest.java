package com.qian.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsCommonServiceTest extends TestBase {

    static WeChatChannelsCommonService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsCommonService.class);
    }

    @Test
    void getAccessToken() {
        WeChatChannelsCommonService.WeChatGetAccessTokenResp resp = service.getAccessToken(appid, appsecret,
                "client_credential");
        assertNotNull(resp);
    }

    @Test
    void getStableAccessToken() {
        WeChatChannelsCommonService.WeChatGetStableAccessTokenReq req =
                new WeChatChannelsCommonService.WeChatGetStableAccessTokenReq();
        req.setGrantType("client_credential");
        req.setAppid(appid);
        req.setSecret(appsecret);
        WeChatChannelsCommonService.WeChatGetStableAccessTokenResp resp = service.getStableAccessToken(req);
        assertNotNull(resp);
    }

    @Test
    void getApiQuota() {
        WeChatChannelsCommonService.WeChatGetApiQuotaReq req = new WeChatChannelsCommonService.WeChatGetApiQuotaReq();
        req.setCgiPath("test");
        WeChatChannelsCommonService.WeChatGetApiQuotaResp resp = service.getApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void clearApiQuota() {
        WeChatChannelsCommonService.WeChatClearApiQuotaReq req =
                new WeChatChannelsCommonService.WeChatClearApiQuotaReq();
        req.setCgiPath("/channels/ec/basics/info/get");
        WeChatChannelsCommonService.WeChatClearApiQuotaResp resp = service.clearApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuota() {
        WeChatChannelsCommonService.WeChatClearQuotaReq req = new WeChatChannelsCommonService.WeChatClearQuotaReq();
        req.setAppid(appid);
        WeChatChannelsCommonService.WeChatClearQuotaResp resp = service.clearQuota(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuotaByAppSecret() {
        WeChatChannelsCommonService.WeChatClearQuotaByAppSecretReq req =
                new WeChatChannelsCommonService.WeChatClearQuotaByAppSecretReq();
        req.setAppid(appid);
        req.setAppsecret("test");
        WeChatChannelsCommonService.WeChatClearQuotaByAppSecretResp resp = service.clearQuotaByAppSecret(req);
        assertNotNull(resp);
    }

    @Test
    void getRidInfo() {
        WeChatChannelsCommonService.WeChatGetRidInfoReq req = new WeChatChannelsCommonService.WeChatGetRidInfoReq();
        req.setRid("test");
        WeChatChannelsCommonService.WeChatGetRidInfoResp resp = service.getRidInfo(req);
        assertNotNull(resp);
    }

    @Test
    void callbackCheck() {
        WeChatChannelsCommonService.WeChatCallbackCheckReq req =
                new WeChatChannelsCommonService.WeChatCallbackCheckReq();
        req.setAction("all");
        req.setCheckOperator("DEFAULT");
        WeChatChannelsCommonService.WeChatCallbackCheckResp resp = service.callbackCheck(req);
        assertNotNull(resp);
    }

    @Test
    void getApiDomainIp() {
        WeChatChannelsCommonService.WeChatGetApiDomainIpResp resp = service.getApiDomainIp();
        assertNotNull(resp);
    }

    @Test
    void getCallbackIp() {
        WeChatChannelsCommonService.WeChatGetCallbackIpResp resp = service.getCallbackIp();
        assertNotNull(resp);
    }
}
