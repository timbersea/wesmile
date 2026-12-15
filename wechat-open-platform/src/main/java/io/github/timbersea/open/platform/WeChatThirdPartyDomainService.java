package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 域名管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatThirdPartyDomainService {

    /**
     * 设置第三方平台服务器域名
     * 接口英文名：modifyThirdpartyServerDomain
     * 本接口用于配置第三方平台小程序服务器域名
     */
    @POST("cgi-bin/component/modify_wxa_server_domain")
    WeChatModifyThirdpartyServerDomainResp modifyThirdpartyServerDomain(
            @Body WeChatModifyThirdpartyServerDomainReq req);

    /**
     * 获取第三方平台业务域名校验文件
     * 接口英文名：getThirdpartyJumpDomainConfirmFile
     * 本接口用于获取第三方平台小程序业务域名的校验文件
     */
    @POST("cgi-bin/component/get_domain_confirmfile")
    WeChatGetThirdpartyJumpDomainConfirmFileResp getThirdpartyJumpDomainConfirmFile();

    /**
     * 设置第三方平台业务域名
     * 接口英文名：modifyThirdpartyJumpDomain
     * 本接口用于配置第三方平台小程序业务域名
     */
    @POST("cgi-bin/component/modify_wxa_jump_domain")
    WeChatModifyThirdpartyJumpDomainResp modifyThirdpartyJumpDomain(
            @Body WeChatModifyThirdpartyJumpDomainReq req);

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

    class WeChatModifyThirdpartyServerDomainReq {
        /**
         * 操作类型。可选值请看下文
         */
        @JsonProperty("action")
        private String action;
        /**
         * 最多可以添加1000个服务器域名，以;隔开。注意：域名不需带有h
         * ttp:// 等协议内容，也不能在域名末尾附加详细的 URI 地址，严
         * 格按照类似 www.qq.com 的写法。
         * 非必填
         */
        @JsonProperty("wxa_server_domain")
        private String wxaServerDomain;
        /**
         * 是否同时修改“全网发布版本的值”。（false：只改“测试版”
         * ；true：同时改“测试版”和“全网发布版”）省略时，默认为fa
         * lse。
         * 非必填
         */
        @JsonProperty("is_modify_published_together")
        private Boolean isModifyPublishedTogether;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getWxaServerDomain() {
            return wxaServerDomain;
        }

        public void setWxaServerDomain(String wxaServerDomain) {
            this.wxaServerDomain = wxaServerDomain;
        }

        public Boolean getIsModifyPublishedTogether() {
            return isModifyPublishedTogether;
        }

        public void setIsModifyPublishedTogether(Boolean isModifyPublishedTogether) {
            this.isModifyPublishedTogether = isModifyPublishedTogether;
        }
    }

    class WeChatModifyThirdpartyServerDomainResp extends WeChatBaseResp {
        /**
         * 目前生效的 “全网发布版”第三方平台“小程序服务器域名”。
         * 如果修改失败，该字段不会返回。如果没有已发布的第三方平台，
         * 该字段也不会返回。
         */
        @JsonProperty("published_wxa_server_domain")
        private String publishedWxaServerDomain;
        /**
         * 目前生效的 “测试版”第三方平台“小程序服务器域名”。如果
         * 修改失败，该字段不会返回
         */
        @JsonProperty("testing_wxa_server_domain")
        private String testingWxaServerDomain;
        /**
         * 未通过验证的域名。如果不存在未通过验证的域名，该字段不会返
         * 回。
         */
        @JsonProperty("invalid_wxa_server_domain")
        private String invalidWxaServerDomain;

        public String getPublishedWxaServerDomain() {
            return publishedWxaServerDomain;
        }

        public void setPublishedWxaServerDomain(String publishedWxaServerDomain) {
            this.publishedWxaServerDomain = publishedWxaServerDomain;
        }

        public String getTestingWxaServerDomain() {
            return testingWxaServerDomain;
        }

        public void setTestingWxaServerDomain(String testingWxaServerDomain) {
            this.testingWxaServerDomain = testingWxaServerDomain;
        }

        public String getInvalidWxaServerDomain() {
            return invalidWxaServerDomain;
        }

        public void setInvalidWxaServerDomain(String invalidWxaServerDomain) {
            this.invalidWxaServerDomain = invalidWxaServerDomain;
        }
    }

    class WeChatGetThirdpartyJumpDomainConfirmFileResp extends WeChatBaseResp {
        /**
         * 文件名
         */
        @JsonProperty("file_name")
        private String fileName;
        /**
         * 文件内容
         */
        @JsonProperty("file_content")
        private String fileContent;

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public String getFileContent() {
            return fileContent;
        }

        public void setFileContent(String fileContent) {
            this.fileContent = fileContent;
        }
    }

    class WeChatModifyThirdpartyJumpDomainReq {
        /**
         * 操作类型。可选值请看下文
         */
        @JsonProperty("action")
        private String action;
        /**
         * 最多可以添加300个小程序业务域名，以;隔开。注意：域名不需带
         * 有<code>http://</code> 等协议内容，也不能在域名末尾附加详细的 URI 地址
         * ，严格按照类似 www.qq.com 的写法。
         * 非必填
         */
        @JsonProperty("wxa_jump_h5_domain")
        private String wxaJumpH5Domain;
        /**
         * 是否同时修改“全网发布版本的值”。（false：只改“测试版”
         * ；true：同时改“测试版”和“全网发布版”）省略时，默认为fa
         * lse。
         * 非必填
         */
        @JsonProperty("is_modify_published_together")
        private Boolean isModifyPublishedTogether;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getWxaJumpH5Domain() {
            return wxaJumpH5Domain;
        }

        public void setWxaJumpH5Domain(String wxaJumpH5Domain) {
            this.wxaJumpH5Domain = wxaJumpH5Domain;
        }

        public Boolean getIsModifyPublishedTogether() {
            return isModifyPublishedTogether;
        }

        public void setIsModifyPublishedTogether(Boolean isModifyPublishedTogether) {
            this.isModifyPublishedTogether = isModifyPublishedTogether;
        }
    }

    class WeChatModifyThirdpartyJumpDomainResp extends WeChatBaseResp {
        /**
         * 目前生效的 “全网发布版”第三方平台“小程序业务域名”。如
         * 果修改失败，该字段不会返回。如果没有已发布的第三方平台，该
         * 字段也不会返回。
         */
        @JsonProperty("published_wxa_jump_h5_domain")
        private String publishedWxaJumpH5Domain;
        /**
         * 目前生效的 “测试版”第三方平台“小程序业务域名”。如果修
         * 改失败，该字段不会返回
         */
        @JsonProperty("testing_wxa_jump_h5_domain")
        private String testingWxaJumpH5Domain;
        /**
         * 未通过验证的域名。如果不存在未通过验证的域名，该字段不会返
         * 回。
         */
        @JsonProperty("invalid_wxa_jump_h5_domain")
        private String invalidWxaJumpH5Domain;

        public String getPublishedWxaJumpH5Domain() {
            return publishedWxaJumpH5Domain;
        }

        public void setPublishedWxaJumpH5Domain(String publishedWxaJumpH5Domain) {
            this.publishedWxaJumpH5Domain = publishedWxaJumpH5Domain;
        }

        public String getTestingWxaJumpH5Domain() {
            return testingWxaJumpH5Domain;
        }

        public void setTestingWxaJumpH5Domain(String testingWxaJumpH5Domain) {
            this.testingWxaJumpH5Domain = testingWxaJumpH5Domain;
        }

        public String getInvalidWxaJumpH5Domain() {
            return invalidWxaJumpH5Domain;
        }

        public void setInvalidWxaJumpH5Domain(String invalidWxaJumpH5Domain) {
            this.invalidWxaJumpH5Domain = invalidWxaJumpH5Domain;
        }
    }
}
