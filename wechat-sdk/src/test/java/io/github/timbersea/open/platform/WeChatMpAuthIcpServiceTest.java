package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpAuthIcpServiceTest extends TestBase {

    static WeChatMpAuthIcpService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpAuthIcpService.class);
    }

    @Test
    void submitAuthAndIcp() {
        WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReq req = new WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReq();
        req.setAuthData(new WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReqAuthData());
        req.setIcpSubject(new WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReqIcpSubject());
        req.setIcpApplets(new WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReqIcpApplets());
        req.setIcpMaterials(new WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpReqIcpMaterials());
        WeChatMpAuthIcpService.WeChatSubmitAuthAndIcpResp resp = service.submitAuthAndIcp(req);
        assertNotNull(resp);
    }

    @Test
    void queryAuthAndIcp() {
        WeChatMpAuthIcpService.WeChatQueryAuthAndIcpReq req = new WeChatMpAuthIcpService.WeChatQueryAuthAndIcpReq();
        req.setProcedureId("test");
        WeChatMpAuthIcpService.WeChatQueryAuthAndIcpResp resp = service.queryAuthAndIcp(req);
        assertNotNull(resp);
    }
}
