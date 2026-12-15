package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopAddressServiceTest extends TestBase {

    static WeChatShopAddressService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopAddressService.class);
    }

    @Test
    void addaddress() {
        WeChatShopAddressService.WeChatAddaddressReq req = new WeChatShopAddressService.WeChatAddaddressReq();
        req.setAddressDetail(new WeChatShopAddressService.WeChatAddaddressReqAddressDetail());
        WeChatShopAddressService.WeChatAddaddressResp resp = service.addaddress(req);
        assertNotNull(resp);
    }

    @Test
    void getaddresslist() {
        WeChatShopAddressService.WeChatGetaddresslistReq req = new WeChatShopAddressService.WeChatGetaddresslistReq();
        req.setOffset(0);
        req.setLimit(0);
        WeChatShopAddressService.WeChatGetaddresslistResp resp = service.getaddresslist(req);
        assertNotNull(resp);
    }

    @Test
    void getaddress() {
        WeChatShopAddressService.WeChatGetaddressReq req = new WeChatShopAddressService.WeChatGetaddressReq();
        req.setAddressId("test");
        WeChatShopAddressService.WeChatGetaddressResp resp = service.getaddress(req);
        assertNotNull(resp);
    }

    @Test
    void updateaddress() {
        WeChatShopAddressService.WeChatUpdateaddressReq req = new WeChatShopAddressService.WeChatUpdateaddressReq();
        req.setAddressDetail(new WeChatShopAddressService.WeChatUpdateaddressReqAddressDetail());
        WeChatShopAddressService.WeChatUpdateaddressResp resp = service.updateaddress(req);
        assertNotNull(resp);
    }

    @Test
    void deleteaddress() {
        WeChatShopAddressService.WeChatDeleteaddressReq req = new WeChatShopAddressService.WeChatDeleteaddressReq();
        req.setAddressId("test");
        WeChatShopAddressService.WeChatDeleteaddressResp resp = service.deleteaddress(req);
        assertNotNull(resp);
    }
}
