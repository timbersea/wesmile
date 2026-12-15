package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatDataCubeService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatDataCubeServiceTest extends TestBase {

    static WeChatDataCubeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatDataCubeService.class);
    }

    @Test
    void getusersummary() {
        WeChatDataCubeService.WeChatGetusersummaryReq req = new WeChatDataCubeService.WeChatGetusersummaryReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetusersummaryResp resp = service.getusersummary(req);
        assertNotNull(resp);
    }

    @Test
    void getusercumulate() {
        WeChatDataCubeService.WeChatGetusercumulateReq req = new WeChatDataCubeService.WeChatGetusercumulateReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetusercumulateResp resp = service.getusercumulate(req);
        assertNotNull(resp);
    }

    @Test
    void getarticlesummary() {
        WeChatDataCubeService.WeChatGetarticlesummaryReq req = new WeChatDataCubeService.WeChatGetarticlesummaryReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetarticlesummaryResp resp = service.getarticlesummary(req);
        assertNotNull(resp);
    }

    @Test
    void getuserreadhour() {
        WeChatDataCubeService.WeChatGetuserreadhourReq req = new WeChatDataCubeService.WeChatGetuserreadhourReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetuserreadhourResp resp = service.getuserreadhour(req);
        assertNotNull(resp);
    }

    @Test
    void getusersharehour() {
        WeChatDataCubeService.WeChatGetusersharehourReq req = new WeChatDataCubeService.WeChatGetusersharehourReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetusersharehourResp resp = service.getusersharehour(req);
        assertNotNull(resp);
    }

    @Test
    void getuserread() {
        WeChatDataCubeService.WeChatGetuserreadReq req = new WeChatDataCubeService.WeChatGetuserreadReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetuserreadResp resp = service.getuserread(req);
        assertNotNull(resp);
    }

    @Test
    void getarticletotal() {
        WeChatDataCubeService.WeChatGetarticletotalReq req = new WeChatDataCubeService.WeChatGetarticletotalReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetarticletotalResp resp = service.getarticletotal(req);
        assertNotNull(resp);
    }

    @Test
    void getusershare() {
        WeChatDataCubeService.WeChatGetusershareReq req = new WeChatDataCubeService.WeChatGetusershareReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetusershareResp resp = service.getusershare(req);
        assertNotNull(resp);
    }

    @Test
    void getarticleread() {
        WeChatDataCubeService.WeChatGetarticlereadReq req = new WeChatDataCubeService.WeChatGetarticlereadReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetarticlereadResp resp = service.getarticleread(req);
        assertNotNull(resp);
    }

    @Test
    void getarticleshare() {
        WeChatDataCubeService.WeChatGetarticleshareReq req = new WeChatDataCubeService.WeChatGetarticleshareReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetarticleshareResp resp = service.getarticleshare(req);
        assertNotNull(resp);
    }

    @Test
    void getbizsummary() {
        WeChatDataCubeService.WeChatGetbizsummaryReq req = new WeChatDataCubeService.WeChatGetbizsummaryReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetbizsummaryResp resp = service.getbizsummary(req);
        assertNotNull(resp);
    }

    @Test
    void getarticletotaldetail() {
        WeChatDataCubeService.WeChatGetarticletotaldetailReq req =
                new WeChatDataCubeService.WeChatGetarticletotaldetailReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetarticletotaldetailResp resp = service.getarticletotaldetail(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsg() {
        WeChatDataCubeService.WeChatGetupstreammsgReq req = new WeChatDataCubeService.WeChatGetupstreammsgReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgResp resp = service.getupstreammsg(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgmonth() {
        WeChatDataCubeService.WeChatGetupstreammsgmonthReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgmonthReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgmonthResp resp = service.getupstreammsgmonth(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdistweek() {
        WeChatDataCubeService.WeChatGetupstreammsgdistweekReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgdistweekReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgdistweekResp resp = service.getupstreammsgdistweek(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdistmonth() {
        WeChatDataCubeService.WeChatGetupstreammsgdistmonthReq req =
                new WeChatDataCubeService.WeChatGetupstreammsgdistmonthReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgdistmonthResp resp = service.getupstreammsgdistmonth(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsghour() {
        WeChatDataCubeService.WeChatGetupstreammsghourReq req = new WeChatDataCubeService.WeChatGetupstreammsghourReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsghourResp resp = service.getupstreammsghour(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgweek() {
        WeChatDataCubeService.WeChatGetupstreammsgweekReq req = new WeChatDataCubeService.WeChatGetupstreammsgweekReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgweekResp resp = service.getupstreammsgweek(req);
        assertNotNull(resp);
    }

    @Test
    void getupstreammsgdist() {
        WeChatDataCubeService.WeChatGetupstreammsgdistReq req = new WeChatDataCubeService.WeChatGetupstreammsgdistReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetupstreammsgdistResp resp = service.getupstreammsgdist(req);
        assertNotNull(resp);
    }

    @Test
    void getinterfacesummary() {
        WeChatDataCubeService.WeChatGetinterfacesummaryReq req =
                new WeChatDataCubeService.WeChatGetinterfacesummaryReq();
        req.setBeginDate("2024-01-01");
        req.setEndDate("2024-01-02");
        WeChatDataCubeService.WeChatGetinterfacesummaryResp resp = service.getinterfacesummary(req);
        assertNotNull(resp);
    }

    @Test
    void getinterfacesummaryhour() {
        WeChatDataCubeService.WeChatGetinterfacesummaryhourResp resp = service.getinterfacesummaryhour();
        assertNotNull(resp);
    }
}
