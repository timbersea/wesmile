package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatMaterialService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMaterialServiceTest extends TestBase {

    static WeChatMaterialService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMaterialService.class);
    }

    @Test
    void getMaterial() {
        WeChatMaterialService.WeChatGetMaterialReq req = new WeChatMaterialService.WeChatGetMaterialReq();
        req.setMediaId("test_media_id");
        WeChatMaterialService.WeChatGetMaterialResp resp = service.getMaterial(req);
        assertNotNull(resp);
    }

    @Test
    void getMaterialCount() {
        WeChatMaterialService.WeChatGetMaterialCountResp resp = service.getMaterialCount();
        assertNotNull(resp);
    }

    @Test
    void batchGetMaterial() {
        WeChatMaterialService.WeChatBatchGetMaterialReq req = new WeChatMaterialService.WeChatBatchGetMaterialReq();
        req.setType("image");
        req.setOffset(0);
        req.setCount(20);
        WeChatMaterialService.WeChatBatchGetMaterialResp resp = service.batchGetMaterial(req);
        assertNotNull(resp);
    }

    @Test
    void addMaterial() {
        WeChatMaterialService.WeChatAddMaterialResp resp = service.addMaterial("image",
                okhttp3.MultipartBody.Part.createFormData("media", "test.txt",
                        okhttp3.RequestBody.create("test", okhttp3.MediaType.parse("text/plain"))),
                okhttp3.RequestBody.create("{}", okhttp3.MediaType.parse("application/json")));
        assertNotNull(resp);
    }

    @Test
    void delMaterial() {
        WeChatMaterialService.WeChatDelMaterialReq req = new WeChatMaterialService.WeChatDelMaterialReq();
        req.setMediaId("test_media_id");
        WeChatMaterialService.WeChatDelMaterialResp resp = service.delMaterial(req);
        assertNotNull(resp);
    }
}
