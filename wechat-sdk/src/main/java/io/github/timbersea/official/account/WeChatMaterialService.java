package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 永久素材接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMaterialService {

    /**
     * 获取永久素材
     * 接口英文名：getMaterial
     * 本接口用于根据media_id获取永久素材的详细信息
     * 注：图文、视频素材返回 JSON；图片、语音素材返回文件流。
     */
    @POST("cgi-bin/material/get_material")
    WeChatGetMaterialResp getMaterial(
            @Body WeChatGetMaterialReq req);

    /**
     * 获取永久素材总数
     * 接口英文名：getMaterialCount
     * 本接口用于获取公众号永久素材的总数信息
     */
    @GET("cgi-bin/material/get_materialcount")
    WeChatGetMaterialCountResp getMaterialCount();

    /**
     * 获取永久素材列表
     * 接口英文名：batchGetMaterial
     * 分类型获取永久素材列表，包含公众号在官网素材管理模块新建的素材
     */
    @POST("cgi-bin/material/batchget_material")
    WeChatBatchGetMaterialResp batchGetMaterial(
            @Body WeChatBatchGetMaterialReq req);

    /**
     * 上传永久素材
     * 接口英文名：addMaterial
     * 本接口用于新增图片/语音/视频等类型的永久素材。
     */
    @Multipart
    @POST("cgi-bin/material/add_material")
    WeChatAddMaterialResp addMaterial(
            @Query("type") String type,
            @Part MultipartBody.Part media,
            @Part("description") RequestBody description);

    /**
     * 删除永久素材
     * 接口英文名：delMaterial
     * 本接口用于删除不再需要的永久素材，节省存储空间
     */
    @POST("cgi-bin/material/del_material")
    WeChatDelMaterialResp delMaterial(
            @Body WeChatDelMaterialReq req);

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

    class WeChatGetMaterialReq {
        /**
         * 要获取的素材的media_id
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

    class WeChatGetMaterialRespNewsItem {
        /**
         * 图文消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 图文消息的封面图片素材id（必须是永久mediaID）
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否显示封面，0为false，即不显示，1为true，即显示
         */
        @JsonProperty("show_cover_pic")
        private Integer showCoverPic;
        /**
         * 作者
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，仅有单图文消息才有摘要，多图文此处为空
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文页的URL
         */
        @JsonProperty("url")
        private String url;
        /**
         * 图文消息的原文地址，即点击“阅读原文”后的URL
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getThumbMediaId() {
            return thumbMediaId;
        }

        public void setThumbMediaId(String thumbMediaId) {
            this.thumbMediaId = thumbMediaId;
        }

        public Integer getShowCoverPic() {
            return showCoverPic;
        }

        public void setShowCoverPic(Integer showCoverPic) {
            this.showCoverPic = showCoverPic;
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

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getContentSourceUrl() {
            return contentSourceUrl;
        }

        public void setContentSourceUrl(String contentSourceUrl) {
            this.contentSourceUrl = contentSourceUrl;
        }
    }

    class WeChatGetMaterialResp extends WeChatBaseResp {
        /**
         * 图文素材，内容
         */
        @JsonProperty("news_item")
        private List<WeChatGetMaterialRespNewsItem> newsItem;
        /**
         * 视频素材，标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 视频素材，描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 视频下载，地址
         */
        @JsonProperty("down_url")
        private String downUrl;

        public List<WeChatGetMaterialRespNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatGetMaterialRespNewsItem> newsItem) {
            this.newsItem = newsItem;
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

        public String getDownUrl() {
            return downUrl;
        }

        public void setDownUrl(String downUrl) {
            this.downUrl = downUrl;
        }
    }

    class WeChatGetMaterialCountResp extends WeChatBaseResp {
        /**
         * 语音总数量
         */
        @JsonProperty("voice_count")
        private Integer voiceCount;
        /**
         * 视频总数量
         */
        @JsonProperty("video_count")
        private Integer videoCount;
        /**
         * 图片总数量
         */
        @JsonProperty("image_count")
        private Integer imageCount;
        /**
         * 图文总数量
         */
        @JsonProperty("news_count")
        private Integer newsCount;

        public Integer getVoiceCount() {
            return voiceCount;
        }

        public void setVoiceCount(Integer voiceCount) {
            this.voiceCount = voiceCount;
        }

        public Integer getVideoCount() {
            return videoCount;
        }

        public void setVideoCount(Integer videoCount) {
            this.videoCount = videoCount;
        }

        public Integer getImageCount() {
            return imageCount;
        }

        public void setImageCount(Integer imageCount) {
            this.imageCount = imageCount;
        }

        public Integer getNewsCount() {
            return newsCount;
        }

        public void setNewsCount(Integer newsCount) {
            this.newsCount = newsCount;
        }
    }

    class WeChatBatchGetMaterialReq {
        /**
         * 素材的类型，图片（image）、视频（video）、语音 （voice）、
         * 图文（news）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 从全部素材的该偏移位置开始返回，0表示从第一个素材 返回
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 返回素材的数量，取值在1到20之间
         */
        @JsonProperty("count")
        private Integer count;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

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
    }

    class WeChatBatchGetMaterialRespItemContentNewsItem {
        /**
         * 图文消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 作者
         */
        @JsonProperty("author")
        private String author;
        /**
         * 图文消息的摘要，仅有单图文消息才有摘要，多图文此处为空
         */
        @JsonProperty("digest")
        private String digest;
        /**
         * 图文消息的具体内容，支持HTML标签，必须少于2万字符，小于1M
         * ，且此处会去除JS
         */
        @JsonProperty("content")
        private String content;
        /**
         * 图文消息的原文地址，即点击“阅读原文”后的URL
         */
        @JsonProperty("content_source_url")
        private String contentSourceUrl;
        /**
         * 图文消息的封面图片素材id（必须是永久mediaID）
         */
        @JsonProperty("thumb_media_id")
        private String thumbMediaId;
        /**
         * 是否显示封面，0为false，即不显示，1为true，即显示
         */
        @JsonProperty("show_cover_pic")
        private Integer showCoverPic;
        /**
         * 图文页的URL，或者，当获取的列表是图片素材列表时，该字段是
         * 图片的URL
         */
        @JsonProperty("url")
        private String url;
        /**
         * 图文消息的封面图片素材id（必须是永久mediaID）
         */
        @JsonProperty("thumb_url")
        private String thumbUrl;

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

        public Integer getShowCoverPic() {
            return showCoverPic;
        }

        public void setShowCoverPic(Integer showCoverPic) {
            this.showCoverPic = showCoverPic;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getThumbUrl() {
            return thumbUrl;
        }

        public void setThumbUrl(String thumbUrl) {
            this.thumbUrl = thumbUrl;
        }
    }

    class WeChatBatchGetMaterialRespItemContent {
        /**
         * 图文消息内的1篇或多篇文章
         */
        @JsonProperty("news_item")
        private List<WeChatBatchGetMaterialRespItemContentNewsItem> newsItem;

        public List<WeChatBatchGetMaterialRespItemContentNewsItem> getNewsItem() {
            return newsItem;
        }

        public void setNewsItem(List<WeChatBatchGetMaterialRespItemContentNewsItem> newsItem) {
            this.newsItem = newsItem;
        }
    }

    class WeChatBatchGetMaterialRespItem {
        /**
         * 消息ID
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 图文消息，内容
         */
        @JsonProperty("content")
        private WeChatBatchGetMaterialRespItemContent content;
        /**
         * 更新日期
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 图片、语音、视频素材的名字
         */
        @JsonProperty("name")
        private String name;
        /**
         * 图片、语音、视频素材URL
         */
        @JsonProperty("url")
        private String url;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public WeChatBatchGetMaterialRespItemContent getContent() {
            return content;
        }

        public void setContent(WeChatBatchGetMaterialRespItemContent content) {
            this.content = content;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatBatchGetMaterialResp extends WeChatBaseResp {
        /**
         * 多个图文消息
         */
        @JsonProperty("item")
        private List<WeChatBatchGetMaterialRespItem> item;
        /**
         * 该类型的素材的总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 本次调用获取的素材的数量
         */
        @JsonProperty("item_count")
        private Integer itemCount;

        public List<WeChatBatchGetMaterialRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatBatchGetMaterialRespItem> item) {
            this.item = item;
        }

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
    }

    class WeChatAddMaterialResp extends WeChatBaseResp {
        /**
         * 新增的永久素材media_id
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 图片素材URL(仅图片返回)
         */
        @JsonProperty("url")
        private String url;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatDelMaterialReq {
        /**
         * 要删除的素材media_id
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

    class WeChatDelMaterialResp extends WeChatBaseResp {
    }
}
