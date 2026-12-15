package io.github.timbersea.spring.wechat.service.config;

import org.springframework.beans.factory.xml.NamespaceHandlerSupport;

/**
 * {@code http://www.qian.com/schema/wechat} 命名空间的处理器。
 *
 * <p>支持的元素：
 * <ul>
 *   <li>{@code <wechat:scan base-package="..." we-chat-ref="..." bean-name-prefix="..."/>}</li>
 * </ul>
 *
 * @author qian
 */
public class WeChatNamespaceHandler extends NamespaceHandlerSupport {

    @Override
    public void init() {
        registerBeanDefinitionParser("scan", new WeChatScannerBeanDefinitionParser());
    }
}
