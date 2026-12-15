package io.github.timbersea.accounts;

import io.github.timbersea.service.accounts.WeChatTemplateMessageService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatTemplateMessageServiceTest extends TestBase {

    static WeChatTemplateMessageService service;

    @BeforeAll
    public static void createService() {
        service = weChat.createService(WeChatTemplateMessageService.class);
    }

    @Test
    void sendTemplateMessage() {
        WeChatTemplateMessageService.WeChatSendTemplateMessageReq req =
                new WeChatTemplateMessageService.WeChatSendTemplateMessageReq();
        req.setTouser("test");
        req.setTemplateId("test");
        req.setData(new WeChatTemplateMessageService.WeChatSendTemplateMessageReqData());
        WeChatTemplateMessageService.WeChatSendTemplateMessageResp resp = service.sendTemplateMessage(req);
        assertNotNull(resp);
    }

    @Test
    void addTemplate() {
        WeChatTemplateMessageService.WeChatAddTemplateReq req = new WeChatTemplateMessageService.WeChatAddTemplateReq();
        req.setTemplateIdShort("47123");
        req.setKeywordNameList(new java.util.ArrayList<>());
        WeChatTemplateMessageService.WeChatAddTemplateResp resp = service.addTemplate(req);
        assertNotNull(resp);
    }

    @Test
    void queryBlockTmplMsg() {
        WeChatTemplateMessageService.WeChatQueryBlockTmplMsgReq req =
                new WeChatTemplateMessageService.WeChatQueryBlockTmplMsgReq();
        req.setTmplMsgId("test");
        req.setLargestId(0);
        req.setLimit(100);
        WeChatTemplateMessageService.WeChatQueryBlockTmplMsgResp resp = service.queryBlockTmplMsg(req);
        assertNotNull(resp);
    }

    @Test
    void deleteTemplate() {
        WeChatTemplateMessageService.WeChatDeleteTemplateReq req =
                new WeChatTemplateMessageService.WeChatDeleteTemplateReq();
        req.setTemplateId("test");
        WeChatTemplateMessageService.WeChatDeleteTemplateResp resp = service.deleteTemplate(req);
        assertNotNull(resp);
    }

    @Test
    void getAllTemplates() {
        WeChatTemplateMessageService.WeChatGetAllTemplatesResp resp = service.getAllTemplates();
        assertNotNull(resp);
    }

    @Test
    void getIndustry() {
        WeChatTemplateMessageService.WeChatGetIndustryResp resp = service.getIndustry();
        assertNotNull(resp);
    }

    @Test
    void setIndustry() {
        WeChatTemplateMessageService.WeChatSetIndustryReq req = new WeChatTemplateMessageService.WeChatSetIndustryReq();
        req.setIndustryId1("1");
        req.setIndustryId2("4");
        WeChatTemplateMessageService.WeChatSetIndustryResp resp = service.setIndustry(req);
        assertNotNull(resp);
    }
}
