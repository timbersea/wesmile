package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 客服管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatKfAccountService {

    /**
     * 设置客服头像
     * 接口英文名：uploadkfheadimg
     * 本接口用于设置客服头像
     */
    @Multipart
    @POST("customservice/kfaccount/uploadheadimg")
    WeChatUploadkfheadimgResp uploadkfheadimg(
            @Query("kf_account") String kfAccount,
            @Part MultipartBody.Part media);

    /**
     * 删除客服账号
     * 接口英文名：delkfaccount
     * 本接口用于删除客服账号
     */
    @POST("customservice/kfaccount/del")
    WeChatDelkfaccountResp delkfaccount(
            @Body WeChatDelkfaccountReq req);

    /**
     * 邀请绑定客服账号
     * 接口英文名：invitekfworker
     * 本接口用于邀请微信号绑定客服账号
     */
    @POST("customservice/kfaccount/inviteworker")
    WeChatInvitekfworkerResp invitekfworker(
            @Body WeChatInvitekfworkerReq req);

    /**
     * 获取所有客服账号
     * 接口英文名：getkflist
     * 本接口用于获取所有客服账号
     */
    @GET("cgi-bin/customservice/getkflist")
    WeChatGetkflistResp getkflist(
            @Query("business_id") String businessId);

    /**
     * 添加客服账号
     * 接口英文名：addkfaccount
     * 本接口用于为公众号、小程序添加客服账号，每个账号最多添加100个客服账号 如账号为公众号，则必须先在公众平台官网为公众号设置微信号后才能使用该能力。
     */
    @POST("customservice/kfaccount/add")
    WeChatAddkfaccountResp addkfaccount(
            @Body WeChatAddkfaccountReq req);

    /**
     * 获取在线客服列表
     * 接口英文名：getonlinekflist
     * 本接口用于获取当前在线客服列表
     */
    @GET("cgi-bin/customservice/getonlinekflist")
    WeChatGetonlinekflistResp getonlinekflist(
            @Query("business_id") String businessId);

    /**
     * 修改客服账号
     * 接口英文名：updatekfaccount
     * 本接口用于修改公众号客服账号信息
     */
    @POST("customservice/kfaccount/update")
    WeChatUpdatekfaccountResp updatekfaccount(
            @Body WeChatUpdatekfaccountReq req);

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

    class WeChatUploadkfheadimgResp extends WeChatBaseResp {
    }

    class WeChatDelkfaccountReq {
        /**
         * 完整客服帐号，格式为：帐号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 客服子商户的business_id，对于普通账号客服不需要填business_
         * id
         * 非必填
         */
        @JsonProperty("business_id")
        private String businessId;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getBusinessId() {
            return businessId;
        }

        public void setBusinessId(String businessId) {
            this.businessId = businessId;
        }
    }

    class WeChatDelkfaccountResp extends WeChatBaseResp {
    }

    class WeChatInvitekfworkerReq {
        /**
         * 完整客服帐号，格式为：帐号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 接收绑定邀请的客服微信号
         */
        @JsonProperty("invite_wx")
        private String inviteWx;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getInviteWx() {
            return inviteWx;
        }

        public void setInviteWx(String inviteWx) {
            this.inviteWx = inviteWx;
        }
    }

    class WeChatInvitekfworkerResp extends WeChatBaseResp {
    }

    class WeChatGetkflistRespKfList {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 客服昵称
         */
        @JsonProperty("kf_nick")
        private String kfNick;
        /**
         * 客服编号
         */
        @JsonProperty("kf_id")
        private String kfId;
        /**
         * 客服头像
         */
        @JsonProperty("kf_headimgurl")
        private String kfHeadimgurl;
        /**
         * 如果客服账号已绑定了客服人员微信号， 则此处显示微信号
         */
        @JsonProperty("kf_wx")
        private String kfWx;
        /**
         * 如果客服账号尚未绑定微信号，但是已经发起了一个绑定邀请，
         * 则此处显示绑定邀请的微信号
         */
        @JsonProperty("invite_wx")
        private String inviteWx;
        /**
         * 如果客服账号尚未绑定微信号，但是已经发起过一个绑定邀请，
         * 邀请的过期时间，为unix 时间戳
         */
        @JsonProperty("invite_expire_time")
        private String inviteExpireTime;
        /**
         * 邀请的状态，有等待确认“waiting”，被拒绝“rejected”， 过
         * 期“expired”
         */
        @JsonProperty("invite_status")
        private String inviteStatus;
        /**
         * 客服openid
         */
        @JsonProperty("kf_openid")
        private String kfOpenid;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getKfNick() {
            return kfNick;
        }

        public void setKfNick(String kfNick) {
            this.kfNick = kfNick;
        }

        public String getKfId() {
            return kfId;
        }

        public void setKfId(String kfId) {
            this.kfId = kfId;
        }

        public String getKfHeadimgurl() {
            return kfHeadimgurl;
        }

        public void setKfHeadimgurl(String kfHeadimgurl) {
            this.kfHeadimgurl = kfHeadimgurl;
        }

        public String getKfWx() {
            return kfWx;
        }

        public void setKfWx(String kfWx) {
            this.kfWx = kfWx;
        }

        public String getInviteWx() {
            return inviteWx;
        }

        public void setInviteWx(String inviteWx) {
            this.inviteWx = inviteWx;
        }

        public String getInviteExpireTime() {
            return inviteExpireTime;
        }

        public void setInviteExpireTime(String inviteExpireTime) {
            this.inviteExpireTime = inviteExpireTime;
        }

        public String getInviteStatus() {
            return inviteStatus;
        }

        public void setInviteStatus(String inviteStatus) {
            this.inviteStatus = inviteStatus;
        }

        public String getKfOpenid() {
            return kfOpenid;
        }

        public void setKfOpenid(String kfOpenid) {
            this.kfOpenid = kfOpenid;
        }
    }

    class WeChatGetkflistResp extends WeChatBaseResp {
        /**
         * 客服列表
         */
        @JsonProperty("kf_list")
        private List<WeChatGetkflistRespKfList> kfList;

        public List<WeChatGetkflistRespKfList> getKfList() {
            return kfList;
        }

        public void setKfList(List<WeChatGetkflistRespKfList> kfList) {
            this.kfList = kfList;
        }
    }

    class WeChatAddkfaccountReq {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号，账号前缀最多1
         * 0个字符，必须是英文、数字字符或者下划线，后缀为公众号微信
         * 号，长度不超过30个字符
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 客服昵称，最长16个字
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 客服子商户的business_id，对于普通账号客服不需要填business_
         * id
         * 非必填
         */
        @JsonProperty("business_id")
        private String businessId;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getBusinessId() {
            return businessId;
        }

        public void setBusinessId(String businessId) {
            this.businessId = businessId;
        }
    }

    class WeChatAddkfaccountResp extends WeChatBaseResp {
    }

    class WeChatGetonlinekflistRespKfOnlineList {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 客服在线状态，目前为：0-不在线，1-web 在线
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 客服编号
         */
        @JsonProperty("kf_id")
        private Integer kfId;
        /**
         * 客服当前正在接待的会话数
         */
        @JsonProperty("accepted_case")
        private Integer acceptedCase;
        /**
         * 客服openid
         */
        @JsonProperty("kf_openid")
        private String kfOpenid;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getKfId() {
            return kfId;
        }

        public void setKfId(Integer kfId) {
            this.kfId = kfId;
        }

        public Integer getAcceptedCase() {
            return acceptedCase;
        }

        public void setAcceptedCase(Integer acceptedCase) {
            this.acceptedCase = acceptedCase;
        }

        public String getKfOpenid() {
            return kfOpenid;
        }

        public void setKfOpenid(String kfOpenid) {
            this.kfOpenid = kfOpenid;
        }
    }

    class WeChatGetonlinekflistResp extends WeChatBaseResp {
        /**
         * 在线客服列表
         */
        @JsonProperty("kf_online_list")
        private List<WeChatGetonlinekflistRespKfOnlineList> kfOnlineList;

        public List<WeChatGetonlinekflistRespKfOnlineList> getKfOnlineList() {
            return kfOnlineList;
        }

        public void setKfOnlineList(List<WeChatGetonlinekflistRespKfOnlineList> kfOnlineList) {
            this.kfOnlineList = kfOnlineList;
        }
    }

    class WeChatUpdatekfaccountReq {
        /**
         * 完整客服账号，格式为：账号前缀@公众号微信号，账号前缀最多1
         * 0个字符，必须是英文、数字字符或者下划线，后缀为公众号微信
         * 号，长度不超过30个字符
         */
        @JsonProperty("kf_account")
        private String kfAccount;
        /**
         * 客服昵称，最长16个字
         */
        @JsonProperty("nickname")
        private String nickname;

        public String getKfAccount() {
            return kfAccount;
        }

        public void setKfAccount(String kfAccount) {
            this.kfAccount = kfAccount;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }
    }

    class WeChatUpdatekfaccountResp extends WeChatBaseResp {
    }
}
