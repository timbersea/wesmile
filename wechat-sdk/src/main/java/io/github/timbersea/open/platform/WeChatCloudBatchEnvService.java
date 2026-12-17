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
public interface WeChatCloudBatchEnvService {

    /**
     * 转换云环境
     * 接口英文名：changeTcbEnv
     * 通过本接口可以将腾讯云控制台创建的环境变更为微信小程序的环境。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("tcb/modifyenv")
    WeChatChangeTcbEnvResp changeTcbEnv(
            @Body WeChatChangeTcbEnvReq req);

    /**
     * 管理微信令牌权限
     * 接口英文名：setCloudAccessToken
     * 通过本接口可以开启或关闭cloudbase_access_token的使用权限。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/usecloudaccesstoken")
    WeChatSetCloudAccessTokenResp setCloudAccessToken(
            @Body WeChatSetCloudAccessTokenReq req);

    /**
     * 查询环境共享信息
     * 接口英文名：getShareCloudbaseEnv
     * 通过本接口可以批量查询小程序被共享的环境id。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchgetenvid")
    WeChatGetShareCloudbaseEnvResp getShareCloudbaseEnv(
            @Body WeChatGetShareCloudbaseEnvReq req);

    /**
     * 获取环境信息
     * 接口英文名：getTcbEnvList
     * 通过本接口可以获取环境列表。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/describeenvs")
    WeChatGetTcbEnvListResp getTcbEnvList();

    /**
     * 创建环境
     * 接口英文名：createTcbEnv
     * 通过本接口可以创建环境。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/createenv")
    WeChatCreateTcbEnvResp createTcbEnv(
            @Body WeChatCreateTcbEnvReq req);

    /**
     * 环境共享
     * 接口英文名：shareCloudbaseEnv
     * 通过本接口可以将环境共享给小程序（也称将小程序与环境绑定）。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchshareenv")
    WeChatShareCloudbaseEnvResp shareCloudbaseEnv(
            @Body WeChatShareCloudbaseEnvReq req);

    /**
     * 解除环境共享关联关系
     * 接口英文名：unshareCloudbaseEnv
     * 通过本接口可以解除和对应小程序环境共享关联关系（也称将小程序解除环境绑定）。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/batchunshareenv")
    WeChatUnshareCloudbaseEnvResp unshareCloudbaseEnv(
            @Body WeChatUnshareCloudbaseEnvReq req);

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

    class WeChatChangeTcbEnvReq {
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

    class WeChatChangeTcbEnvResp extends WeChatBaseResp {
    }

    class WeChatSetCloudAccessTokenReq {
        /**
         * 可选get或者set
         */
        @JsonProperty("action")
        private String action;
        /**
         * true表示开启，false表示关闭。全局配置，action=set时必填。
         */
        @JsonProperty("open")
        private Boolean open;
        /**
         * api白名单，action=set时必填。
         */
        @JsonProperty("api_whitelist")
        private List<String> apiWhitelist;
        /**
         * 环境 id , 白名单为环境维度配置
         */
        @JsonProperty("env")
        private String env;
        /**
         * 版本号，action=set时必填
         */
        @JsonProperty("version")
        private Integer version;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public Boolean getOpen() {
            return open;
        }

        public void setOpen(Boolean open) {
            this.open = open;
        }

        public List<String> getApiWhitelist() {
            return apiWhitelist;
        }

