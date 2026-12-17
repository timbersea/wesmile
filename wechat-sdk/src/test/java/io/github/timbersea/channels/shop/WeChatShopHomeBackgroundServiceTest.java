package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopHomeBackgroundServiceTest extends TestBase {

    static WeChatShopHomeBackgroundService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopHomeBackgroundService.class);
    }

    @Test
    void submitbackgroundapply() {
        WeChatShopHomeBackgroundService.WeChatSubmitbackgroundapplyReq req =
                new WeChatShopHomeBackgroundService.WeChatSubmitbackgroundapplyReq();
        req.setImgUrl("https://example.com/test.png");
        WeChatShopHomeBackgroundService.WeChatSubmitbackgroundapplyResp resp = service.submitbackgroundapply(req);
        assertNotNull(resp);
    }

    @Test
    void getbackground() {
        WeChatShopHomeBackgroundService.WeChatGetbackgroundResp resp = service.getbackground();
        assertNotNull(resp);
    }

    @Test
    void removebackground() {
        WeChatShopHomeBackgroundService.WeChatRemovebackgroundResp resp = service.removebackground();
        assertNotNull(resp);
    }

    @Test
    void cancelbackgroundapply() {
        WeChatShopHomeBackgroundService.WeChatCancelbackgroundapplyReq req =
                new WeChatShopHomeBackgroundService.WeChatCancelbackgroundapplyReq();
        req.setApplyId(123);
        WeChatShopHomeBackgroundService.WeChatCancelbackgroundapplyResp resp = service.cancelbackgroundapply(req);
        assertNotNull(resp);
    }
}
