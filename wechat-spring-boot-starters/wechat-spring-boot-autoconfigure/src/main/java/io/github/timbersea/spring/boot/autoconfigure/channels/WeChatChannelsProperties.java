package io.github.timbersea.spring.boot.autoconfigure.channels;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 视频号模块（wechat-channels）的配置项，前缀 {@code wechat.channels}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.channels.base-packages} 覆盖扫描包、{@code wechat.channels.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.channels")
public class WeChatChannelsProperties extends WeChatProperties {
}
