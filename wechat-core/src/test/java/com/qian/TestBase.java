package com.qian;

import com.qian.core.WeChat;

import java.io.IOException;

/**
 * 核心模块测试基类。
 * <p>
 * 仓库内不再保存任何 appid / secret，凭证必须由运行环境提供，
 * 取值优先级：环境变量 &gt; 系统属性（-D）。两者都没有时直接抛异常，避免用空凭证发出无效请求。
 * <p>
 * 环境变量名统一为全大写下划线形式，同时兼容与系统属性同名的点号写法（如 {@code wx.appid}）：
 * <pre>
 * Windows cmd : set WX_APPID=xxx &amp;&amp; set WX_SECRET=yyy
 * PowerShell  : $env:WX_APPID="xxx"; $env:WX_SECRET="yyy"
 * bash        : export WX_APPID=xxx WX_SECRET=yyy
 * </pre>
 */
public class TestBase {
    /**
     * 环境变量名：公众号 appid（兼容旧的点号写法 wx.appid）
     */
    private static final String ENV_APPID = "WX_APPID";
    /**
     * 环境变量名：公众号 appsecret（兼容旧的点号写法 wx.secret / wx.appsecret）
     */
    private static final String ENV_SECRET = "WX_SECRET";
    /**
     * appid 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_APPID_KEYS = {ENV_APPID, "wx.appid"};
    /**
     * 公众号 appid
     */
    public static final String appid = require(ENV_APPID_KEYS, "wx.appid");
    /**
     * appsecret 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_SECRET_KEYS = {ENV_SECRET, "wx.secret", "wx.appsecret"};
    /**
     * 公众号 appsecret
     */
    public static final String appsecret = require(ENV_SECRET_KEYS, "wx.secret", "wx.appsecret");
    /**
     * 全局微信客户端
     */
    public static WeChat weChat;

    static {
        weChat = new WeChat();
        weChat.init(appid, appsecret);
    }

    public static void setUp() throws IOException {
        // 凭证在类初始化时已校验并注入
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
            throw new IllegalStateException("缺少微信凭证：请设置环境变量 " + envKeys[0]
                    + "（或系统属性 -D" + propKeys[0] + "=...），仓库内不再内置 appid/secret");
        }
        return value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
