package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 保障单接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopGuaranteeService {

    /**
     * 获取保障单详情
     * 接口英文名：getguaranteeorder
     * 通过该接口可以在微信小店售后管理中获取保障单详情 相关事件通知：[保障单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/getguaranteeorder")
    WeChatGetguaranteeorderResp getguaranteeorder(
            @Body WeChatGetguaranteeorderReq req);

    /**
     * 商家同意保障单申请
     * 接口英文名：merchantacceptguarantee
     * 通过该接口可以在微信小店售后管理中进行保障单申请同意操作 相关事件通知：[保障单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/merchantacceptguarantee")
    WeChatMerchantacceptguaranteeResp merchantacceptguarantee(
            @Body WeChatMerchantacceptguaranteeReq req);

    /**
     * 商家协商保障单
     * 接口英文名：merchantmodifyguarantee
     * 通过该接口可以在微信小店售后管理中进行保障单协商操作 相关事件通知：[保障单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/merchantmodifyguarantee")
    WeChatMerchantmodifyguaranteeResp merchantmodifyguarantee(
            @Body WeChatMerchantmodifyguaranteeReq req);

    /**
     * 商家举证保障单
     * 接口英文名：merchantproofguarantee
     * 通过该接口可以在微信小店售后管理中进行保障单举证操作 相关事件通知：[保障单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/merchantproofguarantee")
    WeChatMerchantproofguaranteeResp merchantproofguarantee(
            @Body WeChatMerchantproofguaranteeReq req);

    /**
     * 商家拒绝保障单申请
     * 接口英文名：merchantrefuseguarantee
     * 通过该接口可以在微信小店售后管理中进行保障单申请拒绝操作 相关事件通知：[保障单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/merchantrefuseguarantee")
    WeChatMerchantrefuseguaranteeResp merchantrefuseguarantee(
            @Body WeChatMerchantrefuseguaranteeReq req);

    /**
     * 商家获取保障单列表
     * 接口英文名：searchguaranteeorder
     * 通过该接口可以在微信小店售后管理中获取保障单列表 相关事件通知：[保障单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_guarantee_update)
     */
    @POST("channels/ec/aftersale/searchguaranteeorder")
    WeChatSearchguaranteeorderResp searchguaranteeorder(
            @Body WeChatSearchguaranteeorderReq req);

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

    class WeChatGetguaranteeorderReq {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderProductInfo {
        /**
         * 商品小图
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
        /**
         * 商品名称
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品价格
         */
        @JsonProperty("real_price")
        private Integer realPrice;
        /**
         * 商品件数
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 商品详情
         */
        @JsonProperty("detail")
        private String detail;
        /**
         * 商品spuid
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getRealPrice() {
            return realPrice;
        }

        public void setRealPrice(Integer realPrice) {
            this.realPrice = realPrice;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderOrderPayInfo {
        /**
         * 交易单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderOrderPresentInfo {
        /**
         * 礼物单号
         */
        @JsonProperty("present_order_id")
        private Integer presentOrderId;
        /**
         * 收礼时间
         */
        @JsonProperty("accept_present_time")
        private Integer acceptPresentTime;
        /**
         * 送礼者微信昵称
         */
        @JsonProperty("giver_nickname")
        private String giverNickname;

        public Integer getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(Integer presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public Integer getAcceptPresentTime() {
            return acceptPresentTime;
        }

        public void setAcceptPresentTime(Integer acceptPresentTime) {
            this.acceptPresentTime = acceptPresentTime;
        }

        public String getGiverNickname() {
            return giverNickname;
        }

        public void setGiverNickname(String giverNickname) {
            this.giverNickname = giverNickname;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfo {
        /**
         * 鉴定费用
         */
        @JsonProperty("identify_fee")
        private Integer identifyFee;
        /**
         * 商品费用
         */
        @JsonProperty("product_fee")
        private Integer productFee;
        /**
         * 预计赔付
         */
        @JsonProperty("total_pay_fee")
        private Integer totalPayFee;
        /**
         * 鉴定凭证列表（旧字段，推荐使用  INLINECODE_8 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("identify_proof_pic_list")
        private List<String> identifyProofPicList;
        /**
         * 费用凭证列表（旧字段，推荐使用  INLINECODE_9 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("fee_proof_pic_list")
        private List<String> feeProofPicList;
        /**
         * 申请原因，1-假一赔三假冒注册商标，2-假一赔三假冒材质成分
         */
        @JsonProperty("apply_reason")
        private Integer applyReason;
        /**
         * 最终赔付金额
         */
        @JsonProperty("acctual_pay")
        private Integer acctualPay;
        /**
         * 鉴定凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_identify_proof_pic_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicList> newIdentifyProofPicList;
        /**
         * 费用凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_fee_proof_pic_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicList> newFeeProofPicList;

        public Integer getIdentifyFee() {
            return identifyFee;
        }

        public void setIdentifyFee(Integer identifyFee) {
            this.identifyFee = identifyFee;
        }

        public Integer getProductFee() {
            return productFee;
        }

        public void setProductFee(Integer productFee) {
            this.productFee = productFee;
        }

        public Integer getTotalPayFee() {
            return totalPayFee;
        }

        public void setTotalPayFee(Integer totalPayFee) {
            this.totalPayFee = totalPayFee;
        }

        public List<String> getIdentifyProofPicList() {
            return identifyProofPicList;
        }

        public void setIdentifyProofPicList(List<String> identifyProofPicList) {
            this.identifyProofPicList = identifyProofPicList;
        }

        public List<String> getFeeProofPicList() {
            return feeProofPicList;
        }

        public void setFeeProofPicList(List<String> feeProofPicList) {
            this.feeProofPicList = feeProofPicList;
        }

        public Integer getApplyReason() {
            return applyReason;
        }

        public void setApplyReason(Integer applyReason) {
            this.applyReason = applyReason;
        }

        public Integer getAcctualPay() {
            return acctualPay;
        }

        public void setAcctualPay(Integer acctualPay) {
            this.acctualPay = acctualPay;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicList> getNewIdentifyProofPicList() {
            return newIdentifyProofPicList;
        }

        public void setNewIdentifyProofPicList(List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewIdentifyProofPicList> newIdentifyProofPicList) {
            this.newIdentifyProofPicList = newIdentifyProofPicList;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicList> getNewFeeProofPicList() {
            return newFeeProofPicList;
        }

        public void setNewFeeProofPicList(List<WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfoNewFeeProofPicList> newFeeProofPicList) {
            this.newFeeProofPicList = newFeeProofPicList;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListPicture picture) {
            this.picture = picture;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicList {
        /**
         * 凭证类型，1-坏损商品图；2-全部商品图；3-包裹图
         */
        @JsonProperty("title")
        private Integer title;
        /**
         * 该类型下的凭证列表（旧字段，推荐使用  INLINECODE_19 ）。C2
         * C 存储的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 该类型下的凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_media_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaList> newMediaList;

        public Integer getTitle() {
            return title;
        }

        public void setTitle(Integer title) {
            this.title = title;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaList> getNewMediaList() {
            return newMediaList;
        }

        public void setNewMediaList(List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicListNewMediaList> newMediaList) {
            this.newMediaList = newMediaList;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfo {
        /**
         * 损坏程度
         */
        @JsonProperty("bad_level")
        private Integer badLevel;
        /**
         * 损坏凭证文字
         */
        @JsonProperty("content")
        private String content;
        /**
         * 损坏凭证图片列表（旧字段，推荐使用  INLINECODE_17 ）。C2C
         * 存储的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 赔付金额，含运费
         */
        @JsonProperty("pay_fee")
        private Integer payFee;
        /**
         * 商家协商损坏程度
         */
        @JsonProperty("merchant_modify_level")
        private Integer merchantModifyLevel;
        /**
         * 商家备注
         */
        @JsonProperty("merchant_remark")
        private String merchantRemark;
        /**
         * 平台调整损坏程度
         */
        @JsonProperty("platform_modify_level")
        private Integer platformModifyLevel;
        /**
         * 退款类型，1-仅退款，2-退货退款，3-换货
         */
        @JsonProperty("refund_type")
        private Integer refundType;
        /**
         * 是否收到货，1-未收到货，2-收到货
         */
        @JsonProperty("receive_product")
        private Integer receiveProduct;
        /**
         * 退款原因
         */
        @JsonProperty("refund_reason")
        private Integer refundReason;
        /**
         * 退款原因文案
         */
        @JsonProperty("refund_reason_text")
        private String refundReasonText;
        /**
         * 凭证多媒体列表，按类型分组
         */
        @JsonProperty("title_pic_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicList> titlePicList;
        /**
         * 损坏凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_pic_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicList> newPicList;

        public Integer getBadLevel() {
            return badLevel;
        }

        public void setBadLevel(Integer badLevel) {
            this.badLevel = badLevel;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public Integer getPayFee() {
            return payFee;
        }

        public void setPayFee(Integer payFee) {
            this.payFee = payFee;
        }

        public Integer getMerchantModifyLevel() {
            return merchantModifyLevel;
        }

        public void setMerchantModifyLevel(Integer merchantModifyLevel) {
            this.merchantModifyLevel = merchantModifyLevel;
        }

        public String getMerchantRemark() {
            return merchantRemark;
        }

        public void setMerchantRemark(String merchantRemark) {
            this.merchantRemark = merchantRemark;
        }

        public Integer getPlatformModifyLevel() {
            return platformModifyLevel;
        }

        public void setPlatformModifyLevel(Integer platformModifyLevel) {
            this.platformModifyLevel = platformModifyLevel;
        }

        public Integer getRefundType() {
            return refundType;
        }

        public void setRefundType(Integer refundType) {
            this.refundType = refundType;
        }

        public Integer getReceiveProduct() {
            return receiveProduct;
        }

        public void setReceiveProduct(Integer receiveProduct) {
            this.receiveProduct = receiveProduct;
        }

        public Integer getRefundReason() {
            return refundReason;
        }

        public void setRefundReason(Integer refundReason) {
            this.refundReason = refundReason;
        }

        public String getRefundReasonText() {
            return refundReasonText;
        }

        public void setRefundReasonText(String refundReasonText) {
            this.refundReasonText = refundReasonText;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicList> getTitlePicList() {
            return titlePicList;
        }

        public void setTitlePicList(List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoTitlePicList> titlePicList) {
            this.titlePicList = titlePicList;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicList> getNewPicList() {
            return newPicList;
        }

        public void setNewPicList(List<WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfoNewPicList> newPicList) {
            this.newPicList = newPicList;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListPicture picture) {
            this.picture = picture;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrderHistoryList {
        /**
         * 协商历史事件类型
         */
        @JsonProperty("event")
        private Integer event;
        /**
         * 事件发生时间戳
         */
        @JsonProperty("time")
        private Integer time;
        /**
         * 相关文字内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 客服名称
         */
        @JsonProperty("kf_name")
        private String kfName;
        /**
         * 相关凭证列表（旧字段，推荐使用  INLINECODE_27 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 相关凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_media_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaList> newMediaList;

        public Integer getEvent() {
            return event;
        }

        public void setEvent(Integer event) {
            this.event = event;
        }

        public Integer getTime() {
            return time;
        }

        public void setTime(Integer time) {
            this.time = time;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getKfName() {
            return kfName;
        }

        public void setKfName(String kfName) {
            this.kfName = kfName;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaList> getNewMediaList() {
            return newMediaList;
        }

        public void setNewMediaList(List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryListNewMediaList> newMediaList) {
            this.newMediaList = newMediaList;
        }
    }

    class WeChatGetguaranteeorderRespGuaranteeOrder {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;
        /**
         * 保障单类型。1：假一赔三；2：坏损包退
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 保障单创建时间戳
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 保障单更新时间戳
         */
        @JsonProperty("update_time")
        private String updateTime;
        /**
         * 申请原因
         */
        @JsonProperty("apply_reason")
        private String applyReason;
        /**
         * 商品信息
         */
        @JsonProperty("product_info")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderProductInfo> productInfo;
        /**
         * 保障单过期时间
         */
        @JsonProperty("expire_time")
        private Integer expireTime;
        /**
         * 买家身份标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 买家在开放平台的唯一标识符，若当前微信小店已绑定到微信开放
         * 平台账号下会返回，详见 小店UnionID 机制说明
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 退款金额（分）
         */
        @JsonProperty("pay_amount")
        private Integer payAmount;
        /**
         * 商家拒绝原因
         */
        @JsonProperty("merchant_refuse_reason")
        private String merchantRefuseReason;
        /**
         * 订单支付信息
         */
        @JsonProperty("order_pay_info")
        private WeChatGetguaranteeorderRespGuaranteeOrderOrderPayInfo orderPayInfo;
        /**
         * 保障单完成时间
         */
        @JsonProperty("complete_time")
        private Integer completeTime;
        /**
         * 申请原因
         */
        @JsonProperty("apply_reason_type")
        private Integer applyReasonType;
        /**
         * 送礼信息
         */
        @JsonProperty("order_present_info")
        private WeChatGetguaranteeorderRespGuaranteeOrderOrderPresentInfo orderPresentInfo;
        /**
         * 发起保障的订单类型；0-普通订单，10-礼物订单
         */
        @JsonProperty("order_type")
        private Integer orderType;
        /**
         * 假一赔四保障单详情
         */
        @JsonProperty("fake_one_pay_four_info")
        private WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfo fakeOnePayFourInfo;
        /**
         * 坏损包退保障单详情
         */
        @JsonProperty("bad_pay_info")
        private WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfo badPayInfo;
        /**
         * 小程序会员已经优惠金额，单位分
         */
        @JsonProperty("wxa_vip_discounted_price")
        private Integer wxaVipDiscountedPrice;
        /**
         * 协商历史
         */
        @JsonProperty("history_list")
        private List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryList> historyList;
        /**
         * 保障单当前状态
         */
        @JsonProperty("status")
        private String status;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getApplyReason() {
            return applyReason;
        }

        public void setApplyReason(String applyReason) {
            this.applyReason = applyReason;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderProductInfo> getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(List<WeChatGetguaranteeorderRespGuaranteeOrderProductInfo> productInfo) {
            this.productInfo = productInfo;
        }

        public Integer getExpireTime() {
            return expireTime;
        }

        public void setExpireTime(Integer expireTime) {
            this.expireTime = expireTime;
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

        public Integer getPayAmount() {
            return payAmount;
        }

        public void setPayAmount(Integer payAmount) {
            this.payAmount = payAmount;
        }

        public String getMerchantRefuseReason() {
            return merchantRefuseReason;
        }

        public void setMerchantRefuseReason(String merchantRefuseReason) {
            this.merchantRefuseReason = merchantRefuseReason;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderOrderPayInfo getOrderPayInfo() {
            return orderPayInfo;
        }

        public void setOrderPayInfo(WeChatGetguaranteeorderRespGuaranteeOrderOrderPayInfo orderPayInfo) {
            this.orderPayInfo = orderPayInfo;
        }

        public Integer getCompleteTime() {
            return completeTime;
        }

        public void setCompleteTime(Integer completeTime) {
            this.completeTime = completeTime;
        }

        public Integer getApplyReasonType() {
            return applyReasonType;
        }

        public void setApplyReasonType(Integer applyReasonType) {
            this.applyReasonType = applyReasonType;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderOrderPresentInfo getOrderPresentInfo() {
            return orderPresentInfo;
        }

        public void setOrderPresentInfo(WeChatGetguaranteeorderRespGuaranteeOrderOrderPresentInfo orderPresentInfo) {
            this.orderPresentInfo = orderPresentInfo;
        }

        public Integer getOrderType() {
            return orderType;
        }

        public void setOrderType(Integer orderType) {
            this.orderType = orderType;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfo getFakeOnePayFourInfo() {
            return fakeOnePayFourInfo;
        }

        public void setFakeOnePayFourInfo(WeChatGetguaranteeorderRespGuaranteeOrderFakeOnePayFourInfo fakeOnePayFourInfo) {
            this.fakeOnePayFourInfo = fakeOnePayFourInfo;
        }

        public WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfo getBadPayInfo() {
            return badPayInfo;
        }

        public void setBadPayInfo(WeChatGetguaranteeorderRespGuaranteeOrderBadPayInfo badPayInfo) {
            this.badPayInfo = badPayInfo;
        }

        public Integer getWxaVipDiscountedPrice() {
            return wxaVipDiscountedPrice;
        }

        public void setWxaVipDiscountedPrice(Integer wxaVipDiscountedPrice) {
            this.wxaVipDiscountedPrice = wxaVipDiscountedPrice;
        }

        public List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryList> getHistoryList() {
            return historyList;
        }

        public void setHistoryList(List<WeChatGetguaranteeorderRespGuaranteeOrderHistoryList> historyList) {
            this.historyList = historyList;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetguaranteeorderResp extends WeChatBaseResp {
        /**
         * 保障单详情
         */
        @JsonProperty("guarantee_order")
        private WeChatGetguaranteeorderRespGuaranteeOrder guaranteeOrder;

        public WeChatGetguaranteeorderRespGuaranteeOrder getGuaranteeOrder() {
            return guaranteeOrder;
        }

        public void setGuaranteeOrder(WeChatGetguaranteeorderRespGuaranteeOrder guaranteeOrder) {
            this.guaranteeOrder = guaranteeOrder;
        }
    }

    class WeChatMerchantacceptguaranteeReq {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }
    }

    class WeChatMerchantacceptguaranteeResp extends WeChatBaseResp {
    }

    class WeChatMerchantmodifyguaranteeReq {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;
        /**
         * 商家修改坏损比例，可填10/30/50/80/100
         */
        @JsonProperty("bad_level")
        private Integer badLevel;
        /**
         * 商家备注
         * 非必填
         */
        @JsonProperty("merchant_remark")
        private String merchantRemark;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }

        public Integer getBadLevel() {
            return badLevel;
        }

        public void setBadLevel(Integer badLevel) {
            this.badLevel = badLevel;
        }

        public String getMerchantRemark() {
            return merchantRemark;
        }

        public void setMerchantRemark(String merchantRemark) {
            this.merchantRemark = merchantRemark;
        }
    }

    class WeChatMerchantmodifyguaranteeResp extends WeChatBaseResp {
    }

    class WeChatMerchantproofguaranteeReqMediaFilesPicture {
        /**
         * 图片 C2C 链接，填上传售后图片返回的  INLINECODE_11 ，需整
         * 段填入（含  INLINECODE_12  等 query 参数）
         */
        @JsonProperty("c2c_url")
        private String c2cUrl;

        public String getC2cUrl() {
            return c2cUrl;
        }

        public void setC2cUrl(String c2cUrl) {
            this.c2cUrl = c2cUrl;
        }
    }

    class WeChatMerchantproofguaranteeReqMediaFilesVideo {
        /**
         * 视频 C2C 链接，填获取视频 C2C 链接返回的  INLINECODE_15 ，
         * 需整段填入（含  INLINECODE_16  等 query 参数）
         */
        @JsonProperty("c2c_url")
        private String c2cUrl;

        public String getC2cUrl() {
            return c2cUrl;
        }

        public void setC2cUrl(String c2cUrl) {
            this.c2cUrl = c2cUrl;
        }
    }

    class WeChatMerchantproofguaranteeReqMediaFiles {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时必填。图片先调用上传售后图片（ INLIN
         * ECODE_7 ）上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("picture")
        private WeChatMerchantproofguaranteeReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_8 ）、上传视频数据分块、完成视频上传、获取视频 C
         * 2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatMerchantproofguaranteeReqMediaFilesVideo video;
        /**
         * 视频时长，单位：秒，type 为 2 时选填
         * 非必填
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatMerchantproofguaranteeReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatMerchantproofguaranteeReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatMerchantproofguaranteeReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatMerchantproofguaranteeReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatMerchantproofguaranteeReq {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;
        /**
         * 商家举证文字内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 举证 media_id 列表（旧字段，推荐使用  INLINECODE_2 ）。可
         * 通过上传图片获取 media_id（数据类型填 0）；同时填写  INLIN
         * ECODE_3  时，本字段不再生效
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 举证材料列表，支持图片和视频，每项通过 C2C 链接提交，填写
         * 后  INLINECODE_4  不再生效
         */
        @JsonProperty("media_files")
        private List<WeChatMerchantproofguaranteeReqMediaFiles> mediaFiles;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatMerchantproofguaranteeReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatMerchantproofguaranteeReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatMerchantproofguaranteeResp extends WeChatBaseResp {
    }

    class WeChatMerchantrefuseguaranteeReqMediaFilesPicture {
        /**
         * 图片 C2C 链接，填上传售后图片返回的  INLINECODE_11 ，需整
         * 段填入（含  INLINECODE_12  等 query 参数）
         */
        @JsonProperty("c2c_url")
        private String c2cUrl;

        public String getC2cUrl() {
            return c2cUrl;
        }

        public void setC2cUrl(String c2cUrl) {
            this.c2cUrl = c2cUrl;
        }
    }

    class WeChatMerchantrefuseguaranteeReqMediaFilesVideo {
        /**
         * 视频 C2C 链接，填获取视频 C2C 链接返回的  INLINECODE_15 ，
         * 需整段填入（含  INLINECODE_16  等 query 参数）
         */
        @JsonProperty("c2c_url")
        private String c2cUrl;

        public String getC2cUrl() {
            return c2cUrl;
        }

        public void setC2cUrl(String c2cUrl) {
            this.c2cUrl = c2cUrl;
        }
    }

    class WeChatMerchantrefuseguaranteeReqMediaFiles {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时必填。图片先调用上传售后图片（ INLIN
         * ECODE_7 ）上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("picture")
        private WeChatMerchantrefuseguaranteeReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_8 ）、上传视频数据分块、完成视频上传、获取视频 C
         * 2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatMerchantrefuseguaranteeReqMediaFilesVideo video;
        /**
         * 视频时长，单位：秒，type 为 2 时选填
         * 非必填
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatMerchantrefuseguaranteeReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatMerchantrefuseguaranteeReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatMerchantrefuseguaranteeReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatMerchantrefuseguaranteeReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatMerchantrefuseguaranteeReq {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;
        /**
         * 商家拒绝原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 拒绝凭证 media_id 列表（旧字段，推荐使用  INLINECODE_2 ）
         * 。可通过上传图片获取 media_id（数据类型填 0）；同时填写  I
         * NLINECODE_3  时，本字段不再生效
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 拒绝凭证列表，支持图片和视频，每项通过 C2C 链接提交，填写
         * 后  INLINECODE_4  不再生效
         */
        @JsonProperty("media_files")
        private List<WeChatMerchantrefuseguaranteeReqMediaFiles> mediaFiles;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatMerchantrefuseguaranteeReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatMerchantrefuseguaranteeReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatMerchantrefuseguaranteeResp extends WeChatBaseResp {
    }

    class WeChatSearchguaranteeorderReq {
        /**
         * 保障单号
         * 非必填
         */
        @JsonProperty("guarantee_order_id_list")
        private String guaranteeOrderIdList;
        /**
         * 订单号
         * 非必填
         */
        @JsonProperty("order_id_list")
        private String orderIdList;
        /**
         * 想要获取的保障单类型；0-全部类型，1-假一赔三，2-坏损包退
         * 非必填
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 保障单申请的开始时间戳
         * 非必填
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 保障单申请的结束时间戳
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 保障单当前状态筛选
         * 非必填
         */
        @JsonProperty("status_list")
        private String statusList;
        /**
         * 列表起始下标，默认从0开始
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 需要的保障单列表条数
         */
        @JsonProperty("limit")
        private Integer limit;

        public String getGuaranteeOrderIdList() {
            return guaranteeOrderIdList;
        }

        public void setGuaranteeOrderIdList(String guaranteeOrderIdList) {
            this.guaranteeOrderIdList = guaranteeOrderIdList;
        }

        public String getOrderIdList() {
            return orderIdList;
        }

        public void setOrderIdList(String orderIdList) {
            this.orderIdList = orderIdList;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getBeginTime() {
            return beginTime;
        }

        public void setBeginTime(Integer beginTime) {
            this.beginTime = beginTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getStatusList() {
            return statusList;
        }

        public void setStatusList(String statusList) {
            this.statusList = statusList;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListProductInfo {
        /**
         * 商品小图
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
        /**
         * 商品名称
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品价格
         */
        @JsonProperty("real_price")
        private Integer realPrice;
        /**
         * 商品件数
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 商品详情
         */
        @JsonProperty("detail")
        private String detail;

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getRealPrice() {
            return realPrice;
        }

        public void setRealPrice(Integer realPrice) {
            this.realPrice = realPrice;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPayInfo {
        /**
         * 交易单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPresentInfo {
        /**
         * 礼物单号
         */
        @JsonProperty("present_order_id")
        private Integer presentOrderId;
        /**
         * 收礼时间
         */
        @JsonProperty("accept_present_time")
        private Integer acceptPresentTime;
        /**
         * 送礼者微信昵称
         */
        @JsonProperty("giver_nickname")
        private String giverNickname;

        public Integer getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(Integer presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public Integer getAcceptPresentTime() {
            return acceptPresentTime;
        }

        public void setAcceptPresentTime(Integer acceptPresentTime) {
            this.acceptPresentTime = acceptPresentTime;
        }

        public String getGiverNickname() {
            return giverNickname;
        }

        public void setGiverNickname(String giverNickname) {
            this.giverNickname = giverNickname;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfo {
        /**
         * 鉴定费用
         */
        @JsonProperty("identify_fee")
        private Integer identifyFee;
        /**
         * 商品费用
         */
        @JsonProperty("product_fee")
        private Integer productFee;
        /**
         * 预计赔付
         */
        @JsonProperty("total_pay_fee")
        private Integer totalPayFee;
        /**
         * 鉴定凭证列表（旧字段，推荐使用  INLINECODE_8 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("identify_proof_pic_list")
        private List<String> identifyProofPicList;
        /**
         * 费用凭证列表（旧字段，推荐使用  INLINECODE_9 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("fee_proof_pic_list")
        private List<String> feeProofPicList;
        /**
         * 申请原因，1-假一赔四假冒注册商标，2-假一赔四假冒材质成分
         */
        @JsonProperty("apply_reason")
        private Integer applyReason;
        /**
         * 最终赔付金额
         */
        @JsonProperty("acctual_pay")
        private Integer acctualPay;
        /**
         * 鉴定凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_identify_proof_pic_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicList> newIdentifyProofPicList;
        /**
         * 费用凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_fee_proof_pic_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicList> newFeeProofPicList;

        public Integer getIdentifyFee() {
            return identifyFee;
        }

        public void setIdentifyFee(Integer identifyFee) {
            this.identifyFee = identifyFee;
        }

        public Integer getProductFee() {
            return productFee;
        }

        public void setProductFee(Integer productFee) {
            this.productFee = productFee;
        }

        public Integer getTotalPayFee() {
            return totalPayFee;
        }

        public void setTotalPayFee(Integer totalPayFee) {
            this.totalPayFee = totalPayFee;
        }

        public List<String> getIdentifyProofPicList() {
            return identifyProofPicList;
        }

        public void setIdentifyProofPicList(List<String> identifyProofPicList) {
            this.identifyProofPicList = identifyProofPicList;
        }

        public List<String> getFeeProofPicList() {
            return feeProofPicList;
        }

        public void setFeeProofPicList(List<String> feeProofPicList) {
            this.feeProofPicList = feeProofPicList;
        }

        public Integer getApplyReason() {
            return applyReason;
        }

        public void setApplyReason(Integer applyReason) {
            this.applyReason = applyReason;
        }

        public Integer getAcctualPay() {
            return acctualPay;
        }

        public void setAcctualPay(Integer acctualPay) {
            this.acctualPay = acctualPay;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicList> getNewIdentifyProofPicList() {
            return newIdentifyProofPicList;
        }

        public void setNewIdentifyProofPicList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewIdentifyProofPicList> newIdentifyProofPicList) {
            this.newIdentifyProofPicList = newIdentifyProofPicList;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicList> getNewFeeProofPicList() {
            return newFeeProofPicList;
        }

        public void setNewFeeProofPicList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfoNewFeeProofPicList> newFeeProofPicList) {
            this.newFeeProofPicList = newFeeProofPicList;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListPicture picture) {
            this.picture = picture;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicList {
        /**
         * 凭证类型，1-坏损商品图；2-全部商品图；3-包裹图
         */
        @JsonProperty("title")
        private Integer title;
        /**
         * 该类型下的凭证列表（旧字段，推荐使用  INLINECODE_19 ）。C2
         * C 存储的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 该类型下的凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_media_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaList> newMediaList;

        public Integer getTitle() {
            return title;
        }

        public void setTitle(Integer title) {
            this.title = title;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaList> getNewMediaList() {
            return newMediaList;
        }

        public void setNewMediaList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicListNewMediaList> newMediaList) {
            this.newMediaList = newMediaList;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListPicture picture) {
            this.picture = picture;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfo {
        /**
         * 损坏程度
         */
        @JsonProperty("bad_level")
        private Integer badLevel;
        /**
         * 损坏凭证文字
         */
        @JsonProperty("content")
        private String content;
        /**
         * 损坏凭证图片列表（旧字段，推荐使用  INLINECODE_17 ）。C2C
         * 存储的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 赔付金额，含运费
         */
        @JsonProperty("pay_fee")
        private Integer payFee;
        /**
         * 商家协商损坏程度
         */
        @JsonProperty("merchant_modify_level")
        private Integer merchantModifyLevel;
        /**
         * 商家备注
         */
        @JsonProperty("merchant_remark")
        private String merchantRemark;
        /**
         * 平台调整损坏程度
         */
        @JsonProperty("platform_modify_level")
        private Integer platformModifyLevel;
        /**
         * 退款类型，1-仅退款，2-退货退款，3-换货
         */
        @JsonProperty("refund_type")
        private Integer refundType;
        /**
         * 是否收到货，1-未收到货，2-收到货
         */
        @JsonProperty("receive_product")
        private Integer receiveProduct;
        /**
         * 退款原因
         */
        @JsonProperty("refund_reason")
        private Integer refundReason;
        /**
         * 退款原因文案
         */
        @JsonProperty("refund_reason_text")
        private String refundReasonText;
        /**
         * 凭证多媒体列表，按类型分组
         */
        @JsonProperty("title_pic_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicList> titlePicList;
        /**
         * 损坏凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_pic_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicList> newPicList;

        public Integer getBadLevel() {
            return badLevel;
        }

        public void setBadLevel(Integer badLevel) {
            this.badLevel = badLevel;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public Integer getPayFee() {
            return payFee;
        }

        public void setPayFee(Integer payFee) {
            this.payFee = payFee;
        }

        public Integer getMerchantModifyLevel() {
            return merchantModifyLevel;
        }

        public void setMerchantModifyLevel(Integer merchantModifyLevel) {
            this.merchantModifyLevel = merchantModifyLevel;
        }

        public String getMerchantRemark() {
            return merchantRemark;
        }

        public void setMerchantRemark(String merchantRemark) {
            this.merchantRemark = merchantRemark;
        }

        public Integer getPlatformModifyLevel() {
            return platformModifyLevel;
        }

        public void setPlatformModifyLevel(Integer platformModifyLevel) {
            this.platformModifyLevel = platformModifyLevel;
        }

        public Integer getRefundType() {
            return refundType;
        }

        public void setRefundType(Integer refundType) {
            this.refundType = refundType;
        }

        public Integer getReceiveProduct() {
            return receiveProduct;
        }

        public void setReceiveProduct(Integer receiveProduct) {
            this.receiveProduct = receiveProduct;
        }

        public Integer getRefundReason() {
            return refundReason;
        }

        public void setRefundReason(Integer refundReason) {
            this.refundReason = refundReason;
        }

        public String getRefundReasonText() {
            return refundReasonText;
        }

        public void setRefundReasonText(String refundReasonText) {
            this.refundReasonText = refundReasonText;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicList> getTitlePicList() {
            return titlePicList;
        }

        public void setTitlePicList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoTitlePicList> titlePicList) {
            this.titlePicList = titlePicList;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicList> getNewPicList() {
            return newPicList;
        }

        public void setNewPicList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfoNewPicList> newPicList) {
            this.newPicList = newPicList;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListPicture {
        /**
         * 图片临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListVideo {
        /**
         * 视频临时访问 URL
         */
        @JsonProperty("ticket_url")
        private String ticketUrl;

        public String getTicketUrl() {
            return ticketUrl;
        }

        public void setTicketUrl(String ticketUrl) {
            this.ticketUrl = ticketUrl;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaList {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListVideo video;
        /**
         * 视频时长（秒），仅 type 为 2 且上传时填写了时长时有值
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListPicture picture) {
            this.picture = picture;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaListVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryList {
        /**
         * 协商历史事件类型
         */
        @JsonProperty("event")
        private Integer event;
        /**
         * 事件发生时间戳
         */
        @JsonProperty("time")
        private Integer time;
        /**
         * 相关文字内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 客服名称
         */
        @JsonProperty("kf_name")
        private String kfName;
        /**
         * 相关凭证列表（旧字段，推荐使用  INLINECODE_27 ）。C2C 存储
         * 的多媒体不在此字段返回
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * 相关凭证多媒体列表，包含图片和视频，推荐使用
         */
        @JsonProperty("new_media_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaList> newMediaList;

        public Integer getEvent() {
            return event;
        }

        public void setEvent(Integer event) {
            this.event = event;
        }

        public Integer getTime() {
            return time;
        }

        public void setTime(Integer time) {
            this.time = time;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getKfName() {
            return kfName;
        }

        public void setKfName(String kfName) {
            this.kfName = kfName;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaList> getNewMediaList() {
            return newMediaList;
        }

        public void setNewMediaList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryListNewMediaList> newMediaList) {
            this.newMediaList = newMediaList;
        }
    }

    class WeChatSearchguaranteeorderRespGuaranteeOrderList {
        /**
         * 保障单号
         */
        @JsonProperty("guarantee_order_id")
        private Integer guaranteeOrderId;
        /**
         * 保障单类型 1-假一赔四 2-坏损包退
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 保障单当前状态
         */
        @JsonProperty("status")
        private String status;
        /**
         * 保障单创建时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 保障单更新时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 申请原因
         */
        @JsonProperty("apply_reason")
        private String applyReason;
        /**
         * 商品信息
         */
        @JsonProperty("product_info")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListProductInfo> productInfo;
        /**
         * 保障单过期时间
         */
        @JsonProperty("expire_time")
        private Integer expireTime;
        /**
         * 买家身份标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 买家在开放平台的唯一标识符，若当前微信小店已绑定到微信开放
         * 平台账号下会返回，详见UnionID 机制说明
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 退款金额（分）
         */
        @JsonProperty("pay_amount")
        private Integer payAmount;
        /**
         * 商家拒绝原因
         */
        @JsonProperty("merchant_refuse_reason")
        private String merchantRefuseReason;
        /**
         * 订单支付信息
         */
        @JsonProperty("order_pay_info")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPayInfo orderPayInfo;
        /**
         * 保障单完成时间
         */
        @JsonProperty("complete_time")
        private Integer completeTime;
        /**
         * 申请原因
         */
        @JsonProperty("apply_reason_type")
        private Integer applyReasonType;
        /**
         * 送礼信息
         */
        @JsonProperty("order_present_info")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPresentInfo orderPresentInfo;
        /**
         * 发起保障的订单类型；0-普通订单，10-礼物订单
         */
        @JsonProperty("order_type")
        private Integer orderType;
        /**
         * 假一赔四保障单详情
         */
        @JsonProperty("fake_one_pay_four_info")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfo fakeOnePayFourInfo;
        /**
         * 坏损包退保障单详情
         */
        @JsonProperty("bad_pay_info")
        private WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfo badPayInfo;
        /**
         * 小程序会员已经优惠金额，单位分
         */
        @JsonProperty("wxa_vip_discounted_price")
        private Integer wxaVipDiscountedPrice;
        /**
         * 协商历史
         */
        @JsonProperty("history_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryList> historyList;

        public Integer getGuaranteeOrderId() {
            return guaranteeOrderId;
        }

        public void setGuaranteeOrderId(Integer guaranteeOrderId) {
            this.guaranteeOrderId = guaranteeOrderId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public String getApplyReason() {
            return applyReason;
        }

        public void setApplyReason(String applyReason) {
            this.applyReason = applyReason;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListProductInfo> getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(List<WeChatSearchguaranteeorderRespGuaranteeOrderListProductInfo> productInfo) {
            this.productInfo = productInfo;
        }

        public Integer getExpireTime() {
            return expireTime;
        }

        public void setExpireTime(Integer expireTime) {
            this.expireTime = expireTime;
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

        public Integer getPayAmount() {
            return payAmount;
        }

        public void setPayAmount(Integer payAmount) {
            this.payAmount = payAmount;
        }

        public String getMerchantRefuseReason() {
            return merchantRefuseReason;
        }

        public void setMerchantRefuseReason(String merchantRefuseReason) {
            this.merchantRefuseReason = merchantRefuseReason;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPayInfo getOrderPayInfo() {
            return orderPayInfo;
        }

        public void setOrderPayInfo(WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPayInfo orderPayInfo) {
            this.orderPayInfo = orderPayInfo;
        }

        public Integer getCompleteTime() {
            return completeTime;
        }

        public void setCompleteTime(Integer completeTime) {
            this.completeTime = completeTime;
        }

        public Integer getApplyReasonType() {
            return applyReasonType;
        }

        public void setApplyReasonType(Integer applyReasonType) {
            this.applyReasonType = applyReasonType;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPresentInfo getOrderPresentInfo() {
            return orderPresentInfo;
        }

        public void setOrderPresentInfo(WeChatSearchguaranteeorderRespGuaranteeOrderListOrderPresentInfo orderPresentInfo) {
            this.orderPresentInfo = orderPresentInfo;
        }

        public Integer getOrderType() {
            return orderType;
        }

        public void setOrderType(Integer orderType) {
            this.orderType = orderType;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfo getFakeOnePayFourInfo() {
            return fakeOnePayFourInfo;
        }

        public void setFakeOnePayFourInfo(WeChatSearchguaranteeorderRespGuaranteeOrderListFakeOnePayFourInfo fakeOnePayFourInfo) {
            this.fakeOnePayFourInfo = fakeOnePayFourInfo;
        }

        public WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfo getBadPayInfo() {
            return badPayInfo;
        }

        public void setBadPayInfo(WeChatSearchguaranteeorderRespGuaranteeOrderListBadPayInfo badPayInfo) {
            this.badPayInfo = badPayInfo;
        }

        public Integer getWxaVipDiscountedPrice() {
            return wxaVipDiscountedPrice;
        }

        public void setWxaVipDiscountedPrice(Integer wxaVipDiscountedPrice) {
            this.wxaVipDiscountedPrice = wxaVipDiscountedPrice;
        }

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryList> getHistoryList() {
            return historyList;
        }

        public void setHistoryList(List<WeChatSearchguaranteeorderRespGuaranteeOrderListHistoryList> historyList) {
            this.historyList = historyList;
        }
    }

    class WeChatSearchguaranteeorderResp extends WeChatBaseResp {
        /**
         * 保障单详情列表
         */
        @JsonProperty("guarantee_order_list")
        private List<WeChatSearchguaranteeorderRespGuaranteeOrderList> guaranteeOrderList;
        /**
         * 保障单列表总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatSearchguaranteeorderRespGuaranteeOrderList> getGuaranteeOrderList() {
            return guaranteeOrderList;
        }

        public void setGuaranteeOrderList(List<WeChatSearchguaranteeorderRespGuaranteeOrderList> guaranteeOrderList) {
            this.guaranteeOrderList = guaranteeOrderList;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }
}
