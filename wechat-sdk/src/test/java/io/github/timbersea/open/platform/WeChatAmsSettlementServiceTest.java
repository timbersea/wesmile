package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsSettlementServiceTest extends TestBase {

    static WeChatAmsSettlementService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsSettlementService.class);
    }

    @Test
    void getSettlement() {
        WeChatAmsSettlementService.WeChatGetSettlementReq req = new WeChatAmsSettlementService.WeChatGetSettlementReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsSettlementService.WeChatGetSettlementResp resp = service.getSettlement(req);
        assertNotNull(resp);
    }

    @Test
    void getAgencySettlement() {
        WeChatAmsSettlementService.WeChatGetAgencySettlementReq req =
                new WeChatAmsSettlementService.WeChatGetAgencySettlementReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsSettlementService.WeChatGetAgencySettlementResp resp = service.getAgencySettlement(req);
        assertNotNull(resp);
    }
}
