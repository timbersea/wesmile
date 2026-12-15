package io.github.timbersea.spring.wechat.service.config;

import io.github.timbersea.spring.wechat.scan.AbstractWeChatScannerBeanDefinitionParser;
import io.github.timbersea.spring.wechat.service.WeChatScannerConfigurer;
import org.w3c.dom.Element;

/**
 * 解析 {@code <wechat:scan base-package="..."/>}。
 *
 * @author qian
 */
public class WeChatScannerBeanDefinitionParser extends AbstractWeChatScannerBeanDefinitionParser {

    @Override
    protected Class<?> getBeanClass(Element element) {
        return WeChatScannerConfigurer.class;
    }

    @Override
    protected String clientRefAttribute() {
        return "we-chat-ref";
    }

    @Override
    protected String clientRefProperty() {
        return "weChatRef";
    }
}
