package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 广告数据接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsAdDataService {

    /**
     * 获取小程序广告汇总数据
     * 接口英文名：GetAdposGenenral
     * 该 API 用于获取小程序广告汇总数据。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAdposGenenralResp getAdposGenenral(
            @Body WeChatGetAdposGenenralReq req);

    /**
     * 获取小程序广告细分数据
     * 接口英文名：GetAdposDetail
     * 该 API 用于获取小程序广告细分数据。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAdposDetailResp getAdposDetail(
            @Body WeChatGetAdposDetailReq req);

    /**
     * 获取服务商广告汇总数据
     * 接口英文名：GetAgencyAdsStat
     * 该 API 用于获取服务商通过流量主代运营模式产生的广告汇总数据。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/getdefaultamsinfo")
    WeChatGetAgencyAdsStatResp getAgencyAdsStat(
            @Body WeChatGetAgencyAdsStatReq req);

    /**
     * 获取服务商广告明细数据
     * 接口英文名：GetAgencyAdsDetail
     * 该 API 用于获取授权服务商进行流量主代运营，分小程序产生的广告细分数据，最小颗粒度为广告单元id（aduint）。使用过程中如遇到问题，可在[开放平台服务商专区交流专区 | 微信开放社区]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595</a>)发帖交流。
     */
    @POST("wxa/getdefaultamsinfo")
    WeChatGetAgencyAdsDetailResp getAgencyAdsDetail(
            @Body WeChatGetAgencyAdsDetailReq req);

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

    class WeChatGetAdposGenenralReq {
        /**
         * 返回第几页数据
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 当页返回数据条数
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
        /**
         * 广告位类型名称
         * 非必填
         */
        @JsonProperty("ad_slot")
        private String adSlot;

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

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }
    }

    class WeChatGetAdposGenenralRespList {
        /**
         * 广告位类型id
         */
        @JsonProperty("slot_id")
        private Integer slotId;
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 日期
         */
        @JsonProperty("date")
        private String date;
        /**
         * 拉取数
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * 曝光量
         */
        @JsonProperty("exposure_count")
        private Integer exposureCount;
        /**
         * 曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 点击量
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 小程序分账收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 广告千次曝光收益(分)
         */
        @JsonProperty("ecpm")
        private Integer ecpm;

        public Integer getSlotId() {
            return slotId;
        }

        public void setSlotId(Integer slotId) {
            this.slotId = slotId;
        }

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(Integer exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Integer getEcpm() {
            return ecpm;
        }

        public void setEcpm(Integer ecpm) {
            this.ecpm = ecpm;
        }
    }

    class WeChatGetAdposGenenralRespSummary {
        /**
         * 总拉取量
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * 总曝光量
         */
        @JsonProperty("exposure_count")
        private Integer exposureCount;
        /**
         * 总曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 总点击量
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 总点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 小程序分账总收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 广告千次曝光收益(分)
         */
        @JsonProperty("ecpm")
        private Integer ecpm;

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(Integer exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Integer getEcpm() {
            return ecpm;
        }

        public void setEcpm(Integer ecpm) {
            this.ecpm = ecpm;
        }
    }

    class WeChatGetAdposGenenralResp extends WeChatBaseResp {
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
         * list
         */
        @JsonProperty("list")
        private List<WeChatGetAdposGenenralRespList> list;
        /**
         * summary
         */
        @JsonProperty("summary")
        private WeChatGetAdposGenenralRespSummary summary;
        /**
         * list返回总条数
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

        public List<WeChatGetAdposGenenralRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetAdposGenenralRespList> list) {
            this.list = list;
        }

        public WeChatGetAdposGenenralRespSummary getSummary() {
            return summary;
        }

        public void setSummary(WeChatGetAdposGenenralRespSummary summary) {
            this.summary = summary;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetAdposDetailReq {
        /**
         * 返回第几页数据
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 当页返回数据条数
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
        /**
         * 广告位类型名称
         * 非必填
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 广告单元ID
         * 非必填
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;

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

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }
    }

    class WeChatGetAdposDetailRespListStatItem {
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 数据日期
         */
        @JsonProperty("date")
        private String date;
        /**
         * 拉取量
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * 曝光量
         */
        @JsonProperty("exposure_count")
        private Integer exposureCount;
        /**
         * 曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 点击量
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 小程序分账收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 广告千次曝光收益(分)
         */
        @JsonProperty("ecpm")
        private Integer ecpm;

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(Integer exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Integer getEcpm() {
            return ecpm;
        }

        public void setEcpm(Integer ecpm) {
            this.ecpm = ecpm;
        }
    }

    class WeChatGetAdposDetailRespList {
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;
        /**
         * 广告位名称
         */
        @JsonProperty("ad_unit_name")
        private String adUnitName;
        /**
         * stat_item
         */
        @JsonProperty("stat_item")
        private WeChatGetAdposDetailRespListStatItem statItem;

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }

        public String getAdUnitName() {
            return adUnitName;
        }

        public void setAdUnitName(String adUnitName) {
            this.adUnitName = adUnitName;
        }

        public WeChatGetAdposDetailRespListStatItem getStatItem() {
            return statItem;
        }

        public void setStatItem(WeChatGetAdposDetailRespListStatItem statItem) {
            this.statItem = statItem;
        }
    }

    class WeChatGetAdposDetailResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * list
         */
        @JsonProperty("list")
        private List<WeChatGetAdposDetailRespList> list;
        /**
         * 请求返回总数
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

        public List<WeChatGetAdposDetailRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetAdposDetailRespList> list) {
            this.list = list;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetAgencyAdsStatReq {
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
         * 获取数据的开始时间yyyy-mm-dd
         */
        @JsonProperty("start_date")
        private String startDate;
        /**
         * 获取数据的结束时间yyyy-mm-dd
         */
        @JsonProperty("end_date")
        private String endDate;
        /**
         * 广告位类型名称
         * 非必填
         */
        @JsonProperty("ad_slot")
        private String adSlot;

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

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }
    }

    class WeChatGetAgencyAdsStatRespSummary {
        /**
         * 总点击数
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 总曝光数
         */
        @JsonProperty("exposure_count")
        private String exposureCount;
        /**
         * 总广告收入(分)
         */
        @JsonProperty("income")
        private Integer income;
        /**
         * 总拉取量
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * 汇总eCPM(分)
         */
        @JsonProperty("ecpm")
        private Integer ecpm;
        /**
         * 汇总曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 汇总点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 总小程序分账后收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 总服务商分账后收入(分)
         */
        @JsonProperty("agency_income")
        private Integer agencyIncome;
        /**
         * 总曝光uv
         */
        @JsonProperty("exposure_uv")
        private Integer exposureUv;
        /**
         * 总打开uv
         */
        @JsonProperty("open_uv")
        private Integer openUv;

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public String getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(String exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getIncome() {
            return income;
        }

        public void setIncome(Integer income) {
            this.income = income;
        }

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getEcpm() {
            return ecpm;
        }

        public void setEcpm(Integer ecpm) {
            this.ecpm = ecpm;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Integer getAgencyIncome() {
            return agencyIncome;
        }

        public void setAgencyIncome(Integer agencyIncome) {
            this.agencyIncome = agencyIncome;
        }

        public Integer getExposureUv() {
            return exposureUv;
        }

        public void setExposureUv(Integer exposureUv) {
            this.exposureUv = exposureUv;
        }

        public Integer getOpenUv() {
            return openUv;
        }

        public void setOpenUv(Integer openUv) {
            this.openUv = openUv;
        }
    }

    class WeChatGetAgencyAdsStatRespList {
        /**
         * 日期
         */
        @JsonProperty("date")
        private String date;
        /**
         * 点击数
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 曝光数
         */
        @JsonProperty("exposure_count")
        private Integer exposureCount;
        /**
         * 单日总广告收入(分)
         */
        @JsonProperty("income")
        private Integer income;
        /**
         * 拉取量
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * eCPM(分)
         */
        @JsonProperty("ecpm")
        private Integer ecpm;
        /**
         * 曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 小程序分账后收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 服务商分账后收入(分)
         */
        @JsonProperty("agency_income")
        private Integer agencyIncome;
        /**
         * 小程序appid
         */
        @JsonProperty("publisher_appid")
        private String publisherAppid;

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public Integer getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(Integer exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getIncome() {
            return income;
        }

        public void setIncome(Integer income) {
            this.income = income;
        }

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getEcpm() {
            return ecpm;
        }

        public void setEcpm(Integer ecpm) {
            this.ecpm = ecpm;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Integer getAgencyIncome() {
            return agencyIncome;
        }

        public void setAgencyIncome(Integer agencyIncome) {
            this.agencyIncome = agencyIncome;
        }

        public String getPublisherAppid() {
            return publisherAppid;
        }

        public void setPublisherAppid(String publisherAppid) {
            this.publisherAppid = publisherAppid;
        }
    }

    class WeChatGetAgencyAdsStatResp extends WeChatBaseResp {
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
         * summary
         */
        @JsonProperty("summary")
        private List<WeChatGetAgencyAdsStatRespSummary> summary;
        /**
         * list
         */
        @JsonProperty("list")
        private List<WeChatGetAgencyAdsStatRespList> list;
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

        public List<WeChatGetAgencyAdsStatRespSummary> getSummary() {
            return summary;
        }

        public void setSummary(List<WeChatGetAgencyAdsStatRespSummary> summary) {
            this.summary = summary;
        }

        public List<WeChatGetAgencyAdsStatRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetAgencyAdsStatRespList> list) {
            this.list = list;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetAgencyAdsDetailReq {
        /**
         * 返回第几页数据
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 当页返回数据条数(最大为200)
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 获取数据的开始时间yyyy-mm-dd
         */
        @JsonProperty("start_date")
        private String startDate;
        /**
         * 获取数据的结束时间yyyy-mm-dd
         */
        @JsonProperty("end_date")
        private String endDate;
        /**
         * 广告位类型名称
         * 非必填
         */
        @JsonProperty("ad_slot")
        private String adSlot;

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

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }
    }

    class WeChatGetAgencyAdsDetailRespListStatItem {
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 数据日期
         */
        @JsonProperty("date")
        private String date;
        /**
         * 拉取量
         */
        @JsonProperty("req_succ_count")
        private Integer reqSuccCount;
        /**
         * 曝光量
         */
        @JsonProperty("exposure_count")
        private Integer exposureCount;
        /**
         * 曝光率
         */
        @JsonProperty("exposure_rate")
        private Integer exposureRate;
        /**
         * 点击量
         */
        @JsonProperty("click_count")
        private Integer clickCount;
        /**
         * 点击率
         */
        @JsonProperty("click_rate")
        private Integer clickRate;
        /**
         * 广告总收入(分)
         */
        @JsonProperty("income")
        private Integer income;
        /**
         * 小程序分账后收入(分)
         */
        @JsonProperty("publisher_income")
        private Integer publisherIncome;
        /**
         * 服务商分账后收入(分)
         */
        @JsonProperty("agency_income")
        private Boolean agencyIncome;
        /**
         * 广告千次曝光收益(分)
         */
        @JsonProperty("ecpm")
        private Boolean ecpm;

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Integer getReqSuccCount() {
            return reqSuccCount;
        }

        public void setReqSuccCount(Integer reqSuccCount) {
            this.reqSuccCount = reqSuccCount;
        }

        public Integer getExposureCount() {
            return exposureCount;
        }

        public void setExposureCount(Integer exposureCount) {
            this.exposureCount = exposureCount;
        }

        public Integer getExposureRate() {
            return exposureRate;
        }

        public void setExposureRate(Integer exposureRate) {
            this.exposureRate = exposureRate;
        }

        public Integer getClickCount() {
            return clickCount;
        }

        public void setClickCount(Integer clickCount) {
            this.clickCount = clickCount;
        }

        public Integer getClickRate() {
            return clickRate;
        }

        public void setClickRate(Integer clickRate) {
            this.clickRate = clickRate;
        }

        public Integer getIncome() {
            return income;
        }

        public void setIncome(Integer income) {
            this.income = income;
        }

        public Integer getPublisherIncome() {
            return publisherIncome;
        }

        public void setPublisherIncome(Integer publisherIncome) {
            this.publisherIncome = publisherIncome;
        }

        public Boolean getAgencyIncome() {
            return agencyIncome;
        }

        public void setAgencyIncome(Boolean agencyIncome) {
            this.agencyIncome = agencyIncome;
        }

        public Boolean getEcpm() {
            return ecpm;
        }

        public void setEcpm(Boolean ecpm) {
            this.ecpm = ecpm;
        }
    }

    class WeChatGetAgencyAdsDetailRespList {
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;
        /**
         * 广告位名称
         */
        @JsonProperty("ad_unit_name")
        private String adUnitName;
        /**
         * 小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * stat_item
         */
        @JsonProperty("stat_item")
        private List<WeChatGetAgencyAdsDetailRespListStatItem> statItem;

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }

        public String getAdUnitName() {
            return adUnitName;
        }

        public void setAdUnitName(String adUnitName) {
            this.adUnitName = adUnitName;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public List<WeChatGetAgencyAdsDetailRespListStatItem> getStatItem() {
            return statItem;
        }

        public void setStatItem(List<WeChatGetAgencyAdsDetailRespListStatItem> statItem) {
            this.statItem = statItem;
        }
    }

    class WeChatGetAgencyAdsDetailResp extends WeChatBaseResp {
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
         * list
         */
        @JsonProperty("list")
        private List<WeChatGetAgencyAdsDetailRespList> list;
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

        public List<WeChatGetAgencyAdsDetailRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetAgencyAdsDetailRespList> list) {
            this.list = list;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }
}
