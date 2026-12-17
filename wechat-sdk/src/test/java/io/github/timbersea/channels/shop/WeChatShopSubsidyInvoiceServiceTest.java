package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopSubsidyInvoiceServiceTest extends TestBase {

    static WeChatShopSubsidyInvoiceService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopSubsidyInvoiceService.class);
    }

    @Test
    void queryInvoicingInfo() {
        WeChatShopSubsidyInvoiceService.WeChatQueryInvoicingInfoReq req =
                new WeChatShopSubsidyInvoiceService.WeChatQueryInvoicingInfoReq();
        req.setOrderId("test");
        WeChatShopSubsidyInvoiceService.WeChatQueryInvoicingInfoResp resp = service.queryInvoicingInfo(req);
        assertNotNull(resp);
    }

    @Test
    void uploadInvoiceInfo() {
        WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceInfoReq req =
                new WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceInfoReq();
        req.setOrderId("test");
        req.setInvoiceNo("test");
        req.setInvoiceDate("test");
        req.setInvoiceMediaId("test");
        req.setInvoiceType("test");
        req.setInvoiceTotalAmount(0);
        req.setInvoiceTaxAmount(0);
        req.setSalesEnterpriseName("test");
        req.setTaxPayer("test");
        req.setNum(0);
        req.setServiceName("test");
        req.setRemark("test");
        req.setInvoiceGoodsModel("test");
        WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceInfoResp resp = service.uploadInvoiceInfo(req);
        assertNotNull(resp);
    }

    @Test
    void uploadInvoiceFile() {
        WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceFileReq req =
                new WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceFileReq();
        req.setFileLink("test");
        WeChatShopSubsidyInvoiceService.WeChatUploadInvoiceFileResp resp = service.uploadInvoiceFile(req);
        assertNotNull(resp);
    }
}
