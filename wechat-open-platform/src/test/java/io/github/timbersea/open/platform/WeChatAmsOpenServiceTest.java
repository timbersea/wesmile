package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsOpenServiceTest extends TestBase {

    static WeChatAmsOpenService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsOpenService.class);
    }

    @Test
    void agencyCheckCanOpenPublisher() {
        WeChatAmsOpenService.WeChatAgencyCheckCanOpenPublisherResp resp = service.agencyCheckCanOpenPublisher();
        assertNotNull(resp);
    }

    @Test
    void agencyCreatePublisher() {
        WeChatAmsOpenService.WeChatAgencyCreatePublisherResp resp = service.agencyCreatePublisher();
        assertNotNull(resp);
    }
}
