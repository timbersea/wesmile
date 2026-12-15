package io.github.timbersea.spring.wechat.pay;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScanner;
import io.github.timbersea.spring.wechat.scan.AbstractWeChatScannerConfigurer;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * 以普通 bean 形式配置「微信支付接口扫描」，供 XML 或 Java 配置类使用。
 *
 * <p>示例：
 * <pre>{@code
 * @Bean
 * public static WeChatPayScannerConfigurer weChatPayScannerConfigurer() {
 *     WeChatPayScannerConfigurer configurer = new WeChatPayScannerConfigurer();
 *     configurer.setBasePackage("io.github.timbersea.pay");
 *     configurer.setClientRef("weChatPayClient");
 *     return configurer;
 * }
 * }</pre>
 *
 * @author qian
 */
public class WeChatPayScannerConfigurer extends AbstractWeChatScannerConfigurer {

    @Override
    protected AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry) {
        return new ClassPathWeChatPayScanner(registry);
    }
}
