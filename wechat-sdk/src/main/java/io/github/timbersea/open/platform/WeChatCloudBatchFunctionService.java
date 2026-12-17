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
public interface WeChatCloudBatchFunctionService {

    /**
     * 创建云函数
     * 接口英文名：batchuUloadCloudFunction
     * 通过本接口可以批量创建云函数，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchuploadscf")
    WeChatBatchuUloadCloudFunctionResp batchuUloadCloudFunction(
            @Body WeChatBatchuUloadCloudFunctionReq req);

    /**
     * 更新云函数配置
     * 接口英文名：uploadCloudFunctionConfig
     * 通过本接口可以更新云函数配置，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/updatescfconfig")
    WeChatUploadCloudFunctionConfigResp uploadCloudFunctionConfig(
            @Body WeChatUploadCloudFunctionConfigReq req);

    /**
     * 删除云函数
     * 接口英文名：deleteCloudFunction
     * 通过本接口可以删除云函数，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/deletescf")
    WeChatDeleteCloudFunctionResp deleteCloudFunction(
            @Body WeChatDeleteCloudFunctionReq req);

    /**
     * 获取云函数
     * 接口英文名：getCloudFunctionList
     * 通过本接口可以获取云函数列表，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/getscflist")
    WeChatGetCloudFunctionListResp getCloudFunctionList(
            @Body WeChatGetCloudFunctionListReq req);

    /**
     * 获取触发器
     * 接口英文名：getTriggers
     * 通过本接口可以获取触发器，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/gettriggers")
    WeChatGetTriggersResp getTriggers(
            @Body WeChatGetTriggersReq req);

    /**
     * 更新触发器
     * 接口英文名：updateTriggers
     * 通过本接口可以批量更新触发器，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchupdatetriggers")
    WeChatUpdateTriggersResp updateTriggers(
            @Body WeChatUpdateTriggersReq req);

    /**
     * 触发云函数
     * 接口英文名：invokeCloudFunction
     * 通过本接口可以触发指定云开发环境中的云函数。 云函数是云开发中运行在云端的代码，可用于处理业务逻辑。 **重要提示**：使用本 API 触发的云函数无法获取 OpenID
     * 等用户登录态信息，因此无法使用涉及用户登录态的其他 API。
     */
    @POST("tcb/invokecloudfunction")
    WeChatInvokeCloudFunctionResp invokeCloudFunction(
            @Body WeChatInvokeCloudFunctionReq req);

    /**
     * 更新云函数代码
     * 接口英文名：uploadCloudFunctionCode
     * 通过本接口可以批量更新云函数代码
     */
    @POST("componenttcb/batchuploadscfcode")
    WeChatUploadCloudFunctionCodeResp uploadCloudFunctionCode(
            @Body WeChatUploadCloudFunctionCodeReq req);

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

    class WeChatBatchuUloadCloudFunctionReq {
        /**
         * 函数名
         */
        @JsonProperty("functionname")
        private String functionname;
        /**
         * 环境ID
         */
        @JsonProperty("envs")
        private List<String> envs;
        /**
         * 包含函数代码文件的 zip 格式文件，使用该接口时要求将 zip 文
         * 件的内容转成 base64 编码，最大支持20M （云开发自动上传云端
         * 依赖，无需手动上传）
         */
        @JsonProperty("zipfile")
        private String zipfile;
        /**
         * VPC唯一标识
         * 非必填
         */
        @JsonProperty("vpcid")
        private String vpcid;
        /**
         * 子网id
         * 非必填
         */
        @JsonProperty("subnetid")
        private String subnetid;

        public String getFunctionname() {
            return functionname;
        }

        public void setFunctionname(String functionname) {
            this.functionname = functionname;
        }

        public List<String> getEnvs() {
            return envs;
        }

        public void setEnvs(List<String> envs) {
            this.envs = envs;
        }

        public String getZipfile() {
            return zipfile;
        }

        public void setZipfile(String zipfile) {
            this.zipfile = zipfile;
        }

        public String getVpcid() {
            return vpcid;
        }

        public void setVpcid(String vpcid) {
            this.vpcid = vpcid;
        }

        public String getSubnetid() {
            return subnetid;
        }

        public void setSubnetid(String subnetid) {
            this.subnetid = subnetid;
        }
    }

