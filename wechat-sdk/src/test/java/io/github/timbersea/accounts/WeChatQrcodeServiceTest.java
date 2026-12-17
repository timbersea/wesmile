package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatQrcodeService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatQrcodeServiceTest extends TestBase {

    static WeChatQrcodeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatQrcodeService.class);
    }

    @Test
    void createQRCode() {
        WeChatQrcodeService.WeChatCreateQRCodeReq req = new WeChatQrcodeService.WeChatCreateQRCodeReq();
        req.setActionName("QR_SCENE");
        req.setActionInfo(new WeChatQrcodeService.WeChatCreateQRCodeReqActionInfo());
        WeChatQrcodeService.WeChatCreateQRCodeResp resp = service.createQRCode(req);
        assertNotNull(resp);
    }
}
