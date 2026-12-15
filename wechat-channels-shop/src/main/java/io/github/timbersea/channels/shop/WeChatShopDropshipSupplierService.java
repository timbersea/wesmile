package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 关联代发合作供货商接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopDropshipSupplierService {

    /**
     * 获取供货商列表
     * 接口英文名：get_supplier_list
     * 本接口用于获取已关联的供货商列表。
     */
    @POST("channels/ec/supplier/relation/get_supplier_list")
    WeChatGetSupplierListResp getSupplierList(
            @Body WeChatGetSupplierListReq req);

    /**
     * 申请关联供货商
     * 接口英文名：invite_supplier
     * 本接口用于商家申请与供货商建立关联。商家发起申请后，需等待供货商同意确认，即完成关联。
     */
    @POST("channels/ec/supplier/relation/invite_supplier")
    WeChatInviteSupplierResp inviteSupplier(
            @Body WeChatInviteSupplierReq req);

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

    class WeChatGetSupplierListReq {
        /**
         * 偏移量
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 单页数量
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;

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
    }

    class WeChatGetSupplierListRespList {
        /**
         * 供货商名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 供货商appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 绑定审核状态
         */
        @JsonProperty("bind_audit_status")
        private Integer bindAuditStatus;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getBindAuditStatus() {
            return bindAuditStatus;
        }

        public void setBindAuditStatus(Integer bindAuditStatus) {
            this.bindAuditStatus = bindAuditStatus;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatGetSupplierListResp extends WeChatBaseResp {
        /**
         * 供货商列表
         */
        @JsonProperty("list")
        private WeChatGetSupplierListRespList list;
        /**
         * 列表总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public WeChatGetSupplierListRespList getList() {
            return list;
        }

        public void setList(WeChatGetSupplierListRespList list) {
            this.list = list;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatInviteSupplierReq {
        /**
         * 申请关联的供货商的appid
         */
        @JsonProperty("supplier_appid")
        private String supplierAppid;
        /**
         * 第三方服务商ServiceID。当第三方平台代商家调用时，该字段【
         * 必填】，且平台将校验该ServiceID与实际调用方的一致性。
         * 非必填
         */
        @JsonProperty("service_id")
        private Integer serviceId;
        /**
         * 第三方服务商备注信息，应清晰说明具体的调用场景。平台建议第
         * 三方服务商无特殊情况下均传入备注信息，详见接口注意事项。
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;

        public String getSupplierAppid() {
            return supplierAppid;
        }

        public void setSupplierAppid(String supplierAppid) {
            this.supplierAppid = supplierAppid;
        }

        public Integer getServiceId() {
            return serviceId;
        }

        public void setServiceId(Integer serviceId) {
            this.serviceId = serviceId;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatInviteSupplierResp extends WeChatBaseResp {
    }
}
