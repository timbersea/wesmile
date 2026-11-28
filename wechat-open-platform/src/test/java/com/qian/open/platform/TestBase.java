package com.qian.open.platform;

import com.qian.core.WeChat;

/**
 * 开放平台（第三方平台）接口测试基类。
 * <p>
 * 仓库内不再保存任何 appid / secret，凭证必须由运行环境提供，
 * 取值优先级：环境变量 &gt; 系统属性（-D）。两者都没有时直接抛异常，避免用空凭证发出无效请求。
 * 第三方平台用的是 component_appid / component_appsecret，与公众号的 appid/secret 不是同一套凭证：
 * <pre>
 * Windows cmd : set WX_COMPONENT_APPID=xxx &amp;&amp; set WX_COMPONENT_APPSECRET=yyy
 * PowerShell  : $env:WX_COMPONENT_APPID="xxx"; $env:WX_COMPONENT_APPSECRET="yyy"
 * bash        : export WX_COMPONENT_APPID=xxx WX_COMPONENT_APPSECRET=yyy
 * </pre>
 * 环境变量名也兼容与系统属性同名的点号写法（如 {@code wx.componentAppid}）。
 */
public class TestBase {
    /**
     * 环境变量名：第三方平台 component_appid
     */
    private static final String ENV_COMPONENT_APPID = "WX_COMPONENT_APPID";
    /**
     * 环境变量名：第三方平台 component_appsecret
     */
    private static final String ENV_COMPONENT_APPSECRET = "WX_COMPONENT_APPSECRET";
    /**
     * component_appid 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_COMPONENT_APPID_KEYS = {ENV_COMPONENT_APPID, "wx.componentAppid", "wx.appid"};
    /**
     * 第三方平台 component_appid
     */
    public static final String componentAppid = require(ENV_COMPONENT_APPID_KEYS, "wx.componentAppid", "wx.appid");
    /**
     * component_appsecret 的环境变量候选名，按顺序尝试
     */
    private static final String[] ENV_COMPONENT_APPSECRET_KEYS = {ENV_COMPONENT_APPSECRET,
            "wx.componentAppsecret", "wx.secret"};
    /**
     * 第三方平台 component_appsecret
     */
    public static final String componentAppsecret = require(ENV_COMPONENT_APPSECRET_KEYS,
            "wx.componentAppsecret", "wx.secret");
    /**
     * 授权方 appid 的环境变量候选名
     */
    private static final String[] ENV_APPID_KEYS = {"WX_APPID", "wx.appid"};
    /**
     * 授权方（小程序 / 公众号）appid，生成用例里 appid、authorizer_appid 等入参使用；
     * 未单独配置时沿用 componentAppid。
     */
    public static final String appid = optional(componentAppid, ENV_APPID_KEYS, "wx.appid");
    /**
     * 全局微信客户端
     */
    public static WeChat weChat;

    static {
        weChat = new WeChat();
        weChat.init(componentAppid, componentAppsecret);
    }

    /**
     * 按“环境变量（可多个别名） → 系统属性（可多个别名）”的顺序取必填配置，取不到直接抛异常。
     *
     * @param envKeys  环境变量名，按顺序尝试
     * @param propKeys 系统属性名，按顺序尝试
     */
    private static String require(String[] envKeys, String... propKeys) {
        String value = optional(null, envKeys, propKeys);
        if (isBlank(value)) {
            throw new IllegalStateException("缺少第三方平台凭证：请设置环境变量 " + envKeys[0]
                    + "（或系统属性 -D" + propKeys[0] + "=...），仓库内不再内置 appid/secret");
        }
        return value.trim();
    }

    /**
     * 按“环境变量（可多个别名） → 系统属性（可多个别名）”的顺序取可选配置，都没有时返回默认值。
     *
     * @param def      默认值
     * @param envKeys  环境变量名，按顺序尝试
     * @param propKeys 系统属性名，按顺序尝试
     */
    private static String optional(String def, String[] envKeys, String... propKeys) {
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
        return isBlank(value) ? def : value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
