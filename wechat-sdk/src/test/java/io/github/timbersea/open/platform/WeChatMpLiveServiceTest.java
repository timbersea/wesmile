package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpLiveServiceTest extends TestBase {

    static WeChatMpLiveService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpLiveService.class);
    }

    @Test
    void applyLivelnfo() {
        WeChatMpLiveService.WeChatApplyLivelnfoReq req = new WeChatMpLiveService.WeChatApplyLivelnfoReq();
        req.setAction("all");
        WeChatMpLiveService.WeChatApplyLivelnfoResp resp = service.applyLivelnfo(req);
        assertNotNull(resp);
    }
}
