package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 微信小店 - 店铺管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopStoreService {

    /**
     * 获取店铺基本信息
     * 接口英文名：mmecapi_basicinfo
     * 通过该接口可获取店铺的基本信息。
     */
    @GET("channels/ec/basics/info/get")
    WeChatMmecapiBasicinfoResp mmecapiBasicinfo();

    /**
     * 获取店铺H5链接
     * 接口英文名：getshoph5url
     * 通过该接口可以获取微信小店的店铺 H5 链接，支持传入企业微信参数。通过带企业微信参数的 H5 链接下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/basics/shop/h5url/get")
    WeChatGetshoph5urlResp getshoph5url(
            @Body WeChatGetshoph5urlReq req);

    /**
     * 获取店铺二维码
     * 接口英文名：getshopqrcode
     * 通过该接口可以获取微信小店的店铺二维码，支持传入企业微信参数。通过带企业微信参数的二维码下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/basics/shop/qrcode/get")
    WeChatGetshopqrcodeResp getshopqrcode(
            @Body WeChatGetshopqrcodeReq req);

    /**
     * 获取店铺口令
     * 接口英文名：getshoptaglink
     * 通过该接口可以获取微信小店的店铺微信口令，支持传入企业微信参数。通过带企业微信参数的口令下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/basics/shop/taglink/get")
    WeChatGetshoptaglinkResp getshoptaglink(
            @Body WeChatGetshoptaglinkReq req);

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

    class WeChatMmecapiBasicinfoRespInfo {
        /**
         * 店铺名称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 店铺头像 URL
         */
        @JsonProperty("headimg_url")
        private String headimgUrl;
        /**
         * 店铺类型。企业=企业类型，个体工商户=个体工商户类型
         */
        @JsonProperty("subject_type")
        private String subjectType;
        /**
         * 店铺状态。opening=开店中，open_finished=已开店，closing=关
         * 店中，close_finished=已关店
         */
        @JsonProperty("status")
        private String status;
        /**
         * 店铺原始 ID
         */
        @JsonProperty("username")
        private String username;
        /**
         * 是否本地生活小店。0=否，1=是
         */
        @JsonProperty("is_local_life")
        private Integer isLocalLife;
        /**
         * 开店时间戳。店铺状态为 open_finished 时返回
         */
        @JsonProperty("open_timestamp")
        private String openTimestamp;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadimgUrl() {
            return headimgUrl;
        }

        public void setHeadimgUrl(String headimgUrl) {
            this.headimgUrl = headimgUrl;
        }

        public String getSubjectType() {
            return subjectType;
        }

        public void setSubjectType(String subjectType) {
            this.subjectType = subjectType;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public Integer getIsLocalLife() {
            return isLocalLife;
        }

        public void setIsLocalLife(Integer isLocalLife) {
            this.isLocalLife = isLocalLife;
        }

        public String getOpenTimestamp() {
            return openTimestamp;
        }

        public void setOpenTimestamp(String openTimestamp) {
            this.openTimestamp = openTimestamp;
        }
    }

    class WeChatMmecapiBasicinfoResp extends WeChatBaseResp {
        /**
         * 店铺信息
         */
        @JsonProperty("info")
        private WeChatMmecapiBasicinfoRespInfo info;

        public WeChatMmecapiBasicinfoRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatMmecapiBasicinfoRespInfo info) {
            this.info = info;
        }
    }

    class WeChatGetshoph5urlReq {
        /**
         * 小店通过关联账号绑定的企业微信id，获取方式见获取关联账号企
         * 微id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员id，获取方式见获取关
         * 联账号企微id
         * 非必填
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

    class WeChatGetshoph5urlResp extends WeChatBaseResp {
        /**
         * 店铺h5链接
         */
        @JsonProperty("shop_h5url")
        private String shopH5url;

        public String getShopH5url() {
            return shopH5url;
        }

        public void setShopH5url(String shopH5url) {
            this.shopH5url = shopH5url;
        }
    }

    class WeChatGetshopqrcodeReq {
        /**
         * 小店通过关联账号绑定的企业微信id，获取方式见获取关联账号企
         * 微id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员id，获取方式见获取关
         * 联账号企微id
         * 非必填
         */
        @JsonProperty("wecom_user_id")
        private String wecomUserId;
        /**
         * 二维码类型
         */
        @JsonProperty("qrcode_type")
        private Integer qrcodeType;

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

        public Integer getQrcodeType() {
            return qrcodeType;
        }

        public void setQrcodeType(Integer qrcodeType) {
            this.qrcodeType = qrcodeType;
        }
    }

    class WeChatGetshopqrcodeResp extends WeChatBaseResp {
        /**
         * 店铺二维码链接
         */
        @JsonProperty("shop_qrcode")
        private String shopQrcode;

        public String getShopQrcode() {
            return shopQrcode;
        }

        public void setShopQrcode(String shopQrcode) {
            this.shopQrcode = shopQrcode;
        }
    }

    class WeChatGetshoptaglinkReq {
        /**
         * 小店通过关联账号绑定的企业微信id，获取方式见获取关联账号企
         * 微id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员id，获取方式见获取关
         * 联账号企微id
         * 非必填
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

    class WeChatGetshoptaglinkResp extends WeChatBaseResp {
        /**
         * 店铺微信口令
         */
        @JsonProperty("shop_taglink")
        private String shopTaglink;

        public String getShopTaglink() {
            return shopTaglink;
        }

        public void setShopTaglink(String shopTaglink) {
            this.shopTaglink = shopTaglink;
        }
    }
}
