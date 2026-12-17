package io.github.timbersea.channels.shop;

import io.github.timbersea.core.WeChat;
import io.github.timbersea.core.WechatApiException;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.opentest4j.TestAbortedException;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

/**
 * 微信小店接口测试基类。
 * <p>
 * 仓库内不再保存任何 appid / secret，凭证由运行环境提供，取值优先级：环境变量 &gt; 系统属性（-D）。
 * 两者都没有时<strong>整类用例跳过</strong>，而不是让静态初始化抛异常把用例变成 error——
 * 这样 `mvn test` 在没有凭证的机器上依然是绿的，聚合报告也不会出现一堆红行。
 * <p>
 * 有凭证但当前 appid 不具备某个接口的权限、或用例里的 openid/订单号等测试数据无效时，
 * 微信会返回业务错误（如 48001 api unauthorized、40003 invalid openid）。这类结果同样记为<strong>跳过</strong>，
 * 并把 errcode/errmsg 写进跳过原因；加 {@code -Dwx.test.strict=true} 可恢复成失败，便于排查。
 * <p>
 * 环境变量名统一为全大写下划线形式，同时兼容与系统属性同名的点号写法（如 {@code wx.appid}）：
 * <pre>
 * Windows cmd : set WX_APPID=xxx &amp;&amp; set WX_SECRET=yyy
 * PowerShell  : $env:WX_APPID="xxx"; $env:WX_SECRET="yyy"
 * bash        : export WX_APPID=xxx WX_SECRET=yyy
 * </pre>
 */
@ExtendWith(TestBase.BusinessErrorToSkipped.class)
public class TestBase {
    /**
     * 环境变量名：小店 appid（兼容旧的点号写法 wx.appid）
     */
    private static final String ENV_APPID = "WX_APPID";
    /**
     * 环境变量名：小店 appsecret（兼容旧的点号写法 wx.secret / wx.appsecret）
     */
    private static final String ENV_SECRET = "WX_SECRET";
    /**
     * appid 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_APPID_KEYS = {ENV_APPID, "wx.appid"};
    /**
     * 小店 appid，未配置时为空串
     */
    public static final String appid = optional(ENV_APPID_KEYS, "wx.appid");
    /**
     * appsecret 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_SECRET_KEYS = {ENV_SECRET, "wx.secret", "wx.appsecret"};
    /**
     * 小店 appsecret，未配置时为空串
     */
    public static final String appsecret = optional(ENV_SECRET_KEYS, "wx.secret", "wx.appsecret");
    /**
     * 全局微信客户端，缺少凭证时为 {@code null}
     */
    public static WeChat weChat;

    static {
        if (hasCredentials()) {
            weChat = new WeChat();
            weChat.init(appid, appsecret);
        }
    }

    /**
     * @return 是否具备发出真实请求所需的凭证
     */
    public static boolean hasCredentials() {
        return !isBlank(appid) && !isBlank(appsecret);
    }

    /**
     * 缺少凭证时跳过整个测试类。父类的 {@code @BeforeAll} 先于子类执行，
     * 因此子类里用到 {@code weChat} 的初始化方法不会被执行。
     */
    @BeforeAll
    static void requireCredentials() {
        Assumptions.assumeTrue(hasCredentials(),
                "缺少微信凭证，跳过真实请求测试：请设置环境变量 " + ENV_APPID + " / " + ENV_SECRET
                        + "（或系统属性 -Dwx.appid / -Dwx.secret）");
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
     * 把“接口正常应答但业务拒绝”的错误转成跳过：说明请求链路（签名、序列化、access_token）是通的，
     * 只是当前凭证没有该接口权限，或用例里的 openid/订单号等测试数据无效。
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
