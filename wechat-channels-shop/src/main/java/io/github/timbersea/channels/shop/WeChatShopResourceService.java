package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信小店 - 资源管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopResourceService {

    /**
     * 上传图片
     * 接口英文名：img_upload
     * 本接口可用于上传图片，上传后获取 media_id 支持其他接口使用。 本接口频率限制：5000/min
     */
    @POST("shop/ec/basics/img/upload")
    WeChatImgUploadResp imgUpload(
            @Query("upload_type") Integer uploadType,
            @Query("resp_type") Integer respType,
            @Query("height") Integer height,
            @Query("width") Integer width,
            @Body WeChatImgUploadReq req);

    /**
     * 通过mediaid获取数据
     * 接口英文名：getdatabymediaid
     * 可通过该接口传入media_id获取数据
     */
    @GET("channels/ec/basics/media/get")
    WeChatGetdatabymediaidResp getdatabymediaid(
            @Query("media_id") String mediaId);

    /**
     * 上传资质图片
     * 接口英文名：qualificationupload
     * 本接口用于上传资质图片
     */
    @POST("shop/ec/basics/qualification/upload")
    WeChatQualificationuploadResp qualificationupload(
            @Body WeChatQualificationuploadReq req);

    /**
     * 上传图片V2
     * 接口英文名：img_uploadv2
     * 本接口上传的图片不适用于所有场景。仅当其他接口明确要求使用本接口上传图片时，方可使用。 本接口频率限制：5000/min
     */
    @POST("shop/ec/basics/img/uploadv2")
    WeChatImgUploadv2Resp imgUploadv2(
            @Query("scene_type") Integer sceneType,
            @Query("upload_type") Integer uploadType,
            @Body WeChatImgUploadv2Req req);

    /**
     * 申请上传视频
     * 接口英文名：video_initupload
     * 本接口上传的视频不适用于所有场景。仅当其他接口明确要求使用本接口上传视频时，方可使用。 申请上传接口启动视频上传流程，并为该视频分配用于关联本次上传流程的video_upload_key
     */
    @POST("shop/ec/basics/video/initupload")
    WeChatVideoInituploadResp videoInitupload(
            @Body WeChatVideoInituploadReq req);

    /**
     * 上传视频数据分块
     * 接口英文名：video_uploadpart
     * 分块上传文件数据，分块大小目前支持为1M ~ 2MB。可乱序并发，重入覆盖。在 initupload 获取 video_upload_key 后发起。可以并发上传多个分块，提高上传速度
     */
    @POST("shop/ec/basics/video/uploadpart")
    WeChatVideoUploadpartResp videoUploadpart(
            @Query("video_upload_key") String videoUploadKey,
            @Query("partnum") Integer partnum,
            @Body WeChatVideoUploadpartReq req);

    /**
     * 完成视频上传
     * 接口英文名：video_finishupload
     * 分块上传的第三步，主要是对已经上传的分片进行检查，保证连续且SHA匹配，完成整个上传流程。
     */
    @POST("shop/ec/basics/video/finishupload")
    okhttp3.ResponseBody videoFinishupload(
            @Body WeChatVideoFinishuploadReq req);

    /**
     * 获取上传后的视频临时URL
     * 接口英文名：video_getplayinfo
     * 完成上传后轮询该接口获取视频临时URL，获取后可将该URL提交到相关接口，URL失效后仍不影响提交。
     */
    @GET("shop/ec/basics/video/getplayinfo")
    WeChatVideoGetplayinfoResp videoGetplayinfo(
            @Query("video_upload_key") String videoUploadKey);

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

    class WeChatImgUploadReq {
        /**
         * upload_type=1时必填，图片url，该参数为 POST包请求参数
         * 非必填
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * upload_type=0时必填，图片文件buffer
         * 非必填
         */
        @JsonProperty("media")
        private String media;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatImgUploadRespPicFile {
        /**
         * media_id
         */
        @JsonProperty("media_id")
        private String mediaId;
        /**
         * 支付 media_id
         */
        @JsonProperty("pay_media_id")
        private String payMediaId;
        /**
         * 图片 url
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getPayMediaId() {
            return payMediaId;
        }

        public void setPayMediaId(String payMediaId) {
            this.payMediaId = payMediaId;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatImgUploadResp extends WeChatBaseResp {
        /**
         * 图片信息
         */
        @JsonProperty("pic_file")
        private WeChatImgUploadRespPicFile picFile;

        public WeChatImgUploadRespPicFile getPicFile() {
            return picFile;
        }

        public void setPicFile(WeChatImgUploadRespPicFile picFile) {
            this.picFile = picFile;
        }
    }

    class WeChatGetdatabymediaidResp extends WeChatBaseResp {
    }

    class WeChatQualificationuploadReq {
        /**
         * 资质图片文件file
         */
        @JsonProperty("media")
        private String media;

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatQualificationuploadRespData {
        /**
         * 文件file_id
         */
        @JsonProperty("file_id")
        private String fileId;

        public String getFileId() {
            return fileId;
        }

        public void setFileId(String fileId) {
            this.fileId = fileId;
        }
    }

    class WeChatQualificationuploadResp extends WeChatBaseResp {
        /**
         * 文件信息
         */
        @JsonProperty("data")
        private WeChatQualificationuploadRespData data;

        public WeChatQualificationuploadRespData getData() {
            return data;
        }

        public void setData(WeChatQualificationuploadRespData data) {
            this.data = data;
        }
    }

    class WeChatImgUploadv2Req {
        /**
         * upload_type=1时必填，图片url
         * 非必填
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * upload_type=0时必填，图片文件buffer
         * 非必填
         */
        @JsonProperty("media")
        private String media;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatImgUploadv2RespImgInfo {
        /**
         * 图片 url
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatImgUploadv2Resp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("img_info")
        private WeChatImgUploadv2RespImgInfo imgInfo;

        public WeChatImgUploadv2RespImgInfo getImgInfo() {
            return imgInfo;
        }

        public void setImgInfo(WeChatImgUploadv2RespImgInfo imgInfo) {
            this.imgInfo = imgInfo;
        }
    }

    class WeChatVideoInituploadReq {
        /**
         * 上传场景类型
         */
        @JsonProperty("scene_type")
        private Integer sceneType;
        /**
         * 文件类型
         */
        @JsonProperty("file_type")
        private String fileType;
        /**
         * 文件大小，单位：字节
         */
        @JsonProperty("file_size")
        private Integer fileSize;

        public Integer getSceneType() {
            return sceneType;
        }

        public void setSceneType(Integer sceneType) {
            this.sceneType = sceneType;
        }

        public String getFileType() {
            return fileType;
        }

        public void setFileType(String fileType) {
            this.fileType = fileType;
        }

        public Integer getFileSize() {
            return fileSize;
        }

        public void setFileSize(Integer fileSize) {
            this.fileSize = fileSize;
        }
    }

    class WeChatVideoInituploadRespData {
        /**
         * 用于关联本次上传流程
         */
        @JsonProperty("video_upload_key")
        private String videoUploadKey;

        public String getVideoUploadKey() {
            return videoUploadKey;
        }

        public void setVideoUploadKey(String videoUploadKey) {
            this.videoUploadKey = videoUploadKey;
        }
    }

    class WeChatVideoInituploadResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("data")
        private WeChatVideoInituploadRespData data;

        public WeChatVideoInituploadRespData getData() {
            return data;
        }

        public void setData(WeChatVideoInituploadRespData data) {
            this.data = data;
        }
    }

    class WeChatVideoUploadpartReq {
        /**
         * 视频文件分块buffer
         */
        @JsonProperty("media")
        private String media;

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatVideoUploadpartRespData {
        /**
         * 服务端计算的分片SHA1，需在 finishupload 时传回
         */
        @JsonProperty("part_sha")
        private String partSha;

        public String getPartSha() {
            return partSha;
        }

        public void setPartSha(String partSha) {
            this.partSha = partSha;
        }
    }

    class WeChatVideoUploadpartResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("data")
        private WeChatVideoUploadpartRespData data;

        public WeChatVideoUploadpartRespData getData() {
            return data;
        }

        public void setData(WeChatVideoUploadpartRespData data) {
            this.data = data;
        }
    }

    class WeChatVideoFinishuploadReqFinishParts {
        /**
         * 分块编号，从1开始
         */
        @JsonProperty("partnum")
        private Integer partnum;
        /**
         * 用于服务端进行 partNum 对应的已上传分块数据一致性校验，从
         * video_uploadpart 接口回包中获取
         */
        @JsonProperty("part_sha")
        private String partSha;

        public Integer getPartnum() {
            return partnum;
        }

        public void setPartnum(Integer partnum) {
            this.partnum = partnum;
        }

        public String getPartSha() {
            return partSha;
        }

        public void setPartSha(String partSha) {
            this.partSha = partSha;
        }
    }

    class WeChatVideoFinishuploadReq {
        /**
         * 通过video_initupload接口获取
         */
        @JsonProperty("video_upload_key")
        private String videoUploadKey;
        /**
         * 文件分片列表，按分块偏移从小到大排列，并且上传块编号连续。
         */
        @JsonProperty("finish_parts")
        private List<WeChatVideoFinishuploadReqFinishParts> finishParts;

        public String getVideoUploadKey() {
            return videoUploadKey;
        }

        public void setVideoUploadKey(String videoUploadKey) {
            this.videoUploadKey = videoUploadKey;
        }

        public List<WeChatVideoFinishuploadReqFinishParts> getFinishParts() {
            return finishParts;
        }

        public void setFinishParts(List<WeChatVideoFinishuploadReqFinishParts> finishParts) {
            this.finishParts = finishParts;
        }
    }

    class WeChatVideoGetplayinfoRespData {
        /**
         * 视频临时URL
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

    class WeChatVideoGetplayinfoResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("data")
        private WeChatVideoGetplayinfoRespData data;

        public WeChatVideoGetplayinfoRespData getData() {
            return data;
        }

        public void setData(WeChatVideoGetplayinfoRespData data) {
            this.data = data;
        }
    }
}
