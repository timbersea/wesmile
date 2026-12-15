package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - We分析接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpWeAnalysisService {

    /**
     * 查询登录配置
     * 接口英文名：weDataGetLoginConfig
     * 查询服务商登录配置
     */
    @POST("wedata/wedata_get_login_config")
    WeChatWeDataGetLoginConfigResp weDataGetLoginConfig();

    /**
     * 设置登录配置
     * 接口英文名：weDataSetLoginConfig
     * 设置服务商登录配置
     */
    @POST("wedata/wedata_set_login_config")
    WeChatWeDataSetLoginConfigResp weDataSetLoginConfig(
            @Body WeChatWeDataSetLoginConfigReq req);

    /**
     * 获取商家We分析权限集列表
     * 接口英文名：weDataGetPermList
     * 获取当前商家的We分析权限集列表
     */
    @POST("wedata/wedata_get_perm_list")
    WeChatWeDataGetPermListResp weDataGetPermList();

    /**
     * 设置用户We分析权限集
     * 接口英文名：weDataSetUserPerm
     * 全量设置用户权限集
     */
    @POST("wedata/wedata_set_user_perm")
    WeChatWeDataSetUserPermResp weDataSetUserPerm(
            @Body WeChatWeDataSetUserPermReq req);

    /**
     * 查询用户绑定列表
     * 接口英文名：weDataQueryBindList
     * 查询用户绑定列表
     */
    @POST("wedata/wedata_query_bind_list")
    WeChatWeDataQueryBindListResp weDataQueryBindList();

    /**
     * 用户解绑
     * 接口英文名：weDataUnbindUser
     * 用户解绑
     */
    @POST("wedata/wedata_unbind_user")
    WeChatWeDataUnbindUserResp weDataUnbindUser(
            @Body WeChatWeDataUnbindUserReq req);

    /**
     * 用户PC端登录
     * 接口英文名：wedata_login
     * 用户PC端登录
     */
    @POST("wedata/wedata_login")
    WeChatWedataLoginResp wedataLogin(
            @Body WeChatWedataLoginReq req);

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

    class WeChatWeDataGetLoginConfigRespAppinfo {
        /**
         * 小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序昵称
         */
        @JsonProperty("nickname")
        private String nickname;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }
    }

    class WeChatWeDataGetLoginConfigResp extends WeChatBaseResp {
        /**
         * 服务商appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 服务商昵称
         */
        @JsonProperty("component_nickname")
        private String componentNickname;
        /**
         * 反查地址
         */
        @JsonProperty("recheck_url")
        private String recheckUrl;
        /**
         * 关联小程序appid，没配置时无返回
         */
        @JsonProperty("appinfo")
        private List<WeChatWeDataGetLoginConfigRespAppinfo> appinfo;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getComponentNickname() {
            return componentNickname;
        }

        public void setComponentNickname(String componentNickname) {
            this.componentNickname = componentNickname;
        }

        public String getRecheckUrl() {
            return recheckUrl;
        }

        public void setRecheckUrl(String recheckUrl) {
            this.recheckUrl = recheckUrl;
        }

        public List<WeChatWeDataGetLoginConfigRespAppinfo> getAppinfo() {
            return appinfo;
        }

        public void setAppinfo(List<WeChatWeDataGetLoginConfigRespAppinfo> appinfo) {
            this.appinfo = appinfo;
        }
    }

    class WeChatWeDataSetLoginConfigReq {
        /**
         * 1: 配置反查地址 ; 2:配置关联appid
         */
        @JsonProperty("set_type")
        private Integer setType;
        /**
         * 反查地址，set_type =1时生效，若为空表示删除
         * 非必填
         */
        @JsonProperty("recheck_url")
        private String recheckUrl;
        /**
         * 关联appid，set_type=2时生效，若为空表示删除
         * 非必填
         */
        @JsonProperty("associate_appid")
        private List<String> associateAppid;

        public Integer getSetType() {
            return setType;
        }

        public void setSetType(Integer setType) {
            this.setType = setType;
        }

        public String getRecheckUrl() {
            return recheckUrl;
        }

        public void setRecheckUrl(String recheckUrl) {
            this.recheckUrl = recheckUrl;
        }

        public List<String> getAssociateAppid() {
            return associateAppid;
        }

        public void setAssociateAppid(List<String> associateAppid) {
            this.associateAppid = associateAppid;
        }
    }

    class WeChatWeDataSetLoginConfigResp extends WeChatBaseResp {
    }

    class WeChatWeDataGetPermListRespPerm {
        /**
         * 权限集id
         */
        @JsonProperty("perm_id")
        private String permId;
        /**
         * 权限集名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 权限集描述
         */
        @JsonProperty("desc")
        private String desc;

        public String getPermId() {
            return permId;
        }

        public void setPermId(String permId) {
            this.permId = permId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatWeDataGetPermListResp extends WeChatBaseResp {
        /**
         * 权限集列表
         */
        @JsonProperty("perm")
        private List<WeChatWeDataGetPermListRespPerm> perm;

        public List<WeChatWeDataGetPermListRespPerm> getPerm() {
            return perm;
        }

        public void setPerm(List<WeChatWeDataGetPermListRespPerm> perm) {
            this.perm = perm;
        }
    }

    class WeChatWeDataSetUserPermReqPerm {
        /**
         * 权限集id
         */
        @JsonProperty("perm_id")
        private String permId;
        /**
         * 权限集名称
         * 非必填
         */
        @JsonProperty("name")
        private String name;
        /**
         * 权限集描述
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;

        public String getPermId() {
            return permId;
        }

        public void setPermId(String permId) {
            this.permId = permId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatWeDataSetUserPermReq {
        /**
         * 用户在服务商系统的唯一标识，可以是手机号、邮箱、员工编号等
         * 等
         */
        @JsonProperty("uid")
        private String uid;
        /**
         * 权限集
         */
        @JsonProperty("perm")
        private List<WeChatWeDataSetUserPermReqPerm> perm;

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }

        public List<WeChatWeDataSetUserPermReqPerm> getPerm() {
            return perm;
        }

        public void setPerm(List<WeChatWeDataSetUserPermReqPerm> perm) {
            this.perm = perm;
        }
    }

    class WeChatWeDataSetUserPermResp extends WeChatBaseResp {
    }

    class WeChatWeDataQueryBindListRespInfoPerm {
        /**
         * 权限集id
         */
        @JsonProperty("perm_id")
        private String permId;
        /**
         * 权限集名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 权限集描述
         */
        @JsonProperty("desc")
        private String desc;

        public String getPermId() {
            return permId;
        }

        public void setPermId(String permId) {
            this.permId = permId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatWeDataQueryBindListRespInfo {
        /**
         * 用户在服务商系统的唯一标识，可以是手机号、邮箱、员工ID 等
         * 等。
         */
        @JsonProperty("uid")
        private String uid;
        /**
         * 创建时间（uinx时间戳，单位为秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间（uinx时间戳，单位为秒）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 用户微信昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 用户微信头像url
         */
        @JsonProperty("head_url")
        private String headUrl;
        /**
         * uid是否绑定了微信号
         */
        @JsonProperty("is_bind")
        private Integer isBind;
        /**
         * 用户权限集
         */
        @JsonProperty("perm")
        private List<WeChatWeDataQueryBindListRespInfoPerm> perm;

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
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

        public Integer getIsBind() {
            return isBind;
        }

        public void setIsBind(Integer isBind) {
            this.isBind = isBind;
        }

        public List<WeChatWeDataQueryBindListRespInfoPerm> getPerm() {
            return perm;
        }

        public void setPerm(List<WeChatWeDataQueryBindListRespInfoPerm> perm) {
            this.perm = perm;
        }
    }

    class WeChatWeDataQueryBindListResp extends WeChatBaseResp {
        /**
         * 用户绑定信息
         */
        @JsonProperty("info")
        private List<WeChatWeDataQueryBindListRespInfo> info;

        public List<WeChatWeDataQueryBindListRespInfo> getInfo() {
            return info;
        }

        public void setInfo(List<WeChatWeDataQueryBindListRespInfo> info) {
            this.info = info;
        }
    }

    class WeChatWeDataUnbindUserReq {
        /**
         * 用户在服务商系统的唯一标识，可以是手机号、邮箱、员工ID 等
         * 等。
         */
        @JsonProperty("uid")
        private String uid;

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }
    }

    class WeChatWeDataUnbindUserResp extends WeChatBaseResp {
    }

    class WeChatWedataLoginReq {
        /**
         * 服务商session，用户访问服务商系统的session
         */
        @JsonProperty("user_session")
        private String userSession;
        /**
         * 用户在服务商系统的唯一标识，可以是手机号、邮箱、员工ID等等
         */
        @JsonProperty("uid")
        private String uid;
        /**
         * 用户的外网ip
         */
        @JsonProperty("client_ip")
        private String clientIp;
        /**
         * 用户的user_agent
         */
        @JsonProperty("user_agent")
        private String userAgent;

        public String getUserSession() {
            return userSession;
        }

        public void setUserSession(String userSession) {
            this.userSession = userSession;
        }

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }

        public String getClientIp() {
            return clientIp;
        }

        public void setClientIp(String clientIp) {
            this.clientIp = clientIp;
        }

        public String getUserAgent() {
            return userAgent;
        }

        public void setUserAgent(String userAgent) {
            this.userAgent = userAgent;
        }
    }

    class WeChatWedataLoginRespBaseResp {
        /**
         * 返回码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 返回信息
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatWedataLoginResp extends WeChatBaseResp {
        /**
         * 返回信息
         */
        @JsonProperty("base_resp")
        private WeChatWedataLoginRespBaseResp baseResp;
        /**
         * We分析登录链接
         */
        @JsonProperty("redirect_url")
        private String redirectUrl;
        /**
         * 过期时间（unix时间戳，单位秒）
         */
        @JsonProperty("expire_at")
        private Integer expireAt;

        public WeChatWedataLoginRespBaseResp getBaseResp() {
            return baseResp;
        }

        public void setBaseResp(WeChatWedataLoginRespBaseResp baseResp) {
            this.baseResp = baseResp;
        }

        public String getRedirectUrl() {
            return redirectUrl;
        }

        public void setRedirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
        }

        public Integer getExpireAt() {
            return expireAt;
        }

        public void setExpireAt(Integer expireAt) {
            this.expireAt = expireAt;
        }
    }
}
