package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatThirdPartyDomainServiceTest extends TestBase {

    static WeChatThirdPartyDomainService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatThirdPartyDomainService.class);
    }

    @Test
    void modifyThirdpartyServerDomain() {
        WeChatThirdPartyDomainService.WeChatModifyThirdpartyServerDomainReq req =
                new WeChatThirdPartyDomainService.WeChatModifyThirdpartyServerDomainReq();
        req.setAction("all");
        WeChatThirdPartyDomainService.WeChatModifyThirdpartyServerDomainResp resp =
                service.modifyThirdpartyServerDomain(req);
        assertNotNull(resp);
    }

    @Test
    void getThirdpartyJumpDomainConfirmFile() {
        WeChatThirdPartyDomainService.WeChatGetThirdpartyJumpDomainConfirmFileResp resp =
                service.getThirdpartyJumpDomainConfirmFile();
        assertNotNull(resp);
    }

    @Test
    void modifyThirdpartyJumpDomain() {
        WeChatThirdPartyDomainService.WeChatModifyThirdpartyJumpDomainReq req =
                new WeChatThirdPartyDomainService.WeChatModifyThirdpartyJumpDomainReq();
        req.setAction("all");
        WeChatThirdPartyDomainService.WeChatModifyThirdpartyJumpDomainResp resp =
                service.modifyThirdpartyJumpDomain(req);
        assertNotNull(resp);
    }
}
