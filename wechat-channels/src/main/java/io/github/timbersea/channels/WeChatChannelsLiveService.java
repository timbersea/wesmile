package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 直播基础信息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLiveService {

    /**
     * 视频号获取当前的直播记录
     * 接口英文名：getfinderliverecordlist
     * 视频号获取当前的直播记录
     */
    @POST("channels/ec/finderlive/getfinderliverecordlist")
    WeChatGetfinderliverecordlistResp getfinderliverecordlist();

    /**
     * 视频号获取当前的直播预约记录
     * 接口英文名：getfinderlivenoticerecordlist
     * 视频号获取当前的直播预约记录
     */
    @POST("channels/ec/finderlive/getfinderlivenoticerecordlist")
    WeChatGetfinderlivenoticerecordlistResp getfinderlivenoticerecordlist();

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

    class WeChatGetfinderliverecordlistRespLiveList {
        /**
         * 直播id
         */
        @JsonProperty("export_id")
        private String exportId;
        /**
         * 直播描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 直播封面
         */
        @JsonProperty("cover_url")
        private String coverUrl;
        /**
         * 开播视频号昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 开播视频号头像
         */
        @JsonProperty("head_url")
        private String headUrl;

        public String getExportId() {
            return exportId;
        }

        public void setExportId(String exportId) {
            this.exportId = exportId;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCoverUrl() {
            return coverUrl;
        }

        public void setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadUrl() {
            return headUrl;
        }

        public void setHeadUrl(String headUrl) {
            this.headUrl = headUrl;
        }
    }

    class WeChatGetfinderliverecordlistResp extends WeChatBaseResp {
        /**
         * live_list
         */
        @JsonProperty("live_list")
        private List<WeChatGetfinderliverecordlistRespLiveList> liveList;

        public List<WeChatGetfinderliverecordlistRespLiveList> getLiveList() {
            return liveList;
        }

        public void setLiveList(List<WeChatGetfinderliverecordlistRespLiveList> liveList) {
            this.liveList = liveList;
        }
    }

    class WeChatGetfinderlivenoticerecordlistRespLiveNoticeList {
        /**
         * 预约id
         */
        @JsonProperty("notice_id")
        private String noticeId;
        /**
         * 预约状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 预约状态说明
         */
        @JsonProperty("status_wording")
        private String statusWording;
        /**
         * 预约直播开始时间
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 预约描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 开播视频号昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 开播视频号头像
         */
        @JsonProperty("head_url")
        private String headUrl;

        public String getNoticeId() {
            return noticeId;
        }

        public void setNoticeId(String noticeId) {
            this.noticeId = noticeId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getStatusWording() {
            return statusWording;
        }

        public void setStatusWording(String statusWording) {
            this.statusWording = statusWording;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadUrl() {
            return headUrl;
        }

        public void setHeadUrl(String headUrl) {
            this.headUrl = headUrl;
        }
    }

    class WeChatGetfinderlivenoticerecordlistResp extends WeChatBaseResp {
        /**
         * live_notice_list
         */
        @JsonProperty("live_notice_list")
        private List<WeChatGetfinderlivenoticerecordlistRespLiveNoticeList> liveNoticeList;

        public List<WeChatGetfinderlivenoticerecordlistRespLiveNoticeList> getLiveNoticeList() {
            return liveNoticeList;
        }

        public void setLiveNoticeList(List<WeChatGetfinderlivenoticerecordlistRespLiveNoticeList> liveNoticeList) {
            this.liveNoticeList = liveNoticeList;
        }
    }
}
