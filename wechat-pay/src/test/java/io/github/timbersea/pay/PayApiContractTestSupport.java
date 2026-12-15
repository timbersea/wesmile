package io.github.timbersea.pay;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 微信支付接口契约测试基类。
 * <p>
 * 只通过反射校验方法名、HTTP 方法、请求路径与参数注解，不发起网络请求，
 * 因此无需商户证书即可运行。
 */
public abstract class PayApiContractTestSupport {

    /**
     * 断言接口按文档声明了指定方法与路径
     *
     * @param api        接口类型
     * @param methodName 方法名
     * @param http       GET/POST/PUT/PATCH/DELETE 注解类型
     * @param path       文档中的请求路径；动态 download_url 场景传空串
     */
    protected static void assertEndpoint(Class<?> api, String methodName, Class<? extends Annotation> http,
                                         String path) {
        Method target = find(api, methodName);
        assertNotNull(target, api.getSimpleName() + " 未声明方法 " + methodName);

        Annotation annotation = target.getAnnotation(http);
        assertNotNull(annotation, methodName + " 缺少 @" + http.getSimpleName() + " 注解");
        assertEquals(path, annotationPath(annotation),
                methodName + " 的请求路径与官方文档不一致");

        for (Parameter parameter : target.getParameters()) {
            assertEquals(1, parameter.getAnnotations().length,
                    methodName + " 的参数必须且只能带一个 Retrofit 注解");
        }
    }

    private static Method find(Class<?> api, String methodName) {
        for (Method method : api.getDeclaredMethods()) {
            if (method.getName().equals(methodName)) {
                return method;
            }
        }
        return null;
    }

    private static String annotationPath(Annotation annotation) {
        try {
            Object value = annotation.annotationType().getMethod("value").invoke(annotation);
            return value == null ? "" : value.toString();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("读取注解路径失败", e);
        }
    }
}
