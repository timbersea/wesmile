package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatTagService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatTagServiceTest extends TestBase {

    static WeChatTagService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatTagService.class);
    }

    @Test
    void getTagFans() {
        WeChatTagService.WeChatGetTagFansReq req = new WeChatTagService.WeChatGetTagFansReq();
        WeChatTagService.WeChatGetTagFansResp resp = service.getTagFans(req);
        assertNotNull(resp);
    }

    @Test
    void getTags() {
        WeChatTagService.WeChatGetTagsResp resp = service.getTags();
        assertNotNull(resp);
    }

    @Test
    void createTag() {
        WeChatTagService.WeChatCreateTagReq req = new WeChatTagService.WeChatCreateTagReq();
        req.setTag(new WeChatTagService.WeChatCreateTagReqTag());
        WeChatTagService.WeChatCreateTagResp resp = service.createTag(req);
        assertNotNull(resp);
    }

    @Test
    void updateTag() {
        WeChatTagService.WeChatUpdateTagReq req = new WeChatTagService.WeChatUpdateTagReq();
        req.setTag(new WeChatTagService.WeChatUpdateTagReqTag());
        WeChatTagService.WeChatUpdateTagResp resp = service.updateTag(req);
        assertNotNull(resp);
    }

    @Test
    void deleteTag() {
        WeChatTagService.WeChatDeleteTagReq req = new WeChatTagService.WeChatDeleteTagReq();
        WeChatTagService.WeChatDeleteTagResp resp = service.deleteTag(req);
        assertNotNull(resp);
    }

    @Test
    void batchUntagging() {
        WeChatTagService.WeChatBatchUntaggingReq req = new WeChatTagService.WeChatBatchUntaggingReq();
        req.setOpenidList(new java.util.ArrayList<>());
        req.setTagid(0);
        WeChatTagService.WeChatBatchUntaggingResp resp = service.batchUntagging(req);
        assertNotNull(resp);
    }

    @Test
    void batchTagging() {
        WeChatTagService.WeChatBatchTaggingReq req = new WeChatTagService.WeChatBatchTaggingReq();
        req.setOpenidList(new java.util.ArrayList<>());
        req.setTagid(0);
        WeChatTagService.WeChatBatchTaggingResp resp = service.batchTagging(req);
        assertNotNull(resp);
    }

    @Test
    void getTagidList() {
        WeChatTagService.WeChatGetTagidListReq req = new WeChatTagService.WeChatGetTagidListReq();
        req.setOpenid("oTestOpenid");
        WeChatTagService.WeChatGetTagidListResp resp = service.getTagidList(req);
        assertNotNull(resp);
    }
}
