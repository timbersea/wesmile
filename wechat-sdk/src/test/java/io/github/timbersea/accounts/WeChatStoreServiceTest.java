package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatStoreService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatStoreServiceTest extends TestBase {

    static WeChatStoreService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatStoreService.class);
    }

    @Test
    void getwxastorecatelist() {
        WeChatStoreService.WeChatGetwxastorecatelistResp resp = service.getwxastorecatelist();
        assertNotNull(resp);
    }

    @Test
    void applywxastore() {
        WeChatStoreService.WeChatApplywxastoreReq req = new WeChatStoreService.WeChatApplywxastoreReq();
        req.setFirstCatid(0);
        req.setSecondCatid(0);
        req.setHeadimgMediaid("test");
        req.setNickname("test");
        req.setIntro("test");
        req.setQualificationList("test");
        WeChatStoreService.WeChatApplywxastoreResp resp = service.applywxastore(req);
        assertNotNull(resp);
    }

    @Test
    void getwxastoreauditinfo() {
        WeChatStoreService.WeChatGetwxastoreauditinfoResp resp = service.getwxastoreauditinfo(0);
        assertNotNull(resp);
    }

    @Test
    void modifywxastore() {
        WeChatStoreService.WeChatModifywxastoreReq req = new WeChatStoreService.WeChatModifywxastoreReq();
        req.setHeadimgMediaid("test");
        req.setIntro("test");
        WeChatStoreService.WeChatModifywxastoreResp resp = service.modifywxastore(req);
        assertNotNull(resp);
    }

    @Test
    void getdistrictlist() {
        WeChatStoreService.WeChatGetdistrictlistResp resp = service.getdistrictlist();
        assertNotNull(resp);
    }

    @Test
    void poilistsearch() {
        WeChatStoreService.WeChatPoilistsearchReq req = new WeChatStoreService.WeChatPoilistsearchReq();
        req.setDistrictid(0);
        req.setKeyword("test");
        WeChatStoreService.WeChatPoilistsearchResp resp = service.poilistsearch(req);
        assertNotNull(resp);
    }

    @Test
    void addentityshop() {
        WeChatStoreService.WeChatAddentityshopReq req = new WeChatStoreService.WeChatAddentityshopReq();
        req.setMapPoiId("test");
        req.setPicList("test");
        req.setContractPhone("test");
        req.setHour("test");
        req.setCredential("test");
        req.setCardId("test");
        WeChatStoreService.WeChatAddentityshopResp resp = service.addentityshop(req);
        assertNotNull(resp);
    }

    @Test
    void newgetpoi() {
        WeChatStoreService.WeChatNewgetpoiReq req = new WeChatStoreService.WeChatNewgetpoiReq();
        req.setPoiId("test");
        WeChatStoreService.WeChatNewgetpoiResp resp = service.newgetpoi(req);
        assertNotNull(resp);
    }

    @Test
    void newgetpoilist() {
        WeChatStoreService.WeChatNewgetpoilistReq req = new WeChatStoreService.WeChatNewgetpoilistReq();
        req.setOffset(0);
        req.setLimit(0);
        WeChatStoreService.WeChatNewgetpoilistResp resp = service.newgetpoilist(req);
        assertNotNull(resp);
    }

    @Test
    void newdelpoi() {
        WeChatStoreService.WeChatNewdelpoiReq req = new WeChatStoreService.WeChatNewdelpoiReq();
        req.setPoiId("test");
        WeChatStoreService.WeChatNewdelpoiResp resp = service.newdelpoi(req);
        assertNotNull(resp);
    }

    @Test
    void newupdatepoi() {
        WeChatStoreService.WeChatNewupdatepoiReq req = new WeChatStoreService.WeChatNewupdatepoiReq();
        req.setPoiId("test");
        req.setPicList("test");
        req.setContractPhone("test");
        req.setHour("test");
        req.setCardId("test");
        WeChatStoreService.WeChatNewupdatepoiResp resp = service.newupdatepoi(req);
        assertNotNull(resp);
    }

    @Test
    void createnewpoid() {
        WeChatStoreService.WeChatCreatenewpoidReq req = new WeChatStoreService.WeChatCreatenewpoidReq();
        req.setName("test_name");
        req.setLongitude("test");
        req.setLatitude("test");
        req.setProvince("test");
        req.setCity("test");
        req.setDistrict("test");
        req.setAddress("test");
        req.setCategory("test");
        req.setTelephone("test");
        req.setPhoto("test");
        req.setLicense("test");
        req.setIntroduct("test");
        req.setDistrictid("test");
        req.setPoiId("test");
        WeChatStoreService.WeChatCreatenewpoidResp resp = service.createnewpoid(req);
        assertNotNull(resp);
    }
}
