package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 自定义菜单接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMenuService {

    /**
     * 创建自定义菜单
     * 接口英文名：createCustomMenu
     * 该接口用于创建公众号/服务号的自定义菜单。
     */
    @POST("cgi-bin/menu/create")
    WeChatCreateCustomMenuResp createCustomMenu(
            @Body WeChatCreateCustomMenuReq req);

    /**
     * 查询自定义菜单信息
     * 接口英文名：getCurrentSelfmenuInfo
     * 本接口提供公众号当前使用的自定义菜单的配置，如果公众号是通过API调用设置的菜单，则返回菜单的开发配置，而如果公众号是在公众平台官网通过网站功能发布菜单，则本接口返回运营者设置的菜单配置。
     */
    @GET("cgi-bin/get_current_selfmenu_info")
    WeChatGetCurrentSelfmenuInfoResp getCurrentSelfmenuInfo();

    /**
     * 获取自定义菜单配置
     * 接口英文名：getMenu
     * 使用接口创建自定义菜单后，开发者还可使用接口查询自定义菜单的结构。
     */
    @GET("cgi-bin/menu/get")
    WeChatGetMenuResp getMenu();

    /**
     * 删除自定义菜单
     * 接口英文名：deleteMenu
     * 删除当前使用的自定义菜单。注意：调用此接口会删除默认菜单及全部个性化菜单。
     */
    @GET("cgi-bin/menu/delete")
    WeChatDeleteMenuResp deleteMenu();

    /**
     * 创建个性化菜单
     * 接口英文名：addConditionalMenu
     * 为了帮助公众号实现灵活的业务运营，微信公众平台新增了个性化菜单接口，开发者可以通过该接口，让公众号的不同用户群体看到不一样的自定义菜单。 开发者可以通过以下条件来设置用户看到的菜单：
     */
    @POST("cgi-bin/menu/addconditional")
    WeChatAddConditionalMenuResp addConditionalMenu(
            @Body WeChatAddConditionalMenuReq req);

    /**
     * 删除个性化菜单
     * 接口英文名：deleteConditionalMenu
     * 删除指定个性化菜单
     */
    @POST("cgi-bin/menu/delconditional")
    WeChatDeleteConditionalMenuResp deleteConditionalMenu(
            @Body WeChatDeleteConditionalMenuReq req);

    /**
     * 测试个性化菜单匹配结果
     * 接口英文名：tryMatchMenu
     * 测试用户看到的菜单配置
     */
    @POST("cgi-bin/menu/trymatch")
    WeChatTryMatchMenuResp tryMatchMenu(
            @Body WeChatTryMatchMenuReq req);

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

    class WeChatCreateCustomMenuReqButtonSubButton {
        /**
         * 菜单的响应动作类型（同一级菜单的 type）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         * 非必填
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         * 非必填
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatCreateCustomMenuReqButton {
        /**
         * 菜单的响应动作类型（与 sub_button 互斥）
         * 非必填
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证的账号可配置），miniprogram类型必填；
         * 且注意 appid 是小写的
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         * 非必填
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         * 非必填
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 二级菜单结构体数组
         * 非必填
         */
        @JsonProperty("sub_button")
        private List<WeChatCreateCustomMenuReqButtonSubButton> subButton;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public List<WeChatCreateCustomMenuReqButtonSubButton> getSubButton() {
            return subButton;
        }

        public void setSubButton(List<WeChatCreateCustomMenuReqButtonSubButton> subButton) {
            this.subButton = subButton;
        }
    }

    class WeChatCreateCustomMenuReq {
        /**
         * 一级菜单结构体数组
         */
        @JsonProperty("button")
        private List<WeChatCreateCustomMenuReqButton> button;

        public List<WeChatCreateCustomMenuReqButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatCreateCustomMenuReqButton> button) {
            this.button = button;
        }
    }

    class WeChatCreateCustomMenuResp extends WeChatBaseResp {
    }

    class WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfoList {
        /**
         * 标题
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

    class WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfo {
        /**
         * 图文消息列表
         */
        @JsonProperty("list")
        private List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfoList> list;

        public List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfoList> getList() {
            return list;
        }

        public void setList(List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfoList> list) {
            this.list = list;
        }
    }

    class WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButton {
        /**
         * 菜单的类型，具体参考新增 API 的描述
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 对于不同的菜单类型，value的值意义不同。官网上设置的自定义
         * 菜单： Text:保存文字到value； Img、voice：保存mediaID到val
         * ue； Video：保存视频下载链接到value； News：保存图文消息到
         * news_info，同时保存mediaID到value； View：保存链接到url。
         * 使用API设置的自定义菜单： click、scancode_push、scancode_w
         * aitmsg、pic_sysphoto、pic_photo_or_album、 pic_weixin、loc
         * ation_select：保存值到key；view：保存链接到url
         */
        @JsonProperty("value")
        private String value;
        /**
         * 对于不同的菜单类型，value的值意义不同。官网上设置的自定义
         * 菜单： Text:保存文字到value； Img、voice：保存mediaID到val
         * ue； Video：保存视频下载链接到value； News：保存图文消息到
         * news_info，同时保存mediaID到value； View：保存链接到url。
         * 使用API设置的自定义菜单： click、scancode_push、scancode_w
         * aitmsg、pic_sysphoto、pic_photo_or_album、 pic_weixin、loc
         * ation_select：保存值到key；view：保存链接到url
         */
        @JsonProperty("url")
        private String url;
        /**
         * 对于不同的菜单类型，value的值意义不同。官网上设置的自定义
         * 菜单： Text:保存文字到value； Img、voice：保存mediaID到val
         * ue； Video：保存视频下载链接到value； News：保存图文消息到
         * news_info，同时保存mediaID到value； View：保存链接到url。
         * 使用API设置的自定义菜单： click、scancode_push、scancode_w
         * aitmsg、pic_sysphoto、pic_photo_or_album、 pic_weixin、loc
         * ation_select：保存值到key；view：保存链接到url
         */
        @JsonProperty("key")
        private String key;
        /**
         * 图文消息的信息
         */
        @JsonProperty("news_info")
        private WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfo newsInfo;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfo getNewsInfo() {
            return newsInfo;
        }

        public void setNewsInfo(WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButtonNewsInfo newsInfo) {
            this.newsInfo = newsInfo;
        }
    }

    class WeChatGetCurrentSelfmenuInfoRespSelfmenuInfo {
        /**
         * 菜单按钮
         */
        @JsonProperty("button")
        private List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButton> button;

        public List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatGetCurrentSelfmenuInfoRespSelfmenuInfoButton> button) {
            this.button = button;
        }
    }

    class WeChatGetCurrentSelfmenuInfoResp extends WeChatBaseResp {
        /**
         * 菜单是否开启，0代表未开启，1代表开启
         */
        @JsonProperty("is_menu_open")
        private Integer isMenuOpen;
        /**
         * 菜单信息
         */
        @JsonProperty("selfmenu_info")
        private WeChatGetCurrentSelfmenuInfoRespSelfmenuInfo selfmenuInfo;

        public Integer getIsMenuOpen() {
            return isMenuOpen;
        }

        public void setIsMenuOpen(Integer isMenuOpen) {
            this.isMenuOpen = isMenuOpen;
        }

        public WeChatGetCurrentSelfmenuInfoRespSelfmenuInfo getSelfmenuInfo() {
            return selfmenuInfo;
        }

        public void setSelfmenuInfo(WeChatGetCurrentSelfmenuInfoRespSelfmenuInfo selfmenuInfo) {
            this.selfmenuInfo = selfmenuInfo;
        }
    }

    class WeChatGetMenuRespMenuButtonSubButton {
        /**
         * 菜单的响应动作类型（同一级菜单的 type）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatGetMenuRespMenuButton {
        /**
         * 菜单的响应动作类型（与 sub_button 互斥）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 二级菜单结构体数组
         */
        @JsonProperty("sub_button")
        private List<WeChatGetMenuRespMenuButtonSubButton> subButton;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public List<WeChatGetMenuRespMenuButtonSubButton> getSubButton() {
            return subButton;
        }

        public void setSubButton(List<WeChatGetMenuRespMenuButtonSubButton> subButton) {
            this.subButton = subButton;
        }
    }

    class WeChatGetMenuRespMenu {
        /**
         * 一级菜单数组(1-3个)
         */
        @JsonProperty("button")
        private List<WeChatGetMenuRespMenuButton> button;

        public List<WeChatGetMenuRespMenuButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatGetMenuRespMenuButton> button) {
            this.button = button;
        }
    }

    class WeChatGetMenuRespConditionalmenuButtonSubButton {
        /**
         * 菜单的响应动作类型（同一级菜单的 type）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatGetMenuRespConditionalmenuButton {
        /**
         * 菜单的响应动作类型（与 sub_button 互斥）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 二级菜单结构体数组
         */
        @JsonProperty("sub_button")
        private List<WeChatGetMenuRespConditionalmenuButtonSubButton> subButton;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public List<WeChatGetMenuRespConditionalmenuButtonSubButton> getSubButton() {
            return subButton;
        }

        public void setSubButton(List<WeChatGetMenuRespConditionalmenuButtonSubButton> subButton) {
            this.subButton = subButton;
        }
    }

    class WeChatGetMenuRespConditionalmenuMatchrule {
        /**
         * 用户标签的id，可通过用户标签管理接口获取
         */
        @JsonProperty("tag_id")
        private String tagId;
        /**
         * 客户端版本，当前只具体到系统型号：IOS(1), Android(2),Other
         * s(3)，不填则不做匹配
         */
        @JsonProperty("client_platform_type")
        private String clientPlatformType;

        public String getTagId() {
            return tagId;
        }

        public void setTagId(String tagId) {
            this.tagId = tagId;
        }

        public String getClientPlatformType() {
            return clientPlatformType;
        }

        public void setClientPlatformType(String clientPlatformType) {
            this.clientPlatformType = clientPlatformType;
        }
    }

    class WeChatGetMenuRespConditionalmenu {
        /**
         * 一级菜单数组(1-3个)
         */
        @JsonProperty("button")
        private List<WeChatGetMenuRespConditionalmenuButton> button;
        /**
         * 菜单匹配规则(至少一个非空字段)
         */
        @JsonProperty("matchrule")
        private WeChatGetMenuRespConditionalmenuMatchrule matchrule;

        public List<WeChatGetMenuRespConditionalmenuButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatGetMenuRespConditionalmenuButton> button) {
            this.button = button;
        }

        public WeChatGetMenuRespConditionalmenuMatchrule getMatchrule() {
            return matchrule;
        }

        public void setMatchrule(WeChatGetMenuRespConditionalmenuMatchrule matchrule) {
            this.matchrule = matchrule;
        }
    }

    class WeChatGetMenuResp extends WeChatBaseResp {
        /**
         * 默认菜单信息
         */
        @JsonProperty("menu")
        private WeChatGetMenuRespMenu menu;
        /**
         * 个性化菜单列表
         */
        @JsonProperty("conditionalmenu")
        private List<WeChatGetMenuRespConditionalmenu> conditionalmenu;

        public WeChatGetMenuRespMenu getMenu() {
            return menu;
        }

        public void setMenu(WeChatGetMenuRespMenu menu) {
            this.menu = menu;
        }

        public List<WeChatGetMenuRespConditionalmenu> getConditionalmenu() {
            return conditionalmenu;
        }

        public void setConditionalmenu(List<WeChatGetMenuRespConditionalmenu> conditionalmenu) {
            this.conditionalmenu = conditionalmenu;
        }
    }

    class WeChatDeleteMenuResp extends WeChatBaseResp {
    }

    class WeChatAddConditionalMenuReqButtonSubButton {
        /**
         * 菜单的响应动作类型（同一级菜单的 type）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         * 非必填
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         * 非必填
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatAddConditionalMenuReqButton {
        /**
         * 菜单的响应动作类型（与 sub_button 互斥）
         * 非必填
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         * 非必填
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         * 非必填
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         * 非必填
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 二级菜单结构体数组
         * 非必填
         */
        @JsonProperty("sub_button")
        private List<WeChatAddConditionalMenuReqButtonSubButton> subButton;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public List<WeChatAddConditionalMenuReqButtonSubButton> getSubButton() {
            return subButton;
        }

        public void setSubButton(List<WeChatAddConditionalMenuReqButtonSubButton> subButton) {
            this.subButton = subButton;
        }
    }

    class WeChatAddConditionalMenuReqMatchrule {
        /**
         * 用户标签的id，可通过用户标签管理接口获取
         * 非必填
         */
        @JsonProperty("tag_id")
        private String tagId;
        /**
         * 客户端版本，当前只具体到系统型号：IOS(1), Android(2),Other
         * s(3)，不填则不做匹配
         * 非必填
         */
        @JsonProperty("client_platform_type")
        private String clientPlatformType;

        public String getTagId() {
            return tagId;
        }

        public void setTagId(String tagId) {
            this.tagId = tagId;
        }

        public String getClientPlatformType() {
            return clientPlatformType;
        }

        public void setClientPlatformType(String clientPlatformType) {
            this.clientPlatformType = clientPlatformType;
        }
    }

    class WeChatAddConditionalMenuReq {
        /**
         * 一级菜单数组(1-3个)
         */
        @JsonProperty("button")
        private List<WeChatAddConditionalMenuReqButton> button;
        /**
         * 菜单匹配规则(至少一个非空字段)
         */
        @JsonProperty("matchrule")
        private WeChatAddConditionalMenuReqMatchrule matchrule;

        public List<WeChatAddConditionalMenuReqButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatAddConditionalMenuReqButton> button) {
            this.button = button;
        }

        public WeChatAddConditionalMenuReqMatchrule getMatchrule() {
            return matchrule;
        }

        public void setMatchrule(WeChatAddConditionalMenuReqMatchrule matchrule) {
            this.matchrule = matchrule;
        }
    }

    class WeChatAddConditionalMenuResp extends WeChatBaseResp {
        /**
         * 菜单ID
         */
        @JsonProperty("menuid")
        private String menuid;

        public String getMenuid() {
            return menuid;
        }

        public void setMenuid(String menuid) {
            this.menuid = menuid;
        }
    }

    class WeChatDeleteConditionalMenuReq {
        /**
         * 菜单ID
         */
        @JsonProperty("menuid")
        private String menuid;

        public String getMenuid() {
            return menuid;
        }

        public void setMenuid(String menuid) {
            this.menuid = menuid;
        }
    }

    class WeChatDeleteConditionalMenuResp extends WeChatBaseResp {
    }

    class WeChatTryMatchMenuReq {
        /**
         * 用户OpenID或微信号
         */
        @JsonProperty("user_id")
        private String userId;

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }

    class WeChatTryMatchMenuRespButtonSubButton {
        /**
         * 菜单的响应动作类型（同一级菜单的 type）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatTryMatchMenuRespButton {
        /**
         * 菜单标题，不超过16个字节，子菜单不超过60个字节
         */
        @JsonProperty("name")
        private String name;
        /**
         * 菜单的响应动作类型（与 sub_button 互斥）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 二级菜单结构体数组
         */
        @JsonProperty("sub_button")
        private List<WeChatTryMatchMenuRespButtonSubButton> subButton;
        /**
         * 菜单KEY值，用于消息接口推送，不超过128字节。click等点击类
         * 型必须。
         */
        @JsonProperty("key")
        private String key;
        /**
         * 网页链接，用户点击菜单可打开链接，不超过1024字节。 type为m
         * iniprogram时，不支持小程序的老版本客户端将打开本url。view
         * 、miniprogram类型必填。
         */
        @JsonProperty("url")
        private String url;
        /**
         * 调用新增永久素材接口返回的合法media_id。media_id类型和view
         * _limited类型必须
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 小程序的appid（仅认证公众号可配置），miniprogram类型必须
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序的页面路径，miniprogram类型必须
         */
        @JsonProperty("pagepath")
        private String pagepath;
        /**
         * 发布后获得的合法 article_id，article_id类型和article_view_
         * limited类型必须
         */
        @JsonProperty("article_id")
        private String articleId;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public List<WeChatTryMatchMenuRespButtonSubButton> getSubButton() {
            return subButton;
        }

        public void setSubButton(List<WeChatTryMatchMenuRespButtonSubButton> subButton) {
            this.subButton = subButton;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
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

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }

    class WeChatTryMatchMenuResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("button")
        private List<WeChatTryMatchMenuRespButton> button;

        public List<WeChatTryMatchMenuRespButton> getButton() {
            return button;
        }

        public void setButton(List<WeChatTryMatchMenuRespButton> button) {
            this.button = button;
        }
    }
}
