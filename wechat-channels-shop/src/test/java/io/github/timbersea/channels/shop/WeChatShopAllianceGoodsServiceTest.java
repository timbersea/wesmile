package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopAllianceGoodsServiceTest extends TestBase {

    static WeChatShopAllianceGoodsService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopAllianceGoodsService.class);
    }

    @Test
    void batchadditem() {
        WeChatShopAllianceGoodsService.WeChatBatchadditemReq req =
                new WeChatShopAllianceGoodsService.WeChatBatchadditemReq();
        req.setType(0);
        req.setList(new java.util.ArrayList<>());
        WeChatShopAllianceGoodsService.WeChatBatchadditemResp resp = service.batchadditem(req);
        assertNotNull(resp);
    }

    @Test
    void getitem() {
        WeChatShopAllianceGoodsService.WeChatGetitemReq req = new WeChatShopAllianceGoodsService.WeChatGetitemReq();
        req.setType(0);
        req.setProductId(0);
        WeChatShopAllianceGoodsService.WeChatGetitemResp resp = service.getitem(req);
        assertNotNull(resp);
    }

    @Test
    void batchaddheadsupplieritem() {
        WeChatShopAllianceGoodsService.WeChatBatchaddheadsupplieritemReq req =
                new WeChatShopAllianceGoodsService.WeChatBatchaddheadsupplieritemReq();
        req.setHeadsupplierAppid("test");
        req.setList(new java.util.ArrayList<>());
        WeChatShopAllianceGoodsService.WeChatBatchaddheadsupplieritemResp resp = service.batchaddheadsupplieritem(req);
        assertNotNull(resp);
    }

    @Test
    void getitemlist() {
        WeChatShopAllianceGoodsService.WeChatGetitemlistReq req =
                new WeChatShopAllianceGoodsService.WeChatGetitemlistReq();
        req.setPageSize(0);
        WeChatShopAllianceGoodsService.WeChatGetitemlistResp resp = service.getitemlist(req);
        assertNotNull(resp);
    }

    @Test
    void upditem() {
        WeChatShopAllianceGoodsService.WeChatUpditemReq req = new WeChatShopAllianceGoodsService.WeChatUpditemReq();
        req.setType(0);
        req.setProductId(0);
        req.setPromotionPlanId(80000001);
        req.setOperateType(0);
        WeChatShopAllianceGoodsService.WeChatUpditemResp resp = service.upditem(req);
        assertNotNull(resp);
    }

    @Test
    void listspupromotionplans() {
        WeChatShopAllianceGoodsService.WeChatListspupromotionplansReq req =
                new WeChatShopAllianceGoodsService.WeChatListspupromotionplansReq();
        req.setProductId(0);
        req.setPageIndex(1);
        req.setPageSize(10);
        WeChatShopAllianceGoodsService.WeChatListspupromotionplansResp resp = service.listspupromotionplans(req);
        assertNotNull(resp);
    }

    @Test
    void listspupromotiontalents() {
        WeChatShopAllianceGoodsService.WeChatListspupromotiontalentsReq req =
                new WeChatShopAllianceGoodsService.WeChatListspupromotiontalentsReq();
        req.setProductId(0);
        req.setPageIndex(1);
        req.setPageSize(10);
        req.setPromotionPlanId(0);
        WeChatShopAllianceGoodsService.WeChatListspupromotiontalentsResp resp = service.listspupromotiontalents(req);
        assertNotNull(resp);
    }
}
