package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;

/**
 * bean 名称生成策略工具。
 *
 * <p>同一个接口名可能出现在多个 SDK 模块里（例如
 * {@code io.github.timbersea.service.accounts.WeChatAiService} 与
 * {@code io.github.timbersea.official.account.WeChatAiService}），此时「首字母小写简单类名」会撞车，
 * 需要用前缀或全限定名区分。
 *
 * @author qian
 */
public final class BeanNameGenerators {

    private BeanNameGenerators() {
    }

    /**
     * 按注解/配置上声明的策略创建 bean 名称生成器。
     *
     * @param type   生成器类型，{@code null} 或 {@link BeanNameGenerator} 本身表示使用默认策略
     * @param prefix 非空时在生成结果前加前缀，并把首字母改成大写（{@code userService} -&gt; {@code oaUserService}）
     */
    public static BeanNameGenerator create(Class<? extends BeanNameGenerator> type, String prefix) {
        BeanNameGenerator delegate;
        if (type == null || BeanNameGenerator.class.equals(type)) {
            delegate = new DefaultWeChatBeanNameGenerator();
        } else {
            delegate = org.springframework.beans.BeanUtils.instantiateClass(type);
        }
        if (StringUtils.hasText(prefix)) {
            return new PrefixingBeanNameGenerator(prefix, delegate);
        }
        return delegate;
    }

    /**
     * 把类名转成合法的 bean 名称首字母。
     */
    static String capitalize(String name) {
        if (!StringUtils.hasText(name)) {
            return name;
        }
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    /**
     * 取类名的简单名（内部类取最后一段）。
     */
    static String shortName(String beanClassName) {
        return ClassUtils.getShortName(beanClassName);
    }
}
