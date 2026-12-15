package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopDisputeServiceTest extends TestBase {

    static WeChatShopDisputeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopDisputeService.class);
    }

    @Test
    void addcomplaintmaterial() {
        WeChatShopDisputeService.WeChatAddcomplaintmaterialReq req =
                new WeChatShopDisputeService.WeChatAddcomplaintmaterialReq();
        req.setComplaintId("test");
        req.setContent("test");
        WeChatShopDisputeService.WeChatAddcomplaintmaterialResp resp = service.addcomplaintmaterial(req);
        assertNotNull(resp);
    }

    @Test
    void addcomplaintproof() {
        WeChatShopDisputeService.WeChatAddcomplaintproofReq req =
                new WeChatShopDisputeService.WeChatAddcomplaintproofReq();
        req.setComplaintId("test");
        req.setContent("test");
        WeChatShopDisputeService.WeChatAddcomplaintproofResp resp = service.addcomplaintproof(req);
        assertNotNull(resp);
    }

    @Test
    void getcomplaintorder() {
        WeChatShopDisputeService.WeChatGetcomplaintorderReq req =
                new WeChatShopDisputeService.WeChatGetcomplaintorderReq();
        req.setComplaintId("test");
        WeChatShopDisputeService.WeChatGetcomplaintorderResp resp = service.getcomplaintorder(req);
        assertNotNull(resp);
    }

    @Test
    void mmecapiSyncworkorder() {
        WeChatShopDisputeService.WeChatMmecapiSyncworkorderReq req =
                new WeChatShopDisputeService.WeChatMmecapiSyncworkorderReq();
        req.setComplaintId("test");
        req.setWorkOrderInfo(new WeChatShopDisputeService.WeChatMmecapiSyncworkorderReqWorkOrderInfo());
        WeChatShopDisputeService.WeChatMmecapiSyncworkorderResp resp = service.mmecapiSyncworkorder(req);
        assertNotNull(resp);
    }
}
