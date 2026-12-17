package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatDraftService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatDraftServiceTest extends TestBase {

    static WeChatDraftService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatDraftService.class);
    }

    /**
     * 该接口官方已废弃（草稿箱/发布已全量开放），此处仅保留冒烟覆盖，屏蔽废弃告警。
     */
    @SuppressWarnings("deprecation")
    @Test
    void draftSwitch() {
        WeChatDraftService.WeChatDraftSwitchResp resp = service.draftSwitch(1);
        assertNotNull(resp);
    }

    @Test
    void draftUpdate() {
        WeChatDraftService.WeChatDraftUpdateReq req = new WeChatDraftService.WeChatDraftUpdateReq();
        req.setMediaId("test_media_id");
        req.setIndex(0);
        req.setArticles(new WeChatDraftService.WeChatDraftUpdateReqArticles());
        WeChatDraftService.WeChatDraftUpdateResp resp = service.draftUpdate(req);
        assertNotNull(resp);
    }

    @Test
    void draftBatchget() {
        WeChatDraftService.WeChatDraftBatchgetReq req = new WeChatDraftService.WeChatDraftBatchgetReq();
        req.setOffset(0);
        req.setCount(10);
        WeChatDraftService.WeChatDraftBatchgetResp resp = service.draftBatchget(req);
        assertNotNull(resp);
    }

    @Test
    void draftAdd() {
        WeChatDraftService.WeChatDraftAddReq req = new WeChatDraftService.WeChatDraftAddReq();
        req.setArticles(new java.util.ArrayList<>());
        WeChatDraftService.WeChatDraftAddResp resp = service.draftAdd(req);
        assertNotNull(resp);
    }

    @Test
    void draftCount() {
        WeChatDraftService.WeChatDraftCountResp resp = service.draftCount();
        assertNotNull(resp);
    }

    @Test
    void draftDelete() {
        WeChatDraftService.WeChatDraftDeleteReq req = new WeChatDraftService.WeChatDraftDeleteReq();
        req.setMediaId("test_media_id");
        WeChatDraftService.WeChatDraftDeleteResp resp = service.draftDelete(req);
        assertNotNull(resp);
    }

    @Test
    void getDraft() {
        WeChatDraftService.WeChatGetDraftReq req = new WeChatDraftService.WeChatGetDraftReq();
        req.setMediaId("test_media_id");
        WeChatDraftService.WeChatGetDraftResp resp = service.getDraft(req);
        assertNotNull(resp);
    }
}
