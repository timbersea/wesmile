package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 小程序备案接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpIcpFilingService {

    /**
     * 查询人脸核身任务状态
     * 接口英文名：queryIcpVerifyTask
     * 该接口用于查询人脸核身任务的状态和结果。流程可参考[服务商代备案指引](/doc/oplatform/Third-party_Platforms/2.0/product/record.md)或[服务商代认证及备案介绍]
     * (/doc/oplatform/Third-party_Platforms/2.0/product/wxverifyicp.md)。 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @POST("wxa/icp/query_icp_verifytask")
    WeChatQueryIcpVerifyTaskResp queryIcpVerifyTask(
            @Body WeChatQueryIcpVerifyTaskReq req);

    /**
     * 发起小程序管理员人脸核身
     * 接口英文名：createIcpVerifyTask
     * 发起备案小程序管理员人脸核身，调用该接口时会向小程序的管理员发送一条备案人脸核身通知，管理员点击该通知即可进行人脸核身。待管理员完成核身之后，平台会推送人脸核身完成事件到服务商服务器，服务商也可以使用查询人脸核身任务状态接口来轮询任务状态和结果。 本接口也可在一步申请小程序认证及备案时（详情请参考[服务商代认证及备案介绍](/doc/oplatform/Third-party_Platforms/2.0/product/wxverifyicp.md)），用于完成小程序管理员授权、人脸核身以及短信核验。 使用过程中如遇到问题，可在[小程序备案](<a href="https://developers.weixin">https://developers.weixin</a>
     */
    @POST("wxa/icp/create_icp_verifytask")
    WeChatCreateIcpVerifyTaskResp createIcpVerifyTask(
            @Body WeChatCreateIcpVerifyTaskReq req);

    /**
     * 上传小程序备案媒体材料
     * 接口英文名：uploadIcpMedia
     * 备案小程序需要提交图片或视频媒体材料，使用该接口完成媒体材料上传。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @POST("wxa/icp/upload_icp_media")
    WeChatUploadIcpMediaResp uploadIcpMedia(
            @Body WeChatUploadIcpMediaReq req);

    /**
     * 撤回小程序备案申请
     * 接口英文名：cancelApplyIcpFiling
     * 使用该接口撤回正在流程中的备案申请。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @POST("wxa/icp/cancel_apply_icp_filing")
    WeChatCancelApplyIcpFilingResp cancelApplyIcpFiling();

    /**
     * 申请小程序备案
     * 接口英文名：applyIcpFiling
     * 使用该接口申请小程序备案。该接口使用的媒体材料都是通过"[上传小程序备案媒体材料](api_uploadicpmedia)"接口返回的media_id。使用过程中如遇到问题，可在[小程序备案]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159</a>)专区发帖交流
     */
    @POST("wxa/icp/apply_icp_filing")
    WeChatApplyIcpFilingResp applyIcpFiling(
            @Body WeChatApplyIcpFilingReq req);

    /**
     * 注销小程序备案
     * 接口英文名：cancelIcpfiling
     * 使用该接口注销已经备案好的小程序备案。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @POST("wxa/icp/cancel_icp_filing")
    WeChatCancelIcpfilingResp cancelIcpfiling(
            @Body WeChatCancelIcpfilingReq req);

    /**
     * 获取小程序备案状态及驳回原因
     * 接口英文名：getIcpEntranceInfo
     * 使用该接口获取小程序备案状态，如果小程序未备案通过，则返回其驳回原因。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/get_icp_entrance_info")
    WeChatGetIcpEntranceInfoResp getIcpEntranceInfo();

    /**
     * 获取小程序已备案详情
     * 接口英文名：getOnlineIcpOrder
     * 使用该接口获取小程序已备案详情。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/get_online_icp_order")
    WeChatGetOnlineIcpOrderResp getOnlineIcpOrder();

    /**
     * 获取小程序服务内容类型
     * 接口英文名：queryIcpServiceContentTypes
     * 使用该接口获取小程序服务内容类型定义。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/query_icp_service_content_types")
    WeChatQueryIcpServiceContentTypesResp queryIcpServiceContentTypes();

    /**
     * 获取证件类型
     * 接口英文名：queryIcpCertificateTypes
     * 使用该接口获取证件类型定义。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/query_icp_certificate_types")
    WeChatQueryIcpCertificateTypesResp queryIcpCertificateTypes();

    /**
     * 获取区域信息
     * 接口英文名：queryIcpDistrictCode
     * 使用该接口查询省市区的区域信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/query_icp_district_code")
    WeChatQueryIcpDistrictCodeResp queryIcpDistrictCode();

    /**
     * 获取前置审批项类型
     * 接口英文名：queryIcpNrlxTypes
     * 使用该接口获取小程序备案前置审批项类型定义。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/query_icp_nrlx_types")
    WeChatQueryIcpNrlxTypesResp queryIcpNrlxTypes();

    /**
     * 获取单位性质
     * 接口英文名：queryIcpSubjectTypes
     * 使用该接口获取单位性质定义。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/3398116438949937159">小程序备案</a>专区发帖交流
     */
    @GET("wxa/icp/query_icp_subject_types")
    WeChatQueryIcpSubjectTypesResp queryIcpSubjectTypes();

    /**
     * 获取小程序备案媒体材料
     * 接口英文名：getIcpMedia
     * 用于小程序备案过程中获取所上传的图片或视频媒体材料。
     */
    @GET("wxa/icp/get_icp_media")
    WeChatGetIcpMediaResp getIcpMedia(
            @Query("media_id") String mediaId);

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

    class WeChatQueryIcpVerifyTaskReq {
        /**
         * 人脸核身任务id，示例值： INLINECODE_2
         */
        @JsonProperty("task_id")
        private String taskId;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatQueryIcpVerifyTaskResp extends WeChatBaseResp {
        /**
         * 人脸核身任务是否已完成
         */
        @JsonProperty("is_finish")
        private Boolean isFinish;
        /**
         * 任务状态枚举：0. 未开始；1. 等待中；2. 失败；3. 成功。返回
         * 的  INLINECODE_4  字段为  INLINECODE_5  时， INLINECODE_6
         * 才是最终状态。
         */
        @JsonProperty("face_status")
        private Integer faceStatus;
        /**
         * 发起时  INLINECODE_7  填  INLINECODE_8  时有效：9. 认证短
         * 信核验通过。
         */
        @JsonProperty("along_with_auth_result")
        private Integer alongWithAuthResult;

        public Boolean getIsFinish() {
            return isFinish;
        }

        public void setIsFinish(Boolean isFinish) {
            this.isFinish = isFinish;
        }

        public Integer getFaceStatus() {
            return faceStatus;
        }

        public void setFaceStatus(Integer faceStatus) {
            this.faceStatus = faceStatus;
        }

        public Integer getAlongWithAuthResult() {
            return alongWithAuthResult;
        }

        public void setAlongWithAuthResult(Integer alongWithAuthResult) {
            this.alongWithAuthResult = alongWithAuthResult;
        }
    }

    class WeChatCreateIcpVerifyTaskReq {
        /**
         * 小程序认证及备案二合一场景，填  INLINECODE_2 ，否则为小程
         * 序备案场景。默认值为  INLINECODE_3 。
         * 非必填
         */
        @JsonProperty("along_with_auth")
        private Boolean alongWithAuth;

        public Boolean getAlongWithAuth() {
            return alongWithAuth;
        }

        public void setAlongWithAuth(Boolean alongWithAuth) {
            this.alongWithAuth = alongWithAuth;
        }
    }

    class WeChatCreateIcpVerifyTaskResp extends WeChatBaseResp {
        /**
         * 人脸核验任务id
         */
        @JsonProperty("task_id")
        private String taskId;
        /**
         * 人脸核验任务url， INLINECODE_5  填  INLINECODE_6  时返回。
         */
        @JsonProperty("verify_url")
        private String verifyUrl;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }

        public String getVerifyUrl() {
            return verifyUrl;
        }

        public void setVerifyUrl(String verifyUrl) {
            this.verifyUrl = verifyUrl;
        }
    }

    class WeChatUploadIcpMediaReq {
        /**
         * 媒体材料类型。目前支持两种：图片( INLINECODE_2 )和视频( IN
         * LINECODE_3 )，示例值： INLINECODE_4
         */
        @JsonProperty("type")
        private String type;
        /**
         * 证件类型(参考：获取证件类型)，如果上传的是证件媒体材料，则
         * 必填，示例值： INLINECODE_5
         * 非必填
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 媒体材料所属的备案字段名(参考：申请小程序备案接口)，如要用
         * 于多个备案字段，则填写其中一个字段名即可。例如：要上传身份
         * 证头像面照片作为备案主体负责人和小程序负责人的证件照正面，
         * 就填写  INLINECODE_6
         */
        @JsonProperty("icp_order_field")
        private String icpOrderField;
        /**
         * 待上传的图片或视频的二进制内容
         */
        @JsonProperty("media")
        private String media;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getIcpOrderField() {
            return icpOrderField;
        }

        public void setIcpOrderField(String icpOrderField) {
            this.icpOrderField = icpOrderField;
        }

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatUploadIcpMediaResp extends WeChatBaseResp {
        /**
         * 媒体材料类型。目前支持两种：图片( INLINECODE_8 )和视频( IN
         * LINECODE_9 )，示例值： INLINECODE_10
         */
        @JsonProperty("type")
        private String type;
        /**
         * 媒体id，示例值： INLINECODE_11
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 创建时间，UNIX时间戳，示例值： INLINECODE_12
         */
        @JsonProperty("created_at")
        private Integer createdAt;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public Integer getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(Integer createdAt) {
            this.createdAt = createdAt;
        }
    }

    class WeChatCancelApplyIcpFilingResp extends WeChatBaseResp {
    }

    class WeChatApplyIcpFilingReqIcpSubjectBaseInfo {
        /**
         * 主体性质，示例值： INLINECODE_6
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 主办单位名称，示例值： INLINECODE_7
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备案省份，使用省份代码，示例值： INLINECODE_8 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("province")
        private String province;
        /**
         * 备案城市，使用城市代码，示例值： INLINECODE_9 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("city")
        private String city;
        /**
         * 备案县区，使用县区代码，示例值： INLINECODE_10 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("district")
        private String district;
        /**
         * 通讯地址，必须属于备案省市区，地址开头的省市区不用填入，例
         * 如：通信地址为“北京市朝阳区高碑店路181号1栋12345室”时，
         * 只需要填写  INLINECODE_11  即可
         */
        @JsonProperty("address")
        private String address;
        /**
         * 主体信息备注，根据需要，如实填写
         * 非必填
         */
        @JsonProperty("comment")
        private String comment;
        /**
         * 主体备案号，示例值：粤B2-20090059（申请小程序备案时不用填
         * 写，查询已备案详情时会返回）
         * 非必填
         */
        @JsonProperty("record_number")
        private String recordNumber;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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

        public String getDistrict() {
            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public String getRecordNumber() {
            return recordNumber;
        }

        public void setRecordNumber(String recordNumber) {
            this.recordNumber = recordNumber;
        }
    }

    class WeChatApplyIcpFilingReqIcpSubjectPersonalInfo {
        /**
         * 临时居住证明照片 media_id，个人备案且非本省人员，需要提供
         * 居住证、暂住证、社保证明、房产证等临时居住证明，示例值： I
         * NLINECODE_13
         * 非必填
         */
        @JsonProperty("residence_permit")
        private String residencePermit;

        public String getResidencePermit() {
            return residencePermit;
        }

        public void setResidencePermit(String residencePermit) {
            this.residencePermit = residencePermit;
        }
    }

    class WeChatApplyIcpFilingReqIcpSubjectOrganizeInfo {
        /**
         * 主体证件类型，示例值： INLINECODE_15 (参考：获取证件类型接
         * 口)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 主体证件号码，示例值： INLINECODE_16
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 主体证件住所，示例值： INLINECODE_17
         */
        @JsonProperty("certificate_address")
        private String certificateAddress;
        /**
         * 主体证件照片 media_id，如果小程序主体为非个人类型，则必填
         * ，示例值： INLINECODE_18
         * 非必填
         */
        @JsonProperty("certificate_photo")
        private String certificatePhoto;

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateAddress() {
            return certificateAddress;
        }

        public void setCertificateAddress(String certificateAddress) {
            this.certificateAddress = certificateAddress;
        }

        public String getCertificatePhoto() {
            return certificatePhoto;
        }

        public void setCertificatePhoto(String certificatePhoto) {
            this.certificatePhoto = certificatePhoto;
        }
    }

    class WeChatApplyIcpFilingReqIcpSubjectPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_20
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_21
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_22
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_23
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_24 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_25
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_26
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_27 ，示例值： INLINECODE_28
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_29
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_30
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_31
         * 非必填
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_32
         * 非必填
         */
        @JsonProperty("verify_task_id")
        private String verifyTaskId;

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

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEmergencyContact() {
            return emergencyContact;
        }

        public void setEmergencyContact(String emergencyContact) {
            this.emergencyContact = emergencyContact;
        }

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateValidityDateStart() {
            return certificateValidityDateStart;
        }

        public void setCertificateValidityDateStart(String certificateValidityDateStart) {
            this.certificateValidityDateStart = certificateValidityDateStart;
        }

        public String getCertificateValidityDateEnd() {
            return certificateValidityDateEnd;
        }

        public void setCertificateValidityDateEnd(String certificateValidityDateEnd) {
            this.certificateValidityDateEnd = certificateValidityDateEnd;
        }

        public String getCertificatePhotoFront() {
            return certificatePhotoFront;
        }

        public void setCertificatePhotoFront(String certificatePhotoFront) {
            this.certificatePhotoFront = certificatePhotoFront;
        }

        public String getCertificatePhotoBack() {
            return certificatePhotoBack;
        }

        public void setCertificatePhotoBack(String certificatePhotoBack) {
            this.certificatePhotoBack = certificatePhotoBack;
        }

        public String getAuthorizationLetter() {
            return authorizationLetter;
        }

        public void setAuthorizationLetter(String authorizationLetter) {
            this.authorizationLetter = authorizationLetter;
        }

        public String getVerifyTaskId() {
            return verifyTaskId;
        }

        public void setVerifyTaskId(String verifyTaskId) {
            this.verifyTaskId = verifyTaskId;
        }
    }

    class WeChatApplyIcpFilingReqIcpSubjectLegalPersonInfo {
        /**
         * 法人代表姓名，示例值： INLINECODE_34
         */
        @JsonProperty("name")
        private String name;
        /**
         * 法人证件号码，示例值： INLINECODE_35
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }
    }

    class WeChatApplyIcpFilingReqIcpSubject {
        /**
         * 主体基本信息
         */
        @JsonProperty("base_info")
        private WeChatApplyIcpFilingReqIcpSubjectBaseInfo baseInfo;
        /**
         * 个人主体额外信息
         * 非必填
         */
        @JsonProperty("personal_info")
        private WeChatApplyIcpFilingReqIcpSubjectPersonalInfo personalInfo;
        /**
         * 主体额外信息（个人备案时，如果存在与主体负责人信息相同的字
         * 段，则填入相同的值）
         */
        @JsonProperty("organize_info")
        private WeChatApplyIcpFilingReqIcpSubjectOrganizeInfo organizeInfo;
        /**
         * 主体负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatApplyIcpFilingReqIcpSubjectPrincipalInfo principalInfo;
        /**
         * 法人信息（非个人备案，且主体负责人不是法人时，必填）
         * 非必填
         */
        @JsonProperty("legal_person_info")
        private WeChatApplyIcpFilingReqIcpSubjectLegalPersonInfo legalPersonInfo;

        public WeChatApplyIcpFilingReqIcpSubjectBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatApplyIcpFilingReqIcpSubjectBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatApplyIcpFilingReqIcpSubjectPersonalInfo getPersonalInfo() {
            return personalInfo;
        }

        public void setPersonalInfo(WeChatApplyIcpFilingReqIcpSubjectPersonalInfo personalInfo) {
            this.personalInfo = personalInfo;
        }

        public WeChatApplyIcpFilingReqIcpSubjectOrganizeInfo getOrganizeInfo() {
            return organizeInfo;
        }

        public void setOrganizeInfo(WeChatApplyIcpFilingReqIcpSubjectOrganizeInfo organizeInfo) {
            this.organizeInfo = organizeInfo;
        }

        public WeChatApplyIcpFilingReqIcpSubjectPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatApplyIcpFilingReqIcpSubjectPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }

        public WeChatApplyIcpFilingReqIcpSubjectLegalPersonInfo getLegalPersonInfo() {
            return legalPersonInfo;
        }

        public void setLegalPersonInfo(WeChatApplyIcpFilingReqIcpSubjectLegalPersonInfo legalPersonInfo) {
            this.legalPersonInfo = legalPersonInfo;
        }
    }

    class WeChatApplyIcpFilingReqIcpAppletsBaseInfoNrlxDetails {
        /**
         * 前置审批类型，示例值： INLINECODE_39 (参考：获取前置审批项
         * 接口)
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 前置审批号，如果前置审批类型不是“以上都不涉及”，则必填，
         * 示例值： INLINECODE_40
         * 非必填
         */
        @JsonProperty("code")
        private String code;
        /**
         * 前置审批媒体材料 media_id，如果前置审批类型不是“以上都不
         * 涉及”，则必填，示例值： INLINECODE_41
         * 非必填
         */
        @JsonProperty("media")
        private String media;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatApplyIcpFilingReqIcpAppletsBaseInfo {
        /**
         * 小程序ID，不用填写，后台自动拉取
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序名称，不用填写，后台自动拉取
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 小程序服务内容类型，只能填写二级服务内容类型，最多5个，示
         * 例值： INLINECODE_37 (参考：获取小程序服务类型接口)
         */
        @JsonProperty("service_content_types")
        private String serviceContentTypes;
        /**
         * 前置审批项，列表中不能存在重复的前置审批类型id，如不涉及前
         * 置审批项，也需要填“以上都不涉及”
         */
        @JsonProperty("nrlx_details")
        private List<WeChatApplyIcpFilingReqIcpAppletsBaseInfoNrlxDetails> nrlxDetails;
        /**
         * 请具体描述小程序实际经营内容、主要服务内容，该信息为主管部
         * 门审核重要依据，备注内容字数限制20-200字，请认真填写。（特
         * 殊备注要求请查看注意事项）
         */
        @JsonProperty("comment")
        private String comment;
        /**
         * 小程序备案号，示例值：粤B2-20090059-1626X（申请小程序备案
         * 时不用填写，查询已备案详情时会返回）
         * 非必填
         */
        @JsonProperty("record_number")
        private String recordNumber;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getServiceContentTypes() {
            return serviceContentTypes;
        }

        public void setServiceContentTypes(String serviceContentTypes) {
            this.serviceContentTypes = serviceContentTypes;
        }

        public List<WeChatApplyIcpFilingReqIcpAppletsBaseInfoNrlxDetails> getNrlxDetails() {
            return nrlxDetails;
        }

        public void setNrlxDetails(List<WeChatApplyIcpFilingReqIcpAppletsBaseInfoNrlxDetails> nrlxDetails) {
            this.nrlxDetails = nrlxDetails;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public String getRecordNumber() {
            return recordNumber;
        }

        public void setRecordNumber(String recordNumber) {
            this.recordNumber = recordNumber;
        }
    }

    class WeChatApplyIcpFilingReqIcpAppletsPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_43
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_44
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_45
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_46
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_47 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_48
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_49
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_50 ，示例值： INLINECODE_51
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_52
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_53
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_54
         * 非必填
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_55
         * 非必填
         */
        @JsonProperty("verify_task_id")
        private String verifyTaskId;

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

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEmergencyContact() {
            return emergencyContact;
        }

        public void setEmergencyContact(String emergencyContact) {
            this.emergencyContact = emergencyContact;
        }

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateValidityDateStart() {
            return certificateValidityDateStart;
        }

        public void setCertificateValidityDateStart(String certificateValidityDateStart) {
            this.certificateValidityDateStart = certificateValidityDateStart;
        }

        public String getCertificateValidityDateEnd() {
            return certificateValidityDateEnd;
        }

        public void setCertificateValidityDateEnd(String certificateValidityDateEnd) {
            this.certificateValidityDateEnd = certificateValidityDateEnd;
        }

        public String getCertificatePhotoFront() {
            return certificatePhotoFront;
        }

        public void setCertificatePhotoFront(String certificatePhotoFront) {
            this.certificatePhotoFront = certificatePhotoFront;
        }

        public String getCertificatePhotoBack() {
            return certificatePhotoBack;
        }

        public void setCertificatePhotoBack(String certificatePhotoBack) {
            this.certificatePhotoBack = certificatePhotoBack;
        }

        public String getAuthorizationLetter() {
            return authorizationLetter;
        }

        public void setAuthorizationLetter(String authorizationLetter) {
            this.authorizationLetter = authorizationLetter;
        }

        public String getVerifyTaskId() {
            return verifyTaskId;
        }

        public void setVerifyTaskId(String verifyTaskId) {
            this.verifyTaskId = verifyTaskId;
        }
    }

    class WeChatApplyIcpFilingReqIcpApplets {
        /**
         * 微信小程序基本信息
         */
        @JsonProperty("base_info")
        private WeChatApplyIcpFilingReqIcpAppletsBaseInfo baseInfo;
        /**
         * 小程序负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatApplyIcpFilingReqIcpAppletsPrincipalInfo principalInfo;

        public WeChatApplyIcpFilingReqIcpAppletsBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatApplyIcpFilingReqIcpAppletsBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatApplyIcpFilingReqIcpAppletsPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatApplyIcpFilingReqIcpAppletsPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }
    }

    class WeChatApplyIcpFilingReqIcpMaterials {
        /**
         * 互联网信息服务承诺书 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("commitment_letter")
        private List<String> commitmentLetter;
        /**
         * 主体更名函 media_id(非个人类型，且发生过更名时需要上传)，
         * 最多上传1个
         * 非必填
         */
        @JsonProperty("business_name_change_letter")
        private List<String> businessNameChangeLetter;
        /**
         * 党建确认函 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("party_building_confirmation_letter")
        private List<String> partyBuildingConfirmationLetter;
        /**
         * 承诺视频 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("promise_video")
        private List<String> promiseVideo;
        /**
         * 网站备案信息真实性责任告知书 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("authenticity_responsibility_letter")
        private List<String> authenticityResponsibilityLetter;
        /**
         * 小程序备案信息真实性承诺书 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("authenticity_commitment_letter")
        private List<String> authenticityCommitmentLetter;
        /**
         * 小程序建设方案书 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("website_construction_proposal")
        private List<String> websiteConstructionProposal;
        /**
         * 主体其它附件 media_id，最多上传10个
         * 非必填
         */
        @JsonProperty("subject_other_materials")
        private List<String> subjectOtherMaterials;
        /**
         * 小程序其它附件 media_id，最多上传10个
         * 非必填
         */
        @JsonProperty("applets_other_materials")
        private List<String> appletsOtherMaterials;
        /**
         * 手持证件照 media_id，最多上传1个
         * 非必填
         */
        @JsonProperty("holding_certificate_photo")
        private List<String> holdingCertificatePhoto;

        public List<String> getCommitmentLetter() {
            return commitmentLetter;
        }

        public void setCommitmentLetter(List<String> commitmentLetter) {
            this.commitmentLetter = commitmentLetter;
        }

        public List<String> getBusinessNameChangeLetter() {
            return businessNameChangeLetter;
        }

        public void setBusinessNameChangeLetter(List<String> businessNameChangeLetter) {
            this.businessNameChangeLetter = businessNameChangeLetter;
        }

        public List<String> getPartyBuildingConfirmationLetter() {
            return partyBuildingConfirmationLetter;
        }

        public void setPartyBuildingConfirmationLetter(List<String> partyBuildingConfirmationLetter) {
            this.partyBuildingConfirmationLetter = partyBuildingConfirmationLetter;
        }

        public List<String> getPromiseVideo() {
            return promiseVideo;
        }

        public void setPromiseVideo(List<String> promiseVideo) {
            this.promiseVideo = promiseVideo;
        }

        public List<String> getAuthenticityResponsibilityLetter() {
            return authenticityResponsibilityLetter;
        }

        public void setAuthenticityResponsibilityLetter(List<String> authenticityResponsibilityLetter) {
            this.authenticityResponsibilityLetter = authenticityResponsibilityLetter;
        }

        public List<String> getAuthenticityCommitmentLetter() {
            return authenticityCommitmentLetter;
        }

        public void setAuthenticityCommitmentLetter(List<String> authenticityCommitmentLetter) {
            this.authenticityCommitmentLetter = authenticityCommitmentLetter;
        }

        public List<String> getWebsiteConstructionProposal() {
            return websiteConstructionProposal;
        }

        public void setWebsiteConstructionProposal(List<String> websiteConstructionProposal) {
            this.websiteConstructionProposal = websiteConstructionProposal;
        }

        public List<String> getSubjectOtherMaterials() {
            return subjectOtherMaterials;
        }

        public void setSubjectOtherMaterials(List<String> subjectOtherMaterials) {
            this.subjectOtherMaterials = subjectOtherMaterials;
        }

        public List<String> getAppletsOtherMaterials() {
            return appletsOtherMaterials;
        }

        public void setAppletsOtherMaterials(List<String> appletsOtherMaterials) {
            this.appletsOtherMaterials = appletsOtherMaterials;
        }

        public List<String> getHoldingCertificatePhoto() {
            return holdingCertificatePhoto;
        }

        public void setHoldingCertificatePhoto(List<String> holdingCertificatePhoto) {
            this.holdingCertificatePhoto = holdingCertificatePhoto;
        }
    }

    class WeChatApplyIcpFilingReq {
        /**
         * 备案主体信息
         */
        @JsonProperty("icp_subject")
        private WeChatApplyIcpFilingReqIcpSubject icpSubject;
        /**
         * 微信小程序信息
         */
        @JsonProperty("icp_applets")
        private WeChatApplyIcpFilingReqIcpApplets icpApplets;
        /**
         * 其他备案媒体材料
         */
        @JsonProperty("icp_materials")
        private WeChatApplyIcpFilingReqIcpMaterials icpMaterials;

        public WeChatApplyIcpFilingReqIcpSubject getIcpSubject() {
            return icpSubject;
        }

        public void setIcpSubject(WeChatApplyIcpFilingReqIcpSubject icpSubject) {
            this.icpSubject = icpSubject;
        }

        public WeChatApplyIcpFilingReqIcpApplets getIcpApplets() {
            return icpApplets;
        }

        public void setIcpApplets(WeChatApplyIcpFilingReqIcpApplets icpApplets) {
            this.icpApplets = icpApplets;
        }

        public WeChatApplyIcpFilingReqIcpMaterials getIcpMaterials() {
            return icpMaterials;
        }

        public void setIcpMaterials(WeChatApplyIcpFilingReqIcpMaterials icpMaterials) {
            this.icpMaterials = icpMaterials;
        }
    }

    class WeChatApplyIcpFilingRespHints {
        /**
         * 字段校验的错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 校验失败的字段，示例值： INLINECODE_58
         */
        @JsonProperty("err_field")
        private String errField;
        /**
         * 校验失败提示信息，示例值： INLINECODE_59
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrField() {
            return errField;
        }

        public void setErrField(String errField) {
            this.errField = errField;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatApplyIcpFilingResp extends WeChatBaseResp {
        /**
         * 错误提示
         */
        @JsonProperty("hints")
        private List<WeChatApplyIcpFilingRespHints> hints;

        public List<WeChatApplyIcpFilingRespHints> getHints() {
            return hints;
        }

        public void setHints(List<WeChatApplyIcpFilingRespHints> hints) {
            this.hints = hints;
        }
    }

    class WeChatCancelIcpfilingReq {
        /**
         * 注销类型：1 -- 注销主体, 2 -- 注销小程序, 3 -- 注销微信小
         * 程序
         */
        @JsonProperty("cancel_type")
        private Integer cancelType;
        /**
         * 注销原因：1. 不再运营该小程序；2. 主体信息发生变更，需注销
         * 备案后重新备案；
         * 非必填
         */
        @JsonProperty("reason_type")
        private Integer reasonType;

        public Integer getCancelType() {
            return cancelType;
        }

        public void setCancelType(Integer cancelType) {
            this.cancelType = cancelType;
        }

        public Integer getReasonType() {
            return reasonType;
        }

        public void setReasonType(Integer reasonType) {
            this.reasonType = reasonType;
        }
    }

    class WeChatCancelIcpfilingResp extends WeChatBaseResp {
    }

    class WeChatGetIcpEntranceInfoRespInfoAuditData {
        /**
         * 审核不通过的字段中文名
         */
        @JsonProperty("key_name")
        private String keyName;
        /**
         * 字段不通过的原因
         */
        @JsonProperty("error")
        private String error;
        /**
         * 修改建议
         */
        @JsonProperty("suggest")
        private String suggest;

        public String getKeyName() {
            return keyName;
        }

        public void setKeyName(String keyName) {
            this.keyName = keyName;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }

        public String getSuggest() {
            return suggest;
        }

        public void setSuggest(String suggest) {
            this.suggest = suggest;
        }
    }

    class WeChatGetIcpEntranceInfoRespInfo {
        /**
         * 备案状态，取值参考备案状态枚举，示例值： INLINECODE_4
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 是否正在注销备案
         */
        @JsonProperty("is_canceling")
        private Boolean isCanceling;
        /**
         * 驳回原因，备案不通过时返回
         */
        @JsonProperty("audit_data")
        private List<WeChatGetIcpEntranceInfoRespInfoAuditData> auditData;
        /**
         * 备案入口是否对该小程序开放，0：不开放，1：开放。特定情况下
         * 入口不会开放，如小程序昵称包含某些关键词时、管局系统不可用
         * 时，当备案入口开放时才能提交备案申请。
         */
        @JsonProperty("available")
        private Integer available;
        /**
         * 管局短信核验状态，仅当备案状态为  INLINECODE_5 （管局审核
         * 中）的时候才有效。1：等待核验中，2：核验完成，3：核验超时
         * 。
         */
        @JsonProperty("sms_verify_status")
        private Integer smsVerifyStatus;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Boolean getIsCanceling() {
            return isCanceling;
        }

        public void setIsCanceling(Boolean isCanceling) {
            this.isCanceling = isCanceling;
        }

        public List<WeChatGetIcpEntranceInfoRespInfoAuditData> getAuditData() {
            return auditData;
        }

        public void setAuditData(List<WeChatGetIcpEntranceInfoRespInfoAuditData> auditData) {
            this.auditData = auditData;
        }

        public Integer getAvailable() {
            return available;
        }

        public void setAvailable(Integer available) {
            this.available = available;
        }

        public Integer getSmsVerifyStatus() {
            return smsVerifyStatus;
        }

        public void setSmsVerifyStatus(Integer smsVerifyStatus) {
            this.smsVerifyStatus = smsVerifyStatus;
        }
    }

    class WeChatGetIcpEntranceInfoResp extends WeChatBaseResp {
        /**
         * 备案状态信息
         */
        @JsonProperty("info")
        private WeChatGetIcpEntranceInfoRespInfo info;

        public WeChatGetIcpEntranceInfoRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetIcpEntranceInfoRespInfo info) {
            this.info = info;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubjectBaseInfo {
        /**
         * 主体性质，示例值： INLINECODE_10
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 主办单位名称，示例值： INLINECODE_11
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备案省份，使用省份代码，示例值： INLINECODE_12 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("province")
        private String province;
        /**
         * 备案城市，使用城市代码，示例值： INLINECODE_13 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("city")
        private String city;
        /**
         * 备案县区，使用县区代码，示例值： INLINECODE_14 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("district")
        private String district;
        /**
         * 通讯地址，必须属于备案省市区，地址开头的省市区不用填入，例
         * 如：通信地址为“北京市朝阳区高碑店路181号1栋12345室”时，
         * 只需要填写  INLINECODE_15  即可
         */
        @JsonProperty("address")
        private String address;
        /**
         * 主体信息备注，根据需要，如实填写
         */
        @JsonProperty("comment")
        private String comment;
        /**
         * 主体备案号，示例值：粤B2-20090059（申请小程序备案时不用填
         * 写，查询已备案详情时会返回）
         */
        @JsonProperty("record_number")
        private String recordNumber;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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

        public String getDistrict() {
            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public String getRecordNumber() {
            return recordNumber;
        }

        public void setRecordNumber(String recordNumber) {
            this.recordNumber = recordNumber;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubjectPersonalInfo {
        /**
         * 临时居住证明照片 media_id，个人备案且非本省人员，需要提供
         * 居住证、暂住证、社保证明、房产证等临时居住证明，示例值： I
         * NLINECODE_17
         */
        @JsonProperty("residence_permit")
        private String residencePermit;

        public String getResidencePermit() {
            return residencePermit;
        }

        public void setResidencePermit(String residencePermit) {
            this.residencePermit = residencePermit;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubjectOrganizeInfo {
        /**
         * 主体证件类型，示例值： INLINECODE_19 (参考：获取证件类型接
         * 口)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 主体证件号码，示例值： INLINECODE_20
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 主体证件住所，示例值： INLINECODE_21
         */
        @JsonProperty("certificate_address")
        private String certificateAddress;
        /**
         * 主体证件照片 media_id，如果小程序主体为非个人类型，则必填
         * ，示例值： INLINECODE_22
         */
        @JsonProperty("certificate_photo")
        private String certificatePhoto;

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateAddress() {
            return certificateAddress;
        }

        public void setCertificateAddress(String certificateAddress) {
            this.certificateAddress = certificateAddress;
        }

        public String getCertificatePhoto() {
            return certificatePhoto;
        }

        public void setCertificatePhoto(String certificatePhoto) {
            this.certificatePhoto = certificatePhoto;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubjectPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_24
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_25
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_26
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_27
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_28 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_29
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_30
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_31 ，示例值： INLINECODE_32
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_33
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_34
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_35
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_36
         */
        @JsonProperty("verify_task_id")
        private String verifyTaskId;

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

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEmergencyContact() {
            return emergencyContact;
        }

        public void setEmergencyContact(String emergencyContact) {
            this.emergencyContact = emergencyContact;
        }

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateValidityDateStart() {
            return certificateValidityDateStart;
        }

        public void setCertificateValidityDateStart(String certificateValidityDateStart) {
            this.certificateValidityDateStart = certificateValidityDateStart;
        }

        public String getCertificateValidityDateEnd() {
            return certificateValidityDateEnd;
        }

        public void setCertificateValidityDateEnd(String certificateValidityDateEnd) {
            this.certificateValidityDateEnd = certificateValidityDateEnd;
        }

        public String getCertificatePhotoFront() {
            return certificatePhotoFront;
        }

        public void setCertificatePhotoFront(String certificatePhotoFront) {
            this.certificatePhotoFront = certificatePhotoFront;
        }

        public String getCertificatePhotoBack() {
            return certificatePhotoBack;
        }

        public void setCertificatePhotoBack(String certificatePhotoBack) {
            this.certificatePhotoBack = certificatePhotoBack;
        }

        public String getAuthorizationLetter() {
            return authorizationLetter;
        }

        public void setAuthorizationLetter(String authorizationLetter) {
            this.authorizationLetter = authorizationLetter;
        }

        public String getVerifyTaskId() {
            return verifyTaskId;
        }

        public void setVerifyTaskId(String verifyTaskId) {
            this.verifyTaskId = verifyTaskId;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubjectLegalPersonInfo {
        /**
         * 法人代表姓名，示例值： INLINECODE_38
         */
        @JsonProperty("name")
        private String name;
        /**
         * 法人证件号码，示例值： INLINECODE_39
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpSubject {
        /**
         * 主体基本信息
         */
        @JsonProperty("base_info")
        private WeChatGetOnlineIcpOrderRespIcpSubjectBaseInfo baseInfo;
        /**
         * 个人主体额外信息
         */
        @JsonProperty("personal_info")
        private WeChatGetOnlineIcpOrderRespIcpSubjectPersonalInfo personalInfo;
        /**
         * 主体额外信息（个人备案时，如果存在与主体负责人信息相同的字
         * 段，则填入相同的值）
         */
        @JsonProperty("organize_info")
        private WeChatGetOnlineIcpOrderRespIcpSubjectOrganizeInfo organizeInfo;
        /**
         * 主体负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatGetOnlineIcpOrderRespIcpSubjectPrincipalInfo principalInfo;
        /**
         * 法人信息（非个人备案，且主体负责人不是法人时，必填）
         */
        @JsonProperty("legal_person_info")
        private WeChatGetOnlineIcpOrderRespIcpSubjectLegalPersonInfo legalPersonInfo;

        public WeChatGetOnlineIcpOrderRespIcpSubjectBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatGetOnlineIcpOrderRespIcpSubjectBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatGetOnlineIcpOrderRespIcpSubjectPersonalInfo getPersonalInfo() {
            return personalInfo;
        }

        public void setPersonalInfo(WeChatGetOnlineIcpOrderRespIcpSubjectPersonalInfo personalInfo) {
            this.personalInfo = personalInfo;
        }

        public WeChatGetOnlineIcpOrderRespIcpSubjectOrganizeInfo getOrganizeInfo() {
            return organizeInfo;
        }

        public void setOrganizeInfo(WeChatGetOnlineIcpOrderRespIcpSubjectOrganizeInfo organizeInfo) {
            this.organizeInfo = organizeInfo;
        }

        public WeChatGetOnlineIcpOrderRespIcpSubjectPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatGetOnlineIcpOrderRespIcpSubjectPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }

        public WeChatGetOnlineIcpOrderRespIcpSubjectLegalPersonInfo getLegalPersonInfo() {
            return legalPersonInfo;
        }

        public void setLegalPersonInfo(WeChatGetOnlineIcpOrderRespIcpSubjectLegalPersonInfo legalPersonInfo) {
            this.legalPersonInfo = legalPersonInfo;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfoNrlxDetails {
        /**
         * 前置审批类型，示例值： INLINECODE_43 (参考：获取前置审批项
         * 接口)
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 前置审批号，如果前置审批类型不是“以上都不涉及”，则必填，
         * 示例值： INLINECODE_44
         */
        @JsonProperty("code")
        private String code;
        /**
         * 前置审批媒体材料 media_id，如果前置审批类型不是“以上都不
         * 涉及”，则必填，示例值： INLINECODE_45
         */
        @JsonProperty("media")
        private String media;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfo {
        /**
         * 小程序ID，不用填写，后台自动拉取
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序名称，不用填写，后台自动拉取
         */
        @JsonProperty("name")
        private String name;
        /**
         * 小程序服务内容类型，只能填写二级服务内容类型，最多5个，示
         * 例值： INLINECODE_41 (参考：获取小程序服务类型接口)
         */
        @JsonProperty("service_content_types")
        private String serviceContentTypes;
        /**
         * 前置审批项，列表中不能存在重复的前置审批类型id，如不涉及前
         * 置审批项，也需要填“以上都不涉及”
         */
        @JsonProperty("nrlx_details")
        private List<WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfoNrlxDetails> nrlxDetails;
        /**
         * 请具体描述小程序实际经营内容、主要服务内容，该信息为主管部
         * 门审核重要依据，备注内容字数限制20-200字，请认真填写。（特
         * 殊备注要求请查看注意事项）
         */
        @JsonProperty("comment")
        private String comment;
        /**
         * 小程序备案号，示例值：粤B2-20090059-1626X（申请小程序备案
         * 时不用填写，查询已备案详情时会返回）
         */
        @JsonProperty("record_number")
        private String recordNumber;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getServiceContentTypes() {
            return serviceContentTypes;
        }

        public void setServiceContentTypes(String serviceContentTypes) {
            this.serviceContentTypes = serviceContentTypes;
        }

        public List<WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfoNrlxDetails> getNrlxDetails() {
            return nrlxDetails;
        }

        public void setNrlxDetails(List<WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfoNrlxDetails> nrlxDetails) {
            this.nrlxDetails = nrlxDetails;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public String getRecordNumber() {
            return recordNumber;
        }

        public void setRecordNumber(String recordNumber) {
            this.recordNumber = recordNumber;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpAppletsPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_47
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_48
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_49
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_50
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_51 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_52
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_53
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_54 ，示例值： INLINECODE_55
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_56
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_57
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_58
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_59
         */
        @JsonProperty("verify_task_id")
        private String verifyTaskId;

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

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEmergencyContact() {
            return emergencyContact;
        }

        public void setEmergencyContact(String emergencyContact) {
            this.emergencyContact = emergencyContact;
        }

        public Integer getCertificateType() {
            return certificateType;
        }

        public void setCertificateType(Integer certificateType) {
            this.certificateType = certificateType;
        }

        public String getCertificateNumber() {
            return certificateNumber;
        }

        public void setCertificateNumber(String certificateNumber) {
            this.certificateNumber = certificateNumber;
        }

        public String getCertificateValidityDateStart() {
            return certificateValidityDateStart;
        }

        public void setCertificateValidityDateStart(String certificateValidityDateStart) {
            this.certificateValidityDateStart = certificateValidityDateStart;
        }

        public String getCertificateValidityDateEnd() {
            return certificateValidityDateEnd;
        }

        public void setCertificateValidityDateEnd(String certificateValidityDateEnd) {
            this.certificateValidityDateEnd = certificateValidityDateEnd;
        }

        public String getCertificatePhotoFront() {
            return certificatePhotoFront;
        }

        public void setCertificatePhotoFront(String certificatePhotoFront) {
            this.certificatePhotoFront = certificatePhotoFront;
        }

        public String getCertificatePhotoBack() {
            return certificatePhotoBack;
        }

        public void setCertificatePhotoBack(String certificatePhotoBack) {
            this.certificatePhotoBack = certificatePhotoBack;
        }

        public String getAuthorizationLetter() {
            return authorizationLetter;
        }

        public void setAuthorizationLetter(String authorizationLetter) {
            this.authorizationLetter = authorizationLetter;
        }

        public String getVerifyTaskId() {
            return verifyTaskId;
        }

        public void setVerifyTaskId(String verifyTaskId) {
            this.verifyTaskId = verifyTaskId;
        }
    }

    class WeChatGetOnlineIcpOrderRespIcpApplets {
        /**
         * 微信小程序基本信息
         */
        @JsonProperty("base_info")
        private WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfo baseInfo;
        /**
         * 小程序负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatGetOnlineIcpOrderRespIcpAppletsPrincipalInfo principalInfo;

        public WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatGetOnlineIcpOrderRespIcpAppletsBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatGetOnlineIcpOrderRespIcpAppletsPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatGetOnlineIcpOrderRespIcpAppletsPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }
    }

    class WeChatGetOnlineIcpOrderResp extends WeChatBaseResp {
        /**
         * 备案主体信息，不包括图片、视频材料(参考：申请小程序备案接
         * 口的  INLINECODE_3 )
         */
        @JsonProperty("icp_subject")
        private WeChatGetOnlineIcpOrderRespIcpSubject icpSubject;
        /**
         * 微信小程序信息，不包括图片、视频材料(参考：申请小程序备案
         * 接口的  INLINECODE_4 )
         */
        @JsonProperty("icp_applets")
        private List<WeChatGetOnlineIcpOrderRespIcpApplets> icpApplets;

        public WeChatGetOnlineIcpOrderRespIcpSubject getIcpSubject() {
            return icpSubject;
        }

        public void setIcpSubject(WeChatGetOnlineIcpOrderRespIcpSubject icpSubject) {
            this.icpSubject = icpSubject;
        }

        public List<WeChatGetOnlineIcpOrderRespIcpApplets> getIcpApplets() {
            return icpApplets;
        }

        public void setIcpApplets(List<WeChatGetOnlineIcpOrderRespIcpApplets> icpApplets) {
            this.icpApplets = icpApplets;
        }
    }

    class WeChatQueryIcpServiceContentTypesRespItems {
        /**
         * 服务内容类型id
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 该服务内容类型的父类型id
         */
        @JsonProperty("parent_type")
        private Integer parentType;
        /**
         * 名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getParentType() {
            return parentType;
        }

        public void setParentType(Integer parentType) {
            this.parentType = parentType;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatQueryIcpServiceContentTypesResp extends WeChatBaseResp {
        /**
         * 服务内容类型列表
         */
        @JsonProperty("items")
        private List<WeChatQueryIcpServiceContentTypesRespItems> items;

        public List<WeChatQueryIcpServiceContentTypesRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatQueryIcpServiceContentTypesRespItems> items) {
            this.items = items;
        }
    }

    class WeChatQueryIcpCertificateTypesRespItems {
        /**
         * 证件类型id
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 该证件类型对应的单位性质，在该单位性质下可以选择该证件类型
         */
        @JsonProperty("subject_type")
        private Integer subjectType;
        /**
         * 证件名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getSubjectType() {
            return subjectType;
        }

        public void setSubjectType(Integer subjectType) {
            this.subjectType = subjectType;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatQueryIcpCertificateTypesResp extends WeChatBaseResp {
        /**
         * 证件类型列表
         */
        @JsonProperty("items")
        private List<WeChatQueryIcpCertificateTypesRespItems> items;

        public List<WeChatQueryIcpCertificateTypesRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatQueryIcpCertificateTypesRespItems> items) {
            this.items = items;
        }
    }

    class WeChatQueryIcpDistrictCodeRespItemsSubListSubList {
        /**
         * 区域类型: 1 -- 省份，2 -- 市，3 -- 区
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 区域代码
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 区域名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatQueryIcpDistrictCodeRespItemsSubList {
        /**
         * 区域类型: 1 -- 省份，2 -- 市，3 -- 区
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 区域代码
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 区域名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 下级区域信息列表
         */
        @JsonProperty("sub_list")
        private List<WeChatQueryIcpDistrictCodeRespItemsSubListSubList> subList;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatQueryIcpDistrictCodeRespItemsSubListSubList> getSubList() {
            return subList;
        }

        public void setSubList(List<WeChatQueryIcpDistrictCodeRespItemsSubListSubList> subList) {
            this.subList = subList;
        }
    }

    class WeChatQueryIcpDistrictCodeRespItems {
        /**
         * 区域类型: 1 -- 省份，2 -- 市，3 -- 区
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 区域代码
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 区域名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 下级区域信息列表
         */
        @JsonProperty("sub_list")
        private List<WeChatQueryIcpDistrictCodeRespItemsSubList> subList;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatQueryIcpDistrictCodeRespItemsSubList> getSubList() {
            return subList;
        }

        public void setSubList(List<WeChatQueryIcpDistrictCodeRespItemsSubList> subList) {
            this.subList = subList;
        }
    }

    class WeChatQueryIcpDistrictCodeResp extends WeChatBaseResp {
        /**
         * 区域信息列表
         */
        @JsonProperty("items")
        private List<WeChatQueryIcpDistrictCodeRespItems> items;

        public List<WeChatQueryIcpDistrictCodeRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatQueryIcpDistrictCodeRespItems> items) {
            this.items = items;
        }
    }

    class WeChatQueryIcpNrlxTypesRespItems {
        /**
         * 前置审批项类型id
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatQueryIcpNrlxTypesResp extends WeChatBaseResp {
        /**
         * 前置审批项类型列表
         */
        @JsonProperty("items")
        private List<WeChatQueryIcpNrlxTypesRespItems> items;

        public List<WeChatQueryIcpNrlxTypesRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatQueryIcpNrlxTypesRespItems> items) {
            this.items = items;
        }
    }

    class WeChatQueryIcpSubjectTypesRespItems {
        /**
         * 单位性质类型id
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatQueryIcpSubjectTypesResp extends WeChatBaseResp {
        /**
         * 单位性质列表
         */
        @JsonProperty("items")
        private List<WeChatQueryIcpSubjectTypesRespItems> items;

        public List<WeChatQueryIcpSubjectTypesRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatQueryIcpSubjectTypesRespItems> items) {
            this.items = items;
        }
    }

    class WeChatGetIcpMediaResp extends WeChatBaseResp {
    }
}
