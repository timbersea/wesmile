package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsAdDataServiceTest extends TestBase {

    static WeChatAmsAdDataService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsAdDataService.class);
    }

    @Test
    void getAdposGenenral() {
        WeChatAmsAdDataService.WeChatGetAdposGenenralReq req = new WeChatAmsAdDataService.WeChatGetAdposGenenralReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsAdDataService.WeChatGetAdposGenenralResp resp = service.getAdposGenenral(req);
        assertNotNull(resp);
    }

    @Test
    void getAdposDetail() {
        WeChatAmsAdDataService.WeChatGetAdposDetailReq req = new WeChatAmsAdDataService.WeChatGetAdposDetailReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsAdDataService.WeChatGetAdposDetailResp resp = service.getAdposDetail(req);
        assertNotNull(resp);
    }

    @Test
    void getAgencyAdsStat() {
        WeChatAmsAdDataService.WeChatGetAgencyAdsStatReq req = new WeChatAmsAdDataService.WeChatGetAgencyAdsStatReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsAdDataService.WeChatGetAgencyAdsStatResp resp = service.getAgencyAdsStat(req);
        assertNotNull(resp);
    }

    @Test
    void getAgencyAdsDetail() {
        WeChatAmsAdDataService.WeChatGetAgencyAdsDetailReq req =
                new WeChatAmsAdDataService.WeChatGetAgencyAdsDetailReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setStartDate("test");
        req.setEndDate("2024-01-02");
        WeChatAmsAdDataService.WeChatGetAgencyAdsDetailResp resp = service.getAgencyAdsDetail(req);
        assertNotNull(resp);
    }
}
