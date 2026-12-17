package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 基础信息管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpBasicInfoService {

    /**
     * 获取基本信息
     * 接口英文名：getAccountBasicInfo
     * 调用本 API 可以获取小程序的基本信息，所属权限集为30。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。 补充：该接口同适用于获取公众号基本信息，所属权限集为3；
     */
    @POST("cgi-bin/account/getaccountbasicinfo")
    WeChatGetAccountBasicInfoResp getAccountBasicInfo();

    /**
     * 查询绑定的开放平台账号
     * 接口英文名：getBindOpenAccount
     * 该 API 用于查询公众号或小程序是否绑定的开放平台账号。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @GET("cgi-bin/open/have")
    WeChatGetBindOpenAccountResp getBindOpenAccount();

    /**
     * 小程序名称检测
     * 接口英文名：checkNickName
     * 调用本 API 可以检测微信认证的名称是否符合规则。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("cgi-bin/wxverify/checkwxverifynickname")
    WeChatCheckNickNameResp checkNickName(
            @Body WeChatCheckNickNameReq req);

    /**
     * 设置小程序名称
     * 接口英文名：setNickName
     * 调用本接口可以设置小程序名称，当名称没有命中关键词，则直接设置成功；当名称命中关键词，需提交证明材料，并需要审核
     */
    @POST("wxa/setnickname")
    WeChatSetNickNameResp setNickName(
            @Body WeChatSetNickNameReq req);

    /**
     * 查询小程序名称审核状态
     * 接口英文名：getNickNameStatus
     * 调用设置名称接口，如果需要审核，会返回审核单 id（audit_id）,使用本接口可以查询改名审核状态
     */
    @POST("wxa/api_wxa_querynickname")
    WeChatGetNickNameStatusResp getNickNameStatus(
            @Body WeChatGetNickNameStatusReq req);

    /**
     * 设置小程序介绍
     * 接口英文名：setSignature
     * 调用本接口可以修改功能介绍。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/account/modifysignature")
    WeChatSetSignatureResp setSignature(
            @Body WeChatSetSignatureReq req);

    /**
     * 获取搜索状态
     * 接口英文名：getSearchStatus
     * 通过本接口可以查询小程序当前是否可被搜索。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @GET("wxa/getwxasearchstatus")
    WeChatGetSearchStatusResp getSearchStatus();

    /**
     * 设置搜索状态
     * 接口英文名：setSearchStatus
     * 通过本接口修改小程序是否可被搜索，可以先查询小程序当前的搜索状态设置再决定是否修改
     */
    @POST("wxa/changewxasearchstatus")
    WeChatSetSearchStatusResp setSearchStatus(
            @Body WeChatSetSearchStatusReq req);

    /**
     * 数据预拉取和数据周期性更新
     * 接口英文名：getFetchdataSetting
     * 调用本接口可以获取数据预拉取和数据周期性更新配置、设置预拉取数据、设置周期性拉取数据
     */
    @POST("wxa/fetchdatasetting")
    WeChatGetFetchdataSettingResp getFetchdataSetting(
            @Body WeChatGetFetchdataSettingReq req);

    /**
     * 修改头像
     * 接口英文名：setHeadImage
     *
     */
    @POST("cgi-bin/account/modifyheadimage")
    WeChatSetHeadImageResp setHeadImage(
            @Body WeChatSetHeadImageReq req);

    /**
     * 查询开放平台账号是否与小程序同主体
     * 接口英文名：getBindOpenAccountEntity
     * 该 API 用于查询公众号或小程序绑定的开放平台账号是否与当前公众号/小程序同主体。使用过程中如遇到问题，可在开放平台服务商专区发帖交流。
     */
    @GET("cgi-bin/open/sameentity")
    WeChatGetBindOpenAccountEntityResp getBindOpenAccountEntity();

    /**
     * 获取订单页path信息
     * 接口英文名：getOrderPathInfo
     * 该接口用于获取订单页path信息。
     */
    @POST("wxa/security/getorderpathinfo")
    WeChatGetOrderPathInfoResp getOrderPathInfo(
            @Body WeChatGetOrderPathInfoReq req);

    /**
     * 申请设置订单页path信息
     * 接口英文名：applySetOrderPathInfo
     * 该接口用于申请设置订单页path信息
     */
    @POST("wxa/security/applysetorderpathinfo")
    WeChatApplySetOrderPathInfoResp applySetOrderPathInfo(
            @Body WeChatApplySetOrderPathInfoReq req);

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

    class WeChatGetAccountBasicInfoRespWxVerifyInfo {
        /**
         * 是否资质认证，若是，拥有微信认证相关的权限。
         */
        @JsonProperty("qualification_verify")
        private Boolean qualificationVerify;
        /**
         * 是否名称认证
         */
        @JsonProperty("naming_verify")
        private Boolean namingVerify;
        /**
         * 是否需要年审（qualification_verify == true 时才有该字段）
         */
        @JsonProperty("annual_review")
        private Boolean annualReview;
        /**
         * 年审开始时间，时间戳（qualification_verify == true 时才有
         * 该字段）
         */
        @JsonProperty("annual_review_begin_time")
        private Integer annualReviewBeginTime;
        /**
         * 年审截止时间，时间戳（qualification_verify == true 时才有
         * 该字段）
         */
        @JsonProperty("annual_review_end_time")
        private Integer annualReviewEndTime;

        public Boolean getQualificationVerify() {
            return qualificationVerify;
        }

        public void setQualificationVerify(Boolean qualificationVerify) {
            this.qualificationVerify = qualificationVerify;
        }

        public Boolean getNamingVerify() {
            return namingVerify;
        }

        public void setNamingVerify(Boolean namingVerify) {
            this.namingVerify = namingVerify;
        }

        public Boolean getAnnualReview() {
            return annualReview;
        }

        public void setAnnualReview(Boolean annualReview) {
            this.annualReview = annualReview;
        }

        public Integer getAnnualReviewBeginTime() {
            return annualReviewBeginTime;
        }

        public void setAnnualReviewBeginTime(Integer annualReviewBeginTime) {
            this.annualReviewBeginTime = annualReviewBeginTime;
        }

        public Integer getAnnualReviewEndTime() {
            return annualReviewEndTime;
        }

        public void setAnnualReviewEndTime(Integer annualReviewEndTime) {
            this.annualReviewEndTime = annualReviewEndTime;
        }
    }

    class WeChatGetAccountBasicInfoRespSignatureInfo {
        /**
         * 功能介绍
         */
        @JsonProperty("signature")
        private String signature;
        /**
         * 功能介绍已使用修改次数（本月）
         */
        @JsonProperty("modify_used_count")
        private Integer modifyUsedCount;
        /**
         * 功能介绍修改次数总额度（本月）
         */
        @JsonProperty("modify_quota")
        private Integer modifyQuota;

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        public Integer getModifyUsedCount() {
            return modifyUsedCount;
        }

        public void setModifyUsedCount(Integer modifyUsedCount) {
            this.modifyUsedCount = modifyUsedCount;
        }

        public Integer getModifyQuota() {
            return modifyQuota;
        }

        public void setModifyQuota(Integer modifyQuota) {
            this.modifyQuota = modifyQuota;
        }
    }

    class WeChatGetAccountBasicInfoRespHeadImageInfo {
        /**
         * 头像 url
         */
        @JsonProperty("head_image_url")
        private String headImageUrl;
        /**
         * 头像已使用修改次数（本年）
         */
        @JsonProperty("modify_used_count")
        private Integer modifyUsedCount;
        /**
         * 头像修改次数总额度（本年）
         */
        @JsonProperty("modify_quota")
        private Integer modifyQuota;

        public String getHeadImageUrl() {
            return headImageUrl;
        }

        public void setHeadImageUrl(String headImageUrl) {
            this.headImageUrl = headImageUrl;
        }

        public Integer getModifyUsedCount() {
            return modifyUsedCount;
        }

        public void setModifyUsedCount(Integer modifyUsedCount) {
            this.modifyUsedCount = modifyUsedCount;
        }

        public Integer getModifyQuota() {
            return modifyQuota;
        }

        public void setModifyQuota(Integer modifyQuota) {
            this.modifyQuota = modifyQuota;
        }
    }

    class WeChatGetAccountBasicInfoRespNicknameInfo {
        /**
         * 小程序/公众号账号名称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 小程序名称已使用修改次数（本年）
         */
        @JsonProperty("modify_used_count")
        private Integer modifyUsedCount;
        /**
         * 小程序名称修改次数总额度（本年）
         */
        @JsonProperty("modify_quota")
        private Integer modifyQuota;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getModifyUsedCount() {
            return modifyUsedCount;
        }

        public void setModifyUsedCount(Integer modifyUsedCount) {
            this.modifyUsedCount = modifyUsedCount;
        }

        public Integer getModifyQuota() {
            return modifyQuota;
        }

        public void setModifyQuota(Integer modifyQuota) {
            this.modifyQuota = modifyQuota;
        }
    }

    class WeChatGetAccountBasicInfoResp extends WeChatBaseResp {
        /**
         * 账号 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 账号类型（1：订阅号，2：服务号，3：小程序）
         */
        @JsonProperty("account_type")
        private Integer accountType;
        /**
         * 主体类型
         */
        @JsonProperty("principal_type")
        private Integer principalType;
        /**
         * 主体名称
         */
        @JsonProperty("principal_name")
        private String principalName;
        /**
         * 实名验证状态
         */
        @JsonProperty("realname_status")
        private Integer realnameStatus;
        /**
         * 微信认证信息
         */
        @JsonProperty("wx_verify_info")
        private WeChatGetAccountBasicInfoRespWxVerifyInfo wxVerifyInfo;
        /**
         * 功能介绍信息
         */
        @JsonProperty("signature_info")
        private WeChatGetAccountBasicInfoRespSignatureInfo signatureInfo;
        /**
         * 头像信息
         */
        @JsonProperty("head_image_info")
        private WeChatGetAccountBasicInfoRespHeadImageInfo headImageInfo;
        /**
         * 小程序名称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 注册国家
         */
        @JsonProperty("registered_country")
        private Integer registeredCountry;
        /**
         * 名称信息
         */
        @JsonProperty("nickname_info")
        private WeChatGetAccountBasicInfoRespNicknameInfo nicknameInfo;
        /**
         * 认证类型；如果未完成微信认证则返回0；不同枚举值对应的类型
         * 说明看下方
         */
        @JsonProperty("customer_type")
        private Integer customerType;
        /**
         * 非个人主体时返回的是企业或者政府或其他组织的代号
         */
        @JsonProperty("credential")
        private String credential;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getAccountType() {
            return accountType;
        }

        public void setAccountType(Integer accountType) {
            this.accountType = accountType;
        }

        public Integer getPrincipalType() {
            return principalType;
        }

        public void setPrincipalType(Integer principalType) {
            this.principalType = principalType;
        }

        public String getPrincipalName() {
            return principalName;
        }

        public void setPrincipalName(String principalName) {
            this.principalName = principalName;
        }

        public Integer getRealnameStatus() {
            return realnameStatus;
        }

        public void setRealnameStatus(Integer realnameStatus) {
            this.realnameStatus = realnameStatus;
        }

        public WeChatGetAccountBasicInfoRespWxVerifyInfo getWxVerifyInfo() {
            return wxVerifyInfo;
        }

        public void setWxVerifyInfo(WeChatGetAccountBasicInfoRespWxVerifyInfo wxVerifyInfo) {
            this.wxVerifyInfo = wxVerifyInfo;
        }

        public WeChatGetAccountBasicInfoRespSignatureInfo getSignatureInfo() {
            return signatureInfo;
        }

        public void setSignatureInfo(WeChatGetAccountBasicInfoRespSignatureInfo signatureInfo) {
            this.signatureInfo = signatureInfo;
        }

        public WeChatGetAccountBasicInfoRespHeadImageInfo getHeadImageInfo() {
            return headImageInfo;
        }

        public void setHeadImageInfo(WeChatGetAccountBasicInfoRespHeadImageInfo headImageInfo) {
            this.headImageInfo = headImageInfo;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getRegisteredCountry() {
            return registeredCountry;
        }

        public void setRegisteredCountry(Integer registeredCountry) {
            this.registeredCountry = registeredCountry;
        }

        public WeChatGetAccountBasicInfoRespNicknameInfo getNicknameInfo() {
            return nicknameInfo;
        }

        public void setNicknameInfo(WeChatGetAccountBasicInfoRespNicknameInfo nicknameInfo) {
            this.nicknameInfo = nicknameInfo;
        }

        public Integer getCustomerType() {
            return customerType;
        }

        public void setCustomerType(Integer customerType) {
            this.customerType = customerType;
        }

        public String getCredential() {
            return credential;
        }

        public void setCredential(String credential) {
            this.credential = credential;
        }
    }

    class WeChatGetBindOpenAccountResp extends WeChatBaseResp {
        /**
         * 是否绑定open账号，true表示绑定；false表示未绑定任何open账
         * 号
         */
        @JsonProperty("have_open")
        private Boolean haveOpen;

        public Boolean getHaveOpen() {
            return haveOpen;
        }

        public void setHaveOpen(Boolean haveOpen) {
            this.haveOpen = haveOpen;
        }
    }

    class WeChatCheckNickNameReq {
        /**
         * 名称（昵称）
         */
        @JsonProperty("nick_name")
        private String nickName;

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }
    }

    class WeChatCheckNickNameResp extends WeChatBaseResp {
        /**
         * 是否命中关键字策略。若命中，可以选填关键字材料
         */
        @JsonProperty("hit_condition")
        private Boolean hitCondition;
        /**
         * 命中关键字的说明描述
         */
        @JsonProperty("wording")
        private String wording;

        public Boolean getHitCondition() {
            return hitCondition;
        }

        public void setHitCondition(Boolean hitCondition) {
            this.hitCondition = hitCondition;
        }

        public String getWording() {
            return wording;
        }

        public void setWording(String wording) {
            this.wording = wording;
        }
    }

    class WeChatSetNickNameReq {
        /**
         * 昵称，不支持包含“小程序”关键字的昵称
         */
        @JsonProperty("nick_name")
        private String nickName;
        /**
         * 身份证照片 mediaid，个人号必填
         */
        @JsonProperty("id_card")
        private String idCard;
        /**
         * 组织机构代码证或营业执照 mediaid，组织号必填
         */
        @JsonProperty("license")
        private String license;
        /**
         * 其他证明材料 mediaid
         * 非必填
         */
        @JsonProperty("naming_other_stuff_1")
        private String namingOtherStuff1;
        /**
         * 其他证明材料 mediaid
         * 非必填
         */
        @JsonProperty("naming_other_stuff_2")
        private String namingOtherStuff2;
        /**
         * 其他证明材料 mediaid
         * 非必填
         */
        @JsonProperty("naming_other_stuff_3")
        private String namingOtherStuff3;
        /**
         * 其他证明材料 mediaid
         * 非必填
         */
        @JsonProperty("naming_other_stuff_4")
        private String namingOtherStuff4;
        /**
         * 其他证明材料 mediaid
         * 非必填
         */
        @JsonProperty("naming_other_stuff_5")
        private String namingOtherStuff5;

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public String getIdCard() {
            return idCard;
        }

        public void setIdCard(String idCard) {
            this.idCard = idCard;
        }

        public String getLicense() {
            return license;
        }

        public void setLicense(String license) {
            this.license = license;
        }

        public String getNamingOtherStuff1() {
            return namingOtherStuff1;
        }

        public void setNamingOtherStuff1(String namingOtherStuff1) {
            this.namingOtherStuff1 = namingOtherStuff1;
        }

        public String getNamingOtherStuff2() {
            return namingOtherStuff2;
        }

        public void setNamingOtherStuff2(String namingOtherStuff2) {
            this.namingOtherStuff2 = namingOtherStuff2;
        }

        public String getNamingOtherStuff3() {
            return namingOtherStuff3;
        }

        public void setNamingOtherStuff3(String namingOtherStuff3) {
            this.namingOtherStuff3 = namingOtherStuff3;
        }

        public String getNamingOtherStuff4() {
            return namingOtherStuff4;
        }

        public void setNamingOtherStuff4(String namingOtherStuff4) {
            this.namingOtherStuff4 = namingOtherStuff4;
        }

        public String getNamingOtherStuff5() {
            return namingOtherStuff5;
        }

        public void setNamingOtherStuff5(String namingOtherStuff5) {
            this.namingOtherStuff5 = namingOtherStuff5;
        }
    }

    class WeChatSetNickNameResp extends WeChatBaseResp {
        /**
         * 材料说明
         */
        @JsonProperty("wording")
        private String wording;
        /**
         * 审核单 id，通过用于查询改名审核状态
         */
        @JsonProperty("audit_id")
        private Integer auditId;

        public String getWording() {
            return wording;
        }

        public void setWording(String wording) {
            this.wording = wording;
        }

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatGetNickNameStatusReq {
        /**
         * 审核单 id，由设置名称接口返回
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

    class WeChatGetNickNameStatusResp extends WeChatBaseResp {
        /**
         * 审核昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 审核状态，1：审核中，2：审核失败，3：审核成功
         */
        @JsonProperty("audit_stat")
        private Integer auditStat;
        /**
         * 失败原因
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 审核提交时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 审核完成时间
         */
        @JsonProperty("audit_time")
        private Integer auditTime;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getAuditStat() {
            return auditStat;
        }

        public void setAuditStat(Integer auditStat) {
            this.auditStat = auditStat;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getAuditTime() {
            return auditTime;
        }

        public void setAuditTime(Integer auditTime) {
            this.auditTime = auditTime;
        }
    }

    class WeChatSetSignatureReq {
        /**
         * 功能介绍（简介）
         */
        @JsonProperty("signature")
        private String signature;

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }
    }

    class WeChatSetSignatureResp extends WeChatBaseResp {
    }

    class WeChatGetSearchStatusResp extends WeChatBaseResp {
        /**
         * 1 表示不可搜索，0 表示可搜索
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

    class WeChatSetSearchStatusReq {
        /**
         * 1 表示不可搜索，0 表示可搜索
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

    class WeChatSetSearchStatusResp extends WeChatBaseResp {
    }

    class WeChatGetFetchdataSettingReq {
        /**
         * 可填"get"、“ set_pre_fetch”、"set_period_fetch"
         */
        @JsonProperty("action")
        private String action;
        /**
         * 数据预拉取是否开启，action=set_pre_fetch时，必填
         * 非必填
         */
        @JsonProperty("is_pre_fetch_open")
        private Boolean isPreFetchOpen;
        /**
         * 数据来源，0: 开发者服务器；1：云函数。action=set_pre_fetch
         * 时，必填
         * 非必填
         */
        @JsonProperty("pre_fetch_type")
        private Integer preFetchType;
        /**
         * 数据下载地址，当pre_fetch_type=0必填。 说明，1、需要将域名
         * 先添加到第三方平台的业务域名；2、然后将该域名添加到小程序
         * 业务域名；才可以成功设置
         * 非必填
         */
        @JsonProperty("pre_fetch_url")
        private String preFetchUrl;
        /**
         * 环境ID，当pre_fetch_type=1必填
         * 非必填
         */
        @JsonProperty("pre_env")
        private String preEnv;
        /**
         * 函数名，当pre_fetch_type=1必填
         * 非必填
         */
        @JsonProperty("pre_function_name")
        private String preFunctionName;
        /**
         * 周期性拉取数据是否开启，true开启，false关闭。action= set_p
         * eriod_fetch时，必填
         * 非必填
         */
        @JsonProperty("is_period_fetch_open")
        private Boolean isPeriodFetchOpen;
        /**
         * 数据来源，0: 开发者服务器；1：云函数。action= set_period_f
         * etch时，必填
         * 非必填
         */
        @JsonProperty("period_fetch_type")
        private Integer periodFetchType;
        /**
         * 数据下载地址，当period_fetch_type=0必填； 1、需要将域名先
         * 添加到第三方平台的业务域名；2、然后将该域名添加到小程序业
         * 务域名；才可以成功设置
         * 非必填
         */
        @JsonProperty("period_fetch_url")
        private String periodFetchUrl;
        /**
         * 环境ID，当period_fetch_type=1必填
         * 非必填
         */
        @JsonProperty("period_env")
        private String periodEnv;
        /**
         * 函数名，当period_fetch_type=1必填
         * 非必填
         */
        @JsonProperty("period_function_name")
        private String periodFunctionName;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public Boolean getIsPreFetchOpen() {
            return isPreFetchOpen;
        }

        public void setIsPreFetchOpen(Boolean isPreFetchOpen) {
            this.isPreFetchOpen = isPreFetchOpen;
        }

        public Integer getPreFetchType() {
            return preFetchType;
        }

        public void setPreFetchType(Integer preFetchType) {
            this.preFetchType = preFetchType;
        }

        public String getPreFetchUrl() {
            return preFetchUrl;
        }

        public void setPreFetchUrl(String preFetchUrl) {
            this.preFetchUrl = preFetchUrl;
        }

        public String getPreEnv() {
            return preEnv;
        }

        public void setPreEnv(String preEnv) {
            this.preEnv = preEnv;
        }

        public String getPreFunctionName() {
            return preFunctionName;
        }

        public void setPreFunctionName(String preFunctionName) {
            this.preFunctionName = preFunctionName;
        }

        public Boolean getIsPeriodFetchOpen() {
            return isPeriodFetchOpen;
        }

        public void setIsPeriodFetchOpen(Boolean isPeriodFetchOpen) {
            this.isPeriodFetchOpen = isPeriodFetchOpen;
        }

        public Integer getPeriodFetchType() {
            return periodFetchType;
        }

        public void setPeriodFetchType(Integer periodFetchType) {
            this.periodFetchType = periodFetchType;
        }

        public String getPeriodFetchUrl() {
            return periodFetchUrl;
        }

        public void setPeriodFetchUrl(String periodFetchUrl) {
            this.periodFetchUrl = periodFetchUrl;
        }

        public String getPeriodEnv() {
            return periodEnv;
        }

        public void setPeriodEnv(String periodEnv) {
            this.periodEnv = periodEnv;
        }

        public String getPeriodFunctionName() {
            return periodFunctionName;
        }

        public void setPeriodFunctionName(String periodFunctionName) {
            this.periodFunctionName = periodFunctionName;
        }
    }

    class WeChatGetFetchdataSettingResp extends WeChatBaseResp {
        /**
         * 数据预拉取是否开启
         */
        @JsonProperty("is_pre_fetch_open")
        private Boolean isPreFetchOpen;
        /**
         * 数据来源，0: 开发者服务器；1：云函数
         */
        @JsonProperty("pre_fetch_type")
        private Integer preFetchType;
        /**
         * 数据下载地址，当pre_fetch_type=0有效
         */
        @JsonProperty("pre_fetch_url")
        private String preFetchUrl;
        /**
         * 环境ID，当pre_fetch_type=1有效
         */
        @JsonProperty("pre_env")
        private String preEnv;
        /**
         * 函数名，当pre_fetch_type=1有效
         */
        @JsonProperty("pre_function_name")
        private String preFunctionName;
        /**
         * 数据周期性更新是否开启
         */
        @JsonProperty("is_period_fetch_open")
        private Boolean isPeriodFetchOpen;
        /**
         * 0: 开发者服务器；1：云函数
         */
        @JsonProperty("period_fetch_type")
        private Integer periodFetchType;
        /**
         * 数据下载地址当period_fetch_type=0有效
         */
        @JsonProperty("period_fetch_url")
        private String periodFetchUrl;
        /**
         * 环境ID，当period_fetch_type=1有效
         */
        @JsonProperty("period_env")
        private String periodEnv;
        /**
         * 函数名，当period_fetch_type=1有效
         */
        @JsonProperty("period_function_name")
        private String periodFunctionName;

        public Boolean getIsPreFetchOpen() {
            return isPreFetchOpen;
        }

        public void setIsPreFetchOpen(Boolean isPreFetchOpen) {
            this.isPreFetchOpen = isPreFetchOpen;
        }

        public Integer getPreFetchType() {
            return preFetchType;
        }

        public void setPreFetchType(Integer preFetchType) {
            this.preFetchType = preFetchType;
        }

        public String getPreFetchUrl() {
            return preFetchUrl;
        }

        public void setPreFetchUrl(String preFetchUrl) {
            this.preFetchUrl = preFetchUrl;
        }

        public String getPreEnv() {
            return preEnv;
        }

        public void setPreEnv(String preEnv) {
            this.preEnv = preEnv;
        }

        public String getPreFunctionName() {
            return preFunctionName;
        }

        public void setPreFunctionName(String preFunctionName) {
            this.preFunctionName = preFunctionName;
        }

        public Boolean getIsPeriodFetchOpen() {
            return isPeriodFetchOpen;
        }

        public void setIsPeriodFetchOpen(Boolean isPeriodFetchOpen) {
            this.isPeriodFetchOpen = isPeriodFetchOpen;
        }

        public Integer getPeriodFetchType() {
            return periodFetchType;
        }

        public void setPeriodFetchType(Integer periodFetchType) {
            this.periodFetchType = periodFetchType;
        }

        public String getPeriodFetchUrl() {
            return periodFetchUrl;
        }

        public void setPeriodFetchUrl(String periodFetchUrl) {
            this.periodFetchUrl = periodFetchUrl;
        }

        public String getPeriodEnv() {
            return periodEnv;
        }

        public void setPeriodEnv(String periodEnv) {
            this.periodEnv = periodEnv;
        }

        public String getPeriodFunctionName() {
            return periodFunctionName;
        }

        public void setPeriodFunctionName(String periodFunctionName) {
            this.periodFunctionName = periodFunctionName;
        }
    }

    class WeChatSetHeadImageReq {
        /**
         * 头像素材 media_id
         */
        @JsonProperty("head_img_media_id")
        private String headImgMediaId;
        /**
         * 裁剪框左上角 x 坐标（取值范围：[0, 1]）
         */
        @JsonProperty("x1")
        private String x1;
        /**
         * 裁剪框左上角 y 坐标（取值范围：[0, 1]）
         */
        @JsonProperty("y1")
        private String y1;
        /**
         * 裁剪框右下角 x 坐标（取值范围：[0, 1]）
         */
        @JsonProperty("x2")
        private String x2;
        /**
         * 裁剪框右下角 y 坐标（取值范围：[0, 1]）
         */
        @JsonProperty("y2")
        private String y2;

        public String getHeadImgMediaId() {
            return headImgMediaId;
        }

        public void setHeadImgMediaId(String headImgMediaId) {
            this.headImgMediaId = headImgMediaId;
        }

        public String getX1() {
            return x1;
        }

        public void setX1(String x1) {
            this.x1 = x1;
        }

        public String getY1() {
            return y1;
        }

        public void setY1(String y1) {
            this.y1 = y1;
        }

        public String getX2() {
            return x2;
        }

        public void setX2(String x2) {
            this.x2 = x2;
        }

        public String getY2() {
            return y2;
        }

        public void setY2(String y2) {
            this.y2 = y2;
        }
    }

    class WeChatSetHeadImageResp extends WeChatBaseResp {
    }

    class WeChatGetBindOpenAccountEntityResp extends WeChatBaseResp {
        /**
         * 是否同主体；true表示同主体；false表示不同主体
         */
        @JsonProperty("same_entity")
        private Boolean sameEntity;

        public Boolean getSameEntity() {
            return sameEntity;
        }

        public void setSameEntity(Boolean sameEntity) {
            this.sameEntity = sameEntity;
        }
    }

    class WeChatGetOrderPathInfoReq {
        /**
         * 0:线上版，1:审核版
         */
        @JsonProperty("info_type")
        private Integer infoType;

        public Integer getInfoType() {
            return infoType;
        }

        public void setInfoType(Integer infoType) {
            this.infoType = infoType;
        }
    }

    class WeChatGetOrderPathInfoRespMsg {
        /**
         * 订单页path
         */
        @JsonProperty("path")
        private String path;
        /**
         * 申请提交的图片url，审核版会显示
         */
        @JsonProperty("img_list")
        private List<String> imgList;
        /**
         * 申请提交的视频url，审核版会显示
         */
        @JsonProperty("video")
        private String video;
        /**
         * 申请提交的测试账号，审核版会显示
         */
        @JsonProperty("test_account")
        private String testAccount;
        /**
         * 申请提交的测试密码，审核版会显示
         */
        @JsonProperty("test_pwd")
        private String testPwd;
        /**
         * 申请提交的测试备注，审核版会显示
         */
        @JsonProperty("test_remark")
        private String testRemark;
        /**
         * 订单页path状态，见其他说明
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 申请时间
         */
        @JsonProperty("apply_time")
        private Integer applyTime;

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public List<String> getImgList() {
            return imgList;
        }

        public void setImgList(List<String> imgList) {
            this.imgList = imgList;
        }

        public String getVideo() {
            return video;
        }

        public void setVideo(String video) {
            this.video = video;
        }

        public String getTestAccount() {
            return testAccount;
        }

        public void setTestAccount(String testAccount) {
            this.testAccount = testAccount;
        }

        public String getTestPwd() {
            return testPwd;
        }

        public void setTestPwd(String testPwd) {
            this.testPwd = testPwd;
        }

        public String getTestRemark() {
            return testRemark;
        }

        public void setTestRemark(String testRemark) {
            this.testRemark = testRemark;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getApplyTime() {
            return applyTime;
        }

        public void setApplyTime(Integer applyTime) {
            this.applyTime = applyTime;
        }
    }

    class WeChatGetOrderPathInfoResp extends WeChatBaseResp {
        /**
         * 订单页path信息
         */
        @JsonProperty("msg")
        private WeChatGetOrderPathInfoRespMsg msg;

        public WeChatGetOrderPathInfoRespMsg getMsg() {
            return msg;
        }

        public void setMsg(WeChatGetOrderPathInfoRespMsg msg) {
            this.msg = msg;
        }
    }

    class WeChatApplySetOrderPathInfoReqBatchReq {
        /**
         * 申请提交的订单页path
         */
        @JsonProperty("path")
        private String path;
        /**
         * 申请提交的图片url，审核版会显示
         * 非必填
         */
        @JsonProperty("img_list")
        private List<String> imgList;
        /**
         * 申请提交的视频url，审核版会显示
         * 非必填
         */
        @JsonProperty("video")
        private String video;
        /**
         * 申请提交的测试账号，审核版会显示
         * 非必填
         */
        @JsonProperty("test_account")
        private String testAccount;
        /**
         * 申请提交的测试密码，审核版会显示
         * 非必填
         */
        @JsonProperty("test_pwd")
        private String testPwd;
        /**
         * 申请提交的测试备注，审核版会显示
         * 非必填
         */
        @JsonProperty("test_remark")
        private String testRemark;
        /**
         * 申请提交的批量的appid
         */
        @JsonProperty("appid_list")
        private List<Integer> appidList;

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public List<String> getImgList() {
            return imgList;
        }

        public void setImgList(List<String> imgList) {
            this.imgList = imgList;
        }

        public String getVideo() {
            return video;
        }

        public void setVideo(String video) {
            this.video = video;
        }

        public String getTestAccount() {
            return testAccount;
        }

        public void setTestAccount(String testAccount) {
            this.testAccount = testAccount;
        }

        public String getTestPwd() {
            return testPwd;
        }

        public void setTestPwd(String testPwd) {
            this.testPwd = testPwd;
        }

        public String getTestRemark() {
            return testRemark;
        }

        public void setTestRemark(String testRemark) {
            this.testRemark = testRemark;
        }

        public List<Integer> getAppidList() {
            return appidList;
        }

        public void setAppidList(List<Integer> appidList) {
            this.appidList = appidList;
        }
    }

    class WeChatApplySetOrderPathInfoReq {
        /**
         * 批量申请的信息
         */
        @JsonProperty("batch_req")
        private WeChatApplySetOrderPathInfoReqBatchReq batchReq;

        public WeChatApplySetOrderPathInfoReqBatchReq getBatchReq() {
            return batchReq;
        }

        public void setBatchReq(WeChatApplySetOrderPathInfoReqBatchReq batchReq) {
            this.batchReq = batchReq;
        }
    }

    class WeChatApplySetOrderPathInfoResp extends WeChatBaseResp {
    }
}
