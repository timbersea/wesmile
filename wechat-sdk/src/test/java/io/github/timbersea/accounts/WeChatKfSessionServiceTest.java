package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatKfSessionService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatKfSessionServiceTest extends TestBase {

    static WeChatKfSessionService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatKfSessionService.class);
    }

    @Test
    void getkfsessionlist() {
        WeChatKfSessionService.WeChatGetkfsessionlistResp resp = service.getkfsessionlist("test");
        assertNotNull(resp);
    }

    @Test
    void closeSession() {
        WeChatKfSessionService.WeChatCloseSessionReq req = new WeChatKfSessionService.WeChatCloseSessionReq();
        req.setKfAccount("test");
        req.setOpenid("oTestOpenid");
        WeChatKfSessionService.WeChatCloseSessionResp resp = service.closeSession(req);
        assertNotNull(resp);
    }

    @Test
    void createkfsession() {
        WeChatKfSessionService.WeChatCreatekfsessionReq req = new WeChatKfSessionService.WeChatCreatekfsessionReq();
        req.setKfAccount("test");
        req.setOpenid("oTestOpenid");
        WeChatKfSessionService.WeChatCreatekfsessionResp resp = service.createkfsession(req);
        assertNotNull(resp);
    }

    @Test
    void getkfsession() {
        WeChatKfSessionService.WeChatGetkfsessionResp resp = service.getkfsession("oTestOpenid");
        assertNotNull(resp);
    }

    @Test
    void getwaitcase() {
        WeChatKfSessionService.WeChatGetwaitcaseResp resp = service.getwaitcase();
        assertNotNull(resp);
    }
}
