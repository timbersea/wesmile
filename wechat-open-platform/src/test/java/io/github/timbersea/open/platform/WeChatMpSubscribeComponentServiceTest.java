package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpSubscribeComponentServiceTest extends TestBase {

    static WeChatMpSubscribeComponentService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpSubscribeComponentService.class);
    }

    @Test
    void getShowItem() {
        WeChatMpSubscribeComponentService.WeChatGetShowItemResp resp = service.getShowItem();
        assertNotNull(resp);
    }

    @Test
    void getLinkForShow() {
        WeChatMpSubscribeComponentService.WeChatGetLinkForShowResp resp = service.getLinkForShow(0, 0);
        assertNotNull(resp);
    }

    @Test
    void setShowItem() {
        WeChatMpSubscribeComponentService.WeChatSetShowItemReq req =
                new WeChatMpSubscribeComponentService.WeChatSetShowItemReq();
        req.setWxaSubscribeBizFlag(0);
        WeChatMpSubscribeComponentService.WeChatSetShowItemResp resp = service.setShowItem(req);
        assertNotNull(resp);
    }
}
