package com.qian.spring.wechat.pay.annotation;

import com.qian.spring.wechat.pay.ClassPathWeChatPayScanner;
import com.qian.spring.wechat.scan.AbstractWeChatScanner;
import com.qian.spring.wechat.scan.AbstractWeChatScannerRegistrar;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

import java.lang.annotation.Annotation;

/**
 * 解析 {@link WeChatPayScan} 并触发扫描。
 *
 * @author qian
 */
public class WeChatPayScannerRegistrar extends AbstractWeChatScannerRegistrar {

    @Override
    protected Class<? extends Annotation> containerAnnotation() {
        return WeChatPayScans.class;
    }

    @Override
    protected Class<? extends Annotation> repeatableAnnotation() {
        return WeChatPayScan.class;
    }

    @Override
    protected AbstractWeChatScanner createScanner(BeanDefinitionRegistry registry) {
        return new ClassPathWeChatPayScanner(registry);
    }

    @Override
    protected String clientRefAttribute() {
        return "clientRef";
    }
}
