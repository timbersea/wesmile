package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeAftersaleServiceTest extends TestBase {

    static WeChatChannelsLocalLifeAftersaleService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeAftersaleService.class);
    }

    @Test
    void getaftersaleorder() {
        WeChatChannelsLocalLifeAftersaleService.WeChatGetaftersaleorderReq req =
                new WeChatChannelsLocalLifeAftersaleService.WeChatGetaftersaleorderReq();
        req.setAfterSaleOrderId("test");
        WeChatChannelsLocalLifeAftersaleService.WeChatGetaftersaleorderResp resp = service.getaftersaleorder(req);
        assertNotNull(resp);
    }
}
