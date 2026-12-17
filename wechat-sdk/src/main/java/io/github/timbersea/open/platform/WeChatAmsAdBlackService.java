package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 广告屏蔽接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsAdBlackService {

    /**
     * 获取屏蔽的广告主
     * 接口英文名：GetBlackList
     * 该 API 用于查询当前小程序广告屏蔽的广告主。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetBlackListResp getBlackList();

    /**
     * 设置屏蔽的广告主
     * 接口英文名：SetBlackList
     * 该 API 用于设置小程序广告屏蔽的广告主。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatSetBlackListResp setBlackList(
            @Body WeChatSetBlackListReq req);

    /**
     * 获取行业屏蔽信息
     * 接口英文名：GetAmsCategoryBlackList
     * 该 API 用于查询小程序广告行业屏蔽信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAmsCategoryBlackListResp getAmsCategoryBlackList();

    /**
     * 设置行业屏蔽信息
     * 接口英文名：SetAmsCategoryBlackList
     * 该 API 用于设置小程序广告行业屏蔽信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatSetAmsCategoryBlackListResp setAmsCategoryBlackList(
            @Body WeChatSetAmsCategoryBlackListReq req);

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

    class WeChatGetBlackListRespBlacklistBizItem {
        /**
         * 屏蔽公众号微信号
         */
        @JsonProperty("id")
        private String id;
        /**
         * 屏蔽公众号名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 屏蔽公众号头像URL
         */
        @JsonProperty("url")
        private String url;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetBlackListRespBlacklistBiz {
        /**
         * item
         */
        @JsonProperty("item")
        private List<WeChatGetBlackListRespBlacklistBizItem> item;

        public List<WeChatGetBlackListRespBlacklistBizItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetBlackListRespBlacklistBizItem> item) {
            this.item = item;
        }
    }

    class WeChatGetBlackListRespBlacklistWeappItem {
        /**
         * 屏蔽小程序/小游戏原始ID
         */
        @JsonProperty("id")
        private String id;
        /**
         * 屏蔽小程序/小游戏名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 屏蔽小程序/小游戏头像URL
         */
        @JsonProperty("url")
        private String url;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetBlackListRespBlacklistWeapp {
        /**
         * item
         */
        @JsonProperty("item")
        private List<WeChatGetBlackListRespBlacklistWeappItem> item;

        public List<WeChatGetBlackListRespBlacklistWeappItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetBlackListRespBlacklistWeappItem> item) {
            this.item = item;
        }
    }

    class WeChatGetBlackListRespBlacklistIosItem {
        /**
         * 屏蔽IOS应用的APPID
         */
        @JsonProperty("id")
        private String id;
        /**
         * 屏蔽IOS应用名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 屏蔽IOS应用标识图片
         */
        @JsonProperty("url")
        private String url;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetBlackListRespBlacklistIos {
        /**
         * item
         */
        @JsonProperty("item")
        private List<WeChatGetBlackListRespBlacklistIosItem> item;

        public List<WeChatGetBlackListRespBlacklistIosItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetBlackListRespBlacklistIosItem> item) {
            this.item = item;
        }
    }

    class WeChatGetBlackListRespBlacklistAndroidItem {
        /**
         * 屏蔽安卓应用的应用宝包名
         */
        @JsonProperty("id")
        private String id;
        /**
         * 屏蔽安卓应用的名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 屏蔽安卓应用标识图片
         */
        @JsonProperty("url")
        private String url;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetBlackListRespBlacklistAndroid {
        /**
         * item
         */
        @JsonProperty("item")
        private List<WeChatGetBlackListRespBlacklistAndroidItem> item;

        public List<WeChatGetBlackListRespBlacklistAndroidItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatGetBlackListRespBlacklistAndroidItem> item) {
            this.item = item;
        }
    }

    class WeChatGetBlackListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 返回错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * blacklist_biz
         */
        @JsonProperty("blacklist_biz")
        private List<WeChatGetBlackListRespBlacklistBiz> blacklistBiz;
        /**
         * blacklist_weapp
         */
        @JsonProperty("blacklist_weapp")
        private List<WeChatGetBlackListRespBlacklistWeapp> blacklistWeapp;
        /**
         * blacklist_ios
         */
        @JsonProperty("blacklist_ios")
        private List<WeChatGetBlackListRespBlacklistIos> blacklistIos;
        /**
         * blacklist_android
         */
        @JsonProperty("blacklist_android")
        private List<WeChatGetBlackListRespBlacklistAndroid> blacklistAndroid;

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

        public List<WeChatGetBlackListRespBlacklistBiz> getBlacklistBiz() {
            return blacklistBiz;
        }

        public void setBlacklistBiz(List<WeChatGetBlackListRespBlacklistBiz> blacklistBiz) {
            this.blacklistBiz = blacklistBiz;
        }

        public List<WeChatGetBlackListRespBlacklistWeapp> getBlacklistWeapp() {
            return blacklistWeapp;
        }

        public void setBlacklistWeapp(List<WeChatGetBlackListRespBlacklistWeapp> blacklistWeapp) {
            this.blacklistWeapp = blacklistWeapp;
        }

        public List<WeChatGetBlackListRespBlacklistIos> getBlacklistIos() {
            return blacklistIos;
        }

        public void setBlacklistIos(List<WeChatGetBlackListRespBlacklistIos> blacklistIos) {
            this.blacklistIos = blacklistIos;
        }

        public List<WeChatGetBlackListRespBlacklistAndroid> getBlacklistAndroid() {
            return blacklistAndroid;
        }

        public void setBlacklistAndroid(List<WeChatGetBlackListRespBlacklistAndroid> blacklistAndroid) {
            this.blacklistAndroid = blacklistAndroid;
        }
    }

    class WeChatSetBlackListReq {
        /**
         * 1：设置屏蔽 2：删除屏蔽
         */
        @JsonProperty("op")
        private Integer op;
        /**
         * 为json序列化格式，包含屏蔽类型type及标识ID。其中，type枚举
         * 值：1：公众号，id代表公众号微信号 2：IOS应用，id代表IOS应
         * 用APPID 3：安卓应用，id代表安卓应用的应用宝包名 4：小程序/
         * 小游戏，id代表原始ID。 注：屏蔽数量有上限，超过将超时报错
         * 。公众号，最多可屏蔽20个，iOS应用，最多可屏蔽10个，安卓应
         * 用，最多可屏蔽10个，小程序/小游戏，最多可屏蔽20个
         */
        @JsonProperty("list")
        private String list;

        public Integer getOp() {
            return op;
        }

        public void setOp(Integer op) {
            this.op = op;
        }

        public String getList() {
            return list;
        }

        public void setList(String list) {
            this.list = list;
        }
    }

    class WeChatSetBlackListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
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

    class WeChatGetAmsCategoryBlackListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 屏蔽的行业类别
         */
        @JsonProperty("ams_category")
        private String amsCategory;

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

        public String getAmsCategory() {
            return amsCategory;
        }

        public void setAmsCategory(String amsCategory) {
            this.amsCategory = amsCategory;
        }
    }

    class WeChatSetAmsCategoryBlackListReq {
        /**
         * 屏蔽的行业类别。
         */
        @JsonProperty("ams_category")
        private String amsCategory;

        public String getAmsCategory() {
            return amsCategory;
        }

        public void setAmsCategory(String amsCategory) {
            this.amsCategory = amsCategory;
        }
    }

    class WeChatSetAmsCategoryBlackListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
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
}
