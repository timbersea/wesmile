package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatQrcodeJumpService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatQrcodeJumpServiceTest extends TestBase {

    static WeChatQrcodeJumpService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatQrcodeJumpService.class);
    }

    @Test
    void qrcodeJumpGet() {
        WeChatQrcodeJumpService.WeChatQrcodeJumpGetReq req = new WeChatQrcodeJumpService.WeChatQrcodeJumpGetReq();
        req.setAppid(appid);
        req.setGetType(0);
        WeChatQrcodeJumpService.WeChatQrcodeJumpGetResp resp = service.qrcodeJumpGet(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpAdd() {
        WeChatQrcodeJumpService.WeChatQrcodeJumpAddReq req = new WeChatQrcodeJumpService.WeChatQrcodeJumpAddReq();
        req.setPrefix("http://weixin.qq.com/q/kZgfwMTm72Wxxxx");
        req.setAppid(appid);
        req.setPath("pages/index/index");
        req.setIsEdit(0);
        req.setOpenVersion(0);
        req.setPermitSubRule(0);
        WeChatQrcodeJumpService.WeChatQrcodeJumpAddResp resp = service.qrcodeJumpAdd(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpPublish() {
        WeChatQrcodeJumpService.WeChatQrcodeJumpPublishReq req =
                new WeChatQrcodeJumpService.WeChatQrcodeJumpPublishReq();
        req.setPrefix("test");
        WeChatQrcodeJumpService.WeChatQrcodeJumpPublishResp resp = service.qrcodeJumpPublish(req);
        assertNotNull(resp);
    }

    @Test
    void qrcodeJumpDelete() {
        WeChatQrcodeJumpService.WeChatQrcodeJumpDeleteReq req = new WeChatQrcodeJumpService.WeChatQrcodeJumpDeleteReq();
        req.setPrefix("test");
        req.setAppid(appid);
        WeChatQrcodeJumpService.WeChatQrcodeJumpDeleteResp resp = service.qrcodeJumpDelete(req);
        assertNotNull(resp);
    }
}
