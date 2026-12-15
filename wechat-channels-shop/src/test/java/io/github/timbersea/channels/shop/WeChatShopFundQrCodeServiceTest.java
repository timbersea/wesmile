package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopFundQrCodeServiceTest extends TestBase {

    static WeChatShopFundQrCodeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopFundQrCodeService.class);
    }

    @Test
    void ecgetqrcode() {
        WeChatShopFundQrCodeService.WeChatEcgetqrcodeReq req = new WeChatShopFundQrCodeService.WeChatEcgetqrcodeReq();
        req.setQrcodeTicket("05ba627d5b73b6f3ef0dcfc7");
        WeChatShopFundQrCodeService.WeChatEcgetqrcodeResp resp = service.ecgetqrcode(req);
        assertNotNull(resp);
    }

    @Test
    void eccheckqrcode() {
        WeChatShopFundQrCodeService.WeChatEccheckqrcodeReq req =
                new WeChatShopFundQrCodeService.WeChatEccheckqrcodeReq();
        req.setQrcodeTicket("test");
        WeChatShopFundQrCodeService.WeChatEccheckqrcodeResp resp = service.eccheckqrcode(req);
        assertNotNull(resp);
    }
}
