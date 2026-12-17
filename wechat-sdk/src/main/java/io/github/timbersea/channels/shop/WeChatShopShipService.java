package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 发货接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopShipService {

    /**
     * 订单发货
     * 接口英文名：senddelivery
     * 可通过该接口对订单发货 相关事件通知：
     */
    @POST("channels/ec/order/delivery/send")
    WeChatSenddeliveryResp senddelivery(
            @Body WeChatSenddeliveryReq req);

    /**
     * 订单补发货
     * 接口英文名：delivery_compensation
     * 订单商品发货后，因为商品漏发/拆分包裹/坏损/赠品等场景可进行补发。一个订单最多可补发10次。
     */
    @POST("channels/ec/order/delivery/compensation")
    WeChatDeliveryCompensationResp deliveryCompensation(
            @Body WeChatDeliveryCompensationReq req);

    /**
     * 获取快递公司列表
     * 接口英文名：getdeliverycompanylistnew
     * 可通过该接口获取快递公司列表
     */
    @POST("channels/ec/order/deliverycompanylist/new/get")
    WeChatGetdeliverycompanylistnewResp getdeliverycompanylistnew(
            @Body WeChatGetdeliverycompanylistnewReq req);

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

    class WeChatSenddeliveryReqDeliveryListProductInfos {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品sku
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 商品数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;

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

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }
    }

    class WeChatSenddeliveryReqDeliveryListCourseInfoCoursePath {
        /**
         * 课程地址类型，0：小程序地址
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 小程序appid
         */
        @JsonProperty("wxa_appid")
        private String wxaAppid;
        /**
         * 小程序地址
         */
        @JsonProperty("wxa_path")
        private String wxaPath;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getWxaAppid() {
            return wxaAppid;
        }

        public void setWxaAppid(String wxaAppid) {
            this.wxaAppid = wxaAppid;
        }

        public String getWxaPath() {
            return wxaPath;
        }

        public void setWxaPath(String wxaPath) {
            this.wxaPath = wxaPath;
        }
    }

    class WeChatSenddeliveryReqDeliveryListCourseInfo {
        /**
         * 课程开始时间，时间戳
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 课程结束时间，时间戳
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 课程地址
         */
        @JsonProperty("course_path")
        private WeChatSenddeliveryReqDeliveryListCourseInfoCoursePath coursePath;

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

        public WeChatSenddeliveryReqDeliveryListCourseInfoCoursePath getCoursePath() {
            return coursePath;
        }

        public void setCoursePath(WeChatSenddeliveryReqDeliveryListCourseInfoCoursePath coursePath) {
            this.coursePath = coursePath;
        }
    }

    class WeChatSenddeliveryReqDeliveryListSnInfo {
        /**
         * 商品SN码
         */
        @JsonProperty("sn_code")
        private String snCode;
        /**
         * IMEI码
         * 非必填
         */
        @JsonProperty("imei1")
        private String imei1;
        /**
         * IMEI码
         * 非必填
         */
        @JsonProperty("imei2")
        private String imei2;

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
    }

    class WeChatSenddeliveryReqDeliveryList {
        /**
         * 快递单号，deliver_type=1时必填
         * 非必填
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司id，通过获取快递公司列表接口获得，非主流快递公司可
         * 以填OTHER，deliver_type=1时必填
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 包裹中的商品信息
         */
        @JsonProperty("product_infos")
        private List<WeChatSenddeliveryReqDeliveryListProductInfos> productInfos;
        /**
         * 发货方式，1:自寄快递发货，3:虚拟商品无需物流发货（只有deli
         * ver_method=1的订单可以使用虚拟发货）
         */
        @JsonProperty("deliver_type")
        private Integer deliverType;
        /**
         * 课程相关信息
         * 非必填
         */
        @JsonProperty("course_info")
        private WeChatSenddeliveryReqDeliveryListCourseInfo courseInfo;
        /**
         * 商品SN码信息，部分订单（如当面激活订单/无人机订单/国补订单
         * ）需传入SN码
         * 非必填
         */
        @JsonProperty("sn_info")
        private WeChatSenddeliveryReqDeliveryListSnInfo snInfo;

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

        public List<WeChatSenddeliveryReqDeliveryListProductInfos> getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(List<WeChatSenddeliveryReqDeliveryListProductInfos> productInfos) {
            this.productInfos = productInfos;
        }

        public Integer getDeliverType() {
            return deliverType;
        }

        public void setDeliverType(Integer deliverType) {
            this.deliverType = deliverType;
        }

        public WeChatSenddeliveryReqDeliveryListCourseInfo getCourseInfo() {
            return courseInfo;
        }

        public void setCourseInfo(WeChatSenddeliveryReqDeliveryListCourseInfo courseInfo) {
            this.courseInfo = courseInfo;
        }

        public WeChatSenddeliveryReqDeliveryListSnInfo getSnInfo() {
            return snInfo;
        }

        public void setSnInfo(WeChatSenddeliveryReqDeliveryListSnInfo snInfo) {
            this.snInfo = snInfo;
        }
    }

    class WeChatSenddeliveryReq {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 物流信息
         */
        @JsonProperty("delivery_list")
        private List<WeChatSenddeliveryReqDeliveryList> deliveryList;

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public List<WeChatSenddeliveryReqDeliveryList> getDeliveryList() {
            return deliveryList;
        }

        public void setDeliveryList(List<WeChatSenddeliveryReqDeliveryList> deliveryList) {
            this.deliveryList = deliveryList;
        }
    }

    class WeChatSenddeliveryResp extends WeChatBaseResp {
    }

    class WeChatDeliveryCompensationReqDeliveryListProductInfos {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品sku
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 商品数量
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;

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

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }
    }

    class WeChatDeliveryCompensationReqDeliveryList {
        /**
         * 发货方式，1:第三方快递发货，6:自建物流发货
         */
        @JsonProperty("deliver_type")
        private Integer deliverType;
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
        /**
         * 包裹中的商品信息
         */
        @JsonProperty("product_infos")
        private List<WeChatDeliveryCompensationReqDeliveryListProductInfos> productInfos;

        public Integer getDeliverType() {
            return deliverType;
        }

        public void setDeliverType(Integer deliverType) {
            this.deliverType = deliverType;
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

        public List<WeChatDeliveryCompensationReqDeliveryListProductInfos> getProductInfos() {
            return productInfos;
        }

        public void setProductInfos(List<WeChatDeliveryCompensationReqDeliveryListProductInfos> productInfos) {
            this.productInfos = productInfos;
        }
    }

    class WeChatDeliveryCompensationReq {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 物流信息
         */
        @JsonProperty("delivery_list")
        private List<WeChatDeliveryCompensationReqDeliveryList> deliveryList;
        /**
         * 补发原因
         */
        @JsonProperty("reason")
        private Integer reason;

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public List<WeChatDeliveryCompensationReqDeliveryList> getDeliveryList() {
            return deliveryList;
        }

        public void setDeliveryList(List<WeChatDeliveryCompensationReqDeliveryList> deliveryList) {
            this.deliveryList = deliveryList;
        }

        public Integer getReason() {
            return reason;
        }

        public void setReason(Integer reason) {
            this.reason = reason;
        }
    }

    class WeChatDeliveryCompensationResp extends WeChatBaseResp {
    }

    class WeChatGetdeliverycompanylistnewReq {
        /**
         * 是否仅返回支持电子面单功能的快递公司
         */
        @JsonProperty("ewaybill_only")
        private Boolean ewaybillOnly;

        public Boolean getEwaybillOnly() {
            return ewaybillOnly;
        }

        public void setEwaybillOnly(Boolean ewaybillOnly) {
            this.ewaybillOnly = ewaybillOnly;
        }
    }

    class WeChatGetdeliverycompanylistnewRespCompanyList {
        /**
         * 快递公司ID
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 快递公司名称
         */
        @JsonProperty("delivery_name")
        private String deliveryName;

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
    }

    class WeChatGetdeliverycompanylistnewResp extends WeChatBaseResp {
        /**
         * 快递公司列表
         */
        @JsonProperty("company_list")
        private List<WeChatGetdeliverycompanylistnewRespCompanyList> companyList;

        public List<WeChatGetdeliverycompanylistnewRespCompanyList> getCompanyList() {
            return companyList;
        }

        public void setCompanyList(List<WeChatGetdeliverycompanylistnewRespCompanyList> companyList) {
            this.companyList = companyList;
        }
    }
}
