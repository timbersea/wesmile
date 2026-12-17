package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopDropshipSupplierServiceTest extends TestBase {

    static WeChatShopDropshipSupplierService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopDropshipSupplierService.class);
    }

    @Test
    void getSupplierList() {
        WeChatShopDropshipSupplierService.WeChatGetSupplierListReq req =
                new WeChatShopDropshipSupplierService.WeChatGetSupplierListReq();
        WeChatShopDropshipSupplierService.WeChatGetSupplierListResp resp = service.getSupplierList(req);
        assertNotNull(resp);
    }

    @Test
    void inviteSupplier() {
        WeChatShopDropshipSupplierService.WeChatInviteSupplierReq req =
                new WeChatShopDropshipSupplierService.WeChatInviteSupplierReq();
        req.setSupplierAppid("test");
        WeChatShopDropshipSupplierService.WeChatInviteSupplierResp resp = service.inviteSupplier(req);
        assertNotNull(resp);
    }
}
