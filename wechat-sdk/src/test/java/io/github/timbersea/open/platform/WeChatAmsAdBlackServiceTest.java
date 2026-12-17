package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsAdBlackServiceTest extends TestBase {

    static WeChatAmsAdBlackService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsAdBlackService.class);
    }

    @Test
    void getBlackList() {
        WeChatAmsAdBlackService.WeChatGetBlackListResp resp = service.getBlackList();
        assertNotNull(resp);
    }

    @Test
    void setBlackList() {
        WeChatAmsAdBlackService.WeChatSetBlackListReq req = new WeChatAmsAdBlackService.WeChatSetBlackListReq();
        req.setOp(0);
        req.setList("test");
        WeChatAmsAdBlackService.WeChatSetBlackListResp resp = service.setBlackList(req);
        assertNotNull(resp);
    }

    @Test
    void getAmsCategoryBlackList() {
        WeChatAmsAdBlackService.WeChatGetAmsCategoryBlackListResp resp = service.getAmsCategoryBlackList();
        assertNotNull(resp);
    }

    @Test
    void setAmsCategoryBlackList() {
        WeChatAmsAdBlackService.WeChatSetAmsCategoryBlackListReq req =
                new WeChatAmsAdBlackService.WeChatSetAmsCategoryBlackListReq();
        req.setAmsCategory("test");
        WeChatAmsAdBlackService.WeChatSetAmsCategoryBlackListResp resp = service.setAmsCategoryBlackList(req);
        assertNotNull(resp);
    }
}
