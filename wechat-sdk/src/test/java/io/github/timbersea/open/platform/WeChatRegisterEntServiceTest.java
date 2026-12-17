package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatRegisterEntServiceTest extends TestBase {

    static WeChatRegisterEntService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatRegisterEntService.class);
    }

    @Test
    void registerMiniprogram() {
        WeChatRegisterEntService.WeChatRegisterMiniprogramReq req =
                new WeChatRegisterEntService.WeChatRegisterMiniprogramReq();
        req.setName("test_name");
        req.setCode("test");
        req.setCodeType(0);
        req.setLegalPersonaWechat("test");
        req.setLegalPersonaName("test");
        WeChatRegisterEntService.WeChatRegisterMiniprogramResp resp = service.registerMiniprogram("all", req);
        assertNotNull(resp);
    }
}
