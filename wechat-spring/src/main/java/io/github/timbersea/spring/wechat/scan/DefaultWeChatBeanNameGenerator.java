package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanNameGenerator;

import java.beans.Introspector;

/**
 * 默认命名策略：接口简单类名首字母小写，例如 {@code WeChatUserService} -&gt; {@code weChatUserService}。
 *
 * @author qian
 */
public class DefaultWeChatBeanNameGenerator implements BeanNameGenerator {

    @Override
    public String generateBeanName(BeanDefinition definition, BeanDefinitionRegistry registry) {
        String beanClassName = definition.getBeanClassName();
        if (beanClassName == null) {
            throw new IllegalStateException("bean 定义没有设置类名，无法生成 bean 名称");
        }
        return Introspector.decapitalize(BeanNameGenerators.shortName(beanClassName));
    }
}
