package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 商家客服接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopKfService {

    /**
     * 上传多媒体资源
     * 接口英文名：cosupload
     * 通过该接口，商家客服可以上传多媒体资源（如图片、视频、文件等）至微信服务器，以便在客服会话中使用。 使用场景：上传的多媒体资源可用于客服会话中的消息发送。 相关事件通知：[客服消息事件]
     * (/doc/store/shop/notify/kf_callback/kf_msg_event)
     */
    @POST("channels/ec/commkf/cosupload")
    WeChatCosuploadResp cosupload(
            @Body WeChatCosuploadReq req);

    /**
     * 发送消息
     * 接口英文名：sendmsg
     * 通过该接口，商家客服可以向指定用户发送客服消息，支持文本、图片、视频等多种消息类型。 相关事件通知：[客服消息事件](/doc/store/shop/notify/kf_callback/kf_msg_event)
     * 相关开发指南：[自研客服API接入指引](/doc/store/shop/product/kf/kf_api_guidelines)、
     */
    @POST("channels/ec/commkf/sendmsg")
    WeChatSendmsgResp sendmsg(
            @Body WeChatSendmsgReq req);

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

    class WeChatCosuploadReq {
        /**
         * 文件类型，目前支持的文件类型有（video/file/image）
         */
        @JsonProperty("msg_type")
        private String msgType;
        /**
         * 用户的 open_id，用于标识上传资源的用户。
         */
        @JsonProperty("open_id")
        private String openId;
        /**
         * 需要上传的视频/图片/文件。
         */
        @JsonProperty("file")
        private String file;

        public String getMsgType() {
            return msgType;
        }

        public void setMsgType(String msgType) {
            this.msgType = msgType;
        }

        public String getOpenId() {
            return openId;
        }

        public void setOpenId(String openId) {
            this.openId = openId;
        }

        public String getFile() {
            return file;
        }

        public void setFile(String file) {
            this.file = file;
        }
    }

    class WeChatCosuploadResp extends WeChatBaseResp {
        /**
         * 多媒体cos_url
         */
        @JsonProperty("cos_url")
        private String cosUrl;

        public String getCosUrl() {
            return cosUrl;
        }

        public void setCosUrl(String cosUrl) {
            this.cosUrl = cosUrl;
        }
    }

    class WeChatSendmsgReqText {
        /**
         * msg_type 为 text 时，必填写的消息
         */
        @JsonProperty("content")
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatSendmsgReqImage {
        /**
         * msg_type 为 image 时，必填写的消息
         */
        @JsonProperty("cos_url")
        private String cosUrl;

        public String getCosUrl() {
            return cosUrl;
        }

        public void setCosUrl(String cosUrl) {
            this.cosUrl = cosUrl;
        }
    }

    class WeChatSendmsgReqVideo {
        /**
         * msg_type 为 video时，必填写的消息
         */
        @JsonProperty("cos_url")
        private String cosUrl;

        public String getCosUrl() {
            return cosUrl;
        }

        public void setCosUrl(String cosUrl) {
            this.cosUrl = cosUrl;
        }
    }

    class WeChatSendmsgReqProductShare {
        /**
         * msg_type 为 product_share 时，必填写的消息
         */
        @JsonProperty("product_id")
        private String productId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }
    }

    class WeChatSendmsgReqOrderShare {
        /**
         * msg_type 为 order_share 时，必填写的消息
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatSendmsgReqFile {
        /**
         * msg_type 为 file 时，必填写的消息
         */
        @JsonProperty("cos_url")
        private String cosUrl;

        public String getCosUrl() {
            return cosUrl;
        }

        public void setCosUrl(String cosUrl) {
            this.cosUrl = cosUrl;
        }
    }

    class WeChatSendmsgReq {
        /**
         * 唯一任务ID，如果填写则以该任务ID进行去重
         * 非必填
         */
        @JsonProperty("request_id")
        private String requestId;
        /**
         * 用户的 open_id，用于标识上传资源的用户。
         */
        @JsonProperty("open_id")
        private String openId;
        /**
         * 文件类型， file（文件）、text（文本）、image（图片）、vide
         * o（视频）、product_share (商品卡片)、order_share（订单卡片
         * ）
         */
        @JsonProperty("msg_type")
        private String msgType;
        /**
         * msg_type 为 text 时必填，包含消息内容。
         */
        @JsonProperty("text")
        private WeChatSendmsgReqText text;
        /**
         * msg_type 为 image 时必填，包含消息内容。
         */
        @JsonProperty("image")
        private WeChatSendmsgReqImage image;
        /**
         * msg_type 为 video 时必填，包含消息内容。
         */
        @JsonProperty("video")
        private WeChatSendmsgReqVideo video;
        /**
         * msg_type 为 product_share 时必填，包含消息内容。
         */
        @JsonProperty("product_share")
        private WeChatSendmsgReqProductShare productShare;
        /**
         * msg_type 为 order_share 时必填，包含消息内容。
         */
        @JsonProperty("order_share")
        private WeChatSendmsgReqOrderShare orderShare;
        /**
         * msg_type 为 file 时必填，包含消息内容。
         */
        @JsonProperty("file")
        private WeChatSendmsgReqFile file;

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public String getOpenId() {
            return openId;
        }

        public void setOpenId(String openId) {
            this.openId = openId;
        }

        public String getMsgType() {
            return msgType;
        }

        public void setMsgType(String msgType) {
            this.msgType = msgType;
        }

        public WeChatSendmsgReqText getText() {
            return text;
        }

        public void setText(WeChatSendmsgReqText text) {
            this.text = text;
        }

        public WeChatSendmsgReqImage getImage() {
            return image;
        }

        public void setImage(WeChatSendmsgReqImage image) {
            this.image = image;
        }

        public WeChatSendmsgReqVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSendmsgReqVideo video) {
            this.video = video;
        }

        public WeChatSendmsgReqProductShare getProductShare() {
            return productShare;
        }

        public void setProductShare(WeChatSendmsgReqProductShare productShare) {
            this.productShare = productShare;
        }

        public WeChatSendmsgReqOrderShare getOrderShare() {
            return orderShare;
        }

        public void setOrderShare(WeChatSendmsgReqOrderShare orderShare) {
            this.orderShare = orderShare;
        }

        public WeChatSendmsgReqFile getFile() {
            return file;
        }

        public void setFile(WeChatSendmsgReqFile file) {
            this.file = file;
        }
    }

    class WeChatSendmsgResp extends WeChatBaseResp {
        /**
         * 消息的单调自增msg_id
         */
        @JsonProperty("msg_id")
        private String msgId;

        public String getMsgId() {
            return msgId;
        }

        public void setMsgId(String msgId) {
            this.msgId = msgId;
        }
    }
}
