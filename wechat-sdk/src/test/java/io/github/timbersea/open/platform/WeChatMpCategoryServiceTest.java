package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpCategoryServiceTest extends TestBase {

    static WeChatMpCategoryService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpCategoryService.class);
    }

    @Test
    void getAllCategories() {
        WeChatMpCategoryService.WeChatGetAllCategoriesResp resp = service.getAllCategories();
        assertNotNull(resp);
    }

    @Test
    void getSettingCategories() {
        WeChatMpCategoryService.WeChatGetSettingCategoriesResp resp = service.getSettingCategories();
        assertNotNull(resp);
    }

    @Test
    void getAllCategoriesByType() {
        WeChatMpCategoryService.WeChatGetAllCategoriesByTypeReq req =
                new WeChatMpCategoryService.WeChatGetAllCategoriesByTypeReq();
        req.setVerifyType(0);
        WeChatMpCategoryService.WeChatGetAllCategoriesByTypeResp resp = service.getAllCategoriesByType(req);
        assertNotNull(resp);
    }

    @Test
    void addCategory() {
        WeChatMpCategoryService.WeChatAddCategoryReq req = new WeChatMpCategoryService.WeChatAddCategoryReq();
        req.setCategories(new java.util.ArrayList<>());
        WeChatMpCategoryService.WeChatAddCategoryResp resp = service.addCategory(req);
        assertNotNull(resp);
    }

    @Test
    void deleteCategory() {
        WeChatMpCategoryService.WeChatDeleteCategoryReq req = new WeChatMpCategoryService.WeChatDeleteCategoryReq();
        req.setFirst(0);
        req.setSecond(0);
        WeChatMpCategoryService.WeChatDeleteCategoryResp resp = service.deleteCategory(req);
        assertNotNull(resp);
    }

    @Test
    void modifyCategory() {
        WeChatMpCategoryService.WeChatModifyCategoryReq req = new WeChatMpCategoryService.WeChatModifyCategoryReq();
        req.setFirst(0);
        req.setSecond(0);
        req.setCerticates(new java.util.ArrayList<>());
        WeChatMpCategoryService.WeChatModifyCategoryResp resp = service.modifyCategory(req);
        assertNotNull(resp);
    }

    @Test
    void getAllCategoryName() {
        WeChatMpCategoryService.WeChatGetAllCategoryNameResp resp = service.getAllCategoryName();
        assertNotNull(resp);
    }
}
