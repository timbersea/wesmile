package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatBlacklistService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatBlacklistServiceTest extends TestBase {

    static WeChatBlacklistService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatBlacklistService.class);
    }

    @Test
    void batchUnblacklist() {
        WeChatBlacklistService.WeChatBatchUnblacklistReq req = new WeChatBlacklistService.WeChatBatchUnblacklistReq();
        req.setOpenidList(new java.util.ArrayList<>());
        WeChatBlacklistService.WeChatBatchUnblacklistResp resp = service.batchUnblacklist(req);
        assertNotNull(resp);
    }

    @Test
    void getBlacklist() {
        WeChatBlacklistService.WeChatGetBlacklistReq req = new WeChatBlacklistService.WeChatGetBlacklistReq();
        WeChatBlacklistService.WeChatGetBlacklistResp resp = service.getBlacklist(req);
        assertNotNull(resp);
    }

    @Test
    void batchBlacklist() {
        WeChatBlacklistService.WeChatBatchBlacklistReq req = new WeChatBlacklistService.WeChatBatchBlacklistReq();
        req.setOpenidList(new java.util.ArrayList<>());
        WeChatBlacklistService.WeChatBatchBlacklistResp resp = service.batchBlacklist(req);
        assertNotNull(resp);
    }
}
