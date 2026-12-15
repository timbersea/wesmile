package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopShipServiceTest extends TestBase {

    static WeChatShopShipService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopShipService.class);
    }

    @Test
    void senddelivery() {
        WeChatShopShipService.WeChatSenddeliveryReq req = new WeChatShopShipService.WeChatSenddeliveryReq();
        req.setOrderId(0);
        req.setDeliveryList(new java.util.ArrayList<>());
        WeChatShopShipService.WeChatSenddeliveryResp resp = service.senddelivery(req);
        assertNotNull(resp);
    }

    @Test
    void deliveryCompensation() {
        WeChatShopShipService.WeChatDeliveryCompensationReq req =
                new WeChatShopShipService.WeChatDeliveryCompensationReq();
        req.setOrderId(0);
        req.setDeliveryList(new java.util.ArrayList<>());
        req.setReason(0);
        WeChatShopShipService.WeChatDeliveryCompensationResp resp = service.deliveryCompensation(req);
        assertNotNull(resp);
    }

    @Test
    void getdeliverycompanylistnew() {
        WeChatShopShipService.WeChatGetdeliverycompanylistnewReq req =
                new WeChatShopShipService.WeChatGetdeliverycompanylistnewReq();
        req.setEwaybillOnly(false);
        WeChatShopShipService.WeChatGetdeliverycompanylistnewResp resp = service.getdeliverycompanylistnew(req);
        assertNotNull(resp);
    }
}
