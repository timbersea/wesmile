package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopDropshipAutoAssignServiceTest extends TestBase {

    static WeChatShopDropshipAutoAssignService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopDropshipAutoAssignService.class);
    }

    @Test
    void getDistribution() {
        WeChatShopDropshipAutoAssignService.WeChatGetDistributionResp resp = service.getDistribution();
        assertNotNull(resp);
    }

    @Test
    void setManuallyDistribution() {
        WeChatShopDropshipAutoAssignService.WeChatSetManuallyDistributionResp resp = service.setManuallyDistribution();
        assertNotNull(resp);
    }

    @Test
    void setAllDistribution() {
        WeChatShopDropshipAutoAssignService.WeChatSetAllDistributionReq req =
                new WeChatShopDropshipAutoAssignService.WeChatSetAllDistributionReq();
        req.setSupplierAppid("test");
        WeChatShopDropshipAutoAssignService.WeChatSetAllDistributionResp resp = service.setAllDistribution(req);
        assertNotNull(resp);
    }

    @Test
    void setProductDistribution() {
        WeChatShopDropshipAutoAssignService.WeChatSetProductDistributionReq req =
                new WeChatShopDropshipAutoAssignService.WeChatSetProductDistributionReq();
        req.setList(new java.util.ArrayList<>());
        WeChatShopDropshipAutoAssignService.WeChatSetProductDistributionResp resp = service.setProductDistribution(req);
        assertNotNull(resp);
    }

    @Test
    void getProductDefaultDistribution() {
        WeChatShopDropshipAutoAssignService.WeChatGetProductDefaultDistributionReq req =
                new WeChatShopDropshipAutoAssignService.WeChatGetProductDefaultDistributionReq();
        req.setProductId(0);
        WeChatShopDropshipAutoAssignService.WeChatGetProductDefaultDistributionResp resp =
                service.getProductDefaultDistribution(req);
        assertNotNull(resp);
    }

    @Test
    void getProductList() {
        WeChatShopDropshipAutoAssignService.WeChatGetProductListReq req =
                new WeChatShopDropshipAutoAssignService.WeChatGetProductListReq();
        WeChatShopDropshipAutoAssignService.WeChatGetProductListResp resp = service.getProductList(req);
        assertNotNull(resp);
    }
}
