package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpPrivacyInterfaceServiceTest extends TestBase {

    static WeChatMpPrivacyInterfaceService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpPrivacyInterfaceService.class);
    }

    @Test
    void applyPrivacyInterface() {
        WeChatMpPrivacyInterfaceService.WeChatApplyPrivacyInterfaceReq req =
                new WeChatMpPrivacyInterfaceService.WeChatApplyPrivacyInterfaceReq();
        req.setApiName("test");
        req.setContent("test");
        WeChatMpPrivacyInterfaceService.WeChatApplyPrivacyInterfaceResp resp = service.applyPrivacyInterface(req);
        assertNotNull(resp);
    }

    @Test
    void getPrivacyInterface() {
        WeChatMpPrivacyInterfaceService.WeChatGetPrivacyInterfaceResp resp = service.getPrivacyInterface();
        assertNotNull(resp);
    }
}
