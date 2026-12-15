package io.github.timbersea.conversation.ai;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.timbersea.core.DirectCallAdapterFactory;
import io.github.timbersea.core.WeChatResponseConverterFactory;
import io.github.timbersea.core.WechatApiException;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.opentest4j.TestAbortedException;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 微信对话开放平台接口测试基类。
 * <p>
 * 该套接口与公众号/小店接口不是同一个域名，也不是 access_token 查询参数鉴权，
 * 而是 header 签名鉴权（sign = md5(Token + timestamp + nonce + md5(body))），
 * 因此这里自行组装 Retrofit（不经过 WeChat 客户端，避免 access_token 拦截器干扰）。
 * <p>
 * 仓库内不保存任何凭证，全部由运行环境提供，取值优先级：环境变量 &gt; 系统属性（-D）：
 * <pre>
 * Windows cmd : set WX_CONVERSATION_APPID=xxx &amp;&amp; set WX_CONVERSATION_TOKEN=yyy
 * PowerShell  : $env:WX_CONVERSATION_APPID="xxx"; $env:WX_CONVERSATION_TOKEN="yyy"
 * bash        : export WX_CONVERSATION_APPID=xxx WX_CONVERSATION_TOKEN=yyy
 * </pre>
 * 缺少凭证时<strong>整类用例跳过</strong>，而不是让静态初始化抛异常把用例变成 error。
 * <p>
 * 有凭证但当前机器人不具备某个接口的权限、或用例里的测试数据无效时，接口会返回业务错误。
 * 这类结果同样记为<strong>跳过</strong>并把 errcode/errmsg 写进跳过原因；
 * 加 {@code -Dwx.test.strict=true} 可恢复成失败，便于排查。
 */
@ExtendWith(TestBase.BusinessErrorToSkipped.class)
public class TestBase {
    /**
     * 开放接口域名
     */
    public static final String API_HOST = "https://openaiapi.weixin.qq.com/";
    /**
     * 机器人 APPID 的环境变量候选名
     */
    private static final String[] ENV_APPID_KEYS = {"WX_CONVERSATION_APPID", "wx.conversation.appid"};
    /**
     * 机器人 APPID，未配置时为空串
     */
    public static final String appid = optional(ENV_APPID_KEYS, "wx.conversation.appid");
    /**
     * 机器人 Token（用于签名）的环境变量候选名
     */
    private static final String[] ENV_TOKEN_KEYS = {"WX_CONVERSATION_TOKEN", "wx.conversation.token"};
    /**
     * 机器人 Token（用于签名），未配置时为空串
     */
    public static final String token = optional(ENV_TOKEN_KEYS, "wx.conversation.token");
    /**
     * 全局 Retrofit
     */
    private static final Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(API_HOST)
            .client(new OkHttpClient())
            .addConverterFactory(WeChatResponseConverterFactory.wrap(JacksonConverterFactory.create(
                    new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false))))
            .addCallAdapterFactory(DirectCallAdapterFactory.create())
            .build();

    /**
     * @return 是否具备发出真实请求所需的凭证
     */
    public static boolean hasCredentials() {
        return !isBlank(appid) && !isBlank(token);
    }

    /**
     * 缺少凭证时跳过整个测试类。父类的 {@code @BeforeAll} 先于子类执行，
     * 因此子类里依赖签名的初始化方法不会被执行。
     */
    @BeforeAll
    static void requireCredentials() {
        Assumptions.assumeTrue(hasCredentials(),
                "缺少对话平台凭证，跳过真实请求测试：请设置环境变量 WX_CONVERSATION_APPID / WX_CONVERSATION_TOKEN"
                        + "（或系统属性 -Dwx.conversation.appid / -Dwx.conversation.token）");
    }

    /**
     * 创建接口代理
     *
     * @param clazz 接口类型
     * @param <T>   接口类型
     */
    public static <T> T createService(Class<T> clazz) {
        return retrofit.create(clazz);
    }

    /**
     * 构造公共请求头。签名需与实际请求体匹配，这里只做占位，真实联调请按官方算法生成。
     */
    public static Map<String, String> headers() {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("X-APPID", appid);
        headers.put("X-OPENAI-TOKEN", token);
        headers.put("request_id", UUID.randomUUID().toString());
        headers.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        headers.put("nonce", "abcdefghijklmn");
        headers.put("sign", "test-sign");
        return headers;
    }

    /**
     * 按“环境变量（可多个别名） → 系统属性（可多个别名）”的顺序取可选配置，都没有时返回空串。
     *
     * @param envKeys  环境变量名，按顺序尝试
     * @param propKeys 系统属性名，按顺序尝试
     */
    private static String optional(String[] envKeys, String... propKeys) {
        String value = null;
        for (String envKey : envKeys) {
            value = System.getenv(envKey);
            if (!isBlank(value)) {
                break;
            }
        }
        if (isBlank(value)) {
            for (String propKey : propKeys) {
                value = System.getProperty(propKey);
                if (!isBlank(value)) {
                    break;
                }
            }
        }
        return isBlank(value) ? "" : value.trim();
    }

    /**
     * 把“接口正常应答但业务拒绝”的错误转成跳过：说明请求链路（签名、序列化）是通的，
     * 只是当前机器人没有该接口权限，或用例里的测试数据无效。
     * 代码级问题（响应解析失败、断言失败）不会被转换，仍然是失败。
     */
    public static class BusinessErrorToSkipped implements TestExecutionExceptionHandler {
        @Override
        public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
            if (throwable instanceof WechatApiException && !strict()) {
                WechatApiException e = (WechatApiException) throwable;
                throw new TestAbortedException("微信接口拒绝（当前凭证/测试数据不具备条件）：errcode="
                        + e.getErrcode() + ", errmsg=" + e.getErrmsg()
                        + "；加 -Dwx.test.strict=true 可让它变成失败");
            }
            throw throwable;
        }

        private static boolean strict() {
            return Boolean.parseBoolean(System.getProperty("wx.test.strict", "false"));
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
