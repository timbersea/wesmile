package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOpenAccountServiceTest extends TestBase {

    static WeChatOpenAccountService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOpenAccountService.class);
    }

    @Test
    void bindOpenAccount() {
        WeChatOpenAccountService.WeChatBindOpenAccountReq req = new WeChatOpenAccountService.WeChatBindOpenAccountReq();
        req.setOpenAppid("test");
        WeChatOpenAccountService.WeChatBindOpenAccountResp resp = service.bindOpenAccount(req);
        assertNotNull(resp);
    }

    @Test
    void unbindOpenAccount() {
        WeChatOpenAccountService.WeChatUnbindOpenAccountReq req =
                new WeChatOpenAccountService.WeChatUnbindOpenAccountReq();
        req.setOpenAppid("test");
        WeChatOpenAccountService.WeChatUnbindOpenAccountResp resp = service.unbindOpenAccount(req);
        assertNotNull(resp);
    }

    @Test
    void getOpenAccount() {
        WeChatOpenAccountService.WeChatGetOpenAccountReq req = new WeChatOpenAccountService.WeChatGetOpenAccountReq();
        WeChatOpenAccountService.WeChatGetOpenAccountResp resp = service.getOpenAccount(req);
        assertNotNull(resp);
    }

    @Test
    void createOpenAccount() {
        WeChatOpenAccountService.WeChatCreateOpenAccountReq req =
                new WeChatOpenAccountService.WeChatCreateOpenAccountReq();
        WeChatOpenAccountService.WeChatCreateOpenAccountResp resp = service.createOpenAccount(req);
        assertNotNull(resp);
    }
}
