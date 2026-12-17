package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatOneCodeService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOneCodeServiceTest extends TestBase {

    static WeChatOneCodeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOneCodeService.class);
    }

    @Test
    void intpMarketcodeApplycodequery() {
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodequeryReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeApplycodequeryReq();
        req.setApplicationId(0);
        req.setIsvApplicationId("test");
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodequeryResp resp = service.intpMarketcodeApplycodequery(req);
        assertNotNull(resp);
    }

    @Test
    void intpMarketcodeApplycodedownload() {
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodedownloadReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeApplycodedownloadReq();
        req.setApplicationId(0);
        req.setCodeStart(0);
        req.setCodeEnd(0);
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodedownloadResp resp =
                service.intpMarketcodeApplycodedownload(req);
        assertNotNull(resp);
    }

    @Test
    void intpMarketcodeCodeactive() {
        WeChatOneCodeService.WeChatIntpMarketcodeCodeactiveReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeCodeactiveReq();
        req.setApplicationId(0);
        req.setActivityName("test");
        req.setProductBrand("test");
        req.setProductTitle("test");
        req.setProductCode("test");
        req.setWxaAppid("test");
        req.setWxaPath("test");
        req.setCodeStart(0);
        req.setCodeEnd(0);
        WeChatOneCodeService.WeChatIntpMarketcodeCodeactiveResp resp = service.intpMarketcodeCodeactive(req);
        assertNotNull(resp);
    }

    @Test
    void intpMarketcodeCodeactivequery() {
        WeChatOneCodeService.WeChatIntpMarketcodeCodeactivequeryReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeCodeactivequeryReq();
        WeChatOneCodeService.WeChatIntpMarketcodeCodeactivequeryResp resp = service.intpMarketcodeCodeactivequery(req);
        assertNotNull(resp);
    }

    @Test
    void intpMarketcodeTickettocode() {
        WeChatOneCodeService.WeChatIntpMarketcodeTickettocodeReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeTickettocodeReq();
        req.setOpenid("oTestOpenid");
        req.setCodeTicket("test");
        WeChatOneCodeService.WeChatIntpMarketcodeTickettocodeResp resp = service.intpMarketcodeTickettocode(req);
        assertNotNull(resp);
    }

    @Test
    void intpMarketcodeApplycode() {
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodeReq req =
                new WeChatOneCodeService.WeChatIntpMarketcodeApplycodeReq();
        req.setCodeCount(0);
        req.setIsvApplicationId("test");
        WeChatOneCodeService.WeChatIntpMarketcodeApplycodeResp resp = service.intpMarketcodeApplycode(req);
        assertNotNull(resp);
    }
}
