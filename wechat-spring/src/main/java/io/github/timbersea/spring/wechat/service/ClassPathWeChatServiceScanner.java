package io.github.timbersea.spring.wechat.service;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScanner;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * 扫描微信 SDK 接口（公众号、小程序、开放平台、视频号、客服 AI 等模块的接口都适用）。
 *
 * @author qian
 */
public class ClassPathWeChatServiceScanner extends AbstractWeChatScanner {

    public ClassPathWeChatServiceScanner(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected Class<?> factoryBeanClass() {
        return WeChatServiceFactoryBean.class;
    }

    @Override
    protected String clientPropertyName() {
        return "weChatRef";
    }

    public void setWeChatRef(String weChatRef) {
        setClientRef(weChatRef);
    }
}
