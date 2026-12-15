package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 模板消息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatTemplateMessageService {

    /**
     * 发送模板消息
     * 接口英文名：sendTemplateMessage
     * 本接口用于向用户发送模板消息
     */
    @POST("cgi-bin/message/template/send")
    WeChatSendTemplateMessageResp sendTemplateMessage(
            @Body WeChatSendTemplateMessageReq req);

    /**
     * 选用模板
     * 接口英文名：addTemplate
     * 本接口用于从类目模板库或行业模板库添加模板获得模板ID
     */
    @POST("cgi-bin/template/api_add_template")
    WeChatAddTemplateResp addTemplate(
            @Body WeChatAddTemplateReq req);

    /**
     * 查询拦截的模板消息
     * 接口英文名：queryBlockTmplMsg
     * 本接口用于查询被拦截的模板消息
     */
    @POST("wxa/sec/queryblocktmplmsg")
    WeChatQueryBlockTmplMsgResp queryBlockTmplMsg(
            @Body WeChatQueryBlockTmplMsgReq req);

    /**
     * 删除模板
     * 接口英文名：deleteTemplate
     * 本接口用于删除账号下的指定模板。
     */
    @POST("cgi-bin/template/del_private_template")
    WeChatDeleteTemplateResp deleteTemplate(
            @Body WeChatDeleteTemplateReq req);

    /**
     * 获取已选用模板列表
     * 接口英文名：getAllTemplates
     * 本接口用于获取已添加至账号下所有模板列表
     */
    @GET("cgi-bin/template/get_all_private_template")
    WeChatGetAllTemplatesResp getAllTemplates();

    /**
     * 获取行业信息
     * 接口英文名：getIndustry
     * 本接口可获取账号设置的行业信息。
     */
    @GET("cgi-bin/template/get_industry")
    WeChatGetIndustryResp getIndustry();

    /**
     * 设置所属行业
     * 接口英文名：setIndustry
     * 本接口用于修改账号所属行业，修改行业后，你在原有行业中的模板将会被删除。
     */
    @POST("cgi-bin/template/api_set_industry")
    WeChatSetIndustryResp setIndustry(
            @Body WeChatSetIndustryReq req);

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

    class WeChatSendTemplateMessageReqMiniprogram {
        /**
         * 小程序appid
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序跳转路径
         * 非必填
         */
        @JsonProperty("pagepath")
        private String pagepath;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getPagepath() {
            return pagepath;
        }

        public void setPagepath(String pagepath) {
            this.pagepath = pagepath;
        }
    }

    class WeChatSendTemplateMessageReqData {
        /**
         * 事物，可汉字、数字、字母或符号组合，1-20个字符。（即，thin
         * g1.value的值最多 20 个字符，thing2.value的值最多 20 个字符
         * ，如此类推） 符号包含了所有可见的正常符号，特殊不可见的符
         * 号则不可以。 适用范围：供姓名关键词、地址关键词、机构/组织
         * 名关键词选择（如：单位名、银行名、医院名、科室、班级）、品
         * 名关键词选择（如：药品名、股票名、课程名、科目名、岗位名）
         * 非必填
         */
        @JsonProperty("thing.DATA")
        private String thingData;
        /**
         * 字符串，可数字、字母或符号组合，32位以内数字、字母或符号
         * 适用范围：供数字/编码/编号/单号/卡号/航班号关键词选择（如
         * ：证券编码、设备编号、快递单号、银行卡号、网址）
         * 非必填
         */
        @JsonProperty("character_string.DATA")
        private String characterStringData;
        /**
         * 时间，24小时制时间格式（支持+年月日），支持HH:MM:SS或者HH:
         * MM，支持填时间段，两个时间点之间用“~”符号连接，例如：「1
         * 5:01」或「2019年10月1日 15:01」 适用范围：供时间类关键词选
         * 择
         * 非必填
         */
        @JsonProperty("time.DATA")
        private String timeData;
        /**
         * 金额，1个币种符号+10位以内纯数字，可带小数，结尾可带“元”
         * 适用范围：供金额类关键词选择
         * 非必填
         */
        @JsonProperty("amount.DATA")
        private String amountData;
        /**
         * 电话号码，17位以内，数字、符号，例：+86-0766-66888866 适用
         * 范围：供电话号码类关键词选择
         * 非必填
         */
        @JsonProperty("phone_number.DATA")
        private String phoneNumberData;
        /**
         * 车牌号码，8位以内，第一位与最后一位可为汉字，其余为字母或
         * 数字，如：粤A8Z888挂 适用范围：供车牌号码类关键词选择
         * 非必填
         */
        @JsonProperty("car_number.DATA")
        private String carNumberData;
        /**
         * 常量，20位以内字符，超过无法下发；另外需要枚举（需将内容提
         * 交平台审核，审核通过可下发）只能下发审核通过的字符串和空串
         * 适用范围：供状态/方式/类型/提醒/说明/详情关键词选择（如：
         * 支付状态、排队状态、天气状态、物流状态、用药提醒、还款提醒
         * ）
         * 非必填
         */
        @JsonProperty("const.DATA")
        private String constData;

        public String getThingData() {
            return thingData;
        }

        public void setThingData(String thingData) {
            this.thingData = thingData;
        }

        public String getCharacterStringData() {
            return characterStringData;
        }

        public void setCharacterStringData(String characterStringData) {
            this.characterStringData = characterStringData;
        }

        public String getTimeData() {
            return timeData;
        }

        public void setTimeData(String timeData) {
            this.timeData = timeData;
        }

        public String getAmountData() {
            return amountData;
        }

        public void setAmountData(String amountData) {
            this.amountData = amountData;
        }

        public String getPhoneNumberData() {
            return phoneNumberData;
        }

        public void setPhoneNumberData(String phoneNumberData) {
            this.phoneNumberData = phoneNumberData;
        }

        public String getCarNumberData() {
            return carNumberData;
        }

        public void setCarNumberData(String carNumberData) {
            this.carNumberData = carNumberData;
        }

        public String getConstData() {
            return constData;
        }

        public void setConstData(String constData) {
            this.constData = constData;
        }
    }

    class WeChatSendTemplateMessageReq {
        /**
         * 接收者（用户）的 openid
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 所需下发的订阅模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板跳转链接（海外账号没有跳转能力,url 和 miniprogram 同时
         * 不填，无跳转，url 和 miniprogram 同时填写，优先跳转小程序
         * ）
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 跳转小程序时填写（url 和 miniprogram 同时不填，无跳转，pag
         * e 和 miniprogram 同时填写，优先跳转小程序）
         * 非必填
         */
        @JsonProperty("miniprogram")
        private WeChatSendTemplateMessageReqMiniprogram miniprogram;
        /**
         * 模板内容，需根据模板给定的格式给出（参考注意事项），格式形
         * 如 { "key1": { "value": any }, "key2": { "value": any } }
         */
        @JsonProperty("data")
        private WeChatSendTemplateMessageReqData data;
        /**
         * 防重入id。对于同一个openid + client_msg_id, 只发送一条消息
         * ,10分钟有效,超过10分钟不保证效果。若无防重入需求，可不填
         * 非必填
         */
        @JsonProperty("client_msg_id")
        private String clientMsgId;

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public WeChatSendTemplateMessageReqMiniprogram getMiniprogram() {
            return miniprogram;
        }

        public void setMiniprogram(WeChatSendTemplateMessageReqMiniprogram miniprogram) {
            this.miniprogram = miniprogram;
        }

        public WeChatSendTemplateMessageReqData getData() {
            return data;
        }

        public void setData(WeChatSendTemplateMessageReqData data) {
            this.data = data;
        }

        public String getClientMsgId() {
            return clientMsgId;
        }

        public void setClientMsgId(String clientMsgId) {
            this.clientMsgId = clientMsgId;
        }
    }

    class WeChatSendTemplateMessageResp extends WeChatBaseResp {
        /**
         * 消息id
         */
        @JsonProperty("msgid")
        private Integer msgid;

        public Integer getMsgid() {
            return msgid;
        }

        public void setMsgid(Integer msgid) {
            this.msgid = msgid;
        }
    }

    class WeChatAddTemplateReq {
        /**
         * 模板库中模板的编号，有“TM”和“OPENTMTM”等形式,对于类目
         * 模板，为纯数字ID
         */
        @JsonProperty("template_id_short")
        private String templateIdShort;
        /**
         * 选用的类目模板的关键词,按顺序传入,如果为空，或者关键词不在
         * 模板库中，会返回40246错误码
         */
        @JsonProperty("keyword_name_list")
        private List<String> keywordNameList;

        public String getTemplateIdShort() {
            return templateIdShort;
        }

        public void setTemplateIdShort(String templateIdShort) {
            this.templateIdShort = templateIdShort;
        }

        public List<String> getKeywordNameList() {
            return keywordNameList;
        }

        public void setKeywordNameList(List<String> keywordNameList) {
            this.keywordNameList = keywordNameList;
        }
    }

    class WeChatAddTemplateResp extends WeChatBaseResp {
        /**
         * 模板ID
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

    class WeChatQueryBlockTmplMsgReq {
        /**
         * 被拦截的模板消息id
         */
        @JsonProperty("tmpl_msg_id")
        private String tmplMsgId;
        /**
         * 上一页查询结果最大的id，用于翻页，第一次传0
         */
        @JsonProperty("largest_id")
        private Integer largestId;
        /**
         * 单页查询的大小，最大100
         */
        @JsonProperty("limit")
        private Integer limit;

        public String getTmplMsgId() {
            return tmplMsgId;
        }

        public void setTmplMsgId(String tmplMsgId) {
            this.tmplMsgId = tmplMsgId;
        }

        public Integer getLargestId() {
            return largestId;
        }

        public void setLargestId(Integer largestId) {
            this.largestId = largestId;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }
    }

    class WeChatQueryBlockTmplMsgRespMsginfo {
        /**
         * 记录唯一ID，用于多次查询的largest_id
         */
        @JsonProperty("id")
        private String id;
        /**
         * 被拦截的模板消息id
         */
        @JsonProperty("tmpl_msg_id")
        private String tmplMsgId;
        /**
         * 模板消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 模板消息的内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 下发的时间戳
         */
        @JsonProperty("send_timestamp")
        private Integer sendTimestamp;
        /**
         * 下发目标用户的openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTmplMsgId() {
            return tmplMsgId;
        }

        public void setTmplMsgId(String tmplMsgId) {
            this.tmplMsgId = tmplMsgId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public Integer getSendTimestamp() {
            return sendTimestamp;
        }

        public void setSendTimestamp(Integer sendTimestamp) {
            this.sendTimestamp = sendTimestamp;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatQueryBlockTmplMsgResp extends WeChatBaseResp {
        /**
         * 消息信息
         */
        @JsonProperty("msginfo")
        private WeChatQueryBlockTmplMsgRespMsginfo msginfo;

        public WeChatQueryBlockTmplMsgRespMsginfo getMsginfo() {
            return msginfo;
        }

        public void setMsginfo(WeChatQueryBlockTmplMsgRespMsginfo msginfo) {
            this.msginfo = msginfo;
        }
    }

    class WeChatDeleteTemplateReq {
        /**
         * 公众账号下模板消息ID, 包括类目模板ID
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

    class WeChatDeleteTemplateResp extends WeChatBaseResp {
    }

    class WeChatGetAllTemplatesRespTemplateList {
        /**
         * 模板ID
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 模板标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 模板所属行业的一级行业
         */
        @JsonProperty("primary_industry")
        private String primaryIndustry;
        /**
         * 模板所属行业的二级行业
         */
        @JsonProperty("deputy_industry")
        private String deputyIndustry;
        /**
         * 模板内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 模板示例
         */
        @JsonProperty("example")
        private String example;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getPrimaryIndustry() {
            return primaryIndustry;
        }

        public void setPrimaryIndustry(String primaryIndustry) {
            this.primaryIndustry = primaryIndustry;
        }

        public String getDeputyIndustry() {
            return deputyIndustry;
        }

        public void setDeputyIndustry(String deputyIndustry) {
            this.deputyIndustry = deputyIndustry;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getExample() {
            return example;
        }

        public void setExample(String example) {
            this.example = example;
        }
    }

    class WeChatGetAllTemplatesResp extends WeChatBaseResp {
        /**
         * 模版列表
         */
        @JsonProperty("template_list")
        private List<WeChatGetAllTemplatesRespTemplateList> templateList;

        public List<WeChatGetAllTemplatesRespTemplateList> getTemplateList() {
            return templateList;
        }

        public void setTemplateList(List<WeChatGetAllTemplatesRespTemplateList> templateList) {
            this.templateList = templateList;
        }
    }

    class WeChatGetIndustryRespPrimaryIndustry {
        /**
         * 一级类目
         */
        @JsonProperty("first_class")
        private String firstClass;
        /**
         * 二级类目
         */
        @JsonProperty("second_class")
        private String secondClass;

        public String getFirstClass() {
            return firstClass;
        }

        public void setFirstClass(String firstClass) {
            this.firstClass = firstClass;
        }

        public String getSecondClass() {
            return secondClass;
        }

        public void setSecondClass(String secondClass) {
            this.secondClass = secondClass;
        }
    }

    class WeChatGetIndustryRespSecondaryIndustry {
        /**
         * 一级类目
         */
        @JsonProperty("first_class")
        private String firstClass;
        /**
         * 二级类目
         */
        @JsonProperty("second_class")
        private String secondClass;

        public String getFirstClass() {
            return firstClass;
        }

        public void setFirstClass(String firstClass) {
            this.firstClass = firstClass;
        }

        public String getSecondClass() {
            return secondClass;
        }

        public void setSecondClass(String secondClass) {
            this.secondClass = secondClass;
        }
    }

    class WeChatGetIndustryResp extends WeChatBaseResp {
        /**
         * 账号设置的主营行业
         */
        @JsonProperty("primary_industry")
        private WeChatGetIndustryRespPrimaryIndustry primaryIndustry;
        /**
         * 账号设置的副营行业
         */
        @JsonProperty("secondary_industry")
        private WeChatGetIndustryRespSecondaryIndustry secondaryIndustry;

        public WeChatGetIndustryRespPrimaryIndustry getPrimaryIndustry() {
            return primaryIndustry;
        }

        public void setPrimaryIndustry(WeChatGetIndustryRespPrimaryIndustry primaryIndustry) {
            this.primaryIndustry = primaryIndustry;
        }

        public WeChatGetIndustryRespSecondaryIndustry getSecondaryIndustry() {
            return secondaryIndustry;
        }

        public void setSecondaryIndustry(WeChatGetIndustryRespSecondaryIndustry secondaryIndustry) {
            this.secondaryIndustry = secondaryIndustry;
        }
    }

    class WeChatSetIndustryReq {
        /**
         * 公众号模板消息所属行业编号
         */
        @JsonProperty("industry_id1")
        private String industryId1;
        /**
         * 公众号模板消息所属行业编号
         */
        @JsonProperty("industry_id2")
        private String industryId2;

        public String getIndustryId1() {
            return industryId1;
        }

        public void setIndustryId1(String industryId1) {
            this.industryId1 = industryId1;
        }

        public String getIndustryId2() {
            return industryId2;
        }

        public void setIndustryId2(String industryId2) {
            this.industryId2 = industryId2;
        }
    }

    class WeChatSetIndustryResp extends WeChatBaseResp {
    }
}
