package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudRunServiceServiceTest extends TestBase {

    static WeChatCloudRunServiceService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudRunServiceService.class);
    }

    @Test
    void createCloudbaseService() {
        WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceReq req =
                new WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceReq();
        req.setEnvId("test");
        req.setServiceName("test");
        req.setIsPublic(false);
        WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceResp resp = service.createCloudbaseService(req);
        assertNotNull(resp);
    }

    @Test
    void createCloudbaseServiceVersion() {
        WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceVersionReq req =
                new WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceVersionReq();
        req.setEnvId("test");
        req.setUploadType("test");
        req.setFlowRatio(0);
        req.setCpu(0);
        req.setMem(0);
        req.setMinNum(0);
        req.setMaxNum(0);
        req.setPolicyType("test");
        req.setPolicyThreshold(0);
        req.setContainerPort(0);
        WeChatCloudRunServiceService.WeChatCreateCloudbaseServiceVersionResp resp =
                service.createCloudbaseServiceVersion(req);
        assertNotNull(resp);
    }

    @Test
    void updateCloudbaseServiceVersion() {
        WeChatCloudRunServiceService.WeChatUpdateCloudbaseServiceVersionReq req =
                new WeChatCloudRunServiceService.WeChatUpdateCloudbaseServiceVersionReq();
        req.setEnvId("test");
        req.setVersionName("test");
        WeChatCloudRunServiceService.WeChatUpdateCloudbaseServiceVersionResp resp =
                service.updateCloudbaseServiceVersion(req);
        assertNotNull(resp);
    }

    @Test
    void deleteCloudbaseServiceVersion() {
        WeChatCloudRunServiceService.WeChatDeleteCloudbaseServiceVersionReq req =
                new WeChatCloudRunServiceService.WeChatDeleteCloudbaseServiceVersionReq();
        req.setEnvId("test");
        req.setServerName("test");
        req.setVersionName("test");
        WeChatCloudRunServiceService.WeChatDeleteCloudbaseServiceVersionResp resp =
                service.deleteCloudbaseServiceVersion(req);
        assertNotNull(resp);
    }

    @Test
    void releaseCloudbaseServiceVersion() {
        WeChatCloudRunServiceService.WeChatReleaseCloudbaseServiceVersionReq req =
                new WeChatCloudRunServiceService.WeChatReleaseCloudbaseServiceVersionReq();
        req.setEnvId("test");
        req.setServerName("test");
        req.setReleaseVersion("test");
        WeChatCloudRunServiceService.WeChatReleaseCloudbaseServiceVersionResp resp =
                service.releaseCloudbaseServiceVersion(req);
        assertNotNull(resp);
    }
}
