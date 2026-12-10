package com.qian.spring.boot.autoconfigure.channels;

import com.qian.core.WeChat;
import com.qian.core.WeChatTokenStorage;
import com.qian.spring.boot.autoconfigure.WeChatClients;
import com.qian.spring.wechat.service.annotation.WeChatScan;
import com.qian.channels.WeChatChannelsLiveService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 视频号模块的自动配置：类路径上有 WeChatChannelsLiveService 且配置了 {@code wechat.channels.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatChannels} 的客户端，
 * 并把 {@code com.qian.channels} 下的接口注册成带 {@code ch} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatChannelsLiveService.class})
@ConditionalOnProperty(prefix = "wechat.channels", name = "app-id")
@EnableConfigurationProperties(WeChatChannelsProperties.class)
@WeChatScan(basePackages = "${wechat.channels.base-packages:com.qian.channels}",
        weChatRef = "${wechat.channels.client-ref:weChatChannels}",
        beanNamePrefix = "ch",
        excludePackages = "com.qian.channels.shop")
public class WeChatChannelsAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatChannels";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatChannels(WeChatChannelsProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
