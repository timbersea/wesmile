package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信小店 - 类目规则接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopCategoryRuleService {

    /**
     * 获取保证金类目规则
     * 接口英文名：get_category_rule
     * 本接口用于获取保证金类目规则
     */
    @POST("shop/ec/category/getcategoryrule")
    WeChatGetCategoryRuleResp getCategoryRule(
            @Query("rule_id") Integer ruleId,
            @Body WeChatGetCategoryRuleReq req);

    /**
     * 获取发货方式类目规则
     * 接口英文名：get_delivery_method_category_rule
     * 本接口用于获取发货方式类目规则
     */
    @POST("shop/ec/category/getcategoryrule")
    WeChatGetDeliveryMethodCategoryRuleResp getDeliveryMethodCategoryRule(
            @Query("rule_id") Integer ruleId,
            @Body WeChatGetDeliveryMethodCategoryRuleReq req);

    /**
     * 获取类目下商品发布规则
     * 接口英文名：getcategoryproductrule
     * -
     */
    @POST("shop/ec/category/getcategoryproductrule")
    WeChatGetcategoryproductruleResp getcategoryproductrule(
            @Body WeChatGetcategoryproductruleReq req);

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

    class WeChatGetCategoryRuleReq {
        /**
         * 类目id
         */
        @JsonProperty("category_id")
        private Integer categoryId;

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }
    }

    class WeChatGetCategoryRuleResp extends WeChatBaseResp {
        /**
         * 保证金，单位：分
         */
        @JsonProperty("deposit")
        private Integer deposit;

        public Integer getDeposit() {
            return deposit;
        }

        public void setDeposit(Integer deposit) {
            this.deposit = deposit;
        }
    }

    class WeChatGetDeliveryMethodCategoryRuleReq {
        /**
         * 类目id
         */
        @JsonProperty("category_id")
        private Integer categoryId;

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }
    }

    class WeChatGetDeliveryMethodCategoryRuleRespList {
        /**
         * 发货方式
         */
        @JsonProperty("deliver_type")
        private Integer deliverType;
        /**
         * 支持的账号类型
         */
        @JsonProperty("acct_type")
        private String acctType;

        public Integer getDeliverType() {
            return deliverType;
        }

        public void setDeliverType(Integer deliverType) {
            this.deliverType = deliverType;
        }

        public String getAcctType() {
            return acctType;
        }

        public void setAcctType(String acctType) {
            this.acctType = acctType;
        }
    }

    class WeChatGetDeliveryMethodCategoryRuleResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("list")
        private WeChatGetDeliveryMethodCategoryRuleRespList list;

        public WeChatGetDeliveryMethodCategoryRuleRespList getList() {
            return list;
        }

        public void setList(WeChatGetDeliveryMethodCategoryRuleRespList list) {
            this.list = list;
        }
    }

    class WeChatGetcategoryproductruleReq {
        /**
         * 类目ID
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 发布模式。0: 普通模式；1: 极简模式
         */
        @JsonProperty("release_mode")
        private Integer releaseMode;
        /**
         * 品牌ID
         * 非必填
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public Integer getReleaseMode() {
            return releaseMode;
        }

        public void setReleaseMode(Integer releaseMode) {
            this.releaseMode = releaseMode;
        }

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetcategoryproductruleRespInfo {
        /**
         * 类目ID
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinatorsTextConditions {
        /**
         * 检查的字段
         */
        @JsonProperty("check_field")
        private Integer checkField;
        /**
         * 操作类型
         */
        @JsonProperty("oper_type")
        private Integer operType;
        /**
         * 关键字列表
         */
        @JsonProperty("keywords")
        private List<String> keywords;

        public Integer getCheckField() {
            return checkField;
        }

        public void setCheckField(Integer checkField) {
            this.checkField = checkField;
        }

        public Integer getOperType() {
            return operType;
        }

        public void setOperType(Integer operType) {
            this.operType = operType;
        }

        public List<String> getKeywords() {
            return keywords;
        }

        public void setKeywords(List<String> keywords) {
            this.keywords = keywords;
        }
    }

    class WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinators {
        /**
         * 组合类型
         */
        @JsonProperty("combine_type")
        private Integer combineType;
        /**
         * 检查参数
         */
        @JsonProperty("text_conditions")
        private List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinatorsTextConditions> textConditions;

        public Integer getCombineType() {
            return combineType;
        }

        public void setCombineType(Integer combineType) {
            this.combineType = combineType;
        }

        public List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinatorsTextConditions> getTextConditions() {
            return textConditions;
        }

        public void setTextConditions(List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinatorsTextConditions> textConditions) {
            this.textConditions = textConditions;
        }
    }

    class WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinators {
        /**
         * 规则组合, 关系固定为and
         */
        @JsonProperty("and_combinators")
        private WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinators andCombinators;

        public WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinators getAndCombinators() {
            return andCombinators;
        }

        public void setAndCombinators(WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinatorsAndCombinators andCombinators) {
            this.andCombinators = andCombinators;
        }
    }

    class WeChatGetcategoryproductruleRespProductAttrListRequiredRule {
        /**
         * 规则类型，1-必填 2-选填 3-条件必填，依赖or_combinators
         */
        @JsonProperty("rule_type")
        private Integer ruleType;
        /**
         * 规则组合, 关系固定为or；仅rule_type==3时生效
         */
        @JsonProperty("or_combinators")
        private List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinators> orCombinators;

        public Integer getRuleType() {
            return ruleType;
        }

        public void setRuleType(Integer ruleType) {
            this.ruleType = ruleType;
        }

        public List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinators> getOrCombinators() {
            return orCombinators;
        }

        public void setOrCombinators(List<WeChatGetcategoryproductruleRespProductAttrListRequiredRuleOrCombinators> orCombinators) {
            this.orCombinators = orCombinators;
        }
    }

    class WeChatGetcategoryproductruleRespProductAttrList {
        /**
         * 类目必填项名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 可选项列表，当type为：select_one/select_many时，为选项列表
         * 当type为：integer_unit/decimal4_unit时，为单位的列表
         */
        @JsonProperty("value")
        private String value;
        /**
         * 输入提示，请填写提示语
         */
        @JsonProperty("hint")
        private String hint;
        /**
         * 允许添加选项，当type为select_one/select_many时，标识是否允
         * 许添加新选项（value中不存在的选项）
         */
        @JsonProperty("append_allowed")
        private Boolean appendAllowed;
        /**
         * 属性类型v2，共7种类型 string：文本 select_one：单选，选项
         * 列表在value中 select_many：多选，选项列表在value中 integer
         * ：整数，数字必须为整数 decimal4：小数（4 位精度），小数部
         * 分最多 4 位 integer_unit：整数 + 单位，单位的选项列表在val
         * ue中 decimal4_unit：小数（4 位精度） + 单位，单位的选项列
         * 表在value中
         */
        @JsonProperty("type_v2")
        private String typeV2;
        /**
         * 填写规则
         */
        @JsonProperty("required_rule")
        private WeChatGetcategoryproductruleRespProductAttrListRequiredRule requiredRule;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getHint() {
            return hint;
        }

        public void setHint(String hint) {
            this.hint = hint;
        }

        public Boolean getAppendAllowed() {
            return appendAllowed;
        }

        public void setAppendAllowed(Boolean appendAllowed) {
            this.appendAllowed = appendAllowed;
        }

        public String getTypeV2() {
            return typeV2;
        }

        public void setTypeV2(String typeV2) {
            this.typeV2 = typeV2;
        }

        public WeChatGetcategoryproductruleRespProductAttrListRequiredRule getRequiredRule() {
            return requiredRule;
        }

        public void setRequiredRule(WeChatGetcategoryproductruleRespProductAttrListRequiredRule requiredRule) {
            this.requiredRule = requiredRule;
        }
    }

    class WeChatGetcategoryproductruleRespSaleAttrList {
        /**
         * 类目必填项名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 可选项列表，当type为：select_one/select_many时，为选项列表
         * 当type为：integer_unit/decimal4_unit时，为单位的列表
         */
        @JsonProperty("value")
        private String value;
        /**
         * 输入提示，请填写提示语
         */
        @JsonProperty("hint")
        private String hint;
        /**
         * 允许添加选项，当type为select_one/select_many时，标识是否允
         * 许添加新选项（value中不存在的选项）
         */
        @JsonProperty("append_allowed")
        private Boolean appendAllowed;
        /**
         * 属性类型v2，共7种类型 string：文本 select_one：单选，选项
         * 列表在value中 select_many：多选，选项列表在value中 integer
         * ：整数，数字必须为整数 decimal4：小数（4 位精度），小数部
         * 分最多 4 位 integer_unit：整数 + 单位，单位的选项列表在val
         * ue中 decimal4_unit：小数（4 位精度） + 单位，单位的选项列
         * 表在value中
         */
        @JsonProperty("type_v2")
        private String typeV2;
        /**
         * 填写规则
         */
        @JsonProperty("required_rule")
        private Object requiredRule;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getHint() {
            return hint;
        }

        public void setHint(String hint) {
            this.hint = hint;
        }

        public Boolean getAppendAllowed() {
            return appendAllowed;
        }

        public void setAppendAllowed(Boolean appendAllowed) {
            this.appendAllowed = appendAllowed;
        }

        public String getTypeV2() {
            return typeV2;
        }

        public void setTypeV2(String typeV2) {
            this.typeV2 = typeV2;
        }

        public Object getRequiredRule() {
            return requiredRule;
        }

        public void setRequiredRule(Object requiredRule) {
            this.requiredRule = requiredRule;
        }
    }

    class WeChatGetcategoryproductruleRespProductQuaList {
        /**
         * 资质ID
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 资质的描述信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 资质名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 填写规则
         */
        @JsonProperty("required_rule")
        private Object requiredRule;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Object getRequiredRule() {
            return requiredRule;
        }

        public void setRequiredRule(Object requiredRule) {
            this.requiredRule = requiredRule;
        }
    }

    class WeChatGetcategoryproductruleRespSizeChartItemList {
        /**
         * 尺码属性名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 尺码属性值的单位
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 尺码属性值的类型，1：字符型，2：整数型，3：小数型
         */
        @JsonProperty("type")
        private String type;
        /**
         * 是否必填
         */
        @JsonProperty("is_required")
        private Boolean isRequired;
        /**
         * 尺码属性值的填写格式，1：单值填写，2：区间值填写，3：支持
         * 单值或区间值
         */
        @JsonProperty("format")
        private String format;
        /**
         * 尺码属性值的限制
         */
        @JsonProperty("limit")
        private String limit;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Boolean getIsRequired() {
            return isRequired;
        }

        public void setIsRequired(Boolean isRequired) {
            this.isRequired = isRequired;
        }

        public String getFormat() {
            return format;
        }

        public void setFormat(String format) {
            this.format = format;
        }

        public String getLimit() {
            return limit;
        }

        public void setLimit(String limit) {
            this.limit = limit;
        }
    }

    class WeChatGetcategoryproductruleRespSizeChart {
        /**
         * 是否支持尺码表
         */
        @JsonProperty("is_support")
        private Boolean isSupport;
        /**
         * 尺码配置要求列表
         */
        @JsonProperty("item_list")
        private List<WeChatGetcategoryproductruleRespSizeChartItemList> itemList;

        public Boolean getIsSupport() {
            return isSupport;
        }

        public void setIsSupport(Boolean isSupport) {
            this.isSupport = isSupport;
        }

        public List<WeChatGetcategoryproductruleRespSizeChartItemList> getItemList() {
            return itemList;
        }

        public void setItemList(List<WeChatGetcategoryproductruleRespSizeChartItemList> itemList) {
            this.itemList = itemList;
        }
    }

    class WeChatGetcategoryproductruleRespProductRequirement {
        /**
         * 商品标题的编辑要求
         */
        @JsonProperty("product_title_requirement")
        private String productTitleRequirement;
        /**
         * 商品主图的编辑要求
         */
        @JsonProperty("product_img_requirement")
        private String productImgRequirement;
        /**
         * 商品描述的编辑要求
         */
        @JsonProperty("product_desc_requirement")
        private String productDescRequirement;

        public String getProductTitleRequirement() {
            return productTitleRequirement;
        }

        public void setProductTitleRequirement(String productTitleRequirement) {
            this.productTitleRequirement = productTitleRequirement;
        }

        public String getProductImgRequirement() {
            return productImgRequirement;
        }

        public void setProductImgRequirement(String productImgRequirement) {
            this.productImgRequirement = productImgRequirement;
        }

        public String getProductDescRequirement() {
            return productDescRequirement;
        }

        public void setProductDescRequirement(String productDescRequirement) {
            this.productDescRequirement = productDescRequirement;
        }
    }

    class WeChatGetcategoryproductruleRespExtraServiceList {
        /**
         * 额外服务参数名
         */
        @JsonProperty("extra_service_name")
        private String extraServiceName;
        /**
         * 额外服务参数类型，select_one：单选，选项列表在value中；int
         * eger：整数，数字必须为整数
         */
        @JsonProperty("extra_service_type")
        private String extraServiceType;
        /**
         * 额外服务参数可选值
         */
        @JsonProperty("extra_service_value")
        private String extraServiceValue;

        public String getExtraServiceName() {
            return extraServiceName;
        }

        public void setExtraServiceName(String extraServiceName) {
            this.extraServiceName = extraServiceName;
        }

        public String getExtraServiceType() {
            return extraServiceType;
        }

        public void setExtraServiceType(String extraServiceType) {
            this.extraServiceType = extraServiceType;
        }

        public String getExtraServiceValue() {
            return extraServiceValue;
        }

        public void setExtraServiceValue(String extraServiceValue) {
            this.extraServiceValue = extraServiceValue;
        }
    }

    class WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPresale {
        /**
         * 预售结束后发货，预售周期最大可设置天数
         */
        @JsonProperty("presale_cycle_span")
        private Integer presaleCycleSpan;
        /**
         * 预售结束后发货，最小发货延迟时间
         */
        @JsonProperty("min_delay_day")
        private Integer minDelayDay;
        /**
         * 预售结束后发货，最大发货延迟时间
         */
        @JsonProperty("max_delay_day")
        private Integer maxDelayDay;

        public Integer getPresaleCycleSpan() {
            return presaleCycleSpan;
        }

        public void setPresaleCycleSpan(Integer presaleCycleSpan) {
            this.presaleCycleSpan = presaleCycleSpan;
        }

        public Integer getMinDelayDay() {
            return minDelayDay;
        }

        public void setMinDelayDay(Integer minDelayDay) {
            this.minDelayDay = minDelayDay;
        }

        public Integer getMaxDelayDay() {
            return maxDelayDay;
        }

        public void setMaxDelayDay(Integer maxDelayDay) {
            this.maxDelayDay = maxDelayDay;
        }
    }

    class WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPay {
        /**
         * 付款后发货，最小发货延迟时间
         */
        @JsonProperty("min_delay_day")
        private Integer minDelayDay;
        /**
         * 付款后发货，最大发货延迟时间
         */
        @JsonProperty("max_delay_day")
        private Integer maxDelayDay;

        public Integer getMinDelayDay() {
            return minDelayDay;
        }

        public void setMinDelayDay(Integer minDelayDay) {
            this.minDelayDay = minDelayDay;
        }

        public Integer getMaxDelayDay() {
            return maxDelayDay;
        }

        public void setMaxDelayDay(Integer maxDelayDay) {
            this.maxDelayDay = maxDelayDay;
        }
    }

    class WeChatGetcategoryproductruleRespPresaleRule {
        /**
         * 是否支持预售
         */
        @JsonProperty("presale_switch")
        private Boolean presaleSwitch;
        /**
         * 预售结束后发货规则
         */
        @JsonProperty("delivery_after_presale")
        private WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPresale deliveryAfterPresale;
        /**
         * 付款后发货规则
         */
        @JsonProperty("delivery_after_pay")
        private WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPay deliveryAfterPay;
        /**
         * 商品价格最低要求
         */
        @JsonProperty("product_price_threshold")
        private String productPriceThreshold;

        public Boolean getPresaleSwitch() {
            return presaleSwitch;
        }

        public void setPresaleSwitch(Boolean presaleSwitch) {
            this.presaleSwitch = presaleSwitch;
        }

        public WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPresale getDeliveryAfterPresale() {
            return deliveryAfterPresale;
        }

        public void setDeliveryAfterPresale(WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPresale deliveryAfterPresale) {
            this.deliveryAfterPresale = deliveryAfterPresale;
        }

        public WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPay getDeliveryAfterPay() {
            return deliveryAfterPay;
        }

        public void setDeliveryAfterPay(WeChatGetcategoryproductruleRespPresaleRuleDeliveryAfterPay deliveryAfterPay) {
            this.deliveryAfterPay = deliveryAfterPay;
        }

        public String getProductPriceThreshold() {
            return productPriceThreshold;
        }

        public void setProductPriceThreshold(String productPriceThreshold) {
            this.productPriceThreshold = productPriceThreshold;
        }
    }

    class WeChatGetcategoryproductruleRespBrandInfo {
        /**
         * 品牌ID
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 品牌中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌英文名
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 当前类目是否为定向类目时，品牌是否在当前类目品牌池内
         */
        @JsonProperty("is_in_category_brand_pool")
        private Boolean isInCategoryBrandPool;
        /**
         * 店铺是否具备该品牌资质
         */
        @JsonProperty("is_brand_authorized")
        private Boolean isBrandAuthorized;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public Boolean getIsInCategoryBrandPool() {
            return isInCategoryBrandPool;
        }

        public void setIsInCategoryBrandPool(Boolean isInCategoryBrandPool) {
            this.isInCategoryBrandPool = isInCategoryBrandPool;
        }

        public Boolean getIsBrandAuthorized() {
            return isBrandAuthorized;
        }

        public void setIsBrandAuthorized(Boolean isBrandAuthorized) {
            this.isBrandAuthorized = isBrandAuthorized;
        }
    }

    class WeChatGetcategoryproductruleRespRestrictedBrandList {
        /**
         * 品牌ID
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 品牌中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌英文名
         */
        @JsonProperty("en_name")
        private String enName;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }
    }

    class WeChatGetcategoryproductruleResp extends WeChatBaseResp {
        /**
         * 类目信息
         */
        @JsonProperty("info")
        private WeChatGetcategoryproductruleRespInfo info;
        /**
         * 产品属性
         */
        @JsonProperty("product_attr_list")
        private List<WeChatGetcategoryproductruleRespProductAttrList> productAttrList;
        /**
         * 销售属性
         */
        @JsonProperty("sale_attr_list")
        private List<WeChatGetcategoryproductruleRespSaleAttrList> saleAttrList;
        /**
         * 资质信息
         */
        @JsonProperty("product_qua_list")
        private List<WeChatGetcategoryproductruleRespProductQuaList> productQuaList;
        /**
         * 价格下限，单位分，商品售价不可低于此价格
         */
        @JsonProperty("floor_price")
        private Integer floorPrice;
        /**
         * 尺码表
         */
        @JsonProperty("size_chart")
        private WeChatGetcategoryproductruleRespSizeChart sizeChart;
        /**
         * 商品编辑要求
         */
        @JsonProperty("product_requirement")
        private WeChatGetcategoryproductruleRespProductRequirement productRequirement;
        /**
         * 额外服务，对应 添加商品 extra_service里的参数
         */
        @JsonProperty("extra_service_list")
        private List<WeChatGetcategoryproductruleRespExtraServiceList> extraServiceList;
        /**
         * 是否必填sku条形码
         */
        @JsonProperty("is_need_bar_code")
        private Boolean isNeedBarCode;
        /**
         * 预售规则
         */
        @JsonProperty("presale_rule")
        private WeChatGetcategoryproductruleRespPresaleRule presaleRule;
        /**
         * 品牌信息，传入brand_id时会返回
         */
        @JsonProperty("brand_info")
        private WeChatGetcategoryproductruleRespBrandInfo brandInfo;
        /**
         * 当前类目是否为定向类目
         */
        @JsonProperty("is_directed_category")
        private Boolean isDirectedCategory;
        /**
         * 类目可售品牌范围
         */
        @JsonProperty("restricted_brand_list")
        private List<WeChatGetcategoryproductruleRespRestrictedBrandList> restrictedBrandList;

        public WeChatGetcategoryproductruleRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetcategoryproductruleRespInfo info) {
            this.info = info;
        }

        public List<WeChatGetcategoryproductruleRespProductAttrList> getProductAttrList() {
            return productAttrList;
        }

        public void setProductAttrList(List<WeChatGetcategoryproductruleRespProductAttrList> productAttrList) {
            this.productAttrList = productAttrList;
        }

        public List<WeChatGetcategoryproductruleRespSaleAttrList> getSaleAttrList() {
            return saleAttrList;
        }

        public void setSaleAttrList(List<WeChatGetcategoryproductruleRespSaleAttrList> saleAttrList) {
            this.saleAttrList = saleAttrList;
        }

        public List<WeChatGetcategoryproductruleRespProductQuaList> getProductQuaList() {
            return productQuaList;
        }

        public void setProductQuaList(List<WeChatGetcategoryproductruleRespProductQuaList> productQuaList) {
            this.productQuaList = productQuaList;
        }

        public Integer getFloorPrice() {
            return floorPrice;
        }

        public void setFloorPrice(Integer floorPrice) {
            this.floorPrice = floorPrice;
        }

        public WeChatGetcategoryproductruleRespSizeChart getSizeChart() {
            return sizeChart;
        }

        public void setSizeChart(WeChatGetcategoryproductruleRespSizeChart sizeChart) {
            this.sizeChart = sizeChart;
        }

        public WeChatGetcategoryproductruleRespProductRequirement getProductRequirement() {
            return productRequirement;
        }

        public void setProductRequirement(WeChatGetcategoryproductruleRespProductRequirement productRequirement) {
            this.productRequirement = productRequirement;
        }

        public List<WeChatGetcategoryproductruleRespExtraServiceList> getExtraServiceList() {
            return extraServiceList;
        }

        public void setExtraServiceList(List<WeChatGetcategoryproductruleRespExtraServiceList> extraServiceList) {
            this.extraServiceList = extraServiceList;
        }

        public Boolean getIsNeedBarCode() {
            return isNeedBarCode;
        }

        public void setIsNeedBarCode(Boolean isNeedBarCode) {
            this.isNeedBarCode = isNeedBarCode;
        }

        public WeChatGetcategoryproductruleRespPresaleRule getPresaleRule() {
            return presaleRule;
        }

        public void setPresaleRule(WeChatGetcategoryproductruleRespPresaleRule presaleRule) {
            this.presaleRule = presaleRule;
        }

        public WeChatGetcategoryproductruleRespBrandInfo getBrandInfo() {
            return brandInfo;
        }

        public void setBrandInfo(WeChatGetcategoryproductruleRespBrandInfo brandInfo) {
            this.brandInfo = brandInfo;
        }

        public Boolean getIsDirectedCategory() {
            return isDirectedCategory;
        }

        public void setIsDirectedCategory(Boolean isDirectedCategory) {
            this.isDirectedCategory = isDirectedCategory;
        }

        public List<WeChatGetcategoryproductruleRespRestrictedBrandList> getRestrictedBrandList() {
            return restrictedBrandList;
        }

        public void setRestrictedBrandList(List<WeChatGetcategoryproductruleRespRestrictedBrandList> restrictedBrandList) {
            this.restrictedBrandList = restrictedBrandList;
        }
    }
}
