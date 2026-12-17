package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeFundsServiceTest extends TestBase {

    static WeChatChannelsLocalLifeFundsService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeFundsService.class);
    }

    @Test
    void getfundsflowlist() {
        WeChatChannelsLocalLifeFundsService.WeChatGetfundsflowlistReq req =
                new WeChatChannelsLocalLifeFundsService.WeChatGetfundsflowlistReq();
        WeChatChannelsLocalLifeFundsService.WeChatGetfundsflowlistResp resp = service.getfundsflowlist(req);
        assertNotNull(resp);
    }

    @Test
    void getvoucherbilllist() {
        WeChatChannelsLocalLifeFundsService.WeChatGetvoucherbilllistReq req =
                new WeChatChannelsLocalLifeFundsService.WeChatGetvoucherbilllistReq();
        req.setProductId("test");
        req.setBillDate("test");
        req.setPageSize(0);
        req.setPageCtx("test");
        WeChatChannelsLocalLifeFundsService.WeChatGetvoucherbilllistResp resp = service.getvoucherbilllist(req);
        assertNotNull(resp);
    }
}
