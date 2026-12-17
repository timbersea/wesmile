package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatNonTaxInvoiceService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatNonTaxInvoiceServiceTest extends TestBase {

    static WeChatNonTaxInvoiceService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatNonTaxInvoiceService.class);
    }

    @Test
    void notaxinvoicegetauthurl() {
        WeChatNonTaxInvoiceService.WeChatNotaxinvoicegetauthurlReq req =
                new WeChatNonTaxInvoiceService.WeChatNotaxinvoicegetauthurlReq();
        req.setSPappid("test");
        req.setOrderId("test");
        req.setMoney(0);
        req.setTimestamp(0);
        req.setSource("test");
        req.setTicket("test");
        WeChatNonTaxInvoiceService.WeChatNotaxinvoicegetauthurlResp resp = service.notaxinvoicegetauthurl(req);
        assertNotNull(resp);
    }

    @Test
    void notaxinvoicecreatecard() {
        WeChatNonTaxInvoiceService.WeChatNotaxinvoicecreatecardReq req =
                new WeChatNonTaxInvoiceService.WeChatNotaxinvoicecreatecardReq();
        req.setBaseInfo(new WeChatNonTaxInvoiceService.WeChatNotaxinvoicecreatecardReqBaseInfo());
        req.setPayee("test");
        WeChatNonTaxInvoiceService.WeChatNotaxinvoicecreatecardResp resp = service.notaxinvoicecreatecard(req);
        assertNotNull(resp);
    }

    @Test
    void notaxinvoiceinsert() {
        WeChatNonTaxInvoiceService.WeChatNotaxinvoiceinsertReq req =
                new WeChatNonTaxInvoiceService.WeChatNotaxinvoiceinsertReq();
        req.setOrderId("test");
        req.setCardId("test");
        req.setAppid(appid);
        req.setCardExt(new WeChatNonTaxInvoiceService.WeChatNotaxinvoiceinsertReqCardExt());
        WeChatNonTaxInvoiceService.WeChatNotaxinvoiceinsertResp resp = service.notaxinvoiceinsert(req);
        assertNotNull(resp);
    }
}
