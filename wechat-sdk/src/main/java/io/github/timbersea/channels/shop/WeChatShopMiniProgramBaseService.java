package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 微信小店 - 基础接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMiniProgramBaseService {

    /**
     * 获取文件下载链接
     * 接口英文名：getdownloadurl
     * 通过该接口可获取文件下载链接，使用链接可下载到文件的内容。
     */
    @POST("channels/ec/open/get_download_url")
    WeChatGetdownloadurlResp getdownloadurl(
            @Body WeChatGetdownloadurlReq req);

    /**
     * 上传资料
     * 接口英文名：uploadec
     * 可通过该接口上传文件，用于下单后传给商家进行定制商品发货
     */
    @POST("channels/ec/open/upload")
    WeChatUploadecResp uploadec(
            @Query("upload_type") Integer uploadType,
            @Query("openid") String openid,
            @Body WeChatUploadecReq req);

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

    class WeChatGetdownloadurlReq {
        /**
         * 下单用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户下单的订单号
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatGetdownloadurlResp extends WeChatBaseResp {
        /**
         * 链接到期时间(秒)，有效期10分钟
         */
        @JsonProperty("expire_time")
        private Integer expireTime;
        /**
         * 文件下载链接
         */
        @JsonProperty("url")
        private String url;

        public Integer getExpireTime() {
            return expireTime;
        }

        public void setExpireTime(Integer expireTime) {
            this.expireTime = expireTime;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatUploadecReq {
        /**
         * 上传资料的用户openid（upload_type=1时必填）
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 上传文件的url，支持图片、CAD、3dMax、压缩包、PDF,Excel、Wo
         * rd等 upload_type=1时必填，支持<50M大小的文件
         * 非必填
         */
        @JsonProperty("file_url")
        private String fileUrl;
        /**
         * 上传的资料文件内容，支持图片、CAD、3dMax、压缩包、PDF、Exc
         * el、Word等 upload_type=0时必填，支持<10M大小的文件
         * 非必填
         */
        @JsonProperty("file")
        private String file;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getFileUrl() {
            return fileUrl;
        }

        public void setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
        }

        public String getFile() {
            return file;
        }

        public void setFile(String file) {
            this.file = file;
        }
    }

    class WeChatUploadecResp extends WeChatBaseResp {
        /**
         * 文件media_id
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
}
