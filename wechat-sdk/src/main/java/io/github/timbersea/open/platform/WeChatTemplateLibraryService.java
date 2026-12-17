package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 模板库管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatTemplateLibraryService {

    /**
     * 获取草稿箱列表
     * 接口英文名：getTemplatedRaftList
     * 通过本接口，可以获取第三方平台草稿箱中所有的草稿；
     * 说明，草稿是由第三方平台的开发小程序在使用微信开发者工具上传的
     */
    @GET("wxa/gettemplatedraftlist")
    WeChatGetTemplatedRaftListResp getTemplatedRaftList();

    /**
     * 将草稿添加到模板库
     * 接口英文名：addToTemplate
     * 该接口用于将草稿添加到模板库设置为持久的代码模板。使用过程中如遇到问题，可在开放<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">平台服务商专区</a>发帖交流。
     */
    @POST("wxa/addtotemplate")
    WeChatAddToTemplateResp addToTemplate(
            @Body WeChatAddToTemplateReq req);

    /**
     * 获取模板列表
     * 接口英文名：getTemplateList
     * 通过该接口可以获取模板库里的模板列表信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/gettemplatelist")
    WeChatGetTemplateListResp getTemplateList(
            @Query("template_type") Integer templateType);

    /**
     * 删除代码模板
     * 接口英文名：deleteTemplate
     * 通过该接口可以删除指定的模板。因为代码模板库的模板数量是有上限的，当达到上限或者有某个模板不再需要时，建议调用本接口删除指定的代码模板。使用过程中如遇到问题，可在[开放平台服务商专区]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595</a>)发帖交流。
     */
    @POST("wxa/deletetemplate")
    WeChatDeleteTemplateResp deleteTemplate(
            @Body WeChatDeleteTemplateReq req);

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

    class WeChatGetTemplatedRaftListRespDraftList {
        /**
         * 开发者上传草稿时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 版本号，开发者自定义字段
         */
        @JsonProperty("user_version")
        private String userVersion;
        /**
         * 版本描述 开发者自定义字段
         */
        @JsonProperty("user_desc")
        private String userDesc;
        /**
         * 草稿 id
         */
        @JsonProperty("draft_id")
        private Integer draftId;
        /**
         * 开发小程序的appid
         */
        @JsonProperty("source_miniprogram_appid")
        private String sourceMiniprogramAppid;
        /**
         * 开发小程序的名称
         */
        @JsonProperty("source_miniprogram")
        private String sourceMiniprogram;
        /**
         * 操作者微信昵称
         */
        @JsonProperty("developer")
        private String developer;

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getUserVersion() {
            return userVersion;
        }

        public void setUserVersion(String userVersion) {
            this.userVersion = userVersion;
        }

        public String getUserDesc() {
            return userDesc;
        }

        public void setUserDesc(String userDesc) {
            this.userDesc = userDesc;
        }

        public Integer getDraftId() {
            return draftId;
        }

        public void setDraftId(Integer draftId) {
            this.draftId = draftId;
        }

        public String getSourceMiniprogramAppid() {
            return sourceMiniprogramAppid;
        }

        public void setSourceMiniprogramAppid(String sourceMiniprogramAppid) {
            this.sourceMiniprogramAppid = sourceMiniprogramAppid;
        }

        public String getSourceMiniprogram() {
            return sourceMiniprogram;
        }

        public void setSourceMiniprogram(String sourceMiniprogram) {
            this.sourceMiniprogram = sourceMiniprogram;
        }

        public String getDeveloper() {
            return developer;
        }

        public void setDeveloper(String developer) {
            this.developer = developer;
        }
    }

    class WeChatGetTemplatedRaftListResp extends WeChatBaseResp {
        /**
         * 草稿箱信息。
         */
        @JsonProperty("draft_list")
        private List<WeChatGetTemplatedRaftListRespDraftList> draftList;

        public List<WeChatGetTemplatedRaftListRespDraftList> getDraftList() {
            return draftList;
        }

        public void setDraftList(List<WeChatGetTemplatedRaftListRespDraftList> draftList) {
            this.draftList = draftList;
        }
    }

    class WeChatAddToTemplateReq {
        /**
         * 草稿 ID
         */
        @JsonProperty("draft_id")
        private Integer draftId;
        /**
         * 默认值是0，对应普通模板；可选1，对应标准模板库，关于标准模
         * 板库和普通模板库的区别可以查看小程序模板库介绍
         * 非必填
         */
        @JsonProperty("template_type")
        private Integer templateType;

        public Integer getDraftId() {
            return draftId;
        }

        public void setDraftId(Integer draftId) {
            this.draftId = draftId;
        }

        public Integer getTemplateType() {
            return templateType;
        }

        public void setTemplateType(Integer templateType) {
            this.templateType = templateType;
        }
    }

    class WeChatAddToTemplateResp extends WeChatBaseResp {
    }

    class WeChatGetTemplateListRespTemplateListCategoryList {
        /**
         * 小程序的页面，可通过"获取小程序的页面列表getCodePage"接口
         * 获得
         */
        @JsonProperty("address")
        private String address;
        /**
         * 小程序的标签，用空格分隔，标签至多 10 个，标签长度至多 20
         */
        @JsonProperty("tag")
        private String tag;
        /**
         * 一级类目名称，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("first_class")
        private String firstClass;
        /**
         * 二级类目名称，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("second_class")
        private String secondClass;
        /**
         * 三级类目名称，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("third_class")
        private String thirdClass;
        /**
         * 小程序页面的标题,标题长度至多 32
         */
        @JsonProperty("title")
        private String title;
        /**
         * 一级类目id，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("first_id")
        private Integer firstId;
        /**
         * 二级类目id，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("second_id")
        private Integer secondId;
        /**
         * 三级类目id，可通过"getAllCategoryName"接口获取
         */
        @JsonProperty("third_id")
        private Integer thirdId;

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getTag() {
            return tag;
        }

        public void setTag(String tag) {
            this.tag = tag;
        }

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

        public String getThirdClass() {
            return thirdClass;
        }

        public void setThirdClass(String thirdClass) {
            this.thirdClass = thirdClass;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getFirstId() {
            return firstId;
        }

        public void setFirstId(Integer firstId) {
            this.firstId = firstId;
        }

        public Integer getSecondId() {
            return secondId;
        }

        public void setSecondId(Integer secondId) {
            this.secondId = secondId;
        }

        public Integer getThirdId() {
            return thirdId;
        }

        public void setThirdId(Integer thirdId) {
            this.thirdId = thirdId;
        }
    }

    class WeChatGetTemplateListRespTemplateList {
        /**
         * 开发者上传草稿时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 版本号，开发者自定义字段
         */
        @JsonProperty("user_version")
        private String userVersion;
        /**
         * 版本描述 开发者自定义字段
         */
        @JsonProperty("user_desc")
        private String userDesc;
        /**
         * 模板 id
         */
        @JsonProperty("template_id")
        private Integer templateId;
        /**
         * 草稿 id
         */
        @JsonProperty("draft_id")
        private Integer draftId;
        /**
         * 开发小程序的appid
         */
        @JsonProperty("source_miniprogram_appid")
        private String sourceMiniprogramAppid;
        /**
         * 开发小程序的名称
         */
        @JsonProperty("source_miniprogram")
        private String sourceMiniprogram;
        /**
         * 0对应普通模板，1对应标准模板
         */
        @JsonProperty("template_type")
        private Integer templateType;
        /**
         * 标准模板的类目信息；如果是普通模板则值为空的数组
         */
        @JsonProperty("category_list")
        private List<WeChatGetTemplateListRespTemplateListCategoryList> categoryList;
        /**
         * 标准模板的场景标签；普通模板不返回该值
         */
        @JsonProperty("audit_scene")
        private Integer auditScene;
        /**
         * 标准模板的审核状态；普通模板不返回该值
         */
        @JsonProperty("audit_status")
        private Integer auditStatus;
        /**
         * 标准模板的审核驳回的原因，；普通模板不返回该值
         */
        @JsonProperty("reason")
        private String reason;

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getUserVersion() {
            return userVersion;
        }

        public void setUserVersion(String userVersion) {
            this.userVersion = userVersion;
        }

        public String getUserDesc() {
            return userDesc;
        }

        public void setUserDesc(String userDesc) {
            this.userDesc = userDesc;
        }

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }

        public Integer getDraftId() {
            return draftId;
        }

        public void setDraftId(Integer draftId) {
            this.draftId = draftId;
        }

        public String getSourceMiniprogramAppid() {
            return sourceMiniprogramAppid;
        }

        public void setSourceMiniprogramAppid(String sourceMiniprogramAppid) {
            this.sourceMiniprogramAppid = sourceMiniprogramAppid;
        }

        public String getSourceMiniprogram() {
            return sourceMiniprogram;
        }

        public void setSourceMiniprogram(String sourceMiniprogram) {
            this.sourceMiniprogram = sourceMiniprogram;
        }

        public Integer getTemplateType() {
            return templateType;
        }

        public void setTemplateType(Integer templateType) {
            this.templateType = templateType;
        }

        public List<WeChatGetTemplateListRespTemplateListCategoryList> getCategoryList() {
            return categoryList;
        }

        public void setCategoryList(List<WeChatGetTemplateListRespTemplateListCategoryList> categoryList) {
            this.categoryList = categoryList;
        }

        public Integer getAuditScene() {
            return auditScene;
        }

        public void setAuditScene(Integer auditScene) {
            this.auditScene = auditScene;
        }

        public Integer getAuditStatus() {
            return auditStatus;
        }

        public void setAuditStatus(Integer auditStatus) {
            this.auditStatus = auditStatus;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    class WeChatGetTemplateListResp extends WeChatBaseResp {
        /**
         * 模板信息列表
         */
        @JsonProperty("template_list")
        private List<WeChatGetTemplateListRespTemplateList> templateList;

        public List<WeChatGetTemplateListRespTemplateList> getTemplateList() {
            return templateList;
        }

        public void setTemplateList(List<WeChatGetTemplateListRespTemplateList> templateList) {
            this.templateList = templateList;
        }
    }

    class WeChatDeleteTemplateReq {
        /**
         * 要删除的模板 ID ，可通过获取模板列表接口获取。
         */
        @JsonProperty("template_id")
        private Integer templateId;

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }
    }

    class WeChatDeleteTemplateResp extends WeChatBaseResp {
    }
}
