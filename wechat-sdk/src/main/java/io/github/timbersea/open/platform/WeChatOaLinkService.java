package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 公众号关联小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatOaLinkService {

    /**
     * 获取公众号关联的小程序
     * 接口英文名：getLinkMiniprogram
     * 该接口用于获取公众号关联的小程序
     */
    @POST("cgi-bin/wxopen/wxamplinkget")
    WeChatGetLinkMiniprogramResp getLinkMiniprogram();

    /**
     * 公众号关联小程序
     * 接口英文名：linkMiniprogram
     * 该接口用于关联小程序
     */
    @POST("cgi-bin/wxopen/wxamplink")
    WeChatLinkMiniprogramResp linkMiniprogram(
            @Body WeChatLinkMiniprogramReq req);

    /**
     * 公众号解除关联小程序
     * 接口英文名：unlinkMiniprogram
     * 解除已关联的小程序
     */
    @POST("cgi-bin/wxopen/wxampunlink")
    WeChatUnlinkMiniprogramResp unlinkMiniprogram(
            @Body WeChatUnlinkMiniprogramReq req);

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

    class WeChatGetLinkMiniprogramRespWxopensItemsFuncInfos {
        /**
         * "微信认证"或者"微信支付"的id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 开通状态。0 表示未开通，1 表示开通
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * "微信认证"或者"微信支付"
         */
        @JsonProperty("name")
        private String name;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetLinkMiniprogramRespWxopensItems {
        /**
         * 小程序名称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 头像 url
         */
        @JsonProperty("headimg_url")
        private String headimgUrl;
        /**
         * 关联状态。1表示已关联；2表示等待小程序管理员确认中；3表示
         * 小程序管理员拒绝关联；12表示等待公众号管理员确认中；
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 小程序 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 微信认证及支付信息。
         */
        @JsonProperty("func_infos")
        private List<WeChatGetLinkMiniprogramRespWxopensItemsFuncInfos> funcInfos;
        /**
         * 是否在公众号管理页展示中。1表示是，0表示否。
         */
        @JsonProperty("selected")
        private Integer selected;
        /**
         * 小程序原始id
         */
        @JsonProperty("username")
        private String username;
        /**
         * 小程序邮箱
         */
        @JsonProperty("email")
        private String email;
        /**
         * 是否展示在附近的小程序中。1表示是，0表示否。
         */
        @JsonProperty("nearby_display_status")
        private Integer nearbyDisplayStatus;
        /**
         * 是否已经发布。1表示是，0表示否
         */
        @JsonProperty("released")
        private Integer released;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadimgUrl() {
            return headimgUrl;
        }

        public void setHeadimgUrl(String headimgUrl) {
            this.headimgUrl = headimgUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public List<WeChatGetLinkMiniprogramRespWxopensItemsFuncInfos> getFuncInfos() {
            return funcInfos;
        }

        public void setFuncInfos(List<WeChatGetLinkMiniprogramRespWxopensItemsFuncInfos> funcInfos) {
            this.funcInfos = funcInfos;
        }

        public Integer getSelected() {
            return selected;
        }

        public void setSelected(Integer selected) {
            this.selected = selected;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public Integer getNearbyDisplayStatus() {
            return nearbyDisplayStatus;
        }

        public void setNearbyDisplayStatus(Integer nearbyDisplayStatus) {
            this.nearbyDisplayStatus = nearbyDisplayStatus;
        }

        public Integer getReleased() {
            return released;
        }

        public void setReleased(Integer released) {
            this.released = released;
        }
    }

    class WeChatGetLinkMiniprogramRespWxopens {
        /**
         * 关联的小程序信息
         */
        @JsonProperty("items")
        private List<WeChatGetLinkMiniprogramRespWxopensItems> items;

        public List<WeChatGetLinkMiniprogramRespWxopensItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatGetLinkMiniprogramRespWxopensItems> items) {
            this.items = items;
        }
    }

    class WeChatGetLinkMiniprogramResp extends WeChatBaseResp {
        /**
         * 关联的小程序列表
         */
        @JsonProperty("wxopens")
        private WeChatGetLinkMiniprogramRespWxopens wxopens;

        public WeChatGetLinkMiniprogramRespWxopens getWxopens() {
            return wxopens;
        }

        public void setWxopens(WeChatGetLinkMiniprogramRespWxopens wxopens) {
            this.wxopens = wxopens;
        }
    }

    class WeChatLinkMiniprogramReq {
        /**
         * 小程序 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 是否发送模板消息通知公众号粉丝。1表示是，0表示否。
         */
        @JsonProperty("notify_users")
        private Integer notifyUsers;
        /**
         * 是否展示公众号主页中。1表示是，0表示否。
         */
        @JsonProperty("show_profile")
        private Integer showProfile;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getNotifyUsers() {
            return notifyUsers;
        }

        public void setNotifyUsers(Integer notifyUsers) {
            this.notifyUsers = notifyUsers;
        }

        public Integer getShowProfile() {
            return showProfile;
        }

        public void setShowProfile(Integer showProfile) {
            this.showProfile = showProfile;
        }
    }

    class WeChatLinkMiniprogramResp extends WeChatBaseResp {
    }

    class WeChatUnlinkMiniprogramReq {
        /**
         * 小程序 appid
         */
        @JsonProperty("appid")
        private String appid;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatUnlinkMiniprogramResp extends WeChatBaseResp {
    }
}
