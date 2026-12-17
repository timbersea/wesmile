package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMiniProgramGiftServiceTest extends TestBase {

    static WeChatShopMiniProgramGiftService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMiniProgramGiftService.class);
    }

    @Test
    void listPresentActivity() {
        WeChatShopMiniProgramGiftService.WeChatListPresentActivityReq req =
                new WeChatShopMiniProgramGiftService.WeChatListPresentActivityReq();
        req.setOffset(0);
        req.setLimit(0);
        WeChatShopMiniProgramGiftService.WeChatListPresentActivityResp resp = service.listPresentActivity(req);
        assertNotNull(resp);
    }

    @Test
    void getActivity() {
        WeChatShopMiniProgramGiftService.WeChatGetActivityReq req =
                new WeChatShopMiniProgramGiftService.WeChatGetActivityReq();
        req.setShopAppid("test");
        req.setActivityId(0);
        WeChatShopMiniProgramGiftService.WeChatGetActivityResp resp = service.getActivity(req);
        assertNotNull(resp);
    }

    @Test
    void setPresentReceiver() {
        WeChatShopMiniProgramGiftService.WeChatSetPresentReceiverReq req =
                new WeChatShopMiniProgramGiftService.WeChatSetPresentReceiverReq();
        req.setPresentOrderId("test");
        req.setSubOrderList(new java.util.ArrayList<>());
        WeChatShopMiniProgramGiftService.WeChatSetPresentReceiverResp resp = service.setPresentReceiver(req);
        assertNotNull(resp);
    }

    @Test
    void createPresentOrder() {
        WeChatShopMiniProgramGiftService.WeChatCreatePresentOrderReq req =
                new WeChatShopMiniProgramGiftService.WeChatCreatePresentOrderReq();
        req.setActivityId(0);
        req.setOpenid("oTestOpenid");
        req.setShopAppid("test");
        req.setWishmessage("test");
        req.setProductId(0);
        req.setSkuId(0);
        WeChatShopMiniProgramGiftService.WeChatCreatePresentOrderResp resp = service.createPresentOrder(req);
        assertNotNull(resp);
    }

    @Test
    void getPresentList() {
        WeChatShopMiniProgramGiftService.WeChatGetPresentListReq req =
                new WeChatShopMiniProgramGiftService.WeChatGetPresentListReq();
        req.setShopAppid("test");
        req.setPageSize(0);
        WeChatShopMiniProgramGiftService.WeChatGetPresentListResp resp = service.getPresentList(req);
        assertNotNull(resp);
    }

    @Test
    void getReceiverOrderList() {
        WeChatShopMiniProgramGiftService.WeChatGetReceiverOrderListReq req =
                new WeChatShopMiniProgramGiftService.WeChatGetReceiverOrderListReq();
        req.setShopAppid("test");
        req.setOpenid("oTestOpenid");
        req.setPageSize(0);
        WeChatShopMiniProgramGiftService.WeChatGetReceiverOrderListResp resp = service.getReceiverOrderList(req);
        assertNotNull(resp);
    }

    @Test
    void getPresent() {
        WeChatShopMiniProgramGiftService.WeChatGetPresentReq req =
                new WeChatShopMiniProgramGiftService.WeChatGetPresentReq();
        req.setPresentOrderId("4226341196275651234");
        WeChatShopMiniProgramGiftService.WeChatGetPresentResp resp = service.getPresent(req);
        assertNotNull(resp);
    }

    @Test
    void setPresentWishmessage() {
        WeChatShopMiniProgramGiftService.WeChatSetPresentWishmessageReq req =
                new WeChatShopMiniProgramGiftService.WeChatSetPresentWishmessageReq();
        req.setPresentOrderId("test");
        req.setWishMessage("test");
        WeChatShopMiniProgramGiftService.WeChatSetPresentWishmessageResp resp = service.setPresentWishmessage(req);
        assertNotNull(resp);
    }
}
