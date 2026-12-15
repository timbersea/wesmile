package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.ResourceLoaderAware;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Set;

/**
 * 解析可重复的扫描注解并触发扫描的通用实现，对应 mybatis-spring 的 {@code MapperScannerRegistrar}。
 *
 * @author qian
 */
public abstract class AbstractWeChatScannerRegistrar
        implements ImportBeanDefinitionRegistrar, ResourceLoaderAware, EnvironmentAware {

    private ResourceLoader resourceLoader;

    private Environment environment;

    /**
     * @return 容器注解，例如 {@code WeChatScans}
     */
    protected abstract Class<? extends Annotation> containerAnnotation();

    /**
     * @return 可重复注解，例如 {@code WeChatScan}
     */
    protected abstract Class<? extends Annotation> repeatableAnnotation();

    /**
     * @return 具体的扫描器
     */
    protected abstract AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry);

    /**
     * @return 指向客户端 bean 的属性名，例如 {@code weChatRef}、{@code clientRef}
     */
    protected abstract String clientRefAttribute();

    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        // 声明多次时容器注解存在，声明一次时只有注解本身，两种情况分开读取，避免重复注册
        String containerName = containerAnnotation().getName();
        if (importingClassMetadata.hasAnnotation(containerName)) {
            AnnotationAttributes container = AnnotationAttributes.fromMap(
                    importingClassMetadata.getAnnotationAttributes(containerName));
            if (container != null) {
                for (AnnotationAttributes attributes : container.getAnnotationArray("value")) {
                    register(attributes, registry);
                }
            }
            return;
        }
        AnnotationAttributes single = AnnotationAttributes.fromMap(
                importingClassMetadata.getAnnotationAttributes(repeatableAnnotation().getName()));
        if (single != null) {
            register(single, registry);
        }
    }

    private void register(AnnotationAttributes attributes, BeanDefinitionRegistry registry) {
        Set<String> basePackages = new HashSet<>();
        collect(attributes.getStringArray("value"), basePackages);
        collect(attributes.getStringArray("basePackages"), basePackages);
        for (Class<?> clazz : attributes.getClassArray("basePackageClasses")) {
            basePackages.add(ClassUtils.getPackageName(clazz));
        }
        if (basePackages.isEmpty()) {
            throw new IllegalArgumentException("@" + repeatableAnnotation().getSimpleName()
                    + " 至少需要指定 value / basePackages / basePackageClasses 其中之一");
        }

        AbstractWeChatScanner scanner = createScanner(registry);
        if (resourceLoader != null) {
            scanner.setResourceLoader(resourceLoader);
        }
        @SuppressWarnings("unchecked")
        Class<? extends BeanNameGenerator> nameGeneratorType =
                (Class<? extends BeanNameGenerator>) attributes.getClass("nameGenerator");
        scanner.setBeanNameGenerator(BeanNameGenerators.create(nameGeneratorType, attributes.getString("beanNamePrefix")));
        scanner.registerFilters();
        scanner.setClientRef(resolve(attributes.getString(clientRefAttribute())));
        scanner.setExcludePackages(resolveAll(attributes.getStringArray("excludePackages")));
        scanner.setLazyInitialization(attributes.getBoolean("lazyInitialization"));
        String resourcePattern = attributes.getString("resourcePattern");
        if (StringUtils.hasText(resourcePattern)) {
            scanner.setResourcePattern(resourcePattern);
        }
        scanner.scan(basePackages.toArray(new String[0]));
    }

    private void collect(String[] packages, Set<String> target) {
        for (String pkg : packages) {
            if (StringUtils.hasText(pkg)) {
                target.add(resolve(pkg));
            }
        }
    }

    private String[] resolveAll(String[] values) {
        if (values == null || values.length == 0) {
            return new String[0];
        }
        String[] resolved = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            resolved[i] = resolve(values[i]);
        }
        return resolved;
    }

    private String resolve(String value) {
        if (value == null || environment == null) {
            return value;
        }
        return environment.resolvePlaceholders(value);
    }

    @Override
    public void setResourceLoader(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }
}
