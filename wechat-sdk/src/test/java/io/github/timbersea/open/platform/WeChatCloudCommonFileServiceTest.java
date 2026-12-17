package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonFileServiceTest extends TestBase {

    static WeChatCloudCommonFileService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonFileService.class);
    }

    @Test
    void getUploadTcbFileLink() {
        WeChatCloudCommonFileService.WeChatGetUploadTcbFileLinkReq req =
                new WeChatCloudCommonFileService.WeChatGetUploadTcbFileLinkReq();
        req.setEnv("test");
        req.setPath("test");
        WeChatCloudCommonFileService.WeChatGetUploadTcbFileLinkResp resp = service.getUploadTcbFileLink(req);
        assertNotNull(resp);
    }

    @Test
    void getDownloadTcbFileLink() {
        WeChatCloudCommonFileService.WeChatGetDownloadTcbFileLinkReq req =
                new WeChatCloudCommonFileService.WeChatGetDownloadTcbFileLinkReq();
        req.setEnv("test");
        req.setFileList(new java.util.ArrayList<>());
        WeChatCloudCommonFileService.WeChatGetDownloadTcbFileLinkResp resp = service.getDownloadTcbFileLink(req);
        assertNotNull(resp);
    }

    @Test
    void deleteTcbCloudFile() {
        WeChatCloudCommonFileService.WeChatDeleteTcbCloudFileReq req =
                new WeChatCloudCommonFileService.WeChatDeleteTcbCloudFileReq();
        req.setEnv("test");
        req.setFileidList(new java.util.ArrayList<>());
        WeChatCloudCommonFileService.WeChatDeleteTcbCloudFileResp resp = service.deleteTcbCloudFile(req);
        assertNotNull(resp);
    }
}
