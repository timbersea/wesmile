package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopGiftPromotionServiceTest extends TestBase {

    static WeChatShopGiftPromotionService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopGiftPromotionService.class);
    }

    @Test
    void addgiftactivity() {
        WeChatShopGiftPromotionService.WeChatAddgiftactivityReq req =
                new WeChatShopGiftPromotionService.WeChatAddgiftactivityReq();
        req.setTitle("test");
        req.setStartTime(0);
        req.setEndTime(0);
        req.setDetail(new WeChatShopGiftPromotionService.WeChatAddgiftactivityReqDetail());
        WeChatShopGiftPromotionService.WeChatAddgiftactivityResp resp = service.addgiftactivity(req);
        assertNotNull(resp);
    }

    @Test
    void deleteGiftActivity() {
        WeChatShopGiftPromotionService.WeChatDeleteGiftActivityReq req =
                new WeChatShopGiftPromotionService.WeChatDeleteGiftActivityReq();
        req.setActivityId(324545);
        WeChatShopGiftPromotionService.WeChatDeleteGiftActivityResp resp = service.deleteGiftActivity(req);
        assertNotNull(resp);
    }

    @Test
    void stopgiftactivity() {
        WeChatShopGiftPromotionService.WeChatStopgiftactivityReq req =
                new WeChatShopGiftPromotionService.WeChatStopgiftactivityReq();
        req.setActivityId("324545");
        WeChatShopGiftPromotionService.WeChatStopgiftactivityResp resp = service.stopgiftactivity(req);
        assertNotNull(resp);
    }
}
