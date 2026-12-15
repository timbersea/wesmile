package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeProductServiceTest extends TestBase {

    static WeChatChannelsLocalLifeProductService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeProductService.class);
    }

    @Test
    void addlocalproduct() {
        WeChatChannelsLocalLifeProductService.WeChatAddlocalproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatAddlocalproductReq();
        req.setProductType(0);
        req.setProductName("test");
        req.setCategoryId("test");
        req.setBrandId("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setCodeSourceType(0);
        req.setAttrKvMap("test");
        req.setSkus(new java.util.ArrayList<>());
        WeChatChannelsLocalLifeProductService.WeChatAddlocalproductResp resp = service.addlocalproduct(req);
        assertNotNull(resp);
    }

    @Test
    void listingproduct() {
        WeChatChannelsLocalLifeProductService.WeChatListingproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatListingproductReq();
        req.setProductId("1234234");
        WeChatChannelsLocalLifeProductService.WeChatListingproductResp resp = service.listingproduct(req);
        assertNotNull(resp);
    }

    @Test
    void cancelauditproduct() {
        WeChatChannelsLocalLifeProductService.WeChatCancelauditproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatCancelauditproductReq();
        req.setProductId("324545");
        WeChatChannelsLocalLifeProductService.WeChatCancelauditproductResp resp = service.cancelauditproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getlocalproductlist() {
        WeChatChannelsLocalLifeProductService.WeChatGetlocalproductlistReq req =
                new WeChatChannelsLocalLifeProductService.WeChatGetlocalproductlistReq();
        WeChatChannelsLocalLifeProductService.WeChatGetlocalproductlistResp resp = service.getlocalproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void getlocalproduct() {
        WeChatChannelsLocalLifeProductService.WeChatGetlocalproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatGetlocalproductReq();
        req.setProductId("test");
        WeChatChannelsLocalLifeProductService.WeChatGetlocalproductResp resp = service.getlocalproduct(req);
        assertNotNull(resp);
    }

    @Test
    void updatelocalauditfree() {
        WeChatChannelsLocalLifeProductService.WeChatUpdatelocalauditfreeReq req =
                new WeChatChannelsLocalLifeProductService.WeChatUpdatelocalauditfreeReq();
        req.setProductId("test");
        req.setSkus(new WeChatChannelsLocalLifeProductService.WeChatUpdatelocalauditfreeReqSkus());
        WeChatChannelsLocalLifeProductService.WeChatUpdatelocalauditfreeResp resp = service.updatelocalauditfree(req);
        assertNotNull(resp);
    }

    @Test
    void updatelocalproduct() {
        WeChatChannelsLocalLifeProductService.WeChatUpdatelocalproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatUpdatelocalproductReq();
        req.setProductId("test");
        req.setProductType(0);
        req.setProductName("test");
        req.setCategoryId("test");
        req.setBrandId("test");
        req.setHeadImgs(new java.util.ArrayList<>());
        req.setCodeSourceType(0);
        req.setAttrKvMap("test");
        req.setSkus(new java.util.ArrayList<>());
        WeChatChannelsLocalLifeProductService.WeChatUpdatelocalproductResp resp = service.updatelocalproduct(req);
        assertNotNull(resp);
    }

    @Test
    void delistingproduct() {
        WeChatChannelsLocalLifeProductService.WeChatDelistingproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatDelistingproductReq();
        req.setProductId("1234234");
        WeChatChannelsLocalLifeProductService.WeChatDelistingproductResp resp = service.delistingproduct(req);
        assertNotNull(resp);
    }

    @Test
    void deleteproduct() {
        WeChatChannelsLocalLifeProductService.WeChatDeleteproductReq req =
                new WeChatChannelsLocalLifeProductService.WeChatDeleteproductReq();
        req.setProductId("test");
        WeChatChannelsLocalLifeProductService.WeChatDeleteproductResp resp = service.deleteproduct(req);
        assertNotNull(resp);
    }
}
