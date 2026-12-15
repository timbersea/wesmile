package io.github.timbersea.spring.boot.autoconfigure.channelsshop;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WeChatTokenStorage;
import io.github.timbersea.spring.boot.autoconfigure.WeChatClients;
import io.github.timbersea.spring.wechat.service.annotation.WeChatScan;
import io.github.timbersea.channels.shop.WeChatShopAddressService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 视频号小店模块的自动配置：类路径上有 WeChatShopAddressService 且配置了 {@code wechat.channels-shop.app-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatChannelsShop} 的客户端，
 * 并把 {@code io.github.timbersea.channels.shop} 下的接口注册成带 {@code shop} 前缀的 bean。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChat.class, WeChatShopAddressService.class})
@ConditionalOnProperty(prefix = "wechat.channels-shop", name = "app-id")
@EnableConfigurationProperties(WeChatChannelsShopProperties.class)
@WeChatScan(basePackages = "${wechat.channels-shop.base-packages:io.github.timbersea.channels.shop}",
        weChatRef = "${wechat.channels-shop.client-ref:weChatChannelsShop}",
        beanNamePrefix = "shop")
public class WeChatChannelsShopAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatChannelsShop";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChat weChatChannelsShop(WeChatChannelsShopProperties properties, ObjectProvider<WeChatTokenStorage> tokenStorage) {
        return WeChatClients.create(properties, tokenStorage.getIfAvailable());
    }
}
