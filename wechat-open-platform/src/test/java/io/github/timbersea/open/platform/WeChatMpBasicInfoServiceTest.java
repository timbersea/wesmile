package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMpBasicInfoServiceTest extends TestBase {

    static WeChatMpBasicInfoService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMpBasicInfoService.class);
    }

    @Test
    void getAccountBasicInfo() {
        WeChatMpBasicInfoService.WeChatGetAccountBasicInfoResp resp = service.getAccountBasicInfo();
        assertNotNull(resp);
    }

    @Test
    void getBindOpenAccount() {
        WeChatMpBasicInfoService.WeChatGetBindOpenAccountResp resp = service.getBindOpenAccount();
        assertNotNull(resp);
    }

    @Test
    void checkNickName() {
        WeChatMpBasicInfoService.WeChatCheckNickNameReq req = new WeChatMpBasicInfoService.WeChatCheckNickNameReq();
        req.setNickName("test");
        WeChatMpBasicInfoService.WeChatCheckNickNameResp resp = service.checkNickName(req);
        assertNotNull(resp);
    }

    @Test
    void setNickName() {
        WeChatMpBasicInfoService.WeChatSetNickNameReq req = new WeChatMpBasicInfoService.WeChatSetNickNameReq();
        req.setNickName("test");
        req.setIdCard("test");
        req.setLicense("test");
        WeChatMpBasicInfoService.WeChatSetNickNameResp resp = service.setNickName(req);
        assertNotNull(resp);
    }

    @Test
    void getNickNameStatus() {
        WeChatMpBasicInfoService.WeChatGetNickNameStatusReq req =
                new WeChatMpBasicInfoService.WeChatGetNickNameStatusReq();
        req.setAuditId(0);
        WeChatMpBasicInfoService.WeChatGetNickNameStatusResp resp = service.getNickNameStatus(req);
        assertNotNull(resp);
    }

    @Test
    void setSignature() {
        WeChatMpBasicInfoService.WeChatSetSignatureReq req = new WeChatMpBasicInfoService.WeChatSetSignatureReq();
        req.setSignature("test");
        WeChatMpBasicInfoService.WeChatSetSignatureResp resp = service.setSignature(req);
        assertNotNull(resp);
    }

    @Test
    void getSearchStatus() {
        WeChatMpBasicInfoService.WeChatGetSearchStatusResp resp = service.getSearchStatus();
        assertNotNull(resp);
    }

    @Test
    void setSearchStatus() {
        WeChatMpBasicInfoService.WeChatSetSearchStatusReq req = new WeChatMpBasicInfoService.WeChatSetSearchStatusReq();
        req.setStatus(0);
        WeChatMpBasicInfoService.WeChatSetSearchStatusResp resp = service.setSearchStatus(req);
        assertNotNull(resp);
    }

    @Test
    void getFetchdataSetting() {
        WeChatMpBasicInfoService.WeChatGetFetchdataSettingReq req =
                new WeChatMpBasicInfoService.WeChatGetFetchdataSettingReq();
        req.setAction("all");
        WeChatMpBasicInfoService.WeChatGetFetchdataSettingResp resp = service.getFetchdataSetting(req);
        assertNotNull(resp);
    }

    @Test
    void setHeadImage() {
        WeChatMpBasicInfoService.WeChatSetHeadImageReq req = new WeChatMpBasicInfoService.WeChatSetHeadImageReq();
        req.setHeadImgMediaId("test");
        req.setX1("test");
        req.setY1("test");
        req.setX2("test");
        req.setY2("test");
        WeChatMpBasicInfoService.WeChatSetHeadImageResp resp = service.setHeadImage(req);
        assertNotNull(resp);
    }

    @Test
    void getBindOpenAccountEntity() {
        WeChatMpBasicInfoService.WeChatGetBindOpenAccountEntityResp resp = service.getBindOpenAccountEntity();
        assertNotNull(resp);
    }

    @Test
    void getOrderPathInfo() {
        WeChatMpBasicInfoService.WeChatGetOrderPathInfoReq req =
                new WeChatMpBasicInfoService.WeChatGetOrderPathInfoReq();
        req.setInfoType(0);
        WeChatMpBasicInfoService.WeChatGetOrderPathInfoResp resp = service.getOrderPathInfo(req);
        assertNotNull(resp);
    }

    @Test
    void applySetOrderPathInfo() {
        WeChatMpBasicInfoService.WeChatApplySetOrderPathInfoReq req =
                new WeChatMpBasicInfoService.WeChatApplySetOrderPathInfoReq();
        req.setBatchReq(new WeChatMpBasicInfoService.WeChatApplySetOrderPathInfoReqBatchReq());
        WeChatMpBasicInfoService.WeChatApplySetOrderPathInfoResp resp = service.applySetOrderPathInfo(req);
        assertNotNull(resp);
    }
}
