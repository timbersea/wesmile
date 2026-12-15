package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopElectronicWaybillServiceTest extends TestBase {

    static WeChatShopElectronicWaybillService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopElectronicWaybillService.class);
    }

    @Test
    void ewaybillGetTemplateConfig() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGetTemplateConfigResp resp =
                service.ewaybillGetTemplateConfig();
        assertNotNull(resp);
    }

    @Test
    void ewaybillCreatetemplate() {
        WeChatShopElectronicWaybillService.WeChatEwaybillCreatetemplateReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillCreatetemplateReq();
        req.setDeliveryId("test");
        req.setInfo(new WeChatShopElectronicWaybillService.WeChatEwaybillCreatetemplateReqInfo());
        WeChatShopElectronicWaybillService.WeChatEwaybillCreatetemplateResp resp = service.ewaybillCreatetemplate(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillDeltemplate() {
        WeChatShopElectronicWaybillService.WeChatEwaybillDeltemplateReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillDeltemplateReq();
        req.setDeliveryId("test");
        req.setTemplateId("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillDeltemplateResp resp = service.ewaybillDeltemplate(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillUpdatetemplate() {
        WeChatShopElectronicWaybillService.WeChatEwaybillUpdatetemplateReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillUpdatetemplateReq();
        req.setDeliveryId("test");
        req.setInfo(new WeChatShopElectronicWaybillService.WeChatEwaybillUpdatetemplateReqInfo());
        WeChatShopElectronicWaybillService.WeChatEwaybillUpdatetemplateResp resp = service.ewaybillUpdatetemplate(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillGettemplate() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGettemplateReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillGettemplateReq();
        WeChatShopElectronicWaybillService.WeChatEwaybillGettemplateResp resp = service.ewaybillGettemplate(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillGettemplatebyid() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGettemplatebyidReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillGettemplatebyidReq();
        req.setDeliveryId("test");
        req.setTemplateId("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillGettemplatebyidResp resp =
                service.ewaybillGettemplatebyid(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillGetacct() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGetacctReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillGetacctReq();
        req.setNeedBalance(false);
        req.setLimit(0);
        WeChatShopElectronicWaybillService.WeChatEwaybillGetacctResp resp = service.ewaybillGetacct(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillGetdeliverylist() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGetdeliverylistReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillGetdeliverylistReq();
        WeChatShopElectronicWaybillService.WeChatEwaybillGetdeliverylistResp resp =
                service.ewaybillGetdeliverylist(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillPrecreateorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillPrecreateorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillPrecreateorderReq();
        req.setDeliveryId("test");
        req.setEwaybillAcctId("test");
        req.setSender(new WeChatShopElectronicWaybillService.WeChatEwaybillPrecreateorderReqSender());
        req.setReceiver(new WeChatShopElectronicWaybillService.WeChatEwaybillPrecreateorderReqReceiver());
        req.setEcOrderList(new java.util.ArrayList<>());
        req.setShopId("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillPrecreateorderResp resp = service.ewaybillPrecreateorder(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillCreateorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillCreateorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillCreateorderReq();
        req.setEwaybillOrderId("test");
        req.setDeliveryId("test");
        req.setEwaybillAcctId("test");
        req.setSender(new WeChatShopElectronicWaybillService.WeChatEwaybillCreateorderReqSender());
        req.setReceiver(new WeChatShopElectronicWaybillService.WeChatEwaybillCreateorderReqReceiver());
        req.setEcOrderList(new java.util.ArrayList<>());
        req.setShopId("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillCreateorderResp resp = service.ewaybillCreateorder(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillAddsuborder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillAddsuborderResp resp = service.ewaybillAddsuborder();
        assertNotNull(resp);
    }

    @Test
    void ewaybillCancelorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillCancelorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillCancelorderReq();
        req.setEwaybillOrderId("test");
        req.setDeliveryId("test");
        req.setWaybillId("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillCancelorderResp resp = service.ewaybillCancelorder(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillGetorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillGetorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillGetorderReq();
        req.setEwaybillOrderId("11111");
        WeChatShopElectronicWaybillService.WeChatEwaybillGetorderResp resp = service.ewaybillGetorder(req);
        assertNotNull(resp);
    }

    @Test
    void getPrintContentSupplier() {
        WeChatShopElectronicWaybillService.WeChatGetPrintContentSupplierReq req =
                new WeChatShopElectronicWaybillService.WeChatGetPrintContentSupplierReq();
        req.setEwaybillOrderId("test");
        req.setTemplateId("test");
        WeChatShopElectronicWaybillService.WeChatGetPrintContentSupplierResp resp =
                service.getPrintContentSupplier(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillPrintorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillPrintorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillPrintorderReq();
        req.setEwaybillOrderId("test");
        req.setDeliveryId("test");
        req.setWaybillId("test");
        req.setRePrint(0);
        WeChatShopElectronicWaybillService.WeChatEwaybillPrintorderResp resp = service.ewaybillPrintorder(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillBatchprintorder() {
        WeChatShopElectronicWaybillService.WeChatEwaybillBatchprintorderReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillBatchprintorderReq();
        req.setReqList(new java.util.ArrayList<>());
        WeChatShopElectronicWaybillService.WeChatEwaybillBatchprintorderResp resp =
                service.ewaybillBatchprintorder(req);
        assertNotNull(resp);
    }

    @Test
    void getserviceresult() {
        WeChatShopElectronicWaybillService.WeChatGetserviceresultReq req =
                new WeChatShopElectronicWaybillService.WeChatGetserviceresultReq();
        req.setWaybillId("test");
        WeChatShopElectronicWaybillService.WeChatGetserviceresultResp resp = service.getserviceresult(req);
        assertNotNull(resp);
    }

    @Test
    void ewaybillUpdateCollectionInfo() {
        WeChatShopElectronicWaybillService.WeChatEwaybillUpdateCollectionInfoReq req =
                new WeChatShopElectronicWaybillService.WeChatEwaybillUpdateCollectionInfoReq();
        req.setWaybillId("test");
        req.setOrderId(0);
        req.setSnCode("test");
        WeChatShopElectronicWaybillService.WeChatEwaybillUpdateCollectionInfoResp resp =
                service.ewaybillUpdateCollectionInfo(req);
        assertNotNull(resp);
    }
}
