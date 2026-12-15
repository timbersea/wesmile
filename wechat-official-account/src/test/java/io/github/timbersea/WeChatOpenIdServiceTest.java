package io.github.timbersea;

import io.github.timbersea.official.account.WeChatOpenIdService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOpenIdServiceTest extends TestBase {

    static WeChatOpenIdService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOpenIdService.class);
    }

    @Test
    void changeopenid() {
        WeChatOpenIdService.WeChatChangeopenidReq req = new WeChatOpenIdService.WeChatChangeopenidReq();
        req.setFromAppid("gh_91ae50dfeb1c");
        req.setOpenidList(new java.util.ArrayList<>());
        WeChatOpenIdService.WeChatChangeopenidResp resp = service.changeopenid(req);
        assertNotNull(resp);
    }
}
