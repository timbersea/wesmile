package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpPrivacyServiceTest extends TestBase {

    static WeChatMpPrivacyService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpPrivacyService.class);
    }

    @Test
    void setPrivacySetting() {
        WeChatMpPrivacyService.WeChatSetPrivacySettingReq req = new WeChatMpPrivacyService.WeChatSetPrivacySettingReq();
        req.setOwnerSetting(new WeChatMpPrivacyService.WeChatSetPrivacySettingReqOwnerSetting());
        WeChatMpPrivacyService.WeChatSetPrivacySettingResp resp = service.setPrivacySetting(req);
        assertNotNull(resp);
    }

    @Test
    void getPrivacySetting() {
        WeChatMpPrivacyService.WeChatGetPrivacySettingReq req = new WeChatMpPrivacyService.WeChatGetPrivacySettingReq();
        req.setPrivacyVer(0);
        WeChatMpPrivacyService.WeChatGetPrivacySettingResp resp = service.getPrivacySetting(req);
        assertNotNull(resp);
    }

    @Test
    void uploadPrivacySetting() {
        WeChatMpPrivacyService.WeChatUploadPrivacySettingReq req =
                new WeChatMpPrivacyService.WeChatUploadPrivacySettingReq();
        req.setFile("test");
        WeChatMpPrivacyService.WeChatUploadPrivacySettingResp resp = service.uploadPrivacySetting(req);
        assertNotNull(resp);
    }
}
