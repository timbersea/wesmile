package io.github.timbersea.pay;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

import io.github.timbersea.pay.core.PemUtils;
import io.github.timbersea.pay.core.WeChatPayApiException;
import io.github.timbersea.pay.core.WeChatPayClient;
import io.github.timbersea.pay.core.WeChatPayConfig;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.junit.jupiter.api.Assumptions;

/**
 * 微信支付真实请求测试基类。
 * <p>
 * 仓库内不保存商户证书与密钥，凭证由运行环境提供，取值优先级：环境变量 &gt; 系统属性（-D）。
 * 未配置时整类用例 {@code skipped}，不会让本地构建变红；配置后直接请求微信线上接口。
 * <pre>
 * PowerShell:
 *   $env:WECHAT_PAY_MCH_ID="1900000001"
 *   $env:WECHAT_PAY_SERIAL_NO="5157F09E..."
 *   $env:WECHAT_PAY_PRIVATE_KEY="D:\certs\apiclient_key.pem"
 *   $env:WECHAT_PAY_API_V3_KEY="32位"
 *   $env:WECHAT_PAY_PUBLIC_KEY_ID="PUB_KEY_ID_..."
 *   $env:WECHAT_PAY_PUBLIC_KEY="D:\certs\pub_key.pem"
 * </pre>
 */
public abstract class PayTestBase {

    private static final String ENV_MCH_ID = "WECHAT_PAY_MCH_ID";
    private static final String ENV_SERIAL_NO = "WECHAT_PAY_SERIAL_NO";
    private static final String ENV_PRIVATE_KEY = "WECHAT_PAY_PRIVATE_KEY";
    private static final String ENV_API_V3_KEY = "WECHAT_PAY_API_V3_KEY";
    private static final String ENV_PUBLIC_KEY_ID = "WECHAT_PAY_PUBLIC_KEY_ID";
    private static final String ENV_PUBLIC_KEY = "WECHAT_PAY_PUBLIC_KEY";
    private static final String ENV_BASE_URL = "WECHAT_PAY_BASE_URL";

    /**
     * 常用业务号的示例值，尽量满足微信的长度/字符校验，避免全部落到参数格式错误
     */
    private static final Map<String, String> SAMPLES = new HashMap<String, String>();

    static {
        SAMPLES.put("mchid", "1900000001");
        SAMPLES.put("sub_mchid", "1900000002");
        SAMPLES.put("appid", "wx8888888888888888");
        SAMPLES.put("openid", "oUpF8uMuAJO_M2pxb1Q9zNjWeS6o");
        SAMPLES.put("out_trade_no", "TEST2026113000000001");
        SAMPLES.put("transaction_id", "4200000000202611300000000000");
        SAMPLES.put("out_refund_no", "TESTREFUND202611300001");
        SAMPLES.put("out_bill_no", "TESTBILL20261130000001");
        SAMPLES.put("out_authorization_no", "TESTAUTH20261130000001");
        SAMPLES.put("combine_out_trade_no", "TESTCOMBINE2026113001");
        SAMPLES.put("out_return_no", "TESTRETURN20261130001");
        SAMPLES.put("out_order_no", "TESTORDER202611300001");
        SAMPLES.put("out_stock_no", "TESTSTOCK20261130001");
        SAMPLES.put("stock_id", "9856000");
        SAMPLES.put("coupon_id", "9856888");
        SAMPLES.put("activity_id", "1000000000000001");
        SAMPLES.put("complaint_id", "2000000000000001");
        SAMPLES.put("guide_id", "1000001");
        SAMPLES.put("media_id", "jTpGmxUX3FBuvL1cIGLjtfTdRl2V0m5l");
        SAMPLES.put("bill_date", "2026-11-29");
    }

    private static volatile WeChatPayClient client;

    /**
     * 是否配置了完整凭证
     */
    protected static boolean configured() {
        return get(ENV_MCH_ID, "wechat.pay.mchId") != null
                && get(ENV_SERIAL_NO, "wechat.pay.serialNo") != null
                && get(ENV_PRIVATE_KEY, "wechat.pay.privateKey") != null
                && get(ENV_API_V3_KEY, "wechat.pay.apiV3Key") != null
                && get(ENV_PUBLIC_KEY_ID, "wechat.pay.publicKeyId") != null
                && get(ENV_PUBLIC_KEY, "wechat.pay.publicKey") != null;
    }

    /**
     * 未配置凭证时跳过当前测试类
     */
    protected static void assumeConfigured() {
        Assumptions.assumeTrue(configured(),
                "未配置商户证书，跳过真实请求测试：请设置 WECHAT_PAY_MCH_ID / WECHAT_PAY_SERIAL_NO / "
                        + "WECHAT_PAY_PRIVATE_KEY / WECHAT_PAY_API_V3_KEY / WECHAT_PAY_PUBLIC_KEY(_ID)");
    }

