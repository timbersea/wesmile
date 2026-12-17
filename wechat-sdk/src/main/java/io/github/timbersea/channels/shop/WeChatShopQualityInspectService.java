package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信小店 - 质检管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopQualityInspectService {

    /**
     * 查询质检仓配置
     * 接口英文名：getinspectconfig
     * 通过该接口可以查询微信小店的质检仓配置
     */
    @GET("channels/ec/qic/inspect/config/get")
    WeChatGetinspectconfigResp getinspectconfig();

    /**
     * 查询送检配置模板信息
     * 接口英文名：getinspectsubmitconfig
     * 通过该接口可以查询绑定送检信息需要的配置模板信息，比如质检仓库、质检机构、快递公司、快递产品、保价类型等。
     */
    @GET("channels/ec/qic/inspect/submitconfig/get")
    WeChatGetinspectsubmitconfigResp getinspectsubmitconfig(
            @Query("order_id") String orderId);

    /**
     * 打印质检码
     * 接口英文名：printinspectcode
     * 绑定完送检信息后，可以通过该接口打印微信小店的质检码
     */
    @POST("channels/ec/qic/inspect/code/print")
    WeChatPrintinspectcodeResp printinspectcode(
            @Body WeChatPrintinspectcodeReq req);

    /**
     * 绑定送检信息
     * 接口英文名：submitinspectinfo
     * 可以通过该接口绑定微信小店的送检信息
     */
    @POST("channels/ec/qic/inspect/submit")
    WeChatSubmitinspectinfoResp submitinspectinfo(
            @Body WeChatSubmitinspectinfoReq req);

    /**
     * 自寄快递送检
     * 接口英文名：registerlogistics
     * 可以通过该接口登记/修改自寄快递信息，最多可修改三次
     */
    @POST("channels/ec/qic/inspect/register_logistics")
    WeChatRegisterlogisticsResp registerlogistics(
            @Body WeChatRegisterlogisticsReq req);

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

    class WeChatGetinspectconfigRespInspectConfigDeliveryAddress {
        /**
         * 联系人
         */
        @JsonProperty("contact_name")
        private String contactName;
        /**
         * 联系电话
         */
        @JsonProperty("contact_phone")
        private String contactPhone;
        /**
         * 省
         */
        @JsonProperty("province")
        private String province;
        /**
         * 市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 区
         */
        @JsonProperty("county")
        private String county;
        /**
         * 详细地址
         */
        @JsonProperty("detail")
        private String detail;

        public String getContactName() {
            return contactName;
        }

        public void setContactName(String contactName) {
            this.contactName = contactName;
        }

        public String getContactPhone() {
            return contactPhone;
        }

        public void setContactPhone(String contactPhone) {
            this.contactPhone = contactPhone;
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }
    }

    class WeChatGetinspectconfigRespInspectConfigReturnAddress {
        /**
         * 联系人
         */
        @JsonProperty("contact_name")
        private String contactName;
        /**
         * 联系电话
         */
        @JsonProperty("contact_phone")
        private String contactPhone;
        /**
         * 省
         */
        @JsonProperty("province")
        private String province;
        /**
         * 市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 区
         */
        @JsonProperty("county")
        private String county;
        /**
         * 详细地址
         */
        @JsonProperty("detail")
        private String detail;

        public String getContactName() {
            return contactName;
        }

        public void setContactName(String contactName) {
            this.contactName = contactName;
        }

        public String getContactPhone() {
            return contactPhone;
        }

        public void setContactPhone(String contactPhone) {
            this.contactPhone = contactPhone;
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }
    }

    class WeChatGetinspectconfigRespInspectConfig {
        /**
         * 质检仓ID
         */
        @JsonProperty("warehouse_id")
        private String warehouseId;
        /**
         * 发货地址
         */
        @JsonProperty("delivery_address")
        private WeChatGetinspectconfigRespInspectConfigDeliveryAddress deliveryAddress;
        /**
         * 退货地址
         */
        @JsonProperty("return_address")
        private WeChatGetinspectconfigRespInspectConfigReturnAddress returnAddress;
        /**
         * 质检仓名称
         */
        @JsonProperty("warehouse_name")
        private String warehouseName;
        /**
         * 质检仓地址
         */
        @JsonProperty("warehouse_addr")
        private String warehouseAddr;

        public String getWarehouseId() {
            return warehouseId;
        }

        public void setWarehouseId(String warehouseId) {
            this.warehouseId = warehouseId;
        }

        public WeChatGetinspectconfigRespInspectConfigDeliveryAddress getDeliveryAddress() {
            return deliveryAddress;
        }

        public void setDeliveryAddress(WeChatGetinspectconfigRespInspectConfigDeliveryAddress deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
        }

        public WeChatGetinspectconfigRespInspectConfigReturnAddress getReturnAddress() {
            return returnAddress;
        }

        public void setReturnAddress(WeChatGetinspectconfigRespInspectConfigReturnAddress returnAddress) {
            this.returnAddress = returnAddress;
        }

        public String getWarehouseName() {
            return warehouseName;
        }

        public void setWarehouseName(String warehouseName) {
            this.warehouseName = warehouseName;
        }

        public String getWarehouseAddr() {
            return warehouseAddr;
        }

        public void setWarehouseAddr(String warehouseAddr) {
            this.warehouseAddr = warehouseAddr;
        }
    }

    class WeChatGetinspectconfigResp extends WeChatBaseResp {
        /**
         * 质检仓配置信息
         */
        @JsonProperty("inspect_config")
        private WeChatGetinspectconfigRespInspectConfig inspectConfig;

        public WeChatGetinspectconfigRespInspectConfig getInspectConfig() {
            return inspectConfig;
        }

        public void setInspectConfig(WeChatGetinspectconfigRespInspectConfig inspectConfig) {
            this.inspectConfig = inspectConfig;
        }
    }

    class WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProductsInsureTypeList {
        /**
         * 保价类型id
         */
        @JsonProperty("id")
        private String id;
        /**
         * 保价名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 上限类型（1-有上限, 2-无上限）
         */
        @JsonProperty("upper_limit_type")
        private Integer upperLimitType;
        /**
         * 上限金额（单位：分）
         */
        @JsonProperty("upper_limit_amount")
        private Integer upperLimitAmount;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getUpperLimitType() {
            return upperLimitType;
        }

        public void setUpperLimitType(Integer upperLimitType) {
            this.upperLimitType = upperLimitType;
        }

        public Integer getUpperLimitAmount() {
            return upperLimitAmount;
        }

        public void setUpperLimitAmount(Integer upperLimitAmount) {
            this.upperLimitAmount = upperLimitAmount;
        }
    }

    class WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProducts {
        /**
         * 快递公司产品id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 快递公司产品名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 是否支持保价（1-支持； 2-不支持）
         */
        @JsonProperty("enable_insure")
        private Integer enableInsure;
        /**
         * 保价类型列表
         */
        @JsonProperty("insure_type_list")
        private List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProductsInsureTypeList> insureTypeList;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getEnableInsure() {
            return enableInsure;
        }

        public void setEnableInsure(Integer enableInsure) {
            this.enableInsure = enableInsure;
        }

        public List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProductsInsureTypeList> getInsureTypeList() {
            return insureTypeList;
        }

        public void setInsureTypeList(List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProductsInsureTypeList> insureTypeList) {
            this.insureTypeList = insureTypeList;
        }
    }

    class WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryList {
        /**
         * 快递公司编码
         */
        @JsonProperty("id")
        private String id;
        /**
         * 快递公司名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 快递产品列表
         */
        @JsonProperty("delivery_products")
        private List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProducts> deliveryProducts;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProducts> getDeliveryProducts() {
            return deliveryProducts;
        }

        public void setDeliveryProducts(List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryListDeliveryProducts> deliveryProducts) {
            this.deliveryProducts = deliveryProducts;
        }
    }

    class WeChatGetinspectsubmitconfigRespSubmitConfigInspectOrgList {
        /**
         * 质检机构id
         */
        @JsonProperty("id")
        private String id;
        /**
         * 质检机构名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 质检机构类别：0-珠宝质检机构，1-沉香质检机构
         */
        @JsonProperty("org_category")
        private Integer orgCategory;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getOrgCategory() {
            return orgCategory;
        }

        public void setOrgCategory(Integer orgCategory) {
            this.orgCategory = orgCategory;
        }
    }

    class WeChatGetinspectsubmitconfigRespSubmitConfig {
        /**
         * 快递公司列表
         */
        @JsonProperty("delivery_list")
        private List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryList> deliveryList;
        /**
         * 质检机构列表
         */
        @JsonProperty("inspect_org_list")
        private List<WeChatGetinspectsubmitconfigRespSubmitConfigInspectOrgList> inspectOrgList;
        /**
         * 资费标准
         */
        @JsonProperty("charge_url")
        private String chargeUrl;

        public List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryList> getDeliveryList() {
            return deliveryList;
        }

        public void setDeliveryList(List<WeChatGetinspectsubmitconfigRespSubmitConfigDeliveryList> deliveryList) {
            this.deliveryList = deliveryList;
        }

        public List<WeChatGetinspectsubmitconfigRespSubmitConfigInspectOrgList> getInspectOrgList() {
            return inspectOrgList;
        }

        public void setInspectOrgList(List<WeChatGetinspectsubmitconfigRespSubmitConfigInspectOrgList> inspectOrgList) {
            this.inspectOrgList = inspectOrgList;
        }

        public String getChargeUrl() {
            return chargeUrl;
        }

        public void setChargeUrl(String chargeUrl) {
            this.chargeUrl = chargeUrl;
        }
    }

    class WeChatGetinspectsubmitconfigResp extends WeChatBaseResp {
        /**
         * 送检配置模板信息
         */
        @JsonProperty("submit_config")
        private WeChatGetinspectsubmitconfigRespSubmitConfig submitConfig;

        public WeChatGetinspectsubmitconfigRespSubmitConfig getSubmitConfig() {
            return submitConfig;
        }

        public void setSubmitConfig(WeChatGetinspectsubmitconfigRespSubmitConfig submitConfig) {
            this.submitConfig = submitConfig;
        }
    }

    class WeChatPrintinspectcodeReq {
        /**
         * 订单id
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

    class WeChatPrintinspectcodeRespDataBoxDTOList {
        /**
         * 包装盒id
         */
        @JsonProperty("boxId")
        private Integer boxId;
        /**
         * 包装盒名称
         */
        @JsonProperty("boxName")
        private String boxName;
        /**
         * 包装盒数量
         */
        @JsonProperty("boxNum")
        private Integer boxNum;

        public Integer getBoxId() {
            return boxId;
        }

        public void setBoxId(Integer boxId) {
            this.boxId = boxId;
        }

        public String getBoxName() {
            return boxName;
        }

        public void setBoxName(String boxName) {
            this.boxName = boxName;
        }

        public Integer getBoxNum() {
            return boxNum;
        }

        public void setBoxNum(Integer boxNum) {
            this.boxNum = boxNum;
        }
    }

    class WeChatPrintinspectcodeRespData {
        /**
         * 备用发货快递编码
         */
        @JsonProperty("backupDeliveryId")
        private String backupDeliveryId;
        /**
         * 用发货快递名称
         */
        @JsonProperty("backupDeliveryName")
        private String backupDeliveryName;
        /**
         * 包装盒列表
         */
        @JsonProperty("boxDTOList")
        private List<WeChatPrintinspectcodeRespDataBoxDTOList> boxDTOList;
        /**
         * 视频号店铺appid
         */
        @JsonProperty("channelAppId")
        private String channelAppId;
        /**
         * 发货快递公司编码（同视频号小店电子面单支持快递公司编码）
         */
        @JsonProperty("deliveryId")
        private String deliveryId;
        /**
         * 发货快递公司名称
         */
        @JsonProperty("deliveryName")
        private String deliveryName;
        /**
         * 商品镶嵌材质
         */
        @JsonProperty("embedGoodsMaterial")
        private String embedGoodsMaterial;
        /**
         * 商品描述
         */
        @JsonProperty("goodsDesc")
        private String goodsDesc;
        /**
         * 是否合并发货，true：合并，false：不合并
         */
        @JsonProperty("expressMerge")
        private Boolean expressMerge;
        /**
         * 商品主材质
         */
        @JsonProperty("goodsMainMaterial")
        private String goodsMainMaterial;
        /**
         * 商品名称
         */
        @JsonProperty("goodsName")
        private String goodsName;
        /**
         * 商品件数
         */
        @JsonProperty("goodsNum")
        private Integer goodsNum;
        /**
         * 商品配件材质
         */
        @JsonProperty("goodsPartsMaterial")
        private String goodsPartsMaterial;
        /**
         * 质检仓id
         */
        @JsonProperty("inspectBaseId")
        private String inspectBaseId;
        /**
         * 质检仓名称
         */
        @JsonProperty("inspectBaseName")
        private String inspectBaseName;
        /**
         * 质检码
         */
        @JsonProperty("inspectCode")
        private String inspectCode;
        /**
         * 质检机构id
         */
        @JsonProperty("inspectOrgId")
        private String inspectOrgId;
        /**
         * 质检机构名称
         */
        @JsonProperty("inspectOrgName")
        private String inspectOrgName;
        /**
         * 质检机构名称简称
         */
        @JsonProperty("inspectOrgShortName")
        private String inspectOrgShortName;
        /**
         * 商家名称
         */
        @JsonProperty("merchantName")
        private String merchantName;
        /**
         * 订单号
         */
        @JsonProperty("orderId")
        private String orderId;
        /**
         * 是否加急订单，true-加急，false-非加急
         */
        @JsonProperty("urgentOrder")
        private Boolean urgentOrder;
        /**
         * 打印模板数据和模板html地址(base64)
         */
        @JsonProperty("printInfo")
        private String printInfo;
        /**
         * 是否需要打标，true：需要打标，false：不需要打标
         */
        @JsonProperty("needLabel")
        private Boolean needLabel;

        public String getBackupDeliveryId() {
            return backupDeliveryId;
        }

        public void setBackupDeliveryId(String backupDeliveryId) {
            this.backupDeliveryId = backupDeliveryId;
        }

        public String getBackupDeliveryName() {
            return backupDeliveryName;
        }

        public void setBackupDeliveryName(String backupDeliveryName) {
            this.backupDeliveryName = backupDeliveryName;
        }

        public List<WeChatPrintinspectcodeRespDataBoxDTOList> getBoxDTOList() {
            return boxDTOList;
        }

        public void setBoxDTOList(List<WeChatPrintinspectcodeRespDataBoxDTOList> boxDTOList) {
            this.boxDTOList = boxDTOList;
        }

        public String getChannelAppId() {
            return channelAppId;
        }

        public void setChannelAppId(String channelAppId) {
            this.channelAppId = channelAppId;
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

        public String getEmbedGoodsMaterial() {
            return embedGoodsMaterial;
        }

        public void setEmbedGoodsMaterial(String embedGoodsMaterial) {
            this.embedGoodsMaterial = embedGoodsMaterial;
        }

        public String getGoodsDesc() {
            return goodsDesc;
        }

        public void setGoodsDesc(String goodsDesc) {
            this.goodsDesc = goodsDesc;
        }

        public Boolean getExpressMerge() {
            return expressMerge;
        }

        public void setExpressMerge(Boolean expressMerge) {
            this.expressMerge = expressMerge;
        }

        public String getGoodsMainMaterial() {
            return goodsMainMaterial;
        }

        public void setGoodsMainMaterial(String goodsMainMaterial) {
            this.goodsMainMaterial = goodsMainMaterial;
        }

        public String getGoodsName() {
            return goodsName;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }

        public Integer getGoodsNum() {
            return goodsNum;
        }

        public void setGoodsNum(Integer goodsNum) {
            this.goodsNum = goodsNum;
        }

        public String getGoodsPartsMaterial() {
            return goodsPartsMaterial;
        }

        public void setGoodsPartsMaterial(String goodsPartsMaterial) {
            this.goodsPartsMaterial = goodsPartsMaterial;
        }

        public String getInspectBaseId() {
            return inspectBaseId;
        }

        public void setInspectBaseId(String inspectBaseId) {
            this.inspectBaseId = inspectBaseId;
        }

        public String getInspectBaseName() {
            return inspectBaseName;
        }

        public void setInspectBaseName(String inspectBaseName) {
            this.inspectBaseName = inspectBaseName;
        }

        public String getInspectCode() {
            return inspectCode;
        }

        public void setInspectCode(String inspectCode) {
            this.inspectCode = inspectCode;
        }

        public String getInspectOrgId() {
            return inspectOrgId;
        }

        public void setInspectOrgId(String inspectOrgId) {
            this.inspectOrgId = inspectOrgId;
        }

        public String getInspectOrgName() {
            return inspectOrgName;
        }

        public void setInspectOrgName(String inspectOrgName) {
            this.inspectOrgName = inspectOrgName;
        }

        public String getInspectOrgShortName() {
            return inspectOrgShortName;
        }

        public void setInspectOrgShortName(String inspectOrgShortName) {
            this.inspectOrgShortName = inspectOrgShortName;
        }

        public String getMerchantName() {
            return merchantName;
        }

        public void setMerchantName(String merchantName) {
            this.merchantName = merchantName;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Boolean getUrgentOrder() {
            return urgentOrder;
        }

        public void setUrgentOrder(Boolean urgentOrder) {
            this.urgentOrder = urgentOrder;
        }

        public String getPrintInfo() {
            return printInfo;
        }

        public void setPrintInfo(String printInfo) {
            this.printInfo = printInfo;
        }

        public Boolean getNeedLabel() {
            return needLabel;
        }

        public void setNeedLabel(Boolean needLabel) {
            this.needLabel = needLabel;
        }
    }

    class WeChatPrintinspectcodeResp extends WeChatBaseResp {
        /**
         * 质检码详情
         */
        @JsonProperty("data")
        private WeChatPrintinspectcodeRespData data;

        public WeChatPrintinspectcodeRespData getData() {
            return data;
        }

        public void setData(WeChatPrintinspectcodeRespData data) {
            this.data = data;
        }
    }

    class WeChatSubmitinspectinfoReqInspectInfo {
        /**
         * 发货快递公司编码，对应送检配置模板信息接口中的字段delivery
         * _list[].id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 备用发货快递公司编码
         */
        @JsonProperty("backup_delivery_id")
        private String backupDeliveryId;
        /**
         * 是否物流保价，true：保价；false：不保价
         */
        @JsonProperty("express_insure")
        private Boolean expressInsure;
        /**
         * 保价金额（分），当需要保价时必填，且不能高于保价产品金额上
         * 限
         * 非必填
         */
        @JsonProperty("express_insure_amount")
        private Integer expressInsureAmount;
        /**
         * 是否合并发货，true：合并；false：不合并
         */
        @JsonProperty("express_merge")
        private Boolean expressMerge;
        /**
         * 珠宝质检机构id，对应送检配置模板信息接口中的字段inspect_or
         * g_list[].id。 当inspect_org_list[],org_category出现0时，必
         * 填(与agarwood_inspect_org_id至少有一个不为空) 二奢、潮品订
         * 单无需填写
         * 非必填
         */
        @JsonProperty("inspect_org_id")
        private String inspectOrgId;
        /**
         * 售后拦截策略，0-发生售后即拦截；1-部分退款不拦截
         */
        @JsonProperty("refund_intercept")
        private Integer refundIntercept;
        /**
         * 珠宝质检机构名称
         * 非必填
         */
        @JsonProperty("inspect_org_name")
        private String inspectOrgName;
        /**
         * 质检仓名称(珠宝、沉香订单必填；二奢、潮品订单无需填写)
         * 非必填
         */
        @JsonProperty("warehouse_name")
        private String warehouseName;
        /**
         * 质检仓地址(珠宝、沉香订单必填；二奢、潮品订单无需填写)
         * 非必填
         */
        @JsonProperty("warehouse_addr")
        private String warehouseAddr;
        /**
         * 发货快递公司产品id，对应送检配置模板信息接口中的字段delive
         * ry_products[].id
         */
        @JsonProperty("delivery_product_id")
        private Integer deliveryProductId;
        /**
         * 保价类型id，当需要保价时必填
         * 非必填
         */
        @JsonProperty("delivery_insure_id")
        private String deliveryInsureId;
        /**
         * 备用发货快递公司产品id
         */
        @JsonProperty("backup_delivery_product_id")
        private Integer backupDeliveryProductId;
        /**
         * 备用发货保价类型id，当需要保价时必填
         * 非必填
         */
        @JsonProperty("backup_delivery_insure_id")
        private String backupDeliveryInsureId;
        /**
         * 备用发货是否物流保价，true：保价，false：不保价
         * 非必填
         */
        @JsonProperty("backup_express_insure")
        private Boolean backupExpressInsure;
        /**
         * 备用发货保价金额（分），当需要保价时必填，且不能高于保价产
         * 品金额上限
         * 非必填
         */
        @JsonProperty("backup_express_insure_amount")
        private Integer backupExpressInsureAmount;
        /**
         * 备注（限制32个utf8字符）
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 沉香质检机构编号，对应送检配置模板信息接口中的字段delivery
         * _products[].id)。 当inspect_org_list[].org_category出现1时
         * ，必填(与inspect_org_id至少有一个不为空) 二奢、潮品订单无
         * 需填写
         * 非必填
         */
        @JsonProperty("agarwood_inspect_org_id")
        private String agarwoodInspectOrgId;
        /**
         * 沉香质检机构名称 与agarwood_inspect_org_id成对出现
         * 非必填
         */
        @JsonProperty("agarwood_inspect_org_name")
        private String agarwoodInspectOrgName;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getBackupDeliveryId() {
            return backupDeliveryId;
        }

        public void setBackupDeliveryId(String backupDeliveryId) {
            this.backupDeliveryId = backupDeliveryId;
        }

        public Boolean getExpressInsure() {
            return expressInsure;
        }

        public void setExpressInsure(Boolean expressInsure) {
            this.expressInsure = expressInsure;
        }

        public Integer getExpressInsureAmount() {
            return expressInsureAmount;
        }

        public void setExpressInsureAmount(Integer expressInsureAmount) {
            this.expressInsureAmount = expressInsureAmount;
        }

        public Boolean getExpressMerge() {
            return expressMerge;
        }

        public void setExpressMerge(Boolean expressMerge) {
            this.expressMerge = expressMerge;
        }

        public String getInspectOrgId() {
            return inspectOrgId;
        }

        public void setInspectOrgId(String inspectOrgId) {
            this.inspectOrgId = inspectOrgId;
        }

        public Integer getRefundIntercept() {
            return refundIntercept;
        }

        public void setRefundIntercept(Integer refundIntercept) {
            this.refundIntercept = refundIntercept;
        }

        public String getInspectOrgName() {
            return inspectOrgName;
        }

        public void setInspectOrgName(String inspectOrgName) {
            this.inspectOrgName = inspectOrgName;
        }

        public String getWarehouseName() {
            return warehouseName;
        }

        public void setWarehouseName(String warehouseName) {
            this.warehouseName = warehouseName;
        }

        public String getWarehouseAddr() {
            return warehouseAddr;
        }

        public void setWarehouseAddr(String warehouseAddr) {
            this.warehouseAddr = warehouseAddr;
        }

        public Integer getDeliveryProductId() {
            return deliveryProductId;
        }

        public void setDeliveryProductId(Integer deliveryProductId) {
            this.deliveryProductId = deliveryProductId;
        }

        public String getDeliveryInsureId() {
            return deliveryInsureId;
        }

        public void setDeliveryInsureId(String deliveryInsureId) {
            this.deliveryInsureId = deliveryInsureId;
        }

        public Integer getBackupDeliveryProductId() {
            return backupDeliveryProductId;
        }

        public void setBackupDeliveryProductId(Integer backupDeliveryProductId) {
            this.backupDeliveryProductId = backupDeliveryProductId;
        }

        public String getBackupDeliveryInsureId() {
            return backupDeliveryInsureId;
        }

        public void setBackupDeliveryInsureId(String backupDeliveryInsureId) {
            this.backupDeliveryInsureId = backupDeliveryInsureId;
        }

        public Boolean getBackupExpressInsure() {
            return backupExpressInsure;
        }

        public void setBackupExpressInsure(Boolean backupExpressInsure) {
            this.backupExpressInsure = backupExpressInsure;
        }

        public Integer getBackupExpressInsureAmount() {
            return backupExpressInsureAmount;
        }

        public void setBackupExpressInsureAmount(Integer backupExpressInsureAmount) {
            this.backupExpressInsureAmount = backupExpressInsureAmount;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getAgarwoodInspectOrgId() {
            return agarwoodInspectOrgId;
        }

        public void setAgarwoodInspectOrgId(String agarwoodInspectOrgId) {
            this.agarwoodInspectOrgId = agarwoodInspectOrgId;
        }

        public String getAgarwoodInspectOrgName() {
            return agarwoodInspectOrgName;
        }

        public void setAgarwoodInspectOrgName(String agarwoodInspectOrgName) {
            this.agarwoodInspectOrgName = agarwoodInspectOrgName;
        }
    }

    class WeChatSubmitinspectinfoReq {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 送检信息
         */
        @JsonProperty("inspect_info")
        private WeChatSubmitinspectinfoReqInspectInfo inspectInfo;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public WeChatSubmitinspectinfoReqInspectInfo getInspectInfo() {
            return inspectInfo;
        }

        public void setInspectInfo(WeChatSubmitinspectinfoReqInspectInfo inspectInfo) {
            this.inspectInfo = inspectInfo;
        }
    }

    class WeChatSubmitinspectinfoResp extends WeChatBaseResp {
    }

    class WeChatRegisterlogisticsReqLogisticsInfo {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司id，通过获取快递公司列表接口获得
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 快递公司名称，通过获取快递公司列表接口获得
         */
        @JsonProperty("delivery_name")
        private String deliveryName;
        /**
         * 发货方式，1: 自寄快递发货
         */
        @JsonProperty("delivery_type")
        private Integer deliveryType;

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

        public Integer getDeliveryType() {
            return deliveryType;
        }

        public void setDeliveryType(Integer deliveryType) {
            this.deliveryType = deliveryType;
        }
    }

    class WeChatRegisterlogisticsReq {
        /**
         * 订单号列表
         */
        @JsonProperty("order_id_list")
        private List<Integer> orderIdList;
        /**
         * 快递物流信息
         */
        @JsonProperty("logistics_info")
        private WeChatRegisterlogisticsReqLogisticsInfo logisticsInfo;

        public List<Integer> getOrderIdList() {
            return orderIdList;
        }

        public void setOrderIdList(List<Integer> orderIdList) {
            this.orderIdList = orderIdList;
        }

        public WeChatRegisterlogisticsReqLogisticsInfo getLogisticsInfo() {
            return logisticsInfo;
        }

        public void setLogisticsInfo(WeChatRegisterlogisticsReqLogisticsInfo logisticsInfo) {
            this.logisticsInfo = logisticsInfo;
        }
    }

    class WeChatRegisterlogisticsResp extends WeChatBaseResp {
    }
}
