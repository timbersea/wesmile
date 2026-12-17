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
public interface WeChatCloudRunEnvService {

    /**
     * 获取环境信息
     * 接口英文名：getWxCloudBaseRunEnvs
     * 通过本接口可以查询微信云托管环境信息。 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/describecloudbaserunenvs")
    WeChatGetWxCloudBaseRunEnvsResp getWxCloudBaseRunEnvs();

    /**
     * 创建云托管环境
     * 接口英文名：createCloudbaseEnv
     * 通过本接口可以创建微信云托管环境，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/createcloudbaserunenv")
    WeChatCreateCloudbaseEnvResp createCloudbaseEnv(
            @Body WeChatCreateCloudbaseEnvReq req);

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

    class WeChatGetWxCloudBaseRunEnvsRespEnvListDatabases {
        /**
         * 数据库唯一标识
         */
        @JsonProperty("instance_id")
        private String instanceId;
        /**
         * 状态。包含以下取值：INITIALIZING：资源初始化中RUNNING：运
         * 行中，可正常使用的状态UNUSABLE：禁用，不可用OVERDUE：资源
         * 过期
         */
        @JsonProperty("status")
        private String status;
        /**
         * 所属地域。当前支持ap-shanghai
         */
        @JsonProperty("region")
        private String region;

        public String getInstanceId() {
            return instanceId;
        }

