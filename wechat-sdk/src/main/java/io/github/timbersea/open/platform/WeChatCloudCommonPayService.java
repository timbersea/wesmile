package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 微信支付接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonPayService {

    /**
     * 获取授权绑定的商户号列表
     * 接口英文名：getWechatPayList
     * 通过本接口可以查询授权绑定的商户号列表，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/wxpaylist")
    WeChatGetWechatPayListResp getWechatPayList();

    /**
     * 申请商户号授权
     * 接口英文名：getWechatPayAuth
     * 通过本接口可以申请商户号授权，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/wxpayopenauth")
    WeChatGetWechatPayAuthResp getWechatPayAuth(
            @Body WeChatGetWechatPayAuthReq req);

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

    class WeChatGetWechatPayListRespList {
        /**
         * 商户id
         */
        @JsonProperty("merchant_code")
        private String merchantCode;
        /**
         * 商户名称
         */
        @JsonProperty("merchant_name")
        private String merchantName;
        /**
         * 主体名称
         */
        @JsonProperty("company_name")
        private String companyName;
        /**
         * 绑定关系
         */
        @JsonProperty("mch_relation_state")
        private String mchRelationState;
        /**
         * jsapi授权状态
         */
        @JsonProperty("jsapi_auth_state")
        private String jsapiAuthState;
        /**
         * 退款授权状态
         */
        @JsonProperty("refund_auth_state")
        private String refundAuthState;

        public String getMerchantCode() {
            return merchantCode;
        }

        public void setMerchantCode(String merchantCode) {
            this.merchantCode = merchantCode;
        }

        public String getMerchantName() {
            return merchantName;
        }

        public void setMerchantName(String merchantName) {
            this.merchantName = merchantName;
        }

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        public String getMchRelationState() {
            return mchRelationState;
        }

        public void setMchRelationState(String mchRelationState) {
            this.mchRelationState = mchRelationState;
        }

        public String getJsapiAuthState() {
            return jsapiAuthState;
        }

        public void setJsapiAuthState(String jsapiAuthState) {
            this.jsapiAuthState = jsapiAuthState;
        }

        public String getRefundAuthState() {
            return refundAuthState;
        }

        public void setRefundAuthState(String refundAuthState) {
            this.refundAuthState = refundAuthState;
        }
    }

    class WeChatGetWechatPayListResp extends WeChatBaseResp {
        /**
         * 商户号信息
         */
        @JsonProperty("list")
        private List<WeChatGetWechatPayListRespList> list;

        public List<WeChatGetWechatPayListRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetWechatPayListRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetWechatPayAuthReq {
        /**
         * bind/openjsapi/openrefund
         */
        @JsonProperty("action")
        private String action;
        /**
         * 商户号
         */
        @JsonProperty("merchant_code")
        private String merchantCode;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getMerchantCode() {
            return merchantCode;
        }

        public void setMerchantCode(String merchantCode) {
            this.merchantCode = merchantCode;
        }
    }

    class WeChatGetWechatPayAuthResp extends WeChatBaseResp {
    }
}
