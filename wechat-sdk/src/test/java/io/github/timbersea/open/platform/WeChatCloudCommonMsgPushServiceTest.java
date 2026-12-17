package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonMsgPushServiceTest extends TestBase {

    static WeChatCloudCommonMsgPushService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonMsgPushService.class);
    }

    @Test
    void setCallBackConfig() {
        WeChatCloudCommonMsgPushService.WeChatSetCallBackConfigReq req =
                new WeChatCloudCommonMsgPushService.WeChatSetCallBackConfigReq();
        req.setContainerConfig(new WeChatCloudCommonMsgPushService.WeChatSetCallBackConfigReqContainerConfig());
        WeChatCloudCommonMsgPushService.WeChatSetCallBackConfigResp resp = service.setCallBackConfig(req);
        assertNotNull(resp);
    }

    @Test
    void getCallBackConfig() {
        WeChatCloudCommonMsgPushService.WeChatGetCallBackConfigResp resp = service.getCallBackConfig();
        assertNotNull(resp);
    }
}
