package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopStoreServiceTest extends TestBase {

    static WeChatShopStoreService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopStoreService.class);
    }

    @Test
    void mmecapiBasicinfo() {
        WeChatShopStoreService.WeChatMmecapiBasicinfoResp resp = service.mmecapiBasicinfo();
        assertNotNull(resp);
    }

    @Test
    void getshoph5url() {
        WeChatShopStoreService.WeChatGetshoph5urlReq req = new WeChatShopStoreService.WeChatGetshoph5urlReq();
        WeChatShopStoreService.WeChatGetshoph5urlResp resp = service.getshoph5url(req);
        assertNotNull(resp);
    }

    @Test
    void getshopqrcode() {
        WeChatShopStoreService.WeChatGetshopqrcodeReq req = new WeChatShopStoreService.WeChatGetshopqrcodeReq();
        req.setQrcodeType(1);
        WeChatShopStoreService.WeChatGetshopqrcodeResp resp = service.getshopqrcode(req);
        assertNotNull(resp);
    }

    @Test
    void getshoptaglink() {
        WeChatShopStoreService.WeChatGetshoptaglinkReq req = new WeChatShopStoreService.WeChatGetshoptaglinkReq();
        WeChatShopStoreService.WeChatGetshoptaglinkResp resp = service.getshoptaglink(req);
        assertNotNull(resp);
    }
}
