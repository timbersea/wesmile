package com.qian.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 企业微信接口
 * 官方文档地址：https://developers.weixin.qq.com/doc/store/shop/API/index.md
 *
 * @author auto-gen
 */
public interface WeChatShopWorkService {

    /**
     * 获取关联账号企微id
     * 接口英文名：shop_get_wecom_openid
     * 该接口用于获取企业微信在微信小店侧的`wecom_corp_id`和`wecom_user_id`，可用于其他API作为查询参数。 1. 查询的企业`corp_id`需要是店铺的关联账号，否则查询失败。 2.
     * 查询的成员`user_id`需要在**微信小店**应用的可见范围内，否则查询失败。 ![](https://res.wx.qq
     * .com/shop/public/2025-04-21/ff71076a-39ff-4277-9d94-da0b926925fa.png)
     */
    @POST("channels/ec/wecom/get_wecom_id")
    WeChatShopGetWecomOpenidResp shopGetWecomOpenid(
            @Body WeChatShopGetWecomOpenidReq req);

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

    class WeChatShopGetWecomOpenidReq {
        /**
         * 见企微文档基本概念介绍corpid小节
         */
        @JsonProperty("corp_id")
        private String corpId;
        /**
         * 见企微文档基本概念介绍userid小节, 需要保证user_id属于corp_
         * id
         * 非必填
         */
        @JsonProperty("user_id")
        private String userId;

        public String getCorpId() {
            return corpId;
        }

        public void setCorpId(String corpId) {
            this.corpId = corpId;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }

    class WeChatShopGetWecomOpenidRespData {
        /**
         * 企业微信id
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 企业微信账号id
         */
        @JsonProperty("wecom_user_id")
        private String wecomUserId;

        public String getWecomCorpId() {
            return wecomCorpId;
        }

        public void setWecomCorpId(String wecomCorpId) {
            this.wecomCorpId = wecomCorpId;
        }

        public String getWecomUserId() {
            return wecomUserId;
        }

        public void setWecomUserId(String wecomUserId) {
            this.wecomUserId = wecomUserId;
        }
    }

    class WeChatShopGetWecomOpenidResp extends WeChatBaseResp {
        /**
         * 回包信息
         */
        @JsonProperty("data")
        private WeChatShopGetWecomOpenidRespData data;

        public WeChatShopGetWecomOpenidRespData getData() {
            return data;
        }

        public void setData(WeChatShopGetWecomOpenidRespData data) {
            this.data = data;
        }
    }
}
