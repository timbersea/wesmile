package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopHomeShowcaseServiceTest extends TestBase {

    static WeChatShopHomeShowcaseService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopHomeShowcaseService.class);
    }

    @Test
    void submitbannerapply() {
        WeChatShopHomeShowcaseService.WeChatSubmitbannerapplyReq req =
                new WeChatShopHomeShowcaseService.WeChatSubmitbannerapplyReq();
        req.setBanner(new WeChatShopHomeShowcaseService.WeChatSubmitbannerapplyReqBanner());
        WeChatShopHomeShowcaseService.WeChatSubmitbannerapplyResp resp = service.submitbannerapply(req);
        assertNotNull(resp);
    }

    @Test
    void getbanner() {
        WeChatShopHomeShowcaseService.WeChatGetbannerResp resp = service.getbanner();
        assertNotNull(resp);
    }

    @Test
    void removebanner() {
        WeChatShopHomeShowcaseService.WeChatRemovebannerResp resp = service.removebanner();
        assertNotNull(resp);
    }

    @Test
    void cancelbannerapply() {
        WeChatShopHomeShowcaseService.WeChatCancelbannerapplyReq req =
                new WeChatShopHomeShowcaseService.WeChatCancelbannerapplyReq();
        req.setApplyId(123);
        WeChatShopHomeShowcaseService.WeChatCancelbannerapplyResp resp = service.cancelbannerapply(req);
        assertNotNull(resp);
    }
}
