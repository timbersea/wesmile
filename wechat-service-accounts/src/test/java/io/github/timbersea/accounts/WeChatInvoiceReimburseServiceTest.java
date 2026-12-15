package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatInvoiceReimburseService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatInvoiceReimburseServiceTest extends TestBase {

    static WeChatInvoiceReimburseService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatInvoiceReimburseService.class);
    }

    @Test
    void invoicebxgetinvoice() {
        WeChatInvoiceReimburseService.WeChatInvoicebxgetinvoiceResp resp = service.invoicebxgetinvoice();
        assertNotNull(resp);
    }

    @Test
    void invoicebxupdatainvoicestatus() {
        WeChatInvoiceReimburseService.WeChatInvoicebxupdatainvoicestatusResp resp =
                service.invoicebxupdatainvoicestatus();
        assertNotNull(resp);
    }

    @Test
    void invoicereimburseupdatestatusbatch() {
        WeChatInvoiceReimburseService.WeChatInvoicereimburseupdatestatusbatchReq req =
                new WeChatInvoiceReimburseService.WeChatInvoicereimburseupdatestatusbatchReq();
        req.setOpenid("oTestOpenid");
        req.setReimburseStatus("test");
        req.setInvoiceList(new java.util.ArrayList<>());
        WeChatInvoiceReimburseService.WeChatInvoicereimburseupdatestatusbatchResp resp =
                service.invoicereimburseupdatestatusbatch(req);
        assertNotNull(resp);
    }

    @Test
    void invoicereimbursegetinvoicebatch() {
        WeChatInvoiceReimburseService.WeChatInvoicereimbursegetinvoicebatchReq req =
                new WeChatInvoiceReimburseService.WeChatInvoicereimbursegetinvoicebatchReq();
        req.setItemList(new java.util.ArrayList<>());
        WeChatInvoiceReimburseService.WeChatInvoicereimbursegetinvoicebatchResp resp =
                service.invoicereimbursegetinvoicebatch(req);
        assertNotNull(resp);
    }
}
