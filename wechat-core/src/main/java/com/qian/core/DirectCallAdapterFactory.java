package com.qian.core;

import okhttp3.Request;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/**
 * 直连调用适配器：调用线程内同步执行请求，并把结果直接返回。
 * <p>
 * 本类只负责调用编排（发起请求、校验 HTTP 状态、转换异常），
 * 调试日志的组装输出交给 {@link WechatCallLogger}，两者职责分离。
 */
public class DirectCallAdapterFactory extends CallAdapter.Factory {

    /**
     * 调试日志组装器，仅在 debug 级别下生效
     */
    private static final WechatCallLogger CALL_LOGGER = WechatCallLogger.INSTANCE;

    public static DirectCallAdapterFactory create() {
        return new DirectCallAdapterFactory();
    }

    @Override
    public CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        return new CallAdapter<Object, Object>() {
            @Override
            public Type responseType() {
                return returnType;
            }

            @Override
            public Object adapt(Call<Object> call) {
                // retrofit 构建的原始请求：此时拦截器还没往里加 access_token 等参数
                Request okRequest = call.request();

                Response<Object> response;
                try {
                    response = call.execute();
                } catch (WechatApiException e) {
                    // 拦截器已判定业务错误并抛出，这里补一条日志后原样抛出
                    CALL_LOGGER.logFailed(call, okRequest, e);
                    throw e;
                } catch (IOException e) {
                    CALL_LOGGER.logFailed(call, okRequest, e);
                    throw new WechatApiException(null, "call execute IO异常: " + e.getMessage(),
                            okRequest.url().toString(), CALL_LOGGER.describeRequestBody(okRequest.body()), null);
                }

                // 拦截器执行后的真实请求（含 access_token 等 query 参数），url.toString() 即为最终地址
                Request sentRequest = response.raw() != null ? response.raw().request() : okRequest;
                String url = sentRequest.url().toString();
                String reqBodyStr = CALL_LOGGER.describeRequestBody(sentRequest.body());

                if (!response.isSuccessful()) {
                    String errBody = CALL_LOGGER.describeErrorBody(response.errorBody());
                    CALL_LOGGER.logHttpError(call, sentRequest, response.code(), errBody);
                    throw new WechatApiException(response.code(), "Http response is not successful", url, reqBodyStr,
                            errBody);
                }

                CALL_LOGGER.logCompleted(call, sentRequest, response.code(), response.body());
                // interceptor 已经做完 errcode、http 状态校验，直接返回解析好的实体
                return response.body();
            }
        };
    }
}
