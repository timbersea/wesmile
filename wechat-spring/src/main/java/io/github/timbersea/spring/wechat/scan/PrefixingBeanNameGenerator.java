package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

/**
 * 前缀命名策略：在委托生成器结果前加前缀，例如前缀 {@code oa} + {@code weChatUserService}
 * 得到 {@code oaWeChatUserService}。
 *
 * <p>多个 SDK 模块共用同一个容器时，用它避免同名接口撞车。
 *
 * @author qian
 */
public class PrefixingBeanNameGenerator implements BeanNameGenerator {

    private final String prefix;

    private final BeanNameGenerator delegate;

    public PrefixingBeanNameGenerator(String prefix, BeanNameGenerator delegate) {
        Assert.notNull(delegate, "delegate 不能为空");
        this.prefix = prefix == null ? "" : prefix;
        this.delegate = delegate;
    }

    @Override
    public String generateBeanName(BeanDefinition definition, BeanDefinitionRegistry registry) {
        String name = delegate.generateBeanName(definition, registry);
        if (!StringUtils.hasText(prefix) || !StringUtils.hasText(name)) {
            return name;
        }
        return prefix + BeanNameGenerators.capitalize(name);
    }
}
