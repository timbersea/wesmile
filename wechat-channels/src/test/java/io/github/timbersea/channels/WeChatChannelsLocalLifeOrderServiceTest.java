package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeOrderServiceTest extends TestBase {

    static WeChatChannelsLocalLifeOrderService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeOrderService.class);
    }

    @Test
    void getorder() {
        WeChatChannelsLocalLifeOrderService.WeChatGetorderReq req =
                new WeChatChannelsLocalLifeOrderService.WeChatGetorderReq();
        req.setOrderId("3700000000000000001");
        WeChatChannelsLocalLifeOrderService.WeChatGetorderResp resp = service.getorder(req);
        assertNotNull(resp);
    }
}
