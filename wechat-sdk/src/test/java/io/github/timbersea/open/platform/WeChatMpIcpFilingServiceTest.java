package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpIcpFilingServiceTest extends TestBase {

    static WeChatMpIcpFilingService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpIcpFilingService.class);
    }

    @Test
    void queryIcpVerifyTask() {
        WeChatMpIcpFilingService.WeChatQueryIcpVerifyTaskReq req =
                new WeChatMpIcpFilingService.WeChatQueryIcpVerifyTaskReq();
        req.setTaskId("test");
        WeChatMpIcpFilingService.WeChatQueryIcpVerifyTaskResp resp = service.queryIcpVerifyTask(req);
        assertNotNull(resp);
    }

    @Test
    void createIcpVerifyTask() {
        WeChatMpIcpFilingService.WeChatCreateIcpVerifyTaskReq req =
                new WeChatMpIcpFilingService.WeChatCreateIcpVerifyTaskReq();
        WeChatMpIcpFilingService.WeChatCreateIcpVerifyTaskResp resp = service.createIcpVerifyTask(req);
        assertNotNull(resp);
    }

    @Test
    void uploadIcpMedia() {
        WeChatMpIcpFilingService.WeChatUploadIcpMediaReq req = new WeChatMpIcpFilingService.WeChatUploadIcpMediaReq();
        req.setType("image");
        req.setIcpOrderField("test");
        req.setMedia("test");
        WeChatMpIcpFilingService.WeChatUploadIcpMediaResp resp = service.uploadIcpMedia(req);
        assertNotNull(resp);
    }

    @Test
    void cancelApplyIcpFiling() {
        WeChatMpIcpFilingService.WeChatCancelApplyIcpFilingResp resp = service.cancelApplyIcpFiling();
        assertNotNull(resp);
    }

    @Test
    void applyIcpFiling() {
        WeChatMpIcpFilingService.WeChatApplyIcpFilingReq req = new WeChatMpIcpFilingService.WeChatApplyIcpFilingReq();
        req.setIcpSubject(new WeChatMpIcpFilingService.WeChatApplyIcpFilingReqIcpSubject());
        req.setIcpApplets(new WeChatMpIcpFilingService.WeChatApplyIcpFilingReqIcpApplets());
        req.setIcpMaterials(new WeChatMpIcpFilingService.WeChatApplyIcpFilingReqIcpMaterials());
        WeChatMpIcpFilingService.WeChatApplyIcpFilingResp resp = service.applyIcpFiling(req);
        assertNotNull(resp);
    }

    @Test
    void cancelIcpfiling() {
        WeChatMpIcpFilingService.WeChatCancelIcpfilingReq req = new WeChatMpIcpFilingService.WeChatCancelIcpfilingReq();
        req.setCancelType(0);
        WeChatMpIcpFilingService.WeChatCancelIcpfilingResp resp = service.cancelIcpfiling(req);
        assertNotNull(resp);
    }

    @Test
    void getIcpEntranceInfo() {
        WeChatMpIcpFilingService.WeChatGetIcpEntranceInfoResp resp = service.getIcpEntranceInfo();
        assertNotNull(resp);
    }

    @Test
    void getOnlineIcpOrder() {
        WeChatMpIcpFilingService.WeChatGetOnlineIcpOrderResp resp = service.getOnlineIcpOrder();
        assertNotNull(resp);
    }

    @Test
    void queryIcpServiceContentTypes() {
        WeChatMpIcpFilingService.WeChatQueryIcpServiceContentTypesResp resp = service.queryIcpServiceContentTypes();
        assertNotNull(resp);
    }

    @Test
    void queryIcpCertificateTypes() {
        WeChatMpIcpFilingService.WeChatQueryIcpCertificateTypesResp resp = service.queryIcpCertificateTypes();
        assertNotNull(resp);
    }

    @Test
    void queryIcpDistrictCode() {
        WeChatMpIcpFilingService.WeChatQueryIcpDistrictCodeResp resp = service.queryIcpDistrictCode();
        assertNotNull(resp);
    }

    @Test
    void queryIcpNrlxTypes() {
        WeChatMpIcpFilingService.WeChatQueryIcpNrlxTypesResp resp = service.queryIcpNrlxTypes();
        assertNotNull(resp);
    }

    @Test
    void queryIcpSubjectTypes() {
        WeChatMpIcpFilingService.WeChatQueryIcpSubjectTypesResp resp = service.queryIcpSubjectTypes();
        assertNotNull(resp);
    }

    @Test
    void getIcpMedia() {
        WeChatMpIcpFilingService.WeChatGetIcpMediaResp resp = service.getIcpMedia("test_media_id");
        assertNotNull(resp);
    }
}
