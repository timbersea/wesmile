package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 违规和申诉管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpAppealService {

    /**
     * 创建申诉
     * 接口英文名：createAppeal
     * 第三方平台在获得商家授权后，代小程序为指定违规记录提交申诉说明与证明材料；提交成功将消耗申诉次数，审核结果可通过[事件推送-小程序申诉记录推送](api_getappealrecords)（注意：搭配 76
     * 权限集使用）或[查询申诉记录](api_getappealrecords)获取。
     */
    @POST("wxa/component/createappeal")
    WeChatCreateAppealResp createAppeal(
            @Body WeChatCreateAppealReq req);

    /**
     * 获取小程序违规处罚记录
     * 接口英文名：getIllegalRecords
     * 调用本 API 可以获取小程序的违规处罚记录。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/getillegalrecords")
    WeChatGetIllegalRecordsResp getIllegalRecords(
            @Body WeChatGetIllegalRecordsReq req);

    /**
     * 获取小程序申诉记录
     * 接口英文名：getAppealRecords
     * 调用本 API 可以获取小程序的申诉记录。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxa/getappealrecords")
    WeChatGetAppealRecordsResp getAppealRecords(
            @Body WeChatGetAppealRecordsReq req);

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

    class WeChatCreateAppealReqAppealMaterials {
        /**
         * 本条违规材料的申诉理由（必填）
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 申诉材料临时素材 id 列表（必填）；须为 uploadTempMedia 返
         * 回的 media_id
         */
        @JsonProperty("proof_material_ids")
        private List<Integer> proofMaterialIds;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public List<Integer> getProofMaterialIds() {
            return proofMaterialIds;
        }

        public void setProofMaterialIds(List<Integer> proofMaterialIds) {
            this.proofMaterialIds = proofMaterialIds;
        }
    }

    class WeChatCreateAppealReq {
        /**
         * 违规处罚记录 id，通过 getillegalrecords 返回
         */
        @JsonProperty("illegal_record_id")
        private String illegalRecordId;
        /**
         * 申诉材料列表，不能为空，且元素数量须与该违规记录包含的违规
         * 材料数量一一对应
         */
        @JsonProperty("appeal_materials")
        private List<WeChatCreateAppealReqAppealMaterials> appealMaterials;

        public String getIllegalRecordId() {
            return illegalRecordId;
        }

        public void setIllegalRecordId(String illegalRecordId) {
            this.illegalRecordId = illegalRecordId;
        }

        public List<WeChatCreateAppealReqAppealMaterials> getAppealMaterials() {
            return appealMaterials;
        }

        public void setAppealMaterials(List<WeChatCreateAppealReqAppealMaterials> appealMaterials) {
            this.appealMaterials = appealMaterials;
        }
    }

    class WeChatCreateAppealResp extends WeChatBaseResp {
    }

    class WeChatGetIllegalRecordsReq {
        /**
         * 查询时间段的开始时间，如果不填，则表示end_time之前90天内的
         * 记录
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 查询时间段的结束时间，如果不填，则表示start_time之后90天内
         * 的记录
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;

        public Integer getStartTime() {
            return startTime;
        }

        public void setStartTime(Integer startTime) {
            this.startTime = startTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }
    }

    class WeChatGetIllegalRecordsRespRecords {
        /**
         * 违规处罚记录id
         */
        @JsonProperty("illegal_record_id")
        private String illegalRecordId;
        /**
         * 违规处罚时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 违规原因
         */
        @JsonProperty("illegal_reason")
        private String illegalReason;
        /**
         * 违规内容
         */
        @JsonProperty("illegal_content")
        private String illegalContent;
        /**
         * 规则链接
         */
        @JsonProperty("rule_url")
        private String ruleUrl;
        /**
         * 违反的规则名称
         */
        @JsonProperty("rule_name")
        private String ruleName;
        /**
         * 案例与整改指引
         */
        @JsonProperty("case_url")
        private String caseUrl;

        public String getIllegalRecordId() {
            return illegalRecordId;
        }

        public void setIllegalRecordId(String illegalRecordId) {
            this.illegalRecordId = illegalRecordId;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getIllegalReason() {
            return illegalReason;
        }

        public void setIllegalReason(String illegalReason) {
            this.illegalReason = illegalReason;
        }

        public String getIllegalContent() {
            return illegalContent;
        }

        public void setIllegalContent(String illegalContent) {
            this.illegalContent = illegalContent;
        }

        public String getRuleUrl() {
            return ruleUrl;
        }

        public void setRuleUrl(String ruleUrl) {
            this.ruleUrl = ruleUrl;
        }

        public String getRuleName() {
            return ruleName;
        }

        public void setRuleName(String ruleName) {
            this.ruleName = ruleName;
        }

        public String getCaseUrl() {
            return caseUrl;
        }

        public void setCaseUrl(String caseUrl) {
            this.caseUrl = caseUrl;
        }
    }

    class WeChatGetIllegalRecordsResp extends WeChatBaseResp {
        /**
         * 违规处罚记录列表
         */
        @JsonProperty("records")
        private List<WeChatGetIllegalRecordsRespRecords> records;

        public List<WeChatGetIllegalRecordsRespRecords> getRecords() {
            return records;
        }

        public void setRecords(List<WeChatGetIllegalRecordsRespRecords> records) {
            this.records = records;
        }
    }

    class WeChatGetAppealRecordsReq {
        /**
         * 违规处罚记录id（通过getillegalrecords接口返回的记录id）
         */
        @JsonProperty("illegal_record_id")
        private String illegalRecordId;

        public String getIllegalRecordId() {
            return illegalRecordId;
        }

        public void setIllegalRecordId(String illegalRecordId) {
            this.illegalRecordId = illegalRecordId;
        }
    }

    class WeChatGetAppealRecordsRespRecordsMaterialsIllegalMaterial {
        /**
         * 违规内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 违规链接
         */
        @JsonProperty("content_url")
        private String contentUrl;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getContentUrl() {
            return contentUrl;
        }

        public void setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
        }
    }

    class WeChatGetAppealRecordsRespRecordsMaterialsAppealMaterial {
        /**
         * 申诉理由
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 证明材料列表(可以通过“获取临时素材”接口下载对应的材料）
         */
        @JsonProperty("proof_material_ids")
        private List<Integer> proofMaterialIds;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public List<Integer> getProofMaterialIds() {
            return proofMaterialIds;
        }

        public void setProofMaterialIds(List<Integer> proofMaterialIds) {
            this.proofMaterialIds = proofMaterialIds;
        }
    }

    class WeChatGetAppealRecordsRespRecordsMaterials {
        /**
         * 违规材料
         */
        @JsonProperty("illegal_material")
        private WeChatGetAppealRecordsRespRecordsMaterialsIllegalMaterial illegalMaterial;
        /**
         * 申诉材料（针对违规材料提供的资料）
         */
        @JsonProperty("appeal_material")
        private WeChatGetAppealRecordsRespRecordsMaterialsAppealMaterial appealMaterial;

        public WeChatGetAppealRecordsRespRecordsMaterialsIllegalMaterial getIllegalMaterial() {
            return illegalMaterial;
        }

        public void setIllegalMaterial(WeChatGetAppealRecordsRespRecordsMaterialsIllegalMaterial illegalMaterial) {
            this.illegalMaterial = illegalMaterial;
        }

        public WeChatGetAppealRecordsRespRecordsMaterialsAppealMaterial getAppealMaterial() {
            return appealMaterial;
        }

        public void setAppealMaterial(WeChatGetAppealRecordsRespRecordsMaterialsAppealMaterial appealMaterial) {
            this.appealMaterial = appealMaterial;
        }
    }

    class WeChatGetAppealRecordsRespRecords {
        /**
         * 申诉单id
         */
        @JsonProperty("appeal_record_id")
        private Integer appealRecordId;
        /**
         * 申诉时间
         */
        @JsonProperty("appeal_time")
        private Integer appealTime;
        /**
         * 申诉次数
         */
        @JsonProperty("appeal_count")
        private Integer appealCount;
        /**
         * 申诉来源（0--用户，1--服务商）
         */
        @JsonProperty("appeal_from")
        private Integer appealFrom;
        /**
         * 申诉状态
         */
        @JsonProperty("appeal_status")
        private Integer appealStatus;
        /**
         * 审核时间
         */
        @JsonProperty("audit_time")
        private Integer auditTime;
        /**
         * 审核结果理由
         */
        @JsonProperty("audit_reason")
        private String auditReason;
        /**
         * 处罚原因描述
         */
        @JsonProperty("punish_description")
        private String punishDescription;
        /**
         * 违规材料和申诉材料
         */
        @JsonProperty("materials")
        private List<WeChatGetAppealRecordsRespRecordsMaterials> materials;

        public Integer getAppealRecordId() {
            return appealRecordId;
        }

        public void setAppealRecordId(Integer appealRecordId) {
            this.appealRecordId = appealRecordId;
        }

        public Integer getAppealTime() {
            return appealTime;
        }

        public void setAppealTime(Integer appealTime) {
            this.appealTime = appealTime;
        }

        public Integer getAppealCount() {
            return appealCount;
        }

        public void setAppealCount(Integer appealCount) {
            this.appealCount = appealCount;
        }

        public Integer getAppealFrom() {
            return appealFrom;
        }

        public void setAppealFrom(Integer appealFrom) {
            this.appealFrom = appealFrom;
        }

        public Integer getAppealStatus() {
            return appealStatus;
        }

        public void setAppealStatus(Integer appealStatus) {
            this.appealStatus = appealStatus;
        }

        public Integer getAuditTime() {
            return auditTime;
        }

        public void setAuditTime(Integer auditTime) {
            this.auditTime = auditTime;
        }

        public String getAuditReason() {
            return auditReason;
        }

        public void setAuditReason(String auditReason) {
            this.auditReason = auditReason;
        }

        public String getPunishDescription() {
            return punishDescription;
        }

        public void setPunishDescription(String punishDescription) {
            this.punishDescription = punishDescription;
        }

        public List<WeChatGetAppealRecordsRespRecordsMaterials> getMaterials() {
            return materials;
        }

        public void setMaterials(List<WeChatGetAppealRecordsRespRecordsMaterials> materials) {
            this.materials = materials;
        }
    }

    class WeChatGetAppealRecordsResp extends WeChatBaseResp {
        /**
         * 申诉记录列表
         */
        @JsonProperty("records")
        private List<WeChatGetAppealRecordsRespRecords> records;

        public List<WeChatGetAppealRecordsRespRecords> getRecords() {
            return records;
        }

        public void setRecords(List<WeChatGetAppealRecordsRespRecords> records) {
            this.records = records;
        }
    }
}
