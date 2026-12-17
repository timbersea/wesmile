package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCloudCommonFunctionServiceTest extends TestBase {

    static WeChatCloudCommonFunctionService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCloudCommonFunctionService.class);
    }

    @Test
    void createFunction() {
        WeChatCloudCommonFunctionService.WeChatCreateFunctionReq req =
                new WeChatCloudCommonFunctionService.WeChatCreateFunctionReq();
        req.setEnv("test");
        req.setFunctionName("test");
        WeChatCloudCommonFunctionService.WeChatCreateFunctionResp resp = service.createFunction(req);
        assertNotNull(resp);
    }

    @Test
    void getCodeSecret() {
        WeChatCloudCommonFunctionService.WeChatGetCodeSecretResp resp = service.getCodeSecret();
        assertNotNull(resp);
    }

    @Test
    void getYploadSignature() {
        WeChatCloudCommonFunctionService.WeChatGetYploadSignatureReq req =
                new WeChatCloudCommonFunctionService.WeChatGetYploadSignatureReq();
        req.setHashedPayload("test");
        WeChatCloudCommonFunctionService.WeChatGetYploadSignatureResp resp = service.getYploadSignature(req);
        assertNotNull(resp);
    }

    @Test
    void getFuntionList() {
        WeChatCloudCommonFunctionService.WeChatGetFuntionListReq req =
                new WeChatCloudCommonFunctionService.WeChatGetFuntionListReq();
        req.setEnv("test");
        req.setLimit(0);
        req.setOffset(0);
        WeChatCloudCommonFunctionService.WeChatGetFuntionListResp resp = service.getFuntionList(req);
        assertNotNull(resp);
    }

    @Test
    void getFuntionLink() {
        WeChatCloudCommonFunctionService.WeChatGetFuntionLinkReq req =
                new WeChatCloudCommonFunctionService.WeChatGetFuntionLinkReq();
        req.setEnv("test");
        req.setFunctionName("test");
        WeChatCloudCommonFunctionService.WeChatGetFuntionLinkResp resp = service.getFuntionLink(req);
        assertNotNull(resp);
    }

    @Test
    void getUploadFuntionConfig() {
        WeChatCloudCommonFunctionService.WeChatGetUploadFuntionConfigReq req =
                new WeChatCloudCommonFunctionService.WeChatGetUploadFuntionConfigReq();
        req.setType(0);
        req.setEnv("test");
        req.setFunctionName("test");
        req.setConfig("test");
        WeChatCloudCommonFunctionService.WeChatGetUploadFuntionConfigResp resp = service.getUploadFuntionConfig(req);
        assertNotNull(resp);
    }

    @Test
    void getFuntionConfig() {
        WeChatCloudCommonFunctionService.WeChatGetFuntionConfigReq req =
                new WeChatCloudCommonFunctionService.WeChatGetFuntionConfigReq();
        req.setType(0);
        req.setEnv("test");
        req.setFunctionName("test");
        WeChatCloudCommonFunctionService.WeChatGetFuntionConfigResp resp = service.getFuntionConfig(req);
        assertNotNull(resp);
    }
}
