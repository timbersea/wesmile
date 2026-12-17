package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopCategoryServiceTest extends TestBase {

    static WeChatShopCategoryService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopCategoryService.class);
    }

    @Test
    void getallcategory() {
        WeChatShopCategoryService.WeChatGetallcategoryResp resp = service.getallcategory();
        assertNotNull(resp);
    }

    @Test
    void getcategorydetail() {
        WeChatShopCategoryService.WeChatGetcategorydetailReq req =
                new WeChatShopCategoryService.WeChatGetcategorydetailReq();
        req.setCatId(0);
        WeChatShopCategoryService.WeChatGetcategorydetailResp resp = service.getcategorydetail(req);
        assertNotNull(resp);
    }

    @Test
    void addcategory() {
        WeChatShopCategoryService.WeChatAddcategoryReq req = new WeChatShopCategoryService.WeChatAddcategoryReq();
        req.setCategoryInfo(new WeChatShopCategoryService.WeChatAddcategoryReqCategoryInfo());
        WeChatShopCategoryService.WeChatAddcategoryResp resp = service.addcategory(req);
        assertNotNull(resp);
    }

    @Test
    void getbizcatflowlist() {
        WeChatShopCategoryService.WeChatGetbizcatflowlistReq req =
                new WeChatShopCategoryService.WeChatGetbizcatflowlistReq();
        req.setIsFilterStatus(false);
        req.setOffset(0);
        req.setLimit(0);
        WeChatShopCategoryService.WeChatGetbizcatflowlistResp resp = service.getbizcatflowlist(req);
        assertNotNull(resp);
    }

    @Test
    void getbizcatflowdetail() {
        WeChatShopCategoryService.WeChatGetbizcatflowdetailReq req =
                new WeChatShopCategoryService.WeChatGetbizcatflowdetailReq();
        req.setAuditId(1234);
        WeChatShopCategoryService.WeChatGetbizcatflowdetailResp resp = service.getbizcatflowdetail(req);
        assertNotNull(resp);
    }

    @Test
    void getcategoryrelationlist() {
        WeChatShopCategoryService.WeChatGetcategoryrelationlistReq req =
                new WeChatShopCategoryService.WeChatGetcategoryrelationlistReq();
        req.setIsFilterStatus(false);
        WeChatShopCategoryService.WeChatGetcategoryrelationlistResp resp = service.getcategoryrelationlist(req);
        assertNotNull(resp);
    }

    @Test
    void getcategoryrelationdetail() {
        WeChatShopCategoryService.WeChatGetcategoryrelationdetailReq req =
                new WeChatShopCategoryService.WeChatGetcategoryrelationdetailReq();
        req.setCategoryId(1234);
        WeChatShopCategoryService.WeChatGetcategoryrelationdetailResp resp = service.getcategoryrelationdetail(req);
        assertNotNull(resp);
    }

    @Test
    void cancelauditcategory() {
        WeChatShopCategoryService.WeChatCancelauditcategoryReq req =
                new WeChatShopCategoryService.WeChatCancelauditcategoryReq();
        req.setAuditId("test");
        WeChatShopCategoryService.WeChatCancelauditcategoryResp resp = service.cancelauditcategory(req);
        assertNotNull(resp);
    }
}
