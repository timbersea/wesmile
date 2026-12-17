package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 复用公众号注册小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatRegisterByOffiAccountService {

    /**
     * 复用公众号主体快速注册小程序
     * 接口英文名：registerMiniprogramByOffiaccount
     * 本接口用于第三方复用公众号主体快速注册小程序。 关于复用公众号主体快速注册企业小程序能力介绍以及使用指引，可点击查看[复用公众号主体快速注册小程序使用说明]
     * (/doc/oplatform/Third-party_Platforms/2.0/product/Register_Mini_Programs/fast_registration_of_mini_program.md)
     * 。本文仅涉及复用公众号主体快速注册小程序接口。 此外，上述关联的接口需要查看[复用公众号主体快速注册小程序使用说明](/doc/oplatform/Third-party_Platforms/2.0/product/Regi
     */
    @POST("cgi-bin/account/fastregister")
    WeChatRegisterMiniprogramByOffiaccountResp registerMiniprogramByOffiaccount(
            @Body WeChatRegisterMiniprogramByOffiaccountReq req);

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

    class WeChatRegisterMiniprogramByOffiaccountReq {
        /**
         * 公众号扫码授权的凭证(公众平台扫码页面回跳到第三方平台时携
         * 带)，要看复用公众号主体快速注册小程序使用说明
         */
        @JsonProperty("ticket")
        private String ticket;

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }
    }

    class WeChatRegisterMiniprogramByOffiaccountResp extends WeChatBaseResp {
        /**
         * 新创建小程序的 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 新创建小程序的授权码；注：使用 appid 及 authorization_code
         * 换取 authorizer_refresh_token 后需及时保存。
         */
        @JsonProperty("authorization_code")
        private String authorizationCode;
        /**
         * 复用公众号微信认证小程序是否成功
         */
        @JsonProperty("is_wx_verify_succ")
        private Boolean isWxVerifySucc;
        /**
         * 小程序是否和公众号关联成功
         */
        @JsonProperty("is_link_succ")
        private Boolean isLinkSucc;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getAuthorizationCode() {
            return authorizationCode;
        }

        public void setAuthorizationCode(String authorizationCode) {
            this.authorizationCode = authorizationCode;
        }

        public Boolean getIsWxVerifySucc() {
            return isWxVerifySucc;
        }

        public void setIsWxVerifySucc(Boolean isWxVerifySucc) {
            this.isWxVerifySucc = isWxVerifySucc;
        }

        public Boolean getIsLinkSucc() {
            return isLinkSucc;
        }

        public void setIsLinkSucc(Boolean isLinkSucc) {
            this.isLinkSucc = isLinkSucc;
        }
    }
}
