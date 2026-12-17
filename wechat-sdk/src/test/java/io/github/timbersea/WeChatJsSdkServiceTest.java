package io.github.timbersea;

import io.github.timbersea.official.account.WeChatJsSdkService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatJsSdkServiceTest extends TestBase {

    static WeChatJsSdkService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatJsSdkService.class);
    }

    @Test
    void getTicket() {
        WeChatJsSdkService.WeChatGetTicketResp resp = service.getTicket("image");
        assertNotNull(resp);
    }
}
