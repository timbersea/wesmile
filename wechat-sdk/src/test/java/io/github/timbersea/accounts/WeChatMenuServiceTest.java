package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatMenuService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMenuServiceTest extends TestBase {

    static WeChatMenuService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMenuService.class);
    }

    @Test
    void createCustomMenu() {
        WeChatMenuService.WeChatCreateCustomMenuReq req = new WeChatMenuService.WeChatCreateCustomMenuReq();
        req.setButton(new java.util.ArrayList<>());
        WeChatMenuService.WeChatCreateCustomMenuResp resp = service.createCustomMenu(req);
        assertNotNull(resp);
    }

    @Test
    void getCurrentSelfmenuInfo() {
        WeChatMenuService.WeChatGetCurrentSelfmenuInfoResp resp = service.getCurrentSelfmenuInfo();
        assertNotNull(resp);
    }

    @Test
    void getMenu() {
        WeChatMenuService.WeChatGetMenuResp resp = service.getMenu();
        assertNotNull(resp);
    }

    @Test
    void deleteMenu() {
        WeChatMenuService.WeChatDeleteMenuResp resp = service.deleteMenu();
        assertNotNull(resp);
    }

    @Test
    void addConditionalMenu() {
        WeChatMenuService.WeChatAddConditionalMenuReq req = new WeChatMenuService.WeChatAddConditionalMenuReq();
        req.setButton(new java.util.ArrayList<>());
        req.setMatchrule(new WeChatMenuService.WeChatAddConditionalMenuReqMatchrule());
        WeChatMenuService.WeChatAddConditionalMenuResp resp = service.addConditionalMenu(req);
        assertNotNull(resp);
    }

    @Test
    void deleteConditionalMenu() {
        WeChatMenuService.WeChatDeleteConditionalMenuReq req = new WeChatMenuService.WeChatDeleteConditionalMenuReq();
        req.setMenuid("208379533");
        WeChatMenuService.WeChatDeleteConditionalMenuResp resp = service.deleteConditionalMenu(req);
        assertNotNull(resp);
    }

    @Test
    void tryMatchMenu() {
        WeChatMenuService.WeChatTryMatchMenuReq req = new WeChatMenuService.WeChatTryMatchMenuReq();
        req.setUserId("weixin");
        WeChatMenuService.WeChatTryMatchMenuResp resp = service.tryMatchMenu(req);
        assertNotNull(resp);
    }
}
