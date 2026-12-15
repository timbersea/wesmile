package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanNameGenerator;

/**
 * 全限定名命名策略：bean 名称就是接口全限定名，天然不会撞车，但注入时要写全名或用 {@code @Qualifier}。
 *
 * <p>用法：{@code @WeChatScan(basePackages = "...", nameGenerator = FullyQualifiedWeChatBeanNameGenerator.class)}。
 *
 * @author qian
 */
public class FullyQualifiedWeChatBeanNameGenerator implements BeanNameGenerator {

    @Override
    public String generateBeanName(BeanDefinition definition, BeanDefinitionRegistry registry) {
        String beanClassName = definition.getBeanClassName();
        if (beanClassName == null) {
            throw new IllegalStateException("bean 定义没有设置类名，无法生成 bean 名称");
        }
        return beanClassName;
    }
}
