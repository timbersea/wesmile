package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopAlliancePromoterServiceTest extends TestBase {

    static WeChatShopAlliancePromoterService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopAlliancePromoterService.class);
    }

    @Test
    void getpromoter() {
        WeChatShopAlliancePromoterService.WeChatGetpromoterReq req =
                new WeChatShopAlliancePromoterService.WeChatGetpromoterReq();
        WeChatShopAlliancePromoterService.WeChatGetpromoterResp resp = service.getpromoter(req);
        assertNotNull(resp);
    }

    @Test
    void getpromoterlist() {
        WeChatShopAlliancePromoterService.WeChatGetpromoterlistReq req =
                new WeChatShopAlliancePromoterService.WeChatGetpromoterlistReq();
        req.setPageSize(10);
        WeChatShopAlliancePromoterService.WeChatGetpromoterlistResp resp = service.getpromoterlist(req);
        assertNotNull(resp);
    }

    @Test
    void gettalentproductdata() {
        WeChatShopAlliancePromoterService.WeChatGettalentproductdataReq req =
                new WeChatShopAlliancePromoterService.WeChatGettalentproductdataReq();
        req.setGetDataType(1);
        req.setPageIndex(1);
        req.setPageSize(10);
        req.setTalentAppid("wxaaaaaa");
        WeChatShopAlliancePromoterService.WeChatGettalentproductdataResp resp = service.gettalentproductdata(req);
        assertNotNull(resp);
    }

    @Test
    void updatetalent() {
        WeChatShopAlliancePromoterService.WeChatUpdatetalentReq req =
                new WeChatShopAlliancePromoterService.WeChatUpdatetalentReq();
        req.setTalentAppid("wxaaaaaa");
        req.setUpdTalentType(1);
        WeChatShopAlliancePromoterService.WeChatUpdatetalentResp resp = service.updatetalent(req);
        assertNotNull(resp);
    }
}
