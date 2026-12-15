package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 自动分配设置接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopDropshipAutoAssignService {

    /**
     * 获取分配方式
     * 接口英文名：get_distribution
     * 本接口用于获取分配方式
     */
    @POST("channels/ec/supplier/relation/get_distribute")
    WeChatGetDistributionResp getDistribution();

    /**
     * 设置全店订单手动分配
     * 接口英文名：set_manually_distribution
     * 本接口用于设置全店订单手动分配，对新增订单生效。设置生效前产生的存量订单维持原有分配方式。
     */
    @POST("channels/ec/supplier/relation/set_manually_distribute")
    WeChatSetManuallyDistributionResp setManuallyDistribution();

    /**
     * 设置全店订单自动分配
     * 接口英文名：set_all_distribution
     * 本接口用于设置全店新增订单，自动分配给单一供货商。设置生效前产生的存量订单维持原有分配方式。
     */
    @POST("channels/ec/supplier/relation/set_all_distribution")
    WeChatSetAllDistributionResp setAllDistribution(
            @Body WeChatSetAllDistributionReq req);

    /**
     * 设置按商品自动分配
     * 接口英文名：set_product_distribution
     * 本接口用于设置按商品ID自动分配给指定供货商，对新增订单生效。设置生效前产生的存量订单维持原有分配方式。
     */
    @POST("channels/ec/supplier/relation/set_product_distribute")
    WeChatSetProductDistributionResp setProductDistribution(
            @Body WeChatSetProductDistributionReq req);

    /**
     * 获取商品对应的自动分配供货商
     * 接口英文名：get_product_default_distribution
     * 本接口用于根据商品ID，获取其对应的自动分配供货商
     */
    @POST("channels/ec/supplier/relation/get_product_default_distribute")
    WeChatGetProductDefaultDistributionResp getProductDefaultDistribution(
            @Body WeChatGetProductDefaultDistributionReq req);

    /**
     * 获取按商品自动分配的商品列表
     * 接口英文名：get_product_list
     * 本接口用于获取按商品自动分配的商品列表
     */
    @POST("channels/ec/supplier/relation/get_product_list")
    WeChatGetProductListResp getProductList(
            @Body WeChatGetProductListReq req);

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

    class WeChatGetDistributionResp extends WeChatBaseResp {
        /**
         * 分配类型
         */
        @JsonProperty("distribute_type")
        private Integer distributeType;
        /**
         * 全店订单自动分配的供货商appid
         */
        @JsonProperty("all_supplier_appid")
        private String allSupplierAppid;
        /**
         * 全店订单自动分配的供货商名称
         */
        @JsonProperty("all_distribute_supplier_name")
        private String allDistributeSupplierName;

        public Integer getDistributeType() {
            return distributeType;
        }

        public void setDistributeType(Integer distributeType) {
            this.distributeType = distributeType;
        }

        public String getAllSupplierAppid() {
            return allSupplierAppid;
        }

        public void setAllSupplierAppid(String allSupplierAppid) {
            this.allSupplierAppid = allSupplierAppid;
        }

        public String getAllDistributeSupplierName() {
            return allDistributeSupplierName;
        }

        public void setAllDistributeSupplierName(String allDistributeSupplierName) {
            this.allDistributeSupplierName = allDistributeSupplierName;
        }
    }

    class WeChatSetManuallyDistributionResp extends WeChatBaseResp {
    }

    class WeChatSetAllDistributionReq {
        /**
         * 全店订单自动分配给该供货商
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }
    }

    class WeChatSetAllDistributionResp extends WeChatBaseResp {
    }

    class WeChatSetProductDistributionReqList {
        /**
         * 供货商appid
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 该商品是否自动分配给该供货商; 当is_distribute = false时取
         * 消分配给供货商
         */
        @JsonProperty("is_distribute")
        private Boolean isDistribute;
        /**
         * 设置主赠品同步模式(默认同步),当apply_to_gift = true 时强制
         * 同步主品自动分配关系给赠品; 此参数不填时不变更主赠品同步模
         * 式
         * 非必填
         */
        @JsonProperty("apply_to_gift")
        private Boolean applyToGift;

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Boolean getIsDistribute() {
            return isDistribute;
        }

        public void setIsDistribute(Boolean isDistribute) {
            this.isDistribute = isDistribute;
        }

        public Boolean getApplyToGift() {
            return applyToGift;
        }

        public void setApplyToGift(Boolean applyToGift) {
            this.applyToGift = applyToGift;
        }
    }

    class WeChatSetProductDistributionReq {
        /**
         * 设置列表
         */
        @JsonProperty("list")
        private List<WeChatSetProductDistributionReqList> list;

        public List<WeChatSetProductDistributionReqList> getList() {
            return list;
        }

        public void setList(List<WeChatSetProductDistributionReqList> list) {
            this.list = list;
        }
    }

    class WeChatSetProductDistributionResp extends WeChatBaseResp {
    }

    class WeChatGetProductDefaultDistributionReq {
        /**
         * 商品id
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

    class WeChatGetProductDefaultDistributionResp extends WeChatBaseResp {
        /**
         * 是否存在已设置自动分配的供货商
         */
        @JsonProperty("exist_default_supplier")
        private Boolean existDefaultSupplier;
        /**
         * 设置自动分配的供货商appid，当且仅当exist_default_supplier
         * = true时有意义
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;

        public Boolean getExistDefaultSupplier() {
            return existDefaultSupplier;
        }

        public void setExistDefaultSupplier(Boolean existDefaultSupplier) {
            this.existDefaultSupplier = existDefaultSupplier;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }
    }

    class WeChatGetProductListReq {
        /**
         * 是否过滤distribute_status
         * 非必填
         */
        @JsonProperty("is_filter_distribute_status")
        private Boolean isFilterDistributeStatus;
        /**
         * 分配状态，当且仅当is_filter_distribute_status = true时生效
         * 非必填
         */
        @JsonProperty("distribute_status")
        private Integer distributeStatus;
        /**
         * 是否过滤supplier_appid
         * 非必填
         */
        @JsonProperty("is_filter_supplier_appid")
        private Boolean isFilterSupplierAppid;
        /**
         * 供货商appid，当且仅当is_filter_supplier_appid = true时有效
         * 非必填
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 单页数量
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 偏移量，分页用
         * 非必填
         */
        @JsonProperty("page_context")
        private String pageContext;

        public Boolean getIsFilterDistributeStatus() {
            return isFilterDistributeStatus;
        }

        public void setIsFilterDistributeStatus(Boolean isFilterDistributeStatus) {
            this.isFilterDistributeStatus = isFilterDistributeStatus;
        }

        public Integer getDistributeStatus() {
            return distributeStatus;
        }

        public void setDistributeStatus(Integer distributeStatus) {
            this.distributeStatus = distributeStatus;
        }

        public Boolean getIsFilterSupplierAppid() {
            return isFilterSupplierAppid;
        }

        public void setIsFilterSupplierAppid(Boolean isFilterSupplierAppid) {
            this.isFilterSupplierAppid = isFilterSupplierAppid;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public String getPageContext() {
            return pageContext;
        }

        public void setPageContext(String pageContext) {
            this.pageContext = pageContext;
        }
    }

    class WeChatGetProductListRespList {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 分配状态
         */
        @JsonProperty("distribute_status")
        private Integer distributeStatus;
        /**
         * 供货商appid，当且仅当distribute_status = 0时有意义
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 供货商名称，当且仅当distribute_status = 0时有意义
         */
        @JsonProperty("supplier_name")
        private String supplierName;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getDistributeStatus() {
            return distributeStatus;
        }

        public void setDistributeStatus(Integer distributeStatus) {
            this.distributeStatus = distributeStatus;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public String getSupplierName() {
            return supplierName;
        }

        public void setSupplierName(String supplierName) {
            this.supplierName = supplierName;
        }
    }

    class WeChatGetProductListResp extends WeChatBaseResp {
        /**
         * 偏移量，分页用
         */
        @JsonProperty("page_context")
        private String pageContext;
        /**
         * 总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 商品列表
         */
        @JsonProperty("list")
        private WeChatGetProductListRespList list;

        public String getPageContext() {
            return pageContext;
        }

        public void setPageContext(String pageContext) {
            this.pageContext = pageContext;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public WeChatGetProductListRespList getList() {
            return list;
        }

        public void setList(WeChatGetProductListRespList list) {
            this.list = list;
        }
    }
}
