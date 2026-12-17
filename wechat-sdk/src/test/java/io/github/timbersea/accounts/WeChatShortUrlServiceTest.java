package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatShortUrlService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShortUrlServiceTest extends TestBase {

    static WeChatShortUrlService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShortUrlService.class);
    }

    @Test
    void genShortKey() {
        WeChatShortUrlService.WeChatGenShortKeyReq req = new WeChatShortUrlService.WeChatGenShortKeyReq();
        req.setLongData("test");
        req.setExpireSeconds(0);
        WeChatShortUrlService.WeChatGenShortKeyResp resp = service.genShortKey(req);
        assertNotNull(resp);
    }

    @Test
    void fetchShorten() {
        WeChatShortUrlService.WeChatFetchShortenReq req = new WeChatShortUrlService.WeChatFetchShortenReq();
        req.setShortKey("iTqRJFSEqk9RvPk");
        WeChatShortUrlService.WeChatFetchShortenResp resp = service.fetchShorten(req);
        assertNotNull(resp);
    }
}
