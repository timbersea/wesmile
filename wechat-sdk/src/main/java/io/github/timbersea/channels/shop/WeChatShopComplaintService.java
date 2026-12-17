package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 客诉工单接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopComplaintService {

    /**
     * 查询工单分类配置
     * 接口英文名：GetTicketClassConfig
     * 获取商家工单的问题分类及对应的处理选项配置，商家可据此了解平台支持的工单类型及处理方式。
     */
    @POST("channels/ec/platformkf/getticketclassconfig")
    WeChatGetTicketClassConfigResp getTicketClassConfig();

    /**
     * 获取商家工单列表
     * 接口英文名：GetMchTicketList
     * 分页查询商家名下的工单列表，支持按工单状态、分类、时间范围等条件过滤。
     */
    @POST("channels/ec/platformkf/getmchticketlist")
    WeChatGetMchTicketListResp getMchTicketList(
            @Body WeChatGetMchTicketListReq req);

    /**
     * 查询工单详情
     * 接口英文名：GetMchTicketDetail
     * -
     */
    @POST("channels/ec/platformkf/getmchticketdetail")
    WeChatGetMchTicketDetailResp getMchTicketDetail(
            @Body WeChatGetMchTicketDetailReq req);

    /**
     * 商户处理商家工单
     * 接口英文名：OperateMchTicket
     * 商户对指定工单进行处理，通过选择回复选项、填写说明、上传凭证等方式对工单做出响应。
     */
    @POST("channels/ec/platformkf/operatemchticket")
    WeChatOperateMchTicketResp operateMchTicket(
            @Body WeChatOperateMchTicketReq req);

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

    class WeChatGetTicketClassConfigRespMchReplyOptionsConfListOptionList {
        /**
         * 工单回复选项
         */
        @JsonProperty("option_id")
        private Integer optionId;
        /**
         * 工单回复名称
         */
        @JsonProperty("option_name")
        private String optionName;
        /**
         * 补充说明是否必填
         */
        @JsonProperty("is_must_description")
        private Boolean isMustDescription;
        /**
         * 图片/视频凭证是否必填
         */
        @JsonProperty("is_must_urls")
        private Boolean isMustUrls;
        /**
         * 协商时间是否必填
         */
        @JsonProperty("is_must_confer_time")
        private Boolean isMustConferTime;

        public Integer getOptionId() {
            return optionId;
        }

        public void setOptionId(Integer optionId) {
            this.optionId = optionId;
        }

        public String getOptionName() {
            return optionName;
        }

        public void setOptionName(String optionName) {
            this.optionName = optionName;
        }

        public Boolean getIsMustDescription() {
            return isMustDescription;
        }

        public void setIsMustDescription(Boolean isMustDescription) {
            this.isMustDescription = isMustDescription;
        }

        public Boolean getIsMustUrls() {
            return isMustUrls;
        }

        public void setIsMustUrls(Boolean isMustUrls) {
            this.isMustUrls = isMustUrls;
        }

        public Boolean getIsMustConferTime() {
            return isMustConferTime;
        }

        public void setIsMustConferTime(Boolean isMustConferTime) {
            this.isMustConferTime = isMustConferTime;
        }
    }

    class WeChatGetTicketClassConfigRespMchReplyOptionsConfList {
        /**
         * 工单分类类型（目前只开放催发货一种类型）
         */
        @JsonProperty("ticket_class_type")
        private Integer ticketClassType;
        /**
         * 工单分类名称
         */
        @JsonProperty("ticket_class_name")
        private String ticketClassName;
        /**
         * 可选回复配置
         */
        @JsonProperty("option_list")
        private List<WeChatGetTicketClassConfigRespMchReplyOptionsConfListOptionList> optionList;

        public Integer getTicketClassType() {
            return ticketClassType;
        }

        public void setTicketClassType(Integer ticketClassType) {
            this.ticketClassType = ticketClassType;
        }

        public String getTicketClassName() {
            return ticketClassName;
        }

        public void setTicketClassName(String ticketClassName) {
            this.ticketClassName = ticketClassName;
        }

        public List<WeChatGetTicketClassConfigRespMchReplyOptionsConfListOptionList> getOptionList() {
            return optionList;
        }

        public void setOptionList(List<WeChatGetTicketClassConfigRespMchReplyOptionsConfListOptionList> optionList) {
            this.optionList = optionList;
        }
    }

    class WeChatGetTicketClassConfigRespMchReplyOptions {
        /**
         * 分类配置列表
         */
        @JsonProperty("conf_list")
        private List<WeChatGetTicketClassConfigRespMchReplyOptionsConfList> confList;

        public List<WeChatGetTicketClassConfigRespMchReplyOptionsConfList> getConfList() {
            return confList;
        }

        public void setConfList(List<WeChatGetTicketClassConfigRespMchReplyOptionsConfList> confList) {
            this.confList = confList;
        }
    }

    class WeChatGetTicketClassConfigResp extends WeChatBaseResp {
        /**
         * 商家回复选项配置
         */
        @JsonProperty("mch_reply_options")
        private WeChatGetTicketClassConfigRespMchReplyOptions mchReplyOptions;

        public WeChatGetTicketClassConfigRespMchReplyOptions getMchReplyOptions() {
            return mchReplyOptions;
        }

        public void setMchReplyOptions(WeChatGetTicketClassConfigRespMchReplyOptions mchReplyOptions) {
            this.mchReplyOptions = mchReplyOptions;
        }
    }

    class WeChatGetMchTicketListReq {
        /**
         * 工单状态（1：待商家处理，2：待平台处理，3：已完结），不传
         * 则返回所有状态
         * 非必填
         */
        @JsonProperty("ticket_state")
        private Integer ticketState;
        /**
         * 工单类型 (当前仅支持「9:催发货」)
         * 非必填
         */
        @JsonProperty("ticket_class_type")
        private Integer ticketClassType;
        /**
         * 工单id、订单id，任意其一
         * 非必填
         */
        @JsonProperty("search_ticket_id")
        private String searchTicketId;
        /**
         * 查询起始时间（Unix 时间戳，秒）-工单的创建时间
         * 非必填
         */
        @JsonProperty("search_start_time")
        private Integer searchStartTime;
        /**
         * 查询结束时间（Unix 时间戳，秒）-工单的创建时间
         * 非必填
         */
        @JsonProperty("search_end_time")
        private Integer searchEndTime;
        /**
         * 排序方式（1：按创建时间排序，2：按工单截止时间升序）。默认
         * 按创建时间降序
         * 非必填
         */
        @JsonProperty("sort_order_type")
        private Integer sortOrderType;
        /**
         * 每页数量，默认 10，最大建议不超过 50
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 分页起始偏移量，从 0 开始
         * 非必填
         */
        @JsonProperty("start")
        private Integer start;

        public Integer getTicketState() {
            return ticketState;
        }

        public void setTicketState(Integer ticketState) {
            this.ticketState = ticketState;
        }

        public Integer getTicketClassType() {
            return ticketClassType;
        }

        public void setTicketClassType(Integer ticketClassType) {
            this.ticketClassType = ticketClassType;
        }

        public String getSearchTicketId() {
            return searchTicketId;
        }

        public void setSearchTicketId(String searchTicketId) {
            this.searchTicketId = searchTicketId;
        }

        public Integer getSearchStartTime() {
            return searchStartTime;
        }

        public void setSearchStartTime(Integer searchStartTime) {
            this.searchStartTime = searchStartTime;
        }

        public Integer getSearchEndTime() {
            return searchEndTime;
        }

        public void setSearchEndTime(Integer searchEndTime) {
            this.searchEndTime = searchEndTime;
        }

        public Integer getSortOrderType() {
            return sortOrderType;
        }

        public void setSortOrderType(Integer sortOrderType) {
            this.sortOrderType = sortOrderType;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getStart() {
            return start;
        }

        public void setStart(Integer start) {
            this.start = start;
        }
    }

    class WeChatGetMchTicketListRespTicketItemListOrderInfoGoodsList {
        /**
         * 商品名称
         */
        @JsonProperty("good_name")
        private String goodName;
        /**
         * 商品数量
         */
        @JsonProperty("good_count")
        private Integer goodCount;
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品 SKU ID
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商品缩略图 URL
         */
        @JsonProperty("thumb_img")
        private String thumbImg;

        public String getGoodName() {
            return goodName;
        }

        public void setGoodName(String goodName) {
            this.goodName = goodName;
        }

        public Integer getGoodCount() {
            return goodCount;
        }

        public void setGoodCount(Integer goodCount) {
            this.goodCount = goodCount;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
        }
    }

    class WeChatGetMchTicketListRespTicketItemListOrderInfo {
        /**
         * 小店订单 ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 实付款，单位：分
         */
        @JsonProperty("actual_price")
        private Integer actualPrice;
        /**
         * 商品列表
         */
        @JsonProperty("goods_list")
        private List<WeChatGetMchTicketListRespTicketItemListOrderInfoGoodsList> goodsList;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Integer getActualPrice() {
            return actualPrice;
        }

        public void setActualPrice(Integer actualPrice) {
            this.actualPrice = actualPrice;
        }

        public List<WeChatGetMchTicketListRespTicketItemListOrderInfoGoodsList> getGoodsList() {
            return goodsList;
        }

        public void setGoodsList(List<WeChatGetMchTicketListRespTicketItemListOrderInfoGoodsList> goodsList) {
            this.goodsList = goodsList;
        }
    }

    class WeChatGetMchTicketListRespTicketItemListUserInfo {
        /**
         * 用户问题描述
         */
        @JsonProperty("description")
        private String description;

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    class WeChatGetMchTicketListRespTicketItemListMerchantOperate {
        /**
         * 商家回复选项 ID，对应 OptionSet 中的 option_id
         */
        @JsonProperty("merchant_reply")
        private Integer merchantReply;
        /**
         * 商家补充说明
         */
        @JsonProperty("description")
        private String description;
        /**
         * 商家与用户协商的时间（Unix 时间戳，秒）
         */
        @JsonProperty("confer_time")
        private Integer conferTime;

        public Integer getMerchantReply() {
            return merchantReply;
        }

        public void setMerchantReply(Integer merchantReply) {
            this.merchantReply = merchantReply;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Integer getConferTime() {
            return conferTime;
        }

        public void setConferTime(Integer conferTime) {
            this.conferTime = conferTime;
        }
    }

    class WeChatGetMchTicketListRespTicketItemListPlatformOperate {
        /**
         * 平台审核结果（1：审核通过，协商一致支持用户，2：审核不通过
         * ，默认判支持用户，3：平台介入处理，判支持商家，4：平台接入
         * 处理，判支持用户，5：平台关闭工单）
         */
        @JsonProperty("audit_result")
        private Integer auditResult;
        /**
         * 对商家的说明（审核不通过原因）
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 用户是否认可
         */
        @JsonProperty("is_agree")
        private Integer isAgree;
        /**
         * 回复用户话术
         */
        @JsonProperty("reply_description")
        private String replyDescription;
        /**
         * 平台答复时间（Unix 时间戳，秒）
         */
        @JsonProperty("platform_reply_time")
        private Integer platformReplyTime;

        public Integer getAuditResult() {
            return auditResult;
        }

        public void setAuditResult(Integer auditResult) {
            this.auditResult = auditResult;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public Integer getIsAgree() {
            return isAgree;
        }

        public void setIsAgree(Integer isAgree) {
            this.isAgree = isAgree;
        }

        public String getReplyDescription() {
            return replyDescription;
        }

        public void setReplyDescription(String replyDescription) {
            this.replyDescription = replyDescription;
        }

        public Integer getPlatformReplyTime() {
            return platformReplyTime;
        }

        public void setPlatformReplyTime(Integer platformReplyTime) {
            this.platformReplyTime = platformReplyTime;
        }
    }

    class WeChatGetMchTicketListRespTicketItemList {
        /**
         * 商家工单 ID
         */
        @JsonProperty("ticket_id")
        private String ticketId;
        /**
         * 工单分类类型（当前仅支持「9:催发货」）
         */
        @JsonProperty("ticket_class_type")
        private Integer ticketClassType;
        /**
         * 工单状态(（1：待商家处理，2：待平台处理，3：已完结）)
         */
        @JsonProperty("ticket_state")
        private Integer ticketState;
        /**
         * 工单开始时间（Unix 时间戳，秒）
         */
        @JsonProperty("ticket_begin_time")
        private Integer ticketBeginTime;
        /**
         * 工单处理截止时间（Unix 时间戳，秒)
         */
        @JsonProperty("ticket_deal_end_time")
        private Integer ticketDealEndTime;
        /**
         * 商户处理时间（Unix 时间戳，秒）
         */
        @JsonProperty("merchant_operate_time")
        private Integer merchantOperateTime;
        /**
         * 平台处理时间（Unix 时间戳，秒）
         */
        @JsonProperty("platform_operate_time")
        private Integer platformOperateTime;
        /**
         * 工单问题描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 关联订单 ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 关联售后 ID
         */
        @JsonProperty("aftersale_id")
        private String aftersaleId;
        /**
         * 平台审核结果（1：审核通过，协商一致支持用户，2：审核不通过
         * ，默认判支持用户，3：平台介入处理，判支持商家，4：平台接入
         * 处理，判支持用户，5：平台关闭工单）
         */
        @JsonProperty("platform_review_result")
        private Integer platformReviewResult;
        /**
         * 订单信息，见 OrderInfo 结构
         */
        @JsonProperty("order_info")
        private WeChatGetMchTicketListRespTicketItemListOrderInfo orderInfo;
        /**
         * 用户信息，见 UserInfo 结构
         */
        @JsonProperty("user_info")
        private WeChatGetMchTicketListRespTicketItemListUserInfo userInfo;
        /**
         * 商户处理记录，见 MerchantOperate 结构
         */
        @JsonProperty("merchant_operate")
        private WeChatGetMchTicketListRespTicketItemListMerchantOperate merchantOperate;
        /**
         * 平台处理记录，见 PlatformOperate 结构
         */
        @JsonProperty("platform_operate")
        private WeChatGetMchTicketListRespTicketItemListPlatformOperate platformOperate;
        /**
         * 创建时间（Unix 时间戳，秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间（Unix 时间戳，秒）
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getTicketId() {
            return ticketId;
        }

        public void setTicketId(String ticketId) {
            this.ticketId = ticketId;
        }

        public Integer getTicketClassType() {
            return ticketClassType;
        }

        public void setTicketClassType(Integer ticketClassType) {
            this.ticketClassType = ticketClassType;
        }

        public Integer getTicketState() {
            return ticketState;
        }

        public void setTicketState(Integer ticketState) {
            this.ticketState = ticketState;
        }

        public Integer getTicketBeginTime() {
            return ticketBeginTime;
        }

        public void setTicketBeginTime(Integer ticketBeginTime) {
            this.ticketBeginTime = ticketBeginTime;
        }

        public Integer getTicketDealEndTime() {
            return ticketDealEndTime;
        }

        public void setTicketDealEndTime(Integer ticketDealEndTime) {
            this.ticketDealEndTime = ticketDealEndTime;
        }

        public Integer getMerchantOperateTime() {
            return merchantOperateTime;
        }

        public void setMerchantOperateTime(Integer merchantOperateTime) {
            this.merchantOperateTime = merchantOperateTime;
        }

        public Integer getPlatformOperateTime() {
            return platformOperateTime;
        }

        public void setPlatformOperateTime(Integer platformOperateTime) {
            this.platformOperateTime = platformOperateTime;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getAftersaleId() {
            return aftersaleId;
        }

        public void setAftersaleId(String aftersaleId) {
            this.aftersaleId = aftersaleId;
        }

        public Integer getPlatformReviewResult() {
            return platformReviewResult;
        }

        public void setPlatformReviewResult(Integer platformReviewResult) {
            this.platformReviewResult = platformReviewResult;
        }

        public WeChatGetMchTicketListRespTicketItemListOrderInfo getOrderInfo() {
            return orderInfo;
        }

        public void setOrderInfo(WeChatGetMchTicketListRespTicketItemListOrderInfo orderInfo) {
            this.orderInfo = orderInfo;
        }

        public WeChatGetMchTicketListRespTicketItemListUserInfo getUserInfo() {
            return userInfo;
        }

        public void setUserInfo(WeChatGetMchTicketListRespTicketItemListUserInfo userInfo) {
            this.userInfo = userInfo;
        }

        public WeChatGetMchTicketListRespTicketItemListMerchantOperate getMerchantOperate() {
            return merchantOperate;
        }

        public void setMerchantOperate(WeChatGetMchTicketListRespTicketItemListMerchantOperate merchantOperate) {
            this.merchantOperate = merchantOperate;
        }

        public WeChatGetMchTicketListRespTicketItemListPlatformOperate getPlatformOperate() {
            return platformOperate;
        }

        public void setPlatformOperate(WeChatGetMchTicketListRespTicketItemListPlatformOperate platformOperate) {
            this.platformOperate = platformOperate;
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
    }

    class WeChatGetMchTicketListResp extends WeChatBaseResp {
        /**
         * 工单列表
         */
        @JsonProperty("ticket_item_list")
        private List<WeChatGetMchTicketListRespTicketItemList> ticketItemList;
        /**
         * 工单总数
         */
        @JsonProperty("total")
        private Integer total;

        public List<WeChatGetMchTicketListRespTicketItemList> getTicketItemList() {
            return ticketItemList;
        }

        public void setTicketItemList(List<WeChatGetMchTicketListRespTicketItemList> ticketItemList) {
            this.ticketItemList = ticketItemList;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }
    }

    class WeChatGetMchTicketDetailReq {
        /**
         * 工单id
         */
        @JsonProperty("ticket_id")
        private String ticketId;

        public String getTicketId() {
            return ticketId;
        }

        public void setTicketId(String ticketId) {
            this.ticketId = ticketId;
        }
    }

    class WeChatGetMchTicketDetailResp extends WeChatBaseResp {
        /**
         * 工单详细信息，结构同工单列表中的ticket_item_list中的元素
         */
        @JsonProperty("merchant_ticket")
        private Object merchantTicket;

        public Object getMerchantTicket() {
            return merchantTicket;
        }

        public void setMerchantTicket(Object merchantTicket) {
            this.merchantTicket = merchantTicket;
        }
    }

    class WeChatOperateMchTicketReq {
        /**
         * 工单 ID
         */
        @JsonProperty("ticket_id")
        private String ticketId;
        /**
         * 回复选项 ID，对应查询工单分类配置接口返回的 option_id
         */
        @JsonProperty("reply_option")
        private Integer replyOption;
        /**
         * 补充说明文字；当对应选项 is_must_description=true 时必填
         */
        @JsonProperty("description")
        private String description;
        /**
         * 商家与用户协商的时间（Unix 时间戳，秒）；当对应选项 is_mus
         * t_confer_time=true 时必填
         */
        @JsonProperty("confer_time")
        private Integer conferTime;

        public String getTicketId() {
            return ticketId;
        }

        public void setTicketId(String ticketId) {
            this.ticketId = ticketId;
        }

        public Integer getReplyOption() {
            return replyOption;
        }

        public void setReplyOption(Integer replyOption) {
            this.replyOption = replyOption;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Integer getConferTime() {
            return conferTime;
        }

        public void setConferTime(Integer conferTime) {
            this.conferTime = conferTime;
        }
    }

    class WeChatOperateMchTicketResp extends WeChatBaseResp {
    }
}
