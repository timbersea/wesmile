package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.GET;

import java.util.List;

/**
 * 公众号服务平台 - 自动回复接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAutoReplyService {

    /**
     * 获取自动回复规则
     * 接口英文名：getCurrentAutoreplyInfo
     * 获取公众号当前使用的自动回复规则，包括关注后自动回复、消息自动回复、关键词自动回复 1. 第三方平台开发者可以通过本接口，在旗下公众号将业务授权给你后，立即通过本接口检测公众号的自动回复配置。 2.
     * 本接口仅能获取公众号在公众平台官网的自动回复功能中设置的自动回复规则，若公众号自行开发实现自动回复，或通过第三方平台开发者来实现，则无法获取。 3. 认证/未认证的服务号/订阅号，以及接口测试号，均拥有该接口权限。 4.
     * 从第三方平台的公众号登录授权机制上来说，该接口从属于消息与菜单权限集。 5. 本接口中返回的图片/语音/视频为临时素材（临时素材每次获取都不同，3天内有效，通过素材管理-获取临时
     */
    @GET("cgi-bin/get_current_autoreply_info")
    WeChatGetCurrentAutoreplyInfoResp getCurrentAutoreplyInfo();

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

    class WeChatGetCurrentAutoreplyInfoRespAddFriendAutoreplyInfo {
        /**
         * 自动回复的类型。关注后自动回复和消息自动回复的类型仅支持文
         * 本（text）、图片（img）、语音（voice）、视频（video），关
         * 键词自动回复则还多了图文消息（news）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 对于文本类型，content是文本内容，对于图文、图片、语音、视
         * 频类型，content是mediaID
         */
        @JsonProperty("content")
        private String content;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespMessageDefaultAutoreplyInfo {
        /**
         * 自动回复的类型。关注后自动回复和消息自动回复的类型仅支持文
         * 本（text）、图片（img）、语音（voice）、视频（video），关
         * 键词自动回复则还多了图文消息（news）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 对于文本类型，content是文本内容，对于图文、图片、语音、视
         * 频类型，content是mediaID
         */
        @JsonProperty("content")
        private String content;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListKeywordListInfo {
        /**
         * 自动回复的类型。关注后自动回复和消息自动回复的类型仅支持文
         * 本（text）、图片（img）、语音（voice）、视频（video）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 对于文本类型，content是文本内容，对于图文、图片、语音、视
         * 频类型，content是mediaID
         */
        @JsonProperty("content")
        private String content;
        /**
         * 匹配模式，contain代表消息中含有该关键词即可，equal表示消息
         * 内容必须和关键词严格相同
         */
        @JsonProperty("match_mode")
        private String matchMode;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getMatchMode() {
            return matchMode;
        }

        public void setMatchMode(String matchMode) {
            this.matchMode = matchMode;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfoList {
        /**
         * 图文消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 摘要
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 作者
         */
        @JsonProperty("author")
        private String author;
        /**
         * 是否显示封面，0为不显示，1为显示
         */
        @JsonProperty("show_cover")
        private Integer showCover;
        /**
         * 封面图片的URL
         */
        @JsonProperty("cover_url")
        private String coverUrl;
        /**
         * 正文的URL
         */
        @JsonProperty("content_url")
        private String contentUrl;
        /**
         * 原文的URL，若置空则无查看原文入口
         */
        @JsonProperty("source_url")
        private String sourceUrl;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public Integer getShowCover() {
            return showCover;
        }

        public void setShowCover(Integer showCover) {
            this.showCover = showCover;
        }

        public String getCoverUrl() {
            return coverUrl;
        }

        public void setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
        }

        public String getContentUrl() {
            return contentUrl;
        }

        public void setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
        }

        public String getSourceUrl() {
            return sourceUrl;
        }

        public void setSourceUrl(String sourceUrl) {
            this.sourceUrl = sourceUrl;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfo {
        /**
         * 图文消息列表
         */
        @JsonProperty("list")
        private List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfoList> list;

        public List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfoList> getList() {
            return list;
        }

        public void setList(List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfoList> list) {
            this.list = list;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfo {
        /**
         * 自动回复的类型。关注后自动回复和消息自动回复的类型仅支持文
         * 本（text）、图片（img）、语音（voice）、视频（video），关
         * 键词自动回复则还多了图文消息（news）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 对于文本类型，content是文本内容，对于图文、图片、语音、视
         * 频类型，content是mediaID
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的信息
         */
        @JsonProperty("news_info")
        private WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfo newsInfo;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfo getNewsInfo() {
            return newsInfo;
        }

        public void setNewsInfo(WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfoNewsInfo newsInfo) {
            this.newsInfo = newsInfo;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoList {
        /**
         * 规则名称
         */
        @JsonProperty("rule_name")
        private String ruleName;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 回复模式，reply_all代表全部回复，random_one代表随机回复其
         * 中一条
         */
        @JsonProperty("reply_mode")
        private String replyMode;
        /**
         * 匹配的关键词列表
         */
        @JsonProperty("keyword_list_info")
        private List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListKeywordListInfo> keywordListInfo;
        /**
         * 回复列表
         */
        @JsonProperty("reply_list_info")
        private List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfo> replyListInfo;

        public String getRuleName() {
            return ruleName;
        }

        public void setRuleName(String ruleName) {
            this.ruleName = ruleName;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getReplyMode() {
            return replyMode;
        }

        public void setReplyMode(String replyMode) {
            this.replyMode = replyMode;
        }

        public List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListKeywordListInfo> getKeywordListInfo() {
            return keywordListInfo;
        }

        public void setKeywordListInfo(List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListKeywordListInfo> keywordListInfo) {
            this.keywordListInfo = keywordListInfo;
        }

        public List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfo> getReplyListInfo() {
            return replyListInfo;
        }

        public void setReplyListInfo(List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoListReplyListInfo> replyListInfo) {
            this.replyListInfo = replyListInfo;
        }
    }

    class WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfo {
        /**
         * 自动回复列表
         */
        @JsonProperty("list")
        private List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoList> list;

        public List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoList> getList() {
            return list;
        }

        public void setList(List<WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfoList> list) {
            this.list = list;
        }
    }

    class WeChatGetCurrentAutoreplyInfoResp extends WeChatBaseResp {
        /**
         * 关注后自动回复是否开启(0-未开启 1-开启)
         */
        @JsonProperty("is_add_friend_reply_open")
        private Integer isAddFriendReplyOpen;
        /**
         * 消息自动回复是否开启(0-未开启 1-开启)
         */
        @JsonProperty("is_autoreply_open")
        private Integer isAutoreplyOpen;
        /**
         * 关注后自动回复的信息
         */
        @JsonProperty("add_friend_autoreply_info")
        private WeChatGetCurrentAutoreplyInfoRespAddFriendAutoreplyInfo addFriendAutoreplyInfo;
        /**
         * 消息自动回复的信息
         */
        @JsonProperty("message_default_autoreply_info")
        private WeChatGetCurrentAutoreplyInfoRespMessageDefaultAutoreplyInfo messageDefaultAutoreplyInfo;
        /**
         * 关键词自动回复的信息
         */
        @JsonProperty("keyword_autoreply_info")
        private WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfo keywordAutoreplyInfo;

        public Integer getIsAddFriendReplyOpen() {
            return isAddFriendReplyOpen;
        }

        public void setIsAddFriendReplyOpen(Integer isAddFriendReplyOpen) {
            this.isAddFriendReplyOpen = isAddFriendReplyOpen;
        }

        public Integer getIsAutoreplyOpen() {
            return isAutoreplyOpen;
        }

        public void setIsAutoreplyOpen(Integer isAutoreplyOpen) {
            this.isAutoreplyOpen = isAutoreplyOpen;
        }

        public WeChatGetCurrentAutoreplyInfoRespAddFriendAutoreplyInfo getAddFriendAutoreplyInfo() {
            return addFriendAutoreplyInfo;
        }

        public void setAddFriendAutoreplyInfo(WeChatGetCurrentAutoreplyInfoRespAddFriendAutoreplyInfo addFriendAutoreplyInfo) {
            this.addFriendAutoreplyInfo = addFriendAutoreplyInfo;
        }

        public WeChatGetCurrentAutoreplyInfoRespMessageDefaultAutoreplyInfo getMessageDefaultAutoreplyInfo() {
            return messageDefaultAutoreplyInfo;
        }

        public void setMessageDefaultAutoreplyInfo(WeChatGetCurrentAutoreplyInfoRespMessageDefaultAutoreplyInfo messageDefaultAutoreplyInfo) {
            this.messageDefaultAutoreplyInfo = messageDefaultAutoreplyInfo;
        }

        public WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfo getKeywordAutoreplyInfo() {
            return keywordAutoreplyInfo;
        }

        public void setKeywordAutoreplyInfo(WeChatGetCurrentAutoreplyInfoRespKeywordAutoreplyInfo keywordAutoreplyInfo) {
            this.keywordAutoreplyInfo = keywordAutoreplyInfo;
        }
    }
}