        public void setApiWhitelist(List<String> apiWhitelist) {
            this.apiWhitelist = apiWhitelist;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatSetCloudAccessTokenResp extends WeChatBaseResp {
        /**
         * 开启/关闭，action=get时返回
         */
        @JsonProperty("open")
        private Boolean open;
        /**
         * api白名单，action=get时返回
         */
        @JsonProperty("api_whitelist")
        private List<String> apiWhitelist;
        /**
         * 版本号，action=get时返回
         */
        @JsonProperty("version")
        private Integer version;

        public Boolean getOpen() {
            return open;
        }

        public void setOpen(Boolean open) {
            this.open = open;
        }

        public List<String> getApiWhitelist() {
            return apiWhitelist;
        }

        public void setApiWhitelist(List<String> apiWhitelist) {
            this.apiWhitelist = apiWhitelist;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatGetShareCloudbaseEnvReq {
        /**
         * 要查询的appid
         */
        @JsonProperty("appids")
        private List<String> appids;
        /**
         * 请求环境源，填 1，表示云托管环境
         */
        @JsonProperty("source_type")
        private Integer sourceType;

        public List<String> getAppids() {
            return appids;
        }

        public void setAppids(List<String> appids) {
            this.appids = appids;
        }

        public Integer getSourceType() {
            return sourceType;
        }

        public void setSourceType(Integer sourceType) {
            this.sourceType = sourceType;
        }
    }

    class WeChatGetShareCloudbaseEnvRespRelationData {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 环境ID
         */
        @JsonProperty("env_list")
        private List<String> envList;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public List<String> getEnvList() {
            return envList;
        }

        public void setEnvList(List<String> envList) {
            this.envList = envList;
        }
    }

    class WeChatGetShareCloudbaseEnvRespErrList {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatGetShareCloudbaseEnvResp extends WeChatBaseResp {
        /**
         * 关系数据
         */
        @JsonProperty("relation_data")
        private List<WeChatGetShareCloudbaseEnvRespRelationData> relationData;
        /**
         * 错误信息
         */
        @JsonProperty("err_list")
        private List<WeChatGetShareCloudbaseEnvRespErrList> errList;

        public List<WeChatGetShareCloudbaseEnvRespRelationData> getRelationData() {
            return relationData;
        }

        public void setRelationData(List<WeChatGetShareCloudbaseEnvRespRelationData> relationData) {
            this.relationData = relationData;
        }

        public List<WeChatGetShareCloudbaseEnvRespErrList> getErrList() {
            return errList;
        }

        public void setErrList(List<WeChatGetShareCloudbaseEnvRespErrList> errList) {
            this.errList = errList;
        }
    }

    class WeChatGetTcbEnvListRespInfoList {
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
         * 创建时间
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
         * tcb产品套餐ID
         */
        @JsonProperty("package_id")
        private String packageId;
        /**
         * 套餐中文名称
         */
        @JsonProperty("package_name")
        private String packageName;
        /**
         * 数据库示例ID
         */
        @JsonProperty("dbinstance_id")
        private String dbinstanceId;
        /**
         * 静态存储ID
         */
        @JsonProperty("bucket_id")
        private String bucketId;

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

        public String getDbinstanceId() {
            return dbinstanceId;
        }

        public void setDbinstanceId(String dbinstanceId) {
            this.dbinstanceId = dbinstanceId;
        }

        public String getBucketId() {
            return bucketId;
        }

        public void setBucketId(String bucketId) {
            this.bucketId = bucketId;
        }
    }

    class WeChatGetTcbEnvListResp extends WeChatBaseResp {
        /**
         * 数据
         */
        @JsonProperty("info_list")
        private List<WeChatGetTcbEnvListRespInfoList> infoList;

        public List<WeChatGetTcbEnvListRespInfoList> getInfoList() {
            return infoList;
        }

        public void setInfoList(List<WeChatGetTcbEnvListRespInfoList> infoList) {
            this.infoList = infoList;
        }
    }

    class WeChatCreateTcbEnvReq {
        /**
         * 环境别名，要以a-z开头，不能包含 a-zA-z0-9- 以外的字符
         */
        @JsonProperty("alias")
        private String alias;
        /**
         * 环境类型：run
         */
        @JsonProperty("EnvType")
        private String envType;

        public String getAlias() {
            return alias;
        }

        public void setAlias(String alias) {
            this.alias = alias;
        }

        public String getEnvType() {
            return envType;
        }

        public void setEnvType(String envType) {
            this.envType = envType;
        }
    }

    class WeChatCreateTcbEnvResp extends WeChatBaseResp {
        /**
         * 后付费订单号
         */
        @JsonProperty("tranid")
        private String tranid;
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;

        public String getTranid() {
            return tranid;
        }

        public void setTranid(String tranid) {
            this.tranid = tranid;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }
    }

    class WeChatShareCloudbaseEnvReqData {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * appid列表
         */
        @JsonProperty("appids")
        private List<String> appids;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<String> getAppids() {
            return appids;
        }

        public void setAppids(List<String> appids) {
            this.appids = appids;
        }
    }

    class WeChatShareCloudbaseEnvReq {
        /**
         * 共享信息
         */
        @JsonProperty("data")
        private List<WeChatShareCloudbaseEnvReqData> data;
        /**
         * 请求环境源（云开发、云托管填不同的值，参考枚举）
         */
        @JsonProperty("source_type")
        private Integer sourceType;

        public List<WeChatShareCloudbaseEnvReqData> getData() {
            return data;
        }

        public void setData(List<WeChatShareCloudbaseEnvReqData> data) {
            this.data = data;
        }

        public Integer getSourceType() {
            return sourceType;
        }

        public void setSourceType(Integer sourceType) {
            this.sourceType = sourceType;
        }
    }

    class WeChatShareCloudbaseEnvRespErrList {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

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

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatShareCloudbaseEnvRespMsgInfoList {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 确认信息 url
         */
        @JsonProperty("url")
        private String url;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatShareCloudbaseEnvResp extends WeChatBaseResp {
        /**
         * 错误信息
         */
        @JsonProperty("err_list")
        private List<WeChatShareCloudbaseEnvRespErrList> errList;
        /**
         * 确认信息
         */
        @JsonProperty("msg_info_list")
        private List<WeChatShareCloudbaseEnvRespMsgInfoList> msgInfoList;

        public List<WeChatShareCloudbaseEnvRespErrList> getErrList() {
            return errList;
        }

        public void setErrList(List<WeChatShareCloudbaseEnvRespErrList> errList) {
            this.errList = errList;
        }

        public List<WeChatShareCloudbaseEnvRespMsgInfoList> getMsgInfoList() {
            return msgInfoList;
        }

        public void setMsgInfoList(List<WeChatShareCloudbaseEnvRespMsgInfoList> msgInfoList) {
            this.msgInfoList = msgInfoList;
        }
    }

    class WeChatUnshareCloudbaseEnvReqData {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * appid列表
         */
        @JsonProperty("appids")
        private List<String> appids;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<String> getAppids() {
            return appids;
        }

        public void setAppids(List<String> appids) {
            this.appids = appids;
        }
    }

    class WeChatUnshareCloudbaseEnvReq {
        /**
         * 解除共享的信息
         */
        @JsonProperty("data")
        private List<WeChatUnshareCloudbaseEnvReqData> data;
        /**
         * 请求环境源，填 1，表示云托管环境
         */
        @JsonProperty("source_type")
        private Integer sourceType;

        public List<WeChatUnshareCloudbaseEnvReqData> getData() {
            return data;
        }

        public void setData(List<WeChatUnshareCloudbaseEnvReqData> data) {
            this.data = data;
        }

        public Integer getSourceType() {
            return sourceType;
        }

        public void setSourceType(Integer sourceType) {
            this.sourceType = sourceType;
        }
    }

    class WeChatUnshareCloudbaseEnvRespErrList {
        /**
         * 环境 ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;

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

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatUnshareCloudbaseEnvResp extends WeChatBaseResp {
        /**
         * 错误详情
         */
        @JsonProperty("err_list")
        private List<WeChatUnshareCloudbaseEnvRespErrList> errList;

        public List<WeChatUnshareCloudbaseEnvRespErrList> getErrList() {
            return errList;
        }

        public void setErrList(List<WeChatUnshareCloudbaseEnvRespErrList> errList) {
            this.errList = errList;
        }
    }
}
