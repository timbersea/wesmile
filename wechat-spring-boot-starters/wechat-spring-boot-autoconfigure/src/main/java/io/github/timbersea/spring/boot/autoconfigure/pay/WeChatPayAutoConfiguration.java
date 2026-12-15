package io.github.timbersea.spring.boot.autoconfigure.pay;

import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.pay.payment.jsapi.WeChatPayJsapiService;
import io.github.timbersea.spring.wechat.pay.annotation.WeChatPayScan;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 微信支付 v3 的自动配置：配置了 {@code wechat.pay.mch-id} 才生效。
 *
 * <p>生效后容器里会有一个名为 {@code weChatPayClient} 的客户端，
 * 并把 {@code io.github.timbersea.pay} 下的接口注册成带 {@code pay} 前缀的 bean（如 {@code payWeChatPayJsapiService}）。
 *
 * @author qian
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({WeChatPayClient.class, WeChatPayJsapiService.class})
@ConditionalOnProperty(prefix = "wechat.pay", name = "mch-id")
@EnableConfigurationProperties(WeChatPayProperties.class)
@WeChatPayScan(basePackages = "${wechat.pay.base-packages:io.github.timbersea.pay}",
        clientRef = "${wechat.pay.client-ref:weChatPayClient}",
        beanNamePrefix = "pay")
public class WeChatPayAutoConfiguration {

    public static final String CLIENT_BEAN_NAME = "weChatPayClient";

    @Bean(name = CLIENT_BEAN_NAME)
    @ConditionalOnMissingBean(name = CLIENT_BEAN_NAME)
    public WeChatPayClient weChatPayClient(WeChatPayProperties properties) {
        return properties.toClient();
    }
}
