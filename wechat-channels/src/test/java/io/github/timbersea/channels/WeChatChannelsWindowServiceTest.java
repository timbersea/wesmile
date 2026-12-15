package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsWindowServiceTest extends TestBase {

    static WeChatChannelsWindowService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsWindowService.class);
    }

    @Test
    void addwindowproduct() {
        WeChatChannelsWindowService.WeChatAddwindowproductReq req =
                new WeChatChannelsWindowService.WeChatAddwindowproductReq();
        req.setProductId(0);
        req.setAppid(appid);
        WeChatChannelsWindowService.WeChatAddwindowproductResp resp = service.addwindowproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getwindowproduct() {
        WeChatChannelsWindowService.WeChatGetwindowproductReq req =
                new WeChatChannelsWindowService.WeChatGetwindowproductReq();
        req.setProductId("test");
        req.setAppid(appid);
        WeChatChannelsWindowService.WeChatGetwindowproductResp resp = service.getwindowproduct(req);
        assertNotNull(resp);
    }

    @Test
    void getwindowproductlist() {
        WeChatChannelsWindowService.WeChatGetwindowproductlistReq req =
                new WeChatChannelsWindowService.WeChatGetwindowproductlistReq();
        req.setPageSize(0);
        WeChatChannelsWindowService.WeChatGetwindowproductlistResp resp = service.getwindowproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void offwindowproduct() {
        WeChatChannelsWindowService.WeChatOffwindowproductReq req =
                new WeChatChannelsWindowService.WeChatOffwindowproductReq();
        req.setProductId("test");
        req.setAppid(appid);
        WeChatChannelsWindowService.WeChatOffwindowproductResp resp = service.offwindowproduct(req);
        assertNotNull(resp);
    }
}
