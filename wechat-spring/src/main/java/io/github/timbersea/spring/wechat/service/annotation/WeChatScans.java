package io.github.timbersea.spring.wechat.service.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * {@link WeChatScan} 的容器注解，由 {@code @Repeatable} 自动使用，一般无需手写。
 *
 * @author qian
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface WeChatScans {

    /**
     * @return 同一配置类上声明的多个扫描配置
     */
    WeChatScan[] value();
}
