package io.github.timbersea.spring.wechat.service.annotation;

import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.context.annotation.Import;
import org.springframework.core.annotation.AliasFor;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 扫描指定包下的微信 SDK 接口，为每个接口注册一个 Retrofit 代理 bean。
 *
 * <p>对应 mybatis-spring 的 {@code @MapperScan}。一个配置类上可以叠加多个 {@code @WeChatScan}
 * 来扫描多个模块：
 * <pre>{@code
 * @Configuration
 * @WeChatScan(basePackages = "io.github.timbersea.official.account", beanNamePrefix = "oa")
 * @WeChatScan(basePackages = "io.github.timbersea.miniapp", beanNamePrefix = "mp")
 * public class WeChatConfig {
 *     @Bean
 *     public WeChat weChat() {
 *         return new WeChat("appid", "secret");
 *     }
 * }
 * }</pre>
 *
 * @author qian
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(WeChatScans.class)
@Import(WeChatScannerRegistrar.class)
public @interface WeChatScan {

    /**
     * {@link #basePackages()} 的别名。
     *
     * @return 要扫描的包
     */
    @AliasFor("basePackages")
    String[] value() default {};

    /**
     * 要扫描的包，支持逗号、分号、空白分隔，支持 {@code ${...}} 占位符。
     *
     * @return 要扫描的包
     */
    @AliasFor("value")
    String[] basePackages() default {};

    /**
     * 用类所在包作为扫描包，避免写字符串。
     *
     * @return 用于推导扫描包的类
     */
    Class<?>[] basePackageClasses() default {};

    /**
     * bean 名称生成策略，默认（{@link BeanNameGenerator} 本身）表示「首字母小写简单类名」。
     *
     * @return 名称生成器类型
     */
    Class<? extends BeanNameGenerator> nameGenerator() default BeanNameGenerator.class;

    /**
     * bean 名称前缀，例如 {@code oa} 得到 {@code oaWeChatUserService}，用于避免同名接口撞车。
     *
     * @return 名称前缀
     */
    String beanNamePrefix() default "";

    /**
     * 指定使用哪个 {@code WeChat} bean，为空时按类型自动查找（容器里必须恰好有一个）。
     *
     * @return {@code WeChat} bean 名称
     */
    String weChatRef() default "";

    /**
     * 扫描时排除的包，例如视频号模块扫描 {@code io.github.timbersea.channels} 时排除 {@code io.github.timbersea.channels.shop}。
     *
     * @return 要排除的包
     */
    String[] excludePackages() default {};

    /**
     * 类文件匹配模式，默认匹配全部 class 文件。
     *
     * @return Ant 风格的资源匹配表达式
     */
    String resourcePattern() default "**/*.class";

    /**
     * 是否延迟初始化代理，默认 {@code false}（容器启动时就创建，便于尽早暴露配置错误）。
     *
     * @return 是否延迟初始化
     */
    boolean lazyInitialization() default false;
}
