package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 结算数据接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsSettlementService {

    /**
     * 获取小程序结算收入数据
     * 接口英文名：GetSettlement
     * 该 API 用于获取小程序结算收入数据。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetSettlementResp getSettlement(
            @Body WeChatGetSettlementReq req);

    /**
     * 获取服务商结算收入数据
     * 接口英文名：GetAgencySettlement
     * 该 API 用于获取服务商结算收入数据。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/getdefaultamsinfo")
    WeChatGetAgencySettlementResp getAgencySettlement(
            @Body WeChatGetAgencySettlementReq req);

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

    class WeChatGetSettlementReq {
        /**
         * 数据返回页数
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 每页返回数据条数
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 获取数据的开始时间 yyyy-mm-dd
         */
        @JsonProperty("start_date")
        private String startDate;
        /**
         * 获取数据的结束时间 yyyy-mm-dd
         */
        @JsonProperty("end_date")
        private String endDate;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getStartDate() {
            return startDate;
        }

        public void setStartDate(String startDate) {
            this.startDate = startDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetSettlementRespSettlementListSlotRevenue {
        /**
         * 产生收入的广告位
         */
        @JsonProperty("slot_id")
        private String slotId;
        /**
         * 该广告位结算金额
         */
        @JsonProperty("slot_settled_revenue")
        private Integer slotSettledRevenue;

        public String getSlotId() {
            return slotId;
        }

        public void setSlotId(String slotId) {
            this.slotId = slotId;
        }

        public Integer getSlotSettledRevenue() {
            return slotSettledRevenue;
        }

        public void setSlotSettledRevenue(Integer slotSettledRevenue) {
            this.slotSettledRevenue = slotSettledRevenue;
        }
    }

    class WeChatGetSettlementRespSettlementList {
        /**
         * 数据更新时间
         */
        @JsonProperty("date")
        private String date;
        /**
         * 日期区间
         */
        @JsonProperty("zone")
        private String zone;
        /**
         * 收入月份
         */
        @JsonProperty("month")
        private String month;
        /**
         * 1 = 上半月，2 = 下半月
         */
        @JsonProperty("order")
        private Integer order;
        /**
         * 1 = 结算中；2、3 = 已结算；4 = 付款中；5 = 已付款
         */
        @JsonProperty("sett_status")
        private Integer settStatus;
        /**
         * 区间内结算收入
         */
        @JsonProperty("settled_revenue")
        private Integer settledRevenue;
        /**
         * 结算单编号
         */
        @JsonProperty("sett_no")
        private String settNo;
        /**
         * 申请补发结算单次数
         */
        @JsonProperty("mail_send_cnt")
        private String mailSendCnt;
        /**
         * slot_revenue
         */
        @JsonProperty("slot_revenue")
        private List<WeChatGetSettlementRespSettlementListSlotRevenue> slotRevenue;

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getZone() {
            return zone;
        }

        public void setZone(String zone) {
            this.zone = zone;
        }

        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public Integer getOrder() {
            return order;
        }

        public void setOrder(Integer order) {
            this.order = order;
        }

        public Integer getSettStatus() {
            return settStatus;
        }

        public void setSettStatus(Integer settStatus) {
            this.settStatus = settStatus;
        }

        public Integer getSettledRevenue() {
            return settledRevenue;
        }

        public void setSettledRevenue(Integer settledRevenue) {
            this.settledRevenue = settledRevenue;
        }

        public String getSettNo() {
            return settNo;
        }

        public void setSettNo(String settNo) {
            this.settNo = settNo;
        }

        public String getMailSendCnt() {
            return mailSendCnt;
        }

        public void setMailSendCnt(String mailSendCnt) {
            this.mailSendCnt = mailSendCnt;
        }

        public List<WeChatGetSettlementRespSettlementListSlotRevenue> getSlotRevenue() {
            return slotRevenue;
        }

        public void setSlotRevenue(List<WeChatGetSettlementRespSettlementListSlotRevenue> slotRevenue) {
            this.slotRevenue = slotRevenue;
        }
    }

    class WeChatGetSettlementResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 返回错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 累计收入
         */
        @JsonProperty("revenue_all")
        private Integer revenueAll;
        /**
         * 扣除金额
         */
        @JsonProperty("penalty_all")
        private Integer penaltyAll;
        /**
         * 已结算金额
         */
        @JsonProperty("settled_revenue_all")
        private Integer settledRevenueAll;
        /**
         * settlement_list
         */
        @JsonProperty("settlement_list")
        private List<WeChatGetSettlementRespSettlementList> settlementList;
        /**
         * 请求返回总条数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public Integer getRevenueAll() {
            return revenueAll;
        }

        public void setRevenueAll(Integer revenueAll) {
            this.revenueAll = revenueAll;
        }

        public Integer getPenaltyAll() {
            return penaltyAll;
        }

        public void setPenaltyAll(Integer penaltyAll) {
            this.penaltyAll = penaltyAll;
        }

        public Integer getSettledRevenueAll() {
            return settledRevenueAll;
        }

        public void setSettledRevenueAll(Integer settledRevenueAll) {
            this.settledRevenueAll = settledRevenueAll;
        }

        public List<WeChatGetSettlementRespSettlementList> getSettlementList() {
            return settlementList;
        }

        public void setSettlementList(List<WeChatGetSettlementRespSettlementList> settlementList) {
            this.settlementList = settlementList;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetAgencySettlementReq {
        /**
         * 数据返回页数
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 每页返回数据条数
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 获取数据的开始时间 yyyy-mm-dd
         */
        @JsonProperty("start_date")
        private String startDate;
        /**
         * 获取数据的结束时间 yyyy-mm-dd
         */
        @JsonProperty("end_date")
        private String endDate;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getStartDate() {
            return startDate;
        }

        public void setStartDate(String startDate) {
            this.startDate = startDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetAgencySettlementRespSettlementListSlotRevenue {
        /**
         * 产生收入的广告位
         */
        @JsonProperty("slot_id")
        private String slotId;
        /**
         * 该广告位结算金额
         */
        @JsonProperty("slot_settled_revenue")
        private Integer slotSettledRevenue;

        public String getSlotId() {
            return slotId;
        }

        public void setSlotId(String slotId) {
            this.slotId = slotId;
        }

        public Integer getSlotSettledRevenue() {
            return slotSettledRevenue;
        }

        public void setSlotSettledRevenue(Integer slotSettledRevenue) {
            this.slotSettledRevenue = slotSettledRevenue;
        }
    }

    class WeChatGetAgencySettlementRespSettlementList {
        /**
         * 数据更新时间
         */
        @JsonProperty("date")
        private String date;
        /**
         * 日期区间
         */
        @JsonProperty("zone")
        private String zone;
        /**
         * 收入月份
         */
        @JsonProperty("month")
        private String month;
        /**
         * 1 = 上半月，2 = 下半月
         */
        @JsonProperty("order")
        private Integer order;
        /**
         * 1 = 结算中；2、3 = 已结算；4 = 付款中；5 = 已付款
         */
        @JsonProperty("sett_status")
        private Integer settStatus;
        /**
         * 区间内结算收入
         */
        @JsonProperty("settled_revenue")
        private Integer settledRevenue;
        /**
         * 结算单编号
         */
        @JsonProperty("sett_no")
        private String settNo;
        /**
         * 申请补发结算单次数
         */
        @JsonProperty("mail_send_cnt")
        private String mailSendCnt;
        /**
         * slot_revenue
         */
        @JsonProperty("slot_revenue")
        private List<WeChatGetAgencySettlementRespSettlementListSlotRevenue> slotRevenue;

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getZone() {
            return zone;
        }

        public void setZone(String zone) {
            this.zone = zone;
        }

        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public Integer getOrder() {
            return order;
        }

        public void setOrder(Integer order) {
            this.order = order;
        }

        public Integer getSettStatus() {
            return settStatus;
        }

        public void setSettStatus(Integer settStatus) {
            this.settStatus = settStatus;
        }

        public Integer getSettledRevenue() {
            return settledRevenue;
        }

        public void setSettledRevenue(Integer settledRevenue) {
            this.settledRevenue = settledRevenue;
        }

        public String getSettNo() {
            return settNo;
        }

        public void setSettNo(String settNo) {
            this.settNo = settNo;
        }

        public String getMailSendCnt() {
            return mailSendCnt;
        }

        public void setMailSendCnt(String mailSendCnt) {
            this.mailSendCnt = mailSendCnt;
        }

        public List<WeChatGetAgencySettlementRespSettlementListSlotRevenue> getSlotRevenue() {
            return slotRevenue;
        }

        public void setSlotRevenue(List<WeChatGetAgencySettlementRespSettlementListSlotRevenue> slotRevenue) {
            this.slotRevenue = slotRevenue;
        }
    }

    class WeChatGetAgencySettlementResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 返回错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 累计收入
         */
        @JsonProperty("revenue_all")
        private Integer revenueAll;
        /**
         * 扣除金额
         */
        @JsonProperty("penalty_all")
        private Integer penaltyAll;
        /**
         * 已结算金额
         */
        @JsonProperty("settled_revenue_all")
        private Integer settledRevenueAll;
        /**
         * settlement_list
         */
        @JsonProperty("settlement_list")
        private List<WeChatGetAgencySettlementRespSettlementList> settlementList;
        /**
         * 请求返回总条数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public Integer getRevenueAll() {
            return revenueAll;
        }

        public void setRevenueAll(Integer revenueAll) {
            this.revenueAll = revenueAll;
        }

        public Integer getPenaltyAll() {
            return penaltyAll;
        }

        public void setPenaltyAll(Integer penaltyAll) {
            this.penaltyAll = penaltyAll;
        }

        public Integer getSettledRevenueAll() {
            return settledRevenueAll;
        }

        public void setSettledRevenueAll(Integer settledRevenueAll) {
            this.settledRevenueAll = settledRevenueAll;
        }

        public List<WeChatGetAgencySettlementRespSettlementList> getSettlementList() {
            return settlementList;
        }

        public void setSettlementList(List<WeChatGetAgencySettlementRespSettlementList> settlementList) {
            this.settlementList = settlementList;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }
}
