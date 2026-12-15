package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonDbServiceTest extends TestBase {

    static WeChatCloudCommonDbService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonDbService.class);
    }

    @Test
    void dbcollectionManage() {
        WeChatCloudCommonDbService.WeChatDbcollectionManageReq req =
                new WeChatCloudCommonDbService.WeChatDbcollectionManageReq();
        req.setEnv("test");
        req.setAction("all");
        req.setCollectionName("test");
        WeChatCloudCommonDbService.WeChatDbcollectionManageResp resp = service.dbcollectionManage(req);
        assertNotNull(resp);
    }

    @Test
    void getDatabaseCollection() {
        WeChatCloudCommonDbService.WeChatGetDatabaseCollectionReq req =
                new WeChatCloudCommonDbService.WeChatGetDatabaseCollectionReq();
        req.setEnv("test");
        WeChatCloudCommonDbService.WeChatGetDatabaseCollectionResp resp = service.getDatabaseCollection(req);
        assertNotNull(resp);
    }

    @Test
    void addDatabaseCollection() {
        WeChatCloudCommonDbService.WeChatAddDatabaseCollectionReq req =
                new WeChatCloudCommonDbService.WeChatAddDatabaseCollectionReq();
        req.setEnv("test");
        req.setCollectionName("test");
        WeChatCloudCommonDbService.WeChatAddDatabaseCollectionResp resp = service.addDatabaseCollection(req);
        assertNotNull(resp);
    }

    @Test
    void deleteDatabaseCollection() {
        WeChatCloudCommonDbService.WeChatDeleteDatabaseCollectionReq req =
                new WeChatCloudCommonDbService.WeChatDeleteDatabaseCollectionReq();
        req.setEnv("test");
        req.setCollectionName("test");
        WeChatCloudCommonDbService.WeChatDeleteDatabaseCollectionResp resp = service.deleteDatabaseCollection(req);
        assertNotNull(resp);
    }

    @Test
    void aggregateDatabase() {
        WeChatCloudCommonDbService.WeChatAggregateDatabaseReq req =
                new WeChatCloudCommonDbService.WeChatAggregateDatabaseReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatAggregateDatabaseResp resp = service.aggregateDatabase(req);
        assertNotNull(resp);
    }

    @Test
    void importDatabaseItem() {
        WeChatCloudCommonDbService.WeChatImportDatabaseItemReq req =
                new WeChatCloudCommonDbService.WeChatImportDatabaseItemReq();
        req.setEnv("test");
        req.setCollectionName("test");
        req.setFilePath("test");
        req.setFileType(0);
        req.setStopOnError(false);
        req.setConflictMode(0);
        WeChatCloudCommonDbService.WeChatImportDatabaseItemResp resp = service.importDatabaseItem(req);
        assertNotNull(resp);
    }

    @Test
    void exportDatabaseItem() {
        WeChatCloudCommonDbService.WeChatExportDatabaseItemReq req =
                new WeChatCloudCommonDbService.WeChatExportDatabaseItemReq();
        req.setEnv("test");
        req.setFilePath("test");
        req.setFileType(0);
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatExportDatabaseItemResp resp = service.exportDatabaseItem(req);
        assertNotNull(resp);
    }

    @Test
    void getDatabaseMigrateStatus() {
        WeChatCloudCommonDbService.WeChatGetDatabaseMigrateStatusReq req =
                new WeChatCloudCommonDbService.WeChatGetDatabaseMigrateStatusReq();
        req.setEnv("test");
        req.setJobId(0);
        WeChatCloudCommonDbService.WeChatGetDatabaseMigrateStatusResp resp = service.getDatabaseMigrateStatus(req);
        assertNotNull(resp);
    }

    @Test
    void updateDatabaseIndex() {
        WeChatCloudCommonDbService.WeChatUpdateDatabaseIndexReq req =
                new WeChatCloudCommonDbService.WeChatUpdateDatabaseIndexReq();
        req.setEnv("test");
        req.setCollectionName("test");
        req.setCreateIndexes(new java.util.ArrayList<>());
        req.setDropIndexes(new java.util.ArrayList<>());
        WeChatCloudCommonDbService.WeChatUpdateDatabaseIndexResp resp = service.updateDatabaseIndex(req);
        assertNotNull(resp);
    }

    @Test
    void getDatabaseCount() {
        WeChatCloudCommonDbService.WeChatGetDatabaseCountReq req =
                new WeChatCloudCommonDbService.WeChatGetDatabaseCountReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatGetDatabaseCountResp resp = service.getDatabaseCount(req);
        assertNotNull(resp);
    }

    @Test
    void addDatabaseItem() {
        WeChatCloudCommonDbService.WeChatAddDatabaseItemReq req =
                new WeChatCloudCommonDbService.WeChatAddDatabaseItemReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatAddDatabaseItemResp resp = service.addDatabaseItem(req);
        assertNotNull(resp);
    }

    @Test
    void deleteDatabaseItem() {
        WeChatCloudCommonDbService.WeChatDeleteDatabaseItemReq req =
                new WeChatCloudCommonDbService.WeChatDeleteDatabaseItemReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatDeleteDatabaseItemResp resp = service.deleteDatabaseItem(req);
        assertNotNull(resp);
    }

    @Test
    void getDatabaseRecord() {
        WeChatCloudCommonDbService.WeChatGetDatabaseRecordReq req =
                new WeChatCloudCommonDbService.WeChatGetDatabaseRecordReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatGetDatabaseRecordResp resp = service.getDatabaseRecord(req);
        assertNotNull(resp);
    }

    @Test
    void updateDatabaseRecord() {
        WeChatCloudCommonDbService.WeChatUpdateDatabaseRecordReq req =
                new WeChatCloudCommonDbService.WeChatUpdateDatabaseRecordReq();
        req.setEnv("test");
        req.setQuery("test");
        WeChatCloudCommonDbService.WeChatUpdateDatabaseRecordResp resp = service.updateDatabaseRecord(req);
        assertNotNull(resp);
    }
}
