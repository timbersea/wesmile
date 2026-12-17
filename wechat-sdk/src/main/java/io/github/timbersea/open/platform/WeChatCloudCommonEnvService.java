package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 环境管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonEnvService {

    /**
     * 创建云环境
     * 接口英文名：createEnv
     * 通过本接口可以创建云环境。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/createenvandresource")
    WeChatCreateEnvResp createEnv(
            @Body WeChatCreateEnvReq req);

    /**
     * 获取云环境
     * 接口英文名：getEnvInfo
     * 通过本接口可以获取已有的云环境信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/getenvinfo")
    WeChatGetEnvInfoResp getEnvInfo(
            @Body WeChatGetEnvInfoReq req);

    /**
     * 环境共享
     * 接口英文名：shareEnv
     * 通过本接口可以环境共享。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/shareenv")
    WeChatShareEnvResp shareEnv(
            @Body WeChatShareEnvReq req);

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

    class WeChatCreateEnvReq {
        /**
         * 参数值CreatePostpayPackage
         */
        @JsonProperty("type")
        private String type;
        /**
         * 环境别名
         */
        @JsonProperty("alias")
        private String alias;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAlias() {
            return alias;
        }

        public void setAlias(String alias) {
            this.alias = alias;
        }
    }

    class WeChatCreateEnvResp extends WeChatBaseResp {
        /**
         * 环境id
         */
        @JsonProperty("envid")
        private String envid;

        public String getEnvid() {
            return envid;
        }

        public void setEnvid(String envid) {
            this.envid = envid;
        }
    }

    class WeChatGetEnvInfoReq {
        /**
         * 环境id，如果传了这个参数则只返回该环境的相关信息
         * 非必填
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

    class WeChatGetEnvInfoRespInfoList {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 环境别名
         */
        @JsonProperty("alias")
        private String alias;
        /**
         * 开通时间
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 最后修改时间
         */
        @JsonProperty("update_time")
        private String updateTime;
        /**
         * 环境状态
         */
        @JsonProperty("status")
        private String status;
        /**
         * 产品套餐ID
         */
        @JsonProperty("package_id")
        private String packageId;
        /**
         * 产品套餐中文名
         */
        @JsonProperty("package_name")
        private String packageName;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getAlias() {
            return alias;
        }

        public void setAlias(String alias) {
            this.alias = alias;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getPackageId() {
            return packageId;
        }

        public void setPackageId(String packageId) {
            this.packageId = packageId;
        }

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }
    }

    class WeChatGetEnvInfoResp extends WeChatBaseResp {
        /**
         * 环境信息
         */
        @JsonProperty("info_list")
        private List<WeChatGetEnvInfoRespInfoList> infoList;

        public List<WeChatGetEnvInfoRespInfoList> getInfoList() {
            return infoList;
        }

        public void setInfoList(List<WeChatGetEnvInfoRespInfoList> infoList) {
            this.infoList = infoList;
        }
    }

    class WeChatShareEnvReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 被授权账号id
         */
        @JsonProperty("appid")
        private String appid;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatShareEnvResp extends WeChatBaseResp {
    }
}
