package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudBatchStorageServiceTest extends TestBase {

    static WeChatCloudBatchStorageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudBatchStorageService.class);
    }

    @Test
    void getUploadFileLink() {
        WeChatCloudBatchStorageService.WeChatGetUploadFileLinkReq req =
                new WeChatCloudBatchStorageService.WeChatGetUploadFileLinkReq();
        req.setEnv("test");
        req.setPath("test");
        WeChatCloudBatchStorageService.WeChatGetUploadFileLinkResp resp = service.getUploadFileLink(req);
        assertNotNull(resp);
    }

    @Test
    void deleteTcbFile() {
        WeChatCloudBatchStorageService.WeChatDeleteTcbFileReq req =
                new WeChatCloudBatchStorageService.WeChatDeleteTcbFileReq();
        req.setEnv("test");
        req.setFileidList(new java.util.ArrayList<>());
        WeChatCloudBatchStorageService.WeChatDeleteTcbFileResp resp = service.deleteTcbFile(req);
        assertNotNull(resp);
    }

    @Test
    void getTcbFile() {
        WeChatCloudBatchStorageService.WeChatGetTcbFileReq req =
                new WeChatCloudBatchStorageService.WeChatGetTcbFileReq();
        req.setEnv("test");
        WeChatCloudBatchStorageService.WeChatGetTcbFileResp resp = service.getTcbFile(req);
        assertNotNull(resp);
    }

    @Test
    void getDownloadFileLink() {
        WeChatCloudBatchStorageService.WeChatGetDownloadFileLinkReq req =
                new WeChatCloudBatchStorageService.WeChatGetDownloadFileLinkReq();
        req.setEnv("test");
        req.setFileList(new java.util.ArrayList<>());
        WeChatCloudBatchStorageService.WeChatGetDownloadFileLinkResp resp = service.getDownloadFileLink(req);
        assertNotNull(resp);
    }
}
