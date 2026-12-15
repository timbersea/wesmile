package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudBatchFunctionServiceTest extends TestBase {

    static WeChatCloudBatchFunctionService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudBatchFunctionService.class);
    }

    @Test
    void batchuUloadCloudFunction() {
        WeChatCloudBatchFunctionService.WeChatBatchuUloadCloudFunctionReq req =
                new WeChatCloudBatchFunctionService.WeChatBatchuUloadCloudFunctionReq();
        req.setFunctionname("test");
        req.setEnvs(new java.util.ArrayList<>());
        req.setZipfile("test");
        WeChatCloudBatchFunctionService.WeChatBatchuUloadCloudFunctionResp resp = service.batchuUloadCloudFunction(req);
        assertNotNull(resp);
    }

    @Test
    void uploadCloudFunctionConfig() {
        WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionConfigReq req =
                new WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionConfigReq();
        req.setEnv("test");
        req.setFunctionname("test");
        WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionConfigResp resp =
                service.uploadCloudFunctionConfig(req);
        assertNotNull(resp);
    }

    @Test
    void deleteCloudFunction() {
        WeChatCloudBatchFunctionService.WeChatDeleteCloudFunctionReq req =
                new WeChatCloudBatchFunctionService.WeChatDeleteCloudFunctionReq();
        req.setFunctionname("test");
        req.setEnv("test");
        WeChatCloudBatchFunctionService.WeChatDeleteCloudFunctionResp resp = service.deleteCloudFunction(req);
        assertNotNull(resp);
    }

    @Test
    void getCloudFunctionList() {
        WeChatCloudBatchFunctionService.WeChatGetCloudFunctionListReq req =
                new WeChatCloudBatchFunctionService.WeChatGetCloudFunctionListReq();
        req.setEnv("test");
        WeChatCloudBatchFunctionService.WeChatGetCloudFunctionListResp resp = service.getCloudFunctionList(req);
        assertNotNull(resp);
    }

    @Test
    void getTriggers() {
        WeChatCloudBatchFunctionService.WeChatGetTriggersReq req =
                new WeChatCloudBatchFunctionService.WeChatGetTriggersReq();
        req.setEnv("test");
        req.setFuncname("test");
        WeChatCloudBatchFunctionService.WeChatGetTriggersResp resp = service.getTriggers(req);
        assertNotNull(resp);
    }

    @Test
    void updateTriggers() {
        WeChatCloudBatchFunctionService.WeChatUpdateTriggersReq req =
                new WeChatCloudBatchFunctionService.WeChatUpdateTriggersReq();
        req.setTriggers(new java.util.ArrayList<>());
        req.setFuncname("test");
        req.setEnvs(new java.util.ArrayList<>());
        WeChatCloudBatchFunctionService.WeChatUpdateTriggersResp resp = service.updateTriggers(req);
        assertNotNull(resp);
    }

    @Test
    void invokeCloudFunction() {
        WeChatCloudBatchFunctionService.WeChatInvokeCloudFunctionReq req =
                new WeChatCloudBatchFunctionService.WeChatInvokeCloudFunctionReq();
        req.setEnv("test");
        req.setName("test_name");
        req.setReqData("test");
        WeChatCloudBatchFunctionService.WeChatInvokeCloudFunctionResp resp = service.invokeCloudFunction(req);
        assertNotNull(resp);
    }

    @Test
    void uploadCloudFunctionCode() {
        WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionCodeReq req =
                new WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionCodeReq();
        req.setFunctionname("test");
        req.setEnvs(new java.util.ArrayList<>());
        req.setZipfile("test");
        WeChatCloudBatchFunctionService.WeChatUploadCloudFunctionCodeResp resp = service.uploadCloudFunctionCode(req);
        assertNotNull(resp);
    }
}
