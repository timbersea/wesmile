package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 服务管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudRunServiceService {

    /**
     * 创建服务
     * 接口英文名：createCloudbaseService
     * 通过本接口可以创建云应用服务，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("componenttcb/establishcloudbaserunserver")
    WeChatCreateCloudbaseServiceResp createCloudbaseService(
            @Body WeChatCreateCloudbaseServiceReq req);

    /**
     * 创建服务版本
     * 接口英文名：createCloudbaseServiceVersion
     * 通过本接口可以创建服务版本，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/createcloudbaserunserverversion")
    WeChatCreateCloudbaseServiceVersionResp createCloudbaseServiceVersion(
            @Body WeChatCreateCloudbaseServiceVersionReq req);

    /**
     * 滚动更新服务版本
     * 接口英文名：updateCloudbaseServiceVersion
     * 通过本接口可以滚动更新服务版本，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/rollupdatecloudbaserunserverversion")
    WeChatUpdateCloudbaseServiceVersionResp updateCloudbaseServiceVersion(
            @Body WeChatUpdateCloudbaseServiceVersionReq req);

    /**
     * 删除服务版本
     * 接口英文名：deleteCloudbaseServiceVersion
     * 通过本接口可以删除服务版本，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/deletecloudbaserunserverversion")
    WeChatDeleteCloudbaseServiceVersionResp deleteCloudbaseServiceVersion(
            @Body WeChatDeleteCloudbaseServiceVersionReq req);

    /**
     * 发布服务
     * 接口英文名：releaseCloudbaseServiceVersion
     * 通过本接口可以全量发布版本，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/releasecloudbaserunversion")
    WeChatReleaseCloudbaseServiceVersionResp releaseCloudbaseServiceVersion(
            @Body WeChatReleaseCloudbaseServiceVersionReq req);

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

    class WeChatCreateCloudbaseServiceReqEsInfo {
        /**
         * es的id
         * 非必填
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * secret名字
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * ip地址
         * 非必填
         */
        @JsonProperty("ip")
        private String ip;
        /**
         * 端口
         * 非必填
         */
        @JsonProperty("port")
        private Integer port;
        /**
         * 索引
         * 非必填
         */
        @JsonProperty("index")
        private String index;
        /**
         * 用户名
         * 非必填
         */
        @JsonProperty("account")
        private String account;
        /**
         * 密码
         * 非必填
         */
        @JsonProperty("password")
        private String password;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }

        public Integer getPort() {
            return port;
        }

        public void setPort(Integer port) {
            this.port = port;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    class WeChatCreateCloudbaseServiceReqVpcInfo {
        /**
         * vpc的id
         * 非必填
         */
        @JsonProperty("vpc_id")
        private String vpcId;
        /**
         * 子网id
         * 非必填
         */
        @JsonProperty("subnet_ids")
        private List<Integer> subnetIds;
        /**
         * 创建类型
         * 非必填
         */
        @JsonProperty("create_type")
        private Integer createType;

        public String getVpcId() {
            return vpcId;
        }

        public void setVpcId(String vpcId) {
            this.vpcId = vpcId;
        }

        public List<Integer> getSubnetIds() {
            return subnetIds;
        }

        public void setSubnetIds(List<Integer> subnetIds) {
            this.subnetIds = subnetIds;
        }

        public Integer getCreateType() {
            return createType;
        }

        public void setCreateType(Integer createType) {
            this.createType = createType;
        }
    }

    class WeChatCreateCloudbaseServiceReq {
        /**
         * 环境id
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 服务名称
         */
        @JsonProperty("service_name")
        private String serviceName;
        /**
         * 是否开通外网访问
         */
        @JsonProperty("is_public")
        private Boolean isPublic;
        /**
         * 镜像仓库
         * 非必填
         */
        @JsonProperty("image_repo")
        private String imageRepo;
        /**
         * 服务描述
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * es信息
         * 非必填
         */
        @JsonProperty("es_info")
        private WeChatCreateCloudbaseServiceReqEsInfo esInfo;
        /**
         * 日志类型; es/cls
         * 非必填
         */
        @JsonProperty("log_type")
        private String logType;
        /**
         * vpc信息
         * 非必填
         */
        @JsonProperty("vpc_info")
        private WeChatCreateCloudbaseServiceReqVpcInfo vpcInfo;
        /**
         * 0/1
         * 非必填
         */
        @JsonProperty("public_access")
        private Integer publicAccess;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getServiceName() {
            return serviceName;
        }

        public void setServiceName(String serviceName) {
            this.serviceName = serviceName;
        }

        public Boolean getIsPublic() {
            return isPublic;
        }

        public void setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
        }

        public String getImageRepo() {
            return imageRepo;
        }

        public void setImageRepo(String imageRepo) {
            this.imageRepo = imageRepo;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public WeChatCreateCloudbaseServiceReqEsInfo getEsInfo() {
            return esInfo;
        }

        public void setEsInfo(WeChatCreateCloudbaseServiceReqEsInfo esInfo) {
            this.esInfo = esInfo;
        }

        public String getLogType() {
            return logType;
        }

        public void setLogType(String logType) {
            this.logType = logType;
        }

        public WeChatCreateCloudbaseServiceReqVpcInfo getVpcInfo() {
            return vpcInfo;
        }

        public void setVpcInfo(WeChatCreateCloudbaseServiceReqVpcInfo vpcInfo) {
            this.vpcInfo = vpcInfo;
        }

        public Integer getPublicAccess() {
            return publicAccess;
        }

        public void setPublicAccess(Integer publicAccess) {
            this.publicAccess = publicAccess;
        }
    }

    class WeChatCreateCloudbaseServiceResp extends WeChatBaseResp {
    }

    class WeChatCreateCloudbaseServiceVersionReqImageInfo {
        /**
         * 镜像仓库名称
         * 非必填
         */
        @JsonProperty("repository_name")
        private String repositoryName;
        /**
         * 是否公有
         * 非必填
         */
        @JsonProperty("is_public")
        private Boolean isPublic;
        /**
         * 镜像 tag 名称
         * 非必填
         */
        @JsonProperty("tag_name")
        private String tagName;
        /**
         * 镜像server
         * 非必填
         */
        @JsonProperty("server_addr")
        private String serverAddr;
        /**
         * 镜像拉取地址
         * 非必填
         */
        @JsonProperty("image_url")
        private String imageUrl;

        public String getRepositoryName() {
            return repositoryName;
        }

        public void setRepositoryName(String repositoryName) {
            this.repositoryName = repositoryName;
        }

        public Boolean getIsPublic() {
            return isPublic;
        }

        public void setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
        }

        public String getTagName() {
            return tagName;
        }

        public void setTagName(String tagName) {
            this.tagName = tagName;
        }

        public String getServerAddr() {
            return serverAddr;
        }

        public void setServerAddr(String serverAddr) {
            this.serverAddr = serverAddr;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqCodeDetailName {
        /**
         * repo的名字
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * repo的完整全名
         * 非必填
         */
        @JsonProperty("full_name")
        private String fullName;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqCodeDetail {
        /**
         * repo的名字
         * 非必填
         */
        @JsonProperty("name")
        private WeChatCreateCloudbaseServiceVersionReqCodeDetailName name;
        /**
         * repo的url
         * 非必填
         */
        @JsonProperty("url")
        private String url;

        public WeChatCreateCloudbaseServiceVersionReqCodeDetailName getName() {
            return name;
        }

        public void setName(WeChatCreateCloudbaseServiceVersionReqCodeDetailName name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqImageSecretInfo {
        /**
         * 镜像地址
         * 非必填
         */
        @JsonProperty("registry_server")
        private String registryServer;
        /**
         * 用户名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 仓库密码
         * 非必填
         */
        @JsonProperty("password")
        private String password;
        /**
         * 邮箱
         * 非必填
         */
        @JsonProperty("email")
        private String email;

        public String getRegistryServer() {
            return registryServer;
        }

        public void setRegistryServer(String registryServer) {
            this.registryServer = registryServer;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes {
        /**
         * NFS挂载Server
         * 非必填
         */
        @JsonProperty("server")
        private String server;
        /**
         * Server路径
         * 非必填
         */
        @JsonProperty("path")
        private String path;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * secret名称
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * 临时目录
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;

        public String getServer() {
            return server;
        }

        public void setServer(String server) {
            this.server = server;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqMountVolumeInfo {
        /**
         * 资源名
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 挂载路径
         * 非必填
         */
        @JsonProperty("mount_path")
        private String mountPath;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * Nfs挂载信息
         * 非必填
         */
        @JsonProperty("nfs_volumes")
        private List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> nfsVolumes;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMountPath() {
            return mountPath;
        }

        public void setMountPath(String mountPath) {
            this.mountPath = mountPath;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> getNfsVolumes() {
            return nfsVolumes;
        }

        public void setNfsVolumes(List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> nfsVolumes) {
            this.nfsVolumes = nfsVolumes;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqEsInfo {
        /**
         * es的id
         * 非必填
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * secret名字
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * ip地址
         * 非必填
         */
        @JsonProperty("ip")
        private String ip;
        /**
         * 端口
         * 非必填
         */
        @JsonProperty("port")
        private Integer port;
        /**
         * 索引
         * 非必填
         */
        @JsonProperty("index")
        private String index;
        /**
         * 用户名
         * 非必填
         */
        @JsonProperty("account")
        private String account;
        /**
         * 密码
         * 非必填
         */
        @JsonProperty("password")
        private String password;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }

        public Integer getPort() {
            return port;
        }

        public void setPort(Integer port) {
            this.port = port;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurityCapabilities {
        /**
         * 启用安全能力项列表
         * 非必填
         */
        @JsonProperty("add")
        private List<String> add;
        /**
         * 禁用安全能力向列表
         * 非必填
         */
        @JsonProperty("drop")
        private List<String> drop;

        public List<String> getAdd() {
            return add;
        }

        public void setAdd(List<String> add) {
            this.add = add;
        }

        public List<String> getDrop() {
            return drop;
        }

        public void setDrop(List<String> drop) {
            this.drop = drop;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurity {
        /**
         * 安全特性
         * 非必填
         */
        @JsonProperty("capabilities")
        private WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurityCapabilities capabilities;

        public WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurityCapabilities getCapabilities() {
            return capabilities;
        }

        public void setCapabilities(WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurityCapabilities capabilities) {
            this.capabilities = capabilities;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfosNfsVolumes {
        /**
         * NFS挂载Server
         * 非必填
         */
        @JsonProperty("server")
        private String server;
        /**
         * Server路径
         * 非必填
         */
        @JsonProperty("path")
        private String path;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * secret名称
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * 临时目录
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;

        public String getServer() {
            return server;
        }

        public void setServer(String server) {
            this.server = server;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfos {
        /**
         * 资源名
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 挂载路径
         * 非必填
         */
        @JsonProperty("mount_path")
        private String mountPath;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * Nfs挂载信息
         * 非必填
         */
        @JsonProperty("nfs_volumes")
        private List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfosNfsVolumes> nfsVolumes;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMountPath() {
            return mountPath;
        }

        public void setMountPath(String mountPath) {
            this.mountPath = mountPath;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfosNfsVolumes> getNfsVolumes() {
            return nfsVolumes;
        }

        public void setNfsVolumes(List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfosNfsVolumes> nfsVolumes) {
            this.nfsVolumes = nfsVolumes;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSidecarSpecs {
        /**
         * 容器镜像
         * 非必填
         */
        @JsonProperty("container_image")
        private String containerImage;
        /**
         * 容器端口
         * 非必填
         */
        @JsonProperty("container_port")
        private Integer containerPort;
        /**
         * 容器的名称
         * 非必填
         */
        @JsonProperty("container_name")
        private String containerName;
        /**
         * kv的 json 字符串
         * 非必填
         */
        @JsonProperty("env_var")
        private String envVar;
        /**
         * InitialDelaySeconds 延迟多长时间启动健康检查
         * 非必填
         */
        @JsonProperty("initial_delay_seconds")
        private Integer initialDelaySeconds;
        /**
         * CPU大小
         * 非必填
         */
        @JsonProperty("cpu")
        private Integer cpu;
        /**
         * 内存大小（单位：M）
         * 非必填
         */
        @JsonProperty("mem")
        private Integer mem;
        /**
         * 安全特性
         * 非必填
         */
        @JsonProperty("security")
        private WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurity security;
        /**
         * 挂载信息
         * 非必填
         */
        @JsonProperty("volume_mount_infos")
        private List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfos> volumeMountInfos;

        public String getContainerImage() {
            return containerImage;
        }

        public void setContainerImage(String containerImage) {
            this.containerImage = containerImage;
        }

        public Integer getContainerPort() {
            return containerPort;
        }

        public void setContainerPort(Integer containerPort) {
            this.containerPort = containerPort;
        }

        public String getContainerName() {
            return containerName;
        }

        public void setContainerName(String containerName) {
            this.containerName = containerName;
        }

        public String getEnvVar() {
            return envVar;
        }

        public void setEnvVar(String envVar) {
            this.envVar = envVar;
        }

        public Integer getInitialDelaySeconds() {
            return initialDelaySeconds;
        }

        public void setInitialDelaySeconds(Integer initialDelaySeconds) {
            this.initialDelaySeconds = initialDelaySeconds;
        }

        public Integer getCpu() {
            return cpu;
        }

        public void setCpu(Integer cpu) {
            this.cpu = cpu;
        }

        public Integer getMem() {
            return mem;
        }

        public void setMem(Integer mem) {
            this.mem = mem;
        }

        public WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurity getSecurity() {
            return security;
        }

        public void setSecurity(WeChatCreateCloudbaseServiceVersionReqSidecarSpecsSecurity security) {
            this.security = security;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfos> getVolumeMountInfos() {
            return volumeMountInfos;
        }

        public void setVolumeMountInfos(List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecsVolumeMountInfos> volumeMountInfos) {
            this.volumeMountInfos = volumeMountInfos;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSecurityCapabilities {
        /**
         * 启用安全能力项列表
         * 非必填
         */
        @JsonProperty("add")
        private List<String> add;
        /**
         * 禁用安全能力向列表
         * 非必填
         */
        @JsonProperty("drop")
        private List<String> drop;

        public List<String> getAdd() {
            return add;
        }

        public void setAdd(List<String> add) {
            this.add = add;
        }

        public List<String> getDrop() {
            return drop;
        }

        public void setDrop(List<String> drop) {
            this.drop = drop;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqSecurity {
        /**
         * 安全特性
         */
        @JsonProperty("capabilities")
        private WeChatCreateCloudbaseServiceVersionReqSecurityCapabilities capabilities;

        public WeChatCreateCloudbaseServiceVersionReqSecurityCapabilities getCapabilities() {
            return capabilities;
        }

        public void setCapabilities(WeChatCreateCloudbaseServiceVersionReqSecurityCapabilities capabilities) {
            this.capabilities = capabilities;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqServiceVolumesNfs {
        /**
         * NFS挂载Server
         * 非必填
         */
        @JsonProperty("server")
        private String server;
        /**
         * Server路径
         * 非必填
         */
        @JsonProperty("path")
        private String path;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * secret名称
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * 临时目录
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;

        public String getServer() {
            return server;
        }

        public void setServer(String server) {
            this.server = server;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqServiceVolumesEmptyDir {
        /**
         * 启用 emptydir 数据卷
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;
        /**
         * "","Memory","HugePages"
         * 非必填
         */
        @JsonProperty("medium")
        private String medium;
        /**
         * emptydir数据卷大小
         * 非必填
         */
        @JsonProperty("size_limit")
        private String sizeLimit;

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }

        public String getMedium() {
            return medium;
        }

        public void setMedium(String medium) {
            this.medium = medium;
        }

        public String getSizeLimit() {
            return sizeLimit;
        }

        public void setSizeLimit(String sizeLimit) {
            this.sizeLimit = sizeLimit;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqServiceVolumes {
        /**
         * 名称
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * NFS的挂载方式
         * 非必填
         */
        @JsonProperty("nfs")
        private WeChatCreateCloudbaseServiceVersionReqServiceVolumesNfs nfs;
        /**
         * secret名称
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * 是否开启临时目录逐步废弃，请使用 EmptyDir
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;
        /**
         * emptydir数据卷详细信息
         * 非必填
         */
        @JsonProperty("empty_dir")
        private WeChatCreateCloudbaseServiceVersionReqServiceVolumesEmptyDir emptyDir;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatCreateCloudbaseServiceVersionReqServiceVolumesNfs getNfs() {
            return nfs;
        }

        public void setNfs(WeChatCreateCloudbaseServiceVersionReqServiceVolumesNfs nfs) {
            this.nfs = nfs;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }

        public WeChatCreateCloudbaseServiceVersionReqServiceVolumesEmptyDir getEmptyDir() {
            return emptyDir;
        }

        public void setEmptyDir(WeChatCreateCloudbaseServiceVersionReqServiceVolumesEmptyDir emptyDir) {
            this.emptyDir = emptyDir;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqServiceVolumeMounts {
        /**
         * Volume 名称
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 挂载路径
         * 非必填
         */
        @JsonProperty("mount_path")
        private String mountPath;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * 子路径
         * 非必填
         */
        @JsonProperty("sub_path")
        private String subPath;
        /**
         * 传播挂载方式
         * 非必填
         */
        @JsonProperty("mount_propagation")
        private String mountPropagation;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMountPath() {
            return mountPath;
        }

        public void setMountPath(String mountPath) {
            this.mountPath = mountPath;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public String getSubPath() {
            return subPath;
        }

        public void setSubPath(String subPath) {
            this.subPath = subPath;
        }

        public String getMountPropagation() {
            return mountPropagation;
        }

        public void setMountPropagation(String mountPropagation) {
            this.mountPropagation = mountPropagation;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReqPolicyDetail {
        /**
         * 策略类型
         * 非必填
         */
        @JsonProperty("policy_type")
        private String policyType;
        /**
         * 策略阈值
         * 非必填
         */
        @JsonProperty("policy_threshold")
        private Integer policyThreshold;

        public String getPolicyType() {
            return policyType;
        }

        public void setPolicyType(String policyType) {
            this.policyType = policyType;
        }

        public Integer getPolicyThreshold() {
            return policyThreshold;
        }

        public void setPolicyThreshold(Integer policyThreshold) {
            this.policyThreshold = policyThreshold;
        }
    }

    class WeChatCreateCloudbaseServiceVersionReq {
        /**
         * 环境ID
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 枚举（package/repository/image/jar/war)
         */
        @JsonProperty("upload_type")
        private String uploadType;
        /**
         * 流量占比
         */
        @JsonProperty("flow_ratio")
        private Integer flowRatio;
        /**
         * Cpu的大小，单位：核
         */
        @JsonProperty("cpu")
        private Integer cpu;
        /**
         * Mem的大小，单位：G
         */
        @JsonProperty("mem")
        private Integer mem;
        /**
         * 最小副本数，最小值：0
         */
        @JsonProperty("min_num")
        private Integer minNum;
        /**
         * 副本最大数，最大值：50
         */
        @JsonProperty("max_num")
        private Integer maxNum;
        /**
         * 策略类型(枚举值：比如cpu)
         */
        @JsonProperty("policy_type")
        private String policyType;
        /**
         * 策略阈值
         */
        @JsonProperty("policy_threshold")
        private Integer policyThreshold;
        /**
         * 服务端口
         */
        @JsonProperty("container_port")
        private Integer containerPort;
        /**
         * 服务名称
         * 非必填
         */
        @JsonProperty("server_name")
        private String serverName;
        /**
         * repository的类型(coding/gitlab/github/coding)
         * 非必填
         */
        @JsonProperty("repository_type")
        private String repositoryType;
        /**
         * Dockerfile地址
         * 非必填
         */
        @JsonProperty("dockerfile_path")
        private String dockerfilePath;
        /**
         * 构建目录
         * 非必填
         */
        @JsonProperty("build_dir")
        private String buildDir;
        /**
         * 环境变量
         * 非必填
         */
        @JsonProperty("env_params")
        private String envParams;
        /**
         * repository地址
         * 非必填
         */
        @JsonProperty("repository")
        private String repository;
        /**
         * 分支
         * 非必填
         */
        @JsonProperty("branch")
        private String branch;
        /**
         * 版本备注
         * 非必填
         */
        @JsonProperty("version_remark")
        private String versionRemark;
        /**
         * 代码包名字
         * 非必填
         */
        @JsonProperty("package_name")
        private String packageName;
        /**
         * 代码包的版本
         * 非必填
         */
        @JsonProperty("package_version")
        private String packageVersion;
        /**
         * Image的详情
         * 非必填
         */
        @JsonProperty("image_info")
        private WeChatCreateCloudbaseServiceVersionReqImageInfo imageInfo;
        /**
         * Github等拉取代码的详情
         * 非必填
         */
        @JsonProperty("code_detail")
        private WeChatCreateCloudbaseServiceVersionReqCodeDetail codeDetail;
        /**
         * 私有镜像秘钥信息
         * 非必填
         */
        @JsonProperty("image_secret_info")
        private WeChatCreateCloudbaseServiceVersionReqImageSecretInfo imageSecretInfo;
        /**
         * 私有镜像 认证名称
         * 非必填
         */
        @JsonProperty("image_pull_secret")
        private String imagePullSecret;
        /**
         * 用户自定义采集日志路径
         * 非必填
         */
        @JsonProperty("custom_logs")
        private String customLogs;
        /**
         * 延迟多长时间开始健康检查（单位s）
         * 非必填
         */
        @JsonProperty("initial_delay_seconds")
        private Integer initialDelaySeconds;
        /**
         * cfs挂载信息
         * 非必填
         */
        @JsonProperty("mount_volume_info")
        private List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfo> mountVolumeInfo;
        /**
         * 4 代表只能微信链路访问
         * 非必填
         */
        @JsonProperty("access_type")
        private Integer accessType;
        /**
         * es信息
         * 非必填
         */
        @JsonProperty("es_info")
        private WeChatCreateCloudbaseServiceVersionReqEsInfo esInfo;
        /**
         * 是否使用统一域名
         * 非必填
         */
        @JsonProperty("enable_union")
        private Boolean enableUnion;
        /**
         * 服务路径
         * 非必填
         */
        @JsonProperty("server_path")
        private String serverPath;
        /**
         * 容器的描述文件
         * 非必填
         */
        @JsonProperty("sidecar_specs")
        private List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecs> sidecarSpecs;
        /**
         * 安全特性
         * 非必填
         */
        @JsonProperty("security")
        private WeChatCreateCloudbaseServiceVersionReqSecurity security;
        /**
         * 服务磁盘挂载
         * 非必填
         */
        @JsonProperty("service_volumes")
        private List<WeChatCreateCloudbaseServiceVersionReqServiceVolumes> serviceVolumes;
        /**
         * 是否创建JnsGw 0未传默认创建 1创建 2不创建
         * 非必填
         */
        @JsonProperty("is_create_jns_gw")
        private Integer isCreateJnsGw;
        /**
         * 数据卷挂载参数
         * 非必填
         */
        @JsonProperty("service_volume_mounts")
        private List<WeChatCreateCloudbaseServiceVersionReqServiceVolumeMounts> serviceVolumeMounts;
        /**
         * 是否有Dockerfile：0-default has, 1-has, 2-has not
         * 非必填
         */
        @JsonProperty("has_dockerfile")
        private Integer hasDockerfile;
        /**
         * 基础镜像
         * 非必填
         */
        @JsonProperty("base_image")
        private String baseImage;
        /**
         * 容器启动入口命令
         * 非必填
         */
        @JsonProperty("entry_point")
        private String entryPoint;
        /**
         * 仓库语言
         * 非必填
         */
        @JsonProperty("repo_language")
        private String repoLanguage;
        /**
         * 文件名
         * 非必填
         */
        @JsonProperty("upload_filename")
        private String uploadFilename;
        /**
         * 自动扩缩容策略组
         * 非必填
         */
        @JsonProperty("policy_detail")
        private List<WeChatCreateCloudbaseServiceVersionReqPolicyDetail> policyDetail;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getUploadType() {
            return uploadType;
        }

        public void setUploadType(String uploadType) {
            this.uploadType = uploadType;
        }

        public Integer getFlowRatio() {
            return flowRatio;
        }

        public void setFlowRatio(Integer flowRatio) {
            this.flowRatio = flowRatio;
        }

        public Integer getCpu() {
            return cpu;
        }

        public void setCpu(Integer cpu) {
            this.cpu = cpu;
        }

        public Integer getMem() {
            return mem;
        }

        public void setMem(Integer mem) {
            this.mem = mem;
        }

        public Integer getMinNum() {
            return minNum;
        }

        public void setMinNum(Integer minNum) {
            this.minNum = minNum;
        }

        public Integer getMaxNum() {
            return maxNum;
        }

        public void setMaxNum(Integer maxNum) {
            this.maxNum = maxNum;
        }

        public String getPolicyType() {
            return policyType;
        }

        public void setPolicyType(String policyType) {
            this.policyType = policyType;
        }

        public Integer getPolicyThreshold() {
            return policyThreshold;
        }

        public void setPolicyThreshold(Integer policyThreshold) {
            this.policyThreshold = policyThreshold;
        }

        public Integer getContainerPort() {
            return containerPort;
        }

        public void setContainerPort(Integer containerPort) {
            this.containerPort = containerPort;
        }

        public String getServerName() {
            return serverName;
        }

        public void setServerName(String serverName) {
            this.serverName = serverName;
        }

        public String getRepositoryType() {
            return repositoryType;
        }

        public void setRepositoryType(String repositoryType) {
            this.repositoryType = repositoryType;
        }

        public String getDockerfilePath() {
            return dockerfilePath;
        }

        public void setDockerfilePath(String dockerfilePath) {
            this.dockerfilePath = dockerfilePath;
        }

        public String getBuildDir() {
            return buildDir;
        }

        public void setBuildDir(String buildDir) {
            this.buildDir = buildDir;
        }

        public String getEnvParams() {
            return envParams;
        }

        public void setEnvParams(String envParams) {
            this.envParams = envParams;
        }

        public String getRepository() {
            return repository;
        }

        public void setRepository(String repository) {
            this.repository = repository;
        }

        public String getBranch() {
            return branch;
        }

        public void setBranch(String branch) {
            this.branch = branch;
        }

        public String getVersionRemark() {
            return versionRemark;
        }

        public void setVersionRemark(String versionRemark) {
            this.versionRemark = versionRemark;
        }

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public String getPackageVersion() {
            return packageVersion;
        }

        public void setPackageVersion(String packageVersion) {
            this.packageVersion = packageVersion;
        }

        public WeChatCreateCloudbaseServiceVersionReqImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatCreateCloudbaseServiceVersionReqImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatCreateCloudbaseServiceVersionReqCodeDetail getCodeDetail() {
            return codeDetail;
        }

        public void setCodeDetail(WeChatCreateCloudbaseServiceVersionReqCodeDetail codeDetail) {
            this.codeDetail = codeDetail;
        }

        public WeChatCreateCloudbaseServiceVersionReqImageSecretInfo getImageSecretInfo() {
            return imageSecretInfo;
        }

        public void setImageSecretInfo(WeChatCreateCloudbaseServiceVersionReqImageSecretInfo imageSecretInfo) {
            this.imageSecretInfo = imageSecretInfo;
        }

        public String getImagePullSecret() {
            return imagePullSecret;
        }

        public void setImagePullSecret(String imagePullSecret) {
            this.imagePullSecret = imagePullSecret;
        }

        public String getCustomLogs() {
            return customLogs;
        }

        public void setCustomLogs(String customLogs) {
            this.customLogs = customLogs;
        }

        public Integer getInitialDelaySeconds() {
            return initialDelaySeconds;
        }

        public void setInitialDelaySeconds(Integer initialDelaySeconds) {
            this.initialDelaySeconds = initialDelaySeconds;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfo> getMountVolumeInfo() {
            return mountVolumeInfo;
        }

        public void setMountVolumeInfo(List<WeChatCreateCloudbaseServiceVersionReqMountVolumeInfo> mountVolumeInfo) {
            this.mountVolumeInfo = mountVolumeInfo;
        }

        public Integer getAccessType() {
            return accessType;
        }

        public void setAccessType(Integer accessType) {
            this.accessType = accessType;
        }

        public WeChatCreateCloudbaseServiceVersionReqEsInfo getEsInfo() {
            return esInfo;
        }

        public void setEsInfo(WeChatCreateCloudbaseServiceVersionReqEsInfo esInfo) {
            this.esInfo = esInfo;
        }

        public Boolean getEnableUnion() {
            return enableUnion;
        }

        public void setEnableUnion(Boolean enableUnion) {
            this.enableUnion = enableUnion;
        }

        public String getServerPath() {
            return serverPath;
        }

        public void setServerPath(String serverPath) {
            this.serverPath = serverPath;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecs> getSidecarSpecs() {
            return sidecarSpecs;
        }

        public void setSidecarSpecs(List<WeChatCreateCloudbaseServiceVersionReqSidecarSpecs> sidecarSpecs) {
            this.sidecarSpecs = sidecarSpecs;
        }

        public WeChatCreateCloudbaseServiceVersionReqSecurity getSecurity() {
            return security;
        }

        public void setSecurity(WeChatCreateCloudbaseServiceVersionReqSecurity security) {
            this.security = security;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqServiceVolumes> getServiceVolumes() {
            return serviceVolumes;
        }

        public void setServiceVolumes(List<WeChatCreateCloudbaseServiceVersionReqServiceVolumes> serviceVolumes) {
            this.serviceVolumes = serviceVolumes;
        }

        public Integer getIsCreateJnsGw() {
            return isCreateJnsGw;
        }

        public void setIsCreateJnsGw(Integer isCreateJnsGw) {
            this.isCreateJnsGw = isCreateJnsGw;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqServiceVolumeMounts> getServiceVolumeMounts() {
            return serviceVolumeMounts;
        }

        public void setServiceVolumeMounts(List<WeChatCreateCloudbaseServiceVersionReqServiceVolumeMounts> serviceVolumeMounts) {
            this.serviceVolumeMounts = serviceVolumeMounts;
        }

        public Integer getHasDockerfile() {
            return hasDockerfile;
        }

        public void setHasDockerfile(Integer hasDockerfile) {
            this.hasDockerfile = hasDockerfile;
        }

        public String getBaseImage() {
            return baseImage;
        }

        public void setBaseImage(String baseImage) {
            this.baseImage = baseImage;
        }

        public String getEntryPoint() {
            return entryPoint;
        }

        public void setEntryPoint(String entryPoint) {
            this.entryPoint = entryPoint;
        }

        public String getRepoLanguage() {
            return repoLanguage;
        }

        public void setRepoLanguage(String repoLanguage) {
            this.repoLanguage = repoLanguage;
        }

        public String getUploadFilename() {
            return uploadFilename;
        }

        public void setUploadFilename(String uploadFilename) {
            this.uploadFilename = uploadFilename;
        }

        public List<WeChatCreateCloudbaseServiceVersionReqPolicyDetail> getPolicyDetail() {
            return policyDetail;
        }

        public void setPolicyDetail(List<WeChatCreateCloudbaseServiceVersionReqPolicyDetail> policyDetail) {
            this.policyDetail = policyDetail;
        }
    }

    class WeChatCreateCloudbaseServiceVersionResp extends WeChatBaseResp {
        /**
         * 结果(creating/succ)
         */
        @JsonProperty("result")
        private String result;
        /**
         * 版本名称（只有 Result 为succ的时候，才会返回VersionName)
         */
        @JsonProperty("version_name")
        private String versionName;
        /**
         * 操作记录id
         */
        @JsonProperty("run_id")
        private String runId;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public String getVersionName() {
            return versionName;
        }

        public void setVersionName(String versionName) {
            this.versionName = versionName;
        }

        public String getRunId() {
            return runId;
        }

        public void setRunId(String runId) {
            this.runId = runId;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqImageInfo {
        /**
         * 镜像仓库名称
         * 非必填
         */
        @JsonProperty("repository_name")
        private String repositoryName;
        /**
         * 是否公有
         * 非必填
         */
        @JsonProperty("is_public")
        private Boolean isPublic;
        /**
         * 镜像tag名称
         * 非必填
         */
        @JsonProperty("tag_name")
        private String tagName;
        /**
         * 镜像server
         * 非必填
         */
        @JsonProperty("server_addr")
        private String serverAddr;
        /**
         * 镜像拉取地址
         * 非必填
         */
        @JsonProperty("image_url")
        private String imageUrl;

        public String getRepositoryName() {
            return repositoryName;
        }

        public void setRepositoryName(String repositoryName) {
            this.repositoryName = repositoryName;
        }

        public Boolean getIsPublic() {
            return isPublic;
        }

        public void setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
        }

        public String getTagName() {
            return tagName;
        }

        public void setTagName(String tagName) {
            this.tagName = tagName;
        }

        public String getServerAddr() {
            return serverAddr;
        }

        public void setServerAddr(String serverAddr) {
            this.serverAddr = serverAddr;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqCodeDetailName {
        /**
         * repo的名字
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * repo的完整全名
         * 非必填
         */
        @JsonProperty("full_name")
        private String fullName;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqCodeDetail {
        /**
         * repo的名字
         * 非必填
         */
        @JsonProperty("name")
        private WeChatUpdateCloudbaseServiceVersionReqCodeDetailName name;
        /**
         * repo的url
         * 非必填
         */
        @JsonProperty("url")
        private String url;

        public WeChatUpdateCloudbaseServiceVersionReqCodeDetailName getName() {
            return name;
        }

        public void setName(WeChatUpdateCloudbaseServiceVersionReqCodeDetailName name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes {
        /**
         * NFS挂载Server
         * 非必填
         */
        @JsonProperty("server")
        private String server;
        /**
         * Server路径
         * 非必填
         */
        @JsonProperty("path")
        private String path;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * secret名称
         * 非必填
         */
        @JsonProperty("secret_name")
        private String secretName;
        /**
         * 临时目录
         * 非必填
         */
        @JsonProperty("enable_empty_dir_volume")
        private Boolean enableEmptyDirVolume;

        public String getServer() {
            return server;
        }

        public void setServer(String server) {
            this.server = server;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public String getSecretName() {
            return secretName;
        }

        public void setSecretName(String secretName) {
            this.secretName = secretName;
        }

        public Boolean getEnableEmptyDirVolume() {
            return enableEmptyDirVolume;
        }

        public void setEnableEmptyDirVolume(Boolean enableEmptyDirVolume) {
            this.enableEmptyDirVolume = enableEmptyDirVolume;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfo {
        /**
         * 资源名
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 挂载路径
         * 非必填
         */
        @JsonProperty("mount_path")
        private String mountPath;
        /**
         * 是否只读
         * 非必填
         */
        @JsonProperty("read_only")
        private Boolean readOnly;
        /**
         * Nfs挂载信息
         * 非必填
         */
        @JsonProperty("nfs_volumes")
        private List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> nfsVolumes;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMountPath() {
            return mountPath;
        }

        public void setMountPath(String mountPath) {
            this.mountPath = mountPath;
        }

        public Boolean getReadOnly() {
            return readOnly;
        }

        public void setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
        }

        public List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> getNfsVolumes() {
            return nfsVolumes;
        }

        public void setNfsVolumes(List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfoNfsVolumes> nfsVolumes) {
            this.nfsVolumes = nfsVolumes;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReqPolicyDetail {
        /**
         * 策略类型
         * 非必填
         */
        @JsonProperty("policy_type")
        private String policyType;
        /**
         * 策略阈值
         * 非必填
         */
        @JsonProperty("policy_threshold")
        private Integer policyThreshold;

        public String getPolicyType() {
            return policyType;
        }

        public void setPolicyType(String policyType) {
            this.policyType = policyType;
        }

        public Integer getPolicyThreshold() {
            return policyThreshold;
        }

        public void setPolicyThreshold(Integer policyThreshold) {
            this.policyThreshold = policyThreshold;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionReq {
        /**
         * 环境ID
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 要替换的版本名称，可以为latest
         */
        @JsonProperty("version_name")
        private String versionName;
        /**
         * 枚举（package/repository/image)
         * 非必填
         */
        @JsonProperty("upload_type")
        private String uploadType;
        /**
         * repository的类型(coding/gitlab/github)
         * 非必填
         */
        @JsonProperty("repository_type")
        private String repositoryType;
        /**
         * 流量占比
         * 非必填
         */
        @JsonProperty("flow_ratio")
        private Integer flowRatio;
        /**
         * dockerfile地址
         * 非必填
         */
        @JsonProperty("dockerfile_path")
        private String dockerfilePath;
        /**
         * 构建目录
         * 非必填
         */
        @JsonProperty("build_dir")
        private String buildDir;
        /**
         * Cpu的大小，单位：核
         * 非必填
         */
        @JsonProperty("cpu")
        private String cpu;
        /**
         * Mem的大小，单位：G
         * 非必填
         */
        @JsonProperty("mem")
        private String mem;
        /**
         * 最小副本数，最小值：0
         * 非必填
         */
        @JsonProperty("min_num")
        private String minNum;
        /**
         * 最大副本数
         * 非必填
         */
        @JsonProperty("max_num")
        private String maxNum;
        /**
         * 策略类型
         * 非必填
         */
        @JsonProperty("policy_type")
        private String policyType;
        /**
         * 策略阈值
         * 非必填
         */
        @JsonProperty("policy_threshold")
        private String policyThreshold;
        /**
         * 环境变量
         * 非必填
         */
        @JsonProperty("env_params")
        private String envParams;
        /**
         * 容器端口
         * 非必填
         */
        @JsonProperty("container_port")
        private Integer containerPort;
        /**
         * 服务名称
         * 非必填
         */
        @JsonProperty("server_name")
        private String serverName;
        /**
         * repository地址
         * 非必填
         */
        @JsonProperty("repository")
        private String repository;
        /**
         * 分支
         * 非必填
         */
        @JsonProperty("branch")
        private String branch;
        /**
         * 版本备注
         * 非必填
         */
        @JsonProperty("version_remark")
        private String versionRemark;
        /**
         * 代码包名字
         * 非必填
         */
        @JsonProperty("package_name")
        private String packageName;
        /**
         * 代码包版本
         * 非必填
         */
        @JsonProperty("package_version")
        private String packageVersion;
        /**
         * Image的详情
         * 非必填
         */
        @JsonProperty("image_info")
        private WeChatUpdateCloudbaseServiceVersionReqImageInfo imageInfo;
        /**
         * Github等拉取代码的详情
         * 非必填
         */
        @JsonProperty("code_detail")
        private WeChatUpdateCloudbaseServiceVersionReqCodeDetail codeDetail;
        /**
         * 是否回放流量
         * 非必填
         */
        @JsonProperty("is_rebuild")
        private Boolean isRebuild;
        /**
         * 延迟多长时间开始健康检查（单位s）
         * 非必填
         */
        @JsonProperty("initial_delay_seconds")
        private Integer initialDelaySeconds;
        /**
         * cfs挂载信息
         * 非必填
         */
        @JsonProperty("mount_volume_info")
        private List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfo> mountVolumeInfo;
        /**
         * 是否回滚
         * 非必填
         */
        @JsonProperty("rollback")
        private Boolean rollback;
        /**
         * 版本历史名
         * 非必填
         */
        @JsonProperty("snapshot_name")
        private String snapshotName;
        /**
         * 自定义采集路径
         * 非必填
         */
        @JsonProperty("custom_logs")
        private String customLogs;
        /**
         * 是否启用统一域名
         * 非必填
         */
        @JsonProperty("enable_union")
        private Boolean enableUnion;
        /**
         * 服务路径（只会第一次生效）
         * 非必填
         */
        @JsonProperty("server_path")
        private String serverPath;
        /**
         * 是否更新Cls
         * 非必填
         */
        @JsonProperty("is_update_cls")
        private Boolean isUpdateCls;
        /**
         * 自动扩缩容策略组
         * 非必填
         */
        @JsonProperty("policy_detail")
        private List<WeChatUpdateCloudbaseServiceVersionReqPolicyDetail> policyDetail;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getVersionName() {
            return versionName;
        }

        public void setVersionName(String versionName) {
            this.versionName = versionName;
        }

        public String getUploadType() {
            return uploadType;
        }

        public void setUploadType(String uploadType) {
            this.uploadType = uploadType;
        }

        public String getRepositoryType() {
            return repositoryType;
        }

        public void setRepositoryType(String repositoryType) {
            this.repositoryType = repositoryType;
        }

        public Integer getFlowRatio() {
            return flowRatio;
        }

        public void setFlowRatio(Integer flowRatio) {
            this.flowRatio = flowRatio;
        }

        public String getDockerfilePath() {
            return dockerfilePath;
        }

        public void setDockerfilePath(String dockerfilePath) {
            this.dockerfilePath = dockerfilePath;
        }

        public String getBuildDir() {
            return buildDir;
        }

        public void setBuildDir(String buildDir) {
            this.buildDir = buildDir;
        }

        public String getCpu() {
            return cpu;
        }

        public void setCpu(String cpu) {
            this.cpu = cpu;
        }

        public String getMem() {
            return mem;
        }

        public void setMem(String mem) {
            this.mem = mem;
        }

        public String getMinNum() {
            return minNum;
        }

        public void setMinNum(String minNum) {
            this.minNum = minNum;
        }

        public String getMaxNum() {
            return maxNum;
        }

        public void setMaxNum(String maxNum) {
            this.maxNum = maxNum;
        }

        public String getPolicyType() {
            return policyType;
        }

        public void setPolicyType(String policyType) {
            this.policyType = policyType;
        }

        public String getPolicyThreshold() {
            return policyThreshold;
        }

        public void setPolicyThreshold(String policyThreshold) {
            this.policyThreshold = policyThreshold;
        }

        public String getEnvParams() {
            return envParams;
        }

        public void setEnvParams(String envParams) {
            this.envParams = envParams;
        }

        public Integer getContainerPort() {
            return containerPort;
        }

        public void setContainerPort(Integer containerPort) {
            this.containerPort = containerPort;
        }

        public String getServerName() {
            return serverName;
        }

        public void setServerName(String serverName) {
            this.serverName = serverName;
        }

        public String getRepository() {
            return repository;
        }

        public void setRepository(String repository) {
            this.repository = repository;
        }

        public String getBranch() {
            return branch;
        }

        public void setBranch(String branch) {
            this.branch = branch;
        }

        public String getVersionRemark() {
            return versionRemark;
        }

        public void setVersionRemark(String versionRemark) {
            this.versionRemark = versionRemark;
        }

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public String getPackageVersion() {
            return packageVersion;
        }

        public void setPackageVersion(String packageVersion) {
            this.packageVersion = packageVersion;
        }

        public WeChatUpdateCloudbaseServiceVersionReqImageInfo getImageInfo() {
            return imageInfo;
        }

        public void setImageInfo(WeChatUpdateCloudbaseServiceVersionReqImageInfo imageInfo) {
            this.imageInfo = imageInfo;
        }

        public WeChatUpdateCloudbaseServiceVersionReqCodeDetail getCodeDetail() {
            return codeDetail;
        }

        public void setCodeDetail(WeChatUpdateCloudbaseServiceVersionReqCodeDetail codeDetail) {
            this.codeDetail = codeDetail;
        }

        public Boolean getIsRebuild() {
            return isRebuild;
        }

        public void setIsRebuild(Boolean isRebuild) {
            this.isRebuild = isRebuild;
        }

        public Integer getInitialDelaySeconds() {
            return initialDelaySeconds;
        }

        public void setInitialDelaySeconds(Integer initialDelaySeconds) {
            this.initialDelaySeconds = initialDelaySeconds;
        }

        public List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfo> getMountVolumeInfo() {
            return mountVolumeInfo;
        }

        public void setMountVolumeInfo(List<WeChatUpdateCloudbaseServiceVersionReqMountVolumeInfo> mountVolumeInfo) {
            this.mountVolumeInfo = mountVolumeInfo;
        }

        public Boolean getRollback() {
            return rollback;
        }

        public void setRollback(Boolean rollback) {
            this.rollback = rollback;
        }

        public String getSnapshotName() {
            return snapshotName;
        }

        public void setSnapshotName(String snapshotName) {
            this.snapshotName = snapshotName;
        }

        public String getCustomLogs() {
            return customLogs;
        }

        public void setCustomLogs(String customLogs) {
            this.customLogs = customLogs;
        }

        public Boolean getEnableUnion() {
            return enableUnion;
        }

        public void setEnableUnion(Boolean enableUnion) {
            this.enableUnion = enableUnion;
        }

        public String getServerPath() {
            return serverPath;
        }

        public void setServerPath(String serverPath) {
            this.serverPath = serverPath;
        }

        public Boolean getIsUpdateCls() {
            return isUpdateCls;
        }

        public void setIsUpdateCls(Boolean isUpdateCls) {
            this.isUpdateCls = isUpdateCls;
        }

        public List<WeChatUpdateCloudbaseServiceVersionReqPolicyDetail> getPolicyDetail() {
            return policyDetail;
        }

        public void setPolicyDetail(List<WeChatUpdateCloudbaseServiceVersionReqPolicyDetail> policyDetail) {
            this.policyDetail = policyDetail;
        }
    }

    class WeChatUpdateCloudbaseServiceVersionResp extends WeChatBaseResp {
        /**
         * succ为成功
         */
        @JsonProperty("result")
        private String result;
        /**
         * 操作记录id
         */
        @JsonProperty("run_id")
        private String runId;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public String getRunId() {
            return runId;
        }

        public void setRunId(String runId) {
            this.runId = runId;
        }
    }

    class WeChatDeleteCloudbaseServiceVersionReq {
        /**
         * 环境ID
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 服务名称
         */
        @JsonProperty("server_name")
        private String serverName;
        /**
         * 版本名称
         */
        @JsonProperty("version_name")
        private String versionName;
        /**
         * 是否删除服务，只有最后一个版本的时候，才生效。
         * 非必填
         */
        @JsonProperty("is_delete_server")
        private Boolean isDeleteServer;
        /**
         * 是否删除镜像。只有删除服务的时候，才会起作用
         * 非必填
         */
        @JsonProperty("is_delete_image")
        private Boolean isDeleteImage;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getServerName() {
            return serverName;
        }

        public void setServerName(String serverName) {
            this.serverName = serverName;
        }

        public String getVersionName() {
            return versionName;
        }

        public void setVersionName(String versionName) {
            this.versionName = versionName;
        }

        public Boolean getIsDeleteServer() {
            return isDeleteServer;
        }

        public void setIsDeleteServer(Boolean isDeleteServer) {
            this.isDeleteServer = isDeleteServer;
        }

        public Boolean getIsDeleteImage() {
            return isDeleteImage;
        }

        public void setIsDeleteImage(Boolean isDeleteImage) {
            this.isDeleteImage = isDeleteImage;
        }
    }

    class WeChatDeleteCloudbaseServiceVersionResp extends WeChatBaseResp {
        /**
         * 返回结果，succ为成功
         */
        @JsonProperty("result")
        private String result;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }
    }

    class WeChatReleaseCloudbaseServiceVersionReq {
        /**
         * 环境id
         */
        @JsonProperty("env_id")
        private String envId;
        /**
         * 服务名称
         */
        @JsonProperty("server_name")
        private String serverName;
        /**
         * 发布版本
         */
        @JsonProperty("release_version")
        private String releaseVersion;

        public String getEnvId() {
            return envId;
        }

        public void setEnvId(String envId) {
            this.envId = envId;
        }

        public String getServerName() {
            return serverName;
        }

        public void setServerName(String serverName) {
            this.serverName = serverName;
        }

        public String getReleaseVersion() {
            return releaseVersion;
        }

        public void setReleaseVersion(String releaseVersion) {
            this.releaseVersion = releaseVersion;
        }
    }

    class WeChatReleaseCloudbaseServiceVersionResp extends WeChatBaseResp {
        /**
         * 是否成功，success是成功，failed是失败
         */
        @JsonProperty("result")
        private String result;
        /**
         * 发布单id
         */
        @JsonProperty("release_order_id")
        private Integer releaseOrderId;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public Integer getReleaseOrderId() {
            return releaseOrderId;
        }

        public void setReleaseOrderId(Integer releaseOrderId) {
            this.releaseOrderId = releaseOrderId;
        }
    }
}
