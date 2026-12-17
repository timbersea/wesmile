package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatRegisterBetaServiceTest extends TestBase {

    static WeChatRegisterBetaService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatRegisterBetaService.class);
    }

    @Test
    void modifyBetaMiniprogramNickName() {
        WeChatRegisterBetaService.WeChatModifyBetaMiniprogramNickNameReq req =
                new WeChatRegisterBetaService.WeChatModifyBetaMiniprogramNickNameReq();
        req.setName("test_name");
        WeChatRegisterBetaService.WeChatModifyBetaMiniprogramNickNameResp resp =
                service.modifyBetaMiniprogramNickName(req);
        assertNotNull(resp);
    }

    @Test
    void verfifyBetaMiniprogram() {
        WeChatRegisterBetaService.WeChatVerfifyBetaMiniprogramReq req =
                new WeChatRegisterBetaService.WeChatVerfifyBetaMiniprogramReq();
        req.setVerifyInfo(new WeChatRegisterBetaService.WeChatVerfifyBetaMiniprogramReqVerifyInfo());
        WeChatRegisterBetaService.WeChatVerfifyBetaMiniprogramResp resp = service.verfifyBetaMiniprogram(req);
        assertNotNull(resp);
    }

    @Test
    void registerBetaMiniprogram() {
        WeChatRegisterBetaService.WeChatRegisterBetaMiniprogramReq req =
                new WeChatRegisterBetaService.WeChatRegisterBetaMiniprogramReq();
        req.setName("test_name");
        req.setOpenid("oTestOpenid");
        WeChatRegisterBetaService.WeChatRegisterBetaMiniprogramResp resp = service.registerBetaMiniprogram(req);
        assertNotNull(resp);
    }

    @Test
    void fastnormalizebetaweapp() {
        WeChatRegisterBetaService.WeChatFastnormalizebetaweappReq req =
                new WeChatRegisterBetaService.WeChatFastnormalizebetaweappReq();
        req.setComponentPhone("test");
        req.setNewVersion(false);
        WeChatRegisterBetaService.WeChatFastnormalizebetaweappResp resp = service.fastnormalizebetaweapp("all", req);
        assertNotNull(resp);
    }
}
