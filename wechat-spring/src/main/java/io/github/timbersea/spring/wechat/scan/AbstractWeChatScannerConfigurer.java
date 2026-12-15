package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

/**
 * 以「普通 bean」的方式配置扫描器，对应 mybatis-spring 的 {@code MapperScannerConfigurer}。
 *
 * <p>不依赖 {@code @WeChatScan}，因此纯 XML 工程可以直接写：
 * <pre>{@code
 * <bean class="io.github.timbersea.spring.wechat.service.WeChatScannerConfigurer">
 *   <property name="basePackage" value="io.github.timbersea.official.account"/>
 *   <property name="weChatRef" value="weChat"/>
 * </bean>
 * }</pre>
 *
 * @author qian
 */
public abstract class AbstractWeChatScannerConfigurer
        implements BeanDefinitionRegistryPostProcessor, InitializingBean, ApplicationContextAware {

    private String basePackage;

    private String resourcePattern = "**/*.class";

    private boolean lazyInitialization;

    private String beanNamePrefix;

    private String[] excludePackages = new String[0];

    private Class<? extends BeanNameGenerator> nameGenerator = BeanNameGenerator.class;

    private String clientRef;

    private ApplicationContext applicationContext;

    /**
     * @return 具体的扫描器
     */
    protected abstract AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry);

    @Override
    public void afterPropertiesSet() {
        Assert.hasText(this.basePackage, "Property 'basePackage' is required");
    }

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) {
        AbstractWeChatScanner scanner = createScanner(registry);
        if (applicationContext != null) {
            scanner.setResourceLoader(applicationContext);
        }
        scanner.setBeanNameGenerator(BeanNameGenerators.create(nameGenerator, beanNamePrefix));
        scanner.registerFilters();
        scanner.setClientRef(resolve(clientRef));
        scanner.setLazyInitialization(lazyInitialization);
        scanner.setExcludePackages(resolve(excludePackages));
        if (StringUtils.hasText(resourcePattern)) {
            scanner.setResourcePattern(resourcePattern);
        }
        scanner.scan(resolvePackages());
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        // 无需处理
    }

    private String[] resolvePackages() {
        String resolved = resolve(basePackage);
        String[] packages = StringUtils.tokenizeToStringArray(resolved,
                ConfigurableApplicationContext.CONFIG_LOCATION_DELIMITERS);
        Assert.notEmpty(packages, "Property 'basePackage' 解析后为空");
        return packages;
    }

    private String[] resolve(String[] values) {
        if (values == null || values.length == 0) {
            return new String[0];
        }
        String[] resolved = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            resolved[i] = resolve(values[i]);
        }
        return resolved;
    }

    /**
     * 解析 {@code ${...}} 占位符，便于在 XML / 配置类里写属性引用。
     */
    protected String resolve(String value) {
        if (value == null || applicationContext == null) {
            return value;
        }
        return applicationContext.getEnvironment().resolvePlaceholders(value);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    public void setBasePackage(String basePackage) {
        this.basePackage = basePackage;
    }

    public void setResourcePattern(String resourcePattern) {
        this.resourcePattern = resourcePattern;
    }

    public void setLazyInitialization(boolean lazyInitialization) {
        this.lazyInitialization = lazyInitialization;
    }

    public void setBeanNamePrefix(String beanNamePrefix) {
        this.beanNamePrefix = beanNamePrefix;
    }

    public void setExcludePackages(String[] excludePackages) {
        this.excludePackages = excludePackages == null ? new String[0] : excludePackages;
    }

    public void setNameGenerator(Class<? extends BeanNameGenerator> nameGenerator) {
        this.nameGenerator = nameGenerator;
    }

    public void setClientRef(String clientRef) {
        this.clientRef = clientRef;
    }
}
