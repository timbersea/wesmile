package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 直播大屏数据接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLiveDashboardService {

    /**
     * 获取直播大屏直播列表
     * 接口英文名：getlivelist
     * 只返回电商直播间的直播列表
     */
    @POST("channels/livedashboard/getlivelist")
    WeChatGetlivelistResp getlivelist(
            @Body WeChatGetlivelistReq req);

    /**
     * 获取直播大屏数据
     * 接口英文名：getlivedata
     * 获取直播大屏数据
     */
    @POST("channels/livedashboard/getlivedata")
    WeChatGetlivedataResp getlivedata(
            @Body WeChatGetlivedataReq req);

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

    class WeChatGetlivelistReq {
        /**
         * 日期。目前参数 ds 不得早于 20240101。
         */
        @JsonProperty("ds")
        private Integer ds;

        public Integer getDs() {
            return ds;
        }

        public void setDs(Integer ds) {
            this.ds = ds;
        }
    }

    class WeChatGetlivelistRespLiveItems {
        /**
         * 直播唯一ID
         */
        @JsonProperty("live_items[].export_id")
        private String liveItemsExportId;
        /**
         * 直播创建时间
         */
        @JsonProperty("live_items[].create_time")
        private Integer liveItemsCreateTime;

        public String getLiveItemsExportId() {
            return liveItemsExportId;
        }

        public void setLiveItemsExportId(String liveItemsExportId) {
            this.liveItemsExportId = liveItemsExportId;
        }

        public Integer getLiveItemsCreateTime() {
            return liveItemsCreateTime;
        }

        public void setLiveItemsCreateTime(Integer liveItemsCreateTime) {
            this.liveItemsCreateTime = liveItemsCreateTime;
        }
    }

    class WeChatGetlivelistResp extends WeChatBaseResp {
        /**
         * 追踪ID，报bug带
         */
        @JsonProperty("trace_id")
        private String traceId;
        /**
         * 直播信息
         */
        @JsonProperty("live_items")
        private List<WeChatGetlivelistRespLiveItems> liveItems;
        /**
         * 是否还有更多的直播
         */
        @JsonProperty("has_more")
        private Boolean hasMore;

        public String getTraceId() {
            return traceId;
        }

        public void setTraceId(String traceId) {
            this.traceId = traceId;
        }

        public List<WeChatGetlivelistRespLiveItems> getLiveItems() {
            return liveItems;
        }

        public void setLiveItems(List<WeChatGetlivelistRespLiveItems> liveItems) {
            this.liveItems = liveItems;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }
    }

    class WeChatGetlivedataReq {
        /**
         * 直播唯一ID
         */
        @JsonProperty("export_id")
        private String exportId;

        public String getExportId() {
            return exportId;
        }

        public void setExportId(String exportId) {
            this.exportId = exportId;
        }
    }

    class WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Summary {
        /**
         * 观看人数
         */
        @JsonProperty("new_watch_uv")
        private Integer newWatchUv;
        /**
         * 最大在线人数
         */
        @JsonProperty("max_online_watch_uv")
        private Integer maxOnlineWatchUv;
        /**
         * 曝光人数
         */
        @JsonProperty("impression_uv")
        private Integer impressionUv;
        /**
         * 平均观看时长（秒）
         */
        @JsonProperty("average_watch_seconds_per_audience")
        private Integer averageWatchSecondsPerAudience;
        /**
         * 新增关注人数
         */
        @JsonProperty("new_follow_uv")
        private Integer newFollowUv;
        /**
         * 新增粉丝团人数
         */
        @JsonProperty("new_fans_club_uv")
        private Integer newFansClubUv;
        /**
         * 评论人数
         */
        @JsonProperty("comment_uv")
        private Integer commentUv;
        /**
         * 打赏人数
         */
        @JsonProperty("reward_uv")
        private Integer rewardUv;
        /**
         * 分享直播间人数
         */
        @JsonProperty("sharing_uv")
        private Integer sharingUv;
        /**
         * 热度
         */
        @JsonProperty("hot_quota")
        private Integer hotQuota;

        public Integer getNewWatchUv() {
            return newWatchUv;
        }

        public void setNewWatchUv(Integer newWatchUv) {
            this.newWatchUv = newWatchUv;
        }

        public Integer getMaxOnlineWatchUv() {
            return maxOnlineWatchUv;
        }

        public void setMaxOnlineWatchUv(Integer maxOnlineWatchUv) {
            this.maxOnlineWatchUv = maxOnlineWatchUv;
        }

        public Integer getImpressionUv() {
            return impressionUv;
        }

        public void setImpressionUv(Integer impressionUv) {
            this.impressionUv = impressionUv;
        }

        public Integer getAverageWatchSecondsPerAudience() {
            return averageWatchSecondsPerAudience;
        }

        public void setAverageWatchSecondsPerAudience(Integer averageWatchSecondsPerAudience) {
            this.averageWatchSecondsPerAudience = averageWatchSecondsPerAudience;
        }

        public Integer getNewFollowUv() {
            return newFollowUv;
        }

        public void setNewFollowUv(Integer newFollowUv) {
            this.newFollowUv = newFollowUv;
        }

        public Integer getNewFansClubUv() {
            return newFansClubUv;
        }

        public void setNewFansClubUv(Integer newFansClubUv) {
            this.newFansClubUv = newFansClubUv;
        }

        public Integer getCommentUv() {
            return commentUv;
        }

        public void setCommentUv(Integer commentUv) {
            this.commentUv = commentUv;
        }

        public Integer getRewardUv() {
            return rewardUv;
        }

        public void setRewardUv(Integer rewardUv) {
            this.rewardUv = rewardUv;
        }

        public Integer getSharingUv() {
            return sharingUv;
        }

        public void setSharingUv(Integer sharingUv) {
            this.sharingUv = sharingUv;
        }

        public Integer getHotQuota() {
            return hotQuota;
        }

        public void setHotQuota(Integer hotQuota) {
            this.hotQuota = hotQuota;
        }
    }

    class WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Source {
        /**
         * 观看人数的渠道分布。 new_watch_uv 的维度组合有两种： 1、16
         * 2、16, 1, 7 枚举值参考下文DimensionType
         */
        @JsonProperty("new_watch_uv")
        private Object newWatchUv;

        public Object getNewWatchUv() {
            return newWatchUv;
        }

        public void setNewWatchUv(Object newWatchUv) {
            this.newWatchUv = newWatchUv;
        }
    }

    class WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Portrait {
        /**
         * 在线人数的画像。对于 online_watch_uv 里的所有时间戳字段无
         * 意义，毋须理解。online_watch_uv 里的数据仅在直播中时有效，
         * 直播结束后该字段的值无意义。
         */
        @JsonProperty("online_watch_uv")
        private Object onlineWatchUv;
        /**
         * 观看人数的画像。 online_watch_uv 和 new_watch_uv 的维度组
         * 合有八种： 1、2 2、3 3、5 4、9 5、10 6、11 7、12 8、13 这
         * 八种维度组合都是由单个维度构成。枚举值参考下文DimensionTyp
         * e
         */
        @JsonProperty("new_watch_uv")
        private Object newWatchUv;

        public Object getOnlineWatchUv() {
            return onlineWatchUv;
        }

        public void setOnlineWatchUv(Object onlineWatchUv) {
            this.onlineWatchUv = onlineWatchUv;
        }

        public Object getNewWatchUv() {
            return newWatchUv;
        }

        public void setNewWatchUv(Object newWatchUv) {
            this.newWatchUv = newWatchUv;
        }
    }

    class WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2 {
        /**
         * 直播基础数据
         */
        @JsonProperty("summary")
        private WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Summary summary;
        /**
         * 直播流量渠道
         */
        @JsonProperty("source")
        private WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Source source;
        /**
         * 直播观众画像
         */
        @JsonProperty("portrait")
        private WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Portrait portrait;

        public WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Summary getSummary() {
            return summary;
        }

        public void setSummary(WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Summary summary) {
            this.summary = summary;
        }

        public WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Source getSource() {
            return source;
        }

        public void setSource(WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Source source) {
            this.source = source;
        }

        public WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Portrait getPortrait() {
            return portrait;
        }

        public void setPortrait(WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2Portrait portrait) {
            this.portrait = portrait;
        }
    }

    class WeChatGetlivedataRespLiveDashboardData {
        /**
         * LiveDashboardData2
         */
        @JsonProperty("LiveDashboardData2")
        private WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2 liveDashboardData2;

        public WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2 getLiveDashboardData2() {
            return liveDashboardData2;
        }

        public void setLiveDashboardData2(WeChatGetlivedataRespLiveDashboardDataLiveDashboardData2 liveDashboardData2) {
            this.liveDashboardData2 = liveDashboardData2;
        }
    }

    class WeChatGetlivedataRespLiveComparisonIndex {
        /**
         * 是否正在直播
         */
        @JsonProperty("is_living")
        private Boolean isLiving;
        /**
         * 曝光有效CTR（万分比）
         */
        @JsonProperty("on_air.recommend_effective_new_watch_2_uv_over_impression_uv")
        private String onAirRecommendEffectiveNewWatch2UvOverImpressionUv;
        /**
         * 人均看播时长
         */
        @JsonProperty("on_air.average_watch_seconds")
        private String onAirAverageWatchSeconds;
        /**
         * 评论率（万分比）
         */
        @JsonProperty("on_air.comment_uv_over_new_watch_uv")
        private String onAirCommentUvOverNewWatchUv;
        /**
         * 点赞率（万分比）
         */
        @JsonProperty("on_air.like_uv_over_new_watch_uv")
        private String onAirLikeUvOverNewWatchUv;
        /**
         * 曝光有效CTR（万分比）
         */
        @JsonProperty("ended.recommend_effective_new_watch_2_uv_over_impression_uv")
        private String endedRecommendEffectiveNewWatch2UvOverImpressionUv;
        /**
         * 人均看播时长
         */
        @JsonProperty("ended.average_watch_seconds")
        private String endedAverageWatchSeconds;
        /**
         * 评论率（万分比）
         */
        @JsonProperty("ended.comment_uv_over_new_watch_uv")
        private String endedCommentUvOverNewWatchUv;
        /**
         * 点赞率（万分比）
         */
        @JsonProperty("ended.like_uv_over_new_watch_uv")
        private String endedLikeUvOverNewWatchUv;

        public Boolean getIsLiving() {
            return isLiving;
        }

        public void setIsLiving(Boolean isLiving) {
            this.isLiving = isLiving;
        }

        public String getOnAirRecommendEffectiveNewWatch2UvOverImpressionUv() {
            return onAirRecommendEffectiveNewWatch2UvOverImpressionUv;
        }

        public void setOnAirRecommendEffectiveNewWatch2UvOverImpressionUv(String onAirRecommendEffectiveNewWatch2UvOverImpressionUv) {
            this.onAirRecommendEffectiveNewWatch2UvOverImpressionUv =
                    onAirRecommendEffectiveNewWatch2UvOverImpressionUv;
        }

        public String getOnAirAverageWatchSeconds() {
            return onAirAverageWatchSeconds;
        }

        public void setOnAirAverageWatchSeconds(String onAirAverageWatchSeconds) {
            this.onAirAverageWatchSeconds = onAirAverageWatchSeconds;
        }

        public String getOnAirCommentUvOverNewWatchUv() {
            return onAirCommentUvOverNewWatchUv;
        }

        public void setOnAirCommentUvOverNewWatchUv(String onAirCommentUvOverNewWatchUv) {
            this.onAirCommentUvOverNewWatchUv = onAirCommentUvOverNewWatchUv;
        }

        public String getOnAirLikeUvOverNewWatchUv() {
            return onAirLikeUvOverNewWatchUv;
        }

        public void setOnAirLikeUvOverNewWatchUv(String onAirLikeUvOverNewWatchUv) {
            this.onAirLikeUvOverNewWatchUv = onAirLikeUvOverNewWatchUv;
        }

        public String getEndedRecommendEffectiveNewWatch2UvOverImpressionUv() {
            return endedRecommendEffectiveNewWatch2UvOverImpressionUv;
        }

        public void setEndedRecommendEffectiveNewWatch2UvOverImpressionUv(String endedRecommendEffectiveNewWatch2UvOverImpressionUv) {
            this.endedRecommendEffectiveNewWatch2UvOverImpressionUv =
                    endedRecommendEffectiveNewWatch2UvOverImpressionUv;
        }

        public String getEndedAverageWatchSeconds() {
            return endedAverageWatchSeconds;
        }

        public void setEndedAverageWatchSeconds(String endedAverageWatchSeconds) {
            this.endedAverageWatchSeconds = endedAverageWatchSeconds;
        }

        public String getEndedCommentUvOverNewWatchUv() {
            return endedCommentUvOverNewWatchUv;
        }

        public void setEndedCommentUvOverNewWatchUv(String endedCommentUvOverNewWatchUv) {
            this.endedCommentUvOverNewWatchUv = endedCommentUvOverNewWatchUv;
        }

        public String getEndedLikeUvOverNewWatchUv() {
            return endedLikeUvOverNewWatchUv;
        }

        public void setEndedLikeUvOverNewWatchUv(String endedLikeUvOverNewWatchUv) {
            this.endedLikeUvOverNewWatchUv = endedLikeUvOverNewWatchUv;
        }
    }

    class WeChatGetlivedataRespLiveEcDataSummary {
        /**
         * 成交金额（单位：分）
         */
        @JsonProperty("total_gmv")
        private Integer totalGmv;
        /**
         * 成交次数
         */
        @JsonProperty("total_pay_pv")
        private Integer totalPayPv;
        /**
         * 成交人数
         */
        @JsonProperty("total_pay_uv")
        private Integer totalPayUv;
        /**
         * 订单创建次数
         */
        @JsonProperty("total_create_pv")
        private Integer totalCreatePv;
        /**
         * 订单创建人数
         */
        @JsonProperty("total_create_uv")
        private Integer totalCreateUv;
        /**
         * 退款金额（单位：分）
         */
        @JsonProperty("refund_amount")
        private Integer refundAmount;

        public Integer getTotalGmv() {
            return totalGmv;
        }

        public void setTotalGmv(Integer totalGmv) {
            this.totalGmv = totalGmv;
        }

        public Integer getTotalPayPv() {
            return totalPayPv;
        }

        public void setTotalPayPv(Integer totalPayPv) {
            this.totalPayPv = totalPayPv;
        }

        public Integer getTotalPayUv() {
            return totalPayUv;
        }

        public void setTotalPayUv(Integer totalPayUv) {
            this.totalPayUv = totalPayUv;
        }

        public Integer getTotalCreatePv() {
            return totalCreatePv;
        }

        public void setTotalCreatePv(Integer totalCreatePv) {
            this.totalCreatePv = totalCreatePv;
        }

        public Integer getTotalCreateUv() {
            return totalCreateUv;
        }

        public void setTotalCreateUv(Integer totalCreateUv) {
            this.totalCreateUv = totalCreateUv;
        }

        public Integer getRefundAmount() {
            return refundAmount;
        }

        public void setRefundAmount(Integer refundAmount) {
            this.refundAmount = refundAmount;
        }
    }

    class WeChatGetlivedataRespLiveEcConversionMetric {
        /**
         * 近10分钟转化率数据
         */
        @JsonProperty("recent_10_min_conversion")
        private String recent10MinConversion;
        /**
         * 整场直播转化率数据
         */
        @JsonProperty("whole_live_conversion")
        private String wholeLiveConversion;

        public String getRecent10MinConversion() {
            return recent10MinConversion;
        }

        public void setRecent10MinConversion(String recent10MinConversion) {
            this.recent10MinConversion = recent10MinConversion;
        }

        public String getWholeLiveConversion() {
            return wholeLiveConversion;
        }

        public void setWholeLiveConversion(String wholeLiveConversion) {
            this.wholeLiveConversion = wholeLiveConversion;
        }
    }

    class WeChatGetlivedataRespLiveEcProfile {
        /**
         * 包含不同用户群体的统计数据
         */
        @JsonProperty("profiles")
        private String profiles;
        /**
         * 总体数据统计信息
         */
        @JsonProperty("totals")
        private String totals;

        public String getProfiles() {
            return profiles;
        }

        public void setProfiles(String profiles) {
            this.profiles = profiles;
        }

        public String getTotals() {
            return totals;
        }

        public void setTotals(String totals) {
            this.totals = totals;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJSubCh {
        /**
         * 渠道层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 来源渠道ID
         */
        @JsonProperty("source_channel_id")
        private Integer sourceChannelId;
        /**
         * 在该渠道下的统计值
         */
        @JsonProperty("metric_value")
        private Integer metricValue;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * gmv占比
         */
        @JsonProperty("gmv_ratio")
        private Integer gmvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;
        /**
         * 在该渠道下的统计值比率
         */
        @JsonProperty("metric_value_ratio")
        private Integer metricValueRatio;
        /**
         * 渠道名称
         */
        @JsonProperty("source_channel_name")
        private String sourceChannelName;
        /**
         * pv
         */
        @JsonProperty("pv")
        private Integer pv;
        /**
         * pv在该渠道下的统计值比率
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getSourceChannelId() {
            return sourceChannelId;
        }

        public void setSourceChannelId(Integer sourceChannelId) {
            this.sourceChannelId = sourceChannelId;
        }

        public Integer getMetricValue() {
            return metricValue;
        }

        public void setMetricValue(Integer metricValue) {
            this.metricValue = metricValue;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getGmvRatio() {
            return gmvRatio;
        }

        public void setGmvRatio(Integer gmvRatio) {
            this.gmvRatio = gmvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }

        public Integer getMetricValueRatio() {
            return metricValueRatio;
        }

        public void setMetricValueRatio(Integer metricValueRatio) {
            this.metricValueRatio = metricValueRatio;
        }

        public String getSourceChannelName() {
            return sourceChannelName;
        }

        public void setSourceChannelName(String sourceChannelName) {
            this.sourceChannelName = sourceChannelName;
        }

        public Integer getPv() {
            return pv;
        }

        public void setPv(Integer pv) {
            this.pv = pv;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJ {
        /**
         * 渠道层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 来源渠道ID
         */
        @JsonProperty("source_channel_id")
        private Integer sourceChannelId;
        /**
         * 流量来源子渠道指标数据统计值，指标渠道来源统计分析统计数据
         * （二级）。
         */
        @JsonProperty("sub_channel_source_stats")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJSubCh subChannelSourceStats;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）(GPV)
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * gmv占比
         */
        @JsonProperty("gmv_ratio")
        private Integer gmvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;
        /**
         * 渠道名称
         */
        @JsonProperty("source_channel_name")
        private String sourceChannelName;
        /**
         * 当前层级pv占总pv的比例
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getSourceChannelId() {
            return sourceChannelId;
        }

        public void setSourceChannelId(Integer sourceChannelId) {
            this.sourceChannelId = sourceChannelId;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJSubCh getSubChannelSourceStats() {
            return subChannelSourceStats;
        }

        public void setSubChannelSourceStats(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJSubCh subChannelSourceStats) {
            this.subChannelSourceStats = subChannelSourceStats;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getGmvRatio() {
            return gmvRatio;
        }

        public void setGmvRatio(Integer gmvRatio) {
            this.gmvRatio = gmvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }

        public String getSourceChannelName() {
            return sourceChannelName;
        }

        public void setSourceChannelName(String sourceChannelName) {
            this.sourceChannelName = sourceChannelName;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStats {
        /**
         * 渠道流量类型
         */
        @JsonProperty("live_dst_channel_type")
        private String liveDstChannelType;
        /**
         * 一级类目渠道来源指标划分
         */
        @JsonProperty("j")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJ j;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）(GPV)
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * PV总值
         */
        @JsonProperty("pv")
        private Integer pv;
        /**
         * 当前层级pv占总pv的比例
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;

        public String getLiveDstChannelType() {
            return liveDstChannelType;
        }

        public void setLiveDstChannelType(String liveDstChannelType) {
            this.liveDstChannelType = liveDstChannelType;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJ getJ() {
            return j;
        }

        public void setJ(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStatsJ j) {
            this.j = j;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getPv() {
            return pv;
        }

        public void setPv(Integer pv) {
            this.pv = pv;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStats {
        /**
         * 场景类型
         */
        @JsonProperty("scene_type")
        private String sceneType;
        /**
         * 该场景下的渠道分析统计值
         */
        @JsonProperty("dist_flow_type_stats")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStats distFlowTypeStats;
        /**
         * 指标值总数
         */
        @JsonProperty("metric_value_total")
        private Integer metricValueTotal;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * 指标值
         */
        @JsonProperty("metric_value")
        private Integer metricValue;
        /**
         * 在该渠道下的统计值比率
         */
        @JsonProperty("metric_value_ratio")
        private Integer metricValueRatio;
        /**
         * pv
         */
        @JsonProperty("pv")
        private Integer pv;

        public String getSceneType() {
            return sceneType;
        }

        public void setSceneType(String sceneType) {
            this.sceneType = sceneType;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStats getDistFlowTypeStats() {
            return distFlowTypeStats;
        }

        public void setDistFlowTypeStats(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStatsDistFlowTypeStats distFlowTypeStats) {
            this.distFlowTypeStats = distFlowTypeStats;
        }

        public Integer getMetricValueTotal() {
            return metricValueTotal;
        }

        public void setMetricValueTotal(Integer metricValueTotal) {
            this.metricValueTotal = metricValueTotal;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getMetricValue() {
            return metricValue;
        }

        public void setMetricValue(Integer metricValue) {
            this.metricValue = metricValue;
        }

        public Integer getMetricValueRatio() {
            return metricValueRatio;
        }

        public void setMetricValueRatio(Integer metricValueRatio) {
            this.metricValueRatio = metricValueRatio;
        }

        public Integer getPv() {
            return pv;
        }

        public void setPv(Integer pv) {
            this.pv = pv;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJSubChannelSourceStats {
        /**
         * 渠道层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 来源渠道ID
         */
        @JsonProperty("source_channel_id")
        private Integer sourceChannelId;
        /**
         * 在该渠道下的统计值
         */
        @JsonProperty("metric_value")
        private Integer metricValue;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * gmv占比
         */
        @JsonProperty("gmv_ratio")
        private Integer gmvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;
        /**
         * 在该渠道下的统计值比率
         */
        @JsonProperty("metric_value_ratio")
        private Integer metricValueRatio;
        /**
         * 渠道名称
         */
        @JsonProperty("source_channel_name")
        private String sourceChannelName;
        /**
         * pv
         */
        @JsonProperty("pv")
        private Integer pv;
        /**
         * pv在该渠道下的统计值比率
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getSourceChannelId() {
            return sourceChannelId;
        }

        public void setSourceChannelId(Integer sourceChannelId) {
            this.sourceChannelId = sourceChannelId;
        }

        public Integer getMetricValue() {
            return metricValue;
        }

        public void setMetricValue(Integer metricValue) {
            this.metricValue = metricValue;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getGmvRatio() {
            return gmvRatio;
        }

        public void setGmvRatio(Integer gmvRatio) {
            this.gmvRatio = gmvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }

        public Integer getMetricValueRatio() {
            return metricValueRatio;
        }

        public void setMetricValueRatio(Integer metricValueRatio) {
            this.metricValueRatio = metricValueRatio;
        }

        public String getSourceChannelName() {
            return sourceChannelName;
        }

        public void setSourceChannelName(String sourceChannelName) {
            this.sourceChannelName = sourceChannelName;
        }

        public Integer getPv() {
            return pv;
        }

        public void setPv(Integer pv) {
            this.pv = pv;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJ {
        /**
         * 渠道层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 来源渠道ID
         */
        @JsonProperty("source_channel_id")
        private Integer sourceChannelId;
        /**
         * 流量来源子渠道指标数据统计值，指标渠道来源统计分析统计数据
         * （二级）。
         */
        @JsonProperty("sub_channel_source_stats")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJSubChannelSourceStats subChannelSourceStats;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）(GPV)
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * gmv占比
         */
        @JsonProperty("gmv_ratio")
        private Integer gmvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;
        /**
         * 渠道名称
         */
        @JsonProperty("source_channel_name")
        private String sourceChannelName;
        /**
         * 当前层级pv占总pv的比例
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getSourceChannelId() {
            return sourceChannelId;
        }

        public void setSourceChannelId(Integer sourceChannelId) {
            this.sourceChannelId = sourceChannelId;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJSubChannelSourceStats getSubChannelSourceStats() {
            return subChannelSourceStats;
        }

        public void setSubChannelSourceStats(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJSubChannelSourceStats subChannelSourceStats) {
            this.subChannelSourceStats = subChannelSourceStats;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getGmvRatio() {
            return gmvRatio;
        }

        public void setGmvRatio(Integer gmvRatio) {
            this.gmvRatio = gmvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }

        public String getSourceChannelName() {
            return sourceChannelName;
        }

        public void setSourceChannelName(String sourceChannelName) {
            this.sourceChannelName = sourceChannelName;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStats {
        /**
         * 渠道流量类型
         */
        @JsonProperty("live_dst_channel_type")
        private String liveDstChannelType;
        /**
         * 一级类目渠道来源指标划分
         */
        @JsonProperty("j")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJ j;
        /**
         * GMV总值（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * UV总值
         */
        @JsonProperty("uv")
        private Integer uv;
        /**
         * 千次看播成交（单位：分）(GPV)
         */
        @JsonProperty("gmv_per_uv")
        private Integer gmvPerUv;
        /**
         * PV总值
         */
        @JsonProperty("pv")
        private Integer pv;
        /**
         * 当前层级pv占总pv的比例
         */
        @JsonProperty("pv_ratio")
        private Integer pvRatio;
        /**
         * uv占比
         */
        @JsonProperty("uv_ratio")
        private Integer uvRatio;

        public String getLiveDstChannelType() {
            return liveDstChannelType;
        }

        public void setLiveDstChannelType(String liveDstChannelType) {
            this.liveDstChannelType = liveDstChannelType;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJ getJ() {
            return j;
        }

        public void setJ(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStatsJ j) {
            this.j = j;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getUv() {
            return uv;
        }

        public void setUv(Integer uv) {
            this.uv = uv;
        }

        public Integer getGmvPerUv() {
            return gmvPerUv;
        }

        public void setGmvPerUv(Integer gmvPerUv) {
            this.gmvPerUv = gmvPerUv;
        }

        public Integer getPv() {
            return pv;
        }

        public void setPv(Integer pv) {
            this.pv = pv;
        }

        public Integer getPvRatio() {
            return pvRatio;
        }

        public void setPvRatio(Integer pvRatio) {
            this.pvRatio = pvRatio;
        }

        public Integer getUvRatio() {
            return uvRatio;
        }

        public void setUvRatio(Integer uvRatio) {
            this.uvRatio = uvRatio;
        }
    }

    class WeChatGetlivedataRespLiveDistributionChannel {
        /**
         * 按场景划分的渠道分析统计值
         */
        @JsonProperty("live_dist_channel_source_by_scene_stats")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStats liveDistChannelSourceBySceneStats;
        /**
         * 按照流量类型、渠道层级划分的渠道分析统计数据
         */
        @JsonProperty("live_dist_channel_source_stats")
        private WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStats liveDistChannelSourceStats;

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStats getLiveDistChannelSourceBySceneStats() {
            return liveDistChannelSourceBySceneStats;
        }

        public void setLiveDistChannelSourceBySceneStats(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceBySceneStats liveDistChannelSourceBySceneStats) {
            this.liveDistChannelSourceBySceneStats = liveDistChannelSourceBySceneStats;
        }

        public WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStats getLiveDistChannelSourceStats() {
            return liveDistChannelSourceStats;
        }

        public void setLiveDistChannelSourceStats(WeChatGetlivedataRespLiveDistributionChannelLiveDistChannelSourceStats liveDistChannelSourceStats) {
            this.liveDistChannelSourceStats = liveDistChannelSourceStats;
        }
    }

    class WeChatGetlivedataRespSingleLiveEcSpuDataPageV2SpuDataList {
        /**
         * 商品id
         */
        @JsonProperty("base_data.src_spu_id")
        private String baseDataSrcSpuId;
        /**
         * 店铺名称
         */
        @JsonProperty("base_data.src")
        private Integer baseDataSrc;
        /**
         * 商品名称
         */
        @JsonProperty("base_data.spu_name")
        private String baseDataSpuName;
        /**
         * 商品曝光人数
         */
        @JsonProperty("exp_uv")
        private Integer expUv;
        /**
         * 商品点击人数
         */
        @JsonProperty("clk_uv")
        private Integer clkUv;
        /**
         * 商品分享人数
         */
        @JsonProperty("share_uv")
        private Integer shareUv;
        /**
         * 商品点击次数
         */
        @JsonProperty("clk_pv")
        private Integer clkPv;
        /**
         * 商品曝光点击率
         */
        @JsonProperty("exp_clk_ratio")
        private Integer expClkRatio;
        /**
         * 商品点击成交率
         */
        @JsonProperty("clk_pay_ratio")
        private Integer clkPayRatio;
        /**
         * 商品成交金额（单位：分）
         */
        @JsonProperty("gmv")
        private Integer gmv;
        /**
         * 商品成交订单数
         */
        @JsonProperty("pay_pv")
        private Integer payPv;
        /**
         * 商品退款金额（单位：分）
         */
        @JsonProperty("refund_amount")
        private Integer refundAmount;
        /**
         * 商品退款订单数
         */
        @JsonProperty("refund_pv")
        private Integer refundPv;

        public String getBaseDataSrcSpuId() {
            return baseDataSrcSpuId;
        }

        public void setBaseDataSrcSpuId(String baseDataSrcSpuId) {
            this.baseDataSrcSpuId = baseDataSrcSpuId;
        }

        public Integer getBaseDataSrc() {
            return baseDataSrc;
        }

        public void setBaseDataSrc(Integer baseDataSrc) {
            this.baseDataSrc = baseDataSrc;
        }

        public String getBaseDataSpuName() {
            return baseDataSpuName;
        }

        public void setBaseDataSpuName(String baseDataSpuName) {
            this.baseDataSpuName = baseDataSpuName;
        }

        public Integer getExpUv() {
            return expUv;
        }

        public void setExpUv(Integer expUv) {
            this.expUv = expUv;
        }

        public Integer getClkUv() {
            return clkUv;
        }

        public void setClkUv(Integer clkUv) {
            this.clkUv = clkUv;
        }

        public Integer getShareUv() {
            return shareUv;
        }

        public void setShareUv(Integer shareUv) {
            this.shareUv = shareUv;
        }

        public Integer getClkPv() {
            return clkPv;
        }

        public void setClkPv(Integer clkPv) {
            this.clkPv = clkPv;
        }

        public Integer getExpClkRatio() {
            return expClkRatio;
        }

        public void setExpClkRatio(Integer expClkRatio) {
            this.expClkRatio = expClkRatio;
        }

        public Integer getClkPayRatio() {
            return clkPayRatio;
        }

        public void setClkPayRatio(Integer clkPayRatio) {
            this.clkPayRatio = clkPayRatio;
        }

        public Integer getGmv() {
            return gmv;
        }

        public void setGmv(Integer gmv) {
            this.gmv = gmv;
        }

        public Integer getPayPv() {
            return payPv;
        }

        public void setPayPv(Integer payPv) {
            this.payPv = payPv;
        }

        public Integer getRefundAmount() {
            return refundAmount;
        }

        public void setRefundAmount(Integer refundAmount) {
            this.refundAmount = refundAmount;
        }

        public Integer getRefundPv() {
            return refundPv;
        }

        public void setRefundPv(Integer refundPv) {
            this.refundPv = refundPv;
        }
    }

    class WeChatGetlivedataRespSingleLiveEcSpuDataPageV2 {
        /**
         * 商品明细数据
         */
        @JsonProperty("spu_data_list")
        private WeChatGetlivedataRespSingleLiveEcSpuDataPageV2SpuDataList spuDataList;
        /**
         * spu_data_list 的总长度
         */
        @JsonProperty("total_cnt")
        private Integer totalCnt;

        public WeChatGetlivedataRespSingleLiveEcSpuDataPageV2SpuDataList getSpuDataList() {
            return spuDataList;
        }

        public void setSpuDataList(WeChatGetlivedataRespSingleLiveEcSpuDataPageV2SpuDataList spuDataList) {
            this.spuDataList = spuDataList;
        }

        public Integer getTotalCnt() {
            return totalCnt;
        }

        public void setTotalCnt(Integer totalCnt) {
            this.totalCnt = totalCnt;
        }
    }

    class WeChatGetlivedataResp extends WeChatBaseResp {
        /**
         * 追踪ID，报bug带
         */
        @JsonProperty("trace_id")
        private String traceId;
        /**
         * 直播大屏基础数据json，对应实体 LiveDashboardData
         */
        @JsonProperty("live_dashboard_data")
        private WeChatGetlivedataRespLiveDashboardData liveDashboardData;
        /**
         * 内容力数据json，对应实体 LiveComparisonIndex
         */
        @JsonProperty("live_comparison_index")
        private WeChatGetlivedataRespLiveComparisonIndex liveComparisonIndex;
        /**
         * 电商数据概要数据json，对应实体 LiveEcDataSummary
         */
        @JsonProperty("live_ec_data_summary")
        private WeChatGetlivedataRespLiveEcDataSummary liveEcDataSummary;
        /**
         * 电商转化力数据json，对应实体 LiveEcConversionMetric
         */
        @JsonProperty("live_ec_conversion_metric")
        private WeChatGetlivedataRespLiveEcConversionMetric liveEcConversionMetric;
        /**
         * 电商画像数据json，对应实体 LiveEcProfile
         */
        @JsonProperty("live_ec_profile")
        private WeChatGetlivedataRespLiveEcProfile liveEcProfile;
        /**
         * 电商渠道分布json，对应实体 LiveDistributionChannel
         */
        @JsonProperty("live_distribution_channel")
        private WeChatGetlivedataRespLiveDistributionChannel liveDistributionChannel;
        /**
         * 电商商品数据json，对应实体 SingleLiveEcSpuDataPageV2
         */
        @JsonProperty("single_live_ec_spu_data_page_v2")
        private WeChatGetlivedataRespSingleLiveEcSpuDataPageV2 singleLiveEcSpuDataPageV2;

        public String getTraceId() {
            return traceId;
        }

        public void setTraceId(String traceId) {
            this.traceId = traceId;
        }

        public WeChatGetlivedataRespLiveDashboardData getLiveDashboardData() {
            return liveDashboardData;
        }

        public void setLiveDashboardData(WeChatGetlivedataRespLiveDashboardData liveDashboardData) {
            this.liveDashboardData = liveDashboardData;
        }

        public WeChatGetlivedataRespLiveComparisonIndex getLiveComparisonIndex() {
            return liveComparisonIndex;
        }

        public void setLiveComparisonIndex(WeChatGetlivedataRespLiveComparisonIndex liveComparisonIndex) {
            this.liveComparisonIndex = liveComparisonIndex;
        }

        public WeChatGetlivedataRespLiveEcDataSummary getLiveEcDataSummary() {
            return liveEcDataSummary;
        }

        public void setLiveEcDataSummary(WeChatGetlivedataRespLiveEcDataSummary liveEcDataSummary) {
            this.liveEcDataSummary = liveEcDataSummary;
        }

        public WeChatGetlivedataRespLiveEcConversionMetric getLiveEcConversionMetric() {
            return liveEcConversionMetric;
        }

        public void setLiveEcConversionMetric(WeChatGetlivedataRespLiveEcConversionMetric liveEcConversionMetric) {
            this.liveEcConversionMetric = liveEcConversionMetric;
        }

        public WeChatGetlivedataRespLiveEcProfile getLiveEcProfile() {
            return liveEcProfile;
        }

        public void setLiveEcProfile(WeChatGetlivedataRespLiveEcProfile liveEcProfile) {
            this.liveEcProfile = liveEcProfile;
        }

        public WeChatGetlivedataRespLiveDistributionChannel getLiveDistributionChannel() {
            return liveDistributionChannel;
        }

        public void setLiveDistributionChannel(WeChatGetlivedataRespLiveDistributionChannel liveDistributionChannel) {
            this.liveDistributionChannel = liveDistributionChannel;
        }

        public WeChatGetlivedataRespSingleLiveEcSpuDataPageV2 getSingleLiveEcSpuDataPageV2() {
            return singleLiveEcSpuDataPageV2;
        }

        public void setSingleLiveEcSpuDataPageV2(WeChatGetlivedataRespSingleLiveEcSpuDataPageV2 singleLiveEcSpuDataPageV2) {
            this.singleLiveEcSpuDataPageV2 = singleLiveEcSpuDataPageV2;
        }
    }
}
