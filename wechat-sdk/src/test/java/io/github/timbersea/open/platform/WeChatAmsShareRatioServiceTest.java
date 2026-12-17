package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsShareRatioServiceTest extends TestBase {

    static WeChatAmsShareRatioService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsShareRatioService.class);
    }

    @Test
    void setShareRatio() {
        WeChatAmsShareRatioService.WeChatSetShareRatioReq req = new WeChatAmsShareRatioService.WeChatSetShareRatioReq();
        req.setShareRatio(0);
        WeChatAmsShareRatioService.WeChatSetShareRatioResp resp = service.setShareRatio(req);
        assertNotNull(resp);
    }

    @Test
    void getShareRatio() {
        WeChatAmsShareRatioService.WeChatGetShareRatioReq req = new WeChatAmsShareRatioService.WeChatGetShareRatioReq();
        req.setAppid(appid);
        WeChatAmsShareRatioService.WeChatGetShareRatioResp resp = service.getShareRatio(req);
        assertNotNull(resp);
    }

    @Test
    void setCustomShareRatio() {
        WeChatAmsShareRatioService.WeChatSetCustomShareRatioReq req =
                new WeChatAmsShareRatioService.WeChatSetCustomShareRatioReq();
        req.setShareRatio(0);
        req.setAppid(appid);
        WeChatAmsShareRatioService.WeChatSetCustomShareRatioResp resp = service.setCustomShareRatio(req);
        assertNotNull(resp);
    }

    @Test
    void getCustomShareRatio() {
        WeChatAmsShareRatioService.WeChatGetCustomShareRatioReq req =
                new WeChatAmsShareRatioService.WeChatGetCustomShareRatioReq();
        req.setAppid(appid);
        WeChatAmsShareRatioService.WeChatGetCustomShareRatioResp resp = service.getCustomShareRatio(req);
        assertNotNull(resp);
    }
}
