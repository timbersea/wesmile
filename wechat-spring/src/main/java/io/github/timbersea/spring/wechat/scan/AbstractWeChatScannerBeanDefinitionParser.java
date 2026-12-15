package io.github.timbersea.spring.wechat.scan;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.AbstractSingleBeanDefinitionParser;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

/**
 * 解析扫描元素，注册一个「扫描配置器」bean。真正的扫描发生在容器刷新早期。
 *
 * <p>实现方式参考 mybatis-spring 的 {@code MapperScannerBeanDefinitionParser}。
 *
 * @author qian
 */
public abstract class AbstractWeChatScannerBeanDefinitionParser extends AbstractSingleBeanDefinitionParser {

    /**
     * @return 指向客户端 bean 的 XML 属性名，例如 {@code we-chat-ref}
     */
    protected abstract String clientRefAttribute();

    /**
     * @return 指向客户端 bean 的 Java 属性名，例如 {@code weChatRef}
     */
    protected abstract String clientRefProperty();

    @Override
    protected boolean shouldGenerateId() {
        return false;
    }

    @Override
    protected boolean shouldGenerateIdAsFallback() {
        return true;
    }

    @Override
    protected void doParse(Element element, ParserContext parserContext, BeanDefinitionBuilder builder) {
        String basePackage = element.getAttribute("base-package");
        if (!StringUtils.hasText(basePackage)) {
            parserContext.getReaderContext().error(
                    "The 'base-package' attribute is required for <" + element.getLocalName() + ">", element);
            return;
        }
        builder.addPropertyValue("basePackage", basePackage);

        addPropertyIfPresent(element, builder, clientRefAttribute(), clientRefProperty());
        addPropertyIfPresent(element, builder, "name-generator", "nameGenerator");
        addPropertyIfPresent(element, builder, "bean-name-prefix", "beanNamePrefix");
        addPropertyIfPresent(element, builder, "resource-pattern", "resourcePattern");
        addPropertyIfPresent(element, builder, "lazy-initialization", "lazyInitialization");
        addPropertyIfPresent(element, builder, "exclude-packages", "excludePackages");
    }

    private void addPropertyIfPresent(Element element, BeanDefinitionBuilder builder, String attribute, String property) {
        if (element.hasAttribute(attribute)) {
            String value = element.getAttribute(attribute);
            if (StringUtils.hasText(value)) {
                builder.addPropertyValue(property, value);
            }
        }
    }
}
