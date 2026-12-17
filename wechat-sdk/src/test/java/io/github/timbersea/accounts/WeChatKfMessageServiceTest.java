package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatKfMessageService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatKfMessageServiceTest extends TestBase {

    static WeChatKfMessageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatKfMessageService.class);
    }

    @Test
    void getMsgList() {
        WeChatKfMessageService.WeChatGetMsgListResp resp = service.getMsgList();
        assertNotNull(resp);
    }

    @Test
    void typing() {
        WeChatKfMessageService.WeChatTypingReq req = new WeChatKfMessageService.WeChatTypingReq();
        req.setTouser("test");
        req.setCommand("test");
        WeChatKfMessageService.WeChatTypingResp resp = service.typing(req);
        assertNotNull(resp);
    }

    @Test
    void sendCustomMessage() {
        WeChatKfMessageService.WeChatSendCustomMessageReq req = new WeChatKfMessageService.WeChatSendCustomMessageReq();
        req.setTouser("test");
        req.setMsgtype("test");
        WeChatKfMessageService.WeChatSendCustomMessageResp resp = service.sendCustomMessage(req);
        assertNotNull(resp);
    }
}
