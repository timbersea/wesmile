package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopMarketingServiceTest extends TestBase {

    static WeChatShopMarketingService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopMarketingService.class);
    }

    @Test
    void createcoupon() {
        WeChatShopMarketingService.WeChatCreatecouponReq req = new WeChatShopMarketingService.WeChatCreatecouponReq();
        req.setType(0);
        req.setName("test_name");
        req.setPromoteInfo(new WeChatShopMarketingService.WeChatCreatecouponReqPromoteInfo());
        req.setReceiveInfo(new WeChatShopMarketingService.WeChatCreatecouponReqReceiveInfo());
        WeChatShopMarketingService.WeChatCreatecouponResp resp = service.createcoupon(req);
        assertNotNull(resp);
    }

    @Test
    void getcoupon() {
        WeChatShopMarketingService.WeChatGetcouponReq req = new WeChatShopMarketingService.WeChatGetcouponReq();
        req.setCouponId("123456789");
        WeChatShopMarketingService.WeChatGetcouponResp resp = service.getcoupon(req);
        assertNotNull(resp);
    }

    @Test
    void getcouponlist() {
        WeChatShopMarketingService.WeChatGetcouponlistReq req = new WeChatShopMarketingService.WeChatGetcouponlistReq();
        req.setStatus(2);
        req.setPage(1);
        req.setPageSize(10);
        req.setPageCtx("test");
        WeChatShopMarketingService.WeChatGetcouponlistResp resp = service.getcouponlist(req);
        assertNotNull(resp);
    }

    @Test
    void getusercoupon() {
        WeChatShopMarketingService.WeChatGetusercouponReq req = new WeChatShopMarketingService.WeChatGetusercouponReq();
        req.setUserCouponId("109694341");
        req.setOpenid("oTestOpenid");
        WeChatShopMarketingService.WeChatGetusercouponResp resp = service.getusercoupon(req);
        assertNotNull(resp);
    }

    @Test
    void getusercouponlist() {
        WeChatShopMarketingService.WeChatGetusercouponlistReq req =
                new WeChatShopMarketingService.WeChatGetusercouponlistReq();
        req.setOpenid("oTestOpenid");
        req.setPage(0);
        req.setPageSize(0);
        req.setPageCtx("test");
        WeChatShopMarketingService.WeChatGetusercouponlistResp resp = service.getusercouponlist(req);
        assertNotNull(resp);
    }

    @Test
    void updatecoupon() {
        WeChatShopMarketingService.WeChatUpdatecouponReq req = new WeChatShopMarketingService.WeChatUpdatecouponReq();
        req.setCouponId("123456789");
        req.setType(0);
        req.setName("test_name");
        req.setPromoteInfo(new WeChatShopMarketingService.WeChatUpdatecouponReqPromoteInfo());
        req.setReceiveInfo(new WeChatShopMarketingService.WeChatUpdatecouponReqReceiveInfo());
        req.setValidInfo(new WeChatShopMarketingService.WeChatUpdatecouponReqValidInfo());
        WeChatShopMarketingService.WeChatUpdatecouponResp resp = service.updatecoupon(req);
        assertNotNull(resp);
    }

    @Test
    void updatecouponstatus() {
        WeChatShopMarketingService.WeChatUpdatecouponstatusReq req =
                new WeChatShopMarketingService.WeChatUpdatecouponstatusReq();
        req.setCouponId("123456789");
        req.setStatus(2);
        WeChatShopMarketingService.WeChatUpdatecouponstatusResp resp = service.updatecouponstatus(req);
        assertNotNull(resp);
    }
}
