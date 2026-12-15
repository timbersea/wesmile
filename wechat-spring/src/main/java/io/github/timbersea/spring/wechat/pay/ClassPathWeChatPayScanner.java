package io.github.timbersea.spring.wechat.pay;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScanner;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * 扫描微信支付 v3 接口（{@code io.github.timbersea.pay.*} 下的顶层接口）。
 *
 * @author qian
 */
public class ClassPathWeChatPayScanner extends AbstractWeChatScanner {

    public ClassPathWeChatPayScanner(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected Class<?> factoryBeanClass() {
        return WeChatPayApiFactoryBean.class;
    }

    @Override
    protected String clientPropertyName() {
        return "clientRef";
    }
}
