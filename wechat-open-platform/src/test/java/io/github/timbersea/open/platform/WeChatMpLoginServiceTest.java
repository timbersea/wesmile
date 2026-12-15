package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpLoginServiceTest extends TestBase {

    static WeChatMpLoginService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpLoginService.class);
    }

    @Test
    void thirdpartyCode2Session() {
        WeChatMpLoginService.WeChatThirdpartyCode2SessionResp resp = service.thirdpartyCode2Session(appid,
                "client_credential", "test", "test", "test");
        assertNotNull(resp);
    }
}
