package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopAftersaleOrderServiceTest extends TestBase {

    static WeChatShopAftersaleOrderService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopAftersaleOrderService.class);
    }

    @Test
    void getaftersaleorder() {
        WeChatShopAftersaleOrderService.WeChatGetaftersaleorderReq req =
                new WeChatShopAftersaleOrderService.WeChatGetaftersaleorderReq();
        req.setAfterSaleOrderId("test");
        WeChatShopAftersaleOrderService.WeChatGetaftersaleorderResp resp = service.getaftersaleorder(req);
        assertNotNull(resp);
    }

    @Test
    void acceptapply() {
        WeChatShopAftersaleOrderService.WeChatAcceptapplyReq req =
                new WeChatShopAftersaleOrderService.WeChatAcceptapplyReq();
        req.setAfterSaleOrderId("test");
        WeChatShopAftersaleOrderService.WeChatAcceptapplyResp resp = service.acceptapply(req);
        assertNotNull(resp);
    }

    @Test
    void acceptexchangereship() {
        WeChatShopAftersaleOrderService.WeChatAcceptexchangereshipReq req =
                new WeChatShopAftersaleOrderService.WeChatAcceptexchangereshipReq();
        req.setAfterSaleOrderId("test");
        req.setWaybillId("test");
        req.setDeliveryId("test");
        WeChatShopAftersaleOrderService.WeChatAcceptexchangereshipResp resp = service.acceptexchangereship(req);
        assertNotNull(resp);
    }

    @Test
    void applyvirtualtelnum() {
        WeChatShopAftersaleOrderService.WeChatApplyvirtualtelnumReq req =
                new WeChatShopAftersaleOrderService.WeChatApplyvirtualtelnumReq();
        req.setAfterSaleOrderId(0);
        WeChatShopAftersaleOrderService.WeChatApplyvirtualtelnumResp resp = service.applyvirtualtelnum(req);
        assertNotNull(resp);
    }

    @Test
    void genaftersaleorder() {
        WeChatShopAftersaleOrderService.WeChatGenaftersaleorderReq req =
                new WeChatShopAftersaleOrderService.WeChatGenaftersaleorderReq();
        req.setRequestId("test");
        req.setOrderId("test");
        req.setProductId("test");
        req.setSkuId("test");
        req.setCount(0);
        req.setReason("test");
        req.setType("image");
        WeChatShopAftersaleOrderService.WeChatGenaftersaleorderResp resp = service.genaftersaleorder(req);
        assertNotNull(resp);
    }

    @Test
    void getaftersalelist() {
        WeChatShopAftersaleOrderService.WeChatGetaftersalelistReq req =
                new WeChatShopAftersaleOrderService.WeChatGetaftersalelistReq();
        WeChatShopAftersaleOrderService.WeChatGetaftersalelistResp resp = service.getaftersalelist(req);
        assertNotNull(resp);
    }

    @Test
    void merchantupdateaftersale() {
        WeChatShopAftersaleOrderService.WeChatMerchantupdateaftersaleReq req =
                new WeChatShopAftersaleOrderService.WeChatMerchantupdateaftersaleReq();
        req.setAfterSaleOrderId("test");
        req.setType(0);
        req.setMerchantUpdateDesc("test");
        req.setUpdateReasonType(0);
        req.setMerchantUpdateType(0);
        req.setMediaIds(new java.util.ArrayList<>());
        req.setMediaFiles(new java.util.ArrayList<>());
        WeChatShopAftersaleOrderService.WeChatMerchantupdateaftersaleResp resp = service.merchantupdateaftersale(req);
        assertNotNull(resp);
    }

    @Test
    void getaftersalereason() {
        WeChatShopAftersaleOrderService.WeChatGetaftersalereasonResp resp = service.getaftersalereason();
        assertNotNull(resp);
    }

    @Test
    void rejectapply() {
        WeChatShopAftersaleOrderService.WeChatRejectapplyReq req =
                new WeChatShopAftersaleOrderService.WeChatRejectapplyReq();
        req.setAfterSaleOrderId("test");
        req.setRejectReasonType(0);
        WeChatShopAftersaleOrderService.WeChatRejectapplyResp resp = service.rejectapply(req);
        assertNotNull(resp);
    }

    @Test
    void rejectexchangereship() {
        WeChatShopAftersaleOrderService.WeChatRejectexchangereshipReq req =
                new WeChatShopAftersaleOrderService.WeChatRejectexchangereshipReq();
        req.setAfterSaleOrderId("test");
        WeChatShopAftersaleOrderService.WeChatRejectexchangereshipResp resp = service.rejectexchangereship(req);
        assertNotNull(resp);
    }

    @Test
    void getaftersalerejectreason() {
        WeChatShopAftersaleOrderService.WeChatGetaftersalerejectreasonResp resp = service.getaftersalerejectreason();
        assertNotNull(resp);
    }

    @Test
    void uploadrefundcertificate() {
        WeChatShopAftersaleOrderService.WeChatUploadrefundcertificateReq req =
                new WeChatShopAftersaleOrderService.WeChatUploadrefundcertificateReq();
        req.setAfterSaleOrderId("test");
        req.setRefundCertificates(new java.util.ArrayList<>());
        req.setDesc("test");
        WeChatShopAftersaleOrderService.WeChatUploadrefundcertificateResp resp = service.uploadrefundcertificate(req);
        assertNotNull(resp);
    }

    @Test
    void refundpricediff() {
        WeChatShopAftersaleOrderService.WeChatRefundpricediffReq req =
                new WeChatShopAftersaleOrderService.WeChatRefundpricediffReq();
        req.setRequestId("test");
        req.setOrderId("test");
        req.setProductId("test");
        req.setSkuId("test");
        req.setAmount(0);
        req.setReason("test");
        WeChatShopAftersaleOrderService.WeChatRefundpricediffResp resp = service.refundpricediff(req);
        assertNotNull(resp);
    }

    @Test
    void handlefastexchangereceipt() {
        WeChatShopAftersaleOrderService.WeChatHandlefastexchangereceiptReq req =
                new WeChatShopAftersaleOrderService.WeChatHandlefastexchangereceiptReq();
        req.setAfterSaleOrderId("test");
        req.setAct(0);
        WeChatShopAftersaleOrderService.WeChatHandlefastexchangereceiptResp resp =
                service.handlefastexchangereceipt(req);
        assertNotNull(resp);
    }

    @Test
    void mmecapiGetexchangeableskulist() {
        WeChatShopAftersaleOrderService.WeChatMmecapiGetexchangeableskulistReq req =
                new WeChatShopAftersaleOrderService.WeChatMmecapiGetexchangeableskulistReq();
        req.setOrderId("test");
        req.setProductId("test");
        req.setSkuId("test");
        WeChatShopAftersaleOrderService.WeChatMmecapiGetexchangeableskulistResp resp =
                service.mmecapiGetexchangeableskulist(req);
        assertNotNull(resp);
    }

    @Test
    void merchantreship() {
        WeChatShopAftersaleOrderService.WeChatMerchantreshipReq req =
                new WeChatShopAftersaleOrderService.WeChatMerchantreshipReq();
        req.setAfterSaleOrderId("test");
        req.setWaybillId("test");
        req.setDeliveryId("test");
        WeChatShopAftersaleOrderService.WeChatMerchantreshipResp resp = service.merchantreship(req);
        assertNotNull(resp);
    }

    @Test
    void merchantupdatereshipexpress() {
        WeChatShopAftersaleOrderService.WeChatMerchantupdatereshipexpressReq req =
                new WeChatShopAftersaleOrderService.WeChatMerchantupdatereshipexpressReq();
        req.setAfterSaleOrderId("test");
        req.setWaybillId("test");
        req.setDeliveryId("test");
        WeChatShopAftersaleOrderService.WeChatMerchantupdatereshipexpressResp resp =
                service.merchantupdatereshipexpress(req);
        assertNotNull(resp);
    }

    @Test
    void mmecapiGetaftersalereasonbyorder() {
        WeChatShopAftersaleOrderService.WeChatMmecapiGetaftersalereasonbyorderReq req =
                new WeChatShopAftersaleOrderService.WeChatMmecapiGetaftersalereasonbyorderReq();
        req.setOrderId("test");
        req.setSkuId("test");
        WeChatShopAftersaleOrderService.WeChatMmecapiGetaftersalereasonbyorderResp resp =
                service.mmecapiGetaftersalereasonbyorder(req);
        assertNotNull(resp);
    }
}
