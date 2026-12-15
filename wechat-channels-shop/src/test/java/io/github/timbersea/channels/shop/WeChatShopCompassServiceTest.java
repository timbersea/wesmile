package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopCompassServiceTest extends TestBase {

    static WeChatShopCompassService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopCompassService.class);
    }

    @Test
    void getshopfinderauthorizationlist() {
        WeChatShopCompassService.WeChatGetshopfinderauthorizationlistResp resp =
                service.getshopfinderauthorizationlist();
        assertNotNull(resp);
    }

    @Test
    void getshopfinderlist() {
        WeChatShopCompassService.WeChatGetshopfinderlistReq req =
                new WeChatShopCompassService.WeChatGetshopfinderlistReq();
        req.setDs("20240520");
        WeChatShopCompassService.WeChatGetshopfinderlistResp resp = service.getshopfinderlist(req);
        assertNotNull(resp);
    }

    @Test
    void getshopfinderoverall() {
        WeChatShopCompassService.WeChatGetshopfinderoverallReq req =
                new WeChatShopCompassService.WeChatGetshopfinderoverallReq();
        req.setDs("test");
        WeChatShopCompassService.WeChatGetshopfinderoverallResp resp = service.getshopfinderoverall(req);
        assertNotNull(resp);
    }

    @Test
    void getshopfinderproductlist() {
        WeChatShopCompassService.WeChatGetshopfinderproductlistReq req =
                new WeChatShopCompassService.WeChatGetshopfinderproductlistReq();
        req.setDs("test");
        WeChatShopCompassService.WeChatGetshopfinderproductlistResp resp = service.getshopfinderproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void getshopfinderproductoverall() {
        WeChatShopCompassService.WeChatGetshopfinderproductoverallReq req =
                new WeChatShopCompassService.WeChatGetshopfinderproductoverallReq();
        req.setDs("20240520");
        WeChatShopCompassService.WeChatGetshopfinderproductoverallResp resp = service.getshopfinderproductoverall(req);
        assertNotNull(resp);
    }

    @Test
    void getshoplivelist() {
        WeChatShopCompassService.WeChatGetshoplivelistReq req = new WeChatShopCompassService.WeChatGetshoplivelistReq();
        req.setDs("20240520");
        req.setFinderId("sphCYiuJfqc5xm6");
        WeChatShopCompassService.WeChatGetshoplivelistResp resp = service.getshoplivelist(req);
        assertNotNull(resp);
    }

    @Test
    void getshopoverall() {
        WeChatShopCompassService.WeChatGetshopoverallReq req = new WeChatShopCompassService.WeChatGetshopoverallReq();
        req.setDs("20240520");
        WeChatShopCompassService.WeChatGetshopoverallResp resp = service.getshopoverall(req);
        assertNotNull(resp);
    }

    @Test
    void getshopproductdata() {
        WeChatShopCompassService.WeChatGetshopproductdataReq req =
                new WeChatShopCompassService.WeChatGetshopproductdataReq();
        req.setDs("20240520");
        req.setProductId(0);
        WeChatShopCompassService.WeChatGetshopproductdataResp resp = service.getshopproductdata(req);
        assertNotNull(resp);
    }

    @Test
    void getshopproductlist() {
        WeChatShopCompassService.WeChatGetshopproductlistReq req =
                new WeChatShopCompassService.WeChatGetshopproductlistReq();
        req.setDs("test");
        WeChatShopCompassService.WeChatGetshopproductlistResp resp = service.getshopproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void getshopsaleprofiledata() {
        WeChatShopCompassService.WeChatGetshopsaleprofiledataReq req =
                new WeChatShopCompassService.WeChatGetshopsaleprofiledataReq();
        req.setDs("20240520");
        req.setType(1);
        WeChatShopCompassService.WeChatGetshopsaleprofiledataResp resp = service.getshopsaleprofiledata(req);
        assertNotNull(resp);
    }
}