    class WeChatBatchuUloadCloudFunctionRespFailEnvList {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatBatchuUloadCloudFunctionResp extends WeChatBaseResp {
        /**
         * 失败列表
         */
        @JsonProperty("fail_env_list")
        private List<WeChatBatchuUloadCloudFunctionRespFailEnvList> failEnvList;

        public List<WeChatBatchuUloadCloudFunctionRespFailEnvList> getFailEnvList() {
            return failEnvList;
        }

        public void setFailEnvList(List<WeChatBatchuUloadCloudFunctionRespFailEnvList> failEnvList) {
            this.failEnvList = failEnvList;
        }
    }

    class WeChatUploadCloudFunctionConfigReqEnvironmentVariables {
        /**
         * 变量的名称
         */
        @JsonProperty("key")
        private String key;
        /**
         * 变量的值
         */
        @JsonProperty("value")
        private String value;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    class WeChatUploadCloudFunctionConfigReqPublicNetConfig {
        /**
         * 是否开启公网访问能力，取值：'DISABLE','ENABLE'
         */
        @JsonProperty("public_net_status")
        private String publicNetStatus;
        /**
         * Eip开启状态，取值：'DISABLE','ENABLE'
         */
        @JsonProperty("eip_status")
        private String eipStatus;

        public String getPublicNetStatus() {
            return publicNetStatus;
        }

        public void setPublicNetStatus(String publicNetStatus) {
            this.publicNetStatus = publicNetStatus;
        }

        public String getEipStatus() {
            return eipStatus;
        }

        public void setEipStatus(String eipStatus) {
            this.eipStatus = eipStatus;
        }
    }

    class WeChatUploadCloudFunctionConfigReqVpcConfig {
        /**
         * vpcid
         * 非必填
         */
        @JsonProperty("vpcid")
        private String vpcid;
        /**
         * 子网id
         * 非必填
         */
        @JsonProperty("subnetid")
        private String subnetid;

        public String getVpcid() {
            return vpcid;
        }

        public void setVpcid(String vpcid) {
            this.vpcid = vpcid;
        }

        public String getSubnetid() {
            return subnetid;
        }

        public void setSubnetid(String subnetid) {
            this.subnetid = subnetid;
        }
    }

    class WeChatUploadCloudFunctionConfigReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 函数名
         */
        @JsonProperty("functionname")
        private String functionname;
        /**
         * 内存大小
         * 非必填
         */
        @JsonProperty("memorysize")
        private Integer memorysize;
        /**
         * 超时时间，单位：秒
         * 非必填
         */
        @JsonProperty("timeout")
        private Integer timeout;
        /**
         * 环境变量
         * 非必填
         */
        @JsonProperty("environment_variables")
        private List<WeChatUploadCloudFunctionConfigReqEnvironmentVariables> environmentVariables;
        /**
         * 公网访问配置
         * 非必填
         */
        @JsonProperty("public_net_config")
        private WeChatUploadCloudFunctionConfigReqPublicNetConfig publicNetConfig;
        /**
         * 私有网络配置
         * 非必填
         */
        @JsonProperty("vpc_config")
        private WeChatUploadCloudFunctionConfigReqVpcConfig vpcConfig;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFunctionname() {
            return functionname;
        }

        public void setFunctionname(String functionname) {
            this.functionname = functionname;
        }

        public Integer getMemorysize() {
            return memorysize;
        }

        public void setMemorysize(Integer memorysize) {
            this.memorysize = memorysize;
        }

        public Integer getTimeout() {
            return timeout;
        }

        public void setTimeout(Integer timeout) {
            this.timeout = timeout;
        }

        public List<WeChatUploadCloudFunctionConfigReqEnvironmentVariables> getEnvironmentVariables() {
            return environmentVariables;
        }

        public void setEnvironmentVariables(List<WeChatUploadCloudFunctionConfigReqEnvironmentVariables> environmentVariables) {
            this.environmentVariables = environmentVariables;
        }

        public WeChatUploadCloudFunctionConfigReqPublicNetConfig getPublicNetConfig() {
            return publicNetConfig;
        }

        public void setPublicNetConfig(WeChatUploadCloudFunctionConfigReqPublicNetConfig publicNetConfig) {
            this.publicNetConfig = publicNetConfig;
        }

