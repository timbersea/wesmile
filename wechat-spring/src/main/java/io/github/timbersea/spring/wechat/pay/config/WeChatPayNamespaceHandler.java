package io.github.timbersea.spring.wechat.pay.config;

import org.springframework.beans.factory.xml.NamespaceHandlerSupport;

/**
 * {@code http://www.qian.com/schema/wechat-pay} 命名空间的处理器。
 *
 * <p>支持的元素：
 * <ul>
 *   <li>{@code <wechat-pay:scan base-package="..." client-ref="..."/>}</li>
 * </ul>
 *
 * @author qian
 */
public class WeChatPayNamespaceHandler extends NamespaceHandlerSupport {

    @Override
    public void init() {
        registerBeanDefinitionParser("scan", new WeChatPayScannerBeanDefinitionParser());
    }
}
