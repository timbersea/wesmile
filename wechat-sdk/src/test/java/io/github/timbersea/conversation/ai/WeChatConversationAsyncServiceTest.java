package io.github.timbersea.conversation.ai;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatConversationAsyncServiceTest extends TestBase {

    static WeChatConversationAsyncService service;

    @BeforeAll
    public static void createService() {
        service = createService(WeChatConversationAsyncService.class);
    }

    @Test
    void fetch() {
        WeChatConversationAsyncService.WeChatFetchReq req = new WeChatConversationAsyncService.WeChatFetchReq();
        req.setTaskId("fad7576d7562429d9c5d8568dc35a41b");
        WeChatConversationAsyncService.WeChatFetchResp resp = service.fetch(headers(), req);
        assertNotNull(resp);
    }
}
