package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 消息推送接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonMsgPushService {

    /**
     * 上传消息推送配置
     * 接口英文名：setCallBackConfig
     * 通过本接口可以上传消息推送配置。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/setcallbackconfig")
    WeChatSetCallBackConfigResp setCallBackConfig(
            @Body WeChatSetCallBackConfigReq req);

    /**
     * 获取消息推送配置
     * 接口英文名：getCallBackConfig
     * 通过本接口可以获取消息推送配置。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/getcallbackconfig")
    WeChatGetCallBackConfigResp getCallBackConfig();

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

    class WeChatSetCallBackConfigReqFunctionConfigCallbacks {
        /**
         * 消息类型
         */
        @JsonProperty("msgType")
        private String msgType;
        /**
         * 事件类型
         */
        @JsonProperty("event")
        private String event;
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名称
         */
        @JsonProperty("functionName")
        private String functionName;
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;

        public String getMsgType() {
            return msgType;
        }

        public void setMsgType(String msgType) {
            this.msgType = msgType;
        }

        public String getEvent() {
            return event;
        }

        public void setEvent(String event) {
            this.event = event;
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

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }
    }

    class WeChatSetCallBackConfigReqFunctionConfig {
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 配置项
         */
        @JsonProperty("callbacks")
        private List<WeChatSetCallBackConfigReqFunctionConfigCallbacks> callbacks;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public List<WeChatSetCallBackConfigReqFunctionConfigCallbacks> getCallbacks() {
            return callbacks;
        }

        public void setCallbacks(List<WeChatSetCallBackConfigReqFunctionConfigCallbacks> callbacks) {
            this.callbacks = callbacks;
        }
    }

    class WeChatSetCallBackConfigReqContainerConfig {
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 环境id
         */
        @JsonProperty("qbase_env")
        private String qbaseEnv;
        /**
         * 路径
         */
        @JsonProperty("qbase_container_path")
        private String qbaseContainerPath;
        /**
         * 文本格式
         */
        @JsonProperty("text_mode")
        private Integer textMode;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public String getQbaseEnv() {
            return qbaseEnv;
        }

        public void setQbaseEnv(String qbaseEnv) {
            this.qbaseEnv = qbaseEnv;
        }

        public String getQbaseContainerPath() {
            return qbaseContainerPath;
        }

        public void setQbaseContainerPath(String qbaseContainerPath) {
            this.qbaseContainerPath = qbaseContainerPath;
        }

        public Integer getTextMode() {
            return textMode;
        }

        public void setTextMode(Integer textMode) {
            this.textMode = textMode;
        }
    }

    class WeChatSetCallBackConfigReq {
        /**
         * 云函数配置，若不填则不更新
         * 非必填
         */
        @JsonProperty("function_config")
        private WeChatSetCallBackConfigReqFunctionConfig functionConfig;
        /**
         * 云托管配置，若不填则不更新
         */
        @JsonProperty("container_config")
        private WeChatSetCallBackConfigReqContainerConfig containerConfig;

        public WeChatSetCallBackConfigReqFunctionConfig getFunctionConfig() {
            return functionConfig;
        }

        public void setFunctionConfig(WeChatSetCallBackConfigReqFunctionConfig functionConfig) {
            this.functionConfig = functionConfig;
        }

        public WeChatSetCallBackConfigReqContainerConfig getContainerConfig() {
            return containerConfig;
        }

        public void setContainerConfig(WeChatSetCallBackConfigReqContainerConfig containerConfig) {
            this.containerConfig = containerConfig;
        }
    }

    class WeChatSetCallBackConfigResp extends WeChatBaseResp {
    }

    class WeChatGetCallBackConfigRespDataFunctionConfigCallbacks {
        /**
         * 消息类型
         */
        @JsonProperty("msgType")
        private String msgType;
        /**
         * 事件类型
         */
        @JsonProperty("event")
        private String event;
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 云函数名称
         */
        @JsonProperty("functionName")
        private String functionName;
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;

        public String getMsgType() {
            return msgType;
        }

        public void setMsgType(String msgType) {
            this.msgType = msgType;
        }

        public String getEvent() {
            return event;
        }

        public void setEvent(String event) {
            this.event = event;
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

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }
    }

    class WeChatGetCallBackConfigRespDataFunctionConfig {
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 配置项
         */
        @JsonProperty("callbacks")
        private List<WeChatGetCallBackConfigRespDataFunctionConfigCallbacks> callbacks;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public List<WeChatGetCallBackConfigRespDataFunctionConfigCallbacks> getCallbacks() {
            return callbacks;
        }

        public void setCallbacks(List<WeChatGetCallBackConfigRespDataFunctionConfigCallbacks> callbacks) {
            this.callbacks = callbacks;
        }
    }

    class WeChatGetCallBackConfigRespDataContainerConfig {
        /**
         * 状态
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 环境id
         */
        @JsonProperty("qbase_env")
        private String qbaseEnv;
        /**
         * 路径
         */
        @JsonProperty("qbase_container_path")
        private String qbaseContainerPath;
        /**
         * 文本格式
         */
        @JsonProperty("text_mode")
        private Integer textMode;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public String getQbaseEnv() {
            return qbaseEnv;
        }

        public void setQbaseEnv(String qbaseEnv) {
            this.qbaseEnv = qbaseEnv;
        }

        public String getQbaseContainerPath() {
            return qbaseContainerPath;
        }

        public void setQbaseContainerPath(String qbaseContainerPath) {
            this.qbaseContainerPath = qbaseContainerPath;
        }

        public Integer getTextMode() {
            return textMode;
        }

        public void setTextMode(Integer textMode) {
            this.textMode = textMode;
        }
    }

    class WeChatGetCallBackConfigRespData {
        /**
         * 云函数配置，若不填则不更新
         */
        @JsonProperty("function_config")
        private WeChatGetCallBackConfigRespDataFunctionConfig functionConfig;
        /**
         * 云托管配置，若不填则不更新
         */
        @JsonProperty("container_config")
        private WeChatGetCallBackConfigRespDataContainerConfig containerConfig;

        public WeChatGetCallBackConfigRespDataFunctionConfig getFunctionConfig() {
            return functionConfig;
        }

        public void setFunctionConfig(WeChatGetCallBackConfigRespDataFunctionConfig functionConfig) {
            this.functionConfig = functionConfig;
        }

        public WeChatGetCallBackConfigRespDataContainerConfig getContainerConfig() {
            return containerConfig;
        }

        public void setContainerConfig(WeChatGetCallBackConfigRespDataContainerConfig containerConfig) {
            this.containerConfig = containerConfig;
        }
    }

    class WeChatGetCallBackConfigResp extends WeChatBaseResp {
        /**
         * 数据
         */
        @JsonProperty("data")
        private WeChatGetCallBackConfigRespData data;

        public WeChatGetCallBackConfigRespData getData() {
            return data;
        }

        public void setData(WeChatGetCallBackConfigRespData data) {
            this.data = data;
        }
    }
}
