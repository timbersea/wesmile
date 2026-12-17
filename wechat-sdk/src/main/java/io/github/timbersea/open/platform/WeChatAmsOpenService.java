package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 开通流量主接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsOpenService {

    /**
     * 检测是否能开通流量主
     * 接口英文名：AgencyCheckCanOpenPublisher
     * 该 API 用于服务商检测小程序是否达到开通流量主门槛。 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a> 发帖交流。
     */
    @POST("wxa/operationams")
    WeChatAgencyCheckCanOpenPublisherResp agencyCheckCanOpenPublisher();

    /**
     * 开通流量主
     * 接口英文名：AgencyCreatePublisher
     * 该 API 用于为小程序开通流量主。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatAgencyCreatePublisherResp agencyCreatePublisher();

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

    class WeChatAgencyCheckCanOpenPublisherResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 返回能否开通状态：0否，1能
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatAgencyCreatePublisherResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }
}
