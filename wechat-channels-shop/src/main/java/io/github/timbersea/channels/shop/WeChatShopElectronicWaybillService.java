package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 电子面单接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopElectronicWaybillService {

    /**
     * 获取面单标准模板
     * 接口英文名：ewaybill_get_template_config
     * 可通过该接口获取面单标准模板 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/config")
    WeChatEwaybillGetTemplateConfigResp ewaybillGetTemplateConfig();

    /**
     * 新增面单模板
     * 接口英文名：ewaybill_createtemplate
     * 可通过该接口新增面单模板 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/create")
    WeChatEwaybillCreatetemplateResp ewaybillCreatetemplate(
            @Body WeChatEwaybillCreatetemplateReq req);

    /**
     * 删除面单模版
     * 接口英文名：ewaybill_deltemplate
     * 可通过该接口删除面单模板 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/delete")
    WeChatEwaybillDeltemplateResp ewaybillDeltemplate(
            @Body WeChatEwaybillDeltemplateReq req);

    /**
     * 更新面单模版
     * 接口英文名：ewaybill_updatetemplate
     * 可通过该接口更新面单模板 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/update")
    WeChatEwaybillUpdatetemplateResp ewaybillUpdatetemplate(
            @Body WeChatEwaybillUpdatetemplateReq req);

    /**
     * 获取面单模板信息
     * 接口英文名：ewaybill_gettemplate
     * 可通过该接口获取面单模板信息 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/get")
    WeChatEwaybillGettemplateResp ewaybillGettemplate(
            @Body WeChatEwaybillGettemplateReq req);

    /**
     * 根据模板ID获取面单模板信息
     * 接口英文名：ewaybill_gettemplatebyid
     * 可通过该接囗根据模板id获取面单模板信息 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/template/getbyid")
    WeChatEwaybillGettemplatebyidResp ewaybillGettemplatebyid(
            @Body WeChatEwaybillGettemplatebyidReq req);

    /**
     * 查询开通的电子面单网点/账号信息
     * 接口英文名：ewaybill_getacct
     * 可通过该接口查询商家已经开通的网点账号信息，面单账号信息，包括面单账号的状态，库存等等 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/account/get")
    WeChatEwaybillGetacctResp ewaybillGetacct(
            @Body WeChatEwaybillGetacctReq req);

    /**
     * 查询开通的快递公司列表
     * 接口英文名：ewaybill_getdeliverylist
     * 可通过该接口查询商家开通的快递公司列表 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/delivery/get")
    WeChatEwaybillGetdeliverylistResp ewaybillGetdeliverylist(
            @Body WeChatEwaybillGetdeliverylistReq req);

    /**
     * 电子面单预取号
     * 接口英文名：ewaybill_precreateorder
     * 可通过该接口校验电子面单取号接口的参数，并获取全局唯一的ewaybill_order_id用于真正取号的接口 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/precreate")
    WeChatEwaybillPrecreateorderResp ewaybillPrecreateorder(
            @Body WeChatEwaybillPrecreateorderReq req);

    /**
     * 电子面单取号
     * 接口英文名：ewaybill_createorder
     * 可通过该接口发起电子面单取号。 相关文档：<a href="https://store.weixin.qq.com/chengzhang/webdoc/wiki/540/8928bda6d81898f4/growth_center_manual_for_store">微信小店「电子面单操作」使用指南</a>
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/create")
    WeChatEwaybillCreateorderResp ewaybillCreateorder(
            @Body WeChatEwaybillCreateorderReq req);

    /**
     * 电子面单子件追加
     * 接口英文名：ewaybill_addsuborder
     * 通过该接口可以对已经取号的电子面单追加子件，目前支持子母单的快递公司有：顺丰速运(SF)、德邦快递(DBKD)、京东快递(JD)、顺心捷达(SXJD)、韵达快运（YDKY）、安能物流(ANEKY) 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/addsuborder")
    WeChatEwaybillAddsuborderResp ewaybillAddsuborder();

    /**
     * 电子面单取消下单
     * 接口英文名：ewaybill_cancelorder
     * 可通过该接口取消已取号的电子面单 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/cancel")
    WeChatEwaybillCancelorderResp ewaybillCancelorder(
            @Body WeChatEwaybillCancelorderReq req);

    /**
     * 查询面单详情
     * 接口英文名：ewaybill_getorder
     * 可通过该接口查询电子面单详情。 相关事件通知：[物流轨迹推送通知](/doc/store/shop/notify/merchant_callback/ewaybill_push_path) 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/get")
    WeChatEwaybillGetorderResp ewaybillGetorder(
            @Body WeChatEwaybillGetorderReq req);

    /**
     * 获取打印报文
     * 接口英文名：get_print_content_supplier
     * 该接口用于通过商家电子面单获取打印报文。 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/print/get")
    WeChatGetPrintContentSupplierResp getPrintContentSupplier(
            @Body WeChatGetPrintContentSupplierReq req);

    /**
     * 打印成功通知
     * 接口英文名：ewaybill_printorder
     * 商家电子面单调用打印组件成功出单后，通知平台出单结果。 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/print")
    WeChatEwaybillPrintorderResp ewaybillPrintorder(
            @Body WeChatEwaybillPrintorderReq req);

    /**
     * 批量打印通知
     * 接口英文名：ewaybill_batchprintorder
     * 商家电子面单调用打印组件成功出单后，批量通知平台出单结果 相关文档：
     */
    @POST("channels/ec/logistics/ewaybill/biz/order/batchprint")
    WeChatEwaybillBatchprintorderResp ewaybillBatchprintorder(
            @Body WeChatEwaybillBatchprintorderReq req);

    /**
     * 查询电子面单使用的物流服务
     * 接口英文名：getserviceresult
     * 查询电子面单使用的物流服务及其服务结果
     */
    @POST("channels/ec/logistics/ewaybill/service/get")
    WeChatGetserviceresultResp getserviceresult(
            @Body WeChatGetserviceresultReq req);

    /**
     * 修改当面激活服务核验码
     * 接口英文名：ewaybill_update_collection_info
     * 在快递派送之前，调用本接口请求快递公司更新运单的当面激活核验信息，例如SN码、IMEI码。
     */
    @POST("channels/ec/logistics/ewaybill/collection/update")
    WeChatEwaybillUpdateCollectionInfoResp ewaybillUpdateCollectionInfo(
            @Body WeChatEwaybillUpdateCollectionInfoReq req);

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

    class WeChatEwaybillGetTemplateConfigRespConfigCustomConfig {
        /**
         * 自定义区域宽度，（单位px, 10px = 1毫米）
         */
        @JsonProperty("width")
        private Integer width;
        /**
         * 自定义区域高度，（单位px, 10px = 1毫米）
         */
        @JsonProperty("height")
        private Integer height;
        /**
         * 自定义区域到顶部距离，（单位px, 10px = 1毫米）
         */
        @JsonProperty("top")
        private Integer top;
        /**
         * 自定义区域到左边距离，（单位px, 10px = 1毫米）
         */
        @JsonProperty("left")
        private Integer left;

        public Integer getWidth() {
            return width;
        }

        public void setWidth(Integer width) {
            this.width = width;
        }

        public Integer getHeight() {
            return height;
        }

        public void setHeight(Integer height) {
            this.height = height;
        }

        public Integer getTop() {
            return top;
        }

        public void setTop(Integer top) {
            this.top = top;
        }

        public Integer getLeft() {
            return left;
        }

        public void setLeft(Integer left) {
            this.left = left;
        }
    }

    class WeChatEwaybillGetTemplateConfigRespConfig {
        /**
         * 模板类型 默认填 "single"
         */
        @JsonProperty("type")
        private String type;
        /**
         * 模板描述 默认填 "一联单标准模板"
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 面单宽度，（单位毫米）
         */
        @JsonProperty("width")
        private Integer width;
        /**
         * 面单高度，（单位毫米）
         */
        @JsonProperty("height")
        private Integer height;
        /**
         * 标准模板
         */
        @JsonProperty("url")
        private String url;
        /**
         * 自定义模板配置
         */
        @JsonProperty("custom_config")
        private WeChatEwaybillGetTemplateConfigRespConfigCustomConfig customConfig;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Integer getWidth() {
            return width;
        }

        public void setWidth(Integer width) {
            this.width = width;
        }

        public Integer getHeight() {
            return height;
        }

        public void setHeight(Integer height) {
            this.height = height;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public WeChatEwaybillGetTemplateConfigRespConfigCustomConfig getCustomConfig() {
            return customConfig;
        }

        public void setCustomConfig(WeChatEwaybillGetTemplateConfigRespConfigCustomConfig customConfig) {
            this.customConfig = customConfig;
        }
    }

    class WeChatEwaybillGetTemplateConfigResp extends WeChatBaseResp {
        /**
         * 所有快递公司模板信息汇总，delivery_id为快递公司id，templat
         * e_type为模版类型
         */
        @JsonProperty("config")
        private WeChatEwaybillGetTemplateConfigRespConfig config;

        public WeChatEwaybillGetTemplateConfigRespConfig getConfig() {
            return config;
        }

        public void setConfig(WeChatEwaybillGetTemplateConfigRespConfig config) {
            this.config = config;
        }
    }

    class WeChatEwaybillCreatetemplateReqInfoOptions {
        /**
         * 信息类型，填0-7，不得重复
         */
        @JsonProperty("option_id")
        private Integer optionId;
        /**
         * 打印字号，0 默认大小，1 加大
         */
        @JsonProperty("font_size")
        private Integer fontSize;
        /**
         * 字体是否加粗
         * 非必填
         */
        @JsonProperty("is_bold")
        private Boolean isBold;
        /**
         * 是否选用此信息
         * 非必填
         */
        @JsonProperty("is_open")
        private Boolean isOpen;

        public Integer getOptionId() {
            return optionId;
        }

        public void setOptionId(Integer optionId) {
            this.optionId = optionId;
        }

        public Integer getFontSize() {
            return fontSize;
        }

        public void setFontSize(Integer fontSize) {
            this.fontSize = fontSize;
        }

        public Boolean getIsBold() {
            return isBold;
        }

        public void setIsBold(Boolean isBold) {
            this.isBold = isBold;
        }

        public Boolean getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Boolean isOpen) {
            this.isOpen = isOpen;
        }
    }

    class WeChatEwaybillCreatetemplateReqInfo {
        /**
         * 模板名, 同一快递公司下不可重复
         */
        @JsonProperty("template_name")
        private String templateName;
        /**
         * 模板描述 默认填 "一联单标准模板"
         * 非必填
         */
        @JsonProperty("template_desc")
        private String templateDesc;
        /**
         * 模板类型 默认填 "single"
         * 非必填
         */
        @JsonProperty("template_type")
        private String templateType;
        /**
         * 是否为该快递公司默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 模板信息选项，总数必须为8个，顺序按照数组序
         */
        @JsonProperty("options")
        private List<WeChatEwaybillCreatetemplateReqInfoOptions> options;

        public String getTemplateName() {
            return templateName;
        }

        public void setTemplateName(String templateName) {
            this.templateName = templateName;
        }

        public String getTemplateDesc() {
            return templateDesc;
        }

        public void setTemplateDesc(String templateDesc) {
            this.templateDesc = templateDesc;
        }

        public String getTemplateType() {
            return templateType;
        }

        public void setTemplateType(String templateType) {
            this.templateType = templateType;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public List<WeChatEwaybillCreatetemplateReqInfoOptions> getOptions() {
            return options;
        }

        public void setOptions(List<WeChatEwaybillCreatetemplateReqInfoOptions> options) {
            this.options = options;
        }
    }

    class WeChatEwaybillCreatetemplateReq {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 模板信息
         */
        @JsonProperty("info")
        private WeChatEwaybillCreatetemplateReqInfo info;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public WeChatEwaybillCreatetemplateReqInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatEwaybillCreatetemplateReqInfo info) {
            this.info = info;
        }
    }

    class WeChatEwaybillCreatetemplateResp extends WeChatBaseResp {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 模板编码
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatEwaybillDeltemplateReq {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatEwaybillDeltemplateResp extends WeChatBaseResp {
    }

    class WeChatEwaybillUpdatetemplateReqInfoOptions {
        /**
         * 信息类型，填0-7, 不得重复
         */
        @JsonProperty("option_id")
        private Integer optionId;
        /**
         * 打印字号，0 默认大小，1 加大
         */
        @JsonProperty("font_size")
        private Integer fontSize;
        /**
         * 字体是否加粗
         * 非必填
         */
        @JsonProperty("is_bold")
        private Boolean isBold;
        /**
         * 是否选用此信息
         * 非必填
         */
        @JsonProperty("is_open")
        private Boolean isOpen;

        public Integer getOptionId() {
            return optionId;
        }

        public void setOptionId(Integer optionId) {
            this.optionId = optionId;
        }

        public Integer getFontSize() {
            return fontSize;
        }

        public void setFontSize(Integer fontSize) {
            this.fontSize = fontSize;
        }

        public Boolean getIsBold() {
            return isBold;
        }

        public void setIsBold(Boolean isBold) {
            this.isBold = isBold;
        }

        public Boolean getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Boolean isOpen) {
            this.isOpen = isOpen;
        }
    }

    class WeChatEwaybillUpdatetemplateReqInfo {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板名, 同一快递公司下不可重复
         */
        @JsonProperty("template_name")
        private String templateName;
        /**
         * 模板描述 默认填 "一联单标准模板"
         * 非必填
         */
        @JsonProperty("template_desc")
        private String templateDesc;
        /**
         * 模板类型 默认填 "single"
         * 非必填
         */
        @JsonProperty("template_type")
        private String templateType;
        /**
         * 模板信息选项，总数必须为8个，顺序按照数组序
         */
        @JsonProperty("options")
        private List<WeChatEwaybillUpdatetemplateReqInfoOptions> options;
        /**
         * 是否为该快递公司默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getTemplateName() {
            return templateName;
        }

        public void setTemplateName(String templateName) {
            this.templateName = templateName;
        }

        public String getTemplateDesc() {
            return templateDesc;
        }

        public void setTemplateDesc(String templateDesc) {
            this.templateDesc = templateDesc;
        }

        public String getTemplateType() {
            return templateType;
        }

        public void setTemplateType(String templateType) {
            this.templateType = templateType;
        }

        public List<WeChatEwaybillUpdatetemplateReqInfoOptions> getOptions() {
            return options;
        }

        public void setOptions(List<WeChatEwaybillUpdatetemplateReqInfoOptions> options) {
            this.options = options;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }
    }

    class WeChatEwaybillUpdatetemplateReq {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 模板信息
         */
        @JsonProperty("info")
        private WeChatEwaybillUpdatetemplateReqInfo info;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public WeChatEwaybillUpdatetemplateReqInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatEwaybillUpdatetemplateReqInfo info) {
            this.info = info;
        }
    }

    class WeChatEwaybillUpdatetemplateResp extends WeChatBaseResp {
    }

    class WeChatEwaybillGettemplateReq {
        /**
         * 快递公司编码
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }
    }

    class WeChatEwaybillGettemplateRespTotalTemplateTemplateListOptions {
        /**
         * 信息类型，填0-7
         */
        @JsonProperty("option_id")
        private Integer optionId;
        /**
         * 打印字号
         */
        @JsonProperty("font_size")
        private Integer fontSize;
        /**
         * 字体是否加粗
         */
        @JsonProperty("is_bold")
        private Boolean isBold;
        /**
         * 是否选用此信息
         */
        @JsonProperty("is_open")
        private Boolean isOpen;

        public Integer getOptionId() {
            return optionId;
        }

        public void setOptionId(Integer optionId) {
            this.optionId = optionId;
        }

        public Integer getFontSize() {
            return fontSize;
        }

        public void setFontSize(Integer fontSize) {
            this.fontSize = fontSize;
        }

        public Boolean getIsBold() {
            return isBold;
        }

        public void setIsBold(Boolean isBold) {
            this.isBold = isBold;
        }

        public Boolean getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Boolean isOpen) {
            this.isOpen = isOpen;
        }
    }

    class WeChatEwaybillGettemplateRespTotalTemplateTemplateList {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板名，同一快递公司下不可重复
         */
        @JsonProperty("template_name")
        private String templateName;
        /**
         * 模板描述 默认填 "一联单标准模板"
         */
        @JsonProperty("template_desc")
        private String templateDesc;
        /**
         * 模板类型 默认填 "single"
         */
        @JsonProperty("template_type")
        private String templateType;
        /**
         * 模板创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 模板更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 是否为该快递公司默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 模板信息选项，总数必须为8个，顺序按照数组序
         */
        @JsonProperty("options")
        private List<WeChatEwaybillGettemplateRespTotalTemplateTemplateListOptions> options;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getTemplateName() {
            return templateName;
        }

        public void setTemplateName(String templateName) {
            this.templateName = templateName;
        }

        public String getTemplateDesc() {
            return templateDesc;
        }

        public void setTemplateDesc(String templateDesc) {
            this.templateDesc = templateDesc;
        }

        public String getTemplateType() {
            return templateType;
        }

        public void setTemplateType(String templateType) {
            this.templateType = templateType;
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

        public List<WeChatEwaybillGettemplateRespTotalTemplateTemplateListOptions> getOptions() {
            return options;
        }

        public void setOptions(List<WeChatEwaybillGettemplateRespTotalTemplateTemplateListOptions> options) {
            this.options = options;
        }
    }

    class WeChatEwaybillGettemplateRespTotalTemplate {
        /**
         * 某个快递公司模板信息汇总
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 该快递公司的默认模板id
         */
        @JsonProperty("default_template_id")
        private String defaultTemplateId;
        /**
         * 模板信息列表
         */
        @JsonProperty("template_list")
        private List<WeChatEwaybillGettemplateRespTotalTemplateTemplateList> templateList;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getDefaultTemplateId() {
            return defaultTemplateId;
        }

        public void setDefaultTemplateId(String defaultTemplateId) {
            this.defaultTemplateId = defaultTemplateId;
        }

        public List<WeChatEwaybillGettemplateRespTotalTemplateTemplateList> getTemplateList() {
            return templateList;
        }

        public void setTemplateList(List<WeChatEwaybillGettemplateRespTotalTemplateTemplateList> templateList) {
            this.templateList = templateList;
        }
    }

    class WeChatEwaybillGettemplateResp extends WeChatBaseResp {
        /**
         * 所有快递公司模板信息汇总
         */
        @JsonProperty("total_template")
        private List<WeChatEwaybillGettemplateRespTotalTemplate> totalTemplate;

        public List<WeChatEwaybillGettemplateRespTotalTemplate> getTotalTemplate() {
            return totalTemplate;
        }

        public void setTotalTemplate(List<WeChatEwaybillGettemplateRespTotalTemplate> totalTemplate) {
            this.totalTemplate = totalTemplate;
        }
    }

    class WeChatEwaybillGettemplatebyidReq {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatEwaybillGettemplatebyidRespTemplateInfoOptions {
        /**
         * 信息类型，填0-7，枚举值详情请参考下文
         */
        @JsonProperty("option_id")
        private Integer optionId;
        /**
         * 打印字号
         */
        @JsonProperty("font_size")
        private Integer fontSize;
        /**
         * 字体是否加粗
         */
        @JsonProperty("is_bold")
        private Boolean isBold;
        /**
         * 是否选用此信息
         */
        @JsonProperty("is_open")
        private Boolean isOpen;

        public Integer getOptionId() {
            return optionId;
        }

        public void setOptionId(Integer optionId) {
            this.optionId = optionId;
        }

        public Integer getFontSize() {
            return fontSize;
        }

        public void setFontSize(Integer fontSize) {
            this.fontSize = fontSize;
        }

        public Boolean getIsBold() {
            return isBold;
        }

        public void setIsBold(Boolean isBold) {
            this.isBold = isBold;
        }

        public Boolean getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Boolean isOpen) {
            this.isOpen = isOpen;
        }
    }

    class WeChatEwaybillGettemplatebyidRespTemplateInfo {
        /**
         * 模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板名，同一快递公司下不可重复
         */
        @JsonProperty("template_name")
        private String templateName;
        /**
         * 模板描述 默认填 "一联单标准模板"
         */
        @JsonProperty("template_desc")
        private String templateDesc;
        /**
         * 模板类型 默认填 "single"
         */
        @JsonProperty("template_type")
        private String templateType;
        /**
         * 模板信息选项，总数必须为8个，顺序按照数组序
         */
        @JsonProperty("options")
        private List<WeChatEwaybillGettemplatebyidRespTemplateInfoOptions> options;
        /**
         * 是否为该快递公司默认模板
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 模板创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 模板更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getTemplateName() {
            return templateName;
        }

        public void setTemplateName(String templateName) {
            this.templateName = templateName;
        }

        public String getTemplateDesc() {
            return templateDesc;
        }

        public void setTemplateDesc(String templateDesc) {
            this.templateDesc = templateDesc;
        }

        public String getTemplateType() {
            return templateType;
        }

        public void setTemplateType(String templateType) {
            this.templateType = templateType;
        }

        public List<WeChatEwaybillGettemplatebyidRespTemplateInfoOptions> getOptions() {
            return options;
        }

        public void setOptions(List<WeChatEwaybillGettemplatebyidRespTemplateInfoOptions> options) {
            this.options = options;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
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
    }

    class WeChatEwaybillGettemplatebyidResp extends WeChatBaseResp {
        /**
         * 模板信息
         */
        @JsonProperty("template_info")
        private WeChatEwaybillGettemplatebyidRespTemplateInfo templateInfo;

        public WeChatEwaybillGettemplatebyidRespTemplateInfo getTemplateInfo() {
            return templateInfo;
        }

        public void setTemplateInfo(WeChatEwaybillGettemplatebyidRespTemplateInfo templateInfo) {
            this.templateInfo = templateInfo;
        }
    }

    class WeChatEwaybillGetacctReq {
        /**
         * 快递公司编码
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 是否需要查询库存
         */
        @JsonProperty("need_balance")
        private Boolean needBalance;
        /**
         * 状态过滤
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 分页起始位置，默认0
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 单次请求数量,当need_balance=true请注意设置合理的limit推荐
         * 值小于20，否则limit过大会导致接口超时无返回
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 物流账号编码：每绑定一个物流商网点/月结账号分配一个acct_id
         * 非必填
         */
        @JsonProperty("acct_id")
        private String acctId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Boolean getNeedBalance() {
            return needBalance;
        }

        public void setNeedBalance(Boolean needBalance) {
            this.needBalance = needBalance;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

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

        public String getAcctId() {
            return acctId;
        }

        public void setAcctId(String acctId) {
            this.acctId = acctId;
        }
    }

    class WeChatEwaybillGetacctRespAccountListSiteInfoAddress {
        /**
         * 城市编码
         */
        @JsonProperty("city_code")
        private String cityCode;
        /**
         * 城市名
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 国家编码
         */
        @JsonProperty("country_code")
        private String countryCode;
        /**
         * 详细地址
         */
        @JsonProperty("detail_address")
        private String detailAddress;
        /**
         * 区县编码
         */
        @JsonProperty("district_code")
        private String districtCode;
        /**
         * 区县名
         */
        @JsonProperty("district_name")
        private String districtName;
        /**
         * 省编码
         */
        @JsonProperty("province_code")
        private String provinceCode;
        /**
         * 省份名
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 街道编码
         */
        @JsonProperty("street_code")
        private String streetCode;
        /**
         * 街道名
         */
        @JsonProperty("street_name")
        private String streetName;

        public String getCityCode() {
            return cityCode;
        }

        public void setCityCode(String cityCode) {
            this.cityCode = cityCode;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getCountryCode() {
            return countryCode;
        }

        public void setCountryCode(String countryCode) {
            this.countryCode = countryCode;
        }

        public String getDetailAddress() {
            return detailAddress;
        }

        public void setDetailAddress(String detailAddress) {
            this.detailAddress = detailAddress;
        }

        public String getDistrictCode() {
            return districtCode;
        }

        public void setDistrictCode(String districtCode) {
            this.districtCode = districtCode;
        }

        public String getDistrictName() {
            return districtName;
        }

        public void setDistrictName(String districtName) {
            this.districtName = districtName;
        }

        public String getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getStreetCode() {
            return streetCode;
        }

        public void setStreetCode(String streetCode) {
            this.streetCode = streetCode;
        }

        public String getStreetName() {
            return streetName;
        }

        public void setStreetName(String streetName) {
            this.streetName = streetName;
        }
    }

    class WeChatEwaybillGetacctRespAccountListSiteInfoContact {
        /**
         * 移动电话
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 电话
         */
        @JsonProperty("phone")
        private String phone;

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }

    class WeChatEwaybillGetacctRespAccountListSiteInfo {
        /**
         * 快递公司编码
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 网点运营状态 1：正常 其他值则不正常
         */
        @JsonProperty("site_status")
        private Integer siteStatus;
        /**
         * 网点编码
         */
        @JsonProperty("site_code")
        private String siteCode;
        /**
         * 网点名字
         */
        @JsonProperty("site_name")
        private String siteName;
        /**
         * 地址信息
         */
        @JsonProperty("address")
        private WeChatEwaybillGetacctRespAccountListSiteInfoAddress address;
        /**
         * 联系信息
         */
        @JsonProperty("contact")
        private WeChatEwaybillGetacctRespAccountListSiteInfoContact contact;
        /**
         * 地址全名
         */
        @JsonProperty("site_fullname")
        private String siteFullname;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getSiteStatus() {
            return siteStatus;
        }

        public void setSiteStatus(Integer siteStatus) {
            this.siteStatus = siteStatus;
        }

        public String getSiteCode() {
            return siteCode;
        }

        public void setSiteCode(String siteCode) {
            this.siteCode = siteCode;
        }

        public String getSiteName() {
            return siteName;
        }

        public void setSiteName(String siteName) {
            this.siteName = siteName;
        }

        public WeChatEwaybillGetacctRespAccountListSiteInfoAddress getAddress() {
            return address;
        }

        public void setAddress(WeChatEwaybillGetacctRespAccountListSiteInfoAddress address) {
            this.address = address;
        }

        public WeChatEwaybillGetacctRespAccountListSiteInfoContact getContact() {
            return contact;
        }

        public void setContact(WeChatEwaybillGetacctRespAccountListSiteInfoContact contact) {
            this.contact = contact;
        }

        public String getSiteFullname() {
            return siteFullname;
        }

        public void setSiteFullname(String siteFullname) {
            this.siteFullname = siteFullname;
        }
    }

    class WeChatEwaybillGetacctRespAccountListShare {
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 网点编码
         */
        @JsonProperty("site_code")
        private String siteCode;
        /**
         * 网点名字
         */
        @JsonProperty("site_name")
        private String siteName;
        /**
         * 物流账号编码：每绑定一个物流商网点/月结账号分配一个acct_id
         */
        @JsonProperty("acct_id")
        private String acctId;
        /**
         * 发起共享方店铺名
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 共享id
         */
        @JsonProperty("share_id")
        private String shareId;
        /**
         * 面单主体ID：每个商家分配的唯一shop_id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 直营型 月结账号
         */
        @JsonProperty("monthly_card")
        private String monthlyCard;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getSiteCode() {
            return siteCode;
        }

        public void setSiteCode(String siteCode) {
            this.siteCode = siteCode;
        }

        public String getSiteName() {
            return siteName;
        }

        public void setSiteName(String siteName) {
            this.siteName = siteName;
        }

        public String getAcctId() {
            return acctId;
        }

        public void setAcctId(String acctId) {
            this.acctId = acctId;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getShareId() {
            return shareId;
        }

        public void setShareId(String shareId) {
            this.shareId = shareId;
        }

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public String getMonthlyCard() {
            return monthlyCard;
        }

        public void setMonthlyCard(String monthlyCard) {
            this.monthlyCard = monthlyCard;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatEwaybillGetacctRespAccountListSenderAddress {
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
         * 区县
         */
        @JsonProperty("county")
        private String county;
        /**
         * 街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
         */
        @JsonProperty("address")
        private String address;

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

    class WeChatEwaybillGetacctRespAccountList {
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 面单账号类型 0：普通账号 1：共享账号
         */
        @JsonProperty("acct_type")
        private Integer acctType;
        /**
         * 快递公司类型 1：加盟型 2：直营型
         */
        @JsonProperty("company_type")
        private Integer companyType;
        /**
         * 面单主体ID：每个商家分配的唯一shop_id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 物流账号编码：每绑定一个物流商网点/月结账号分配一个acct_id
         */
        @JsonProperty("acct_id")
        private String acctId;
        /**
         * 面单账号状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 面单余额
         */
        @JsonProperty("available")
        private Integer available;
        /**
         * 累积已取单
         */
        @JsonProperty("allocated")
        private Integer allocated;
        /**
         * 累积已回收
         */
        @JsonProperty("recycled")
        private Integer recycled;
        /**
         * 累计已取消
         */
        @JsonProperty("cancel")
        private Integer cancel;
        /**
         * 月结账号，company_type 为直营型时有效
         */
        @JsonProperty("monthly_card")
        private String monthlyCard;
        /**
         * 网点信息
         */
        @JsonProperty("site_info")
        private WeChatEwaybillGetacctRespAccountListSiteInfo siteInfo;
        /**
         * 共享账号发起方信息，acct_type 为共享账号时有效
         */
        @JsonProperty("share")
        private WeChatEwaybillGetacctRespAccountListShare share;
        /**
         * 绑定的发货地址信息
         */
        @JsonProperty("sender_address")
        private WeChatEwaybillGetacctRespAccountListSenderAddress senderAddress;
        /**
         * 查询库存的返回码，错误码取值参考接口错误码列表
         */
        @JsonProperty("balance_retcode")
        private Integer balanceRetcode;
        /**
         * 查询库存的返回信息
         */
        @JsonProperty("balance_retmsg")
        private String balanceRetmsg;
        /**
         * 查询库存失败，快递公司返回的详情
         */
        @JsonProperty("delivery_msg")
        private String deliveryMsg;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getAcctType() {
            return acctType;
        }

        public void setAcctType(Integer acctType) {
            this.acctType = acctType;
        }

        public Integer getCompanyType() {
            return companyType;
        }

        public void setCompanyType(Integer companyType) {
            this.companyType = companyType;
        }

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public String getAcctId() {
            return acctId;
        }

        public void setAcctId(String acctId) {
            this.acctId = acctId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getAvailable() {
            return available;
        }

        public void setAvailable(Integer available) {
            this.available = available;
        }

        public Integer getAllocated() {
            return allocated;
        }

        public void setAllocated(Integer allocated) {
            this.allocated = allocated;
        }

        public Integer getRecycled() {
            return recycled;
        }

        public void setRecycled(Integer recycled) {
            this.recycled = recycled;
        }

        public Integer getCancel() {
            return cancel;
        }

        public void setCancel(Integer cancel) {
            this.cancel = cancel;
        }

        public String getMonthlyCard() {
            return monthlyCard;
        }

        public void setMonthlyCard(String monthlyCard) {
            this.monthlyCard = monthlyCard;
        }

        public WeChatEwaybillGetacctRespAccountListSiteInfo getSiteInfo() {
            return siteInfo;
        }

        public void setSiteInfo(WeChatEwaybillGetacctRespAccountListSiteInfo siteInfo) {
            this.siteInfo = siteInfo;
        }

        public WeChatEwaybillGetacctRespAccountListShare getShare() {
            return share;
        }

        public void setShare(WeChatEwaybillGetacctRespAccountListShare share) {
            this.share = share;
        }

        public WeChatEwaybillGetacctRespAccountListSenderAddress getSenderAddress() {
            return senderAddress;
        }

        public void setSenderAddress(WeChatEwaybillGetacctRespAccountListSenderAddress senderAddress) {
            this.senderAddress = senderAddress;
        }

        public Integer getBalanceRetcode() {
            return balanceRetcode;
        }

        public void setBalanceRetcode(Integer balanceRetcode) {
            this.balanceRetcode = balanceRetcode;
        }

        public String getBalanceRetmsg() {
            return balanceRetmsg;
        }

        public void setBalanceRetmsg(String balanceRetmsg) {
            this.balanceRetmsg = balanceRetmsg;
        }

        public String getDeliveryMsg() {
            return deliveryMsg;
        }

        public void setDeliveryMsg(String deliveryMsg) {
            this.deliveryMsg = deliveryMsg;
        }
    }

    class WeChatEwaybillGetacctResp extends WeChatBaseResp {
        /**
         * 总条数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 账号列表
         */
        @JsonProperty("account_list")
        private List<WeChatEwaybillGetacctRespAccountList> accountList;

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public List<WeChatEwaybillGetacctRespAccountList> getAccountList() {
            return accountList;
        }

        public void setAccountList(List<WeChatEwaybillGetacctRespAccountList> accountList) {
            this.accountList = accountList;
        }
    }

    class WeChatEwaybillGetdeliverylistReq {
        /**
         * -
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 状态过滤, 不填则全选
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatEwaybillGetdeliverylistRespList {
        /**
         * 快递公司编码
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

    class WeChatEwaybillGetdeliverylistResp extends WeChatBaseResp {
        /**
         * 店铺id，全局唯一，一个店铺分配一个shop_id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 快递公司列表
         */
        @JsonProperty("list")
        private List<WeChatEwaybillGetdeliverylistRespList> list;

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public List<WeChatEwaybillGetdeliverylistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatEwaybillGetdeliverylistRespList> list) {
            this.list = list;
        }
    }

    class WeChatEwaybillPrecreateorderReqSender {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillPrecreateorderReqReceiver {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillPrecreateorderReqEcOrderListGoodsList {
        /**
         * 商品名
         */
        @JsonProperty("good_name")
        private String goodName;
        /**
         * 商品个数
         */
        @JsonProperty("good_count")
        private Integer goodCount;
        /**
         * 商品product_id
         * 非必填
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;

        public String getGoodName() {
            return goodName;
        }

        public void setGoodName(String goodName) {
            this.goodName = goodName;
        }

        public Integer getGoodCount() {
            return goodCount;
        }

        public void setGoodCount(Integer goodCount) {
            this.goodCount = goodCount;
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

    class WeChatEwaybillPrecreateorderReqEcOrderList {
        /**
         * 订单id
         */
        @JsonProperty("ec_order_id")
        private Integer ecOrderId;
        /**
         * 订单商品信息
         */
        @JsonProperty("goods_list")
        private List<WeChatEwaybillPrecreateorderReqEcOrderListGoodsList> goodsList;
        /**
         * 电子面单跨店铺取号的订单密文。平台自2025年12月1日起，调整
         * 跨店代打模式使用条件，详情
         * 非必填
         */
        @JsonProperty("ewaybill_order_code")
        private String ewaybillOrderCode;
        /**
         * 跨店铺取号的订单所属店铺appid
         * 非必填
         */
        @JsonProperty("ewaybill_order_appid")
        private String ewaybillOrderAppid;

        public Integer getEcOrderId() {
            return ecOrderId;
        }

        public void setEcOrderId(Integer ecOrderId) {
            this.ecOrderId = ecOrderId;
        }

        public List<WeChatEwaybillPrecreateorderReqEcOrderListGoodsList> getGoodsList() {
            return goodsList;
        }

        public void setGoodsList(List<WeChatEwaybillPrecreateorderReqEcOrderListGoodsList> goodsList) {
            this.goodsList = goodsList;
        }

        public String getEwaybillOrderCode() {
            return ewaybillOrderCode;
        }

        public void setEwaybillOrderCode(String ewaybillOrderCode) {
            this.ewaybillOrderCode = ewaybillOrderCode;
        }

        public String getEwaybillOrderAppid() {
            return ewaybillOrderAppid;
        }

        public void setEwaybillOrderAppid(String ewaybillOrderAppid) {
            this.ewaybillOrderAppid = ewaybillOrderAppid;
        }
    }

    class WeChatEwaybillPrecreateorderReq {
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 网点编码
         * 非必填
         */
        @JsonProperty("site_code")
        private String siteCode;
        /**
         * 物流账号客户编码：每绑定一个物流商网点/月结账号分配一个acc
         * t_id
         */
        @JsonProperty("ewaybill_acct_id")
        private String ewaybillAcctId;
        /**
         * 寄件人,传明文
         */
        @JsonProperty("sender")
        private WeChatEwaybillPrecreateorderReqSender sender;
        /**
         * 收件人,传小店订单内获取到的用户信息即可
         */
        @JsonProperty("receiver")
        private WeChatEwaybillPrecreateorderReqReceiver receiver;
        /**
         * 订单信息
         */
        @JsonProperty("ec_order_list")
        private List<WeChatEwaybillPrecreateorderReqEcOrderList> ecOrderList;
        /**
         * 备注
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 面单主体ID：每个供货商分配的唯一shop_id（从ewaybill_getacc
         * t接口获取）
         */
        @JsonProperty("shop_id")
        private String shopId;

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getSiteCode() {
            return siteCode;
        }

        public void setSiteCode(String siteCode) {
            this.siteCode = siteCode;
        }

        public String getEwaybillAcctId() {
            return ewaybillAcctId;
        }

        public void setEwaybillAcctId(String ewaybillAcctId) {
            this.ewaybillAcctId = ewaybillAcctId;
        }

        public WeChatEwaybillPrecreateorderReqSender getSender() {
            return sender;
        }

        public void setSender(WeChatEwaybillPrecreateorderReqSender sender) {
            this.sender = sender;
        }

        public WeChatEwaybillPrecreateorderReqReceiver getReceiver() {
            return receiver;
        }

        public void setReceiver(WeChatEwaybillPrecreateorderReqReceiver receiver) {
            this.receiver = receiver;
        }

        public List<WeChatEwaybillPrecreateorderReqEcOrderList> getEcOrderList() {
            return ecOrderList;
        }

        public void setEcOrderList(List<WeChatEwaybillPrecreateorderReqEcOrderList> ecOrderList) {
            this.ecOrderList = ecOrderList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }
    }

    class WeChatEwaybillPrecreateorderResp extends WeChatBaseResp {
        /**
         * 电子面单订单id，用于取号接口请求参数
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }
    }

    class WeChatEwaybillCreateorderReqSender {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道(收件人非必填)
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillCreateorderReqReceiver {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道(收件人非必填)
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillCreateorderReqEcOrderListGoodsListSnInfo {
        /**
         * 设备iemi1码
         * 非必填
         */
        @JsonProperty("imei1")
        private String imei1;
        /**
         * 设备imei2码
         * 非必填
         */
        @JsonProperty("imei2")
        private String imei2;
        /**
         * SN码信息
         * 非必填
         */
        @JsonProperty("sn_code")
        private String snCode;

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

        public String getSnCode() {
            return snCode;
        }

        public void setSnCode(String snCode) {
            this.snCode = snCode;
        }
    }

    class WeChatEwaybillCreateorderReqEcOrderListGoodsList {
        /**
         * 商品名
         */
        @JsonProperty("good_name")
        private String goodName;
        /**
         * 商品个数
         */
        @JsonProperty("good_count")
        private Integer goodCount;
        /**
         * 商品product_id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商家自定义spu_id
         * 非必填
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商家自定义sku_id
         * 非必填
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 商家自定义商品详情（若不传平台的商品id，则会展示该字段在面
         * 单商品区域）
         * 非必填
         */
        @JsonProperty("out_goods_info")
        private String outGoodsInfo;
        /**
         * 商家自定义的额外的商品信息，向快递公司透传,限制长度512
         * 非必填
         */
        @JsonProperty("goods_ext")
        private String goodsExt;
        /**
         * SN码信息
         * 非必填
         */
        @JsonProperty("sn_info")
        private WeChatEwaybillCreateorderReqEcOrderListGoodsListSnInfo snInfo;

        public String getGoodName() {
            return goodName;
        }

        public void setGoodName(String goodName) {
            this.goodName = goodName;
        }

        public Integer getGoodCount() {
            return goodCount;
        }

        public void setGoodCount(Integer goodCount) {
            this.goodCount = goodCount;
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

        public String getOutGoodsInfo() {
            return outGoodsInfo;
        }

        public void setOutGoodsInfo(String outGoodsInfo) {
            this.outGoodsInfo = outGoodsInfo;
        }

        public String getGoodsExt() {
            return goodsExt;
        }

        public void setGoodsExt(String goodsExt) {
            this.goodsExt = goodsExt;
        }

        public WeChatEwaybillCreateorderReqEcOrderListGoodsListSnInfo getSnInfo() {
            return snInfo;
        }

        public void setSnInfo(WeChatEwaybillCreateorderReqEcOrderListGoodsListSnInfo snInfo) {
            this.snInfo = snInfo;
        }
    }

    class WeChatEwaybillCreateorderReqEcOrderList {
        /**
         * 订单id
         */
        @JsonProperty("ec_order_id")
        private Integer ecOrderId;
        /**
         * 订单商品信息
         */
        @JsonProperty("goods_list")
        private List<WeChatEwaybillCreateorderReqEcOrderListGoodsList> goodsList;
        /**
         * 电子面单跨店铺取号的订单密钥。平台自2025年12月1日起，调整
         * 「跨店代打」模式使用条件，详情
         * 非必填
         */
        @JsonProperty("ewaybill_order_code")
        private String ewaybillOrderCode;
        /**
         * 跨店铺取号的订单所属店铺appid
         * 非必填
         */
        @JsonProperty("ewaybill_order_appid")
        private String ewaybillOrderAppid;

        public Integer getEcOrderId() {
            return ecOrderId;
        }

        public void setEcOrderId(Integer ecOrderId) {
            this.ecOrderId = ecOrderId;
        }

        public List<WeChatEwaybillCreateorderReqEcOrderListGoodsList> getGoodsList() {
            return goodsList;
        }

        public void setGoodsList(List<WeChatEwaybillCreateorderReqEcOrderListGoodsList> goodsList) {
            this.goodsList = goodsList;
        }

        public String getEwaybillOrderCode() {
            return ewaybillOrderCode;
        }

        public void setEwaybillOrderCode(String ewaybillOrderCode) {
            this.ewaybillOrderCode = ewaybillOrderCode;
        }

        public String getEwaybillOrderAppid() {
            return ewaybillOrderAppid;
        }

        public void setEwaybillOrderAppid(String ewaybillOrderAppid) {
            this.ewaybillOrderAppid = ewaybillOrderAppid;
        }
    }

    class WeChatEwaybillCreateorderReqReturnAddress {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道(收件人非必填)
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillCreateorderReqOrderVasList {
        /**
         * 增值服务类型，目前支持的增值服务
         */
        @JsonProperty("vas_type")
        private String vasType;
        /**
         * 增值服务值, 涉及金额单位一律为分
         * 非必填
         */
        @JsonProperty("vas_value")
        private String vasValue;

        public String getVasType() {
            return vasType;
        }

        public void setVasType(String vasType) {
            this.vasType = vasType;
        }

        public String getVasValue() {
            return vasValue;
        }

        public void setVasValue(String vasValue) {
            this.vasValue = vasValue;
        }
    }

    class WeChatEwaybillCreateorderReqExtInfo {
        /**
         * 0或不传则为月结账号的默认温层信息 1:普通/常温 5:鲜活 6:控
         * 温 7:冷藏 8:冷冻 9:深冷 使用条件：温层信息，京东专用
         * 非必填
         */
        @JsonProperty("temperature_range")
        private Integer temperatureRange;
        /**
         * 包裹总重量:单位 g 使用条件：包裹信息字段仅支持与与菜鸟互有
         * 信任协议商家使用
         * 非必填
         */
        @JsonProperty("package_weight_g")
        private Integer packageWeightG;
        /**
         * 包裹长度:单位 cm 使用条件：包裹信息字段仅支持与与菜鸟互有
         * 信任协议商家使用
         * 非必填
         */
        @JsonProperty("package_space_x")
        private Integer packageSpaceX;
        /**
         * 包裹宽度:单位 cm 使用条件：包裹信息字段仅支持与与菜鸟互有
         * 信任协议商家使用
         * 非必填
         */
        @JsonProperty("package_space_y")
        private Integer packageSpaceY;
        /**
         * 包裹高度:单位 cm 使用条件：包裹信息字段仅支持与与菜鸟互有
         * 信任协议商家使用
         * 非必填
         */
        @JsonProperty("package_space_z")
        private Integer packageSpaceZ;
        /**
         * 包裹体积:单位 cm3 使用条件：包裹信息字段仅支持与与菜鸟互有
         * 信任协议商家使用
         * 非必填
         */
        @JsonProperty("package_volume_ccm")
        private Integer packageVolumeCcm;

        public Integer getTemperatureRange() {
            return temperatureRange;
        }

        public void setTemperatureRange(Integer temperatureRange) {
            this.temperatureRange = temperatureRange;
        }

        public Integer getPackageWeightG() {
            return packageWeightG;
        }

        public void setPackageWeightG(Integer packageWeightG) {
            this.packageWeightG = packageWeightG;
        }

        public Integer getPackageSpaceX() {
            return packageSpaceX;
        }

        public void setPackageSpaceX(Integer packageSpaceX) {
            this.packageSpaceX = packageSpaceX;
        }

        public Integer getPackageSpaceY() {
            return packageSpaceY;
        }

        public void setPackageSpaceY(Integer packageSpaceY) {
            this.packageSpaceY = packageSpaceY;
        }

        public Integer getPackageSpaceZ() {
            return packageSpaceZ;
        }

        public void setPackageSpaceZ(Integer packageSpaceZ) {
            this.packageSpaceZ = packageSpaceZ;
        }

        public Integer getPackageVolumeCcm() {
            return packageVolumeCcm;
        }

        public void setPackageVolumeCcm(Integer packageVolumeCcm) {
            this.packageVolumeCcm = packageVolumeCcm;
        }
    }

    class WeChatEwaybillCreateorderReqDeliveryInfoSubpackageList {
        /**
         * 商品重量，单位克
         * 非必填
         */
        @JsonProperty("weight_g")
        private Integer weightG;
        /**
         * 商品长度，单位厘米
         * 非必填
         */
        @JsonProperty("space_x")
        private Integer spaceX;
        /**
         * 商品宽度，单位厘米
         * 非必填
         */
        @JsonProperty("space_y")
        private Integer spaceY;
        /**
         * 商品高度，单位厘米
         * 非必填
         */
        @JsonProperty("space_z")
        private Integer spaceZ;
        /**
         * 包裹编号
         * 非必填
         */
        @JsonProperty("package_no")
        private String packageNo;

        public Integer getWeightG() {
            return weightG;
        }

        public void setWeightG(Integer weightG) {
            this.weightG = weightG;
        }

        public Integer getSpaceX() {
            return spaceX;
        }

        public void setSpaceX(Integer spaceX) {
            this.spaceX = spaceX;
        }

        public Integer getSpaceY() {
            return spaceY;
        }

        public void setSpaceY(Integer spaceY) {
            this.spaceY = spaceY;
        }

        public Integer getSpaceZ() {
            return spaceZ;
        }

        public void setSpaceZ(Integer spaceZ) {
            this.spaceZ = spaceZ;
        }

        public String getPackageNo() {
            return packageNo;
        }

        public void setPackageNo(String packageNo) {
            this.packageNo = packageNo;
        }
    }

    class WeChatEwaybillCreateorderReqDeliveryInfo {
        /**
         * 发货方式，0:仓库发货，1：门店预约发货 门店发货说明：delive
         * ry_type不传默认的发货方式是仓库发货，取件地址和取件联系人
         * 商家是和快递公司线下签约商定的地址；门店预约发货的取件地址
         * 以sender字段传入的地址为准
         * 非必填
         */
        @JsonProperty("delivery_type")
        private Integer deliveryType;
        /**
         * 预约上门开始时间，秒级时间戳，delivery_type=1时必填
         * 非必填
         */
        @JsonProperty("collected_time_begin")
        private Integer collectedTimeBegin;
        /**
         * 预约上门结束时间，秒级时间戳，delivery_type=1时必填
         * 非必填
         */
        @JsonProperty("collected_time_end")
        private Integer collectedTimeEnd;
        /**
         * 子母件包裹的数量,要求 2 =2则生成子母件
         * 非必填
         */
        @JsonProperty("package_quantity")
        private Integer packageQuantity;
        /**
         * 包裹的体积和重量信息，顺丰支持该字段
         * 非必填
         */
        @JsonProperty("subpackage_list")
        private List<WeChatEwaybillCreateorderReqDeliveryInfoSubpackageList> subpackageList;

        public Integer getDeliveryType() {
            return deliveryType;
        }

        public void setDeliveryType(Integer deliveryType) {
            this.deliveryType = deliveryType;
        }

        public Integer getCollectedTimeBegin() {
            return collectedTimeBegin;
        }

        public void setCollectedTimeBegin(Integer collectedTimeBegin) {
            this.collectedTimeBegin = collectedTimeBegin;
        }

        public Integer getCollectedTimeEnd() {
            return collectedTimeEnd;
        }

        public void setCollectedTimeEnd(Integer collectedTimeEnd) {
            this.collectedTimeEnd = collectedTimeEnd;
        }

        public Integer getPackageQuantity() {
            return packageQuantity;
        }

        public void setPackageQuantity(Integer packageQuantity) {
            this.packageQuantity = packageQuantity;
        }

        public List<WeChatEwaybillCreateorderReqDeliveryInfoSubpackageList> getSubpackageList() {
            return subpackageList;
        }

        public void setSubpackageList(List<WeChatEwaybillCreateorderReqDeliveryInfoSubpackageList> subpackageList) {
            this.subpackageList = subpackageList;
        }
    }

    class WeChatEwaybillCreateorderReq {
        /**
         * 电子面单订单id，全局唯一id（从预取号接口获取或者自定义）,
         * 注意该字段类型用String传递，但是数据内容要求是Uint64
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递公司id，可通过获取快递公司列表查询
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 网点编码
         * 非必填
         */
        @JsonProperty("site_code")
        private String siteCode;
        /**
         * 物流账号编码：每绑定一个物流商网点/月结账号分配一个acct_id
         * （从ewaybill_getacct接口获取）
         */
        @JsonProperty("ewaybill_acct_id")
        private String ewaybillAcctId;
        /**
         * 寄件人，传明文
         */
        @JsonProperty("sender")
        private WeChatEwaybillCreateorderReqSender sender;
        /**
         * 收件人,传小店订单内的用户收件人的信息文本即可。注：此字段
         * 只做非空参数校验，实际使用的收件人地址是小店订单内的用户地
         * 址，若收件人地址有误，可以联系用户修改订单收件地址或者调用
         * 修改地址接口
         */
        @JsonProperty("receiver")
        private WeChatEwaybillCreateorderReqReceiver receiver;
        /**
         * 订单信息 合并寄件的订单需要保证商品订单内address_info.hash
         * _code 一致，避免因为寄件人信息不一致导致订单配送错误
         */
        @JsonProperty("ec_order_list")
        private List<WeChatEwaybillCreateorderReqEcOrderList> ecOrderList;
        /**
         * 备注
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 面单主体ID：每个商家分配的唯一shop_id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 退货地址
         * 非必填
         */
        @JsonProperty("return_address")
        private WeChatEwaybillCreateorderReqReturnAddress returnAddress;
        /**
         * 如果需要获取打印报文，则填该字段。回包返回print_info。 如
         * 无需使用后台模板，可直接传递template_type做为默认模板， 如
         * ‘single’
         * 非必填
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 支持的类型，陆续更新中，枚举值默认为1，加盟型可以不填
         * 非必填
         */
        @JsonProperty("order_type")
        private Integer orderType;
        /**
         * 保价等增值服务
         * 非必填
         */
        @JsonProperty("order_vas_list")
        private List<WeChatEwaybillCreateorderReqOrderVasList> orderVasList;
        /**
         * 温层等补充字段
         * 非必填
         */
        @JsonProperty("ext_info")
        private WeChatEwaybillCreateorderReqExtInfo extInfo;
        /**
         * 预约上门取件、子母件等发货信息字段
         * 非必填
         */
        @JsonProperty("delivery_info")
        private WeChatEwaybillCreateorderReqDeliveryInfo deliveryInfo;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getSiteCode() {
            return siteCode;
        }

        public void setSiteCode(String siteCode) {
            this.siteCode = siteCode;
        }

        public String getEwaybillAcctId() {
            return ewaybillAcctId;
        }

        public void setEwaybillAcctId(String ewaybillAcctId) {
            this.ewaybillAcctId = ewaybillAcctId;
        }

        public WeChatEwaybillCreateorderReqSender getSender() {
            return sender;
        }

        public void setSender(WeChatEwaybillCreateorderReqSender sender) {
            this.sender = sender;
        }

        public WeChatEwaybillCreateorderReqReceiver getReceiver() {
            return receiver;
        }

        public void setReceiver(WeChatEwaybillCreateorderReqReceiver receiver) {
            this.receiver = receiver;
        }

        public List<WeChatEwaybillCreateorderReqEcOrderList> getEcOrderList() {
            return ecOrderList;
        }

        public void setEcOrderList(List<WeChatEwaybillCreateorderReqEcOrderList> ecOrderList) {
            this.ecOrderList = ecOrderList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public WeChatEwaybillCreateorderReqReturnAddress getReturnAddress() {
            return returnAddress;
        }

        public void setReturnAddress(WeChatEwaybillCreateorderReqReturnAddress returnAddress) {
            this.returnAddress = returnAddress;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public Integer getOrderType() {
            return orderType;
        }

        public void setOrderType(Integer orderType) {
            this.orderType = orderType;
        }

        public List<WeChatEwaybillCreateorderReqOrderVasList> getOrderVasList() {
            return orderVasList;
        }

        public void setOrderVasList(List<WeChatEwaybillCreateorderReqOrderVasList> orderVasList) {
            this.orderVasList = orderVasList;
        }

        public WeChatEwaybillCreateorderReqExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatEwaybillCreateorderReqExtInfo extInfo) {
            this.extInfo = extInfo;
        }

        public WeChatEwaybillCreateorderReqDeliveryInfo getDeliveryInfo() {
            return deliveryInfo;
        }

        public void setDeliveryInfo(WeChatEwaybillCreateorderReqDeliveryInfo deliveryInfo) {
            this.deliveryInfo = deliveryInfo;
        }
    }

    class WeChatEwaybillCreateorderRespWaybillIdList {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递单号类型，1：母单号，2：子单号
         */
        @JsonProperty("waybill_type")
        private Integer waybillType;
        /**
         * 单号创建时间，秒级时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public Integer getWaybillType() {
            return waybillType;
        }

        public void setWaybillType(Integer waybillType) {
            this.waybillType = waybillType;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfoGoodsList {
        /**
         * 商品名
         */
        @JsonProperty("good_name")
        private String goodName;
        /**
         * 商品个数
         */
        @JsonProperty("good_count")
        private Integer goodCount;
        /**
         * 商品product_id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商家自定义spu_id
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 商家自定义sku_id
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 商家自定义商品详情（如果不传平台的商品id的话，会展示该字段
         * 在面单商品区域）
         */
        @JsonProperty("out_goods_info")
        private String outGoodsInfo;
        /**
         * 商家自定义的额外的商品信息，向快递公司透传,限制长度512
         */
        @JsonProperty("goods_ext")
        private String goodsExt;

        public String getGoodName() {
            return goodName;
        }

        public void setGoodName(String goodName) {
            this.goodName = goodName;
        }

        public Integer getGoodCount() {
            return goodCount;
        }

        public void setGoodCount(Integer goodCount) {
            this.goodCount = goodCount;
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

        public String getOutGoodsInfo() {
            return outGoodsInfo;
        }

        public void setOutGoodsInfo(String outGoodsInfo) {
            this.outGoodsInfo = outGoodsInfo;
        }

        public String getGoodsExt() {
            return goodsExt;
        }

        public void setGoodsExt(String goodsExt) {
            this.goodsExt = goodsExt;
        }
    }

    class WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfo {
        /**
         * 订单id
         */
        @JsonProperty("ec_order_id")
        private Integer ecOrderId;
        /**
         * 订单商品信息
         */
        @JsonProperty("goods_list")
        private List<WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfoGoodsList> goodsList;
        /**
         * 电子面单跨店铺取号的订单密文
         */
        @JsonProperty("ewaybill_order_code")
        private String ewaybillOrderCode;
        /**
         * 跨店铺取号的订单所属店铺appid
         */
        @JsonProperty("ewaybill_order_appid")
        private String ewaybillOrderAppid;

        public Integer getEcOrderId() {
            return ecOrderId;
        }

        public void setEcOrderId(Integer ecOrderId) {
            this.ecOrderId = ecOrderId;
        }

        public List<WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfoGoodsList> getGoodsList() {
            return goodsList;
        }

        public void setGoodsList(List<WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfoGoodsList> goodsList) {
            this.goodsList = goodsList;
        }

        public String getEwaybillOrderCode() {
            return ewaybillOrderCode;
        }

        public void setEwaybillOrderCode(String ewaybillOrderCode) {
            this.ewaybillOrderCode = ewaybillOrderCode;
        }

        public String getEwaybillOrderAppid() {
            return ewaybillOrderAppid;
        }

        public void setEwaybillOrderAppid(String ewaybillOrderAppid) {
            this.ewaybillOrderAppid = ewaybillOrderAppid;
        }
    }

    class WeChatEwaybillCreateorderRespOrderRiskInfo {
        /**
         * 疑似存在风险的订单目录
         */
        @JsonProperty("risk_ec_order_info")
        private WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfo riskEcOrderInfo;
        /**
         * 风险信息内容
         */
        @JsonProperty("risk_msg")
        private String riskMsg;

        public WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfo getRiskEcOrderInfo() {
            return riskEcOrderInfo;
        }

        public void setRiskEcOrderInfo(WeChatEwaybillCreateorderRespOrderRiskInfoRiskEcOrderInfo riskEcOrderInfo) {
            this.riskEcOrderInfo = riskEcOrderInfo;
        }

        public String getRiskMsg() {
            return riskMsg;
        }

        public void setRiskMsg(String riskMsg) {
            this.riskMsg = riskMsg;
        }
    }

    class WeChatEwaybillCreateorderRespConsolidationWaybillInfo {
        /**
         * 偏远中转集运B段运单的物流商id
         */
        @JsonProperty("b_segment_delivery_id")
        private String bSegmentDeliveryId;
        /**
         * 偏远中转集运B段运单的电子面单id
         */
        @JsonProperty("b_segment_ewaybill_order_id")
        private String bSegmentEwaybillOrderId;
        /**
         * 偏远中转集运B段运单的运单号
         */
        @JsonProperty("b_segment_waybill_id")
        private String bSegmentWaybillId;

        public String getBSegmentDeliveryId() {
            return bSegmentDeliveryId;
        }

        public void setBSegmentDeliveryId(String bSegmentDeliveryId) {
            this.bSegmentDeliveryId = bSegmentDeliveryId;
        }

        public String getBSegmentEwaybillOrderId() {
            return bSegmentEwaybillOrderId;
        }

        public void setBSegmentEwaybillOrderId(String bSegmentEwaybillOrderId) {
            this.bSegmentEwaybillOrderId = bSegmentEwaybillOrderId;
        }

        public String getBSegmentWaybillId() {
            return bSegmentWaybillId;
        }

        public void setBSegmentWaybillId(String bSegmentWaybillId) {
            this.bSegmentWaybillId = bSegmentWaybillId;
        }
    }

    class WeChatEwaybillCreateorderResp extends WeChatBaseResp {
        /**
         * 电子面单订单id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司错误码
         */
        @JsonProperty("delivery_error_msg")
        private String deliveryErrorMsg;
        /**
         * 如果请求参数填了template_id，则返回打印报文信息，可以传给
         * 打印组件打印面单。
         */
        @JsonProperty("print_info")
        private String printInfo;
        /**
         * 子母单号列表
         */
        @JsonProperty("waybill_id_list")
        private List<WeChatEwaybillCreateorderRespWaybillIdList> waybillIdList;
        /**
         * 商品订单存被判断疑似存在风险时返回
         */
        @JsonProperty("order_risk_info")
        private List<WeChatEwaybillCreateorderRespOrderRiskInfo> orderRiskInfo;
        /**
         * 偏远中转集运的补充物流信息，包含B段运单信息
         */
        @JsonProperty("consolidation_waybill_info")
        private List<WeChatEwaybillCreateorderRespConsolidationWaybillInfo> consolidationWaybillInfo;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public String getDeliveryErrorMsg() {
            return deliveryErrorMsg;
        }

        public void setDeliveryErrorMsg(String deliveryErrorMsg) {
            this.deliveryErrorMsg = deliveryErrorMsg;
        }

        public String getPrintInfo() {
            return printInfo;
        }

        public void setPrintInfo(String printInfo) {
            this.printInfo = printInfo;
        }

        public List<WeChatEwaybillCreateorderRespWaybillIdList> getWaybillIdList() {
            return waybillIdList;
        }

        public void setWaybillIdList(List<WeChatEwaybillCreateorderRespWaybillIdList> waybillIdList) {
            this.waybillIdList = waybillIdList;
        }

        public List<WeChatEwaybillCreateorderRespOrderRiskInfo> getOrderRiskInfo() {
            return orderRiskInfo;
        }

        public void setOrderRiskInfo(List<WeChatEwaybillCreateorderRespOrderRiskInfo> orderRiskInfo) {
            this.orderRiskInfo = orderRiskInfo;
        }

        public List<WeChatEwaybillCreateorderRespConsolidationWaybillInfo> getConsolidationWaybillInfo() {
            return consolidationWaybillInfo;
        }

        public void setConsolidationWaybillInfo(List<WeChatEwaybillCreateorderRespConsolidationWaybillInfo> consolidationWaybillInfo) {
            this.consolidationWaybillInfo = consolidationWaybillInfo;
        }
    }

    class WeChatEwaybillAddsuborderRespWaybillIdList {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递单号类型，1：母单号，2：子单号
         */
        @JsonProperty("waybill_type")
        private Integer waybillType;
        /**
         * 单号创建时间，秒级时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public Integer getWaybillType() {
            return waybillType;
        }

        public void setWaybillType(Integer waybillType) {
            this.waybillType = waybillType;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatEwaybillAddsuborderResp extends WeChatBaseResp {
        /**
         * 快递公司错误码
         */
        @JsonProperty("delivery_error_msg")
        private String deliveryErrorMsg;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 子母单号列表
         */
        @JsonProperty("waybill_id_list")
        private List<WeChatEwaybillAddsuborderRespWaybillIdList> waybillIdList;
        /**
         * 如果请求参数填了template_id，则返回打印报文信息，可以传给
         * 打印组件打印面单。
         */
        @JsonProperty("print_info")
        private String printInfo;
        /**
         * 电子面单订单id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;

        public String getDeliveryErrorMsg() {
            return deliveryErrorMsg;
        }

        public void setDeliveryErrorMsg(String deliveryErrorMsg) {
            this.deliveryErrorMsg = deliveryErrorMsg;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public List<WeChatEwaybillAddsuborderRespWaybillIdList> getWaybillIdList() {
            return waybillIdList;
        }

        public void setWaybillIdList(List<WeChatEwaybillAddsuborderRespWaybillIdList> waybillIdList) {
            this.waybillIdList = waybillIdList;
        }

        public String getPrintInfo() {
            return printInfo;
        }

        public void setPrintInfo(String printInfo) {
            this.printInfo = printInfo;
        }

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }
    }

    class WeChatEwaybillCancelorderReq {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }
    }

    class WeChatEwaybillCancelorderResp extends WeChatBaseResp {
        /**
         * 快递公司错误码
         */
        @JsonProperty("delivery_error_msg")
        private String deliveryErrorMsg;

        public String getDeliveryErrorMsg() {
            return deliveryErrorMsg;
        }

        public void setDeliveryErrorMsg(String deliveryErrorMsg) {
            this.deliveryErrorMsg = deliveryErrorMsg;
        }
    }

    class WeChatEwaybillGetorderReq {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoSender {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillGetorderRespOrderInfoReceiver {
        /**
         * 人名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 联系电话
         */
        @JsonProperty("mobile")
        private String mobile;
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
         * 街道
         */
        @JsonProperty("street")
        private String street;
        /**
         * 详细地址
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

        public String getCounty() {
            return county;
        }

        public void setCounty(String county) {
            this.county = county;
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

    class WeChatEwaybillGetorderRespOrderInfoEcOrderListGoodsList {
        /**
         * 商品名
         */
        @JsonProperty("good_name")
        private String goodName;
        /**
         * 商品个数
         */
        @JsonProperty("good_count")
        private Integer goodCount;
        /**
         * 商品product_id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;

        public String getGoodName() {
            return goodName;
        }

        public void setGoodName(String goodName) {
            this.goodName = goodName;
        }

        public Integer getGoodCount() {
            return goodCount;
        }

        public void setGoodCount(Integer goodCount) {
            this.goodCount = goodCount;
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

    class WeChatEwaybillGetorderRespOrderInfoEcOrderList {
        /**
         * 订单id
         */
        @JsonProperty("ec_order_id")
        private Integer ecOrderId;
        /**
         * 订单商品信息
         */
        @JsonProperty("goods_list")
        private List<WeChatEwaybillGetorderRespOrderInfoEcOrderListGoodsList> goodsList;

        public Integer getEcOrderId() {
            return ecOrderId;
        }

        public void setEcOrderId(Integer ecOrderId) {
            this.ecOrderId = ecOrderId;
        }

        public List<WeChatEwaybillGetorderRespOrderInfoEcOrderListGoodsList> getGoodsList() {
            return goodsList;
        }

        public void setGoodsList(List<WeChatEwaybillGetorderRespOrderInfoEcOrderListGoodsList> goodsList) {
            this.goodsList = goodsList;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoPathInfo {
        /**
         * 轨迹状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 轨迹描述
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoOrderVasList {
        /**
         * 增值服务类型，目前支持的增值服务
         */
        @JsonProperty("vas_type")
        private String vasType;
        /**
         * 增值服务描述
         */
        @JsonProperty("vas_value")
        private String vasValue;
        /**
         * 增值服务值, 涉及金额单位一律为分
         */
        @JsonProperty("vas_detail")
        private String vasDetail;

        public String getVasType() {
            return vasType;
        }

        public void setVasType(String vasType) {
            this.vasType = vasType;
        }

        public String getVasValue() {
            return vasValue;
        }

        public void setVasValue(String vasValue) {
            this.vasValue = vasValue;
        }

        public String getVasDetail() {
            return vasDetail;
        }

        public void setVasDetail(String vasDetail) {
            this.vasDetail = vasDetail;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoExtInfo {
        /**
         * 温层信息，京东专用 0或不传则为月结账号的默认温层信息 1:普
         * 通/常温 5:鲜活 6:控温 7:冷藏 8:冷冻 9:深冷
         */
        @JsonProperty("temperature_range")
        private Integer temperatureRange;

        public Integer getTemperatureRange() {
            return temperatureRange;
        }

        public void setTemperatureRange(Integer temperatureRange) {
            this.temperatureRange = temperatureRange;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoLogisticsServiceInfo {
        /**
         * 服务名称：device_activation 设备激活（3C产品激活信息采集）
         */
        @JsonProperty("service_name")
        private String serviceName;

        public String getServiceName() {
            return serviceName;
        }

        public void setServiceName(String serviceName) {
            this.serviceName = serviceName;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfoConsolidationWaybillInfo {
        /**
         * B段运单号（快递单号）
         */
        @JsonProperty("b_segment_waybill_id")
        private String bSegmentWaybillId;
        /**
         * B段电子面单订单id
         */
        @JsonProperty("b_segment_ewaybill_order_id")
        private String bSegmentEwaybillOrderId;
        /**
         * B段快递公司id
         */
        @JsonProperty("b_segment_delivery_id")
        private String bSegmentDeliveryId;

        public String getBSegmentWaybillId() {
            return bSegmentWaybillId;
        }

        public void setBSegmentWaybillId(String bSegmentWaybillId) {
            this.bSegmentWaybillId = bSegmentWaybillId;
        }

        public String getBSegmentEwaybillOrderId() {
            return bSegmentEwaybillOrderId;
        }

        public void setBSegmentEwaybillOrderId(String bSegmentEwaybillOrderId) {
            this.bSegmentEwaybillOrderId = bSegmentEwaybillOrderId;
        }

        public String getBSegmentDeliveryId() {
            return bSegmentDeliveryId;
        }

        public void setBSegmentDeliveryId(String bSegmentDeliveryId) {
            this.bSegmentDeliveryId = bSegmentDeliveryId;
        }
    }

    class WeChatEwaybillGetorderRespOrderInfo {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 网点编码
         */
        @JsonProperty("site_code")
        private String siteCode;
        /**
         * 物流账号编码：每绑定一个物流商网点/月结账号分配一个acct_id
         */
        @JsonProperty("ewaybill_acct_id")
        private String ewaybillAcctId;
        /**
         * 寄件人
         */
        @JsonProperty("sender")
        private WeChatEwaybillGetorderRespOrderInfoSender sender;
        /**
         * 收件人
         */
        @JsonProperty("receiver")
        private WeChatEwaybillGetorderRespOrderInfoReceiver receiver;
        /**
         * 订单信息
         */
        @JsonProperty("ec_order_list")
        private List<WeChatEwaybillGetorderRespOrderInfoEcOrderList> ecOrderList;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 面单主体ID：每个商家分配的唯一shop_id
         */
        @JsonProperty("shop_id")
        private String shopId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 状态，电子面单状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 轨迹信息
         */
        @JsonProperty("path_info")
        private List<WeChatEwaybillGetorderRespOrderInfoPathInfo> pathInfo;
        /**
         * 订单类型
         */
        @JsonProperty("order_type")
        private Integer orderType;
        /**
         * 月结账号
         */
        @JsonProperty("monthly_card")
        private String monthlyCard;
        /**
         * 保价等增值服务
         */
        @JsonProperty("order_vas_list")
        private List<WeChatEwaybillGetorderRespOrderInfoOrderVasList> orderVasList;
        /**
         * 温层等补充字段
         */
        @JsonProperty("ext_info")
        private WeChatEwaybillGetorderRespOrderInfoExtInfo extInfo;
        /**
         * 物流服务列表：3C产品激活信息采集（device_activation）等
         */
        @JsonProperty("logistics_service_info")
        private List<WeChatEwaybillGetorderRespOrderInfoLogisticsServiceInfo> logisticsServiceInfo;
        /**
         * 集运运单信息
         */
        @JsonProperty("consolidation_waybill_info")
        private WeChatEwaybillGetorderRespOrderInfoConsolidationWaybillInfo consolidationWaybillInfo;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getSiteCode() {
            return siteCode;
        }

        public void setSiteCode(String siteCode) {
            this.siteCode = siteCode;
        }

        public String getEwaybillAcctId() {
            return ewaybillAcctId;
        }

        public void setEwaybillAcctId(String ewaybillAcctId) {
            this.ewaybillAcctId = ewaybillAcctId;
        }

        public WeChatEwaybillGetorderRespOrderInfoSender getSender() {
            return sender;
        }

        public void setSender(WeChatEwaybillGetorderRespOrderInfoSender sender) {
            this.sender = sender;
        }

        public WeChatEwaybillGetorderRespOrderInfoReceiver getReceiver() {
            return receiver;
        }

        public void setReceiver(WeChatEwaybillGetorderRespOrderInfoReceiver receiver) {
            this.receiver = receiver;
        }

        public List<WeChatEwaybillGetorderRespOrderInfoEcOrderList> getEcOrderList() {
            return ecOrderList;
        }

        public void setEcOrderList(List<WeChatEwaybillGetorderRespOrderInfoEcOrderList> ecOrderList) {
            this.ecOrderList = ecOrderList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getShopId() {
            return shopId;
        }

        public void setShopId(String shopId) {
            this.shopId = shopId;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public List<WeChatEwaybillGetorderRespOrderInfoPathInfo> getPathInfo() {
            return pathInfo;
        }

        public void setPathInfo(List<WeChatEwaybillGetorderRespOrderInfoPathInfo> pathInfo) {
            this.pathInfo = pathInfo;
        }

        public Integer getOrderType() {
            return orderType;
        }

        public void setOrderType(Integer orderType) {
            this.orderType = orderType;
        }

        public String getMonthlyCard() {
            return monthlyCard;
        }

        public void setMonthlyCard(String monthlyCard) {
            this.monthlyCard = monthlyCard;
        }

        public List<WeChatEwaybillGetorderRespOrderInfoOrderVasList> getOrderVasList() {
            return orderVasList;
        }

        public void setOrderVasList(List<WeChatEwaybillGetorderRespOrderInfoOrderVasList> orderVasList) {
            this.orderVasList = orderVasList;
        }

        public WeChatEwaybillGetorderRespOrderInfoExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatEwaybillGetorderRespOrderInfoExtInfo extInfo) {
            this.extInfo = extInfo;
        }

        public List<WeChatEwaybillGetorderRespOrderInfoLogisticsServiceInfo> getLogisticsServiceInfo() {
            return logisticsServiceInfo;
        }

        public void setLogisticsServiceInfo(List<WeChatEwaybillGetorderRespOrderInfoLogisticsServiceInfo> logisticsServiceInfo) {
            this.logisticsServiceInfo = logisticsServiceInfo;
        }

        public WeChatEwaybillGetorderRespOrderInfoConsolidationWaybillInfo getConsolidationWaybillInfo() {
            return consolidationWaybillInfo;
        }

        public void setConsolidationWaybillInfo(WeChatEwaybillGetorderRespOrderInfoConsolidationWaybillInfo consolidationWaybillInfo) {
            this.consolidationWaybillInfo = consolidationWaybillInfo;
        }
    }

    class WeChatEwaybillGetorderResp extends WeChatBaseResp {
        /**
         * 电子面单列表
         */
        @JsonProperty("order_info")
        private WeChatEwaybillGetorderRespOrderInfo orderInfo;

        public WeChatEwaybillGetorderRespOrderInfo getOrderInfo() {
            return orderInfo;
        }

        public void setOrderInfo(WeChatEwaybillGetorderRespOrderInfo orderInfo) {
            this.orderInfo = orderInfo;
        }
    }

    class WeChatGetPrintContentSupplierReq {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 模板id, 如无需使用后台模板，可直接传递template_type做为默
         * 认模板， 如‘single’
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 子单的物流单号，不传则返回整单的打印报文
         * 非必填
         */
        @JsonProperty("sub_waybill_id")
        private String subWaybillId;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getSubWaybillId() {
            return subWaybillId;
        }

        public void setSubWaybillId(String subWaybillId) {
            this.subWaybillId = subWaybillId;
        }
    }

    class WeChatGetPrintContentSupplierResp extends WeChatBaseResp {
        /**
         * 电子面单打印报文，打单时传给打印机使用
         */
        @JsonProperty("print_info")
        private String printInfo;

        public String getPrintInfo() {
            return printInfo;
        }

        public void setPrintInfo(String printInfo) {
            this.printInfo = printInfo;
        }
    }

    class WeChatEwaybillPrintorderReq {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 1 补打单成功 0 首次打单成功
         */
        @JsonProperty("re_print")
        private Integer rePrint;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public Integer getRePrint() {
            return rePrint;
        }

        public void setRePrint(Integer rePrint) {
            this.rePrint = rePrint;
        }
    }

    class WeChatEwaybillPrintorderResp extends WeChatBaseResp {
    }

    class WeChatEwaybillBatchprintorderReqReqList {
        /**
         * 电子面单订单id，全局唯一id
         */
        @JsonProperty("ewaybill_order_id")
        private String ewaybillOrderId;
        /**
         * 快递公司id
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 1 补打单成功 0 首次打单成功
         */
        @JsonProperty("re_print")
        private Integer rePrint;

        public String getEwaybillOrderId() {
            return ewaybillOrderId;
        }

        public void setEwaybillOrderId(String ewaybillOrderId) {
            this.ewaybillOrderId = ewaybillOrderId;
        }

        public String getDeliveryId() {
            return deliveryId;
        }

        public void setDeliveryId(String deliveryId) {
            this.deliveryId = deliveryId;
        }

        public String getWaybillId() {
            return waybillId;
        }

        public void setWaybillId(String waybillId) {
            this.waybillId = waybillId;
        }

        public Integer getRePrint() {
            return rePrint;
        }

        public void setRePrint(Integer rePrint) {
            this.rePrint = rePrint;
        }
    }

    class WeChatEwaybillBatchprintorderReq {
        /**
         * 订单信息
         */
        @JsonProperty("req_list")
        private List<WeChatEwaybillBatchprintorderReqReqList> reqList;

        public List<WeChatEwaybillBatchprintorderReqReqList> getReqList() {
            return reqList;
        }

        public void setReqList(List<WeChatEwaybillBatchprintorderReqReqList> reqList) {
            this.reqList = reqList;
        }
    }

    class WeChatEwaybillBatchprintorderResp extends WeChatBaseResp {
        /**
         * 成功的单号
         */
        @JsonProperty("succ_ewaybill_order_id")
        private List<String> succEwaybillOrderId;
        /**
         * 失败的单号
         */
        @JsonProperty("fail_ewaybill_order_id")
        private List<String> failEwaybillOrderId;

        public List<String> getSuccEwaybillOrderId() {
            return succEwaybillOrderId;
        }

        public void setSuccEwaybillOrderId(List<String> succEwaybillOrderId) {
            this.succEwaybillOrderId = succEwaybillOrderId;
        }

        public List<String> getFailEwaybillOrderId() {
            return failEwaybillOrderId;
        }

        public void setFailEwaybillOrderId(List<String> failEwaybillOrderId) {
            this.failEwaybillOrderId = failEwaybillOrderId;
        }
    }

    class WeChatGetserviceresultReq {
        /**
         * 运单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司 ID，配合运单号精确定位面单
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;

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

    class WeChatGetserviceresultRespServiceListAttachList {
        /**
         * 附件 URL
         */
        @JsonProperty("url")
        private String url;
        /**
         * 附件类型：1=激活核验图片
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 附件生成时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatGetserviceresultRespServiceList {
        /**
         * 服务类型，如 device_activation（当面激活）
         */
        @JsonProperty("service_type")
        private String serviceType;
        /**
         * 服务中文名，如 当面激活
         */
        @JsonProperty("service_name")
        private String serviceName;
        /**
         * 服务参数 JSON，含 SN/IMEI 等核验信息
         */
        @JsonProperty("service_value")
        private String serviceValue;
        /**
         * 服务状态：0=未开始 1=已完成
         */
        @JsonProperty("service_status")
        private Integer serviceStatus;
        /**
         * 附件列表
         */
        @JsonProperty("attach_list")
        private List<WeChatGetserviceresultRespServiceListAttachList> attachList;

        public String getServiceType() {
            return serviceType;
        }

        public void setServiceType(String serviceType) {
            this.serviceType = serviceType;
        }

        public String getServiceName() {
            return serviceName;
        }

        public void setServiceName(String serviceName) {
            this.serviceName = serviceName;
        }

        public String getServiceValue() {
            return serviceValue;
        }

        public void setServiceValue(String serviceValue) {
            this.serviceValue = serviceValue;
        }

        public Integer getServiceStatus() {
            return serviceStatus;
        }

        public void setServiceStatus(Integer serviceStatus) {
            this.serviceStatus = serviceStatus;
        }

        public List<WeChatGetserviceresultRespServiceListAttachList> getAttachList() {
            return attachList;
        }

        public void setAttachList(List<WeChatGetserviceresultRespServiceListAttachList> attachList) {
            this.attachList = attachList;
        }
    }

    class WeChatGetserviceresultResp extends WeChatBaseResp {
        /**
         * 服务列表，无增值服务时为空
         */
        @JsonProperty("service_list")
        private List<WeChatGetserviceresultRespServiceList> serviceList;

        public List<WeChatGetserviceresultRespServiceList> getServiceList() {
            return serviceList;
        }

        public void setServiceList(List<WeChatGetserviceresultRespServiceList> serviceList) {
            this.serviceList = serviceList;
        }
    }

    class WeChatEwaybillUpdateCollectionInfoReq {
        /**
         * 快递单号
         */
        @JsonProperty("waybill_id")
        private String waybillId;
        /**
         * 快递公司ID
         * 非必填
         */
        @JsonProperty("delivery_id")
        private String deliveryId;
        /**
         * 电子面单取号时关联的商品订单号（37单号）
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 商品spu_id
         * 非必填
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品sku_id
         * 非必填
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 设备SN码
         */
        @JsonProperty("sn_code")
        private String snCode;
        /**
         * 设备IMEI码
         * 非必填
         */
        @JsonProperty("imei1_code")
        private String imei1Code;
        /**
         * 设备IMEI码
         * 非必填
         */
        @JsonProperty("imei2_code")
        private String imei2Code;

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

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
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

        public String getSnCode() {
            return snCode;
        }

        public void setSnCode(String snCode) {
            this.snCode = snCode;
        }

        public String getImei1Code() {
            return imei1Code;
        }

        public void setImei1Code(String imei1Code) {
            this.imei1Code = imei1Code;
        }

        public String getImei2Code() {
            return imei2Code;
        }

        public void setImei2Code(String imei2Code) {
            this.imei2Code = imei2Code;
        }
    }

    class WeChatEwaybillUpdateCollectionInfoResp extends WeChatBaseResp {
    }
}
