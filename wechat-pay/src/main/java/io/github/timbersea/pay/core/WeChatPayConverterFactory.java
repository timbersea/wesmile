package io.github.timbersea.pay.core;

import okhttp3.ResponseBody;
import okio.BufferedSource;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/**
 * 微信支付应答转换器：在 Jackson 反序列化前处理空 body。
 * <p>
 * 微信支付的关单、撤销等接口返回 204 无 body，Retrofit 原生 Jackson 转换器会把空串当 JSON 解析而报错，
 * 这里对 {@code Void}/{@code Void.TYPE} 直接返回 null。
 */
public class WeChatPayConverterFactory extends Converter.Factory {

    private final Converter.Factory delegate;

    private WeChatPayConverterFactory(Converter.Factory delegate) {
        this.delegate = delegate;
    }

    public static WeChatPayConverterFactory create() {
        return new WeChatPayConverterFactory(JacksonConverterFactory.create());
    }

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        if (type == Void.class || type == Void.TYPE) {
            return new Converter<ResponseBody, Object>() {
                @Override
                public Object convert(ResponseBody value) throws IOException {
                    value.close();
                    return null;
                }
            };
        }
        if (type == ResponseBody.class) {
            return new Converter<ResponseBody, Object>() {
                @Override
                public Object convert(ResponseBody value) throws IOException {
                    return value;
                }
            };
        }
        final Converter<ResponseBody, ?> converter = delegate.responseBodyConverter(type, annotations, retrofit);
        return new Converter<ResponseBody, Object>() {
            @Override
            public Object convert(ResponseBody value) throws IOException {
                BufferedSource source = value.source();
                if (!source.request(1)) {
                    value.close();
                    return null;
                }
                return converter.convert(value);
            }
        };
    }

    @Override
    public Converter<?, okhttp3.RequestBody> requestBodyConverter(Type type, Annotation[] parameterAnnotations,
                                                                  Annotation[] methodAnnotations, Retrofit retrofit) {
        return delegate.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
    }

    @Override
    public Converter<?, String> stringConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        return delegate.stringConverter(type, annotations, retrofit);
    }
}
