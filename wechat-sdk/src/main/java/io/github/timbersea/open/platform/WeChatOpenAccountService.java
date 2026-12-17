package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 开放平台账号管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatOpenAccountService {

    /**
     * 绑定开放平台账号
     * 接口英文名：bindOpenAccount
     * 该 API 用于将一个尚未绑定开放平台账号的公众号或小程序绑定至指定开放平台账号上
     */
    @POST("cgi-bin/open/bind")
    WeChatBindOpenAccountResp bindOpenAccount(
            @Body WeChatBindOpenAccountReq req);

    /**
     * 解除绑定开放平台账号
     * 接口英文名：unbindOpenAccount
     * 该 API 用于将一个公众号或小程序与指定开放平台账号解绑。开发者须确认所指定账号与当前该公众号或小程序所绑定的开放平台账号一致。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/open/unbind")
    WeChatUnbindOpenAccountResp unbindOpenAccount(
            @Body WeChatUnbindOpenAccountReq req);

    /**
     * 获取开放平台账号
     * 接口英文名：getOpenAccount
     * 该 API 用于获取公众号或小程序所绑定的开放平台账号。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/open/get")
    WeChatGetOpenAccountResp getOpenAccount(
            @Body WeChatGetOpenAccountReq req);

    /**
     * 创建开放平台账号
     * 接口英文名：createOpenAccount
     * 该 API 用于创建一个开放平台账号，并将一个尚未绑定开放平台账号的公众号/小程序绑定至该开放平台账号上
     */
    @POST("cgi-bin/open/create")
    WeChatCreateOpenAccountResp createOpenAccount(
            @Body WeChatCreateOpenAccountReq req);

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

    class WeChatBindOpenAccountReq {
        /**
         * 开放平台账号 appid，由创建开发平台账号接口返回
         */
        @JsonProperty("open_appid")
        private String openAppid;
        /**
         * 非必填，如果不填则取生成authorizer_access_token的授权公众
         * 号或小程序的 appid。如果填，则需要填与生成authorizer_acces
         * s_token的授权公众号或小程序的 appid一致的appid，否则会出现
         * 40013报错。
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;

        public String getOpenAppid() {
            return openAppid;
        }

        public void setOpenAppid(String openAppid) {
            this.openAppid = openAppid;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatBindOpenAccountResp extends WeChatBaseResp {
    }

    class WeChatUnbindOpenAccountReq {
        /**
         * 开放平台账号 appid，由创建开发平台账号接口返回
         */
        @JsonProperty("open_appid")
        private String openAppid;
        /**
         * 非必填，如果不填则取生成authorizer_access_token的授权公众
         * 号或小程序的 appid。如果填，则需要填与生成authorizer_acces
         * s_token的授权公众号或小程序的 appid一致的appid，否则会出现
         * 40013报错。
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;

        public String getOpenAppid() {
            return openAppid;
        }

        public void setOpenAppid(String openAppid) {
            this.openAppid = openAppid;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatUnbindOpenAccountResp extends WeChatBaseResp {
    }

    class WeChatGetOpenAccountReq {
        /**
         * 非必填，如果不填则取生成authorizer_access_token的授权公众
         * 号或小程序的 appid。如果填，则需要填与生成authorizer_acces
         * s_token的授权公众号或小程序的 appid一致的appid，否则会出现
         * 40013报错。
         * 非必填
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

    class WeChatGetOpenAccountResp extends WeChatBaseResp {
        /**
         * 公众号或小程序所绑定的开放平台账号的 appid
         */
        @JsonProperty("open_appid")
        private String openAppid;

        public String getOpenAppid() {
            return openAppid;
        }

        public void setOpenAppid(String openAppid) {
            this.openAppid = openAppid;
        }
    }

    class WeChatCreateOpenAccountReq {
        /**
         * 非必填，如果不填则取生成authorizer_access_token的授权公众
         * 号或小程序的 appid。如果填，则需要填与生成authorizer_acces
         * s_token的授权公众号或小程序的 appid一致的appid，否则会出现
         * 40013报错。
         * 非必填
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

    class WeChatCreateOpenAccountResp extends WeChatBaseResp {
        /**
         * 所创建的开放平台账号的 appid
         */
        @JsonProperty("open_appid")
        private String openAppid;

        public String getOpenAppid() {
            return openAppid;
        }

        public void setOpenAppid(String openAppid) {
            this.openAppid = openAppid;
        }
    }
}
