package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopStockServiceTest extends TestBase {

    static WeChatShopStockService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopStockService.class);
    }

    @Test
    void getstock() {
        WeChatShopStockService.WeChatGetstockReq req = new WeChatShopStockService.WeChatGetstockReq();
        req.setProductId("10000000088178");
        req.setSkuId("462966239");
        WeChatShopStockService.WeChatGetstockResp resp = service.getstock(req);
        assertNotNull(resp);
    }

    @Test
    void batchgetstock() {
        WeChatShopStockService.WeChatBatchgetstockReq req = new WeChatShopStockService.WeChatBatchgetstockReq();
        req.setProductId(new java.util.ArrayList<>());
        WeChatShopStockService.WeChatBatchgetstockResp resp = service.batchgetstock(req);
        assertNotNull(resp);
    }

    @Test
    void getstockflow() {
        WeChatShopStockService.WeChatGetstockflowReq req = new WeChatShopStockService.WeChatGetstockflowReq();
        req.setProductId(0);
        req.setSkuId(0);
        req.setStockType(0);
        req.setBeginTime(0);
        req.setEndTime(0);
        req.setPageSize(0);
        WeChatShopStockService.WeChatGetstockflowResp resp = service.getstockflow(req);
        assertNotNull(resp);
    }

    @Test
    void updatestock() {
        WeChatShopStockService.WeChatUpdatestockReq req = new WeChatShopStockService.WeChatUpdatestockReq();
        req.setProductId("test");
        req.setSkuId("test");
        req.setDiffType(0);
        req.setNum(0);
        WeChatShopStockService.WeChatUpdatestockResp resp = service.updatestock(req);
        assertNotNull(resp);
    }
}
