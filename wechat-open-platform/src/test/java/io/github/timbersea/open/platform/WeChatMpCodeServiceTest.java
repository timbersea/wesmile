package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpCodeServiceTest extends TestBase {

    static WeChatMpCodeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpCodeService.class);
    }

    @Test
    void commit() {
        WeChatMpCodeService.WeChatCommitReq req = new WeChatMpCodeService.WeChatCommitReq();
        req.setTemplateId(0);
        req.setExtJson("test");
        req.setUserVersion("test");
        req.setUserDesc("test");
        WeChatMpCodeService.WeChatCommitResp resp = service.commit(req);
        assertNotNull(resp);
    }

    @Test
    void getCodePage() {
        WeChatMpCodeService.WeChatGetCodePageResp resp = service.getCodePage();
        assertNotNull(resp);
    }

    @Test
    void getTrialQRCode() {
        WeChatMpCodeService.WeChatGetTrialQRCodeResp resp = service.getTrialQRCode("test");
        assertNotNull(resp);
    }

    @Test
    void submitAudit() {
        WeChatMpCodeService.WeChatSubmitAuditReq req = new WeChatMpCodeService.WeChatSubmitAuditReq();
        req.setItemList(new java.util.ArrayList<>());
        WeChatMpCodeService.WeChatSubmitAuditResp resp = service.submitAudit(req);
        assertNotNull(resp);
    }

    @Test
    void getAuditStatus() {
        WeChatMpCodeService.WeChatGetAuditStatusReq req = new WeChatMpCodeService.WeChatGetAuditStatusReq();
        req.setAuditid(0);
        WeChatMpCodeService.WeChatGetAuditStatusResp resp = service.getAuditStatus(req);
        assertNotNull(resp);
    }

    @Test
    void undoAudit() {
        WeChatMpCodeService.WeChatUndoAuditResp resp = service.undoAudit();
        assertNotNull(resp);
    }

    @Test
    void release() {
        WeChatMpCodeService.WeChatReleaseResp resp = service.release();
        assertNotNull(resp);
    }

    @Test
    void revertCodeRelease() {
        WeChatMpCodeService.WeChatRevertCodeReleaseResp resp = service.revertCodeRelease("all", "test");
        assertNotNull(resp);
    }

    @Test
    void grayRelease() {
        WeChatMpCodeService.WeChatGrayReleaseReq req = new WeChatMpCodeService.WeChatGrayReleaseReq();
        req.setGrayPercentage(0);
        WeChatMpCodeService.WeChatGrayReleaseResp resp = service.grayRelease(req);
        assertNotNull(resp);
    }

    @Test
    void getGrayReleasePlan() {
        WeChatMpCodeService.WeChatGetGrayReleasePlanResp resp = service.getGrayReleasePlan();
        assertNotNull(resp);
    }

    @Test
    void setVisitStatus() {
        WeChatMpCodeService.WeChatSetVisitStatusReq req = new WeChatMpCodeService.WeChatSetVisitStatusReq();
        req.setAction("all");
        WeChatMpCodeService.WeChatSetVisitStatusResp resp = service.setVisitStatus(req);
        assertNotNull(resp);
    }

    @Test
    void revertGrayRelease() {
        WeChatMpCodeService.WeChatRevertGrayReleaseResp resp = service.revertGrayRelease();
        assertNotNull(resp);
    }

    @Test
    void getVisitStatus() {
        WeChatMpCodeService.WeChatGetVisitStatusResp resp = service.getVisitStatus();
        assertNotNull(resp);
    }

    @Test
    void getSupportVersion() {
        WeChatMpCodeService.WeChatGetSupportVersionResp resp = service.getSupportVersion();
        assertNotNull(resp);
    }

    @Test
    void setSupportVersion() {
        WeChatMpCodeService.WeChatSetSupportVersionReq req = new WeChatMpCodeService.WeChatSetSupportVersionReq();
        req.setVersion("test");
        WeChatMpCodeService.WeChatSetSupportVersionResp resp = service.setSupportVersion(req);
        assertNotNull(resp);
    }

    @Test
    void setCodeAuditQuota() {
        WeChatMpCodeService.WeChatSetCodeAuditQuotaResp resp = service.setCodeAuditQuota();
        assertNotNull(resp);
    }

    @Test
    void speedupCodeAudit() {
        WeChatMpCodeService.WeChatSpeedupCodeAuditReq req = new WeChatMpCodeService.WeChatSpeedupCodeAuditReq();
        req.setAuditid(0);
        WeChatMpCodeService.WeChatSpeedupCodeAuditResp resp = service.speedupCodeAudit(req);
        assertNotNull(resp);
    }

    @Test
    void getVersionInfo() {
        WeChatMpCodeService.WeChatGetVersionInfoResp resp = service.getVersionInfo();
        assertNotNull(resp);
    }

    @Test
    void getLatestAuditStatus() {
        WeChatMpCodeService.WeChatGetLatestAuditStatusResp resp = service.getLatestAuditStatus();
        assertNotNull(resp);
    }

    @Test
    void uploadMediaToCodeAudit() {
        WeChatMpCodeService.WeChatUploadMediaToCodeAuditReq req =
                new WeChatMpCodeService.WeChatUploadMediaToCodeAuditReq();
        req.setMedia("test");
        WeChatMpCodeService.WeChatUploadMediaToCodeAuditResp resp = service.uploadMediaToCodeAudit(req);
        assertNotNull(resp);
    }

    @Test
    void getCodePrivacyInfo() {
        WeChatMpCodeService.WeChatGetCodePrivacyInfoResp resp = service.getCodePrivacyInfo();
        assertNotNull(resp);
    }
}
