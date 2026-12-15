package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 订阅通知接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatSubscribeNotifyService {

    /**
     * 删除模板
     * 接口英文名：delwxanewtemplate
     * 删除私有模板库中的模板
     */
    @POST("wxaapi/newtmpl/deltemplate")
    WeChatDelwxanewtemplateResp delwxanewtemplate(
            @Body WeChatDelwxanewtemplateReq req);

    /**
     * 获取类目
     * 接口英文名：getCategory
     * 本接口用于获取小程序、公众号所属类目用于查询公共模板
     */
    @GET("wxaapi/newtmpl/getcategory")
    WeChatGetCategoryResp getCategory();

    /**
     * 获取模板中的关键词
     * 接口英文名：getpubnewtemplatekeywords
     * 该接口用于获取模板标题下的关键词列表。
     */
    @GET("wxaapi/newtmpl/getpubtemplatekeywords")
    WeChatGetpubnewtemplatekeywordsResp getpubnewtemplatekeywords(
            @Query("tid") String tid);

    /**
     * 获取类目下的公共模板
     * 接口英文名：getPubNewTemplatetitles
     * 该接口用于获取帐号所属类目下的公共模板，可从中选用模板使用
     */
    @GET("wxaapi/newtmpl/getpubtemplatetitles")
    WeChatGetPubNewTemplatetitlesResp getPubNewTemplatetitles(
            @Query("ids") String ids,
            @Query("start") Integer start,
            @Query("limit") Integer limit);

    /**
     * 获取已有模板列表
     * 接口英文名：getwxapubnewtemplate
     * 该接口用于获取当前帐号下的已有的模板列表。
     */
    @GET("wxaapi/newtmpl/gettemplate")
    WeChatGetwxapubnewtemplateResp getwxapubnewtemplate();

    /**
     * 选用模板
     * 接口英文名：addwxanewtemplate
     * 从公共模板库中选用模板到私有模板库
     */
    @POST("wxaapi/newtmpl/addtemplate")
    WeChatAddwxanewtemplateResp addwxanewtemplate(
            @Body WeChatAddwxanewtemplateReq req);

    /**
     * 发送订阅通知
     * 接口英文名：sendNewSubscribeMsg
     * 发送订阅通知
     */
    @POST("cgi-bin/message/subscribe/bizsend")
    WeChatSendNewSubscribeMsgResp sendNewSubscribeMsg(
            @Body WeChatSendNewSubscribeMsgReq req);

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

    class WeChatDelwxanewtemplateReq {
        /**
         * 要删除的模板id
         */
        @JsonProperty("priTmplId")
        private String priTmplId;

        public String getPriTmplId() {
            return priTmplId;
        }

        public void setPriTmplId(String priTmplId) {
            this.priTmplId = priTmplId;
        }
    }

    class WeChatDelwxanewtemplateResp extends WeChatBaseResp {
    }

    class WeChatGetCategoryRespData {
        /**
         * 类目id，查询公共模板库时需要
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类目的中文名
         */
        @JsonProperty("name")
        private String name;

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
    }

    class WeChatGetCategoryResp extends WeChatBaseResp {
        /**
         * 类目列表
         */
        @JsonProperty("data")
        private List<WeChatGetCategoryRespData> data;

        public List<WeChatGetCategoryRespData> getData() {
            return data;
        }

        public void setData(List<WeChatGetCategoryRespData> data) {
            this.data = data;
        }
    }

    class WeChatGetpubnewtemplatekeywordsRespData {
        /**
         * 关键词 id，选用模板时需要
         */
        @JsonProperty("kid")
        private Integer kid;
        /**
         * 关键词内容
         */
        @JsonProperty("name")
        private String name;
        /**
         * 关键词内容对应的示例
         */
        @JsonProperty("example")
        private String example;
        /**
         * 参数类型
         */
        @JsonProperty("rule")
        private String rule;

        public Integer getKid() {
            return kid;
        }

        public void setKid(Integer kid) {
            this.kid = kid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getExample() {
            return example;
        }

        public void setExample(String example) {
            this.example = example;
        }

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }
    }

    class WeChatGetpubnewtemplatekeywordsResp extends WeChatBaseResp {
        /**
         * 模版标题列表总数
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 关键词列表
         */
        @JsonProperty("data")
        private List<WeChatGetpubnewtemplatekeywordsRespData> data;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public List<WeChatGetpubnewtemplatekeywordsRespData> getData() {
            return data;
        }

        public void setData(List<WeChatGetpubnewtemplatekeywordsRespData> data) {
            this.data = data;
        }
    }

    class WeChatGetPubNewTemplatetitlesRespData {
        /**
         * 模版标题 id
         */
        @JsonProperty("tid")
        private Integer tid;
        /**
         * 模版标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 模版类型，2 为一次性订阅，3 为长期订阅
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 模版所属类目 id
         */
        @JsonProperty("categoryId")
        private Integer categoryId;

        public Integer getTid() {
            return tid;
        }

        public void setTid(Integer tid) {
            this.tid = tid;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }
    }

    class WeChatGetPubNewTemplatetitlesResp extends WeChatBaseResp {
        /**
         * 模版标题列表总数
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 模板标题列表
         */
        @JsonProperty("data")
        private List<WeChatGetPubNewTemplatetitlesRespData> data;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public List<WeChatGetPubNewTemplatetitlesRespData> getData() {
            return data;
        }

        public void setData(List<WeChatGetPubNewTemplatetitlesRespData> data) {
            this.data = data;
        }
    }

    class WeChatGetwxapubnewtemplateRespDataKeywordEnumValueList {
        /**
         * 枚举参数的 key
         */
        @JsonProperty("keywordCode")
        private String keywordCode;
        /**
         * 枚举参数值范围列表
         */
        @JsonProperty("enumValueList")
        private List<String> enumValueList;

        public String getKeywordCode() {
            return keywordCode;
        }

        public void setKeywordCode(String keywordCode) {
            this.keywordCode = keywordCode;
        }

        public List<String> getEnumValueList() {
            return enumValueList;
        }

        public void setEnumValueList(List<String> enumValueList) {
            this.enumValueList = enumValueList;
        }
    }

    class WeChatGetwxapubnewtemplateRespData {
        /**
         * 添加至帐号下的模板 id，发送小程序订阅消息时所需
         */
        @JsonProperty("priTmplId")
        private String priTmplId;
        /**
         * 模版标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 模版内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 模板内容示例
         */
        @JsonProperty("example")
        private String example;
        /**
         * 模版类型，2 为一次性订阅，3 为长期订阅
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 枚举参数值范围
         */
        @JsonProperty("keywordEnumValueList")
        private List<WeChatGetwxapubnewtemplateRespDataKeywordEnumValueList> keywordEnumValueList;

        public String getPriTmplId() {
            return priTmplId;
        }

        public void setPriTmplId(String priTmplId) {
            this.priTmplId = priTmplId;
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

        public String getExample() {
            return example;
        }

        public void setExample(String example) {
            this.example = example;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public List<WeChatGetwxapubnewtemplateRespDataKeywordEnumValueList> getKeywordEnumValueList() {
            return keywordEnumValueList;
        }

        public void setKeywordEnumValueList(List<WeChatGetwxapubnewtemplateRespDataKeywordEnumValueList> keywordEnumValueList) {
            this.keywordEnumValueList = keywordEnumValueList;
        }
    }

    class WeChatGetwxapubnewtemplateResp extends WeChatBaseResp {
        /**
         * 模板列表
         */
        @JsonProperty("data")
        private List<WeChatGetwxapubnewtemplateRespData> data;

        public List<WeChatGetwxapubnewtemplateRespData> getData() {
            return data;
        }

        public void setData(List<WeChatGetwxapubnewtemplateRespData> data) {
            this.data = data;
        }
    }

    class WeChatAddwxanewtemplateReq {
        /**
         * 模板标题 id，可通过接口获取，也可登录小程序后台查看获取
         */
        @JsonProperty("tid")
        private String tid;
        /**
         * 开发者自行组合好的模板关键词列表，关键词顺序可以自由搭配（
         * 例如 [3,5,4] 或 [4,5,3]），最多支持5个，最少2个关键词组合
         */
        @JsonProperty("kidList")
        private String kidList;
        /**
         * 服务场景描述，15个字以内
         */
        @JsonProperty("sceneDesc")
        private String sceneDesc;

        public String getTid() {
            return tid;
        }

        public void setTid(String tid) {
            this.tid = tid;
        }

        public String getKidList() {
            return kidList;
        }

        public void setKidList(String kidList) {
            this.kidList = kidList;
        }

        public String getSceneDesc() {
            return sceneDesc;
        }

        public void setSceneDesc(String sceneDesc) {
            this.sceneDesc = sceneDesc;
        }
    }

    class WeChatAddwxanewtemplateResp extends WeChatBaseResp {
        /**
         * 添加至帐号下的模板id，发送小程序订阅消息时所需
         */
        @JsonProperty("priTmplId")
        private String priTmplId;

        public String getPriTmplId() {
            return priTmplId;
        }

        public void setPriTmplId(String priTmplId) {
            this.priTmplId = priTmplId;
        }
    }

    class WeChatSendNewSubscribeMsgReqData {
        /**
         * 事物，可汉字、数字、字母或符号组合，20个以内字符
         * 非必填
         */
        @JsonProperty("thing.DATA")
        private String thingData;
        /**
         * 数字，只能数字，可带小数，32位以内数字
         * 非必填
         */
        @JsonProperty("number.DATA")
        private Integer numberData;
        /**
         * 符号，5位以内，除中文、英文、数字外的常见符号，不能带有换
         * 行等控制字符
         * 非必填
         */
        @JsonProperty("symbol.DATA")
        private String symbolData;
        /**
         * 字符串，可数字、字母或符号组合，32位以内数字、字母或符号
         * 非必填
         */
        @JsonProperty("character_string.DATA")
        private String characterStringData;
        /**
         * 时间，24小时制时间格式（支持+年月日），支持HH:MM:SS或者HH:
         * MM，支持填时间段，两个时间点之间用“~”符号连接，例如：「1
         * 5:01」或「2019年10月1日 15:01」
         * 非必填
         */
        @JsonProperty("time.DATA")
        private String timeData;
        /**
         * 日期，年月日格式（支持+24小时制时间），支持填时间段，两个
         * 时间点之间用‘-’、‘/’、‘.’符号连接，例如：「2019年10
         * 月1日」或「2019年10月1日 15:01」
         * 非必填
         */
        @JsonProperty("date.DATA")
        private String dateData;
        /**
         * 金额，1个币种符号+10位以内纯数字，可带小数，结尾可带“元”
         * 非必填
         */
        @JsonProperty("amount.DATA")
        private String amountData;
        /**
         * 电话号码，17位以内，数字、符号，例：+86-0766-66888866
         * 非必填
         */
        @JsonProperty("phone_number.DATA")
        private String phoneNumberData;
        /**
         * 车牌号码，8位以内，第一位与最后一位可为汉字，其余为字母或
         * 数字，如：粤A8Z888挂
         * 非必填
         */
        @JsonProperty("car_number.DATA")
        private String carNumberData;
        /**
         * 姓名，中文名10个汉字内；纯英文名20个字母内；中文和字母混合
         * 按中文名算，10个字内
         * 非必填
         */
        @JsonProperty("name.DATA")
        private String nameData;
        /**
         * 汉字，5个以内纯汉字，例如：配送中
         * 非必填
         */
        @JsonProperty("phrase.DATA")
        private String phraseData;
        /**
         * 字母，32位以内字母
         * 非必填
         */
        @JsonProperty("letter.DATA")
        private String letterData;

        public String getThingData() {
            return thingData;
        }

        public void setThingData(String thingData) {
            this.thingData = thingData;
        }

        public Integer getNumberData() {
            return numberData;
        }

        public void setNumberData(Integer numberData) {
            this.numberData = numberData;
        }

        public String getSymbolData() {
            return symbolData;
        }

        public void setSymbolData(String symbolData) {
            this.symbolData = symbolData;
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

        public String getDateData() {
            return dateData;
        }

        public void setDateData(String dateData) {
            this.dateData = dateData;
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

        public String getNameData() {
            return nameData;
        }

        public void setNameData(String nameData) {
            this.nameData = nameData;
        }

        public String getPhraseData() {
            return phraseData;
        }

        public void setPhraseData(String phraseData) {
            this.phraseData = phraseData;
        }

        public String getLetterData() {
            return letterData;
        }

        public void setLetterData(String letterData) {
            this.letterData = letterData;
        }
    }

    class WeChatSendNewSubscribeMsgReq {
        /**
         * 所需下发的订阅模板id
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 点击模板卡片后的跳转页面，仅限本小程序内的页面。支持带参数
         * ,（示例index?foo=bar）。该字段不填则模板无跳转
         * 非必填
         */
        @JsonProperty("page")
        private String page;
        /**
         * 接收者（用户）的 openid
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 模板内容，格式形如{ "phrase3": { "value": "审核通过" }, "n
         * ame1": { "value": "订阅" }, "date2": { "value": "2019-12-2
         * 5 09:42" } }
         */
        @JsonProperty("data")
        private WeChatSendNewSubscribeMsgReqData data;
        /**
         * 跳转小程序类型：developer为开发版；trial为体验版；formal为
         * 正式版；默认为正式版
         */
        @JsonProperty("miniprogram_state")
        private String miniprogramState;
        /**
         * 进入小程序查看”的语言类型，支持zh_CN(简体中文)、en_US(英
         * 文)、zh_HK(繁体中文)、zh_TW(繁体中文)，默认为zh_CN
         */
        @JsonProperty("lang")
        private String lang;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getPage() {
            return page;
        }

        public void setPage(String page) {
            this.page = page;
        }

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public WeChatSendNewSubscribeMsgReqData getData() {
            return data;
        }

        public void setData(WeChatSendNewSubscribeMsgReqData data) {
            this.data = data;
        }

        public String getMiniprogramState() {
            return miniprogramState;
        }

        public void setMiniprogramState(String miniprogramState) {
            this.miniprogramState = miniprogramState;
        }

        public String getLang() {
            return lang;
        }

        public void setLang(String lang) {
            this.lang = lang;
        }
    }

    class WeChatSendNewSubscribeMsgResp extends WeChatBaseResp {
    }
}
