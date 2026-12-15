package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopResourceServiceTest extends TestBase {

    static WeChatShopResourceService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopResourceService.class);
    }

    @Test
    void imgUpload() {
        WeChatShopResourceService.WeChatImgUploadReq req = new WeChatShopResourceService.WeChatImgUploadReq();
        WeChatShopResourceService.WeChatImgUploadResp resp = service.imgUpload(0, 0, 0, 0, req);
        assertNotNull(resp);
    }

    @Test
    void getdatabymediaid() {
        WeChatShopResourceService.WeChatGetdatabymediaidResp resp = service.getdatabymediaid("test_media_id");
        assertNotNull(resp);
    }

    @Test
    void qualificationupload() {
        WeChatShopResourceService.WeChatQualificationuploadReq req =
                new WeChatShopResourceService.WeChatQualificationuploadReq();
        req.setMedia("test");
        WeChatShopResourceService.WeChatQualificationuploadResp resp = service.qualificationupload(req);
        assertNotNull(resp);
    }

    @Test
    void imgUploadv2() {
        WeChatShopResourceService.WeChatImgUploadv2Req req = new WeChatShopResourceService.WeChatImgUploadv2Req();
        WeChatShopResourceService.WeChatImgUploadv2Resp resp = service.imgUploadv2(0, 0, req);
        assertNotNull(resp);
    }

    @Test
    void videoInitupload() {
        WeChatShopResourceService.WeChatVideoInituploadReq req =
                new WeChatShopResourceService.WeChatVideoInituploadReq();
        req.setSceneType(0);
        req.setFileType("mp4");
        req.setFileSize(0);
        WeChatShopResourceService.WeChatVideoInituploadResp resp = service.videoInitupload(req);
        assertNotNull(resp);
    }

    @Test
    void videoUploadpart() {
        WeChatShopResourceService.WeChatVideoUploadpartReq req =
                new WeChatShopResourceService.WeChatVideoUploadpartReq();
        req.setMedia("test");
        WeChatShopResourceService.WeChatVideoUploadpartResp resp = service.videoUploadpart("VIDEO_UPLOAD_KEY", 1, req);
        assertNotNull(resp);
    }

    @Test
    void videoFinishupload() {
        WeChatShopResourceService.WeChatVideoFinishuploadReq req =
                new WeChatShopResourceService.WeChatVideoFinishuploadReq();
        req.setVideoUploadKey("test");
        req.setFinishParts(new java.util.ArrayList<>());
        okhttp3.ResponseBody resp = service.videoFinishupload(req);
        assertNotNull(resp);
    }

    @Test
    void videoGetplayinfo() {
        WeChatShopResourceService.WeChatVideoGetplayinfoResp resp = service.videoGetplayinfo("-");
        assertNotNull(resp);
    }
}
