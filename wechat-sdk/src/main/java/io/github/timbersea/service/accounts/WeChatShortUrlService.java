package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 长信息与短链接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShortUrlService {

    /**
     * 长信息转短链
     * 接口英文名：genShortKey
     * 短key托管类似于短链API，开发者可以通过GenShorten将不超过4KB的长信息转成短key，再通过FetchShorten将短key还原为长信息。
     */
    @POST("cgi-bin/shorten/gen")
    WeChatGenShortKeyResp genShortKey(
            @Body WeChatGenShortKeyReq req);

    /**
     * 短链转长信息
     * 接口英文名：fetchShorten
     * 开发者可以通过GenShorten将不超过4KB的长信息转成短链key，再通过FetchShorten将短链key还原为长信息。
     */
    @POST("cgi-bin/shorten/fetch")
    WeChatFetchShortenResp fetchShorten(
            @Body WeChatFetchShortenReq req);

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

    class WeChatGenShortKeyReq {
        /**
         * 需要转换的长信息，不超过4KB
         */
        @JsonProperty("long_data")
        private String longData;
        /**
         * 过期秒数，最大值为2592000（即30天），默认为2592000
         */
        @JsonProperty("expire_seconds")
        private Integer expireSeconds;

        public String getLongData() {
            return longData;
        }

        public void setLongData(String longData) {
            this.longData = longData;
        }

        public Integer getExpireSeconds() {
            return expireSeconds;
        }

        public void setExpireSeconds(Integer expireSeconds) {
            this.expireSeconds = expireSeconds;
        }
    }

    class WeChatGenShortKeyResp extends WeChatBaseResp {
        /**
         * 短key，15字节，base62编码(0-9/a-z/A-Z)
         */
        @JsonProperty("short_key")
        private String shortKey;

        public String getShortKey() {
            return shortKey;
        }

        public void setShortKey(String shortKey) {
            this.shortKey = shortKey;
        }
    }

    class WeChatFetchShortenReq {
        /**
         * 短key
         */
        @JsonProperty("short_key")
        private String shortKey;

        public String getShortKey() {
            return shortKey;
        }

        public void setShortKey(String shortKey) {
            this.shortKey = shortKey;
        }
    }

    class WeChatFetchShortenResp extends WeChatBaseResp {
        /**
         * 长信息
         */
        @JsonProperty("long_data")
        private String longData;
        /**
         * 创建的时间戳
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 剩余的过期秒数
         */
        @JsonProperty("expire_seconds")
        private Integer expireSeconds;

        public String getLongData() {
            return longData;
        }

        public void setLongData(String longData) {
            this.longData = longData;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public Integer getExpireSeconds() {
            return expireSeconds;
        }

        public void setExpireSeconds(Integer expireSeconds) {
            this.expireSeconds = expireSeconds;
        }
    }
}
