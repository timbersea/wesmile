package io.github.timbersea;

import io.github.timbersea.official.account.WeChatAutoReplyService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAutoReplyServiceTest extends TestBase {

    static WeChatAutoReplyService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAutoReplyService.class);
    }

    @Test
    void getCurrentAutoreplyInfo() {
        WeChatAutoReplyService.WeChatGetCurrentAutoreplyInfoResp resp = service.getCurrentAutoreplyInfo();
        assertNotNull(resp);
    }
}
