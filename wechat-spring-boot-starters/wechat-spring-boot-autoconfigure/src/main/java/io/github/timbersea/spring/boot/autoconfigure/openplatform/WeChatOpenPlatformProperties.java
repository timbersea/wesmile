package io.github.timbersea.spring.boot.autoconfigure.openplatform;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 开放平台模块（wechat-open-platform）的配置项，前缀 {@code wechat.open-platform}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.open-platform.base-packages} 覆盖扫描包、{@code wechat.open-platform.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.open-platform")
public class WeChatOpenPlatformProperties extends WeChatProperties {
}
