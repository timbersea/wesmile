package io.github.timbersea.spring.boot.autoconfigure.channelsshop;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 视频号小店模块（wechat-channels-shop）的配置项，前缀 {@code wechat.channels-shop}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.channels-shop.base-packages} 覆盖扫描包、{@code wechat.channels-shop.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.channels-shop")
public class WeChatChannelsShopProperties extends WeChatProperties {
}
