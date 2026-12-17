package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopBankCardServiceTest extends TestBase {

    static WeChatShopBankCardService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopBankCardService.class);
    }

    @Test
    void ecgetbankbynum() {
        WeChatShopBankCardService.WeChatEcgetbankbynumReq req = new WeChatShopBankCardService.WeChatEcgetbankbynumReq();
        req.setAccountNumber("621xxxxxxxxxxxxxx");
        WeChatShopBankCardService.WeChatEcgetbankbynumResp resp = service.ecgetbankbynum(req);
        assertNotNull(resp);
    }

    @Test
    void ecgetbanklist() {
        WeChatShopBankCardService.WeChatEcgetbanklistReq req = new WeChatShopBankCardService.WeChatEcgetbanklistReq();
        WeChatShopBankCardService.WeChatEcgetbanklistResp resp = service.ecgetbanklist(req);
        assertNotNull(resp);
    }

    @Test
    void ecgetcity() {
        WeChatShopBankCardService.WeChatEcgetcityReq req = new WeChatShopBankCardService.WeChatEcgetcityReq();
        req.setProvinceCode(0);
        WeChatShopBankCardService.WeChatEcgetcityResp resp = service.ecgetcity(req);
        assertNotNull(resp);
    }

    @Test
    void ecgetprovince() {
        WeChatShopBankCardService.WeChatEcgetprovinceResp resp = service.ecgetprovince();
        assertNotNull(resp);
    }

    @Test
    void ecgetsubbranch() {
        WeChatShopBankCardService.WeChatEcgetsubbranchReq req = new WeChatShopBankCardService.WeChatEcgetsubbranchReq();
        req.setBankCode("test");
        req.setCityCode(0);
        WeChatShopBankCardService.WeChatEcgetsubbranchResp resp = service.ecgetsubbranch(req);
        assertNotNull(resp);
    }
}
