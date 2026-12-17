package io.github.timbersea.spring.boot.autoconfigure.officialaccount;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 公众号模块（wechat-official-account）的配置项，前缀 {@code wechat.official-account}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.official-account.base-packages} 覆盖扫描包、{@code wechat.official-account.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.official-account")
public class WeChatOfficialAccountProperties extends WeChatProperties {
}
