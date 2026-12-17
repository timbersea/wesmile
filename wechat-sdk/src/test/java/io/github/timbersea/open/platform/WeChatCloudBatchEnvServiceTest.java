package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudBatchEnvServiceTest extends TestBase {

    static WeChatCloudBatchEnvService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudBatchEnvService.class);
    }

    @Test
    void changeTcbEnv() {
        WeChatCloudBatchEnvService.WeChatChangeTcbEnvReq req = new WeChatCloudBatchEnvService.WeChatChangeTcbEnvReq();
        req.setEnv("test");
        WeChatCloudBatchEnvService.WeChatChangeTcbEnvResp resp = service.changeTcbEnv(req);
        assertNotNull(resp);
    }

    @Test
    void setCloudAccessToken() {
        WeChatCloudBatchEnvService.WeChatSetCloudAccessTokenReq req =
                new WeChatCloudBatchEnvService.WeChatSetCloudAccessTokenReq();
        req.setAction("all");
        req.setOpen(false);
        req.setApiWhitelist(new java.util.ArrayList<>());
        req.setEnv("test");
        req.setVersion(0);
        WeChatCloudBatchEnvService.WeChatSetCloudAccessTokenResp resp = service.setCloudAccessToken(req);
        assertNotNull(resp);
    }

    @Test
    void getShareCloudbaseEnv() {
        WeChatCloudBatchEnvService.WeChatGetShareCloudbaseEnvReq req =
                new WeChatCloudBatchEnvService.WeChatGetShareCloudbaseEnvReq();
        req.setAppids(new java.util.ArrayList<>());
        req.setSourceType(0);
        WeChatCloudBatchEnvService.WeChatGetShareCloudbaseEnvResp resp = service.getShareCloudbaseEnv(req);
        assertNotNull(resp);
    }

    @Test
    void getTcbEnvList() {
        WeChatCloudBatchEnvService.WeChatGetTcbEnvListResp resp = service.getTcbEnvList();
        assertNotNull(resp);
    }

    @Test
    void createTcbEnv() {
        WeChatCloudBatchEnvService.WeChatCreateTcbEnvReq req = new WeChatCloudBatchEnvService.WeChatCreateTcbEnvReq();
        req.setAlias("test");
        req.setEnvType("test");
        WeChatCloudBatchEnvService.WeChatCreateTcbEnvResp resp = service.createTcbEnv(req);
        assertNotNull(resp);
    }

    @Test
    void shareCloudbaseEnv() {
        WeChatCloudBatchEnvService.WeChatShareCloudbaseEnvReq req =
                new WeChatCloudBatchEnvService.WeChatShareCloudbaseEnvReq();
        req.setData(new java.util.ArrayList<>());
        req.setSourceType(0);
        WeChatCloudBatchEnvService.WeChatShareCloudbaseEnvResp resp = service.shareCloudbaseEnv(req);
        assertNotNull(resp);
    }

    @Test
    void unshareCloudbaseEnv() {
        WeChatCloudBatchEnvService.WeChatUnshareCloudbaseEnvReq req =
                new WeChatCloudBatchEnvService.WeChatUnshareCloudbaseEnvReq();
        req.setData(new java.util.ArrayList<>());
        req.setSourceType(0);
        WeChatCloudBatchEnvService.WeChatUnshareCloudbaseEnvResp resp = service.unshareCloudbaseEnv(req);
        assertNotNull(resp);
    }
}
