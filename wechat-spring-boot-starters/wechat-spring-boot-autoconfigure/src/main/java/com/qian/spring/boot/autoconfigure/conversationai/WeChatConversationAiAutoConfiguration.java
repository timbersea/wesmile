package com.qian.spring.boot.autoconfigure.conversationai;

import com.qian.core.WeChat;
import com.qian.core.WeChatTokenStorage;
import com.qian.spring.boot.autoconfigure.WeChatClients;
import com.qian.spring.wechat.service.annotation.WeChatScan;
import com.qian.conversation.ai.WeChatConversationBotService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 对话机器人模块的自动配置：类路径上有 WeChatConversationBotService 且配置了 {@code wechat.conversation-ai.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatConversationAi} 的客户端，
 * 并把 {@code com.qian.conversation.ai} 下的接口注册成带 {@code ai} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatConversationBotService.class})
@ConditionalOnProperty(prefix = "wechat.conversation-ai", name = "app-id")
@EnableConfigurationProperties(WeChatConversationAiProperties.class)
@WeChatScan(basePackages = "${wechat.conversation-ai.base-packages:com.qian.conversation.ai}",
        weChatRef = "${wechat.conversation-ai.client-ref:weChatConversationAi}",
        beanNamePrefix = "ai")
public class WeChatConversationAiAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatConversationAi";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatConversationAi(WeChatConversationAiProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
