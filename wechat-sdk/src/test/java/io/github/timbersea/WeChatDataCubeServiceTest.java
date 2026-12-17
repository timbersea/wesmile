package io.github.timbersea;

import io.github.timbersea.core.WechatApiException;
import io.github.timbersea.official.account.WeChatDataCubeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatDataCubeServiceTest extends TestBase {

    static WeChatDataCubeService service;
    public String beginDate = "2025-01-01";
    public String endDate = "2025-01-02";

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatDataCubeService.class);
    }

    @Test
    void getusersummary() {
        WeChatDataCubeService.WeChatGetusersummaryReq req = new WeChatDataCubeService.WeChatGetusersummaryReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetusersummaryResp resp = service.getusersummary(req);
        assertNotNull(resp);
    }

    @Test
    void getusercumulate() {
        WeChatDataCubeService.WeChatGetusercumulateReq req = new WeChatDataCubeService.WeChatGetusercumulateReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetusercumulateResp resp = service.getusercumulate(req);
        assertNotNull(resp);
    }

    @Test
    void getarticlesummary() {
        WeChatDataCubeService.WeChatGetarticlesummaryReq req = new WeChatDataCubeService.WeChatGetarticlesummaryReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        //this api is offline, please use the new api
        Assertions.assertThrows(WechatApiException.class, () -> service.getarticlesummary(req));
    }

    @Test
    void getuserreadhour() {
        WeChatDataCubeService.WeChatGetuserreadhourReq req = new WeChatDataCubeService.WeChatGetuserreadhourReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        //this api is offline, please use the new api
        Assertions.assertThrowsExactly(WechatApiException.class, () -> {
            WeChatDataCubeService.WeChatGetuserreadhourResp resp = service.getuserreadhour(req);
        });
    }

    @Test
    void getusersharehour() {
        WeChatDataCubeService.WeChatGetusersharehourReq req = new WeChatDataCubeService.WeChatGetusersharehourReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        Assertions.assertThrowsExactly(WechatApiException.class, () -> {
            WeChatDataCubeService.WeChatGetusersharehourResp resp = service.getusersharehour(req);
        });
    }

    @Test
    void getuserread() {
        WeChatDataCubeService.WeChatGetuserreadReq req = new WeChatDataCubeService.WeChatGetuserreadReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        //this api is offline, please use the new api
        Assertions.assertThrowsExactly(WechatApiException.class, () -> {
            service.getuserread(req);
        });
    }

    @Test
    void getarticletotal() {
        WeChatDataCubeService.WeChatGetarticletotalReq req = new WeChatDataCubeService.WeChatGetarticletotalReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        Assertions.assertThrows(WechatApiException.class, () -> service.getarticletotal(req));
    }

    @Test
    void getusershare() {
        WeChatDataCubeService.WeChatGetusershareReq req = new WeChatDataCubeService.WeChatGetusershareReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        //this api is offline, please use the new api
        Assertions.assertThrowsExactly(WechatApiException.class, () -> {
            service.getusershare(req);
        });
    }

    @Test
    void getarticleread() {
        WeChatDataCubeService.WeChatGetarticlereadReq req = new WeChatDataCubeService.WeChatGetarticlereadReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetarticlereadResp resp = service.getarticleread(req);
        assertNotNull(resp);
    }

    @Test
    void getarticleshare() {
        WeChatDataCubeService.WeChatGetarticleshareReq req = new WeChatDataCubeService.WeChatGetarticleshareReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetarticleshareResp resp = service.getarticleshare(req);
        assertNotNull(resp);
    }

    @Test
    void getbizsummary() {
        WeChatDataCubeService.WeChatGetbizsummaryReq req = new WeChatDataCubeService.WeChatGetbizsummaryReq();
        req.setBeginDate(beginDate);
        req.setEndDate("2025-01-02");
        WeChatDataCubeService.WeChatGetbizsummaryResp resp = service.getbizsummary(req);
        assertNotNull(resp);
    }

    @Test
    void getarticletotaldetail() {
        WeChatDataCubeService.WeChatGetarticletotaldetailReq req =
                new WeChatDataCubeService.WeChatGetarticletotaldetailReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetarticletotaldetailResp resp = service.getarticletotaldetail(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsg() {
        WeChatDataCubeService.WeChatGetupstreammsgReq req = new WeChatDataCubeService.WeChatGetupstreammsgReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgResp resp = service.getupstreammsg(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgmonth() {
        WeChatDataCubeService.WeChatGetupstreammsgmonthReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgmonthReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgmonthResp resp = service.getupstreammsgmonth(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdistweek() {
        WeChatDataCubeService.WeChatGetupstreammsgdistweekReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgdistweekReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgdistweekResp resp = service.getupstreammsgdistweek(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdistmonth() {
        WeChatDataCubeService.WeChatGetupstreammsgdistmonthReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgdistmonthReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgdistmonthResp resp = service.getupstreammsgdistmonth(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsghour() {
        WeChatDataCubeService.WeChatGetupstreammsghourReq req = new WeChatDataCubeService.WeChatGetupstreammsghourReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsghourResp resp = service.getupstreammsghour(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgweek() {
        WeChatDataCubeService.WeChatGetupstreammsgweekReq req = new WeChatDataCubeService.WeChatGetupstreammsgweekReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgweekResp resp = service.getupstreammsgweek(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdist() {
        WeChatDataCubeService.WeChatGetupstreammsgdistReq req = new WeChatDataCubeService.WeChatGetupstreammsgdistReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetupstreammsgdistResp resp = service.getupstreammsgdist(req);
        assertNotNull(resp);
    }

    @Test
    void getinterfacesummary() {
        WeChatDataCubeService.WeChatGetinterfacesummaryReq req =
                new WeChatDataCubeService.WeChatGetinterfacesummaryReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetinterfacesummaryResp resp = service.getinterfacesummary(req);
        assertNotNull(resp);
    }

    @Test
    void getinterfacesummaryhour() {
        WeChatDataCubeService.WeChatGetinterfacesummaryhourReq req =
                new WeChatDataCubeService.WeChatGetinterfacesummaryhourReq();
        req.setBeginDate(beginDate);
        req.setEndDate(endDate);
        WeChatDataCubeService.WeChatGetinterfacesummaryhourResp resp = service.getinterfacesummaryhour(req);
        assertNotNull(resp);
    }
}
