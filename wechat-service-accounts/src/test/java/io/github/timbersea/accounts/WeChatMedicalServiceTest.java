package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatMedicalService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMedicalServiceTest extends TestBase {

    static WeChatMedicalService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMedicalService.class);
    }

    @Test
    void cityserviceSendchannelmsg() {
        WeChatMedicalService.WeChatCityserviceSendchannelmsgReq req =
                new WeChatMedicalService.WeChatCityserviceSendchannelmsgReq();
        req.setStatus(1501001);
        req.setOpenId("osdjkfhsdlkfjhdslkjfh");
        req.setOrderId("order_123456");
        req.setMsgId("msg_0001");
        req.setAppId("wx23dde3xd34569cba");
        req.setBusinessId(150);
        WeChatMedicalService.WeChatCityserviceSendchannelmsgResp resp = service.cityserviceSendchannelmsg(req);
        assertNotNull(resp);
    }
}
