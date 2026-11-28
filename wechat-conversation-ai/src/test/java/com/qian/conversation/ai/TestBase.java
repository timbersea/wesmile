package com.qian.conversation.ai;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qian.core.DirectCallAdapterFactory;
import com.qian.core.WeChatResponseConverterFactory;
import okhttp3.OkHttpClient;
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
 */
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
     * 机器人 APPID
     */
    public static final String appid = require(ENV_APPID_KEYS, "wx.conversation.appid");
    /**
     * 机器人 Token（用于签名）的环境变量候选名
     */
    private static final String[] ENV_TOKEN_KEYS = {"WX_CONVERSATION_TOKEN", "wx.conversation.token"};
    /**
     * 机器人 Token（用于签名）
     */
    public static final String token = require(ENV_TOKEN_KEYS, "wx.conversation.token");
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
     * 按“环境变量（可多个别名） → 系统属性（可多个别名）”的顺序取必填配置，取不到直接抛异常。
     *
     * @param envKeys  环境变量名，按顺序尝试
     * @param propKeys 系统属性名，按顺序尝试
     */
    private static String require(String[] envKeys, String... propKeys) {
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
        if (isBlank(value)) {
            throw new IllegalStateException("缺少对话平台凭证：请设置环境变量 " + envKeys[0]
                    + "（或系统属性 -D" + propKeys[0] + "=...），仓库内不再内置 appid/token");
        }
        return value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
