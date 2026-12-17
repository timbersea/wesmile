package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 半屏小程序管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpEmbeddedService {

    /**
     * 添加半屏小程序
     * 接口英文名：addEmbedded
     * 本接口用于添加半屏小程序。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("wxaapi/wxaembedded/add_embedded")
    WeChatAddEmbeddedResp addEmbedded(
            @Body WeChatAddEmbeddedReq req);

    /**
     * 删除半屏小程序
     * 接口英文名：deleteEmbedded
     * 用本接口可以删除已经获得授权调用的半屏小程序。补充说明：通过[add_embedded接口](api_addembedded)添加半屏小程序后，可通过当前接口删除已经添加到半屏小程序列表的小程序
     */
    @POST("wxaapi/wxaembedded/del_embedded")
    WeChatDeleteEmbeddedResp deleteEmbedded(
            @Body WeChatDeleteEmbeddedReq req);

    /**
     * 取消授权小程序
     * 接口英文名：deleteAuthorizedEmbedded
     * 调用本接口可以取消已经授权的小程序。补充说明：可通过[get_own_list接口](api_getownlist)获取当前半屏小程序已经授权的小程序列表，可通过当前接口取消对某个小程序的调用权限。
     */
    @POST("wxaapi/wxaembedded/del_authorize")
    WeChatDeleteAuthorizedEmbeddedResp deleteAuthorizedEmbedded(
            @Body WeChatDeleteAuthorizedEmbeddedReq req);

    /**
     * 获取半屏小程序调用列表
     * 接口英文名：getEmbeddedList
     * 调用本接口可以获取半屏小程序调用列表。补充说明，通过[addEmbedded接口](api_addembedded)添加半屏小程序后，可通过当前接口获取半屏小程序调用列表。
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxaapi/wxaembedded/get_list")
    WeChatGetEmbeddedListResp getEmbeddedList(
            @Query("start") Integer start,
            @Query("num") Integer num);

    /**
     * 获取半屏小程序授权列表
     * 接口英文名：getOwnList
     * 调用本接口可以获取半屏小程序授权列表。说明：一个半屏小程序可授权给10000个小程序调用，通过该接口可获取已经授权的小程序列表
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxaapi/wxaembedded/get_own_list")
    WeChatGetOwnListResp getOwnList(
            @Query("start") Integer start,
            @Query("num") Integer num);

    /**
     * 设置授权方式
     * 接口英文名：setAuthorizedEmbedded
     * 调用本接口可以设置半屏小程序授权方式。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("wxaapi/wxaembedded/set_authorize")
    WeChatSetAuthorizedEmbeddedResp setAuthorizedEmbedded(
            @Body WeChatSetAuthorizedEmbeddedReq req);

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

    class WeChatAddEmbeddedReq {
        /**
         * 添加的半屏小程序 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 申请理由，不超过 30 个字
         * 非必填
         */
        @JsonProperty("apply_reason")
        private String applyReason;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getApplyReason() {
            return applyReason;
        }

        public void setApplyReason(String applyReason) {
            this.applyReason = applyReason;
        }
    }

    class WeChatAddEmbeddedResp extends WeChatBaseResp {
    }

    class WeChatDeleteEmbeddedReq {
        /**
         * 已添加的半屏小程序appid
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

    class WeChatDeleteEmbeddedResp extends WeChatBaseResp {
    }

    class WeChatDeleteAuthorizedEmbeddedReq {
        /**
         * 取消授权半屏小程序 appid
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

    class WeChatDeleteAuthorizedEmbeddedResp extends WeChatBaseResp {
    }

    class WeChatGetEmbeddedListRespWxaEmbeddedList {
        /**
         * 半屏小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 添加时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 头像url
         */
        @JsonProperty("headimg")
        private String headimg;
        /**
         * 半屏小程序昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 申请理由
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 申请状态
         */
        @JsonProperty("status")
        private String status;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getHeadimg() {
            return headimg;
        }

        public void setHeadimg(String headimg) {
            this.headimg = headimg;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetEmbeddedListResp extends WeChatBaseResp {
        /**
         * 半屏小程序列表
         */
        @JsonProperty("wxa_embedded_list")
        private List<WeChatGetEmbeddedListRespWxaEmbeddedList> wxaEmbeddedList;
        /**
         * 授权方式。0表示需要管理员确认，1表示自动通过，2表示自动拒
         * 绝
         */
        @JsonProperty("embedded_flag")
        private Integer embeddedFlag;

        public List<WeChatGetEmbeddedListRespWxaEmbeddedList> getWxaEmbeddedList() {
            return wxaEmbeddedList;
        }

        public void setWxaEmbeddedList(List<WeChatGetEmbeddedListRespWxaEmbeddedList> wxaEmbeddedList) {
            this.wxaEmbeddedList = wxaEmbeddedList;
        }

        public Integer getEmbeddedFlag() {
            return embeddedFlag;
        }

        public void setEmbeddedFlag(Integer embeddedFlag) {
            this.embeddedFlag = embeddedFlag;
        }
    }

    class WeChatGetOwnListRespWxaEmbeddedList {
        /**
         * 半屏小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 添加时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 头像url
         */
        @JsonProperty("headimg")
        private String headimg;
        /**
         * 半屏小程序昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 申请理由
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 申请状态
         */
        @JsonProperty("status")
        private String status;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getHeadimg() {
            return headimg;
        }

        public void setHeadimg(String headimg) {
            this.headimg = headimg;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetOwnListResp extends WeChatBaseResp {
        /**
         * 半屏小程序列表
         */
        @JsonProperty("wxa_embedded_list")
        private List<WeChatGetOwnListRespWxaEmbeddedList> wxaEmbeddedList;
        /**
         * 授权方式。0表示需要管理员确认，1表示自动通过，2表示自动拒
         * 绝
         */
        @JsonProperty("embedded_flag")
        private Integer embeddedFlag;

        public List<WeChatGetOwnListRespWxaEmbeddedList> getWxaEmbeddedList() {
            return wxaEmbeddedList;
        }

        public void setWxaEmbeddedList(List<WeChatGetOwnListRespWxaEmbeddedList> wxaEmbeddedList) {
            this.wxaEmbeddedList = wxaEmbeddedList;
        }

        public Integer getEmbeddedFlag() {
            return embeddedFlag;
        }

        public void setEmbeddedFlag(Integer embeddedFlag) {
            this.embeddedFlag = embeddedFlag;
        }
    }

    class WeChatSetAuthorizedEmbeddedReq {
        /**
         * 半屏小程序授权方式。0表示需要管理员验证；1表示自动通过；2
         * 表示自动拒绝。
         */
        @JsonProperty("flag")
        private Integer flag;

        public Integer getFlag() {
            return flag;
        }

        public void setFlag(Integer flag) {
            this.flag = flag;
        }
    }

    class WeChatSetAuthorizedEmbeddedResp extends WeChatBaseResp {
    }
}
