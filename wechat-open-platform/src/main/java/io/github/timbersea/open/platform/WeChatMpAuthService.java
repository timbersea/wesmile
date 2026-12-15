package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 小程序微信认证接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpAuthService {

    /**
     * 小程序认证
     * 接口英文名：secwxaapi_wxaauth
     * 小程序认证。
     */
    @POST("wxa/sec/wxaauth")
    WeChatSecwxaapiWxaauthResp secwxaapiWxaauth(
            @Body WeChatSecwxaapiWxaauthReq req);

    /**
     * 小程序认证进度查询
     * 接口英文名：secwxaapi_queryauth
     * 小程序认证进度查询
     */
    @POST("wxa/sec/queryauth")
    WeChatSecwxaapiQueryauthResp secwxaapiQueryauth(
            @Body WeChatSecwxaapiQueryauthReq req);

    /**
     * 小程序认证上传补充材料
     * 接口英文名：secwxaapi_uploadauthmaterial
     * 小程序认证上传补充材料
     */
    @POST("wxa/sec/uploadauthmaterial")
    WeChatSecwxaapiUploadauthmaterialResp secwxaapiUploadauthmaterial(
            @Body WeChatSecwxaapiUploadauthmaterialReq req);

    /**
     * 小程序认证重新提审
     * 接口英文名：secwxaapi_reauth
     * 小程序认证打被回后重新提审接口。
     */
    @POST("wxa/sec/reauth")
    WeChatSecwxaapiReauthResp secwxaapiReauth(
            @Body WeChatSecwxaapiReauthReq req);

    /**
     * 查询个人认证身份选项列表
     * 接口英文名：secwxaapi_authidentitytree
     * 认证身份职业信息查询
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/sec/authidentitytree")
    WeChatSecwxaapiAuthidentitytreeResp secwxaapiAuthidentitytree(
            @Query("access_token") String accessToken);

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

    class WeChatSecwxaapiWxaauthReqAuthDataContactInfo {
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

    class WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoElectronic {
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

    class WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoVat {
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

    class WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfo {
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
        private WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoElectronic electronic;
        /**
         * 发票类型=4时必填 增值税专票（数电类型）开票信息
         * 非必填
         */
        @JsonProperty("vat")
        private WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoVat vat;

        public Integer getInvoiceType() {
            return invoiceType;
        }

        public void setInvoiceType(Integer invoiceType) {
            this.invoiceType = invoiceType;
        }

        public WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoElectronic getElectronic() {
            return electronic;
        }

        public void setElectronic(WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoElectronic electronic) {
            this.electronic = electronic;
        }

        public WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoVat getVat() {
            return vat;
        }

        public void setVat(WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfoVat vat) {
            this.vat = vat;
        }
    }

    class WeChatSecwxaapiWxaauthReqAuthData {
        /**
         * 企业为1，个体工商户 为12，个人是15，详情参考：获取基本信息
         * 接口
         */
        @JsonProperty("customer_type")
        private Integer customerType;
        /**
         * 认证任务id，打回重审调用reauth时为必填
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 联系人信息
         */
        @JsonProperty("contact_info")
        private WeChatSecwxaapiWxaauthReqAuthDataContactInfo contactInfo;
        /**
         * 发票信息，如果是服务商代缴模式，不需要改参数
         * 非必填
         */
        @JsonProperty("invoice_info")
        private WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfo invoiceInfo;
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
         * 份选项列表里获取，填叶节点的name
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

        public WeChatSecwxaapiWxaauthReqAuthDataContactInfo getContactInfo() {
            return contactInfo;
        }

        public void setContactInfo(WeChatSecwxaapiWxaauthReqAuthDataContactInfo contactInfo) {
            this.contactInfo = contactInfo;
        }

        public WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfo getInvoiceInfo() {
            return invoiceInfo;
        }

        public void setInvoiceInfo(WeChatSecwxaapiWxaauthReqAuthDataInvoiceInfo invoiceInfo) {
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

    class WeChatSecwxaapiWxaauthReq {
        /**
         * 认证数据
         */
        @JsonProperty("auth_data")
        private WeChatSecwxaapiWxaauthReqAuthData authData;

        public WeChatSecwxaapiWxaauthReqAuthData getAuthData() {
            return authData;
        }

        public void setAuthData(WeChatSecwxaapiWxaauthReqAuthData authData) {
            this.authData = authData;
        }
    }

    class WeChatSecwxaapiWxaauthResp extends WeChatBaseResp {
        /**
         * 认证任务id
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 小程序管理员授权链接
         */
        @JsonProperty("auth_url")
        private String authUrl;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public String getAuthUrl() {
            return authUrl;
        }

        public void setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
        }
    }

    class WeChatSecwxaapiQueryauthReq {
        /**
         * 认证任务id
         */
        @JsonProperty("taskid")
        private String taskid;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }
    }

    class WeChatSecwxaapiQueryauthResp extends WeChatBaseResp {
        /**
         * 当前任务流程的状态码：0: 初始状态；1: 任务超时, 24小时内有
         * 效；2: 用户授权拒绝；3: 用户授权同意；4: 发起人脸流程；5:
         * 人脸认证失败；6: 人脸认证ok；7: 人脸认证后，已经提交手机号
         * 码下发验证码；8: 手机验证失败；9: 手机验证成功；11: 创建认
         * 证审核单失败；12: 创建认证审核审核单成功；14: 验证失败；15
         * : 等待支付
         */
        @JsonProperty("task_status")
        private Integer taskStatus;
        /**
         * 小程序管理员授权链接
         */
        @JsonProperty("auth_url")
        private String authUrl;
        /**
         * 审核单状态，创建认证审核审核单成功后该值有效。0：审核单不
         * 存在；1：待支付；2：审核中；3：打回重填；4：认证通过；5：
         * 认证最终失败（不能再修改）
         */
        @JsonProperty("apply_status")
        private Integer applyStatus;
        /**
         * 小程序后台展示的认证订单号
         */
        @JsonProperty("orderid")
        private Integer orderid;
        /**
         * 小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 当审核单被打回重填(apply_status=3)时有效
         */
        @JsonProperty("refill_reason")
        private String refillReason;
        /**
         * 审核最终失败的原因(apply_status=5)时有效
         */
        @JsonProperty("fail_reason")
        private String failReason;

        public Integer getTaskStatus() {
            return taskStatus;
        }

        public void setTaskStatus(Integer taskStatus) {
            this.taskStatus = taskStatus;
        }

        public String getAuthUrl() {
            return authUrl;
        }

        public void setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
        }

        public Integer getApplyStatus() {
            return applyStatus;
        }

        public void setApplyStatus(Integer applyStatus) {
            this.applyStatus = applyStatus;
        }

        public Integer getOrderid() {
            return orderid;
        }

        public void setOrderid(Integer orderid) {
            this.orderid = orderid;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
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
    }

    class WeChatSecwxaapiUploadauthmaterialReq {
        /**
         * 图片（image）: 不超过2M，支持PNG\JPEG\JPG\GIF格式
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

    class WeChatSecwxaapiUploadauthmaterialResp extends WeChatBaseResp {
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

    class WeChatSecwxaapiReauthReqAuthDataContactInfo {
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

    class WeChatSecwxaapiReauthReqAuthDataInvoiceInfoElectronic {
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

    class WeChatSecwxaapiReauthReqAuthDataInvoiceInfoVat {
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

    class WeChatSecwxaapiReauthReqAuthDataInvoiceInfo {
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
        private WeChatSecwxaapiReauthReqAuthDataInvoiceInfoElectronic electronic;
        /**
         * 发票类型=4时必填 增值税专票（数电类型）开票信息
         * 非必填
         */
        @JsonProperty("vat")
        private WeChatSecwxaapiReauthReqAuthDataInvoiceInfoVat vat;

        public Integer getInvoiceType() {
            return invoiceType;
        }

        public void setInvoiceType(Integer invoiceType) {
            this.invoiceType = invoiceType;
        }

        public WeChatSecwxaapiReauthReqAuthDataInvoiceInfoElectronic getElectronic() {
            return electronic;
        }

        public void setElectronic(WeChatSecwxaapiReauthReqAuthDataInvoiceInfoElectronic electronic) {
            this.electronic = electronic;
        }

        public WeChatSecwxaapiReauthReqAuthDataInvoiceInfoVat getVat() {
            return vat;
        }

        public void setVat(WeChatSecwxaapiReauthReqAuthDataInvoiceInfoVat vat) {
            this.vat = vat;
        }
    }

    class WeChatSecwxaapiReauthReqAuthData {
        /**
         * 企业为1，个体工商户 为12，个人是15，详情参考： <a href="https://developers.weixin.qq.com/doc/oplatform/openApi/OpenApiDoc/min">https://developers.weixin.qq.com/doc/oplatform/openApi/OpenApiDoc/min</a>
         * iprogram-management/basic-info-management/getAccountBasicI
         * nfo.html#%E8%B0%83%E7%94%A8%E6%96%B9%E5%BC%8F
         */
        @JsonProperty("customer_type")
        private Integer customerType;
        /**
         * 认证任务id，打回重审调用reauth时为必填
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 联系人信息
         */
        @JsonProperty("contact_info")
        private WeChatSecwxaapiReauthReqAuthDataContactInfo contactInfo;
        /**
         * 发票信息，如果是服务商代缴模式，不需要改参数
         * 非必填
         */
        @JsonProperty("invoice_info")
        private WeChatSecwxaapiReauthReqAuthDataInvoiceInfo invoiceInfo;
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
         * 认证类型为个人类型时可以选择要认证的身份，从/wxa/sec/authi
         * dentitytree 里获取，填叶节点的name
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

        public WeChatSecwxaapiReauthReqAuthDataContactInfo getContactInfo() {
            return contactInfo;
        }

        public void setContactInfo(WeChatSecwxaapiReauthReqAuthDataContactInfo contactInfo) {
            this.contactInfo = contactInfo;
        }

        public WeChatSecwxaapiReauthReqAuthDataInvoiceInfo getInvoiceInfo() {
            return invoiceInfo;
        }

        public void setInvoiceInfo(WeChatSecwxaapiReauthReqAuthDataInvoiceInfo invoiceInfo) {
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

    class WeChatSecwxaapiReauthReq {
        /**
         * 认证数据
         */
        @JsonProperty("auth_data")
        private WeChatSecwxaapiReauthReqAuthData authData;

        public WeChatSecwxaapiReauthReqAuthData getAuthData() {
            return authData;
        }

        public void setAuthData(WeChatSecwxaapiReauthReqAuthData authData) {
            this.authData = authData;
        }
    }

    class WeChatSecwxaapiReauthResp extends WeChatBaseResp {
        /**
         * 认证任务id
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 小程序管理员授权链接
         */
        @JsonProperty("auth_url")
        private String authUrl;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public String getAuthUrl() {
            return authUrl;
        }

        public void setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
        }
    }

    class WeChatSecwxaapiAuthidentitytreeResp extends WeChatBaseResp {
        /**
         * 职业树
         */
        @JsonProperty("identity_tree_list")
        private List<String> identityTreeList;

        public List<String> getIdentityTreeList() {
            return identityTreeList;
        }

        public void setIdentityTreeList(List<String> identityTreeList) {
            this.identityTreeList = identityTreeList;
        }
    }
}
