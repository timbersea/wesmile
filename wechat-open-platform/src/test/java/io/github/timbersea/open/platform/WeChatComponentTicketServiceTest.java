package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatComponentTicketServiceTest extends TestBase {

    static WeChatComponentTicketService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatComponentTicketService.class);
    }

    @Test
    void startPushTicket() {
        WeChatComponentTicketService.WeChatStartPushTicketReq req =
                new WeChatComponentTicketService.WeChatStartPushTicketReq();
        req.setComponentAppid("test");
        req.setComponentSecret("test");
        WeChatComponentTicketService.WeChatStartPushTicketResp resp = service.startPushTicket(req);
        assertNotNull(resp);
    }

    @Test
    void getPreAuthCode() {
        WeChatComponentTicketService.WeChatGetPreAuthCodeReq req =
                new WeChatComponentTicketService.WeChatGetPreAuthCodeReq();
        req.setComponentAppid("test");
        WeChatComponentTicketService.WeChatGetPreAuthCodeResp resp = service.getPreAuthCode(req);
        assertNotNull(resp);
    }

    @Test
    void getAuthorizerAccessToken() {
        WeChatComponentTicketService.WeChatGetAuthorizerAccessTokenReq req =
                new WeChatComponentTicketService.WeChatGetAuthorizerAccessTokenReq();
        req.setComponentAppid("test");
        req.setAuthorizerAppid("test");
        req.setAuthorizerRefreshToken("test");
        WeChatComponentTicketService.WeChatGetAuthorizerAccessTokenResp resp = service.getAuthorizerAccessToken(req);
        assertNotNull(resp);
    }

    @Test
    void getAuthorizerRefreshToken() {
        WeChatComponentTicketService.WeChatGetAuthorizerRefreshTokenReq req =
                new WeChatComponentTicketService.WeChatGetAuthorizerRefreshTokenReq();
        req.setComponentAppid("test");
        req.setAuthorizationCode("test");
        WeChatComponentTicketService.WeChatGetAuthorizerRefreshTokenResp resp = service.getAuthorizerRefreshToken(req);
        assertNotNull(resp);
    }

    @Test
    void getComponentAccessToken() {
        WeChatComponentTicketService.WeChatGetComponentAccessTokenReq req =
                new WeChatComponentTicketService.WeChatGetComponentAccessTokenReq();
        req.setComponentAppid("test");
        req.setComponentAppsecret("test");
        req.setComponentVerifyTicket("test");
        WeChatComponentTicketService.WeChatGetComponentAccessTokenResp resp = service.getComponentAccessToken(req);
        assertNotNull(resp);
    }
}
