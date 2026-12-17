package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpLogisticsServiceTest extends TestBase {

    static WeChatMpLogisticsService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpLogisticsService.class);
    }

    @Test
    void applyMsgPlugin() {
        WeChatMpLogisticsService.WeChatApplyMsgPluginResp resp = service.applyMsgPlugin();
        assertNotNull(resp);
    }

    @Test
    void applyReturnPlugin() {
        WeChatMpLogisticsService.WeChatApplyReturnPluginResp resp = service.applyReturnPlugin();
        assertNotNull(resp);
    }

    @Test
    void applyQueryPlugin() {
        WeChatMpLogisticsService.WeChatApplyQueryPluginResp resp = service.applyQueryPlugin();
        assertNotNull(resp);
    }
}
