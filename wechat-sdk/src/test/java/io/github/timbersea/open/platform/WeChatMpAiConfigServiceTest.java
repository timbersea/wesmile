package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpAiConfigServiceTest extends TestBase {

    static WeChatMpAiConfigService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpAiConfigService.class);
    }

    @Test
    void setAiAgentConfig() {
        WeChatMpAiConfigService.WeChatSetAiAgentConfigReq req = new WeChatMpAiConfigService.WeChatSetAiAgentConfigReq();
        WeChatMpAiConfigService.WeChatSetAiAgentConfigResp resp = service.setAiAgentConfig(req);
        assertNotNull(resp);
    }

    @Test
    void getAiAgentConfig() {
        WeChatMpAiConfigService.WeChatGetAiAgentConfigResp resp = service.getAiAgentConfig();
        assertNotNull(resp);
    }
}
