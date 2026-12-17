package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 云函数管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonFunctionService {

    /**
     * 创建云函数
     * 接口英文名：createFunction
     * 通过本接口可以创建云函数。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/createfunction")
    WeChatCreateFunctionResp createFunction(
            @Body WeChatCreateFunctionReq req);

    /**
     * 获取代码保护密钥
     * 接口英文名：getCodeSecret
     * 通过本接口可以获取代码保护密钥。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/getcodesecret")
    WeChatGetCodeSecretResp getCodeSecret();

    /**
     * 获取上传凭证
     * 接口英文名：getYploadSignature
     * 通过本接口可以获取上传云函数签名header 。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/getuploadsignature")
    WeChatGetYploadSignatureResp getYploadSignature(
            @Body WeChatGetYploadSignatureReq req);

    /**
     * 获取云函数列表
     * 接口英文名：getFuntionList
     * 通过本接口可以获取云函数列表。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/listfunctions")
    WeChatGetFuntionListResp getFuntionList(
            @Body WeChatGetFuntionListReq req);

    /**
     * 获取云函数下载地址
     * 接口英文名：getFuntionLink
     * 通过本接口可以获取云函数下载地址。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/downloadfunction")
    WeChatGetFuntionLinkResp getFuntionLink(
            @Body WeChatGetFuntionLinkReq req);

    /**
     * 上传云函数配置
     * 接口英文名：getUploadFuntionConfig
     * 通过本接口可以上传云函数配置。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/uploadfuncconfig")
    WeChatGetUploadFuntionConfigResp getUploadFuntionConfig(
            @Body WeChatGetUploadFuntionConfigReq req);

    /**
     * 获取云函数配置
     * 接口英文名：getFuntionConfig
     * 通过本接口可以获取云函数配置。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/getfuncconfig")
    WeChatGetFuntionConfigResp getFuntionConfig(
            @Body WeChatGetFuntionConfigReq req);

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

    class WeChatCreateFunctionReq {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名
         */
        @JsonProperty("function_name")
        private String functionName;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFunctionName() {
            return functionName;
        }

        public void setFunctionName(String functionName) {
            this.functionName = functionName;
        }
    }

    class WeChatCreateFunctionResp extends WeChatBaseResp {
    }

    class WeChatGetCodeSecretResp extends WeChatBaseResp {
        /**
         * 代码保护密钥
         */
        @JsonProperty("codesecret")
        private String codesecret;

        public String getCodesecret() {
            return codesecret;
        }

        public void setCodesecret(String codesecret) {
            this.codesecret = codesecret;
        }
    }

    class WeChatGetYploadSignatureReq {
        /**
         * 上传云函数POST数据的签名
         */
        @JsonProperty("hashed_payload")
        private String hashedPayload;

        public String getHashedPayload() {
            return hashedPayload;
        }

        public void setHashedPayload(String hashedPayload) {
            this.hashedPayload = hashedPayload;
        }
    }

    class WeChatGetYploadSignatureResp extends WeChatBaseResp {
        /**
         * 带签名headers
         */
        @JsonProperty("headers")
        private String headers;

        public String getHeaders() {
            return headers;
        }

        public void setHeaders(String headers) {
            this.headers = headers;
        }
    }

    class WeChatGetFuntionListReq {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 获取数量限制
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 偏移量
         */
        @JsonProperty("offset")
        private Integer offset;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }
    }

    class WeChatGetFuntionListRespFunctions {
        /**
         * 修改时间
         */
        @JsonProperty("mod_time")
        private String modTime;
        /**
         * 创建时间
         */
        @JsonProperty("add_time")
        private String addTime;
        /**
         * 运行时
         */
        @JsonProperty("runtime")
        private String runtime;
        /**
         * 云函数名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 函数状态
         */
        @JsonProperty("status")
        private String status;

        public String getModTime() {
            return modTime;
        }

        public void setModTime(String modTime) {
            this.modTime = modTime;
        }

        public String getAddTime() {
            return addTime;
        }

        public void setAddTime(String addTime) {
            this.addTime = addTime;
        }

        public String getRuntime() {
            return runtime;
        }

        public void setRuntime(String runtime) {
            this.runtime = runtime;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetFuntionListResp extends WeChatBaseResp {
        /**
         * 总量
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 函数列表
         */
        @JsonProperty("functions")
        private List<WeChatGetFuntionListRespFunctions> functions;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public List<WeChatGetFuntionListRespFunctions> getFunctions() {
            return functions;
        }

        public void setFunctions(List<WeChatGetFuntionListRespFunctions> functions) {
            this.functions = functions;
        }
    }

    class WeChatGetFuntionLinkReq {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名
         */
        @JsonProperty("function_name")
        private String functionName;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFunctionName() {
            return functionName;
        }

        public void setFunctionName(String functionName) {
            this.functionName = functionName;
        }
    }

    class WeChatGetFuntionLinkResp extends WeChatBaseResp {
        /**
         * 下载地址
         */
        @JsonProperty("url")
        private String url;
        /**
         * 函数的SHA256编码
         */
        @JsonProperty("checksum")
        private String checksum;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getChecksum() {
            return checksum;
        }

        public void setChecksum(String checksum) {
            this.checksum = checksum;
        }
    }

    class WeChatGetUploadFuntionConfigReq {
        /**
         * 配置类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名
         */
        @JsonProperty("function_name")
        private String functionName;
        /**
         * 配置的json字符串
         */
        @JsonProperty("config")
        private String config;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFunctionName() {
            return functionName;
        }

        public void setFunctionName(String functionName) {
            this.functionName = functionName;
        }

        public String getConfig() {
            return config;
        }

        public void setConfig(String config) {
            this.config = config;
        }
    }

    class WeChatGetUploadFuntionConfigResp extends WeChatBaseResp {
    }

    class WeChatGetFuntionConfigReq {
        /**
         * 配置类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名
         */
        @JsonProperty("function_name")
        private String functionName;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFunctionName() {
            return functionName;
        }

        public void setFunctionName(String functionName) {
            this.functionName = functionName;
        }
    }

    class WeChatGetFuntionConfigResp extends WeChatBaseResp {
        /**
         * 配置的json字符串
         */
        @JsonProperty("config")
        private String config;

        public String getConfig() {
            return config;
        }

        public void setConfig(String config) {
            this.config = config;
        }
    }
}
