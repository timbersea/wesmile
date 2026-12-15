package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpQrcodeJumpServiceTest extends TestBase {

    static WeChatMpQrcodeJumpService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpQrcodeJumpService.class);
    }

    @Test
    void qrcodeJumpGet() {
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpGetReq req = new WeChatMpQrcodeJumpService.WeChatQrcodeJumpGetReq();
        req.setAppid(appid);
        req.setGetType(0);
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpGetResp resp = service.qrcodeJumpGet(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpAdd() {
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpAddReq req = new WeChatMpQrcodeJumpService.WeChatQrcodeJumpAddReq();
        req.setPrefix("http://weixin.qq.com/q/kZgfwMTm72Wxxxx");
        req.setAppid(appid);
        req.setPath("pages/index/index");
        req.setIsEdit(0);
        req.setOpenVersion(0);
        req.setPermitSubRule(0);
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpAddResp resp = service.qrcodeJumpAdd(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpPublish() {
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpPublishReq req =
                new WeChatMpQrcodeJumpService.WeChatQrcodeJumpPublishReq();
        req.setPrefix("test");
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpPublishResp resp = service.qrcodeJumpPublish(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpDelete() {
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpDeleteReq req =
                new WeChatMpQrcodeJumpService.WeChatQrcodeJumpDeleteReq();
        req.setPrefix("test");
        req.setAppid(appid);
        WeChatMpQrcodeJumpService.WeChatQrcodeJumpDeleteResp resp = service.qrcodeJumpDelete(req);
        assertNotNull(resp);
    }

    @Test
    void downloadQRCodeText() {
        WeChatMpQrcodeJumpService.WeChatDownloadQRCodeTextResp resp = service.downloadQRCodeText();
        assertNotNull(resp);
    }
}
