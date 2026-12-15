package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopFundAccountServiceTest extends TestBase {

    static WeChatShopFundAccountService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopFundAccountService.class);
    }

    @Test
    void getbalance() {
        WeChatShopFundAccountService.WeChatGetbalanceResp resp = service.getbalance();
        assertNotNull(resp);
    }

    @Test
    void getbankacct() {
        WeChatShopFundAccountService.WeChatGetbankacctResp resp = service.getbankacct();
        assertNotNull(resp);
    }

    @Test
    void getfundsflowdetail() {
        WeChatShopFundAccountService.WeChatGetfundsflowdetailReq req =
                new WeChatShopFundAccountService.WeChatGetfundsflowdetailReq();
        req.setFlowId("10000057741221110");
        WeChatShopFundAccountService.WeChatGetfundsflowdetailResp resp = service.getfundsflowdetail(req);
        assertNotNull(resp);
    }

    @Test
    void getfundsflowlist() {
        WeChatShopFundAccountService.WeChatGetfundsflowlistReq req =
                new WeChatShopFundAccountService.WeChatGetfundsflowlistReq();
        WeChatShopFundAccountService.WeChatGetfundsflowlistResp resp = service.getfundsflowlist(req);
        assertNotNull(resp);
    }

    @Test
    void getwithdrawdetail() {
        WeChatShopFundAccountService.WeChatGetwithdrawdetailReq req =
                new WeChatShopFundAccountService.WeChatGetwithdrawdetailReq();
        req.setWithdrawId("wd13675014323600561372");
        WeChatShopFundAccountService.WeChatGetwithdrawdetailResp resp = service.getwithdrawdetail(req);
        assertNotNull(resp);
    }

    @Test
    void getwithdrawlist() {
        WeChatShopFundAccountService.WeChatGetwithdrawlistReq req =
                new WeChatShopFundAccountService.WeChatGetwithdrawlistReq();
        req.setPageNum(1);
        req.setPageSize(10);
        WeChatShopFundAccountService.WeChatGetwithdrawlistResp resp = service.getwithdrawlist(req);
        assertNotNull(resp);
    }

    @Test
    void setbankacct() {
        WeChatShopFundAccountService.WeChatSetbankacctReq req = new WeChatShopFundAccountService.WeChatSetbankacctReq();
        req.setAccountInfo(new WeChatShopFundAccountService.WeChatSetbankacctReqAccountInfo());
        WeChatShopFundAccountService.WeChatSetbankacctResp resp = service.setbankacct(req);
        assertNotNull(resp);
    }

    @Test
    void submitwithdraw() {
        WeChatShopFundAccountService.WeChatSubmitwithdrawReq req =
                new WeChatShopFundAccountService.WeChatSubmitwithdrawReq();
        req.setAmount(1);
        WeChatShopFundAccountService.WeChatSubmitwithdrawResp resp = service.submitwithdraw(req);
        assertNotNull(resp);
    }

    @Test
    void listorderflow() {
        WeChatShopFundAccountService.WeChatListorderflowReq req =
                new WeChatShopFundAccountService.WeChatListorderflowReq();
        req.setOrderSettleState(0);
        WeChatShopFundAccountService.WeChatListorderflowResp resp = service.listorderflow(req);
        assertNotNull(resp);
    }
}
