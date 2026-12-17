package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudRunEnvServiceTest extends TestBase {

    static WeChatCloudRunEnvService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudRunEnvService.class);
    }

    @Test
    void getWxCloudBaseRunEnvs() {
        WeChatCloudRunEnvService.WeChatGetWxCloudBaseRunEnvsResp resp = service.getWxCloudBaseRunEnvs();
        assertNotNull(resp);
    }

    @Test
    void createCloudbaseEnv() {
        WeChatCloudRunEnvService.WeChatCreateCloudbaseEnvReq req =
                new WeChatCloudRunEnvService.WeChatCreateCloudbaseEnvReq();
        WeChatCloudRunEnvService.WeChatCreateCloudbaseEnvResp resp = service.createCloudbaseEnv(req);
        assertNotNull(resp);
    }
}
