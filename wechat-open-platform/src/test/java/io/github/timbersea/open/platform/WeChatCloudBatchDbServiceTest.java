package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudBatchDbServiceTest extends TestBase {

    static WeChatCloudBatchDbService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudBatchDbService.class);
    }

    @Test
    void dbImport() {
        WeChatCloudBatchDbService.WeChatDbImportReq req = new WeChatCloudBatchDbService.WeChatDbImportReq();
        req.setEnv("test");
        req.setCollectionName("test");
        req.setFilePath("test");
        req.setFileType(0);
        req.setStopOnError(false);
        req.setConflictMode(0);
        WeChatCloudBatchDbService.WeChatDbImportResp resp = service.dbImport(req);
        assertNotNull(resp);
    }

    @Test
    void dbExport() {
        WeChatCloudBatchDbService.WeChatDbExportReq req = new WeChatCloudBatchDbService.WeChatDbExportReq();
        req.setEnv("test");
        req.setFilePath("test");
        req.setFileType(0);
        req.setQuery("test");
        WeChatCloudBatchDbService.WeChatDbExportResp resp = service.dbExport(req);
        assertNotNull(resp);
    }

    @Test
    void getMigrationState() {
        WeChatCloudBatchDbService.WeChatGetMigrationStateReq req =
                new WeChatCloudBatchDbService.WeChatGetMigrationStateReq();
        req.setEnv("test");
        req.setJobId(0);
        WeChatCloudBatchDbService.WeChatGetMigrationStateResp resp = service.getMigrationState(req);
        assertNotNull(resp);
    }

    @Test
    void dbAggregate() {
        WeChatCloudBatchDbService.WeChatDbAggregateReq req = new WeChatCloudBatchDbService.WeChatDbAggregateReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudBatchDbService.WeChatDbAggregateResp resp = service.dbAggregate(req);
        assertNotNull(resp);
    }

    @Test
    void getPermission() {
        WeChatCloudBatchDbService.WeChatGetPermissionReq req = new WeChatCloudBatchDbService.WeChatGetPermissionReq();
        req.setEnv("test");
        req.setCollectionName("test");
        WeChatCloudBatchDbService.WeChatGetPermissionResp resp = service.getPermission(req);
        assertNotNull(resp);
    }

    @Test
    void setPermission() {
        WeChatCloudBatchDbService.WeChatSetPermissionReq req = new WeChatCloudBatchDbService.WeChatSetPermissionReq();
        req.setEnv("test");
        req.setCollectionName("test");
        req.setAclTag("test");
        req.setRule("test");
        WeChatCloudBatchDbService.WeChatSetPermissionResp resp = service.setPermission(req);
        assertNotNull(resp);
    }

    @Test
    void dbrecordManage() {
        WeChatCloudBatchDbService.WeChatDbrecordManageReq req = new WeChatCloudBatchDbService.WeChatDbrecordManageReq();
        req.setAction("all");
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudBatchDbService.WeChatDbrecordManageResp resp = service.dbrecordManage(req);
        assertNotNull(resp);
    }

    @Test
    void dbindexManage() {
        WeChatCloudBatchDbService.WeChatDbindexManageReq req = new WeChatCloudBatchDbService.WeChatDbindexManageReq();
        req.setAction("all");
        req.setEnv("test");
        req.setCollectionName("test");
        req.setIndexes(new java.util.ArrayList<>());
        WeChatCloudBatchDbService.WeChatDbindexManageResp resp = service.dbindexManage(req);
        assertNotNull(resp);
    }
}
