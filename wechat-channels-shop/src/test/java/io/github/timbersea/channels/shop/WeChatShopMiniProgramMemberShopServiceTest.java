package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMiniProgramMemberShopServiceTest extends TestBase {

    static WeChatShopMiniProgramMemberShopService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMiniProgramMemberShopService.class);
    }

    @Test
    void v3Getwxainfo() {
        WeChatShopMiniProgramMemberShopService.WeChatV3GetwxainfoResp resp = service.v3Getwxainfo();
        assertNotNull(resp);
    }
}
