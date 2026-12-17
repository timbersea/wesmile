package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 微信物流服务接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpLogisticsService {

    /**
     * 申请开通物流消息
     * 接口英文名：applyMsgPlugin
     * 通过该接口，第三方开发者可帮助商家发起物流消息功能的申请
     */
    @POST("cgi-bin/express/delivery/open_msg/open_openmsg")
    WeChatApplyMsgPluginResp applyMsgPlugin();

    /**
     * 申请开通物流退货组件
     * 接口英文名：applyReturnPlugin
     * 通过该接口，第三方开发者可帮助商家发起物流退货组件的申请
     */
    @POST("cgi-bin/express/delivery/return/open_return")
    WeChatApplyReturnPluginResp applyReturnPlugin();

    /**
     * 申请开通物流查询组件
     * 接口英文名：applyQueryPlugin
     * 通过该接口，第三方开发者可帮助商家发起物流查询组件的申请
     */
    @POST("cgi-bin/express/delivery/open_msg/open_query_plugin")
    WeChatApplyQueryPluginResp applyQueryPlugin();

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

    class WeChatApplyMsgPluginResp extends WeChatBaseResp {
    }

    class WeChatApplyReturnPluginResp extends WeChatBaseResp {
    }

    class WeChatApplyQueryPluginResp extends WeChatBaseResp {
    }
}
