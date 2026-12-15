package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 小程序相关接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMiniProgramMemberMpService {

    /**
     * 新增小程序会员信息
     * 接口英文名：v3_wxa_adduserinfo
     * 用户在操作关联入会时，通过该接口可设置小程序的会员信息。 **注意**：小程序 API 请使用小程序身份，即小程序的 access_token 调用
     */
    @POST("wxa/vip/user/info/add")
    WeChatV3WxaAdduserinfoResp v3WxaAdduserinfo(
            @Body WeChatV3WxaAdduserinfoReq req);

    /**
     * 更新小程序会员信息
     * 接口英文名：v3_wxa_updateuserinfo
     * 该接口用于用户已经关联小店会员后，后续会员信息更新时的同步，比如会员等级从 1 级到 2 级。商家调接口后，小店侧会同步展示最新会员信息。 **注意**：小程序 API 请使用小程序身份，即小程序的
     * access_token 调用
     */
    @POST("wxa/vip/user/info/update")
    WeChatV3WxaUpdateuserinfoResp v3WxaUpdateuserinfo(
            @Body WeChatV3WxaUpdateuserinfoReq req);

    /**
     * 获取小程序会员信息
     * 接口英文名：v3_wxa_getuserinfo
     * 通过该接口可获取小程序的会员信息。 **注意**：小程序 API 请使用小程序身份，即小程序的 access_token 调用
     */
    @POST("wxa/vip/user/info/get")
    WeChatV3WxaGetuserinfoResp v3WxaGetuserinfo(
            @Body WeChatV3WxaGetuserinfoReq req);

    /**
     * 获取小程序会员列表
     * 接口英文名：v3_wxa_getuserlist
     * 通过该接口可获取小程序的会员列表。 **注意**：小程序 API 请使用小程序身份，即小程序的 access_token 调用
     */
    @POST("wxa/vip/user/list/get")
    WeChatV3WxaGetuserlistResp v3WxaGetuserlist(
            @Body WeChatV3WxaGetuserlistReq req);

    /**
     * 删除小程序会员信息
     * 接口英文名：v3_wxa_deluserinfo
     * 通过该接口可删除小程序在关联小店的会员信息。 **注意**：小程序 API 请使用小程序身份，即小程序的 access_token 调用
     */
    @POST("wxa/vip/user/info/delete")
    WeChatV3WxaDeluserinfoResp v3WxaDeluserinfo(
            @Body WeChatV3WxaDeluserinfoReq req);

    /**
     * 获取小程序已关联小店列表
     * 接口英文名：v3_wxa_getshoplist
     * 通过该接口可获取小程序已经关联的小店列表。 **注意**：小程序 API 请使用小程序身份，即小程序的 access_token 调用
     */
    @POST("wxa/vip/shop/list/get")
    WeChatV3WxaGetshoplistResp v3WxaGetshoplist();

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

    class WeChatV3WxaAdduserinfoReqInfo {
        /**
         * 小程序定义的用户会员身份
         */
        @JsonProperty("identity")
        private String identity;
        /**
         * 小程序定义的用户会员 id
         * 非必填
         */
        @JsonProperty("outer_userid")
        private String outerUserid;

        public String getIdentity() {
            return identity;
        }

        public void setIdentity(String identity) {
            this.identity = identity;
        }

        public String getOuterUserid() {
            return outerUserid;
        }

        public void setOuterUserid(String outerUserid) {
            this.outerUserid = outerUserid;
        }
    }

    class WeChatV3WxaAdduserinfoReq {
        /**
         * 用户操作的会话 id，由小店传递给小程序，有效期 10 分钟
         */
        @JsonProperty("session_id")
        private String sessionId;
        /**
         * 小程序用户 openid
         */
        @JsonProperty("wxa_openid")
        private String wxaOpenid;
        /**
         * 小程序会员信息
         */
        @JsonProperty("info")
        private WeChatV3WxaAdduserinfoReqInfo info;

        public String getSessionId() {
            return sessionId;
        }

        public void setSessionId(String sessionId) {
            this.sessionId = sessionId;
        }

        public String getWxaOpenid() {
            return wxaOpenid;
        }

        public void setWxaOpenid(String wxaOpenid) {
            this.wxaOpenid = wxaOpenid;
        }

        public WeChatV3WxaAdduserinfoReqInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatV3WxaAdduserinfoReqInfo info) {
            this.info = info;
        }
    }

    class WeChatV3WxaAdduserinfoResp extends WeChatBaseResp {
    }

    class WeChatV3WxaUpdateuserinfoReqInfo {
        /**
         * 小程序定义的用户会员身份
         */
        @JsonProperty("identity")
        private String identity;
        /**
         * 小程序定义的用户会员 id
         * 非必填
         */
        @JsonProperty("outer_userid")
        private String outerUserid;

        public String getIdentity() {
            return identity;
        }

        public void setIdentity(String identity) {
            this.identity = identity;
        }

        public String getOuterUserid() {
            return outerUserid;
        }

        public void setOuterUserid(String outerUserid) {
            this.outerUserid = outerUserid;
        }
    }

    class WeChatV3WxaUpdateuserinfoReq {
        /**
         * 小程序用户 openid
         */
        @JsonProperty("wxa_openid")
        private String wxaOpenid;
        /**
         * 小程序会员信息
         */
        @JsonProperty("info")
        private WeChatV3WxaUpdateuserinfoReqInfo info;

        public String getWxaOpenid() {
            return wxaOpenid;
        }

        public void setWxaOpenid(String wxaOpenid) {
            this.wxaOpenid = wxaOpenid;
        }

        public WeChatV3WxaUpdateuserinfoReqInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatV3WxaUpdateuserinfoReqInfo info) {
            this.info = info;
        }
    }

    class WeChatV3WxaUpdateuserinfoResp extends WeChatBaseResp {
    }

    class WeChatV3WxaGetuserinfoReq {
        /**
         * 小程序用户 openid
         */
        @JsonProperty("wxa_openid")
        private String wxaOpenid;

        public String getWxaOpenid() {
            return wxaOpenid;
        }

        public void setWxaOpenid(String wxaOpenid) {
            this.wxaOpenid = wxaOpenid;
        }
    }

    class WeChatV3WxaGetuserinfoRespInfo {
        /**
         * 小程序定义的用户会员身份
         */
        @JsonProperty("identity")
        private String identity;
        /**
         * 小程序定义的用户会员 id
         */
        @JsonProperty("outer_userid")
        private String outerUserid;
        /**
         * 用户当前已关联的小店列表
         */
        @JsonProperty("related_shop_appid")
        private List<String> relatedShopAppid;

        public String getIdentity() {
            return identity;
        }

        public void setIdentity(String identity) {
            this.identity = identity;
        }

        public String getOuterUserid() {
            return outerUserid;
        }

        public void setOuterUserid(String outerUserid) {
            this.outerUserid = outerUserid;
        }

        public List<String> getRelatedShopAppid() {
            return relatedShopAppid;
        }

        public void setRelatedShopAppid(List<String> relatedShopAppid) {
            this.relatedShopAppid = relatedShopAppid;
        }
    }

    class WeChatV3WxaGetuserinfoResp extends WeChatBaseResp {
        /**
         * 小程序会员信息
         */
        @JsonProperty("info")
        private WeChatV3WxaGetuserinfoRespInfo info;

        public WeChatV3WxaGetuserinfoRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatV3WxaGetuserinfoRespInfo info) {
            this.info = info;
        }
    }

    class WeChatV3WxaGetuserlistReq {
        /**
         * 偏移量
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 本次读取数量
         */
        @JsonProperty("limit")
        private Integer limit;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }
    }

    class WeChatV3WxaGetuserlistRespList {
        /**
         * 小程序定义的用户会员身份
         */
        @JsonProperty("identity")
        private String identity;
        /**
         * 小程序定义的用户会员 id
         */
        @JsonProperty("outer_userid")
        private String outerUserid;
        /**
         * 小程序用户 openid
         */
        @JsonProperty("wxa_openid")
        private String wxaOpenid;
        /**
         * 用户已绑定的小店 appid 列表
         */
        @JsonProperty("related_shop_appid")
        private List<String> relatedShopAppid;

        public String getIdentity() {
            return identity;
        }

        public void setIdentity(String identity) {
            this.identity = identity;
        }

        public String getOuterUserid() {
            return outerUserid;
        }

        public void setOuterUserid(String outerUserid) {
            this.outerUserid = outerUserid;
        }

        public String getWxaOpenid() {
            return wxaOpenid;
        }

        public void setWxaOpenid(String wxaOpenid) {
            this.wxaOpenid = wxaOpenid;
        }

        public List<String> getRelatedShopAppid() {
            return relatedShopAppid;
        }

        public void setRelatedShopAppid(List<String> relatedShopAppid) {
            this.relatedShopAppid = relatedShopAppid;
        }
    }

    class WeChatV3WxaGetuserlistResp extends WeChatBaseResp {
        /**
         * 小程序会员列表
         */
        @JsonProperty("list")
        private List<WeChatV3WxaGetuserlistRespList> list;

        public List<WeChatV3WxaGetuserlistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatV3WxaGetuserlistRespList> list) {
            this.list = list;
        }
    }

    class WeChatV3WxaDeluserinfoReq {
        /**
         * 小程序用户 openid
         */
        @JsonProperty("wxa_openid")
        private String wxaOpenid;

        public String getWxaOpenid() {
            return wxaOpenid;
        }

        public void setWxaOpenid(String wxaOpenid) {
            this.wxaOpenid = wxaOpenid;
        }
    }

    class WeChatV3WxaDeluserinfoResp extends WeChatBaseResp {
    }

    class WeChatV3WxaGetshoplistRespList {
        /**
         * 小店 appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }
    }

    class WeChatV3WxaGetshoplistResp extends WeChatBaseResp {
        /**
         * 已关联小店列表
         */
        @JsonProperty("list")
        private List<WeChatV3WxaGetshoplistRespList> list;

        public List<WeChatV3WxaGetshoplistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatV3WxaGetshoplistRespList> list) {
            this.list = list;
        }
    }
}
