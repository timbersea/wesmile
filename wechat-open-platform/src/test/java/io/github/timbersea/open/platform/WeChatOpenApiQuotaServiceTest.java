package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOpenApiQuotaServiceTest extends TestBase {

    static WeChatOpenApiQuotaService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOpenApiQuotaService.class);
    }

    @Test
    void clearQuota() {
        WeChatOpenApiQuotaService.WeChatClearQuotaReq req = new WeChatOpenApiQuotaService.WeChatClearQuotaReq();
        req.setAppid(appid);
        WeChatOpenApiQuotaService.WeChatClearQuotaResp resp = service.clearQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getApiQuota() {
        WeChatOpenApiQuotaService.WeChatGetApiQuotaReq req = new WeChatOpenApiQuotaService.WeChatGetApiQuotaReq();
        req.setCgiPath("test");
        WeChatOpenApiQuotaService.WeChatGetApiQuotaResp resp = service.getApiQuota(req);
        assertNotNull(resp);
    }

    @Test
    void getRidInfo() {
        WeChatOpenApiQuotaService.WeChatGetRidInfoReq req = new WeChatOpenApiQuotaService.WeChatGetRidInfoReq();
        req.setRid("test");
        WeChatOpenApiQuotaService.WeChatGetRidInfoResp resp = service.getRidInfo(req);
        assertNotNull(resp);
    }

    @Test
    void clearComponentQuotaByAppSecret() {
        WeChatOpenApiQuotaService.WeChatClearComponentQuotaByAppSecretReq req =
                new WeChatOpenApiQuotaService.WeChatClearComponentQuotaByAppSecretReq();
        req.setAppid(appid);
        req.setComponentAppid("test");
        req.setAppsecret("test");
        WeChatOpenApiQuotaService.WeChatClearComponentQuotaByAppSecretResp resp =
                service.clearComponentQuotaByAppSecret(req);
        assertNotNull(resp);
    }
}
