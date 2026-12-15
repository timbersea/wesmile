package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatSubscribeNotifyService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatSubscribeNotifyServiceTest extends TestBase {

    static WeChatSubscribeNotifyService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatSubscribeNotifyService.class);
    }

    @Test
    void delwxanewtemplate() {
        WeChatSubscribeNotifyService.WeChatDelwxanewtemplateReq req =
                new WeChatSubscribeNotifyService.WeChatDelwxanewtemplateReq();
        req.setPriTmplId("test");
        WeChatSubscribeNotifyService.WeChatDelwxanewtemplateResp resp = service.delwxanewtemplate(req);
        assertNotNull(resp);
    }

    @Test
    void getCategory() {
        WeChatSubscribeNotifyService.WeChatGetCategoryResp resp = service.getCategory();
        assertNotNull(resp);
    }

    @Test
    void getpubnewtemplatekeywords() {
        WeChatSubscribeNotifyService.WeChatGetpubnewtemplatekeywordsResp resp = service.getpubnewtemplatekeywords(
                "test");
        assertNotNull(resp);
    }

    @Test
    void getPubNewTemplatetitles() {
        WeChatSubscribeNotifyService.WeChatGetPubNewTemplatetitlesResp resp = service.getPubNewTemplatetitles("test",
                0, 0);
        assertNotNull(resp);
    }

    @Test
    void getwxapubnewtemplate() {
        WeChatSubscribeNotifyService.WeChatGetwxapubnewtemplateResp resp = service.getwxapubnewtemplate();
        assertNotNull(resp);
    }

    @Test
    void addwxanewtemplate() {
        WeChatSubscribeNotifyService.WeChatAddwxanewtemplateReq req =
                new WeChatSubscribeNotifyService.WeChatAddwxanewtemplateReq();
        req.setTid("test");
        req.setKidList("test");
        req.setSceneDesc("test");
        WeChatSubscribeNotifyService.WeChatAddwxanewtemplateResp resp = service.addwxanewtemplate(req);
        assertNotNull(resp);
    }

    @Test
    void sendNewSubscribeMsg() {
        WeChatSubscribeNotifyService.WeChatSendNewSubscribeMsgReq req =
                new WeChatSubscribeNotifyService.WeChatSendNewSubscribeMsgReq();
        req.setTemplateId("test");
        req.setTouser("test");
        req.setData(new WeChatSubscribeNotifyService.WeChatSendNewSubscribeMsgReqData());
        req.setMiniprogramState("test");
        req.setLang("test");
        WeChatSubscribeNotifyService.WeChatSendNewSubscribeMsgResp resp = service.sendNewSubscribeMsg(req);
        assertNotNull(resp);
    }
}
