package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopHomeGoodsSortServiceTest extends TestBase {

    static WeChatShopHomeGoodsSortService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopHomeGoodsSortService.class);
    }

    @Test
    void getstorewindowproductlist() {
        WeChatShopHomeGoodsSortService.WeChatGetstorewindowproductlistReq req =
                new WeChatShopHomeGoodsSortService.WeChatGetstorewindowproductlistReq();
        req.setPageSize(10);
        WeChatShopHomeGoodsSortService.WeChatGetstorewindowproductlistResp resp =
                service.getstorewindowproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void reorderstorewindowproduct() {
        WeChatShopHomeGoodsSortService.WeChatReorderstorewindowproductReq req =
                new WeChatShopHomeGoodsSortService.WeChatReorderstorewindowproductReq();
        req.setProductId("10000000000001");
        req.setIndexNum(1);
        WeChatShopHomeGoodsSortService.WeChatReorderstorewindowproductResp resp =
                service.reorderstorewindowproduct(req);
        assertNotNull(resp);
    }

    @Test
    void hidestorewindowproduct() {
        WeChatShopHomeGoodsSortService.WeChatHidestorewindowproductReq req =
                new WeChatShopHomeGoodsSortService.WeChatHidestorewindowproductReq();
        req.setProductId("10000000000001");
        req.setIsSetHide(1);
        WeChatShopHomeGoodsSortService.WeChatHidestorewindowproductResp resp = service.hidestorewindowproduct(req);
        assertNotNull(resp);
    }

    @Test
    void settopstorewindowproduct() {
        WeChatShopHomeGoodsSortService.WeChatSettopstorewindowproductReq req =
                new WeChatShopHomeGoodsSortService.WeChatSettopstorewindowproductReq();
        req.setProductId("10000000000001");
        req.setIsSetTop(1);
        WeChatShopHomeGoodsSortService.WeChatSettopstorewindowproductResp resp = service.settopstorewindowproduct(req);
        assertNotNull(resp);
    }
}
