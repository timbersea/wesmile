package io.github.timbersea.spring.boot.autoconfigure;

import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.spring.boot.autoconfigure.pay.WeChatPayAutoConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * wechat-pay-spring-boot-starter：配了 {@code wechat.pay.mch-id} 就装配支付客户端 + 接口代理，没配就整体退让。
 *
 * <p>全程不发起真实请求，只验证 bean 装配结果。
 *
 * @author qian
 */
class AutoConfigurationSmokeTest {

    @Test
    void assemblesPay() {
        String privateKey = RsaTestKeys.toPrivateKeyPem(RsaTestKeys.generate());
        runner(WeChatPayAutoConfiguration.class)
                .withPropertyValues(
                        "wechat.pay.mch-id=1900000001",
                        "wechat.pay.serial-no=5157F09EFDC096DE15EBE81A47057A7232F1B8E1",
                        "wechat.pay.api-v3-key=0123456789abcdef0123456789abcdef",
                        "wechat.pay.verify-signature=false",
                        "wechat.pay.private-key=" + privateKey)
                .run(context -> {
                    assertNotNull(context.getBean("weChatPayClient", WeChatPayClient.class));
                    assertTrue(context.containsBean("payWeChatPayJsapiService"));
                });
    }

    @Test
    void backsOffWithoutMchId() {
        runner(WeChatPayAutoConfiguration.class)
                .run(context -> {
                    assertFalse(context.containsBean("weChatPayClient"));
                    assertFalse(context.containsBean("payWeChatPayJsapiService"));
                });
    }

    private ApplicationContextRunner runner(Class<?>... configurations) {
        return new ApplicationContextRunner().withConfiguration(AutoConfigurations.of(configurations));
    }
}