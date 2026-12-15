package io.github.timbersea.spring.boot.autoconfigure.conversationai;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 对话机器人模块（wechat-conversation-ai）的配置项，前缀 {@code wechat.conversation-ai}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.conversation-ai.base-packages} 覆盖扫描包、{@code wechat.conversation-ai.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.conversation-ai")
public class WeChatConversationAiProperties extends WeChatProperties {
}
