package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopQualityInspectServiceTest extends TestBase {

    static WeChatShopQualityInspectService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopQualityInspectService.class);
    }

    @Test
    void getinspectconfig() {
        WeChatShopQualityInspectService.WeChatGetinspectconfigResp resp = service.getinspectconfig();
        assertNotNull(resp);
    }

    @Test
    void getinspectsubmitconfig() {
        WeChatShopQualityInspectService.WeChatGetinspectsubmitconfigResp resp = service.getinspectsubmitconfig("-");
        assertNotNull(resp);
    }

    @Test
    void printinspectcode() {
        WeChatShopQualityInspectService.WeChatPrintinspectcodeReq req =
                new WeChatShopQualityInspectService.WeChatPrintinspectcodeReq();
        req.setOrderId("37423523451235145");
        WeChatShopQualityInspectService.WeChatPrintinspectcodeResp resp = service.printinspectcode(req);
        assertNotNull(resp);
    }

    @Test
    void submitinspectinfo() {
        WeChatShopQualityInspectService.WeChatSubmitinspectinfoReq req =
                new WeChatShopQualityInspectService.WeChatSubmitinspectinfoReq();
        req.setOrderId("test");
        req.setInspectInfo(new WeChatShopQualityInspectService.WeChatSubmitinspectinfoReqInspectInfo());
        WeChatShopQualityInspectService.WeChatSubmitinspectinfoResp resp = service.submitinspectinfo(req);
        assertNotNull(resp);
    }

    @Test
    void registerlogistics() {
        WeChatShopQualityInspectService.WeChatRegisterlogisticsReq req =
                new WeChatShopQualityInspectService.WeChatRegisterlogisticsReq();
        req.setOrderIdList(new java.util.ArrayList<>());
        req.setLogisticsInfo(new WeChatShopQualityInspectService.WeChatRegisterlogisticsReqLogisticsInfo());
        WeChatShopQualityInspectService.WeChatRegisterlogisticsResp resp = service.registerlogistics(req);
        assertNotNull(resp);
    }
}
