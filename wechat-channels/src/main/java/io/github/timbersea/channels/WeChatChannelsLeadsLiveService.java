package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 留资服务的直播数据接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLeadsLiveService {

    /**
     * 获取视频号账号信息
     * 接口英文名：getfinderattrbyappid
     * 通过该接口可获取视频号账号信息
     */
    @POST("channels/finderlive/get_finder_attr_by_appid")
    WeChatGetfinderattrbyappidResp getfinderattrbyappid();

    /**
     * 获取留资直播数据详情
     * 接口英文名：getfinderlivedatalist
     * 通过此接口可获取留资直播数据详情
     */
    @POST("channels/finderlive/get_finder_live_data_list")
    WeChatGetfinderlivedatalistResp getfinderlivedatalist(
            @Body WeChatGetfinderlivedatalistReq req);

    /**
     * 获取账号收集的留资数量
     * 接口英文名：getfinderliveleadsdata
     * 通过该接口可获取账号收集的留资数量
     */
    @POST("channels/finderlive/get_finder_live_leads_data")
    WeChatGetfinderliveleadsdataResp getfinderliveleadsdata(
            @Body WeChatGetfinderliveleadsdataReq req);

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

    class WeChatGetfinderattrbyappidRespFinderAttr {
        /**
         * 视频号唯一标识
         */
        @JsonProperty("finder_attr.uniq_id")
        private String finderAttrUniqId;
        /**
         * 视频号昵称
         */
        @JsonProperty("finder_attr.nickname")
        private String finderAttrNickname;
        /**
         * 视频号的粉丝数
         */
        @JsonProperty("finder_attr.fans_count")
        private Integer finderAttrFansCount;

        public String getFinderAttrUniqId() {
            return finderAttrUniqId;
        }

        public void setFinderAttrUniqId(String finderAttrUniqId) {
            this.finderAttrUniqId = finderAttrUniqId;
        }

        public String getFinderAttrNickname() {
            return finderAttrNickname;
        }

        public void setFinderAttrNickname(String finderAttrNickname) {
            this.finderAttrNickname = finderAttrNickname;
        }

        public Integer getFinderAttrFansCount() {
            return finderAttrFansCount;
        }

        public void setFinderAttrFansCount(Integer finderAttrFansCount) {
            this.finderAttrFansCount = finderAttrFansCount;
        }
    }

    class WeChatGetfinderattrbyappidResp extends WeChatBaseResp {
        /**
         * 视频号信息
         */
        @JsonProperty("finder_attr")
        private List<WeChatGetfinderattrbyappidRespFinderAttr> finderAttr;

        public List<WeChatGetfinderattrbyappidRespFinderAttr> getFinderAttr() {
            return finderAttr;
        }

        public void setFinderAttr(List<WeChatGetfinderattrbyappidRespFinderAttr> finderAttr) {
            this.finderAttr = finderAttr;
        }
    }

    class WeChatGetfinderlivedatalistReq {
        /**
         * 查询范围的开始时间（与关播时间对比）
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 查询范围的结束时间（与关播时间对比）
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

    class WeChatGetfinderlivedatalistRespItem {
        /**
         * 直播唯一id
         */
        @JsonProperty("export_id")
        private String exportId;
        /**
         * 开播时间戳
         */
        @JsonProperty("live_start_time")
        private Integer liveStartTime;
        /**
         * 直播时长
         */
        @JsonProperty("live_duration_in_seconds")
        private Integer liveDurationInSeconds;
        /**
         * 观看人数
         */
        @JsonProperty("total_audience_count")
        private Integer totalAudienceCount;
        /**
         * 喝彩次数
         */
        @JsonProperty("total_cheer_count")
        private Integer totalCheerCount;
        /**
         * 分享次数
         */
        @JsonProperty("forward_count")
        private Integer forwardCount;
        /**
         * 评论条数
         */
        @JsonProperty("total_comment_count")
        private Integer totalCommentCount;
        /**
         * 人均观看时长
         */
        @JsonProperty("audiences_avg_seconds")
        private Integer audiencesAvgSeconds;
        /**
         * 最高在线人数
         */
        @JsonProperty("max_online_count")
        private Integer maxOnlineCount;
        /**
         * 新增粉丝
         */
        @JsonProperty("new_follow_count")
        private Integer newFollowCount;
        /**
         * 公众号新增粉丝
         */
        @JsonProperty("new_follow_count_biz")
        private Integer newFollowCountBiz;

        public String getExportId() {
            return exportId;
        }

        public void setExportId(String exportId) {
            this.exportId = exportId;
        }

        public Integer getLiveStartTime() {
            return liveStartTime;
        }

        public void setLiveStartTime(Integer liveStartTime) {
            this.liveStartTime = liveStartTime;
        }

        public Integer getLiveDurationInSeconds() {
            return liveDurationInSeconds;
        }

        public void setLiveDurationInSeconds(Integer liveDurationInSeconds) {
            this.liveDurationInSeconds = liveDurationInSeconds;
        }

        public Integer getTotalAudienceCount() {
            return totalAudienceCount;
        }

        public void setTotalAudienceCount(Integer totalAudienceCount) {
            this.totalAudienceCount = totalAudienceCount;
        }

        public Integer getTotalCheerCount() {
            return totalCheerCount;
        }

        public void setTotalCheerCount(Integer totalCheerCount) {
            this.totalCheerCount = totalCheerCount;
        }

        public Integer getForwardCount() {
            return forwardCount;
        }

        public void setForwardCount(Integer forwardCount) {
            this.forwardCount = forwardCount;
        }

        public Integer getTotalCommentCount() {
            return totalCommentCount;
        }

        public void setTotalCommentCount(Integer totalCommentCount) {
            this.totalCommentCount = totalCommentCount;
        }

        public Integer getAudiencesAvgSeconds() {
            return audiencesAvgSeconds;
        }

        public void setAudiencesAvgSeconds(Integer audiencesAvgSeconds) {
            this.audiencesAvgSeconds = audiencesAvgSeconds;
        }

        public Integer getMaxOnlineCount() {
            return maxOnlineCount;
        }

        public void setMaxOnlineCount(Integer maxOnlineCount) {
            this.maxOnlineCount = maxOnlineCount;
        }

        public Integer getNewFollowCount() {
            return newFollowCount;
        }

        public void setNewFollowCount(Integer newFollowCount) {
            this.newFollowCount = newFollowCount;
        }

        public Integer getNewFollowCountBiz() {
            return newFollowCountBiz;
        }

        public void setNewFollowCountBiz(Integer newFollowCountBiz) {
            this.newFollowCountBiz = newFollowCountBiz;
        }
    }

    class WeChatGetfinderlivedatalistResp extends WeChatBaseResp {
        /**
         * 本次翻页的上下文，用于顺序翻页请求
         */
        @JsonProperty("last_buffer")
        private String lastBuffer;
        /**
         * 是否还有直播
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;
        /**
         * 直播信息
         */
        @JsonProperty("item")
        private List<WeChatGetfinderlivedatalistRespItem> item;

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

        public List<WeChatGetfinderlivedatalistRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetfinderlivedatalistRespItem> item) {
            this.item = item;
        }
    }

    class WeChatGetfinderliveleadsdataReq {
        /**
         * 查询范围的开始时间（与用户留资时间对比）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 查询范围的结束时间（与用户留资时间对比）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 来源类型，枚举值详情请参考下文
         * 非必填
         */
        @JsonProperty("source_type")
        private Integer sourceType;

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

        public Integer getSourceType() {
            return sourceType;
        }

        public void setSourceType(Integer sourceType) {
            this.sourceType = sourceType;
        }
    }

    class WeChatGetfinderliveleadsdataRespItem {
        /**
         * 组件类型，枚举值详情请参考下文
         */
        @JsonProperty("component_type")
        private Integer componentType;
        /**
         * 流量来源，枚举值详情请参考下文
         */
        @JsonProperty("traffic_type")
        private Integer trafficType;
        /**
         * 留资条数
         */
        @JsonProperty("leads_count")
        private Integer leadsCount;

        public Integer getComponentType() {
            return componentType;
        }

        public void setComponentType(Integer componentType) {
            this.componentType = componentType;
        }

        public Integer getTrafficType() {
            return trafficType;
        }

        public void setTrafficType(Integer trafficType) {
            this.trafficType = trafficType;
        }

        public Integer getLeadsCount() {
            return leadsCount;
        }

        public void setLeadsCount(Integer leadsCount) {
            this.leadsCount = leadsCount;
        }
    }

    class WeChatGetfinderliveleadsdataResp extends WeChatBaseResp {
        /**
         * 留资详情
         */
        @JsonProperty("item")
        private List<WeChatGetfinderliveleadsdataRespItem> item;

        public List<WeChatGetfinderliveleadsdataRespItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetfinderliveleadsdataRespItem> item) {
            this.item = item;
        }
    }
}
