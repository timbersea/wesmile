package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 小程序代码管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpCodeService {

    /**
     * 上传代码并生成体验版
     * 接口英文名：commit
     * 本接口用于上传第三方代开发小程序的代码并生成体验版。具体使用流程为：第三方平台需要先通过[addToTemplate接口]
     * (/doc/oplatform/openApi/thirdparty-management/template-management/api_addtotemplate)
     * 将草稿添加到代码模板库，然后从代码模板库中通过[getTemplateList接口](/doc/oplatform/openApi/thirdparty-management/template-management
     * /api_gettemplatelist)获取对应的模板 id（template_id），然后调
     */
    @POST("wxa/commit")
    WeChatCommitResp commit(
            @Body WeChatCommitReq req);

    /**
     * 获取已上传的代码页面列表
     * 接口英文名：getCodePage
     * 通过本接口可以获取由[commit接口](api_commit)上传代码的页面列表。
     */
    @GET("wxa/get_page")
    WeChatGetCodePageResp getCodePage();

    /**
     * 获取体验版二维码
     * 接口英文名：getTrialQRCode
     * 调用本接口可以获取小程序的体验版二维码。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/get_qrcode")
    WeChatGetTrialQRCodeResp getTrialQRCode(
            @Query("path") String path);

    /**
     * 提交代码审核
     * 接口英文名：submitAudit
     * 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/submit_audit")
    WeChatSubmitAuditResp submitAudit(
            @Body WeChatSubmitAuditReq req);

    /**
     * 查询审核单状态
     * 接口英文名：getAuditStatus
     * 通过接口[提交代码审核](api_submitaudit)后，调用本接口可以查询指定发布审核单的审核状态。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/get_auditstatus")
    WeChatGetAuditStatusResp getAuditStatus(
            @Body WeChatGetAuditStatusReq req);

    /**
     * 撤回代码审核
     * 接口英文名：undoAudit
     * 调用本接口可以撤回当前的代码审核单。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @GET("wxa/undocodeaudit")
    WeChatUndoAuditResp undoAudit();

    /**
     * 发布已通过审核的小程序
     * 接口英文名：release
     * 调用本接口可以发布最后一个审核通过的小程序代码版本。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/release")
    WeChatReleaseResp release();

    /**
     * 小程序版本回退
     * 接口英文名：revertCodeRelease
     * 调用本接口可以将小程序的线上版本进行回退。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/revertcoderelease")
    WeChatRevertCodeReleaseResp revertCodeRelease(
            @Query("action") String action,
            @Query("app_version") String appVersion);

    /**
     * 分阶段发布
     * 接口英文名：grayRelease
     * 发布小程序release接口是全量发布，会影响到现网的所有用户
     */
    @POST("wxa/grayrelease")
    WeChatGrayReleaseResp grayRelease(
            @Body WeChatGrayReleaseReq req);

    /**
     * 获取分阶段发布详情
     * 接口英文名：getGrayReleasePlan
     * 该接口用于查询当前分阶段发布详情
     */
    @GET("wxa/getgrayreleaseplan")
    WeChatGetGrayReleasePlanResp getGrayReleasePlan();

    /**
     * 设置小程序服务状态
     * 接口英文名：setVisitStatus
     * 本接口用于修改小程序服务状态（仅供第三方代小程序调用）
     */
    @POST("wxa/change_visitstatus")
    WeChatSetVisitStatusResp setVisitStatus(
            @Body WeChatSetVisitStatusReq req);

    /**
     * 取消分阶段发布
     * 接口英文名：revertGrayRelease
     * 在小程序分阶段发布期间，可以随时调用本接口取消分阶段发布
     */
    @GET("wxa/revertgrayrelease")
    WeChatRevertGrayReleaseResp revertGrayRelease();

    /**
     * 查询小程序服务状态
     * 接口英文名：getVisitStatus
     * 调用本接口可以查询小程序的服务状态。补充说明：该接口控制的服务状态信息对应的是mp控制台上的“暂停服务设置”所控制的小程序服务状态。
     */
    @POST("wxa/getvisitstatus")
    WeChatGetVisitStatusResp getVisitStatus();

    /**
     * 查询各版本用户占比
     * 接口英文名：getSupportVersion
     * 调用本接口可以查询小程序当前设置的最低基础库版本，以及小程序在各个基础库版本的用户占比。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/wxopen/getweappsupportversion")
    WeChatGetSupportVersionResp getSupportVersion();

    /**
     * 设置最低基础库版本
     * 接口英文名：setSupportVersion
     * 调用本接口可以设置小程序的最低基础库支持版本，可以通过“查询各版本用户占比”接口先查询当前小程序在各个基础库的用户占比辅助进行决策
     */
    @POST("cgi-bin/wxopen/setweappsupportversion")
    WeChatSetSupportVersionResp setSupportVersion(
            @Body WeChatSetSupportVersionReq req);

    /**
     * 查询服务商审核额度
     * 接口英文名：setCodeAuditQuota
     * 服务商可以调用该接口，查询当月平台分配的提审限额和剩余可提审次数，以及当月分配的审核加急次数和剩余加急次数。（所有旗下小程序共用该额度） 使用过程中如遇到问题，可在[开放平台服务商专区]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595</a>)发帖交流。
     * 若额度不足，需要申请提额，查看[第三方小程序提审quota](/doc/oplatform/Third-party_Platforms/2.0/troubleshooting/submit_quota.md)。
     */
    @GET("wxa/queryquota")
    WeChatSetCodeAuditQuotaResp setCodeAuditQuota();

    /**
     * 加急代码审核
     * 接口英文名：speedupCodeAudit
     * 有加急次数的第三方可以通过该接口，对已经提审的小程序进行加急操作，加急后的小程序预计2-12小时内审完。但是若代码中包含较复杂逻辑或其他特殊情况，可能会导致审核时间延长。使用过程中如遇到问题，可在[开放平台服务商专区]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595</a>)发帖交流。
     */
    @POST("wxa/speedupaudit")
    WeChatSpeedupCodeAuditResp speedupCodeAudit(
            @Body WeChatSpeedupCodeAuditReq req);

    /**
     * 查询小程序版本信息
     * 接口英文名：getVersionInfo
     * 调用本接口可以查询小程序的体验版和线上版本信息
     */
    @POST("wxa/getversioninfo")
    WeChatGetVersionInfoResp getVersionInfo();

    /**
     * 查询最新一次审核单状态
     * 接口英文名：getLatestAuditStatus
     * 调用本接口可以查询最新一次提审单的审核状态。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @GET("wxa/get_latest_auditstatus")
    WeChatGetLatestAuditStatusResp getLatestAuditStatus();

    /**
     * 上传提审素材
     * 接口英文名：uploadMediaToCodeAudit
     * 调用本接口可将小程序页面截图和操作录屏上传，[提审](api_submitaudit)时带上相关参数，可以帮助审核人员判断
     */
    @POST("wxa/uploadmedia")
    WeChatUploadMediaToCodeAuditResp uploadMediaToCodeAudit(
            @Body WeChatUploadMediaToCodeAuditReq req);

    /**
     * 获取隐私接口检测结果
     * 接口英文名：getCodePrivacyInfo
     * 该接口获得隐私接口检测结果
     */
    @GET("wxa/security/get_code_privacy_info")
    WeChatGetCodePrivacyInfoResp getCodePrivacyInfo();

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

    class WeChatCommitReq {
        /**
         * 代码库中的代码模板 ID，可通过getTemplateList接口获取代码模
         * 板template_id。
         */
        @JsonProperty("template_id")
        private Integer templateId;
        /**
         * 为了方便第三方平台的开发者引入 extAppid 的开发调试工作，引
         * 入ext.json配置文件概念，该参数则是用于控制ext.json配置文件
         * 的内容。关于该参数的补充说明请查看下方的"ext_json补充说明"
         * 。
         */
        @JsonProperty("ext_json")
        private String extJson;
        /**
         * 代码版本号，开发者可自定义（长度不要超过 64 个字符）
         */
        @JsonProperty("user_version")
        private String userVersion;
        /**
         * 代码描述，开发者可自定义
         */
        @JsonProperty("user_desc")
        private String userDesc;

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }

        public String getExtJson() {
            return extJson;
        }

        public void setExtJson(String extJson) {
            this.extJson = extJson;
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
    }

    class WeChatCommitResp extends WeChatBaseResp {
    }

    class WeChatGetCodePageResp extends WeChatBaseResp {
        /**
         * page_list 页面配置列表
         */
        @JsonProperty("page_list")
        private List<String> pageList;

        public List<String> getPageList() {
            return pageList;
        }

        public void setPageList(List<String> pageList) {
            this.pageList = pageList;
        }
    }

    class WeChatGetTrialQRCodeResp extends WeChatBaseResp {
    }

    class WeChatSubmitAuditReqItemList {
        /**
         * 小程序的页面，可通过"获取小程序的页面列表getCodePage"接口
         * 获得
         * 非必填
         */
        @JsonProperty("address")
        private String address;
        /**
         * 小程序的标签，用空格分隔，标签至多 10 个，标签长度至多 20
         * 非必填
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
         * 非必填
         */
        @JsonProperty("third_class")
        private String thirdClass;
        /**
         * 小程序页面的标题,标题长度至多 32
         * 非必填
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
         * 非必填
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

    class WeChatSubmitAuditReqPreviewInfo {
        /**
         * 录屏mediaid列表，可以通过上传提审素材获得
         */
        @JsonProperty("video_id_list")
        private List<Integer> videoIdList;
        /**
         * 截屏mediaid列表，可以通过上传提审素材接口获得
         */
        @JsonProperty("pic_id_list")
        private List<Integer> picIdList;

        public List<Integer> getVideoIdList() {
            return videoIdList;
        }

        public void setVideoIdList(List<Integer> videoIdList) {
            this.videoIdList = videoIdList;
        }

        public List<Integer> getPicIdList() {
            return picIdList;
        }

        public void setPicIdList(List<Integer> picIdList) {
            this.picIdList = picIdList;
        }
    }

    class WeChatSubmitAuditReqUgcDeclare {
        /**
         * UGC场景 0,不涉及用户生成内容, 1.用户资料,2.图片,3.视频,4.
         * 文本,5音频, 可多选,当scene填0时无需填写下列字段
         * 非必填
         */
        @JsonProperty("scene")
        private String scene;
        /**
         * 内容安全机制 1.使用平台建议的内容安全API,2.使用其他的内容
         * 审核产品,3.通过人工审核把关,4.未做内容审核把关
         * 非必填
         */
        @JsonProperty("method")
        private String method;
        /**
         * 当scene选其他时的说明,不超时256字
         * 非必填
         */
        @JsonProperty("other_scene_desc")
        private String otherSceneDesc;
        /**
         * 是否有审核团队, 0.无,1.有,默认0
         * 非必填
         */
        @JsonProperty("has_audit_team")
        private Integer hasAuditTeam;
        /**
         * 说明当前对UGC内容的审核机制,不超过256字
         * 非必填
         */
        @JsonProperty("audit_desc")
        private String auditDesc;

        public String getScene() {
            return scene;
        }

        public void setScene(String scene) {
            this.scene = scene;
        }

        public String getMethod() {
            return method;
        }

        public void setMethod(String method) {
            this.method = method;
        }

        public String getOtherSceneDesc() {
            return otherSceneDesc;
        }

        public void setOtherSceneDesc(String otherSceneDesc) {
            this.otherSceneDesc = otherSceneDesc;
        }

        public Integer getHasAuditTeam() {
            return hasAuditTeam;
        }

        public void setHasAuditTeam(Integer hasAuditTeam) {
            this.hasAuditTeam = hasAuditTeam;
        }

        public String getAuditDesc() {
            return auditDesc;
        }

        public void setAuditDesc(String auditDesc) {
            this.auditDesc = auditDesc;
        }
    }

    class WeChatSubmitAuditReq {
        /**
         * 审核项列表（选填，至多填写 5 项）；类目是必填的，且要填写
         * 已经在小程序配置好的类目。
         */
        @JsonProperty("item_list")
        private List<WeChatSubmitAuditReqItemList> itemList;
        /**
         * 反馈内容，至多 200 字
         * 非必填
         */
        @JsonProperty("feedback_info")
        private String feedbackInfo;
        /**
         * 用 | 分割的 media_id 列表，至多 5 张图片, 可以通过新增临时
         * 素材接口上传而得到
         * 非必填
         */
        @JsonProperty("feedback_stuff")
        private String feedbackStuff;
        /**
         * 小程序版本说明和功能解释
         * 非必填
         */
        @JsonProperty("version_desc")
        private String versionDesc;
        /**
         * 预览信息（小程序页面截图和操作录屏）
         * 非必填
         */
        @JsonProperty("preview_info")
        private WeChatSubmitAuditReqPreviewInfo previewInfo;
        /**
         * 用户生成内容场景（UGC）信息安全声明
         * 非必填
         */
        @JsonProperty("ugc_declare")
        private WeChatSubmitAuditReqUgcDeclare ugcDeclare;
        /**
         * 用于声明是否不使用“代码中检测出但是未配置的隐私相关接口”
         * 非必填
         */
        @JsonProperty("privacy_api_not_use")
        private Boolean privacyApiNotUse;
        /**
         * 订单中心path
         * 非必填
         */
        @JsonProperty("order_path")
        private String orderPath;

        public List<WeChatSubmitAuditReqItemList> getItemList() {
            return itemList;
        }

        public void setItemList(List<WeChatSubmitAuditReqItemList> itemList) {
            this.itemList = itemList;
        }

        public String getFeedbackInfo() {
            return feedbackInfo;
        }

        public void setFeedbackInfo(String feedbackInfo) {
            this.feedbackInfo = feedbackInfo;
        }

        public String getFeedbackStuff() {
            return feedbackStuff;
        }

        public void setFeedbackStuff(String feedbackStuff) {
            this.feedbackStuff = feedbackStuff;
        }

        public String getVersionDesc() {
            return versionDesc;
        }

        public void setVersionDesc(String versionDesc) {
            this.versionDesc = versionDesc;
        }

        public WeChatSubmitAuditReqPreviewInfo getPreviewInfo() {
            return previewInfo;
        }

        public void setPreviewInfo(WeChatSubmitAuditReqPreviewInfo previewInfo) {
            this.previewInfo = previewInfo;
        }

        public WeChatSubmitAuditReqUgcDeclare getUgcDeclare() {
            return ugcDeclare;
        }

        public void setUgcDeclare(WeChatSubmitAuditReqUgcDeclare ugcDeclare) {
            this.ugcDeclare = ugcDeclare;
        }

        public Boolean getPrivacyApiNotUse() {
            return privacyApiNotUse;
        }

        public void setPrivacyApiNotUse(Boolean privacyApiNotUse) {
            this.privacyApiNotUse = privacyApiNotUse;
        }

        public String getOrderPath() {
            return orderPath;
        }

        public void setOrderPath(String orderPath) {
            this.orderPath = orderPath;
        }
    }

    class WeChatSubmitAuditResp extends WeChatBaseResp {
        /**
         * 审核编号
         */
        @JsonProperty("auditid")
        private Integer auditid;

        public Integer getAuditid() {
            return auditid;
        }

        public void setAuditid(Integer auditid) {
            this.auditid = auditid;
        }
    }

    class WeChatGetAuditStatusReq {
        /**
         * 提交审核时获得的审核 id
         */
        @JsonProperty("auditid")
        private Integer auditid;

        public Integer getAuditid() {
            return auditid;
        }

        public void setAuditid(Integer auditid) {
            this.auditid = auditid;
        }
    }

    class WeChatGetAuditStatusResp extends WeChatBaseResp {
        /**
         * 审核状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 当 status = 1 时，返回的拒绝原因; status = 4 时，返回的延
         * 后原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 当 status = 1 时，会返回审核失败的小程序截图示例。用竖线分
         * 隔的 media_id 的列表，可通过获取永久素材接口拉取截图内容
         */
        @JsonProperty("screenshot")
        private String screenshot;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getScreenshot() {
            return screenshot;
        }

        public void setScreenshot(String screenshot) {
            this.screenshot = screenshot;
        }
    }

    class WeChatUndoAuditResp extends WeChatBaseResp {
    }

    class WeChatReleaseResp extends WeChatBaseResp {
    }

    class WeChatRevertCodeReleaseRespVersionList {
        /**
         * 小程序版本
         */
        @JsonProperty("app_version")
        private Integer appVersion;
        /**
         * 模板版本号，开发者自定义字段
         */
        @JsonProperty("user_version")
        private String userVersion;
        /**
         * 模板描述，开发者自定义字段
         */
        @JsonProperty("user_desc")
        private String userDesc;
        /**
         * 更新时间，时间戳
         */
        @JsonProperty("commit_time")
        private Integer commitTime;

        public Integer getAppVersion() {
            return appVersion;
        }

        public void setAppVersion(Integer appVersion) {
            this.appVersion = appVersion;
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

        public Integer getCommitTime() {
            return commitTime;
        }

        public void setCommitTime(Integer commitTime) {
            this.commitTime = commitTime;
        }
    }

    class WeChatRevertCodeReleaseResp extends WeChatBaseResp {
        /**
         * 模板信息列表。当action=get_history_version，才会返回。
         */
        @JsonProperty("version_list")
        private WeChatRevertCodeReleaseRespVersionList versionList;

        public WeChatRevertCodeReleaseRespVersionList getVersionList() {
            return versionList;
        }

        public void setVersionList(WeChatRevertCodeReleaseRespVersionList versionList) {
            this.versionList = versionList;
        }
    }

    class WeChatGrayReleaseReq {
        /**
         * 灰度的百分比 0 ~ 100 的整数。如果gray_percentage=0，suppor
         * t_experiencer_first与support_debuger_first二选一必填
         */
        @JsonProperty("gray_percentage")
        private Integer grayPercentage;
        /**
         * true表示支持按项目成员灰度，默认是false
         * 非必填
         */
        @JsonProperty("support_debuger_first")
        private Boolean supportDebugerFirst;
        /**
         * true表示支持按体验成员灰度，默认是false
         * 非必填
         */
        @JsonProperty("support_experiencer_first")
        private Boolean supportExperiencerFirst;

        public Integer getGrayPercentage() {
            return grayPercentage;
        }

        public void setGrayPercentage(Integer grayPercentage) {
            this.grayPercentage = grayPercentage;
        }

        public Boolean getSupportDebugerFirst() {
            return supportDebugerFirst;
        }

        public void setSupportDebugerFirst(Boolean supportDebugerFirst) {
            this.supportDebugerFirst = supportDebugerFirst;
        }

        public Boolean getSupportExperiencerFirst() {
            return supportExperiencerFirst;
        }

        public void setSupportExperiencerFirst(Boolean supportExperiencerFirst) {
            this.supportExperiencerFirst = supportExperiencerFirst;
        }
    }

    class WeChatGrayReleaseResp extends WeChatBaseResp {
    }

    class WeChatGetGrayReleasePlanRespGrayReleasePlan {
        /**
         * 0:初始状态 1:执行中 2:暂停中 3:执行完毕 4:被删除
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 分阶段发布计划的创建时间
         */
        @JsonProperty("create_timestamp")
        private Integer createTimestamp;
        /**
         * 当前的灰度比例
         */
        @JsonProperty("gray_percentage")
        private Integer grayPercentage;
        /**
         * true表示支持按项目成员灰度
         */
        @JsonProperty("support_debuger_first")
        private Boolean supportDebugerFirst;
        /**
         * true表示支持按体验成员灰度
         */
        @JsonProperty("support_experiencer_first")
        private Boolean supportExperiencerFirst;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getCreateTimestamp() {
            return createTimestamp;
        }

        public void setCreateTimestamp(Integer createTimestamp) {
            this.createTimestamp = createTimestamp;
        }

        public Integer getGrayPercentage() {
            return grayPercentage;
        }

        public void setGrayPercentage(Integer grayPercentage) {
            this.grayPercentage = grayPercentage;
        }

        public Boolean getSupportDebugerFirst() {
            return supportDebugerFirst;
        }

        public void setSupportDebugerFirst(Boolean supportDebugerFirst) {
            this.supportDebugerFirst = supportDebugerFirst;
        }

        public Boolean getSupportExperiencerFirst() {
            return supportExperiencerFirst;
        }

        public void setSupportExperiencerFirst(Boolean supportExperiencerFirst) {
            this.supportExperiencerFirst = supportExperiencerFirst;
        }
    }

    class WeChatGetGrayReleasePlanResp extends WeChatBaseResp {
        /**
         * 分阶段发布计划详情
         */
        @JsonProperty("gray_release_plan")
        private WeChatGetGrayReleasePlanRespGrayReleasePlan grayReleasePlan;

        public WeChatGetGrayReleasePlanRespGrayReleasePlan getGrayReleasePlan() {
            return grayReleasePlan;
        }

        public void setGrayReleasePlan(WeChatGetGrayReleasePlanRespGrayReleasePlan grayReleasePlan) {
            this.grayReleasePlan = grayReleasePlan;
        }
    }

    class WeChatSetVisitStatusReq {
        /**
         * 设置可访问状态，发布后默认可访问，close 为不可见，open 为
         * 可见
         */
        @JsonProperty("action")
        private String action;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }
    }

    class WeChatSetVisitStatusResp extends WeChatBaseResp {
    }

    class WeChatRevertGrayReleaseResp extends WeChatBaseResp {
    }

    class WeChatGetVisitStatusResp extends WeChatBaseResp {
        /**
         * 服务状态。0表示已暂停服务（包含主动暂停服务违规被暂停服务
         * ）。1表示未暂停服务。
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetSupportVersionRespUvInfoItems {
        /**
         * 基础库版本号
         */
        @JsonProperty("version")
        private String version;
        /**
         * 该版本用户占比
         */
        @JsonProperty("percentage")
        private Integer percentage;

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public Integer getPercentage() {
            return percentage;
        }

        public void setPercentage(Integer percentage) {
            this.percentage = percentage;
        }
    }

    class WeChatGetSupportVersionRespUvInfo {
        /**
         * 版本的用户占比列表
         */
        @JsonProperty("items")
        private List<WeChatGetSupportVersionRespUvInfoItems> items;

        public List<WeChatGetSupportVersionRespUvInfoItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatGetSupportVersionRespUvInfoItems> items) {
            this.items = items;
        }
    }

    class WeChatGetSupportVersionResp extends WeChatBaseResp {
        /**
         * 当前版本
         */
        @JsonProperty("now_version")
        private String nowVersion;
        /**
         * 版本的用户占比列表
         */
        @JsonProperty("uv_info")
        private WeChatGetSupportVersionRespUvInfo uvInfo;

        public String getNowVersion() {
            return nowVersion;
        }

        public void setNowVersion(String nowVersion) {
            this.nowVersion = nowVersion;
        }

        public WeChatGetSupportVersionRespUvInfo getUvInfo() {
            return uvInfo;
        }

        public void setUvInfo(WeChatGetSupportVersionRespUvInfo uvInfo) {
            this.uvInfo = uvInfo;
        }
    }

    class WeChatSetSupportVersionReq {
        /**
         * 为已发布的基础库版本号
         */
        @JsonProperty("version")
        private String version;

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }
    }

    class WeChatSetSupportVersionResp extends WeChatBaseResp {
    }

    class WeChatSetCodeAuditQuotaResp extends WeChatBaseResp {
        /**
         * quota剩余值
         */
        @JsonProperty("rest")
        private Integer rest;
        /**
         * 当月分配quota
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 剩余加急次数
         */
        @JsonProperty("speedup_rest")
        private Integer speedupRest;
        /**
         * 当月分配加急次数
         */
        @JsonProperty("speedup_limit")
        private Integer speedupLimit;

        public Integer getRest() {
            return rest;
        }

        public void setRest(Integer rest) {
            this.rest = rest;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getSpeedupRest() {
            return speedupRest;
        }

        public void setSpeedupRest(Integer speedupRest) {
            this.speedupRest = speedupRest;
        }

        public Integer getSpeedupLimit() {
            return speedupLimit;
        }

        public void setSpeedupLimit(Integer speedupLimit) {
            this.speedupLimit = speedupLimit;
        }
    }

    class WeChatSpeedupCodeAuditReq {
        /**
         * 审核单ID
         */
        @JsonProperty("auditid")
        private Integer auditid;

        public Integer getAuditid() {
            return auditid;
        }

        public void setAuditid(Integer auditid) {
            this.auditid = auditid;
        }
    }

    class WeChatSpeedupCodeAuditResp extends WeChatBaseResp {
    }

    class WeChatGetVersionInfoRespExpInfo {
        /**
         * 提交体验版的时间
         */
        @JsonProperty("exp_time")
        private Integer expTime;
        /**
         * 体验版版本信息
         */
        @JsonProperty("exp_version")
        private String expVersion;
        /**
         * 体验版版本描述
         */
        @JsonProperty("exp_desc")
        private String expDesc;

        public Integer getExpTime() {
            return expTime;
        }

        public void setExpTime(Integer expTime) {
            this.expTime = expTime;
        }

        public String getExpVersion() {
            return expVersion;
        }

        public void setExpVersion(String expVersion) {
            this.expVersion = expVersion;
        }

        public String getExpDesc() {
            return expDesc;
        }

        public void setExpDesc(String expDesc) {
            this.expDesc = expDesc;
        }
    }

    class WeChatGetVersionInfoRespReleaseInfo {
        /**
         * 发布线上版的时间
         */
        @JsonProperty("release_time")
        private Integer releaseTime;
        /**
         * 线上版版本信息
         */
        @JsonProperty("release_version")
        private String releaseVersion;
        /**
         * 线上版本描述
         */
        @JsonProperty("release_desc")
        private String releaseDesc;

        public Integer getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(Integer releaseTime) {
            this.releaseTime = releaseTime;
        }

        public String getReleaseVersion() {
            return releaseVersion;
        }

        public void setReleaseVersion(String releaseVersion) {
            this.releaseVersion = releaseVersion;
        }

        public String getReleaseDesc() {
            return releaseDesc;
        }

        public void setReleaseDesc(String releaseDesc) {
            this.releaseDesc = releaseDesc;
        }
    }

    class WeChatGetVersionInfoResp extends WeChatBaseResp {
        /**
         * 体验版信息
         */
        @JsonProperty("exp_info")
        private WeChatGetVersionInfoRespExpInfo expInfo;
        /**
         * 线上版信息
         */
        @JsonProperty("release_info")
        private WeChatGetVersionInfoRespReleaseInfo releaseInfo;

        public WeChatGetVersionInfoRespExpInfo getExpInfo() {
            return expInfo;
        }

        public void setExpInfo(WeChatGetVersionInfoRespExpInfo expInfo) {
            this.expInfo = expInfo;
        }

        public WeChatGetVersionInfoRespReleaseInfo getReleaseInfo() {
            return releaseInfo;
        }

        public void setReleaseInfo(WeChatGetVersionInfoRespReleaseInfo releaseInfo) {
            this.releaseInfo = releaseInfo;
        }
    }

    class WeChatGetLatestAuditStatusResp extends WeChatBaseResp {
        /**
         * 最新的审核id
         */
        @JsonProperty("auditid")
        private Integer auditid;
        /**
         * 审核状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 当审核被拒绝时，返回的拒绝原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 当审核被拒绝时，会返回审核失败的小程序截图示例。用 竖线I
         * 分隔的 media_id 的列表，可通过获取永久素材接口拉取截图内容
         */
        @JsonProperty("screenshot")
        private String screenshot;
        /**
         * 审核版本
         */
        @JsonProperty("user_version")
        private String userVersion;
        /**
         * 版本描述
         */
        @JsonProperty("user_desc")
        private String userDesc;
        /**
         * 时间戳，提交审核的时间
         */
        @JsonProperty("submit_audit_time")
        private Integer submitAuditTime;

        public Integer getAuditid() {
            return auditid;
        }

        public void setAuditid(Integer auditid) {
            this.auditid = auditid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getScreenshot() {
            return screenshot;
        }

        public void setScreenshot(String screenshot) {
            this.screenshot = screenshot;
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

        public Integer getSubmitAuditTime() {
            return submitAuditTime;
        }

        public void setSubmitAuditTime(Integer submitAuditTime) {
            this.submitAuditTime = submitAuditTime;
        }
    }

    class WeChatUploadMediaToCodeAuditReq {
        /**
         * 图片（image）: 2M，支持PNG\JPEG\JPG\GIF格式 视频（video）
         * ：10MB，支持MP4格式 完成素材上传后，使用返回的mediaid，可
         * 以在提审接口通过post preview_info完成图片和视频上传。 注意
         * ：返回的 mediaid 有效期是三天，过期需要重新上传
         */
        @JsonProperty("media")
        private String media;

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatUploadMediaToCodeAuditResp extends WeChatBaseResp {
        /**
         * 类型
         */
        @JsonProperty("type")
        private String type;
        /**
         * 媒体id
         */
        @JsonProperty("mediaid")
        private String mediaid;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getMediaid() {
            return mediaid;
        }

        public void setMediaid(String mediaid) {
            this.mediaid = mediaid;
        }
    }

    class WeChatGetCodePrivacyInfoResp extends WeChatBaseResp {
        /**
         * 没权限的隐私接口的api英文名
         */
        @JsonProperty("without_auth_list")
        private List<String> withoutAuthList;
        /**
         * 没配置的隐私接口的api英文名
         */
        @JsonProperty("without_conf_list")
        private List<String> withoutConfList;

        public List<String> getWithoutAuthList() {
            return withoutAuthList;
        }

        public void setWithoutAuthList(List<String> withoutAuthList) {
            this.withoutAuthList = withoutAuthList;
        }

        public List<String> getWithoutConfList() {
            return withoutConfList;
        }

        public void setWithoutConfList(List<String> withoutConfList) {
            this.withoutConfList = withoutConfList;
        }
    }
}
