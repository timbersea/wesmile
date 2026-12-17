package io.github.timbersea.spring.boot.autoconfigure.openplatform;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WeChatTokenStorage;
import io.github.timbersea.spring.boot.autoconfigure.WeChatClients;
import io.github.timbersea.spring.wechat.service.annotation.WeChatScan;
import io.github.timbersea.open.platform.WeChatAmsOpenService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 开放平台模块的自动配置：类路径上有 WeChatAmsOpenService 且配置了 {@code wechat.open-platform.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatOpenPlatform} 的客户端，
 * 并把 {@code io.github.timbersea.open.platform} 下的接口注册成带 {@code open} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatAmsOpenService.class})
@ConditionalOnProperty(prefix = "wechat.open-platform", name = "app-id")
@EnableConfigurationProperties(WeChatOpenPlatformProperties.class)
@WeChatScan(basePackages = "${wechat.open-platform.base-packages:io.github.timbersea.open.platform}",
        weChatRef = "${wechat.open-platform.client-ref:weChatOpenPlatform}",
        beanNamePrefix = "open")
public class WeChatOpenPlatformAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatOpenPlatform";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatOpenPlatform(WeChatOpenPlatformProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
