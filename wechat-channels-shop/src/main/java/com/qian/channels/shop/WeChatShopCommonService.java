package com.qian.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信小店 - 通用接口
 * 官方文档地址：https://developers.weixin.qq.com/doc/store/shop/API/index.md
 *
 * @author auto-gen
 */
public interface WeChatShopCommonService {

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
     * 查询API调用额度
     * 接口英文名：getApiQuota
     * 本接口用于查询服务端接口的的每日调用接口的额度，调用次数，频率限制。 适用账号类型：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台等接口
     */
    @POST("cgi-bin/openapi/quota/get")
    WeChatGetApiQuotaResp getApiQuota(
            @Body WeChatGetApiQuotaReq req);

    /**
     * 查询rid信息
     * 接口英文名：getRidInfo
     * 本接口用于查询调用服务端接口报错返回的rid详情信息，辅助开发者高效定位问题。 适用的账号类型如下：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台。
     */
    @POST("cgi-bin/openapi/rid/get")
    WeChatGetRidInfoResp getRidInfo(
            @Body WeChatGetRidInfoReq req);

    /**
     * 重置API调用次数
     * 接口英文名：clearQuota
     * 本接口是通过access_token清空服务端接口的每日调用接口次数。 适用的账号类型为：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台
     */
    @POST("cgi-bin/clear_quota")
    WeChatClearQuotaResp clearQuota(
            @Body WeChatClearQuotaReq req);

    /**
     * 重置指定API调用次数
     * 接口英文名：clearApiQuota
     * 本接口使用 access_token 来重置指定接口的每日调用次数
     */
    @POST("cgi-bin/openapi/quota/clear")
    WeChatClearApiQuotaResp clearApiQuota(
            @Body WeChatClearApiQuotaReq req);

    /**
     * 使用AppSecret重置API调用次数
     * 接口英文名：clearQuotaByAppSecret
     * 本接口是通过AppSecret清空服务端接口的每日调用接口次数。 适用的账号类型为：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台
     */
    @POST("cgi-bin/clear_quota/v2")
    WeChatClearQuotaByAppSecretResp clearQuotaByAppSecret(
            @Body WeChatClearQuotaByAppSecretReq req);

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

    class WeChatGetApiQuotaReq {
        /**
         * api的请求地址，例如"/cgi-bin/message/custom/send";不要前缀
         * “https://api.weixin.qq.com” ，也不要漏了"/",否则都会7600
         * 3的报错
         */
        @JsonProperty("cgi_path")
        private String cgiPath;

        public String getCgiPath() {
            return cgiPath;
        }

        public void setCgiPath(String cgiPath) {
            this.cgiPath = cgiPath;
        }
    }

    class WeChatGetApiQuotaRespQuota {
        /**
         * 当天该账号可调用该接口的次数
         */
        @JsonProperty("daily_limit")
        private Integer dailyLimit;
        /**
         * 当天已经调用的次数
         */
        @JsonProperty("used")
        private Integer used;
        /**
         * 当天剩余调用次数
         */
        @JsonProperty("remain")
        private Integer remain;

        public Integer getDailyLimit() {
            return dailyLimit;
        }

        public void setDailyLimit(Integer dailyLimit) {
            this.dailyLimit = dailyLimit;
        }

        public Integer getUsed() {
            return used;
        }

        public void setUsed(Integer used) {
            this.used = used;
        }

        public Integer getRemain() {
            return remain;
        }

        public void setRemain(Integer remain) {
            this.remain = remain;
        }
    }

    class WeChatGetApiQuotaRespRateLimit {
        /**
         * 周期内可调用数量，单位 次
         */
        @JsonProperty("call_count")
        private Integer callCount;
        /**
         * 更新周期，单位 秒
         */
        @JsonProperty("refresh_second")
        private Integer refreshSecond;

        public Integer getCallCount() {
            return callCount;
        }

        public void setCallCount(Integer callCount) {
            this.callCount = callCount;
        }

        public Integer getRefreshSecond() {
            return refreshSecond;
        }

        public void setRefreshSecond(Integer refreshSecond) {
            this.refreshSecond = refreshSecond;
        }
    }

    class WeChatGetApiQuotaRespComponentRateLimit {
        /**
         * 周期内可调用数量，单位 次
         */
        @JsonProperty("call_count")
        private Integer callCount;
        /**
         * 更新周期，单位 秒
         */
        @JsonProperty("refresh_second")
        private Integer refreshSecond;

        public Integer getCallCount() {
            return callCount;
        }

        public void setCallCount(Integer callCount) {
            this.callCount = callCount;
        }

        public Integer getRefreshSecond() {
            return refreshSecond;
        }

        public void setRefreshSecond(Integer refreshSecond) {
            this.refreshSecond = refreshSecond;
        }
    }

