package com.qian.spring.boot.autoconfigure.officialaccount;

import com.qian.core.WeChat;
import com.qian.core.WeChatTokenStorage;
import com.qian.spring.boot.autoconfigure.WeChatClients;
import com.qian.spring.wechat.service.annotation.WeChatScan;
import com.qian.official.account.WeChatUserService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 公众号模块的自动配置：类路径上有 WeChatUserService 且配置了 {@code wechat.official-account.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatOfficialAccount} 的客户端，
 * 并把 {@code com.qian.official.account} 下的接口注册成带 {@code oa} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatUserService.class})
@ConditionalOnProperty(prefix = "wechat.official-account", name = "app-id")
@EnableConfigurationProperties(WeChatOfficialAccountProperties.class)
@WeChatScan(basePackages = "${wechat.official-account.base-packages:com.qian.official.account}",
        weChatRef = "${wechat.official-account.client-ref:weChatOfficialAccount}",
        beanNamePrefix = "oa")
public class WeChatOfficialAccountAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatOfficialAccount";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatOfficialAccount(WeChatOfficialAccountProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
