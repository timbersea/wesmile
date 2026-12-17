package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 留资组件管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLeadsService {

    /**
     * 按直播场次获取留资信息详情
     * 接口英文名：getleadsinfobyrequestid
     * 通过该接口可按直播场次获取留资信息详情。
     */
    @POST("channels/leads/get_leads_info_by_request_id")
    WeChatGetleadsinfobyrequestidResp getleadsinfobyrequestid(
            @Body WeChatGetleadsinfobyrequestidReq req);

    /**
     * 按时间获取留资信息详情
     * 接口英文名：getleadsinfobycomponentid
     * 通过该接口可按时间获取留资信息详情。
     */
    @POST("channels/leads/get_leads_info_by_component_id")
    WeChatGetleadsinfobycomponentidResp getleadsinfobycomponentid(
            @Body WeChatGetleadsinfobycomponentidReq req);

    /**
     * 获取留资request_id列表详情
     * 接口英文名：getleadsrequestid
     * 通过该接口可获取留资request_id列表详情。
     */
    @POST("channels/leads/get_leads_request_id")
    WeChatGetleadsrequestidResp getleadsrequestid(
            @Body WeChatGetleadsrequestidReq req);

    /**
     * 获取留资组件直播推广记录信息详情
     * 接口英文名：getleadscomponentpromoterecord
     * 通过该接口可获取留资组件直播推广记录信息详情
     */
    @POST("channels/leads/get_leads_component_promote_record")
    WeChatGetleadscomponentpromoterecordResp getleadscomponentpromoterecord(
            @Body WeChatGetleadscomponentpromoterecordReq req);

    /**
     * 获取留资组件Id列表详情
     * 接口英文名：getleadscomponentid
     * 通过该接口可获取留资组件ld列表详情。
     */
    @POST("channels/leads/get_leads_component_id")
    WeChatGetleadscomponentidResp getleadscomponentid(
            @Body WeChatGetleadscomponentidReq req);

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

    class WeChatGetleadsinfobyrequestidReq {
        /**
         * 用于查询某个留资组件某场直播收集的留资信息
         */
        @JsonProperty("request_id")
        private String requestId;
        /**
         * 顺序翻页，传入上次请求返回的last_buffer, 会从上次返回的结
         * 果往后翻一页
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 接口版本号
         */
        @JsonProperty("version")
        private Integer version;

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatGetleadsinfobyrequestidRespUserDataLeadsData {
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 值
         */
        @JsonProperty("value")
        private String value;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    class WeChatGetleadsinfobyrequestidRespUserData {
        /**
         * 名称
         */
        @JsonProperty("anchor_nickname")
        private String anchorNickname;
        /**
         * 直播开始时间
         */
        @JsonProperty("live_start_time")
        private Integer liveStartTime;
        /**
         * 直播描述
         */
        @JsonProperty("live_description")
        private String liveDescription;
        /**
         * 关闭标识
         */
        @JsonProperty("close_flag")
        private Integer closeFlag;
        /**
         * leads_data
         */
        @JsonProperty("leads_data")
        private List<WeChatGetleadsinfobyrequestidRespUserDataLeadsData> leadsData;

        public String getAnchorNickname() {
            return anchorNickname;
        }

        public void setAnchorNickname(String anchorNickname) {
            this.anchorNickname = anchorNickname;
        }

        public Integer getLiveStartTime() {
            return liveStartTime;
        }

        public void setLiveStartTime(Integer liveStartTime) {
            this.liveStartTime = liveStartTime;
        }

        public String getLiveDescription() {
            return liveDescription;
        }

        public void setLiveDescription(String liveDescription) {
            this.liveDescription = liveDescription;
        }

        public Integer getCloseFlag() {
            return closeFlag;
        }

        public void setCloseFlag(Integer closeFlag) {
            this.closeFlag = closeFlag;
        }

        public List<WeChatGetleadsinfobyrequestidRespUserDataLeadsData> getLeadsData() {
            return leadsData;
        }

        public void setLeadsData(List<WeChatGetleadsinfobyrequestidRespUserDataLeadsData> leadsData) {
            this.leadsData = leadsData;
        }
    }

    class WeChatGetleadsinfobyrequestidResp extends WeChatBaseResp {
        /**
         * 用户留资信息列表
         */
        @JsonProperty("user_data")
        private List<WeChatGetleadsinfobyrequestidRespUserData> userData;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有留资信息
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<WeChatGetleadsinfobyrequestidRespUserData> getUserData() {
            return userData;
        }

        public void setUserData(List<WeChatGetleadsinfobyrequestidRespUserData> userData) {
            this.userData = userData;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }

    class WeChatGetleadsinfobycomponentidReq {
        /**
         * 用于查询某个留资组件某段时间内收集的留资信息
         */
        @JsonProperty("leads_component_id")
        private String leadsComponentId;
        /**
         * 开始时间
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 顺序翻页，传入上次请求返回的last_buffer, 会从上次返回的结
         * 果往后翻一页
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 接口版本号
         */
        @JsonProperty("version")
        private Integer version;

        public String getLeadsComponentId() {
            return leadsComponentId;
        }

        public void setLeadsComponentId(String leadsComponentId) {
            this.leadsComponentId = leadsComponentId;
        }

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

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatGetleadsinfobycomponentidResp extends WeChatBaseResp {
        /**
         * 用户留资信息列表
         */
        @JsonProperty("user_data")
        private List<String> userData;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有留资信息
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<String> getUserData() {
            return userData;
        }

        public void setUserData(List<String> userData) {
            this.userData = userData;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }

    class WeChatGetleadsrequestidReq {
        /**
         * 用于查询某个留资组件的直播列表对应的request_id列表信息
         */
        @JsonProperty("leads_component_id")
        private String leadsComponentId;
        /**
         * 顺序翻页，传入上次请求返回的last_buffer, 会从上次返回的结
         * 果往后翻一页
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;

        public String getLeadsComponentId() {
            return leadsComponentId;
        }

        public void setLeadsComponentId(String leadsComponentId) {
            this.leadsComponentId = leadsComponentId;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }
    }

    class WeChatGetleadsrequestidRespItem {
        /**
         * 某一场直播对应的留资信息请求id
         */
        @JsonProperty("request_id")
        private String requestId;
        /**
         * 直播开始时间
         */
        @JsonProperty("live_start_time")
        private Integer liveStartTime;
        /**
         * 直播描述
         */
        @JsonProperty("live_description")
        private String liveDescription;

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public Integer getLiveStartTime() {
            return liveStartTime;
        }

        public void setLiveStartTime(Integer liveStartTime) {
            this.liveStartTime = liveStartTime;
        }

        public String getLiveDescription() {
            return liveDescription;
        }

        public void setLiveDescription(String liveDescription) {
            this.liveDescription = liveDescription;
        }
    }

    class WeChatGetleadsrequestidResp extends WeChatBaseResp {
        /**
         * 直播功能
         */
        @JsonProperty("item")
        private List<WeChatGetleadsrequestidRespItem> item;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有留资信息
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<WeChatGetleadsrequestidRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetleadsrequestidRespItem> item) {
            this.item = item;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }

    class WeChatGetleadscomponentpromoterecordReq {
        /**
         * 用于查询某个留资组件某段时间内的直播推广记录信息
         */
        @JsonProperty("leads_component_id")
        private String leadsComponentId;
        /**
         * 开始时间
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 顺序翻页，传入上次请求返回的last_buffer, 会从上次返回的结
         * 果往后翻一页
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;

        public String getLeadsComponentId() {
            return leadsComponentId;
        }

        public void setLeadsComponentId(String leadsComponentId) {
            this.leadsComponentId = leadsComponentId;
        }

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

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }
    }

    class WeChatGetleadscomponentpromoterecordRespRecordData {
        /**
         * 名称
         */
        @JsonProperty("anchor_nickname")
        private String anchorNickname;
        /**
         * 直播描述
         */
        @JsonProperty("live_description")
        private String liveDescription;
        /**
         * 直播开始时间
         */
        @JsonProperty("live_start_time")
        private Integer liveStartTime;
        /**
         * 直播观众数量
         */
        @JsonProperty("live_audience_count")
        private String liveAudienceCount;
        /**
         * uv值
         */
        @JsonProperty("exposure_uv")
        private String exposureUv;
        /**
         * 点击率
         */
        @JsonProperty("click_uv")
        private String clickUv;
        /**
         * 点击转化率
         */
        @JsonProperty("exposure_click_rate")
        private Boolean exposureClickRate;
        /**
         * leads_num
         */
        @JsonProperty("leads_num")
        private String leadsNum;
        /**
         * close_flag
         */
        @JsonProperty("close_flag")
        private Integer closeFlag;

        public String getAnchorNickname() {
            return anchorNickname;
        }

        public void setAnchorNickname(String anchorNickname) {
            this.anchorNickname = anchorNickname;
        }

        public String getLiveDescription() {
            return liveDescription;
        }

        public void setLiveDescription(String liveDescription) {
            this.liveDescription = liveDescription;
        }

        public Integer getLiveStartTime() {
            return liveStartTime;
        }

        public void setLiveStartTime(Integer liveStartTime) {
            this.liveStartTime = liveStartTime;
        }

        public String getLiveAudienceCount() {
            return liveAudienceCount;
        }

        public void setLiveAudienceCount(String liveAudienceCount) {
            this.liveAudienceCount = liveAudienceCount;
        }

        public String getExposureUv() {
            return exposureUv;
        }

        public void setExposureUv(String exposureUv) {
            this.exposureUv = exposureUv;
        }

        public String getClickUv() {
            return clickUv;
        }

        public void setClickUv(String clickUv) {
            this.clickUv = clickUv;
        }

        public Boolean getExposureClickRate() {
            return exposureClickRate;
        }

        public void setExposureClickRate(Boolean exposureClickRate) {
            this.exposureClickRate = exposureClickRate;
        }

        public String getLeadsNum() {
            return leadsNum;
        }

        public void setLeadsNum(String leadsNum) {
            this.leadsNum = leadsNum;
        }

        public Integer getCloseFlag() {
            return closeFlag;
        }

        public void setCloseFlag(Integer closeFlag) {
            this.closeFlag = closeFlag;
        }
    }

    class WeChatGetleadscomponentpromoterecordResp extends WeChatBaseResp {
        /**
         * 留资组件直播推广记录列表
         */
        @JsonProperty("record_data")
        private List<WeChatGetleadscomponentpromoterecordRespRecordData> recordData;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有直播推广记录信息
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<WeChatGetleadscomponentpromoterecordRespRecordData> getRecordData() {
            return recordData;
        }

        public void setRecordData(List<WeChatGetleadscomponentpromoterecordRespRecordData> recordData) {
            this.recordData = recordData;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }

    class WeChatGetleadscomponentidReq {
        /**
         * 顺序翻页，传入上次请求返回的last_buffer, 会从上次返回的结
         * 果往后翻一页
         * 非必填
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }
    }

    class WeChatGetleadscomponentidRespItem {
        /**
         * 留资组件id
         */
        @JsonProperty("leads_component_id")
        private String leadsComponentId;
        /**
         * 留资组件标题
         */
        @JsonProperty("leads_description")
        private String leadsDescription;
        /**
         * 留资组件状态码，枚举值详情请参考下文
         */
        @JsonProperty("status")
        private Integer status;

        public String getLeadsComponentId() {
            return leadsComponentId;
        }

        public void setLeadsComponentId(String leadsComponentId) {
            this.leadsComponentId = leadsComponentId;
        }

        public String getLeadsDescription() {
            return leadsDescription;
        }

        public void setLeadsDescription(String leadsDescription) {
            this.leadsDescription = leadsDescription;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetleadscomponentidResp extends WeChatBaseResp {
        /**
         * 留资组件
         */
        @JsonProperty("item")
        private List<WeChatGetleadscomponentidRespItem> item;
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有留资组件Id
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<WeChatGetleadscomponentidRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetleadscomponentidRespItem> item) {
            this.item = item;
        }

        public String getLastBuffer() {
            return lastBuffer;
        }

        public void setLastBuffer(String lastBuffer) {
            this.lastBuffer = lastBuffer;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }
}
