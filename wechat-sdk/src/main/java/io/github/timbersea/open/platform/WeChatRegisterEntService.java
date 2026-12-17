package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 微信开放平台 - 注册企业小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatRegisterEntService {

    /**
     * 快速注册企业小程序
     * 接口英文名：registerMiniprogram
     * 本接口用于给第三方快速注册企业小程序。 关于快速注册小程序的详细介绍以及使用步骤、常见问题等请查看[快速注册企业小程序介绍](/doc/oplatform/Third-party_Platforms/2
     * .0/product/Register_Mini_Programs/Fast_Registration_Interface_document.md)，本文为快速注册小程序的接口文档。
     * 自2023年12月25日起，通过本接口新注册的账号，默认为未认证状态，如第三方开发者需要为其发起认证，可通过 [代认证小程序接口](/doc/oplatform/openApi/miniprogram-manage
     */
    @POST("cgi-bin/component/fastregisterweapp")
    WeChatRegisterMiniprogramResp registerMiniprogram(
            @Query("action") String action,
            @Body WeChatRegisterMiniprogramReq req);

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

    class WeChatRegisterMiniprogramReq {
        /**
         * 企业名（需与工商部门登记信息一致）；如果是“无主体名称个体
         * 工商户”则填“个体户+法人姓名”，例如“个体户张三”
         */
        @JsonProperty("name")
        private String name;
        /**
         * 企业代码
         */
        @JsonProperty("code")
        private String code;
        /**
         * 企业代码类型 1：统一社会信用代码（18 位） 2：组织机构代码
         * （9 位 xxxxxxxx-x） 3：营业执照注册号(15 位)
         */
        @JsonProperty("code_type")
        private Integer codeType;
        /**
         * 法人微信号
         */
        @JsonProperty("legal_persona_wechat")
        private String legalPersonaWechat;
        /**
         * 法人姓名（绑定银行卡）
         */
        @JsonProperty("legal_persona_name")
        private String legalPersonaName;
        /**
         * 第三方联系电话
         * 非必填
         */
        @JsonProperty("component_phone")
        private String componentPhone;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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
    }

    class WeChatRegisterMiniprogramResp extends WeChatBaseResp {
    }
}
