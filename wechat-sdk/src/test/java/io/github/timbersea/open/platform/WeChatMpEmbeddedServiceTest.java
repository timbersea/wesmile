package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpEmbeddedServiceTest extends TestBase {

    static WeChatMpEmbeddedService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpEmbeddedService.class);
    }

    @Test
    void addEmbedded() {
        WeChatMpEmbeddedService.WeChatAddEmbeddedReq req = new WeChatMpEmbeddedService.WeChatAddEmbeddedReq();
        req.setAppid(appid);
        WeChatMpEmbeddedService.WeChatAddEmbeddedResp resp = service.addEmbedded(req);
        assertNotNull(resp);
    }

    @Test
    void deleteEmbedded() {
        WeChatMpEmbeddedService.WeChatDeleteEmbeddedReq req = new WeChatMpEmbeddedService.WeChatDeleteEmbeddedReq();
        req.setAppid(appid);
        WeChatMpEmbeddedService.WeChatDeleteEmbeddedResp resp = service.deleteEmbedded(req);
        assertNotNull(resp);
    }

    @Test
    void deleteAuthorizedEmbedded() {
        WeChatMpEmbeddedService.WeChatDeleteAuthorizedEmbeddedReq req =
                new WeChatMpEmbeddedService.WeChatDeleteAuthorizedEmbeddedReq();
        req.setAppid(appid);
        WeChatMpEmbeddedService.WeChatDeleteAuthorizedEmbeddedResp resp = service.deleteAuthorizedEmbedded(req);
        assertNotNull(resp);
    }

    @Test
    void getEmbeddedList() {
        WeChatMpEmbeddedService.WeChatGetEmbeddedListResp resp = service.getEmbeddedList(0, 0);
        assertNotNull(resp);
    }

    @Test
    void getOwnList() {
        WeChatMpEmbeddedService.WeChatGetOwnListResp resp = service.getOwnList(0, 0);
        assertNotNull(resp);
    }

    @Test
    void setAuthorizedEmbedded() {
        WeChatMpEmbeddedService.WeChatSetAuthorizedEmbeddedReq req =
                new WeChatMpEmbeddedService.WeChatSetAuthorizedEmbeddedReq();
        req.setFlag(0);
        WeChatMpEmbeddedService.WeChatSetAuthorizedEmbeddedResp resp = service.setAuthorizedEmbedded(req);
        assertNotNull(resp);
    }
}
