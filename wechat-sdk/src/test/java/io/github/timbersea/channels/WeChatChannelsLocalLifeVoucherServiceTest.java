package io.github.timbersea.channels;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatChannelsLocalLifeVoucherServiceTest extends TestBase {

    static WeChatChannelsLocalLifeVoucherService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatChannelsLocalLifeVoucherService.class);
    }

    @Test
    void getvoucher() {
        WeChatChannelsLocalLifeVoucherService.WeChatGetvoucherReq req =
                new WeChatChannelsLocalLifeVoucherService.WeChatGetvoucherReq();
        WeChatChannelsLocalLifeVoucherService.WeChatGetvoucherResp resp = service.getvoucher(req);
        assertNotNull(resp);
    }

    @Test
    void findvoucher() {
        WeChatChannelsLocalLifeVoucherService.WeChatFindvoucherReq req =
                new WeChatChannelsLocalLifeVoucherService.WeChatFindvoucherReq();
        req.setOpenid("oTestOpenid");
        req.setPageSize(0);
        req.setPageCtx("test");
        WeChatChannelsLocalLifeVoucherService.WeChatFindvoucherResp resp = service.findvoucher(req);
        assertNotNull(resp);
    }

    @Test
    void consumevoucher() {
        WeChatChannelsLocalLifeVoucherService.WeChatConsumevoucherReq req =
                new WeChatChannelsLocalLifeVoucherService.WeChatConsumevoucherReq();
        req.setConsumeRequestNo("test");
        req.setConsumeChannel(0);
        WeChatChannelsLocalLifeVoucherService.WeChatConsumevoucherResp resp = service.consumevoucher(req);
        assertNotNull(resp);
    }
}
