package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 草稿管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatDraftService {

    /**
     * 草稿箱开关设置
     * 接口英文名：draft_switch
     *
     * @deprecated 该接口已废弃
     * 该接口已废弃。草稿箱和发布功能已经全量开放，无需再设置或查询开关状态。 本接口用于设置或查询草稿箱和发布功能的开关状态。 1. 内测期间会逐步放量，任何用户都可能会自动打开； 2.
     * 此开关开启后不可逆，换言之，无法从开启的状态回到关闭； 3. 内测期间，无论开关开启与否，旧版的图文素材API，以及新版的草稿箱、发布等API均可以正常使用； 4.
     * 在内测结束之后，所有用户都将自动开启，即草稿箱、发布等功能将对所有用户开放，本开关连同之前的图文素材API也将随后下线。
     * 由于草稿箱和发布功能仍处于内测阶段，若公众号没有被灰度覆盖，可能无法体验草稿箱和发布功能。为了解决这个问题，我们在上述API接口的
     */
    @Deprecated
    @POST("cgi-bin/draft/switch")
    WeChatDraftSwitchResp draftSwitch(
            @Query("checkonly") Integer checkonly);

    /**
     * 更新草稿
     * 接口英文名：draft_update
     * 本接口用于修改图文或图片消息草稿
     */
    @POST("cgi-bin/draft/update")
    WeChatDraftUpdateResp draftUpdate(
            @Body WeChatDraftUpdateReq req);

    /**
     * 获取草稿列表
     * 接口英文名：draft_batchget
     * 新增草稿之后，可用本接口获取草稿列表信息
     */
    @POST("cgi-bin/draft/batchget")
    WeChatDraftBatchgetResp draftBatchget(
            @Body WeChatDraftBatchgetReq req);

    /**
     * 新增草稿
     * 接口英文名：draft_add
     * 本接口用于新增常用的素材到草稿箱。 1.上传到草稿箱中的素材被群发或发布后，该素材将从草稿箱中移除。 2.新增草稿也可在公众平台官网-草稿箱中查看和管理。
     */
    @POST("cgi-bin/draft/add")
    WeChatDraftAddResp draftAdd(
            @Body WeChatDraftAddReq req);

    /**
     * 获取草稿的总数
     * 接口英文名：draft_count
     * 获取草稿的总数，此接口只统计数量，不返回草稿的具体内容
     */
    @GET("cgi-bin/draft/count")
    WeChatDraftCountResp draftCount();

    /**
     * 删除草稿
     * 接口英文名：draft_delete
     * 删除指定草稿，节省空间。此操作不可撤销，请谨慎操作。
     */
    @POST("cgi-bin/draft/delete")
    WeChatDraftDeleteResp draftDelete(
            @Body WeChatDraftDeleteReq req);

    /**
     * 获取草稿详情
     * 接口英文名：getDraft
     * 新增草稿后，可通过该接口下载草稿。
     */
    @POST("cgi-bin/draft/get")
    WeChatGetDraftResp getDraft(
            @Body WeChatGetDraftReq req);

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

    class WeChatDraftSwitchResp extends WeChatBaseResp {
        /**
         * 仅 errcode==0 (即调用成功) 时返回，0 表示开关处于关闭，1
         * 表示开启成功（或开关已开启）
         */
        @JsonProperty("is_open")
        private Integer isOpen;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }
    }

    class WeChatDraftUpdateReqArticlesImageInfoImageList {
        /**
         * 图片消息里的图片素材id（必须是永久MediaID）
         */
        @JsonProperty("image_media_id")
        private String imageMediaId;

        public String getImageMediaId() {
            return imageMediaId;
        }

        public void setImageMediaId(String imageMediaId) {
            this.imageMediaId = imageMediaId;
        }
    }

    class WeChatDraftUpdateReqArticlesImageInfo {
        /**
         * 图片列表
         */
        @JsonProperty("image_list")
        private List<WeChatDraftUpdateReqArticlesImageInfoImageList> imageList;

        public List<WeChatDraftUpdateReqArticlesImageInfoImageList> getImageList() {
            return imageList;
        }

        public void setImageList(List<WeChatDraftUpdateReqArticlesImageInfoImageList> imageList) {
            this.imageList = imageList;
        }
    }

    class WeChatDraftUpdateReqArticlesCoverInfoCropPercentList {
        /**
         * 裁剪比例。图文消息（news）仅支持“2.35_1”“1_1”；图片消
         * 息（newspic）支持“1_1”“16_9”“2.35_1”
         * 非必填
         */
        @JsonProperty("ratio")
        private String ratio;
        /**
         * 裁剪区域左上角的横坐标
         * 非必填
         */
        @JsonProperty("x1")
        private String x1;
        /**
         * 裁剪区域左上角的纵坐标
         * 非必填
         */
        @JsonProperty("y1")
        private String y1;
        /**
         * 裁剪区域右下角的横坐标
         * 非必填
         */
        @JsonProperty("x2")
        private String x2;
        /**
         * 裁剪区域右下角的纵坐标
         * 非必填
         */
        @JsonProperty("y2")
        private String y2;

        public String getRatio() {
            return ratio;
        }

        public void setRatio(String ratio) {
            this.ratio = ratio;
        }

        public String getX1() {
            return x1;
        }

        public void setX1(String x1) {
            this.x1 = x1;
        }

        public String getY1() {
            return y1;
        }

        public void setY1(String y1) {
            this.y1 = y1;
        }

        public String getX2() {
            return x2;
        }

        public void setX2(String x2) {
            this.x2 = x2;
        }

        public String getY2() {
            return y2;
        }

        public void setY2(String y2) {
            this.y2 = y2;
        }
    }

    class WeChatDraftUpdateReqArticlesCoverInfo {
        /**
         * 封面裁剪信息。以图片左上角（0,0）、右下角（1,1）建立平面坐
         * 标系，裁剪区域左上角坐标填入 x1、y1，右下角坐标填入 x2、y2
         * 非必填
         */
        @JsonProperty("crop_percent_list")
        private List<WeChatDraftUpdateReqArticlesCoverInfoCropPercentList> cropPercentList;

        public List<WeChatDraftUpdateReqArticlesCoverInfoCropPercentList> getCropPercentList() {
            return cropPercentList;
        }

        public void setCropPercentList(List<WeChatDraftUpdateReqArticlesCoverInfoCropPercentList> cropPercentList) {
            this.cropPercentList = cropPercentList;
        }
    }

    class WeChatDraftUpdateReqArticlesProductInfoFooterProductInfo {
        /**
         * 商品key
         * 非必填
         */
        @JsonProperty("product_key")
        private String productKey;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }
    }

    class WeChatDraftUpdateReqArticlesProductInfo {
        /**
         * 文末插入商品相关信息
         * 非必填
         */
        @JsonProperty("footer_product_info")
        private WeChatDraftUpdateReqArticlesProductInfoFooterProductInfo footerProductInfo;

        public WeChatDraftUpdateReqArticlesProductInfoFooterProductInfo getFooterProductInfo() {
            return footerProductInfo;
        }

        public void setFooterProductInfo(WeChatDraftUpdateReqArticlesProductInfoFooterProductInfo footerProductInfo) {
            this.footerProductInfo = footerProductInfo;
        }
    }

    class WeChatDraftUpdateReqArticles {
        /**
         * 文章类型，分别有图文消息（news）、图片消息（newspic），不
         * 填默认为图文消息（news）
         * 非必填
         */
        @JsonProperty("article_type")
        private String articleType;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 作者
         * 非必填
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，仅有单图文消息才有摘要，多图文此处为空。如
         * 果本字段为没有填写，则默认抓取正文前54个字。
         * 非必填
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS,涉及图片url必须来源 "上传图文消息内的图片
         * 获取URL"接口获取。外部图片url将被过滤。 图片消息则仅支持纯
         * 文本和部分特殊功能标签如商品，商品个数不可超过50个
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的原文地址，即点击“阅读原文”后的URL
         * 非必填
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * 图文消息的封面图片素材id（必须是永久MediaID）
         * 非必填
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否打开评论，0不打开(默认)，1打开
         * 非必填
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 是否粉丝才可评论，0所有人可评论(默认)，1粉丝才可评论
         * 非必填
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;
        /**
         * 图片消息里的图片相关信息，图片数量最多为20张，首张图片即为
         * 封面图
         */
        @JsonProperty("image_info")
        private WeChatDraftUpdateReqArticlesImageInfo imageInfo;
        /**
         * 封面信息，图文消息（news）和图片消息（newspic）均适用
         * 非必填
         */
        @JsonProperty("cover_info")
        private WeChatDraftUpdateReqArticlesCoverInfo coverInfo;
        /**
         * 商品信息
         * 非必填
         */
        @JsonProperty("product_info")
        private WeChatDraftUpdateReqArticlesProductInfo productInfo;

        public String getArticleType() {
            return articleType;
        }

        public void setArticleType(String articleType) {
            this.articleType = articleType;
        }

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

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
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

        public WeChatDraftUpdateReqArticlesImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatDraftUpdateReqArticlesImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatDraftUpdateReqArticlesCoverInfo getCoverInfo() {
            return coverInfo;
        }

        public void setCoverInfo(WeChatDraftUpdateReqArticlesCoverInfo coverInfo) {
            this.coverInfo = coverInfo;
        }

        public WeChatDraftUpdateReqArticlesProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatDraftUpdateReqArticlesProductInfo productInfo) {
            this.productInfo = productInfo;
        }
    }

    class WeChatDraftUpdateReq {
        /**
         * 要修改的图文消息的id
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 要更新的文章在图文消息中的位置（多图文消息时，此字段才有意
         * 义），第一篇为0
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 图文信息
         */
        @JsonProperty("articles")
        private WeChatDraftUpdateReqArticles articles;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public WeChatDraftUpdateReqArticles getArticles() {
            return articles;
        }

        public void setArticles(WeChatDraftUpdateReqArticles articles) {
            this.articles = articles;
        }
    }

    class WeChatDraftUpdateResp extends WeChatBaseResp {
    }

    class WeChatDraftBatchgetReq {
        /**
         * 从全部素材的该偏移位置开始返回，0表示从第一个素材返回
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 返回素材的数量，取值在1到20之间
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 1 表示不返回 content 字段，0 表示正常返回，默认为 0
         * 非必填
         */
        @JsonProperty("no_content")
        private Integer noContent;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getNoContent() {
            return noContent;
        }

        public void setNoContent(Integer noContent) {
            this.noContent = noContent;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemImageInfoImageList {
        /**
         * 图片消息里的图片素材id（必须是永久MediaID）
         */
        @JsonProperty("image_media_id")
        private String imageMediaId;

        public String getImageMediaId() {
            return imageMediaId;
        }

        public void setImageMediaId(String imageMediaId) {
            this.imageMediaId = imageMediaId;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemImageInfo {
        /**
         * 图片列表
         */
        @JsonProperty("image_list")
        private List<WeChatDraftBatchgetRespItemContentNewsItemImageInfoImageList> imageList;

        public List<WeChatDraftBatchgetRespItemContentNewsItemImageInfoImageList> getImageList() {
            return imageList;
        }

        public void setImageList(List<WeChatDraftBatchgetRespItemContentNewsItemImageInfoImageList> imageList) {
            this.imageList = imageList;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemCoverInfoCropPercentList {
        /**
         * 裁剪比例，包括“1_1”“16_9”“2.35_1”三种规格
         */
        @JsonProperty("ratio")
        private String ratio;
        /**
         * 裁剪区域左上角的横坐标
         */
        @JsonProperty("x1")
        private String x1;
        /**
         * 裁剪区域左上角的纵坐标
         */
        @JsonProperty("y1")
        private String y1;
        /**
         * 裁剪区域右下角的横坐标
         */
        @JsonProperty("x2")
        private String x2;
        /**
         * 裁剪区域右下角的纵坐标
         */
        @JsonProperty("y2")
        private String y2;

        public String getRatio() {
            return ratio;
        }

        public void setRatio(String ratio) {
            this.ratio = ratio;
        }

        public String getX1() {
            return x1;
        }

        public void setX1(String x1) {
            this.x1 = x1;
        }

        public String getY1() {
            return y1;
        }

        public void setY1(String y1) {
            this.y1 = y1;
        }

        public String getX2() {
            return x2;
        }

        public void setX2(String x2) {
            this.x2 = x2;
        }

        public String getY2() {
            return y2;
        }

        public void setY2(String y2) {
            this.y2 = y2;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemCoverInfo {
        /**
         * 封面裁剪信息。以图片左上角（0,0）、右下角（1,1）建立平面坐
         * 标系，裁剪区域左上角坐标为 x1、y1，右下角坐标为 x2、y2
         */
        @JsonProperty("crop_percent_list")
        private List<WeChatDraftBatchgetRespItemContentNewsItemCoverInfoCropPercentList> cropPercentList;

        public List<WeChatDraftBatchgetRespItemContentNewsItemCoverInfoCropPercentList> getCropPercentList() {
            return cropPercentList;
        }

        public void setCropPercentList(List<WeChatDraftBatchgetRespItemContentNewsItemCoverInfoCropPercentList> cropPercentList) {
            this.cropPercentList = cropPercentList;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemProductInfoFooterProductInfo {
        /**
         * 商品key
         */
        @JsonProperty("product_key")
        private String productKey;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItemProductInfo {
        /**
         * 文末插入商品相关信息
         */
        @JsonProperty("footer_product_info")
        private WeChatDraftBatchgetRespItemContentNewsItemProductInfoFooterProductInfo footerProductInfo;

        public WeChatDraftBatchgetRespItemContentNewsItemProductInfoFooterProductInfo getFooterProductInfo() {
            return footerProductInfo;
        }

        public void setFooterProductInfo(WeChatDraftBatchgetRespItemContentNewsItemProductInfoFooterProductInfo footerProductInfo) {
            this.footerProductInfo = footerProductInfo;
        }
    }

    class WeChatDraftBatchgetRespItemContentNewsItem {
        /**
         * 文章类型，分别有图文消息（news）、图片消息（newspic），不
         * 填默认为图文消息（news）
         */
        @JsonProperty("article_type")
        private String articleType;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 作者
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，仅有单图文消息才有摘要，多图文此处为空。如
         * 果本字段为没有填写，则默认抓取正文前54个字。
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS,涉及图片url必须来源 "上传图文消息内的图片
         * 获取URL"接口获取。外部图片url将被过滤。 图片消息则仅支持纯
         * 文本和部分特殊功能标签如商品，商品个数不可超过50个
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的原文地址，即点击“阅读原文”后的URL
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * 图文消息的封面图片素材id（必须是永久MediaID）
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否打开评论，0不打开(默认)，1打开
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 是否粉丝才可评论，0所有人可评论(默认)，1粉丝才可评论
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;
        /**
         * 图片消息里的图片相关信息，图片数量最多为20张，首张图片即为
         * 封面图
         */
        @JsonProperty("image_info")
        private WeChatDraftBatchgetRespItemContentNewsItemImageInfo imageInfo;
        /**
         * 封面信息，图文消息（news）和图片消息（newspic）均适用
         */
        @JsonProperty("cover_info")
        private WeChatDraftBatchgetRespItemContentNewsItemCoverInfo coverInfo;
        /**
         * 商品信息
         */
        @JsonProperty("product_info")
        private WeChatDraftBatchgetRespItemContentNewsItemProductInfo productInfo;
        /**
         * 草稿的临时链接
         */
        @JsonProperty("url")
        private String url;

        public String getArticleType() {
            return articleType;
        }

        public void setArticleType(String articleType) {
            this.articleType = articleType;
        }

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

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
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

        public WeChatDraftBatchgetRespItemContentNewsItemImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatDraftBatchgetRespItemContentNewsItemImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatDraftBatchgetRespItemContentNewsItemCoverInfo getCoverInfo() {
            return coverInfo;
        }

        public void setCoverInfo(WeChatDraftBatchgetRespItemContentNewsItemCoverInfo coverInfo) {
            this.coverInfo = coverInfo;
        }

        public WeChatDraftBatchgetRespItemContentNewsItemProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatDraftBatchgetRespItemContentNewsItemProductInfo productInfo) {
            this.productInfo = productInfo;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatDraftBatchgetRespItemContent {
        /**
         * 图文内容列表
         */
        @JsonProperty("news_item")
        private List<WeChatDraftBatchgetRespItemContentNewsItem> newsItem;

        public List<WeChatDraftBatchgetRespItemContentNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatDraftBatchgetRespItemContentNewsItem> newsItem) {
            this.newsItem = newsItem;
        }
    }

    class WeChatDraftBatchgetRespItem {
        /**
         * 图文消息的id
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 图文消息内容
         */
        @JsonProperty("content")
        private WeChatDraftBatchgetRespItemContent content;
        /**
         * 图文消息更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public WeChatDraftBatchgetRespItemContent getContent() {
            return content;
        }

        public void setContent(WeChatDraftBatchgetRespItemContent content) {
            this.content = content;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatDraftBatchgetResp extends WeChatBaseResp {
        /**
         * 草稿素材的总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 本次调用获取的素材的数量
         */
        @JsonProperty("item_count")
        private Integer itemCount;
        /**
         * 素材列表
         */
        @JsonProperty("item")
        private List<WeChatDraftBatchgetRespItem> item;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public Integer getItemCount() {
            return itemCount;
        }

        public void setItemCount(Integer itemCount) {
            this.itemCount = itemCount;
        }

        public List<WeChatDraftBatchgetRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatDraftBatchgetRespItem> item) {
            this.item = item;
        }
    }

    class WeChatDraftAddReqArticlesImageInfoImageList {
        /**
         * 图片消息里的图片素材id（必须是永久MediaID）
         */
        @JsonProperty("image_media_id")
        private String imageMediaId;

        public String getImageMediaId() {
            return imageMediaId;
        }

        public void setImageMediaId(String imageMediaId) {
            this.imageMediaId = imageMediaId;
        }
    }

    class WeChatDraftAddReqArticlesImageInfo {
        /**
         * 图片列表
         */
        @JsonProperty("image_list")
        private List<WeChatDraftAddReqArticlesImageInfoImageList> imageList;

        public List<WeChatDraftAddReqArticlesImageInfoImageList> getImageList() {
            return imageList;
        }

        public void setImageList(List<WeChatDraftAddReqArticlesImageInfoImageList> imageList) {
            this.imageList = imageList;
        }
    }

    class WeChatDraftAddReqArticlesCoverInfoCropPercentList {
        /**
         * 裁剪比例。图文消息（news）仅支持“2.35_1”“1_1”；图片消
         * 息（newspic）支持“1_1”“16_9”“2.35_1”
         * 非必填
         */
        @JsonProperty("ratio")
        private String ratio;
        /**
         * 裁剪区域左上角的横坐标
         * 非必填
         */
        @JsonProperty("x1")
        private String x1;
        /**
         * 裁剪区域左上角的纵坐标
         * 非必填
         */
        @JsonProperty("y1")
        private String y1;
        /**
         * 裁剪区域右下角的横坐标
         * 非必填
         */
        @JsonProperty("x2")
        private String x2;
        /**
         * 裁剪区域右下角的纵坐标
         * 非必填
         */
        @JsonProperty("y2")
        private String y2;

        public String getRatio() {
            return ratio;
        }

        public void setRatio(String ratio) {
            this.ratio = ratio;
        }

        public String getX1() {
            return x1;
        }

        public void setX1(String x1) {
            this.x1 = x1;
        }

        public String getY1() {
            return y1;
        }

        public void setY1(String y1) {
            this.y1 = y1;
        }

        public String getX2() {
            return x2;
        }

        public void setX2(String x2) {
            this.x2 = x2;
        }

        public String getY2() {
            return y2;
        }

        public void setY2(String y2) {
            this.y2 = y2;
        }
    }

    class WeChatDraftAddReqArticlesCoverInfo {
        /**
         * 封面裁剪信息。以图片左上角（0,0）、右下角（1,1）建立平面坐
         * 标系，裁剪区域左上角坐标填入 x1、y1，右下角坐标填入 x2、y2
         * 非必填
         */
        @JsonProperty("crop_percent_list")
        private List<WeChatDraftAddReqArticlesCoverInfoCropPercentList> cropPercentList;

        public List<WeChatDraftAddReqArticlesCoverInfoCropPercentList> getCropPercentList() {
            return cropPercentList;
        }

        public void setCropPercentList(List<WeChatDraftAddReqArticlesCoverInfoCropPercentList> cropPercentList) {
            this.cropPercentList = cropPercentList;
        }
    }

    class WeChatDraftAddReqArticlesProductInfoFooterProductInfo {
        /**
         * 商品key
         * 非必填
         */
        @JsonProperty("product_key")
        private String productKey;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }
    }

    class WeChatDraftAddReqArticlesProductInfo {
        /**
         * 文末插入商品相关信息
         * 非必填
         */
        @JsonProperty("footer_product_info")
        private WeChatDraftAddReqArticlesProductInfoFooterProductInfo footerProductInfo;

        public WeChatDraftAddReqArticlesProductInfoFooterProductInfo getFooterProductInfo() {
            return footerProductInfo;
        }

        public void setFooterProductInfo(WeChatDraftAddReqArticlesProductInfoFooterProductInfo footerProductInfo) {
            this.footerProductInfo = footerProductInfo;
        }
    }

    class WeChatDraftAddReqArticles {
        /**
         * 文章类型，分别有图文消息（news）、图片消息（newspic），不
         * 填默认为图文消息（news）
         * 非必填
         */
        @JsonProperty("article_type")
        private String articleType;
        /**
         * 标题，总长度不超过32个字。注意不要使用Unicode转义格式。系
         * 统会自动处理编码问题。即，不要输入"\\u4f5c\\u8005\\u540d"
         * 这种表达，直接传字符串即可。
         */
        @JsonProperty("title")
        private String title;
        /**
         * 作者，总长度不超过16个字。注意不要使用Unicode转义格式。系
         * 统会自动处理编码问题。即，不要输入"\\u4f5c\\u8005\\u540d"
         * 这种表达，直接传字符串即可。
         * 非必填
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，总长度不超过120个字。仅有单图文消息才有摘
         * 要，多图文此处为空。如果本字段为没有填写，则默认抓取正文前
         * 54个字。
         * 非必填
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS,涉及图片url必须来源 "上传图文消息内的图片
         * 获取URL"接口获取。外部图片url将被过滤。 图片消息则仅支持纯
         * 文本和部分特殊功能标签如商品，商品个数不可超过50个
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的原文地址，大小不可超过1 kb，即点击“阅读原文”后
         * 的URL
         * 非必填
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * article_type为图文消息（news）时必填，图文消息的封面图片素
         * 材id（必须是永久MediaID）
         * 非必填
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否打开评论，0不打开(默认)，1打开
         * 非必填
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 是否粉丝才可评论，0所有人可评论(默认)，1粉丝才可评论
         * 非必填
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;
        /**
         * 图片消息里的图片相关信息，图片数量最多为20张，首张图片即为
         * 封面图
         */
        @JsonProperty("image_info")
        private WeChatDraftAddReqArticlesImageInfo imageInfo;
        /**
         * 封面信息，图文消息（news）和图片消息（newspic）均适用
         * 非必填
         */
        @JsonProperty("cover_info")
        private WeChatDraftAddReqArticlesCoverInfo coverInfo;
        /**
         * 商品信息
         * 非必填
         */
        @JsonProperty("product_info")
        private WeChatDraftAddReqArticlesProductInfo productInfo;

        public String getArticleType() {
            return articleType;
        }

        public void setArticleType(String articleType) {
            this.articleType = articleType;
        }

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

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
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

        public WeChatDraftAddReqArticlesImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatDraftAddReqArticlesImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatDraftAddReqArticlesCoverInfo getCoverInfo() {
            return coverInfo;
        }

        public void setCoverInfo(WeChatDraftAddReqArticlesCoverInfo coverInfo) {
            this.coverInfo = coverInfo;
        }

        public WeChatDraftAddReqArticlesProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatDraftAddReqArticlesProductInfo productInfo) {
            this.productInfo = productInfo;
        }
    }

    class WeChatDraftAddReq {
        /**
         * 图文素材集合
         */
        @JsonProperty("articles")
        private List<WeChatDraftAddReqArticles> articles;

        public List<WeChatDraftAddReqArticles> getArticles() {
            return articles;
        }

        public void setArticles(List<WeChatDraftAddReqArticles> articles) {
            this.articles = articles;
        }
    }

    class WeChatDraftAddResp extends WeChatBaseResp {
        /**
         * 上传后的获取标志(不超过128字符)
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

    class WeChatDraftCountResp extends WeChatBaseResp {
        /**
         * 草稿的总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatDraftDeleteReq {
        /**
         * 要删除的草稿的media_id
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

    class WeChatDraftDeleteResp extends WeChatBaseResp {
    }

    class WeChatGetDraftReq {
        /**
         * 要获取的草稿的media_id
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

    class WeChatGetDraftRespNewsItemImageInfoImageList {
        /**
         * 图片消息里的图片素材id（必须是永久MediaID）
         */
        @JsonProperty("image_media_id")
        private String imageMediaId;

        public String getImageMediaId() {
            return imageMediaId;
        }

        public void setImageMediaId(String imageMediaId) {
            this.imageMediaId = imageMediaId;
        }
    }

    class WeChatGetDraftRespNewsItemImageInfo {
        /**
         * 图片列表
         */
        @JsonProperty("image_list")
        private List<WeChatGetDraftRespNewsItemImageInfoImageList> imageList;

        public List<WeChatGetDraftRespNewsItemImageInfoImageList> getImageList() {
            return imageList;
        }

        public void setImageList(List<WeChatGetDraftRespNewsItemImageInfoImageList> imageList) {
            this.imageList = imageList;
        }
    }

    class WeChatGetDraftRespNewsItemCoverInfoCropPercentList {
        /**
         * 裁剪比例，包括“1_1”“16_9”“2.35_1”三种规格
         */
        @JsonProperty("ratio")
        private String ratio;
        /**
         * 裁剪区域左上角的横坐标
         */
        @JsonProperty("x1")
        private String x1;
        /**
         * 裁剪区域左上角的纵坐标
         */
        @JsonProperty("y1")
        private String y1;
        /**
         * 裁剪区域右下角的横坐标
         */
        @JsonProperty("x2")
        private String x2;
        /**
         * 裁剪区域右下角的纵坐标
         */
        @JsonProperty("y2")
        private String y2;

        public String getRatio() {
            return ratio;
        }

        public void setRatio(String ratio) {
            this.ratio = ratio;
        }

        public String getX1() {
            return x1;
        }

        public void setX1(String x1) {
            this.x1 = x1;
        }

        public String getY1() {
            return y1;
        }

        public void setY1(String y1) {
            this.y1 = y1;
        }

        public String getX2() {
            return x2;
        }

        public void setX2(String x2) {
            this.x2 = x2;
        }

        public String getY2() {
            return y2;
        }

        public void setY2(String y2) {
            this.y2 = y2;
        }
    }

    class WeChatGetDraftRespNewsItemCoverInfo {
        /**
         * 封面裁剪信息。以图片左上角（0,0）、右下角（1,1）建立平面坐
         * 标系，裁剪区域左上角坐标为 x1、y1，右下角坐标为 x2、y2
         */
        @JsonProperty("crop_percent_list")
        private List<WeChatGetDraftRespNewsItemCoverInfoCropPercentList> cropPercentList;

        public List<WeChatGetDraftRespNewsItemCoverInfoCropPercentList> getCropPercentList() {
            return cropPercentList;
        }

        public void setCropPercentList(List<WeChatGetDraftRespNewsItemCoverInfoCropPercentList> cropPercentList) {
            this.cropPercentList = cropPercentList;
        }
    }

    class WeChatGetDraftRespNewsItemProductInfoFooterProductInfo {
        /**
         * 商品key
         */
        @JsonProperty("product_key")
        private String productKey;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }
    }

    class WeChatGetDraftRespNewsItemProductInfo {
        /**
         * 文末插入商品相关信息
         */
        @JsonProperty("footer_product_info")
        private WeChatGetDraftRespNewsItemProductInfoFooterProductInfo footerProductInfo;

        public WeChatGetDraftRespNewsItemProductInfoFooterProductInfo getFooterProductInfo() {
            return footerProductInfo;
        }

        public void setFooterProductInfo(WeChatGetDraftRespNewsItemProductInfoFooterProductInfo footerProductInfo) {
            this.footerProductInfo = footerProductInfo;
        }
    }

    class WeChatGetDraftRespNewsItem {
        /**
         * 文章类型，分别有图文消息（news）、图片消息（newspic），不
         * 填默认为图文消息（news）
         */
        @JsonProperty("article_type")
        private String articleType;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 作者
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，仅有单图文消息才有摘要，多图文此处为空。如
         * 果本字段为没有填写，则默认抓取正文前54个字。
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS,涉及图片url必须来源 "上传图文消息内的图片
         * 获取URL"接口获取。外部图片url将被过滤。 图片消息则仅支持纯
         * 文本和部分特殊功能标签如商品，商品个数不可超过50个
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的原文地址，即点击“阅读原文”后的URL
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * 图文消息的封面图片素材id（必须是永久MediaID）
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否打开评论，0不打开(默认)，1打开
         */
        @JsonProperty("need_open_comment")
        private Integer needOpenComment;
        /**
         * 是否粉丝才可评论，0所有人可评论(默认)，1粉丝才可评论
         */
        @JsonProperty("only_fans_can_comment")
        private Integer onlyFansCanComment;
        /**
         * 图片消息里的图片相关信息，图片数量最多为20张，首张图片即为
         * 封面图
         */
        @JsonProperty("image_info")
        private WeChatGetDraftRespNewsItemImageInfo imageInfo;
        /**
         * 封面信息，图文消息（news）和图片消息（newspic）均适用
         */
        @JsonProperty("cover_info")
        private WeChatGetDraftRespNewsItemCoverInfo coverInfo;
        /**
         * 商品信息
         */
        @JsonProperty("product_info")
        private WeChatGetDraftRespNewsItemProductInfo productInfo;
        /**
         * 草稿的临时链接
         */
        @JsonProperty("url")
        private String url;

        public String getArticleType() {
            return articleType;
        }

        public void setArticleType(String articleType) {
            this.articleType = articleType;
        }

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

        public String getDigest() {
            return digest;
        }

        public void setDigest(String digest) {
            this.digest = digest;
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

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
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

        public WeChatGetDraftRespNewsItemImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatGetDraftRespNewsItemImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatGetDraftRespNewsItemCoverInfo getCoverInfo() {
            return coverInfo;
        }

        public void setCoverInfo(WeChatGetDraftRespNewsItemCoverInfo coverInfo) {
            this.coverInfo = coverInfo;
        }

        public WeChatGetDraftRespNewsItemProductInfo getProductInfo() {
            return productInfo;
        }

        public void setProductInfo(WeChatGetDraftRespNewsItemProductInfo productInfo) {
            this.productInfo = productInfo;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetDraftResp extends WeChatBaseResp {
        /**
         * 图文素材列表
         */
        @JsonProperty("news_item")
        private List<WeChatGetDraftRespNewsItem> newsItem;

        public List<WeChatGetDraftRespNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatGetDraftRespNewsItem> newsItem) {
            this.newsItem = newsItem;
        }
    }
}
