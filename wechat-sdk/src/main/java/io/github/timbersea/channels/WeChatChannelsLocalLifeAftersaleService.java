package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 随时退/自动退接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeAftersaleService {

    /**
     * 获取售后单
     * 接口英文名：getaftersaleorder
     * 通过该接口可以获取微信小店的售后单 相关事件通知： [售后单更新通知](/doc/store/shop/notify/aftersale_callback/channels_ec_aftersale_update.md)
     */
    @POST("channels/ec/aftersale/getaftersaleorder")
    WeChatGetaftersaleorderResp getaftersaleorder(
            @Body WeChatGetaftersaleorderReq req);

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
}
