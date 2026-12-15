package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatNonTaxPayService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatNonTaxPayServiceTest extends TestBase {

    static WeChatNonTaxPayService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatNonTaxPayService.class);
    }

    @Test
    void nontaxqueryfee() {
        WeChatNonTaxPayService.WeChatNontaxqueryfeeReq req = new WeChatNonTaxPayService.WeChatNontaxqueryfeeReq();
        req.setAppid(appid);
        req.setServiceId(0);
        req.setPaymentNoticeNo("test");
        req.setDepartmentCode("test");
        req.setRegionCode("test");
        WeChatNonTaxPayService.WeChatNontaxqueryfeeResp resp = service.nontaxqueryfee(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxunifiedorder() {
        WeChatNonTaxPayService.WeChatNontaxunifiedorderReq req =
                new WeChatNonTaxPayService.WeChatNontaxunifiedorderReq();
        req.setAppid(appid);
        req.setDesc("test");
        req.setFee(0);
        req.setIp("test");
        req.setDepartmentCode("test");
        req.setDepartmentName("test");
        req.setRegionCode("test");
        req.setItems(new java.util.ArrayList<>());
        req.setPaymentNoticeCreateTime(0);
        req.setScene("test");
        WeChatNonTaxPayService.WeChatNontaxunifiedorderResp resp = service.nontaxunifiedorder(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxdownloadbill() {
        WeChatNonTaxPayService.WeChatNontaxdownloadbillReq req =
                new WeChatNonTaxPayService.WeChatNontaxdownloadbillReq();
        req.setAppid(appid);
        req.setMchId("test");
        req.setBillDate("test");
        WeChatNonTaxPayService.WeChatNontaxdownloadbillResp resp = service.nontaxdownloadbill(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxnotifyinconsistentorder() {
        WeChatNonTaxPayService.WeChatNontaxnotifyinconsistentorderReq req =
                new WeChatNonTaxPayService.WeChatNontaxnotifyinconsistentorderReq();
        req.setAppid(appid);
        req.setOrderId("test");
        WeChatNonTaxPayService.WeChatNontaxnotifyinconsistentorderResp resp =
                service.nontaxnotifyinconsistentorder(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxmocknotification() {
        WeChatNonTaxPayService.WeChatNontaxmocknotificationReq req =
                new WeChatNonTaxPayService.WeChatNontaxmocknotificationReq();
        req.setAppid(appid);
        req.setUrl("https://example.com");
        req.setVersion(0);
        WeChatNonTaxPayService.WeChatNontaxmocknotificationResp resp = service.nontaxmocknotification(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxmockqueryfee() {
        WeChatNonTaxPayService.WeChatNontaxmockqueryfeeReq req =
                new WeChatNonTaxPayService.WeChatNontaxmockqueryfeeReq();
        req.setAppid(appid);
        req.setUrl("https://example.com");
        req.setVersion(0);
        WeChatNonTaxPayService.WeChatNontaxmockqueryfeeResp resp = service.nontaxmockqueryfee(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxmicropay() {
        WeChatNonTaxPayService.WeChatNontaxmicropayReq req = new WeChatNonTaxPayService.WeChatNontaxmicropayReq();
        req.setAppid(appid);
        req.setDesc("test");
        req.setFee(0);
        req.setItems(new WeChatNonTaxPayService.WeChatNontaxmicropayReqItems());
        req.setPaymentNoticeCreateTime(0);
        req.setDepartmentCode("test");
        req.setDepartmentName("test");
        req.setRegionCode("test");
        req.setAuthCode("test");
        WeChatNonTaxPayService.WeChatNontaxmicropayResp resp = service.nontaxmicropay(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxgetorderlist() {
        WeChatNonTaxPayService.WeChatNontaxgetorderlistReq req =
                new WeChatNonTaxPayService.WeChatNontaxgetorderlistReq();
        req.setAppid(appid);
        req.setRegionCode("test");
        req.setDepartmentCode("test");
        WeChatNonTaxPayService.WeChatNontaxgetorderlistResp resp = service.nontaxgetorderlist(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxrefund() {
        WeChatNonTaxPayService.WeChatNontaxrefundReq req = new WeChatNonTaxPayService.WeChatNontaxrefundReq();
        req.setAppid(appid);
        req.setOrderId("test");
        req.setReason("test");
        WeChatNonTaxPayService.WeChatNontaxrefundResp resp = service.nontaxrefund(req);
        assertNotNull(resp);
    }

    @Test
    void nontaxgetorder() {
        WeChatNonTaxPayService.WeChatNontaxgetorderReq req = new WeChatNonTaxPayService.WeChatNontaxgetorderReq();
        req.setAppid(appid);
        req.setOrderId("test");
        WeChatNonTaxPayService.WeChatNontaxgetorderResp resp = service.nontaxgetorder(req);
        assertNotNull(resp);
    }
}
