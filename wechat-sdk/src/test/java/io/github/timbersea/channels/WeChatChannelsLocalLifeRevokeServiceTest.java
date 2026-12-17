package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeRevokeServiceTest extends TestBase {

    static WeChatChannelsLocalLifeRevokeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeRevokeService.class);
    }

    @Test
    void withdrawconsume() {
        WeChatChannelsLocalLifeRevokeService.WeChatWithdrawconsumeReq req =
                new WeChatChannelsLocalLifeRevokeService.WeChatWithdrawconsumeReq();
        req.setRevokeRequestNo("test");
        req.setReovkeVouchers(new java.util.ArrayList<>());
        WeChatChannelsLocalLifeRevokeService.WeChatWithdrawconsumeResp resp = service.withdrawconsume(req);
        assertNotNull(resp);
    }
}
