package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopCategoryRuleServiceTest extends TestBase {

    static WeChatShopCategoryRuleService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopCategoryRuleService.class);
    }

    @Test
    void getCategoryRule() {
        WeChatShopCategoryRuleService.WeChatGetCategoryRuleReq req =
                new WeChatShopCategoryRuleService.WeChatGetCategoryRuleReq();
        req.setCategoryId(10001);
        WeChatShopCategoryRuleService.WeChatGetCategoryRuleResp resp = service.getCategoryRule(1, req);
        assertNotNull(resp);
    }

    @Test
    void getDeliveryMethodCategoryRule() {
        WeChatShopCategoryRuleService.WeChatGetDeliveryMethodCategoryRuleReq req =
                new WeChatShopCategoryRuleService.WeChatGetDeliveryMethodCategoryRuleReq();
        req.setCategoryId(123);
        WeChatShopCategoryRuleService.WeChatGetDeliveryMethodCategoryRuleResp resp =
                service.getDeliveryMethodCategoryRule(2, req);
        assertNotNull(resp);
    }

    @Test
    void getcategoryproductrule() {
        WeChatShopCategoryRuleService.WeChatGetcategoryproductruleReq req =
                new WeChatShopCategoryRuleService.WeChatGetcategoryproductruleReq();
        req.setCatId(0);
        req.setReleaseMode(0);
        WeChatShopCategoryRuleService.WeChatGetcategoryproductruleResp resp = service.getcategoryproductrule(req);
        assertNotNull(resp);
    }
}
