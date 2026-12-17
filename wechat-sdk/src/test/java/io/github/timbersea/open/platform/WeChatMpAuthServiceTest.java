package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpAuthServiceTest extends TestBase {

    static WeChatMpAuthService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpAuthService.class);
    }

    @Test
    void secwxaapiWxaauth() {
        WeChatMpAuthService.WeChatSecwxaapiWxaauthReq req = new WeChatMpAuthService.WeChatSecwxaapiWxaauthReq();
        req.setAuthData(new WeChatMpAuthService.WeChatSecwxaapiWxaauthReqAuthData());
        WeChatMpAuthService.WeChatSecwxaapiWxaauthResp resp = service.secwxaapiWxaauth(req);
        assertNotNull(resp);
    }

    @Test
    void secwxaapiQueryauth() {
        WeChatMpAuthService.WeChatSecwxaapiQueryauthReq req = new WeChatMpAuthService.WeChatSecwxaapiQueryauthReq();
        req.setTaskid("test");
        WeChatMpAuthService.WeChatSecwxaapiQueryauthResp resp = service.secwxaapiQueryauth(req);
        assertNotNull(resp);
    }

    @Test
    void secwxaapiUploadauthmaterial() {
        WeChatMpAuthService.WeChatSecwxaapiUploadauthmaterialReq req =
                new WeChatMpAuthService.WeChatSecwxaapiUploadauthmaterialReq();
        req.setMedia("test");
        WeChatMpAuthService.WeChatSecwxaapiUploadauthmaterialResp resp = service.secwxaapiUploadauthmaterial(req);
        assertNotNull(resp);
    }

    @Test
    void secwxaapiReauth() {
        WeChatMpAuthService.WeChatSecwxaapiReauthReq req = new WeChatMpAuthService.WeChatSecwxaapiReauthReq();
        req.setAuthData(new WeChatMpAuthService.WeChatSecwxaapiReauthReqAuthData());
        WeChatMpAuthService.WeChatSecwxaapiReauthResp resp = service.secwxaapiReauth(req);
        assertNotNull(resp);
    }

    @Test
    void secwxaapiAuthidentitytree() {
        WeChatMpAuthService.WeChatSecwxaapiAuthidentitytreeResp resp = service.secwxaapiAuthidentitytree("test");
        assertNotNull(resp);
    }
}
