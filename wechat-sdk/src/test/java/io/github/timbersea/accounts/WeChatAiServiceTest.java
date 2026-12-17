package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatAiService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAiServiceTest extends TestBase {

    static WeChatAiService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAiService.class);
    }

    @Test
    void translateContent() {
        WeChatAiService.WeChatTranslateContentReq req = new WeChatAiService.WeChatTranslateContentReq();
        req.setContent("test");
        WeChatAiService.WeChatTranslateContentResp resp = service.translateContent("zh_CN", "en", req);
        assertNotNull(resp);
    }

    @Test
    void addVoiceTorecoForText() {
        WeChatAiService.WeChatAddVoiceTorecoForTextReq req = new WeChatAiService.WeChatAddVoiceTorecoForTextReq();
        req.setMedia("test");
        WeChatAiService.WeChatAddVoiceTorecoForTextResp resp = service.addVoiceTorecoForText("mp3", "xxxxxx", "zh_CN"
                , req);
        assertNotNull(resp);
    }

    @Test
    void queryRecoResultForText() {
        WeChatAiService.WeChatQueryRecoResultForTextResp resp = service.queryRecoResultForText("xxxxxx", "zh_CN");
        assertNotNull(resp);
    }
}
