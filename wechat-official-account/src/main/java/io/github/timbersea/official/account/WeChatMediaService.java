package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

/**
 * 公众号服务平台 - 临时素材接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMediaService {

    /**
     * 获取临时素材
     * 接口英文名：getMedia
     * 本接口用于获取临时素材（即下载临时的多媒体文件）。
     * 注：图片、语音素材直接返回文件流；视频素材返回 JSON（video_url），需按实际业务处理。
     */
    @GET("cgi-bin/media/get")
    okhttp3.ResponseBody getMedia(
            @Query("media_id") String mediaId);

    /**
     * 新增临时素材
     * 接口英文名：uploadTempMedia
     * 本接口用于上传临时多媒体文件
     */
    @Multipart
    @POST("cgi-bin/media/upload")
    WeChatUploadTempMediaResp uploadTempMedia(
            @Query("type") String type,
            @Part MultipartBody.Part media);

    /**
     * 获取高清语音素材
     * 接口英文名：getHDVoice
     * 本接口用于获取从 JSSDK 的 uploadVoice 接口上传的临时语音素材，格式为speex，16K采样率。该音频比临时素材获取接口（格式为amr，8K采样率）更加清晰，适合用作语音识别等对音质要求较高的业务。
     */
    @GET("cgi-bin/media/get/jssdk")
    okhttp3.ResponseBody getHDVoice(
            @Query("media_id") String mediaId);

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

    class WeChatUploadTempMediaResp extends WeChatBaseResp {
        /**
         * 媒体文件类型
         */
        @JsonProperty("type")
        private String type;
        /**
         * 媒体文件标识
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 上传时间戳
         */
        @JsonProperty("created_at")
        private Integer createdAt;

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

        public Integer getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(Integer createdAt) {
            this.createdAt = createdAt;
        }
    }
}