    class WeChatGetApiQuotaResp extends WeChatBaseResp {
        /**
         * quota详情
         */
        @JsonProperty("quota")
        private WeChatGetApiQuotaRespQuota quota;
        /**
         * 普通调用频率限制
         */
        @JsonProperty("rate_limit")
        private WeChatGetApiQuotaRespRateLimit rateLimit;
        /**
         * 代调用频率限制
         */
        @JsonProperty("component_rate_limit")
        private WeChatGetApiQuotaRespComponentRateLimit componentRateLimit;

        public WeChatGetApiQuotaRespQuota getQuota() {
            return quota;
        }

        public void setQuota(WeChatGetApiQuotaRespQuota quota) {
            this.quota = quota;
        }

        public WeChatGetApiQuotaRespRateLimit getRateLimit() {
            return rateLimit;
        }

        public void setRateLimit(WeChatGetApiQuotaRespRateLimit rateLimit) {
            this.rateLimit = rateLimit;
        }

        public WeChatGetApiQuotaRespComponentRateLimit getComponentRateLimit() {
            return componentRateLimit;
        }

        public void setComponentRateLimit(WeChatGetApiQuotaRespComponentRateLimit componentRateLimit) {
            this.componentRateLimit = componentRateLimit;
        }
    }

    class WeChatGetRidInfoReq {
        /**
         * 调用接口报错返回的rid
         */
        @JsonProperty("rid")
        private String rid;

        public String getRid() {
            return rid;
        }

        public void setRid(String rid) {
            this.rid = rid;
        }
    }

    class WeChatGetRidInfoRespRequest {
        /**
         * 发起请求的时间戳
         */
        @JsonProperty("invoke_time")
        private Integer invokeTime;
        /**
         * 请求毫秒级耗时
         */
        @JsonProperty("cost_in_ms")
        private Integer costInMs;
        /**
         * 请求的URL参数
         */
        @JsonProperty("request_url")
        private String requestUrl;
        /**
         * post请求的请求参数
         */
        @JsonProperty("request_body")
        private String requestBody;
        /**
         * 接口请求返回参数
         */
        @JsonProperty("response_body")
        private String responseBody;
        /**
         * 接口请求的客户端ip
         */
        @JsonProperty("client_ip")
        private String clientIp;

        public Integer getInvokeTime() {
            return invokeTime;
        }

        public void setInvokeTime(Integer invokeTime) {
            this.invokeTime = invokeTime;
        }

        public Integer getCostInMs() {
            return costInMs;
        }

        public void setCostInMs(Integer costInMs) {
            this.costInMs = costInMs;
        }

        public String getRequestUrl() {
            return requestUrl;
        }

        public void setRequestUrl(String requestUrl) {
            this.requestUrl = requestUrl;
        }

        public String getRequestBody() {
            return requestBody;
        }

        public void setRequestBody(String requestBody) {
            this.requestBody = requestBody;
        }

        public String getResponseBody() {
            return responseBody;
        }

        public void setResponseBody(String responseBody) {
            this.responseBody = responseBody;
        }

        public String getClientIp() {
            return clientIp;
        }

        public void setClientIp(String clientIp) {
            this.clientIp = clientIp;
        }
    }

    class WeChatGetRidInfoResp extends WeChatBaseResp {
        /**
         * 该rid对应的请求详情
         */
        @JsonProperty("request")
        private WeChatGetRidInfoRespRequest request;

        public WeChatGetRidInfoRespRequest getRequest() {
            return request;
        }

        public void setRequest(WeChatGetRidInfoRespRequest request) {
            this.request = request;
        }
    }

    class WeChatClearQuotaReq {
        /**
         * 要被清空的账号的appid
         */
        @JsonProperty("appid")
        private String appid;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatClearQuotaResp extends WeChatBaseResp {
    }

    class WeChatClearApiQuotaReq {
        /**
         * api的请求地址，cgi_path 必须以"/channels/ec/"开头，不要前
         * 缀"https://api.weixin.qq.com"，也不要漏了"/"
         */
        @JsonProperty("cgi_path")
        private String cgiPath;

        public String getCgiPath() {
            return cgiPath;
        }

        public void setCgiPath(String cgiPath) {
            this.cgiPath = cgiPath;
        }
    }

    class WeChatClearApiQuotaResp extends WeChatBaseResp {
    }

    class WeChatClearQuotaByAppSecretReq {
        /**
         * 要被清空的账号的appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 唯一凭证密钥，即 AppSecret
         */
        @JsonProperty("appsecret")
        private String appsecret;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getAppsecret() {
            return appsecret;
        }

        public void setAppsecret(String appsecret) {
            this.appsecret = appsecret;
        }
    }

    class WeChatClearQuotaByAppSecretResp extends WeChatBaseResp {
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
        private String ipList;

        public String getIpList() {
            return ipList;
        }

        public void setIpList(String ipList) {
            this.ipList = ipList;
        }
    }
}
