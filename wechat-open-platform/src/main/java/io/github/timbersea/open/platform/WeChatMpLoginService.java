package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * 微信开放平台 - 小程序登录接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpLoginService {

    /**
     * 小程序登录
     * 接口英文名：thirdpartyCode2Session
     * 第三方平台开发者的服务器使用登录凭证code以及第三方平台的 componentaccesstoken 可以代替小程序实现登录功能 获取 sessionkey
     */
    @GET("sns/component/jscode2session")
    WeChatThirdpartyCode2SessionResp thirdpartyCode2Session(
            @Query("appid") String appid,
            @Query("grant_type") String grantType,
            @Query("component_appid") String componentAppid,
            @Query("component_access_token") String componentAccessToken,
            @Query("js_code") String jsCode);

    class WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("errcode")
        private Integer errCode;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errMsg;

        public Integer getErrCode() {
            return errCode;
        }

        public void setErrCode(Integer errCode) {
            this.errCode = errCode;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatThirdpartyCode2SessionResp extends WeChatBaseResp {
        /**
         * 会话密钥
         */
        @JsonProperty("session_key")
        private String sessionKey;
        /**
         * 用户在开放平台的唯一标识符，若当前小程序已绑定到微信开放平
         * 台账号下会返回，详见 UnionID 机制说明。
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 用户唯一标识
         */
        @JsonProperty("openid")
        private String openid;

        public String getSessionKey() {
            return sessionKey;
        }

        public void setSessionKey(String sessionKey) {
            this.sessionKey = sessionKey;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }
}
