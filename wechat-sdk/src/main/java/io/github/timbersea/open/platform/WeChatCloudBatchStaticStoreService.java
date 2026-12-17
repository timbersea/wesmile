package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 静态网页管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudBatchStaticStoreService {

    /**
     * 查看静态网站状态
     * 接口英文名：getStaticStore
     * 通过本接口可以查看静态网站状态，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/describestaticstore")
    WeChatGetStaticStoreResp getStaticStore(
            @Body WeChatGetStaticStoreReq req);

    /**
     * 开通静态网站
     * 接口英文名：createStaticStore
     * 通过本接口可以开通静态网站，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/createstaticstore")
    WeChatCreateStaticStoreResp createStaticStore(
            @Body WeChatCreateStaticStoreReq req);

    /**
     * 获取上传静态网站文件链接
     * 接口英文名：getUploadStaticStoreFile
     * 通过本接口可以获取上传静态网站文件链接，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/staticuploadfile")
    WeChatGetUploadStaticStoreFileResp getUploadStaticStoreFile(
            @Body WeChatGetUploadStaticStoreFileReq req);

    /**
     * 获取静态网站文件列表
     * 接口英文名：getStaticStoreFile
     * 通过本接口可以配置获取静态网站文件列表，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/staticfilelist")
    WeChatGetStaticStoreFileResp getStaticStoreFile(
            @Body WeChatGetStaticStoreFileReq req);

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

    class WeChatGetStaticStoreReq {
        /**
         * 环境id
         */
        @JsonProperty("env")
        private String env;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }
    }

    class WeChatGetStaticStoreRespData {
        /**
         * 环境名称
         */
        @JsonProperty("env")
        private String env;
        /**
         * 静态域名
         */
        @JsonProperty("domain")
        private String domain;
        /**
         * COS桶
         */
        @JsonProperty("bucket")
        private String bucket;
        /**
         * 所在区域
         */
        @JsonProperty("regoin")
        private String regoin;
        /**
         * 状态
         */
        @JsonProperty("status")
        private String status;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getDomain() {
            return domain;
        }

        public void setDomain(String domain) {
            this.domain = domain;
        }

        public String getBucket() {
            return bucket;
        }

        public void setBucket(String bucket) {
            this.bucket = bucket;
        }

        public String getRegoin() {
            return regoin;
        }

        public void setRegoin(String regoin) {
            this.regoin = regoin;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetStaticStoreResp extends WeChatBaseResp {
        /**
         * 数据
         */
        @JsonProperty("data")
        private List<WeChatGetStaticStoreRespData> data;

        public List<WeChatGetStaticStoreRespData> getData() {
            return data;
        }

        public void setData(List<WeChatGetStaticStoreRespData> data) {
            this.data = data;
        }
    }

    class WeChatCreateStaticStoreReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }
    }

    class WeChatCreateStaticStoreResp extends WeChatBaseResp {
    }

    class WeChatGetUploadStaticStoreFileReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 上传文件路径
         */
        @JsonProperty("filename")
        private String filename;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFilename() {
            return filename;
        }

        public void setFilename(String filename) {
            this.filename = filename;
        }
    }

    class WeChatGetUploadStaticStoreFileResp extends WeChatBaseResp {
        /**
         * 上传链接
         */
        @JsonProperty("signed_url")
        private String signedUrl;
        /**
         * x-cos-security-token的值
         */
        @JsonProperty("token")
        private String token;

        public String getSignedUrl() {
            return signedUrl;
        }

        public void setSignedUrl(String signedUrl) {
            this.signedUrl = signedUrl;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }
    }

    class WeChatGetStaticStoreFileReq {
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

    class WeChatGetStaticStoreFileRespContents {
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

    class WeChatGetStaticStoreFileResp extends WeChatBaseResp {
        /**
         * 文件信息
         */
        @JsonProperty("contents")
        private List<WeChatGetStaticStoreFileRespContents> contents;
        /**
         * 返回内容是否被截断
         */
        @JsonProperty("is_truncated")
        private Boolean isTruncated;

        public List<WeChatGetStaticStoreFileRespContents> getContents() {
            return contents;
        }

        public void setContents(List<WeChatGetStaticStoreFileRespContents> contents) {
            this.contents = contents;
        }

        public Boolean getIsTruncated() {
            return isTruncated;
        }

        public void setIsTruncated(Boolean isTruncated) {
            this.isTruncated = isTruncated;
        }
    }
}
