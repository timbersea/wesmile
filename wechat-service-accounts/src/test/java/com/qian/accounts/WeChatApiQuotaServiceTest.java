package com.qian.accounts;

import com.qian.service.accounts.WeChatApiQuotaService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatApiQuotaServiceTest extends TestBase {

    static WeChatApiQuotaService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatApiQuotaService.class);
    }

    @Test
    void clearQuota() {
        WeChatApiQuotaService.WeChatClearQuotaReq req = new WeChatApiQuotaService.WeChatClearQuotaReq();
        req.setAppid(appid);
        WeChatApiQuotaService.WeChatClearQuotaResp resp = service.clearQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getApiQuota() {
        WeChatApiQuotaService.WeChatGetApiQuotaReq req = new WeChatApiQuotaService.WeChatGetApiQuotaReq();
        req.setCgiPath("test");
        WeChatApiQuotaService.WeChatGetApiQuotaResp resp = service.getApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getRidInfo() {
        WeChatApiQuotaService.WeChatGetRidInfoReq req = new WeChatApiQuotaService.WeChatGetRidInfoReq();
        req.setRid("test");
        WeChatApiQuotaService.WeChatGetRidInfoResp resp = service.getRidInfo(req);
        assertNotNull(resp);
    }

    @Test
    void clearQuotaByAppSecret() {
        WeChatApiQuotaService.WeChatClearQuotaByAppSecretReq req =
                new WeChatApiQuotaService.WeChatClearQuotaByAppSecretReq();
        req.setAppid(appid);
        req.setAppsecret("test");
        WeChatApiQuotaService.WeChatClearQuotaByAppSecretResp resp = service.clearQuotaByAppSecret(req);
        assertNotNull(resp);
    }

    @Test
    void clearApiQuota() {
        WeChatApiQuotaService.WeChatClearApiQuotaReq req = new WeChatApiQuotaService.WeChatClearApiQuotaReq();
        req.setCgiPath("/channels/ec/basics/info/get");
        WeChatApiQuotaService.WeChatClearApiQuotaResp resp = service.clearApiQuota(req);
        assertNotNull(resp);
    }
}
