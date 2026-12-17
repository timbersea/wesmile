package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopHomeCategoryServiceTest extends TestBase {

    static WeChatShopHomeCategoryService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopHomeCategoryService.class);
    }

    @Test
    void getclassificationtree() {
        WeChatShopHomeCategoryService.WeChatGetclassificationtreeResp resp = service.getclassificationtree();
        assertNotNull(resp);
    }

    @Test
    void getClassificationProductList() {
        WeChatShopHomeCategoryService.WeChatGetClassificationProductListReq req =
                new WeChatShopHomeCategoryService.WeChatGetClassificationProductListReq();
        req.setReq(new WeChatShopHomeCategoryService.WeChatGetClassificationProductListReqReq());
        WeChatShopHomeCategoryService.WeChatGetClassificationProductListResp resp =
                service.getClassificationProductList(req);
        assertNotNull(resp);
    }
}
