package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopComplaintServiceTest extends TestBase {

    static WeChatShopComplaintService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopComplaintService.class);
    }

    @Test
    void getTicketClassConfig() {
        WeChatShopComplaintService.WeChatGetTicketClassConfigResp resp = service.getTicketClassConfig();
        assertNotNull(resp);
    }

    @Test
    void getMchTicketList() {
        WeChatShopComplaintService.WeChatGetMchTicketListReq req =
                new WeChatShopComplaintService.WeChatGetMchTicketListReq();
        WeChatShopComplaintService.WeChatGetMchTicketListResp resp = service.getMchTicketList(req);
        assertNotNull(resp);
    }

    @Test
    void getMchTicketDetail() {
        WeChatShopComplaintService.WeChatGetMchTicketDetailReq req =
                new WeChatShopComplaintService.WeChatGetMchTicketDetailReq();
        req.setTicketId("test");
        WeChatShopComplaintService.WeChatGetMchTicketDetailResp resp = service.getMchTicketDetail(req);
        assertNotNull(resp);
    }

    @Test
    void operateMchTicket() {
        WeChatShopComplaintService.WeChatOperateMchTicketReq req =
                new WeChatShopComplaintService.WeChatOperateMchTicketReq();
        req.setTicketId("test");
        req.setReplyOption(0);
        req.setDescription("test");
        req.setConferTime(0);
        WeChatShopComplaintService.WeChatOperateMchTicketResp resp = service.operateMchTicket(req);
        assertNotNull(resp);
    }
}
