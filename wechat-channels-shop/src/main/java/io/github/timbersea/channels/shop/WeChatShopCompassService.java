package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 罗盘商家版接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopCompassService {

    /**
     * 获取授权视频号列表
     * 接口英文名：getshopfinderauthorizationlist
     * 通过该接口可获取授权视频号列表。
     */
    @POST("channels/ec/compass/shop/finder/authorization/list/get")
    WeChatGetshopfinderauthorizationlistResp getshopfinderauthorizationlist();

    /**
     * 获取带货达人列表
     * 接口英文名：getshopfinderlist
     * 通过该接口可获取带货达人列表数据。（仅返回当日有带货数据的达人）
     */
    @POST("channels/ec/compass/shop/finder/list/get")
    WeChatGetshopfinderlistResp getshopfinderlist(
            @Body WeChatGetshopfinderlistReq req);

    /**
     * 获取带货数据概览
     * 接口英文名：getshopfinderoverall
     * 通过该接口可获取带货数据概览。
     */
    @POST("channels/ec/compass/shop/finder/overall/get")
    WeChatGetshopfinderoverallResp getshopfinderoverall(
            @Body WeChatGetshopfinderoverallReq req);

    /**
     * 获取带货达人商品列表
     * 接口英文名：getshopfinderproductlist
     * 通过该接口可获取带货达人商品列表。
     */
    @POST("channels/ec/compass/shop/finder/product/list/get")
    WeChatGetshopfinderproductlistResp getshopfinderproductlist(
            @Body WeChatGetshopfinderproductlistReq req);

    /**
     * 获取带货达人详情
     * 接口英文名：getshopfinderproductoverall
     * 通过该接口可获取带货达人详情。
     */
    @POST("channels/ec/compass/shop/finder/product/overall/get")
    WeChatGetshopfinderproductoverallResp getshopfinderproductoverall(
            @Body WeChatGetshopfinderproductoverallReq req);

    /**
     * 获取店铺开播列表
     * 接口英文名：getshoplivelist
     * 通过该接口可获取店铺开播列表。
     */
    @POST("channels/ec/compass/shop/live/list/get")
    WeChatGetshoplivelistResp getshoplivelist(
            @Body WeChatGetshoplivelistReq req);

    /**
     * 获取电商数据概览
     * 接口英文名：getshopoverall
     * 通过该接口可获取电商数据概览。
     */
    @POST("channels/ec/compass/shop/overall/get")
    WeChatGetshopoverallResp getshopoverall(
            @Body WeChatGetshopoverallReq req);

    /**
     * 获取商品详细信息
     * 接口英文名：getshopproductdata
     * 通过该接口可获取商品详细信息。（仅历史数据，暂无当日数据）
     */
    @POST("channels/ec/compass/shop/product/data/get")
    WeChatGetshopproductdataResp getshopproductdata(
            @Body WeChatGetshopproductdataReq req);

    /**
     * 获取商品列表
     * 接口英文名：getshopproductlist
     * 通过该接口可获取商品列表。（仅历史数据，暂无当日数据）
     */
    @POST("channels/ec/compass/shop/product/list/get")
    WeChatGetshopproductlistResp getshopproductlist(
            @Body WeChatGetshopproductlistReq req);

    /**
     * 获取店铺人群数据
     * 接口英文名：getshopsaleprofiledata
     * 通过该接口可获取店铺人群数据。（仅历史数据，暂无当日数据）
     */
    @POST("channels/ec/compass/shop/sale/profile/data/get")
    WeChatGetshopsaleprofiledataResp getshopsaleprofiledata(
            @Body WeChatGetshopsaleprofiledataReq req);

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

    class WeChatGetshopfinderauthorizationlistResp extends WeChatBaseResp {
        /**
         * 授权视频号id列表
         */
        @JsonProperty("authorized_finder_id_list")
        private List<Integer> authorizedFinderIdList;

        public List<Integer> getAuthorizedFinderIdList() {
            return authorizedFinderIdList;
        }

        public void setAuthorizedFinderIdList(List<Integer> authorizedFinderIdList) {
            this.authorizedFinderIdList = authorizedFinderIdList;
        }
    }

    class WeChatGetshopfinderlistReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 填'v2'会返回带货者身份的id
         * 非必填
         */
        @JsonProperty("version")
        private String version;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }
    }

    class WeChatGetshopfinderlistRespFinderListData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;
        /**
         * 动销商品数
         */
        @JsonProperty("pay_product_id_cnt")
        private Integer payProductIdCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private Integer payUv;
        /**
         * 退款金额，单位分
         */
        @JsonProperty("refund_gmv")
        private Integer refundGmv;
        /**
         * 成交退款金额，单位分
         */
        @JsonProperty("pay_refund_gmv")
        private Integer payRefundGmv;

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }

        public Integer getPayProductIdCnt() {
            return payProductIdCnt;
        }

        public void setPayProductIdCnt(Integer payProductIdCnt) {
            this.payProductIdCnt = payProductIdCnt;
        }

        public Integer getPayUv() {
            return payUv;
        }

        public void setPayUv(Integer payUv) {
            this.payUv = payUv;
        }

        public Integer getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(Integer refundGmv) {
            this.refundGmv = refundGmv;
        }

        public Integer getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(Integer payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }
    }

    class WeChatGetshopfinderlistRespFinderList {
        /**
         * 视频号id
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 视频号昵称
         */
        @JsonProperty("finder_nickname")
        private String finderNickname;
        /**
         * 成交数据
         */
        @JsonProperty("data")
        private WeChatGetshopfinderlistRespFinderListData data;
        /**
         * 带货者id
         */
        @JsonProperty("talent_id")
        private String talentId;
        /**
         * 带货者昵称
         */
        @JsonProperty("talent_nickname")
        private String talentNickname;
        /**
         * 公众号id
         */
        @JsonProperty("mp_id")
        private String mpId;
        /**
         * 公众号昵称
         */
        @JsonProperty("mp_nickname")
        private String mpNickname;

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getFinderNickname() {
            return finderNickname;
        }

        public void setFinderNickname(String finderNickname) {
            this.finderNickname = finderNickname;
        }

        public WeChatGetshopfinderlistRespFinderListData getData() {
            return data;
        }

        public void setData(WeChatGetshopfinderlistRespFinderListData data) {
            this.data = data;
        }

        public String getTalentId() {
            return talentId;
        }

        public void setTalentId(String talentId) {
            this.talentId = talentId;
        }

        public String getTalentNickname() {
            return talentNickname;
        }

        public void setTalentNickname(String talentNickname) {
            this.talentNickname = talentNickname;
        }

        public String getMpId() {
            return mpId;
        }

        public void setMpId(String mpId) {
            this.mpId = mpId;
        }

        public String getMpNickname() {
            return mpNickname;
        }

        public void setMpNickname(String mpNickname) {
            this.mpNickname = mpNickname;
        }
    }

    class WeChatGetshopfinderlistResp extends WeChatBaseResp {
        /**
         * 视频号列表
         */
        @JsonProperty("finder_list")
        private List<WeChatGetshopfinderlistRespFinderList> finderList;

        public List<WeChatGetshopfinderlistRespFinderList> getFinderList() {
            return finderList;
        }

        public void setFinderList(List<WeChatGetshopfinderlistRespFinderList> finderList) {
            this.finderList = finderList;
        }
    }

    class WeChatGetshopfinderoverallReq {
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

    class WeChatGetshopfinderoverallRespData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;
        /**
         * 动销达人数
         */
        @JsonProperty("pay_sales_finder_cnt")
        private Integer paySalesFinderCnt;
        /**
         * 动销商品数
         */
        @JsonProperty("pay_product_id_cnt")
        private Integer payProductIdCnt;
        /**
         * 点击-成交转化率
         */
        @JsonProperty("click_to_pay_uv_ratio")
        private Integer clickToPayUvRatio;

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }

        public Integer getPaySalesFinderCnt() {
            return paySalesFinderCnt;
        }

        public void setPaySalesFinderCnt(Integer paySalesFinderCnt) {
            this.paySalesFinderCnt = paySalesFinderCnt;
        }

        public Integer getPayProductIdCnt() {
            return payProductIdCnt;
        }

        public void setPayProductIdCnt(Integer payProductIdCnt) {
            this.payProductIdCnt = payProductIdCnt;
        }

        public Integer getClickToPayUvRatio() {
            return clickToPayUvRatio;
        }

        public void setClickToPayUvRatio(Integer clickToPayUvRatio) {
            this.clickToPayUvRatio = clickToPayUvRatio;
        }
    }

    class WeChatGetshopfinderoverallResp extends WeChatBaseResp {
        /**
         * 带货数据
         */
        @JsonProperty("data")
        private WeChatGetshopfinderoverallRespData data;

        public WeChatGetshopfinderoverallRespData getData() {
            return data;
        }

        public void setData(WeChatGetshopfinderoverallRespData data) {
            this.data = data;
        }
    }

    class WeChatGetshopfinderproductlistReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 视频号ID（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 达人号ID（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("talent_id")
        private String talentId;
        /**
         * 公众号ID（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("mp_id")
        private String mpId;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getTalentId() {
            return talentId;
        }

        public void setTalentId(String talentId) {
            this.talentId = talentId;
        }

        public String getMpId() {
            return mpId;
        }

        public void setMpId(String mpId) {
            this.mpId = mpId;
        }
    }

    class WeChatGetshopfinderproductlistRespProductListData {
        /**
         * 佣金率
         */
        @JsonProperty("commission_ratio")
        private Integer commissionRatio;
        /**
         * 成交金额
         */
        @JsonProperty("pay_gmv")
        private Integer payGmv;

        public Integer getCommissionRatio() {
            return commissionRatio;
        }

        public void setCommissionRatio(Integer commissionRatio) {
            this.commissionRatio = commissionRatio;
        }

        public Integer getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(Integer payGmv) {
            this.payGmv = payGmv;
        }
    }

    class WeChatGetshopfinderproductlistRespProductList {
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
         * 商品1级类目
         */
        @JsonProperty("first_category_id")
        private Integer firstCategoryId;
        /**
         * 商品2级类目
         */
        @JsonProperty("second_category_id")
        private Integer secondCategoryId;
        /**
         * 商品3级类目
         */
        @JsonProperty("third_category_id")
        private Integer thirdCategoryId;
        /**
         * 佣金数据
         */
        @JsonProperty("data")
        private WeChatGetshopfinderproductlistRespProductListData data;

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

        public WeChatGetshopfinderproductlistRespProductListData getData() {
            return data;
        }

        public void setData(WeChatGetshopfinderproductlistRespProductListData data) {
            this.data = data;
        }
    }

    class WeChatGetshopfinderproductlistResp extends WeChatBaseResp {
        /**
         * 商品信息
         */
        @JsonProperty("product_list")
        private List<WeChatGetshopfinderproductlistRespProductList> productList;

        public List<WeChatGetshopfinderproductlistRespProductList> getProductList() {
            return productList;
        }

        public void setProductList(List<WeChatGetshopfinderproductlistRespProductList> productList) {
            this.productList = productList;
        }
    }

    class WeChatGetshopfinderproductoverallReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 视频号id（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 达人号ID（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("talent_id")
        private String talentId;
        /**
         * 公众号ID（finder_id、talent_id、mp_id三者必填其一）
         * 非必填
         */
        @JsonProperty("mp_id")
        private String mpId;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getTalentId() {
            return talentId;
        }

        public void setTalentId(String talentId) {
            this.talentId = talentId;
        }

        public String getMpId() {
            return mpId;
        }

        public void setMpId(String mpId) {
            this.mpId = mpId;
        }
    }

    class WeChatGetshopfinderproductoverallRespData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private String payGmv;
        /**
         * 动销商品数
         */
        @JsonProperty("pay_product_id_cnt")
        private String payProductIdCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private String payUv;
        /**
         * 退款金额，单位分
         */
        @JsonProperty("refund_gmv")
        private String refundGmv;
        /**
         * 成交退款金额，单位分
         */
        @JsonProperty("pay_refund_gmv")
        private String payRefundGmv;

        public String getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(String payGmv) {
            this.payGmv = payGmv;
        }

        public String getPayProductIdCnt() {
            return payProductIdCnt;
        }

        public void setPayProductIdCnt(String payProductIdCnt) {
            this.payProductIdCnt = payProductIdCnt;
        }

        public String getPayUv() {
            return payUv;
        }

        public void setPayUv(String payUv) {
            this.payUv = payUv;
        }

        public String getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(String refundGmv) {
            this.refundGmv = refundGmv;
        }

        public String getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(String payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }
    }

    class WeChatGetshopfinderproductoverallResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("data")
        private WeChatGetshopfinderproductoverallRespData data;

        public WeChatGetshopfinderproductoverallRespData getData() {
            return data;
        }

        public void setData(WeChatGetshopfinderproductoverallRespData data) {
            this.data = data;
        }
    }

    class WeChatGetshoplivelistReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 视频号ID
         */
        @JsonProperty("finder_id")
        private String finderId;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }
    }

    class WeChatGetshoplivelistRespLiveList {
        /**
         * 直播id
         */
        @JsonProperty("live_id")
        private String liveId;
        /**
         * 直播标题
         */
        @JsonProperty("live_title")
        private String liveTitle;
        /**
         * 开播时间，unix时间戳
         */
        @JsonProperty("live_time")
        private String liveTime;
        /**
         * 直播时长
         */
        @JsonProperty("live_duration")
        private String liveDuration;
        /**
         * 直播封面
         */
        @JsonProperty("live_cover_img_url")
        private String liveCoverImgUrl;

        public String getLiveId() {
            return liveId;
        }

        public void setLiveId(String liveId) {
            this.liveId = liveId;
        }

        public String getLiveTitle() {
            return liveTitle;
        }

        public void setLiveTitle(String liveTitle) {
            this.liveTitle = liveTitle;
        }

        public String getLiveTime() {
            return liveTime;
        }

        public void setLiveTime(String liveTime) {
            this.liveTime = liveTime;
        }

        public String getLiveDuration() {
            return liveDuration;
        }

        public void setLiveDuration(String liveDuration) {
            this.liveDuration = liveDuration;
        }

        public String getLiveCoverImgUrl() {
            return liveCoverImgUrl;
        }

        public void setLiveCoverImgUrl(String liveCoverImgUrl) {
            this.liveCoverImgUrl = liveCoverImgUrl;
        }
    }

    class WeChatGetshoplivelistResp extends WeChatBaseResp {
        /**
         * 开播列表
         */
        @JsonProperty("live_list")
        private List<WeChatGetshoplivelistRespLiveList> liveList;

        public List<WeChatGetshoplivelistRespLiveList> getLiveList() {
            return liveList;
        }

        public void setLiveList(List<WeChatGetshoplivelistRespLiveList> liveList) {
            this.liveList = liveList;
        }
    }

    class WeChatGetshopoverallReq {
        /**
         * 日期，格式 YYYYMMDD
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

    class WeChatGetshopoverallRespData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private String payGmv;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private String payUv;
        /**
         * 成交订单数
         */
        @JsonProperty("pay_order_cnt")
        private String payOrderCnt;
        /**
         * 成交退款金额，单位分
         */
        @JsonProperty("pay_refund_gmv")
        private String payRefundGmv;
        /**
         * 直播成交金额，单位分
         */
        @JsonProperty("live_pay_gmv")
        private String livePayGmv;
        /**
         * 短视频成交金额，单位分
         */
        @JsonProperty("feed_pay_gmv")
        private String feedPayGmv;
        /**
         * 商品点击人数
         */
        @JsonProperty("product_click_uv")
        private String productClickUv;

        public String getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(String payGmv) {
            this.payGmv = payGmv;
        }

        public String getPayUv() {
            return payUv;
        }

        public void setPayUv(String payUv) {
            this.payUv = payUv;
        }

        public String getPayOrderCnt() {
            return payOrderCnt;
        }

        public void setPayOrderCnt(String payOrderCnt) {
            this.payOrderCnt = payOrderCnt;
        }

        public String getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(String payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }

        public String getLivePayGmv() {
            return livePayGmv;
        }

        public void setLivePayGmv(String livePayGmv) {
            this.livePayGmv = livePayGmv;
        }

        public String getFeedPayGmv() {
            return feedPayGmv;
        }

        public void setFeedPayGmv(String feedPayGmv) {
            this.feedPayGmv = feedPayGmv;
        }

        public String getProductClickUv() {
            return productClickUv;
        }

        public void setProductClickUv(String productClickUv) {
            this.productClickUv = productClickUv;
        }
    }

    class WeChatGetshopoverallResp extends WeChatBaseResp {
        /**
         * 电商数据
         */
        @JsonProperty("data")
        private WeChatGetshopoverallRespData data;

        public WeChatGetshopoverallRespData getData() {
            return data;
        }

        public void setData(WeChatGetshopoverallRespData data) {
            this.data = data;
        }
    }

    class WeChatGetshopproductdataReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatGetshopproductdataRespProductInfoData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private String payGmv;
        /**
         * 下单金额，单位分
         */
        @JsonProperty("create_gmv")
        private String createGmv;
        /**
         * 下单订单数
         */
        @JsonProperty("create_cnt")
        private String createCnt;
        /**
         * 下单人数
         */
        @JsonProperty("create_uv")
        private String createUv;
        /**
         * 下单件数
         */
        @JsonProperty("create_product_cnt")
        private String createProductCnt;
        /**
         * 成交订单数
         */
        @JsonProperty("pay_cnt")
        private String payCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private String payUv;
        /**
         * 成交件数
         */
        @JsonProperty("pay_product_cnt")
        private String payProductCnt;
        /**
         * 成交金额（剔除退款）
         */
        @JsonProperty("pure_pay_gmv")
        private String purePayGmv;
        /**
         * 成交客单价（剔除退款）
         */
        @JsonProperty("pay_gmv_per_uv")
        private String payGmvPerUv;
        /**
         * 实际结算金额，单位分
         */
        @JsonProperty("seller_actual_settle_amount")
        private String sellerActualSettleAmount;
        /**
         * 实际服务费金额，单位分
         */
        @JsonProperty("platform_actual_commission")
        private String platformActualCommission;
        /**
         * 实际达人佣金支出，单位分
         */
        @JsonProperty("finderuin_actual_commission")
        private String finderuinActualCommission;
        /**
         * 实际团长佣金支出，单位分
         */
        @JsonProperty("captain_actual_commission")
        private String captainActualCommission;
        /**
         * 预估结算金额，单位分
         */
        @JsonProperty("seller_predict_settle_amount")
        private String sellerPredictSettleAmount;
        /**
         * 预估服务费金额，单位分
         */
        @JsonProperty("platform_predict_commission")
        private String platformPredictCommission;
        /**
         * 预估达人佣金支出，单位分
         */
        @JsonProperty("finderuin_predict_commission")
        private String finderuinPredictCommission;
        /**
         * 预估团长佣金支出，单位分
         */
        @JsonProperty("captain_predict_commission")
        private String captainPredictCommission;
        /**
         * 商品点击人数
         */
        @JsonProperty("product_click_uv")
        private String productClickUv;
        /**
         * 商品点击次数
         */
        @JsonProperty("product_click_cnt")
        private String productClickCnt;
        /**
         * 成交退款金额，单位分
         */
        @JsonProperty("pay_refund_gmv")
        private String payRefundGmv;
        /**
         * 成交退款人数
         */
        @JsonProperty("pay_refund_uv")
        private String payRefundUv;
        /**
         * 成交退款率
         */
        @JsonProperty("pay_refund_ratio")
        private String payRefundRatio;
        /**
         * 发货后成交退款率
         */
        @JsonProperty("pay_refund_after_send_ratio")
        private String payRefundAfterSendRatio;
        /**
         * 成交退款订单数
         */
        @JsonProperty("pay_refund_cnt")
        private String payRefundCnt;
        /**
         * 成交退款件数
         */
        @JsonProperty("pay_refund_product_cnt")
        private String payRefundProductCnt;
        /**
         * 发货前成交退款率
         */
        @JsonProperty("pay_refund_before_send_ratio")
        private String payRefundBeforeSendRatio;
        /**
         * 退款金额，单位分
         */
        @JsonProperty("refund_gmv")
        private String refundGmv;
        /**
         * 退款件数
         */
        @JsonProperty("refund_product_cnt")
        private String refundProductCnt;
        /**
         * 退款订单数
         */
        @JsonProperty("refund_cnt")
        private String refundCnt;
        /**
         * 退款人数
         */
        @JsonProperty("refund_uv")
        private String refundUv;

        public String getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(String payGmv) {
            this.payGmv = payGmv;
        }

        public String getCreateGmv() {
            return createGmv;
        }

        public void setCreateGmv(String createGmv) {
            this.createGmv = createGmv;
        }

        public String getCreateCnt() {
            return createCnt;
        }

        public void setCreateCnt(String createCnt) {
            this.createCnt = createCnt;
        }

        public String getCreateUv() {
            return createUv;
        }

        public void setCreateUv(String createUv) {
            this.createUv = createUv;
        }

        public String getCreateProductCnt() {
            return createProductCnt;
        }

        public void setCreateProductCnt(String createProductCnt) {
            this.createProductCnt = createProductCnt;
        }

        public String getPayCnt() {
            return payCnt;
        }

        public void setPayCnt(String payCnt) {
            this.payCnt = payCnt;
        }

        public String getPayUv() {
            return payUv;
        }

        public void setPayUv(String payUv) {
            this.payUv = payUv;
        }

        public String getPayProductCnt() {
            return payProductCnt;
        }

        public void setPayProductCnt(String payProductCnt) {
            this.payProductCnt = payProductCnt;
        }

        public String getPurePayGmv() {
            return purePayGmv;
        }

        public void setPurePayGmv(String purePayGmv) {
            this.purePayGmv = purePayGmv;
        }

        public String getPayGmvPerUv() {
            return payGmvPerUv;
        }

        public void setPayGmvPerUv(String payGmvPerUv) {
            this.payGmvPerUv = payGmvPerUv;
        }

        public String getSellerActualSettleAmount() {
            return sellerActualSettleAmount;
        }

        public void setSellerActualSettleAmount(String sellerActualSettleAmount) {
            this.sellerActualSettleAmount = sellerActualSettleAmount;
        }

        public String getPlatformActualCommission() {
            return platformActualCommission;
        }

        public void setPlatformActualCommission(String platformActualCommission) {
            this.platformActualCommission = platformActualCommission;
        }

        public String getFinderuinActualCommission() {
            return finderuinActualCommission;
        }

        public void setFinderuinActualCommission(String finderuinActualCommission) {
            this.finderuinActualCommission = finderuinActualCommission;
        }

        public String getCaptainActualCommission() {
            return captainActualCommission;
        }

        public void setCaptainActualCommission(String captainActualCommission) {
            this.captainActualCommission = captainActualCommission;
        }

        public String getSellerPredictSettleAmount() {
            return sellerPredictSettleAmount;
        }

        public void setSellerPredictSettleAmount(String sellerPredictSettleAmount) {
            this.sellerPredictSettleAmount = sellerPredictSettleAmount;
        }

        public String getPlatformPredictCommission() {
            return platformPredictCommission;
        }

        public void setPlatformPredictCommission(String platformPredictCommission) {
            this.platformPredictCommission = platformPredictCommission;
        }

        public String getFinderuinPredictCommission() {
            return finderuinPredictCommission;
        }

        public void setFinderuinPredictCommission(String finderuinPredictCommission) {
            this.finderuinPredictCommission = finderuinPredictCommission;
        }

        public String getCaptainPredictCommission() {
            return captainPredictCommission;
        }

        public void setCaptainPredictCommission(String captainPredictCommission) {
            this.captainPredictCommission = captainPredictCommission;
        }

        public String getProductClickUv() {
            return productClickUv;
        }

        public void setProductClickUv(String productClickUv) {
            this.productClickUv = productClickUv;
        }

        public String getProductClickCnt() {
            return productClickCnt;
        }

        public void setProductClickCnt(String productClickCnt) {
            this.productClickCnt = productClickCnt;
        }

        public String getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(String payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }

        public String getPayRefundUv() {
            return payRefundUv;
        }

        public void setPayRefundUv(String payRefundUv) {
            this.payRefundUv = payRefundUv;
        }

        public String getPayRefundRatio() {
            return payRefundRatio;
        }

        public void setPayRefundRatio(String payRefundRatio) {
            this.payRefundRatio = payRefundRatio;
        }

        public String getPayRefundAfterSendRatio() {
            return payRefundAfterSendRatio;
        }

        public void setPayRefundAfterSendRatio(String payRefundAfterSendRatio) {
            this.payRefundAfterSendRatio = payRefundAfterSendRatio;
        }

        public String getPayRefundCnt() {
            return payRefundCnt;
        }

        public void setPayRefundCnt(String payRefundCnt) {
            this.payRefundCnt = payRefundCnt;
        }

        public String getPayRefundProductCnt() {
            return payRefundProductCnt;
        }

        public void setPayRefundProductCnt(String payRefundProductCnt) {
            this.payRefundProductCnt = payRefundProductCnt;
        }

        public String getPayRefundBeforeSendRatio() {
            return payRefundBeforeSendRatio;
        }

        public void setPayRefundBeforeSendRatio(String payRefundBeforeSendRatio) {
            this.payRefundBeforeSendRatio = payRefundBeforeSendRatio;
        }

        public String getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(String refundGmv) {
            this.refundGmv = refundGmv;
        }

        public String getRefundProductCnt() {
            return refundProductCnt;
        }

        public void setRefundProductCnt(String refundProductCnt) {
            this.refundProductCnt = refundProductCnt;
        }

        public String getRefundCnt() {
            return refundCnt;
        }

        public void setRefundCnt(String refundCnt) {
            this.refundCnt = refundCnt;
        }

        public String getRefundUv() {
            return refundUv;
        }

        public void setRefundUv(String refundUv) {
            this.refundUv = refundUv;
        }
    }

    class WeChatGetshopproductdataRespProductInfo {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品图
         */
        @JsonProperty("head_img_url")
        private String headImgUrl;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品价格，单位分
         */
        @JsonProperty("price")
        private String price;
        /**
         * 商品一级类目
         */
        @JsonProperty("first_category_id")
        private String firstCategoryId;
        /**
         * 商品二级类目
         */
        @JsonProperty("second_category_id")
        private String secondCategoryId;
        /**
         * 商品三级类目
         */
        @JsonProperty("third_category_id")
        private String thirdCategoryId;
        /**
         * 详细数据
         */
        @JsonProperty("data")
        private WeChatGetshopproductdataRespProductInfoData data;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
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

        public String getPrice() {
            return price;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public String getFirstCategoryId() {
            return firstCategoryId;
        }

        public void setFirstCategoryId(String firstCategoryId) {
            this.firstCategoryId = firstCategoryId;
        }

        public String getSecondCategoryId() {
            return secondCategoryId;
        }

        public void setSecondCategoryId(String secondCategoryId) {
            this.secondCategoryId = secondCategoryId;
        }

        public String getThirdCategoryId() {
            return thirdCategoryId;
        }

        public void setThirdCategoryId(String thirdCategoryId) {
            this.thirdCategoryId = thirdCategoryId;
        }

        public WeChatGetshopproductdataRespProductInfoData getData() {
            return data;
        }

        public void setData(WeChatGetshopproductdataRespProductInfoData data) {
            this.data = data;
        }
    }

    class WeChatGetshopproductdataResp extends WeChatBaseResp {
        /**
         * 商品详细信息
         */
        @JsonProperty("product_info")
        private WeChatGetshopproductdataRespProductInfo productInfo;

        public WeChatGetshopproductdataRespProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatGetshopproductdataRespProductInfo productInfo) {
            this.productInfo = productInfo;
        }
    }

    class WeChatGetshopproductlistReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 分页参数，如果不填，默认只会返回10条商品数据
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 分页参数，如果不填，默认只会返回10条商品数据
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;

        public String getDs() {
            return ds;
        }

        public void setDs(String ds) {
            this.ds = ds;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }
    }

    class WeChatGetshopproductlistRespProductListData {
        /**
         * 成交金额，单位分
         */
        @JsonProperty("pay_gmv")
        private String payGmv;
        /**
         * 下单金额，单位分
         */
        @JsonProperty("create_gmv")
        private String createGmv;
        /**
         * 下单订单数
         */
        @JsonProperty("create_cnt")
        private String createCnt;
        /**
         * 下单人数
         */
        @JsonProperty("create_uv")
        private String createUv;
        /**
         * 下单件数
         */
        @JsonProperty("create_product_cnt")
        private String createProductCnt;
        /**
         * 成交订单数
         */
        @JsonProperty("pay_cnt")
        private String payCnt;
        /**
         * 成交人数
         */
        @JsonProperty("pay_uv")
        private String payUv;
        /**
         * 成交件数
         */
        @JsonProperty("pay_product_cnt")
        private String payProductCnt;
        /**
         * 成交金额（剔除退款）
         */
        @JsonProperty("pure_pay_gmv")
        private String purePayGmv;
        /**
         * 成交客单价（剔除退款）
         */
        @JsonProperty("pay_gmv_per_uv")
        private String payGmvPerUv;
        /**
         * 实际服务费金额，单位分
         */
        @JsonProperty("platform_actual_commission")
        private String platformActualCommission;
        /**
         * 实际达人佣金支出，单位分
         */
        @JsonProperty("finderuin_actual_commission")
        private String finderuinActualCommission;
        /**
         * 实际团长佣金支出，单位分
         */
        @JsonProperty("captain_actual_commission")
        private String captainActualCommission;
        /**
         * 预估服务费金额，单位分
         */
        @JsonProperty("platform_predict_commission")
        private String platformPredictCommission;
        /**
         * 预估达人佣金支出，单位分
         */
        @JsonProperty("finderuin_predict_commission")
        private String finderuinPredictCommission;
        /**
         * 预估团长佣金支出，单位分
         */
        @JsonProperty("captain_predict_commission")
        private String captainPredictCommission;
        /**
         * 商品点击人数
         */
        @JsonProperty("product_click_uv")
        private String productClickUv;
        /**
         * 商品点击次数
         */
        @JsonProperty("product_click_cnt")
        private String productClickCnt;
        /**
         * 成交退款金额，单位分
         */
        @JsonProperty("pay_refund_gmv")
        private String payRefundGmv;
        /**
         * 成交退款人数，单位分
         */
        @JsonProperty("pay_refund_uv")
        private String payRefundUv;
        /**
         * 成交退款率
         */
        @JsonProperty("pay_refund_ratio")
        private String payRefundRatio;
        /**
         * 退款件数
         */
        @JsonProperty("refund_gmv")
        private String refundGmv;
        /**
         * 退款件数
         */
        @JsonProperty("refund_product_cnt")
        private String refundProductCnt;
        /**
         * 退款订单数
         */
        @JsonProperty("refund_cnt")
        private String refundCnt;
        /**
         * 退款人数
         */
        @JsonProperty("refund_uv")
        private String refundUv;
        /**
         * 成交退款订单数
         */
        @JsonProperty("pay_refund_cnt")
        private String payRefundCnt;

        public String getPayGmv() {
            return payGmv;
        }

        public void setPayGmv(String payGmv) {
            this.payGmv = payGmv;
        }

        public String getCreateGmv() {
            return createGmv;
        }

        public void setCreateGmv(String createGmv) {
            this.createGmv = createGmv;
        }

        public String getCreateCnt() {
            return createCnt;
        }

        public void setCreateCnt(String createCnt) {
            this.createCnt = createCnt;
        }

        public String getCreateUv() {
            return createUv;
        }

        public void setCreateUv(String createUv) {
            this.createUv = createUv;
        }

        public String getCreateProductCnt() {
            return createProductCnt;
        }

        public void setCreateProductCnt(String createProductCnt) {
            this.createProductCnt = createProductCnt;
        }

        public String getPayCnt() {
            return payCnt;
        }

        public void setPayCnt(String payCnt) {
            this.payCnt = payCnt;
        }

        public String getPayUv() {
            return payUv;
        }

        public void setPayUv(String payUv) {
            this.payUv = payUv;
        }

        public String getPayProductCnt() {
            return payProductCnt;
        }

        public void setPayProductCnt(String payProductCnt) {
            this.payProductCnt = payProductCnt;
        }

        public String getPurePayGmv() {
            return purePayGmv;
        }

        public void setPurePayGmv(String purePayGmv) {
            this.purePayGmv = purePayGmv;
        }

        public String getPayGmvPerUv() {
            return payGmvPerUv;
        }

        public void setPayGmvPerUv(String payGmvPerUv) {
            this.payGmvPerUv = payGmvPerUv;
        }

        public String getPlatformActualCommission() {
            return platformActualCommission;
        }

        public void setPlatformActualCommission(String platformActualCommission) {
            this.platformActualCommission = platformActualCommission;
        }

        public String getFinderuinActualCommission() {
            return finderuinActualCommission;
        }

        public void setFinderuinActualCommission(String finderuinActualCommission) {
            this.finderuinActualCommission = finderuinActualCommission;
        }

        public String getCaptainActualCommission() {
            return captainActualCommission;
        }

        public void setCaptainActualCommission(String captainActualCommission) {
            this.captainActualCommission = captainActualCommission;
        }

        public String getPlatformPredictCommission() {
            return platformPredictCommission;
        }

        public void setPlatformPredictCommission(String platformPredictCommission) {
            this.platformPredictCommission = platformPredictCommission;
        }

        public String getFinderuinPredictCommission() {
            return finderuinPredictCommission;
        }

        public void setFinderuinPredictCommission(String finderuinPredictCommission) {
            this.finderuinPredictCommission = finderuinPredictCommission;
        }

        public String getCaptainPredictCommission() {
            return captainPredictCommission;
        }

        public void setCaptainPredictCommission(String captainPredictCommission) {
            this.captainPredictCommission = captainPredictCommission;
        }

        public String getProductClickUv() {
            return productClickUv;
        }

        public void setProductClickUv(String productClickUv) {
            this.productClickUv = productClickUv;
        }

        public String getProductClickCnt() {
            return productClickCnt;
        }

        public void setProductClickCnt(String productClickCnt) {
            this.productClickCnt = productClickCnt;
        }

        public String getPayRefundGmv() {
            return payRefundGmv;
        }

        public void setPayRefundGmv(String payRefundGmv) {
            this.payRefundGmv = payRefundGmv;
        }

        public String getPayRefundUv() {
            return payRefundUv;
        }

        public void setPayRefundUv(String payRefundUv) {
            this.payRefundUv = payRefundUv;
        }

        public String getPayRefundRatio() {
            return payRefundRatio;
        }

        public void setPayRefundRatio(String payRefundRatio) {
            this.payRefundRatio = payRefundRatio;
        }

        public String getRefundGmv() {
            return refundGmv;
        }

        public void setRefundGmv(String refundGmv) {
            this.refundGmv = refundGmv;
        }

        public String getRefundProductCnt() {
            return refundProductCnt;
        }

        public void setRefundProductCnt(String refundProductCnt) {
            this.refundProductCnt = refundProductCnt;
        }

        public String getRefundCnt() {
            return refundCnt;
        }

        public void setRefundCnt(String refundCnt) {
            this.refundCnt = refundCnt;
        }

        public String getRefundUv() {
            return refundUv;
        }

        public void setRefundUv(String refundUv) {
            this.refundUv = refundUv;
        }

        public String getPayRefundCnt() {
            return payRefundCnt;
        }

        public void setPayRefundCnt(String payRefundCnt) {
            this.payRefundCnt = payRefundCnt;
        }
    }

    class WeChatGetshopproductlistRespProductList {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 详细数据
         */
        @JsonProperty("data")
        private WeChatGetshopproductlistRespProductListData data;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public WeChatGetshopproductlistRespProductListData getData() {
            return data;
        }

        public void setData(WeChatGetshopproductlistRespProductListData data) {
            this.data = data;
        }
    }

    class WeChatGetshopproductlistResp extends WeChatBaseResp {
        /**
         * 商品列表
         */
        @JsonProperty("product_list")
        private List<WeChatGetshopproductlistRespProductList> productList;
        /**
         * 一共有多少条商品信息
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatGetshopproductlistRespProductList> getProductList() {
            return productList;
        }

        public void setProductList(List<WeChatGetshopproductlistRespProductList> productList) {
            this.productList = productList;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatGetshopsaleprofiledataReq {
        /**
         * 日期，格式YYYYMMDD
         */
        @JsonProperty("ds")
        private String ds;
        /**
         * 用户类型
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

    class WeChatGetshopsaleprofiledataRespDataFieldListDataList {
        /**
         * 维度指标名
         */
        @JsonProperty("dim_key")
        private String dimKey;
        /**
         * 维度指标值
         */
        @JsonProperty("dim_value")
        private String dimValue;

        public String getDimKey() {
            return dimKey;
        }

        public void setDimKey(String dimKey) {
            this.dimKey = dimKey;
        }

        public String getDimValue() {
            return dimValue;
        }

        public void setDimValue(String dimValue) {
            this.dimValue = dimValue;
        }
    }

    class WeChatGetshopsaleprofiledataRespDataFieldList {
        /**
         * 维度类别名
         */
        @JsonProperty("field_name")
        private String fieldName;
        /**
         * 指标
         */
        @JsonProperty("data_list")
        private List<WeChatGetshopsaleprofiledataRespDataFieldListDataList> dataList;

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public List<WeChatGetshopsaleprofiledataRespDataFieldListDataList> getDataList() {
            return dataList;
        }

        public void setDataList(List<WeChatGetshopsaleprofiledataRespDataFieldListDataList> dataList) {
            this.dataList = dataList;
        }
    }

    class WeChatGetshopsaleprofiledataRespData {
        /**
         * 维度列表
         */
        @JsonProperty("field_list")
        private List<WeChatGetshopsaleprofiledataRespDataFieldList> fieldList;

        public List<WeChatGetshopsaleprofiledataRespDataFieldList> getFieldList() {
            return fieldList;
        }

        public void setFieldList(List<WeChatGetshopsaleprofiledataRespDataFieldList> fieldList) {
            this.fieldList = fieldList;
        }
    }

    class WeChatGetshopsaleprofiledataResp extends WeChatBaseResp {
        /**
         * 店铺人群数据
         */
        @JsonProperty("data")
        private WeChatGetshopsaleprofiledataRespData data;

        public WeChatGetshopsaleprofiledataRespData getData() {
            return data;
        }

        public void setData(WeChatGetshopsaleprofiledataRespData data) {
            this.data = data;
        }
    }
}
