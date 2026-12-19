package io.github.timbersea.spring.wechat;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.official.account.WeChatUserService;
import io.github.timbersea.spring.wechat.scan.FullyQualifiedWeChatBeanNameGenerator;
import io.github.timbersea.spring.wechat.service.WeChatScannerConfigurer;
import io.github.timbersea.spring.wechat.service.WeChatServiceFactoryBean;
import io.github.timbersea.spring.wechat.service.annotation.WeChatScan;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.core.ResolvableType;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 非 starter 模式：只用 spring-context 把接口注册成 bean。
 *
 * @author qian
 */
class WeChatScanTest {

    private static final String APP_ID = "wx-test-appid";

    private static final String APP_SECRET = "wx-test-secret";

    @Configuration
    @WeChatScan(basePackages = "io.github.timbersea.official.account", weChatRef = "weChat", beanNamePrefix = "oa")
    static class PrefixedScanConfig {

        @Bean
        public WeChat weChat() {
            return new WeChat(APP_ID, APP_SECRET);
        }
    }

    @Configuration
    @WeChatScan(basePackages = "io.github.timbersea.official.account")
    static class DefaultNamingConfig {

        @Bean
        public WeChat weChat() {
            return new WeChat(APP_ID, APP_SECRET);
        }
    }

    @Configuration
    @WeChatScan(basePackages = "io.github.timbersea.official.account",
            nameGenerator = FullyQualifiedWeChatBeanNameGenerator.class,
            lazyInitialization = true)
    static class FullyQualifiedConfig {

        @Bean
        public WeChat weChat() {
            return new WeChat(APP_ID, APP_SECRET);
        }
    }

    @Configuration
    static class ConfigurerConfig {

        @Bean
        public WeChat weChat() {
            return new WeChat(APP_ID, APP_SECRET);
        }

        @Bean
        public static WeChatScannerConfigurer weChatScannerConfigurer() {
            WeChatScannerConfigurer configurer = new WeChatScannerConfigurer();
            configurer.setBasePackage("io.github.timbersea.official.account");
            configurer.setWeChatRef("weChat");
            configurer.setBeanNamePrefix("cfg");
            return configurer;
        }
    }

    @Configuration
    @WeChatScan(basePackages = {"io.github.timbersea.service.accounts", "io.github.timbersea.official.account"})
    static class ConflictingConfig {

        @Bean
        public WeChat weChat() {
            return new WeChat(APP_ID, APP_SECRET);
        }
    }

    @Test
    void registersProxyBeanWithPrefix() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PrefixedScanConfig.class)) {
            assertTrue(context.containsBean("oaWeChatUserService"));

            WeChatUserService service = context.getBean(WeChatUserService.class);
            assertNotNull(service);
            assertTrue(Proxy.isProxyClass(service.getClass()), "注入的应该是 Retrofit 动态代理");

            Object factoryBean = context.getBean("&oaWeChatUserService");
            assertTrue(factoryBean instanceof WeChatServiceFactoryBean);
            assertEquals(WeChatUserService.class, ((WeChatServiceFactoryBean) factoryBean).getObjectType());
        }
    }

    @Test
    void usesSimpleClassNameWhenNoPrefix() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DefaultNamingConfig.class)) {
            assertTrue(context.containsBean("weChatUserService"));
            assertNotNull(context.getBean("weChatUserService", WeChatUserService.class));
        }
    }

    @Test
    void supportsFullyQualifiedNamesAndLazyInitialization() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(FullyQualifiedConfig.class)) {
            String beanName = WeChatUserService.class.getName();
            assertTrue(context.containsBean(beanName));
            assertTrue(context.getBeanFactory().getBeanDefinition(beanName).isLazyInit());
            assertNotNull(context.getBean(beanName, WeChatUserService.class));
        }
    }

    @Test
    void supportsProgrammaticConfigurer() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ConfigurerConfig.class)) {
            assertTrue(context.containsBean("cfgWeChatUserService"));
            assertNotNull(context.getBean("cfgWeChatUserService", WeChatUserService.class));
        }
    }

    @Test
    void exposesObjectTypeAttributeAsClassForTypeMatching() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PrefixedScanConfig.class)) {
            Object attribute = context.getBeanFactory()
                    .getBeanDefinition("oaWeChatUserService")
                    .getAttribute(FactoryBean.OBJECT_TYPE_ATTRIBUTE);
            assertNotNull(attribute, "缺少 factoryBeanObjectType 属性，按类型注入时会退化为实例化 FactoryBean");
            assertTrue(attribute instanceof Class || attribute instanceof ResolvableType,
                    "Spring 6.1+ 只接受 Class / ResolvableType，实际类型：" + attribute.getClass().getName());
            assertEquals(WeChatUserService.class, attribute);
        }
    }

    @Test
    void reportsConflictWhenSameInterfaceNameScannedTwiceWithoutPrefix() {
        RuntimeException error = assertThrows(RuntimeException.class,
                () -> new AnnotationConfigApplicationContext(ConflictingConfig.class));
        assertTrue(containsMessage(error, "weChatAiService"),
                "异常信息里应指出冲突的 bean 名称，实际：" + error.getMessage());
    }

    private boolean containsMessage(Throwable error, String expected) {
        Throwable current = error;
        while (current != null) {
            if (current.getMessage() != null && current.getMessage().contains(expected)) {
                return true;
            }
            current = current.getCause();
        }
        return false;
    }
}
