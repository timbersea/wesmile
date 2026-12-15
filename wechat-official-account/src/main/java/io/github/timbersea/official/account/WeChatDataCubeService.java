package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 数据统计接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatDataCubeService {

    /**
     * 获取用户增减数据
     * 接口英文名：getusersummary
     * 本接口用于获取用户增减数据分析数据
     */
    @POST("datacube/getusersummary")
    WeChatGetusersummaryResp getusersummary(
            @Body WeChatGetusersummaryReq req);

    /**
     * 获取累计用户数据
     * 接口英文名：getusercumulate
     * 本接口用于获取用户累计数据分析数据
     */
    @POST("datacube/getusercumulate")
    WeChatGetusercumulateResp getusercumulate(
            @Body WeChatGetusercumulateReq req);

    /**
     * 获取图文群发每日数据
     * 接口英文名：getarticlesummary
     * 本接口用于获取某天所有被阅读过的群发文章当天的阅读数据 **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getarticlesummary")
    WeChatGetarticlesummaryResp getarticlesummary(
            @Body WeChatGetarticlesummaryReq req);

    /**
     * 获取图文阅读分时数据
     * 接口英文名：getuserreadhour
     * 本接口用于获取图文阅读分时数据 **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getuserreadhour")
    WeChatGetuserreadhourResp getuserreadhour(
            @Body WeChatGetuserreadhourReq req);

    /**
     * 获取图文转发分时数据
     * 接口英文名：getusersharehour
     * 本接口用于获取图文转发分时数据 **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getusersharehour")
    WeChatGetusersharehourResp getusersharehour(
            @Body WeChatGetusersharehourReq req);

    /**
     * 获取图文阅读概况数据
     * 接口英文名：getuserread
     * 本接口用于获取图文阅读概括数据。 2020年2月28日起，中间页阅读、分享统一提供user_source字段，用于区分与数据，详情请见文档底部参数说明；原文页阅读、收藏只提供数据
     * **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getuserread")
    WeChatGetuserreadResp getuserread(
            @Body WeChatGetuserreadReq req);

    /**
     * 获取图文群发总数据
     * 接口英文名：getarticletotal
     * 获取群发文章从群发日起的总量统计数据 **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getarticletotal")
    WeChatGetarticletotalResp getarticletotal(
            @Body WeChatGetarticletotalReq req);

    /**
     * 获取图文转发概况数据
     * 接口英文名：getusershare
     * 本接口用于获取图文转发概况数据 **注意：本接口已停止维护，请尽快使用下面新接口进行替换**：
     */
    @POST("datacube/getusershare")
    WeChatGetusershareResp getusershare(
            @Body WeChatGetusershareReq req);

    /**
     * 获取发表内容每日阅读数据
     * 接口英文名：getarticleread
     * 本接口用于获取某天所有被阅读过的发表内容的阅读指标。
     */
    @POST("datacube/getarticleread")
    WeChatGetarticlereadResp getarticleread(
            @Body WeChatGetarticlereadReq req);

    /**
     * 获取发表内容每日分享数据
     * 接口英文名：getarticleshare
     * 本接口用于获取某天所有被分享过的发表内容的分享指标。
     */
    @POST("datacube/getarticleshare")
    WeChatGetarticleshareResp getarticleshare(
            @Body WeChatGetarticleshareReq req);

    /**
     * 获取发表内容概况总数据
     * 接口英文名：getbizsummary
     * 本接口用于获取圈选日期内，该账号下发表内容汇总的概览数据。
     */
    @POST("datacube/getbizsummary")
    WeChatGetbizsummaryResp getbizsummary(
            @Body WeChatGetbizsummaryReq req);

    /**
     * 获取发表内容发表详细数据
     * 接口英文名：getarticletotaldetail
     * 本接口用于获取 圈选日期内 所有发表内容的详细数据。
     */
    @POST("datacube/getarticletotaldetail")
    WeChatGetarticletotaldetailResp getarticletotaldetail(
            @Body WeChatGetarticletotaldetailReq req);

    /**
     * 获取消息发送概况数据
     * 接口英文名：getupstreammsg
     * 本接口用于获取消息发送概况数据
     */
    @POST("datacube/getupstreammsg")
    WeChatGetupstreammsgResp getupstreammsg(
            @Body WeChatGetupstreammsgReq req);

    /**
     * 获取消息发送月数据
     * 接口英文名：getupstreammsgmonth
     * 本接口用于获取消息发送月数据 每个月的周期数据的数据标注日期在当月的第一天（当月1日或周一）。在某一月过后去调用接口，才能获取到该周期的数据。比如，在12月1日以（11月1日-11月5日）作为（begin_date
     * 和end_date）调用获取月数据接口，可以获取到11月1日的月数据（即11月的月数据）。
     */
    @POST("datacube/getupstreammsgmonth")
    WeChatGetupstreammsgmonthResp getupstreammsgmonth(
            @Body WeChatGetupstreammsgmonthReq req);

    /**
     * 获取消息发送分布周数据
     * 接口英文名：getupstreammsgdistweek
     * 本接口用于获取消息发送分布周数据
     */
    @POST("datacube/getupstreammsgdistweek")
    WeChatGetupstreammsgdistweekResp getupstreammsgdistweek(
            @Body WeChatGetupstreammsgdistweekReq req);

    /**
     * 获取消息发送分布月数据
     * 接口英文名：getupstreammsgdistmonth
     * 本接口用于获取消息发送分布月数据
     */
    @POST("datacube/getupstreammsgdistmonth")
    WeChatGetupstreammsgdistmonthResp getupstreammsgdistmonth(
            @Body WeChatGetupstreammsgdistmonthReq req);

    /**
     * 获取消息发送分时数据
     * 接口英文名：getupstreammsghour
     * 本接口用于获取消息发送分时统计数据
     */
    @POST("datacube/getupstreammsghour")
    WeChatGetupstreammsghourResp getupstreammsghour(
            @Body WeChatGetupstreammsghourReq req);

    /**
     * 获取消息发送周数据
     * 接口英文名：getupstreammsgweek
     * 本接口用于获取消息发送周数据 每个周的周期数据的数据标注日期在当周的第一天（当月1日或周一）。在某一周过后去调用接口，才能获取到该周期的数据。比如，在12月1日以（11月1日-11月5日）作为（begin_date
     * 和end_date）调用获取月数据接口，可以获取到11月1日的月数据（即11月的月数据）。
     */
    @POST("datacube/getupstreammsgweek")
    WeChatGetupstreammsgweekResp getupstreammsgweek(
            @Body WeChatGetupstreammsgweekReq req);

    /**
     * 获取消息发送分布数据
     * 接口英文名：getupstreammsgdist
     * 本接口用于获取消息发送分布数据
     */
    @POST("datacube/getupstreammsgdist")
    WeChatGetupstreammsgdistResp getupstreammsgdist(
            @Body WeChatGetupstreammsgdistReq req);

    /**
     * 获取被动回复概要数据
     * 接口英文名：getinterfacesummary
     * 本接口用于获取被动回复概要数据
     */
    @POST("datacube/getinterfacesummary")
    WeChatGetinterfacesummaryResp getinterfacesummary(
            @Body WeChatGetinterfacesummaryReq req);

    /**
     * 获取被动回复分布数据
     * 接口英文名：getinterfacesummaryhour
     * 本接口用于获取被动回复分布数据
     */
    @POST("datacube/getinterfacesummaryhour")
    WeChatGetinterfacesummaryhourResp getinterfacesummaryhour(@Body WeChatGetinterfacesummaryhourReq weChatGetinterfacesummaryhourReq);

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

    class WeChatGetusersummaryReq {
        /**
         * 起始日期(格式yyyy-MM-dd)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大跨度7天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetusersummaryRespList {
        /**
         * 数据的日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 用户的渠道，数值代表的含义如下：0代表其他合计、1代表公众号
         * 搜索、17代表名片分享、30代表扫描二维码、57代表文章内账号名
         * 称、100代表微信广告、161代表他人转载、149代表小程序关注、2
         * 00代表视频号、201代表直播
         */
        @JsonProperty("user_source")
        private Integer userSource;
        /**
         * 新增的用户数量
         */
        @JsonProperty("new_user")
        private Integer newUser;
        /**
         * 取消关注的用户数量，new_user减去cancel_user即为净增用户数
         * 量
         */
        @JsonProperty("cancel_user")
        private Integer cancelUser;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getUserSource() {
            return userSource;
        }

        public void setUserSource(Integer userSource) {
            this.userSource = userSource;
        }

        public Integer getNewUser() {
            return newUser;
        }

        public void setNewUser(Integer newUser) {
            this.newUser = newUser;
        }

        public Integer getCancelUser() {
            return cancelUser;
        }

        public void setCancelUser(Integer cancelUser) {
            this.cancelUser = cancelUser;
        }
    }

    class WeChatGetusersummaryResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetusersummaryRespList> list;

        public List<WeChatGetusersummaryRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetusersummaryRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetusercumulateReq {
        /**
         * 起始日期(格式yyyy-MM-dd)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大跨度7天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetusercumulateRespList {
        /**
         * 数据的日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 总用户量
         */
        @JsonProperty("cumulate_user")
        private Integer cumulateUser;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getCumulateUser() {
            return cumulateUser;
        }

        public void setCumulateUser(Integer cumulateUser) {
            this.cumulateUser = cumulateUser;
        }
    }

    class WeChatGetusercumulateResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetusercumulateRespList> list;

        public List<WeChatGetusercumulateRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetusercumulateRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetarticlesummaryReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetarticlesummaryRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 请注意：这里的msgid实际上是由msgid（图文消息id，这也就是群
         * 发接口调用后返回的msg_data_id）和index（消息次序索引）组成
         * ， 例如12003_3， 其中12003是msgid，即一次群发的消息的id；
         * 3为index，假设该次群发的图文消息共5个文章（因为可能为多图
         * 文），3表示5个中的第3个
         */
        @JsonProperty("msgid")
        private String msgid;
        /**
         * 图文消息的标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 图文页（点击群发图文卡片进入的页面）的阅读人数
         */
        @JsonProperty("int_page_read_user")
        private Integer intPageReadUser;
        /**
         * 图文页的阅读次数
         */
        @JsonProperty("int_page_read_count")
        private Integer intPageReadCount;
        /**
         * 原文页（点击图文页“阅读原文”进入的页面）的阅读人数，无原
         * 文页时此处数据为0
         */
        @JsonProperty("ori_page_read_user")
        private Integer oriPageReadUser;
        /**
         * 原文页的阅读次数
         */
        @JsonProperty("ori_page_read_count")
        private Integer oriPageReadCount;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 收藏的人数
         */
        @JsonProperty("add_to_fav_user")
        private Integer addToFavUser;
        /**
         * 收藏的次数
         */
        @JsonProperty("add_to_fav_count")
        private Integer addToFavCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public String getMsgid() {
            return msgid;
        }

        public void setMsgid(String msgid) {
            this.msgid = msgid;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getIntPageReadUser() {
            return intPageReadUser;
        }

        public void setIntPageReadUser(Integer intPageReadUser) {
            this.intPageReadUser = intPageReadUser;
        }

        public Integer getIntPageReadCount() {
            return intPageReadCount;
        }

        public void setIntPageReadCount(Integer intPageReadCount) {
            this.intPageReadCount = intPageReadCount;
        }

        public Integer getOriPageReadUser() {
            return oriPageReadUser;
        }

        public void setOriPageReadUser(Integer oriPageReadUser) {
            this.oriPageReadUser = oriPageReadUser;
        }

        public Integer getOriPageReadCount() {
            return oriPageReadCount;
        }

        public void setOriPageReadCount(Integer oriPageReadCount) {
            this.oriPageReadCount = oriPageReadCount;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getAddToFavUser() {
            return addToFavUser;
        }

        public void setAddToFavUser(Integer addToFavUser) {
            this.addToFavUser = addToFavUser;
        }

        public Integer getAddToFavCount() {
            return addToFavCount;
        }

        public void setAddToFavCount(Integer addToFavCount) {
            this.addToFavCount = addToFavCount;
        }
    }

    class WeChatGetarticlesummaryResp extends WeChatBaseResp {
        /**
         * 该日期内所有被阅读过的文章（仅包括群发的文章）数据
         */
        @JsonProperty("list")
        private List<WeChatGetarticlesummaryRespList> list;

        public List<WeChatGetarticlesummaryRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetarticlesummaryRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetuserreadhourReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetuserreadhourRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 数据小时
         */
        @JsonProperty("ref_hour")
        private Integer refHour;
        /**
         * 用户从哪里进入来阅读该图文。99999999.全部；0:会话;1.好友;2
         * .朋友圈;4.历史消息页;5.其他;6.看一看;7.搜一搜；
         */
        @JsonProperty("user_source")
        private Integer userSource;
        /**
         * 图文页（点击群发图文卡片进入的页面）的阅读人数
         */
        @JsonProperty("int_page_read_user")
        private Integer intPageReadUser;
        /**
         * 图文页的阅读次数
         */
        @JsonProperty("int_page_read_count")
        private Integer intPageReadCount;
        /**
         * 原文页（点击图文页“阅读原文”进入的页面）的阅读人数，无原
         * 文页时此处数据为0
         */
        @JsonProperty("ori_page_read_user")
        private Integer oriPageReadUser;
        /**
         * 原文页的阅读次数
         */
        @JsonProperty("ori_page_read_count")
        private Integer oriPageReadCount;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 收藏的人数
         */
        @JsonProperty("add_to_fav_user")
        private Integer addToFavUser;
        /**
         * 收藏的次数
         */
        @JsonProperty("add_to_fav_count")
        private Integer addToFavCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getRefHour() {
            return refHour;
        }

        public void setRefHour(Integer refHour) {
            this.refHour = refHour;
        }

        public Integer getUserSource() {
            return userSource;
        }

        public void setUserSource(Integer userSource) {
            this.userSource = userSource;
        }

        public Integer getIntPageReadUser() {
            return intPageReadUser;
        }

        public void setIntPageReadUser(Integer intPageReadUser) {
            this.intPageReadUser = intPageReadUser;
        }

        public Integer getIntPageReadCount() {
            return intPageReadCount;
        }

        public void setIntPageReadCount(Integer intPageReadCount) {
            this.intPageReadCount = intPageReadCount;
        }

        public Integer getOriPageReadUser() {
            return oriPageReadUser;
        }

        public void setOriPageReadUser(Integer oriPageReadUser) {
            this.oriPageReadUser = oriPageReadUser;
        }

        public Integer getOriPageReadCount() {
            return oriPageReadCount;
        }

        public void setOriPageReadCount(Integer oriPageReadCount) {
            this.oriPageReadCount = oriPageReadCount;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getAddToFavUser() {
            return addToFavUser;
        }

        public void setAddToFavUser(Integer addToFavUser) {
            this.addToFavUser = addToFavUser;
        }

        public Integer getAddToFavCount() {
            return addToFavCount;
        }

        public void setAddToFavCount(Integer addToFavCount) {
            this.addToFavCount = addToFavCount;
        }
    }

    class WeChatGetuserreadhourResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetuserreadhourRespList> list;

        public List<WeChatGetuserreadhourRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetuserreadhourRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetusersharehourReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetusersharehourRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 数据小时
         */
        @JsonProperty("ref_hour")
        private Integer refHour;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 分享的场景 1代表好友转发 2代表朋友圈 255代表其他
         */
        @JsonProperty("share_scene")
        private Integer shareScene;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getRefHour() {
            return refHour;
        }

        public void setRefHour(Integer refHour) {
            this.refHour = refHour;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getShareScene() {
            return shareScene;
        }

        public void setShareScene(Integer shareScene) {
            this.shareScene = shareScene;
        }
    }

    class WeChatGetusersharehourResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetusersharehourRespList> list;

        public List<WeChatGetusersharehourRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetusersharehourRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetuserreadReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetuserreadRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 用户从哪里进入来阅读该图文。99999999.全部；0:会话;1.好友;2
         * .朋友圈;4.历史消息页;5.其他;6.看一看;7.搜一搜；
         */
        @JsonProperty("user_source")
        private Integer userSource;
        /**
         * 图文页（点击群发图文卡片进入的页面）的阅读人数
         */
        @JsonProperty("int_page_read_user")
        private Integer intPageReadUser;
        /**
         * 图文页的阅读次数
         */
        @JsonProperty("int_page_read_count")
        private Integer intPageReadCount;
        /**
         * 原文页（点击图文页“阅读原文”进入的页面）的阅读人数，无原
         * 文页时此处数据为0
         */
        @JsonProperty("ori_page_read_user")
        private Integer oriPageReadUser;
        /**
         * 原文页的阅读次数
         */
        @JsonProperty("ori_page_read_count")
        private Integer oriPageReadCount;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 收藏的人数
         */
        @JsonProperty("add_to_fav_user")
        private Integer addToFavUser;
        /**
         * 收藏的次数
         */
        @JsonProperty("add_to_fav_count")
        private Integer addToFavCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getUserSource() {
            return userSource;
        }

        public void setUserSource(Integer userSource) {
            this.userSource = userSource;
        }

        public Integer getIntPageReadUser() {
            return intPageReadUser;
        }

        public void setIntPageReadUser(Integer intPageReadUser) {
            this.intPageReadUser = intPageReadUser;
        }

        public Integer getIntPageReadCount() {
            return intPageReadCount;
        }

        public void setIntPageReadCount(Integer intPageReadCount) {
            this.intPageReadCount = intPageReadCount;
        }

        public Integer getOriPageReadUser() {
            return oriPageReadUser;
        }

        public void setOriPageReadUser(Integer oriPageReadUser) {
            this.oriPageReadUser = oriPageReadUser;
        }

        public Integer getOriPageReadCount() {
            return oriPageReadCount;
        }

        public void setOriPageReadCount(Integer oriPageReadCount) {
            this.oriPageReadCount = oriPageReadCount;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getAddToFavUser() {
            return addToFavUser;
        }

        public void setAddToFavUser(Integer addToFavUser) {
            this.addToFavUser = addToFavUser;
        }

        public Integer getAddToFavCount() {
            return addToFavCount;
        }

        public void setAddToFavCount(Integer addToFavCount) {
            this.addToFavCount = addToFavCount;
        }
    }

    class WeChatGetuserreadResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetuserreadRespList> list;

        public List<WeChatGetuserreadRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetuserreadRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetarticletotalReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetarticletotalRespList {
        /**
         * 统计的日期，在getarticletotal接口中，ref_date指的是文章群
         * 发出日期， 而stat_date是数据统计日期
         */
        @JsonProperty("stat_date")
        private String statDate;
        /**
         * 送达人数，一般约等于总粉丝数（需排除黑名单或其他异常情况下
         * 无法收到消息的粉丝）
         */
        @JsonProperty("target_user")
        private Integer targetUser;
        /**
         * 图文页（点击群发图文卡片进入的页面）的阅读人数
         */
        @JsonProperty("int_page_read_user")
        private Integer intPageReadUser;
        /**
         * 图文页的阅读次数
         */
        @JsonProperty("int_page_read_count")
        private Integer intPageReadCount;
        /**
         * 原文页（点击图文页“阅读原文”进入的页面）的阅读人数，无原
         * 文页时此处数据为0
         */
        @JsonProperty("ori_page_read_user")
        private Integer oriPageReadUser;
        /**
         * 原文页的阅读次数
         */
        @JsonProperty("ori_page_read_count")
        private Integer oriPageReadCount;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 收藏的人数
         */
        @JsonProperty("add_to_fav_user")
        private Integer addToFavUser;
        /**
         * 收藏的次数
         */
        @JsonProperty("add_to_fav_count")
        private Integer addToFavCount;
        /**
         * 公众号会话阅读人数
         */
        @JsonProperty("int_page_from_session_read_user")
        private Integer intPageFromSessionReadUser;
        /**
         * 公众号会话阅读次数
         */
        @JsonProperty("int_page_from_session_read_count")
        private Integer intPageFromSessionReadCount;
        /**
         * 历史消息页阅读人数
         */
        @JsonProperty("int_page_from_hist_msg_read_user")
        private Integer intPageFromHistMsgReadUser;
        /**
         * 历史消息页阅读次数
         */
        @JsonProperty("int_page_from_hist_msg_read_count")
        private Integer intPageFromHistMsgReadCount;
        /**
         * 朋友圈阅读人数
         */
        @JsonProperty("int_page_from_feed_read_user")
        private Integer intPageFromFeedReadUser;
        /**
         * 朋友圈阅读次数;
         */
        @JsonProperty("int_page_from_feed_read_count")
        private Integer intPageFromFeedReadCount;
        /**
         * 好友转发阅读人数
         */
        @JsonProperty("int_page_from_friends_read_user")
        private Integer intPageFromFriendsReadUser;
        /**
         * 好友转发阅读次数
         */
        @JsonProperty("int_page_from_friends_read_count")
        private Integer intPageFromFriendsReadCount;
        /**
         * 其他场景阅读人数
         */
        @JsonProperty("int_page_from_other_read_user")
        private Integer intPageFromOtherReadUser;
        /**
         * 其他场景阅读次数
         */
        @JsonProperty("int_page_from_other_read_count")
        private Integer intPageFromOtherReadCount;
        /**
         * 公众号会话转发朋友圈人数
         */
        @JsonProperty("feed_share_from_session_user")
        private Integer feedShareFromSessionUser;
        /**
         * 公众号会话转发朋友圈次数
         */
        @JsonProperty("feed_share_from_session_cnt")
        private Integer feedShareFromSessionCnt;
        /**
         * 朋友圈转发朋友圈人数
         */
        @JsonProperty("feed_share_from_feed_user")
        private Integer feedShareFromFeedUser;
        /**
         * 朋友圈转发朋友圈次数
         */
        @JsonProperty("feed_share_from_feed_cnt")
        private Integer feedShareFromFeedCnt;
        /**
         * 其他场景转发朋友圈人数
         */
        @JsonProperty("feed_share_from_other_user")
        private Integer feedShareFromOtherUser;
        /**
         * 其他场景转发朋友圈次数
         */
        @JsonProperty("feed_share_from_other_cnt")
        private Integer feedShareFromOtherCnt;
        /**
         * 看一看来源阅读人数
         */
        @JsonProperty("int_page_from_kanyikan_read_user")
        private Integer intPageFromKanyikanReadUser;
        /**
         * 看一看来源阅读次数
         */
        @JsonProperty("int_page_from_kanyikan_read_count")
        private Integer intPageFromKanyikanReadCount;
        /**
         * 搜一搜来源阅读人数
         */
        @JsonProperty("int_page_from_souyisou_read_user")
        private Integer intPageFromSouyisouReadUser;
        /**
         * 搜一搜来源阅读次数
         */
        @JsonProperty("int_page_from_souyisou_read_count")
        private Integer intPageFromSouyisouReadCount;

        public String getStatDate() {
            return statDate;
        }

        public void setStatDate(String statDate) {
            this.statDate = statDate;
        }

        public Integer getTargetUser() {
            return targetUser;
        }

        public void setTargetUser(Integer targetUser) {
            this.targetUser = targetUser;
        }

        public Integer getIntPageReadUser() {
            return intPageReadUser;
        }

        public void setIntPageReadUser(Integer intPageReadUser) {
            this.intPageReadUser = intPageReadUser;
        }

        public Integer getIntPageReadCount() {
            return intPageReadCount;
        }

        public void setIntPageReadCount(Integer intPageReadCount) {
            this.intPageReadCount = intPageReadCount;
        }

        public Integer getOriPageReadUser() {
            return oriPageReadUser;
        }

        public void setOriPageReadUser(Integer oriPageReadUser) {
            this.oriPageReadUser = oriPageReadUser;
        }

        public Integer getOriPageReadCount() {
            return oriPageReadCount;
        }

        public void setOriPageReadCount(Integer oriPageReadCount) {
            this.oriPageReadCount = oriPageReadCount;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getAddToFavUser() {
            return addToFavUser;
        }

        public void setAddToFavUser(Integer addToFavUser) {
            this.addToFavUser = addToFavUser;
        }

        public Integer getAddToFavCount() {
            return addToFavCount;
        }

        public void setAddToFavCount(Integer addToFavCount) {
            this.addToFavCount = addToFavCount;
        }

        public Integer getIntPageFromSessionReadUser() {
            return intPageFromSessionReadUser;
        }

        public void setIntPageFromSessionReadUser(Integer intPageFromSessionReadUser) {
            this.intPageFromSessionReadUser = intPageFromSessionReadUser;
        }

        public Integer getIntPageFromSessionReadCount() {
            return intPageFromSessionReadCount;
        }

        public void setIntPageFromSessionReadCount(Integer intPageFromSessionReadCount) {
            this.intPageFromSessionReadCount = intPageFromSessionReadCount;
        }

        public Integer getIntPageFromHistMsgReadUser() {
            return intPageFromHistMsgReadUser;
        }

        public void setIntPageFromHistMsgReadUser(Integer intPageFromHistMsgReadUser) {
            this.intPageFromHistMsgReadUser = intPageFromHistMsgReadUser;
        }

        public Integer getIntPageFromHistMsgReadCount() {
            return intPageFromHistMsgReadCount;
        }

        public void setIntPageFromHistMsgReadCount(Integer intPageFromHistMsgReadCount) {
            this.intPageFromHistMsgReadCount = intPageFromHistMsgReadCount;
        }

        public Integer getIntPageFromFeedReadUser() {
            return intPageFromFeedReadUser;
        }

        public void setIntPageFromFeedReadUser(Integer intPageFromFeedReadUser) {
            this.intPageFromFeedReadUser = intPageFromFeedReadUser;
        }

        public Integer getIntPageFromFeedReadCount() {
            return intPageFromFeedReadCount;
        }

        public void setIntPageFromFeedReadCount(Integer intPageFromFeedReadCount) {
            this.intPageFromFeedReadCount = intPageFromFeedReadCount;
        }

        public Integer getIntPageFromFriendsReadUser() {
            return intPageFromFriendsReadUser;
        }

        public void setIntPageFromFriendsReadUser(Integer intPageFromFriendsReadUser) {
            this.intPageFromFriendsReadUser = intPageFromFriendsReadUser;
        }

        public Integer getIntPageFromFriendsReadCount() {
            return intPageFromFriendsReadCount;
        }

        public void setIntPageFromFriendsReadCount(Integer intPageFromFriendsReadCount) {
            this.intPageFromFriendsReadCount = intPageFromFriendsReadCount;
        }

        public Integer getIntPageFromOtherReadUser() {
            return intPageFromOtherReadUser;
        }

        public void setIntPageFromOtherReadUser(Integer intPageFromOtherReadUser) {
            this.intPageFromOtherReadUser = intPageFromOtherReadUser;
        }

        public Integer getIntPageFromOtherReadCount() {
            return intPageFromOtherReadCount;
        }

        public void setIntPageFromOtherReadCount(Integer intPageFromOtherReadCount) {
            this.intPageFromOtherReadCount = intPageFromOtherReadCount;
        }

        public Integer getFeedShareFromSessionUser() {
            return feedShareFromSessionUser;
        }

        public void setFeedShareFromSessionUser(Integer feedShareFromSessionUser) {
            this.feedShareFromSessionUser = feedShareFromSessionUser;
        }

        public Integer getFeedShareFromSessionCnt() {
            return feedShareFromSessionCnt;
        }

        public void setFeedShareFromSessionCnt(Integer feedShareFromSessionCnt) {
            this.feedShareFromSessionCnt = feedShareFromSessionCnt;
        }

        public Integer getFeedShareFromFeedUser() {
            return feedShareFromFeedUser;
        }

        public void setFeedShareFromFeedUser(Integer feedShareFromFeedUser) {
            this.feedShareFromFeedUser = feedShareFromFeedUser;
        }

        public Integer getFeedShareFromFeedCnt() {
            return feedShareFromFeedCnt;
        }

        public void setFeedShareFromFeedCnt(Integer feedShareFromFeedCnt) {
            this.feedShareFromFeedCnt = feedShareFromFeedCnt;
        }

        public Integer getFeedShareFromOtherUser() {
            return feedShareFromOtherUser;
        }

        public void setFeedShareFromOtherUser(Integer feedShareFromOtherUser) {
            this.feedShareFromOtherUser = feedShareFromOtherUser;
        }

        public Integer getFeedShareFromOtherCnt() {
            return feedShareFromOtherCnt;
        }

        public void setFeedShareFromOtherCnt(Integer feedShareFromOtherCnt) {
            this.feedShareFromOtherCnt = feedShareFromOtherCnt;
        }

        public Integer getIntPageFromKanyikanReadUser() {
            return intPageFromKanyikanReadUser;
        }

        public void setIntPageFromKanyikanReadUser(Integer intPageFromKanyikanReadUser) {
            this.intPageFromKanyikanReadUser = intPageFromKanyikanReadUser;
        }

        public Integer getIntPageFromKanyikanReadCount() {
            return intPageFromKanyikanReadCount;
        }

        public void setIntPageFromKanyikanReadCount(Integer intPageFromKanyikanReadCount) {
            this.intPageFromKanyikanReadCount = intPageFromKanyikanReadCount;
        }

        public Integer getIntPageFromSouyisouReadUser() {
            return intPageFromSouyisouReadUser;
        }

        public void setIntPageFromSouyisouReadUser(Integer intPageFromSouyisouReadUser) {
            this.intPageFromSouyisouReadUser = intPageFromSouyisouReadUser;
        }

        public Integer getIntPageFromSouyisouReadCount() {
            return intPageFromSouyisouReadCount;
        }

        public void setIntPageFromSouyisouReadCount(Integer intPageFromSouyisouReadCount) {
            this.intPageFromSouyisouReadCount = intPageFromSouyisouReadCount;
        }
    }

    class WeChatGetarticletotalResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetarticletotalRespList> list;

        public List<WeChatGetarticletotalRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetarticletotalRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetusershareReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetusershareRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 分享的人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 分享的次数
         */
        @JsonProperty("share_count")
        private Integer shareCount;
        /**
         * 分享的场景 1代表好友转发 2代表朋友圈 255代表其他
         */
        @JsonProperty("share_scene")
        private Integer shareScene;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getShareCount() {
            return shareCount;
        }

        public void setShareCount(Integer shareCount) {
            this.shareCount = shareCount;
        }

        public Integer getShareScene() {
            return shareScene;
        }

        public void setShareScene(Integer shareScene) {
            this.shareScene = shareScene;
        }
    }

    class WeChatGetusershareResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetusershareRespList> list;

        public List<WeChatGetusershareRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetusershareRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetarticlereadReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetarticlereadRespListDetailReadUserSource {
        /**
         * 阅读人数
         */
        @JsonProperty("user_count")
        private Integer userCount;
        /**
         * 阅读场景来源。包含如下场景： 全部、公众号消息、聊天会话、
         * 朋友圈、公众号主页、其他、推荐、搜一搜
         */
        @JsonProperty("scene_desc")
        private String sceneDesc;

        public Integer getUserCount() {
            return userCount;
        }

        public void setUserCount(Integer userCount) {
            this.userCount = userCount;
        }

        public String getSceneDesc() {
            return sceneDesc;
        }

        public void setSceneDesc(String sceneDesc) {
            this.sceneDesc = sceneDesc;
        }
    }

    class WeChatGetarticlereadRespListDetail {
        /**
         * 阅读人数（即read_user_source里面来源为全部的阅读人数）
         */
        @JsonProperty("read_user")
        private Integer readUser;
        /**
         * 阅读数据（包含来源）
         */
        @JsonProperty("read_user_source")
        private List<WeChatGetarticlereadRespListDetailReadUserSource> readUserSource;

        public Integer getReadUser() {
            return readUser;
        }

        public void setReadUser(Integer readUser) {
            this.readUser = readUser;
        }

        public List<WeChatGetarticlereadRespListDetailReadUserSource> getReadUserSource() {
            return readUserSource;
        }

        public void setReadUserSource(List<WeChatGetarticlereadRespListDetailReadUserSource> readUserSource) {
            this.readUserSource = readUserSource;
        }
    }

    class WeChatGetarticlereadRespList {
        /**
         * 统计日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 请注意：这里的msgid实际上是由msgid（图文消息id，这也就是群
         * 发/发布接口调用后返回的msg_data_id）和index（消息次序索引
         * ）组成， 例如12003_3， 其中12003是msgid，即一次群发/发布的
         * 消息的id； 3为index，假设该次群发/发布的图文消息共5个文章
         * （因为可能为多图文），3表示5个中的第3个
         */
        @JsonProperty("msgid")
        private String msgid;
        /**
         * 每篇文章的详细数据
         */
        @JsonProperty("detail")
        private WeChatGetarticlereadRespListDetail detail;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public String getMsgid() {
            return msgid;
        }

        public void setMsgid(String msgid) {
            this.msgid = msgid;
        }

        public WeChatGetarticlereadRespListDetail getDetail() {
            return detail;
        }

        public void setDetail(WeChatGetarticlereadRespListDetail detail) {
            this.detail = detail;
        }
    }

    class WeChatGetarticlereadResp extends WeChatBaseResp {
        /**
         * 日期内文章数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetarticlereadRespList> list;
        /**
         * 数据是否有延迟，is_delay=false表示数据是最新的
         */
        @JsonProperty("is_delay")
        private Boolean isDelay;

        public List<WeChatGetarticlereadRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetarticlereadRespList> list) {
            this.list = list;
        }

        public Boolean getIsDelay() {
            return isDelay;
        }

        public void setIsDelay(Boolean isDelay) {
            this.isDelay = isDelay;
        }
    }

    class WeChatGetarticleshareReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetarticleshareRespListDetail {
        /**
         * 分享人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }
    }

    class WeChatGetarticleshareRespList {
        /**
         * 统计日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 请注意：这里的msgid实际上是由msgid（图文消息id，这也就是群
         * 发/发布接口调用后返回的msg_data_id）和index（消息次序索引
         * ）组成， 例如12003_3， 其中12003是msgid，即一次群发/发布的
         * 消息的id； 3为index，假设该次群发/发布的图文消息共5个文章
         * （因为可能为多图文），3表示5个中的第3个
         */
        @JsonProperty("msgid")
        private String msgid;
        /**
         * 每篇文章的详细数据
         */
        @JsonProperty("detail")
        private WeChatGetarticleshareRespListDetail detail;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public String getMsgid() {
            return msgid;
        }

        public void setMsgid(String msgid) {
            this.msgid = msgid;
        }

        public WeChatGetarticleshareRespListDetail getDetail() {
            return detail;
        }

        public void setDetail(WeChatGetarticleshareRespListDetail detail) {
            this.detail = detail;
        }
    }

    class WeChatGetarticleshareResp extends WeChatBaseResp {
        /**
         * 日期内文章数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetarticleshareRespList> list;
        /**
         * 数据是否有延迟，is_delay=false表示数据是最新的
         */
        @JsonProperty("is_delay")
        private Boolean isDelay;

        public List<WeChatGetarticleshareRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetarticleshareRespList> list) {
            this.list = list;
        }

        public Boolean getIsDelay() {
            return isDelay;
        }

        public void setIsDelay(Boolean isDelay) {
            this.isDelay = isDelay;
        }
    }

    class WeChatGetbizsummaryReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetbizsummaryRespListDetailReadUserSource {
        /**
         * 阅读人数
         */
        @JsonProperty("user_count")
        private Integer userCount;
        /**
         * 阅读场景来源。包含如下场景： 全部、公众号消息、聊天会话、
         * 朋友圈、公众号主页、其他、推荐、搜一搜
         */
        @JsonProperty("scene_desc")
        private String sceneDesc;

        public Integer getUserCount() {
            return userCount;
        }

        public void setUserCount(Integer userCount) {
            this.userCount = userCount;
        }

        public String getSceneDesc() {
            return sceneDesc;
        }

        public void setSceneDesc(String sceneDesc) {
            this.sceneDesc = sceneDesc;
        }
    }

    class WeChatGetbizsummaryRespListDetail {
        /**
         * 阅读人数（即read_user_source里面来源为全部的阅读人数）
         */
        @JsonProperty("read_user")
        private Integer readUser;
        /**
         * 阅读数据（包含来源）
         */
        @JsonProperty("read_user_source")
        private List<WeChatGetbizsummaryRespListDetailReadUserSource> readUserSource;
        /**
         * 分享人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 爱心赞人数
         */
        @JsonProperty("zaikan_user")
        private Integer zaikanUser;
        /**
         * 拇指赞人数
         */
        @JsonProperty("like_user")
        private Integer likeUser;
        /**
         * 留言条数
         */
        @JsonProperty("comment_count")
        private Integer commentCount;
        /**
         * 微信收藏人数
         */
        @JsonProperty("collection_user")
        private Integer collectionUser;
        /**
         * 跳转原文人数
         */
        @JsonProperty("redirect_ori_page_user")
        private Integer redirectOriPageUser;
        /**
         * 发布篇数
         */
        @JsonProperty("send_page_count")
        private Integer sendPageCount;

        public Integer getReadUser() {
            return readUser;
        }

        public void setReadUser(Integer readUser) {
            this.readUser = readUser;
        }

        public List<WeChatGetbizsummaryRespListDetailReadUserSource> getReadUserSource() {
            return readUserSource;
        }

        public void setReadUserSource(List<WeChatGetbizsummaryRespListDetailReadUserSource> readUserSource) {
            this.readUserSource = readUserSource;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getZaikanUser() {
            return zaikanUser;
        }

        public void setZaikanUser(Integer zaikanUser) {
            this.zaikanUser = zaikanUser;
        }

        public Integer getLikeUser() {
            return likeUser;
        }

        public void setLikeUser(Integer likeUser) {
            this.likeUser = likeUser;
        }

        public Integer getCommentCount() {
            return commentCount;
        }

        public void setCommentCount(Integer commentCount) {
            this.commentCount = commentCount;
        }

        public Integer getCollectionUser() {
            return collectionUser;
        }

        public void setCollectionUser(Integer collectionUser) {
            this.collectionUser = collectionUser;
        }

        public Integer getRedirectOriPageUser() {
            return redirectOriPageUser;
        }

        public void setRedirectOriPageUser(Integer redirectOriPageUser) {
            this.redirectOriPageUser = redirectOriPageUser;
        }

        public Integer getSendPageCount() {
            return sendPageCount;
        }

        public void setSendPageCount(Integer sendPageCount) {
            this.sendPageCount = sendPageCount;
        }
    }

    class WeChatGetbizsummaryRespList {
        /**
         * 统计日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 每篇文章的详细数据
         */
        @JsonProperty("detail")
        private WeChatGetbizsummaryRespListDetail detail;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public WeChatGetbizsummaryRespListDetail getDetail() {
            return detail;
        }

        public void setDetail(WeChatGetbizsummaryRespListDetail detail) {
            this.detail = detail;
        }
    }

    class WeChatGetbizsummaryResp extends WeChatBaseResp {
        /**
         * 日期内文章数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetbizsummaryRespList> list;
        /**
         * 数据是否有延迟，is_delay=false表示数据是最新的
         */
        @JsonProperty("is_delay")
        private Boolean isDelay;

        public List<WeChatGetbizsummaryRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetbizsummaryRespList> list) {
            this.list = list;
        }

        public Boolean getIsDelay() {
            return isDelay;
        }

        public void setIsDelay(Boolean isDelay) {
            this.isDelay = isDelay;
        }
    }

    class WeChatGetarticletotaldetailReq {
        /**
         * 起始日期(YYYY-MM-DD)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetarticletotaldetailRespListDetailListReadUserSource {
        /**
         * 阅读人数
         */
        @JsonProperty("user_count")
        private Integer userCount;
        /**
         * 阅读场景来源。包含如下场景： 全部、公众号消息、聊天会话、
         * 朋友圈、公众号主页、其他、推荐、搜一搜
         */
        @JsonProperty("scene_desc")
        private String sceneDesc;

        public Integer getUserCount() {
            return userCount;
        }

        public void setUserCount(Integer userCount) {
            this.userCount = userCount;
        }

        public String getSceneDesc() {
            return sceneDesc;
        }

        public void setSceneDesc(String sceneDesc) {
            this.sceneDesc = sceneDesc;
        }
    }

    class WeChatGetarticletotaldetailRespListDetailListReadJumpPosition {
        /**
         * 用户跳出位置，1-[0~20%], 2-[20%~40%], 3-[40%~60%], 4-[60%~
         * 80%], 5-[80%~100%]。其中position=1表示，用户在文章进度为0~
         * 20%的时候跳出，同理position=3表示用户在文章进度为40%~60%的
         * 时候跳出
         */
        @JsonProperty("position")
        private Integer position;
        /**
         * 当前跳出位置所占用户比例
         */
        @JsonProperty("rate")
        private Integer rate;

        public Integer getPosition() {
            return position;
        }

        public void setPosition(Integer position) {
            this.position = position;
        }

        public Integer getRate() {
            return rate;
        }

        public void setRate(Integer rate) {
            this.rate = rate;
        }
    }

    class WeChatGetarticletotaldetailRespListDetailList {
        /**
         * 统计日期。下面统计数据是 [发表日期-统计日期] （包含区间首
         * 尾日期）期间内，所有指标新产生的数据总和
         */
        @JsonProperty("stat_date")
        private String statDate;
        /**
         * 阅读人数（即read_user_source里面来源为全部的阅读人数）
         */
        @JsonProperty("read_user")
        private Integer readUser;
        /**
         * 阅读数据（包含来源）
         */
        @JsonProperty("read_user_source")
        private List<WeChatGetarticletotaldetailRespListDetailListReadUserSource> readUserSource;
        /**
         * 分享人数
         */
        @JsonProperty("share_user")
        private Integer shareUser;
        /**
         * 爱心赞人数
         */
        @JsonProperty("zaikan_user")
        private Integer zaikanUser;
        /**
         * 拇指赞人数
         */
        @JsonProperty("like_user")
        private Integer likeUser;
        /**
         * 留言条数
         */
        @JsonProperty("comment_count")
        private Integer commentCount;
        /**
         * 微信收藏人数
         */
        @JsonProperty("collection_user")
        private Integer collectionUser;
        /**
         * 赞赏金额，单位分
         */
        @JsonProperty("praise_money")
        private Integer praiseMoney;
        /**
         * 阅读后关注人数
         */
        @JsonProperty("read_subscribe_user")
        private Integer readSubscribeUser;
        /**
         * 阅读送达率
         */
        @JsonProperty("read_delivery_rate")
        private Integer readDeliveryRate;
        /**
         * 阅读完成率
         */
        @JsonProperty("read_finish_rate")
        private Integer readFinishRate;
        /**
         * 平均阅读时长，单位(min)
         */
        @JsonProperty("read_avg_activetime")
        private Integer readAvgActivetime;
        /**
         * 用户跳出位置
         */
        @JsonProperty("read_jump_position")
        private List<WeChatGetarticletotaldetailRespListDetailListReadJumpPosition> readJumpPosition;

        public String getStatDate() {
            return statDate;
        }

        public void setStatDate(String statDate) {
            this.statDate = statDate;
        }

        public Integer getReadUser() {
            return readUser;
        }

        public void setReadUser(Integer readUser) {
            this.readUser = readUser;
        }

        public List<WeChatGetarticletotaldetailRespListDetailListReadUserSource> getReadUserSource() {
            return readUserSource;
        }

        public void setReadUserSource(List<WeChatGetarticletotaldetailRespListDetailListReadUserSource> readUserSource) {
            this.readUserSource = readUserSource;
        }

        public Integer getShareUser() {
            return shareUser;
        }

        public void setShareUser(Integer shareUser) {
            this.shareUser = shareUser;
        }

        public Integer getZaikanUser() {
            return zaikanUser;
        }

        public void setZaikanUser(Integer zaikanUser) {
            this.zaikanUser = zaikanUser;
        }

        public Integer getLikeUser() {
            return likeUser;
        }

        public void setLikeUser(Integer likeUser) {
            this.likeUser = likeUser;
        }

        public Integer getCommentCount() {
            return commentCount;
        }

        public void setCommentCount(Integer commentCount) {
            this.commentCount = commentCount;
        }

        public Integer getCollectionUser() {
            return collectionUser;
        }

        public void setCollectionUser(Integer collectionUser) {
            this.collectionUser = collectionUser;
        }

        public Integer getPraiseMoney() {
            return praiseMoney;
        }

        public void setPraiseMoney(Integer praiseMoney) {
            this.praiseMoney = praiseMoney;
        }

        public Integer getReadSubscribeUser() {
            return readSubscribeUser;
        }

        public void setReadSubscribeUser(Integer readSubscribeUser) {
            this.readSubscribeUser = readSubscribeUser;
        }

        public Integer getReadDeliveryRate() {
            return readDeliveryRate;
        }

        public void setReadDeliveryRate(Integer readDeliveryRate) {
            this.readDeliveryRate = readDeliveryRate;
        }

        public Integer getReadFinishRate() {
            return readFinishRate;
        }

        public void setReadFinishRate(Integer readFinishRate) {
            this.readFinishRate = readFinishRate;
        }

        public Integer getReadAvgActivetime() {
            return readAvgActivetime;
        }

        public void setReadAvgActivetime(Integer readAvgActivetime) {
            this.readAvgActivetime = readAvgActivetime;
        }

        public List<WeChatGetarticletotaldetailRespListDetailListReadJumpPosition> getReadJumpPosition() {
            return readJumpPosition;
        }

        public void setReadJumpPosition(List<WeChatGetarticletotaldetailRespListDetailListReadJumpPosition> readJumpPosition) {
            this.readJumpPosition = readJumpPosition;
        }
    }

    class WeChatGetarticletotaldetailRespList {
        /**
         * 文章发表日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 请注意：这里的msgid实际上是由msg_data_id（消息数据id，这也
         * 就是群发/发布接口调用后返回的msg_data_id）和index（消息次
         * 序索引）组成， 例如12003_3， 其中12003是msg_data_id，即一
         * 次群发/发布的消息数据的id； 3为index，假设该次群发/发布的
         * 图文消息共5个文章（因为可能为多图文），3表示5个中的第3个
         */
        @JsonProperty("msgid")
        private String msgid;
        /**
         * 发表类型，0.已通知; 1.未开启通知;
         */
        @JsonProperty("publish_type")
        private Integer publishType;
        /**
         * 每篇文章的详细数据
         */
        @JsonProperty("detail_list")
        private List<WeChatGetarticletotaldetailRespListDetailList> detailList;
        /**
         * 文章标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 文章链接
         */
        @JsonProperty("content_url")
        private String contentUrl;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public String getMsgid() {
            return msgid;
        }

        public void setMsgid(String msgid) {
            this.msgid = msgid;
        }

        public Integer getPublishType() {
            return publishType;
        }

        public void setPublishType(Integer publishType) {
            this.publishType = publishType;
        }

        public List<WeChatGetarticletotaldetailRespListDetailList> getDetailList() {
            return detailList;
        }

        public void setDetailList(List<WeChatGetarticletotaldetailRespListDetailList> detailList) {
            this.detailList = detailList;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContentUrl() {
            return contentUrl;
        }

        public void setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
        }
    }

    class WeChatGetarticletotaldetailResp extends WeChatBaseResp {
        /**
         * 日期内文章数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetarticletotaldetailRespList> list;
        /**
         * 数据是否有延迟，is_delay=false表示数据是最新的
         */
        @JsonProperty("is_delay")
        private Boolean isDelay;

        public List<WeChatGetarticletotaldetailRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetarticletotaldetailRespList> list) {
            this.list = list;
        }

        public Boolean getIsDelay() {
            return isDelay;
        }

        public void setIsDelay(Boolean isDelay) {
            this.isDelay = isDelay;
        }
    }

    class WeChatGetupstreammsgReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)，与end_date差值小于7天
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大值为昨日)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 消息类型，代表含义如下： 1代表文字 2代表图片 3代表语音 4代
         * 表视频 6代表第三方应用消息（链接消息）
         */
        @JsonProperty("msg_type")
        private Integer msgType;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;
        /**
         * 上行发送了消息的消息总数
         */
        @JsonProperty("msg_count")
        private Integer msgCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getMsgType() {
            return msgType;
        }

        public void setMsgType(Integer msgType) {
            this.msgType = msgType;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }

        public Integer getMsgCount() {
            return msgCount;
        }

        public void setMsgCount(Integer msgCount) {
            this.msgCount = msgCount;
        }
    }

    class WeChatGetupstreammsgResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgRespList> list;

        public List<WeChatGetupstreammsgRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsgmonthReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(必须为同一天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgmonthRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 消息类型，代表含义如下： 1代表文字 2代表图片 3代表语音 4代
         * 表视频 6代表第三方应用消息（链接消息）
         */
        @JsonProperty("msg_type")
        private Integer msgType;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;
        /**
         * 上行发送了消息的消息总数
         */
        @JsonProperty("msg_count")
        private Integer msgCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getMsgType() {
            return msgType;
        }

        public void setMsgType(Integer msgType) {
            this.msgType = msgType;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }

        public Integer getMsgCount() {
            return msgCount;
        }

        public void setMsgCount(Integer msgCount) {
            this.msgCount = msgCount;
        }
    }

    class WeChatGetupstreammsgmonthResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgmonthRespList> list;

        public List<WeChatGetupstreammsgmonthRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgmonthRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsgdistweekReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)，跨度不超过15天
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgdistweekRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 当日发送消息量分布的区间，0代表 “0”，1代表“1-5”，2代表
         * “6-10”，3代表“10次以上”
         */
        @JsonProperty("count_interval")
        private Integer countInterval;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getCountInterval() {
            return countInterval;
        }

        public void setCountInterval(Integer countInterval) {
            this.countInterval = countInterval;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }
    }

    class WeChatGetupstreammsgdistweekResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgdistweekRespList> list;

        public List<WeChatGetupstreammsgdistweekRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgdistweekRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsgdistmonthReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)，跨度不超过15天
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgdistmonthRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 当日发送消息量分布的区间，0代表 “0”，1代表“1-5”，2代表
         * “6-10”，3代表“10次以上”
         */
        @JsonProperty("count_interval")
        private Integer countInterval;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getCountInterval() {
            return countInterval;
        }

        public void setCountInterval(Integer countInterval) {
            this.countInterval = countInterval;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }
    }

    class WeChatGetupstreammsgdistmonthResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgdistmonthRespList> list;

        public List<WeChatGetupstreammsgdistmonthRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgdistmonthRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsghourReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(必须为同一天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsghourRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 消息类型，代表含义如下： 1代表文字 2代表图片 3代表语音 4代
         * 表视频 6代表第三方应用消息（链接消息）
         */
        @JsonProperty("msg_type")
        private Integer msgType;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;
        /**
         * 上行发送了消息的消息总数
         */
        @JsonProperty("msg_count")
        private Integer msgCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getMsgType() {
            return msgType;
        }

        public void setMsgType(Integer msgType) {
            this.msgType = msgType;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }

        public Integer getMsgCount() {
            return msgCount;
        }

        public void setMsgCount(Integer msgCount) {
            this.msgCount = msgCount;
        }
    }

    class WeChatGetupstreammsghourResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsghourRespList> list;

        public List<WeChatGetupstreammsghourRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsghourRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsgweekReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(必须为同一天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgweekRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 消息类型，代表含义如下： 1代表文字 2代表图片 3代表语音 4代
         * 表视频 6代表第三方应用消息（链接消息）
         */
        @JsonProperty("msg_type")
        private Integer msgType;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;
        /**
         * 上行发送了消息的消息总数
         */
        @JsonProperty("msg_count")
        private Integer msgCount;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getMsgType() {
            return msgType;
        }

        public void setMsgType(Integer msgType) {
            this.msgType = msgType;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }

        public Integer getMsgCount() {
            return msgCount;
        }

        public void setMsgCount(Integer msgCount) {
            this.msgCount = msgCount;
        }
    }

    class WeChatGetupstreammsgweekResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgweekRespList> list;

        public List<WeChatGetupstreammsgweekRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgweekRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetupstreammsgdistReq {
        /**
         * 起始日期(格式: yyyy-MM-dd)，跨度不超过15天
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetupstreammsgdistRespList {
        /**
         * 数据的日期，需在begin_date和end_date之间
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 当日发送消息量分布的区间，0代表 “0”，1代表“1-5”，2代表
         * “6-10”，3代表“10次以上”
         */
        @JsonProperty("count_interval")
        private Integer countInterval;
        /**
         * 上行发送了（向公众号发送了）消息的用户数
         */
        @JsonProperty("msg_user")
        private Integer msgUser;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getCountInterval() {
            return countInterval;
        }

        public void setCountInterval(Integer countInterval) {
            this.countInterval = countInterval;
        }

        public Integer getMsgUser() {
            return msgUser;
        }

        public void setMsgUser(Integer msgUser) {
            this.msgUser = msgUser;
        }
    }

    class WeChatGetupstreammsgdistResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetupstreammsgdistRespList> list;

        public List<WeChatGetupstreammsgdistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetupstreammsgdistRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetinterfacesummaryReq {
        /**
         * 起始日期(YYYY-MM-DD格式)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大时间跨度30天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }

    class WeChatGetinterfacesummaryRespList {
        /**
         * 数据的日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 通过服务器配置地址获得消息后，被动回复用户消息的次数
         */
        @JsonProperty("callback_count")
        private Integer callbackCount;
        /**
         * 上述动作的失败次数
         */
        @JsonProperty("fail_count")
        private Integer failCount;
        /**
         * 总耗时，除以callback_count即为平均耗时
         */
        @JsonProperty("total_time_cost")
        private Integer totalTimeCost;
        /**
         * 最大耗时
         */
        @JsonProperty("max_time_cost")
        private Integer maxTimeCost;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getCallbackCount() {
            return callbackCount;
        }

        public void setCallbackCount(Integer callbackCount) {
            this.callbackCount = callbackCount;
        }

        public Integer getFailCount() {
            return failCount;
        }

        public void setFailCount(Integer failCount) {
            this.failCount = failCount;
        }

        public Integer getTotalTimeCost() {
            return totalTimeCost;
        }

        public void setTotalTimeCost(Integer totalTimeCost) {
            this.totalTimeCost = totalTimeCost;
        }

        public Integer getMaxTimeCost() {
            return maxTimeCost;
        }

        public void setMaxTimeCost(Integer maxTimeCost) {
            this.maxTimeCost = maxTimeCost;
        }
    }

    class WeChatGetinterfacesummaryResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetinterfacesummaryRespList> list;

        public List<WeChatGetinterfacesummaryRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetinterfacesummaryRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetinterfacesummaryhourRespList {
        /**
         * 数据的日期
         */
        @JsonProperty("ref_date")
        private String refDate;
        /**
         * 数据的小时
         */
        @JsonProperty("ref_hour")
        private Integer refHour;
        /**
         * 通过服务器配置地址获得消息后，被动回复用户消息的次数
         */
        @JsonProperty("callback_count")
        private Integer callbackCount;
        /**
         * 上述动作的失败次数
         */
        @JsonProperty("fail_count")
        private Integer failCount;
        /**
         * 总耗时，除以callback_count即为平均耗时
         */
        @JsonProperty("total_time_cost")
        private Integer totalTimeCost;
        /**
         * 最大耗时
         */
        @JsonProperty("max_time_cost")
        private Integer maxTimeCost;

        public String getRefDate() {
            return refDate;
        }

        public void setRefDate(String refDate) {
            this.refDate = refDate;
        }

        public Integer getRefHour() {
            return refHour;
        }

        public void setRefHour(Integer refHour) {
            this.refHour = refHour;
        }

        public Integer getCallbackCount() {
            return callbackCount;
        }

        public void setCallbackCount(Integer callbackCount) {
            this.callbackCount = callbackCount;
        }

        public Integer getFailCount() {
            return failCount;
        }

        public void setFailCount(Integer failCount) {
            this.failCount = failCount;
        }

        public Integer getTotalTimeCost() {
            return totalTimeCost;
        }

        public void setTotalTimeCost(Integer totalTimeCost) {
            this.totalTimeCost = totalTimeCost;
        }

        public Integer getMaxTimeCost() {
            return maxTimeCost;
        }

        public void setMaxTimeCost(Integer maxTimeCost) {
            this.maxTimeCost = maxTimeCost;
        }
    }

    class WeChatGetinterfacesummaryhourResp extends WeChatBaseResp {
        /**
         * 数据列表
         */
        @JsonProperty("list")
        private List<WeChatGetinterfacesummaryhourRespList> list;

        public List<WeChatGetinterfacesummaryhourRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetinterfacesummaryhourRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetinterfacesummaryhourReq {
        /**
         * 起始日期(YYYY-MM-DD格式)
         */
        @JsonProperty("begin_date")
        private String beginDate;
        /**
         * 结束日期(最大时间跨度30天)
         */
        @JsonProperty("end_date")
        private String endDate;

        public String getBeginDate() {
            return beginDate;
        }

        public void setBeginDate(String beginDate) {
            this.beginDate = beginDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }
    }
}
