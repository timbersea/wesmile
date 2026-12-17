package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 微信开放平台 - 注册试用小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatRegisterBetaService {

    /**
     * 修改试用小程序名称
     * 接口英文名：modifyBetaMiniprogramNickName
     * 该接口用于修改试用小程序名称。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/setbetaweappnickname")
    WeChatModifyBetaMiniprogramNickNameResp modifyBetaMiniprogramNickName(
            @Body WeChatModifyBetaMiniprogramNickNameReq req);

    /**
     * 试用小程序快速转正
     * 接口英文名：verfifyBetaMiniprogram
     * 该接口用于通过企业法人人脸识别的方式快速将试用小程序进行认证。使用过程中如遇到问题，可在[开放平台服务商专区](/doc/oplatform/Third-party_Platforms/2
     * .0/product/Register_Mini_Programs/beta_mp_introduction.md)发帖交流。
     * 自2023年12月25日起，通过本接口新注册的账号，默认为未认证状态，如第三方开发者需要为其发起认证，可通过 [代认证小程序]
     * (/doc/oplatform/openApi/miniprogram-management/weapp-wxverify/api_secwxaapi_wxa
     */
    @POST("wxa/verifybetaweapp")
    WeChatVerfifyBetaMiniprogramResp verfifyBetaMiniprogram(
            @Body WeChatVerfifyBetaMiniprogramReq req);

    /**
     * 注册试用小程序
     * 接口英文名：registerBetaMiniprogram
     * 该接口用于快速创建试用小程序。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/component/fastregisterbetaweapp")
    WeChatRegisterBetaMiniprogramResp registerBetaMiniprogram(
            @Body WeChatRegisterBetaMiniprogramReq req);

    /**
     * 转正为个人升级版小程序
     * 接口英文名：fastnormalizebetaweapp
     * **所需权限集** | 权限集 | 是否必填 | |--------|----------| | 18、开发管理与数据分析权限 | 必填 | | 30、小程序基本信息设置权限 | 必填 | | 76、违规和申诉管理权限
     * | 必填 | | 81、试用小程序快速认证 | 必填 | | 85、自定义版交易组件 | 必填 |
     */
    @POST("wxa/component/fastnormalizebetaweapp")
    WeChatFastnormalizebetaweappResp fastnormalizebetaweapp(
            @Query("action") String action,
            @Body WeChatFastnormalizebetaweappReq req);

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

    class WeChatModifyBetaMiniprogramNickNameReq {
        /**
         * 小程序名称，昵称半自动设定，强制后缀“的体验小程序”。且该
         * 参数会进行关键字检查，如果命中品牌关键字则会报错。 如遇到
         * 品牌大客户要用试用小程序，建议用户先换个名字，认证后再修改
         * 成品牌名
         */
        @JsonProperty("name")
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatModifyBetaMiniprogramNickNameResp extends WeChatBaseResp {
    }

    class WeChatVerfifyBetaMiniprogramReqVerifyInfo {
        /**
         * 企业名（需与工商部门登记信息一致)；如果是“无主体名称个体
         * 工商户”则填“个体户+法人姓名”，例如“个体户张三”
         */
        @JsonProperty("enterprise_name")
        private String enterpriseName;
        /**
         * 企业代码
         */
        @JsonProperty("code")
        private String code;
        /**
         * 新版本可不填，企业代码类型 1：统一社会信用代码（18 位） 2
         * ：组织机构代码（9 位 xxxxxxxx-x） 3：营业执照注册号(15 位)
         * 非必填
         */
        @JsonProperty("code_type")
        private Integer codeType;
        /**
         * 新版本可不填，法人微信号
         * 非必填
         */
        @JsonProperty("legal_persona_wechat")
        private String legalPersonaWechat;
        /**
         * 新版本可不填，法人姓名（绑定银行卡）
         * 非必填
         */
        @JsonProperty("legal_persona_name")
        private String legalPersonaName;
        /**
         * 第三方联系电话
         */
        @JsonProperty("component_phone")
        private String componentPhone;
        /**
         * 新版本可不填，法人身份证号
         * 非必填
         */
        @JsonProperty("legal_persona_idcard")
        private String legalPersonaIdcard;

        public String getEnterpriseName() {
            return enterpriseName;
        }

        public void setEnterpriseName(String enterpriseName) {
            this.enterpriseName = enterpriseName;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getCodeType() {
            return codeType;
        }

        public void setCodeType(Integer codeType) {
            this.codeType = codeType;
        }

        public String getLegalPersonaWechat() {
            return legalPersonaWechat;
        }

        public void setLegalPersonaWechat(String legalPersonaWechat) {
            this.legalPersonaWechat = legalPersonaWechat;
        }

        public String getLegalPersonaName() {
            return legalPersonaName;
        }

        public void setLegalPersonaName(String legalPersonaName) {
            this.legalPersonaName = legalPersonaName;
        }

        public String getComponentPhone() {
            return componentPhone;
        }

        public void setComponentPhone(String componentPhone) {
            this.componentPhone = componentPhone;
        }

        public String getLegalPersonaIdcard() {
            return legalPersonaIdcard;
        }

        public void setLegalPersonaIdcard(String legalPersonaIdcard) {
            this.legalPersonaIdcard = legalPersonaIdcard;
        }
    }

    class WeChatVerfifyBetaMiniprogramReq {
        /**
         * 企业法人认证需要的信息
         */
        @JsonProperty("verify_info")
        private WeChatVerfifyBetaMiniprogramReqVerifyInfo verifyInfo;
        /**
         * 接口新旧版本标识，使用该新接口必须填true，不填默认false
         * 非必填
         */
        @JsonProperty("new_version")
        private Boolean newVersion;

        public WeChatVerfifyBetaMiniprogramReqVerifyInfo getVerifyInfo() {
            return verifyInfo;
        }

        public void setVerifyInfo(WeChatVerfifyBetaMiniprogramReqVerifyInfo verifyInfo) {
            this.verifyInfo = verifyInfo;
        }

        public Boolean getNewVersion() {
            return newVersion;
        }

        public void setNewVersion(Boolean newVersion) {
            this.newVersion = newVersion;
        }
    }

    class WeChatVerfifyBetaMiniprogramResp extends WeChatBaseResp {
        /**
         * 认证链接
         */
        @JsonProperty("authorized_url")
        private String authorizedUrl;

        public String getAuthorizedUrl() {
            return authorizedUrl;
        }

        public void setAuthorizedUrl(String authorizedUrl) {
            this.authorizedUrl = authorizedUrl;
        }
    }

    class WeChatRegisterBetaMiniprogramReq {
        /**
         * 小程序名称，昵称半自动设定，强制后缀“的体验小程序”。且该
         * 参数会进行关键字检查，如果命中品牌关键字则会报错。 如遇到
         * 品牌大客户要用试用小程序，建议用户先换个名字，认证后再修改
         * 成品牌名。 只支持4-30个字符
         */
        @JsonProperty("name")
        private String name;
        /**
         * 微信用户的openid（不是微信号），试用小程序创建成功后会默认
         * 将该用户设置为小程序管理员。 获取openid的方法请查看公众号
         * 获取openid h5获取openid、小程序获取openid、网站应用获取ope
         * nid
         */
        @JsonProperty("openid")
        private String openid;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatRegisterBetaMiniprogramResp extends WeChatBaseResp {
        /**
         * 该请求的唯一标识符，用于关联微信用户和后面产生的appid
         */
        @JsonProperty("unique_id")
        private String uniqueId;
        /**
         * 用户授权确认url，需将该url发送给用户，小程序管理员在微信打
         * 开并进入授权页面完成授权方可创建小程序
         */
        @JsonProperty("authorize_url")
        private String authorizeUrl;

        public String getUniqueId() {
            return uniqueId;
        }

        public void setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
        }

        public String getAuthorizeUrl() {
            return authorizeUrl;
        }

        public void setAuthorizeUrl(String authorizeUrl) {
            this.authorizeUrl = authorizeUrl;
        }
    }

    class WeChatFastnormalizebetaweappReq {
        /**
         * 服务商联系方式，用于展示在用户认证成功或失败的模板消息中
         */
        @JsonProperty("component_phone")
        private String componentPhone;
        /**
         * 接口新旧版本标识，使用该新接口必须填true
         */
        @JsonProperty("new_version")
        private Boolean newVersion;

        public String getComponentPhone() {
            return componentPhone;
        }

        public void setComponentPhone(String componentPhone) {
            this.componentPhone = componentPhone;
        }

        public Boolean getNewVersion() {
            return newVersion;
        }

        public void setNewVersion(Boolean newVersion) {
            this.newVersion = newVersion;
        }
    }

    class WeChatFastnormalizebetaweappResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * -
         */
        @JsonProperty("authorize_url")
        private String authorizeUrl;
        /**
         * -
         */
        @JsonProperty("status")
        private Integer status;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public String getAuthorizeUrl() {
            return authorizeUrl;
        }

        public void setAuthorizeUrl(String authorizeUrl) {
            this.authorizeUrl = authorizeUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }
}
