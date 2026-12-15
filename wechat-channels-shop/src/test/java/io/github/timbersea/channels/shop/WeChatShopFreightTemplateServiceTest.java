package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopFreightTemplateServiceTest extends TestBase {

    static WeChatShopFreightTemplateService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopFreightTemplateService.class);
    }

    @Test
    void addfreighttemplate() {
        WeChatShopFreightTemplateService.WeChatAddfreighttemplateReq req =
                new WeChatShopFreightTemplateService.WeChatAddfreighttemplateReq();
        req.setFreightTemplate(new WeChatShopFreightTemplateService.WeChatAddfreighttemplateReqFreightTemplate());
        WeChatShopFreightTemplateService.WeChatAddfreighttemplateResp resp = service.addfreighttemplate(req);
        assertNotNull(resp);
    }

    @Test
    void getfreighttemplatedetail() {
        WeChatShopFreightTemplateService.WeChatGetfreighttemplatedetailReq req =
                new WeChatShopFreightTemplateService.WeChatGetfreighttemplatedetailReq();
        req.setTemplateId("38983386001");
        WeChatShopFreightTemplateService.WeChatGetfreighttemplatedetailResp resp =
                service.getfreighttemplatedetail(req);
        assertNotNull(resp);
    }

    @Test
    void getfreighttemplatelist() {
        WeChatShopFreightTemplateService.WeChatGetfreighttemplatelistReq req =
                new WeChatShopFreightTemplateService.WeChatGetfreighttemplatelistReq();
        req.setOffset(0);
        req.setLimit(10);
        WeChatShopFreightTemplateService.WeChatGetfreighttemplatelistResp resp = service.getfreighttemplatelist(req);
        assertNotNull(resp);
    }

    @Test
    void updatefreighttemplate() {
        WeChatShopFreightTemplateService.WeChatUpdatefreighttemplateReq req =
                new WeChatShopFreightTemplateService.WeChatUpdatefreighttemplateReq();
        req.setFreightTemplate(new WeChatShopFreightTemplateService.WeChatUpdatefreighttemplateReqFreightTemplate());
        WeChatShopFreightTemplateService.WeChatUpdatefreighttemplateResp resp = service.updatefreighttemplate(req);
        assertNotNull(resp);
    }
}
