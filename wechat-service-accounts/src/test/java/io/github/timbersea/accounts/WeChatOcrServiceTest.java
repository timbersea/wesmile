package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatOcrService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatOcrServiceTest extends TestBase {

    static WeChatOcrService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatOcrService.class);
    }

    @Test
    void menuOcr() {
        WeChatOcrService.WeChatMenuOcrReq req = new WeChatOcrService.WeChatMenuOcrReq();
        WeChatOcrService.WeChatMenuOcrResp resp = service.menuOcr("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void commocr() {
        WeChatOcrService.WeChatCommocrReq req = new WeChatOcrService.WeChatCommocrReq();
        WeChatOcrService.WeChatCommocrResp resp = service.commocr("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void drivingocr() {
        WeChatOcrService.WeChatDrivingocrReq req = new WeChatOcrService.WeChatDrivingocrReq();
        req.setImg("test");
        WeChatOcrService.WeChatDrivingocrResp resp = service.drivingocr("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void bankcardOcr() {
        WeChatOcrService.WeChatBankcardOcrReq req = new WeChatOcrService.WeChatBankcardOcrReq();
        req.setImg("test");
        WeChatOcrService.WeChatBankcardOcrResp resp = service.bankcardOcr("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void bizlicenseOcr() {
        WeChatOcrService.WeChatBizlicenseOcrReq req = new WeChatOcrService.WeChatBizlicenseOcrReq();
        req.setImg("test");
        WeChatOcrService.WeChatBizlicenseOcrResp resp = service.bizlicenseOcr("https://example.com/test.png", req);
        assertNotNull(resp);
    }

    @Test
    void drivinglicenseocr() {
        WeChatOcrService.WeChatDrivinglicenseocrReq req = new WeChatOcrService.WeChatDrivinglicenseocrReq();
        req.setImg("test");
        WeChatOcrService.WeChatDrivinglicenseocrResp resp = service.drivinglicenseocr("https://example.com/test.png",
                req);
        assertNotNull(resp);
    }

    @Test
    void idcardOcr() {
        WeChatOcrService.WeChatIdcardOcrReq req = new WeChatOcrService.WeChatIdcardOcrReq();
        WeChatOcrService.WeChatIdcardOcrResp resp = service.idcardOcr("https://example.com/test.png", req);
        assertNotNull(resp);
    }
}
