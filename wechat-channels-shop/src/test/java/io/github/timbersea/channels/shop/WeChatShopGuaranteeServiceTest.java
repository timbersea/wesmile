package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopGuaranteeServiceTest extends TestBase {

    static WeChatShopGuaranteeService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopGuaranteeService.class);
    }

    @Test
    void getguaranteeorder() {
        WeChatShopGuaranteeService.WeChatGetguaranteeorderReq req =
                new WeChatShopGuaranteeService.WeChatGetguaranteeorderReq();
        req.setGuaranteeOrderId(0);
        WeChatShopGuaranteeService.WeChatGetguaranteeorderResp resp = service.getguaranteeorder(req);
        assertNotNull(resp);
    }

    @Test
    void merchantacceptguarantee() {
        WeChatShopGuaranteeService.WeChatMerchantacceptguaranteeReq req =
                new WeChatShopGuaranteeService.WeChatMerchantacceptguaranteeReq();
        req.setGuaranteeOrderId(0);
        WeChatShopGuaranteeService.WeChatMerchantacceptguaranteeResp resp = service.merchantacceptguarantee(req);
        assertNotNull(resp);
    }

    @Test
    void merchantmodifyguarantee() {
        WeChatShopGuaranteeService.WeChatMerchantmodifyguaranteeReq req =
                new WeChatShopGuaranteeService.WeChatMerchantmodifyguaranteeReq();
        req.setGuaranteeOrderId(0);
        req.setBadLevel(0);
        WeChatShopGuaranteeService.WeChatMerchantmodifyguaranteeResp resp = service.merchantmodifyguarantee(req);
        assertNotNull(resp);
    }

    @Test
    void merchantproofguarantee() {
        WeChatShopGuaranteeService.WeChatMerchantproofguaranteeReq req =
                new WeChatShopGuaranteeService.WeChatMerchantproofguaranteeReq();
        req.setGuaranteeOrderId(0);
        req.setContent("test");
        req.setPicList(new java.util.ArrayList<>());
        req.setMediaFiles(new java.util.ArrayList<>());
        WeChatShopGuaranteeService.WeChatMerchantproofguaranteeResp resp = service.merchantproofguarantee(req);
        assertNotNull(resp);
    }

    @Test
    void merchantrefuseguarantee() {
        WeChatShopGuaranteeService.WeChatMerchantrefuseguaranteeReq req =
                new WeChatShopGuaranteeService.WeChatMerchantrefuseguaranteeReq();
        req.setGuaranteeOrderId(0);
        req.setReason("test");
        req.setPicList(new java.util.ArrayList<>());
        req.setMediaFiles(new java.util.ArrayList<>());
        WeChatShopGuaranteeService.WeChatMerchantrefuseguaranteeResp resp = service.merchantrefuseguarantee(req);
        assertNotNull(resp);
    }

    @Test
    void searchguaranteeorder() {
        WeChatShopGuaranteeService.WeChatSearchguaranteeorderReq req =
                new WeChatShopGuaranteeService.WeChatSearchguaranteeorderReq();
        req.setLimit(0);
        WeChatShopGuaranteeService.WeChatSearchguaranteeorderResp resp = service.searchguaranteeorder(req);
        assertNotNull(resp);
    }
}
