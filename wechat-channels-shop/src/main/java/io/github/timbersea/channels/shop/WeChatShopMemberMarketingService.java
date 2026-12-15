package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 会员营销接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMemberMarketingService {

    /**
     * 获取用户积分
     * 接口英文名：getvipuserscore
     * 通过该接口可获取小店会员用户的当前积分余额。
     */
    @POST("channels/ec/vip/user/score/get")
    WeChatGetvipuserscoreResp getvipuserscore(
            @Body WeChatGetvipuserscoreReq req);

    /**
     * 获取用户信息
     * 接口英文名：getuserinfo
     * 通过该接口可获取小店会员用户的基本信息，包括 openid、unionid、会员等级和当前等级经验值。
     */
    @POST("channels/ec/vip/user/info/get")
    WeChatGetuserinfoResp getuserinfo(
            @Body WeChatGetuserinfoReq req);

    /**
     * 获取用户列表
     * 接口英文名：getuserlist
     * 通过该接口可分页获取店铺的小店会员用户列表，返回每个用户的 openid、unionid、等级和经验值信息。
     */
    @POST("channels/ec/vip/user/list/get")
    WeChatGetuserlistResp getuserlist(
            @Body WeChatGetuserlistReq req);

    /**
     * 获取用户积分流水
     * 接口英文名：getuserscoreflowrecord
     * 通过该接口可分页查询小店会员用户的积分变动明细，包括积分增减值、来源和备注。
     */
    @POST("channels/ec/vip/user/score/flowrecord/get")
    WeChatGetuserscoreflowrecordResp getuserscoreflowrecord(
            @Body WeChatGetuserscoreflowrecordReq req);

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

    class WeChatGetvipuserscoreReq {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetvipuserscoreRespInfo {
        /**
         * 用户当前积分余额
         */
        @JsonProperty("score")
        private String score;

        public String getScore() {
            return score;
        }

        public void setScore(String score) {
            this.score = score;
        }
    }

    class WeChatGetvipuserscoreResp extends WeChatBaseResp {
        /**
         * 用户积分信息
         */
        @JsonProperty("info")
        private WeChatGetvipuserscoreRespInfo info;

        public WeChatGetvipuserscoreRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetvipuserscoreRespInfo info) {
            this.info = info;
        }
    }

    class WeChatGetuserinfoReq {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetuserinfoRespInfoUserGradeInfo {
        /**
         * 会员等级
         */
        @JsonProperty("grade")
        private Integer grade;
        /**
         * 当前等级经验值
         */
        @JsonProperty("experience_value")
        private Integer experienceValue;

        public Integer getGrade() {
            return grade;
        }

        public void setGrade(Integer grade) {
            this.grade = grade;
        }

        public Integer getExperienceValue() {
            return experienceValue;
        }

        public void setExperienceValue(Integer experienceValue) {
            this.experienceValue = experienceValue;
        }
    }

    class WeChatGetuserinfoRespInfo {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户 unionid
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 用户等级信息
         */
        @JsonProperty("user_grade_info")
        private WeChatGetuserinfoRespInfoUserGradeInfo userGradeInfo;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public WeChatGetuserinfoRespInfoUserGradeInfo getUserGradeInfo() {
            return userGradeInfo;
        }

        public void setUserGradeInfo(WeChatGetuserinfoRespInfoUserGradeInfo userGradeInfo) {
            this.userGradeInfo = userGradeInfo;
        }
    }

    class WeChatGetuserinfoResp extends WeChatBaseResp {
        /**
         * 用户信息
         */
        @JsonProperty("info")
        private WeChatGetuserinfoRespInfo info;

        public WeChatGetuserinfoRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetuserinfoRespInfo info) {
            this.info = info;
        }
    }

    class WeChatGetuserlistReq {
        /**
         * 当前页，从 1 开始
         */
        @JsonProperty("page_num")
        private Integer pageNum;
        /**
         * 每页数量，最大 200
         */
        @JsonProperty("page_size")
        private Integer pageSize;

        public Integer getPageNum() {
            return pageNum;
        }

        public void setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }
    }

    class WeChatGetuserlistRespListUserGradeInfo {
        /**
         * 会员等级
         */
        @JsonProperty("grade")
        private Integer grade;
        /**
         * 当前等级经验值
         */
        @JsonProperty("experience_value")
        private Integer experienceValue;

        public Integer getGrade() {
            return grade;
        }

        public void setGrade(Integer grade) {
            this.grade = grade;
        }

        public Integer getExperienceValue() {
            return experienceValue;
        }

        public void setExperienceValue(Integer experienceValue) {
            this.experienceValue = experienceValue;
        }
    }

    class WeChatGetuserlistRespList {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户 unionid
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 用户等级信息
         */
        @JsonProperty("user_grade_info")
        private WeChatGetuserlistRespListUserGradeInfo userGradeInfo;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public WeChatGetuserlistRespListUserGradeInfo getUserGradeInfo() {
            return userGradeInfo;
        }

        public void setUserGradeInfo(WeChatGetuserlistRespListUserGradeInfo userGradeInfo) {
            this.userGradeInfo = userGradeInfo;
        }
    }

    class WeChatGetuserlistResp extends WeChatBaseResp {
        /**
         * 用户信息列表
         */
        @JsonProperty("list")
        private List<WeChatGetuserlistRespList> list;
        /**
         * 会员用户总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatGetuserlistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetuserlistRespList> list) {
            this.list = list;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetuserscoreflowrecordReq {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 当前页，从 1 开始
         */
        @JsonProperty("page_num")
        private Integer pageNum;
        /**
         * 每页数量
         */
        @JsonProperty("page_size")
        private Integer pageSize;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getPageNum() {
            return pageNum;
        }

        public void setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }
    }

    class WeChatGetuserscoreflowrecordRespList {
        /**
         * 积分变动值（正数为增加，负数为扣减）
         */
        @JsonProperty("score")
        private Integer score;
        /**
         * 流水来源（2：下单-增加积分；5：下单-抵扣积分）
         */
        @JsonProperty("source")
        private Integer source;
        /**
         * 流水备注说明
         */
        @JsonProperty("remark")
        private String remark;

        public Integer getScore() {
            return score;
        }

        public void setScore(Integer score) {
            this.score = score;
        }

        public Integer getSource() {
            return source;
        }

        public void setSource(Integer source) {
            this.source = source;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatGetuserscoreflowrecordResp extends WeChatBaseResp {
        /**
         * 积分流水列表
         */
        @JsonProperty("list")
        private List<WeChatGetuserscoreflowrecordRespList> list;
        /**
         * 流水记录总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatGetuserscoreflowrecordRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetuserscoreflowrecordRespList> list) {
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
