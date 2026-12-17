package io.github.timbersea.open.platform;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatTemplateLibraryServiceTest extends TestBase {

    static WeChatTemplateLibraryService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatTemplateLibraryService.class);
    }

    @Test
    void getTemplatedRaftList() {
        WeChatTemplateLibraryService.WeChatGetTemplatedRaftListResp resp = service.getTemplatedRaftList();
        assertNotNull(resp);
    }

    @Test
    void addToTemplate() {
        WeChatTemplateLibraryService.WeChatAddToTemplateReq req =
                new WeChatTemplateLibraryService.WeChatAddToTemplateReq();
        req.setDraftId(0);
        WeChatTemplateLibraryService.WeChatAddToTemplateResp resp = service.addToTemplate(req);
        assertNotNull(resp);
    }

    @Test
    void getTemplateList() {
        WeChatTemplateLibraryService.WeChatGetTemplateListResp resp = service.getTemplateList(0);
        assertNotNull(resp);
    }

    @Test
    void deleteTemplate() {
        WeChatTemplateLibraryService.WeChatDeleteTemplateReq req =
                new WeChatTemplateLibraryService.WeChatDeleteTemplateReq();
        req.setTemplateId(0);
        WeChatTemplateLibraryService.WeChatDeleteTemplateResp resp = service.deleteTemplate(req);
        assertNotNull(resp);
    }
}
