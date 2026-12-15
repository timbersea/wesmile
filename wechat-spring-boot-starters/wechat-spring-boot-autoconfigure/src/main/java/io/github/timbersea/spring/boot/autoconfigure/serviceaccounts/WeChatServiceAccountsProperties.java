package io.github.timbersea.spring.boot.autoconfigure.serviceaccounts;

import io.github.timbersea.spring.boot.autoconfigure.WeChatProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 服务商模块（wechat-service-accounts）的配置项，前缀 {@code wechat.service-accounts}。
 *
 * <p>除继承的 appid / appSecret / apiHost / enableLog 外，
 * 还支持 {@code wechat.service-accounts.base-packages} 覆盖扫描包、{@code wechat.service-accounts.client-ref} 指定客户端 bean。
 *
 * @author qian
 */
@ConfigurationProperties(prefix = "wechat.service-accounts")
public class WeChatServiceAccountsProperties extends WeChatProperties {
}
