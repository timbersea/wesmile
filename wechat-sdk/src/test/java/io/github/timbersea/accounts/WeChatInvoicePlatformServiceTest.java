package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatInvoicePlatformService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatInvoicePlatformServiceTest extends TestBase {

    static WeChatInvoicePlatformService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatInvoicePlatformService.class);
    }

    @Test
    void setinvoiceurl() {
        WeChatInvoicePlatformService.WeChatSetinvoiceurlResp resp = service.setinvoiceurl();
        assertNotNull(resp);
    }

    @Test
    void invoiceplatformgetpdf() {
        WeChatInvoicePlatformService.WeChatInvoiceplatformgetpdfReq req =
                new WeChatInvoicePlatformService.WeChatInvoiceplatformgetpdfReq();
        req.setAction("all");
        req.setSMediaId("test");
        WeChatInvoicePlatformService.WeChatInvoiceplatformgetpdfResp resp = service.invoiceplatformgetpdf(req);
        assertNotNull(resp);
    }

    @Test
    void invoicekpupdatainvoicestatus() {
        WeChatInvoicePlatformService.WeChatInvoicekpupdatainvoicestatusReq req =
                new WeChatInvoicePlatformService.WeChatInvoicekpupdatainvoicestatusReq();
        req.setCardId("test");
        req.setCode("test");
        req.setReimburseStatus("test");
        WeChatInvoicePlatformService.WeChatInvoicekpupdatainvoicestatusResp resp =
                service.invoicekpupdatainvoicestatus(req);
        assertNotNull(resp);
    }

    @Test
    void invoiceplatformsetpdf() {
        WeChatInvoicePlatformService.WeChatInvoiceplatformsetpdfReq req =
                new WeChatInvoicePlatformService.WeChatInvoiceplatformsetpdfReq();
        req.setPdf("test");
        WeChatInvoicePlatformService.WeChatInvoiceplatformsetpdfResp resp = service.invoiceplatformsetpdf(req);
        assertNotNull(resp);
    }

    @Test
    void invoiceplatformcreatecard() {
        WeChatInvoicePlatformService.WeChatInvoiceplatformcreatecardReq req =
                new WeChatInvoicePlatformService.WeChatInvoiceplatformcreatecardReq();
        req.setInvoiceInfo(new WeChatInvoicePlatformService.WeChatInvoiceplatformcreatecardReqInvoiceInfo());
        WeChatInvoicePlatformService.WeChatInvoiceplatformcreatecardResp resp = service.invoiceplatformcreatecard(req);
        assertNotNull(resp);
    }

    @Test
    void insertinvoice() {
        WeChatInvoicePlatformService.WeChatInsertinvoiceReq req =
                new WeChatInvoicePlatformService.WeChatInsertinvoiceReq();
        req.setOrderId("test");
        req.setCardId("test");
        req.setAppid(appid);
        req.setCardExt(new WeChatInvoicePlatformService.WeChatInsertinvoiceReqCardExt());
        WeChatInvoicePlatformService.WeChatInsertinvoiceResp resp = service.insertinvoice(req);
        assertNotNull(resp);
    }
}
