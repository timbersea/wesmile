package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMiniProgramMemberMpServiceTest extends TestBase {

    static WeChatShopMiniProgramMemberMpService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMiniProgramMemberMpService.class);
    }

    @Test
    void v3WxaAdduserinfo() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaAdduserinfoReq req =
                new WeChatShopMiniProgramMemberMpService.WeChatV3WxaAdduserinfoReq();
        req.setSessionId("test");
        req.setWxaOpenid("test");
        req.setInfo(new WeChatShopMiniProgramMemberMpService.WeChatV3WxaAdduserinfoReqInfo());
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaAdduserinfoResp resp = service.v3WxaAdduserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void v3WxaUpdateuserinfo() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaUpdateuserinfoReq req =
                new WeChatShopMiniProgramMemberMpService.WeChatV3WxaUpdateuserinfoReq();
        req.setWxaOpenid("test");
        req.setInfo(new WeChatShopMiniProgramMemberMpService.WeChatV3WxaUpdateuserinfoReqInfo());
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaUpdateuserinfoResp resp = service.v3WxaUpdateuserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void v3WxaGetuserinfo() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserinfoReq req =
                new WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserinfoReq();
        req.setWxaOpenid("oABCD000111222333444555666");
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserinfoResp resp = service.v3WxaGetuserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void v3WxaGetuserlist() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserlistReq req =
                new WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserlistReq();
        req.setOffset(0);
        req.setLimit(0);
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetuserlistResp resp = service.v3WxaGetuserlist(req);
        assertNotNull(resp);
    }

    @Test
    void v3WxaDeluserinfo() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaDeluserinfoReq req =
                new WeChatShopMiniProgramMemberMpService.WeChatV3WxaDeluserinfoReq();
        req.setWxaOpenid("test");
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaDeluserinfoResp resp = service.v3WxaDeluserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void v3WxaGetshoplist() {
        WeChatShopMiniProgramMemberMpService.WeChatV3WxaGetshoplistResp resp = service.v3WxaGetshoplist();
        assertNotNull(resp);
    }
}
