package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopGiftServiceTest extends TestBase {

    static WeChatShopGiftService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopGiftService.class);
    }

    @Test
    void addgiftproduct() {
        WeChatShopGiftService.WeChatAddgiftproductReq req = new WeChatShopGiftService.WeChatAddgiftproductReq();
        req.setTitle("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setCatsV2(new java.util.ArrayList<>());
        req.setSkus(new java.util.ArrayList<>());
        WeChatShopGiftService.WeChatAddgiftproductResp resp = service.addgiftproduct(req);
        assertNotNull(resp);
    }

    @Test
    void updategiftproduct() {
        WeChatShopGiftService.WeChatUpdategiftproductReq req = new WeChatShopGiftService.WeChatUpdategiftproductReq();
        req.setProductId("test");
        req.setTitle("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setSkus(new java.util.ArrayList<>());
        req.setCatsV2(new java.util.ArrayList<>());
        WeChatShopGiftService.WeChatUpdategiftproductResp resp = service.updategiftproduct(req);
        assertNotNull(resp);
    }

    @Test
    void setproductasgift() {
        WeChatShopGiftService.WeChatSetproductasgiftReq req = new WeChatShopGiftService.WeChatSetproductasgiftReq();
        req.setProductId("test");
        req.setSkus(new java.util.ArrayList<>());
        WeChatShopGiftService.WeChatSetproductasgiftResp resp = service.setproductasgift(req);
        assertNotNull(resp);
    }

    @Test
    void getgiftproduct() {
        WeChatShopGiftService.WeChatGetgiftproductReq req = new WeChatShopGiftService.WeChatGetgiftproductReq();
        req.setProductId("test");
        WeChatShopGiftService.WeChatGetgiftproductResp resp = service.getgiftproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getgiftproductlist() {
        WeChatShopGiftService.WeChatGetgiftproductlistReq req = new WeChatShopGiftService.WeChatGetgiftproductlistReq();
        req.setPageSize(0);
        WeChatShopGiftService.WeChatGetgiftproductlistResp resp = service.getgiftproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void updategiftstock() {
        WeChatShopGiftService.WeChatUpdategiftstockReq req = new WeChatShopGiftService.WeChatUpdategiftstockReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setDiffType(0);
        req.setNum(0);
        WeChatShopGiftService.WeChatUpdategiftstockResp resp = service.updategiftstock(req);
        assertNotNull(resp);
    }
}
