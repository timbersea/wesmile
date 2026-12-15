package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 商户开票接口接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatInvoiceBizService {

    /**
     * 查询与设置授权页与商户信息
     * 接口英文名：invoicebizsetattr
     * 本接口提供了一系列用于管理授权页和商户信息的功能： 授权页字段管理： 商户与开票平台关联管理： 商户联系方式管理： 这些接口通过get参数来决定具体的用法，适用于不同的场景和需求，具体参数和适用场景如下 | Action
     * | 描述                                                                                           | 备注
     */
    @POST("card/invoice/setbizattr")
    WeChatInvoicebizsetattrResp invoicebizsetattr(
            @Query("action") String action,
            @Body WeChatInvoicebizsetattrReq req);

    /**
     * 查询授权信息
     * 接口英文名：invoiceBizGetAuthData
     * 执收单位可以调用该接口查询订单是否有被用户授权。
     */
    @POST("card/invoice/getauthdata")
    WeChatInvoiceBizGetAuthDataResp invoiceBizGetAuthData(
            @Body WeChatInvoiceBizGetAuthDataReq req);

    /**
     * 获取授权页链接
     * 接口英文名：invoicebizgetauthurl
     * 本接口供商户调用。商户通过本接口传入订单号、开票平台标识等参数，获取授权页的链接。在微信中向用户展示授权页，当用户点击了授权页上的“领取发票”/“申请开票”按钮后，即完成了订单号与该用户的授权关系绑定，后续开票平台可凭此订单号发起将发票卡券插入用户卡包的请求，微信也将据此授权关系校验是否放行插卡请求。 授权页包括三种样式，商户可以通过传入不同type的值进行调用。各样式授权页如下图所示：
     */
    @POST("card/invoice/getauthurl")
    WeChatInvoicebizgetauthurlResp invoicebizgetauthurl(
            @Body WeChatInvoicebizgetauthurlReq req);

    /**
     * 拒绝开票
     * 接口英文名：invoicebizrejectinsert
     * 用户完成授权后，商户若发现用户提交信息错误、或者发生了退款时，可以调用该接口拒绝开票并告知用户。
     * 拒绝开票后，该订单无法向用户再次开票。已经拒绝开票的订单，无法再次使用，如果要重新开票，需使用新的order_id，获取授权链接，让用户再次授权。 调用接口后用户侧收到的通知消息如下图所示： ![]
     * (<a href="https://mmbiz.qpic.cn/mmbiz_png/PiajxSqBRaEJsqKkSJGg4TJaOxRGecbtOgI6ictdeopotbtRIabfbQ6hECA0GgKJU2MlEXUWulTPX2pa34Zb1DdA/0?wx_fmt=png">https://mmbiz.qpic.cn/mmbiz_png/PiajxSqBRaEJsqKkSJGg4TJaOxRGecbtOgI6ictdeopotbtRIabfbQ6hECA0GgKJU2MlEXUWulTPX2pa34Zb1DdA/0?wx_fmt=png</a>)
     */
    @POST("card/invoice/rejectinsert")
    WeChatInvoicebizrejectinsertResp invoicebizrejectinsert(
            @Body WeChatInvoicebizrejectinsertReq req);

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

    class WeChatInvoicebizsetattrReqAuthFieldUserFieldCustomField {
        /**
         * 字段名
         */
        @JsonProperty("key")
        private String key;
        /**
         * 0：否，1：是， 默认为0
         * 非必填
         */
        @JsonProperty("is_require")
        private Integer isRequire;
        /**
         * 提示文案
         * 非必填
         */
        @JsonProperty("notice")
        private String notice;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public Integer getIsRequire() {
            return isRequire;
        }

        public void setIsRequire(Integer isRequire) {
            this.isRequire = isRequire;
        }

        public String getNotice() {
            return notice;
        }

        public void setNotice(String notice) {
            this.notice = notice;
        }
    }

    class WeChatInvoicebizsetattrReqAuthFieldUserField {
        /**
         * 是否填写抬头，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_title")
        private Integer showTitle;
        /**
         * 是否填写电话号码，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_phone")
        private Integer showPhone;
        /**
         * 是否填写邮箱，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_email")
        private Integer showEmail;
        /**
         * 电话号码是否必填,0为否，1为是
         * 非必填
         */
        @JsonProperty("require_phone")
        private Integer requirePhone;
        /**
         * 邮箱是否必填，0位否，1为是
         * 非必填
         */
        @JsonProperty("require_email")
        private Integer requireEmail;
        /**
         * 自定义字段
         * 非必填
         */
        @JsonProperty("custom_field")
        private List<WeChatInvoicebizsetattrReqAuthFieldUserFieldCustomField> customField;

        public Integer getShowTitle() {
            return showTitle;
        }

        public void setShowTitle(Integer showTitle) {
            this.showTitle = showTitle;
        }

        public Integer getShowPhone() {
            return showPhone;
        }

        public void setShowPhone(Integer showPhone) {
            this.showPhone = showPhone;
        }

        public Integer getShowEmail() {
            return showEmail;
        }

        public void setShowEmail(Integer showEmail) {
            this.showEmail = showEmail;
        }

        public Integer getRequirePhone() {
            return requirePhone;
        }

        public void setRequirePhone(Integer requirePhone) {
            this.requirePhone = requirePhone;
        }

        public Integer getRequireEmail() {
            return requireEmail;
        }

        public void setRequireEmail(Integer requireEmail) {
            this.requireEmail = requireEmail;
        }

        public List<WeChatInvoicebizsetattrReqAuthFieldUserFieldCustomField> getCustomField() {
            return customField;
        }

        public void setCustomField(List<WeChatInvoicebizsetattrReqAuthFieldUserFieldCustomField> customField) {
            this.customField = customField;
        }
    }

    class WeChatInvoicebizsetattrReqAuthFieldBizFieldCustomField {
        /**
         * 字段名
         */
        @JsonProperty("key")
        private String key;
        /**
         * 0：否，1：是， 默认为0
         * 非必填
         */
        @JsonProperty("is_require")
        private Integer isRequire;
        /**
         * 提示文案
         * 非必填
         */
        @JsonProperty("notice")
        private String notice;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public Integer getIsRequire() {
            return isRequire;
        }

        public void setIsRequire(Integer isRequire) {
            this.isRequire = isRequire;
        }

        public String getNotice() {
            return notice;
        }

        public void setNotice(String notice) {
            this.notice = notice;
        }
    }

    class WeChatInvoicebizsetattrReqAuthFieldBizField {
        /**
         * 是否填写抬头，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_title")
        private Integer showTitle;
        /**
         * 是否填写税号，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_tax_no")
        private Integer showTaxNo;
        /**
         * 是否填写单位地址，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_addr")
        private Integer showAddr;
        /**
         * 是否填写电话号码，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_phone")
        private Integer showPhone;
        /**
         * 是否填写开户银行，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_bank_type")
        private Integer showBankType;
        /**
         * 是否填写银行账号，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_bank_no")
        private Integer showBankNo;
        /**
         * 税号是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_tax_no")
        private Integer requireTaxNo;
        /**
         * 单位地址是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_addr")
        private Integer requireAddr;
        /**
         * 电话号码是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_phone")
        private Integer requirePhone;
        /**
         * 开户行是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_bank_type")
        private Integer requireBankType;
        /**
         * 银行账号是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_bank_no")
        private Integer requireBankNo;
        /**
         * 自定义字段
         * 非必填
         */
        @JsonProperty("custom_field")
        private List<WeChatInvoicebizsetattrReqAuthFieldBizFieldCustomField> customField;

        public Integer getShowTitle() {
            return showTitle;
        }

        public void setShowTitle(Integer showTitle) {
            this.showTitle = showTitle;
        }

        public Integer getShowTaxNo() {
            return showTaxNo;
        }

        public void setShowTaxNo(Integer showTaxNo) {
            this.showTaxNo = showTaxNo;
        }

        public Integer getShowAddr() {
            return showAddr;
        }

        public void setShowAddr(Integer showAddr) {
            this.showAddr = showAddr;
        }

        public Integer getShowPhone() {
            return showPhone;
        }

        public void setShowPhone(Integer showPhone) {
            this.showPhone = showPhone;
        }

        public Integer getShowBankType() {
            return showBankType;
        }

        public void setShowBankType(Integer showBankType) {
            this.showBankType = showBankType;
        }

        public Integer getShowBankNo() {
            return showBankNo;
        }

        public void setShowBankNo(Integer showBankNo) {
            this.showBankNo = showBankNo;
        }

        public Integer getRequireTaxNo() {
            return requireTaxNo;
        }

        public void setRequireTaxNo(Integer requireTaxNo) {
            this.requireTaxNo = requireTaxNo;
        }

        public Integer getRequireAddr() {
            return requireAddr;
        }

        public void setRequireAddr(Integer requireAddr) {
            this.requireAddr = requireAddr;
        }

        public Integer getRequirePhone() {
            return requirePhone;
        }

        public void setRequirePhone(Integer requirePhone) {
            this.requirePhone = requirePhone;
        }

        public Integer getRequireBankType() {
            return requireBankType;
        }

        public void setRequireBankType(Integer requireBankType) {
            this.requireBankType = requireBankType;
        }

        public Integer getRequireBankNo() {
            return requireBankNo;
        }

        public void setRequireBankNo(Integer requireBankNo) {
            this.requireBankNo = requireBankNo;
        }

        public List<WeChatInvoicebizsetattrReqAuthFieldBizFieldCustomField> getCustomField() {
            return customField;
        }

        public void setCustomField(List<WeChatInvoicebizsetattrReqAuthFieldBizFieldCustomField> customField) {
            this.customField = customField;
        }
    }

    class WeChatInvoicebizsetattrReqAuthField {
        /**
         * 授权页个人发票字段
         */
        @JsonProperty("user_field")
        private WeChatInvoicebizsetattrReqAuthFieldUserField userField;
        /**
         * 授权页单位发票字段
         */
        @JsonProperty("biz_field")
        private WeChatInvoicebizsetattrReqAuthFieldBizField bizField;

        public WeChatInvoicebizsetattrReqAuthFieldUserField getUserField() {
            return userField;
        }

        public void setUserField(WeChatInvoicebizsetattrReqAuthFieldUserField userField) {
            this.userField = userField;
        }

        public WeChatInvoicebizsetattrReqAuthFieldBizField getBizField() {
            return bizField;
        }

        public void setBizField(WeChatInvoicebizsetattrReqAuthFieldBizField bizField) {
            this.bizField = bizField;
        }
    }

    class WeChatInvoicebizsetattrReqPaymchInfo {
        /**
         * 微信支付商户号
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 为该商户提供开票服务的开票平台 id ，由开票平台提供给商户
         */
        @JsonProperty("s_pappid")
        private String sPappid;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }
    }

    class WeChatInvoicebizsetattrReqContact {
        /**
         * 开票超时时间
         */
        @JsonProperty("time_out")
        private Integer timeOut;
        /**
         * 联系电话
         */
        @JsonProperty("phone")
        private String phone;

        public Integer getTimeOut() {
            return timeOut;
        }

        public void setTimeOut(Integer timeOut) {
            this.timeOut = timeOut;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }

    class WeChatInvoicebizsetattrReq {
        /**
         * 授权页字段（set_auth_field使用）
         */
        @JsonProperty("auth_field")
        private WeChatInvoicebizsetattrReqAuthField authField;
        /**
         * 微信商户号与开票平台关系信息（set_pay_mch使用）
         */
        @JsonProperty("paymch_info")
        private WeChatInvoicebizsetattrReqPaymchInfo paymchInfo;
        /**
         * 联系方式信息(set_contact使用）
         */
        @JsonProperty("contact")
        private WeChatInvoicebizsetattrReqContact contact;

        public WeChatInvoicebizsetattrReqAuthField getAuthField() {
            return authField;
        }

        public void setAuthField(WeChatInvoicebizsetattrReqAuthField authField) {
            this.authField = authField;
        }

        public WeChatInvoicebizsetattrReqPaymchInfo getPaymchInfo() {
            return paymchInfo;
        }

        public void setPaymchInfo(WeChatInvoicebizsetattrReqPaymchInfo paymchInfo) {
            this.paymchInfo = paymchInfo;
        }

        public WeChatInvoicebizsetattrReqContact getContact() {
            return contact;
        }

        public void setContact(WeChatInvoicebizsetattrReqContact contact) {
            this.contact = contact;
        }
    }

    class WeChatInvoicebizsetattrRespAuthFieldUserFieldCustomField {
        /**
         * 字段名
         */
        @JsonProperty("key")
        private String key;
        /**
         * 0：否，1：是， 默认为0
         * 非必填
         */
        @JsonProperty("is_require")
        private Integer isRequire;
        /**
         * 提示文案
         * 非必填
         */
        @JsonProperty("notice")
        private String notice;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public Integer getIsRequire() {
            return isRequire;
        }

        public void setIsRequire(Integer isRequire) {
            this.isRequire = isRequire;
        }

        public String getNotice() {
            return notice;
        }

        public void setNotice(String notice) {
            this.notice = notice;
        }
    }

    class WeChatInvoicebizsetattrRespAuthFieldUserField {
        /**
         * 是否填写抬头，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_title")
        private Integer showTitle;
        /**
         * 是否填写电话号码，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_phone")
        private Integer showPhone;
        /**
         * 是否填写邮箱，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_email")
        private Integer showEmail;
        /**
         * 电话号码是否必填,0为否，1为是
         * 非必填
         */
        @JsonProperty("require_phone")
        private Integer requirePhone;
        /**
         * 邮箱是否必填，0位否，1为是
         * 非必填
         */
        @JsonProperty("require_email")
        private Integer requireEmail;
        /**
         * 自定义字段
         * 非必填
         */
        @JsonProperty("custom_field")
        private List<WeChatInvoicebizsetattrRespAuthFieldUserFieldCustomField> customField;

        public Integer getShowTitle() {
            return showTitle;
        }

        public void setShowTitle(Integer showTitle) {
            this.showTitle = showTitle;
        }

        public Integer getShowPhone() {
            return showPhone;
        }

        public void setShowPhone(Integer showPhone) {
            this.showPhone = showPhone;
        }

        public Integer getShowEmail() {
            return showEmail;
        }

        public void setShowEmail(Integer showEmail) {
            this.showEmail = showEmail;
        }

        public Integer getRequirePhone() {
            return requirePhone;
        }

        public void setRequirePhone(Integer requirePhone) {
            this.requirePhone = requirePhone;
        }

        public Integer getRequireEmail() {
            return requireEmail;
        }

        public void setRequireEmail(Integer requireEmail) {
            this.requireEmail = requireEmail;
        }

        public List<WeChatInvoicebizsetattrRespAuthFieldUserFieldCustomField> getCustomField() {
            return customField;
        }

        public void setCustomField(List<WeChatInvoicebizsetattrRespAuthFieldUserFieldCustomField> customField) {
            this.customField = customField;
        }
    }

    class WeChatInvoicebizsetattrRespAuthFieldBizFieldCustomField {
        /**
         * 字段名
         */
        @JsonProperty("key")
        private String key;
        /**
         * 0：否，1：是， 默认为0
         * 非必填
         */
        @JsonProperty("is_require")
        private Integer isRequire;
        /**
         * 提示文案
         * 非必填
         */
        @JsonProperty("notice")
        private String notice;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public Integer getIsRequire() {
            return isRequire;
        }

        public void setIsRequire(Integer isRequire) {
            this.isRequire = isRequire;
        }

        public String getNotice() {
            return notice;
        }

        public void setNotice(String notice) {
            this.notice = notice;
        }
    }

    class WeChatInvoicebizsetattrRespAuthFieldBizField {
        /**
         * 是否填写抬头，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_title")
        private Integer showTitle;
        /**
         * 是否填写税号，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_tax_no")
        private Integer showTaxNo;
        /**
         * 是否填写单位地址，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_addr")
        private Integer showAddr;
        /**
         * 是否填写电话号码，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_phone")
        private Integer showPhone;
        /**
         * 是否填写开户银行，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_bank_type")
        private Integer showBankType;
        /**
         * 是否填写银行账号，0为否，1为是
         * 非必填
         */
        @JsonProperty("show_bank_no")
        private Integer showBankNo;
        /**
         * 税号是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_tax_no")
        private Integer requireTaxNo;
        /**
         * 单位地址是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_addr")
        private Integer requireAddr;
        /**
         * 电话号码是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_phone")
        private Integer requirePhone;
        /**
         * 开户行是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_bank_type")
        private Integer requireBankType;
        /**
         * 银行账号是否必填，0为否，1为是
         * 非必填
         */
        @JsonProperty("require_bank_no")
        private Integer requireBankNo;
        /**
         * 自定义字段
         * 非必填
         */
        @JsonProperty("custom_field")
        private List<WeChatInvoicebizsetattrRespAuthFieldBizFieldCustomField> customField;

        public Integer getShowTitle() {
            return showTitle;
        }

        public void setShowTitle(Integer showTitle) {
            this.showTitle = showTitle;
        }

        public Integer getShowTaxNo() {
            return showTaxNo;
        }

        public void setShowTaxNo(Integer showTaxNo) {
            this.showTaxNo = showTaxNo;
        }

        public Integer getShowAddr() {
            return showAddr;
        }

        public void setShowAddr(Integer showAddr) {
            this.showAddr = showAddr;
        }

        public Integer getShowPhone() {
            return showPhone;
        }

        public void setShowPhone(Integer showPhone) {
            this.showPhone = showPhone;
        }

        public Integer getShowBankType() {
            return showBankType;
        }

        public void setShowBankType(Integer showBankType) {
            this.showBankType = showBankType;
        }

        public Integer getShowBankNo() {
            return showBankNo;
        }

        public void setShowBankNo(Integer showBankNo) {
            this.showBankNo = showBankNo;
        }

        public Integer getRequireTaxNo() {
            return requireTaxNo;
        }

        public void setRequireTaxNo(Integer requireTaxNo) {
            this.requireTaxNo = requireTaxNo;
        }

        public Integer getRequireAddr() {
            return requireAddr;
        }

        public void setRequireAddr(Integer requireAddr) {
            this.requireAddr = requireAddr;
        }

        public Integer getRequirePhone() {
            return requirePhone;
        }

        public void setRequirePhone(Integer requirePhone) {
            this.requirePhone = requirePhone;
        }

        public Integer getRequireBankType() {
            return requireBankType;
        }

        public void setRequireBankType(Integer requireBankType) {
            this.requireBankType = requireBankType;
        }

        public Integer getRequireBankNo() {
            return requireBankNo;
        }

        public void setRequireBankNo(Integer requireBankNo) {
            this.requireBankNo = requireBankNo;
        }

        public List<WeChatInvoicebizsetattrRespAuthFieldBizFieldCustomField> getCustomField() {
            return customField;
        }

        public void setCustomField(List<WeChatInvoicebizsetattrRespAuthFieldBizFieldCustomField> customField) {
            this.customField = customField;
        }
    }

    class WeChatInvoicebizsetattrRespAuthField {
        /**
         * 授权页个人发票字段
         */
        @JsonProperty("user_field")
        private WeChatInvoicebizsetattrRespAuthFieldUserField userField;
        /**
         * 授权页单位发票字段
         */
        @JsonProperty("biz_field")
        private WeChatInvoicebizsetattrRespAuthFieldBizField bizField;

        public WeChatInvoicebizsetattrRespAuthFieldUserField getUserField() {
            return userField;
        }

        public void setUserField(WeChatInvoicebizsetattrRespAuthFieldUserField userField) {
            this.userField = userField;
        }

        public WeChatInvoicebizsetattrRespAuthFieldBizField getBizField() {
            return bizField;
        }

        public void setBizField(WeChatInvoicebizsetattrRespAuthFieldBizField bizField) {
            this.bizField = bizField;
        }
    }

    class WeChatInvoicebizsetattrRespPaymchInfo {
        /**
         * 微信支付商户号
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 为该商户提供开票服务的开票平台 id ，由开票平台提供给商户
         */
        @JsonProperty("s_pappid")
        private String sPappid;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }
    }

    class WeChatInvoicebizsetattrRespContact {
        /**
         * 开票超时时间
         */
        @JsonProperty("time_out")
        private Integer timeOut;
        /**
         * 联系电话
         */
        @JsonProperty("phone")
        private String phone;

        public Integer getTimeOut() {
            return timeOut;
        }

        public void setTimeOut(Integer timeOut) {
            this.timeOut = timeOut;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }

    class WeChatInvoicebizsetattrResp extends WeChatBaseResp {
        /**
         * 授权页字段（set_auth_field、get_auth_field返回）
         */
        @JsonProperty("auth_field")
        private WeChatInvoicebizsetattrRespAuthField authField;
        /**
         * 微信商户号与开票平台关系信息（get_pay_mch返回）
         */
        @JsonProperty("paymch_info")
        private WeChatInvoicebizsetattrRespPaymchInfo paymchInfo;
        /**
         * 联系方式信息(get_contact返回）
         */
        @JsonProperty("contact")
        private WeChatInvoicebizsetattrRespContact contact;

        public WeChatInvoicebizsetattrRespAuthField getAuthField() {
            return authField;
        }

        public void setAuthField(WeChatInvoicebizsetattrRespAuthField authField) {
            this.authField = authField;
        }

        public WeChatInvoicebizsetattrRespPaymchInfo getPaymchInfo() {
            return paymchInfo;
        }

        public void setPaymchInfo(WeChatInvoicebizsetattrRespPaymchInfo paymchInfo) {
            this.paymchInfo = paymchInfo;
        }

        public WeChatInvoicebizsetattrRespContact getContact() {
            return contact;
        }

        public void setContact(WeChatInvoicebizsetattrRespContact contact) {
            this.contact = contact;
        }
    }

    class WeChatInvoiceBizGetAuthDataReq {
        /**
         * 订单order_id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 财政局id
         */
        @JsonProperty("s_pappid")
        private String sPappid;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }
    }

    class WeChatInvoiceBizGetAuthDataResp extends WeChatBaseResp {
        /**
         * 发票状态
         */
        @JsonProperty("invoice_status")
        private String invoiceStatus;
        /**
         * 授权时间戳
         */
        @JsonProperty("auth_time")
        private Integer authTime;

        public String getInvoiceStatus() {
            return invoiceStatus;
        }

        public void setInvoiceStatus(String invoiceStatus) {
            this.invoiceStatus = invoiceStatus;
        }

        public Integer getAuthTime() {
            return authTime;
        }

        public void setAuthTime(Integer authTime) {
            this.authTime = authTime;
        }
    }

    class WeChatInvoicebizgetauthurlReq {
        /**
         * 开票平台在微信的标识号，商户需要找开票平台提供
         */
        @JsonProperty("s_pappid")
        private String sPappid;
        /**
         * 订单id，在商户内单笔开票请求的唯一识别号，
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 订单金额，以分为单位
         */
        @JsonProperty("money")
        private Integer money;
        /**
         * 时间戳
         */
        @JsonProperty("timestamp")
        private Integer timestamp;
        /**
         * 开票来源，app：app开票，web：微信h5开票，wxa：小程序开发票
         * ，wap：普通网页开票
         */
        @JsonProperty("source")
        private String source;
        /**
         * 授权成功后跳转页面。本字段只有在source为H5的时候需要填写，
         * 引导用户在微信中进行下一步流程。app开票因为从外部app拉起微
         * 信授权页，授权完成后自动回到原来的app，故无需填写。
         * 非必填
         */
        @JsonProperty("redirect_url")
        private String redirectUrl;
        /**
         * 授权页ticket
         */
        @JsonProperty("ticket")
        private String ticket;
        /**
         * 授权类型，0：开票授权，1：填写字段开票授权，2：领票授权
         */
        @JsonProperty("type")
        private Integer type;

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Integer getMoney() {
            return money;
        }

        public void setMoney(Integer money) {
            this.money = money;
        }

        public Integer getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(Integer timestamp) {
            this.timestamp = timestamp;
        }

        public String getSource() {
            return source;
        }

        public void setSource(String source) {
            this.source = source;
        }

        public String getRedirectUrl() {
            return redirectUrl;
        }

        public void setRedirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
        }

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }
    }

    class WeChatInvoicebizgetauthurlResp extends WeChatBaseResp {
        /**
         * 授权链接
         */
        @JsonProperty("auth_url")
        private String authUrl;
        /**
         * source为wxa时才有
         */
        @JsonProperty("appid")
        private String appid;

        public String getAuthUrl() {
            return authUrl;
        }

        public void setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatInvoicebizrejectinsertReq {
        /**
         * 开票平台在微信上的标识，由开票平台告知商户
         */
        @JsonProperty("s_pappid")
        private String sPappid;
        /**
         * 订单 id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 商家解释拒绝开票的原因，如重复开票，抬头无效、已退货无法开
         * 票等
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 跳转链接，引导用户进行下一步处理，如重新发起开票、重新填写
         * 抬头、展示订单情况等
         * 非必填
         */
        @JsonProperty("url")
        private String url;

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatInvoicebizrejectinsertResp extends WeChatBaseResp {
    }
}
