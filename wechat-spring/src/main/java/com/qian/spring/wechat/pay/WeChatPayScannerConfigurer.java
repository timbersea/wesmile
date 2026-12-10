package com.qian.spring.wechat.pay;

import com.qian.spring.wechat.scan.AbstractWeChatScanner;
import com.qian.spring.wechat.scan.AbstractWeChatScannerConfigurer;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * 以普通 bean 形式配置「微信支付接口扫描」，供 XML 或 Java 配置类使用。
 *
 * <p>示例：
 * <pre>{@code
 * @Bean
 * public static WeChatPayScannerConfigurer weChatPayScannerConfigurer() {
 *     WeChatPayScannerConfigurer configurer = new WeChatPayScannerConfigurer();
 *     configurer.setBasePackage("com.qian.pay");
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
