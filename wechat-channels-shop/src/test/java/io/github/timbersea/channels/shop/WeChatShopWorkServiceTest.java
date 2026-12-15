package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopWorkServiceTest extends TestBase {

    static WeChatShopWorkService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopWorkService.class);
    }

    @Test
    void shopGetWecomOpenid() {
        WeChatShopWorkService.WeChatShopGetWecomOpenidReq req = new WeChatShopWorkService.WeChatShopGetWecomOpenidReq();
        req.setCorpId("test");
        WeChatShopWorkService.WeChatShopGetWecomOpenidResp resp = service.shopGetWecomOpenid(req);
        assertNotNull(resp);
    }
}
