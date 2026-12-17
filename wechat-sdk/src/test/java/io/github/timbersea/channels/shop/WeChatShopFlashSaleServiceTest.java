package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopFlashSaleServiceTest extends TestBase {

    static WeChatShopFlashSaleService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopFlashSaleService.class);
    }

    @Test
    void addlimiteddiscounttask() {
        WeChatShopFlashSaleService.WeChatAddlimiteddiscounttaskReq req =
                new WeChatShopFlashSaleService.WeChatAddlimiteddiscounttaskReq();
        req.setProductId("test");
        req.setStartTime(0);
        req.setEndTime(0);
        req.setLimitedDiscountSkus(new java.util.ArrayList<>());
        WeChatShopFlashSaleService.WeChatAddlimiteddiscounttaskResp resp = service.addlimiteddiscounttask(req);
        assertNotNull(resp);
    }

    @Test
    void getlimiteddiscounttasklist() {
        WeChatShopFlashSaleService.WeChatGetlimiteddiscounttasklistReq req =
                new WeChatShopFlashSaleService.WeChatGetlimiteddiscounttasklistReq();
        req.setPageSize(0);
        WeChatShopFlashSaleService.WeChatGetlimiteddiscounttasklistResp resp = service.getlimiteddiscounttasklist(req);
        assertNotNull(resp);
    }

    @Test
    void stoplimiteddiscounttask() {
        WeChatShopFlashSaleService.WeChatStoplimiteddiscounttaskReq req =
                new WeChatShopFlashSaleService.WeChatStoplimiteddiscounttaskReq();
        req.setTaskId("123456789");
        WeChatShopFlashSaleService.WeChatStoplimiteddiscounttaskResp resp = service.stoplimiteddiscounttask(req);
        assertNotNull(resp);
    }

    @Test
    void deletelimiteddiscounttask() {
        WeChatShopFlashSaleService.WeChatDeletelimiteddiscounttaskReq req =
                new WeChatShopFlashSaleService.WeChatDeletelimiteddiscounttaskReq();
        req.setTaskId("123456789");
        WeChatShopFlashSaleService.WeChatDeletelimiteddiscounttaskResp resp = service.deletelimiteddiscounttask(req);
        assertNotNull(resp);
    }

    @Test
    void updatelimiteddiscounttask() {
        WeChatShopFlashSaleService.WeChatUpdatelimiteddiscounttaskReq req =
                new WeChatShopFlashSaleService.WeChatUpdatelimiteddiscounttaskReq();
        req.setTaskId("test");
        req.setStatus(0);
        req.setStartTime(0);
        req.setEndTime(0);
        req.setTitle("test");
        req.setLimitedDiscountSkus(new java.util.ArrayList<>());
        WeChatShopFlashSaleService.WeChatUpdatelimiteddiscounttaskResp resp = service.updatelimiteddiscounttask(req);
        assertNotNull(resp);
    }
}
