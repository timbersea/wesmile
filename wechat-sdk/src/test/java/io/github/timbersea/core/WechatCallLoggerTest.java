package io.github.timbersea.core;

import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.Test;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.http.GET;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 校验 debug 日志无论成功还是失败，都输出接口名、方法名、URL、请求体、响应体。
 */
class WechatCallLoggerTest {

    private final WechatCallLogger logger = WechatCallLogger.INSTANCE;

    private Call<ResponseBody> dummyCall() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.weixin.qq.com/")
                .build();
        return retrofit.create(DummyApi.class).getToken();
    }

    private Request dummyRequest() {
        RequestBody body = RequestBody.create("{\"appid\":\"wx-test\"}",
                okhttp3.MediaType.parse("application/json; charset=utf-8"));
        return new Request.Builder()
                .url("https://api.weixin.qq.com/cgi-bin/clear_quota/v2?appid=wx-test")
                .post(body)
                .build();
    }

    @Test
    void successLogShouldContainAllFields() {
        String log = logger.buildCallLog(dummyCall(), dummyRequest(), "成功", 200,
                "{\"appid\":\"wx-test\"}", "{\"errcode\":0}");

        assertTrue(log.contains("微信接口调用成功 POST"), log);
        assertTrue(log.contains("httpCode=200"), log);
        assertTrue(log.contains("interface: DummyApi"), log);
        assertTrue(log.contains("method: getToken"), log);
        assertTrue(log.contains("url: https://api.weixin.qq.com/cgi-bin/clear_quota/v2?appid=wx-test"), log);
        assertTrue(log.contains("requestBody: {\"appid\":\"wx-test\"}"), log);
        assertTrue(log.contains("responseBody: {\"errcode\":0}"), log);
    }

    @Test
    void failureLogShouldCarrySameFields() {
        String log = logger.buildCallLog(dummyCall(), dummyRequest(), "失败(errcode=41002)", null,
                "{\"appid\":\"wx-test\"}", "{\"errcode\":41002,\"errmsg\":\"appid missing\"}");

        assertTrue(log.contains("微信接口调用失败(errcode=41002) POST"), log);
        assertTrue(log.contains("httpCode=无"), log);
        assertTrue(log.contains("interface: DummyApi"), log);
        assertTrue(log.contains("method: getToken"), log);
        assertTrue(log.contains("responseBody: {\"errcode\":41002"), log);
    }

    @Test
    void unresolvedCallShouldDegradeGracefully() {
        String log = logger.buildCallLog(null, null, "异常", null, null, null);

        assertTrue(log.contains("interface: unknown"), log);
        assertTrue(log.contains("method: unknown"), log);
        assertTrue(log.contains("url: 无"), log);
        assertTrue(log.contains("requestBody: 无"), log);
        assertTrue(log.contains("responseBody: 无"), log);
    }

    interface DummyApi {
        @GET("cgi-bin/token")
        Call<ResponseBody> getToken();
    }
}
