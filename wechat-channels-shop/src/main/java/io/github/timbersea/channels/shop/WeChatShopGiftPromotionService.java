package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 买赠活动接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopGiftPromotionService {

    /**
     * 创建赠品活动
     * 接口英文名：addgiftactivity
     * 可通过该接口添加买赠活动 a可通过该接口创建赠品活动，支持买赠（主品加赠）与满赠（满足门槛后赠送）两种玩法。
     */
    @POST("channels/ec/product/activity/add")
    WeChatAddgiftactivityResp addgiftactivity(
            @Body WeChatAddgiftactivityReq req);

    /**
     * 删除赠品活动
     * 接口英文名：deleteGiftActivity
     * 可通过该接口删除买赠或者满赠活动
     */
    @POST("channels/ec/product/activity/del")
    WeChatDeleteGiftActivityResp deleteGiftActivity(
            @Body WeChatDeleteGiftActivityReq req);

    /**
     * 停止赠品活动
     * 接口英文名：stopgiftactivity
     * 可通过该接口停止买赠或满赠活动
     */
    @POST("channels/ec/product/activity/stop")
    WeChatStopgiftactivityResp stopgiftactivity(
            @Body WeChatStopgiftactivityReq req);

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

    class WeChatAddgiftactivityReqDetailReceiveLimit {
        /**
         * 是否限领
         */
        @JsonProperty("is_limited")
        private Boolean isLimited;
        /**
         * 限领套数
         */
        @JsonProperty("limit_num")
        private Integer limitNum;

        public Boolean getIsLimited() {
            return isLimited;
        }

        public void setIsLimited(Boolean isLimited) {
            this.isLimited = isLimited;
        }

        public Integer getLimitNum() {
            return limitNum;
        }

        public void setLimitNum(Integer limitNum) {
            this.limitNum = limitNum;
        }
    }

    class WeChatAddgiftactivityReqDetailMainProducts {
        /**
         * 买赠活动的主品 id
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatAddgiftactivityReqDetailGiftSetGiftItems {
        /**
         * 单套赠品内的赠品 id
         */
        @JsonProperty("gift_id")
        private Integer giftId;
        /**
         * 单套赠品内的赠品件数
         */
        @JsonProperty("give_num")
        private Integer giveNum;

        public Integer getGiftId() {
            return giftId;
        }

        public void setGiftId(Integer giftId) {
            this.giftId = giftId;
        }

        public Integer getGiveNum() {
            return giveNum;
        }

        public void setGiveNum(Integer giveNum) {
            this.giveNum = giveNum;
        }
    }

    class WeChatAddgiftactivityReqDetailGiftSet {
        /**
         * 买赠活动的赠品总套数
         */
        @JsonProperty("gift_set_num")
        private Integer giftSetNum;
        /**
         * 单套赠品内的赠品
         */
        @JsonProperty("gift_items")
        private List<WeChatAddgiftactivityReqDetailGiftSetGiftItems> giftItems;

        public Integer getGiftSetNum() {
            return giftSetNum;
        }

        public void setGiftSetNum(Integer giftSetNum) {
            this.giftSetNum = giftSetNum;
        }

        public List<WeChatAddgiftactivityReqDetailGiftSetGiftItems> getGiftItems() {
            return giftItems;
        }

        public void setGiftItems(List<WeChatAddgiftactivityReqDetailGiftSetGiftItems> giftItems) {
            this.giftItems = giftItems;
        }
    }

    class WeChatAddgiftactivityReqDetail {
        /**
         * 买赠活动生效场景。0=全场景展示，1=仅直播间展示。当前 Open
         * API 仅支持传 0（全场景），传 1 可能无法生效
         */
        @JsonProperty("show_scene")
        private Integer showScene;
        /**
         * 限领规则。赠品分享活动（activity_type=1）时建议传入；赠品
         * 独享/满赠门槛活动可不传或传空对象
         * 非必填
         */
        @JsonProperty("receive_limit")
        private WeChatAddgiftactivityReqDetailReceiveLimit receiveLimit;
        /**
         * 买赠活动主商品列表，至少 1 个、最多 1000 个
         */
        @JsonProperty("main_products")
        private List<WeChatAddgiftactivityReqDetailMainProducts> mainProducts;
        /**
         * 赠品详情，至少包含 1 个赠品；赠品分享活动（activity_type=1
         * ）时只能配置 1 种赠品
         */
        @JsonProperty("gift_set")
        private WeChatAddgiftactivityReqDetailGiftSet giftSet;
        /**
         * 活动类型。0=赠品独享（默认），1=赠品分享，2=满赠门槛。不传
         * 时按 0 处理
         * 非必填
         */
        @JsonProperty("activity_type")
        private Integer activityType;
        /**
         * 满赠门槛类型，activity_type=2 时必填。1=满金额，2=满件数
         * 非必填
         */
        @JsonProperty("threshold_type")
        private Integer thresholdType;
        /**
         * 满赠门槛金额，单位：分。threshold_type=1 时必填；须为 100
         * 的整数倍（即整元），大于 0 且不超过 10000000（10 万元）
         * 非必填
         */
        @JsonProperty("threshold_money")
        private Integer thresholdMoney;
        /**
         * 满赠门槛件数。threshold_type=2 时必填；须大于 1 且不超过 1
         * 000
         * 非必填
         */
        @JsonProperty("threshold_product_num")
        private Integer thresholdProductNum;

        public Integer getShowScene() {
            return showScene;
        }

        public void setShowScene(Integer showScene) {
            this.showScene = showScene;
        }

        public WeChatAddgiftactivityReqDetailReceiveLimit getReceiveLimit() {
            return receiveLimit;
        }

        public void setReceiveLimit(WeChatAddgiftactivityReqDetailReceiveLimit receiveLimit) {
            this.receiveLimit = receiveLimit;
        }

        public List<WeChatAddgiftactivityReqDetailMainProducts> getMainProducts() {
            return mainProducts;
        }

        public void setMainProducts(List<WeChatAddgiftactivityReqDetailMainProducts> mainProducts) {
            this.mainProducts = mainProducts;
        }

        public WeChatAddgiftactivityReqDetailGiftSet getGiftSet() {
            return giftSet;
        }

        public void setGiftSet(WeChatAddgiftactivityReqDetailGiftSet giftSet) {
            this.giftSet = giftSet;
        }

        public Integer getActivityType() {
            return activityType;
        }

        public void setActivityType(Integer activityType) {
            this.activityType = activityType;
        }

        public Integer getThresholdType() {
            return thresholdType;
        }

        public void setThresholdType(Integer thresholdType) {
            this.thresholdType = thresholdType;
        }

        public Integer getThresholdMoney() {
            return thresholdMoney;
        }

        public void setThresholdMoney(Integer thresholdMoney) {
            this.thresholdMoney = thresholdMoney;
        }

        public Integer getThresholdProductNum() {
            return thresholdProductNum;
        }

        public void setThresholdProductNum(Integer thresholdProductNum) {
            this.thresholdProductNum = thresholdProductNum;
        }
    }

    class WeChatAddgiftactivityReq {
        /**
         * 买赠活动 id ，如果不填，则自动生成
         * 非必填
         */
        @JsonProperty("activity_id")
        private Integer activityId;
        /**
         * 买赠活动标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 买赠活动开始时间(秒级时间戳)，只能取大于等于当前时间的值，
         * 且距离当前时间不得超过 30 天
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 买赠活动结束时间(秒级时间戳)，必须大于当前时间以及 start_t
         * ime ，且活动持续时间(end_time-start_time)需大于等于 10 分
         * 钟，小于等于 30 天
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 活动详情
         */
        @JsonProperty("detail")
        private WeChatAddgiftactivityReqDetail detail;

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getStartTime() {
            return startTime;
        }

        public void setStartTime(Integer startTime) {
            this.startTime = startTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public WeChatAddgiftactivityReqDetail getDetail() {
            return detail;
        }

        public void setDetail(WeChatAddgiftactivityReqDetail detail) {
            this.detail = detail;
        }
    }

    class WeChatAddgiftactivityResp extends WeChatBaseResp {
        /**
         * 买赠活动 ID ，创建成功后返回
         */
        @JsonProperty("activity_id")
        private String activityId;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }
    }

    class WeChatDeleteGiftActivityReq {
        /**
         * 买赠活动 ID
         */
        @JsonProperty("activity_id")
        private Integer activityId;

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }
    }

    class WeChatDeleteGiftActivityResp extends WeChatBaseResp {
    }

    class WeChatStopgiftactivityReq {
        /**
         * 买赠活动 ID
         */
        @JsonProperty("activity_id")
        private String activityId;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }
    }

    class WeChatStopgiftactivityResp extends WeChatBaseResp {
    }
}
