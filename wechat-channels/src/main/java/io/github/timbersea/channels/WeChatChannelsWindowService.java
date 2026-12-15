package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 橱窗管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsWindowService {

    /**
     * 上架商品到橱窗
     * 接口英文名：addwindowproduct
     * 通过该接口可将商品上架到橱窗。由于橱窗中自营商品的上下架状态会自动同步为商品在店铺中的状态，该api已无实际作用。
     */
    @POST("channels/ec/window/product/add")
    WeChatAddwindowproductResp addwindowproduct(
            @Body WeChatAddwindowproductReq req);

    /**
     * 获取橱窗商品详情
     * 接口英文名：getwindowproduct
     * 通过该接口可获取橱窗商品详情。 增加 leaf_category_id 字段（与 third_category_id 同级），表示叶子类目（品类）ID，旧的 third_category_id 最终会下掉，请尽快迁移
     */
    @POST("channels/ec/window/product/get")
    WeChatGetwindowproductResp getwindowproduct(
            @Body WeChatGetwindowproductReq req);

    /**
     * 获取已添加到橱窗的商品列表
     * 接口英文名：getwindowproductlist
     * 通过该接口可获取已添加到橱窗的商品列表。
     */
    @POST("channels/ec/window/product/list/get")
    WeChatGetwindowproductlistResp getwindowproductlist(
            @Body WeChatGetwindowproductlistReq req);

    /**
     * 下架橱窗商品
     * 接口英文名：offwindowproduct
     * 通过该接口可将橱窗商品进行下架。由于目前橱窗中自营商品的上下架状态会自动同步为商品在店铺中的状态，该api已无实际作用
     */
    @POST("channels/ec/window/product/off")
    WeChatOffwindowproductResp offwindowproduct(
            @Body WeChatOffwindowproductReq req);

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

    class WeChatAddwindowproductReq {
        /**
         * 橱窗商品ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品来源店铺的appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 是否需要在个人橱窗页隐藏 (默认为false)
         * 非必填
         */
        @JsonProperty("is_hide_for_window")
        private Boolean isHideForWindow;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Boolean getIsHideForWindow() {
            return isHideForWindow;
        }

        public void setIsHideForWindow(Boolean isHideForWindow) {
            this.isHideForWindow = isHideForWindow;
        }
    }

    class WeChatAddwindowproductResp extends WeChatBaseResp {
    }

    class WeChatGetwindowproductReq {
        /**
         * 橱窗商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品来源店铺的appid，need_cps_product为true时可留空, 否则
         * 必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 是否查询带货商品
         * 非必填
         */
        @JsonProperty("need_cps_product")
        private String needCpsProduct;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getNeedCpsProduct() {
            return needCpsProduct;
        }

        public void setNeedCpsProduct(String needCpsProduct) {
            this.needCpsProduct = needCpsProduct;
        }
    }

    class WeChatGetwindowproductRespProductPagePath {
        /**
         * 商品详情半屏页、全屏页所属appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 商品详情半屏页path
         */
        @JsonProperty("half_page_path")
        private String halfPagePath;
        /**
         * 商品详情全屏页path
         */
        @JsonProperty("full_page_path")
        private String fullPagePath;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getHalfPagePath() {
            return halfPagePath;
        }

        public void setHalfPagePath(String halfPagePath) {
            this.halfPagePath = halfPagePath;
        }

        public String getFullPagePath() {
            return fullPagePath;
        }

        public void setFullPagePath(String fullPagePath) {
            this.fullPagePath = fullPagePath;
        }
    }

    class WeChatGetwindowproductRespProductBannedDetails {
        /**
         * 禁售原因，枚举值详情请参考下文
         */
        @JsonProperty("reason")
        private Integer reason;
        /**
         * 未申请售卖对应商品类目时带有，需要申请的类目ID
         */
        @JsonProperty("need_apply_category_id")
        private String needApplyCategoryId;
        /**
         * 未申请售卖对应商品类目时带有，需要申请的类目名
         */
        @JsonProperty("need_apply_category_name")
        private String needApplyCategoryName;

        public Integer getReason() {
            return reason;
        }

        public void setReason(Integer reason) {
            this.reason = reason;
        }

        public String getNeedApplyCategoryId() {
            return needApplyCategoryId;
        }

        public void setNeedApplyCategoryId(String needApplyCategoryId) {
            this.needApplyCategoryId = needApplyCategoryId;
        }

        public String getNeedApplyCategoryName() {
            return needApplyCategoryName;
        }

        public void setNeedApplyCategoryName(String needApplyCategoryName) {
            this.needApplyCategoryName = needApplyCategoryName;
        }
    }

    class WeChatGetwindowproductRespProductBranchInfo {
        /**
         * 分店ID
         */
        @JsonProperty("branch_id")
        private Integer branchId;
        /**
         * 分店名
         */
        @JsonProperty("branch_name")
        private String branchName;
        /**
         * 分店状态，枚举值详情请参考下文
         */
        @JsonProperty("branch_status")
        private Integer branchStatus;

        public Integer getBranchId() {
            return branchId;
        }

        public void setBranchId(Integer branchId) {
            this.branchId = branchId;
        }

        public String getBranchName() {
            return branchName;
        }

        public void setBranchName(String branchName) {
            this.branchName = branchName;
        }

        public Integer getBranchStatus() {
            return branchStatus;
        }

        public void setBranchStatus(Integer branchStatus) {
            this.branchStatus = branchStatus;
        }
    }

    class WeChatGetwindowproductRespProductLimitDiscountInfo {
        /**
         * 是否有生效中的抢购活动
         */
        @JsonProperty("is_effect")
        private Boolean isEffect;
        /**
         * 抢购价
         */
        @JsonProperty("discount_price")
        private Integer discountPrice;
        /**
         * 抢购活动结束时间(毫秒时间戳)
         */
        @JsonProperty("end_time_ms")
        private String endTimeMs;
        /**
         * 抢购剩余库存
         */
        @JsonProperty("stock")
        private Integer stock;

        public Boolean getIsEffect() {
            return isEffect;
        }

        public void setIsEffect(Boolean isEffect) {
            this.isEffect = isEffect;
        }

        public Integer getDiscountPrice() {
            return discountPrice;
        }

        public void setDiscountPrice(Integer discountPrice) {
            this.discountPrice = discountPrice;
        }

        public String getEndTimeMs() {
            return endTimeMs;
        }

        public void setEndTimeMs(String endTimeMs) {
            this.endTimeMs = endTimeMs;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }
    }

    class WeChatGetwindowproductRespProduct {
        /**
         * 对于自营商品为橱窗商品ID; 对于带货商品为带货商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 对于自营商品为商家侧外部商品ID; 对于带货商品则为商品在货源
         * 店铺的商品ID
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品头图url
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 商品所属三级类目ID
         */
        @JsonProperty("third_category_id")
        private String thirdCategoryId;
        /**
         * 商品所属叶子类目（品类）ID
         */
        @JsonProperty("leaf_category_id")
        private String leafCategoryId;
        /**
         * 商品状态,枚举值详情请参考下文
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 价格区间最大值(单位分) （市场价，原价）
         */
        @JsonProperty("market_price")
        private Integer marketPrice;
        /**
         * 价格区间最小值(单位分) (销售价)
         */
        @JsonProperty("selling_price")
        private Integer sellingPrice;
        /**
         * 剩余库存
         */
        @JsonProperty("stock")
        private Integer stock;
        /**
         * 销量
         */
        @JsonProperty("sales")
        private Integer sales;
        /**
         * 商品来源店铺的appid(非带货商品才拥有)
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * page_path
         */
        @JsonProperty("page_path")
        private WeChatGetwindowproductRespProductPagePath pagePath;
        /**
         * 商品所属电商平台ID
         */
        @JsonProperty("platform_id")
        private Integer platformId;
        /**
         * 商品所属电商平台名
         */
        @JsonProperty("platform_name")
        private String platformName;
        /**
         * 是否在个人橱窗页隐藏
         */
        @JsonProperty("is_hide_for_window")
        private Boolean isHideForWindow;
        /**
         * 商品是否处于禁止售卖的状态
         */
        @JsonProperty("banned")
        private Boolean banned;
        /**
         * banned_details
         */
        @JsonProperty("banned_details")
        private WeChatGetwindowproductRespProductBannedDetails bannedDetails;
        /**
         * branch_info
         */
        @JsonProperty("branch_info")
        private WeChatGetwindowproductRespProductBranchInfo branchInfo;
        /**
         * limit_discount_info
         */
        @JsonProperty("limit_discount_info")
        private WeChatGetwindowproductRespProductLimitDiscountInfo limitDiscountInfo;
        /**
         * 对于带货商品会返回, 代表所属计划的类型请参考下文
         */
        @JsonProperty("cps_item_type")
        private Integer cpsItemType;
        /**
         * 用于在小程序跳转小店场景添加商品时传递跟佣信息
         */
        @JsonProperty("product_promotion_link")
        private String productPromotionLink;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getThirdCategoryId() {
            return thirdCategoryId;
        }

        public void setThirdCategoryId(String thirdCategoryId) {
            this.thirdCategoryId = thirdCategoryId;
        }

        public String getLeafCategoryId() {
            return leafCategoryId;
        }

        public void setLeafCategoryId(String leafCategoryId) {
            this.leafCategoryId = leafCategoryId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getMarketPrice() {
            return marketPrice;
        }

        public void setMarketPrice(Integer marketPrice) {
            this.marketPrice = marketPrice;
        }

        public Integer getSellingPrice() {
            return sellingPrice;
        }

        public void setSellingPrice(Integer sellingPrice) {
            this.sellingPrice = sellingPrice;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public Integer getSales() {
            return sales;
        }

        public void setSales(Integer sales) {
            this.sales = sales;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public WeChatGetwindowproductRespProductPagePath getPagePath() {
            return pagePath;
        }

        public void setPagePath(WeChatGetwindowproductRespProductPagePath pagePath) {
            this.pagePath = pagePath;
        }

        public Integer getPlatformId() {
            return platformId;
        }

        public void setPlatformId(Integer platformId) {
            this.platformId = platformId;
        }

        public String getPlatformName() {
            return platformName;
        }

        public void setPlatformName(String platformName) {
            this.platformName = platformName;
        }

        public Boolean getIsHideForWindow() {
            return isHideForWindow;
        }

        public void setIsHideForWindow(Boolean isHideForWindow) {
            this.isHideForWindow = isHideForWindow;
        }

        public Boolean getBanned() {
            return banned;
        }

        public void setBanned(Boolean banned) {
            this.banned = banned;
        }

        public WeChatGetwindowproductRespProductBannedDetails getBannedDetails() {
            return bannedDetails;
        }

        public void setBannedDetails(WeChatGetwindowproductRespProductBannedDetails bannedDetails) {
            this.bannedDetails = bannedDetails;
        }

        public WeChatGetwindowproductRespProductBranchInfo getBranchInfo() {
            return branchInfo;
        }

        public void setBranchInfo(WeChatGetwindowproductRespProductBranchInfo branchInfo) {
            this.branchInfo = branchInfo;
        }

        public WeChatGetwindowproductRespProductLimitDiscountInfo getLimitDiscountInfo() {
            return limitDiscountInfo;
        }

        public void setLimitDiscountInfo(WeChatGetwindowproductRespProductLimitDiscountInfo limitDiscountInfo) {
            this.limitDiscountInfo = limitDiscountInfo;
        }

        public Integer getCpsItemType() {
            return cpsItemType;
        }

        public void setCpsItemType(Integer cpsItemType) {
            this.cpsItemType = cpsItemType;
        }

        public String getProductPromotionLink() {
            return productPromotionLink;
        }

        public void setProductPromotionLink(String productPromotionLink) {
            this.productPromotionLink = productPromotionLink;
        }
    }

    class WeChatGetwindowproductRespCpsProducts {
        /**
         * 对于自营商品为橱窗商品ID; 对于带货商品为带货商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 对于自营商品为商家侧外部商品ID; 对于带货商品则为商品在货源
         * 店铺的商品ID
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品头图url
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 商品所属三级类目ID
         */
        @JsonProperty("third_category_id")
        private String thirdCategoryId;
        /**
         * 商品所属叶子类目（品类）ID
         */
        @JsonProperty("leaf_category_id")
        private String leafCategoryId;
        /**
         * 商品状态,枚举值详情请参考下文
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 价格区间最大值(单位分) （市场价，原价）
         */
        @JsonProperty("market_price")
        private Integer marketPrice;
        /**
         * 价格区间最小值(单位分) (销售价)
         */
        @JsonProperty("selling_price")
        private Integer sellingPrice;
        /**
         * 剩余库存
         */
        @JsonProperty("stock")
        private Integer stock;
        /**
         * 销量
         */
        @JsonProperty("sales")
        private Integer sales;
        /**
         * 商品来源店铺的appid(非带货商品才拥有)
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 商品所属电商平台ID
         */
        @JsonProperty("platform_id")
        private Integer platformId;
        /**
         * 商品所属电商平台名
         */
        @JsonProperty("platform_name")
        private String platformName;
        /**
         * 是否在个人橱窗页隐藏
         */
        @JsonProperty("is_hide_for_window")
        private Boolean isHideForWindow;
        /**
         * 商品是否处于禁止售卖的状态
         */
        @JsonProperty("banned")
        private Boolean banned;
        /**
         * 对于带货商品会返回, 代表所属计划的类型请参考下文
         */
        @JsonProperty("cps_item_type")
        private Integer cpsItemType;
        /**
         * 用于在小程序跳转小店场景添加商品时传递跟佣信息
         */
        @JsonProperty("product_promotion_link")
        private String productPromotionLink;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getThirdCategoryId() {
            return thirdCategoryId;
        }

        public void setThirdCategoryId(String thirdCategoryId) {
            this.thirdCategoryId = thirdCategoryId;
        }

        public String getLeafCategoryId() {
            return leafCategoryId;
        }

        public void setLeafCategoryId(String leafCategoryId) {
            this.leafCategoryId = leafCategoryId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getMarketPrice() {
            return marketPrice;
        }

        public void setMarketPrice(Integer marketPrice) {
            this.marketPrice = marketPrice;
        }

        public Integer getSellingPrice() {
            return sellingPrice;
        }

        public void setSellingPrice(Integer sellingPrice) {
            this.sellingPrice = sellingPrice;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public Integer getSales() {
            return sales;
        }

        public void setSales(Integer sales) {
            this.sales = sales;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getPlatformId() {
            return platformId;
        }

        public void setPlatformId(Integer platformId) {
            this.platformId = platformId;
        }

        public String getPlatformName() {
            return platformName;
        }

        public void setPlatformName(String platformName) {
            this.platformName = platformName;
        }

        public Boolean getIsHideForWindow() {
            return isHideForWindow;
        }

        public void setIsHideForWindow(Boolean isHideForWindow) {
            this.isHideForWindow = isHideForWindow;
        }

        public Boolean getBanned() {
            return banned;
        }

        public void setBanned(Boolean banned) {
            this.banned = banned;
        }

        public Integer getCpsItemType() {
            return cpsItemType;
        }

        public void setCpsItemType(Integer cpsItemType) {
            this.cpsItemType = cpsItemType;
        }

        public String getProductPromotionLink() {
            return productPromotionLink;
        }

        public void setProductPromotionLink(String productPromotionLink) {
            this.productPromotionLink = productPromotionLink;
        }
    }

    class WeChatGetwindowproductResp extends WeChatBaseResp {
        /**
         * 橱窗商品详情，结构体详情请参考Product
         */
        @JsonProperty("product")
        private WeChatGetwindowproductRespProduct product;
        /**
         * 橱窗中的带货商品详情(详见"关于橱窗中的带货商品")
         */
        @JsonProperty("cps_products")
        private List<WeChatGetwindowproductRespCpsProducts> cpsProducts;

        public WeChatGetwindowproductRespProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatGetwindowproductRespProduct product) {
            this.product = product;
        }

        public List<WeChatGetwindowproductRespCpsProducts> getCpsProducts() {
            return cpsProducts;
        }

        public void setCpsProducts(List<WeChatGetwindowproductRespCpsProducts> cpsProducts) {
            this.cpsProducts = cpsProducts;
        }
    }

    class WeChatGetwindowproductlistReq {
        /**
         * 用于指定查询某个店铺来源的商品
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 用于指定查询属于某个分店ID下的商品
         * 非必填
         */
        @JsonProperty("branch_id")
        private Integer branchId;
        /**
         * 单页商品数（不超过200）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 页面下标，下标从1开始，默认为1
         * 非必填
         */
        @JsonProperty("page_index")
        private Integer pageIndex;
        /**
         * 由上次请求返回，顺序翻页时需要传入, 会从上次返回的结果往后
         * 翻一页（填了该值后page_index不生效）
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否需要返回满足筛选条件的商品总数
         * 非必填
         */
        @JsonProperty("need_total_num")
        private String needTotalNum;
        /**
         * 是否仅查询橱窗中的带货商品
         * 非必填
         */
        @JsonProperty("query_cps_product")
        private String queryCpsProduct;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getBranchId() {
            return branchId;
        }

        public void setBranchId(Integer branchId) {
            this.branchId = branchId;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public Integer getPageIndex() {
            return pageIndex;
        }

        public void setPageIndex(Integer pageIndex) {
            this.pageIndex = pageIndex;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public String getNeedTotalNum() {
            return needTotalNum;
        }

        public void setNeedTotalNum(String needTotalNum) {
            this.needTotalNum = needTotalNum;
        }

        public String getQueryCpsProduct() {
            return queryCpsProduct;
        }

        public void setQueryCpsProduct(String queryCpsProduct) {
            this.queryCpsProduct = queryCpsProduct;
        }
    }

    class WeChatGetwindowproductlistRespProducts {
        /**
         * 橱窗商品id，对于带货商品则为带货商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 对于自营商品会返回，代表商品来源店铺的appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 对于带货商品会返回, 代表商品在货源小店中的商品id
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商品来源,枚举值详情请参考下文
         */
        @JsonProperty("product_source")
        private Integer productSource;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public Integer getProductSource() {
            return productSource;
        }

        public void setProductSource(Integer productSource) {
            this.productSource = productSource;
        }
    }

    class WeChatGetwindowproductlistResp extends WeChatBaseResp {
        /**
         * products
         */
        @JsonProperty("products")
        private WeChatGetwindowproductlistRespProducts products;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 商品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public WeChatGetwindowproductlistRespProducts getProducts() {
            return products;
        }

        public void setProducts(WeChatGetwindowproductlistRespProducts products) {
            this.products = products;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatOffwindowproductReq {
        /**
         * 橱窗商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品来源店铺的appid
         */
        @JsonProperty("appid")
        private String appid;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatOffwindowproductResp extends WeChatBaseResp {
    }
}
