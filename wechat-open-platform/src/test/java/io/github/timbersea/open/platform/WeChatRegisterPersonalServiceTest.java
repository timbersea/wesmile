package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatRegisterPersonalServiceTest extends TestBase {

    static WeChatRegisterPersonalService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatRegisterPersonalService.class);
    }

    @Test
    void fastRegisterPersonalMp() {
        WeChatRegisterPersonalService.WeChatFastRegisterPersonalMpReq req =
                new WeChatRegisterPersonalService.WeChatFastRegisterPersonalMpReq();
        req.setIdname("test");
        req.setWxuser("test");
        WeChatRegisterPersonalService.WeChatFastRegisterPersonalMpResp resp = service.fastRegisterPersonalMp("all",
                req);
        assertNotNull(resp);
    }

    @Test
    void fastregistertransactionweapp() {
        WeChatRegisterPersonalService.WeChatFastregistertransactionweappReq req =
                new WeChatRegisterPersonalService.WeChatFastregistertransactionweappReq();
        req.setOpenid("oTestOpenid");
        req.setComponentPhone("test");
        WeChatRegisterPersonalService.WeChatFastregistertransactionweappResp resp =
                service.fastregistertransactionweapp("all", req);
        assertNotNull(resp);
    }
}
