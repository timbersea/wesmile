package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.GET;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 网页授权接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatWebAuthService {

    /**
     * 换取用户授权凭证
     * 接口英文名：snsAccessToken
     * 通过code换取网页授权用户access_token 此接口与[获取接口调用凭据](/doc/service/api/base/api_getaccesstoken)不同，为用户级别的授权 token 获取。该
     * token 仅能获取授权用户的相关信息，无法用于调用其他接口。 注意：此接口频率限制为 5 万/分钟
     */
    @GET("sns/oauth2/access_token")
    WeChatSnsAccessTokenResp snsAccessToken(
            @Query("appid") String appid,
            @Query("secret") String secret,
            @Query("code") String code,
            @Query("grant_type") String grantType);

    /**
     * 检验用户授权凭证
     * 接口英文名：snsAuth
     * 检验授权凭证（access_token）是否有效
     */
    @GET("sns/auth")
    WeChatSnsAuthResp snsAuth(
            @Query("openid") String openid);

    /**
     * 获取授权用户信息
     * 接口英文名：snsUserInfo
     * 如果网页授权作用域为snsapi_userinfo，则此时开发者可以通过access_token和openid拉取用户信息。 注意：此接口频率限制为 5 万/分钟
     */
    @GET("sns/userinfo")
    WeChatSnsUserInfoResp snsUserInfo(
            @Query("openid") String openid,
            @Query("lang") String lang);

    /**
     * 刷新用户授权凭证
     * 接口英文名：snsRefreshToken
     * 由于access_token拥有较短的有效期，当access_token超时后，可以使用refresh_token进行刷新，refresh_token有效期为30天，当refresh_token
     * 失效之后，需要用户重新授权。 注意：此接口频率限制为 5 万/分钟
     */
    @GET("sns/oauth2/refresh_token")
    WeChatSnsRefreshTokenResp snsRefreshToken(
            @Query("appid") String appid,
            @Query("grant_type") String grantType,
            @Query("refresh_token") String refreshToken);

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

    class WeChatSnsAccessTokenResp extends WeChatBaseResp {
        /**
         * 网页授权接口调用凭证,注意：此access_token与基础支持的acces
         * s_token不同
         */
        @JsonProperty("access_token")
        private String accessToken;
        /**
         * access_token接口调用凭证超时时间，单位（秒）
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;
        /**
         * 用户刷新access_token
         */
        @JsonProperty("refresh_token")
        private String refreshToken;
        /**
         * 用户唯一标识，请注意，在未关注公众号时，用户访问公众号的网
         * 页，也会产生一个用户和公众号唯一的OpenID
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户统一标识（针对一个微信开放平台账号下的应用，同一用户的
         * unionid 是唯一的），只有当scope为"snsapi_userinfo"时返回
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 是否为快照页模式虚拟账号，只有当用户是快照页模式虚拟账号时
         * 返回，值为1
         */
        @JsonProperty("is_snapshotuser")
        private Integer isSnapshotuser;

        public String getAccessToken() {
            return accessToken;
        }

        public void setAccessToken(String accessToken) {
            this.accessToken = accessToken;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }

        public String getRefreshToken() {
            return refreshToken;
        }

        public void setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public Integer getIsSnapshotuser() {
            return isSnapshotuser;
        }

        public void setIsSnapshotuser(Integer isSnapshotuser) {
            this.isSnapshotuser = isSnapshotuser;
        }
    }

    class WeChatSnsAuthResp extends WeChatBaseResp {
    }

    class WeChatSnsUserInfoResp extends WeChatBaseResp {
        /**
         * 用户的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 用户的性别，值为1时是男性，值为2时是女性，值为0时是未知
         */
        @JsonProperty("sex")
        private Integer sex;
        /**
         * 用户头像，最后一个数值代表正方形头像大小（有0、46、64、96
         * 、132数值可选，0代表640*640正方形头像），用户没有头像时该
         * 项为空。若用户更换头像，原有头像URL将失效。
         */
        @JsonProperty("headimgurl")
        private String headimgurl;
        /**
         * 只有在管理员将公众号绑定到微信开放平台账号后，才会出现该字
         * 段。
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 用户个人资料填写的省份
         */
        @JsonProperty("province")
        private String province;
        /**
         * 普通用户个人资料填写的城市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 国家，如中国为CN
         */
        @JsonProperty("country")
        private String country;
        /**
         * 用户特权信息，json 数组，如微信沃卡用户为（chinaunicom）
         */
        @JsonProperty("privilege")
        private List<String> privilege;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getSex() {
            return sex;
        }

        public void setSex(Integer sex) {
            this.sex = sex;
        }

        public String getHeadimgurl() {
            return headimgurl;
        }

        public void setHeadimgurl(String headimgurl) {
            this.headimgurl = headimgurl;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public List<String> getPrivilege() {
            return privilege;
        }

        public void setPrivilege(List<String> privilege) {
            this.privilege = privilege;
        }
    }

    class WeChatSnsRefreshTokenResp extends WeChatBaseResp {
        /**
         * 网页授权接口调用凭证,注意：此access_token与基础支持的acces
         * s_token不同
         */
        @JsonProperty("access_token")
        private String accessToken;
        /**
         * access_token接口调用凭证超时时间，单位（秒）
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;
        /**
         * 用户刷新access_token
         */
        @JsonProperty("refresh_token")
        private String refreshToken;
        /**
         * 用户唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户授权的作用域，使用逗号（,）分隔
         */
        @JsonProperty("scope")
        private String scope;

        public String getAccessToken() {
            return accessToken;
        }

        public void setAccessToken(String accessToken) {
            this.accessToken = accessToken;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }

        public String getRefreshToken() {
            return refreshToken;
        }

        public void setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getScope() {
            return scope;
        }

        public void setScope(String scope) {
            this.scope = scope;
        }
    }
}
