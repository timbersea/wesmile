package io.github.timbersea.spring.wechat.service.annotation;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScanner;
import io.github.timbersea.spring.wechat.scan.AbstractWeChatScannerRegistrar;
import io.github.timbersea.spring.wechat.service.ClassPathWeChatServiceScanner;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

import java.lang.annotation.Annotation;

/**
 * 解析 {@link WeChatScan} 并触发扫描，对应 mybatis-spring 的 {@code MapperScannerRegistrar}。
 *
 * @author qian
 */
public class WeChatScannerRegistrar extends AbstractWeChatScannerRegistrar {

    @Override
    protected Class<? extends Annotation> containerAnnotation() {
        return WeChatScans.class;
    }

    @Override
    protected Class<? extends Annotation> repeatableAnnotation() {
        return WeChatScan.class;
    }

    @Override
    protected AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry) {
        return new ClassPathWeChatServiceScanner(registry);
    }

    @Override
    protected String clientRefAttribute() {
        return "weChatRef";
    }
}
