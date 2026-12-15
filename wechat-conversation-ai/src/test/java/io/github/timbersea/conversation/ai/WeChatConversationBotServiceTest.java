package io.github.timbersea.conversation.ai;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeChatConversationBotServiceTest extends TestBase {

    static WeChatConversationBotService service;

    @BeforeAll
    public static void createService() {
        service = createService(WeChatConversationBotService.class);
    }

    @Test
    void importJson() {
        WeChatConversationBotService.SkillData skill = new WeChatConversationBotService.SkillData();
        skill.setSkill("售前咨询");
        skill.setIntent("查询营业时间");
        skill.setDisable(false);
        skill.setQuestions(Collections.singletonList("你们几点开门"));
        skill.setAnswers(Collections.singletonList("我们的营业时间是周一至周五 9:00-18:00"));
        skill.setAnswerMode(0);
        skill.setDisableRec(false);
        WeChatConversationBotService.WeChatImportJsonReq req = new WeChatConversationBotService.WeChatImportJsonReq();
        req.setMode(0);
        req.setData(Collections.singletonList(skill));
        WeChatConversationBotService.WeChatImportJsonResp resp = service.importJson(headers(), req);
        assertNotNull(resp);
    }

    @Test
    void publish() {
        WeChatConversationBotService.WeChatPublishResp resp = service.publish(headers());
        assertNotNull(resp);
    }

    @Test
    void effectiveProgress() {
        WeChatConversationBotService.WeChatEffectiveProgressReq req =
                new WeChatConversationBotService.WeChatEffectiveProgressReq();
        req.setEnv("online");
        WeChatConversationBotService.WeChatEffectiveProgressResp resp = service.effectiveProgress(headers(), req);
        assertNotNull(resp);
    }

    @Test
    void query() {
        WeChatConversationBotService.WeChatQueryReq req = new WeChatConversationBotService.WeChatQueryReq();
        req.setQuery("你好");
        req.setEnv("online");
        req.setFirstPrioritySkills(Collections.<String>emptyList());
        req.setSecondPrioritySkills(Collections.<String>emptyList());
        req.setUserName("test");
        req.setAvatar("https://example.com/img/avatar.png");
        req.setUserid("123");
        WeChatConversationBotService.WeChatQueryResp resp = service.query(headers(), req);
        assertNotNull(resp);
    }
}
