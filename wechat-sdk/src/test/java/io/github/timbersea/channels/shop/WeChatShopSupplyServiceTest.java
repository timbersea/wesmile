package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopSupplyServiceTest extends TestBase {

    static WeChatShopSupplyService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopSupplyService.class);
    }

    @Test
    void supplyorderList() {
        WeChatShopSupplyService.WeChatSupplyorderListReq req = new WeChatShopSupplyService.WeChatSupplyorderListReq();
        WeChatShopSupplyService.WeChatSupplyorderListResp resp = service.supplyorderList(req);
        assertNotNull(resp);
    }

    @Test
    void supplyorderGet() {
        WeChatShopSupplyService.WeChatSupplyorderGetReq req = new WeChatShopSupplyService.WeChatSupplyorderGetReq();
        req.setSupplyOrderId("test");
        WeChatShopSupplyService.WeChatSupplyorderGetResp resp = service.supplyorderGet(req);
        assertNotNull(resp);
    }

    @Test
    void supplyorderSearch() {
        WeChatShopSupplyService.WeChatSupplyorderSearchReq req =
                new WeChatShopSupplyService.WeChatSupplyorderSearchReq();
        req.setSearchCondition(new WeChatShopSupplyService.WeChatSupplyorderSearchReqSearchCondition());
        req.setPageInfo(new WeChatShopSupplyService.WeChatSupplyorderSearchReqPageInfo());
        WeChatShopSupplyService.WeChatSupplyorderSearchResp resp = service.supplyorderSearch(req);
        assertNotNull(resp);
    }
}
