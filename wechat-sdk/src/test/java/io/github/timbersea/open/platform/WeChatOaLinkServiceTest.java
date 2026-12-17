package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOaLinkServiceTest extends TestBase {

    static WeChatOaLinkService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOaLinkService.class);
    }

    @Test
    void getLinkMiniprogram() {
        WeChatOaLinkService.WeChatGetLinkMiniprogramResp resp = service.getLinkMiniprogram();
        assertNotNull(resp);
    }

    @Test
    void linkMiniprogram() {
        WeChatOaLinkService.WeChatLinkMiniprogramReq req = new WeChatOaLinkService.WeChatLinkMiniprogramReq();
        req.setAppid(appid);
        req.setNotifyUsers(0);
        req.setShowProfile(0);
        WeChatOaLinkService.WeChatLinkMiniprogramResp resp = service.linkMiniprogram(req);
        assertNotNull(resp);
    }

    @Test
    void unlinkMiniprogram() {
        WeChatOaLinkService.WeChatUnlinkMiniprogramReq req = new WeChatOaLinkService.WeChatUnlinkMiniprogramReq();
        req.setAppid(appid);
        WeChatOaLinkService.WeChatUnlinkMiniprogramResp resp = service.unlinkMiniprogram(req);
        assertNotNull(resp);
    }
}
