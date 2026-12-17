package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpDomainServiceTest extends TestBase {

    static WeChatMpDomainService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpDomainService.class);
    }

    @Test
    void modifyServerDomain() {
        WeChatMpDomainService.WeChatModifyServerDomainReq req = new WeChatMpDomainService.WeChatModifyServerDomainReq();
        req.setAction("all");
        req.setRequestdomain(new java.util.ArrayList<>());
        req.setWsrequestdomain(new java.util.ArrayList<>());
        req.setUploaddomain(new java.util.ArrayList<>());
        req.setDownloaddomain(new java.util.ArrayList<>());
        req.setUdpdomain(new java.util.ArrayList<>());
        req.setTcpdomain(new java.util.ArrayList<>());
        WeChatMpDomainService.WeChatModifyServerDomainResp resp = service.modifyServerDomain(req);
        assertNotNull(resp);
    }

    @Test
    void modifyJumpDomain() {
        WeChatMpDomainService.WeChatModifyJumpDomainReq req = new WeChatMpDomainService.WeChatModifyJumpDomainReq();
        WeChatMpDomainService.WeChatModifyJumpDomainResp resp = service.modifyJumpDomain(req);
        assertNotNull(resp);
    }

    @Test
    void modifyServerDomainDirectly() {
        WeChatMpDomainService.WeChatModifyServerDomainDirectlyReq req =
                new WeChatMpDomainService.WeChatModifyServerDomainDirectlyReq();
        req.setAction("all");
        req.setRequestdomain(new java.util.ArrayList<>());
        req.setWsrequestdomain(new java.util.ArrayList<>());
        req.setUploaddomain(new java.util.ArrayList<>());
        req.setDownloaddomain(new java.util.ArrayList<>());
        req.setUdpdomain(new java.util.ArrayList<>());
        req.setTcpdomain(new java.util.ArrayList<>());
        WeChatMpDomainService.WeChatModifyServerDomainDirectlyResp resp = service.modifyServerDomainDirectly(req);
        assertNotNull(resp);
    }

    @Test
    void getJumpDomainConfirmFile() {
        WeChatMpDomainService.WeChatGetJumpDomainConfirmFileResp resp = service.getJumpDomainConfirmFile();
        assertNotNull(resp);
    }

    @Test
    void modifyJumpDomainDirectly() {
        WeChatMpDomainService.WeChatModifyJumpDomainDirectlyReq req =
                new WeChatMpDomainService.WeChatModifyJumpDomainDirectlyReq();
        req.setAction("all");
        req.setWebviewdomain(new java.util.ArrayList<>());
        WeChatMpDomainService.WeChatModifyJumpDomainDirectlyResp resp = service.modifyJumpDomainDirectly(req);
        assertNotNull(resp);
    }

    @Test
    void getEffectiveServerDomain() {
        WeChatMpDomainService.WeChatGetEffectiveServerDomainResp resp = service.getEffectiveServerDomain();
        assertNotNull(resp);
    }

    @Test
    void getEffectiveJumpDomain() {
        WeChatMpDomainService.WeChatGetEffectiveJumpDomainResp resp = service.getEffectiveJumpDomain();
        assertNotNull(resp);
    }

    @Test
    void getPrefetchDomain() {
        WeChatMpDomainService.WeChatGetPrefetchDomainResp resp = service.getPrefetchDomain();
        assertNotNull(resp);
    }

    @Test
    void setPrefetchDomain() {
        WeChatMpDomainService.WeChatSetPrefetchDomainReq req = new WeChatMpDomainService.WeChatSetPrefetchDomainReq();
        req.setPrefetchDnsDomain(new WeChatMpDomainService.WeChatSetPrefetchDomainReqPrefetchDnsDomain());
        WeChatMpDomainService.WeChatSetPrefetchDomainResp resp = service.setPrefetchDomain(req);
        assertNotNull(resp);
    }
}
