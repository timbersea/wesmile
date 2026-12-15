package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 地理位置接口申请接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpPrivacyInterfaceService {

    /**
     * 申请地理位置接口
     * 接口英文名：applyPrivacyInterface
     * 该接口用于申请地理位置接口
     */
    @POST("wxa/security/apply_privacy_interface")
    WeChatApplyPrivacyInterfaceResp applyPrivacyInterface(
            @Body WeChatApplyPrivacyInterfaceReq req);

    /**
     * 获取地理位置接口列表
     * 接口英文名：getPrivacyInterface
     * 该接口用于获取“需申请并审核通过”后才可使用的接口列表
     */
    @GET("wxa/security/get_privacy_interface")
    WeChatGetPrivacyInterfaceResp getPrivacyInterface();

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

    class WeChatApplyPrivacyInterfaceReq {
        /**
         * 申请的 api 英文名，例如wx.choosePoi，严格区分大小写
         */
        @JsonProperty("api_name")
        private String apiName;
        /**
         * 申请说原因，不超过300个字符；需要以utf-8编码提交，否则会出
         * 现审核失败
         */
        @JsonProperty("content")
        private String content;
        /**
         * (辅助网页)例如，上传官网网页链接用于辅助审核；url_list、pi
         * c_list、video_list三选一填写
         * 非必填
         */
        @JsonProperty("url_list")
        private List<String> urlList;
        /**
         * (辅助图片)填写图片的url ，最多10个；url_list、pic_list、vi
         * deo_list三选一填写
         * 非必填
         */
        @JsonProperty("pic_list")
        private List<String> picList;
        /**
         * (辅助视频)填写视频的链接 ，最多支持1个；视频格式只支持mp4
         * 格式；url_list、pic_list、video_list三选一填写
         * 非必填
         */
        @JsonProperty("video_list")
        private List<String> videoList;

        public String getApiName() {
            return apiName;
        }

        public void setApiName(String apiName) {
            this.apiName = apiName;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public List<String> getUrlList() {
            return urlList;
        }

        public void setUrlList(List<String> urlList) {
            this.urlList = urlList;
        }

        public List<String> getPicList() {
            return picList;
        }

        public void setPicList(List<String> picList) {
            this.picList = picList;
        }

        public List<String> getVideoList() {
            return videoList;
        }

        public void setVideoList(List<String> videoList) {
            this.videoList = videoList;
        }
    }

    class WeChatApplyPrivacyInterfaceResp extends WeChatBaseResp {
        /**
         * 审核id
         */
        @JsonProperty("audit_id")
        private Integer auditId;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatGetPrivacyInterfaceRespInterfaceList {
        /**
         * api 英文名
         */
        @JsonProperty("api_name")
        private String apiName;
        /**
         * api 中文名
         */
        @JsonProperty("api_ch_name")
        private String apiChName;
        /**
         * api描述
         */
        @JsonProperty("api_desc")
        private String apiDesc;
        /**
         * 申请时间 ，该字段发起申请后才会有
         */
        @JsonProperty("apply_time")
        private Integer applyTime;
        /**
         * 接口状态，该字段发起申请后才会有
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 申请单号，该字段发起申请后才会有
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 申请被驳回原因或者无权限，该字段申请驳回时才会有
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * api文档链接
         */
        @JsonProperty("api_link")
        private String apiLink;
        /**
         * 分组名
         */
        @JsonProperty("group_name")
        private String groupName;

        public String getApiName() {
            return apiName;
        }

        public void setApiName(String apiName) {
            this.apiName = apiName;
        }

        public String getApiChName() {
            return apiChName;
        }

        public void setApiChName(String apiChName) {
            this.apiChName = apiChName;
        }

        public String getApiDesc() {
            return apiDesc;
        }

        public void setApiDesc(String apiDesc) {
            this.apiDesc = apiDesc;
        }

        public Integer getApplyTime() {
            return applyTime;
        }

        public void setApplyTime(Integer applyTime) {
            this.applyTime = applyTime;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getApiLink() {
            return apiLink;
        }

        public void setApiLink(String apiLink) {
            this.apiLink = apiLink;
        }

        public String getGroupName() {
            return groupName;
        }

        public void setGroupName(String groupName) {
            this.groupName = groupName;
        }
    }

    class WeChatGetPrivacyInterfaceResp extends WeChatBaseResp {
        /**
         * 地理位置相关隐私接口
         */
        @JsonProperty("interface_list")
        private List<WeChatGetPrivacyInterfaceRespInterfaceList> interfaceList;

        public List<WeChatGetPrivacyInterfaceRespInterfaceList> getInterfaceList() {
            return interfaceList;
        }

        public void setInterfaceList(List<WeChatGetPrivacyInterfaceRespInterfaceList> interfaceList) {
            this.interfaceList = interfaceList;
        }
    }
}
