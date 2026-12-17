package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 客服消息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatKfMessageService {

    /**
     * 获取聊天记录
     * 接口英文名：getMsgList
     * 本接口用于获取客服聊天记录。 返回的聊天记录中，对于图片、语音、视频，分别展示成文本格式的[image]、[voice]、[video]。对于较可能包含重要信息的图片消息，后续将提供图片拉取URL 1
     * .查询时间段不能超过24小时 2.每次最多获取10000条记录
     */
    @POST("customservice/msgrecord/getmsglist")
    WeChatGetMsgListResp getMsgList();

    /**
     * 客服输入状态
     * 接口英文名：typing
     * 本接口用于设置客服输入状态。 小程序使用时，详见 [客服消息输入状态](/miniprogram/dev/framework/open-ability/customer-message/typing.md)。
     */
    @POST("cgi-bin/message/custom/typing")
    WeChatTypingResp typing(
            @Body WeChatTypingReq req);

    /**
     * 发送客服消息
     * 接口英文名：sendCustomMessage
     * 本接口用于发送多种类型的客服消息，主要应用在有人工消息处理环节的场景。 当用户和应用产生特定动作的交互时，微信将会把消息数据推送给开发者，开发者可以在一段时间内（目前为48小时）调用客服接口，通过POST一个JSON
     * 数据包来发送消息给普通用户。 目前允许的动作列表如下（公众平台会根据运营情况更新该列表，不同动作触发后，允许的客服接口 1. 用户发送信息 2.
     * 点击自定义菜单（仅有点击推事件、扫码推事件、扫码推事件且弹出“消息接收中”提示框这3种菜单类型是会触发客服接口的） 3. 关注公众号 4. 扫描二维码 各场景的客服消息下发规则： |场景 |下发额度 |额度有效期|
     * |---|---|--
     */
    @POST("cgi-bin/message/custom/send")
    WeChatSendCustomMessageResp sendCustomMessage(
            @Body WeChatSendCustomMessageReq req);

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

    class WeChatGetMsgListRespRecordlist {
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 操作码，2002（客服发送信息），2003（客服接收消息）
         */
        @JsonProperty("opercode")
        private Integer opercode;
        /**
         * 聊天记录
         */
        @JsonProperty("text")
        private String text;
        /**
         * 操作时间
         */
        @JsonProperty("time")
        private Integer time;
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号
         */
        @JsonProperty("worker")
        private String worker;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getOpercode() {
            return opercode;
        }

        public void setOpercode(Integer opercode) {
            this.opercode = opercode;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public Integer getTime() {
            return time;
        }

        public void setTime(Integer time) {
            this.time = time;
        }

        public String getWorker() {
            return worker;
        }

        public void setWorker(String worker) {
            this.worker = worker;
        }
    }

    class WeChatGetMsgListResp extends WeChatBaseResp {
        /**
         * 消息内容
         */
        @JsonProperty("recordlist")
        private List<WeChatGetMsgListRespRecordlist> recordlist;
        /**
         * 消息数量
         */
        @JsonProperty("number")
        private Integer number;
        /**
         * 消息id
         */
        @JsonProperty("msgid")
        private Integer msgid;

        public List<WeChatGetMsgListRespRecordlist> getRecordlist() {
            return recordlist;
        }

        public void setRecordlist(List<WeChatGetMsgListRespRecordlist> recordlist) {
            this.recordlist = recordlist;
        }

        public Integer getNumber() {
            return number;
        }

        public void setNumber(Integer number) {
            this.number = number;
        }

        public Integer getMsgid() {
            return msgid;
        }

        public void setMsgid(Integer msgid) {
            this.msgid = msgid;
        }
    }

    class WeChatTypingReq {
        /**
         * 用户的 OpenID
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 命令。Typing表示对用户下发"正在输入"状态 ；CancelTyping表
         * 示取消对用户的"正在输入"状态
         */
        @JsonProperty("command")
        private String command;
        /**
         * 子商户 ID，普通账号无需填写
         * 非必填
         */
        @JsonProperty("businessid")
        private String businessid;

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public String getCommand() {
            return command;
        }

        public void setCommand(String command) {
            this.command = command;
        }

        public String getBusinessid() {
            return businessid;
        }

        public void setBusinessid(String businessid) {
            this.businessid = businessid;
        }
    }

    class WeChatTypingResp extends WeChatBaseResp {
    }

    class WeChatSendCustomMessageReqText {
        /**
         * 文本内容，支持插入跳小程序的文字链， 例如「文本内容点击跳
         * 小程序」 说明： 1.data-miniprogram-appid 项，填写小程序app
         * id，则表示该链接跳小程序； 2.data-miniprogram-path项，填写
         * 小程序路径，路径与app.json中保持一致，可带参数； 3.对于不
         * 支持data-miniprogram-appid 项的客户端版本，如果有herf项，
         * 则仍然保持跳href中的网页链接； 4.data-miniprogram-appid对
         * 应的小程序必须与公众号有绑定关系。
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

    class WeChatSendCustomMessageReqImage {
        /**
         * 媒体ID，通过素材上传接口获得。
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

    class WeChatSendCustomMessageReqVoice {
        /**
         * 媒体ID，通过素材上传接口获得。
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

    class WeChatSendCustomMessageReqVideo {
        /**
         * 媒体ID，通过素材上传接口获得。
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 缩略图媒体ID，通过素材上传接口获得。
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 视频标题
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 视频描述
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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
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

    class WeChatSendCustomMessageReqMusic {
        /**
         * 音乐标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 音乐描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 音乐链接
         */
        @JsonProperty("musicurl")
        private String musicurl;
        /**
         * 高质量音乐链接
         * 非必填
         */
        @JsonProperty("hqmusicurl")
        private String hqmusicurl;
        /**
         * 缩略图媒体ID
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;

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

        public String getMusicurl() {
            return musicurl;
        }

        public void setMusicurl(String musicurl) {
            this.musicurl = musicurl;
        }

        public String getHqmusicurl() {
            return hqmusicurl;
        }

        public void setHqmusicurl(String hqmusicurl) {
            this.hqmusicurl = hqmusicurl;
        }

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
        }
    }

    class WeChatSendCustomMessageReqNewsArticles {
        /**
         * 消息标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 消息描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 封面图片url
         */
        @JsonProperty("picurl")
        private String picurl;
        /**
         * 跳转url
         */
        @JsonProperty("url")
        private String url;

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

        public String getPicurl() {
            return picurl;
        }

        public void setPicurl(String picurl) {
            this.picurl = picurl;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatSendCustomMessageReqNews {
        /**
         * 图文消息条数限制在1条以内
         */
        @JsonProperty("articles")
        private List<WeChatSendCustomMessageReqNewsArticles> articles;

        public List<WeChatSendCustomMessageReqNewsArticles> getArticles() {
            return articles;
        }

        public void setArticles(List<WeChatSendCustomMessageReqNewsArticles> articles) {
            this.articles = articles;
        }
    }

    class WeChatSendCustomMessageReqMpnews {
        /**
         * 素材ID，通过素材上传接口获得。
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

    class WeChatSendCustomMessageReqMpnewsarticle {
        /**
         * 发布文章ID
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatSendCustomMessageReqMsgmenuList {
        /**
         * 菜单值
         */
        @JsonProperty("id")
        private String id;
        /**
         * 菜单项
         */
        @JsonProperty("content")
        private String content;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatSendCustomMessageReqMsgmenu {
        /**
         * 菜单描述
         * 非必填
         */
        @JsonProperty("head_content")
        private String headContent;
        /**
         * 菜单内容
         */
        @JsonProperty("list")
        private List<WeChatSendCustomMessageReqMsgmenuList> list;
        /**
         * 菜单结尾
         * 非必填
         */
        @JsonProperty("tail_content")
        private String tailContent;

        public String getHeadContent() {
            return headContent;
        }

        public void setHeadContent(String headContent) {
            this.headContent = headContent;
        }

        public List<WeChatSendCustomMessageReqMsgmenuList> getList() {
            return list;
        }

        public void setList(List<WeChatSendCustomMessageReqMsgmenuList> list) {
            this.list = list;
        }

        public String getTailContent() {
            return tailContent;
        }

        public void setTailContent(String tailContent) {
            this.tailContent = tailContent;
        }
    }

    class WeChatSendCustomMessageReqWxcard {
        /**
         * 卡券ID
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

    class WeChatSendCustomMessageReqMiniprogrampage {
        /**
         * 小程序卡片标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 小程序APPID
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，跟app.json对齐，支持参数，比如pages/inde
         * x/index?foo=bar
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 小程序消息卡片的封面， image 类型的 media_id，通过素材上传
         * 图片文件获得，建议大小为 520*416
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
        }
    }

    class WeChatSendCustomMessageReqCustomservice {
        /**
         * 客服账号
         */
        @JsonProperty("kf_account")
        private String kfAccount;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }
    }

    class WeChatSendCustomMessageReqAimsgcontext {
        /**
         * 消息下方增加灰色 wording “内容由第三方AI生成” 0 不增加 1
         * 增加
         * 非必填
         */
        @JsonProperty("is_ai_msg")
        private Integer isAiMsg;

        public Integer getIsAiMsg() {
            return isAiMsg;
        }

        public void setIsAiMsg(Integer isAiMsg) {
            this.isAiMsg = isAiMsg;
        }
    }

    class WeChatSendCustomMessageReq {
        /**
         * 用户的 OpenID
         */
        @JsonProperty("touser")
        private String touser;
        /**
         * 消息类型。text表示文本消息；image表示图片消息；link表示图
         * 文链接；miniprogrampage表示小程序卡片。
         */
        @JsonProperty("msgtype")
        private String msgtype;
        /**
         * 文本消息，msgtype="text" 时必填
         * 非必填
         */
        @JsonProperty("text")
        private WeChatSendCustomMessageReqText text;
        /**
         * 图片消息，msgtype="image" 时必填
         * 非必填
         */
        @JsonProperty("image")
        private WeChatSendCustomMessageReqImage image;
        /**
         * 语音消息，msgtype="voice" 时必填
         * 非必填
         */
        @JsonProperty("voice")
        private WeChatSendCustomMessageReqVoice voice;
        /**
         * 视频消息，msgtype="video" 时必填
         * 非必填
         */
        @JsonProperty("video")
        private WeChatSendCustomMessageReqVideo video;
        /**
         * 音乐消息，msgtype="music" 时必填
         * 非必填
         */
        @JsonProperty("music")
        private WeChatSendCustomMessageReqMusic music;
        /**
         * 图文消息（点击跳转到外链），msgtype="news" 时必填
         * 非必填
         */
        @JsonProperty("news")
        private WeChatSendCustomMessageReqNews news;
        /**
         * 图文消息（点击跳转到图文消息页面），msgtype="mpnews" 时必
         * 填，图文消息条数限制在1条以内，注意，如果图文数超过1，则将
         * 会返回错误码45008。（草稿灰度完成后，此类型不再支持）
         * 非必填
         */
        @JsonProperty("mpnews")
        private WeChatSendCustomMessageReqMpnews mpnews;
        /**
         * 图文消息（点击跳转到图文消息页面），msgtype="mpnewsarticle
         * " 时必填，使用通过 “发布” 系列接口得到的 article_id
         * 非必填
         */
        @JsonProperty("mpnewsarticle")
        private WeChatSendCustomMessageReqMpnewsarticle mpnewsarticle;
        /**
         * 菜单消息，msgtype="msgmenu" 时必填
         * 非必填
         */
        @JsonProperty("msgmenu")
        private WeChatSendCustomMessageReqMsgmenu msgmenu;
        /**
         * 卡券信息，msgtype="wxcard"时必填
         * 非必填
         */
        @JsonProperty("wxcard")
        private WeChatSendCustomMessageReqWxcard wxcard;
        /**
         * 小程序消息，msgtype="miniprogrampage"时必填
         * 非必填
         */
        @JsonProperty("miniprogrampage")
        private WeChatSendCustomMessageReqMiniprogrampage miniprogrampage;
        /**
         * 以某个客服账号来发消息
         * 非必填
         */
        @JsonProperty("customservice")
        private WeChatSendCustomMessageReqCustomservice customservice;
        /**
         * ai 消息上下文
         * 非必填
         */
        @JsonProperty("aimsgcontext")
        private WeChatSendCustomMessageReqAimsgcontext aimsgcontext;
        /**
         * 子商户ID，普通账号无需传
         * 非必填
         */
        @JsonProperty("businessid")
        private String businessid;

        public String getTouser() {
            return touser;
        }

        public void setTouser(String touser) {
            this.touser = touser;
        }

        public String getMsgtype() {
            return msgtype;
        }

        public void setMsgtype(String msgtype) {
            this.msgtype = msgtype;
        }

        public WeChatSendCustomMessageReqText getText() {
            return text;
        }

        public void setText(WeChatSendCustomMessageReqText text) {
            this.text = text;
        }

        public WeChatSendCustomMessageReqImage getImage() {
            return image;
        }

        public void setImage(WeChatSendCustomMessageReqImage image) {
            this.image = image;
        }

        public WeChatSendCustomMessageReqVoice getVoice() {
            return voice;
        }

        public void setVoice(WeChatSendCustomMessageReqVoice voice) {
            this.voice = voice;
        }

        public WeChatSendCustomMessageReqVideo getVideo() {
            return video;
        }

        public void setVideo(WeChatSendCustomMessageReqVideo video) {
            this.video = video;
        }

        public WeChatSendCustomMessageReqMusic getMusic() {
            return music;
        }

        public void setMusic(WeChatSendCustomMessageReqMusic music) {
            this.music = music;
        }

        public WeChatSendCustomMessageReqNews getNews() {
            return news;
        }

        public void setNews(WeChatSendCustomMessageReqNews news) {
            this.news = news;
        }

        public WeChatSendCustomMessageReqMpnews getMpnews() {
            return mpnews;
        }

        public void setMpnews(WeChatSendCustomMessageReqMpnews mpnews) {
            this.mpnews = mpnews;
        }

        public WeChatSendCustomMessageReqMpnewsarticle getMpnewsarticle() {
            return mpnewsarticle;
        }

        public void setMpnewsarticle(WeChatSendCustomMessageReqMpnewsarticle mpnewsarticle) {
            this.mpnewsarticle = mpnewsarticle;
        }

        public WeChatSendCustomMessageReqMsgmenu getMsgmenu() {
            return msgmenu;
        }

        public void setMsgmenu(WeChatSendCustomMessageReqMsgmenu msgmenu) {
            this.msgmenu = msgmenu;
        }

        public WeChatSendCustomMessageReqWxcard getWxcard() {
            return wxcard;
        }

        public void setWxcard(WeChatSendCustomMessageReqWxcard wxcard) {
            this.wxcard = wxcard;
        }

        public WeChatSendCustomMessageReqMiniprogrampage getMiniprogrampage() {
            return miniprogrampage;
        }

        public void setMiniprogrampage(WeChatSendCustomMessageReqMiniprogrampage miniprogrampage) {
            this.miniprogrampage = miniprogrampage;
        }

        public WeChatSendCustomMessageReqCustomservice getCustomservice() {
            return customservice;
        }

        public void setCustomservice(WeChatSendCustomMessageReqCustomservice customservice) {
            this.customservice = customservice;
        }

        public WeChatSendCustomMessageReqAimsgcontext getAimsgcontext() {
            return aimsgcontext;
        }

        public void setAimsgcontext(WeChatSendCustomMessageReqAimsgcontext aimsgcontext) {
            this.aimsgcontext = aimsgcontext;
        }

        public String getBusinessid() {
            return businessid;
        }

        public void setBusinessid(String businessid) {
            this.businessid = businessid;
        }
    }

    class WeChatSendCustomMessageResp extends WeChatBaseResp {
    }
}
