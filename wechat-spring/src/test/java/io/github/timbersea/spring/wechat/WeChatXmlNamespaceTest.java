package io.github.timbersea.spring.wechat;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.official.account.WeChatUserService;
import io.github.timbersea.spring.wechat.service.WeChatServiceFactoryBean;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 非 starter 模式的另一种写法：纯 XML + {@code <wechat:scan/>} 命名空间。
 *
 * @author qian
 */
class WeChatXmlNamespaceTest {

    @Test
    void scansInterfacesFromXmlNamespace() {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("wechat-spring-context.xml")) {
            WeChat client = context.getBean("weChat", WeChat.class);
            assertEquals("wx-test-appid", client.getAppid());

            assertTrue(context.containsBean("xmlWeChatUserService"));
            WeChatUserService service = context.getBean("xmlWeChatUserService", WeChatUserService.class);
            assertNotNull(service);

            Object factoryBean = context.getBean("&xmlWeChatUserService");
            assertTrue(factoryBean instanceof WeChatServiceFactoryBean);
            assertEquals(WeChatUserService.class, ((WeChatServiceFactoryBean) factoryBean).getObjectType());
        }
    }
}
