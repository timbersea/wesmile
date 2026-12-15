package io.github.timbersea.spring.wechat.pay.annotation;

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
 * 扫描微信支付 v3 接口，为每个接口注册一个 Retrofit 代理 bean。
 *
 * <pre>{@code
 * @Configuration
 * @WeChatPayScan(basePackages = "io.github.timbersea.pay", clientRef = "weChatPayClient")
 * public class PayConfig {
 *     @Bean
 *     public WeChatPayClientFactoryBean weChatPayClient(WeChatPayProperties props) {
 *         // 设置 mchId / serialNo / apiV3Key / 私钥 ...
 *     }
 * }
 * }</pre>
 *
 * @author qian
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(WeChatPayScans.class)
@Import(WeChatPayScannerRegistrar.class)
public @interface WeChatPayScan {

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
     * 用类所在包作为扫描包。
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
     * bean 名称前缀，例如 {@code pay} 得到 {@code payWeChatPayJsapiService}。
     *
     * @return 名称前缀
     */
    String beanNamePrefix() default "";

    /**
     * 指定使用哪个 {@code WeChatPayClient} bean，为空时按类型自动查找。
     *
     * @return {@code WeChatPayClient} bean 名称
     */
    String clientRef() default "";

    /**
     * 扫描时排除的包。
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
     * 是否延迟初始化代理。
     *
     * @return 是否延迟初始化
     */
    boolean lazyInitialization() default false;
}
