package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 发布能力接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatPublishService {

    /**
     * 获取已发布的消息列表
     * 接口英文名：freepublish_batchget
     * 本接口用于获取已成功发布的消息列表
     */
    @POST("cgi-bin/freepublish/batchget")
    WeChatFreepublishBatchgetResp freepublishBatchget(
            @Body WeChatFreepublishBatchgetReq req);

    /**
     * 删除发布文章
     * 接口英文名：freepublishDelete
     * 本接口用于删除已发布的文章，此操作不可逆，请谨慎操作
     */
    @POST("cgi-bin/freepublish/delete")
    WeChatFreepublishDeleteResp freepublishDelete(
            @Body WeChatFreepublishDeleteReq req);

    /**
     * 发布状态查询
     * 接口英文名：freepublish_get
     * 本接口用于查询发布任务的状态和详情
     */
    @POST("cgi-bin/freepublish/get")
    WeChatFreepublishGetResp freepublishGet(
            @Body WeChatFreepublishGetReq req);

    /**
     * 获取已发布图文信息
     * 接口英文名：freepublishGetarticle
     * 本接口用于获取已发布的图文信息
     */
    @POST("cgi-bin/freepublish/getarticle")
    WeChatFreepublishGetarticleResp freepublishGetarticle(
            @Body WeChatFreepublishGetarticleReq req);

    /**
     * 发布草稿
     * 接口英文名：freepublish_submit
     * 本接口用于将图文草稿提交发布。 开发者需要先将图文素材以草稿的形式保存，选择要发布的草稿 media_id 进行发布。
     */
    @POST("cgi-bin/freepublish/submit")
    WeChatFreepublishSubmitResp freepublishSubmit(
            @Body WeChatFreepublishSubmitReq req);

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

    class WeChatFreepublishBatchgetReq {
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
         * 1 表示不返回content字段，0表示正常返回，默认为0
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

    class WeChatFreepublishBatchgetRespItemContentNewsItem {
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
         * 图文消息的封面图片URL
         */
        @JsonProperty("thumb_url")
        private String thumbUrl;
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
         * 草稿的临时链接
         */
        @JsonProperty("url")
        private String url;
        /**
         * 该图文是否被删除
         */
        @JsonProperty("is_deleted")
        private Boolean isDeleted;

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

        public String getThumbUrl() {
            return thumbUrl;
        }

        public void setThumbUrl(String thumbUrl) {
            this.thumbUrl = thumbUrl;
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

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Boolean getIsDeleted() {
            return isDeleted;
        }

        public void setIsDeleted(Boolean isDeleted) {
            this.isDeleted = isDeleted;
        }
    }

    class WeChatFreepublishBatchgetRespItemContent {
        /**
         * 图文内容列表
         */
        @JsonProperty("news_item")
        private List<WeChatFreepublishBatchgetRespItemContentNewsItem> newsItem;

        public List<WeChatFreepublishBatchgetRespItemContentNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatFreepublishBatchgetRespItemContentNewsItem> newsItem) {
            this.newsItem = newsItem;
        }
    }

    class WeChatFreepublishBatchgetRespItem {
        /**
         * 成功发布的图文消息id
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 图文消息内容
         */
        @JsonProperty("content")
        private WeChatFreepublishBatchgetRespItemContent content;
        /**
         * 图文消息更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public WeChatFreepublishBatchgetRespItemContent getContent() {
            return content;
        }

        public void setContent(WeChatFreepublishBatchgetRespItemContent content) {
            this.content = content;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatFreepublishBatchgetResp extends WeChatBaseResp {
        /**
         * 成功发布素材的总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 本次调用获取的素材的数量
         */
        @JsonProperty("item_count")
        private Integer itemCount;
        /**
         * 图文消息条目列表
         */
        @JsonProperty("item")
        private List<WeChatFreepublishBatchgetRespItem> item;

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

        public List<WeChatFreepublishBatchgetRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatFreepublishBatchgetRespItem> item) {
            this.item = item;
        }
    }

    class WeChatFreepublishDeleteReq {
        /**
         * 成功发布时返回的 article_id
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 要删除的文章在图文消息中的位置，第一篇编号为1，该字段不填
         * 或填0会删除全部文章
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }
    }

    class WeChatFreepublishDeleteResp extends WeChatBaseResp {
    }

    class WeChatFreepublishGetReq {
        /**
         * 发布任务id
         */
        @JsonProperty("publish_id")
        private String publishId;

        public String getPublishId() {
            return publishId;
        }

        public void setPublishId(String publishId) {
            this.publishId = publishId;
        }
    }

    class WeChatFreepublishGetRespArticleDetailItem {
        /**
         * 文章对应的编号
         */
        @JsonProperty("idx")
        private Integer idx;
        /**
         * 图文的永久链接
         */
        @JsonProperty("article_url")
        private String articleUrl;

        public Integer getIdx() {
            return idx;
        }

        public void setIdx(Integer idx) {
            this.idx = idx;
        }

        public String getArticleUrl() {
            return articleUrl;
        }

        public void setArticleUrl(String articleUrl) {
            this.articleUrl = articleUrl;
        }
    }

    class WeChatFreepublishGetRespArticleDetail {
        /**
         * 当发布状态为0时（即成功）时，返回文章数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 当发布状态为0时（即成功）时，返回文章详情
         */
        @JsonProperty("item")
        private List<WeChatFreepublishGetRespArticleDetailItem> item;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public List<WeChatFreepublishGetRespArticleDetailItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatFreepublishGetRespArticleDetailItem> item) {
            this.item = item;
        }
    }

    class WeChatFreepublishGetResp extends WeChatBaseResp {
        /**
         * 发布任务id
         */
        @JsonProperty("publish_id")
        private String publishId;
        /**
         * 发布状态(0:成功,1:发布中,2:原创失败,3:常规失败,4:平台审核
         * 不通过,5:成功后用户删除所有文章,6:成功后系统封禁所有文章)
         */
        @JsonProperty("publish_status")
        private Integer publishStatus;
        /**
         * 成功时的图文article_id
         */
        @JsonProperty("article_id")
        private String articleId;
        /**
         * 文章详情
         */
        @JsonProperty("article_detail")
        private WeChatFreepublishGetRespArticleDetail articleDetail;
        /**
         * 失败文章编号
         */
        @JsonProperty("fail_idx")
        private String failIdx;

        public String getPublishId() {
            return publishId;
        }

        public void setPublishId(String publishId) {
            this.publishId = publishId;
        }

        public Integer getPublishStatus() {
            return publishStatus;
        }

        public void setPublishStatus(Integer publishStatus) {
            this.publishStatus = publishStatus;
        }

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public WeChatFreepublishGetRespArticleDetail getArticleDetail() {
            return articleDetail;
        }

        public void setArticleDetail(WeChatFreepublishGetRespArticleDetail articleDetail) {
            this.articleDetail = articleDetail;
        }

        public String getFailIdx() {
            return failIdx;
        }

        public void setFailIdx(String failIdx) {
            this.failIdx = failIdx;
        }
    }

    class WeChatFreepublishGetarticleReq {
        /**
         * 要获取的草稿的article_id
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

    class WeChatFreepublishGetarticleRespNewsItem {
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
         * 图文消息的封面图片URL
         */
        @JsonProperty("thumb_url")
        private String thumbUrl;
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
         * 草稿的临时链接
         */
        @JsonProperty("url")
        private String url;
        /**
         * 该图文是否被删除
         */
        @JsonProperty("is_deleted")
        private Boolean isDeleted;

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

        public String getThumbUrl() {
            return thumbUrl;
        }

        public void setThumbUrl(String thumbUrl) {
            this.thumbUrl = thumbUrl;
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

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Boolean getIsDeleted() {
            return isDeleted;
        }

        public void setIsDeleted(Boolean isDeleted) {
            this.isDeleted = isDeleted;
        }
    }

    class WeChatFreepublishGetarticleResp extends WeChatBaseResp {
        /**
         * 图文信息集合
         */
        @JsonProperty("news_item")
        private List<WeChatFreepublishGetarticleRespNewsItem> newsItem;

        public List<WeChatFreepublishGetarticleRespNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatFreepublishGetarticleRespNewsItem> newsItem) {
            this.newsItem = newsItem;
        }
    }

    class WeChatFreepublishSubmitReq {
        /**
         * 要发布的草稿的media_id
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

    class WeChatFreepublishSubmitResp extends WeChatBaseResp {
        /**
         * 发布任务的id
         */
        @JsonProperty("publish_id")
        private Integer publishId;
        /**
         * 消息的数据ID
         */
        @JsonProperty("msg_data_id")
        private String msgDataId;

        public Integer getPublishId() {
            return publishId;
        }

        public void setPublishId(Integer publishId) {
            this.publishId = publishId;
        }

        public String getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(String msgDataId) {
            this.msgDataId = msgDataId;
        }
    }
}
