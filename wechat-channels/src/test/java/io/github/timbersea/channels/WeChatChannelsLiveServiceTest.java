package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLiveServiceTest extends TestBase {

    static WeChatChannelsLiveService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLiveService.class);
    }

    @Test
    void getfinderliverecordlist() {
        WeChatChannelsLiveService.WeChatGetfinderliverecordlistResp resp = service.getfinderliverecordlist();
        assertNotNull(resp);
    }

    @Test
    void getfinderlivenoticerecordlist() {
        WeChatChannelsLiveService.WeChatGetfinderlivenoticerecordlistResp resp =
                service.getfinderlivenoticerecordlist();
        assertNotNull(resp);
    }
}
