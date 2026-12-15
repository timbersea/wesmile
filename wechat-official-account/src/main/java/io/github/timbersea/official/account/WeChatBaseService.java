package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 基础接口接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatBaseService {

    /**
     * 获取接口调用凭据
     * 接口英文名：getAccessToken
     * 本接口用于获取获取全局唯一后台接口调用凭据（Access Token），token 有效期为 7200 秒，开发者需要进行妥善保存，使用注意事项请参考[此文档]
     * (/doc/oplatform/developers/dev/AccessToken.md)。 推荐使用 [获取稳定版接口调用凭据](api_getstableaccesstoken)
     */
    @GET("cgi-bin/token")
    WeChatGetAccessTokenResp getAccessToken(
            @Query("appid") String appid,
            @Query("secret") String secret,
            @Query("grant_type") String grantType);

    /**
     * 获取稳定版接口调用凭据
     * 接口英文名：getStableAccessToken
     * 本接口用于获取获取全局唯一后台接口调用凭据（Access Token），token 有效期为 7200 秒，但此接口和 [getAccessToken](api_getaccesstoken)
     * 互相隔离，且比其更加稳定，推荐使用此接口替代。开发者需要进行妥善保存，使用注意事项请参考[此文档](/doc/oplatform/developers/dev/AccessToken.md)。 有两种调用模式: 1.
     * 普通模式，`access_token` 有效期内重复调用该接口不会更新 `access_token`，绝大部分场景下使用该模式； 2.  强制刷新模式，会导致上次获取的 `access_
     */
    @POST("cgi-bin/stable_token")
    WeChatGetStableAccessTokenResp getStableAccessToken(
            @Body WeChatGetStableAccessTokenReq req);

    /**
     * 网络通信检测
     * 接口英文名：callbackCheck
     * 为了帮助开发者排查回调连接失败的问题，提供这个网络检测的API。它可以对开发者URL做域名解析，然后对所有IP进行一次ping操作，得到丢包率和耗时。
     */
    @POST("cgi-bin/callback/check")
    WeChatCallbackCheckResp callbackCheck(
            @Body WeChatCallbackCheckReq req);

    /**
     * 获取微信API服务器IP
     * 接口英文名：getApiDomainIp
     * 该接口用于获取微信 api 服务器 ip 地址（开发者服务器主动访问 api.weixin.qq.com 的远端地址）
     * 如果开发者基于安全等考虑，需要获知微信服务器的IP地址列表，以便进行相关限制，可以通过该接口获得微信服务器IP地址列表或者IP网段信息。
     */
    @GET("cgi-bin/get_api_domain_ip")
    WeChatGetApiDomainIpResp getApiDomainIp();

    /**
     * 获取微信推送服务器IP
     * 接口英文名：getCallbackIp
     * 该接口用于获取微信推送服务器 ip 地址（向开发者服务器推送信息的微信服务器来源地址） 如果开发者基于安全等考虑，需要获知微信服务器的IP地址列表，以便进行相关限制，可以通过该接口获得微信服务器IP地址列表或者IP网段信息。
     */
    @GET("cgi-bin/getcallbackip")
    WeChatGetCallbackIpResp getCallbackIp();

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

    class WeChatGetAccessTokenResp extends WeChatBaseResp {
        /**
         * 获取到的凭证
         */
        @JsonProperty("access_token")
        private String accessToken;
        /**
         * 凭证有效时间，单位：秒。目前是7200秒之内的值。
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;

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
    }

    class WeChatGetStableAccessTokenReq {
        /**
         * 填写 client_credential
         */
        @JsonProperty("grant_type")
        private String grantType;
        /**
         * 账号的唯一凭证，即 AppID，点此查看如何获取Appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 唯一凭证密钥，即 AppSecret，点此查看如何获取AppSecret
         */
        @JsonProperty("secret")
        private String secret;
        /**
         * 默认使用 false。1. force_refresh = false 时为普通调用模式
         * ，access_token 有效期内重复调用该接口不会更新 access_token
         * ；2. 当force_refresh = true 时为强制刷新模式，会导致上次获
         * 取的 access_token 失效，并返回新的 access_token
         * 非必填
         */
        @JsonProperty("force_refresh")
        private Boolean forceRefresh;

        public String getGrantType() {
            return grantType;
        }

        public void setGrantType(String grantType) {
            this.grantType = grantType;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getSecret() {
            return secret;
        }

        public void setSecret(String secret) {
            this.secret = secret;
        }

        public Boolean getForceRefresh() {
            return forceRefresh;
        }

        public void setForceRefresh(Boolean forceRefresh) {
            this.forceRefresh = forceRefresh;
        }
    }

    class WeChatGetStableAccessTokenResp extends WeChatBaseResp {
        /**
         * 获取到的凭证
         */
        @JsonProperty("access_token")
        private String accessToken;
        /**
         * 凭证有效时间，单位：秒。目前是7200秒之内的值。
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;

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
    }

    class WeChatCallbackCheckReq {
        /**
         * 检测动作：dns(域名解析)/ping(ping检测)/all(全部)
         */
        @JsonProperty("action")
        private String action;
        /**
         * 检测运营商：CHINANET(电信)/UNICOM(联通)/CAP(腾讯)/DEFAULT(
         * 自动)
         */
        @JsonProperty("check_operator")
        private String checkOperator;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getCheckOperator() {
            return checkOperator;
        }

        public void setCheckOperator(String checkOperator) {
            this.checkOperator = checkOperator;
        }
    }

    class WeChatCallbackCheckRespDns {
        /**
         * 解析出来的ip
         */
        @JsonProperty("ip")
        private String ip;
        /**
         * ip对应的运营商
         */
        @JsonProperty("real_operator")
        private String realOperator;

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }

        public String getRealOperator() {
            return realOperator;
        }

        public void setRealOperator(String realOperator) {
            this.realOperator = realOperator;
        }
    }

    class WeChatCallbackCheckRespPing {
        /**
         * ping的ip，执行命令为ping ip –c 1-w 1 -q
         */
        @JsonProperty("ip")
        private String ip;
        /**
         * ping的源头的运营商，由请求中的check_operator控制
         */
        @JsonProperty("from_operator")
        private String fromOperator;
        /**
         * ping的丢包率，0%表示无丢包，100%表示全部丢包。因为目前仅发
         * 送一个ping包，因此取值仅有0%或者100%两种可能。
         */
        @JsonProperty("package_loss")
        private String packageLoss;

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }

        public String getFromOperator() {
            return fromOperator;
        }

        public void setFromOperator(String fromOperator) {
            this.fromOperator = fromOperator;
        }

        public String getPackageLoss() {
            return packageLoss;
        }

        public void setPackageLoss(String packageLoss) {
            this.packageLoss = packageLoss;
        }
    }

    class WeChatCallbackCheckResp extends WeChatBaseResp {
        /**
         * DNS解析结果列表
         */
        @JsonProperty("dns")
        private List<WeChatCallbackCheckRespDns> dns;
        /**
         * PING检测结果列表
         */
        @JsonProperty("ping")
        private List<WeChatCallbackCheckRespPing> ping;

        public List<WeChatCallbackCheckRespDns> getDns() {
            return dns;
        }

        public void setDns(List<WeChatCallbackCheckRespDns> dns) {
            this.dns = dns;
        }

        public List<WeChatCallbackCheckRespPing> getPing() {
            return ping;
        }

        public void setPing(List<WeChatCallbackCheckRespPing> ping) {
            this.ping = ping;
        }
    }

    class WeChatGetApiDomainIpResp extends WeChatBaseResp {
        /**
         * 微信服务器IP地址列表
         */
        @JsonProperty("ip_list")
        private List<String> ipList;

        public List<String> getIpList() {
            return ipList;
        }

        public void setIpList(List<String> ipList) {
            this.ipList = ipList;
        }
    }

    class WeChatGetCallbackIpResp extends WeChatBaseResp {
        /**
         * 微信服务器IP地址列表
         */
        @JsonProperty("ip_list")
        private List<String> ipList;

        public List<String> getIpList() {
            return ipList;
        }

        public void setIpList(List<String> ipList) {
            this.ipList = ipList;
        }
    }
}
