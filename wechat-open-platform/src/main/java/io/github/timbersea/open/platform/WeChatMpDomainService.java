package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 小程序域名管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpDomainService {

    /**
     * 配置小程序服务器域名
     * 接口英文名：modifyServerDomain
     * 本接口用于配置小程序服务器域名
     */
    @POST("wxa/modify_domain")
    WeChatModifyServerDomainResp modifyServerDomain(
            @Body WeChatModifyServerDomainReq req);

    /**
     * 配置小程序业务域名
     * 接口英文名：modifyJumpDomain
     * 本接口用于配置小程序业务域名
     */
    @POST("wxa/setwebviewdomain")
    WeChatModifyJumpDomainResp modifyJumpDomain(
            @Body WeChatModifyJumpDomainReq req);

    /**
     * 快速配置小程序服务器域名
     * 接口英文名：modifyServerDomainDirectly
     * 该接口用于配置小程序服务器域名，不再需要先将域名配置到第三方平台，可通过该接口直接进行配置到授权小程序
     */
    @POST("wxa/modify_domain_directly")
    WeChatModifyServerDomainDirectlyResp modifyServerDomainDirectly(
            @Body WeChatModifyServerDomainDirectlyReq req);

    /**
     * 获取业务域名校验文件
     * 接口英文名：getJumpDomainConfirmFile
     * 该接口用于获取配置小程序业务域名的校验文件，需要将该校验文件放置在根域名目录下
     */
    @POST("wxa/get_webviewdomain_confirmfile")
    WeChatGetJumpDomainConfirmFileResp getJumpDomainConfirmFile();

    /**
     * 快速配置小程序业务域名
     * 接口英文名：modifyJumpDomainDirectly
     * 该接口用于配置小程序业务域名，不再需要先将域名配置到第三方平台，可通过该接口直接进行配置到授权小程序
     */
    @POST("wxa/setwebviewdomain_directly")
    WeChatModifyJumpDomainDirectlyResp modifyJumpDomainDirectly(
            @Body WeChatModifyJumpDomainDirectlyReq req);

    /**
     * 获取发布后生效服务器域名列表
     * 接口英文名：getEffectiveServerDomain
     * 该接口用于获取通过旧接口以及新接口配置的服务器域名在发布上线后真实生效的域名列表
     */
    @POST("wxa/get_effective_domain")
    WeChatGetEffectiveServerDomainResp getEffectiveServerDomain();

    /**
     * 获取发布后生效业务域名列表
     * 接口英文名：getEffectiveJumpDomain
     * 该接口用于获取通过旧接口以及新接口配置的业务域名在发布上线后真实生效的域名列表
     */
    @POST("wxa/get_effective_webviewdomain")
    WeChatGetEffectiveJumpDomainResp getEffectiveJumpDomain();

    /**
     * 获取DNS预解析域名
     * 接口英文名：getPrefetchDomain
     * 该接口用于获取DNS预解析域名
     */
    @GET("wxa/get_prefetchdnsdomain")
    WeChatGetPrefetchDomainResp getPrefetchDomain();

    /**
     * 设置DNS预解析域名
     * 接口英文名：setPrefetchDomain
     * 该接口用于设置DNS预解析域名
     */
    @POST("wxa/set_prefetchdnsdomain")
    WeChatSetPrefetchDomainResp setPrefetchDomain(
            @Body WeChatSetPrefetchDomainReq req);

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

    class WeChatModifyServerDomainReq {
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * request 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatModifyServerDomainResp extends WeChatBaseResp {
        /**
         * request 合法域名
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;
        /**
         * request 不合法域名
         */
        @JsonProperty("invalid_requestdomain")
        private List<String> invalidRequestdomain;
        /**
         * socket 不合法域名
         */
        @JsonProperty("invalid_wsrequestdomain")
        private List<String> invalidWsrequestdomain;
        /**
         * uploadFile 不合法域名
         */
        @JsonProperty("invalid_uploaddomain")
        private List<String> invalidUploaddomain;
        /**
         * downloadFile 不合法域名
         */
        @JsonProperty("invalid_downloaddomain")
        private List<String> invalidDownloaddomain;
        /**
         * udp 不合法域名
         */
        @JsonProperty("invalid_udpdomain")
        private List<String> invalidUdpdomain;
        /**
         * tcp 不合法域名
         */
        @JsonProperty("invalid_tcpdomain")
        private List<String> invalidTcpdomain;
        /**
         * 没有经过icp备案的域名
         */
        @JsonProperty("no_icp_domain")
        private List<String> noIcpDomain;

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }

        public List<String> getInvalidRequestdomain() {
            return invalidRequestdomain;
        }

        public void setInvalidRequestdomain(List<String> invalidRequestdomain) {
            this.invalidRequestdomain = invalidRequestdomain;
        }

        public List<String> getInvalidWsrequestdomain() {
            return invalidWsrequestdomain;
        }

        public void setInvalidWsrequestdomain(List<String> invalidWsrequestdomain) {
            this.invalidWsrequestdomain = invalidWsrequestdomain;
        }

        public List<String> getInvalidUploaddomain() {
            return invalidUploaddomain;
        }

        public void setInvalidUploaddomain(List<String> invalidUploaddomain) {
            this.invalidUploaddomain = invalidUploaddomain;
        }

        public List<String> getInvalidDownloaddomain() {
            return invalidDownloaddomain;
        }

        public void setInvalidDownloaddomain(List<String> invalidDownloaddomain) {
            this.invalidDownloaddomain = invalidDownloaddomain;
        }

        public List<String> getInvalidUdpdomain() {
            return invalidUdpdomain;
        }

        public void setInvalidUdpdomain(List<String> invalidUdpdomain) {
            this.invalidUdpdomain = invalidUdpdomain;
        }

        public List<String> getInvalidTcpdomain() {
            return invalidTcpdomain;
        }

        public void setInvalidTcpdomain(List<String> invalidTcpdomain) {
            this.invalidTcpdomain = invalidTcpdomain;
        }

        public List<String> getNoIcpDomain() {
            return noIcpDomain;
        }

        public void setNoIcpDomain(List<String> noIcpDomain) {
            this.noIcpDomain = noIcpDomain;
        }
    }

    class WeChatModifyJumpDomainReq {
        /**
         * 操作类型，如果没有指定 action，则默认将第三方平台登记的小
         * 程序业务域名全部添加到该小程序
         * 非必填
         */
        @JsonProperty("action")
        private String action;
        /**
         * 小程序业务域名，当 action 参数是 get 时不需要此字段
         * 非必填
         */
        @JsonProperty("webviewdomain")
        private List<String> webviewdomain;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public List<String> getWebviewdomain() {
            return webviewdomain;
        }

        public void setWebviewdomain(List<String> webviewdomain) {
            this.webviewdomain = webviewdomain;
        }
    }

    class WeChatModifyJumpDomainResp extends WeChatBaseResp {
    }

    class WeChatModifyServerDomainDirectlyReq {
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * request 合法域名；当 action 是 get 时不需要此字
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名；当 action 是 get 时不需要此字段
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatModifyServerDomainDirectlyResp extends WeChatBaseResp {
    }

    class WeChatGetJumpDomainConfirmFileResp extends WeChatBaseResp {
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

    class WeChatModifyJumpDomainDirectlyReq {
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * 小程序业务域名，当 action 参数是 get 时不需要此字段
         */
        @JsonProperty("webviewdomain")
        private List<String> webviewdomain;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public List<String> getWebviewdomain() {
            return webviewdomain;
        }

        public void setWebviewdomain(List<String> webviewdomain) {
            this.webviewdomain = webviewdomain;
        }
    }

    class WeChatModifyJumpDomainDirectlyResp extends WeChatBaseResp {
        /**
         * 业务域名
         */
        @JsonProperty("webviewdomain")
        private List<String> webviewdomain;

        public List<String> getWebviewdomain() {
            return webviewdomain;
        }

        public void setWebviewdomain(List<String> webviewdomain) {
            this.webviewdomain = webviewdomain;
        }
    }

    class WeChatGetEffectiveServerDomainRespMpDomain {
        /**
         * request 合法域名
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatGetEffectiveServerDomainRespThirdDomain {
        /**
         * request 合法域名
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatGetEffectiveServerDomainRespDirectDomain {
        /**
         * request 合法域名
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatGetEffectiveServerDomainRespEffectiveDomain {
        /**
         * request 合法域名
         */
        @JsonProperty("requestdomain")
        private List<String> requestdomain;
        /**
         * socket 合法域名
         */
        @JsonProperty("wsrequestdomain")
        private List<String> wsrequestdomain;
        /**
         * uploadFile 合法域名
         */
        @JsonProperty("uploaddomain")
        private List<String> uploaddomain;
        /**
         * downloadFile 合法域名
         */
        @JsonProperty("downloaddomain")
        private List<String> downloaddomain;
        /**
         * udp 合法域名
         */
        @JsonProperty("udpdomain")
        private List<String> udpdomain;
        /**
         * tcp 合法域名
         */
        @JsonProperty("tcpdomain")
        private List<String> tcpdomain;

        public List<String> getRequestdomain() {
            return requestdomain;
        }

        public void setRequestdomain(List<String> requestdomain) {
            this.requestdomain = requestdomain;
        }

        public List<String> getWsrequestdomain() {
            return wsrequestdomain;
        }

        public void setWsrequestdomain(List<String> wsrequestdomain) {
            this.wsrequestdomain = wsrequestdomain;
        }

        public List<String> getUploaddomain() {
            return uploaddomain;
        }

        public void setUploaddomain(List<String> uploaddomain) {
            this.uploaddomain = uploaddomain;
        }

        public List<String> getDownloaddomain() {
            return downloaddomain;
        }

        public void setDownloaddomain(List<String> downloaddomain) {
            this.downloaddomain = downloaddomain;
        }

        public List<String> getUdpdomain() {
            return udpdomain;
        }

        public void setUdpdomain(List<String> udpdomain) {
            this.udpdomain = udpdomain;
        }

        public List<String> getTcpdomain() {
            return tcpdomain;
        }

        public void setTcpdomain(List<String> tcpdomain) {
            this.tcpdomain = tcpdomain;
        }
    }

    class WeChatGetEffectiveServerDomainResp extends WeChatBaseResp {
        /**
         * 通过公众平台配置的服务器域名列表
         */
        @JsonProperty("mp_domain")
        private WeChatGetEffectiveServerDomainRespMpDomain mpDomain;
        /**
         * 通过第三方平台接口modify_domain 配置的服务器域名
         */
        @JsonProperty("third_domain")
        private WeChatGetEffectiveServerDomainRespThirdDomain thirdDomain;
        /**
         * 通过“modify_domain_directly”接口配置的服务器域名列表
         */
        @JsonProperty("direct_domain")
        private WeChatGetEffectiveServerDomainRespDirectDomain directDomain;
        /**
         * 最后提交代码或者发布上线后生效的域名列表
         */
        @JsonProperty("effective_domain")
        private WeChatGetEffectiveServerDomainRespEffectiveDomain effectiveDomain;

        public WeChatGetEffectiveServerDomainRespMpDomain getMpDomain() {
            return mpDomain;
        }

        public void setMpDomain(WeChatGetEffectiveServerDomainRespMpDomain mpDomain) {
            this.mpDomain = mpDomain;
        }

        public WeChatGetEffectiveServerDomainRespThirdDomain getThirdDomain() {
            return thirdDomain;
        }

        public void setThirdDomain(WeChatGetEffectiveServerDomainRespThirdDomain thirdDomain) {
            this.thirdDomain = thirdDomain;
        }

        public WeChatGetEffectiveServerDomainRespDirectDomain getDirectDomain() {
            return directDomain;
        }

        public void setDirectDomain(WeChatGetEffectiveServerDomainRespDirectDomain directDomain) {
            this.directDomain = directDomain;
        }

        public WeChatGetEffectiveServerDomainRespEffectiveDomain getEffectiveDomain() {
            return effectiveDomain;
        }

        public void setEffectiveDomain(WeChatGetEffectiveServerDomainRespEffectiveDomain effectiveDomain) {
            this.effectiveDomain = effectiveDomain;
        }
    }

    class WeChatGetEffectiveJumpDomainResp extends WeChatBaseResp {
        /**
         * 通过公众平台配置的服务器域名列表
         */
        @JsonProperty("mp_webviewdomain")
        private List<String> mpWebviewdomain;
        /**
         * 通过第三方平台接口modifyJumpDomain 配置的业务域名
         */
        @JsonProperty("third_webviewdomain")
        private List<String> thirdWebviewdomain;
        /**
         * 通过modifyJumpDomainDirectly接口配置的业务域名列表
         */
        @JsonProperty("direct_webviewdomain")
        private List<String> directWebviewdomain;
        /**
         * 最后提交代码或者发布上线后生效的域名列表
         */
        @JsonProperty("effective_webviewdomain")
        private List<String> effectiveWebviewdomain;

        public List<String> getMpWebviewdomain() {
            return mpWebviewdomain;
        }

        public void setMpWebviewdomain(List<String> mpWebviewdomain) {
            this.mpWebviewdomain = mpWebviewdomain;
        }

        public List<String> getThirdWebviewdomain() {
            return thirdWebviewdomain;
        }

        public void setThirdWebviewdomain(List<String> thirdWebviewdomain) {
            this.thirdWebviewdomain = thirdWebviewdomain;
        }

        public List<String> getDirectWebviewdomain() {
            return directWebviewdomain;
        }

        public void setDirectWebviewdomain(List<String> directWebviewdomain) {
            this.directWebviewdomain = directWebviewdomain;
        }

        public List<String> getEffectiveWebviewdomain() {
            return effectiveWebviewdomain;
        }

        public void setEffectiveWebviewdomain(List<String> effectiveWebviewdomain) {
            this.effectiveWebviewdomain = effectiveWebviewdomain;
        }
    }

    class WeChatGetPrefetchDomainRespPrefetchDnsDomain {
        /**
         * url
         */
        @JsonProperty("url")
        private String url;
        /**
         * 状态
         */
        @JsonProperty("status")
        private String status;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetPrefetchDomainResp extends WeChatBaseResp {
        /**
         * 预解析dns域名
         */
        @JsonProperty("prefetch_dns_domain")
        private List<WeChatGetPrefetchDomainRespPrefetchDnsDomain> prefetchDnsDomain;
        /**
         * 总共可配置域名个数
         */
        @JsonProperty("size_limit")
        private Integer sizeLimit;

        public List<WeChatGetPrefetchDomainRespPrefetchDnsDomain> getPrefetchDnsDomain() {
            return prefetchDnsDomain;
        }

        public void setPrefetchDnsDomain(List<WeChatGetPrefetchDomainRespPrefetchDnsDomain> prefetchDnsDomain) {
            this.prefetchDnsDomain = prefetchDnsDomain;
        }

        public Integer getSizeLimit() {
            return sizeLimit;
        }

        public void setSizeLimit(Integer sizeLimit) {
            this.sizeLimit = sizeLimit;
        }
    }

    class WeChatSetPrefetchDomainReqPrefetchDnsDomain {
        /**
         * url
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatSetPrefetchDomainReq {
        /**
         * 预解析域名
         */
        @JsonProperty("prefetch_dns_domain")
        private WeChatSetPrefetchDomainReqPrefetchDnsDomain prefetchDnsDomain;

        public WeChatSetPrefetchDomainReqPrefetchDnsDomain getPrefetchDnsDomain() {
            return prefetchDnsDomain;
        }

        public void setPrefetchDnsDomain(WeChatSetPrefetchDomainReqPrefetchDnsDomain prefetchDnsDomain) {
            this.prefetchDnsDomain = prefetchDnsDomain;
        }
    }

    class WeChatSetPrefetchDomainResp extends WeChatBaseResp {
    }
}
