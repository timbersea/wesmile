package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMiniProgramBaseServiceTest extends TestBase {

    static WeChatShopMiniProgramBaseService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMiniProgramBaseService.class);
    }

    @Test
    void getdownloadurl() {
        WeChatShopMiniProgramBaseService.WeChatGetdownloadurlReq req =
                new WeChatShopMiniProgramBaseService.WeChatGetdownloadurlReq();
        req.setOpenid("oTestOpenid");
        req.setOrderId("test");
        WeChatShopMiniProgramBaseService.WeChatGetdownloadurlResp resp = service.getdownloadurl(req);
        assertNotNull(resp);
    }

    @Test
    void uploadec() {
        WeChatShopMiniProgramBaseService.WeChatUploadecReq req =
                new WeChatShopMiniProgramBaseService.WeChatUploadecReq();
        req.setOpenid("oTestOpenid");
        WeChatShopMiniProgramBaseService.WeChatUploadecResp resp = service.uploadec(0, "oTestOpenid", req);
        assertNotNull(resp);
    }
}
