package io.github.timbersea.spring.wechat.scan;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.AnnotatedBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;
import org.springframework.core.type.filter.TypeFilter;
import org.springframework.util.Assert;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * 扫描指定包下的「顶层接口」，把它们注册成对应 {@link FactoryBean} 的 bean 定义。
 *
 * <p>只认接口，所以接口内部嵌套的 Req/Resp 实体不会被误扫；注解类型（本身也是接口）会被排除。
 *
 * @author qian
 */
public abstract class AbstractWeChatScanner extends ClassPathBeanDefinitionScanner {

    private static final Log LOGGER = LogFactory.getLog(AbstractWeChatScanner.class);

    private String clientRef;

    private boolean lazyInitialization;

    private String[] excludePackages = new String[0];

    protected AbstractWeChatScanner(BeanDefinitionRegistry registry) {
        super(registry, false);
        Assert.notNull(registry, "BeanDefinitionRegistry 不能为空");
    }

    /**
     * @return 承载接口代理的 FactoryBean 类型
     */
    protected abstract Class<?> factoryBeanClass();

    /**
     * @return FactoryBean 上指向客户端的属性名，例如 {@code weChatRef}
     */
    protected abstract String clientPropertyName();

    /**
     * 注册「只要接口」的过滤器。必须在 {@link #scan} 之前调用。
     */
    public void registerFilters() {
        addIncludeFilter(new TypeFilter() {
            @Override
            public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) {
                return isServiceInterface(metadataReader);
            }
        });
        addExcludeFilter(new TypeFilter() {
            @Override
            public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) {
                String className = metadataReader.getClassMetadata().getClassName();
                return className.endsWith("package-info") || className.endsWith("module-info");
            }
        });
    }

    @Override
    protected boolean isCandidateComponent(MetadataReader metadataReader) {
        return isServiceInterface(metadataReader);
    }

    @Override
    protected boolean isCandidateComponent(AnnotatedBeanDefinition beanDefinition) {
        AnnotationMetadata metadata = beanDefinition.getMetadata();
        return metadata.isInterface() && metadata.isIndependent() && !metadata.isAnnotation();
    }

    @Override
    public Set<BeanDefinition> findCandidateComponents(String basePackage) {
        Set<BeanDefinition> candidates = super.findCandidateComponents(basePackage);
        if (excludePackages == null || excludePackages.length == 0) {
            return candidates;
        }
        Set<BeanDefinition> filtered = new LinkedHashSet<>(candidates);
        filtered.removeIf(candidate -> isExcluded(candidate.getBeanClassName()));
        return filtered;
    }

    @Override
    public Set<BeanDefinitionHolder> doScan(String... basePackages) {
        Set<BeanDefinitionHolder> holders = super.doScan(basePackages);
        for (BeanDefinitionHolder holder : holders) {
            processBeanDefinition((GenericBeanDefinition) holder.getBeanDefinition());
        }
        if (holders.isEmpty()) {
            LOGGER.warn("在包 " + String.join(",", basePackages) + " 下没有扫描到任何接口，请检查包名是否正确");
        }
        return holders;
    }

    /**
     * 把接口的 bean 定义改写成 FactoryBean 定义。
     */
    private void processBeanDefinition(GenericBeanDefinition definition) {
        String interfaceName = definition.getBeanClassName();
        Assert.hasText(interfaceName, "接口 bean 定义缺少类名");
        Class<?> interfaceClass = ClassUtils.resolveClassName(interfaceName, classLoader());
        definition.getConstructorArgumentValues().addGenericArgumentValue(interfaceClass);
        definition.setBeanClass(factoryBeanClass());
        definition.getPropertyValues().add(clientPropertyName(), clientRef);
        definition.setAutowireMode(AbstractBeanDefinition.AUTOWIRE_NO);
        definition.setLazyInit(lazyInitialization);
        // 让容器在按类型查找（例如注入 WeChatUserService）时不必实例化 FactoryBean 就能判断类型。
        // 必须传 Class / ResolvableType：Spring 6.1（Boot 3）起 FactoryBeanRegistrySupport 只接受这两种，
        // 传 String 会抛 Invalid value type for attribute 'factoryBeanObjectType'。
        definition.setAttribute(FactoryBean.OBJECT_TYPE_ATTRIBUTE, interfaceClass);
    }

    private ClassLoader classLoader() {
        ResourceLoader resourceLoader = getResourceLoader();
        return resourceLoader != null ? resourceLoader.getClassLoader() : ClassUtils.getDefaultClassLoader();
    }

    private boolean isExcluded(String className) {
        if (!StringUtils.hasText(className)) {
            return false;
        }
        for (String excludePackage : excludePackages) {
            if (StringUtils.hasText(excludePackage) && className.startsWith(excludePackage + ".")) {
                return true;
            }
        }
        return false;
    }

    private boolean isServiceInterface(MetadataReader metadataReader) {
        AnnotationMetadata metadata = metadataReader.getAnnotationMetadata();
        return metadata.isInterface() && metadata.isIndependent() && !metadata.isAnnotation();
    }

    public void setClientRef(String clientRef) {
        this.clientRef = clientRef;
    }

    public void setLazyInitialization(boolean lazyInitialization) {
        this.lazyInitialization = lazyInitialization;
    }

    public void setExcludePackages(String[] excludePackages) {
        this.excludePackages = excludePackages == null ? new String[0] : excludePackages;
    }
}
