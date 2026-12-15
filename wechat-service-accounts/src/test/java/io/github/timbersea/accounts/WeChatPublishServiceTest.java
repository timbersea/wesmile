package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatPublishService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatPublishServiceTest extends TestBase {

    static WeChatPublishService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatPublishService.class);
    }

    @Test
    void freepublishBatchget() {
        WeChatPublishService.WeChatFreepublishBatchgetReq req = new WeChatPublishService.WeChatFreepublishBatchgetReq();
        req.setOffset(0);
        req.setCount(10);
        WeChatPublishService.WeChatFreepublishBatchgetResp resp = service.freepublishBatchget(req);
        assertNotNull(resp);
    }

    @Test
    void freepublishDelete() {
        WeChatPublishService.WeChatFreepublishDeleteReq req = new WeChatPublishService.WeChatFreepublishDeleteReq();
        req.setArticleId("ARTICLE_ID");
        WeChatPublishService.WeChatFreepublishDeleteResp resp = service.freepublishDelete(req);
        assertNotNull(resp);
    }

    @Test
    void freepublishGet() {
        WeChatPublishService.WeChatFreepublishGetReq req = new WeChatPublishService.WeChatFreepublishGetReq();
        req.setPublishId("100000001");
        WeChatPublishService.WeChatFreepublishGetResp resp = service.freepublishGet(req);
        assertNotNull(resp);
    }

    @Test
    void freepublishGetarticle() {
        WeChatPublishService.WeChatFreepublishGetarticleReq req =
                new WeChatPublishService.WeChatFreepublishGetarticleReq();
        req.setArticleId("ARTICLE_ID");
        WeChatPublishService.WeChatFreepublishGetarticleResp resp = service.freepublishGetarticle(req);
        assertNotNull(resp);
    }

    @Test
    void freepublishSubmit() {
        WeChatPublishService.WeChatFreepublishSubmitReq req = new WeChatPublishService.WeChatFreepublishSubmitReq();
        req.setMediaId("test_media_id");
        WeChatPublishService.WeChatFreepublishSubmitResp resp = service.freepublishSubmit(req);
        assertNotNull(resp);
    }
}