        public WeChatUploadCloudFunctionConfigReqVpcConfig getVpcConfig() {
            return vpcConfig;
        }

        public void setVpcConfig(WeChatUploadCloudFunctionConfigReqVpcConfig vpcConfig) {
            this.vpcConfig = vpcConfig;
        }
    }

    class WeChatUploadCloudFunctionConfigResp extends WeChatBaseResp {
    }

    class WeChatDeleteCloudFunctionReq {
        /**
         * 环境名
         */
        @JsonProperty("functionname")
        private String functionname;
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;

        public String getFunctionname() {
            return functionname;
        }

        public void setFunctionname(String functionname) {
            this.functionname = functionname;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }
    }

    class WeChatDeleteCloudFunctionResp extends WeChatBaseResp {
    }

    class WeChatGetCloudFunctionListReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 数据偏移量。默认值0
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 返回数据长度。默认值20
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 模糊匹配 functionName
         * 非必填
         */
        @JsonProperty("searchkey")
        private String searchkey;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public String getSearchkey() {
            return searchkey;
        }

        public void setSearchkey(String searchkey) {
            this.searchkey = searchkey;
        }
    }

    class WeChatGetCloudFunctionListRespFunctionsStatusReason {
        /**
         * 错误码
         */
        @JsonProperty("errcode")
        private String errcode;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getErrcode() {
            return errcode;
        }

        public void setErrcode(String errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatGetCloudFunctionListRespFunctions {
        /**
         * 修改时间
         */
        @JsonProperty("mod_time")
        private String modTime;
        /**
         * 添加时间
         */
        @JsonProperty("add_time")
        private String addTime;
        /**
         * Nodejs8.9
         */
        @JsonProperty("runtime")
        private String runtime;
        /**
         * 名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 状态CreateFailed
         */
        @JsonProperty("status")
        private String status;
        /**
         * 原因
         */
        @JsonProperty("status_reason")
        private List<WeChatGetCloudFunctionListRespFunctionsStatusReason> statusReason;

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

        public List<WeChatGetCloudFunctionListRespFunctionsStatusReason> getStatusReason() {
            return statusReason;
        }

        public void setStatusReason(List<WeChatGetCloudFunctionListRespFunctionsStatusReason> statusReason) {
            this.statusReason = statusReason;
        }
    }

    class WeChatGetCloudFunctionListResp extends WeChatBaseResp {
        /**
         * 云函数个数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 云函数信息
         */
        @JsonProperty("functions")
        private List<WeChatGetCloudFunctionListRespFunctions> functions;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public List<WeChatGetCloudFunctionListRespFunctions> getFunctions() {
            return functions;
        }

        public void setFunctions(List<WeChatGetCloudFunctionListRespFunctions> functions) {
            this.functions = functions;
        }
    }

    class WeChatGetTriggersReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 函数名
         */
        @JsonProperty("funcname")
        private String funcname;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFuncname() {
            return funcname;
        }

        public void setFuncname(String funcname) {
            this.funcname = funcname;
        }
    }

    class WeChatGetTriggersRespTriggers {
        /**
         * 名称
         */
        @JsonProperty("trigger_name")
        private String triggerName;
        /**
         * 配置
         */
        @JsonProperty("config")
        private String config;
        /**
         * 类型
         */
        @JsonProperty("type")
        private String type;

        public String getTriggerName() {
            return triggerName;
        }

        public void setTriggerName(String triggerName) {
            this.triggerName = triggerName;
        }

        public String getConfig() {
            return config;
        }

