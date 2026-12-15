package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatInvoiceBizService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatInvoiceBizServiceTest extends TestBase {

    static WeChatInvoiceBizService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatInvoiceBizService.class);
    }

    @Test
    void invoicebizsetattr() {
        WeChatInvoiceBizService.WeChatInvoicebizsetattrReq req =
                new WeChatInvoiceBizService.WeChatInvoicebizsetattrReq();
        req.setAuthField(new WeChatInvoiceBizService.WeChatInvoicebizsetattrReqAuthField());
        req.setPaymchInfo(new WeChatInvoiceBizService.WeChatInvoicebizsetattrReqPaymchInfo());
        req.setContact(new WeChatInvoiceBizService.WeChatInvoicebizsetattrReqContact());
        WeChatInvoiceBizService.WeChatInvoicebizsetattrResp resp = service.invoicebizsetattr("all", req);
        assertNotNull(resp);
    }

    @Test
    void invoiceBizGetAuthData() {
        WeChatInvoiceBizService.WeChatInvoiceBizGetAuthDataReq req =
                new WeChatInvoiceBizService.WeChatInvoiceBizGetAuthDataReq();
        req.setOrderId("test");
        req.setSPappid("test");
        WeChatInvoiceBizService.WeChatInvoiceBizGetAuthDataResp resp = service.invoiceBizGetAuthData(req);
        assertNotNull(resp);
    }

    @Test
    void invoicebizgetauthurl() {
        WeChatInvoiceBizService.WeChatInvoicebizgetauthurlReq req =
                new WeChatInvoiceBizService.WeChatInvoicebizgetauthurlReq();
        req.setSPappid("wxabcd");
        req.setOrderId("1234");
        req.setMoney(11);
        req.setTimestamp(1474875876);
        req.setSource("web");
        req.setTicket("tttt");
        req.setType(1);
        WeChatInvoiceBizService.WeChatInvoicebizgetauthurlResp resp = service.invoicebizgetauthurl(req);
        assertNotNull(resp);
    }

    @Test
    void invoicebizrejectinsert() {
        WeChatInvoiceBizService.WeChatInvoicebizrejectinsertReq req =
                new WeChatInvoiceBizService.WeChatInvoicebizrejectinsertReq();
        req.setSPappid("test");
        req.setOrderId("test");
        req.setReason("test");
        WeChatInvoiceBizService.WeChatInvoicebizrejectinsertResp resp = service.invoicebizrejectinsert(req);
        assertNotNull(resp);
    }
}
