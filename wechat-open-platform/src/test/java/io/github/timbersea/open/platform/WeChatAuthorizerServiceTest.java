package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAuthorizerServiceTest extends TestBase {

    static WeChatAuthorizerService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAuthorizerService.class);
    }

    @Test
    void getAuthorizerList() {
        WeChatAuthorizerService.WeChatGetAuthorizerListReq req =
                new WeChatAuthorizerService.WeChatGetAuthorizerListReq();
        req.setComponentAppid("test");
        req.setOffset(0);
        req.setCount(0);
        WeChatAuthorizerService.WeChatGetAuthorizerListResp resp = service.getAuthorizerList(req);
        assertNotNull(resp);
    }

    @Test
    void getAuthorizerInfo() {
        WeChatAuthorizerService.WeChatGetAuthorizerInfoReq req =
                new WeChatAuthorizerService.WeChatGetAuthorizerInfoReq();
        req.setComponentAppid("test");
        req.setAuthorizerAppid("test");
        WeChatAuthorizerService.WeChatGetAuthorizerInfoResp resp = service.getAuthorizerInfo(req);
        assertNotNull(resp);
    }

    @Test
    void setAuthorizerOptionInfo() {
        WeChatAuthorizerService.WeChatSetAuthorizerOptionInfoReq req =
                new WeChatAuthorizerService.WeChatSetAuthorizerOptionInfoReq();
        req.setOptionName("test");
        req.setOptionValue("test");
        WeChatAuthorizerService.WeChatSetAuthorizerOptionInfoResp resp = service.setAuthorizerOptionInfo(req);
        assertNotNull(resp);
    }

    @Test
    void getAuthorizerOptionInfo() {
        WeChatAuthorizerService.WeChatGetAuthorizerOptionInfoReq req =
                new WeChatAuthorizerService.WeChatGetAuthorizerOptionInfoReq();
        req.setOptionName("test");
        WeChatAuthorizerService.WeChatGetAuthorizerOptionInfoResp resp = service.getAuthorizerOptionInfo(req);
        assertNotNull(resp);
    }
}
