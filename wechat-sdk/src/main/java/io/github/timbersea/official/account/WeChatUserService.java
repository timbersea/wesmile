package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 用户信息接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatUserService {

    /**
     * 获取用户基本信息
     * 接口英文名：userInfo
     * 在关注者与公众号产生消息交互后，公众号可获得关注者的OpenID（加密后的微信号，每个用户对每个公众号的OpenID是唯一的。对于不同公众号，同一用户的openid不同）。
     * 可通过本接口来根据OpenID获取用户基本信息，包括语言和关注时间。
     */
    @GET("cgi-bin/user/info")
    WeChatUserInfoResp userInfo(
            @Query("openid") String openid,
            @Query("lang") String lang);

    /**
     * 批量获取用户基本信息
     * 接口英文名：batchUserinfo
     * 本接口用于批量获取用户基本信息。最多支持一次拉取100条。
     */
    @POST("cgi-bin/user/info/batchget")
    WeChatBatchUserinfoResp batchUserinfo(
            @Body WeChatBatchUserinfoReq req);

    /**
     * 获取关注用户列表
     * 接口英文名：getFans
     * 本接口用来获取账号的关注者列表，关注者列表由一串OpenID（加密后的微信号，每个用户对每个公众号的OpenID是唯一的）组成。
     */
    @GET("cgi-bin/user/get")
    WeChatGetFansResp getFans(
            @Query("next_openid") String nextOpenid);

    /**
     * 设置用户备注名
     * 接口英文名：updateRemark
     * 本接口用于对指定用户设置备注名，该接口暂时开放给微信认证的服务号。 接口调用请求说明。
     */
    @POST("cgi-bin/user/info/updateremark")
    WeChatUpdateRemarkResp updateRemark(
            @Body WeChatUpdateRemarkReq req);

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

    class WeChatUserInfoResp extends WeChatBaseResp {
        /**
         * 用户是否订阅该公众号标识，值为0时，代表此用户没有关注该公
         * 众号，拉取不到其余信息。
         */
        @JsonProperty("subscribe")
        private Integer subscribe;
        /**
         * 用户的标识，对当前公众号唯一
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【注意：该字段不再提供】用户的语言，简体中文为zh_CN
         */
        @JsonProperty("language")
        private String language;
        /**
         * 用户关注时间，为时间戳。如果用户曾多次关注，则取最后关注时
         * 间
         */
        @JsonProperty("subscribe_time")
        private String subscribeTime;
        /**
         * 只有在用户将公众号绑定到微信开放平台账号后，才会出现该字段
         * 。
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 公众号运营者对粉丝的备注，公众号运营者可在微信公众平台用户
         * 管理界面对粉丝添加备注
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 用户所在的分组ID（兼容旧的用户分组接口）
         */
        @JsonProperty("groupid")
        private Integer groupid;
        /**
         * 用户被打上的标签ID列表
         */
        @JsonProperty("tagid_list")
        private List<Integer> tagidList;
        /**
         * 返回用户关注的渠道来源，ADD_SCENE_SEARCH 公众号搜索，ADD_S
         * CENE_ACCOUNT_MIGRATION 公众号迁移，ADD_SCENE_PROFILE_CARD
         * 名片分享，ADD_SCENE_QR_CODE 扫描二维码，ADD_SCENE_PROFILE_
         * LINK 图文页内名称点击，ADD_SCENE_PROFILE_ITEM 图文页右上角
         * 菜单，ADD_SCENE_PAID 支付后关注，ADD_SCENE_WECHAT_ADVERTIS
         * EMENT 微信广告，ADD_SCENE_REPRINT 他人转载，ADD_SCENE_LIVE
         * STREAM 视频号直播，ADD_SCENE_CHANNELS 视频号，ADD_SCENE_WX
         * A 小程序关注，ADD_SCENE_OTHERS 其他
         */
        @JsonProperty("subscribe_scene")
        private String subscribeScene;
        /**
         * 二维码扫码场景（开发者自定义）
         */
        @JsonProperty("qr_scene")
        private Integer qrScene;
        /**
         * 二维码扫码场景描述（开发者自定义）
         */
        @JsonProperty("qr_scene_str")
        private String qrSceneStr;

        public Integer getSubscribe() {
            return subscribe;
        }

        public void setSubscribe(Integer subscribe) {
            this.subscribe = subscribe;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }

        public String getSubscribeTime() {
            return subscribeTime;
        }

        public void setSubscribeTime(String subscribeTime) {
            this.subscribeTime = subscribeTime;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public Integer getGroupid() {
            return groupid;
        }

        public void setGroupid(Integer groupid) {
            this.groupid = groupid;
        }

        public List<Integer> getTagidList() {
            return tagidList;
        }

        public void setTagidList(List<Integer> tagidList) {
            this.tagidList = tagidList;
        }

        public String getSubscribeScene() {
            return subscribeScene;
        }

        public void setSubscribeScene(String subscribeScene) {
            this.subscribeScene = subscribeScene;
        }

        public Integer getQrScene() {
            return qrScene;
        }

        public void setQrScene(Integer qrScene) {
            this.qrScene = qrScene;
        }

        public String getQrSceneStr() {
            return qrSceneStr;
        }

        public void setQrSceneStr(String qrSceneStr) {
            this.qrSceneStr = qrSceneStr;
        }
    }

    class WeChatBatchUserinfoReqUserList {
        /**
         * 用户的标识，对当前公众号唯一；必须是已关注的用户的 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 国家地区语言版本，zh_CN 简体，zh_TW 繁体，en 英语，默认为z
         * h-CN
         * 非必填
         */
        @JsonProperty("lang")
        private String lang;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getLang() {
            return lang;
        }

        public void setLang(String lang) {
            this.lang = lang;
        }
    }

    class WeChatBatchUserinfoReq {
        /**
         * 用户列表
         */
        @JsonProperty("user_list")
        private List<WeChatBatchUserinfoReqUserList> userList;

        public List<WeChatBatchUserinfoReqUserList> getUserList() {
            return userList;
        }

        public void setUserList(List<WeChatBatchUserinfoReqUserList> userList) {
            this.userList = userList;
        }
    }

    class WeChatBatchUserinfoRespUserInfoList {
        /**
         * 用户是否订阅该公众号标识，值为0时，代表此用户没有关注该公
         * 众号，拉取不到其余信息。
         */
        @JsonProperty("subscribe")
        private Integer subscribe;
        /**
         * 用户的标识，对当前公众号唯一
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【注意：该字段不再提供】用户昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 【注意：该字段不再提供】用户的性别，值为 1 时是男性，值为
         * 2 时是女性，值为 0 时是未知
         */
        @JsonProperty("sex")
        private Integer sex;
        /**
         * 【注意：该字段不再提供】用户的语言，简体中文为zh_CN
         */
        @JsonProperty("language")
        private String language;
        /**
         * 【注意：该字段不再提供】普通用户个人资料填写的城市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 【注意：该字段不再提供】用户个人资料填写的省份
         */
        @JsonProperty("province")
        private String province;
        /**
         * 【注意：该字段不再提供】国家，如中国为 CN
         */
        @JsonProperty("country")
        private String country;
        /**
         * 【注意：该字段不再提供】用户头像，最后一个数值代表正方形头
         * 像大小（有 0、46、64、96、132 数值可选，0 代表 640*640 正
         * 方形头像），用户没有头像时该项为空。若用户更换头像，原有头
         * 像 URL 将失效。
         */
        @JsonProperty("headimgurl")
        private String headimgurl;
        /**
         * 用户关注时间，为时间戳。如果用户曾多次关注，则取最后关注时
         * 间
         */
        @JsonProperty("subscribe_time")
        private Integer subscribeTime;
        /**
         * 只有在用户将公众号绑定到微信开放平台帐号后，才会出现该字段
         * 。详见： 获取用户个人信息（UnionID 机制）
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 公众号运营者对粉丝的备注，公众号运营者可在微信公众平台用户
         * 管理界面对粉丝添加备注
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 用户所在的分组ID（暂时兼容用户分组旧接口）
         */
        @JsonProperty("groupid")
        private Integer groupid;
        /**
         * 用户被打上的标签ID列表
         */
        @JsonProperty("tagid_list")
        private String tagidList;
        /**
         * 返回用户关注的渠道来源，ADD_SCENE_SEARCH 公众号搜索，ADD_S
         * CENE_ACCOUNT_MIGRATION 公众号迁移，ADD_SCENE_PROFILE_CARD
         * 名片分享，ADD_SCENE_QR_CODE 扫描二维码，ADD_SCENE_PROFILE_
         * LINK 图文页内名称点击，ADD_SCENE_PROFILE_ITEM 图文页右上角
         * 菜单，ADD_SCENE_PAID 支付后关注，ADD_SCENE_WECHAT_ADVERTIS
         * EMENT 微信广告，ADD_SCENE_REPRINT 他人转载 ，ADD_SCENE_LIV
         * ESTREAM 视频号直播， ADD_SCENE_CHANNELS 视频号，ADD_SCENE_
         * WXA 小程序关注，ADD_SCENE_OTHERS 其他
         */
        @JsonProperty("subscribe_scene")
        private Integer subscribeScene;
        /**
         * 二维码扫码场景（开发者自定义）
         */
        @JsonProperty("qr_scene")
        private Integer qrScene;
        /**
         * 二维码扫码场景描述（开发者自定义）
         */
        @JsonProperty("qr_scene_str")
        private String qrSceneStr;

        public Integer getSubscribe() {
            return subscribe;
        }

        public void setSubscribe(Integer subscribe) {
            this.subscribe = subscribe;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public Integer getSex() {
            return sex;
        }

        public void setSex(Integer sex) {
            this.sex = sex;
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getHeadimgurl() {
            return headimgurl;
        }

        public void setHeadimgurl(String headimgurl) {
            this.headimgurl = headimgurl;
        }

        public Integer getSubscribeTime() {
            return subscribeTime;
        }

        public void setSubscribeTime(Integer subscribeTime) {
            this.subscribeTime = subscribeTime;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public Integer getGroupid() {
            return groupid;
        }

        public void setGroupid(Integer groupid) {
            this.groupid = groupid;
        }

        public String getTagidList() {
            return tagidList;
        }

        public void setTagidList(String tagidList) {
            this.tagidList = tagidList;
        }

        public Integer getSubscribeScene() {
            return subscribeScene;
        }

        public void setSubscribeScene(Integer subscribeScene) {
            this.subscribeScene = subscribeScene;
        }

        public Integer getQrScene() {
            return qrScene;
        }

        public void setQrScene(Integer qrScene) {
            this.qrScene = qrScene;
        }

        public String getQrSceneStr() {
            return qrSceneStr;
        }

        public void setQrSceneStr(String qrSceneStr) {
            this.qrSceneStr = qrSceneStr;
        }
    }

    class WeChatBatchUserinfoResp extends WeChatBaseResp {
        /**
         * 用户列表
         */
        @JsonProperty("user_info_list")
        private List<WeChatBatchUserinfoRespUserInfoList> userInfoList;

        public List<WeChatBatchUserinfoRespUserInfoList> getUserInfoList() {
            return userInfoList;
        }

        public void setUserInfoList(List<WeChatBatchUserinfoRespUserInfoList> userInfoList) {
            this.userInfoList = userInfoList;
        }
    }

    class WeChatGetFansRespData {
        /**
         * 用户唯一ID
         */
        @JsonProperty("openid")
        private List<String> openid;

        public List<String> getOpenid() {
            return openid;
        }

        public void setOpenid(List<String> openid) {
            this.openid = openid;
        }
    }

    class WeChatGetFansResp extends WeChatBaseResp {
        /**
         * 关注该公众账号的总用户数
         */
        @JsonProperty("total")
        private Integer total;
        /**
         * 拉取的OPENID个数，最大值为10000
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 列表数据，OPENID的列表
         */
        @JsonProperty("data")
        private WeChatGetFansRespData data;
        /**
         * 拉取列表后一个用户的OPENID
         */
        @JsonProperty("next_openid")
        private String nextOpenid;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public WeChatGetFansRespData getData() {
            return data;
        }

        public void setData(WeChatGetFansRespData data) {
            this.data = data;
        }

        public String getNextOpenid() {
            return nextOpenid;
        }

        public void setNextOpenid(String nextOpenid) {
            this.nextOpenid = nextOpenid;
        }
    }

    class WeChatUpdateRemarkReq {
        /**
         * 用户标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 新的备注名，长度必须小于30字节
         */
        @JsonProperty("remark")
        private String remark;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatUpdateRemarkResp extends WeChatBaseResp {
    }
}
