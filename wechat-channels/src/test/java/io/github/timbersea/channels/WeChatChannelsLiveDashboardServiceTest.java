package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLiveDashboardServiceTest extends TestBase {

    static WeChatChannelsLiveDashboardService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLiveDashboardService.class);
    }

    @Test
    void getlivelist() {
        WeChatChannelsLiveDashboardService.WeChatGetlivelistReq req =
                new WeChatChannelsLiveDashboardService.WeChatGetlivelistReq();
        req.setDs(0);
        WeChatChannelsLiveDashboardService.WeChatGetlivelistResp resp = service.getlivelist(req);
        assertNotNull(resp);
    }

    @Test
    void getlivedata() {
        WeChatChannelsLiveDashboardService.WeChatGetlivedataReq req =
                new WeChatChannelsLiveDashboardService.WeChatGetlivedataReq();
        req.setExportId("test");
        WeChatChannelsLiveDashboardService.WeChatGetlivedataResp resp = service.getlivedata(req);
        assertNotNull(resp);
    }
}
