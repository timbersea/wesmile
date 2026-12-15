package io.github.timbersea.pay.core;

import okhttp3.Request;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/**
 * 同步直连适配器：接口方法声明为返回实体（而不是 {@code Call<T>}），调用时同步执行并直接返回结果。
 * <p>
 * 非 2xx 的应答已由 {@link WeChatPayResponseInterceptor} 转成 {@link WeChatPayApiException}，
 * 这里兜底处理 IO 异常与漏网的 HTTP 错误。
 */
public final class SyncCallAdapterFactory extends CallAdapter.Factory {

    public static SyncCallAdapterFactory create() {
        return new SyncCallAdapterFactory();
    }

    @Override
    public CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        if (getRawType(returnType) == Call.class) {
            return null;
        }
        return new CallAdapter<Object, Object>() {
            @Override
            public Type responseType() {
                return returnType;
            }

            @Override
            public Object adapt(Call<Object> call) {
                Request request = call.request();
                Response<Object> response;
                try {
                    response = call.execute();
                } catch (WeChatPayApiException e) {
                    throw e;
                } catch (IOException e) {
                    throw new WeChatPayApiException(null, null, "请求执行失败: " + e.getMessage(),
                            request.url().toString(), null, null, e);
                }
                if (!response.isSuccessful()) {
                    throw new WeChatPayApiException(response.code(), null,
                            "HTTP response is not successful", request.url().toString(), null, null);
                }
                return response.body();
            }
        };
    }
}
