package io.github.timbersea.spring.boot.autoconfigure;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WeChatTokenStorage;
import org.springframework.util.StringUtils;

/**
 * 用 starter 的配置项构造 {@link WeChat} 客户端。
 *
 * @author qian
 */
public final class WeChatClients {

    private WeChatClients() {
    }

    /**
     * @param properties   模块配置
     * @param tokenStorage access_token 存储器，可为 {@code null}（使用 SDK 默认实现）
     * @return 已初始化的客户端
     */
    public static WeChat create(WeChatProperties properties, WeChatTokenStorage tokenStorage) {
        String apiHost = StringUtils.hasText(properties.getApiHost())
                ? properties.getApiHost()
                : WeChatProperties.DEFAULT_API_HOST;
        return new WeChat(properties.getAppId(), properties.getAppSecret(), apiHost, tokenStorage,
                properties.isEnableLog());
    }
}
