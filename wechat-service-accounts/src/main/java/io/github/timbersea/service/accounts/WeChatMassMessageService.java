package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

import java.util.List;

/**
 * 公众号服务平台 - 群发消息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMassMessageService {

    /**
     * 上传发表内容中的图片
     * 接口英文名：uploadImage
     * 本接口用于上传发表内容（文章或贴图）所需的图片
     */
    @Multipart
    @POST("cgi-bin/media/uploadimg")
    WeChatUploadImageResp uploadImage(
            @Part MultipartBody.Part media);

    /**
     * 删除群发消息
     * 接口英文名：deleteMassMsg
     * 群发之后，随时可以通过该接口删除群发。
     */
    @POST("cgi-bin/message/mass/delete")
    WeChatDeleteMassMsgResp deleteMassMsg(
            @Body WeChatDeleteMassMsgReq req);

    /**
     * 获取群发速度
     * 接口英文名：getSpeed
     * 本接口用于获取消息的群发速度
     */
    @POST("cgi-bin/message/mass/speed/get")
    WeChatGetSpeedResp getSpeed();

    /**
     * 查询群发消息发送状态
     * 接口英文名：massmsgget
     * 本接口用于查询群发消息发送状态。 对于开启 API 群发保护的用户，群发全部用户后需要等待管理员进行确认，如管理员拒绝或30分钟内没有确认，该次群发失败。用户可通过”设置-安全中心-风险操作保护“中关闭 API 群发保护功能。
     */
    @POST("cgi-bin/message/mass/get")
    WeChatMassmsggetResp massmsgget(
            @Body WeChatMassmsggetReq req);

    /**
     * 根据OpenID群发消息
     * 接口英文名：massSend
     * 本接口用于根据 openid 列表群发消息 开发者调用群发接口进行图文消息的群发时，微信会将开发者准备群发的文章，与公众平台原创库中的文章进行比较，校验结果分为以下几种： 群发接口新增
     * send_ignore_reprint 参数（默认为0），开发者可以对群发接口的 send_ignore_reprint 参数进行设置，指定待群发的文章被判定为转载时，是否继续群发。
     */
    @POST("cgi-bin/message/mass/send")
    WeChatMassSendResp massSend(
            @Body WeChatMassSendReq req);

    /**
     * 预览消息
     * 接口英文名：preview
     * 本接口发送消息给指定用户，在手机端查看消息的样式和排版。
     */
    @POST("cgi-bin/message/mass/preview")
    WeChatPreviewResp preview(
            @Body WeChatPreviewReq req);

    /**
     * 根据标签群发消息
     * 接口英文名：sendAll
     * 本接口用于根据标签群发消息 开发者调用群发接口进行图文消息的群发时，微信会将开发者准备群发的文章，与公众平台原创库中的文章进行比较，校验结果分为以下几种： 群发接口新增 send_ignore_reprint
     * 参数（默认为0），开发者可以对群发接口的 send_ignore_reprint 参数进行设置，指定待群发的文章被判定为转载时，是否继续群发。 对于开启 API
     * 群发保护的用户，群发全部用户后需要等待管理员进行确认，如管理员拒绝或30分钟内没有确认，该次群发失败。用户可通过”设置-安全中心-风险操作保护“中关闭 API 群发保护功能。
     */
    @POST("cgi-bin/message/mass/sendall")
    WeChatSendAllResp sendAll(
            @Body WeChatSendAllReq req);

    /**
     * 设置群发速度
     * 接口英文名：setSpeed
     * 本接口用于设置消息的群发速度
     */
    @POST("cgi-bin/message/mass/speed/set")
    WeChatSetSpeedResp setSpeed(
            @Body WeChatSetSpeedReq req);

    /**
     * 上传图文消息素材
     * 接口英文名：uploadnewsmsg
     * 本接口用于上传图文消息，该能力已更新为[草稿箱](/doc/service/api/draftbox/draftmanage/api_draft_add)
     */
    @POST("cgi-bin/media/uploadnews")
    WeChatUploadnewsmsgResp uploadnewsmsg(
            @Body WeChatUploadnewsmsgReq req);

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

    class WeChatUploadImageResp extends WeChatBaseResp {
        /**
         * 图片URL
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

    class WeChatDeleteMassMsgReq {
        /**
         * 发送出去的消息ID
         * 非必填
         */
        @JsonProperty("msg_id")
        private Integer msgId;
        /**
         * 要删除的内容在消息中的位置，第一篇编号为1，该字段不填或填0
         * 会删除全部内容
         */
        @JsonProperty("article_idx")
        private Integer articleIdx;
        /**
         * 要删除的内容url，当msg_id未指定时该参数才生效
         * 非必填
         */
        @JsonProperty("url")
        private String url;

        public Integer getMsgId() {
            return msgId;
        }

        public void setMsgId(Integer msgId) {
            this.msgId = msgId;
        }

        public Integer getArticleIdx() {
            return articleIdx;
        }

        public void setArticleIdx(Integer articleIdx) {
            this.articleIdx = articleIdx;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatDeleteMassMsgResp extends WeChatBaseResp {
    }

    class WeChatGetSpeedResp extends WeChatBaseResp {
        /**
         * 群发速度的级别
         */
        @JsonProperty("speed")
        private Integer speed;
        /**
         * 群发速度的真实值 单位：万/分钟
         */
        @JsonProperty("realspeed")
        private Integer realspeed;

        public Integer getSpeed() {
            return speed;
        }

        public void setSpeed(Integer speed) {
            this.speed = speed;
        }

        public Integer getRealspeed() {
            return realspeed;
        }

        public void setRealspeed(Integer realspeed) {
            this.realspeed = realspeed;
        }
    }

    class WeChatMassmsggetReq {
        /**
         * 群发消息后返回的消息id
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

    class WeChatMassmsggetResp extends WeChatBaseResp {
        /**
         * 群发消息后返回的消息id
         */
        @JsonProperty("msg_id")
        private String msgId;
        /**
         * 消息发送后的状态，SEND_SUCCESS表示发送成功，SENDING表示发
         * 送中，SEND_FAIL表示发送失败，DELETE表示已删除
         */
        @JsonProperty("msg_status")
        private String msgStatus;

        public String getMsgId() {
            return msgId;
        }

        public void setMsgId(String msgId) {
            this.msgId = msgId;
        }

        public String getMsgStatus() {
            return msgStatus;
        }

        public void setMsgStatus(String msgStatus) {
            this.msgStatus = msgStatus;
        }
    }

    class WeChatMassSendReqMpnews {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatMassSendReqText {
        /**
         * 文本内容
         * 非必填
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

    class WeChatMassSendReqVoice {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatMassSendReqImages {
        /**
         * 用于群发的图文消息的media_id列表
         * 非必填
         */
        @JsonProperty("media_ids")
        private List<Integer> mediaIds;
        /**
         * 推荐语
         * 非必填
         */
        @JsonProperty("recommend")
        private String recommend;
        /**
         * 标题
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 开启评论（1-开启，0-关闭）
         * 非必填
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 只有粉丝能评论（1-开启，0-关闭）
         * 非必填
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;

        public List<Integer> getMediaIds() {
            return mediaIds;
        }

        public void setMediaIds(List<Integer> mediaIds) {
            this.mediaIds = mediaIds;
        }

        public String getRecommend() {
            return recommend;
        }

        public void setRecommend(String recommend) {
            this.recommend = recommend;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getNeedOpenComment() {
            return needOpenComment;
        }

        public void setNeedOpenComment(Integer needOpenComment) {
            this.needOpenComment = needOpenComment;
        }

        public Integer getOnlyFansCanComment() {
            return onlyFansCanComment;
        }

        public void setOnlyFansCanComment(Integer onlyFansCanComment) {
            this.onlyFansCanComment = onlyFansCanComment;
        }
    }

    class WeChatMassSendReqMpvideo {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 标题
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 描述
         * 非必填
         */
        @JsonProperty("description")
        private String description;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    class WeChatMassSendReqWxcard {
        /**
         * 卡券 ID
         * 非必填
         */
        @JsonProperty("card_id")
        private String cardId;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }
    }

    class WeChatMassSendReq {
        /**
         * 填写图文消息的接收者，一串OpenID列表，OpenID最少2个，最多1
         * 0000个
         */
        @JsonProperty("touser")
        private List<String> touser;
        /**
         * 群发的消息类型，图文消息为mpnews，文本消息为text，语音为vo
         * ice，音乐为music，图片为image，视频为video，卡券为wxcard
         */
        @JsonProperty("msgtype")
        private String msgtype;
        /**
         * 图文消息被判定为转载时，是否继续群发。 1为继续群发（转载）
         * ，0为停止群发。 该参数默认为0。
         * 非必填
         */
        @JsonProperty("send_ignore_reprint")
        private Integer sendIgnoreReprint;
        /**
         * 图文消息
         * 非必填
         */
        @JsonProperty("mpnews")
        private WeChatMassSendReqMpnews mpnews;
        /**
         * 文本消息
         * 非必填
         */
        @JsonProperty("text")
        private WeChatMassSendReqText text;
        /**
         * 语音消息
         * 非必填
         */
        @JsonProperty("voice")
        private WeChatMassSendReqVoice voice;
        /**
         * 图片消息
         * 非必填
         */
        @JsonProperty("images")
        private WeChatMassSendReqImages images;
        /**
         * 视频消息
         * 非必填
         */
        @JsonProperty("mpvideo")
        private WeChatMassSendReqMpvideo mpvideo;
        /**
         * 卡券消息
         * 非必填
         */
        @JsonProperty("wxcard")
        private WeChatMassSendReqWxcard wxcard;
        /**
         * 开发者侧群发msgid，长度限制32字节，如不填，则后台默认以群
         * 发范围和群发内容的摘要值做为 clientmsgid
         * 非必填
         */
        @JsonProperty("clientmsgid")
        private String clientmsgid;

        public List<String> getTouser() {
            return touser;
        }

        public void setTouser(List<String> touser) {
            this.touser = touser;
        }

        public String getMsgtype() {
            return msgtype;
        }

        public void setMsgtype(String msgtype) {
            this.msgtype = msgtype;
        }

        public Integer getSendIgnoreReprint() {
            return sendIgnoreReprint;
        }

        public void setSendIgnoreReprint(Integer sendIgnoreReprint) {
            this.sendIgnoreReprint = sendIgnoreReprint;
        }

        public WeChatMassSendReqMpnews getMpnews() {
            return mpnews;
        }

        public void setMpnews(WeChatMassSendReqMpnews mpnews) {
            this.mpnews = mpnews;
        }

        public WeChatMassSendReqText getText() {
            return text;
        }

        public void setText(WeChatMassSendReqText text) {
            this.text = text;
        }

        public WeChatMassSendReqVoice getVoice() {
            return voice;
        }

        public void setVoice(WeChatMassSendReqVoice voice) {
            this.voice = voice;
        }

        public WeChatMassSendReqImages getImages() {
            return images;
        }

        public void setImages(WeChatMassSendReqImages images) {
            this.images = images;
        }

        public WeChatMassSendReqMpvideo getMpvideo() {
            return mpvideo;
        }

        public void setMpvideo(WeChatMassSendReqMpvideo mpvideo) {
            this.mpvideo = mpvideo;
        }

        public WeChatMassSendReqWxcard getWxcard() {
            return wxcard;
        }

        public void setWxcard(WeChatMassSendReqWxcard wxcard) {
            this.wxcard = wxcard;
        }

        public String getClientmsgid() {
            return clientmsgid;
        }

        public void setClientmsgid(String clientmsgid) {
            this.clientmsgid = clientmsgid;
        }
    }

    class WeChatMassSendResp extends WeChatBaseResp {
        /**
         * 媒体文件类型，分别有图片（image）、语音（voice）、视频（vi
         * deo）和缩略图（thumb），次数为news，即图文消息
         */
        @JsonProperty("type")
        private String type;
        /**
         * 消息发送任务的ID
         */
        @JsonProperty("msg_id")
        private Integer msgId;
        /**
         * 消息的数据ID，，该字段只有在群发图文消息时，才会出现。可以
         * 用于在图文分析数据接口中，获取到对应的图文消息的数据，是图
         * 文分析数据接口中的msgid字段中的前半部分，详见图文分析数据
         * 接口中的msgid字段的介绍。
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Integer getMsgId() {
            return msgId;
        }

        public void setMsgId(Integer msgId) {
            this.msgId = msgId;
        }

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }
    }

    class WeChatPreviewReqMpnews {
        /**
         * 用于群发的消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatPreviewReqText {
        /**
         * 发送文本消息时文本的内容
         * 非必填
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

    class WeChatPreviewReqVoice {
        /**
         * 用于群发的消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatPreviewReqMusic {
        /**
         * 用于群发的消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatPreviewReqImage {
        /**
         * 用于群发的消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatPreviewReqMpvideo {
        /**
         * 用于群发的消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatPreviewReqWxcardCardExt {
        /**
         * 卡券code
         * 非必填
         */
        @JsonProperty("code")
        private String code;
        /**
         * 用户openid
         * 非必填
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 时间戳
         * 非必填
         */
        @JsonProperty("timestamp")
        private String timestamp;
        /**
         * 签名
         * 非必填
         */
        @JsonProperty("signature")
        private String signature;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(String timestamp) {
            this.timestamp = timestamp;
        }

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }
    }

    class WeChatPreviewReqWxcard {
        /**
         * 卡券ID
         * 非必填
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 卡券属性
         * 非必填
         */
        @JsonProperty("card_ext")
        private WeChatPreviewReqWxcardCardExt cardExt;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public WeChatPreviewReqWxcardCardExt getCardExt() {
            return cardExt;
        }

        public void setCardExt(WeChatPreviewReqWxcardCardExt cardExt) {
            this.cardExt = cardExt;
        }
    }

    class WeChatPreviewReq {
        /**
         * 接收消息用户对应该公众号的openid（touser、towxname二选一）
         * 非必填
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 接收消息用户微信号，实现对微信号的预览（touser、towxname二
         * 选一）
         * 非必填
         */
        @JsonProperty("towxname")
        private String towxname;
        /**
         * 群发的消息类型，文章为mpnews，文本消息为text，语音为voice
         * ，音乐为music，贴图为image，视频为mpvideo，卡券为wxcard
         */
        @JsonProperty("msgtype")
        private String msgtype;
        /**
         * 文章
         * 非必填
         */
        @JsonProperty("mpnews")
        private WeChatPreviewReqMpnews mpnews;
        /**
         * 文本消息
         * 非必填
         */
        @JsonProperty("text")
        private WeChatPreviewReqText text;
        /**
         * 语音消息
         * 非必填
         */
        @JsonProperty("voice")
        private WeChatPreviewReqVoice voice;
        /**
         * 音乐消息
         * 非必填
         */
        @JsonProperty("music")
        private WeChatPreviewReqMusic music;
        /**
         * 贴图消息
         * 非必填
         */
        @JsonProperty("image")
        private WeChatPreviewReqImage image;
        /**
         * 视频消息
         * 非必填
         */
        @JsonProperty("mpvideo")
        private WeChatPreviewReqMpvideo mpvideo;
        /**
         * 卡券消息
         * 非必填
         */
        @JsonProperty("wxcard")
        private WeChatPreviewReqWxcard wxcard;

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public String getTowxname() {
            return towxname;
        }

        public void setTowxname(String towxname) {
            this.towxname = towxname;
        }

        public String getMsgtype() {
            return msgtype;
        }

        public void setMsgtype(String msgtype) {
            this.msgtype = msgtype;
        }

        public WeChatPreviewReqMpnews getMpnews() {
            return mpnews;
        }

        public void setMpnews(WeChatPreviewReqMpnews mpnews) {
            this.mpnews = mpnews;
        }

        public WeChatPreviewReqText getText() {
            return text;
        }

        public void setText(WeChatPreviewReqText text) {
            this.text = text;
        }

        public WeChatPreviewReqVoice getVoice() {
            return voice;
        }

        public void setVoice(WeChatPreviewReqVoice voice) {
            this.voice = voice;
        }

        public WeChatPreviewReqMusic getMusic() {
            return music;
        }

        public void setMusic(WeChatPreviewReqMusic music) {
            this.music = music;
        }

        public WeChatPreviewReqImage getImage() {
            return image;
        }

        public void setImage(WeChatPreviewReqImage image) {
            this.image = image;
        }

        public WeChatPreviewReqMpvideo getMpvideo() {
            return mpvideo;
        }

        public void setMpvideo(WeChatPreviewReqMpvideo mpvideo) {
            this.mpvideo = mpvideo;
        }

        public WeChatPreviewReqWxcard getWxcard() {
            return wxcard;
        }

        public void setWxcard(WeChatPreviewReqWxcard wxcard) {
            this.wxcard = wxcard;
        }
    }

    class WeChatPreviewResp extends WeChatBaseResp {
    }

    class WeChatSendAllReqFilter {
        /**
         * 用于设定是否向全部用户发送，值为true或false，选择true该消
         * 息群发给所有用户，选择false可根据tag_id发送给指定群组的用
         * 户
         * 非必填
         */
        @JsonProperty("is_to_all")
        private String isToAll;
        /**
         * 群发到的标签的tag_id，参见用户管理中用户分组接口，若is_to_
         * all值为true，可不填写tag_id
         * 非必填
         */
        @JsonProperty("tag_id")
        private String tagId;

        public String getIsToAll() {
            return isToAll;
        }

        public void setIsToAll(String isToAll) {
            this.isToAll = isToAll;
        }

        public String getTagId() {
            return tagId;
        }

        public void setTagId(String tagId) {
            this.tagId = tagId;
        }
    }

    class WeChatSendAllReqMpnews {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatSendAllReqText {
        /**
         * 文本内容
         * 非必填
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

    class WeChatSendAllReqVoice {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatSendAllReqImages {
        /**
         * 用于群发的图文消息的media_id列表
         * 非必填
         */
        @JsonProperty("media_ids")
        private List<Integer> mediaIds;
        /**
         * 推荐语
         * 非必填
         */
        @JsonProperty("recommend")
        private String recommend;
        /**
         * 标题
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 开启评论（1-开启，0-关闭）
         * 非必填
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 只有粉丝能评论（1-开启，0-关闭）
         * 非必填
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;

        public List<Integer> getMediaIds() {
            return mediaIds;
        }

        public void setMediaIds(List<Integer> mediaIds) {
            this.mediaIds = mediaIds;
        }

        public String getRecommend() {
            return recommend;
        }

        public void setRecommend(String recommend) {
            this.recommend = recommend;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getNeedOpenComment() {
            return needOpenComment;
        }

        public void setNeedOpenComment(Integer needOpenComment) {
            this.needOpenComment = needOpenComment;
        }

        public Integer getOnlyFansCanComment() {
            return onlyFansCanComment;
        }

        public void setOnlyFansCanComment(Integer onlyFansCanComment) {
            this.onlyFansCanComment = onlyFansCanComment;
        }
    }

    class WeChatSendAllReqMpvideo {
        /**
         * 用于群发的图文消息的media_id
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatSendAllReqWxcard {
        /**
         * 卡券 ID
         * 非必填
         */
        @JsonProperty("card_id")
        private String cardId;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }
    }

    class WeChatSendAllReq {
        /**
         * 用于设定图文消息的接收者
         */
        @JsonProperty("filter")
        private WeChatSendAllReqFilter filter;
        /**
         * 群发的消息类型，图文消息为mpnews，文本消息为text，语音为vo
         * ice，音乐为music，图片为image，视频为mpvideo，卡券为wxcard
         */
        @JsonProperty("msgtype")
        private String msgtype;
        /**
         * 图文消息
         * 非必填
         */
        @JsonProperty("mpnews")
        private WeChatSendAllReqMpnews mpnews;
        /**
         * 文本消息
         * 非必填
         */
        @JsonProperty("text")
        private WeChatSendAllReqText text;
        /**
         * 语音消息
         * 非必填
         */
        @JsonProperty("voice")
        private WeChatSendAllReqVoice voice;
        /**
         * 图片消息
         * 非必填
         */
        @JsonProperty("images")
        private WeChatSendAllReqImages images;
        /**
         * 视频消息
         * 非必填
         */
        @JsonProperty("mpvideo")
        private WeChatSendAllReqMpvideo mpvideo;
        /**
         * 卡券消息
         * 非必填
         */
        @JsonProperty("wxcard")
        private WeChatSendAllReqWxcard wxcard;
        /**
         * 开发者侧群发msgid，长度限制32字节，如不填，则后台默认以群
         * 发范围和群发内容的摘要值做为 clientmsgid
         * 非必填
         */
        @JsonProperty("clientmsgid")
        private String clientmsgid;

        public WeChatSendAllReqFilter getFilter() {
            return filter;
        }

        public void setFilter(WeChatSendAllReqFilter filter) {
            this.filter = filter;
        }

        public String getMsgtype() {
            return msgtype;
        }

        public void setMsgtype(String msgtype) {
            this.msgtype = msgtype;
        }

        public WeChatSendAllReqMpnews getMpnews() {
            return mpnews;
        }

        public void setMpnews(WeChatSendAllReqMpnews mpnews) {
            this.mpnews = mpnews;
        }

        public WeChatSendAllReqText getText() {
            return text;
        }

        public void setText(WeChatSendAllReqText text) {
            this.text = text;
        }

        public WeChatSendAllReqVoice getVoice() {
            return voice;
        }

        public void setVoice(WeChatSendAllReqVoice voice) {
            this.voice = voice;
        }

        public WeChatSendAllReqImages getImages() {
            return images;
        }

        public void setImages(WeChatSendAllReqImages images) {
            this.images = images;
        }

        public WeChatSendAllReqMpvideo getMpvideo() {
            return mpvideo;
        }

        public void setMpvideo(WeChatSendAllReqMpvideo mpvideo) {
            this.mpvideo = mpvideo;
        }

        public WeChatSendAllReqWxcard getWxcard() {
            return wxcard;
        }

        public void setWxcard(WeChatSendAllReqWxcard wxcard) {
            this.wxcard = wxcard;
        }

        public String getClientmsgid() {
            return clientmsgid;
        }

        public void setClientmsgid(String clientmsgid) {
            this.clientmsgid = clientmsgid;
        }
    }

    class WeChatSendAllResp extends WeChatBaseResp {
        /**
         * 媒体文件类型，分别有图片（image）、语音（voice）、视频（vi
         * deo）和缩略图（thumb），次数为news，即图文消息
         */
        @JsonProperty("type")
        private String type;
        /**
         * 消息发送任务的ID
         */
        @JsonProperty("msg_id")
        private Integer msgId;
        /**
         * 消息的数据ID，，该字段只有在群发图文消息时，才会出现。可以
         * 用于在图文分析数据接口中，获取到对应的图文消息的数据，是图
         * 文分析数据接口中的msgid字段中的前半部分，详见图文分析数据
         * 接口中的msgid字段的介绍。
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Integer getMsgId() {
            return msgId;
        }

        public void setMsgId(Integer msgId) {
            this.msgId = msgId;
        }

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }
    }

    class WeChatSetSpeedReq {
        /**
         * 群发速度的级别（0 为 80w/分钟、1 为 60w/分钟、2 为 45w/分
         * 钟、3 为 30w/分钟、4 为 10w/分钟）
         */
        @JsonProperty("speed")
        private Integer speed;

        public Integer getSpeed() {
            return speed;
        }

        public void setSpeed(Integer speed) {
            this.speed = speed;
        }
    }

    class WeChatSetSpeedResp extends WeChatBaseResp {
    }

    class WeChatUploadnewsmsgReqArticles {
        /**
         * 图文消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 图文消息的作者
         * 非必填
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息缩略图的media_id，可以在素材管理-新增临时素材中获
         * 得
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 图文消息页面的内容，支持HTML标签。具备微信支付权限的公众号
         * ，可以使用a标签，其他公众号不能使用。
         */
        @JsonProperty("content")
        private String content;
        /**
         * 在图文消息页面点击“阅读原文”后的页面，受安全限制，如需跳
         * 转Appstore，可以使用itun.es或appsto.re的短链服务，并在短链
         * 后增加 #wechat_redirect 后缀。
         * 非必填
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * 图文消息的描述，如本字段为空，则默认抓取正文前64个字
         * 非必填
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 是否显示封面，1为显示，0为不显示
         * 非必填
         */
        @JsonProperty("show_cover_pic")
        private Integer showCoverPic;
        /**
         * 是否打开评论，0不打开，1打开
         * 非必填
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 是否粉丝才可评论，0所有人可评论，1粉丝才可评论
         * 非必填
         */
        @JsonProperty("only_fans_can_comment")
        private String onlyFansCanComment;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getContentSourceUrl() {
            return contentSourceUrl;
        }

        public void setContentSourceUrl(String contentSourceUrl) {
            this.contentSourceUrl = contentSourceUrl;
        }

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
        }

        public Integer getShowCoverPic() {
            return showCoverPic;
        }

        public void setShowCoverPic(Integer showCoverPic) {
            this.showCoverPic = showCoverPic;
        }

        public Integer getNeedOpenComment() {
            return needOpenComment;
        }

        public void setNeedOpenComment(Integer needOpenComment) {
            this.needOpenComment = needOpenComment;
        }

        public String getOnlyFansCanComment() {
            return onlyFansCanComment;
        }

        public void setOnlyFansCanComment(String onlyFansCanComment) {
            this.onlyFansCanComment = onlyFansCanComment;
        }
    }

    class WeChatUploadnewsmsgReq {
        /**
         * 图文消息，一个图文消息支持1到8条图文
         */
        @JsonProperty("articles")
        private List<WeChatUploadnewsmsgReqArticles> articles;

        public List<WeChatUploadnewsmsgReqArticles> getArticles() {
            return articles;
        }

        public void setArticles(List<WeChatUploadnewsmsgReqArticles> articles) {
            this.articles = articles;
        }
    }

    class WeChatUploadnewsmsgResp extends WeChatBaseResp {
        /**
         * 媒体文件类型，图文消息（news）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 图文消息上传后获取的唯一标识
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 媒体文件上传时间
         */
        @JsonProperty("created_at")
        private String createdAt;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }
    }
}
