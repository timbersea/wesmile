package com.qian.spring.wechat.pay.config;

import com.qian.spring.wechat.pay.WeChatPayScannerConfigurer;
import com.qian.spring.wechat.scan.AbstractWeChatScannerBeanDefinitionParser;
import org.w3c.dom.Element;

/**
 * 解析 {@code <wechat-pay:scan base-package="..." client-ref="..."/>}。
 *
 * @author qian
 */
public class WeChatPayScannerBeanDefinitionParser extends AbstractWeChatScannerBeanDefinitionParser {

    @Override
    protected Class<?> getBeanClass(Element element) {
        return WeChatPayScannerConfigurer.class;
    }

    @Override
    protected String clientRefAttribute() {
        return "client-ref";
    }

    @Override
    protected String clientRefProperty() {
        return "clientRef";
    }
}
