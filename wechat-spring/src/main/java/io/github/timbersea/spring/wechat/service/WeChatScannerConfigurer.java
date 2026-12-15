package io.github.timbersea.spring.wechat.service;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScanner;
import io.github.timbersea.spring.wechat.scan.AbstractWeChatScannerConfigurer;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * 以普通 bean 形式配置「微信 SDK 接口扫描」，供 XML 或 Java 配置类使用。
 *
 * <p>示例：
 * <pre>{@code
 * @Bean
 * public static WeChatScannerConfigurer weChatScannerConfigurer() {
 *     WeChatScannerConfigurer configurer = new WeChatScannerConfigurer();
 *     configurer.setBasePackage("io.github.timbersea.official.account");
 *     configurer.setWeChatRef("weChat");
 *     return configurer;
 * }
 * }</pre>
 *
 * <p>注意：配置类里的这个方法要声明为 {@code static}，保证它在容器刷新早期执行。
 *
 * @author qian
 */
public class WeChatScannerConfigurer extends AbstractWeChatScannerConfigurer {

    @Override
    protected AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry) {
        return new ClassPathWeChatServiceScanner(registry);
    }

    /**
     * 别名，与 {@code @WeChatScan#weChatRef} 保持一致，方便 XML 里直接写 {@code we-chat-ref}。
     */
    public void setWeChatRef(String weChatRef) {
        setClientRef(weChatRef);
    }
}
