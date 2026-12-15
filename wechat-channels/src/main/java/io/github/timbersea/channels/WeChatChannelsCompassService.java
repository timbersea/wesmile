package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 罗盘达人版接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsCompassService {

    /**
     * 获取电商概览数据
     * 接口英文名：getfinderoverall
     * 通过该接口可获取电商概览数据。
     */
    @POST("channels/ec/compass/finder/overall/get")
    WeChatGetfinderoverallResp getfinderoverall(
            @Body WeChatGetfinderoverallReq req);

    /**
     * 获取带货商品数据
     * 接口英文名：getfinderproductdata
     * 通过该接口可获取带货商品数据。
     */
    @POST("channels/ec/compass/finder/product/data/get")
    WeChatGetfinderproductdataResp getfinderproductdata(
            @Body WeChatGetfinderproductdataReq req);

    /**
     * 获取带货商品列表
     * 接口英文名：getfinderproductlist
     * 通过该接口可获取带货商品列表。
     */
    @POST("channels/ec/compass/finder/product/list/get")
    WeChatGetfinderproductlistResp getfinderproductlist(
            @Body WeChatGetfinderproductlistReq req);

    /**
     * 获取带货人群数据
     * 接口英文名：getfindersaleprofiledata
     * 通过该接口可获取带货人群数据。（仅历史数据，暂无当日数据）
     */
    @POST("channels/ec/compass/finder/sale/profile/data/get")
    WeChatGetfindersaleprofiledataResp getfindersaleprofiledata(
            @Body WeChatGetfindersaleprofiledataReq req);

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

    class WeChatGetfinderoverallReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }
    }

    class WeChatGetfinderoverallRespData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;
        /**
         * 直播成交金额，单位分
         */
        @JsonProperty("live_pay_gmv")
        private Integer livePayGmv;
        /**
         * 短视频成交金额，单位分
         */
        @JsonProperty("feed_pay_gmv")
        private Integer feedPayGmv;
        /**
         * 橱窗成交金额，单位分
         */
        @JsonProperty("window_pay_gmv")
        private Integer windowPayGmv;
        /**
         * 商品分享支付金额，单位分
         */
        @JsonProperty("product_pay_gmv")
        private Integer productPayGmv;
        /**
         * 其他渠道成交金额，单位分
         */
        @JsonProperty("other_pay_gmv")
        private Integer otherPayGmv;

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }

        public Integer getLivePayGmv() {
            return livePayGmv;
        }

        public void setLivePayGmv(Integer livePayGmv) {
            this.livePayGmv = livePayGmv;
        }

        public Integer getFeedPayGmv() {
            return feedPayGmv;
        }

        public void setFeedPayGmv(Integer feedPayGmv) {
            this.feedPayGmv = feedPayGmv;
        }

        public Integer getWindowPayGmv() {
            return windowPayGmv;
        }

        public void setWindowPayGmv(Integer windowPayGmv) {
            this.windowPayGmv = windowPayGmv;
        }

        public Integer getProductPayGmv() {
            return productPayGmv;
        }

        public void setProductPayGmv(Integer productPayGmv) {
            this.productPayGmv = productPayGmv;
        }

        public Integer getOtherPayGmv() {
            return otherPayGmv;
        }

        public void setOtherPayGmv(Integer otherPayGmv) {
            this.otherPayGmv = otherPayGmv;
        }
    }

    class WeChatGetfinderoverallResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetfinderoverallRespData data;

        public WeChatGetfinderoverallRespData getData() {
            return data;
        }

        public void setData(WeChatGetfinderoverallRespData data) {
            this.data = data;
        }
    }

    class WeChatGetfinderproductdataReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }
    }

    class WeChatGetfinderproductdataRespProductInfoData {
        /**
         * 成交金额
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;
        /**
         * 下单金额（单位：分）
         */
        @JsonProperty("create_gmv")
        private Integer createGmv;
        /**
         * 下单订单数
         */
        @JsonProperty("create_cnt")
        private Integer createCnt;
        /**
         * 下单人数
         */
        @JsonProperty("create_uv")
        private Integer createUv;
        /**
         * 下单件数
         */
        @JsonProperty("create_product_cnt")
        private Integer createProductCnt;
        /**
         * 成交订单数
         */
        @JsonProperty("pay_cnt")
        private Integer payCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private Integer payUv;
        /**
         * 成交件数
         */
        @JsonProperty("pay_product_cnt")
        private Integer payProductCnt;
        /**
         * 成交金额（剔除退款）（单位：分）
         */
        @JsonProperty("pure_pay_gmv")
        private Integer purePayGmv;
        /**
         * 成交客单价（单位：分)
         */
        @JsonProperty("pay_gmv_per_uv")
        private Integer payGmvPerUv;
        /**
         * 实际结算金额（单位：分）
         */
        @JsonProperty("actual_commission")
        private Integer actualCommission;
        /**
         * 预估佣金金额（单位：分）
         */
        @JsonProperty("predict_commission")
        private Integer predictCommission;
        /**
         * 商品点击人数
         */
        @JsonProperty("product_click_uv")
        private Integer productClickUv;
        /**
         * 商品点击次数
         */
        @JsonProperty("product_click_cnt")
        private Integer productClickCnt;
        /**
         * 成交退款金额
         */
        @JsonProperty("pay_refund_gmv")
        private Integer payRefundGmv;
        /**
         * 成交退款人数
         */
        @JsonProperty("pay_refund_uv")
        private Integer payRefundUv;
        /**
         * 成交退款率
         */
        @JsonProperty("pay_refund_ratio")
        private Integer payRefundRatio;
        /**
         * 发货后成交退款率
         */
        @JsonProperty("pay_refund_after_send_ratio")
        private Integer payRefundAfterSendRatio;
        /**
         * 成交退款订单数
         */
        @JsonProperty("pay_refund_cnt")
        private Integer payRefundCnt;
        /**
         * 成交退款件数
         */
        @JsonProperty("pay_refund_product_cnt")
        private Integer payRefundProductCnt;
        /**
         * 发货前成交退款率
         */
        @JsonProperty("pay_refund_before_send_ratio")
        private Integer payRefundBeforeSendRatio;
        /**
         * 退款金额（单位：分）
         */
        @JsonProperty("refund_gmv")
        private Integer refundGmv;
        /**
         * 退款件数
         */
        @JsonProperty("refund_product_cnt")
        private Integer refundProductCnt;
        /**
         * 退款订单数
         */
        @JsonProperty("refund_cnt")
        private Integer refundCnt;
        /**
         * 退款人数
         */
        @JsonProperty("refund_uv")
        private Integer refundUv;

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }

        public Integer getCreateGmv() {
            return createGmv;
        }

        public void setCreateGmv(Integer createGmv) {
            this.createGmv = createGmv;
        }

        public Integer getCreateCnt() {
            return createCnt;
        }

        public void setCreateCnt(Integer createCnt) {
            this.createCnt = createCnt;
        }

        public Integer getCreateUv() {
            return createUv;
        }

        public void setCreateUv(Integer createUv) {
            this.createUv = createUv;
        }

        public Integer getCreateProductCnt() {
            return createProductCnt;
        }

        public void setCreateProductCnt(Integer createProductCnt) {
            this.createProductCnt = createProductCnt;
        }

        public Integer getPayCnt() {
            return payCnt;
        }

        public void setPayCnt(Integer payCnt) {
            this.payCnt = payCnt;
        }

        public Integer getPayUv() {
            return payUv;
        }

        public void setPayUv(Integer payUv) {
            this.payUv = payUv;
        }

        public Integer getPayProductCnt() {
            return payProductCnt;
        }

        public void setPayProductCnt(Integer payProductCnt) {
            this.payProductCnt = payProductCnt;
        }

        public Integer getPurePayGmv() {
            return purePayGmv;
        }

        public void setPurePayGmv(Integer purePayGmv) {
            this.purePayGmv = purePayGmv;
        }

        public Integer getPayGmvPerUv() {
            return payGmvPerUv;
        }

        public void setPayGmvPerUv(Integer payGmvPerUv) {
            this.payGmvPerUv = payGmvPerUv;
        }

        public Integer getActualCommission() {
            return actualCommission;
        }

        public void setActualCommission(Integer actualCommission) {
            this.actualCommission = actualCommission;
        }

        public Integer getPredictCommission() {
            return predictCommission;
        }

        public void setPredictCommission(Integer predictCommission) {
            this.predictCommission = predictCommission;
        }

        public Integer getProductClickUv() {
            return productClickUv;
        }

        public void setProductClickUv(Integer productClickUv) {
            this.productClickUv = productClickUv;
        }

        public Integer getProductClickCnt() {
            return productClickCnt;
        }

        public void setProductClickCnt(Integer productClickCnt) {
            this.productClickCnt = productClickCnt;
        }

        public Integer getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(Integer payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }

        public Integer getPayRefundUv() {
            return payRefundUv;
        }

        public void setPayRefundUv(Integer payRefundUv) {
            this.payRefundUv = payRefundUv;
        }

        public Integer getPayRefundRatio() {
            return payRefundRatio;
        }

        public void setPayRefundRatio(Integer payRefundRatio) {
            this.payRefundRatio = payRefundRatio;
        }

        public Integer getPayRefundAfterSendRatio() {
            return payRefundAfterSendRatio;
        }

        public void setPayRefundAfterSendRatio(Integer payRefundAfterSendRatio) {
            this.payRefundAfterSendRatio = payRefundAfterSendRatio;
        }

        public Integer getPayRefundCnt() {
            return payRefundCnt;
        }

        public void setPayRefundCnt(Integer payRefundCnt) {
            this.payRefundCnt = payRefundCnt;
        }

        public Integer getPayRefundProductCnt() {
            return payRefundProductCnt;
        }

        public void setPayRefundProductCnt(Integer payRefundProductCnt) {
            this.payRefundProductCnt = payRefundProductCnt;
        }

        public Integer getPayRefundBeforeSendRatio() {
            return payRefundBeforeSendRatio;
        }

        public void setPayRefundBeforeSendRatio(Integer payRefundBeforeSendRatio) {
            this.payRefundBeforeSendRatio = payRefundBeforeSendRatio;
        }

        public Integer getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(Integer refundGmv) {
            this.refundGmv = refundGmv;
        }

        public Integer getRefundProductCnt() {
            return refundProductCnt;
        }

        public void setRefundProductCnt(Integer refundProductCnt) {
            this.refundProductCnt = refundProductCnt;
        }

        public Integer getRefundCnt() {
            return refundCnt;
        }

        public void setRefundCnt(Integer refundCnt) {
            this.refundCnt = refundCnt;
        }

        public Integer getRefundUv() {
            return refundUv;
        }

        public void setRefundUv(Integer refundUv) {
            this.refundUv = refundUv;
        }
    }

    class WeChatGetfinderproductdataRespProductInfo {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品头图
         */
        @JsonProperty("head_img_url")
        private String headImgUrl;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品价格
         */
        @JsonProperty("price")
        private Integer price;
        /**
         * 1级类目
         */
        @JsonProperty("first_category_id")
        private Integer firstCategoryId;
        /**
         * 2级类目
         */
        @JsonProperty("second_category_id")
        private Integer secondCategoryId;
        /**
         * 3级类目
         */
        @JsonProperty("third_category_id")
        private Integer thirdCategoryId;
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetfinderproductdataRespProductInfoData data;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getHeadImgUrl() {
            return headImgUrl;
        }

        public void setHeadImgUrl(String headImgUrl) {
            this.headImgUrl = headImgUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }

        public Integer getFirstCategoryId() {
            return firstCategoryId;
        }

        public void setFirstCategoryId(Integer firstCategoryId) {
            this.firstCategoryId = firstCategoryId;
        }

        public Integer getSecondCategoryId() {
            return secondCategoryId;
        }

        public void setSecondCategoryId(Integer secondCategoryId) {
            this.secondCategoryId = secondCategoryId;
        }

        public Integer getThirdCategoryId() {
            return thirdCategoryId;
        }

        public void setThirdCategoryId(Integer thirdCategoryId) {
            this.thirdCategoryId = thirdCategoryId;
        }

        public WeChatGetfinderproductdataRespProductInfoData getData() {
            return data;
        }

        public void setData(WeChatGetfinderproductdataRespProductInfoData data) {
            this.data = data;
        }
    }

    class WeChatGetfinderproductdataResp extends WeChatBaseResp {
        /**
         * product_info
         */
        @JsonProperty("product_info")
        private WeChatGetfinderproductdataRespProductInfo productInfo;

        public WeChatGetfinderproductdataRespProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatGetfinderproductdataRespProductInfo productInfo) {
            this.productInfo = productInfo;
        }
    }

    class WeChatGetfinderproductlistReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }
    }

    class WeChatGetfinderproductlistRespProductListData {
        /**
         * 成交金额
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;
        /**
         * 下单金额（单位：分）
         */
        @JsonProperty("create_gmv")
        private Integer createGmv;
        /**
         * 下单订单数
         */
        @JsonProperty("create_cnt")
        private Integer createCnt;
        /**
         * 下单人数
         */
        @JsonProperty("create_uv")
        private Integer createUv;
        /**
         * 下单件数
         */
        @JsonProperty("create_product_cnt")
        private Integer createProductCnt;
        /**
         * 成交订单数
         */
        @JsonProperty("pay_cnt")
        private Integer payCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private Integer payUv;
        /**
         * 成交件数
         */
        @JsonProperty("pay_product_cnt")
        private Integer payProductCnt;
        /**
         * 成交金额（剔除退款）（单位：分）
         */
        @JsonProperty("pure_pay_gmv")
        private Integer purePayGmv;
        /**
         * 成交客单价（单位：分)
         */
        @JsonProperty("pay_gmv_per_uv")
        private Integer payGmvPerUv;
        /**
         * 实际结算金额（单位：分）
         */
        @JsonProperty("actual_commission")
        private Integer actualCommission;
        /**
         * 预估佣金金额（单位：分）
         */
        @JsonProperty("predict_commission")
        private Integer predictCommission;
        /**
         * 商品点击人数
         */
        @JsonProperty("product_click_uv")
        private Integer productClickUv;
        /**
         * 商品点击次数
         */
        @JsonProperty("product_click_cnt")
        private Integer productClickCnt;
        /**
         * 成交退款金额
         */
        @JsonProperty("pay_refund_gmv")
        private Integer payRefundGmv;
        /**
         * 成交退款人数
         */
        @JsonProperty("pay_refund_uv")
        private Integer payRefundUv;
        /**
         * 成交退款率
         */
        @JsonProperty("pay_refund_ratio")
        private Integer payRefundRatio;
        /**
         * 发货后成交退款率
         */
        @JsonProperty("pay_refund_after_send_ratio")
        private Integer payRefundAfterSendRatio;
        /**
         * 成交退款订单数
         */
        @JsonProperty("pay_refund_cnt")
        private Integer payRefundCnt;
        /**
         * 成交退款件数
         */
        @JsonProperty("pay_refund_product_cnt")
        private Integer payRefundProductCnt;
        /**
         * 发货前成交退款率
         */
        @JsonProperty("pay_refund_before_send_ratio")
        private Integer payRefundBeforeSendRatio;
        /**
         * 退款金额（单位：分）
         */
        @JsonProperty("refund_gmv")
        private Integer refundGmv;
        /**
         * 退款件数
         */
        @JsonProperty("refund_product_cnt")
        private Integer refundProductCnt;
        /**
         * 退款订单数
         */
        @JsonProperty("refund_cnt")
        private Integer refundCnt;
        /**
         * 退款人数
         */
        @JsonProperty("refund_uv")
        private Integer refundUv;

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }

        public Integer getCreateGmv() {
            return createGmv;
        }

        public void setCreateGmv(Integer createGmv) {
            this.createGmv = createGmv;
        }

        public Integer getCreateCnt() {
            return createCnt;
        }

        public void setCreateCnt(Integer createCnt) {
            this.createCnt = createCnt;
        }

        public Integer getCreateUv() {
            return createUv;
        }

        public void setCreateUv(Integer createUv) {
            this.createUv = createUv;
        }

        public Integer getCreateProductCnt() {
            return createProductCnt;
        }

        public void setCreateProductCnt(Integer createProductCnt) {
            this.createProductCnt = createProductCnt;
        }

        public Integer getPayCnt() {
            return payCnt;
        }

        public void setPayCnt(Integer payCnt) {
            this.payCnt = payCnt;
        }

        public Integer getPayUv() {
            return payUv;
        }

        public void setPayUv(Integer payUv) {
            this.payUv = payUv;
        }

        public Integer getPayProductCnt() {
            return payProductCnt;
        }

        public void setPayProductCnt(Integer payProductCnt) {
            this.payProductCnt = payProductCnt;
        }

        public Integer getPurePayGmv() {
            return purePayGmv;
        }

        public void setPurePayGmv(Integer purePayGmv) {
            this.purePayGmv = purePayGmv;
        }

        public Integer getPayGmvPerUv() {
            return payGmvPerUv;
        }

        public void setPayGmvPerUv(Integer payGmvPerUv) {
            this.payGmvPerUv = payGmvPerUv;
        }

        public Integer getActualCommission() {
            return actualCommission;
        }

        public void setActualCommission(Integer actualCommission) {
            this.actualCommission = actualCommission;
        }

        public Integer getPredictCommission() {
            return predictCommission;
        }

        public void setPredictCommission(Integer predictCommission) {
            this.predictCommission = predictCommission;
        }

        public Integer getProductClickUv() {
            return productClickUv;
        }

        public void setProductClickUv(Integer productClickUv) {
            this.productClickUv = productClickUv;
        }

        public Integer getProductClickCnt() {
            return productClickCnt;
        }

        public void setProductClickCnt(Integer productClickCnt) {
            this.productClickCnt = productClickCnt;
        }

        public Integer getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(Integer payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }

        public Integer getPayRefundUv() {
            return payRefundUv;
        }

        public void setPayRefundUv(Integer payRefundUv) {
            this.payRefundUv = payRefundUv;
        }

        public Integer getPayRefundRatio() {
            return payRefundRatio;
        }

        public void setPayRefundRatio(Integer payRefundRatio) {
            this.payRefundRatio = payRefundRatio;
        }

        public Integer getPayRefundAfterSendRatio() {
            return payRefundAfterSendRatio;
        }

        public void setPayRefundAfterSendRatio(Integer payRefundAfterSendRatio) {
            this.payRefundAfterSendRatio = payRefundAfterSendRatio;
        }

        public Integer getPayRefundCnt() {
            return payRefundCnt;
        }

        public void setPayRefundCnt(Integer payRefundCnt) {
            this.payRefundCnt = payRefundCnt;
        }

        public Integer getPayRefundProductCnt() {
            return payRefundProductCnt;
        }

        public void setPayRefundProductCnt(Integer payRefundProductCnt) {
            this.payRefundProductCnt = payRefundProductCnt;
        }

        public Integer getPayRefundBeforeSendRatio() {
            return payRefundBeforeSendRatio;
        }

        public void setPayRefundBeforeSendRatio(Integer payRefundBeforeSendRatio) {
            this.payRefundBeforeSendRatio = payRefundBeforeSendRatio;
        }

        public Integer getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(Integer refundGmv) {
            this.refundGmv = refundGmv;
        }

        public Integer getRefundProductCnt() {
            return refundProductCnt;
        }

        public void setRefundProductCnt(Integer refundProductCnt) {
            this.refundProductCnt = refundProductCnt;
        }

        public Integer getRefundCnt() {
            return refundCnt;
        }

        public void setRefundCnt(Integer refundCnt) {
            this.refundCnt = refundCnt;
        }

        public Integer getRefundUv() {
            return refundUv;
        }

        public void setRefundUv(Integer refundUv) {
            this.refundUv = refundUv;
        }
    }

    class WeChatGetfinderproductlistRespProductList {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品头图
         */
        @JsonProperty("head_img_url")
        private String headImgUrl;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品价格
         */
        @JsonProperty("price")
        private Integer price;
        /**
         * 1级类目
         */
        @JsonProperty("first_category_id")
        private Integer firstCategoryId;
        /**
         * 2级类目
         */
        @JsonProperty("second_category_id")
        private Integer secondCategoryId;
        /**
         * 3级类目
         */
        @JsonProperty("third_category_id")
        private Integer thirdCategoryId;
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetfinderproductlistRespProductListData data;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getHeadImgUrl() {
            return headImgUrl;
        }

        public void setHeadImgUrl(String headImgUrl) {
            this.headImgUrl = headImgUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }

        public Integer getFirstCategoryId() {
            return firstCategoryId;
        }

        public void setFirstCategoryId(Integer firstCategoryId) {
            this.firstCategoryId = firstCategoryId;
        }

        public Integer getSecondCategoryId() {
            return secondCategoryId;
        }

        public void setSecondCategoryId(Integer secondCategoryId) {
            this.secondCategoryId = secondCategoryId;
        }

        public Integer getThirdCategoryId() {
            return thirdCategoryId;
        }

        public void setThirdCategoryId(Integer thirdCategoryId) {
            this.thirdCategoryId = thirdCategoryId;
        }

        public WeChatGetfinderproductlistRespProductListData getData() {
            return data;
        }

        public void setData(WeChatGetfinderproductlistRespProductListData data) {
            this.data = data;
        }
    }

    class WeChatGetfinderproductlistResp extends WeChatBaseResp {
        /**
         * product_list
         */
        @JsonProperty("product_list")
        private WeChatGetfinderproductlistRespProductList productList;

        public WeChatGetfinderproductlistRespProductList getProductList() {
            return productList;
        }

        public void setProductList(WeChatGetfinderproductlistRespProductList productList) {
            this.productList = productList;
        }
    }

    class WeChatGetfindersaleprofiledataReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 用户类型，详情请参考下文
         */
        @JsonProperty("type")
        private Integer type;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }
    }

    class WeChatGetfindersaleprofiledataRespDataFieldListDataList {
        /**
         * 维度指标名
         */
        @JsonProperty("dim_key")
        private String dimKey;
        /**
         * 维度指标值
         */
        @JsonProperty("dim_value")
        private Integer dimValue;

        public String getDimKey() {
            return dimKey;
        }

        public void setDimKey(String dimKey) {
            this.dimKey = dimKey;
        }

        public Integer getDimValue() {
            return dimValue;
        }

        public void setDimValue(Integer dimValue) {
            this.dimValue = dimValue;
        }
    }

    class WeChatGetfindersaleprofiledataRespDataFieldList {
        /**
         * 维度类别名
         */
        @JsonProperty("field_name")
        private String fieldName;
        /**
         * data_list
         */
        @JsonProperty("data_list")
        private List<WeChatGetfindersaleprofiledataRespDataFieldListDataList> dataList;

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public List<WeChatGetfindersaleprofiledataRespDataFieldListDataList> getDataList() {
            return dataList;
        }

        public void setDataList(List<WeChatGetfindersaleprofiledataRespDataFieldListDataList> dataList) {
            this.dataList = dataList;
        }
    }

    class WeChatGetfindersaleprofiledataRespData {
        /**
         * field_list
         */
        @JsonProperty("field_list")
        private List<WeChatGetfindersaleprofiledataRespDataFieldList> fieldList;

        public List<WeChatGetfindersaleprofiledataRespDataFieldList> getFieldList() {
            return fieldList;
        }

        public void setFieldList(List<WeChatGetfindersaleprofiledataRespDataFieldList> fieldList) {
            this.fieldList = fieldList;
        }
    }

    class WeChatGetfindersaleprofiledataResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetfindersaleprofiledataRespData data;

        public WeChatGetfindersaleprofiledataRespData getData() {
            return data;
        }

        public void setData(WeChatGetfindersaleprofiledataRespData data) {
            this.data = data;
        }
    }
}
