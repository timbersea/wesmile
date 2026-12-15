package io.github.timbersea.spring.boot.autoconfigure.miniapp;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 小程序模块（wechat-miniapp）的配置项，前缀 {@code wechat.miniapp}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.miniapp.base-packages} 覆盖扫描包、{@code wechat.miniapp.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.miniapp")
public class WeChatMiniProgramProperties extends WeChatProperties {
}
