package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 售后单接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopAftersaleOrderService {

    /**
     * 获取售后单
     * 接口英文名：getaftersaleorder
     * 通过该接口可以获取微信小店的售后单 相关事件通知： [售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/getaftersaleorder")
    WeChatGetaftersaleorderResp getaftersaleorder(
            @Body WeChatGetaftersaleorderReq req);

    /**
     * 同意售后
     * 接口英文名：acceptapply
     * 通过该接口可以在微信小店售后管理中进行同意售后操作 相关事件通知： [售后单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/acceptapply")
    WeChatAcceptapplyResp acceptapply(
            @Body WeChatAcceptapplyReq req);

    /**
     * 换货发货
     * 接口英文名：acceptexchangereship
     * 在微信小店售后的换货场景中，收到用户退货后，可以通过该接口进行发货 相关事件通知： [售后单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/acceptexchangereship")
    WeChatAcceptexchangereshipResp acceptexchangereship(
            @Body WeChatAcceptexchangereshipReq req);

    /**
     * 售后单兑换虚拟号
     * 接口英文名：applyvirtualtelnum
     * 可通过该接口用售后单兑换虚拟号。
     */
    @POST("channels/ec/aftersale/applyvirtualtelnum")
    WeChatApplyvirtualtelnumResp applyvirtualtelnum(
            @Body WeChatApplyvirtualtelnumReq req);

    /**
     * 代用户发起售后
     * 接口英文名：genaftersaleorder
     * 通过该接口，商家可以代用户发起售后 相关事件通知： [售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/genaftersaleorder")
    WeChatGenaftersaleorderResp genaftersaleorder(
            @Body WeChatGenaftersaleorderReq req);

    /**
     * 获取售后单列表
     * 接口英文名：getaftersalelist
     * 通过该接口可以获取微信小店的售后单列表 相关事件通知： [售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/getaftersalelist")
    WeChatGetaftersalelistResp getaftersalelist(
            @Body WeChatGetaftersalelistReq req);

    /**
     * 商家协商
     * 接口英文名：merchantupdateaftersale
     * 通过该接口可以在微信小店售后管理中进行商家协商操作 相关事件通知：[售后单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/merchantupdateaftersale")
    WeChatMerchantupdateaftersaleResp merchantupdateaftersale(
            @Body WeChatMerchantupdateaftersaleReq req);

    /**
     * 获取全量售后原因
     * 接口英文名：getaftersalereason
     * 通过该接口可以获取微信小店的全量售后原因
     */
    @POST("channels/ec/aftersale/reason/get")
    WeChatGetaftersalereasonResp getaftersalereason();

    /**
     * 拒绝售后
     * 接口英文名：rejectapply
     * 通过该接口可以在微信小店售后管理中进行拒绝售后操作 相关事件通知：[售后单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/rejectapply")
    WeChatRejectapplyResp rejectapply(
            @Body WeChatRejectapplyReq req);

    /**
     * 换货拒绝发货
     * 接口英文名：rejectexchangereship
     * 在微信小店售后的换货场景中，收到用户退货后，可以通过该接口拒绝发货 相关事件通知：[售后单更新通知]
     * (/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/rejectexchangereship")
    WeChatRejectexchangereshipResp rejectexchangereship(
            @Body WeChatRejectexchangereshipReq req);

    /**
     * 获取拒绝售后原因
     * 接口英文名：getaftersalerejectreason
     * 通过该接口可以获取微信小店的拒绝售后原因 相关事件通知：[售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/rejectreason/get")
    WeChatGetaftersalerejectreasonResp getaftersalerejectreason();

    /**
     * 上传退款凭证
     * 接口英文名：uploadrefundcertificate
     * 通过该接口可以将退款凭证上传至微信小店 相关事件通知：[售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update)
     */
    @POST("channels/ec/aftersale/uploadrefundcertificate")
    WeChatUploadrefundcertificateResp uploadrefundcertificate(
            @Body WeChatUploadrefundcertificateReq req);

    /**
     * 代用户发起退差价
     * 接口英文名：refundpricediff
     * 通过该接口，商家可以代用户发起退差价
     */
    @POST("channels/ec/aftersale/refundpricediff")
    WeChatRefundpricediffResp refundpricediff(
            @Body WeChatRefundpricediffReq req);

    /**
     * 商家处理极速换货用户退货
     * 接口英文名：handlefastexchangereceipt
     * 极速换货场景，商家通过该接口可以在微信小店售后管理中进行用户退货的同意确认和拒绝确认的操作
     */
    @POST("channels/ec/aftersale/handlefastexchangereceipt")
    WeChatHandlefastexchangereceiptResp handlefastexchangereceipt(
            @Body WeChatHandlefastexchangereceiptReq req);

    /**
     * 查询可换货列表
     * 接口英文名：mmecapi_getexchangeableskulist
     * 通过该接口，商家可以代获取订单商品支持换货的sku列表
     */
    @POST("channels/ec/aftersale/getexchangeableskulist")
    WeChatMmecapiGetexchangeableskulistResp mmecapiGetexchangeableskulist(
            @Body WeChatMmecapiGetexchangeableskulistReq req);

    /**
     * 商家补寄发货
     * 接口英文名：merchantreship
     * 通过该接口，商家可以补寄发货。
     */
    @POST("channels/ec/aftersale/merchantreship")
    WeChatMerchantreshipResp merchantreship(
            @Body WeChatMerchantreshipReq req);

    /**
     * 商家更新补寄物流信息
     * 接口英文名：merchantupdatereshipexpress
     * 通过该接口，商家可以更新补寄物流信息。
     */
    @POST("channels/ec/aftersale/merchantupdatereshipexpress")
    WeChatMerchantupdatereshipexpressResp merchantupdatereshipexpress(
            @Body WeChatMerchantupdatereshipexpressReq req);

    /**
     * 按订单获取可选售后原因
     * 接口英文名：mmecapi_getaftersalereasonbyorder
     * 本接口按订单 + 商品返回「当前可选」的售后原因，范围与用户在小店发起售后时看到的一致。当前用于商家协商修改售后原因场景
     */
    @POST("channels/ec/aftersale/reason/getbyorder")
    WeChatMmecapiGetaftersalereasonbyorderResp mmecapiGetaftersalereasonbyorder(
            @Body WeChatMmecapiGetaftersalereasonbyorderReq req);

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

    class WeChatGetaftersaleorderReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderProductInfoGiftProductList {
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
        /**
         * 退款数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 商品skucode
         */
        @JsonProperty("sku_code")
        private String skuCode;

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

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherListTimesList {
        /**
         * 次卡id（次级别key）
         */
        @JsonProperty("serial_id")
        private String serialId;
        /**
         * 退款金额，单位分
         */
        @JsonProperty("amount")
        private Integer amount;

        public String getSerialId() {
            return serialId;
        }

        public void setSerialId(String serialId) {
            this.serialId = serialId;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherList {
        /**
         * 本地券券码（券级别key）
         */
        @JsonProperty("vourcher_code")
        private String vourcherCode;
        /**
         * 券退款金额，单位分
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 次卡次数明细（仅次卡券有值，普通券为空）
         */
        @JsonProperty("times_list")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherListTimesList> timesList;

        public String getVourcherCode() {
            return vourcherCode;
        }

        public void setVourcherCode(String vourcherCode) {
            this.vourcherCode = vourcherCode;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherListTimesList> getTimesList() {
            return timesList;
        }

        public void setTimesList(List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherListTimesList> timesList) {
            this.timesList = timesList;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderProductInfo {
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
        /**
         * 售后数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 是否极速退款
         */
        @JsonProperty("fast_refund")
        private Boolean fastRefund;
        /**
         * 赠品信息
         */
        @JsonProperty("gift_product_list")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoGiftProductList> giftProductList;
        /**
         * 商品skucode
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 本地生活券退款明细
         */
        @JsonProperty("voucher_list")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherList> voucherList;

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

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Boolean getFastRefund() {
            return fastRefund;
        }

        public void setFastRefund(Boolean fastRefund) {
            this.fastRefund = fastRefund;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoGiftProductList> getGiftProductList() {
            return giftProductList;
        }

        public void setGiftProductList(List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoGiftProductList> giftProductList) {
            this.giftProductList = giftProductList;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherList> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<WeChatGetaftersaleorderRespAfterSaleOrderProductInfoVoucherList> voucherList) {
            this.voucherList = voucherList;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderRefundInfo {
        /**
         * 退款金额（分）
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 标明售后单退款直接原因
         */
        @JsonProperty("refund_reason")
        private Integer refundReason;
        /**
         * 平台优惠退款金额
         */
        @JsonProperty("platform_discount_return_amount")
        private Integer platformDiscountReturnAmount;
        /**
         * 是否使用运费险小额保障退款
         */
        @JsonProperty("is_low_price_insurance_refund")
        private Boolean isLowPriceInsuranceRefund;
        /**
         * 是否最终由运费险出资
         */
        @JsonProperty("is_final_refund_by_insurance")
        private Boolean isFinalRefundByInsurance;

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public Integer getRefundReason() {
            return refundReason;
        }

        public void setRefundReason(Integer refundReason) {
            this.refundReason = refundReason;
        }

        public Integer getPlatformDiscountReturnAmount() {
            return platformDiscountReturnAmount;
        }

        public void setPlatformDiscountReturnAmount(Integer platformDiscountReturnAmount) {
            this.platformDiscountReturnAmount = platformDiscountReturnAmount;
        }

        public Boolean getIsLowPriceInsuranceRefund() {
            return isLowPriceInsuranceRefund;
        }

        public void setIsLowPriceInsuranceRefund(Boolean isLowPriceInsuranceRefund) {
            this.isLowPriceInsuranceRefund = isLowPriceInsuranceRefund;
        }

        public Boolean getIsFinalRefundByInsurance() {
            return isFinalRefundByInsurance;
        }

        public void setIsFinalRefundByInsurance(Boolean isFinalRefundByInsurance) {
            this.isFinalRefundByInsurance = isFinalRefundByInsurance;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderReturnInfoAddressInfo {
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
         * 国标收货地址第一级地址
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 门牌号
         */
        @JsonProperty("house_number")
        private String houseNumber;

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
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderReturnInfo {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 物流公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 物流公司名称
         */
        @JsonProperty("delivery_name")
        private String deliveryName;
        /**
         * 退回方式：0-无物流 1-自行寄回 2-上门取件
         */
        @JsonProperty("return_type")
        private Integer returnType;
        /**
         * 退货地址信息
         */
        @JsonProperty("address_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderReturnInfoAddressInfo addressInfo;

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

        public String getDeliveryName() {
            return deliveryName;
        }

        public void setDeliveryName(String deliveryName) {
            this.deliveryName = deliveryName;
        }

        public Integer getReturnType() {
            return returnType;
        }

        public void setReturnType(Integer returnType) {
            this.returnType = returnType;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderReturnInfoAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatGetaftersaleorderRespAfterSaleOrderReturnInfoAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderMerchantUploadInfo {
        /**
         * 拒绝原因
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 退款凭证
         */
        @JsonProperty("refund_certificates")
        private List<String> refundCertificates;

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public List<String> getRefundCertificates() {
            return refundCertificates;
        }

        public void setRefundCertificates(List<String> refundCertificates) {
            this.refundCertificates = refundCertificates;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderRefundResp {
        /**
         * 错误码
         */
        @JsonProperty("code")
        private String code;
        /**
         * 状态码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 描述
         */
        @JsonProperty("message")
        private String message;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeProductInfo {
        /**
         * 商品spuid
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 旧商品skuid
         */
        @JsonProperty("old_sku_id")
        private String oldSkuId;
        /**
         * 新商品skuid
         */
        @JsonProperty("new_sku_id")
        private String newSkuId;
        /**
         * 数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 旧商品价格
         */
        @JsonProperty("old_sku_price")
        private Integer oldSkuPrice;
        /**
         * 新商品价格
         */
        @JsonProperty("new_sku_price")
        private Integer newSkuPrice;
        /**
         * 旧商品skucode
         */
        @JsonProperty("old_sku_code")
        private String oldSkuCode;
        /**
         * 新商品skucode
         */
        @JsonProperty("new_sku_code")
        private String newSkuCode;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getOldSkuId() {
            return oldSkuId;
        }

        public void setOldSkuId(String oldSkuId) {
            this.oldSkuId = oldSkuId;
        }

        public String getNewSkuId() {
            return newSkuId;
        }

        public void setNewSkuId(String newSkuId) {
            this.newSkuId = newSkuId;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public Integer getOldSkuPrice() {
            return oldSkuPrice;
        }

        public void setOldSkuPrice(Integer oldSkuPrice) {
            this.oldSkuPrice = oldSkuPrice;
        }

        public Integer getNewSkuPrice() {
            return newSkuPrice;
        }

        public void setNewSkuPrice(Integer newSkuPrice) {
            this.newSkuPrice = newSkuPrice;
        }

        public String getOldSkuCode() {
            return oldSkuCode;
        }

        public void setOldSkuCode(String oldSkuCode) {
            this.oldSkuCode = oldSkuCode;
        }

        public String getNewSkuCode() {
            return newSkuCode;
        }

        public void setNewSkuCode(String newSkuCode) {
            this.newSkuCode = newSkuCode;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfoUserAddressInfo {
        /**
         * 脱敏后的收货人姓名，订单deliver_method=0必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 省份，订单deliver_method=0必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 城市，订单deliver_method=0必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 区
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细地址，订单deliver_method=0必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 国家码
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 普通订单联系方式，订单deliver_method=0必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 门牌号码
         */
        @JsonProperty("house_number")
        private String houseNumber;
        /**
         * 虚拟商品订单联系方式，虚拟商品订单必填(deliver_method=1)
         */
        @JsonProperty("virtual_order_tel_number")
        private String virtualOrderTelNumber;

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
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfo {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 物流公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 物流公司名称
         */
        @JsonProperty("delivery_name")
        private String deliveryName;
        /**
         * 地址信息
         */
        @JsonProperty("user_address_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfoUserAddressInfo userAddressInfo;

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

        public String getDeliveryName() {
            return deliveryName;
        }

        public void setDeliveryName(String deliveryName) {
            this.deliveryName = deliveryName;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfoUserAddressInfo getUserAddressInfo() {
            return userAddressInfo;
        }

        public void setUserAddressInfo(WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfoUserAddressInfo userAddressInfo) {
            this.userAddressInfo = userAddressInfo;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderVirtualTelNumInfo {
        /**
         * 虚拟号码
         */
        @JsonProperty("virtual_tel_number")
        private String virtualTelNumber;
        /**
         * 虚拟号码过期时间
         */
        @JsonProperty("virtual_tel_expire_time")
        private Integer virtualTelExpireTime;

        public String getVirtualTelNumber() {
            return virtualTelNumber;
        }

        public void setVirtualTelNumber(String virtualTelNumber) {
            this.virtualTelNumber = virtualTelNumber;
        }

        public Integer getVirtualTelExpireTime() {
            return virtualTelExpireTime;
        }

        public void setVirtualTelExpireTime(Integer virtualTelExpireTime) {
            this.virtualTelExpireTime = virtualTelExpireTime;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaInfos {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("media_type")
        private Integer mediaType;
        /**
         * media_type=1 时表示用户举证图片，media_type=2 时表示用户举
         * 证视频的封面，通过 mediaid 获取数据
         */
        @JsonProperty("picture_media_id")
        private String pictureMediaId;
        /**
         * media_type=2 时生效，用户举证的视频数据，通过 mediaid 获取
         * 数据
         */
        @JsonProperty("video_media_id")
        private String videoMediaId;
        /**
         * media_type=2 时生效，视频时长，单位为秒
         */
        @JsonProperty("video_play_length")
        private Integer videoPlayLength;

        public Integer getMediaType() {
            return mediaType;
        }

        public void setMediaType(Integer mediaType) {
            this.mediaType = mediaType;
        }

        public String getPictureMediaId() {
            return pictureMediaId;
        }

        public void setPictureMediaId(String pictureMediaId) {
            this.pictureMediaId = pictureMediaId;
        }

        public String getVideoMediaId() {
            return videoMediaId;
        }

        public void setVideoMediaId(String videoMediaId) {
            this.videoMediaId = videoMediaId;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesPicture {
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

    class WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesVideo {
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

    class WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFiles {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesVideo video;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFilesVideo video) {
            this.video = video;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderDetails {
        /**
         * 用户申请售后描述
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 用户是否收到货
         */
        @JsonProperty("receive_product")
        private Boolean receiveProduct;
        /**
         * 用户举证多媒体信息（旧字段，推荐使用  INLINECODE_18 ）。C2
         * C 存储的多媒体不在此字段返回
         */
        @JsonProperty("media_infos")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaInfos> mediaInfos;
        /**
         * 用户举证多媒体信息列表，包含图片和视频（含 C2C 存储的多媒
         * 体），推荐使用
         */
        @JsonProperty("media_files")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFiles> mediaFiles;

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Boolean getReceiveProduct() {
            return receiveProduct;
        }

        public void setReceiveProduct(Boolean receiveProduct) {
            this.receiveProduct = receiveProduct;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaInfos> getMediaInfos() {
            return mediaInfos;
        }

        public void setMediaInfos(List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaInfos> mediaInfos) {
            this.mediaInfos = mediaInfos;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatGetaftersaleorderRespAfterSaleOrderDetailsMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesPicture {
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

    class WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesVideo {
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

    class WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFiles {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时有值
         */
        @JsonProperty("picture")
        private WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时有值
         */
        @JsonProperty("video")
        private WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesVideo video;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFilesVideo video) {
            this.video = video;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetail {
        /**
         * 协商类型。参考商家协商
         */
        @JsonProperty("merchant_update_type")
        private Integer merchantUpdateType;
        /**
         * 协商原因。参考商家协商
         */
        @JsonProperty("update_reason_type")
        private Integer updateReasonType;
        /**
         * 协商描述。参考商家协商
         */
        @JsonProperty("merchant_update_desc")
        private String merchantUpdateDesc;
        /**
         * 协商前售后类型。1:退款；2:退货退款；3:换货。
         */
        @JsonProperty("old_after_sale_type")
        private Integer oldAfterSaleType;
        /**
         * 协商后售后类型。在用户同意后生效，用户同意前，所有操作按协
         * 商前售后类型处理。1:退款；2:退货退款；3:换货。
         */
        @JsonProperty("new_after_sale_type")
        private Integer newAfterSaleType;
        /**
         * 协商前售后金额。单位为分
         */
        @JsonProperty("old_after_sale_amount")
        private Integer oldAfterSaleAmount;
        /**
         * 协商后售后金额。在用户同意后生效，用户同意前，所有操作按协
         * 商前售后金额处理。
         */
        @JsonProperty("new_after_sale_amount")
        private Integer newAfterSaleAmount;
        /**
         * 协商凭证图片信息（旧字段，推荐使用  INLINECODE_25 ）。C2C
         * 存储的多媒体不在此字段返回
         */
        @JsonProperty("media_ids")
        private List<Integer> mediaIds;
        /**
         * 协商凭证多媒体信息列表，包含图片和视频（含 C2C 存储的多媒
         * 体），推荐使用
         */
        @JsonProperty("media_files")
        private List<WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFiles> mediaFiles;
        /**
         * 协商前（用户申请时）的售后原因 ID
         */
        @JsonProperty("old_reason")
        private String oldReason;
        /**
         * 协商后的售后原因 ID；未修改原因时等于 old_reason
         */
        @JsonProperty("new_reason")
        private String newReason;
        /**
         * 协商前售后原因文案
         */
        @JsonProperty("old_reason_text")
        private String oldReasonText;
        /**
         * 协商后售后原因文案
         */
        @JsonProperty("new_reason_text")
        private String newReasonText;

        public Integer getMerchantUpdateType() {
            return merchantUpdateType;
        }

        public void setMerchantUpdateType(Integer merchantUpdateType) {
            this.merchantUpdateType = merchantUpdateType;
        }

        public Integer getUpdateReasonType() {
            return updateReasonType;
        }

        public void setUpdateReasonType(Integer updateReasonType) {
            this.updateReasonType = updateReasonType;
        }

        public String getMerchantUpdateDesc() {
            return merchantUpdateDesc;
        }

        public void setMerchantUpdateDesc(String merchantUpdateDesc) {
            this.merchantUpdateDesc = merchantUpdateDesc;
        }

        public Integer getOldAfterSaleType() {
            return oldAfterSaleType;
        }

        public void setOldAfterSaleType(Integer oldAfterSaleType) {
            this.oldAfterSaleType = oldAfterSaleType;
        }

        public Integer getNewAfterSaleType() {
            return newAfterSaleType;
        }

        public void setNewAfterSaleType(Integer newAfterSaleType) {
            this.newAfterSaleType = newAfterSaleType;
        }

        public Integer getOldAfterSaleAmount() {
            return oldAfterSaleAmount;
        }

        public void setOldAfterSaleAmount(Integer oldAfterSaleAmount) {
            this.oldAfterSaleAmount = oldAfterSaleAmount;
        }

        public Integer getNewAfterSaleAmount() {
            return newAfterSaleAmount;
        }

        public void setNewAfterSaleAmount(Integer newAfterSaleAmount) {
            this.newAfterSaleAmount = newAfterSaleAmount;
        }

        public List<Integer> getMediaIds() {
            return mediaIds;
        }

        public void setMediaIds(List<Integer> mediaIds) {
            this.mediaIds = mediaIds;
        }

        public List<WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetailMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }

        public String getOldReason() {
            return oldReason;
        }

        public void setOldReason(String oldReason) {
            this.oldReason = oldReason;
        }

        public String getNewReason() {
            return newReason;
        }

        public void setNewReason(String newReason) {
            this.newReason = newReason;
        }

        public String getOldReasonText() {
            return oldReasonText;
        }

        public void setOldReasonText(String oldReasonText) {
            this.oldReasonText = oldReasonText;
        }

        public String getNewReasonText() {
            return newReasonText;
        }

        public void setNewReasonText(String newReasonText) {
            this.newReasonText = newReasonText;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfoFastExchangeAct {
        /**
         * 1-已确认
         */
        @JsonProperty("merchant_confirm")
        private Integer merchantConfirm;
        /**
         * 确认时间戳
         */
        @JsonProperty("merchant_confirm_time")
        private String merchantConfirmTime;
        /**
         * 1-已拒绝
         */
        @JsonProperty("merchant_reject")
        private Integer merchantReject;
        /**
         * 拒绝时间戳
         */
        @JsonProperty("merchant_reject_time")
        private String merchantRejectTime;

        public Integer getMerchantConfirm() {
            return merchantConfirm;
        }

        public void setMerchantConfirm(Integer merchantConfirm) {
            this.merchantConfirm = merchantConfirm;
        }

        public String getMerchantConfirmTime() {
            return merchantConfirmTime;
        }

        public void setMerchantConfirmTime(String merchantConfirmTime) {
            this.merchantConfirmTime = merchantConfirmTime;
        }

        public Integer getMerchantReject() {
            return merchantReject;
        }

        public void setMerchantReject(Integer merchantReject) {
            this.merchantReject = merchantReject;
        }

        public String getMerchantRejectTime() {
            return merchantRejectTime;
        }

        public void setMerchantRejectTime(String merchantRejectTime) {
            this.merchantRejectTime = merchantRejectTime;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfo {
        /**
         * 是否极速换货
         */
        @JsonProperty("fast_exchange")
        private Boolean fastExchange;
        /**
         * 极速换货商家操作动作
         */
        @JsonProperty("fast_exchange_act")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfoFastExchangeAct fastExchangeAct;

        public Boolean getFastExchange() {
            return fastExchange;
        }

        public void setFastExchange(Boolean fastExchange) {
            this.fastExchange = fastExchange;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfoFastExchangeAct getFastExchangeAct() {
            return fastExchangeAct;
        }

        public void setFastExchangeAct(WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfoFastExchangeAct fastExchangeAct) {
            this.fastExchangeAct = fastExchangeAct;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfo {
        /**
         * 极速换货字段
         */
        @JsonProperty("fast_exchange_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfo fastExchangeInfo;

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfo getFastExchangeInfo() {
            return fastExchangeInfo;
        }

        public void setFastExchangeInfo(WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfoFastExchangeInfo fastExchangeInfo) {
            this.fastExchangeInfo = fastExchangeInfo;
        }
    }

    class WeChatGetaftersaleorderRespAfterSaleOrder {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 售后单当前状态
         */
        @JsonProperty("status")
        private String status;
        /**
         * 订单归属人身份标识，在自购场景为支付者（买家），在礼物场景
         * 为收礼者
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 订单归属人在开放平台的唯一标识符，在自购场景为支付者（买家
         * ），在礼物场景为收礼者，若当前视频号小店已绑定到微信开放平
         * 台账号下，绑定成功后产生的订单会返回，详见UnionID 机制说明
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 礼物订单赠送者 openid，仅送礼订单返回该字段
         */
        @JsonProperty("present_giver_openid")
        private String presentGiverOpenid;
        /**
         * 礼物订单赠送者在开放平台的唯一标识符，若当前视频号小店已绑
         * 定到微信开放平台账号下，绑定成功后产生的订单会返回，详见Un
         * ionID 机制说明
         */
        @JsonProperty("present_giver_unionid")
        private String presentGiverUnionid;
        /**
         * 售后相关商品信息
         */
        @JsonProperty("product_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderProductInfo productInfo;
        /**
         * 退款详情
         */
        @JsonProperty("refund_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderRefundInfo refundInfo;
        /**
         * 用户退货信息
         */
        @JsonProperty("return_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderReturnInfo returnInfo;
        /**
         * 商家上传的信息
         */
        @JsonProperty("merchant_upload_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderMerchantUploadInfo merchantUploadInfo;
        /**
         * 售后单创建时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 售后单更新时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 退款原因（后续新增的原因将不再有字面含义，请参考 reason_te
         * xt）
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 退款原因解释，全部定义参考获取全量售后原因
         */
        @JsonProperty("reason_text")
        private String reasonText;
        /**
         * 售后类型。REFUND:退款；RETURN:退货退款；EXCHANGE:换货；RES
         * HIP:补寄
         */
        @JsonProperty("type")
        private String type;
        /**
         * 纠纷id，该字段可用于获取纠纷信息
         */
        @JsonProperty("complaint_id")
        private String complaintId;
        /**
         * 订单号，该字段可用于获取订单
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 微信支付退款的响应
         */
        @JsonProperty("refund_resp")
        private WeChatGetaftersaleorderRespAfterSaleOrderRefundResp refundResp;
        /**
         * 仅部分待商家处理或后续仍将流转至商家处理的状态返回，表示该
         * 状态的截止时间（秒级时间戳）
         */
        @JsonProperty("deadline")
        private Integer deadline;
        /**
         * 换货相关商品信息
         */
        @JsonProperty("exchange_product_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeProductInfo exchangeProductInfo;
        /**
         * 换货相关物流信息
         */
        @JsonProperty("exchange_delivery_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfo exchangeDeliveryInfo;
        /**
         * 虚拟号码信息
         */
        @JsonProperty("virtual_tel_num_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderVirtualTelNumInfo virtualTelNumInfo;
        /**
         * 商责额外赔付
         */
        @JsonProperty("compensation_liability_amount")
        private Integer compensationLiabilityAmount;
        /**
         * 售后详情
         */
        @JsonProperty("details")
        private WeChatGetaftersaleorderRespAfterSaleOrderDetails details;
        /**
         * 售后子类型。DEFAULT:普通售后；REFUND_PRICE_DIFF:退差价售后
         * 。
         */
        @JsonProperty("sub_type")
        private String subType;
        /**
         * 商家发起协商信息。仅在[待用户处理商家协商]状态返回。
         */
        @JsonProperty("merchant_update_detail")
        private WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetail merchantUpdateDetail;
        /**
         * 售后完结秒级时间戳（售后完结后有效）
         */
        @JsonProperty("complete_time")
        private Integer completeTime;
        /**
         * 是否需要线下退款。仅在售后状态为[PLATFORM_REFUND_FAIL]有效
         * 。
         */
        @JsonProperty("need_offline_refund")
        private Boolean needOfflineRefund;
        /**
         * 换货字段
         */
        @JsonProperty("exchange_info")
        private WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfo exchangeInfo;
        /**
         * 售后单本地生活类型：1=未核销 2=已预约 3=已核销；非券售后不
         * 设置
         */
        @JsonProperty("aftersale_voucher_type")
        private Integer aftersaleVoucherType;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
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

        public String getPresentGiverOpenid() {
            return presentGiverOpenid;
        }

        public void setPresentGiverOpenid(String presentGiverOpenid) {
            this.presentGiverOpenid = presentGiverOpenid;
        }

        public String getPresentGiverUnionid() {
            return presentGiverUnionid;
        }

        public void setPresentGiverUnionid(String presentGiverUnionid) {
            this.presentGiverUnionid = presentGiverUnionid;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatGetaftersaleorderRespAfterSaleOrderProductInfo productInfo) {
            this.productInfo = productInfo;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderRefundInfo getRefundInfo() {
            return refundInfo;
        }

        public void setRefundInfo(WeChatGetaftersaleorderRespAfterSaleOrderRefundInfo refundInfo) {
            this.refundInfo = refundInfo;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderReturnInfo getReturnInfo() {
            return returnInfo;
        }

        public void setReturnInfo(WeChatGetaftersaleorderRespAfterSaleOrderReturnInfo returnInfo) {
            this.returnInfo = returnInfo;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderMerchantUploadInfo getMerchantUploadInfo() {
            return merchantUploadInfo;
        }

        public void setMerchantUploadInfo(WeChatGetaftersaleorderRespAfterSaleOrderMerchantUploadInfo merchantUploadInfo) {
            this.merchantUploadInfo = merchantUploadInfo;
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

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getComplaintId() {
            return complaintId;
        }

        public void setComplaintId(String complaintId) {
            this.complaintId = complaintId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderRefundResp getRefundResp() {
            return refundResp;
        }

        public void setRefundResp(WeChatGetaftersaleorderRespAfterSaleOrderRefundResp refundResp) {
            this.refundResp = refundResp;
        }

        public Integer getDeadline() {
            return deadline;
        }

        public void setDeadline(Integer deadline) {
            this.deadline = deadline;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeProductInfo getExchangeProductInfo() {
            return exchangeProductInfo;
        }

        public void setExchangeProductInfo(WeChatGetaftersaleorderRespAfterSaleOrderExchangeProductInfo exchangeProductInfo) {
            this.exchangeProductInfo = exchangeProductInfo;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfo getExchangeDeliveryInfo() {
            return exchangeDeliveryInfo;
        }

        public void setExchangeDeliveryInfo(WeChatGetaftersaleorderRespAfterSaleOrderExchangeDeliveryInfo exchangeDeliveryInfo) {
            this.exchangeDeliveryInfo = exchangeDeliveryInfo;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderVirtualTelNumInfo getVirtualTelNumInfo() {
            return virtualTelNumInfo;
        }

        public void setVirtualTelNumInfo(WeChatGetaftersaleorderRespAfterSaleOrderVirtualTelNumInfo virtualTelNumInfo) {
            this.virtualTelNumInfo = virtualTelNumInfo;
        }

        public Integer getCompensationLiabilityAmount() {
            return compensationLiabilityAmount;
        }

        public void setCompensationLiabilityAmount(Integer compensationLiabilityAmount) {
            this.compensationLiabilityAmount = compensationLiabilityAmount;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderDetails getDetails() {
            return details;
        }

        public void setDetails(WeChatGetaftersaleorderRespAfterSaleOrderDetails details) {
            this.details = details;
        }

        public String getSubType() {
            return subType;
        }

        public void setSubType(String subType) {
            this.subType = subType;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetail getMerchantUpdateDetail() {
            return merchantUpdateDetail;
        }

        public void setMerchantUpdateDetail(WeChatGetaftersaleorderRespAfterSaleOrderMerchantUpdateDetail merchantUpdateDetail) {
            this.merchantUpdateDetail = merchantUpdateDetail;
        }

        public Integer getCompleteTime() {
            return completeTime;
        }

        public void setCompleteTime(Integer completeTime) {
            this.completeTime = completeTime;
        }

        public Boolean getNeedOfflineRefund() {
            return needOfflineRefund;
        }

        public void setNeedOfflineRefund(Boolean needOfflineRefund) {
            this.needOfflineRefund = needOfflineRefund;
        }

        public WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfo getExchangeInfo() {
            return exchangeInfo;
        }

        public void setExchangeInfo(WeChatGetaftersaleorderRespAfterSaleOrderExchangeInfo exchangeInfo) {
            this.exchangeInfo = exchangeInfo;
        }

        public Integer getAftersaleVoucherType() {
            return aftersaleVoucherType;
        }

        public void setAftersaleVoucherType(Integer aftersaleVoucherType) {
            this.aftersaleVoucherType = aftersaleVoucherType;
        }
    }

    class WeChatGetaftersaleorderResp extends WeChatBaseResp {
        /**
         * 售后单
         */
        @JsonProperty("after_sale_order")
        private WeChatGetaftersaleorderRespAfterSaleOrder afterSaleOrder;

        public WeChatGetaftersaleorderRespAfterSaleOrder getAfterSaleOrder() {
            return afterSaleOrder;
        }

        public void setAfterSaleOrder(WeChatGetaftersaleorderRespAfterSaleOrder afterSaleOrder) {
            this.afterSaleOrder = afterSaleOrder;
        }
    }

    class WeChatAcceptapplyReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 同意退货时传入地址id，否则后续接口在处理缺少地址信息的请求
         * 时将报错
         * 非必填
         */
        @JsonProperty("address_id")
        private String addressId;
        /**
         * 同意类型： 1用于退货退款或者换货场景表示同意退货，不能使用
         * 在仅退款或者收到货同意退款场景; 2用于收到货或者仅退款场景
         * 表示同意退款，不能使用在换货或者同意用户退货场景; 3用于退
         * 货退款单待买家退货场景，表示提前确认收货并退款，不要求买家
         * 退回货物，仅支持退货退款单; 如果不填则将根据当前的售后单状
         * 态及类型自动选择相应操作。
         * 非必填
         */
        @JsonProperty("accept_type")
        private Integer acceptType;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public String getAddressId() {
            return addressId;
        }

        public void setAddressId(String addressId) {
            this.addressId = addressId;
        }

        public Integer getAcceptType() {
            return acceptType;
        }

        public void setAcceptType(Integer acceptType) {
            this.acceptType = acceptType;
        }
    }

    class WeChatAcceptapplyResp extends WeChatBaseResp {
    }

    class WeChatAcceptexchangereshipReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司id，通过获取快递公司列表接口获得，非主流快递公司可
         * 以填OTHER
         */
        @JsonProperty("delivery_id")
        private String deliveryId;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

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
    }

    class WeChatAcceptexchangereshipResp extends WeChatBaseResp {
    }

    class WeChatApplyvirtualtelnumReq {
        /**
         * -
         */
        @JsonProperty("after_sale_order_id")
        private Integer afterSaleOrderId;

        public Integer getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(Integer afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }
    }

    class WeChatApplyvirtualtelnumResp extends WeChatBaseResp {
        /**
         * 虚拟号号码
         */
        @JsonProperty("virtual_tel_number")
        private String virtualTelNumber;
        /**
         * 虚拟号有效期
         */
        @JsonProperty("virtual_tel_expire_time")
        private Integer virtualTelExpireTime;

        public String getVirtualTelNumber() {
            return virtualTelNumber;
        }

        public void setVirtualTelNumber(String virtualTelNumber) {
            this.virtualTelNumber = virtualTelNumber;
        }

        public Integer getVirtualTelExpireTime() {
            return virtualTelExpireTime;
        }

        public void setVirtualTelExpireTime(Integer virtualTelExpireTime) {
            this.virtualTelExpireTime = virtualTelExpireTime;
        }
    }

    class WeChatGenaftersaleorderReqExchangeSkuInfo {
        /**
         * 要换成的新 SKU ID，必须来自 mmecapi_getexchangeableskulist
         * 返回的可换 SKU 列表
         * 非必填
         */
        @JsonProperty("new_sku_id")
        private String newSkuId;

        public String getNewSkuId() {
            return newSkuId;
        }

        public void setNewSkuId(String newSkuId) {
            this.newSkuId = newSkuId;
        }
    }

    class WeChatGenaftersaleorderReqVoucherListTimesList {
        /**
         * 次卡中某一次的 ID（每次有唯一 ID）
         */
        @JsonProperty("serial_id")
        private String serialId;
        /**
         * 该次退款金额，单位分。必须 >0 且不超过该次可退金额
         */
        @JsonProperty("amount")
        private Integer amount;

        public String getSerialId() {
            return serialId;
        }

        public void setSerialId(String serialId) {
            this.serialId = serialId;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }
    }

    class WeChatGenaftersaleorderReqVoucherList {
        /**
         * 券码
         */
        @JsonProperty("voucher_code")
        private String voucherCode;
        /**
         * 券包子券的 SKU ID
         * 非必填
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 该券退款金额，单位分。必须 >0 且不超过该券可退金额（原价）
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 要退的次及各自金额
         * 非必填
         */
        @JsonProperty("times_list")
        private List<WeChatGenaftersaleorderReqVoucherListTimesList> timesList;

        public String getVoucherCode() {
            return voucherCode;
        }

        public void setVoucherCode(String voucherCode) {
            this.voucherCode = voucherCode;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public List<WeChatGenaftersaleorderReqVoucherListTimesList> getTimesList() {
            return timesList;
        }

        public void setTimesList(List<WeChatGenaftersaleorderReqVoucherListTimesList> timesList) {
            this.timesList = timesList;
        }
    }

    class WeChatGenaftersaleorderReq {
        /**
         * 请求唯一ID，失败时可用相同ID进行重试，可避免重复发起售后
         */
        @JsonProperty("request_id")
        private String requestId;
        /**
         * 订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品SKUID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 发起售后数量，换货场景仅支持填1
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 售后退款金额，单位分，非换货场景必填
         * 非必填
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 售后原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 售后类型，REFUND：仅退款；RETURN：退货退款；EXCHANGE：换货
         * ；RESHIP：补寄。
         */
        @JsonProperty("type")
        private String type;
        /**
         * 售后类型为退货退款时，退货的地址ID，参考获取地址列表
         * 非必填
         */
        @JsonProperty("address_id")
        private String addressId;
        /**
         * 代发起售后补充说明
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 换货信息：type=EXCHANGE 时必填
         * 非必填
         */
        @JsonProperty("exchange_sku_info")
        private WeChatGenaftersaleorderReqExchangeSkuInfo exchangeSkuInfo;
        /**
         * 本地生活券订单必填；其他订单不得传
         * 非必填
         */
        @JsonProperty("voucher_list")
        private List<WeChatGenaftersaleorderReqVoucherList> voucherList;

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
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

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAddressId() {
            return addressId;
        }

        public void setAddressId(String addressId) {
            this.addressId = addressId;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public WeChatGenaftersaleorderReqExchangeSkuInfo getExchangeSkuInfo() {
            return exchangeSkuInfo;
        }

        public void setExchangeSkuInfo(WeChatGenaftersaleorderReqExchangeSkuInfo exchangeSkuInfo) {
            this.exchangeSkuInfo = exchangeSkuInfo;
        }

        public List<WeChatGenaftersaleorderReqVoucherList> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<WeChatGenaftersaleorderReqVoucherList> voucherList) {
            this.voucherList = voucherList;
        }
    }

    class WeChatGenaftersaleorderResp extends WeChatBaseResp {
        /**
         * 售后ID
         */
        @JsonProperty("aftersale_id")
        private Integer aftersaleId;

        public Integer getAftersaleId() {
            return aftersaleId;
        }

        public void setAftersaleId(Integer aftersaleId) {
            this.aftersaleId = aftersaleId;
        }
    }

    class WeChatGetaftersalelistReq {
        /**
         * 售后单创建启始时间；begin_create_time/end_create_time和beg
         * in_update_time/end_update_time成对使用，必选其一
         * 非必填
         */
        @JsonProperty("begin_create_time")
        private Integer beginCreateTime;
        /**
         * 售后单创建结束时间，end_create_time减去begin_create_time不
         * 得大于24小时；begin_create_time/end_create_time和begin_upd
         * ate_time/end_update_time成对使用，必选其一
         * 非必填
         */
        @JsonProperty("end_create_time")
        private Integer endCreateTime;
        /**
         * 翻页参数，从第二页开始传，来源于上一页的返回值
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 售后单更新起始时间；begin_create_time/end_create_time和beg
         * in_update_time/end_update_time成对使用，必选其一
         * 非必填
         */
        @JsonProperty("begin_update_time")
        private Integer beginUpdateTime;
        /**
         * 售后单更新结束时间，end_update_time减去begin_update_time不
         * 得大于24小时；begin_create_time/end_create_time和begin_upd
         * ate_time/end_update_time成对使用，必选其一
         * 非必填
         */
        @JsonProperty("end_update_time")
        private Integer endUpdateTime;

        public Integer getBeginCreateTime() {
            return beginCreateTime;
        }

        public void setBeginCreateTime(Integer beginCreateTime) {
            this.beginCreateTime = beginCreateTime;
        }

        public Integer getEndCreateTime() {
            return endCreateTime;
        }

        public void setEndCreateTime(Integer endCreateTime) {
            this.endCreateTime = endCreateTime;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public Integer getBeginUpdateTime() {
            return beginUpdateTime;
        }

        public void setBeginUpdateTime(Integer beginUpdateTime) {
            this.beginUpdateTime = beginUpdateTime;
        }

        public Integer getEndUpdateTime() {
            return endUpdateTime;
        }

        public void setEndUpdateTime(Integer endUpdateTime) {
            this.endUpdateTime = endUpdateTime;
        }
    }

    class WeChatGetaftersalelistResp extends WeChatBaseResp {
        /**
         * 售后单号列表
         */
        @JsonProperty("after_sale_order_id_list")
        private List<Integer> afterSaleOrderIdList;
        /**
         * 是否还有数据
         */
        @JsonProperty("has_more")
        private Boolean hasMore;
        /**
         * 翻页参数
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<Integer> getAfterSaleOrderIdList() {
            return afterSaleOrderIdList;
        }

        public void setAfterSaleOrderIdList(List<Integer> afterSaleOrderIdList) {
            this.afterSaleOrderIdList = afterSaleOrderIdList;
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

    class WeChatMerchantupdateaftersaleReqMediaFilesPicture {
        /**
         * 图片 C2C 链接，填上传售后图片返回的  INLINECODE_17 ，需整
         * 段填入（含  INLINECODE_18  等 query 参数）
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

    class WeChatMerchantupdateaftersaleReqMediaFilesVideo {
        /**
         * 视频 C2C 链接，填获取视频 C2C 链接返回的  INLINECODE_21 ，
         * 需整段填入（含  INLINECODE_22  等 query 参数）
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

    class WeChatMerchantupdateaftersaleReqMediaFiles {
        /**
         * 媒体类型。1：图片；2：视频
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 图片信息，type 为 1 时必填。图片先调用上传售后图片（ INLIN
         * ECODE_13 ）上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("picture")
        private WeChatMerchantupdateaftersaleReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_14 ）、上传视频数据分块、完成视频上传、获取视频
         * C2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatMerchantupdateaftersaleReqMediaFilesVideo video;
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

        public WeChatMerchantupdateaftersaleReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatMerchantupdateaftersaleReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatMerchantupdateaftersaleReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatMerchantupdateaftersaleReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatMerchantupdateaftersaleReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 协商修改后的售后类型。1：退款；2：退货退款；3：换货；4：补
         * 寄
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 金额（单位：分）。协商为换货、补寄时无需填写
         * 非必填
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 协商描述
         */
        @JsonProperty("merchant_update_desc")
        private String merchantUpdateDesc;
        /**
         * 协商原因，详见注意事项“update_reason_type协商原因”
         */
        @JsonProperty("update_reason_type")
        private Integer updateReasonType;
        /**
         * 协商类型。1：已协商一致，邀请买家取消售后；2：邀请买家核实
         * 与补充凭证；3：修改买家售后申请
         */
        @JsonProperty("merchant_update_type")
        private Integer merchantUpdateType;
        /**
         * 协商凭证 media_id 列表（旧字段，推荐使用  INLINECODE_2 ）
         * 。可通过上传图片获取 media_id（数据类型填 0）。当  INLINEC
         * ODE_3  对应的  INLINECODE_4  为 1 时必填；同时填写  INLINE
         * CODE_5  时，本字段不再生效
         */
        @JsonProperty("media_ids")
        private List<Integer> mediaIds;
        /**
         * 商家指定的新换商品 sku_id，type 为换货时必填
         * 非必填
         */
        @JsonProperty("new_sku_id")
        private Integer newSkuId;
        /**
         * 商家指定的新换商品数量，type 为换货时必填。协商换货场景下
         * 必须填 1
         * 非必填
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 协商凭证列表，支持图片和视频，每项通过 C2C 链接提交，填写
         * 后  INLINECODE_6  不再生效。当  INLINECODE_7  对应的  INLI
         * NECODE_8  为 1 时必填
         */
        @JsonProperty("media_files")
        private List<WeChatMerchantupdateaftersaleReqMediaFiles> mediaFiles;
        /**
         * 协商修改售后原因 ID，见按订单获取可选售后原因
         * 非必填
         */
        @JsonProperty("reason")
        private String reason;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public String getMerchantUpdateDesc() {
            return merchantUpdateDesc;
        }

        public void setMerchantUpdateDesc(String merchantUpdateDesc) {
            this.merchantUpdateDesc = merchantUpdateDesc;
        }

        public Integer getUpdateReasonType() {
            return updateReasonType;
        }

        public void setUpdateReasonType(Integer updateReasonType) {
            this.updateReasonType = updateReasonType;
        }

        public Integer getMerchantUpdateType() {
            return merchantUpdateType;
        }

        public void setMerchantUpdateType(Integer merchantUpdateType) {
            this.merchantUpdateType = merchantUpdateType;
        }

        public List<Integer> getMediaIds() {
            return mediaIds;
        }

        public void setMediaIds(List<Integer> mediaIds) {
            this.mediaIds = mediaIds;
        }

        public Integer getNewSkuId() {
            return newSkuId;
        }

        public void setNewSkuId(Integer newSkuId) {
            this.newSkuId = newSkuId;
        }

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public List<WeChatMerchantupdateaftersaleReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatMerchantupdateaftersaleReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    class WeChatMerchantupdateaftersaleResp extends WeChatBaseResp {
    }

    class WeChatGetaftersalereasonRespReasonList {
        /**
         * 售后原因枚举
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 售后原因说明
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatGetaftersalereasonResp extends WeChatBaseResp {
        /**
         * 售后原因列表
         */
        @JsonProperty("reason_list")
        private List<WeChatGetaftersalereasonRespReasonList> reasonList;

        public List<WeChatGetaftersalereasonRespReasonList> getReasonList() {
            return reasonList;
        }

        public void setReasonList(List<WeChatGetaftersalereasonRespReasonList> reasonList) {
            this.reasonList = reasonList;
        }
    }

    class WeChatRejectapplyReqMediaFilesPicture {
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

    class WeChatRejectapplyReqMediaFilesVideo {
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

    class WeChatRejectapplyReqMediaFiles {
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
        private WeChatRejectapplyReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_8 ）、上传视频数据分块、完成视频上传、获取视频 C
         * 2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatRejectapplyReqMediaFilesVideo video;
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

        public WeChatRejectapplyReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatRejectapplyReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatRejectapplyReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatRejectapplyReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatRejectapplyReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 拒绝原因具体描述，可使用默认描述，也可以自定义描述
         * 非必填
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 拒绝原因枚举值
         */
        @JsonProperty("reject_reason_type")
        private Integer rejectReasonType;
        /**
         * 拒绝凭证列表，支持图片和视频，每项通过 C2C 链接提交。当  I
         * NLINECODE_2  对应的  INLINECODE_3  为 1 时必填
         * 非必填
         */
        @JsonProperty("media_files")
        private List<WeChatRejectapplyReqMediaFiles> mediaFiles;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public Integer getRejectReasonType() {
            return rejectReasonType;
        }

        public void setRejectReasonType(Integer rejectReasonType) {
            this.rejectReasonType = rejectReasonType;
        }

        public List<WeChatRejectapplyReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatRejectapplyReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatRejectapplyResp extends WeChatBaseResp {
    }

    class WeChatRejectexchangereshipReqMediaFilesPicture {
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

    class WeChatRejectexchangereshipReqMediaFilesVideo {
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

    class WeChatRejectexchangereshipReqMediaFiles {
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
        private WeChatRejectexchangereshipReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_8 ）、上传视频数据分块、完成视频上传、获取视频 C
         * 2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatRejectexchangereshipReqMediaFilesVideo video;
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

        public WeChatRejectexchangereshipReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatRejectexchangereshipReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatRejectexchangereshipReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatRejectexchangereshipReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatRejectexchangereshipReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 拒绝原因具体描述，可使用默认描述，也可以自定义描述
         * 非必填
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 拒绝原因枚举值
         * 非必填
         */
        @JsonProperty("reject_reason_type")
        private Integer rejectReasonType;
        /**
         * 拒绝凭证 media_id 列表（旧字段，推荐使用  INLINECODE_2 ）
         * 。可通过上传图片获取 media_id（数据类型填 0）；同时填写  I
         * NLINECODE_3  时，本字段不再生效
         * 非必填
         */
        @JsonProperty("reject_certificates")
        private List<String> rejectCertificates;
        /**
         * 拒绝凭证列表，支持图片和视频，每项通过 C2C 链接提交，填写
         * 后  INLINECODE_4  不再生效
         * 非必填
         */
        @JsonProperty("media_files")
        private List<WeChatRejectexchangereshipReqMediaFiles> mediaFiles;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public Integer getRejectReasonType() {
            return rejectReasonType;
        }

        public void setRejectReasonType(Integer rejectReasonType) {
            this.rejectReasonType = rejectReasonType;
        }

        public List<String> getRejectCertificates() {
            return rejectCertificates;
        }

        public void setRejectCertificates(List<String> rejectCertificates) {
            this.rejectCertificates = rejectCertificates;
        }

        public List<WeChatRejectexchangereshipReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatRejectexchangereshipReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatRejectexchangereshipResp extends WeChatBaseResp {
    }

    class WeChatGetaftersalerejectreasonRespReasonList {
        /**
         * 售后拒绝原因枚举
         */
        @JsonProperty("reject_reason_type")
        private Integer rejectReasonType;
        /**
         * 售后拒绝原因说明
         */
        @JsonProperty("reject_reason_type_text")
        private String rejectReasonTypeText;
        /**
         * 售后拒绝原因默认描述
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 售后拒绝原因适用场景
         */
        @JsonProperty("reject_scene")
        private Integer rejectScene;
        /**
         * 是否需要凭证
         */
        @JsonProperty("need_proof")
        private Integer needProof;

        public Integer getRejectReasonType() {
            return rejectReasonType;
        }

        public void setRejectReasonType(Integer rejectReasonType) {
            this.rejectReasonType = rejectReasonType;
        }

        public String getRejectReasonTypeText() {
            return rejectReasonTypeText;
        }

        public void setRejectReasonTypeText(String rejectReasonTypeText) {
            this.rejectReasonTypeText = rejectReasonTypeText;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public Integer getRejectScene() {
            return rejectScene;
        }

        public void setRejectScene(Integer rejectScene) {
            this.rejectScene = rejectScene;
        }

        public Integer getNeedProof() {
            return needProof;
        }

        public void setNeedProof(Integer needProof) {
            this.needProof = needProof;
        }
    }

    class WeChatGetaftersalerejectreasonResp extends WeChatBaseResp {
        /**
         * 售后拒绝原因列表
         */
        @JsonProperty("reason_list")
        private List<WeChatGetaftersalerejectreasonRespReasonList> reasonList;

        public List<WeChatGetaftersalerejectreasonRespReasonList> getReasonList() {
            return reasonList;
        }

        public void setReasonList(List<WeChatGetaftersalerejectreasonRespReasonList> reasonList) {
            this.reasonList = reasonList;
        }
    }

    class WeChatUploadrefundcertificateReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 退款凭证，可使用图片上传接口获取media_id（数据类型填0）
         */
        @JsonProperty("refund_certificates")
        private List<String> refundCertificates;
        /**
         * 描述
         */
        @JsonProperty("desc")
        private String desc;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public List<String> getRefundCertificates() {
            return refundCertificates;
        }

        public void setRefundCertificates(List<String> refundCertificates) {
            this.refundCertificates = refundCertificates;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatUploadrefundcertificateResp extends WeChatBaseResp {
    }

    class WeChatRefundpricediffReq {
        /**
         * 请求唯一ID，失败时可用相同ID进行重试，可避免重复发起售后
         */
        @JsonProperty("request_id")
        private String requestId;
        /**
         * 订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品SKUID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 售后退款金额，单位分
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 售后原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 代发起售后补充说明
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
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

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatRefundpricediffResp extends WeChatBaseResp {
        /**
         * 售后ID
         */
        @JsonProperty("aftersale_id")
        private String aftersaleId;

        public String getAftersaleId() {
            return aftersaleId;
        }

        public void setAftersaleId(String aftersaleId) {
            this.aftersaleId = aftersaleId;
        }
    }

    class WeChatHandlefastexchangereceiptReqMediaFilesPicture {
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

    class WeChatHandlefastexchangereceiptReqMediaFilesVideo {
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

    class WeChatHandlefastexchangereceiptReqMediaFiles {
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
        private WeChatHandlefastexchangereceiptReqMediaFilesPicture picture;
        /**
         * 视频信息，type 为 2 时必填。视频先依次调用申请上传视频（ I
         * NLINECODE_8 ）、上传视频数据分块、完成视频上传、获取视频 C
         * 2C 链接上传，获取 C2C 链接
         * 非必填
         */
        @JsonProperty("video")
        private WeChatHandlefastexchangereceiptReqMediaFilesVideo video;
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

        public WeChatHandlefastexchangereceiptReqMediaFilesPicture getPicture() {
            return picture;
        }

        public void setPicture(WeChatHandlefastexchangereceiptReqMediaFilesPicture picture) {
            this.picture = picture;
        }

        public WeChatHandlefastexchangereceiptReqMediaFilesVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatHandlefastexchangereceiptReqMediaFilesVideo video) {
            this.video = video;
        }

        public Integer getVideoPlayLength() {
            return videoPlayLength;
        }

        public void setVideoPlayLength(Integer videoPlayLength) {
            this.videoPlayLength = videoPlayLength;
        }
    }

    class WeChatHandlefastexchangereceiptReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 处理动作。1：同意；2：拒绝
         */
        @JsonProperty("act")
        private Integer act;
        /**
         * 拒绝原因具体描述，可使用默认描述，也可以自定义描述
         * 非必填
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 拒绝原因枚举值，选择 reject_scene 为 7 的场景
         * 非必填
         */
        @JsonProperty("reject_reason_type")
        private Integer rejectReasonType;
        /**
         * 补充描述
         * 非必填
         */
        @JsonProperty("merchant_text")
        private String merchantText;
        /**
         * 举证材料 media_id 列表（旧字段，推荐使用  INLINECODE_2 ）
         * 。可通过上传图片获取 media_id（数据类型填 0）；同时填写  I
         * NLINECODE_3  时，本字段不再生效
         * 非必填
         */
        @JsonProperty("reject_confirm_exchange")
        private List<String> rejectConfirmExchange;
        /**
         * 举证材料列表，支持图片和视频，每项通过 C2C 链接提交，填写
         * 后  INLINECODE_4  不再生效
         * 非必填
         */
        @JsonProperty("media_files")
        private List<WeChatHandlefastexchangereceiptReqMediaFiles> mediaFiles;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

        public Integer getAct() {
            return act;
        }

        public void setAct(Integer act) {
            this.act = act;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public Integer getRejectReasonType() {
            return rejectReasonType;
        }

        public void setRejectReasonType(Integer rejectReasonType) {
            this.rejectReasonType = rejectReasonType;
        }

        public String getMerchantText() {
            return merchantText;
        }

        public void setMerchantText(String merchantText) {
            this.merchantText = merchantText;
        }

        public List<String> getRejectConfirmExchange() {
            return rejectConfirmExchange;
        }

        public void setRejectConfirmExchange(List<String> rejectConfirmExchange) {
            this.rejectConfirmExchange = rejectConfirmExchange;
        }

        public List<WeChatHandlefastexchangereceiptReqMediaFiles> getMediaFiles() {
            return mediaFiles;
        }

        public void setMediaFiles(List<WeChatHandlefastexchangereceiptReqMediaFiles> mediaFiles) {
            this.mediaFiles = mediaFiles;
        }
    }

    class WeChatHandlefastexchangereceiptResp extends WeChatBaseResp {
    }

    class WeChatMmecapiGetexchangeableskulistReq {
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * sku ID
         */
        @JsonProperty("sku_id")
        private String skuId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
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

    class WeChatMmecapiGetexchangeableskulistResp extends WeChatBaseResp {
        /**
         * 可换 SKU ID 列表。商家代发起换货时，从中选一个填到 genafte
         * rsaleorder.exchange_sku_info.new_sku_id
         */
        @JsonProperty("sku_id_list")
        private List<Integer> skuIdList;

        public List<Integer> getSkuIdList() {
            return skuIdList;
        }

        public void setSkuIdList(List<Integer> skuIdList) {
            this.skuIdList = skuIdList;
        }
    }

    class WeChatMerchantreshipReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司id，通过获取快递公司列表接口获得，非主流快递公司可
         * 以填OTHER
         */
        @JsonProperty("delivery_id")
        private String deliveryId;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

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
    }

    class WeChatMerchantreshipResp extends WeChatBaseResp {
    }

    class WeChatMerchantupdatereshipexpressReq {
        /**
         * 售后单号
         */
        @JsonProperty("after_sale_order_id")
        private String afterSaleOrderId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司id，通过获取快递公司列表接口获得，非主流快递公司可
         * 以填OTHER
         */
        @JsonProperty("delivery_id")
        private String deliveryId;

        public String getAfterSaleOrderId() {
            return afterSaleOrderId;
        }

        public void setAfterSaleOrderId(String afterSaleOrderId) {
            this.afterSaleOrderId = afterSaleOrderId;
        }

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
    }

    class WeChatMerchantupdatereshipexpressResp extends WeChatBaseResp {
    }

    class WeChatMmecapiGetaftersalereasonbyorderReq {
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 商品 SKU ID，必须属于该订单
         */
        @JsonProperty("sku_id")
        private String skuId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderRespRefundNotShipReasonList {
        /**
         * 原因ID
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 原因描述
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderRespRefundNotReceiveReasonList {
        /**
         * 原因ID
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 原因描述
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderRespRefundReceiveReasonList {
        /**
         * 原因ID
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 原因描述
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderRespRefundReturnReasonList {
        /**
         * 原因ID
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 原因描述
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderRespExchangeReasonList {
        /**
         * 原因ID
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 原因描述
         */
        @JsonProperty("reason_text")
        private String reasonText;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getReasonText() {
            return reasonText;
        }

        public void setReasonText(String reasonText) {
            this.reasonText = reasonText;
        }
    }

    class WeChatMmecapiGetaftersalereasonbyorderResp extends WeChatBaseResp {
        /**
         * 未发货-仅退款可选售后原因列表，元素为对象，含 reason(售后
         * 原因ID,string) 与 reason_text(售后原因文案,string)
         */
        @JsonProperty("refund_not_ship_reason_list")
        private List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotShipReasonList> refundNotShipReasonList;
        /**
         * 已发货（用户未收到货）-仅退款可选售后原因列表，元素为对象
         * ，含 reason 与 reason_text
         */
        @JsonProperty("refund_not_receive_reason_list")
        private List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotReceiveReasonList> refundNotReceiveReasonList;
        /**
         * 已收到货-仅退款可选售后原因列表，元素为对象，含 reason 与
         * reason_text
         */
        @JsonProperty("refund_receive_reason_list")
        private List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReceiveReasonList> refundReceiveReasonList;
        /**
         * 已收到货-退货退款可选售后原因列表，元素为对象，含 reason
         * 与 reason_text
         */
        @JsonProperty("refund_return_reason_list")
        private List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReturnReasonList> refundReturnReasonList;
        /**
         * 换货可选售后原因列表，元素为对象，含 reason 与 reason_text
         */
        @JsonProperty("exchange_reason_list")
        private List<WeChatMmecapiGetaftersalereasonbyorderRespExchangeReasonList> exchangeReasonList;
        /**
         * 补寄可选售后原因列表（新增），元素为对象，含 reason 与 rea
         * son_text；未配置补寄原因的类目返回空数组
         */
        @JsonProperty("reship_reason_list")
        private List<String> reshipReasonList;

        public List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotShipReasonList> getRefundNotShipReasonList() {
            return refundNotShipReasonList;
        }

        public void setRefundNotShipReasonList(List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotShipReasonList> refundNotShipReasonList) {
            this.refundNotShipReasonList = refundNotShipReasonList;
        }

        public List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotReceiveReasonList> getRefundNotReceiveReasonList() {
            return refundNotReceiveReasonList;
        }

        public void setRefundNotReceiveReasonList(List<WeChatMmecapiGetaftersalereasonbyorderRespRefundNotReceiveReasonList> refundNotReceiveReasonList) {
            this.refundNotReceiveReasonList = refundNotReceiveReasonList;
        }

        public List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReceiveReasonList> getRefundReceiveReasonList() {
            return refundReceiveReasonList;
        }

        public void setRefundReceiveReasonList(List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReceiveReasonList> refundReceiveReasonList) {
            this.refundReceiveReasonList = refundReceiveReasonList;
        }

        public List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReturnReasonList> getRefundReturnReasonList() {
            return refundReturnReasonList;
        }

        public void setRefundReturnReasonList(List<WeChatMmecapiGetaftersalereasonbyorderRespRefundReturnReasonList> refundReturnReasonList) {
            this.refundReturnReasonList = refundReturnReasonList;
        }

        public List<WeChatMmecapiGetaftersalereasonbyorderRespExchangeReasonList> getExchangeReasonList() {
            return exchangeReasonList;
        }

        public void setExchangeReasonList(List<WeChatMmecapiGetaftersalereasonbyorderRespExchangeReasonList> exchangeReasonList) {
            this.exchangeReasonList = exchangeReasonList;
        }

        public List<String> getReshipReasonList() {
            return reshipReasonList;
        }

        public void setReshipReasonList(List<String> reshipReasonList) {
            this.reshipReasonList = reshipReasonList;
        }
    }
}
