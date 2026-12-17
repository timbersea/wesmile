package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatRegisterByOffiAccountServiceTest extends TestBase {

    static WeChatRegisterByOffiAccountService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatRegisterByOffiAccountService.class);
    }

    @Test
    void registerMiniprogramByOffiaccount() {
        WeChatRegisterByOffiAccountService.WeChatRegisterMiniprogramByOffiaccountReq req =
                new WeChatRegisterByOffiAccountService.WeChatRegisterMiniprogramByOffiaccountReq();
        req.setTicket("test");
        WeChatRegisterByOffiAccountService.WeChatRegisterMiniprogramByOffiaccountResp resp =
                service.registerMiniprogramByOffiaccount(req);
        assertNotNull(resp);
    }
}
