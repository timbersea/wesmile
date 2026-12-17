package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 商家资金对账接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeFundsService {

    /**
     * 获取资金流水列表
     * 接口英文名：getfundsflowlist
     * 可通过该接口获取资金流水列表。当日资金流水出账时间为次日16点后，先用后付订单需用户确认收货自动付款后才会产生资金流水。
     */
    @POST("channels/ec/funds/getfundsflowlist")
    WeChatGetfundsflowlistResp getfundsflowlist(
            @Body WeChatGetfundsflowlistReq req);

    /**
     * 查询券账单
     * 接口英文名：getvoucherbilllist
     * 查询券账单
     */
    @POST("channels/ec/voucher/get_bill_list")
    WeChatGetvoucherbilllistResp getvoucherbilllist(
            @Body WeChatGetvoucherbilllistReq req);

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

    class WeChatGetfundsflowlistReq {
        /**
         * 页码，从1开始
         * 非必填
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 页数，不填默认为10
         * 非必填
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 分页参数，翻页时写入上一页返回的next_key(page为上一页加一
         * ，并且page_size与上一页相同的时候才生效)，page * page_size
         * >= 10000时必填
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 流水产生的开始时间，uinx时间戳
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 流水产生的结束时间，unix时间戳。当日资金流水出账时间为次日
         * 16点后，因此16点前end_time最大值为前1天的0点0分0秒，16点后
         * end_time最大值为当天0点0分0秒。如果end_time超过最大值将按
         * 最大值进行查询。
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 支付单号
         * 非必填
         */
        @JsonProperty("transaction_id")
        private String transactionId;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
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

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
    }

    class WeChatGetfundsflowlistResp extends WeChatBaseResp {
        /**
         * 流水单号列表
         */
        @JsonProperty("flow_ids")
        private List<Integer> flowIds;
        /**
         * 是否还有下一页
         */
        @JsonProperty("has_more")
        private Boolean hasMore;
        /**
         * 分页参数，深翻页时使用
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<Integer> getFlowIds() {
            return flowIds;
        }

        public void setFlowIds(List<Integer> flowIds) {
            this.flowIds = flowIds;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetvoucherbilllistReq {
        /**
         * 通过本地生活api创建的商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 账单日期，券发起核销时间
         */
        @JsonProperty("bill_date")
        private String billDate;
        /**
         * 页大小 值限制: 1 ≤ value ≤ 100
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页上下文，第一次请求填空，后续请求值为上次请求的返回
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getBillDate() {
            return billDate;
        }

        public void setBillDate(String billDate) {
            this.billDate = billDate;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatGetvoucherbilllistRespBillList {
        /**
         * 商品名称
         */
        @JsonProperty("voucher_name")
        private String voucherName;
        /**
         * 通过本地生活api创建的商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 券code
         */
        @JsonProperty("code")
        private String code;
        /**
         * 购买券的订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 用户在商家品牌appid下的openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 购买时间
         */
        @JsonProperty("voucher_buy_time")
        private Integer voucherBuyTime;
        /**
         * 券售卖金额(分)。次卡时为单次金额
         */
        @JsonProperty("voucher_buy_amount")
        private Integer voucherBuyAmount;
        /**
         * 用户支付金额(分) 。次卡时为单次金额
         */
        @JsonProperty("voucher_pay_amount")
        private Integer voucherPayAmount;
        /**
         * 视频号小店商家优惠减价金额(分)。次卡时为单次金额
         */
        @JsonProperty("mch_favor_amount")
        private Integer mchFavorAmount;
        /**
         * 视频号小店平台优惠减价金额(分)。次卡时为单次金额
         */
        @JsonProperty("platform_favor_amount")
        private Integer platformFavorAmount;
        /**
         * 核销时间，时间戳
         */
        @JsonProperty("consume_time")
        private Integer consumeTime;
        /**
         * 核销的门店名称（商户在核销券接口传入后才会返回）
         */
        @JsonProperty("consume_store_name")
        private String consumeStoreName;
        /**
         * 给商家的已结算金额(分)。次卡时为单次金额。
         */
        @JsonProperty("mch_settle_amount")
        private Integer mchSettleAmount;
        /**
         * 给达人的结算金额(分)。次卡时为单次金额
         */
        @JsonProperty("finder_settle_amount")
        private Integer finderSettleAmount;
        /**
         * 核销接口传入out_store_id
         */
        @JsonProperty("out_store_id")
        private String outStoreId;
        /**
         * 次序号标识2024年2月底次卡上线后返回
         */
        @JsonProperty("time_index")
        private Integer timeIndex;
        /**
         * 退款时间, 秒级时间戳
         */
        @JsonProperty("refund_time")
        private Integer refundTime;
        /**
         * 商家结算时间, 秒级时间戳
         */
        @JsonProperty("mch_settle_time")
        private Integer mchSettleTime;
        /**
         * 退款金额(分)
         */
        @JsonProperty("refund_amount")
        private Integer refundAmount;
        /**
         * 退款账户
         */
        @JsonProperty("refund_account")
        private Integer refundAccount;
        /**
         * 退款关联的售后单id
         */
        @JsonProperty("after_sale_id")
        private String afterSaleId;
        /**
         * 平台技术服务费结算时间，秒级时间戳
         */
        @JsonProperty("commission_fee_settle_time")
        private Integer commissionFeeSettleTime;
        /**
         * 平台技术服务费
         */
        @JsonProperty("commission_fee")
        private Integer commissionFee;

        public String getVoucherName() {
            return voucherName;
        }

        public void setVoucherName(String voucherName) {
            this.voucherName = voucherName;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getVoucherBuyTime() {
            return voucherBuyTime;
        }

        public void setVoucherBuyTime(Integer voucherBuyTime) {
            this.voucherBuyTime = voucherBuyTime;
        }

        public Integer getVoucherBuyAmount() {
            return voucherBuyAmount;
        }

        public void setVoucherBuyAmount(Integer voucherBuyAmount) {
            this.voucherBuyAmount = voucherBuyAmount;
        }

        public Integer getVoucherPayAmount() {
            return voucherPayAmount;
        }

        public void setVoucherPayAmount(Integer voucherPayAmount) {
            this.voucherPayAmount = voucherPayAmount;
        }

        public Integer getMchFavorAmount() {
            return mchFavorAmount;
        }

        public void setMchFavorAmount(Integer mchFavorAmount) {
            this.mchFavorAmount = mchFavorAmount;
        }

        public Integer getPlatformFavorAmount() {
            return platformFavorAmount;
        }

        public void setPlatformFavorAmount(Integer platformFavorAmount) {
            this.platformFavorAmount = platformFavorAmount;
        }

        public Integer getConsumeTime() {
            return consumeTime;
        }

        public void setConsumeTime(Integer consumeTime) {
            this.consumeTime = consumeTime;
        }

        public String getConsumeStoreName() {
            return consumeStoreName;
        }

        public void setConsumeStoreName(String consumeStoreName) {
            this.consumeStoreName = consumeStoreName;
        }

        public Integer getMchSettleAmount() {
            return mchSettleAmount;
        }

        public void setMchSettleAmount(Integer mchSettleAmount) {
            this.mchSettleAmount = mchSettleAmount;
        }

        public Integer getFinderSettleAmount() {
            return finderSettleAmount;
        }

        public void setFinderSettleAmount(Integer finderSettleAmount) {
            this.finderSettleAmount = finderSettleAmount;
        }

        public String getOutStoreId() {
            return outStoreId;
        }

        public void setOutStoreId(String outStoreId) {
            this.outStoreId = outStoreId;
        }

        public Integer getTimeIndex() {
            return timeIndex;
        }

        public void setTimeIndex(Integer timeIndex) {
            this.timeIndex = timeIndex;
        }

        public Integer getRefundTime() {
            return refundTime;
        }

        public void setRefundTime(Integer refundTime) {
            this.refundTime = refundTime;
        }

        public Integer getMchSettleTime() {
            return mchSettleTime;
        }

        public void setMchSettleTime(Integer mchSettleTime) {
            this.mchSettleTime = mchSettleTime;
        }

        public Integer getRefundAmount() {
            return refundAmount;
        }

        public void setRefundAmount(Integer refundAmount) {
            this.refundAmount = refundAmount;
        }

        public Integer getRefundAccount() {
            return refundAccount;
        }

        public void setRefundAccount(Integer refundAccount) {
            this.refundAccount = refundAccount;
        }

        public String getAfterSaleId() {
            return afterSaleId;
        }

        public void setAfterSaleId(String afterSaleId) {
            this.afterSaleId = afterSaleId;
        }

        public Integer getCommissionFeeSettleTime() {
            return commissionFeeSettleTime;
        }

        public void setCommissionFeeSettleTime(Integer commissionFeeSettleTime) {
            this.commissionFeeSettleTime = commissionFeeSettleTime;
        }

        public Integer getCommissionFee() {
            return commissionFee;
        }

        public void setCommissionFee(Integer commissionFee) {
            this.commissionFee = commissionFee;
        }
    }

    class WeChatGetvoucherbilllistResp extends WeChatBaseResp {
        /**
         * 用户券账单列表
         */
        @JsonProperty("bill_list")
        private List<WeChatGetvoucherbilllistRespBillList> billList;
        /**
         * 翻页上下文，如果为空，说明没有下一页
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public List<WeChatGetvoucherbilllistRespBillList> getBillList() {
            return billList;
        }

        public void setBillList(List<WeChatGetvoucherbilllistRespBillList> billList) {
            this.billList = billList;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }
}
