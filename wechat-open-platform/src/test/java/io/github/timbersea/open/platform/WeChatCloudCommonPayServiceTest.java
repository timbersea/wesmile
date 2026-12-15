package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonPayServiceTest extends TestBase {

    static WeChatCloudCommonPayService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonPayService.class);
    }

    @Test
    void getWechatPayList() {
        WeChatCloudCommonPayService.WeChatGetWechatPayListResp resp = service.getWechatPayList();
        assertNotNull(resp);
    }

    @Test
    void getWechatPayAuth() {
        WeChatCloudCommonPayService.WeChatGetWechatPayAuthReq req =
                new WeChatCloudCommonPayService.WeChatGetWechatPayAuthReq();
        req.setAction("all");
        req.setMerchantCode("test");
        WeChatCloudCommonPayService.WeChatGetWechatPayAuthResp resp = service.getWechatPayAuth(req);
        assertNotNull(resp);
    }
}
