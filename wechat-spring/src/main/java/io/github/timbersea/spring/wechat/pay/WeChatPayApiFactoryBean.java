package io.github.timbersea.spring.wechat.pay;

import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.spring.wechat.support.WeChatBeanLookup;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.util.Assert;

/**
 * 把支付接口变成 Spring bean，{@link #getObject()} 返回
 * {@link WeChatPayClient#create(Class)} 生成的 Retrofit 代理。
 *
 * @author qian
 */
public class WeChatPayApiFactoryBean implements FactoryBean<Object>, InitializingBean, BeanFactoryAware {

    private WeChatPayClient client;

    private String clientRef;

    private Class<?> apiInterface;

    private BeanFactory beanFactory;

    private volatile Object proxy;

    public WeChatPayApiFactoryBean() {
    }

    public WeChatPayApiFactoryBean(Class<?> apiInterface) {
        this.apiInterface = apiInterface;
    }

    @Override
    public void afterPropertiesSet() {
        Assert.notNull(apiInterface, "Property 'apiInterface' is required");
    }

    @Override
    public Object getObject() {
        Object result = this.proxy;
        if (result == null) {
            synchronized (this) {
                result = this.proxy;
                if (result == null) {
                    WeChatPayClient payClient = this.client != null
                            ? this.client
                            : WeChatBeanLookup.lookup(beanFactory, clientRef, WeChatPayClient.class, apiInterface, "clientRef");
                    result = payClient.create(apiInterface);
                    this.proxy = result;
                }
            }
        }
        return result;
    }

    @Override
    public Class<?> getObjectType() {
        return apiInterface;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }

    public void setClient(WeChatPayClient client) {
        this.client = client;
    }

    public void setClientRef(String clientRef) {
        this.clientRef = clientRef;
    }

    public void setApiInterface(Class<?> apiInterface) {
        this.apiInterface = apiInterface;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
}
