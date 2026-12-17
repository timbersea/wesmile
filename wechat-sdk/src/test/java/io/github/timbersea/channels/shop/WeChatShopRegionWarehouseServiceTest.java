package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopRegionWarehouseServiceTest extends TestBase {

    static WeChatShopRegionWarehouseService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopRegionWarehouseService.class);
    }

    @Test
    void createwarehouse() {
        WeChatShopRegionWarehouseService.WeChatCreatewarehouseReq req =
                new WeChatShopRegionWarehouseService.WeChatCreatewarehouseReq();
        req.setOutWarehouseId("test");
        req.setName("test_name");
        req.setIntro("test");
        WeChatShopRegionWarehouseService.WeChatCreatewarehouseResp resp = service.createwarehouse(req);
        assertNotNull(resp);
    }

    @Test
    void getwarehouselist() {
        WeChatShopRegionWarehouseService.WeChatGetwarehouselistReq req =
                new WeChatShopRegionWarehouseService.WeChatGetwarehouselistReq();
        req.setPageSize(0);
        WeChatShopRegionWarehouseService.WeChatGetwarehouselistResp resp = service.getwarehouselist(req);
        assertNotNull(resp);
    }

    @Test
    void getwarehouse() {
        WeChatShopRegionWarehouseService.WeChatGetwarehouseReq req =
                new WeChatShopRegionWarehouseService.WeChatGetwarehouseReq();
        req.setOutWarehouseId("test");
        WeChatShopRegionWarehouseService.WeChatGetwarehouseResp resp = service.getwarehouse(req);
        assertNotNull(resp);
    }

    @Test
    void updatewarehousedetail() {
        WeChatShopRegionWarehouseService.WeChatUpdatewarehousedetailReq req =
                new WeChatShopRegionWarehouseService.WeChatUpdatewarehousedetailReq();
        req.setOutWarehouseId("test");
        req.setName("test_name");
        req.setIntro("test");
        WeChatShopRegionWarehouseService.WeChatUpdatewarehousedetailResp resp = service.updatewarehousedetail(req);
        assertNotNull(resp);
    }

    @Test
    void addcoverlocations() {
        WeChatShopRegionWarehouseService.WeChatAddcoverlocationsReq req =
                new WeChatShopRegionWarehouseService.WeChatAddcoverlocationsReq();
        req.setOutWarehouseId("test");
        req.setCoverLocations(new java.util.ArrayList<>());
        WeChatShopRegionWarehouseService.WeChatAddcoverlocationsResp resp = service.addcoverlocations(req);
        assertNotNull(resp);
    }

    @Test
    void delcoverlocations() {
        WeChatShopRegionWarehouseService.WeChatDelcoverlocationsReq req =
                new WeChatShopRegionWarehouseService.WeChatDelcoverlocationsReq();
        req.setOutWarehouseId("test");
        req.setCoverLocations(new java.util.ArrayList<>());
        WeChatShopRegionWarehouseService.WeChatDelcoverlocationsResp resp = service.delcoverlocations(req);
        assertNotNull(resp);
    }

    @Test
    void getaddressprioritysort() {
        WeChatShopRegionWarehouseService.WeChatGetaddressprioritysortReq req =
                new WeChatShopRegionWarehouseService.WeChatGetaddressprioritysortReq();
        req.setAddressId1(440000000);
        WeChatShopRegionWarehouseService.WeChatGetaddressprioritysortResp resp = service.getaddressprioritysort(req);
        assertNotNull(resp);
    }

    @Test
    void setaddressprioritysort() {
        WeChatShopRegionWarehouseService.WeChatSetaddressprioritysortReq req =
                new WeChatShopRegionWarehouseService.WeChatSetaddressprioritysortReq();
        req.setAddressId1(0);
        WeChatShopRegionWarehouseService.WeChatSetaddressprioritysortResp resp = service.setaddressprioritysort(req);
        assertNotNull(resp);
    }

    @Test
    void updatewarehousestock() {
        WeChatShopRegionWarehouseService.WeChatUpdatewarehousestockReq req =
                new WeChatShopRegionWarehouseService.WeChatUpdatewarehousestockReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setOutWarehouseId("test");
        req.setDiffType(0);
        req.setNum(0);
        WeChatShopRegionWarehouseService.WeChatUpdatewarehousestockResp resp = service.updatewarehousestock(req);
        assertNotNull(resp);
    }

    @Test
    void getwarehousestock() {
        WeChatShopRegionWarehouseService.WeChatGetwarehousestockReq req =
                new WeChatShopRegionWarehouseService.WeChatGetwarehousestockReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setOutWarehouseId("test");
        WeChatShopRegionWarehouseService.WeChatGetwarehousestockResp resp = service.getwarehousestock(req);
        assertNotNull(resp);
    }

    @Test
    void getaddresscode() {
        WeChatShopRegionWarehouseService.WeChatGetaddresscodeReq req =
                new WeChatShopRegionWarehouseService.WeChatGetaddresscodeReq();
        WeChatShopRegionWarehouseService.WeChatGetaddresscodeResp resp = service.getaddresscode(req);
        assertNotNull(resp);
    }
}
