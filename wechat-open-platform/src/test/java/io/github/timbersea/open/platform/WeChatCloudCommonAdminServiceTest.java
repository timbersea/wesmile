package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonAdminServiceTest extends TestBase {

    static WeChatCloudCommonAdminService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonAdminService.class);
    }

    @Test
    void createCloudUser() {
        WeChatCloudCommonAdminService.WeChatCreateCloudUserResp resp = service.createCloudUser();
        assertNotNull(resp);
    }

    @Test
    void getCloudToken() {
        WeChatCloudCommonAdminService.WeChatGetCloudTokenReq req =
                new WeChatCloudCommonAdminService.WeChatGetCloudTokenReq();
        req.setLifespan(0);
        WeChatCloudCommonAdminService.WeChatGetCloudTokenResp resp = service.getCloudToken(req);
        assertNotNull(resp);
    }

    @Test
    void checkMobileConfig() {
        WeChatCloudCommonAdminService.WeChatCheckMobileConfigReq req =
                new WeChatCloudCommonAdminService.WeChatCheckMobileConfigReq();
        WeChatCloudCommonAdminService.WeChatCheckMobileConfigResp resp = service.checkMobileConfig(req);
        assertNotNull(resp);
    }
}
