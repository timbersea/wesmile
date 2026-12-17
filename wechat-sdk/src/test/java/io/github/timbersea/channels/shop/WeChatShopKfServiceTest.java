package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopKfServiceTest extends TestBase {

    static WeChatShopKfService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopKfService.class);
    }

    @Test
    void cosupload() {
        WeChatShopKfService.WeChatCosuploadReq req = new WeChatShopKfService.WeChatCosuploadReq();
        req.setMsgType("file");
        req.setOpenId("o7eep4jVQelr2eyoDSmE1xxxxxx");
        req.setFile("postman-cloud:///xxxx-xxxx-xxxx-xxx-xxxx");
        WeChatShopKfService.WeChatCosuploadResp resp = service.cosupload(req);
        assertNotNull(resp);
    }

    @Test
    void sendmsg() {
        WeChatShopKfService.WeChatSendmsgReq req = new WeChatShopKfService.WeChatSendmsgReq();
        req.setOpenId("o7eep4jVQelr2eyoDSmE1xxxxxx");
        req.setMsgType("file");
        req.setText(new WeChatShopKfService.WeChatSendmsgReqText());
        req.setImage(new WeChatShopKfService.WeChatSendmsgReqImage());
        req.setVideo(new WeChatShopKfService.WeChatSendmsgReqVideo());
        req.setProductShare(new WeChatShopKfService.WeChatSendmsgReqProductShare());
        req.setOrderShare(new WeChatShopKfService.WeChatSendmsgReqOrderShare());
        req.setFile(new WeChatShopKfService.WeChatSendmsgReqFile());
        WeChatShopKfService.WeChatSendmsgResp resp = service.sendmsg(req);
        assertNotNull(resp);
    }
}
