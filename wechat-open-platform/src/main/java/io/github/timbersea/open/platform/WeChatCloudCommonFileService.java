package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 文件管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonFileService {

    /**
     * 获取文件上传链接
     * 接口英文名：getUploadTcbFileLink
     * 通过本接口可以获取文件上传链接。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/uploadfile")
    WeChatGetUploadTcbFileLinkResp getUploadTcbFileLink(
            @Body WeChatGetUploadTcbFileLinkReq req);

    /**
     * 获取文件下载链接
     * 接口英文名：getDownloadTcbFileLink
     * 通过本接口可以获取文件下载链接.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/batchdownloadfile")
    WeChatGetDownloadTcbFileLinkResp getDownloadTcbFileLink(
            @Body WeChatGetDownloadTcbFileLinkReq req);

    /**
     * 删除文件
     * 接口英文名：deleteTcbCloudFile
     * 通过本接口可以删除文件.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/batchdeletefile")
    WeChatDeleteTcbCloudFileResp deleteTcbCloudFile(
            @Body WeChatDeleteTcbCloudFileReq req);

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

    class WeChatGetUploadTcbFileLinkReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 上传路径
         */
        @JsonProperty("path")
        private String path;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }
    }

    class WeChatGetUploadTcbFileLinkResp extends WeChatBaseResp {
        /**
         * 上传url
         */
        @JsonProperty("url")
        private String url;
        /**
         * token
         */
        @JsonProperty("token")
        private String token;
        /**
         * authorization
         */
        @JsonProperty("authorization")
        private String authorization;
        /**
         * 文件ID
         */
        @JsonProperty("file_id")
        private String fileId;
        /**
         * cos文件ID
         */
        @JsonProperty("cos_file_id")
        private String cosFileId;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getAuthorization() {
            return authorization;
        }

        public void setAuthorization(String authorization) {
            this.authorization = authorization;
        }

        public String getFileId() {
            return fileId;
        }

        public void setFileId(String fileId) {
            this.fileId = fileId;
        }

        public String getCosFileId() {
            return cosFileId;
        }

        public void setCosFileId(String cosFileId) {
            this.cosFileId = cosFileId;
        }
    }

    class WeChatGetDownloadTcbFileLinkReqFileList {
        /**
         * 文件id
         */
        @JsonProperty("fileid")
        private String fileid;
        /**
         * 下载链接有效期
         */
        @JsonProperty("max_age")
        private Integer maxAge;
        /**
         * 下载链接
         */
        @JsonProperty("download_url")
        private String downloadUrl;
        /**
         * 状态码
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 该文件错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getFileid() {
            return fileid;
        }

        public void setFileid(String fileid) {
            this.fileid = fileid;
        }

        public Integer getMaxAge() {
            return maxAge;
        }

        public void setMaxAge(Integer maxAge) {
            this.maxAge = maxAge;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatGetDownloadTcbFileLinkReq {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;
        /**
         * 文件列表
         */
        @JsonProperty("file_list")
        private List<WeChatGetDownloadTcbFileLinkReqFileList> fileList;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<WeChatGetDownloadTcbFileLinkReqFileList> getFileList() {
            return fileList;
        }

        public void setFileList(List<WeChatGetDownloadTcbFileLinkReqFileList> fileList) {
            this.fileList = fileList;
        }
    }

    class WeChatGetDownloadTcbFileLinkRespFileList {
        /**
         * 文件id
         */
        @JsonProperty("fileid")
        private String fileid;
        /**
         * 下载链接有效期
         */
        @JsonProperty("max_age")
        private Integer maxAge;
        /**
         * 下载链接
         */
        @JsonProperty("download_url")
        private String downloadUrl;
        /**
         * 状态码
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 该文件错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getFileid() {
            return fileid;
        }

        public void setFileid(String fileid) {
            this.fileid = fileid;
        }

        public Integer getMaxAge() {
            return maxAge;
        }

        public void setMaxAge(Integer maxAge) {
            this.maxAge = maxAge;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatGetDownloadTcbFileLinkResp extends WeChatBaseResp {
        /**
         * 文件列表
         */
        @JsonProperty("file_list")
        private List<WeChatGetDownloadTcbFileLinkRespFileList> fileList;

        public List<WeChatGetDownloadTcbFileLinkRespFileList> getFileList() {
            return fileList;
        }

        public void setFileList(List<WeChatGetDownloadTcbFileLinkRespFileList> fileList) {
            this.fileList = fileList;
        }
    }

    class WeChatDeleteTcbCloudFileReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 文件 ID 列表
         */
        @JsonProperty("fileid_list")
        private List<Integer> fileidList;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<Integer> getFileidList() {
            return fileidList;
        }

        public void setFileidList(List<Integer> fileidList) {
            this.fileidList = fileidList;
        }
    }

    class WeChatDeleteTcbCloudFileRespDeleteList {
        /**
         * 文件id
         */
        @JsonProperty("fileid")
        private String fileid;
        /**
         * 状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getFileid() {
            return fileid;
        }

        public void setFileid(String fileid) {
            this.fileid = fileid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatDeleteTcbCloudFileResp extends WeChatBaseResp {
        /**
         * 文件列表
         */
        @JsonProperty("delete_list")
        private List<WeChatDeleteTcbCloudFileRespDeleteList> deleteList;

        public List<WeChatDeleteTcbCloudFileRespDeleteList> getDeleteList() {
            return deleteList;
        }

        public void setDeleteList(List<WeChatDeleteTcbCloudFileRespDeleteList> deleteList) {
            this.deleteList = deleteList;
        }
    }
}
