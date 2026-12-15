package io.github.timbersea.spring.wechat;

import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.pay.core.WeChatPayConfig;
import io.github.timbersea.pay.payment.jsapi.WeChatPayJsapiService;
import io.github.timbersea.spring.wechat.pay.WeChatPayApiFactoryBean;
import io.github.timbersea.spring.wechat.pay.annotation.WeChatPayScan;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Proxy;
import java.security.KeyPair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 支付模块的扫描测试：用现场生成的 RSA 私钥构造客户端，全程不发请求。
 *
 * @author qian
 */
class WeChatPayScanTest {

    private static String privateKeyPem;

    @BeforeAll
    static void generateKeys() {
        KeyPair keyPair = RsaTestKeys.generate();
        privateKeyPem = RsaTestKeys.toPrivateKeyPem(keyPair);
    }

    @Configuration
    @WeChatPayScan(basePackages = "io.github.timbersea.pay.payment.jsapi", clientRef = "weChatPayClient")
    static class PayScanConfig {

        @Bean
        public WeChatPayClient weChatPayClient() {
            WeChatPayConfig config = WeChatPayConfig.create()
                    .mchId("1900000001")
                    .serialNo("5157F09EFDC096DE15EBE81A47057A7232F1B8E1")
                    .apiV3Key("0123456789abcdef0123456789abcdef")
                    .privateKeyPem(privateKeyPem)
                    // 单元测试不校验微信支付响应签名，因此无需准备平台证书
                    .verifySignature(false);
            return WeChatPayClient.create(config);
        }
    }

    @Test
    void registersPayApiProxy() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PayScanConfig.class)) {
            assertTrue(context.containsBean("weChatPayJsapiService"));

            WeChatPayJsapiService service = context.getBean(WeChatPayJsapiService.class);
            assertNotNull(service);
            assertTrue(Proxy.isProxyClass(service.getClass()), "注入的应该是 Retrofit 动态代理");

            Object factoryBean = context.getBean("&weChatPayJsapiService");
            assertTrue(factoryBean instanceof WeChatPayApiFactoryBean);
            assertEquals(WeChatPayJsapiService.class, ((WeChatPayApiFactoryBean) factoryBean).getObjectType());
        }
    }
}
