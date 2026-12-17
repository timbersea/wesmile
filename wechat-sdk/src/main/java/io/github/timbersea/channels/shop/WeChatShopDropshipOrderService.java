package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 代发单管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopDropshipOrderService {

    /**
     * 分配订单代发
     * 接口英文名：dropship_assign
     * 该接口用于分配订单给供货商代发
     */
    @POST("channels/ec/order/dropship/assign")
    WeChatDropshipAssignResp dropshipAssign(
            @Body WeChatDropshipAssignReq req);

    /**
     * 取消分配代发单
     * 接口英文名：dropship_cancel
     * 该接口用于取消分配代发单
     */
    @POST("channels/ec/order/dropship/cancel")
    WeChatDropshipCancelResp dropshipCancel(
            @Body WeChatDropshipCancelReq req);

    /**
     * 查询代发单详情
     * 接口英文名：dropship_get
     * 该接口用于查询代发单详情
     */
    @POST("channels/ec/order/dropship/get")
    WeChatDropshipGetResp dropshipGet(
            @Body WeChatDropshipGetReq req);

    /**
     * 拉取代发单列表
     * 接口英文名：dropship_list
     * 该接口用于拉取代发单列表
     */
    @POST("channels/ec/order/dropship/list")
    WeChatDropshipListResp dropshipList(
            @Body WeChatDropshipListReq req);

    /**
     * 搜索代发单
     * 接口英文名：dropship_search
     * 该接口用于搜索代发单
     */
    @POST("channels/ec/order/dropship/search")
    WeChatDropshipSearchResp dropshipSearch(
            @Body WeChatDropshipSearchReq req);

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

    class WeChatDropshipAssignReqDropshipProductList {
        /**
         * 商品spuid
         */
        @JsonProperty("spu_id")
        private String spuId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;

        public String getSpuId() {
            return spuId;
        }

        public void setSpuId(String spuId) {
            this.spuId = spuId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }
    }

    class WeChatDropshipAssignReq {
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 供货商appid
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 代发商品信息
         */
        @JsonProperty("dropship_product_list")
        private List<WeChatDropshipAssignReqDropshipProductList> dropshipProductList;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public List<WeChatDropshipAssignReqDropshipProductList> getDropshipProductList() {
            return dropshipProductList;
        }

        public void setDropshipProductList(List<WeChatDropshipAssignReqDropshipProductList> dropshipProductList) {
            this.dropshipProductList = dropshipProductList;
        }
    }

    class WeChatDropshipAssignResp extends WeChatBaseResp {
    }

    class WeChatDropshipCancelReqDropshipProductList {
        /**
         * 商品spuid
         */
        @JsonProperty("spu_id")
        private String spuId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;

        public String getSpuId() {
            return spuId;
        }

        public void setSpuId(String spuId) {
            this.spuId = spuId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }
    }

    class WeChatDropshipCancelReq {
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 代发单号
         */
        @JsonProperty("ds_order_id")
        private String dsOrderId;
        /**
         * 代发商品信息
         */
        @JsonProperty("dropship_product_list")
        private List<WeChatDropshipCancelReqDropshipProductList> dropshipProductList;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getDsOrderId() {
            return dsOrderId;
        }

        public void setDsOrderId(String dsOrderId) {
            this.dsOrderId = dsOrderId;
        }

        public List<WeChatDropshipCancelReqDropshipProductList> getDropshipProductList() {
            return dropshipProductList;
        }

        public void setDropshipProductList(List<WeChatDropshipCancelReqDropshipProductList> dropshipProductList) {
            this.dropshipProductList = dropshipProductList;
        }
    }

    class WeChatDropshipCancelResp extends WeChatBaseResp {
    }

    class WeChatDropshipGetReq {
        /**
         * 代发单号
         */
        @JsonProperty("ds_order_id")
        private String dsOrderId;

        public String getDsOrderId() {
            return dsOrderId;
        }

        public void setDsOrderId(String dsOrderId) {
            this.dsOrderId = dsOrderId;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosSkuDeliverInfo {
        /**
         * 商品发货类型：0：现货，1：全款预售
         */
        @JsonProperty("stock_type")
        private Integer stockType;
        /**
         * 预计发货时间(stock_type=1时返回该字段)
         */
        @JsonProperty("predict_delivery_time")
        private Integer predictDeliveryTime;
        /**
         * 预售类型(stock_type=1时返回该字段)
         */
        @JsonProperty("full_payment_presale_delivery_type")
        private Integer fullPaymentPresaleDeliveryType;

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }

        public Integer getPredictDeliveryTime() {
            return predictDeliveryTime;
        }

        public void setPredictDeliveryTime(Integer predictDeliveryTime) {
            this.predictDeliveryTime = predictDeliveryTime;
        }

        public Integer getFullPaymentPresaleDeliveryType() {
            return fullPaymentPresaleDeliveryType;
        }

        public void setFullPaymentPresaleDeliveryType(Integer fullPaymentPresaleDeliveryType) {
            this.fullPaymentPresaleDeliveryType = fullPaymentPresaleDeliveryType;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosDropshipInfo {
        /**
         * 代发单号
         */
        @JsonProperty("ds_order_id")
        private Integer dsOrderId;
        /**
         * 发货状态
         */
        @JsonProperty("delivery_status")
        private Integer deliveryStatus;
        /**
         * 售后状态，1：售后中
         */
        @JsonProperty("aftersale_status")
        private Integer aftersaleStatus;
        /**
         * 取消时间，秒级时间戳
         */
        @JsonProperty("cancel_time")
        private Integer cancelTime;
        /**
         * 取消原因，1：售后，2：商家取消代发
         */
        @JsonProperty("cancel_scene")
        private Integer cancelScene;
        /**
         * 换货申请状态， 3：等待商家处理
         */
        @JsonProperty("preshipment_change_sku_state")
        private Integer preshipmentChangeSkuState;

        public Integer getDsOrderId() {
            return dsOrderId;
        }

        public void setDsOrderId(Integer dsOrderId) {
            this.dsOrderId = dsOrderId;
        }

        public Integer getDeliveryStatus() {
            return deliveryStatus;
        }

        public void setDeliveryStatus(Integer deliveryStatus) {
            this.deliveryStatus = deliveryStatus;
        }

        public Integer getAftersaleStatus() {
            return aftersaleStatus;
        }

        public void setAftersaleStatus(Integer aftersaleStatus) {
            this.aftersaleStatus = aftersaleStatus;
        }

        public Integer getCancelTime() {
            return cancelTime;
        }

        public void setCancelTime(Integer cancelTime) {
            this.cancelTime = cancelTime;
        }

        public Integer getCancelScene() {
            return cancelScene;
        }

        public void setCancelScene(Integer cancelScene) {
            this.cancelScene = cancelScene;
        }

        public Integer getPreshipmentChangeSkuState() {
            return preshipmentChangeSkuState;
        }

        public void setPreshipmentChangeSkuState(Integer preshipmentChangeSkuState) {
            this.preshipmentChangeSkuState = preshipmentChangeSkuState;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfos {
        /**
         * 商品spuid
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * sku小图
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
        /**
         * sku数量
         */
        @JsonProperty("sku_cnt")
        private Integer skuCnt;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品编码
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 商品外部spuid
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商品外部skuid
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 区域库存id
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 商品发货信息
         */
        @JsonProperty("sku_deliver_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosSkuDeliverInfo skuDeliverInfo;
        /**
         * 商品发货时效，超时此时间未发货即为发货超时
         */
        @JsonProperty("delivery_deadline")
        private Integer deliveryDeadline;
        /**
         * 是否赠品，非必填，赠品商品返回，1:是赠品
         */
        @JsonProperty("is_free_gift")
        private Integer isFreeGift;
        /**
         * 商品常量编号，订单内商品唯一标识，下单后不会发生变化，可用
         * 于判断商品是否更换款式
         */
        @JsonProperty("product_unique_id")
        private String productUniqueId;
        /**
         * 代发相关信息
         */
        @JsonProperty("dropship_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosDropshipInfo dropshipInfo;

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

        public Integer getSkuCnt() {
            return skuCnt;
        }

        public void setSkuCnt(Integer skuCnt) {
            this.skuCnt = skuCnt;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosSkuDeliverInfo getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosSkuDeliverInfo skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getDeliveryDeadline() {
            return deliveryDeadline;
        }

        public void setDeliveryDeadline(Integer deliveryDeadline) {
            this.deliveryDeadline = deliveryDeadline;
        }

        public Integer getIsFreeGift() {
            return isFreeGift;
        }

        public void setIsFreeGift(Integer isFreeGift) {
            this.isFreeGift = isFreeGift;
        }

        public String getProductUniqueId() {
            return productUniqueId;
        }

        public void setProductUniqueId(String productUniqueId) {
            this.productUniqueId = productUniqueId;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosDropshipInfo getDropshipInfo() {
            return dropshipInfo;
        }

        public void setDropshipInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfosDropshipInfo dropshipInfo) {
            this.dropshipInfo = dropshipInfo;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo {
        /**
         * 脱敏手机号
         */
        @JsonProperty("real_tel_number")
        private String realTelNumber;
        /**
         * 完整的虚拟号码
         */
        @JsonProperty("virtual_tel_number")
        private String virtualTelNumber;
        /**
         * 主动兑换虚拟号码次数
         */
        @JsonProperty("get_virtual_tel_cnt")
        private Integer getVirtualTelCnt;
        /**
         * 主动兑换的虚拟号码过期时间
         */
        @JsonProperty("virtual_tel_expire_time")
        private Integer virtualTelExpireTime;

        public String getRealTelNumber() {
            return realTelNumber;
        }

        public void setRealTelNumber(String realTelNumber) {
            this.realTelNumber = realTelNumber;
        }

        public String getVirtualTelNumber() {
            return virtualTelNumber;
        }

        public void setVirtualTelNumber(String virtualTelNumber) {
            this.virtualTelNumber = virtualTelNumber;
        }

        public Integer getGetVirtualTelCnt() {
            return getVirtualTelCnt;
        }

        public void setGetVirtualTelCnt(Integer getVirtualTelCnt) {
            this.getVirtualTelCnt = getVirtualTelCnt;
        }

        public Integer getVirtualTelExpireTime() {
            return virtualTelExpireTime;
        }

        public void setVirtualTelExpireTime(Integer virtualTelExpireTime) {
            this.virtualTelExpireTime = virtualTelExpireTime;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfo {
        /**
         * 收货人姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 省份
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 城市
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 区
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细地址
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 国家码，已废弃，请勿使用
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 联系方式
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 门牌号码
         */
        @JsonProperty("house_number")
        private String houseNumber;
        /**
         * 虚拟发货订单联系方式(deliver_method=1时返回)
         */
        @JsonProperty("virtual_order_tel_number")
        private String virtualOrderTelNumber;
        /**
         * 额外的联系方式信息（虚拟号码相关）
         */
        @JsonProperty("tel_number_ext_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo telNumberExtInfo;
        /**
         * 0：不使用虚拟号码，1：使用虚拟号码
         */
        @JsonProperty("use_tel_number")
        private Integer useTelNumber;
        /**
         * 标识当前店铺下一个唯一的用户收货地址
         */
        @JsonProperty("hash_code")
        private String hashCode;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountyName() {
            return countyName;
        }

        public void setCountyName(String countyName) {
            this.countyName = countyName;
        }

        public String getDetailInfo() {
            return detailInfo;
        }

        public void setDetailInfo(String detailInfo) {
            this.detailInfo = detailInfo;
        }

        public String getNationalCode() {
            return nationalCode;
        }

        public void setNationalCode(String nationalCode) {
            this.nationalCode = nationalCode;
        }

        public String getTelNumber() {
            return telNumber;
        }

        public void setTelNumber(String telNumber) {
            this.telNumber = telNumber;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }

        public String getVirtualOrderTelNumber() {
            return virtualOrderTelNumber;
        }

        public void setVirtualOrderTelNumber(String virtualOrderTelNumber) {
            this.virtualOrderTelNumber = virtualOrderTelNumber;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo getTelNumberExtInfo() {
            return telNumberExtInfo;
        }

        public void setTelNumberExtInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo telNumberExtInfo) {
            this.telNumberExtInfo = telNumberExtInfo;
        }

        public Integer getUseTelNumber() {
            return useTelNumber;
        }

        public void setUseTelNumber(Integer useTelNumber) {
            this.useTelNumber = useTelNumber;
        }

        public String getHashCode() {
            return hashCode;
        }

        public void setHashCode(String hashCode) {
            this.hashCode = hashCode;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoProductInfos {
        /**
         * 商品spuid
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商品数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;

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

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddressT {
        /**
         * 脱敏手机号
         */
        @JsonProperty("real_tel_number")
        private String realTelNumber;
        /**
         * 完整的虚拟号码
         */
        @JsonProperty("virtual_tel_number")
        private String virtualTelNumber;
        /**
         * 主动兑换虚拟号码次数
         */
        @JsonProperty("get_virtual_tel_cnt")
        private Integer getVirtualTelCnt;
        /**
         * 主动兑换的虚拟号码过期时间
         */
        @JsonProperty("virtual_tel_expire_time")
        private Integer virtualTelExpireTime;

        public String getRealTelNumber() {
            return realTelNumber;
        }

        public void setRealTelNumber(String realTelNumber) {
            this.realTelNumber = realTelNumber;
        }

        public String getVirtualTelNumber() {
            return virtualTelNumber;
        }

        public void setVirtualTelNumber(String virtualTelNumber) {
            this.virtualTelNumber = virtualTelNumber;
        }

        public Integer getGetVirtualTelCnt() {
            return getVirtualTelCnt;
        }

        public void setGetVirtualTelCnt(Integer getVirtualTelCnt) {
            this.getVirtualTelCnt = getVirtualTelCnt;
        }

        public Integer getVirtualTelExpireTime() {
            return virtualTelExpireTime;
        }

        public void setVirtualTelExpireTime(Integer virtualTelExpireTime) {
            this.virtualTelExpireTime = virtualTelExpireTime;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddress {
        /**
         * 收货人姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 省份
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 城市
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 区
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细地址
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 国家码，已废弃，请勿使用
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 联系方式
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 门牌号码
         */
        @JsonProperty("house_number")
        private String houseNumber;
        /**
         * 虚拟发货订单联系方式(deliver_method=1时返回)
         */
        @JsonProperty("virtual_order_tel_number")
        private String virtualOrderTelNumber;
        /**
         * 额外的联系方式信息（虚拟号码相关）
         */
        @JsonProperty("tel_number_ext_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddressT telNumberExtInfo;
        /**
         * 0：不使用虚拟号码，1：使用虚拟号码
         */
        @JsonProperty("use_tel_number")
        private Integer useTelNumber;
        /**
         * 标识当前店铺下一个唯一的用户收货地址
         */
        @JsonProperty("hash_code")
        private String hashCode;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountyName() {
            return countyName;
        }

        public void setCountyName(String countyName) {
            this.countyName = countyName;
        }

        public String getDetailInfo() {
            return detailInfo;
        }

        public void setDetailInfo(String detailInfo) {
            this.detailInfo = detailInfo;
        }

        public String getNationalCode() {
            return nationalCode;
        }

        public void setNationalCode(String nationalCode) {
            this.nationalCode = nationalCode;
        }

        public String getTelNumber() {
            return telNumber;
        }

        public void setTelNumber(String telNumber) {
            this.telNumber = telNumber;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }

        public String getVirtualOrderTelNumber() {
            return virtualOrderTelNumber;
        }

        public void setVirtualOrderTelNumber(String virtualOrderTelNumber) {
            this.virtualOrderTelNumber = virtualOrderTelNumber;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddressT getTelNumberExtInfo() {
            return telNumberExtInfo;
        }

        public void setTelNumberExtInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddressT telNumberExtInfo) {
            this.telNumberExtInfo = telNumberExtInfo;
        }

        public Integer getUseTelNumber() {
            return useTelNumber;
        }

        public void setUseTelNumber(Integer useTelNumber) {
            this.useTelNumber = useTelNumber;
        }

        public String getHashCode() {
            return hashCode;
        }

        public void setHashCode(String hashCode) {
            this.hashCode = hashCode;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfo {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 包裹中商品信息
         */
        @JsonProperty("product_infos")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoProductInfos productInfos;
        /**
         * 快递公司名称
         */
        @JsonProperty("delivery_name")
        private String deliveryName;
        /**
         * 发货时间，秒级时间戳
         */
        @JsonProperty("delivery_time")
        private Integer deliveryTime;
        /**
         * 配送方式
         */
        @JsonProperty("deliver_type")
        private Integer deliverType;
        /**
         * 发货地址
         */
        @JsonProperty("delivery_address")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddress deliveryAddress;

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoProductInfos getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoProductInfos productInfos) {
            this.productInfos = productInfos;
        }

        public String getDeliveryName() {
            return deliveryName;
        }

        public void setDeliveryName(String deliveryName) {
            this.deliveryName = deliveryName;
        }

        public Integer getDeliveryTime() {
            return deliveryTime;
        }

        public void setDeliveryTime(Integer deliveryTime) {
            this.deliveryTime = deliveryTime;
        }

        public Integer getDeliverType() {
            return deliverType;
        }

        public void setDeliverType(Integer deliverType) {
            this.deliverType = deliverType;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddress getDeliveryAddress() {
            return deliveryAddress;
        }

        public void setDeliveryAddress(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfoDeliveryAddress deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfo {
        /**
         * 地址信息
         */
        @JsonProperty("address_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfo addressInfo;
        /**
         * 发货物流信息
         */
        @JsonProperty("delivery_product_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfo deliveryProductInfo;
        /**
         * 发货完成时间，秒级时间戳
         */
        @JsonProperty("ship_done_time")
        private Integer shipDoneTime;
        /**
         * 订单发货方式，0：普通物流，1/3：虚拟发货，由商品的同名字段
         * 决定
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfo getDeliveryProductInfo() {
            return deliveryProductInfo;
        }

        public void setDeliveryProductInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfoDeliveryProductInfo deliveryProductInfo) {
            this.deliveryProductInfo = deliveryProductInfo;
        }

        public Integer getShipDoneTime() {
            return shipDoneTime;
        }

        public void setShipDoneTime(Integer shipDoneTime) {
            this.shipDoneTime = shipDoneTime;
        }

        public Integer getDeliverMethod() {
            return deliverMethod;
        }

        public void setDeliverMethod(Integer deliverMethod) {
            this.deliverMethod = deliverMethod;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailExtInfo {
        /**
         * 用户备注
         */
        @JsonProperty("customer_notes")
        private String customerNotes;
        /**
         * 商家备注
         */
        @JsonProperty("merchant_notes")
        private String merchantNotes;
        /**
         * 礼物备注
         */
        @JsonProperty("present_notes")
        private String presentNotes;

        public String getCustomerNotes() {
            return customerNotes;
        }

        public void setCustomerNotes(String customerNotes) {
            this.customerNotes = customerNotes;
        }

        public String getMerchantNotes() {
            return merchantNotes;
        }

        public void setMerchantNotes(String merchantNotes) {
            this.merchantNotes = merchantNotes;
        }

        public String getPresentNotes() {
            return presentNotes;
        }

        public void setPresentNotes(String presentNotes) {
            this.presentNotes = presentNotes;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailGreetingCardInfo {
        /**
         * 贺卡落款，用户选填
         */
        @JsonProperty("giver_name")
        private String giverName;
        /**
         * 贺卡称谓，用户选填
         */
        @JsonProperty("receiver_name")
        private String receiverName;
        /**
         * 贺卡内容，用户必填
         */
        @JsonProperty("greeting_message")
        private String greetingMessage;

        public String getGiverName() {
            return giverName;
        }

        public void setGiverName(String giverName) {
            this.giverName = giverName;
        }

        public String getReceiverName() {
            return receiverName;
        }

        public void setReceiverName(String receiverName) {
            this.receiverName = receiverName;
        }

        public String getGreetingMessage() {
            return greetingMessage;
        }

        public void setGreetingMessage(String greetingMessage) {
            this.greetingMessage = greetingMessage;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetailCustomInfo {
        /**
         * 定制图片，custom_type=2时返回
         */
        @JsonProperty("custom_img_url")
        private String customImgUrl;
        /**
         * 定制文字，custom_type=1时返回
         */
        @JsonProperty("custom_word")
        private String customWord;
        /**
         * 定制类型
         */
        @JsonProperty("custom_type")
        private Integer customType;
        /**
         * 定制预览图片，开启了定制预览时返回
         */
        @JsonProperty("custom_preview_img_url")
        private String customPreviewImgUrl;

        public String getCustomImgUrl() {
            return customImgUrl;
        }

        public void setCustomImgUrl(String customImgUrl) {
            this.customImgUrl = customImgUrl;
        }

        public String getCustomWord() {
            return customWord;
        }

        public void setCustomWord(String customWord) {
            this.customWord = customWord;
        }

        public Integer getCustomType() {
            return customType;
        }

        public void setCustomType(Integer customType) {
            this.customType = customType;
        }

        public String getCustomPreviewImgUrl() {
            return customPreviewImgUrl;
        }

        public void setCustomPreviewImgUrl(String customPreviewImgUrl) {
            this.customPreviewImgUrl = customPreviewImgUrl;
        }
    }

    class WeChatDropshipGetRespDropshipOrderDropshipOrderDetail {
        /**
         * 商品信息
         */
        @JsonProperty("product_infos")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfos productInfos;
        /**
         * 发货信息
         */
        @JsonProperty("delivery_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfo deliveryInfo;
        /**
         * 扩展信息
         */
        @JsonProperty("ext_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailExtInfo extInfo;
        /**
         * 需代写的商品贺卡信息
         */
        @JsonProperty("greeting_card_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailGreetingCardInfo greetingCardInfo;
        /**
         * 商品定制信息
         */
        @JsonProperty("custom_info")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetailCustomInfo customInfo;

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfos getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailProductInfos productInfos) {
            this.productInfos = productInfos;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfo getDeliveryInfo() {
            return deliveryInfo;
        }

        public void setDeliveryInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailDeliveryInfo deliveryInfo) {
            this.deliveryInfo = deliveryInfo;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailExtInfo extInfo) {
            this.extInfo = extInfo;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailGreetingCardInfo getGreetingCardInfo() {
            return greetingCardInfo;
        }

        public void setGreetingCardInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailGreetingCardInfo greetingCardInfo) {
            this.greetingCardInfo = greetingCardInfo;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetailCustomInfo getCustomInfo() {
            return customInfo;
        }

        public void setCustomInfo(WeChatDropshipGetRespDropshipOrderDropshipOrderDetailCustomInfo customInfo) {
            this.customInfo = customInfo;
        }
    }

    class WeChatDropshipGetRespDropshipOrder {
        /**
         * 代发单号
         */
        @JsonProperty("ds_order_id")
        private Integer dsOrderId;
        /**
         * 秒级时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 秒级时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 代发单状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 供货商appid
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 供货商名称
         */
        @JsonProperty("supplier_name")
        private String supplierName;
        /**
         * 关联订单号
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 代发单详情
         */
        @JsonProperty("dropship_order_detail")
        private WeChatDropshipGetRespDropshipOrderDropshipOrderDetail dropshipOrderDetail;

        public Integer getDsOrderId() {
            return dsOrderId;
        }

        public void setDsOrderId(Integer dsOrderId) {
            this.dsOrderId = dsOrderId;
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

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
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

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public WeChatDropshipGetRespDropshipOrderDropshipOrderDetail getDropshipOrderDetail() {
            return dropshipOrderDetail;
        }

        public void setDropshipOrderDetail(WeChatDropshipGetRespDropshipOrderDropshipOrderDetail dropshipOrderDetail) {
            this.dropshipOrderDetail = dropshipOrderDetail;
        }
    }

    class WeChatDropshipGetResp extends WeChatBaseResp {
        /**
         * 代发单结构
         */
        @JsonProperty("dropship_order")
        private WeChatDropshipGetRespDropshipOrder dropshipOrder;

        public WeChatDropshipGetRespDropshipOrder getDropshipOrder() {
            return dropshipOrder;
        }

        public void setDropshipOrder(WeChatDropshipGetRespDropshipOrder dropshipOrder) {
            this.dropshipOrder = dropshipOrder;
        }
    }

    class WeChatDropshipListReqCreateTimeRange {
        /**
         * 秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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
    }

    class WeChatDropshipListReqPageInfo {
        /**
         * 游标，从0开始
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 分页大小，<= 100
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 分页标识，代替offset，分页性能更优（首页传空，后续用resp返
         * 回的next_page设置）
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;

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

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatDropshipListReqUpdateTimeRange {
        /**
         * 秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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
    }

    class WeChatDropshipListReq {
        /**
         * 订单号，非必填，可根据订单号反查代发单
         * 非必填
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 供货商appid
         * 非必填
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 代发单状态
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 代发单创建时间范围
         * 非必填
         */
        @JsonProperty("create_time_range")
        private WeChatDropshipListReqCreateTimeRange createTimeRange;
        /**
         * 分页参数，上一页请求返回
         * 非必填
         */
        @JsonProperty("page_info")
        private WeChatDropshipListReqPageInfo pageInfo;
        /**
         * 代发单更新时间范围
         * 非必填
         */
        @JsonProperty("update_time_range")
        private WeChatDropshipListReqUpdateTimeRange updateTimeRange;

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public WeChatDropshipListReqCreateTimeRange getCreateTimeRange() {
            return createTimeRange;
        }

        public void setCreateTimeRange(WeChatDropshipListReqCreateTimeRange createTimeRange) {
            this.createTimeRange = createTimeRange;
        }

        public WeChatDropshipListReqPageInfo getPageInfo() {
            return pageInfo;
        }

        public void setPageInfo(WeChatDropshipListReqPageInfo pageInfo) {
            this.pageInfo = pageInfo;
        }

        public WeChatDropshipListReqUpdateTimeRange getUpdateTimeRange() {
            return updateTimeRange;
        }

        public void setUpdateTimeRange(WeChatDropshipListReqUpdateTimeRange updateTimeRange) {
            this.updateTimeRange = updateTimeRange;
        }
    }

    class WeChatDropshipListRespNextPage {
        /**
         * 游标，从0开始
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 分页大小，<= 100
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 分页标识，代替offset，分页性能更优（首页传空，后续用resp返
         * 回的next_page设置）
         */
        @JsonProperty("next_key")
        private String nextKey;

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

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatDropshipListResp extends WeChatBaseResp {
        /**
         * 代发单号列表
         */
        @JsonProperty("ds_order_id_list")
        private List<Integer> dsOrderIdList;
        /**
         * 分页参数，下一页请求返回
         */
        @JsonProperty("next_page")
        private WeChatDropshipListRespNextPage nextPage;
        /**
         * 总数
         */
        @JsonProperty("total")
        private Integer total;
        /**
         * 是否还有下一页, true:有下一页；false:已经结束，没有下一页
         * 。
         */
        @JsonProperty("has_more")
        private Boolean hasMore;

        public List<Integer> getDsOrderIdList() {
            return dsOrderIdList;
        }

        public void setDsOrderIdList(List<Integer> dsOrderIdList) {
            this.dsOrderIdList = dsOrderIdList;
        }

        public WeChatDropshipListRespNextPage getNextPage() {
            return nextPage;
        }

        public void setNextPage(WeChatDropshipListRespNextPage nextPage) {
            this.nextPage = nextPage;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }
    }

    class WeChatDropshipSearchReqSearchConditionCreateTimeRange {
        /**
         * 秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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
    }

    class WeChatDropshipSearchReqSearchConditionOrderCreateTimeRange {
        /**
         * 秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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
    }

    class WeChatDropshipSearchReqSearchConditionUpdateTimeRange {
        /**
         * 秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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
    }

    class WeChatDropshipSearchReqSearchCondition {
        /**
         * 订单号，非必填，可根据订单号反查代发单
         * 非必填
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 供货商appid
         * 非必填
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 代发单状态
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 代发单创建时间范围
         * 非必填
         */
        @JsonProperty("create_time_range")
        private WeChatDropshipSearchReqSearchConditionCreateTimeRange createTimeRange;
        /**
         * 运单号，只可独立查询
         * 非必填
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 订单下单时间范围
         * 非必填
         */
        @JsonProperty("order_create_time_range")
        private WeChatDropshipSearchReqSearchConditionOrderCreateTimeRange orderCreateTimeRange;
        /**
         * 商品编码
         * 非必填
         */
        @JsonProperty("product_code")
        private String productCode;
        /**
         * 商品名称
         * 非必填
         */
        @JsonProperty("spu_name")
        private String spuName;
        /**
         * 供货商名称
         * 非必填
         */
        @JsonProperty("supplier_appname")
        private String supplierAppname;
        /**
         * 商家备注
         * 非必填
         */
        @JsonProperty("merchant_notes")
        private String merchantNotes;
        /**
         * 代发单更新时间范围
         * 非必填
         */
        @JsonProperty("update_time_range")
        private WeChatDropshipSearchReqSearchConditionUpdateTimeRange updateTimeRange;

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public WeChatDropshipSearchReqSearchConditionCreateTimeRange getCreateTimeRange() {
            return createTimeRange;
        }

        public void setCreateTimeRange(WeChatDropshipSearchReqSearchConditionCreateTimeRange createTimeRange) {
            this.createTimeRange = createTimeRange;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public WeChatDropshipSearchReqSearchConditionOrderCreateTimeRange getOrderCreateTimeRange() {
            return orderCreateTimeRange;
        }

        public void setOrderCreateTimeRange(WeChatDropshipSearchReqSearchConditionOrderCreateTimeRange orderCreateTimeRange) {
            this.orderCreateTimeRange = orderCreateTimeRange;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public String getSpuName() {
            return spuName;
        }

        public void setSpuName(String spuName) {
            this.spuName = spuName;
        }

        public String getSupplierAppname() {
            return supplierAppname;
        }

        public void setSupplierAppname(String supplierAppname) {
            this.supplierAppname = supplierAppname;
        }

        public String getMerchantNotes() {
            return merchantNotes;
        }

        public void setMerchantNotes(String merchantNotes) {
            this.merchantNotes = merchantNotes;
        }

        public WeChatDropshipSearchReqSearchConditionUpdateTimeRange getUpdateTimeRange() {
            return updateTimeRange;
        }

        public void setUpdateTimeRange(WeChatDropshipSearchReqSearchConditionUpdateTimeRange updateTimeRange) {
            this.updateTimeRange = updateTimeRange;
        }
    }

    class WeChatDropshipSearchReqPageInfo {
        /**
         * 游标，从0开始
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 分页大小，<= 10
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 分页标识，代替offset，分页性能更优
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;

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

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatDropshipSearchReq {
        /**
         * 搜索条件
         */
        @JsonProperty("search_condition")
        private WeChatDropshipSearchReqSearchCondition searchCondition;
        /**
         * 分页参数，上一页请求返回
         * 非必填
         */
        @JsonProperty("page_info")
        private WeChatDropshipSearchReqPageInfo pageInfo;

        public WeChatDropshipSearchReqSearchCondition getSearchCondition() {
            return searchCondition;
        }

        public void setSearchCondition(WeChatDropshipSearchReqSearchCondition searchCondition) {
            this.searchCondition = searchCondition;
        }

        public WeChatDropshipSearchReqPageInfo getPageInfo() {
            return pageInfo;
        }

        public void setPageInfo(WeChatDropshipSearchReqPageInfo pageInfo) {
            this.pageInfo = pageInfo;
        }
    }

    class WeChatDropshipSearchRespNextPage {
        /**
         * 游标，从0开始
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 分页大小，<= 100
         */
        @JsonProperty("limit")
        private Integer limit;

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

    class WeChatDropshipSearchResp extends WeChatBaseResp {
        /**
         * 代发单号列表
         */
        @JsonProperty("ds_order_id_list")
        private List<Integer> dsOrderIdList;
        /**
         * 分页参数，下一页请求返回
         */
        @JsonProperty("next_page")
        private WeChatDropshipSearchRespNextPage nextPage;
        /**
         * 总数
         */
        @JsonProperty("total")
        private Integer total;
        /**
         * 是否还有下一页, true:有下一页；false:已经结束，没有下一页
         * 。
         */
        @JsonProperty("has_more")
        private Boolean hasMore;

        public List<Integer> getDsOrderIdList() {
            return dsOrderIdList;
        }

        public void setDsOrderIdList(List<Integer> dsOrderIdList) {
            this.dsOrderIdList = dsOrderIdList;
        }

        public WeChatDropshipSearchRespNextPage getNextPage() {
            return nextPage;
        }

        public void setNextPage(WeChatDropshipSearchRespNextPage nextPage) {
            this.nextPage = nextPage;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }
    }
}
