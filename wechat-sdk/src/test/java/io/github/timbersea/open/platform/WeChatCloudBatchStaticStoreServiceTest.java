package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudBatchStaticStoreServiceTest extends TestBase {

    static WeChatCloudBatchStaticStoreService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudBatchStaticStoreService.class);
    }

    @Test
    void getStaticStore() {
        WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreReq req =
                new WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreReq();
        req.setEnv("test");
        WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreResp resp = service.getStaticStore(req);
        assertNotNull(resp);
    }

    @Test
    void createStaticStore() {
        WeChatCloudBatchStaticStoreService.WeChatCreateStaticStoreReq req =
                new WeChatCloudBatchStaticStoreService.WeChatCreateStaticStoreReq();
        req.setEnv("test");
        WeChatCloudBatchStaticStoreService.WeChatCreateStaticStoreResp resp = service.createStaticStore(req);
        assertNotNull(resp);
    }

    @Test
    void getUploadStaticStoreFile() {
        WeChatCloudBatchStaticStoreService.WeChatGetUploadStaticStoreFileReq req =
                new WeChatCloudBatchStaticStoreService.WeChatGetUploadStaticStoreFileReq();
        req.setEnv("test");
        req.setFilename("test");
        WeChatCloudBatchStaticStoreService.WeChatGetUploadStaticStoreFileResp resp =
                service.getUploadStaticStoreFile(req);
        assertNotNull(resp);
    }

    @Test
    void getStaticStoreFile() {
        WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreFileReq req =
                new WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreFileReq();
        req.setEnv("test");
        WeChatCloudBatchStaticStoreService.WeChatGetStaticStoreFileResp resp = service.getStaticStoreFile(req);
        assertNotNull(resp);
    }
}
