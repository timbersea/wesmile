package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsCompassServiceTest extends TestBase {

    static WeChatChannelsCompassService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsCompassService.class);
    }

    @Test
    void getfinderoverall() {
        WeChatChannelsCompassService.WeChatGetfinderoverallReq req =
                new WeChatChannelsCompassService.WeChatGetfinderoverallReq();
        req.setDs("20240520");
        WeChatChannelsCompassService.WeChatGetfinderoverallResp resp = service.getfinderoverall(req);
        assertNotNull(resp);
    }

    @Test
    void getfinderproductdata() {
        WeChatChannelsCompassService.WeChatGetfinderproductdataReq req =
                new WeChatChannelsCompassService.WeChatGetfinderproductdataReq();
        req.setDs("20240520");
        WeChatChannelsCompassService.WeChatGetfinderproductdataResp resp = service.getfinderproductdata(req);
        assertNotNull(resp);
    }

    @Test
    void getfinderproductlist() {
        WeChatChannelsCompassService.WeChatGetfinderproductlistReq req =
                new WeChatChannelsCompassService.WeChatGetfinderproductlistReq();
        req.setDs("20240520");
        WeChatChannelsCompassService.WeChatGetfinderproductlistResp resp = service.getfinderproductlist(req);
        assertNotNull(resp);
    }

    @Test
    void getfindersaleprofiledata() {
        WeChatChannelsCompassService.WeChatGetfindersaleprofiledataReq req =
                new WeChatChannelsCompassService.WeChatGetfindersaleprofiledataReq();
        req.setDs("20240520");
        req.setType(1);
        WeChatChannelsCompassService.WeChatGetfindersaleprofiledataResp resp = service.getfindersaleprofiledata(req);
        assertNotNull(resp);
    }
}
