package com.qian.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - openApi管理接口
 * 官方文档地址：https://developers.weixin.qq.com/doc/subscription/api/index.md
 *
 * @author auto-gen
 */
public interface WeChatApiQuotaService {

    /**
     * 重置API调用次数
     * 接口英文名：clearQuota
     * 本接口是通过access_token清空服务端接口的每日调用接口次数。 适用的账号类型为：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台
     */
    @POST("cgi-bin/clear_quota")
    WeChatClearQuotaResp clearQuota(
            @Body WeChatClearQuotaReq req);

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
     * 使用AppSecret重置API调用次数
     * 接口英文名：clearQuotaByAppSecret
     * 本接口是通过AppSecret清空服务端接口的每日调用接口次数。 适用的账号类型为：公众号/服务号/小程序/小游戏/微信小店/带货助手/视频号助手/联盟带货机构/移动应用/网站应用/多端应用/第三方平台
     */
    @POST("cgi-bin/clear_quota/v2")
    WeChatClearQuotaByAppSecretResp clearQuotaByAppSecret(
            @Body WeChatClearQuotaByAppSecretReq req);

    /**
     * 重置指定API调用次数
     * 接口英文名：clearApiQuota
     * 本接口使用 access_token 来重置指定接口的每日调用次数
     */
    @POST("cgi-bin/openapi/quota/clear")
    WeChatClearApiQuotaResp clearApiQuota(
            @Body WeChatClearApiQuotaReq req);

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
}
