package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatMassMessageService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMassMessageServiceTest extends TestBase {

    static WeChatMassMessageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMassMessageService.class);
    }

    @Test
    void uploadImage() {
        WeChatMassMessageService.WeChatUploadImageResp resp =
                service.uploadImage(okhttp3.MultipartBody.Part.createFormData("media", "test.txt",
                        okhttp3.RequestBody.create("test", okhttp3.MediaType.parse("text/plain"))));
        assertNotNull(resp);
    }

    @Test
    void deleteMassMsg() {
        WeChatMassMessageService.WeChatDeleteMassMsgReq req = new WeChatMassMessageService.WeChatDeleteMassMsgReq();
        req.setArticleIdx(0);
        WeChatMassMessageService.WeChatDeleteMassMsgResp resp = service.deleteMassMsg(req);
        assertNotNull(resp);
    }

    @Test
    void getSpeed() {
        WeChatMassMessageService.WeChatGetSpeedResp resp = service.getSpeed();
        assertNotNull(resp);
    }

    @Test
    void massmsgget() {
        WeChatMassMessageService.WeChatMassmsggetReq req = new WeChatMassMessageService.WeChatMassmsggetReq();
        req.setMsgId("test");
        WeChatMassMessageService.WeChatMassmsggetResp resp = service.massmsgget(req);
        assertNotNull(resp);
    }

    @Test
    void massSend() {
        WeChatMassMessageService.WeChatMassSendReq req = new WeChatMassMessageService.WeChatMassSendReq();
        req.setTouser(new java.util.ArrayList<>());
        req.setMsgtype("test");
        WeChatMassMessageService.WeChatMassSendResp resp = service.massSend(req);
        assertNotNull(resp);
    }

    @Test
    void preview() {
        WeChatMassMessageService.WeChatPreviewReq req = new WeChatMassMessageService.WeChatPreviewReq();
        req.setMsgtype("test");
        WeChatMassMessageService.WeChatPreviewResp resp = service.preview(req);
        assertNotNull(resp);
    }

    @Test
    void sendAll() {
        WeChatMassMessageService.WeChatSendAllReq req = new WeChatMassMessageService.WeChatSendAllReq();
        req.setFilter(new WeChatMassMessageService.WeChatSendAllReqFilter());
        req.setMsgtype("test");
        WeChatMassMessageService.WeChatSendAllResp resp = service.sendAll(req);
        assertNotNull(resp);
    }

    @Test
    void setSpeed() {
        WeChatMassMessageService.WeChatSetSpeedReq req = new WeChatMassMessageService.WeChatSetSpeedReq();
        req.setSpeed(0);
        WeChatMassMessageService.WeChatSetSpeedResp resp = service.setSpeed(req);
        assertNotNull(resp);
    }

    @Test
    void uploadnewsmsg() {
        WeChatMassMessageService.WeChatUploadnewsmsgReq req = new WeChatMassMessageService.WeChatUploadnewsmsgReq();
        req.setArticles(new java.util.ArrayList<>());
        WeChatMassMessageService.WeChatUploadnewsmsgResp resp = service.uploadnewsmsg(req);
        assertNotNull(resp);
    }
}
