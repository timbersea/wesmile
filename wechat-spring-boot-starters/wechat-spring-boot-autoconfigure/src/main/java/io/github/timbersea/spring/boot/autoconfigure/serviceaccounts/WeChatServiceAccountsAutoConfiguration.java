package io.github.timbersea.spring.boot.autoconfigure.serviceaccounts;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WeChatTokenStorage;
import io.github.timbersea.spring.boot.autoconfigure.WeChatClients;
import io.github.timbersea.spring.wechat.service.annotation.WeChatScan;
import io.github.timbersea.service.accounts.WeChatUserService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 服务商模块的自动配置：类路径上有 WeChatUserService 且配置了 {@code wechat.service-accounts.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatServiceAccounts} 的客户端，
 * 并把 {@code io.github.timbersea.service.accounts} 下的接口注册成带 {@code sa} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatUserService.class})
@ConditionalOnProperty(prefix = "wechat.service-accounts", name = "app-id")
@EnableConfigurationProperties(WeChatServiceAccountsProperties.class)
@WeChatScan(basePackages = "${wechat.service-accounts.base-packages:io.github.timbersea.service.accounts}",
        weChatRef = "${wechat.service-accounts.client-ref:weChatServiceAccounts}",
        beanNamePrefix = "sa")
public class WeChatServiceAccountsAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatServiceAccounts";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatServiceAccounts(WeChatServiceAccountsProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
