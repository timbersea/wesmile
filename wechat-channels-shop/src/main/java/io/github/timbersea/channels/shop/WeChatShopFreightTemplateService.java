package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 运费模板接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopFreightTemplateService {

    /**
     * 增加运费模版
     * 接口英文名：addfreighttemplate
     * 可通过该接口增加运费模板
     */
    @POST("channels/ec/merchant/addfreighttemplate")
    WeChatAddfreighttemplateResp addfreighttemplate(
            @Body WeChatAddfreighttemplateReq req);

    /**
     * 查询运费模版
     * 接口英文名：getfreighttemplatedetail
     * 可通过该接口查询运费模板
     */
    @POST("channels/ec/merchant/getfreighttemplatedetail")
    WeChatGetfreighttemplatedetailResp getfreighttemplatedetail(
            @Body WeChatGetfreighttemplatedetailReq req);

    /**
     * 获取运费模板列表
     * 接口英文名：getfreighttemplatelist
     * 可通过该接口获取运费模板列表
     */
    @POST("channels/ec/merchant/getfreighttemplatelist")
    WeChatGetfreighttemplatelistResp getfreighttemplatelist(
            @Body WeChatGetfreighttemplatelistReq req);

    /**
     * 更新运费模版
     * 接口英文名：updatefreighttemplate
     * 可通过该接口更新运费模板
     */
    @POST("channels/ec/merchant/updatefreighttemplate")
    WeChatUpdatefreighttemplateResp updatefreighttemplate(
            @Body WeChatUpdatefreighttemplateReq req);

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

    class WeChatAddfreighttemplateReqFreightTemplateAddressInfo {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInfos {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList {
        /**
         * 支持的地址列表
         */
        @JsonProperty("address_infos")
        private List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInfos> addressInfos;
        /**
         * 最低件数
         */
        @JsonProperty("min_piece")
        private Integer minPiece;
        /**
         * 最低重量，单位千克，订单商品总质量小于一千克，算作一千克
         */
        @JsonProperty("min_weight")
        private Integer minWeight;
        /**
         * 最低金额，单位（分）
         */
        @JsonProperty("min_amount")
        private Integer minAmount;
        /**
         * 计费方式对应的选项是否已设置
         */
        @JsonProperty("valuation_flag")
        private Integer valuationFlag;
        /**
         * 金额是否设置
         */
        @JsonProperty("amount_flag")
        private Integer amountFlag;

        public List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Integer getMinPiece() {
            return minPiece;
        }

        public void setMinPiece(Integer minPiece) {
            this.minPiece = minPiece;
        }

        public Integer getMinWeight() {
            return minWeight;
        }

        public void setMinWeight(Integer minWeight) {
            this.minWeight = minWeight;
        }

        public Integer getMinAmount() {
            return minAmount;
        }

        public void setMinAmount(Integer minAmount) {
            this.minAmount = minAmount;
        }

        public Integer getValuationFlag() {
            return valuationFlag;
        }

        public void setValuationFlag(Integer valuationFlag) {
            this.valuationFlag = valuationFlag;
        }

        public Integer getAmountFlag() {
            return amountFlag;
        }

        public void setAmountFlag(Integer amountFlag) {
            this.amountFlag = amountFlag;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetail {
        /**
         * 计费规则列表
         * 非必填
         */
        @JsonProperty("condition_free_detail_list")
        private List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList;

        public List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> getConditionFreeDetailList() {
            return conditionFreeDetailList;
        }

        public void setConditionFreeDetailList(List<WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList) {
            this.conditionFreeDetailList = conditionFreeDetailList;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList {
        /**
         * 支持的地址列表
         * 非必填
         */
        @JsonProperty("address_infos")
        private List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> addressInfos;
        /**
         * 是否默认运费
         * 非必填
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 快递公司
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 首段运费需要满足的数量
         * 非必填
         */
        @JsonProperty("first_val_amount")
        private Integer firstValAmount;
        /**
         * 首段运费的金额
         * 非必填
         */
        @JsonProperty("first_price")
        private Integer firstPrice;
        /**
         * 续费的数量
         * 非必填
         */
        @JsonProperty("second_val_amount")
        private Integer secondValAmount;
        /**
         * 续费的金额
         * 非必填
         */
        @JsonProperty("second_price")
        private Integer secondPrice;

        public List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getFirstValAmount() {
            return firstValAmount;
        }

        public void setFirstValAmount(Integer firstValAmount) {
            this.firstValAmount = firstValAmount;
        }

        public Integer getFirstPrice() {
            return firstPrice;
        }

        public void setFirstPrice(Integer firstPrice) {
            this.firstPrice = firstPrice;
        }

        public Integer getSecondValAmount() {
            return secondValAmount;
        }

        public void setSecondValAmount(Integer secondValAmount) {
            this.secondValAmount = secondValAmount;
        }

        public Integer getSecondPrice() {
            return secondPrice;
        }

        public void setSecondPrice(Integer secondPrice) {
            this.secondPrice = secondPrice;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethod {
        /**
         * freight_calc_method_list
         * 非必填
         */
        @JsonProperty("freight_calc_method_list")
        private List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList;

        public List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> getFreightCalcMethodList() {
            return freightCalcMethodList;
        }

        public void setFreightCalcMethodList(List<WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList) {
            this.freightCalcMethodList = freightCalcMethodList;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateNotSendAreaAddressInfos {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplateNotSendArea {
        /**
         * 不支持的地址列表
         */
        @JsonProperty("address_infos")
        private List<WeChatAddfreighttemplateReqFreightTemplateNotSendAreaAddressInfos> addressInfos;

        public List<WeChatAddfreighttemplateReqFreightTemplateNotSendAreaAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatAddfreighttemplateReqFreightTemplateNotSendAreaAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }
    }

    class WeChatAddfreighttemplateReqFreightTemplate {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private Integer templateId;
        /**
         * 模板名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 计费类型 PIECE：按件数 WEIGHT：按重量
         */
        @JsonProperty("valuation_type")
        private Integer valuationType;
        /**
         * 发货时间期限详情 (已不支持「3天内发货」）
         */
        @JsonProperty("send_time")
        private String sendTime;
        /**
         * 发货地址
         */
        @JsonProperty("address_info")
        private WeChatAddfreighttemplateReqFreightTemplateAddressInfo addressInfo;
        /**
         * 运输方式 EXPRESS：快递
         */
        @JsonProperty("delivery_type")
        private Integer deliveryType;
        /**
         * 计费方式 FREE：包邮 CONDITION_FREE：条件包邮 NO_FREE：不包
         * 邮
         */
        @JsonProperty("shipping_method")
        private Integer shippingMethod;
        /**
         * 条件包邮详情
         */
        @JsonProperty("all_condition_free_detail")
        private WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetail allConditionFreeDetail;
        /**
         * 具体计费方法，默认运费，指定地区运费等
         */
        @JsonProperty("all_freight_calc_method")
        private WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethod allFreightCalcMethod;
        /**
         * 创建时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 是否默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 不发货区域
         */
        @JsonProperty("not_send_area")
        private WeChatAddfreighttemplateReqFreightTemplateNotSendArea notSendArea;

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getValuationType() {
            return valuationType;
        }

        public void setValuationType(Integer valuationType) {
            this.valuationType = valuationType;
        }

        public String getSendTime() {
            return sendTime;
        }

        public void setSendTime(String sendTime) {
            this.sendTime = sendTime;
        }

        public WeChatAddfreighttemplateReqFreightTemplateAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatAddfreighttemplateReqFreightTemplateAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public Integer getDeliveryType() {
            return deliveryType;
        }

        public void setDeliveryType(Integer deliveryType) {
            this.deliveryType = deliveryType;
        }

        public Integer getShippingMethod() {
            return shippingMethod;
        }

        public void setShippingMethod(Integer shippingMethod) {
            this.shippingMethod = shippingMethod;
        }

        public WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetail getAllConditionFreeDetail() {
            return allConditionFreeDetail;
        }

        public void setAllConditionFreeDetail(WeChatAddfreighttemplateReqFreightTemplateAllConditionFreeDetail allConditionFreeDetail) {
            this.allConditionFreeDetail = allConditionFreeDetail;
        }

        public WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethod getAllFreightCalcMethod() {
            return allFreightCalcMethod;
        }

        public void setAllFreightCalcMethod(WeChatAddfreighttemplateReqFreightTemplateAllFreightCalcMethod allFreightCalcMethod) {
            this.allFreightCalcMethod = allFreightCalcMethod;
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

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public WeChatAddfreighttemplateReqFreightTemplateNotSendArea getNotSendArea() {
            return notSendArea;
        }

        public void setNotSendArea(WeChatAddfreighttemplateReqFreightTemplateNotSendArea notSendArea) {
            this.notSendArea = notSendArea;
        }
    }

    class WeChatAddfreighttemplateReq {
        /**
         * 运费模板详细信息
         */
        @JsonProperty("freight_template")
        private WeChatAddfreighttemplateReqFreightTemplate freightTemplate;

        public WeChatAddfreighttemplateReqFreightTemplate getFreightTemplate() {
            return freightTemplate;
        }

        public void setFreightTemplate(WeChatAddfreighttemplateReqFreightTemplate freightTemplate) {
            this.freightTemplate = freightTemplate;
        }
    }

    class WeChatAddfreighttemplateResp extends WeChatBaseResp {
        /**
         * 运费模板id
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatGetfreighttemplatedetailReq {
        /**
         * 运费模板id
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAddressInfo {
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
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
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
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddres {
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
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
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
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailList {
        /**
         * 支持的地址列表
         */
        @JsonProperty("address_infos")
        private List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddres> addressInfos;
        /**
         * 最低件数
         */
        @JsonProperty("min_piece")
        private Integer minPiece;
        /**
         * 最低重量，单位千克，订单商品总质量小于一千克，算作一千克
         */
        @JsonProperty("min_weight")
        private Integer minWeight;
        /**
         * 最低金额，单位（分）
         */
        @JsonProperty("min_amount")
        private Integer minAmount;
        /**
         * 计费方式对应的选项是否已设置
         */
        @JsonProperty("valuation_flag")
        private Integer valuationFlag;
        /**
         * 金额是否设置
         */
        @JsonProperty("amount_flag")
        private Integer amountFlag;

        public List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddres> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddres> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Integer getMinPiece() {
            return minPiece;
        }

        public void setMinPiece(Integer minPiece) {
            this.minPiece = minPiece;
        }

        public Integer getMinWeight() {
            return minWeight;
        }

        public void setMinWeight(Integer minWeight) {
            this.minWeight = minWeight;
        }

        public Integer getMinAmount() {
            return minAmount;
        }

        public void setMinAmount(Integer minAmount) {
            this.minAmount = minAmount;
        }

        public Integer getValuationFlag() {
            return valuationFlag;
        }

        public void setValuationFlag(Integer valuationFlag) {
            this.valuationFlag = valuationFlag;
        }

        public Integer getAmountFlag() {
            return amountFlag;
        }

        public void setAmountFlag(Integer amountFlag) {
            this.amountFlag = amountFlag;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetail {
        /**
         * 计费规则列表
         */
        @JsonProperty("condition_free_detail_list")
        private List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList;

        public List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailList> getConditionFreeDetailList() {
            return conditionFreeDetailList;
        }

        public void setConditionFreeDetailList(List<WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList) {
            this.conditionFreeDetailList = conditionFreeDetailList;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInf {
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
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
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
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodList {
        /**
         * 支持的地址列表
         */
        @JsonProperty("address_infos")
        private List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInf> addressInfos;
        /**
         * 是否默认运费
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 快递公司
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 首段运费需要满足的数量
         */
        @JsonProperty("first_val_amount")
        private Integer firstValAmount;
        /**
         * 首段运费的金额
         */
        @JsonProperty("first_price")
        private Integer firstPrice;
        /**
         * 续费的数量
         */
        @JsonProperty("second_val_amount")
        private Integer secondValAmount;
        /**
         * 续费的金额
         */
        @JsonProperty("second_price")
        private Integer secondPrice;

        public List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInf> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInf> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getFirstValAmount() {
            return firstValAmount;
        }

        public void setFirstValAmount(Integer firstValAmount) {
            this.firstValAmount = firstValAmount;
        }

        public Integer getFirstPrice() {
            return firstPrice;
        }

        public void setFirstPrice(Integer firstPrice) {
            this.firstPrice = firstPrice;
        }

        public Integer getSecondValAmount() {
            return secondValAmount;
        }

        public void setSecondValAmount(Integer secondValAmount) {
            this.secondValAmount = secondValAmount;
        }

        public Integer getSecondPrice() {
            return secondPrice;
        }

        public void setSecondPrice(Integer secondPrice) {
            this.secondPrice = secondPrice;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethod {
        /**
         * freight_calc_method_list
         */
        @JsonProperty("freight_calc_method_list")
        private List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList;

        public List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodList> getFreightCalcMethodList() {
            return freightCalcMethodList;
        }

        public void setFreightCalcMethodList(List<WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList) {
            this.freightCalcMethodList = freightCalcMethodList;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateNotSendAreaAddressInfos {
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
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用[获取地址编码]mmecapi_getaddresscode)获取
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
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
         * 纬度
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         */
        @JsonProperty("lng")
        private Integer lng;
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplateNotSendArea {
        /**
         * 不支持的地址列表
         */
        @JsonProperty("address_infos")
        private List<WeChatGetfreighttemplatedetailRespFreightTemplateNotSendAreaAddressInfos> addressInfos;

        public List<WeChatGetfreighttemplatedetailRespFreightTemplateNotSendAreaAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatGetfreighttemplatedetailRespFreightTemplateNotSendAreaAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }
    }

    class WeChatGetfreighttemplatedetailRespFreightTemplate {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private Integer templateId;
        /**
         * 模板名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 计费类型 PIECE：按件数 WEIGHT：按重量
         */
        @JsonProperty("valuation_type")
        private Integer valuationType;
        /**
         * 发货时间期限详情
         */
        @JsonProperty("send_time")
        private String sendTime;
        /**
         * 发货地址
         */
        @JsonProperty("address_info")
        private WeChatGetfreighttemplatedetailRespFreightTemplateAddressInfo addressInfo;
        /**
         * 运输方式 EXPRESS：快递
         */
        @JsonProperty("delivery_type")
        private Integer deliveryType;
        /**
         * 计费方式 FREE：包邮 CONDITION_FREE：条件包邮 NO_FREE：不包
         * 邮
         */
        @JsonProperty("shipping_method")
        private Integer shippingMethod;
        /**
         * 条件包邮详情
         */
        @JsonProperty("all_condition_free_detail")
        private WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetail allConditionFreeDetail;
        /**
         * 具体计费方法，默认运费，指定地区运费等
         */
        @JsonProperty("all_freight_calc_method")
        private WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethod allFreightCalcMethod;
        /**
         * 创建时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 是否默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 不发货区域
         */
        @JsonProperty("not_send_area")
        private WeChatGetfreighttemplatedetailRespFreightTemplateNotSendArea notSendArea;

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getValuationType() {
            return valuationType;
        }

        public void setValuationType(Integer valuationType) {
            this.valuationType = valuationType;
        }

        public String getSendTime() {
            return sendTime;
        }

        public void setSendTime(String sendTime) {
            this.sendTime = sendTime;
        }

        public WeChatGetfreighttemplatedetailRespFreightTemplateAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatGetfreighttemplatedetailRespFreightTemplateAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public Integer getDeliveryType() {
            return deliveryType;
        }

        public void setDeliveryType(Integer deliveryType) {
            this.deliveryType = deliveryType;
        }

        public Integer getShippingMethod() {
            return shippingMethod;
        }

        public void setShippingMethod(Integer shippingMethod) {
            this.shippingMethod = shippingMethod;
        }

        public WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetail getAllConditionFreeDetail() {
            return allConditionFreeDetail;
        }

        public void setAllConditionFreeDetail(WeChatGetfreighttemplatedetailRespFreightTemplateAllConditionFreeDetail allConditionFreeDetail) {
            this.allConditionFreeDetail = allConditionFreeDetail;
        }

        public WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethod getAllFreightCalcMethod() {
            return allFreightCalcMethod;
        }

        public void setAllFreightCalcMethod(WeChatGetfreighttemplatedetailRespFreightTemplateAllFreightCalcMethod allFreightCalcMethod) {
            this.allFreightCalcMethod = allFreightCalcMethod;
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

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public WeChatGetfreighttemplatedetailRespFreightTemplateNotSendArea getNotSendArea() {
            return notSendArea;
        }

        public void setNotSendArea(WeChatGetfreighttemplatedetailRespFreightTemplateNotSendArea notSendArea) {
            this.notSendArea = notSendArea;
        }
    }

    class WeChatGetfreighttemplatedetailResp extends WeChatBaseResp {
        /**
         * 运费模板详细信息
         */
        @JsonProperty("freight_template")
        private WeChatGetfreighttemplatedetailRespFreightTemplate freightTemplate;

        public WeChatGetfreighttemplatedetailRespFreightTemplate getFreightTemplate() {
            return freightTemplate;
        }

        public void setFreightTemplate(WeChatGetfreighttemplatedetailRespFreightTemplate freightTemplate) {
            this.freightTemplate = freightTemplate;
        }
    }

    class WeChatGetfreighttemplatelistReq {
        /**
         * 起始位置
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 获取个数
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

    class WeChatGetfreighttemplatelistResp extends WeChatBaseResp {
        /**
         * 运费模板id列表
         */
        @JsonProperty("template_id_list")
        private List<Integer> templateIdList;

        public List<Integer> getTemplateIdList() {
            return templateIdList;
        }

        public void setTemplateIdList(List<Integer> templateIdList) {
            this.templateIdList = templateIdList;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAddressInfo {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInf {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList {
        /**
         * 支持的地址列表
         * 非必填
         */
        @JsonProperty("address_infos")
        private List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInf> addressInfos;
        /**
         * 最低件数
         * 非必填
         */
        @JsonProperty("min_piece")
        private Integer minPiece;
        /**
         * 最低重量，单位千克，订单商品总质量小于一千克，算作一千克
         * 非必填
         */
        @JsonProperty("min_weight")
        private Integer minWeight;
        /**
         * 最低金额，单位（分）
         * 非必填
         */
        @JsonProperty("min_amount")
        private Integer minAmount;
        /**
         * 计费方式对应的选项是否已设置
         * 非必填
         */
        @JsonProperty("valuation_flag")
        private Integer valuationFlag;
        /**
         * 金额是否设置
         * 非必填
         */
        @JsonProperty("amount_flag")
        private Integer amountFlag;

        public List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInf> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailListAddressInf> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Integer getMinPiece() {
            return minPiece;
        }

        public void setMinPiece(Integer minPiece) {
            this.minPiece = minPiece;
        }

        public Integer getMinWeight() {
            return minWeight;
        }

        public void setMinWeight(Integer minWeight) {
            this.minWeight = minWeight;
        }

        public Integer getMinAmount() {
            return minAmount;
        }

        public void setMinAmount(Integer minAmount) {
            this.minAmount = minAmount;
        }

        public Integer getValuationFlag() {
            return valuationFlag;
        }

        public void setValuationFlag(Integer valuationFlag) {
            this.valuationFlag = valuationFlag;
        }

        public Integer getAmountFlag() {
            return amountFlag;
        }

        public void setAmountFlag(Integer amountFlag) {
            this.amountFlag = amountFlag;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetail {
        /**
         * 计费规则列表
         * 非必填
         */
        @JsonProperty("condition_free_detail_list")
        private List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList;

        public List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> getConditionFreeDetailList() {
            return conditionFreeDetailList;
        }

        public void setConditionFreeDetailList(List<WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetailConditionFreeDetailList> conditionFreeDetailList) {
            this.conditionFreeDetailList = conditionFreeDetailList;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList {
        /**
         * 支持的地址列表
         * 非必填
         */
        @JsonProperty("address_infos")
        private List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> addressInfos;
        /**
         * 是否默认运费
         * 非必填
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 快递公司
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 首段运费需要满足的数量
         * 非必填
         */
        @JsonProperty("first_val_amount")
        private Integer firstValAmount;
        /**
         * 首段运费的金额
         * 非必填
         */
        @JsonProperty("first_price")
        private Integer firstPrice;
        /**
         * 续费的数量
         * 非必填
         */
        @JsonProperty("second_val_amount")
        private Integer secondValAmount;
        /**
         * 续费的金额
         * 非必填
         */
        @JsonProperty("second_price")
        private Integer secondPrice;

        public List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodListAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getFirstValAmount() {
            return firstValAmount;
        }

        public void setFirstValAmount(Integer firstValAmount) {
            this.firstValAmount = firstValAmount;
        }

        public Integer getFirstPrice() {
            return firstPrice;
        }

        public void setFirstPrice(Integer firstPrice) {
            this.firstPrice = firstPrice;
        }

        public Integer getSecondValAmount() {
            return secondValAmount;
        }

        public void setSecondValAmount(Integer secondValAmount) {
            this.secondValAmount = secondValAmount;
        }

        public Integer getSecondPrice() {
            return secondPrice;
        }

        public void setSecondPrice(Integer secondPrice) {
            this.secondPrice = secondPrice;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethod {
        /**
         * freight_calc_method_list
         * 非必填
         */
        @JsonProperty("freight_calc_method_list")
        private List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList;

        public List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> getFreightCalcMethodList() {
            return freightCalcMethodList;
        }

        public void setFreightCalcMethodList(List<WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethodFreightCalcMethodList> freightCalcMethodList) {
            this.freightCalcMethodList = freightCalcMethodList;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateNotSendAreaAddressInfos {
        /**
         * 收货人姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 邮编
         * 非必填
         */
        @JsonProperty("postal_code")
        private String postalCode;
        /**
         * 国标收货地址第一级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 国标收货地址第二级地址，如果是直辖市，请填区，比如"浦东新
         * 区"，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国标收货地址第三级地址，可调用获取地址编码获取
         * 非必填
         */
        @JsonProperty("county_name")
        private String countyName;
        /**
         * 详细收货地址信息
         * 非必填
         */
        @JsonProperty("detail_info")
        private String detailInfo;
        /**
         * 收货地址国家码
         * 非必填
         */
        @JsonProperty("national_code")
        private String nationalCode;
        /**
         * 收货人手机号码
         * 非必填
         */
        @JsonProperty("tel_number")
        private String telNumber;
        /**
         * 纬度
         * 非必填
         */
        @JsonProperty("lat")
        private Integer lat;
        /**
         * 经度
         * 非必填
         */
        @JsonProperty("lng")
        private Integer lng;
        /**
         * 门牌号
         * 非必填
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

        public Integer getLat() {
            return lat;
        }

        public void setLat(Integer lat) {
            this.lat = lat;
        }

        public Integer getLng() {
            return lng;
        }

        public void setLng(Integer lng) {
            this.lng = lng;
        }

        public String getHouseNumber() {
            return houseNumber;
        }

        public void setHouseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplateNotSendArea {
        /**
         * 不支持的地址列表
         * 非必填
         */
        @JsonProperty("address_infos")
        private List<WeChatUpdatefreighttemplateReqFreightTemplateNotSendAreaAddressInfos> addressInfos;

        public List<WeChatUpdatefreighttemplateReqFreightTemplateNotSendAreaAddressInfos> getAddressInfos() {
            return addressInfos;
        }

        public void setAddressInfos(List<WeChatUpdatefreighttemplateReqFreightTemplateNotSendAreaAddressInfos> addressInfos) {
            this.addressInfos = addressInfos;
        }
    }

    class WeChatUpdatefreighttemplateReqFreightTemplate {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 计费类型 PIECE：按件数 WEIGHT：按重量
         */
        @JsonProperty("valuation_type")
        private String valuationType;
        /**
         * 发货时间期限详情
         */
        @JsonProperty("send_time")
        private String sendTime;
        /**
         * 发货地址
         */
        @JsonProperty("address_info")
        private WeChatUpdatefreighttemplateReqFreightTemplateAddressInfo addressInfo;
        /**
         * 运输方式 EXPRESS：快递
         */
        @JsonProperty("delivery_type")
        private String deliveryType;
        /**
         * 计费方式 FREE：包邮 CONDITION_FREE：条件包邮 NO_FREE：不包
         * 邮
         */
        @JsonProperty("shipping_method")
        private String shippingMethod;
        /**
         * 条件包邮详情
         */
        @JsonProperty("all_condition_free_detail")
        private WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetail allConditionFreeDetail;
        /**
         * 具体计费方法，默认运费，指定地区运费等
         */
        @JsonProperty("all_freight_calc_method")
        private WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethod allFreightCalcMethod;
        /**
         * 创建时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 是否默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 不发货区域
         */
        @JsonProperty("not_send_area")
        private WeChatUpdatefreighttemplateReqFreightTemplateNotSendArea notSendArea;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValuationType() {
            return valuationType;
        }

        public void setValuationType(String valuationType) {
            this.valuationType = valuationType;
        }

        public String getSendTime() {
            return sendTime;
        }

        public void setSendTime(String sendTime) {
            this.sendTime = sendTime;
        }

        public WeChatUpdatefreighttemplateReqFreightTemplateAddressInfo getAddressInfo() {
            return addressInfo;
        }

        public void setAddressInfo(WeChatUpdatefreighttemplateReqFreightTemplateAddressInfo addressInfo) {
            this.addressInfo = addressInfo;
        }

        public String getDeliveryType() {
            return deliveryType;
        }

        public void setDeliveryType(String deliveryType) {
            this.deliveryType = deliveryType;
        }

        public String getShippingMethod() {
            return shippingMethod;
        }

        public void setShippingMethod(String shippingMethod) {
            this.shippingMethod = shippingMethod;
        }

        public WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetail getAllConditionFreeDetail() {
            return allConditionFreeDetail;
        }

        public void setAllConditionFreeDetail(WeChatUpdatefreighttemplateReqFreightTemplateAllConditionFreeDetail allConditionFreeDetail) {
            this.allConditionFreeDetail = allConditionFreeDetail;
        }

        public WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethod getAllFreightCalcMethod() {
            return allFreightCalcMethod;
        }

        public void setAllFreightCalcMethod(WeChatUpdatefreighttemplateReqFreightTemplateAllFreightCalcMethod allFreightCalcMethod) {
            this.allFreightCalcMethod = allFreightCalcMethod;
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

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public WeChatUpdatefreighttemplateReqFreightTemplateNotSendArea getNotSendArea() {
            return notSendArea;
        }

        public void setNotSendArea(WeChatUpdatefreighttemplateReqFreightTemplateNotSendArea notSendArea) {
            this.notSendArea = notSendArea;
        }
    }

    class WeChatUpdatefreighttemplateReq {
        /**
         * 运费模板详细信息
         */
        @JsonProperty("freight_template")
        private WeChatUpdatefreighttemplateReqFreightTemplate freightTemplate;

        public WeChatUpdatefreighttemplateReqFreightTemplate getFreightTemplate() {
            return freightTemplate;
        }

        public void setFreightTemplate(WeChatUpdatefreighttemplateReqFreightTemplate freightTemplate) {
            this.freightTemplate = freightTemplate;
        }
    }

    class WeChatUpdatefreighttemplateResp extends WeChatBaseResp {
        /**
         * 运费模板id
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }
}
