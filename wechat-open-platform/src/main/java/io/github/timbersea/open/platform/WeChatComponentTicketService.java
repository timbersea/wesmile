package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 第三方平台调用凭证接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatComponentTicketService {

    /**
     * 启动票据推送服务
     * 接口英文名：startPushTicket
     * 该 API 用于启动ticket推送服务。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/component/api_start_push_ticket")
    WeChatStartPushTicketResp startPushTicket(
            @Body WeChatStartPushTicketReq req);

    /**
     * 获取预授权码
     * 接口英文名：getPreAuthCode
     * 该接口用于获取预授权码（pre_auth_code）是第三方平台方实现授权托管的必备信息，每个预授权码有效期为 1800秒。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/component/api_create_preauthcode")
    WeChatGetPreAuthCodeResp getPreAuthCode(
            @Body WeChatGetPreAuthCodeReq req);

    /**
     * 获取授权账号调用令牌
     * 接口英文名：getAuthorizerAccessToken
     * 该接口用于获取授权账号的authorizer_access_token。authorizer_access_token 有效期为 2 小时，authorizer_access_token 失效时，可以使用
     * authorizer_refresh_token 获取新的 authorizer_access_token。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/component/api_authorizer_token")
    WeChatGetAuthorizerAccessTokenResp getAuthorizerAccessToken(
            @Body WeChatGetAuthorizerAccessTokenReq req);

    /**
     * 获取刷新令牌
     * 接口英文名：getAuthorizerRefreshToken
     * 当用户在第三方平台授权页中完成授权流程后，第三方平台开发者可以在回调 URI 中通过 URL 参数获取授权码(authorizationcode)
     */
    @POST("cgi-bin/component/api_query_auth")
    WeChatGetAuthorizerRefreshTokenResp getAuthorizerRefreshToken(
            @Body WeChatGetAuthorizerRefreshTokenReq req);

    /**
     * 获取令牌
     * 接口英文名：getComponentAccessToken
     * 令牌（component_access_token）是第三方平台接口的调用凭据
     */
    @POST("cgi-bin/component/api_component_token")
    WeChatGetComponentAccessTokenResp getComponentAccessToken(
            @Body WeChatGetComponentAccessTokenReq req);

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

    class WeChatStartPushTicketReq {
        /**
         * 平台型第三方平台的appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 平台型第三方平台的APPSECRET
         */
        @JsonProperty("component_secret")
        private String componentSecret;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getComponentSecret() {
            return componentSecret;
        }

        public void setComponentSecret(String componentSecret) {
            this.componentSecret = componentSecret;
        }
    }

    class WeChatStartPushTicketResp extends WeChatBaseResp {
    }

    class WeChatGetPreAuthCodeReq {
        /**
         * 第三方平台 appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }
    }

    class WeChatGetPreAuthCodeResp extends WeChatBaseResp {
        /**
         * 预授权码
         */
        @JsonProperty("pre_auth_code")
        private String preAuthCode;
        /**
         * 有效期，单位：秒
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;

        public String getPreAuthCode() {
            return preAuthCode;
        }

        public void setPreAuthCode(String preAuthCode) {
            this.preAuthCode = preAuthCode;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }
    }

    class WeChatGetAuthorizerAccessTokenReq {
        /**
         * 第三方平台 appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 授权方 appid
         */
        @JsonProperty("authorizer_appid")
        private String authorizerAppid;
        /**
         * 刷新令牌，获取授权信息时得到
         */
        @JsonProperty("authorizer_refresh_token")
        private String authorizerRefreshToken;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getAuthorizerAppid() {
            return authorizerAppid;
        }

        public void setAuthorizerAppid(String authorizerAppid) {
            this.authorizerAppid = authorizerAppid;
        }

        public String getAuthorizerRefreshToken() {
            return authorizerRefreshToken;
        }

        public void setAuthorizerRefreshToken(String authorizerRefreshToken) {
            this.authorizerRefreshToken = authorizerRefreshToken;
        }
    }

    class WeChatGetAuthorizerAccessTokenResp extends WeChatBaseResp {
        /**
         * 授权方令牌
         */
        @JsonProperty("authorizer_access_token")
        private String authorizerAccessToken;
        /**
         * 有效期，单位：秒
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;
        /**
         * 刷新令牌
         */
        @JsonProperty("authorizer_refresh_token")
        private String authorizerRefreshToken;

        public String getAuthorizerAccessToken() {
            return authorizerAccessToken;
        }

        public void setAuthorizerAccessToken(String authorizerAccessToken) {
            this.authorizerAccessToken = authorizerAccessToken;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }

        public String getAuthorizerRefreshToken() {
            return authorizerRefreshToken;
        }

        public void setAuthorizerRefreshToken(String authorizerRefreshToken) {
            this.authorizerRefreshToken = authorizerRefreshToken;
        }
    }

    class WeChatGetAuthorizerRefreshTokenReq {
        /**
         * 第三方平台 appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 授权码, 会在授权成功时返回给第三方平台，详见第三方平台授权
         * 流程说明。该参数也可以通过平台推送的"授权变更通知"获取。
         */
        @JsonProperty("authorization_code")
        private String authorizationCode;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getAuthorizationCode() {
            return authorizationCode;
        }

        public void setAuthorizationCode(String authorizationCode) {
            this.authorizationCode = authorizationCode;
        }
    }

    class WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfoFuncscopeCategory {
        /**
         * 权限集id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 权限集类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 权限集名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 权限集描述
         */
        @JsonProperty("desc")
        private String desc;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfo {
        /**
         * 授权给开发者的权限集详情
         */
        @JsonProperty("funcscope_category")
        private WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfoFuncscopeCategory funcscopeCategory;

        public WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfoFuncscopeCategory getFuncscopeCategory() {
            return funcscopeCategory;
        }

        public void setFuncscopeCategory(WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfoFuncscopeCategory funcscopeCategory) {
            this.funcscopeCategory = funcscopeCategory;
        }
    }

    class WeChatGetAuthorizerRefreshTokenRespAuthorizationInfo {
        /**
         * 授权的公众号或者小程序 appid
         */
        @JsonProperty("authorizer_appid")
        private String authorizerAppid;
        /**
         * 接口调用令牌（在授权的公众号/小程序具备 API 权限时，才有此
         * 返回值）
         */
        @JsonProperty("authorizer_access_token")
        private String authorizerAccessToken;
        /**
         * authorizer_access_token 的有效期（在授权的公众号/小程序具
         * 备API权限时，才有此返回值），单位：秒
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;
        /**
         * 刷新令牌（在授权的公众号具备API权限时，才有此返回值），刷
         * 新令牌主要用于第三方平台获取和刷新已授权用户的 authorizer_
         * access_token。一旦丢失，只能让用户重新授权，才能再次拿到新
         * 的刷新令牌。用户重新授权后，之前的刷新令牌会失效
         */
        @JsonProperty("authorizer_refresh_token")
        private String authorizerRefreshToken;
        /**
         * 授权给第三方平台的权限集id列表，权限集id代表的含义可查看权
         * 限集介绍
         */
        @JsonProperty("func_info")
        private List<WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfo> funcInfo;

        public String getAuthorizerAppid() {
            return authorizerAppid;
        }

        public void setAuthorizerAppid(String authorizerAppid) {
            this.authorizerAppid = authorizerAppid;
        }

        public String getAuthorizerAccessToken() {
            return authorizerAccessToken;
        }

        public void setAuthorizerAccessToken(String authorizerAccessToken) {
            this.authorizerAccessToken = authorizerAccessToken;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }

        public String getAuthorizerRefreshToken() {
            return authorizerRefreshToken;
        }

        public void setAuthorizerRefreshToken(String authorizerRefreshToken) {
            this.authorizerRefreshToken = authorizerRefreshToken;
        }

        public List<WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfo> getFuncInfo() {
            return funcInfo;
        }

        public void setFuncInfo(List<WeChatGetAuthorizerRefreshTokenRespAuthorizationInfoFuncInfo> funcInfo) {
            this.funcInfo = funcInfo;
        }
    }

    class WeChatGetAuthorizerRefreshTokenResp extends WeChatBaseResp {
        /**
         * 授权信息
         */
        @JsonProperty("authorization_info")
        private WeChatGetAuthorizerRefreshTokenRespAuthorizationInfo authorizationInfo;

        public WeChatGetAuthorizerRefreshTokenRespAuthorizationInfo getAuthorizationInfo() {
            return authorizationInfo;
        }

        public void setAuthorizationInfo(WeChatGetAuthorizerRefreshTokenRespAuthorizationInfo authorizationInfo) {
            this.authorizationInfo = authorizationInfo;
        }
    }

    class WeChatGetComponentAccessTokenReq {
        /**
         * 第三方平台 appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 第三方平台 appsecret
         */
        @JsonProperty("component_appsecret")
        private String componentAppsecret;
        /**
         * 微信后台推送的 ticket
         */
        @JsonProperty("component_verify_ticket")
        private String componentVerifyTicket;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getComponentAppsecret() {
            return componentAppsecret;
        }

        public void setComponentAppsecret(String componentAppsecret) {
            this.componentAppsecret = componentAppsecret;
        }

        public String getComponentVerifyTicket() {
            return componentVerifyTicket;
        }

        public void setComponentVerifyTicket(String componentVerifyTicket) {
            this.componentVerifyTicket = componentVerifyTicket;
        }
    }

    class WeChatGetComponentAccessTokenResp extends WeChatBaseResp {
        /**
         * 第三方平台 access_token
         */
        @JsonProperty("component_access_token")
        private String componentAccessToken;
        /**
         * 有效期，单位：秒
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;

        public String getComponentAccessToken() {
            return componentAccessToken;
        }

        public void setComponentAccessToken(String componentAccessToken) {
            this.componentAccessToken = componentAccessToken;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }
    }
}
