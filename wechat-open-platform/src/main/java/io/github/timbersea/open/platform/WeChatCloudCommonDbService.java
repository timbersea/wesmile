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
public interface WeChatCloudCommonDbService {

    /**
     * 数据库集合管理
     * 接口英文名：dbcollectionManage
     * 数据库集合管理
     */
    @POST("componenttcb/dbcollection")
    WeChatDbcollectionManageResp dbcollectionManage(
            @Body WeChatDbcollectionManageReq req);

    /**
     * 获取集合信息
     * 接口英文名：getDatabaseCollection
     * 通过本接口可以获取特定云环境下集合信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasecollectionget")
    WeChatGetDatabaseCollectionResp getDatabaseCollection(
            @Body WeChatGetDatabaseCollectionReq req);

    /**
     * 新增集合
     * 接口英文名：addDatabaseCollection
     * 通过本接口可以新增集合.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasecollectionadd")
    WeChatAddDatabaseCollectionResp addDatabaseCollection(
            @Body WeChatAddDatabaseCollectionReq req);

    /**
     * 删除集合
     * 接口英文名：deleteDatabaseCollection
     * 通过本接口可以删除集合.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasecollectiondelete")
    WeChatDeleteDatabaseCollectionResp deleteDatabaseCollection(
            @Body WeChatDeleteDatabaseCollectionReq req);

    /**
     * 数据库聚合
     * 接口英文名：aggregateDatabase
     * 通过本接口可以数据库聚合。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("tcb/databaseaggregate")
    WeChatAggregateDatabaseResp aggregateDatabase(
            @Body WeChatAggregateDatabaseReq req);

    /**
     * 数据库导入
     * 接口英文名：importDatabaseItem
     * 通过本接口可以进行数据库导入.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasemigrateimport")
    WeChatImportDatabaseItemResp importDatabaseItem(
            @Body WeChatImportDatabaseItemReq req);

    /**
     * 数据库导出
     * 接口英文名：exportDatabaseItem
     * 通过本接口可以进行数据库导出.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasemigrateexport")
    WeChatExportDatabaseItemResp exportDatabaseItem(
            @Body WeChatExportDatabaseItemReq req);

    /**
     * 数据库迁移状态查询
     * 接口英文名：getDatabaseMigrateStatus
     * 通过本接口可以数据库迁移状态查询.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasemigratequeryinfo")
    WeChatGetDatabaseMigrateStatusResp getDatabaseMigrateStatus(
            @Body WeChatGetDatabaseMigrateStatusReq req);

    /**
     * 更新数据库索引
     * 接口英文名：updateDatabaseIndex
     * 通过本接口可以变更数据库索引.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/updateindex")
    WeChatUpdateDatabaseIndexResp updateDatabaseIndex(
            @Body WeChatUpdateDatabaseIndexReq req);

    /**
     * 统计集合记录数
     * 接口英文名：getDatabaseCount
     * 通过本接口可以统计集合记录数或统计查询语句对应的结果记录数。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasecount")
    WeChatGetDatabaseCountResp getDatabaseCount(
            @Body WeChatGetDatabaseCountReq req);

    /**
     * 数据库插入记录
     * 接口英文名：addDatabaseItem
     * 通过本接口可以数据库插入记录。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databaseadd")
    WeChatAddDatabaseItemResp addDatabaseItem(
            @Body WeChatAddDatabaseItemReq req);

    /**
     * 数据库删除记录
     * 接口英文名：deleteDatabaseItem
     * 通过本接口可以数据库删除记录.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasedelete")
    WeChatDeleteDatabaseItemResp deleteDatabaseItem(
            @Body WeChatDeleteDatabaseItemReq req);

    /**
     * 数据库查询记录
     * 接口英文名：getDatabaseRecord
     * 通过本接口可以数据库查询记录.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databasequery")
    WeChatGetDatabaseRecordResp getDatabaseRecord(
            @Body WeChatGetDatabaseRecordReq req);

    /**
     * 数据库更新记录
     * 接口英文名：updateDatabaseRecord
     * 通过本接口可以数据库更新记录.使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/databaseupdate")
    WeChatUpdateDatabaseRecordResp updateDatabaseRecord(
            @Body WeChatUpdateDatabaseRecordReq req);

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

    class WeChatDbcollectionManageReq {
        /**
         * 环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 返回数据长度。get时选填
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 数据偏移量。get时选填
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 操作类型
         */
        @JsonProperty("action")
        private String action;
        /**
         * 集合名称。add、del时必填
         */
        @JsonProperty("collection_name")
        private String collectionName;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }
    }

    class WeChatDbcollectionManageRespCollections {
        /**
         * 集合名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 表中文档数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 表的大小（即表中文档总大小），单位：字节
         */
        @JsonProperty("size")
        private Integer size;
        /**
         * 索引数量
         */
        @JsonProperty("index_count")
        private Integer indexCount;
        /**
         * 索引占用大小，单位：字节
         */
        @JsonProperty("index_size")
        private Integer indexSize;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getSize() {
            return size;
        }

        public void setSize(Integer size) {
            this.size = size;
        }

        public Integer getIndexCount() {
            return indexCount;
        }

        public void setIndexCount(Integer indexCount) {
            this.indexCount = indexCount;
        }

        public Integer getIndexSize() {
            return indexSize;
        }

        public void setIndexSize(Integer indexSize) {
            this.indexSize = indexSize;
        }
    }

    class WeChatDbcollectionManageResp extends WeChatBaseResp {
        /**
         * 集合信息。get时返回
         */
        @JsonProperty("collections")
        private List<WeChatDbcollectionManageRespCollections> collections;
        /**
         * 页面信息。get时返回
         */
        @JsonProperty("total")
        private Integer total;

        public List<WeChatDbcollectionManageRespCollections> getCollections() {
            return collections;
        }

        public void setCollections(List<WeChatDbcollectionManageRespCollections> collections) {
            this.collections = collections;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }
    }

    class WeChatGetDatabaseCollectionReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 获取数量限制
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 偏移量
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }
    }

    class WeChatGetDatabaseCollectionRespCollections {
        /**
         * 集合名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 表中文档数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 表的大小（即表中文档总大小），单位：字节
         */
        @JsonProperty("size")
        private Integer size;
        /**
         * 索引数量
         */
        @JsonProperty("index_count")
        private Integer indexCount;
        /**
         * 索引占用大小，单位：字节
         */
        @JsonProperty("index_size")
        private Integer indexSize;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getSize() {
            return size;
        }

        public void setSize(Integer size) {
            this.size = size;
        }

        public Integer getIndexCount() {
            return indexCount;
        }

        public void setIndexCount(Integer indexCount) {
            this.indexCount = indexCount;
        }

        public Integer getIndexSize() {
            return indexSize;
        }

        public void setIndexSize(Integer indexSize) {
            this.indexSize = indexSize;
        }
    }

    class WeChatGetDatabaseCollectionRespPager {
        /**
         * 偏移
         */
        @JsonProperty("Offset")
        private Integer offset;
        /**
         * 单次查询限制
         */
        @JsonProperty("Limit")
        private Integer limit;
        /**
         * 符合查询条件的记录总数
         */
        @JsonProperty("Total")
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

    class WeChatGetDatabaseCollectionResp extends WeChatBaseResp {
        /**
         * 集合信息
         */
        @JsonProperty("collections")
        private List<WeChatGetDatabaseCollectionRespCollections> collections;
        /**
         * 分页信息
         */
        @JsonProperty("pager")
        private WeChatGetDatabaseCollectionRespPager pager;

        public List<WeChatGetDatabaseCollectionRespCollections> getCollections() {
            return collections;
        }

        public void setCollections(List<WeChatGetDatabaseCollectionRespCollections> collections) {
            this.collections = collections;
        }

        public WeChatGetDatabaseCollectionRespPager getPager() {
            return pager;
        }

        public void setPager(WeChatGetDatabaseCollectionRespPager pager) {
            this.pager = pager;
        }
    }

    class WeChatAddDatabaseCollectionReq {
        /**
         * 云环境ID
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

    class WeChatAddDatabaseCollectionResp extends WeChatBaseResp {
    }

    class WeChatDeleteDatabaseCollectionReq {
        /**
         * 云环境ID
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

    class WeChatDeleteDatabaseCollectionResp extends WeChatBaseResp {
    }

    class WeChatAggregateDatabaseReq {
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

    class WeChatAggregateDatabaseResp extends WeChatBaseResp {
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

    class WeChatImportDatabaseItemReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 导入 collection 名
         */
        @JsonProperty("collection_name")
        private String collectionName;
        /**
         * 导入文件路径(导入文件需先上传到同环境的存储中，可使用开发
         * 者工具或 getUploadTcbFileLink接口上传）
         */
        @JsonProperty("file_path")
        private String filePath;
        /**
         * 导入文件类型。1表示JSON。2表示CSV
         */
        @JsonProperty("file_type")
        private Integer fileType;
        /**
         * 是否在遇到错误时停止导入
         */
        @JsonProperty("stop_on_error")
        private Boolean stopOnError;
        /**
         * 冲突处理模式。1表示INSERT。2表示UPSERT。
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

    class WeChatImportDatabaseItemResp extends WeChatBaseResp {
        /**
         * 导入任务ID，可使用getDatabaseMigrateStatus接口查询导入进度
         * 及结果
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

    class WeChatExportDatabaseItemReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 导出文件路径（文件会导出到公共的云存储中，可使用getDownloa
         * dTcbFileLink接口获取下载链接）
         */
        @JsonProperty("file_path")
        private String filePath;
        /**
         * 导出文件类型，文件格式参考importDatabaseItem接口的文件格式
         * 部分
         */
        @JsonProperty("file_type")
        private Integer fileType;
        /**
         * 导出条件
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

    class WeChatExportDatabaseItemResp extends WeChatBaseResp {
        /**
         * 导出任务ID，使用getDatabaseMigrateStatus接口查询导出结果，
         * 获取文件下载链接。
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

    class WeChatGetDatabaseMigrateStatusReq {
        /**
         * 云环境ID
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

    class WeChatGetDatabaseMigrateStatusResp extends WeChatBaseResp {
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

    class WeChatUpdateDatabaseIndexReqCreateIndexesKeys {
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

    class WeChatUpdateDatabaseIndexReqCreateIndexes {
        /**
         * 索引名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 是否唯一
         */
        @JsonProperty("unique")
        private Boolean unique;
        /**
         * 索引字段
         */
        @JsonProperty("keys")
        private List<WeChatUpdateDatabaseIndexReqCreateIndexesKeys> keys;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Boolean getUnique() {
            return unique;
        }

        public void setUnique(Boolean unique) {
            this.unique = unique;
        }

        public List<WeChatUpdateDatabaseIndexReqCreateIndexesKeys> getKeys() {
            return keys;
        }

        public void setKeys(List<WeChatUpdateDatabaseIndexReqCreateIndexesKeys> keys) {
            this.keys = keys;
        }
    }

    class WeChatUpdateDatabaseIndexReqDropIndexesKeys {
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

    class WeChatUpdateDatabaseIndexReqDropIndexes {
        /**
         * 索引名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 是否唯一
         */
        @JsonProperty("unique")
        private Boolean unique;
        /**
         * 索引字段
         */
        @JsonProperty("keys")
        private List<WeChatUpdateDatabaseIndexReqDropIndexesKeys> keys;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Boolean getUnique() {
            return unique;
        }

        public void setUnique(Boolean unique) {
            this.unique = unique;
        }

        public List<WeChatUpdateDatabaseIndexReqDropIndexesKeys> getKeys() {
            return keys;
        }

        public void setKeys(List<WeChatUpdateDatabaseIndexReqDropIndexesKeys> keys) {
            this.keys = keys;
        }
    }

    class WeChatUpdateDatabaseIndexReq {
        /**
         * 云环境ID
         */
        @JsonProperty("env")
        private String env;
        /**
         * 集合名称
         */
        @JsonProperty("collection_name")
        private String collectionName;
        /**
         * 新增索引
         */
        @JsonProperty("create_indexes")
        private List<WeChatUpdateDatabaseIndexReqCreateIndexes> createIndexes;
        /**
         * 删除索引
         */
        @JsonProperty("drop_indexes")
        private List<WeChatUpdateDatabaseIndexReqDropIndexes> dropIndexes;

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

        public List<WeChatUpdateDatabaseIndexReqCreateIndexes> getCreateIndexes() {
            return createIndexes;
        }

        public void setCreateIndexes(List<WeChatUpdateDatabaseIndexReqCreateIndexes> createIndexes) {
            this.createIndexes = createIndexes;
        }

        public List<WeChatUpdateDatabaseIndexReqDropIndexes> getDropIndexes() {
            return dropIndexes;
        }

        public void setDropIndexes(List<WeChatUpdateDatabaseIndexReqDropIndexes> dropIndexes) {
            this.dropIndexes = dropIndexes;
        }
    }

    class WeChatUpdateDatabaseIndexResp extends WeChatBaseResp {
    }

    class WeChatGetDatabaseCountReq {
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

    class WeChatGetDatabaseCountResp extends WeChatBaseResp {
        /**
         * 记录数量
         */
        @JsonProperty("count")
        private Integer count;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }

    class WeChatAddDatabaseItemReq {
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

    class WeChatAddDatabaseItemResp extends WeChatBaseResp {
        /**
         * 插入成功的数据集合主键_id
         */
        @JsonProperty("id_list")
        private List<Integer> idList;

        public List<Integer> getIdList() {
            return idList;
        }

        public void setIdList(List<Integer> idList) {
            this.idList = idList;
        }
    }

    class WeChatDeleteDatabaseItemReq {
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

    class WeChatDeleteDatabaseItemResp extends WeChatBaseResp {
        /**
         * 删除记录数量
         */
        @JsonProperty("deleted")
        private Integer deleted;

        public Integer getDeleted() {
            return deleted;
        }

        public void setDeleted(Integer deleted) {
            this.deleted = deleted;
        }
    }

    class WeChatGetDatabaseRecordReq {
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

    class WeChatGetDatabaseRecordRespPager {
        /**
         * 偏移
         */
        @JsonProperty("Offset")
        private Integer offset;
        /**
         * 单次查询限制
         */
        @JsonProperty("Limit")
        private Integer limit;
        /**
         * 符合查询条件的记录总数
         */
        @JsonProperty("Total")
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

    class WeChatGetDatabaseRecordResp extends WeChatBaseResp {
        /**
         * 分页信息
         */
        @JsonProperty("pager")
        private WeChatGetDatabaseRecordRespPager pager;
        /**
         * 记录数组
         */
        @JsonProperty("data")
        private List<String> data;

        public WeChatGetDatabaseRecordRespPager getPager() {
            return pager;
        }

        public void setPager(WeChatGetDatabaseRecordRespPager pager) {
            this.pager = pager;
        }

        public List<String> getData() {
            return data;
        }

        public void setData(List<String> data) {
            this.data = data;
        }
    }

    class WeChatUpdateDatabaseRecordReq {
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

    class WeChatUpdateDatabaseRecordResp extends WeChatBaseResp {
        /**
         * 更新条件匹配到的结果数
         */
        @JsonProperty("matched")
        private Integer matched;
        /**
         * 修改的记录数，注意：使用set操作新插入的数据不计入修改数目
         */
        @JsonProperty("modified")
        private Integer modified;
        /**
         * 新插入记录的id，注意：只有使用set操作新插入数据时这个字段
         * 会有值
         */
        @JsonProperty("id")
        private String id;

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
    }
}
