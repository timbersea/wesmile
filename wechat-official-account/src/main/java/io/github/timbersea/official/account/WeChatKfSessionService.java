package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 会话控制接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatKfSessionService {

    /**
     * 获取客服会话列表
     * 接口英文名：getkfsessionlist
     * 本接口用于获取指定客服的当前会话列表
     */
    @GET("customservice/kfsession/getsessionlist")
    WeChatGetkfsessionlistResp getkfsessionlist(
            @Query("kf_account") String kfAccount);

    /**
     * 关闭会话
     * 接口英文名：closeSession
     * 本接口用于关闭已建立的客服会话
     */
    @POST("customservice/kfsession/close")
    WeChatCloseSessionResp closeSession(
            @Body WeChatCloseSessionReq req);

    /**
     * 创建会话
     * 接口英文名：createkfsession
     * 本接口用于在客服和用户之间创建一个会话。 注意：指定的客服账号必须已经绑定微信号且在线
     */
    @POST("customservice/kfsession/create")
    WeChatCreatekfsessionResp createkfsession(
            @Body WeChatCreatekfsessionReq req);

    /**
     * 获取客户会话状态
     * 接口英文名：getkfsession
     * 本接口用于获取指定客户的当前会话状态
     */
    @GET("customservice/kfsession/getsession")
    WeChatGetkfsessionResp getkfsession(
            @Query("openid") String openid);

    /**
     * 获取未接入会话列表
     * 接口英文名：getwaitcase
     * 本接口用于获取未接入的客户会话列表
     */
    @GET("customservice/kfsession/getwaitcase")
    WeChatGetwaitcaseResp getwaitcase();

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

    class WeChatGetkfsessionlistRespSessionlist {
        /**
         * 会话接入时间
         */
        @JsonProperty("createtime")
        private String createtime;
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getCreatetime() {
            return createtime;
        }

        public void setCreatetime(String createtime) {
            this.createtime = createtime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetkfsessionlistResp extends WeChatBaseResp {
        /**
         * 会话列表
         */
        @JsonProperty("sessionlist")
        private List<WeChatGetkfsessionlistRespSessionlist> sessionlist;

        public List<WeChatGetkfsessionlistRespSessionlist> getSessionlist() {
            return sessionlist;
        }

        public void setSessionlist(List<WeChatGetkfsessionlistRespSessionlist> sessionlist) {
            this.sessionlist = sessionlist;
        }
    }

    class WeChatCloseSessionReq {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 粉丝的openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatCloseSessionResp extends WeChatBaseResp {
    }

    class WeChatCreatekfsessionReq {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 粉丝的openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatCreatekfsessionResp extends WeChatBaseResp {
    }

    class WeChatGetkfsessionResp extends WeChatBaseResp {
        /**
         * 会话接入时间
         */
        @JsonProperty("createtime")
        private String createtime;
        /**
         * 接待客服账号
         */
        @JsonProperty("kf_account")
        private String kfAccount;

        public String getCreatetime() {
            return createtime;
        }

        public void setCreatetime(String createtime) {
            this.createtime = createtime;
        }

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }
    }

    class WeChatGetwaitcaseRespWaitcaselist {
        /**
         * 用户的最后一条消息的时间
         */
        @JsonProperty("latest_time")
        private Integer latestTime;
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;

        public Integer getLatestTime() {
            return latestTime;
        }

        public void setLatestTime(Integer latestTime) {
            this.latestTime = latestTime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetwaitcaseResp extends WeChatBaseResp {
        /**
         * 未接入会话数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 未接入会话列表，最多返回100条数据，按照来访顺序
         */
        @JsonProperty("waitcaselist")
        private List<WeChatGetwaitcaseRespWaitcaselist> waitcaselist;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public List<WeChatGetwaitcaseRespWaitcaselist> getWaitcaselist() {
            return waitcaselist;
        }

        public void setWaitcaselist(List<WeChatGetwaitcaseRespWaitcaselist> waitcaselist) {
            this.waitcaselist = waitcaselist;
        }
    }
}
