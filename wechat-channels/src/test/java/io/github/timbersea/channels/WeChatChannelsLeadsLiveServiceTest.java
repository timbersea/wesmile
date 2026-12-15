package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLeadsLiveServiceTest extends TestBase {

    static WeChatChannelsLeadsLiveService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLeadsLiveService.class);
    }

    @Test
    void getfinderattrbyappid() {
        WeChatChannelsLeadsLiveService.WeChatGetfinderattrbyappidResp resp = service.getfinderattrbyappid();
        assertNotNull(resp);
    }

    @Test
    void getfinderlivedatalist() {
        WeChatChannelsLeadsLiveService.WeChatGetfinderlivedatalistReq req =
                new WeChatChannelsLeadsLiveService.WeChatGetfinderlivedatalistReq();
        WeChatChannelsLeadsLiveService.WeChatGetfinderlivedatalistResp resp = service.getfinderlivedatalist(req);
        assertNotNull(resp);
    }

    @Test
    void getfinderliveleadsdata() {
        WeChatChannelsLeadsLiveService.WeChatGetfinderliveleadsdataReq req =
                new WeChatChannelsLeadsLiveService.WeChatGetfinderliveleadsdataReq();
        req.setStartTime(0);
        req.setEndTime(0);
        WeChatChannelsLeadsLiveService.WeChatGetfinderliveleadsdataResp resp = service.getfinderliveleadsdata(req);
        assertNotNull(resp);
    }
}
