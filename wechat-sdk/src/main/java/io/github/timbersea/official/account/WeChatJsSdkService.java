package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * 公众号服务平台 - JS-SDK接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatJsSdkService {

    /**
     * 获取sdk临时票据
     * 接口英文名：getTicket
     * Api_ticket 是用于调用 js-sdk 的临时票据，有效期为7200 秒，通过access_token 来获取。
     */
    @GET("cgi-bin/ticket/getticket")
    WeChatGetTicketResp getTicket(
            @Query("type") String type);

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

    class WeChatGetTicketResp extends WeChatBaseResp {
        /**
         * 临时票据
         */
        @JsonProperty("ticket")
        private String ticket;
        /**
         * 有效期（秒）
         */
        @JsonProperty("expires_in")
        private Integer expiresIn;

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }

        public Integer getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
        }
    }
}
