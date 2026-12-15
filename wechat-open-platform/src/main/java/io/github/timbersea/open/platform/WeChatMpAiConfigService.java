package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - AI能力管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpAiConfigService {

    /**
     * 设置小程序微信AI接口
     * 接口英文名：setAiAgentConfig
     * 此接口提供给服务商调用，用于设置小程序AI接口的状态。
     */
    @POST("wxa/setaiagentconfig")
    WeChatSetAiAgentConfigResp setAiAgentConfig(
            @Body WeChatSetAiAgentConfigReq req);

    /**
     * 获取小程序微信AI设置接口
     * 接口英文名：getAiAgentConfig
     * 此接口提供给服务商调用，用于获取小程序微信AI设置
     */
    @POST("wxa/getaiagentconfig")
    WeChatGetAiAgentConfigResp getAiAgentConfig();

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

    class WeChatSetAiAgentConfigReq {
        /**
         * 微信AI开关(总开关)。0-关闭；1-开启
         * 非必填
         */
        @JsonProperty("ai_gui_switch")
        private Integer aiGuiSwitch;
        /**
         * 开发模式开关。0-关闭；1-开启
         * 非必填
         */
        @JsonProperty("self_access_switch")
        private Integer selfAccessSwitch;
        /**
         * 自动模式开关。0-关闭；1-开启
         * 非必填
         */
        @JsonProperty("auto_mcp_switch")
        private Integer autoMcpSwitch;

        public Integer getAiGuiSwitch() {
            return aiGuiSwitch;
        }

        public void setAiGuiSwitch(Integer aiGuiSwitch) {
            this.aiGuiSwitch = aiGuiSwitch;
        }

        public Integer getSelfAccessSwitch() {
            return selfAccessSwitch;
        }

        public void setSelfAccessSwitch(Integer selfAccessSwitch) {
            this.selfAccessSwitch = selfAccessSwitch;
        }

        public Integer getAutoMcpSwitch() {
            return autoMcpSwitch;
        }

        public void setAutoMcpSwitch(Integer autoMcpSwitch) {
            this.autoMcpSwitch = autoMcpSwitch;
        }
    }

    class WeChatSetAiAgentConfigResp extends WeChatBaseResp {
    }

    class WeChatGetAiAgentConfigResp extends WeChatBaseResp {
        /**
         * 微信AI开关(总开关)
         */
        @JsonProperty("ai_gui_switch")
        private String aiGuiSwitch;
        /**
         * 开发模式开关
         */
        @JsonProperty("self_access_switch")
        private String selfAccessSwitch;
        /**
         * 自动模式开关
         */
        @JsonProperty("auto_mcp_switch")
        private String autoMcpSwitch;

        public String getAiGuiSwitch() {
            return aiGuiSwitch;
        }

        public void setAiGuiSwitch(String aiGuiSwitch) {
            this.aiGuiSwitch = aiGuiSwitch;
        }

        public String getSelfAccessSwitch() {
            return selfAccessSwitch;
        }

        public void setSelfAccessSwitch(String selfAccessSwitch) {
            this.selfAccessSwitch = selfAccessSwitch;
        }

        public String getAutoMcpSwitch() {
            return autoMcpSwitch;
        }

        public void setAutoMcpSwitch(String autoMcpSwitch) {
            this.autoMcpSwitch = autoMcpSwitch;
        }
    }
}
