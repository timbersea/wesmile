package io.github.timbersea.spring.wechat;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WeChatTokenStorage;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.util.Assert;

/**
 * 把 {@link WeChat} 客户端交给 Spring 容器管理（对标 mybatis-spring 的 {@code SqlSessionFactoryBean}）。
 *
 * <p>既能用 XML 声明：
 * <pre>{@code
 * <bean id="weChat" class="io.github.timbersea.spring.wechat.WeChatFactoryBean">
 *   <property name="appId" value="${wechat.app-id}"/>
 *   <property name="appSecret" value="${wechat.app-secret}"/>
 * </bean>
 * }</pre>
 *
 * <p>也能用 Java 配置类声明：
 * <pre>{@code
 * @Bean
 * public WeChatFactoryBean weChat(WeChatProperties props) {
 *     WeChatFactoryBean factoryBean = new WeChatFactoryBean();
 *     factoryBean.setAppId(props.getAppId());
 *     factoryBean.setAppSecret(props.getAppSecret());
 *     return factoryBean;
 * }
 * }</pre>
 *
 * @author qian
 */
public class WeChatFactoryBean implements FactoryBean<WeChat>, InitializingBean {

    /**
     * 公众号/小程序 appid。
     */
    private String appId;

    /**
     * 公众号/小程序 appSecret。
     */
    private String appSecret;

    /**
     * 接口域名，为空时 {@link WeChat} 使用默认值 {@code https://api.weixin.qq.com}。
     */
    private String apiHost;

    /**
     * access_token 存储器，为空时使用 SDK 默认的内存存储。
     */
    private WeChatTokenStorage tokenStorage;

    /**
     * 是否打印请求/响应日志。
     */
    private boolean enableLog = true;

    private WeChat weChat;

    @Override
    public void afterPropertiesSet() {
        Assert.hasText(appId, "Property 'appId' is required");
        Assert.hasText(appSecret, "Property 'appSecret' is required");
        this.weChat = new WeChat(appId, appSecret, apiHost, tokenStorage, enableLog);
    }

    @Override
    public WeChat getObject() {
        return weChat;
    }

    @Override
    public Class<?> getObjectType() {
        return WeChat.class;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public void setApiHost(String apiHost) {
        this.apiHost = apiHost;
    }

    public void setTokenStorage(WeChatTokenStorage tokenStorage) {
        this.tokenStorage = tokenStorage;
    }

    public void setEnableLog(boolean enableLog) {
        this.enableLog = enableLog;
    }
}
