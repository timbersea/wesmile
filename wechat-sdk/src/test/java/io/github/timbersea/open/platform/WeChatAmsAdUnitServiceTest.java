package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatAmsAdUnitServiceTest extends TestBase {

    static WeChatAmsAdUnitService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatAmsAdUnitService.class);
    }

    @Test
    void agencyCreateAdunit() {
        WeChatAmsAdUnitService.WeChatAgencyCreateAdunitReq req =
                new WeChatAmsAdUnitService.WeChatAgencyCreateAdunitReq();
        req.setName("test_name");
        req.setType("image");
        WeChatAmsAdUnitService.WeChatAgencyCreateAdunitResp resp = service.agencyCreateAdunit(req);
        assertNotNull(resp);
    }

    @Test
    void agencyUpdateAdunit() {
        WeChatAmsAdUnitService.WeChatAgencyUpdateAdunitReq req =
                new WeChatAmsAdUnitService.WeChatAgencyUpdateAdunitReq();
        req.setName("test_name");
        req.setAdUnitId("test");
        req.setStatus("test");
        WeChatAmsAdUnitService.WeChatAgencyUpdateAdunitResp resp = service.agencyUpdateAdunit(req);
        assertNotNull(resp);
    }

    @Test
    void agencyGetTmplType() {
        WeChatAmsAdUnitService.WeChatAgencyGetTmplTypeReq req = new WeChatAmsAdUnitService.WeChatAgencyGetTmplTypeReq();
        req.setAdUnitId("test");
        WeChatAmsAdUnitService.WeChatAgencyGetTmplTypeResp resp = service.agencyGetTmplType(req);
        assertNotNull(resp);
    }

    @Test
    void getAgencyTmplIdList() {
        WeChatAmsAdUnitService.WeChatGetAgencyTmplIdListReq req =
                new WeChatAmsAdUnitService.WeChatGetAgencyTmplIdListReq();
        req.setPage(0);
        req.setPageSize(0);
        req.setAdSlot("test");
        WeChatAmsAdUnitService.WeChatGetAgencyTmplIdListResp resp = service.getAgencyTmplIdList(req);
        assertNotNull(resp);
    }

    @Test
    void setCoverAdposStatus() {
        WeChatAmsAdUnitService.WeChatSetCoverAdposStatusReq req =
                new WeChatAmsAdUnitService.WeChatSetCoverAdposStatusReq();
        req.setStatus(0);
        WeChatAmsAdUnitService.WeChatSetCoverAdposStatusResp resp = service.setCoverAdposStatus(req);
        assertNotNull(resp);
    }

    @Test
    void setCoverAdposScene() {
        WeChatAmsAdUnitService.WeChatSetCoverAdposSceneReq req =
                new WeChatAmsAdUnitService.WeChatSetCoverAdposSceneReq();
        req.setCoverSceneList("test");
        WeChatAmsAdUnitService.WeChatSetCoverAdposSceneResp resp = service.setCoverAdposScene(req);
        assertNotNull(resp);
    }

    @Test
    void getCoverAdposStatus() {
        WeChatAmsAdUnitService.WeChatGetCoverAdposStatusResp resp = service.getCoverAdposStatus();
        assertNotNull(resp);
    }

    @Test
    void getCoverAdposScene() {
        WeChatAmsAdUnitService.WeChatGetCoverAdposSceneResp resp = service.getCoverAdposScene();
        assertNotNull(resp);
    }

    @Test
    void getAdunitList() {
        WeChatAmsAdUnitService.WeChatGetAdunitListReq req = new WeChatAmsAdUnitService.WeChatGetAdunitListReq();
        req.setPage(0);
        req.setPageSize(0);
        WeChatAmsAdUnitService.WeChatGetAdunitListResp resp = service.getAdunitList(req);
        assertNotNull(resp);
    }

    @Test
    void getAdunitCode() {
        WeChatAmsAdUnitService.WeChatGetAdunitCodeReq req = new WeChatAmsAdUnitService.WeChatGetAdunitCodeReq();
        req.setAdUnitId("test");
        WeChatAmsAdUnitService.WeChatGetAdunitCodeResp resp = service.getAdunitCode(req);
        assertNotNull(resp);
    }
}
