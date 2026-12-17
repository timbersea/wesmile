package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpWeAnalysisServiceTest extends TestBase {

    static WeChatMpWeAnalysisService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpWeAnalysisService.class);
    }

    @Test
    void weDataGetLoginConfig() {
        WeChatMpWeAnalysisService.WeChatWeDataGetLoginConfigResp resp = service.weDataGetLoginConfig();
        assertNotNull(resp);
    }

    @Test
    void weDataSetLoginConfig() {
        WeChatMpWeAnalysisService.WeChatWeDataSetLoginConfigReq req =
                new WeChatMpWeAnalysisService.WeChatWeDataSetLoginConfigReq();
        req.setSetType(0);
        WeChatMpWeAnalysisService.WeChatWeDataSetLoginConfigResp resp = service.weDataSetLoginConfig(req);
        assertNotNull(resp);
    }

    @Test
    void weDataGetPermList() {
        WeChatMpWeAnalysisService.WeChatWeDataGetPermListResp resp = service.weDataGetPermList();
        assertNotNull(resp);
    }

    @Test
    void weDataSetUserPerm() {
        WeChatMpWeAnalysisService.WeChatWeDataSetUserPermReq req =
                new WeChatMpWeAnalysisService.WeChatWeDataSetUserPermReq();
        req.setUid("test");
        req.setPerm(new java.util.ArrayList<>());
        WeChatMpWeAnalysisService.WeChatWeDataSetUserPermResp resp = service.weDataSetUserPerm(req);
        assertNotNull(resp);
    }

    @Test
    void weDataQueryBindList() {
        WeChatMpWeAnalysisService.WeChatWeDataQueryBindListResp resp = service.weDataQueryBindList();
        assertNotNull(resp);
    }

    @Test
    void weDataUnbindUser() {
        WeChatMpWeAnalysisService.WeChatWeDataUnbindUserReq req =
                new WeChatMpWeAnalysisService.WeChatWeDataUnbindUserReq();
        req.setUid("test");
        WeChatMpWeAnalysisService.WeChatWeDataUnbindUserResp resp = service.weDataUnbindUser(req);
        assertNotNull(resp);
    }

    @Test
    void wedataLogin() {
        WeChatMpWeAnalysisService.WeChatWedataLoginReq req = new WeChatMpWeAnalysisService.WeChatWedataLoginReq();
        req.setUserSession("test");
        req.setUid("test");
        req.setClientIp("test");
        req.setUserAgent("test");
        WeChatMpWeAnalysisService.WeChatWedataLoginResp resp = service.wedataLogin(req);
        assertNotNull(resp);
    }
}
