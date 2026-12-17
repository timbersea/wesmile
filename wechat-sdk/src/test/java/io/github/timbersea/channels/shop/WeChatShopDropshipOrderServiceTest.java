package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopDropshipOrderServiceTest extends TestBase {

    static WeChatShopDropshipOrderService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopDropshipOrderService.class);
    }

    @Test
    void dropshipAssign() {
        WeChatShopDropshipOrderService.WeChatDropshipAssignReq req =
                new WeChatShopDropshipOrderService.WeChatDropshipAssignReq();
        req.setOrderId("test");
        req.setSupplierAppid("test");
        req.setDropshipProductList(new java.util.ArrayList<>());
        WeChatShopDropshipOrderService.WeChatDropshipAssignResp resp = service.dropshipAssign(req);
        assertNotNull(resp);
    }

    @Test
    void dropshipCancel() {
        WeChatShopDropshipOrderService.WeChatDropshipCancelReq req =
                new WeChatShopDropshipOrderService.WeChatDropshipCancelReq();
        req.setOrderId("test");
        req.setDsOrderId("test");
        req.setDropshipProductList(new java.util.ArrayList<>());
        WeChatShopDropshipOrderService.WeChatDropshipCancelResp resp = service.dropshipCancel(req);
        assertNotNull(resp);
    }

    @Test
    void dropshipGet() {
        WeChatShopDropshipOrderService.WeChatDropshipGetReq req =
                new WeChatShopDropshipOrderService.WeChatDropshipGetReq();
        req.setDsOrderId("test");
        WeChatShopDropshipOrderService.WeChatDropshipGetResp resp = service.dropshipGet(req);
        assertNotNull(resp);
    }

    @Test
    void dropshipList() {
        WeChatShopDropshipOrderService.WeChatDropshipListReq req =
                new WeChatShopDropshipOrderService.WeChatDropshipListReq();
        WeChatShopDropshipOrderService.WeChatDropshipListResp resp = service.dropshipList(req);
        assertNotNull(resp);
    }

    @Test
    void dropshipSearch() {
        WeChatShopDropshipOrderService.WeChatDropshipSearchReq req =
                new WeChatShopDropshipOrderService.WeChatDropshipSearchReq();
        req.setSearchCondition(new WeChatShopDropshipOrderService.WeChatDropshipSearchReqSearchCondition());
        WeChatShopDropshipOrderService.WeChatDropshipSearchResp resp = service.dropshipSearch(req);
        assertNotNull(resp);
    }
}
