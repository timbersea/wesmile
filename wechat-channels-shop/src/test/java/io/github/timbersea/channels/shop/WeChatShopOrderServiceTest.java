package io.github.timbersea.channels.shop;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatShopOrderServiceTest extends TestBase {

    static WeChatShopOrderService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatShopOrderService.class);
    }

    @Test
    void getorderlist() {
        WeChatShopOrderService.WeChatGetorderlistReq req = new WeChatShopOrderService.WeChatGetorderlistReq();
        req.setCreateTimeRange(new WeChatShopOrderService.WeChatGetorderlistReqCreateTimeRange());
        req.setUpdateTimeRange(new WeChatShopOrderService.WeChatGetorderlistReqUpdateTimeRange());
        req.setNextKey("10");
        WeChatShopOrderService.WeChatGetorderlistResp resp = service.getorderlist(req);
        assertNotNull(resp);
    }

    @Test
    void getorder() {
        WeChatShopOrderService.WeChatGetorderReq req = new WeChatShopOrderService.WeChatGetorderReq();
        req.setOrderId("3700000000000000001");
        WeChatShopOrderService.WeChatGetorderResp resp = service.getorder(req);
        assertNotNull(resp);
    }

    @Test
    void searchorder() {
        WeChatShopOrderService.WeChatSearchorderReq req = new WeChatShopOrderService.WeChatSearchorderReq();
        req.setSearchCondition(new WeChatShopOrderService.WeChatSearchorderReqSearchCondition());
        req.setPageSize(0);
        req.setNextKey("test");
        WeChatShopOrderService.WeChatSearchorderResp resp = service.searchorder(req);
        assertNotNull(resp);
    }

    @Test
    void changeorderprice() {
        WeChatShopOrderService.WeChatChangeorderpriceReq req = new WeChatShopOrderService.WeChatChangeorderpriceReq();
        req.setOrderId(0);
        req.setChangeOrderInfos(new java.util.ArrayList<>());
        req.setChangeExpress(false);
        WeChatShopOrderService.WeChatChangeorderpriceResp resp = service.changeorderprice(req);
        assertNotNull(resp);
    }

    @Test
    void changemerchantnotes() {
        WeChatShopOrderService.WeChatChangemerchantnotesReq req =
                new WeChatShopOrderService.WeChatChangemerchantnotesReq();
        req.setOrderId("123456");
        req.setMerchantNotes("abc");
        WeChatShopOrderService.WeChatChangemerchantnotesResp resp = service.changemerchantnotes(req);
        assertNotNull(resp);
    }

    @Test
    void changeorderaddress() {
        WeChatShopOrderService.WeChatChangeorderaddressReq req =
                new WeChatShopOrderService.WeChatChangeorderaddressReq();
        req.setOrderId(0);
        req.setUserAddress(new WeChatShopOrderService.WeChatChangeorderaddressReqUserAddress());
        WeChatShopOrderService.WeChatChangeorderaddressResp resp = service.changeorderaddress(req);
        assertNotNull(resp);
    }

    @Test
    void changedeliveryinfo() {
        WeChatShopOrderService.WeChatChangedeliveryinfoReq req =
                new WeChatShopOrderService.WeChatChangedeliveryinfoReq();
        req.setOrderId(12345);
        WeChatShopOrderService.WeChatChangedeliveryinfoResp resp = service.changedeliveryinfo(req);
        assertNotNull(resp);
    }

    @Test
    void acceptorderaddressmodifyapply() {
        WeChatShopOrderService.WeChatAcceptorderaddressmodifyapplyReq req =
                new WeChatShopOrderService.WeChatAcceptorderaddressmodifyapplyReq();
        req.setOrderId("123456");
        WeChatShopOrderService.WeChatAcceptorderaddressmodifyapplyResp resp =
                service.acceptorderaddressmodifyapply(req);
        assertNotNull(resp);
    }

    @Test
    void rejectorderaddressmodifyapply() {
        WeChatShopOrderService.WeChatRejectorderaddressmodifyapplyReq req =
                new WeChatShopOrderService.WeChatRejectorderaddressmodifyapplyReq();
        req.setOrderId("3700000000000000001");
        WeChatShopOrderService.WeChatRejectorderaddressmodifyapplyResp resp =
                service.rejectorderaddressmodifyapply(req);
        assertNotNull(resp);
    }

    @Test
    void submitfreshinspectinfo() {
        WeChatShopOrderService.WeChatSubmitfreshinspectinfoReq req =
                new WeChatShopOrderService.WeChatSubmitfreshinspectinfoReq();
        req.setOrderId("12345");
        req.setAuditItems(new java.util.ArrayList<>());
        WeChatShopOrderService.WeChatSubmitfreshinspectinfoResp resp = service.submitfreshinspectinfo(req);
        assertNotNull(resp);
    }

    @Test
    void presentnote() {
        WeChatShopOrderService.WeChatPresentnoteReq req = new WeChatShopOrderService.WeChatPresentnoteReq();
        req.setPresentOrderId("123456");
        req.setNotes("test");
        WeChatShopOrderService.WeChatPresentnoteResp resp = service.presentnote(req);
        assertNotNull(resp);
    }

    @Test
    void getpresentsuborder() {
        WeChatShopOrderService.WeChatGetpresentsuborderReq req =
                new WeChatShopOrderService.WeChatGetpresentsuborderReq();
        req.setPresentOrderId("42123565565655798");
        WeChatShopOrderService.WeChatGetpresentsuborderResp resp = service.getpresentsuborder(req);
        assertNotNull(resp);
    }

    @Test
    void getpreshipmentchangeskuwaithandlelist() {
        WeChatShopOrderService.WeChatGetpreshipmentchangeskuwaithandlelistReq req =
                new WeChatShopOrderService.WeChatGetpreshipmentchangeskuwaithandlelistReq();
        req.setPage(1);
        req.setPageSize(100);
        WeChatShopOrderService.WeChatGetpreshipmentchangeskuwaithandlelistResp resp =
                service.getpreshipmentchangeskuwaithandlelist(req);
        assertNotNull(resp);
    }

    @Test
    void approvepreshipmentchangesku() {
        WeChatShopOrderService.WeChatApprovepreshipmentchangeskuReq req =
                new WeChatShopOrderService.WeChatApprovepreshipmentchangeskuReq();
        req.setOrderId("111111111");
        WeChatShopOrderService.WeChatApprovepreshipmentchangeskuResp resp = service.approvepreshipmentchangesku(req);
        assertNotNull(resp);
    }

    @Test
    void rejectpreshipmentchangesku() {
        WeChatShopOrderService.WeChatRejectpreshipmentchangeskuReq req =
                new WeChatShopOrderService.WeChatRejectpreshipmentchangeskuReq();
        req.setOrderId("111111111");
        WeChatShopOrderService.WeChatRejectpreshipmentchangeskuResp resp = service.rejectpreshipmentchangesku(req);
        assertNotNull(resp);
    }

    @Test
    void decodesensitiveinfo() {
        WeChatShopOrderService.WeChatDecodesensitiveinfoReq req =
                new WeChatShopOrderService.WeChatDecodesensitiveinfoReq();
        req.setOrderId("3700000000000000001");
        WeChatShopOrderService.WeChatDecodesensitiveinfoResp resp = service.decodesensitiveinfo(req);
        assertNotNull(resp);
    }

    @Test
    void applyrealnumber() {
        WeChatShopOrderService.WeChatApplyrealnumberReq req = new WeChatShopOrderService.WeChatApplyrealnumberReq();
        req.setOrderId("3700000000000000001");
        req.setApplyType(1);
        req.setApplyReason("test");
        req.setPicMediaIds(new java.util.ArrayList<>());
        WeChatShopOrderService.WeChatApplyrealnumberResp resp = service.applyrealnumber(req);
        assertNotNull(resp);
    }

    @Test
    void getrealnumberviewaudit() {
        WeChatShopOrderService.WeChatGetrealnumberviewauditReq req =
                new WeChatShopOrderService.WeChatGetrealnumberviewauditReq();
        req.setOrderId("371234568945564");
        WeChatShopOrderService.WeChatGetrealnumberviewauditResp resp = service.getrealnumberviewaudit(req);
        assertNotNull(resp);
    }

    @Test
    void applyvirtualnumberagain() {
        WeChatShopOrderService.WeChatApplyvirtualnumberagainReq req =
                new WeChatShopOrderService.WeChatApplyvirtualnumberagainReq();
        req.setOrderId("3730259898842881234");
        WeChatShopOrderService.WeChatApplyvirtualnumberagainResp resp = service.applyvirtualnumberagain(req);
        assertNotNull(resp);
    }

    @Test
    void delayvirtualnumber() {
        WeChatShopOrderService.WeChatDelayvirtualnumberReq req =
                new WeChatShopOrderService.WeChatDelayvirtualnumberReq();
        req.setOrderId("3700000000000000001");
        req.setHasDelayTimes(0);
        WeChatShopOrderService.WeChatDelayvirtualnumberResp resp = service.delayvirtualnumber(req);
        assertNotNull(resp);
    }

    @Test
    void privatenumberaddphone() {
        WeChatShopOrderService.WeChatPrivatenumberaddphoneReq req =
                new WeChatShopOrderService.WeChatPrivatenumberaddphoneReq();
        req.setMobile("13012345678");
        req.setVerifyCode("CODE001");
        req.setWxusername("example_value");
        WeChatShopOrderService.WeChatPrivatenumberaddphoneResp resp = service.privatenumberaddphone(req);
        assertNotNull(resp);
    }

    @Test
    void privatenumbersendverifycode() {
        WeChatShopOrderService.WeChatPrivatenumbersendverifycodeReq req =
                new WeChatShopOrderService.WeChatPrivatenumbersendverifycodeReq();
        req.setMobile("13012345678");
        WeChatShopOrderService.WeChatPrivatenumbersendverifycodeResp resp = service.privatenumbersendverifycode(req);
        assertNotNull(resp);
    }

    @Test
    void privateNumberGetShopPhone() {
        WeChatShopOrderService.WeChatPrivateNumberGetShopPhoneReq req =
                new WeChatShopOrderService.WeChatPrivateNumberGetShopPhoneReq();
        req.setMobile("test");
        WeChatShopOrderService.WeChatPrivateNumberGetShopPhoneResp resp = service.privateNumberGetShopPhone(req);
        assertNotNull(resp);
    }

    @Test
    void submitdeliverynegotiation() {
        WeChatShopOrderService.WeChatSubmitdeliverynegotiationReq req =
                new WeChatShopOrderService.WeChatSubmitdeliverynegotiationReq();
        req.setOrderId("test");
        req.setPredictDeliveryTime(0);
        req.setReason(0);
        WeChatShopOrderService.WeChatSubmitdeliverynegotiationResp resp = service.submitdeliverynegotiation(req);
        assertNotNull(resp);
    }

    @Test
    void querydeliverynegotiation() {
        WeChatShopOrderService.WeChatQuerydeliverynegotiationReq req =
                new WeChatShopOrderService.WeChatQuerydeliverynegotiationReq();
        req.setOrderIdList("test");
        WeChatShopOrderService.WeChatQuerydeliverynegotiationResp resp = service.querydeliverynegotiation(req);
        assertNotNull(resp);
    }

    @Test
    void pullshopuserbookinglist() {
        WeChatShopOrderService.WeChatPullshopuserbookinglistReq req =
                new WeChatShopOrderService.WeChatPullshopuserbookinglistReq();
        req.setTimeRangeOrderCreate(new WeChatShopOrderService.WeChatPullshopuserbookinglistReqTimeRangeOrderCreate());
        req.setTimeRangeBookingPredict(new WeChatShopOrderService.WeChatPullshopuserbookinglistReqTimeRangeBookingPredict());
        WeChatShopOrderService.WeChatPullshopuserbookinglistResp resp = service.pullshopuserbookinglist(req);
        assertNotNull(resp);
    }

    @Test
    void setblindboxitem() {
        WeChatShopOrderService.WeChatSetblindboxitemReq req = new WeChatShopOrderService.WeChatSetblindboxitemReq();
        req.setOrderId("test");
        req.setItemList(new WeChatShopOrderService.WeChatSetblindboxitemReqItemList());
        WeChatShopOrderService.WeChatSetblindboxitemResp resp = service.setblindboxitem(req);
        assertNotNull(resp);
    }
}