        public void setInstanceId(String instanceId) {
            this.instanceId = instanceId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListStorages {
        /**
         * 所属地域。当前支持ap-shanghai
         */
        @JsonProperty("region")
        private String region;
        /**
         * 桶名，存储资源的唯一标识
         */
        @JsonProperty("bucket")
        private String bucket;
        /**
         * cdn 域名
         */
        @JsonProperty("cdn_domain")
        private String cdnDomain;
        /**
         * 资源所属用户的腾讯云appId
         */
        @JsonProperty("app_id")
        private String appId;

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getBucket() {
            return bucket;
        }

        public void setBucket(String bucket) {
            this.bucket = bucket;
        }

        public String getCdnDomain() {
            return cdnDomain;
        }

        public void setCdnDomain(String cdnDomain) {
            this.cdnDomain = cdnDomain;
        }

        public String getAppId() {
            return appId;
        }

        public void setAppId(String appId) {
            this.appId = appId;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListFunctions {
        /**
         * 命名空间
         */
        @JsonProperty("namespace")
        private String namespace;
        /**
         * 所属地域。当前支持ap-shanghai
         */
        @JsonProperty("region")
        private String region;

        public String getNamespace() {
            return namespace;
        }

        public void setNamespace(String namespace) {
            this.namespace = namespace;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListLogServices {
        /**
         * log名
         */
        @JsonProperty("logset_name")
        private String logsetName;
        /**
         * log-id
         */
        @JsonProperty("logset_id")
        private String logsetId;
        /**
         * topic名
         */
        @JsonProperty("topic_name")
        private String topicName;
        /**
         * topic-id
         */
        @JsonProperty("topic_id")
        private String topicId;
        /**
         * cls日志所属地域
         */
        @JsonProperty("region")
        private String region;

        public String getLogsetName() {
            return logsetName;
        }

        public void setLogsetName(String logsetName) {
            this.logsetName = logsetName;
        }

        public String getLogsetId() {
            return logsetId;
        }

        public void setLogsetId(String logsetId) {
            this.logsetId = logsetId;
        }

        public String getTopicName() {
            return topicName;
        }

        public void setTopicName(String topicName) {
            this.topicName = topicName;
        }

        public String getTopicId() {
            return topicId;
        }

        public void setTopicId(String topicId) {
            this.topicId = topicId;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListStaticStorages {
        /**
         * 静态 CDN 域名
         */
        @JsonProperty("static_domain")
        private String staticDomain;
        /**
         * 静态 CDN 默认文件夹，当前为根目录
         */
        @JsonProperty("default_dir_name")
        private String defaultDirName;
        /**
         * 资源状态(process/online/offline/init)
         */
        @JsonProperty("status")
        private String status;
        /**
         * cos所属区域
         */
        @JsonProperty("region")
        private String region;
        /**
         * bucket信息
         */
        @JsonProperty("bucket")
        private String bucket;

        public String getStaticDomain() {
            return staticDomain;
        }

        public void setStaticDomain(String staticDomain) {
            this.staticDomain = staticDomain;
        }

        public String getDefaultDirName() {
            return defaultDirName;
        }

        public void setDefaultDirName(String defaultDirName) {
            this.defaultDirName = defaultDirName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getBucket() {
            return bucket;
        }

        public void setBucket(String bucket) {
            this.bucket = bucket;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListTags {
        /**
         * 标签键
         */
        @JsonProperty("key")
        private String key;
        /**
         * 标签值
         */
        @JsonProperty("value")
        private String value;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvListCustomLogServices {
        /**
         * cls所属地域
         */
        @JsonProperty("cls_region")
        private String clsRegion;
        /**
         * cls日志集ID
         */
        @JsonProperty("cls_logset_id")
        private String clsLogsetId;
        /**
         * cls日志主题ID
         */
        @JsonProperty("cls_topic_id")
        private String clsTopicId;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getClsRegion() {
            return clsRegion;
        }

        public void setClsRegion(String clsRegion) {
            this.clsRegion = clsRegion;
        }

        public String getClsLogsetId() {
            return clsLogsetId;
        }

        public void setClsLogsetId(String clsLogsetId) {
            this.clsLogsetId = clsLogsetId;
        }

        public String getClsTopicId() {
            return clsTopicId;
        }

        public void setClsTopicId(String clsTopicId) {
            this.clsTopicId = clsTopicId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsRespEnvList {
        /**
         * 账户下该环境唯一标识
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 环境来源。包含以下取值：miniapp：微信小程序qcloud ：腾讯云
         */
        @JsonProperty("source")
        private String source;
        /**
         * 环境别名，要以 a-z 开头，不能包含 a-zA-z0-9- 以外的字符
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
         * 环境状态。包含以下取值：NORMAL：正常可用UNAVAILABLE：服务
         * 不可用，可能是尚未初始化或者初始化过程中
         */
        @JsonProperty("status")
        private String status;
        /**
         * 数据库列表
         */
        @JsonProperty("databases")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListDatabases> databases;
        /**
         * 存储列表
         */
        @JsonProperty("storages")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListStorages> storages;
        /**
         * 函数列表
         */
        @JsonProperty("functions")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListFunctions> functions;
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
         * 云日志服务列表
         */
        @JsonProperty("log_services")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListLogServices> logServices;
        /**
         * 静态资源信息
         */
        @JsonProperty("static_storages")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListStaticStorages> staticStorages;
        /**
         * 是否到期自动降为免费版
         */
        @JsonProperty("is_auto_degrade")
        private Boolean isAutoDegrade;
        /**
         * 环境渠道
         */
        @JsonProperty("env_channel")
        private String envChannel;
        /**
         * 支付方式。包含以下取值： prepayment：预付费 postpaid：后付
         * 费
         */
        @JsonProperty("pay_mode")
        private String payMode;
        /**
         * 是否为默认环境
         */
        @JsonProperty("is_default")
        private Boolean isDefault;
        /**
         * 环境所属地域
         */
        @JsonProperty("region")
        private String region;
        /**
         * 环境标签列表
         */
        @JsonProperty("tags")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListTags> tags;
        /**
         * 自定义日志服务
         */
        @JsonProperty("custom_log_services")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvListCustomLogServices> customLogServices;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getSource() {
            return source;
        }

        public void setSource(String source) {
            this.source = source;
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

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListDatabases> getDatabases() {
            return databases;
        }

        public void setDatabases(List<WeChatGetWxCloudBaseRunEnvsRespEnvListDatabases> databases) {
            this.databases = databases;
        }

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListStorages> getStorages() {
            return storages;
        }

        public void setStorages(List<WeChatGetWxCloudBaseRunEnvsRespEnvListStorages> storages) {
            this.storages = storages;
        }

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListFunctions> getFunctions() {
            return functions;
        }

        public void setFunctions(List<WeChatGetWxCloudBaseRunEnvsRespEnvListFunctions> functions) {
            this.functions = functions;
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

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListLogServices> getLogServices() {
            return logServices;
        }

        public void setLogServices(List<WeChatGetWxCloudBaseRunEnvsRespEnvListLogServices> logServices) {
            this.logServices = logServices;
        }

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListStaticStorages> getStaticStorages() {
            return staticStorages;
        }

        public void setStaticStorages(List<WeChatGetWxCloudBaseRunEnvsRespEnvListStaticStorages> staticStorages) {
            this.staticStorages = staticStorages;
        }

        public Boolean getIsAutoDegrade() {
            return isAutoDegrade;
        }

        public void setIsAutoDegrade(Boolean isAutoDegrade) {
            this.isAutoDegrade = isAutoDegrade;
        }

        public String getEnvChannel() {
            return envChannel;
        }

        public void setEnvChannel(String envChannel) {
            this.envChannel = envChannel;
        }

        public String getPayMode() {
            return payMode;
        }

        public void setPayMode(String payMode) {
            this.payMode = payMode;
        }

        public Boolean getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListTags> getTags() {
            return tags;
        }

        public void setTags(List<WeChatGetWxCloudBaseRunEnvsRespEnvListTags> tags) {
            this.tags = tags;
        }

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvListCustomLogServices> getCustomLogServices() {
            return customLogServices;
        }

        public void setCustomLogServices(List<WeChatGetWxCloudBaseRunEnvsRespEnvListCustomLogServices> customLogServices) {
            this.customLogServices = customLogServices;
        }
    }

    class WeChatGetWxCloudBaseRunEnvsResp extends WeChatBaseResp {
        /**
         * 环境列表
         */
        @JsonProperty("env_list")
        private List<WeChatGetWxCloudBaseRunEnvsRespEnvList> envList;

        public List<WeChatGetWxCloudBaseRunEnvsRespEnvList> getEnvList() {
            return envList;
        }

        public void setEnvList(List<WeChatGetWxCloudBaseRunEnvsRespEnvList> envList) {
            this.envList = envList;
        }
    }

    class WeChatCreateCloudbaseEnvReq {
        /**
         * 环境别名，要以a-z开头，不能包含 a-z,0-9,- 以外的字符
         * 非必填
         */
        @JsonProperty("alias")
        private String alias;
        /**
         * 私有网络Id
         * 非必填
         */
        @JsonProperty("vpc_id")
        private String vpcId;
        /**
         * 子网列表
         * 非必填
         */
        @JsonProperty("sub_net_ids")
        private List<Integer> subNetIds;

        public String getAlias() {
            return alias;
        }

        public void setAlias(String alias) {
            this.alias = alias;
        }

        public String getVpcId() {
            return vpcId;
        }

        public void setVpcId(String vpcId) {
            this.vpcId = vpcId;
        }

        public List<Integer> getSubNetIds() {
            return subNetIds;
        }

        public void setSubNetIds(List<Integer> subNetIds) {
            this.subNetIds = subNetIds;
        }
    }

    class WeChatCreateCloudbaseEnvResp extends WeChatBaseResp {
        /**
         * 环境id
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 后付费订单号
         */
        @JsonProperty("tran_id")
        private String tranId;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getTranId() {
            return tranId;
        }

        public void setTranId(String tranId) {
            this.tranId = tranId;
        }
    }
}
