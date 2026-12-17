package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLeadsServiceTest extends TestBase {

    static WeChatChannelsLeadsService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLeadsService.class);
    }

    @Test
    void getleadsinfobyrequestid() {
        WeChatChannelsLeadsService.WeChatGetleadsinfobyrequestidReq req =
                new WeChatChannelsLeadsService.WeChatGetleadsinfobyrequestidReq();
        req.setRequestId("test");
        req.setVersion(0);
        WeChatChannelsLeadsService.WeChatGetleadsinfobyrequestidResp resp = service.getleadsinfobyrequestid(req);
        assertNotNull(resp);
    }

    @Test
    void getleadsinfobycomponentid() {
        WeChatChannelsLeadsService.WeChatGetleadsinfobycomponentidReq req =
                new WeChatChannelsLeadsService.WeChatGetleadsinfobycomponentidReq();
        req.setLeadsComponentId("test");
        req.setVersion(0);
        WeChatChannelsLeadsService.WeChatGetleadsinfobycomponentidResp resp = service.getleadsinfobycomponentid(req);
        assertNotNull(resp);
    }

    @Test
    void getleadsrequestid() {
        WeChatChannelsLeadsService.WeChatGetleadsrequestidReq req =
                new WeChatChannelsLeadsService.WeChatGetleadsrequestidReq();
        req.setLeadsComponentId("100234056");
        WeChatChannelsLeadsService.WeChatGetleadsrequestidResp resp = service.getleadsrequestid(req);
        assertNotNull(resp);
    }

    @Test
    void getleadscomponentpromoterecord() {
        WeChatChannelsLeadsService.WeChatGetleadscomponentpromoterecordReq req =
                new WeChatChannelsLeadsService.WeChatGetleadscomponentpromoterecordReq();
        req.setLeadsComponentId("test");
        WeChatChannelsLeadsService.WeChatGetleadscomponentpromoterecordResp resp =
                service.getleadscomponentpromoterecord(req);
        assertNotNull(resp);
    }

    @Test
    void getleadscomponentid() {
        WeChatChannelsLeadsService.WeChatGetleadscomponentidReq req =
                new WeChatChannelsLeadsService.WeChatGetleadscomponentidReq();
        WeChatChannelsLeadsService.WeChatGetleadscomponentidResp resp = service.getleadscomponentid(req);
        assertNotNull(resp);
    }
}
