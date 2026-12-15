package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatImageService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatImageServiceTest extends TestBase {

    static WeChatImageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatImageService.class);
    }

    @Test
    void imgAiCrop() {
        WeChatImageService.WeChatImgAiCropReq req = new WeChatImageService.WeChatImgAiCropReq();
        WeChatImageService.WeChatImgAiCropResp resp = service.imgAiCrop("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void imgQrcode() {
        WeChatImageService.WeChatImgQrcodeReq req = new WeChatImageService.WeChatImgQrcodeReq();
        WeChatImageService.WeChatImgQrcodeResp resp = service.imgQrcode("https://example.com/test.png", req);
        assertNotNull(resp);
    }
}
