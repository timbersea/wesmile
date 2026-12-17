package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopBrandQualificationServiceTest extends TestBase {

    static WeChatShopBrandQualificationService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopBrandQualificationService.class);
    }

    @Test
    void addbrandlogic() {
        WeChatShopBrandQualificationService.WeChatAddbrandlogicReq req =
                new WeChatShopBrandQualificationService.WeChatAddbrandlogicReq();
        req.setBrand(new WeChatShopBrandQualificationService.WeChatAddbrandlogicReqBrand());
        WeChatShopBrandQualificationService.WeChatAddbrandlogicResp resp = service.addbrandlogic(req);
        assertNotNull(resp);
    }

    @Test
    void getallbrandslogic() {
        WeChatShopBrandQualificationService.WeChatGetallbrandslogicReq req =
                new WeChatShopBrandQualificationService.WeChatGetallbrandslogicReq();
        req.setPageSize(5);
        WeChatShopBrandQualificationService.WeChatGetallbrandslogicResp resp = service.getallbrandslogic(req);
        assertNotNull(resp);
    }

    @Test
    void cancelauditbrandlogic() {
        WeChatShopBrandQualificationService.WeChatCancelauditbrandlogicReq req =
                new WeChatShopBrandQualificationService.WeChatCancelauditbrandlogicReq();
        req.setBrandId("10000000");
        req.setAuditId("12345566");
        WeChatShopBrandQualificationService.WeChatCancelauditbrandlogicResp resp = service.cancelauditbrandlogic(req);
        assertNotNull(resp);
    }

    @Test
    void deletebrandlogic() {
        WeChatShopBrandQualificationService.WeChatDeletebrandlogicReq req =
                new WeChatShopBrandQualificationService.WeChatDeletebrandlogicReq();
        req.setBrandId("10000000");
        WeChatShopBrandQualificationService.WeChatDeletebrandlogicResp resp = service.deletebrandlogic(req);
        assertNotNull(resp);
    }

    @Test
    void getbrandlogic() {
        WeChatShopBrandQualificationService.WeChatGetbrandlogicReq req =
                new WeChatShopBrandQualificationService.WeChatGetbrandlogicReq();
        req.setBrandId("10000531");
        WeChatShopBrandQualificationService.WeChatGetbrandlogicResp resp = service.getbrandlogic(req);
        assertNotNull(resp);
    }

    @Test
    void getbrandlistlogic() {
        WeChatShopBrandQualificationService.WeChatGetbrandlistlogicReq req =
                new WeChatShopBrandQualificationService.WeChatGetbrandlistlogicReq();
        req.setPageSize(10);
        WeChatShopBrandQualificationService.WeChatGetbrandlistlogicResp resp = service.getbrandlistlogic(req);
        assertNotNull(resp);
    }

    @Test
    void updatebrandlogic() {
        WeChatShopBrandQualificationService.WeChatUpdatebrandlogicReq req =
                new WeChatShopBrandQualificationService.WeChatUpdatebrandlogicReq();
        req.setBrand(new WeChatShopBrandQualificationService.WeChatUpdatebrandlogicReqBrand());
        WeChatShopBrandQualificationService.WeChatUpdatebrandlogicResp resp = service.updatebrandlogic(req);
        assertNotNull(resp);
    }

    @Test
    void getvalidbrandlistlogic() {
        WeChatShopBrandQualificationService.WeChatGetvalidbrandlistlogicReq req =
                new WeChatShopBrandQualificationService.WeChatGetvalidbrandlistlogicReq();
        req.setPageSize(10);
        WeChatShopBrandQualificationService.WeChatGetvalidbrandlistlogicResp resp = service.getvalidbrandlistlogic(req);
        assertNotNull(resp);
    }
}
