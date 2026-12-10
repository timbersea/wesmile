package com.qian.spring.boot.autoconfigure.miniapp;

import com.qian.core.WeChat;
import com.qian.core.WeChatTokenStorage;
import com.qian.spring.boot.autoconfigure.WeChatClients;
import com.qian.spring.wechat.service.annotation.WeChatScan;
import com.qian.miniapp.WeChatMiniProgramService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 小程序模块的自动配置：类路径上有 WeChatMiniProgramService 且配置了 {@code wechat.miniapp.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatMiniProgram} 的客户端，
 * 并把 {@code com.qian.miniapp} 下的接口注册成带 {@code mp} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatMiniProgramService.class})
@ConditionalOnProperty(prefix = "wechat.miniapp", name = "app-id")
@EnableConfigurationProperties(WeChatMiniProgramProperties.class)
@WeChatScan(basePackages = "${wechat.miniapp.base-packages:com.qian.miniapp}",
        weChatRef = "${wechat.miniapp.client-ref:weChatMiniProgram}",
        beanNamePrefix = "mp")
public class WeChatMiniProgramAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatMiniProgram";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatMiniProgram(WeChatMiniProgramProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
