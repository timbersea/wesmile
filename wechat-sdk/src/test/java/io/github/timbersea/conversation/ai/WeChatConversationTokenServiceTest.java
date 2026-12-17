package io.github.timbersea.conversation.ai;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatConversationTokenServiceTest extends TestBase {

    static WeChatConversationTokenService service;

    @BeforeAll
    public static void createService() {
        service = createService(WeChatConversationTokenService.class);
    }

    @Test
    void getAccessToken() {
        WeChatConversationTokenService.WeChatGetAccessTokenReq req =
                new WeChatConversationTokenService.WeChatGetAccessTokenReq();
        req.setAccount("test");
        WeChatConversationTokenService.WeChatGetAccessTokenResp resp = service.getAccessToken(headers(), req);
        assertNotNull(resp);
    }
}