        public void setConfig(String config) {
            this.config = config;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    class WeChatGetTriggersResp extends WeChatBaseResp {
        /**
         * 触发器信息
         */
        @JsonProperty("triggers")
        private List<WeChatGetTriggersRespTriggers> triggers;

        public List<WeChatGetTriggersRespTriggers> getTriggers() {
            return triggers;
        }

        public void setTriggers(List<WeChatGetTriggersRespTriggers> triggers) {
            this.triggers = triggers;
        }
    }

    class WeChatUpdateTriggersReqTriggers {
        /**
         * 名称
         */
        @JsonProperty("trigger_name")
        private String triggerName;
        /**
         * 配置
         */
        @JsonProperty("config")
        private String config;
        /**
         * 类型
         */
        @JsonProperty("type")
        private String type;

        public String getTriggerName() {
            return triggerName;
        }

        public void setTriggerName(String triggerName) {
            this.triggerName = triggerName;
        }

        public String getConfig() {
            return config;
        }

        public void setConfig(String config) {
            this.config = config;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    class WeChatUpdateTriggersReq {
        /**
         * 触发器信息
         */
        @JsonProperty("triggers")
        private List<WeChatUpdateTriggersReqTriggers> triggers;
        /**
         * 函数名
         */
        @JsonProperty("funcname")
        private String funcname;
        /**
         * 环境ID
         */
        @JsonProperty("envs")
        private List<String> envs;

        public List<WeChatUpdateTriggersReqTriggers> getTriggers() {
            return triggers;
        }

        public void setTriggers(List<WeChatUpdateTriggersReqTriggers> triggers) {
            this.triggers = triggers;
        }

        public String getFuncname() {
            return funcname;
        }

        public void setFuncname(String funcname) {
            this.funcname = funcname;
        }

        public List<String> getEnvs() {
            return envs;
        }

        public void setEnvs(List<String> envs) {
            this.envs = envs;
        }
    }

    class WeChatUpdateTriggersRespErrList {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatUpdateTriggersResp extends WeChatBaseResp {
        /**
         * 失败列表
         */
        @JsonProperty("err_list")
        private List<WeChatUpdateTriggersRespErrList> errList;

        public List<WeChatUpdateTriggersRespErrList> getErrList() {
            return errList;
        }

        public void setErrList(List<WeChatUpdateTriggersRespErrList> errList) {
            this.errList = errList;
        }
    }

    class WeChatInvokeCloudFunctionReq {
        /**
         * 云开发环境 ID，用于指定要触发云函数的环境
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名称，即要触发的云函数的函数名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 传递给云函数的输入参数，为 JSON 字符串格式。具体结构由开发
         * 者根据云函数业务逻辑自定义定义
         */
        @JsonProperty("req_data")
        private String reqData;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getReqData() {
            return reqData;
        }

        public void setReqData(String reqData) {
            this.reqData = reqData;
        }
    }

    class WeChatInvokeCloudFunctionResp extends WeChatBaseResp {
        /**
         * 云函数返回的数据，为 JSON 字符串格式。内容由云函数业务逻辑
         * 决定
         */
        @JsonProperty("resp_data")
        private String respData;

        public String getRespData() {
            return respData;
        }

        public void setRespData(String respData) {
            this.respData = respData;
        }
    }

    class WeChatUploadCloudFunctionCodeReq {
        /**
         * 函数名
         */
        @JsonProperty("functionname")
        private String functionname;
        /**
         * 环境ID
         */
        @JsonProperty("envs")
        private List<String> envs;
        /**
         * 包含函数代码文件的 zip 格式文件，使用该接口时要求将 zip 文
         * 件的内容转成 base64 编码，最大支持20M（云开发自动上传云端
         * 依赖，无需手动上传）
         */
        @JsonProperty("zipfile")
        private String zipfile;

        public String getFunctionname() {
            return functionname;
        }

        public void setFunctionname(String functionname) {
            this.functionname = functionname;
        }

        public List<String> getEnvs() {
            return envs;
        }

        public void setEnvs(List<String> envs) {
            this.envs = envs;
        }

        public String getZipfile() {
            return zipfile;
        }

        public void setZipfile(String zipfile) {
            this.zipfile = zipfile;
        }
    }

    class WeChatUploadCloudFunctionCodeRespFailList {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 错误信息
         */
        @JsonProperty("errormsg")
        private String errormsg;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getErrormsg() {
            return errormsg;
        }

        public void setErrormsg(String errormsg) {
            this.errormsg = errormsg;
        }
    }

    class WeChatUploadCloudFunctionCodeResp extends WeChatBaseResp {
        /**
         * 失败列表
         */
        @JsonProperty("fail_list")
        private List<WeChatUploadCloudFunctionCodeRespFailList> failList;

        public List<WeChatUploadCloudFunctionCodeRespFailList> getFailList() {
            return failList;
        }

        public void setFailList(List<WeChatUploadCloudFunctionCodeRespFailList> failList) {
            this.failList = failList;
        }
    }
}
