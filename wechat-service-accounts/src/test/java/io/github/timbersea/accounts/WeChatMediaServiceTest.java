package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatMediaService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatMediaServiceTest extends TestBase {

    static WeChatMediaService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatMediaService.class);
    }

    @Test
    void getMedia() {
        okhttp3.ResponseBody resp = service.getMedia("test_media_id");
        assertNotNull(resp);
    }

    @Test
    void uploadTempMedia() {
        WeChatMediaService.WeChatUploadTempMediaResp resp = service.uploadTempMedia("image",
                okhttp3.MultipartBody.Part.createFormData("media", "test.txt",
                        okhttp3.RequestBody.create("test", okhttp3.MediaType.parse("text/plain"))));
        assertNotNull(resp);
    }

    @Test
    void getHDVoice() {
        okhttp3.ResponseBody resp = service.getHDVoice("test_media_id");
        assertNotNull(resp);
    }
}
