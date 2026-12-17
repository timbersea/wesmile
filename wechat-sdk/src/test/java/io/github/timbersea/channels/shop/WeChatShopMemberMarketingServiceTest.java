package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMemberMarketingServiceTest extends TestBase {

    static WeChatShopMemberMarketingService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMemberMarketingService.class);
    }

    @Test
    void getvipuserscore() {
        WeChatShopMemberMarketingService.WeChatGetvipuserscoreReq req =
                new WeChatShopMemberMarketingService.WeChatGetvipuserscoreReq();
        req.setOpenid("oTestOpenid");
        WeChatShopMemberMarketingService.WeChatGetvipuserscoreResp resp = service.getvipuserscore(req);
        assertNotNull(resp);
    }

    @Test
    void getuserinfo() {
        WeChatShopMemberMarketingService.WeChatGetuserinfoReq req =
                new WeChatShopMemberMarketingService.WeChatGetuserinfoReq();
        req.setOpenid("oTestOpenid");
        WeChatShopMemberMarketingService.WeChatGetuserinfoResp resp = service.getuserinfo(req);
        assertNotNull(resp);
    }

    @Test
    void getuserlist() {
        WeChatShopMemberMarketingService.WeChatGetuserlistReq req =
                new WeChatShopMemberMarketingService.WeChatGetuserlistReq();
        req.setPageNum(0);
        req.setPageSize(0);
        WeChatShopMemberMarketingService.WeChatGetuserlistResp resp = service.getuserlist(req);
        assertNotNull(resp);
    }

    @Test
    void getuserscoreflowrecord() {
        WeChatShopMemberMarketingService.WeChatGetuserscoreflowrecordReq req =
                new WeChatShopMemberMarketingService.WeChatGetuserscoreflowrecordReq();
        req.setOpenid("oTestOpenid");
        req.setPageNum(0);
        req.setPageSize(0);
        WeChatShopMemberMarketingService.WeChatGetuserscoreflowrecordResp resp = service.getuserscoreflowrecord(req);
        assertNotNull(resp);
    }
}
