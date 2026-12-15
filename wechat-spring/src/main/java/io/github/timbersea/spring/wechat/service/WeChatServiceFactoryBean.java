package io.github.timbersea.spring.wechat.service;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.spring.wechat.support.WeChatBeanLookup;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.util.Assert;

/**
 * 把 SDK 接口变成 Spring bean（对标 mybatis-spring 的 {@code MapperFactoryBean}）。
 *
 * <p>{@link #getObject()} 返回的是 {@link WeChat#createService(Class)} 生成的 Retrofit 动态代理，
 * 因此业务代码注入接口即可，不需要关心 Retrofit 的细节。
 *
 * @author qian
 */
public class WeChatServiceFactoryBean implements FactoryBean<Object>, InitializingBean, BeanFactoryAware {

    private WeChat weChat;

    private String weChatRef;

    private Class<?> serviceInterface;

    private BeanFactory beanFactory;

    private volatile Object proxy;

    public WeChatServiceFactoryBean() {
    }

    public WeChatServiceFactoryBean(Class<?> serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @Override
    public void afterPropertiesSet() {
        Assert.notNull(serviceInterface, "Property 'serviceInterface' is required");
    }

    @Override
    public Object getObject() {
        Object result = this.proxy;
        if (result == null) {
            synchronized (this) {
                result = this.proxy;
                if (result == null) {
                    WeChat client = this.weChat != null
                            ? this.weChat
                            : WeChatBeanLookup.lookup(beanFactory, weChatRef, WeChat.class, serviceInterface, "weChatRef");
                    result = client.createService(serviceInterface);
                    this.proxy = result;
                }
            }
        }
        return result;
    }

    @Override
    public Class<?> getObjectType() {
        return serviceInterface;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }

    public void setWeChat(WeChat weChat) {
        this.weChat = weChat;
    }

    public void setWeChatRef(String weChatRef) {
        this.weChatRef = weChatRef;
    }

    public void setServiceInterface(Class<?> serviceInterface) {
        this.serviceInterface = serviceInterface;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
}
