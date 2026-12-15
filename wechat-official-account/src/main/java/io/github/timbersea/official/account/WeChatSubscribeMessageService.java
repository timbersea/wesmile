package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 一次性订阅消息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatSubscribeMessageService {

    /**
     * 发送一次性订阅消息
     * 接口英文名：templateSubscribe
     * 推送订阅模板消息给授权微信用户
     */
    @POST("cgi-bin/message/template/subscribe")
    WeChatTemplateSubscribeResp templateSubscribe(
            @Body WeChatTemplateSubscribeReq req);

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

    class WeChatTemplateSubscribeReqMiniprogram {
        /**
         * 小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序页面路径
         */
        @JsonProperty("pagepath")
        private String pagepath;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getPagepath() {
            return pagepath;
        }

        public void setPagepath(String pagepath) {
            this.pagepath = pagepath;
        }
    }

    class WeChatTemplateSubscribeReqDataContent {
        /**
         * 消息文本(200字内)
         * 非必填
         */
        @JsonProperty("value")
        private String value;
        /**
         * 字体颜色
         * 非必填
         */
        @JsonProperty("color")
        private String color;

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }

    class WeChatTemplateSubscribeReqData {
        /**
         * 内容信息
         * 非必填
         */
        @JsonProperty("content")
        private WeChatTemplateSubscribeReqDataContent content;

        public WeChatTemplateSubscribeReqDataContent getContent() {
            return content;
        }

        public void setContent(WeChatTemplateSubscribeReqDataContent content) {
            this.content = content;
        }
    }

    class WeChatTemplateSubscribeReq {
        /**
         * 接收消息的用户openid
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 订阅消息模板ID
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 点击消息跳转链接(需ICP备案)
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 跳小程序配置
         * 非必填
         */
        @JsonProperty("miniprogram")
        private WeChatTemplateSubscribeReqMiniprogram miniprogram;
        /**
         * 订阅场景值
         */
        @JsonProperty("scene")
        private String scene;
        /**
         * 消息标题(15字以内)
         */
        @JsonProperty("title")
        private String title;
        /**
         * 消息内容
         */
        @JsonProperty("data")
        private WeChatTemplateSubscribeReqData data;

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public WeChatTemplateSubscribeReqMiniprogram getMiniprogram() {
            return miniprogram;
        }

        public void setMiniprogram(WeChatTemplateSubscribeReqMiniprogram miniprogram) {
            this.miniprogram = miniprogram;
        }

        public String getScene() {
            return scene;
        }

        public void setScene(String scene) {
            this.scene = scene;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public WeChatTemplateSubscribeReqData getData() {
            return data;
        }

        public void setData(WeChatTemplateSubscribeReqData data) {
            this.data = data;
        }
    }

    class WeChatTemplateSubscribeResp extends WeChatBaseResp {
    }
}
