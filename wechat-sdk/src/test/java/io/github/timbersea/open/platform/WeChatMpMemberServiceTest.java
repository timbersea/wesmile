package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpMemberServiceTest extends TestBase {

    static WeChatMpMemberService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpMemberService.class);
    }

    @Test
    void bindTester() {
        WeChatMpMemberService.WeChatBindTesterReq req = new WeChatMpMemberService.WeChatBindTesterReq();
        req.setWechatid("test");
        WeChatMpMemberService.WeChatBindTesterResp resp = service.bindTester(req);
        assertNotNull(resp);
    }

    @Test
    void unbindTester() {
        WeChatMpMemberService.WeChatUnbindTesterReq req = new WeChatMpMemberService.WeChatUnbindTesterReq();
        WeChatMpMemberService.WeChatUnbindTesterResp resp = service.unbindTester(req);
        assertNotNull(resp);
    }

    @Test
    void getTester() {
        WeChatMpMemberService.WeChatGetTesterReq req = new WeChatMpMemberService.WeChatGetTesterReq();
        req.setAction("all");
        WeChatMpMemberService.WeChatGetTesterResp resp = service.getTester(req);
        assertNotNull(resp);
    }
}
