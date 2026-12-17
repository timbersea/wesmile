package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonEnvServiceTest extends TestBase {

    static WeChatCloudCommonEnvService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonEnvService.class);
    }

    @Test
    void createEnv() {
        WeChatCloudCommonEnvService.WeChatCreateEnvReq req = new WeChatCloudCommonEnvService.WeChatCreateEnvReq();
        req.setType("image");
        req.setAlias("test");
        WeChatCloudCommonEnvService.WeChatCreateEnvResp resp = service.createEnv(req);
        assertNotNull(resp);
    }

    @Test
    void getEnvInfo() {
        WeChatCloudCommonEnvService.WeChatGetEnvInfoReq req = new WeChatCloudCommonEnvService.WeChatGetEnvInfoReq();
        WeChatCloudCommonEnvService.WeChatGetEnvInfoResp resp = service.getEnvInfo(req);
        assertNotNull(resp);
    }

    @Test
    void shareEnv() {
        WeChatCloudCommonEnvService.WeChatShareEnvReq req = new WeChatCloudCommonEnvService.WeChatShareEnvReq();
        req.setEnv("test");
        req.setAppid(appid);
        WeChatCloudCommonEnvService.WeChatShareEnvResp resp = service.shareEnv(req);
        assertNotNull(resp);
    }
}