    /**
     * 拿到接口代理
     */
    protected static <T> T api(Class<T> apiClass) {
        return client().create(apiClass);
    }

    protected static String mchId() {
        return get(ENV_MCH_ID, "wechat.pay.mchId");
    }

    /**
     * 路径/查询参数的示例值：常用字段查表，其余按字段名派生一个稳定值
     */
    protected static String sample(String name) {
        String fixed = SAMPLES.get(name);
        if (fixed != null) {
            return fixed;
        }
        return "TEST" + digest(name).toUpperCase(Locale.ROOT);
    }

    /**
     * 数值型查询参数的示例值（分页 offset/limit 等）
     */
    protected static Long sampleLong(String name) {
        if ("offset".equals(name)) {
            return 0L;
        }
        if ("limit".equals(name)) {
            return 10L;
        }
        return 1L;
    }

    /**
     * 动态下载地址：用账单接口地址兜底，签名仍然合法，便于验证签名链路
     */
    protected static String downloadUrl() {
        return baseUrl() + "/v3/bill/tradebill";
    }

    protected static MultipartBody.Part filePart() {
        RequestBody file = RequestBody.create("wesmile-test-file".getBytes(StandardCharsets.UTF_8),
                MediaType.parse("text/plain"));
        return MultipartBody.Part.createFormData("file", "wesmile-test.txt", file);
    }

    protected static RequestBody jsonPart(String json) {
        return RequestBody.create(json, MediaType.parse("application/json"));
    }

    /**
     * 图片上传的 meta 部分
     */
    protected static RequestBody metaPart() {
        String sha256 = sha256("wesmile-test-file");
        return jsonPart("{\"filename\":\"wesmile-test.txt\",\"sha256\":\"" + sha256 + "\"}");
    }

    /**
     * 发起真实请求：连通性与签名错误视为失败，业务错误（如参数不合法、订单不存在）视为已成功到达网关。
     */
    protected static void call(Callable<?> action) {
        try {
            action.call();
        } catch (WeChatPayApiException e) {
            if (isAuthFailure(e)) {
                throw new AssertionError("微信支付鉴权/验签失败，检查商户证书与平台公钥配置: " + e, e);
            }
            System.out.println("[pay-live] 已到达网关，业务返回: " + e.getMessage());
        } catch (Exception e) {
            throw new AssertionError("请求执行失败: " + e.getMessage(), e);
        }
    }

    private static boolean isAuthFailure(WeChatPayApiException e) {
        if (e.getHttpCode() != null && (e.getHttpCode() == 401 || e.getHttpCode() == 403)) {
            return true;
        }
        String code = e.getCode();
        return code != null && (code.contains("SIGN") || code.contains("AUTH"));
    }

    private static WeChatPayClient client() {
        if (client == null) {
            synchronized (PayTestBase.class) {
                if (client == null) {
                    client = WeChatPayClient.create(config());
                }
            }
        }
        return client;
    }

    private static WeChatPayConfig config() {
        WeChatPayConfig config = WeChatPayConfig.create()
                .mchId(mchId())
                .serialNo(get(ENV_SERIAL_NO, "wechat.pay.serialNo"))
                .privateKey(PemUtils.loadPrivateKey(readKeyMaterial(get(ENV_PRIVATE_KEY, "wechat.pay.privateKey"))))
                .apiV3Key(get(ENV_API_V3_KEY, "wechat.pay.apiV3Key"))
                .baseUrl(baseUrl());

        String publicKey = get(ENV_PUBLIC_KEY, "wechat.pay.publicKey");
        if (publicKey != null) {
            config.publicKey(PemUtils.loadPublicKey(readKeyMaterial(publicKey)));
        }
        String publicKeyId = get(ENV_PUBLIC_KEY_ID, "wechat.pay.publicKeyId");
        if (publicKeyId != null) {
            config.publicKeyId(publicKeyId);
        }
        return config;
    }

    private static String baseUrl() {
        String value = get(ENV_BASE_URL, "wechat.pay.baseUrl");
        return value == null ? WeChatPayConfig.DEFAULT_BASE_URL : value;
    }

    /**
     * 私钥/公钥既可传 PEM 内容，也可传文件路径
     */
    private static String readKeyMaterial(String value) {
        if (value.contains("-----BEGIN")) {
            return value;
        }
        try {
            return new String(Files.readAllBytes(Paths.get(value)), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("读取密钥文件失败: " + value, e);
        }
    }

    private static String digest(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 8; i++) {
                sb.append(String.format("%02x", bytes[i]));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static String sha256(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static String get(String envKey, String propKey) {
        String value = System.getenv(envKey);
        if (value == null || value.trim().isEmpty()) {
            value = System.getProperty(propKey);
        }
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
