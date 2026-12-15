package io.github.timbersea.spring.wechat.support;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.util.StringUtils;

import java.util.Map;

/**
 * 从容器里定位「一个」客户端 bean 的工具。
 *
 * <p>定位顺序：先按名称（{@code ref}）取，名称不存在或为空时按类型取；
 * 按类型取到 0 个或多个都会抛出可读异常，避免把配置错误推迟到第一次真实请求。
 *
 * @author qian
 */
public final class WeChatBeanLookup {

    private WeChatBeanLookup() {
    }

    /**
     * @param beanFactory  容器
     * @param ref          显式指定的 bean 名称，可为空
     * @param type         客户端类型
     * @param target       正在创建的接口，仅用于异常信息
     * @param propertyName 指定 bean 名称的属性名（如 weChatRef），仅用于异常信息
     * @return 唯一的客户端 bean
     */
    public static <T> T lookup(BeanFactory beanFactory, String ref, Class<T> type, Class<?> target, String propertyName) {
        if (beanFactory == null) {
            throw new IllegalStateException("为 " + describe(target) + " 创建代理失败：当前不在 Spring 容器内，请直接设置客户端属性");
        }
        if (StringUtils.hasText(ref) && beanFactory.containsBean(ref)) {
            Object bean = beanFactory.getBean(ref);
            if (!type.isInstance(bean)) {
                throw new IllegalStateException("bean '" + ref + "' 的类型是 "
                        + bean.getClass().getName() + "，不是 " + type.getName());
            }
            return type.cast(bean);
        }

        Map<String, T> candidates = BeanFactoryUtils.beansOfTypeIncludingAncestors(asListable(beanFactory), type);
        if (candidates.size() == 1) {
            return candidates.values().iterator().next();
        }
        if (candidates.isEmpty()) {
            throw new IllegalStateException("为 " + describe(target) + " 找不到 " + type.getSimpleName()
                    + " bean：请先声明一个 " + type.getSimpleName() + " bean，或用属性 '" + propertyName + "' 指定 bean 名称"
                    + (StringUtils.hasText(ref) ? "（当前指定的 '" + ref + "' 不存在）" : ""));
        }
        throw new IllegalStateException("容器中存在多个 " + type.getSimpleName() + " bean " + candidates.keySet()
                + "，无法为 " + describe(target) + " 自动选择，请用属性 '" + propertyName + "' 指定 bean 名称");
    }

    private static ListableBeanFactory asListable(BeanFactory beanFactory) {
        if (beanFactory instanceof ListableBeanFactory) {
            return (ListableBeanFactory) beanFactory;
        }
        throw new IllegalStateException("容器 " + beanFactory.getClass().getName()
                + " 不支持按类型查找 bean，请显式指定客户端 bean 名称");
    }

    private static String describe(Class<?> target) {
        return target == null ? "接口" : target.getName();
    }
}
