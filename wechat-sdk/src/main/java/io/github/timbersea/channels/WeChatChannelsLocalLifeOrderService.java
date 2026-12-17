package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 用户购买流程接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeOrderService {

    /**
     * 获取订单详情
     * 接口英文名：getorder
     * 可通过该接口获取订单的详细信息。 相关事件通知：
     */
    @POST("channels/ec/order/get")
    WeChatGetorderResp getorder(
            @Body WeChatGetorderReq req);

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

    class WeChatGetorderReq {
        /**
         * 订单 ID，可通过 获取订单列表 接口获取
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosSkuAttrs {
        /**
         * 属性键（属性自定义用）
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值value（属性自定义用），参数规则如下： ● 当获取类目
         * 信息接口中返回的type：为 select_many， attr_value的格式：
         * 多个选项用分号;隔开 示例：某商品的适用人群属性，选择了：青
         * 年、中年，则 attr_value的值为：青年;中年 ● 当获取类目信息
         * 接口中返回的type：为 integer_unit/decimal4_unit attr_value
         * 格式：数值 单位，用单个空格隔开 示例：某商品的重量属性，要
         * 求integer_unit属性类型，数值部分为 18，单位选择为kg，则 at
         * tr_value的值为：18 kg ● 当获取类目信息接口中返回的type：
         * 为 integer/decimal4 attr_value 的格式：字符串形式的数字
         */
        @JsonProperty("attr_value")
        private String attrValue;

        public String getAttrKey() {
            return attrKey;
        }

        public void setAttrKey(String attrKey) {
            this.attrKey = attrKey;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosSkuDeliverInfo {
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
         * 预售类型0：付款后n天发货 , 1:预售结束后n天发货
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

    class WeChatGetorderRespOrderOrderDetailProductInfosExtraService {
        /**
         * 7天无理由：0：不支持，1：支持
         */
        @JsonProperty("seven_day_return")
        private Integer sevenDayReturn;
        /**
         * 商家运费险：0：不支持，1：支持
         */
        @JsonProperty("freight_insurance")
        private Integer freightInsurance;

        public Integer getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Integer sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public Integer getFreightInsurance() {
            return freightInsurance;
        }

        public void setFreightInsurance(Integer freightInsurance) {
            this.freightInsurance = freightInsurance;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivationImages {
        /**
         * 核验图片URL
         */
        @JsonProperty("image_url")
        private String imageUrl;
        /**
         * 图片类型：0-未知，1-家电产品照片，2-家电产品外包装照片，3-
         * 家电产品与外包装同框照片，4-3C商品SN/IMEI码照片，5-激活界
         * 面照片
         */
        @JsonProperty("image_type")
        private Integer imageType;
        /**
         * 图片创建时间，秒级时间戳；有记录时返回，不代表商品激活时间
         */
        @JsonProperty("image_create_time")
        private Integer imageCreateTime;

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public Integer getImageType() {
            return imageType;
        }

        public void setImageType(Integer imageType) {
            this.imageType = imageType;
        }

        public Integer getImageCreateTime() {
            return imageCreateTime;
        }

        public void setImageCreateTime(Integer imageCreateTime) {
            this.imageCreateTime = imageCreateTime;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivation {
        /**
         * 是否开启当面激活服务：0-未开启，1-已开启
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 信息采集标准ID，is_open=1时有效，0表示未配置
         */
        @JsonProperty("collect_standard_id")
        private Integer collectStandardId;
        /**
         * 发货SN码
         */
        @JsonProperty("sn_code")
        private String snCode;
        /**
         * 发货IMEI1码
         */
        @JsonProperty("imei1")
        private String imei1;
        /**
         * 发货IMEI2码
         */
        @JsonProperty("imei2")
        private String imei2;
        /**
         * 激活状态，is_open=1时返回：0-未知（查询异常或无法确定），1
         * -待激活（尚未查询到核验照片），2-已激活（已查询到核验照片
         * ）。核验是否通过以check_status为准
         */
        @JsonProperty("activation_status")
        private Integer activationStatus;
        /**
         * 核验结果：0-核验未通过，1-核验通过；无核验结果时不返回
         */
        @JsonProperty("check_status")
        private Integer checkStatus;
        /**
         * 核验图片列表，有可用核验图片时返回
         */
        @JsonProperty("images")
        private List<WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivationImages> images;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public Integer getCollectStandardId() {
            return collectStandardId;
        }

        public void setCollectStandardId(Integer collectStandardId) {
            this.collectStandardId = collectStandardId;
        }

        public String getSnCode() {
            return snCode;
        }

        public void setSnCode(String snCode) {
            this.snCode = snCode;
        }

        public String getImei1() {
            return imei1;
        }

        public void setImei1(String imei1) {
            this.imei1 = imei1;
        }

        public String getImei2() {
            return imei2;
        }

        public void setImei2(String imei2) {
            this.imei2 = imei2;
        }

        public Integer getActivationStatus() {
            return activationStatus;
        }

        public void setActivationStatus(Integer activationStatus) {
            this.activationStatus = activationStatus;
        }

        public Integer getCheckStatus() {
            return checkStatus;
        }

        public void setCheckStatus(Integer checkStatus) {
            this.checkStatus = checkStatus;
        }

        public List<WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivationImages> getImages() {
            return images;
        }

        public void setImages(List<WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivationImages> images) {
            this.images = images;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosLogisticsService {
        /**
         * 当面激活服务信息
         */
        @JsonProperty("face_activation")
        private WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivation faceActivation;

        public WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivation getFaceActivation() {
            return faceActivation;
        }

        public void setFaceActivation(WeChatGetorderRespOrderOrderDetailProductInfosLogisticsServiceFaceActivation faceActivation) {
            this.faceActivation = faceActivation;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosVoucherList {
        /**
         * 团购优惠券码
         */
        @JsonProperty("voucher_code")
        private String voucherCode;
        /**
         * 次序号标识。 次卡返回此参数，非次卡不返回此参数
         */
        @JsonProperty("time_index")
        private Integer timeIndex;
        /**
         * 券类型
         */
        @JsonProperty("voucher_type")
        private Integer voucherType;
        /**
         * 券的售卖价格（分），如果有平台补贴，即为用户实际支付金额加
         * 上平台补贴金额。 如为次卡，则为单次（次序号）对应的售卖价
         * 格
         */
        @JsonProperty("voucher_buy_amount")
        private Integer voucherBuyAmount;

        public String getVoucherCode() {
            return voucherCode;
        }

        public void setVoucherCode(String voucherCode) {
            this.voucherCode = voucherCode;
        }

        public Integer getTimeIndex() {
            return timeIndex;
        }

        public void setTimeIndex(Integer timeIndex) {
            this.timeIndex = timeIndex;
        }

        public Integer getVoucherType() {
            return voucherType;
        }

        public void setVoucherType(Integer voucherType) {
            this.voucherType = voucherType;
        }

        public Integer getVoucherBuyAmount() {
            return voucherBuyAmount;
        }

        public void setVoucherBuyAmount(Integer voucherBuyAmount) {
            this.voucherBuyAmount = voucherBuyAmount;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosOrderProductCouponInfoList {
        /**
         * 用户优惠券id
         */
        @JsonProperty("user_coupon_id")
        private String userCouponId;
        /**
         * 优惠券类型
         */
        @JsonProperty("coupon_type")
        private Integer couponType;
        /**
         * 优惠金额，单位为分，该张优惠券、抵扣该商品的金额
         */
        @JsonProperty("discounted_price")
        private Integer discountedPrice;
        /**
         * 优惠券id
         */
        @JsonProperty("coupon_id")
        private String couponId;

        public String getUserCouponId() {
            return userCouponId;
        }

        public void setUserCouponId(String userCouponId) {
            this.userCouponId = userCouponId;
        }

        public Integer getCouponType() {
            return couponType;
        }

        public void setCouponType(Integer couponType) {
            this.couponType = couponType;
        }

        public Integer getDiscountedPrice() {
            return discountedPrice;
        }

        public void setDiscountedPrice(Integer discountedPrice) {
            this.discountedPrice = discountedPrice;
        }

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosChangeSkuInfo {
        /**
         * 发货前更换sku状态。3：等待商家处理，4：商家审核通过，5：商
         * 家拒绝，6：用户主动取消，7：超时默认拒绝
         */
        @JsonProperty("preshipment_change_sku_state")
        private Integer preshipmentChangeSkuState;
        /**
         * 原sku_id
         */
        @JsonProperty("old_sku_id")
        private Integer oldSkuId;
        /**
         * 用户申请更换的sku_id
         */
        @JsonProperty("new_sku_id")
        private Integer newSkuId;
        /**
         * 商家处理请求的最后时间，只有当前换款请求处于"等待商家处理"
         * 才有值
         */
        @JsonProperty("ddl_time_stamp")
        private Integer ddlTimeStamp;

        public Integer getPreshipmentChangeSkuState() {
            return preshipmentChangeSkuState;
        }

        public void setPreshipmentChangeSkuState(Integer preshipmentChangeSkuState) {
            this.preshipmentChangeSkuState = preshipmentChangeSkuState;
        }

        public Integer getOldSkuId() {
            return oldSkuId;
        }

        public void setOldSkuId(Integer oldSkuId) {
            this.oldSkuId = oldSkuId;
        }

        public Integer getNewSkuId() {
            return newSkuId;
        }

        public void setNewSkuId(Integer newSkuId) {
            this.newSkuId = newSkuId;
        }

        public Integer getDdlTimeStamp() {
            return ddlTimeStamp;
        }

        public void setDdlTimeStamp(Integer ddlTimeStamp) {
            this.ddlTimeStamp = ddlTimeStamp;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfoMainProductList {
        /**
         * 赠品数量
         */
        @JsonProperty("gift_cnt")
        private Integer giftCnt;
        /**
         * 活动id
         */
        @JsonProperty("task_id")
        private Integer taskId;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 主品sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;

        public Integer getGiftCnt() {
            return giftCnt;
        }

        public void setGiftCnt(Integer giftCnt) {
            this.giftCnt = giftCnt;
        }

        public Integer getTaskId() {
            return taskId;
        }

        public void setTaskId(Integer taskId) {
            this.taskId = taskId;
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
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfo {
        /**
         * 赠品对应的主品信息
         */
        @JsonProperty("main_product_list")
        private List<WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfoMainProductList> mainProductList;

        public List<WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfoMainProductList> getMainProductList() {
            return mainProductList;
        }

        public void setMainProductList(List<WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfoMainProductList> mainProductList) {
            this.mainProductList = mainProductList;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosDropshipInfo {
        /**
         * 代发单号
         */
        @JsonProperty("ds_order_id")
        private Integer dsOrderId;

        public Integer getDsOrderId() {
            return dsOrderId;
        }

        public void setDsOrderId(Integer dsOrderId) {
            this.dsOrderId = dsOrderId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosSupplyOrderProductInfo {
        /**
         * 供货单号
         */
        @JsonProperty("supply_order_id")
        private Integer supplyOrderId;

        public Integer getSupplyOrderId() {
            return supplyOrderId;
        }

        public void setSupplyOrderId(Integer supplyOrderId) {
            this.supplyOrderId = supplyOrderId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosCustomInfo {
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

    class WeChatGetorderRespOrderOrderDetailProductInfosAcceptChangeSkuInfo {
        /**
         * 收礼是否更换sku，1表示收礼进行了更换
         */
        @JsonProperty("change_sku")
        private Integer changeSku;
        /**
         * change_sku=1展示，表示旧sku_id
         */
        @JsonProperty("old_sku_id")
        private Integer oldSkuId;
        /**
         * 收礼者是否拉起过选一款半屏，1表示拉起过
         */
        @JsonProperty("receiver_choose_sku")
        private Integer receiverChooseSku;

        public Integer getChangeSku() {
            return changeSku;
        }

        public void setChangeSku(Integer changeSku) {
            this.changeSku = changeSku;
        }

        public Integer getOldSkuId() {
            return oldSkuId;
        }

        public void setOldSkuId(Integer oldSkuId) {
            this.oldSkuId = oldSkuId;
        }

        public Integer getReceiverChooseSku() {
            return receiverChooseSku;
        }

        public void setReceiverChooseSku(Integer receiverChooseSku) {
            this.receiverChooseSku = receiverChooseSku;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemListBlindBoxInfo {
        /**
         * 盲盒系列id
         */
        @JsonProperty("blind_box_series_id")
        private String blindBoxSeriesId;
        /**
         * 盲盒系列外部id
         */
        @JsonProperty("out_series_id")
        private String outSeriesId;
        /**
         * 盲盒款式id
         */
        @JsonProperty("blind_box_item_id")
        private String blindBoxItemId;
        /**
         * 盲盒款式标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 盲盒款式图片链接
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 拆盒时间
         */
        @JsonProperty("unwrap_time")
        private Integer unwrapTime;

        public String getBlindBoxSeriesId() {
            return blindBoxSeriesId;
        }

        public void setBlindBoxSeriesId(String blindBoxSeriesId) {
            this.blindBoxSeriesId = blindBoxSeriesId;
        }

        public String getOutSeriesId() {
            return outSeriesId;
        }

        public void setOutSeriesId(String outSeriesId) {
            this.outSeriesId = outSeriesId;
        }

        public String getBlindBoxItemId() {
            return blindBoxItemId;
        }

        public void setBlindBoxItemId(String blindBoxItemId) {
            this.blindBoxItemId = blindBoxItemId;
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

        public Integer getUnwrapTime() {
            return unwrapTime;
        }

        public void setUnwrapTime(Integer unwrapTime) {
            this.unwrapTime = unwrapTime;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemList {
        /**
         * 订单中某件商品的常量编号，订单内每一件商品的唯一标识，下单
         * 后不会发生变化
         */
        @JsonProperty("item_unique_id")
        private String itemUniqueId;
        /**
         * 潮玩拆盒信息
         */
        @JsonProperty("blind_box_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemListBlindBoxInfo blindBoxInfo;

        public String getItemUniqueId() {
            return itemUniqueId;
        }

        public void setItemUniqueId(String itemUniqueId) {
            this.itemUniqueId = itemUniqueId;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemListBlindBoxInfo getBlindBoxInfo() {
            return blindBoxInfo;
        }

        public void setBlindBoxInfo(WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemListBlindBoxInfo blindBoxInfo) {
            this.blindBoxInfo = blindBoxInfo;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfosVoucherProductInfo {
        /**
         * 是否需要预约
         */
        @JsonProperty("need_appointment")
        private Integer needAppointment;

        public Integer getNeedAppointment() {
            return needAppointment;
        }

        public void setNeedAppointment(Integer needAppointment) {
            this.needAppointment = needAppointment;
        }
    }

    class WeChatGetorderRespOrderOrderDetailProductInfos {
        /**
         * 商品id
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
         * 售卖单价，单位为分
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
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
         * 正在售后/退款流程中的 sku 数量
         */
        @JsonProperty("on_aftersale_sku_cnt")
        private Integer onAftersaleSkuCnt;
        /**
         * 完成售后/退款的 sku 数量
         */
        @JsonProperty("finish_aftersale_sku_cnt")
        private Integer finishAftersaleSkuCnt;
        /**
         * sku编码（商家自定义编码）
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 市场单价，单位为分
         */
        @JsonProperty("market_price")
        private Integer marketPrice;
        /**
         * sku属性
         */
        @JsonProperty("sku_attrs")
        private List<WeChatGetorderRespOrderOrderDetailProductInfosSkuAttrs> skuAttrs;
        /**
         * sku实付总价，取estimate_price和change_price中较小值
         */
        @JsonProperty("real_price")
        private Integer realPrice;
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
         * 是否有商家优惠金额，非必填，默认为false
         */
        @JsonProperty("is_discounted")
        private Boolean isDiscounted;
        /**
         * 使用所有优惠后sku总价，非必填，有优惠金额时必填
         */
        @JsonProperty("estimate_price")
        private Integer estimatePrice;
        /**
         * 是否修改过价格，非必填，默认为false
         */
        @JsonProperty("is_change_price")
        private Boolean isChangePrice;
        /**
         * 改价后sku总价，非必填，is_change_price为true时有值
         */
        @JsonProperty("change_price")
        private Integer changePrice;
        /**
         * 区域库存id
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 商品发货信息
         */
        @JsonProperty("sku_deliver_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosSkuDeliverInfo skuDeliverInfo;
        /**
         * 商品额外服务信息
         */
        @JsonProperty("extra_service")
        private WeChatGetorderRespOrderOrderDetailProductInfosExtraService extraService;
        /**
         * 商品物流服务信息，每种物流服务对应一个子字段，可同时包含多
         * 种服务
         */
        @JsonProperty("logistics_service")
        private WeChatGetorderRespOrderOrderDetailProductInfosLogisticsService logisticsService;
        /**
         * 是否使用了会员积分抵扣
         */
        @JsonProperty("use_deduction")
        private Boolean useDeduction;
        /**
         * 会员积分抵扣金额，单位为分
         */
        @JsonProperty("deduction_price")
        private Integer deductionPrice;
        /**
         * 本地生活券码信息
         */
        @JsonProperty("voucher_list")
        private List<WeChatGetorderRespOrderOrderDetailProductInfosVoucherList> voucherList;
        /**
         * 商品优惠券信息。逐步替换 order.order_detail.coupon_info
         */
        @JsonProperty("order_product_coupon_info_list")
        private List<WeChatGetorderRespOrderOrderDetailProductInfosOrderProductCouponInfoList> orderProductCouponInfoList;
        /**
         * 商品发货时效，超时此时间未发货即为发货超时
         */
        @JsonProperty("delivery_deadline")
        private Integer deliveryDeadline;
        /**
         * 商家优惠金额，单位为分
         */
        @JsonProperty("merchant_discounted_price")
        private Integer merchantDiscountedPrice;
        /**
         * 达人优惠金额，单位为分
         */
        @JsonProperty("finder_discounted_price")
        private Integer finderDiscountedPrice;
        /**
         * 是否赠品，非必填，赠品商品返回，1:是赠品
         */
        @JsonProperty("is_free_gift")
        private Integer isFreeGift;
        /**
         * 订单内商品维度会员权益优惠金额
         */
        @JsonProperty("vip_discounted_price")
        private Integer vipDiscountedPrice;
        /**
         * 商品常量编号，订单内商品唯一标识，下单后不会发生变化
         */
        @JsonProperty("product_unique_id")
        private String productUniqueId;
        /**
         * 收礼后发货前更换sku信息
         */
        @JsonProperty("change_sku_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosChangeSkuInfo changeSkuInfo;
        /**
         * 赠品信息
         */
        @JsonProperty("free_gift_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfo freeGiftInfo;
        /**
         * 订单内商品维度一起买优惠金额
         */
        @JsonProperty("bulkbuy_discounted_price")
        private Integer bulkbuyDiscountedPrice;
        /**
         * 订单内商品维度国补优惠金额
         */
        @JsonProperty("national_subsidy_discounted_price")
        private Integer nationalSubsidyDiscountedPrice;
        /**
         * 代发单相关信息
         */
        @JsonProperty("dropship_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosDropshipInfo dropshipInfo;
        /**
         * 是否闪购商品
         */
        @JsonProperty("is_flash_sale")
        private Boolean isFlashSale;
        /**
         * 订单内商品维度地方补贴优惠金额(商家出资)
         */
        @JsonProperty("national_subsidy_merchant_discounted_price")
        private Integer nationalSubsidyMerchantDiscountedPrice;
        /**
         * 订单内商品维度活动商家补贴，即参与平台补贴活动时商家通过活
         * 动报名价优惠的部分
         */
        @JsonProperty("platform_activity_merchant_discounted_price")
        private Integer platformActivityMerchantDiscountedPrice;
        /**
         * 订单内商品维度平台券优惠金额
         */
        @JsonProperty("cash_coupon_discounted_price")
        private Integer cashCouponDiscountedPrice;
        /**
         * 限时抢购优惠金额
         */
        @JsonProperty("limited_discount_discounted_price")
        private Integer limitedDiscountDiscountedPrice;
        /**
         * 商家点赞买优惠金额
         */
        @JsonProperty("normal_friends_like_discounted_price")
        private Integer normalFriendsLikeDiscountedPrice;
        /**
         * 供货单相关信息
         */
        @JsonProperty("supply_order_product_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosSupplyOrderProductInfo supplyOrderProductInfo;
        /**
         * 商品定制信息
         */
        @JsonProperty("custom_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosCustomInfo customInfo;
        /**
         * 订单内商品维度商家实收金额（含平台补贴分摊）
         */
        @JsonProperty("sku_merchant_receive_amount")
        private Integer skuMerchantReceiveAmount;
        /**
         * 收礼更换sku相关信息
         */
        @JsonProperty("accept_change_sku_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosAcceptChangeSkuInfo acceptChangeSkuInfo;
        /**
         * 订单中同一sku_id下每件商品的具体信息
         */
        @JsonProperty("order_product_item_list")
        private WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemList orderProductItemList;
        /**
         * 本地生活信息
         */
        @JsonProperty("voucher_product_info")
        private WeChatGetorderRespOrderOrderDetailProductInfosVoucherProductInfo voucherProductInfo;
        /**
         * 商品代发信息列表（拆件分配场景，每份对应一条；整体分配请使
         * 用 dropship_info）
         */
        @JsonProperty("dropship_info_list")
        private List<String> dropshipInfoList;
        /**
         * 订单内商品维度小店金币抵扣优惠金额
         */
        @JsonProperty("point_discounted_price")
        private Integer pointDiscountedPrice;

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

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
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

        public Integer getOnAftersaleSkuCnt() {
            return onAftersaleSkuCnt;
        }

        public void setOnAftersaleSkuCnt(Integer onAftersaleSkuCnt) {
            this.onAftersaleSkuCnt = onAftersaleSkuCnt;
        }

        public Integer getFinishAftersaleSkuCnt() {
            return finishAftersaleSkuCnt;
        }

        public void setFinishAftersaleSkuCnt(Integer finishAftersaleSkuCnt) {
            this.finishAftersaleSkuCnt = finishAftersaleSkuCnt;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public Integer getMarketPrice() {
            return marketPrice;
        }

        public void setMarketPrice(Integer marketPrice) {
            this.marketPrice = marketPrice;
        }

        public List<WeChatGetorderRespOrderOrderDetailProductInfosSkuAttrs> getSkuAttrs() {
            return skuAttrs;
        }

        public void setSkuAttrs(List<WeChatGetorderRespOrderOrderDetailProductInfosSkuAttrs> skuAttrs) {
            this.skuAttrs = skuAttrs;
        }

        public Integer getRealPrice() {
            return realPrice;
        }

        public void setRealPrice(Integer realPrice) {
            this.realPrice = realPrice;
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

        public Boolean getIsDiscounted() {
            return isDiscounted;
        }

        public void setIsDiscounted(Boolean isDiscounted) {
            this.isDiscounted = isDiscounted;
        }

        public Integer getEstimatePrice() {
            return estimatePrice;
        }

        public void setEstimatePrice(Integer estimatePrice) {
            this.estimatePrice = estimatePrice;
        }

        public Boolean getIsChangePrice() {
            return isChangePrice;
        }

        public void setIsChangePrice(Boolean isChangePrice) {
            this.isChangePrice = isChangePrice;
        }

        public Integer getChangePrice() {
            return changePrice;
        }

        public void setChangePrice(Integer changePrice) {
            this.changePrice = changePrice;
        }

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosSkuDeliverInfo getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(WeChatGetorderRespOrderOrderDetailProductInfosSkuDeliverInfo skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosExtraService getExtraService() {
            return extraService;
        }

        public void setExtraService(WeChatGetorderRespOrderOrderDetailProductInfosExtraService extraService) {
            this.extraService = extraService;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosLogisticsService getLogisticsService() {
            return logisticsService;
        }

        public void setLogisticsService(WeChatGetorderRespOrderOrderDetailProductInfosLogisticsService logisticsService) {
            this.logisticsService = logisticsService;
        }

        public Boolean getUseDeduction() {
            return useDeduction;
        }

        public void setUseDeduction(Boolean useDeduction) {
            this.useDeduction = useDeduction;
        }

        public Integer getDeductionPrice() {
            return deductionPrice;
        }

        public void setDeductionPrice(Integer deductionPrice) {
            this.deductionPrice = deductionPrice;
        }

        public List<WeChatGetorderRespOrderOrderDetailProductInfosVoucherList> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<WeChatGetorderRespOrderOrderDetailProductInfosVoucherList> voucherList) {
            this.voucherList = voucherList;
        }

        public List<WeChatGetorderRespOrderOrderDetailProductInfosOrderProductCouponInfoList> getOrderProductCouponInfoList() {
            return orderProductCouponInfoList;
        }

        public void setOrderProductCouponInfoList(List<WeChatGetorderRespOrderOrderDetailProductInfosOrderProductCouponInfoList> orderProductCouponInfoList) {
            this.orderProductCouponInfoList = orderProductCouponInfoList;
        }

        public Integer getDeliveryDeadline() {
            return deliveryDeadline;
        }

        public void setDeliveryDeadline(Integer deliveryDeadline) {
            this.deliveryDeadline = deliveryDeadline;
        }

        public Integer getMerchantDiscountedPrice() {
            return merchantDiscountedPrice;
        }

        public void setMerchantDiscountedPrice(Integer merchantDiscountedPrice) {
            this.merchantDiscountedPrice = merchantDiscountedPrice;
        }

        public Integer getFinderDiscountedPrice() {
            return finderDiscountedPrice;
        }

        public void setFinderDiscountedPrice(Integer finderDiscountedPrice) {
            this.finderDiscountedPrice = finderDiscountedPrice;
        }

        public Integer getIsFreeGift() {
            return isFreeGift;
        }

        public void setIsFreeGift(Integer isFreeGift) {
            this.isFreeGift = isFreeGift;
        }

        public Integer getVipDiscountedPrice() {
            return vipDiscountedPrice;
        }

        public void setVipDiscountedPrice(Integer vipDiscountedPrice) {
            this.vipDiscountedPrice = vipDiscountedPrice;
        }

        public String getProductUniqueId() {
            return productUniqueId;
        }

        public void setProductUniqueId(String productUniqueId) {
            this.productUniqueId = productUniqueId;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosChangeSkuInfo getChangeSkuInfo() {
            return changeSkuInfo;
        }

        public void setChangeSkuInfo(WeChatGetorderRespOrderOrderDetailProductInfosChangeSkuInfo changeSkuInfo) {
            this.changeSkuInfo = changeSkuInfo;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfo getFreeGiftInfo() {
            return freeGiftInfo;
        }

        public void setFreeGiftInfo(WeChatGetorderRespOrderOrderDetailProductInfosFreeGiftInfo freeGiftInfo) {
            this.freeGiftInfo = freeGiftInfo;
        }

        public Integer getBulkbuyDiscountedPrice() {
            return bulkbuyDiscountedPrice;
        }

        public void setBulkbuyDiscountedPrice(Integer bulkbuyDiscountedPrice) {
            this.bulkbuyDiscountedPrice = bulkbuyDiscountedPrice;
        }

        public Integer getNationalSubsidyDiscountedPrice() {
            return nationalSubsidyDiscountedPrice;
        }

        public void setNationalSubsidyDiscountedPrice(Integer nationalSubsidyDiscountedPrice) {
            this.nationalSubsidyDiscountedPrice = nationalSubsidyDiscountedPrice;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosDropshipInfo getDropshipInfo() {
            return dropshipInfo;
        }

        public void setDropshipInfo(WeChatGetorderRespOrderOrderDetailProductInfosDropshipInfo dropshipInfo) {
            this.dropshipInfo = dropshipInfo;
        }

        public Boolean getIsFlashSale() {
            return isFlashSale;
        }

        public void setIsFlashSale(Boolean isFlashSale) {
            this.isFlashSale = isFlashSale;
        }

        public Integer getNationalSubsidyMerchantDiscountedPrice() {
            return nationalSubsidyMerchantDiscountedPrice;
        }

        public void setNationalSubsidyMerchantDiscountedPrice(Integer nationalSubsidyMerchantDiscountedPrice) {
            this.nationalSubsidyMerchantDiscountedPrice = nationalSubsidyMerchantDiscountedPrice;
        }

        public Integer getPlatformActivityMerchantDiscountedPrice() {
            return platformActivityMerchantDiscountedPrice;
        }

        public void setPlatformActivityMerchantDiscountedPrice(Integer platformActivityMerchantDiscountedPrice) {
            this.platformActivityMerchantDiscountedPrice = platformActivityMerchantDiscountedPrice;
        }

        public Integer getCashCouponDiscountedPrice() {
            return cashCouponDiscountedPrice;
        }

        public void setCashCouponDiscountedPrice(Integer cashCouponDiscountedPrice) {
            this.cashCouponDiscountedPrice = cashCouponDiscountedPrice;
        }

        public Integer getLimitedDiscountDiscountedPrice() {
            return limitedDiscountDiscountedPrice;
        }

        public void setLimitedDiscountDiscountedPrice(Integer limitedDiscountDiscountedPrice) {
            this.limitedDiscountDiscountedPrice = limitedDiscountDiscountedPrice;
        }

        public Integer getNormalFriendsLikeDiscountedPrice() {
            return normalFriendsLikeDiscountedPrice;
        }

        public void setNormalFriendsLikeDiscountedPrice(Integer normalFriendsLikeDiscountedPrice) {
            this.normalFriendsLikeDiscountedPrice = normalFriendsLikeDiscountedPrice;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosSupplyOrderProductInfo getSupplyOrderProductInfo() {
            return supplyOrderProductInfo;
        }

        public void setSupplyOrderProductInfo(WeChatGetorderRespOrderOrderDetailProductInfosSupplyOrderProductInfo supplyOrderProductInfo) {
            this.supplyOrderProductInfo = supplyOrderProductInfo;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosCustomInfo getCustomInfo() {
            return customInfo;
        }

        public void setCustomInfo(WeChatGetorderRespOrderOrderDetailProductInfosCustomInfo customInfo) {
            this.customInfo = customInfo;
        }

        public Integer getSkuMerchantReceiveAmount() {
            return skuMerchantReceiveAmount;
        }

        public void setSkuMerchantReceiveAmount(Integer skuMerchantReceiveAmount) {
            this.skuMerchantReceiveAmount = skuMerchantReceiveAmount;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosAcceptChangeSkuInfo getAcceptChangeSkuInfo() {
            return acceptChangeSkuInfo;
        }

        public void setAcceptChangeSkuInfo(WeChatGetorderRespOrderOrderDetailProductInfosAcceptChangeSkuInfo acceptChangeSkuInfo) {
            this.acceptChangeSkuInfo = acceptChangeSkuInfo;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemList getOrderProductItemList() {
            return orderProductItemList;
        }

        public void setOrderProductItemList(WeChatGetorderRespOrderOrderDetailProductInfosOrderProductItemList orderProductItemList) {
            this.orderProductItemList = orderProductItemList;
        }

        public WeChatGetorderRespOrderOrderDetailProductInfosVoucherProductInfo getVoucherProductInfo() {
            return voucherProductInfo;
        }

        public void setVoucherProductInfo(WeChatGetorderRespOrderOrderDetailProductInfosVoucherProductInfo voucherProductInfo) {
            this.voucherProductInfo = voucherProductInfo;
        }

        public List<String> getDropshipInfoList() {
            return dropshipInfoList;
        }

        public void setDropshipInfoList(List<String> dropshipInfoList) {
            this.dropshipInfoList = dropshipInfoList;
        }

        public Integer getPointDiscountedPrice() {
            return pointDiscountedPrice;
        }

        public void setPointDiscountedPrice(Integer pointDiscountedPrice) {
            this.pointDiscountedPrice = pointDiscountedPrice;
        }
    }

    class WeChatGetorderRespOrderOrderDetailPayInfo {
        /**
         * 支付方式，已支付订单会返回本字段
         */
        @JsonProperty("payment_method")
        private Integer paymentMethod;
        /**
         * 支付时间，秒级时间戳, 先用后付订单(payment_method=2)本字段
         * 的值为用户确认先用后付订单的时间，抽奖0元订单(payment_meth
         * od=3)或者会员积分兑换订单(payment_method=4)没有发生实际支
         * 付，本字段的值为下单时间
         */
        @JsonProperty("pay_time")
        private Integer payTime;
        /**
         * 支付订单号，先用后付订单(payment_method=2)在用户实际扣款前
         * (确认收货时)本字段为空, 抽奖0元订单(payment_method=3)或者
         * 会员积分兑换订单(payment_method=4)本字段为空 查询订单流水
         * 列表
         */
        @JsonProperty("transaction_id")
        private String transactionId;

        public Integer getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(Integer paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public Integer getPayTime() {
            return payTime;
        }

        public void setPayTime(Integer payTime) {
            this.payTime = payTime;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailPriceInfo {
        /**
         * 商品总价，单位为分
         */
        @JsonProperty("product_price")
        private Integer productPrice;
        /**
         * 用户实付金额，单位为分order_price=original_order_price-dis
         * counted_price-finder_discounted_price-deduction_price-chan
         * ge_down_price-bulkbuy_discounted_price-national_subsidy_di
         * scounted_price-cash_coupon_discounted_price- national_subs
         * idy_merchant_discounted_price- platform_activity_merchant_
         * discounted_price-point_discounted_price
         */
        @JsonProperty("order_price")
        private Integer orderPrice;
        /**
         * 运费，单位为分
         */
        @JsonProperty("freight")
        private Integer freight;
        /**
         * 商家优惠金额，单位为分，非必填，有商家优惠时返回
         */
        @JsonProperty("discounted_price")
        private Integer discountedPrice;
        /**
         * 是否有商家优惠券优惠
         */
        @JsonProperty("is_discounted")
        private Boolean isDiscounted;
        /**
         * 订单原始价格，单位为分，original_order_price=product_price
         * +freigh
         */
        @JsonProperty("original_order_price")
        private Integer originalOrderPrice;
        /**
         * 商品预估价格，单位为分
         */
        @JsonProperty("estimate_product_price")
        private Integer estimateProductPrice;
        /**
         * 改价后降低金额，单位为分
         */
        @JsonProperty("change_down_price")
        private Integer changeDownPrice;
        /**
         * 改价后运费，单位为分
         */
        @JsonProperty("change_freight")
        private Integer changeFreight;
        /**
         * 是否修改运费
         */
        @JsonProperty("is_change_freight")
        private Boolean isChangeFreight;
        /**
         * 是否使用了会员积分抵扣
         */
        @JsonProperty("use_deduction")
        private Boolean useDeduction;
        /**
         * 会员积分抵扣金额，单位为分
         */
        @JsonProperty("deduction_price")
        private Integer deductionPrice;
        /**
         * 商家实收金额，单位为分
         */
        @JsonProperty("merchant_receieve_price")
        private Integer merchantReceievePrice;
        /**
         * 商家优惠金额，单位为分，含义同discounted_price，必填
         */
        @JsonProperty("merchant_discounted_price")
        private Integer merchantDiscountedPrice;
        /**
         * 达人优惠金额，单位为分
         */
        @JsonProperty("finder_discounted_price")
        private Integer finderDiscountedPrice;
        /**
         * 订单维度会员权益优惠金额
         */
        @JsonProperty("vip_discounted_price")
        private Integer vipDiscountedPrice;
        /**
         * 订单维度一起买优惠金额
         */
        @JsonProperty("bulkbuy_discounted_price")
        private Integer bulkbuyDiscountedPrice;
        /**
         * 订单维度国补优惠金额
         */
        @JsonProperty("national_subsidy_discounted_price")
        private Integer nationalSubsidyDiscountedPrice;
        /**
         * 订单维度平台券优惠金额
         */
        @JsonProperty("cash_coupon_discounted_price")
        private Integer cashCouponDiscountedPrice;
        /**
         * 订单维度地方补贴优惠(商家出资)
         */
        @JsonProperty("national_subsidy_merchant_discounted_price")
        private Integer nationalSubsidyMerchantDiscountedPrice;
        /**
         * 活动商家补贴，即参与平台补贴活动时商家通过活动报名价优惠的
         * 部分
         */
        @JsonProperty("platform_activity_merchant_discounted_price")
        private Integer platformActivityMerchantDiscountedPrice;
        /**
         * 限时抢购优惠金额
         */
        @JsonProperty("limited_discount_discounted_price")
        private Integer limitedDiscountDiscountedPrice;
        /**
         * 商家点赞买优惠金额
         */
        @JsonProperty("normal_friends_like_discounted_price")
        private Integer normalFriendsLikeDiscountedPrice;
        /**
         * 订单维度小店金币抵扣优惠金额
         */
        @JsonProperty("point_discounted_price")
        private Integer pointDiscountedPrice;

        public Integer getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(Integer productPrice) {
            this.productPrice = productPrice;
        }

        public Integer getOrderPrice() {
            return orderPrice;
        }

        public void setOrderPrice(Integer orderPrice) {
            this.orderPrice = orderPrice;
        }

        public Integer getFreight() {
            return freight;
        }

        public void setFreight(Integer freight) {
            this.freight = freight;
        }

        public Integer getDiscountedPrice() {
            return discountedPrice;
        }

        public void setDiscountedPrice(Integer discountedPrice) {
            this.discountedPrice = discountedPrice;
        }

        public Boolean getIsDiscounted() {
            return isDiscounted;
        }

        public void setIsDiscounted(Boolean isDiscounted) {
            this.isDiscounted = isDiscounted;
        }

        public Integer getOriginalOrderPrice() {
            return originalOrderPrice;
        }

        public void setOriginalOrderPrice(Integer originalOrderPrice) {
            this.originalOrderPrice = originalOrderPrice;
        }

        public Integer getEstimateProductPrice() {
            return estimateProductPrice;
        }

        public void setEstimateProductPrice(Integer estimateProductPrice) {
            this.estimateProductPrice = estimateProductPrice;
        }

        public Integer getChangeDownPrice() {
            return changeDownPrice;
        }

        public void setChangeDownPrice(Integer changeDownPrice) {
            this.changeDownPrice = changeDownPrice;
        }

        public Integer getChangeFreight() {
            return changeFreight;
        }

        public void setChangeFreight(Integer changeFreight) {
            this.changeFreight = changeFreight;
        }

        public Boolean getIsChangeFreight() {
            return isChangeFreight;
        }

        public void setIsChangeFreight(Boolean isChangeFreight) {
            this.isChangeFreight = isChangeFreight;
        }

        public Boolean getUseDeduction() {
            return useDeduction;
        }

        public void setUseDeduction(Boolean useDeduction) {
            this.useDeduction = useDeduction;
        }

        public Integer getDeductionPrice() {
            return deductionPrice;
        }

        public void setDeductionPrice(Integer deductionPrice) {
            this.deductionPrice = deductionPrice;
        }

        public Integer getMerchantReceievePrice() {
            return merchantReceievePrice;
        }

        public void setMerchantReceievePrice(Integer merchantReceievePrice) {
            this.merchantReceievePrice = merchantReceievePrice;
        }

        public Integer getMerchantDiscountedPrice() {
            return merchantDiscountedPrice;
        }

        public void setMerchantDiscountedPrice(Integer merchantDiscountedPrice) {
            this.merchantDiscountedPrice = merchantDiscountedPrice;
        }

        public Integer getFinderDiscountedPrice() {
            return finderDiscountedPrice;
        }

        public void setFinderDiscountedPrice(Integer finderDiscountedPrice) {
            this.finderDiscountedPrice = finderDiscountedPrice;
        }

        public Integer getVipDiscountedPrice() {
            return vipDiscountedPrice;
        }

        public void setVipDiscountedPrice(Integer vipDiscountedPrice) {
            this.vipDiscountedPrice = vipDiscountedPrice;
        }

        public Integer getBulkbuyDiscountedPrice() {
            return bulkbuyDiscountedPrice;
        }

        public void setBulkbuyDiscountedPrice(Integer bulkbuyDiscountedPrice) {
            this.bulkbuyDiscountedPrice = bulkbuyDiscountedPrice;
        }

        public Integer getNationalSubsidyDiscountedPrice() {
            return nationalSubsidyDiscountedPrice;
        }

        public void setNationalSubsidyDiscountedPrice(Integer nationalSubsidyDiscountedPrice) {
            this.nationalSubsidyDiscountedPrice = nationalSubsidyDiscountedPrice;
        }

        public Integer getCashCouponDiscountedPrice() {
            return cashCouponDiscountedPrice;
        }

        public void setCashCouponDiscountedPrice(Integer cashCouponDiscountedPrice) {
            this.cashCouponDiscountedPrice = cashCouponDiscountedPrice;
        }

        public Integer getNationalSubsidyMerchantDiscountedPrice() {
            return nationalSubsidyMerchantDiscountedPrice;
        }

        public void setNationalSubsidyMerchantDiscountedPrice(Integer nationalSubsidyMerchantDiscountedPrice) {
            this.nationalSubsidyMerchantDiscountedPrice = nationalSubsidyMerchantDiscountedPrice;
        }

        public Integer getPlatformActivityMerchantDiscountedPrice() {
            return platformActivityMerchantDiscountedPrice;
        }

        public void setPlatformActivityMerchantDiscountedPrice(Integer platformActivityMerchantDiscountedPrice) {
            this.platformActivityMerchantDiscountedPrice = platformActivityMerchantDiscountedPrice;
        }

        public Integer getLimitedDiscountDiscountedPrice() {
            return limitedDiscountDiscountedPrice;
        }

        public void setLimitedDiscountDiscountedPrice(Integer limitedDiscountDiscountedPrice) {
            this.limitedDiscountDiscountedPrice = limitedDiscountDiscountedPrice;
        }

        public Integer getNormalFriendsLikeDiscountedPrice() {
            return normalFriendsLikeDiscountedPrice;
        }

        public void setNormalFriendsLikeDiscountedPrice(Integer normalFriendsLikeDiscountedPrice) {
            this.normalFriendsLikeDiscountedPrice = normalFriendsLikeDiscountedPrice;
        }

        public Integer getPointDiscountedPrice() {
            return pointDiscountedPrice;
        }

        public void setPointDiscountedPrice(Integer pointDiscountedPrice) {
            this.pointDiscountedPrice = pointDiscountedPrice;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo {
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
         * 虚拟号过期时间
         */
        @JsonProperty("virtual_tel_expire_time")
        private Integer virtualTelExpireTime;
        /**
         * 已延期次数
         */
        @JsonProperty("has_delay_times")
        private Integer hasDelayTimes;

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

        public Integer getVirtualTelExpireTime() {
            return virtualTelExpireTime;
        }

        public void setVirtualTelExpireTime(Integer virtualTelExpireTime) {
            this.virtualTelExpireTime = virtualTelExpireTime;
        }

        public Integer getHasDelayTimes() {
            return hasDelayTimes;
        }

        public void setHasDelayTimes(Integer hasDelayTimes) {
            this.hasDelayTimes = hasDelayTimes;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfo {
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
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo telNumberExtInfo;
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

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo getTelNumberExtInfo() {
            return telNumberExtInfo;
        }

        public void setTelNumberExtInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfoTelNumberExtInfo telNumberExtInfo) {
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

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoProductInfos {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * sku_id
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

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfoWarehouseAddress {
        /**
         * 中转仓收货人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系方式（中转仓官方客服电话）
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 中转仓所在省份
         */
        @JsonProperty("province")
        private String province;
        /**
         * 中转仓所在城市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 中转仓所在区域
         */
        @JsonProperty("country")
        private String country;
        /**
         * 中转仓所在街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 中转仓详细地址
         */
        @JsonProperty("address")
        private String address;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getStreet() {
            return street;
        }

        public void setStreet(String street) {
            this.street = street;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfo {
        /**
         * B段快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * B段快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 中转仓信息（B段运单发货地）
         */
        @JsonProperty("warehouse_address")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfoWarehouseAddress warehouseAddress;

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

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfoWarehouseAddress getWarehouseAddress() {
            return warehouseAddress;
        }

        public void setWarehouseAddress(WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfoWarehouseAddress warehouseAddress) {
            this.warehouseAddress = warehouseAddress;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfo {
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
        private List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoProductInfos> productInfos;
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
         * 偏远中转订单的B段运单信息，A段单号为原waybill_id字段
         */
        @JsonProperty("extra_logistics_info")
        private List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfo> extraLogisticsInfo;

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

        public List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoProductInfos> getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoProductInfos> productInfos) {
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

        public List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfo> getExtraLogisticsInfo() {
            return extraLogisticsInfo;
        }

        public void setExtraLogisticsInfo(List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfoExtraLogisticsInfo> extraLogisticsInfo) {
            this.extraLogisticsInfo = extraLogisticsInfo;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReviewTelNumberExtInfo {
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

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReview {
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
         * 虚拟发货订单联系方式(deliver_method=1时返回)，具体结构请参
         * 考TelNumberExtInfo结构体
         */
        @JsonProperty("virtual_order_tel_number")
        private String virtualOrderTelNumber;
        /**
         * 额外的联系方式信息（虚拟号码相关）
         */
        @JsonProperty("tel_number_ext_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReviewTelNumberExtInfo telNumberExtInfo;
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

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReviewTelNumberExtInfo getTelNumberExtInfo() {
            return telNumberExtInfo;
        }

        public void setTelNumberExtInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReviewTelNumberExtInfo telNumberExtInfo) {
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

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoRechargeInfo {
        /**
         * 虚拟商品充值账号，当account_type=qq或phone_number或mail的
         * 时候返回
         */
        @JsonProperty("account_no")
        private String accountNo;
        /**
         * 账号充值类型，可选项: weixin(微信号),qq(qq),phone_number(
         * 电话号码),mail(邮箱)
         */
        @JsonProperty("account_type")
        private String accountType;
        /**
         * 当account_type="weixin"的时候返回
         */
        @JsonProperty("wx_openid")
        private String wxOpenid;

        public String getAccountNo() {
            return accountNo;
        }

        public void setAccountNo(String accountNo) {
            this.accountNo = accountNo;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

        public String getWxOpenid() {
            return wxOpenid;
        }

        public void setWxOpenid(String wxOpenid) {
            this.wxOpenid = wxOpenid;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoQualityInspectInfo {
        /**
         * 质检状态
         */
        @JsonProperty("inspect_status")
        private Integer inspectStatus;

        public Integer getInspectStatus() {
            return inspectStatus;
        }

        public void setInspectStatus(Integer inspectStatus) {
            this.inspectStatus = inspectStatus;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfoSnInfo {
        /**
         * -
         */
        @JsonProperty("sn_code")
        private String snCode;

        public String getSnCode() {
            return snCode;
        }

        public void setSnCode(String snCode) {
            this.snCode = snCode;
        }
    }

    class WeChatGetorderRespOrderOrderDetailDeliveryInfo {
        /**
         * 地址信息
         */
        @JsonProperty("address_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfo addressInfo;
        /**
         * 发货物流信息
         */
        @JsonProperty("delivery_product_info")
        private List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfo> deliveryProductInfo;
        /**
         * 发货完成时间，秒级时间戳
         */
        @JsonProperty("ship_done_time")
        private Integer shipDoneTime;
        /**
         * 订单发货方式，0：普通物流，1/3 虚拟发货，由商品的同名字段
         * 决定
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;
        /**
         * 用户下单后申请修改收货地址，商家同意后该字段会覆盖订单地址
         * 信息
         */
        @JsonProperty("address_under_review")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReview addressUnderReview;
        /**
         * 修改地址申请时间，秒级时间戳
         */
        @JsonProperty("address_apply_time")
        private Integer addressApplyTime;
        /**
         * 当deliver_method=3的时候返回，虚拟商品充值账户信息
         */
        @JsonProperty("recharge_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoRechargeInfo rechargeInfo;
        /**
         * 电子面单跨店铺取号的订单密钥
         */
        @JsonProperty("ewaybill_order_code")
        private String ewaybillOrderCode;
        /**
         * 订单质检类型 2：生鲜类质检； 1：珠宝玉石类质检； 0：不需要
         * ； 不传递本字段表示不需要
         */
        @JsonProperty("quality_inspect_type")
        private Integer qualityInspectType;
        /**
         * 质检信息，quality_inspect_type>0时返回
         */
        @JsonProperty("quality_inspect_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoQualityInspectInfo qualityInspectInfo;
        /**
         * 供货商代发标记： 0: 不可代发; 1: 未分配代发; 2: 部分分配;
         * 3: 已分配. 可结合商品列表 dropship_info 判断具体商品维度代
         * 发情况。订单分配逻辑，详见订单分配API
         */
        @JsonProperty("dropship_flag")
        private Integer dropshipFlag;
        /**
         * 预计发货时间
         */
        @JsonProperty("predict_delivery_time")
        private Integer predictDeliveryTime;
        /**
         * 发货时效类型： 1: 正常发货； 2: 发货协商； 3: 发货报备. 4:
         * 用户预约; 100: 用户预约暂不发货.
         */
        @JsonProperty("delivery_time_type")
        private Integer deliveryTimeType;
        /**
         * 同城发货标记： 1：同城发货;
         */
        @JsonProperty("intracity_delivery_flag")
        private Integer intracityDeliveryFlag;
        /**
         * 物流履约方式，枚举值见ExpressType。 枚举1=偏远中转
         */
        @JsonProperty("express_type")
        private Integer expressType;
        /**
         * SN码标记 1: 发货时需要传入SN码
         */
        @JsonProperty("sn_code_flag")
        private Integer snCodeFlag;
        /**
         * SN码信息
         */
        @JsonProperty("sn_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfoSnInfo snInfo;

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfo> getDeliveryProductInfo() {
            return deliveryProductInfo;
        }

        public void setDeliveryProductInfo(List<WeChatGetorderRespOrderOrderDetailDeliveryInfoDeliveryProductInfo> deliveryProductInfo) {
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

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReview getAddressUnderReview() {
            return addressUnderReview;
        }

        public void setAddressUnderReview(WeChatGetorderRespOrderOrderDetailDeliveryInfoAddressUnderReview addressUnderReview) {
            this.addressUnderReview = addressUnderReview;
        }

        public Integer getAddressApplyTime() {
            return addressApplyTime;
        }

        public void setAddressApplyTime(Integer addressApplyTime) {
            this.addressApplyTime = addressApplyTime;
        }

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoRechargeInfo getRechargeInfo() {
            return rechargeInfo;
        }

        public void setRechargeInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoRechargeInfo rechargeInfo) {
            this.rechargeInfo = rechargeInfo;
        }

        public String getEwaybillOrderCode() {
            return ewaybillOrderCode;
        }

        public void setEwaybillOrderCode(String ewaybillOrderCode) {
            this.ewaybillOrderCode = ewaybillOrderCode;
        }

        public Integer getQualityInspectType() {
            return qualityInspectType;
        }

        public void setQualityInspectType(Integer qualityInspectType) {
            this.qualityInspectType = qualityInspectType;
        }

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoQualityInspectInfo getQualityInspectInfo() {
            return qualityInspectInfo;
        }

        public void setQualityInspectInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoQualityInspectInfo qualityInspectInfo) {
            this.qualityInspectInfo = qualityInspectInfo;
        }

        public Integer getDropshipFlag() {
            return dropshipFlag;
        }

        public void setDropshipFlag(Integer dropshipFlag) {
            this.dropshipFlag = dropshipFlag;
        }

        public Integer getPredictDeliveryTime() {
            return predictDeliveryTime;
        }

        public void setPredictDeliveryTime(Integer predictDeliveryTime) {
            this.predictDeliveryTime = predictDeliveryTime;
        }

        public Integer getDeliveryTimeType() {
            return deliveryTimeType;
        }

        public void setDeliveryTimeType(Integer deliveryTimeType) {
            this.deliveryTimeType = deliveryTimeType;
        }

        public Integer getIntracityDeliveryFlag() {
            return intracityDeliveryFlag;
        }

        public void setIntracityDeliveryFlag(Integer intracityDeliveryFlag) {
            this.intracityDeliveryFlag = intracityDeliveryFlag;
        }

        public Integer getExpressType() {
            return expressType;
        }

        public void setExpressType(Integer expressType) {
            this.expressType = expressType;
        }

        public Integer getSnCodeFlag() {
            return snCodeFlag;
        }

        public void setSnCodeFlag(Integer snCodeFlag) {
            this.snCodeFlag = snCodeFlag;
        }

        public WeChatGetorderRespOrderOrderDetailDeliveryInfoSnInfo getSnInfo() {
            return snInfo;
        }

        public void setSnInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfoSnInfo snInfo) {
            this.snInfo = snInfo;
        }
    }

    class WeChatGetorderRespOrderOrderDetailExtInfo {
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
         * 确认收货时间，包括用户主动确认收货和超时自动确认收货
         */
        @JsonProperty("confirm_receipt_time")
        private Integer confirmReceiptTime;
        /**
         * 视频号id
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 直播id
         */
        @JsonProperty("live_id")
        private String liveId;
        /**
         * 下单场景
         */
        @JsonProperty("order_scene")
        private Integer orderScene;
        /**
         * 会员权益-session_id
         */
        @JsonProperty("vip_order_session_id")
        private String vipOrderSessionId;
        /**
         * 用于判断分佣单是否已生成【0：未生成 1:已生成】
         */
        @JsonProperty("commission_handling_progress")
        private Integer commissionHandlingProgress;
        /**
         * 商家备注颜色
         */
        @JsonProperty("merchant_notes_tag_color")
        private Integer merchantNotesTagColor;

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

        public Integer getConfirmReceiptTime() {
            return confirmReceiptTime;
        }

        public void setConfirmReceiptTime(Integer confirmReceiptTime) {
            this.confirmReceiptTime = confirmReceiptTime;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getLiveId() {
            return liveId;
        }

        public void setLiveId(String liveId) {
            this.liveId = liveId;
        }

        public Integer getOrderScene() {
            return orderScene;
        }

        public void setOrderScene(Integer orderScene) {
            this.orderScene = orderScene;
        }

        public String getVipOrderSessionId() {
            return vipOrderSessionId;
        }

        public void setVipOrderSessionId(String vipOrderSessionId) {
            this.vipOrderSessionId = vipOrderSessionId;
        }

        public Integer getCommissionHandlingProgress() {
            return commissionHandlingProgress;
        }

        public void setCommissionHandlingProgress(Integer commissionHandlingProgress) {
            this.commissionHandlingProgress = commissionHandlingProgress;
        }

        public Integer getMerchantNotesTagColor() {
            return merchantNotesTagColor;
        }

        public void setMerchantNotesTagColor(Integer merchantNotesTagColor) {
            this.merchantNotesTagColor = merchantNotesTagColor;
        }
    }

    class WeChatGetorderRespOrderOrderDetailCouponInfo {
        /**
         * 用户优惠券id
         */
        @JsonProperty("user_coupon_id")
        private Integer userCouponId;

        public Integer getUserCouponId() {
            return userCouponId;
        }

        public void setUserCouponId(Integer userCouponId) {
            this.userCouponId = userCouponId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailCommissionInfos {
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 分账方昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 分账方类型，0：达人【对应的可能为 finder_id，或者为 talent
         * _id】，1：带货机构
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 分账状态， 1：未结算，2：已结算
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 分账金额
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 达人视频号id
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 达人openfinderid
         */
        @JsonProperty("openfinderid")
        private String openfinderid;
        /**
         * 新带货达人 id
         */
        @JsonProperty("talent_id")
        private String talentId;
        /**
         * 带货机构 id
         */
        @JsonProperty("agency_id")
        private String agencyId;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getOpenfinderid() {
            return openfinderid;
        }

        public void setOpenfinderid(String openfinderid) {
            this.openfinderid = openfinderid;
        }

        public String getTalentId() {
            return talentId;
        }

        public void setTalentId(String talentId) {
            this.talentId = talentId;
        }

        public String getAgencyId() {
            return agencyId;
        }

        public void setAgencyId(String agencyId) {
            this.agencyId = agencyId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailSharerInfo {
        /**
         * 分享员openid
         */
        @JsonProperty("sharer_openid")
        private String sharerOpenid;
        /**
         * 分享员unionid
         */
        @JsonProperty("sharer_unionid")
        private String sharerUnionid;
        /**
         * 分享员类型，0：普通分享员，1：店铺分享员
         */
        @JsonProperty("sharer_type")
        private Integer sharerType;
        /**
         * 分享场景
         */
        @JsonProperty("share_scene")
        private Integer shareScene;
        /**
         * 分享员数据是否已经解析完成【1:解析完成 0:解析中】
         */
        @JsonProperty("handling_progress")
        private Integer handlingProgress;

        public String getSharerOpenid() {
            return sharerOpenid;
        }

        public void setSharerOpenid(String sharerOpenid) {
            this.sharerOpenid = sharerOpenid;
        }

        public String getSharerUnionid() {
            return sharerUnionid;
        }

        public void setSharerUnionid(String sharerUnionid) {
            this.sharerUnionid = sharerUnionid;
        }

        public Integer getSharerType() {
            return sharerType;
        }

        public void setSharerType(Integer sharerType) {
            this.sharerType = sharerType;
        }

        public Integer getShareScene() {
            return shareScene;
        }

        public void setShareScene(Integer shareScene) {
            this.shareScene = shareScene;
        }

        public Integer getHandlingProgress() {
            return handlingProgress;
        }

        public void setHandlingProgress(Integer handlingProgress) {
            this.handlingProgress = handlingProgress;
        }
    }

    class WeChatGetorderRespOrderOrderDetailSettleInfo {
        /**
         * 预计技术服务费，单位为分
         */
        @JsonProperty("predict_commission_fee")
        private Integer predictCommissionFee;
        /**
         * 实际技术服务费，单位为分（未发起结算时本字段为空）
         */
        @JsonProperty("commission_fee")
        private Integer commissionFee;
        /**
         * 预计人气卡返佣金额，单位为分
         */
        @JsonProperty("predict_wecoin_commission")
        private Integer predictWecoinCommission;
        /**
         * 实际人气卡返佣金额，单位为分（未发起结算时本字段为空）
         */
        @JsonProperty("wecoin_commission")
        private Integer wecoinCommission;
        /**
         * 商家结算时间
         */
        @JsonProperty("settle_time")
        private Integer settleTime;

        public Integer getPredictCommissionFee() {
            return predictCommissionFee;
        }

        public void setPredictCommissionFee(Integer predictCommissionFee) {
            this.predictCommissionFee = predictCommissionFee;
        }

        public Integer getCommissionFee() {
            return commissionFee;
        }

        public void setCommissionFee(Integer commissionFee) {
            this.commissionFee = commissionFee;
        }

        public Integer getPredictWecoinCommission() {
            return predictWecoinCommission;
        }

        public void setPredictWecoinCommission(Integer predictWecoinCommission) {
            this.predictWecoinCommission = predictWecoinCommission;
        }

        public Integer getWecoinCommission() {
            return wecoinCommission;
        }

        public void setWecoinCommission(Integer wecoinCommission) {
            this.wecoinCommission = wecoinCommission;
        }

        public Integer getSettleTime() {
            return settleTime;
        }

        public void setSettleTime(Integer settleTime) {
            this.settleTime = settleTime;
        }
    }

    class WeChatGetorderRespOrderOrderDetailSkuSharerInfos {
        /**
         * 分享员openid
         */
        @JsonProperty("sharer_openid")
        private String sharerOpenid;
        /**
         * 分享员unionid
         */
        @JsonProperty("sharer_unionid")
        private String sharerUnionid;
        /**
         * 分享员类型，0：普通分享员，1：店铺分享员
         */
        @JsonProperty("sharer_type")
        private Integer sharerType;
        /**
         * 分享场景
         */
        @JsonProperty("share_scene")
        private Integer shareScene;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 是否来自企微分享
         */
        @JsonProperty("from_wecom")
        private Boolean fromWecom;

        public String getSharerOpenid() {
            return sharerOpenid;
        }

        public void setSharerOpenid(String sharerOpenid) {
            this.sharerOpenid = sharerOpenid;
        }

        public String getSharerUnionid() {
            return sharerUnionid;
        }

        public void setSharerUnionid(String sharerUnionid) {
            this.sharerUnionid = sharerUnionid;
        }

        public Integer getSharerType() {
            return sharerType;
        }

        public void setSharerType(Integer sharerType) {
            this.sharerType = sharerType;
        }

        public Integer getShareScene() {
            return shareScene;
        }

        public void setShareScene(Integer shareScene) {
            this.shareScene = shareScene;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Boolean getFromWecom() {
            return fromWecom;
        }

        public void setFromWecom(Boolean fromWecom) {
            this.fromWecom = fromWecom;
        }
    }

    class WeChatGetorderRespOrderOrderDetailAgentInfo {
        /**
         * 授权视频号id
         */
        @JsonProperty("agent_finder_id")
        private String agentFinderId;
        /**
         * 授权视频号昵称
         */
        @JsonProperty("agent_finder_nickname")
        private String agentFinderNickname;

        public String getAgentFinderId() {
            return agentFinderId;
        }

        public void setAgentFinderId(String agentFinderId) {
            this.agentFinderId = agentFinderId;
        }

        public String getAgentFinderNickname() {
            return agentFinderNickname;
        }

        public void setAgentFinderNickname(String agentFinderNickname) {
            this.agentFinderNickname = agentFinderNickname;
        }
    }

    class WeChatGetorderRespOrderOrderDetailSourceInfos {
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 带货账户类型，1：视频号，2：公众号，3：小程序，4：企业微信
         * ，5：带货达人，6：服务号，1000：带货机构
         */
        @JsonProperty("account_type")
        private Integer accountType;
        /**
         * 带货账户id，如果带货账户类型是视频号，此id为视频号id; 如果
         * 带货类型为 公众号/小程序， 此id 为对应 公众号/小程序 的app
         * id
         */
        @JsonProperty("account_id")
        private String accountId;
        /**
         * 销售渠道， 0：关联账号，1：合作账号，100：联盟达人带货，10
         * 1：联盟带货机构推广
         */
        @JsonProperty("sale_channel")
        private Integer saleChannel;
        /**
         * 带货账户昵称
         */
        @JsonProperty("account_nickname")
        private String accountNickname;
        /**
         * 带货内容类型，1：企微成员转发
         */
        @JsonProperty("content_type")
        private Integer contentType;
        /**
         * 带货内容id，取决于带货内容类型（企微成员user_id）
         */
        @JsonProperty("content_id")
        private String contentId;
        /**
         * 自营推客推广的带货机构id
         */
        @JsonProperty("promoter_head_supplier_id")
        private String promoterHeadSupplierId;
        /**
         * 公众号/服务号 id，仅在account_type=2/6的情况下返回
         */
        @JsonProperty("original_id")
        private String originalId;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getAccountType() {
            return accountType;
        }

        public void setAccountType(Integer accountType) {
            this.accountType = accountType;
        }

        public String getAccountId() {
            return accountId;
        }

        public void setAccountId(String accountId) {
            this.accountId = accountId;
        }

        public Integer getSaleChannel() {
            return saleChannel;
        }

        public void setSaleChannel(Integer saleChannel) {
            this.saleChannel = saleChannel;
        }

        public String getAccountNickname() {
            return accountNickname;
        }

        public void setAccountNickname(String accountNickname) {
            this.accountNickname = accountNickname;
        }

        public Integer getContentType() {
            return contentType;
        }

        public void setContentType(Integer contentType) {
            this.contentType = contentType;
        }

        public String getContentId() {
            return contentId;
        }

        public void setContentId(String contentId) {
            this.contentId = contentId;
        }

        public String getPromoterHeadSupplierId() {
            return promoterHeadSupplierId;
        }

        public void setPromoterHeadSupplierId(String promoterHeadSupplierId) {
            this.promoterHeadSupplierId = promoterHeadSupplierId;
        }

        public String getOriginalId() {
            return originalId;
        }

        public void setOriginalId(String originalId) {
            this.originalId = originalId;
        }
    }

    class WeChatGetorderRespOrderOrderDetailRefundInfo {
        /**
         * 退还运费金额，礼物订单(is_present=true)可能存在
         */
        @JsonProperty("refund_freight")
        private Integer refundFreight;

        public Integer getRefundFreight() {
            return refundFreight;
        }

        public void setRefundFreight(Integer refundFreight) {
            this.refundFreight = refundFreight;
        }
    }

    class WeChatGetorderRespOrderOrderDetailGreetingCardInfo {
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

    class WeChatGetorderRespOrderOrderDetailCustomInfo {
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

    class WeChatGetorderRespOrderOrderDetailGuideInfoWecomGuideInfos {
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 企业ID
         */
        @JsonProperty("corp_id")
        private String corpId;
        /**
         * 企微用户ID
         */
        @JsonProperty("user_id")
        private String userId;
        /**
         * 工号
         */
        @JsonProperty("staff_id")
        private String staffId;
        /**
         * 分享时间，秒级时间戳
         */
        @JsonProperty("share_time")
        private Integer shareTime;
        /**
         * 备注信息
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 导购视频号昵称
         */
        @JsonProperty("finder_nickname")
        private String finderNickname;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getCorpId() {
            return corpId;
        }

        public void setCorpId(String corpId) {
            this.corpId = corpId;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getStaffId() {
            return staffId;
        }

        public void setStaffId(String staffId) {
            this.staffId = staffId;
        }

        public Integer getShareTime() {
            return shareTime;
        }

        public void setShareTime(Integer shareTime) {
            this.shareTime = shareTime;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getFinderNickname() {
            return finderNickname;
        }

        public void setFinderNickname(String finderNickname) {
            this.finderNickname = finderNickname;
        }
    }

    class WeChatGetorderRespOrderOrderDetailGuideInfo {
        /**
         * 企微导购信息
         */
        @JsonProperty("wecom_guide_infos")
        private List<WeChatGetorderRespOrderOrderDetailGuideInfoWecomGuideInfos> wecomGuideInfos;

        public List<WeChatGetorderRespOrderOrderDetailGuideInfoWecomGuideInfos> getWecomGuideInfos() {
            return wecomGuideInfos;
        }

        public void setWecomGuideInfos(List<WeChatGetorderRespOrderOrderDetailGuideInfoWecomGuideInfos> wecomGuideInfos) {
            this.wecomGuideInfos = wecomGuideInfos;
        }
    }

    class WeChatGetorderRespOrderOrderDetail {
        /**
         * 商品列表
         */
        @JsonProperty("product_infos")
        private List<WeChatGetorderRespOrderOrderDetailProductInfos> productInfos;
        /**
         * 支付信息
         */
        @JsonProperty("pay_info")
        private WeChatGetorderRespOrderOrderDetailPayInfo payInfo;
        /**
         * 价格信息
         */
        @JsonProperty("price_info")
        private WeChatGetorderRespOrderOrderDetailPriceInfo priceInfo;
        /**
         * 配送信息
         */
        @JsonProperty("delivery_info")
        private WeChatGetorderRespOrderOrderDetailDeliveryInfo deliveryInfo;
        /**
         * 额外信息
         */
        @JsonProperty("ext_info")
        private WeChatGetorderRespOrderOrderDetailExtInfo extInfo;
        /**
         * 优惠券信息
         */
        @JsonProperty("coupon_info")
        private WeChatGetorderRespOrderOrderDetailCouponInfo couponInfo;
        /**
         * 分佣信息
         */
        @JsonProperty("commission_infos")
        private List<WeChatGetorderRespOrderOrderDetailCommissionInfos> commissionInfos;
        /**
         * 分享员信息【已经下线，不再维护】
         */
        @JsonProperty("sharer_info")
        private WeChatGetorderRespOrderOrderDetailSharerInfo sharerInfo;
        /**
         * 结算信息
         */
        @JsonProperty("settle_info")
        private WeChatGetorderRespOrderOrderDetailSettleInfo settleInfo;
        /**
         * 分享员信息【已经下线，不再维护】
         */
        @JsonProperty("sku_sharer_infos")
        private List<WeChatGetorderRespOrderOrderDetailSkuSharerInfos> skuSharerInfos;
        /**
         * 授权账号信息
         */
        @JsonProperty("agent_info")
        private WeChatGetorderRespOrderOrderDetailAgentInfo agentInfo;
        /**
         * 订单来源信息
         */
        @JsonProperty("source_infos")
        private List<WeChatGetorderRespOrderOrderDetailSourceInfos> sourceInfos;
        /**
         * 订单退款信息
         */
        @JsonProperty("refund_info")
        private WeChatGetorderRespOrderOrderDetailRefundInfo refundInfo;
        /**
         * 需代写的商品贺卡信息
         */
        @JsonProperty("greeting_card_info")
        private WeChatGetorderRespOrderOrderDetailGreetingCardInfo greetingCardInfo;
        /**
         * 商品定制信息
         */
        @JsonProperty("custom_info")
        private WeChatGetorderRespOrderOrderDetailCustomInfo customInfo;
        /**
         * 订单导购信息
         */
        @JsonProperty("guide_info")
        private WeChatGetorderRespOrderOrderDetailGuideInfo guideInfo;

        public List<WeChatGetorderRespOrderOrderDetailProductInfos> getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(List<WeChatGetorderRespOrderOrderDetailProductInfos> productInfos) {
            this.productInfos = productInfos;
        }

        public WeChatGetorderRespOrderOrderDetailPayInfo getPayInfo() {
            return payInfo;
        }

        public void setPayInfo(WeChatGetorderRespOrderOrderDetailPayInfo payInfo) {
            this.payInfo = payInfo;
        }

        public WeChatGetorderRespOrderOrderDetailPriceInfo getPriceInfo() {
            return priceInfo;
        }

        public void setPriceInfo(WeChatGetorderRespOrderOrderDetailPriceInfo priceInfo) {
            this.priceInfo = priceInfo;
        }

        public WeChatGetorderRespOrderOrderDetailDeliveryInfo getDeliveryInfo() {
            return deliveryInfo;
        }

        public void setDeliveryInfo(WeChatGetorderRespOrderOrderDetailDeliveryInfo deliveryInfo) {
            this.deliveryInfo = deliveryInfo;
        }

        public WeChatGetorderRespOrderOrderDetailExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatGetorderRespOrderOrderDetailExtInfo extInfo) {
            this.extInfo = extInfo;
        }

        public WeChatGetorderRespOrderOrderDetailCouponInfo getCouponInfo() {
            return couponInfo;
        }

        public void setCouponInfo(WeChatGetorderRespOrderOrderDetailCouponInfo couponInfo) {
            this.couponInfo = couponInfo;
        }

        public List<WeChatGetorderRespOrderOrderDetailCommissionInfos> getCommissionInfos() {
            return commissionInfos;
        }

        public void setCommissionInfos(List<WeChatGetorderRespOrderOrderDetailCommissionInfos> commissionInfos) {
            this.commissionInfos = commissionInfos;
        }

        public WeChatGetorderRespOrderOrderDetailSharerInfo getSharerInfo() {
            return sharerInfo;
        }

        public void setSharerInfo(WeChatGetorderRespOrderOrderDetailSharerInfo sharerInfo) {
            this.sharerInfo = sharerInfo;
        }

        public WeChatGetorderRespOrderOrderDetailSettleInfo getSettleInfo() {
            return settleInfo;
        }

        public void setSettleInfo(WeChatGetorderRespOrderOrderDetailSettleInfo settleInfo) {
            this.settleInfo = settleInfo;
        }

        public List<WeChatGetorderRespOrderOrderDetailSkuSharerInfos> getSkuSharerInfos() {
            return skuSharerInfos;
        }

        public void setSkuSharerInfos(List<WeChatGetorderRespOrderOrderDetailSkuSharerInfos> skuSharerInfos) {
            this.skuSharerInfos = skuSharerInfos;
        }

        public WeChatGetorderRespOrderOrderDetailAgentInfo getAgentInfo() {
            return agentInfo;
        }

        public void setAgentInfo(WeChatGetorderRespOrderOrderDetailAgentInfo agentInfo) {
            this.agentInfo = agentInfo;
        }

        public List<WeChatGetorderRespOrderOrderDetailSourceInfos> getSourceInfos() {
            return sourceInfos;
        }

        public void setSourceInfos(List<WeChatGetorderRespOrderOrderDetailSourceInfos> sourceInfos) {
            this.sourceInfos = sourceInfos;
        }

        public WeChatGetorderRespOrderOrderDetailRefundInfo getRefundInfo() {
            return refundInfo;
        }

        public void setRefundInfo(WeChatGetorderRespOrderOrderDetailRefundInfo refundInfo) {
            this.refundInfo = refundInfo;
        }

        public WeChatGetorderRespOrderOrderDetailGreetingCardInfo getGreetingCardInfo() {
            return greetingCardInfo;
        }

        public void setGreetingCardInfo(WeChatGetorderRespOrderOrderDetailGreetingCardInfo greetingCardInfo) {
            this.greetingCardInfo = greetingCardInfo;
        }

        public WeChatGetorderRespOrderOrderDetailCustomInfo getCustomInfo() {
            return customInfo;
        }

        public void setCustomInfo(WeChatGetorderRespOrderOrderDetailCustomInfo customInfo) {
            this.customInfo = customInfo;
        }

        public WeChatGetorderRespOrderOrderDetailGuideInfo getGuideInfo() {
            return guideInfo;
        }

        public void setGuideInfo(WeChatGetorderRespOrderOrderDetailGuideInfo guideInfo) {
            this.guideInfo = guideInfo;
        }
    }

    class WeChatGetorderRespOrderAftersaleDetailAftersaleOrderList {
        /**
         * 售后单ID
         */
        @JsonProperty("aftersale_order_id")
        private Integer aftersaleOrderId;
        /**
         * 售后单状态(已废弃，请勿使用，售后信息请调用售后接口）
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getAftersaleOrderId() {
            return aftersaleOrderId;
        }

        public void setAftersaleOrderId(Integer aftersaleOrderId) {
            this.aftersaleOrderId = aftersaleOrderId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetorderRespOrderAftersaleDetail {
        /**
         * 售后单列表
         */
        @JsonProperty("aftersale_order_list")
        private List<WeChatGetorderRespOrderAftersaleDetailAftersaleOrderList> aftersaleOrderList;
        /**
         * 正在售后流程的售后单数
         */
        @JsonProperty("on_aftersale_order_cnt")
        private Integer onAftersaleOrderCnt;

        public List<WeChatGetorderRespOrderAftersaleDetailAftersaleOrderList> getAftersaleOrderList() {
            return aftersaleOrderList;
        }

        public void setAftersaleOrderList(List<WeChatGetorderRespOrderAftersaleDetailAftersaleOrderList> aftersaleOrderList) {
            this.aftersaleOrderList = aftersaleOrderList;
        }

        public Integer getOnAftersaleOrderCnt() {
            return onAftersaleOrderCnt;
        }

        public void setOnAftersaleOrderCnt(Integer onAftersaleOrderCnt) {
            this.onAftersaleOrderCnt = onAftersaleOrderCnt;
        }
    }

    class WeChatGetorderRespOrderOrderPresentInfo {
        /**
         * 礼物订单留言
         */
        @JsonProperty("present_note")
        private String presentNote;
        /**
         * 礼物订单赠送者openid,仅送礼订单返回该字段
         */
        @JsonProperty("present_giver_openid")
        private String presentGiverOpenid;
        /**
         * 礼物订单赠送者在开放平台的唯一标识符，若当前微信小店已绑定
         * 到微信开放平台账号下，绑定成功后产生的订单会返回，详见Unio
         * nID 机制说明
         */
        @JsonProperty("present_giver_unionid")
        private String presentGiverUnionid;
        /**
         * 礼物订单ID
         */
        @JsonProperty("present_order_id_str")
        private Integer presentOrderIdStr;
        /**
         * 礼物单类型
         */
        @JsonProperty("present_send_type")
        private Integer presentSendType;
        /**
         * 礼物单是否付款 true：无需付款。商家选择自己店铺的商品在公
         * 众号/服务号/企业微信/小程序/小游戏/直播间等场景送礼物时，
         * 无需付款；且在支付信息（Res.order.order_detail.pay_info）
         * 的返回参数中，仅有支付方式（payment_method），其余参数为空
         * false：已付款
         */
        @JsonProperty("is_b2c_free_present")
        private Boolean isB2cFreePresent;
        /**
         * 收礼人补付的运费，单位为分。仅在金额大于 0 时返回。
         */
        @JsonProperty("extra_freight")
        private Integer extraFreight;

        public String getPresentNote() {
            return presentNote;
        }

        public void setPresentNote(String presentNote) {
            this.presentNote = presentNote;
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

        public Integer getPresentOrderIdStr() {
            return presentOrderIdStr;
        }

        public void setPresentOrderIdStr(Integer presentOrderIdStr) {
            this.presentOrderIdStr = presentOrderIdStr;
        }

        public Integer getPresentSendType() {
            return presentSendType;
        }

        public void setPresentSendType(Integer presentSendType) {
            this.presentSendType = presentSendType;
        }

        public Boolean getIsB2cFreePresent() {
            return isB2cFreePresent;
        }

        public void setIsB2cFreePresent(Boolean isB2cFreePresent) {
            this.isB2cFreePresent = isB2cFreePresent;
        }

        public Integer getExtraFreight() {
            return extraFreight;
        }

        public void setExtraFreight(Integer extraFreight) {
            this.extraFreight = extraFreight;
        }
    }

    class WeChatGetorderRespOrderIntraCityOrderInfo {
        /**
         * 门店id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 预计送达开始时间
         */
        @JsonProperty("predict_arrive_start_time")
        private Integer predictArriveStartTime;
        /**
         * 预计送达结束时间
         */
        @JsonProperty("predict_arrive_end_time")
        private Integer predictArriveEndTime;
        /**
         * 配送类型
         */
        @JsonProperty("predict_arrive_time_type")
        private Integer predictArriveTimeType;

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public Integer getPredictArriveStartTime() {
            return predictArriveStartTime;
        }

        public void setPredictArriveStartTime(Integer predictArriveStartTime) {
            this.predictArriveStartTime = predictArriveStartTime;
        }

        public Integer getPredictArriveEndTime() {
            return predictArriveEndTime;
        }

        public void setPredictArriveEndTime(Integer predictArriveEndTime) {
            this.predictArriveEndTime = predictArriveEndTime;
        }

        public Integer getPredictArriveTimeType() {
            return predictArriveTimeType;
        }

        public void setPredictArriveTimeType(Integer predictArriveTimeType) {
            this.predictArriveTimeType = predictArriveTimeType;
        }
    }

    class WeChatGetorderRespOrderUserInfo {
        /**
         * 头像图片链接
         */
        @JsonProperty("head_img_url")
        private String headImgUrl;
        /**
         * 用户昵称
         */
        @JsonProperty("nickname")
        private String nickname;

        public String getHeadImgUrl() {
            return headImgUrl;
        }

        public void setHeadImgUrl(String headImgUrl) {
            this.headImgUrl = headImgUrl;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }
    }

    class WeChatGetorderRespOrderRiskInfoRiskItems {
        /**
         * 风控类型
         */
        @JsonProperty("risk_type")
        private Integer riskType;
        /**
         * 风控状态
         */
        @JsonProperty("risk_status")
        private Integer riskStatus;
        /**
         * 风控信息描述
         */
        @JsonProperty("risk_desc")
        private String riskDesc;

        public Integer getRiskType() {
            return riskType;
        }

        public void setRiskType(Integer riskType) {
            this.riskType = riskType;
        }

        public Integer getRiskStatus() {
            return riskStatus;
        }

        public void setRiskStatus(Integer riskStatus) {
            this.riskStatus = riskStatus;
        }

        public String getRiskDesc() {
            return riskDesc;
        }

        public void setRiskDesc(String riskDesc) {
            this.riskDesc = riskDesc;
        }
    }

    class WeChatGetorderRespOrderRiskInfo {
        /**
         * 订单风控信息列表
         */
        @JsonProperty("risk_items")
        private List<WeChatGetorderRespOrderRiskInfoRiskItems> riskItems;

        public List<WeChatGetorderRespOrderRiskInfoRiskItems> getRiskItems() {
            return riskItems;
        }

        public void setRiskItems(List<WeChatGetorderRespOrderRiskInfoRiskItems> riskItems) {
            this.riskItems = riskItems;
        }
    }

    class WeChatGetorderRespOrder {
        /**
         * 订单ID
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 创建时间，秒级时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间，秒级时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 订单状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 订单详细数据信息
         */
        @JsonProperty("order_detail")
        private WeChatGetorderRespOrderOrderDetail orderDetail;
        /**
         * 售后信息
         */
        @JsonProperty("aftersale_detail")
        private WeChatGetorderRespOrderAftersaleDetail aftersaleDetail;
        /**
         * 订单归属人身份标识，在自购场景为支付者（买家），在礼物场景
         * 为收礼者
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 订单归属人在开放平台的唯一标识符，在自购场景为支付者（买家
         * ），在礼物场景为收礼者，若当前微信小店已绑定到微信开放平台
         * 账号下，绑定成功后产生的订单会返回，详见UnionID 机制说明
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 是否礼物订单
         */
        @JsonProperty("is_present")
        private Boolean isPresent;
        /**
         * 礼物id【废弃】
         */
        @JsonProperty("present_order_id")
        private Integer presentOrderId;
        /**
         * 礼物订单留言
         */
        @JsonProperty("present_note")
        private String presentNote;
        /**
         * 礼物订单赠送者openid,仅送礼订单返回该字段
         */
        @JsonProperty("present_giver_openid")
        private String presentGiverOpenid;
        /**
         * 礼物订单赠送者在开放平台的唯一标识符，若当前微信小店已绑定
         * 到微信开放平台账号下，绑定成功后产生的订单会返回，详见Unio
         * nID 机制说明
         */
        @JsonProperty("present_giver_unionid")
        private String presentGiverUnionid;
        /**
         * 礼物订单ID
         */
        @JsonProperty("present_order_id_str")
        private Integer presentOrderIdStr;
        /**
         * 礼物单类型
         */
        @JsonProperty("present_send_type")
        private Integer presentSendType;
        /**
         * 订单对应礼物单信息
         */
        @JsonProperty("order_present_info")
        private WeChatGetorderRespOrderOrderPresentInfo orderPresentInfo;
        /**
         * 是否闪购订单
         */
        @JsonProperty("is_flash_sale_order")
        private Boolean isFlashSaleOrder;
        /**
         * 同城单信息
         */
        @JsonProperty("intra_city_order_info")
        private WeChatGetorderRespOrderIntraCityOrderInfo intraCityOrderInfo;
        /**
         * 本地生活订单预约状态
         */
        @JsonProperty("voucher_order_status")
        private Integer voucherOrderStatus;
        /**
         * 潮玩订单用户信息
         */
        @JsonProperty("user_info")
        private WeChatGetorderRespOrderUserInfo userInfo;
        /**
         * 订单风控信息
         */
        @JsonProperty("risk_info")
        private WeChatGetorderRespOrderRiskInfo riskInfo;

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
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

        public WeChatGetorderRespOrderOrderDetail getOrderDetail() {
            return orderDetail;
        }

        public void setOrderDetail(WeChatGetorderRespOrderOrderDetail orderDetail) {
            this.orderDetail = orderDetail;
        }

        public WeChatGetorderRespOrderAftersaleDetail getAftersaleDetail() {
            return aftersaleDetail;
        }

        public void setAftersaleDetail(WeChatGetorderRespOrderAftersaleDetail aftersaleDetail) {
            this.aftersaleDetail = aftersaleDetail;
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

        public Boolean getIsPresent() {
            return isPresent;
        }

        public void setIsPresent(Boolean isPresent) {
            this.isPresent = isPresent;
        }

        public Integer getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(Integer presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public String getPresentNote() {
            return presentNote;
        }

        public void setPresentNote(String presentNote) {
            this.presentNote = presentNote;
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

        public Integer getPresentOrderIdStr() {
            return presentOrderIdStr;
        }

        public void setPresentOrderIdStr(Integer presentOrderIdStr) {
            this.presentOrderIdStr = presentOrderIdStr;
        }

        public Integer getPresentSendType() {
            return presentSendType;
        }

        public void setPresentSendType(Integer presentSendType) {
            this.presentSendType = presentSendType;
        }

        public WeChatGetorderRespOrderOrderPresentInfo getOrderPresentInfo() {
            return orderPresentInfo;
        }

        public void setOrderPresentInfo(WeChatGetorderRespOrderOrderPresentInfo orderPresentInfo) {
            this.orderPresentInfo = orderPresentInfo;
        }

        public Boolean getIsFlashSaleOrder() {
            return isFlashSaleOrder;
        }

        public void setIsFlashSaleOrder(Boolean isFlashSaleOrder) {
            this.isFlashSaleOrder = isFlashSaleOrder;
        }

        public WeChatGetorderRespOrderIntraCityOrderInfo getIntraCityOrderInfo() {
            return intraCityOrderInfo;
        }

        public void setIntraCityOrderInfo(WeChatGetorderRespOrderIntraCityOrderInfo intraCityOrderInfo) {
            this.intraCityOrderInfo = intraCityOrderInfo;
        }

        public Integer getVoucherOrderStatus() {
            return voucherOrderStatus;
        }

        public void setVoucherOrderStatus(Integer voucherOrderStatus) {
            this.voucherOrderStatus = voucherOrderStatus;
        }

        public WeChatGetorderRespOrderUserInfo getUserInfo() {
            return userInfo;
        }

        public void setUserInfo(WeChatGetorderRespOrderUserInfo userInfo) {
            this.userInfo = userInfo;
        }

        public WeChatGetorderRespOrderRiskInfo getRiskInfo() {
            return riskInfo;
        }

        public void setRiskInfo(WeChatGetorderRespOrderRiskInfo riskInfo) {
            this.riskInfo = riskInfo;
        }
    }

    class WeChatGetorderResp extends WeChatBaseResp {
        /**
         * 订单结构
         */
        @JsonProperty("order")
        private WeChatGetorderRespOrder order;

        public WeChatGetorderRespOrder getOrder() {
            return order;
        }

        public void setOrder(WeChatGetorderRespOrder order) {
            this.order = order;
        }
    }
}
