package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 小程序认证及备案接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpAuthIcpService {

    /**
     * 申请小程序认证及备案
     * 接口英文名：submitAuthAndIcp
     * 使用该接口可一步申请小程序认证及备案。 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发贴交流。
     */
    @POST("wxa/sec/submit_auth_and_icp")
    WeChatSubmitAuthAndIcpResp submitAuthAndIcp(
            @Body WeChatSubmitAuthAndIcpReq req);

    /**
     * 查询小程序认证及备案进度
     * 接口英文名：queryAuthAndIcp
     * 查询小程序认证及备案进度。
     */
    @POST("wxa/sec/query_auth_and_icp")
    WeChatQueryAuthAndIcpResp queryAuthAndIcp(
            @Body WeChatQueryAuthAndIcpReq req);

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

    class WeChatSubmitAuthAndIcpReqAuthDataContactInfo {
        /**
         * 认证联系人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 认证联系人邮箱
         */
        @JsonProperty("email")
        private String email;
        /**
         * 认证联系人手机号，仅打回重填时可填写
         * 非必填
         */
        @JsonProperty("mobile")
        private String mobile;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }
    }

    class WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoElectronic {
        /**
         * 纳税识别号（15位、17、18或20位）
         */
        @JsonProperty("id")
        private String id;
        /**
         * 发票备注（选填）
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoVat {
        /**
         * 企业电话
         */
        @JsonProperty("enterprise_phone")
        private String enterprisePhone;
        /**
         * 纳税识别号（15位、17、18或20位）
         */
        @JsonProperty("id")
        private String id;
        /**
         * 企业注册地址
         */
        @JsonProperty("enterprise_address")
        private String enterpriseAddress;
        /**
         * 企业开户银行（选填）
         * 非必填
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 企业银行账号（选填）
         * 非必填
         */
        @JsonProperty("bank_account")
        private String bankAccount;
        /**
         * 发票备注（选填）
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;

        public String getEnterprisePhone() {
            return enterprisePhone;
        }

        public void setEnterprisePhone(String enterprisePhone) {
            this.enterprisePhone = enterprisePhone;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getEnterpriseAddress() {
            return enterpriseAddress;
        }

        public void setEnterpriseAddress(String enterpriseAddress) {
            this.enterpriseAddress = enterpriseAddress;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getBankAccount() {
            return bankAccount;
        }

        public void setBankAccount(String bankAccount) {
            this.bankAccount = bankAccount;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfo {
        /**
         * 发票类型 1: 不开发票 2: 电子发票 3: ~~增值税专票~~（2024年
         * 4月3日起废弃） 4: 增值税专票（数电类型）
         */
        @JsonProperty("invoice_type")
        private Integer invoiceType;
        /**
         * 发票类型=2时必填 电子发票开票信息
         * 非必填
         */
        @JsonProperty("electronic")
        private WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoElectronic electronic;
        /**
         * 发票类型=4时必填 增值税专票（数电类型）开票信息
         * 非必填
         */
        @JsonProperty("vat")
        private WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoVat vat;

        public Integer getInvoiceType() {
            return invoiceType;
        }

        public void setInvoiceType(Integer invoiceType) {
            this.invoiceType = invoiceType;
        }

        public WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoElectronic getElectronic() {
            return electronic;
        }

        public void setElectronic(WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoElectronic electronic) {
            this.electronic = electronic;
        }

        public WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoVat getVat() {
            return vat;
        }

        public void setVat(WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfoVat vat) {
            this.vat = vat;
        }
    }

    class WeChatSubmitAuthAndIcpReqAuthData {
        /**
         * 企业为1，个体工商户 为12，个人是15，详情参考： 获取基本信
         * 息接口
         */
        @JsonProperty("customer_type")
        private Integer customerType;
        /**
         * 认证任务id
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 联系人信息
         */
        @JsonProperty("contact_info")
        private WeChatSubmitAuthAndIcpReqAuthDataContactInfo contactInfo;
        /**
         * 发票信息，如果是服务商代缴模式，不需要改参数
         * 非必填
         */
        @JsonProperty("invoice_info")
        private WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfo invoiceInfo;
        /**
         * 非个人类型必填。主体资质材料 media_id 支持jpg,jpeg .bmp.gi
         * f .png格式，仅支持一张图片
         * 非必填
         */
        @JsonProperty("qualification")
        private String qualification;
        /**
         * 主体资质其他证明材料 media_id 支持jpg,jpeg .bmp.gif .png格
         * 式，最多上传10张图片
         * 非必填
         */
        @JsonProperty("qualification_other")
        private List<String> qualificationOther;
        /**
         * 小程序账号名称
         */
        @JsonProperty("account_name")
        private String accountName;
        /**
         * 小程序账号名称命名类型 1：基于自选词汇命名 2：基于商标命名
         */
        @JsonProperty("account_name_type")
        private Integer accountNameType;
        /**
         * 名称命中关键词-补充材料 media_id 支持jpg,jpeg .bmp.gif .pn
         * g格式，支持上传多张图片
         * 非必填
         */
        @JsonProperty("account_supplemental")
        private List<String> accountSupplemental;
        /**
         * 支付方式 1：消耗服务商预购包 2：小程序开发者自行支付
         */
        @JsonProperty("pay_type")
        private Integer payType;
        /**
         * 认证类型为个人类型时可以选择要认证的身份，从查询个人认证身
         * 份选项列表 里获取，填叶节点的name
         * 非必填
         */
        @JsonProperty("auth_identification")
        private String authIdentification;
        /**
         * 填了auth_identification则必填。身份证明材料 media_id （1）
         * 基于不同认证身份上传不同的材料；（2）认证类型=1时选填，支
         * 持上传10张图片（3）支持jpg,jpeg .bmp.gif .png格式
         * 非必填
         */
        @JsonProperty("auth_ident_material")
        private List<String> authIdentMaterial;
        /**
         * 第三方联系电话
         */
        @JsonProperty("third_party_phone")
        private String thirdPartyPhone;
        /**
         * 选择服务商代缴模式时必填。服务市场appid，该服务市场账号主
         * 体必须与服务商账号主体一致
         */
        @JsonProperty("service_appid")
        private String serviceAppid;

        public Integer getCustomerType() {
            return customerType;
        }

        public void setCustomerType(Integer customerType) {
            this.customerType = customerType;
        }

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public WeChatSubmitAuthAndIcpReqAuthDataContactInfo getContactInfo() {
            return contactInfo;
        }

        public void setContactInfo(WeChatSubmitAuthAndIcpReqAuthDataContactInfo contactInfo) {
            this.contactInfo = contactInfo;
        }

        public WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfo getInvoiceInfo() {
            return invoiceInfo;
        }

        public void setInvoiceInfo(WeChatSubmitAuthAndIcpReqAuthDataInvoiceInfo invoiceInfo) {
            this.invoiceInfo = invoiceInfo;
        }

        public String getQualification() {
            return qualification;
        }

        public void setQualification(String qualification) {
            this.qualification = qualification;
        }

        public List<String> getQualificationOther() {
            return qualificationOther;
        }

        public void setQualificationOther(List<String> qualificationOther) {
            this.qualificationOther = qualificationOther;
        }

        public String getAccountName() {
            return accountName;
        }

        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }

        public Integer getAccountNameType() {
            return accountNameType;
        }

        public void setAccountNameType(Integer accountNameType) {
            this.accountNameType = accountNameType;
        }

        public List<String> getAccountSupplemental() {
            return accountSupplemental;
        }

        public void setAccountSupplemental(List<String> accountSupplemental) {
            this.accountSupplemental = accountSupplemental;
        }

        public Integer getPayType() {
            return payType;
        }

        public void setPayType(Integer payType) {
            this.payType = payType;
        }

        public String getAuthIdentification() {
            return authIdentification;
        }

        public void setAuthIdentification(String authIdentification) {
            this.authIdentification = authIdentification;
        }

        public List<String> getAuthIdentMaterial() {
            return authIdentMaterial;
        }

        public void setAuthIdentMaterial(List<String> authIdentMaterial) {
            this.authIdentMaterial = authIdentMaterial;
        }

        public String getThirdPartyPhone() {
            return thirdPartyPhone;
        }

        public void setThirdPartyPhone(String thirdPartyPhone) {
            this.thirdPartyPhone = thirdPartyPhone;
        }

        public String getServiceAppid() {
            return serviceAppid;
        }

        public void setServiceAppid(String serviceAppid) {
            this.serviceAppid = serviceAppid;
        }
    }

    class WeChatSubmitAuthAndIcpReqIcpSubjectBaseInfo {
        /**
         * 主体性质，选项参考 获取单位性质，仅支持企业、个体工商户、
         * 个人，示例值： INLINECODE_11
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 主办单位名称，示例值： INLINECODE_12
         */
        @JsonProperty("name")
        private String name;
        /**
         * 备案省份，使用省份代码，示例值： INLINECODE_13 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("province")
        private String province;
        /**
         * 备案城市，使用城市代码，示例值： INLINECODE_14 (参考：获取
         * 区域信息接口)
         */
        @JsonProperty("city")
        private String city;
        /**
         * 备案县区，使用县区代码，示例值： INLINECODE_15 (参考获取区
         * 域信息接口)
         */
        @JsonProperty("district")
        private String district;
        /**
         * 通讯地址，必须属于备案省市区，地址开头的省市区不用填入，例
         * 如：通信地址为“北京市朝阳区高碑店路181号1栋12345室”时，
         * 只需要填写  INLINECODE_16  即可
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

    class WeChatSubmitAuthAndIcpReqIcpSubjectPersonalInfo {
        /**
         * 临时居住证明照片 media_id，个人备案且非本省人员，需要提供
         * 居住证、暂住证、社保证明、房产证等临时居住证明，示例值： I
         * NLINECODE_18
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

    class WeChatSubmitAuthAndIcpReqIcpSubjectOrganizeInfo {
        /**
         * 主体证件类型，示例值： INLINECODE_20 (参考：获取证件类型接
         * 口)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 主体证件号码，示例值： INLINECODE_21
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 主体证件住所，示例值： INLINECODE_22
         */
        @JsonProperty("certificate_address")
        private String certificateAddress;
        /**
         * 主体证件照片 media_id，如果小程序主体为非个人类型，则必填
         * ，示例值： INLINECODE_23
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

    class WeChatSubmitAuthAndIcpReqIcpSubjectPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_25
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_26
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_27
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_28
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_29 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_30
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_31
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_32 ，示例值： INLINECODE_33
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_34
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_35
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_36
         * 非必填
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_37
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

    class WeChatSubmitAuthAndIcpReqIcpSubjectLegalPersonInfo {
        /**
         * 法人代表姓名，示例值： INLINECODE_39
         */
        @JsonProperty("name")
        private String name;
        /**
         * 法人证件号码，示例值： INLINECODE_40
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

    class WeChatSubmitAuthAndIcpReqIcpSubject {
        /**
         * 主体基本信息
         */
        @JsonProperty("base_info")
        private WeChatSubmitAuthAndIcpReqIcpSubjectBaseInfo baseInfo;
        /**
         * 个人主体额外信息
         * 非必填
         */
        @JsonProperty("personal_info")
        private WeChatSubmitAuthAndIcpReqIcpSubjectPersonalInfo personalInfo;
        /**
         * 主体额外信息（个人备案时，如果存在与主体负责人信息相同的字
         * 段，则填入相同的值）
         */
        @JsonProperty("organize_info")
        private WeChatSubmitAuthAndIcpReqIcpSubjectOrganizeInfo organizeInfo;
        /**
         * 主体负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatSubmitAuthAndIcpReqIcpSubjectPrincipalInfo principalInfo;
        /**
         * 法人信息（非个人备案，且主体负责人不是法人时，必填）
         * 非必填
         */
        @JsonProperty("legal_person_info")
        private WeChatSubmitAuthAndIcpReqIcpSubjectLegalPersonInfo legalPersonInfo;

        public WeChatSubmitAuthAndIcpReqIcpSubjectBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatSubmitAuthAndIcpReqIcpSubjectBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatSubmitAuthAndIcpReqIcpSubjectPersonalInfo getPersonalInfo() {
            return personalInfo;
        }

        public void setPersonalInfo(WeChatSubmitAuthAndIcpReqIcpSubjectPersonalInfo personalInfo) {
            this.personalInfo = personalInfo;
        }

        public WeChatSubmitAuthAndIcpReqIcpSubjectOrganizeInfo getOrganizeInfo() {
            return organizeInfo;
        }

        public void setOrganizeInfo(WeChatSubmitAuthAndIcpReqIcpSubjectOrganizeInfo organizeInfo) {
            this.organizeInfo = organizeInfo;
        }

        public WeChatSubmitAuthAndIcpReqIcpSubjectPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatSubmitAuthAndIcpReqIcpSubjectPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }

        public WeChatSubmitAuthAndIcpReqIcpSubjectLegalPersonInfo getLegalPersonInfo() {
            return legalPersonInfo;
        }

        public void setLegalPersonInfo(WeChatSubmitAuthAndIcpReqIcpSubjectLegalPersonInfo legalPersonInfo) {
            this.legalPersonInfo = legalPersonInfo;
        }
    }

    class WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfoNrlxDetails {
        /**
         * 前置审批类型，示例值： INLINECODE_44 (参考：获取前置审批项
         * 接口)
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 前置审批号，如果前置审批类型不是“以上都不涉及”，则必填，
         * 示例值： INLINECODE_45
         * 非必填
         */
        @JsonProperty("code")
        private String code;
        /**
         * 前置审批媒体材料 media_id，如果前置审批类型不是“以上都不
         * 涉及”，则必填，示例值： INLINECODE_46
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

    class WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfo {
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
         * 例值： INLINECODE_42 (参考：获取小程序服务类型接口)
         */
        @JsonProperty("service_content_types")
        private String serviceContentTypes;
        /**
         * 前置审批项，列表中不能存在重复的前置审批类型id，如不涉及前
         * 置审批项，也需要填“以上都不涉及”
         */
        @JsonProperty("nrlx_details")
        private List<WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfoNrlxDetails> nrlxDetails;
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

        public List<WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfoNrlxDetails> getNrlxDetails() {
            return nrlxDetails;
        }

        public void setNrlxDetails(List<WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfoNrlxDetails> nrlxDetails) {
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

    class WeChatSubmitAuthAndIcpReqIcpAppletsPrincipalInfo {
        /**
         * 负责人姓名，示例值： INLINECODE_48
         */
        @JsonProperty("name")
        private String name;
        /**
         * 负责人联系方式，示例值： INLINECODE_49
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 负责人电子邮件，示例值： INLINECODE_50
         */
        @JsonProperty("email")
        private String email;
        /**
         * 负责人应急联系方式，示例值： INLINECODE_51
         */
        @JsonProperty("emergency_contact")
        private String emergencyContact;
        /**
         * 负责人证件类型，示例值： INLINECODE_52 (参考：获取证件类型
         * 接口，此处只能填入单位性质属于个人的证件类型)
         */
        @JsonProperty("certificate_type")
        private Integer certificateType;
        /**
         * 负责人证件号码，示例值： INLINECODE_53
         */
        @JsonProperty("certificate_number")
        private String certificateNumber;
        /**
         * 负责人证件有效期起始日期，格式为 YYYYmmdd，示例值： INLINE
         * CODE_54
         */
        @JsonProperty("certificate_validity_date_start")
        private String certificateValidityDateStart;
        /**
         * 负责人证件有效期终止日期，格式为 YYYYmmdd，如证件长期有效
         * ，请填写  INLINECODE_55 ，示例值： INLINECODE_56
         */
        @JsonProperty("certificate_validity_date_end")
        private String certificateValidityDateEnd;
        /**
         * 负责人证件正面照片 media_id（身份证为人像面），示例值： IN
         * LINECODE_57
         */
        @JsonProperty("certificate_photo_front")
        private String certificatePhotoFront;
        /**
         * 负责人证件背面照片 media_id（身份证为国徽面），示例值： IN
         * LINECODE_58
         */
        @JsonProperty("certificate_photo_back")
        private String certificatePhotoBack;
        /**
         * 授权书 media_id，当主体负责人不是法人时需要主体负责人授权
         * 书，当小程序负责人不是法人时需要小程序负责人授权书，示例值
         * ： INLINECODE_59
         * 非必填
         */
        @JsonProperty("authorization_letter")
        private String authorizationLetter;
        /**
         * 扫脸认证任务id(扫脸认证接口返回的task_id)，仅小程序负责人
         * 需要扫脸，主体负责人无需扫脸，示例值： INLINECODE_60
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

    class WeChatSubmitAuthAndIcpReqIcpApplets {
        /**
         * 微信小程序基本信息
         */
        @JsonProperty("base_info")
        private WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfo baseInfo;
        /**
         * 小程序负责人信息
         */
        @JsonProperty("principal_info")
        private WeChatSubmitAuthAndIcpReqIcpAppletsPrincipalInfo principalInfo;

        public WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatSubmitAuthAndIcpReqIcpAppletsBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public WeChatSubmitAuthAndIcpReqIcpAppletsPrincipalInfo getPrincipalInfo() {
            return principalInfo;
        }

        public void setPrincipalInfo(WeChatSubmitAuthAndIcpReqIcpAppletsPrincipalInfo principalInfo) {
            this.principalInfo = principalInfo;
        }
    }

    class WeChatSubmitAuthAndIcpReqIcpMaterials {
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

    class WeChatSubmitAuthAndIcpReq {
        /**
         * 认证数据
         */
        @JsonProperty("auth_data")
        private WeChatSubmitAuthAndIcpReqAuthData authData;
        /**
         * 备案主体信息
         */
        @JsonProperty("icp_subject")
        private WeChatSubmitAuthAndIcpReqIcpSubject icpSubject;
        /**
         * 微信小程序信息
         */
        @JsonProperty("icp_applets")
        private WeChatSubmitAuthAndIcpReqIcpApplets icpApplets;
        /**
         * 其他备案媒体材料
         */
        @JsonProperty("icp_materials")
        private WeChatSubmitAuthAndIcpReqIcpMaterials icpMaterials;

        public WeChatSubmitAuthAndIcpReqAuthData getAuthData() {
            return authData;
        }

        public void setAuthData(WeChatSubmitAuthAndIcpReqAuthData authData) {
            this.authData = authData;
        }

        public WeChatSubmitAuthAndIcpReqIcpSubject getIcpSubject() {
            return icpSubject;
        }

        public void setIcpSubject(WeChatSubmitAuthAndIcpReqIcpSubject icpSubject) {
            this.icpSubject = icpSubject;
        }

        public WeChatSubmitAuthAndIcpReqIcpApplets getIcpApplets() {
            return icpApplets;
        }

        public void setIcpApplets(WeChatSubmitAuthAndIcpReqIcpApplets icpApplets) {
            this.icpApplets = icpApplets;
        }

        public WeChatSubmitAuthAndIcpReqIcpMaterials getIcpMaterials() {
            return icpMaterials;
        }

        public void setIcpMaterials(WeChatSubmitAuthAndIcpReqIcpMaterials icpMaterials) {
            this.icpMaterials = icpMaterials;
        }
    }

    class WeChatSubmitAuthAndIcpRespHints {
        /**
         * 字段校验的错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 校验失败的字段，示例值： INLINECODE_63
         */
        @JsonProperty("err_field")
        private String errField;
        /**
         * 校验失败提示信息，示例值： INLINECODE_64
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

    class WeChatSubmitAuthAndIcpResp extends WeChatBaseResp {
        /**
         * 错误提示
         */
        @JsonProperty("hints")
        private List<WeChatSubmitAuthAndIcpRespHints> hints;
        /**
         * 小程序认证及备案任务流程 id
         */
        @JsonProperty("procedure_id")
        private String procedureId;
        /**
         * 小程序认证认证审核费用付费链接，当 pay_type 为 2 时返回
         */
        @JsonProperty("pay_url")
        private String payUrl;

        public List<WeChatSubmitAuthAndIcpRespHints> getHints() {
            return hints;
        }

        public void setHints(List<WeChatSubmitAuthAndIcpRespHints> hints) {
            this.hints = hints;
        }

        public String getProcedureId() {
            return procedureId;
        }

        public void setProcedureId(String procedureId) {
            this.procedureId = procedureId;
        }

        public String getPayUrl() {
            return payUrl;
        }

        public void setPayUrl(String payUrl) {
            this.payUrl = payUrl;
        }
    }

    class WeChatQueryAuthAndIcpReq {
        /**
         * 小程序认证及备案任务流程id
         */
        @JsonProperty("procedure_id")
        private String procedureId;

        public String getProcedureId() {
            return procedureId;
        }

        public void setProcedureId(String procedureId) {
            this.procedureId = procedureId;
        }
    }

    class WeChatQueryAuthAndIcpRespIcpAuditHints {
        /**
         * 字段校验的错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 校验失败的字段，示例值： INLINECODE_17
         */
        @JsonProperty("err_field")
        private String errField;
        /**
         * 校验失败提示信息，示例值： INLINECODE_18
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

    class WeChatQueryAuthAndIcpRespIcpAuditAuditData {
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

    class WeChatQueryAuthAndIcpRespIcpAudit {
        /**
         * 错误提示，创建备案审核单失败时返回（ INLINECODE_8  为  INL
         * INECODE_9 ）
         */
        @JsonProperty("hints")
        private List<WeChatQueryAuthAndIcpRespIcpAuditHints> hints;
        /**
         * 驳回原因，备案不通过时返回（ INLINECODE_10  为  INLINECODE
         * _11 、 INLINECODE_12 ）
         */
        @JsonProperty("audit_data")
        private List<WeChatQueryAuthAndIcpRespIcpAuditAuditData> auditData;
        /**
         * 管局短信核验状态，仅当任务流程状态为  INLINECODE_13 （备案
         * 管局审核中）的时候才有效。1：等待核验中，2：核验完成，3：
         * 核验超时。
         */
        @JsonProperty("sms_verify_status")
        private Integer smsVerifyStatus;

        public List<WeChatQueryAuthAndIcpRespIcpAuditHints> getHints() {
            return hints;
        }

        public void setHints(List<WeChatQueryAuthAndIcpRespIcpAuditHints> hints) {
            this.hints = hints;
        }

        public List<WeChatQueryAuthAndIcpRespIcpAuditAuditData> getAuditData() {
            return auditData;
        }

        public void setAuditData(List<WeChatQueryAuthAndIcpRespIcpAuditAuditData> auditData) {
            this.auditData = auditData;
        }

        public Integer getSmsVerifyStatus() {
            return smsVerifyStatus;
        }

        public void setSmsVerifyStatus(Integer smsVerifyStatus) {
            this.smsVerifyStatus = smsVerifyStatus;
        }
    }

    class WeChatQueryAuthAndIcpResp extends WeChatBaseResp {
        /**
         * 当前任务流程状态，见下方任务流程状态枚举
         */
        @JsonProperty("procedure_status")
        private Integer procedureStatus;
        /**
         * 小程序后台展示的认证订单号
         */
        @JsonProperty("orderid")
        private Integer orderid;
        /**
         * 小程序认证审核单被驳回（ INLINECODE_3  为  INLINECODE_4 ）
         * 时有效
         */
        @JsonProperty("refill_reason")
        private String refillReason;
        /**
         * 小程序认证审核最终失败的原因（ INLINECODE_5  为  INLINECOD
         * E_6 ）时有效
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 小程序备案相关信息
         */
        @JsonProperty("icp_audit")
        private WeChatQueryAuthAndIcpRespIcpAudit icpAudit;

        public Integer getProcedureStatus() {
            return procedureStatus;
        }

        public void setProcedureStatus(Integer procedureStatus) {
            this.procedureStatus = procedureStatus;
        }

        public Integer getOrderid() {
            return orderid;
        }

        public void setOrderid(Integer orderid) {
            this.orderid = orderid;
        }

        public String getRefillReason() {
            return refillReason;
        }

        public void setRefillReason(String refillReason) {
            this.refillReason = refillReason;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public WeChatQueryAuthAndIcpRespIcpAudit getIcpAudit() {
            return icpAudit;
        }

        public void setIcpAudit(WeChatQueryAuthAndIcpRespIcpAudit icpAudit) {
            this.icpAudit = icpAudit;
        }
    }
}
