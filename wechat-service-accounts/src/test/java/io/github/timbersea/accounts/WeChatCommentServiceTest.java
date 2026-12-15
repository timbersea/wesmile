package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatCommentService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatCommentServiceTest extends TestBase {

    static WeChatCommentService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatCommentService.class);
    }

    @Test
    void openArticleComment() {
        WeChatCommentService.WeChatOpenArticleCommentReq req = new WeChatCommentService.WeChatOpenArticleCommentReq();
        req.setMsgDataId(0);
        WeChatCommentService.WeChatOpenArticleCommentResp resp = service.openArticleComment(req);
        assertNotNull(resp);
    }

    @Test
    void listComment() {
        WeChatCommentService.WeChatListCommentReq req = new WeChatCommentService.WeChatListCommentReq();
        req.setMsgDataId(0);
        req.setBegin(0);
        req.setCount(0);
        req.setType(0);
        WeChatCommentService.WeChatListCommentResp resp = service.listComment(req);
        assertNotNull(resp);
    }

    @Test
    void closecomment() {
        WeChatCommentService.WeChatClosecommentReq req = new WeChatCommentService.WeChatClosecommentReq();
        req.setMsgDataId(0);
        WeChatCommentService.WeChatClosecommentResp resp = service.closecomment(req);
        assertNotNull(resp);
    }

    @Test
    void electcomment() {
        WeChatCommentService.WeChatElectcommentReq req = new WeChatCommentService.WeChatElectcommentReq();
        req.setMsgDataId(0);
        req.setUserCommentId(0);
        WeChatCommentService.WeChatElectcommentResp resp = service.electcomment(req);
        assertNotNull(resp);
    }

    @Test
    void unelectcomment() {
        WeChatCommentService.WeChatUnelectcommentReq req = new WeChatCommentService.WeChatUnelectcommentReq();
        req.setMsgDataId(0);
        req.setUserCommentId(0);
        WeChatCommentService.WeChatUnelectcommentResp resp = service.unelectcomment(req);
        assertNotNull(resp);
    }

    @Test
    void delcomment() {
        WeChatCommentService.WeChatDelcommentReq req = new WeChatCommentService.WeChatDelcommentReq();
        req.setMsgDataId(0);
        req.setUserCommentId(0);
        WeChatCommentService.WeChatDelcommentResp resp = service.delcomment(req);
        assertNotNull(resp);
    }

    @Test
    void replycomment() {
        WeChatCommentService.WeChatReplycommentReq req = new WeChatCommentService.WeChatReplycommentReq();
        req.setMsgDataId(0);
        req.setUserCommentId(0);
        req.setContent("test");
        WeChatCommentService.WeChatReplycommentResp resp = service.replycomment(req);
        assertNotNull(resp);
    }

    @Test
    void delreplycomment() {
        WeChatCommentService.WeChatDelreplycommentReq req = new WeChatCommentService.WeChatDelreplycommentReq();
        req.setMsgDataId(0);
        req.setUserCommentId(0);
        WeChatCommentService.WeChatDelreplycommentResp resp = service.delreplycomment(req);
        assertNotNull(resp);
    }
}
