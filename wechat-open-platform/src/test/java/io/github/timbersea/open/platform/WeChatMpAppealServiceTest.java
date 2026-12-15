package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpAppealServiceTest extends TestBase {

    static WeChatMpAppealService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpAppealService.class);
    }

    @Test
    void createAppeal() {
        WeChatMpAppealService.WeChatCreateAppealReq req = new WeChatMpAppealService.WeChatCreateAppealReq();
        req.setIllegalRecordId("3_24911818");
        req.setAppealMaterials(new java.util.ArrayList<>());
        WeChatMpAppealService.WeChatCreateAppealResp resp = service.createAppeal(req);
        assertNotNull(resp);
    }

    @Test
    void getIllegalRecords() {
        WeChatMpAppealService.WeChatGetIllegalRecordsReq req = new WeChatMpAppealService.WeChatGetIllegalRecordsReq();
        WeChatMpAppealService.WeChatGetIllegalRecordsResp resp = service.getIllegalRecords(req);
        assertNotNull(resp);
    }

    @Test
    void getAppealRecords() {
        WeChatMpAppealService.WeChatGetAppealRecordsReq req = new WeChatMpAppealService.WeChatGetAppealRecordsReq();
        req.setIllegalRecordId("test");
        WeChatMpAppealService.WeChatGetAppealRecordsResp resp = service.getAppealRecords(req);
        assertNotNull(resp);
    }
}
