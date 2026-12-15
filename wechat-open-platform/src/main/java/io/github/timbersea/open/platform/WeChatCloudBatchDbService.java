package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 数据库管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudBatchDbService {

    /**
     * 数据库导入
     * 接口英文名：dbImport
     * 通过本接口可以数据库导入，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbimport")
    WeChatDbImportResp dbImport(
            @Body WeChatDbImportReq req);

    /**
     * 数据库导出
     * 接口英文名：dbExport
     * 通过本接口可以数据库导出，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbexport")
    WeChatDbExportResp dbExport(
            @Body WeChatDbExportReq req);

    /**
     * 数据库状态查询
     * 接口英文名：getMigrationState
     * 通过本接口可以数据库导入/导出状态查询，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbmigrationstate")
    WeChatGetMigrationStateResp getMigrationState(
            @Body WeChatGetMigrationStateReq req);

    /**
     * 数据库聚合
     * 接口英文名：dbAggregate
     * 通过本接口可以数据库聚合，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbaggregate")
    WeChatDbAggregateResp dbAggregate(
            @Body WeChatDbAggregateReq req);

    /**
     * 获取数据库操作权限
     * 接口英文名：getPermission
     * 通过本接口可以获取数据库操作权限，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbgetacl")
    WeChatGetPermissionResp getPermission(
            @Body WeChatGetPermissionReq req);

    /**
     * 修改数据库操作权限
     * 接口英文名：setPermission
     * 通过本接口可以修改数据库操作权限，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("componenttcb/dbmodifyacl")
    WeChatSetPermissionResp setPermission(
            @Body WeChatSetPermissionReq req);

    /**
     * 数据库记录管理
     * 接口英文名：dbrecordManage
     * 该接口可用于对数据库记录进行管理，包含插入记录、删除记录、更新记录、查询记录等功能。
     */
    @POST("componenttcb/dbrecord")
    WeChatDbrecordManageResp dbrecordManage(
            @Body WeChatDbrecordManageReq req);

    /**
     * 数据库索引管理
     * 接口英文名：dbindexManage
     * 该接口用于创建索引和删除索引
     */
    @POST("componenttcb/dbindex")
    WeChatDbindexManageResp dbindexManage(
            @Body WeChatDbindexManageReq req);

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

    class WeChatDbImportReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 导入collection名
         */
        @JsonProperty("collection_name")
        private String collectionName;
        /**
         * 导入文件路径(导入文件需先上传到同环境的存储中，可使用开发
         * 者工具或 HTTP API的上传文件 API上传）
         */
        @JsonProperty("file_path")
        private String filePath;
        /**
         * 导入文件类型，文件格式参考数据库导入指引中的 文件格式 部分
         */
        @JsonProperty("file_type")
        private Integer fileType;
        /**
         * 是否在遇到错误时停止导入
         */
        @JsonProperty("stop_on_error")
        private Boolean stopOnError;
        /**
         * 冲突处理模式
         */
        @JsonProperty("conflict_mode")
        private Integer conflictMode;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }

        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(String filePath) {
            this.filePath = filePath;
        }

        public Integer getFileType() {
            return fileType;
        }

        public void setFileType(Integer fileType) {
            this.fileType = fileType;
        }

        public Boolean getStopOnError() {
            return stopOnError;
        }

        public void setStopOnError(Boolean stopOnError) {
            this.stopOnError = stopOnError;
        }

        public Integer getConflictMode() {
            return conflictMode;
        }

        public void setConflictMode(Integer conflictMode) {
            this.conflictMode = conflictMode;
        }
    }

    class WeChatDbImportResp extends WeChatBaseResp {
        /**
         * 导入任务ID，可使用数据库迁移进度查询 API 查询导入进度及结
         * 果
         */
        @JsonProperty("job_id")
        private Integer jobId;

        public Integer getJobId() {
            return jobId;
        }

        public void setJobId(Integer jobId) {
            this.jobId = jobId;
        }
    }

    class WeChatDbExportReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 导出文件路径（文件会导出到公共的云存储中，可使用获取下载链
         * 接 API 获取下载链接）
         */
        @JsonProperty("file_path")
        private String filePath;
        /**
         * 导出文件类型，1表示JSON；2表示CSV。文件格式参考数据库导入
         * 指引中的 文件格式 部分
         */
        @JsonProperty("file_type")
        private Integer fileType;
        /**
         * 导出条件.
         */
        @JsonProperty("query")
        private String query;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(String filePath) {
            this.filePath = filePath;
        }

        public Integer getFileType() {
            return fileType;
        }

        public void setFileType(Integer fileType) {
            this.fileType = fileType;
        }

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }
    }

    class WeChatDbExportResp extends WeChatBaseResp {
        /**
         * 导出任务ID，使用数据库迁移进度查询 API 查询导出结果，获取
         * 文件下载链接。
         */
        @JsonProperty("job_id")
        private Integer jobId;

        public Integer getJobId() {
            return jobId;
        }

        public void setJobId(Integer jobId) {
            this.jobId = jobId;
        }
    }

    class WeChatGetMigrationStateReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 迁移任务ID
         */
        @JsonProperty("job_id")
        private Integer jobId;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getJobId() {
            return jobId;
        }

        public void setJobId(Integer jobId) {
            this.jobId = jobId;
        }
    }

    class WeChatGetMigrationStateResp extends WeChatBaseResp {
        /**
         * 导出状态
         */
        @JsonProperty("status")
        private String status;
        /**
         * 导出成功记录数
         */
        @JsonProperty("record_success")
        private Integer recordSuccess;
        /**
         * 导出失败记录数
         */
        @JsonProperty("record_fail")
        private Integer recordFail;
        /**
         * 导出错误信息
         */
        @JsonProperty("error_msg")
        private String errorMsg;
        /**
         * 导出文件下载地址
         */
        @JsonProperty("file_url")
        private String fileUrl;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Integer getRecordSuccess() {
            return recordSuccess;
        }

        public void setRecordSuccess(Integer recordSuccess) {
            this.recordSuccess = recordSuccess;
        }

        public Integer getRecordFail() {
            return recordFail;
        }

        public void setRecordFail(Integer recordFail) {
            this.recordFail = recordFail;
        }

        public String getErrorMsg() {
            return errorMsg;
        }

        public void setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
        }

        public String getFileUrl() {
            return fileUrl;
        }

        public void setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
        }
    }

    class WeChatDbAggregateReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 数据库操作语句
         */
        @JsonProperty("query")
        private String query;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }
    }

    class WeChatDbAggregateResp extends WeChatBaseResp {
        /**
         * 记录数组
         */
        @JsonProperty("data")
        private List<String> data;

        public List<String> getData() {
            return data;
        }

        public void setData(List<String> data) {
            this.data = data;
        }
    }

    class WeChatGetPermissionReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 集合名称
         */
        @JsonProperty("collection_name")
        private String collectionName;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }
    }

    class WeChatGetPermissionResp extends WeChatBaseResp {
        /**
         * 权限说明
         */
        @JsonProperty("acl_tag")
        private String aclTag;
        /**
         * 自定义规则
         */
        @JsonProperty("rule")
        private String rule;

        public String getAclTag() {
            return aclTag;
        }

        public void setAclTag(String aclTag) {
            this.aclTag = aclTag;
        }

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }
    }

    class WeChatSetPermissionReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 集合名称
         */
        @JsonProperty("collection_name")
        private String collectionName;
        /**
         * 权限说明
         */
        @JsonProperty("acl_tag")
        private String aclTag;
        /**
         * 自定义规则
         */
        @JsonProperty("rule")
        private String rule;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }

        public String getAclTag() {
            return aclTag;
        }

        public void setAclTag(String aclTag) {
            this.aclTag = aclTag;
        }

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }
    }

    class WeChatSetPermissionResp extends WeChatBaseResp {
    }

    class WeChatDbrecordManageReq {
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 数据库操作语句。
         */
        @JsonProperty("query")
        private String query;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }
    }

    class WeChatDbrecordManageRespPager {
        /**
         * 偏移
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 单次查询限制
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 符合查询条件的记录总数
         */
        @JsonProperty("total")
        private Integer total;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }
    }

    class WeChatDbrecordManageResp extends WeChatBaseResp {
        /**
         * 插入成功的数据集合主键_id。insert时返回
         */
        @JsonProperty("id_list")
        private List<Integer> idList;
        /**
         * 删除记录数量。delete时返回
         */
        @JsonProperty("deleted")
        private Integer deleted;
        /**
         * 更新条件匹配到的结果数。update时返回
         */
        @JsonProperty("matched")
        private Integer matched;
        /**
         * 修改的记录数，update时返回。注意：使用set操作新插入的数据
         * 不计入修改数目
         */
        @JsonProperty("modified")
        private Integer modified;
        /**
         * 新插入记录的id，update时返回。注意：只有使用set操作新插入
         * 数据时这个字段会有值
         */
        @JsonProperty("id")
        private String id;
        /**
         * 分页信息。query时返回
         */
        @JsonProperty("pager")
        private WeChatDbrecordManageRespPager pager;
        /**
         * 记录数组。query时返回
         */
        @JsonProperty("data")
        private List<String> data;

        public List<Integer> getIdList() {
            return idList;
        }

        public void setIdList(List<Integer> idList) {
            this.idList = idList;
        }

        public Integer getDeleted() {
            return deleted;
        }

        public void setDeleted(Integer deleted) {
            this.deleted = deleted;
        }

        public Integer getMatched() {
            return matched;
        }

        public void setMatched(Integer matched) {
            this.matched = matched;
        }

        public Integer getModified() {
            return modified;
        }

        public void setModified(Integer modified) {
            this.modified = modified;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public WeChatDbrecordManageRespPager getPager() {
            return pager;
        }

        public void setPager(WeChatDbrecordManageRespPager pager) {
            this.pager = pager;
        }

        public List<String> getData() {
            return data;
        }

        public void setData(List<String> data) {
            this.data = data;
        }
    }

    class WeChatDbindexManageReqIndexesKeys {
        /**
         * 字段名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 字段排序
         */
        @JsonProperty("direction")
        private String direction;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDirection() {
            return direction;
        }

        public void setDirection(String direction) {
            this.direction = direction;
        }
    }

    class WeChatDbindexManageReqIndexes {
        /**
         * 索引名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * keys信息。create时填写，delete无需填写
         */
        @JsonProperty("keys")
        private List<WeChatDbindexManageReqIndexesKeys> keys;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatDbindexManageReqIndexesKeys> getKeys() {
            return keys;
        }

        public void setKeys(List<WeChatDbindexManageReqIndexesKeys> keys) {
            this.keys = keys;
        }
    }

    class WeChatDbindexManageReq {
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 集合名称
         */
        @JsonProperty("collection_name")
        private String collectionName;
        /**
         * 索引信息
         */
        @JsonProperty("indexes")
        private List<WeChatDbindexManageReqIndexes> indexes;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }

        public List<WeChatDbindexManageReqIndexes> getIndexes() {
            return indexes;
        }

        public void setIndexes(List<WeChatDbindexManageReqIndexes> indexes) {
            this.indexes = indexes;
        }
    }

    class WeChatDbindexManageResp extends WeChatBaseResp {
    }
}
