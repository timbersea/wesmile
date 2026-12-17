package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 存储管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudBatchStorageService {

    /**
     * 获取上传文件链接
     * 接口英文名：getUploadFileLink
     * 通过本接口可以获取上传文件链接，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/uploadfile")
    WeChatGetUploadFileLinkResp getUploadFileLink(
            @Body WeChatGetUploadFileLinkReq req);

    /**
     * 删除文件
     * 接口英文名：deleteTcbFile
     * 通过本接口可以删除云开发环境内云存储的文件，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchdeletefile")
    WeChatDeleteTcbFileResp deleteTcbFile(
            @Body WeChatDeleteTcbFileReq req);

    /**
     * 获取文件列表
     * 接口英文名：getTcbFile
     * 通过本接口可以查看文件列表，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/getbucket")
    WeChatGetTcbFileResp getTcbFile(
            @Body WeChatGetTcbFileReq req);

    /**
     * 获取下载文件链接
     * 接口英文名：getDownloadFileLink
     * 通过本接口可以获取下载文件链接，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchdownloadfile")
    WeChatGetDownloadFileLinkResp getDownloadFileLink(
            @Body WeChatGetDownloadFileLinkReq req);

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

    class WeChatGetUploadFileLinkReq {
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

    class WeChatGetUploadFileLinkResp extends WeChatBaseResp {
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
    }

    class WeChatDeleteTcbFileReq {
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

    class WeChatDeleteTcbFileRespDeleteList {
        /**
         * 文件ID
         */
        @JsonProperty("fileid")
        private String fileid;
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

    class WeChatDeleteTcbFileResp extends WeChatBaseResp {
        /**
         * 文件列表
         */
        @JsonProperty("delete_list")
        private List<WeChatDeleteTcbFileRespDeleteList> deleteList;

        public List<WeChatDeleteTcbFileRespDeleteList> getDeleteList() {
            return deleteList;
        }

        public void setDeleteList(List<WeChatDeleteTcbFileRespDeleteList> deleteList) {
            this.deleteList = deleteList;
        }
    }

    class WeChatGetTcbFileReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 前缀匹配，用来规定返回的文件前缀地址
         * 非必填
         */
        @JsonProperty("prefix")
        private String prefix;
        /**
         * 定界符为一个符号，如果有 Prefix，则将 Prefix 到 delimiter
         * 之间的相同路径归为一类，定义为 Common Prefix，然后列出所有
         * Common Prefix。如果没有 Prefix，则从路径起点开始
         * 非必填
         */
        @JsonProperty("delimiter")
        private String delimiter;
        /**
         * 默认以 UTF-8 二进制顺序列出条目，所有列出条目从marker开始
         * 非必填
         */
        @JsonProperty("marker")
        private String marker;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public String getDelimiter() {
            return delimiter;
        }

        public void setDelimiter(String delimiter) {
            this.delimiter = delimiter;
        }

        public String getMarker() {
            return marker;
        }

        public void setMarker(String marker) {
            this.marker = marker;
        }
    }

    class WeChatGetTcbFileRespContents {
        /**
         * 文件名称
         */
        @JsonProperty("key")
        private String key;
        /**
         * 上次修改时间
         */
        @JsonProperty("last_modified")
        private String lastModified;
        /**
         * 文件的md5
         */
        @JsonProperty("md5")
        private String md5;
        /**
         * 文件大小
         */
        @JsonProperty("size")
        private String size;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getLastModified() {
            return lastModified;
        }

        public void setLastModified(String lastModified) {
            this.lastModified = lastModified;
        }

        public String getMd5() {
            return md5;
        }

        public void setMd5(String md5) {
            this.md5 = md5;
        }

        public String getSize() {
            return size;
        }

        public void setSize(String size) {
            this.size = size;
        }
    }

    class WeChatGetTcbFileResp extends WeChatBaseResp {
        /**
         * 文件信息
         */
        @JsonProperty("contents")
        private List<WeChatGetTcbFileRespContents> contents;
        /**
         * 返回内容是否被截断
         */
        @JsonProperty("is_truncated")
        private Boolean isTruncated;

        public List<WeChatGetTcbFileRespContents> getContents() {
            return contents;
        }

        public void setContents(List<WeChatGetTcbFileRespContents> contents) {
            this.contents = contents;
        }

        public Boolean getIsTruncated() {
            return isTruncated;
        }

        public void setIsTruncated(Boolean isTruncated) {
            this.isTruncated = isTruncated;
        }
    }

    class WeChatGetDownloadFileLinkReqFileList {
        /**
         * 文件ID
         */
        @JsonProperty("fileid")
        private String fileid;
        /**
         * 下载链接有效期
         */
        @JsonProperty("max_age")
        private Integer maxAge;
        /**
         * 下载url
         */
        @JsonProperty("download_url")
        private String downloadUrl;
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

    class WeChatGetDownloadFileLinkReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 文件列表
         */
        @JsonProperty("file_list")
        private List<WeChatGetDownloadFileLinkReqFileList> fileList;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<WeChatGetDownloadFileLinkReqFileList> getFileList() {
            return fileList;
        }

        public void setFileList(List<WeChatGetDownloadFileLinkReqFileList> fileList) {
            this.fileList = fileList;
        }
    }

    class WeChatGetDownloadFileLinkRespFileList {
        /**
         * 文件ID
         */
        @JsonProperty("fileid")
        private String fileid;
        /**
         * 下载链接有效期
         */
        @JsonProperty("max_age")
        private Integer maxAge;
        /**
         * 下载url
         */
        @JsonProperty("download_url")
        private String downloadUrl;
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

    class WeChatGetDownloadFileLinkResp extends WeChatBaseResp {
        /**
         * 文件列表
         */
        @JsonProperty("file_list")
        private List<WeChatGetDownloadFileLinkRespFileList> fileList;

        public List<WeChatGetDownloadFileLinkRespFileList> getFileList() {
            return fileList;
        }

        public void setFileList(List<WeChatGetDownloadFileLinkRespFileList> fileList) {
            this.fileList = fileList;
        }
    }
}
