package io.github.timbersea.core;

import okhttp3.HttpUrl;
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
                try {
                    Response<Object> response;
                    try {
                        response = call.execute();
                    } catch (WechatApiException e) {
                        // 拦截器已判定业务错误：接口名/方法名/URL/请求体/响应体照样完整输出，再原样抛出
                        String reqBodyStr = e.getRequestBody() != null
                                ? e.getRequestBody() : CALL_LOGGER.describeRequestBody(okRequest.body());
                        Request failedRequest = okRequest;
                        HttpUrl failedUrl = e.getUrl() == null ? null : HttpUrl.parse(e.getUrl());
                        if (failedUrl != null) {
                            failedRequest = okRequest.newBuilder().url(failedUrl).build();
                        }
                        CALL_LOGGER.logCall(call, failedRequest, "失败(errcode=" + e.getErrcode() + ")",
                                e.getHttpCode(), reqBodyStr, e.getResponseBody(), e);
                        throw e;
                    } catch (IOException e) {
                        // 走到这里通常是响应体解析失败：请求其实已经发出去了，
                        // 用拦截器记录的“真正发出的请求”打日志，才不会漏掉 access_token
                        Request sentRequest = actualRequest(okRequest);
                        String url = sentRequest.url().toString();
                        String reqBodyStr = CALL_LOGGER.describeRequestBody(sentRequest.body());
                        String reason = isParseError(e) ? "解析失败" : "异常";
                        CALL_LOGGER.logCall(call, sentRequest, reason, null, reqBodyStr, null, e);
                        throw new WechatApiException(null, (isParseError(e) ? "响应解析失败: " : "请求执行异常: ")
                                + e.getMessage(), url, reqBodyStr, null);
                    }

                    // 拦截器执行后的真实请求（含 access_token 等 query 参数），url.toString() 即为最终地址
                    Request sentRequest = actualRequest(okRequest, response);
                    String url = sentRequest.url().toString();
                    String reqBodyStr = CALL_LOGGER.describeRequestBody(sentRequest.body());

                    if (!response.isSuccessful()) {
                        String errBody = CALL_LOGGER.describeErrorBody(response.errorBody());
                        CALL_LOGGER.logCall(call, sentRequest, "HTTP失败", response.code(), reqBodyStr, errBody, null);
                        throw new WechatApiException(response.code(), null, "Http response is not successful",
                                url, reqBodyStr, errBody);
                    }

                    CALL_LOGGER.logCall(call, sentRequest, "成功", response.code(), reqBodyStr,
                            CALL_LOGGER.describeResponseBody(response.body()), null);
                    // interceptor 已经做完 errcode、http 状态校验，直接返回解析好的实体
                    return response.body();
                } finally {
                    WeChatTokenRetryInterceptor.clearLastSentRequest();
                }
            }

            /**
             * 优先取拦截器记录的真实请求（含 access_token），拿不到再退回原始请求。
             */
            private Request actualRequest(Request okRequest) {
                Request sent = WeChatTokenRetryInterceptor.lastSentRequest();
                return sent != null ? sent : okRequest;
            }

            /**
             * 优先取响应携带的真实请求，其次取拦截器记录，最后退回原始请求。
             */
            private Request actualRequest(Request okRequest, Response<Object> response) {
                if (response != null && response.raw() != null && response.raw().request() != null) {
                    return response.raw().request();
                }
                return actualRequest(okRequest);
            }

            /**
             * 是否为响应体反序列化失败（Jackson 的异常也是 IOException 的子类）。
             */
            private boolean isParseError(IOException e) {
                return e instanceof com.fasterxml.jackson.core.JsonProcessingException;
            }
        };
    }
}
