package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatSubscribeMessageService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatSubscribeMessageServiceTest extends TestBase {

    static WeChatSubscribeMessageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatSubscribeMessageService.class);
    }

    @Test
    void templateSubscribe() {
        WeChatSubscribeMessageService.WeChatTemplateSubscribeReq req =
                new WeChatSubscribeMessageService.WeChatTemplateSubscribeReq();
        req.setTouser("OPENID");
        req.setTemplateId("TEMPLATE_ID");
        req.setScene("1000");
        req.setTitle("test");
        req.setData(new WeChatSubscribeMessageService.WeChatTemplateSubscribeReqData());
        WeChatSubscribeMessageService.WeChatTemplateSubscribeResp resp = service.templateSubscribe(req);
        assertNotNull(resp);
    }
}
