package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 结算分成比例接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsShareRatioService {

    /**
     * 设置默认分账比例
     * 接口英文名：SetShareRatio
     * 关于小程序流量主代运营的详细介绍以及使用步骤、常见问题等请查看[小程序流量主代运营介绍](/doc/oplatform/Third-party_Platforms/2
     * .0/product/COMPONENT_OPERATOR_AMS/component_ams.md)，本文为小程序流量主代运营功能的接口文档。 该 API
     * 用于服务商设定与全部小程序广告收入分账的比例。使用过程中如遇到问题，可在[开放平台服务商专区交流专区 | 微信开放社区](<a href="https://developers.weixin.qq.com/community/minihome/mixflow/13556986872674385">https://developers.weixin.qq.com/community/minihome/mixflow/13556986872674385</a>
     */
    @POST("wxa/setdefaultamsinfo")
    WeChatSetShareRatioResp setShareRatio(
            @Body WeChatSetShareRatioReq req);

    /**
     * 查询分账比例
     * 接口英文名：GetShareRatio
     * 该 API 用于查询服务商与小程序广告收入分账的比例。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/getdefaultamsinfo")
    WeChatGetShareRatioResp getShareRatio(
            @Body WeChatGetShareRatioReq req);

    /**
     * 设置自定义分账比例
     * 接口英文名：SetCustomShareRatio
     * 该 API 用于服务商针对单个小程序设置个性化的广告收入分账的比例。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/setdefaultamsinfo")
    WeChatSetCustomShareRatioResp setCustomShareRatio(
            @Body WeChatSetCustomShareRatioReq req);

    /**
     * 查询自定义分账比例
     * 接口英文名：GetCustomShareRatio
     * 该 API 用于查询服务商针对单个小程序设置的个性化广告收入分账比例。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/getdefaultamsinfo")
    WeChatGetCustomShareRatioResp getCustomShareRatio(
            @Body WeChatGetCustomShareRatioReq req);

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

    class WeChatSetShareRatioReq {
        /**
         * 服务商默认分账比例。如share_ratio为40，则代表服务商获得收
         * 益的40%，小程序商家获得收益的60%
         */
        @JsonProperty("share_ratio")
        private Integer shareRatio;

        public Integer getShareRatio() {
            return shareRatio;
        }

        public void setShareRatio(Integer shareRatio) {
            this.shareRatio = shareRatio;
        }
    }

    class WeChatSetShareRatioResp extends WeChatBaseResp {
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

    class WeChatGetShareRatioReq {
        /**
         * 查询该APPID生效的分账比例。1、如果为服务商的APPID，则返回
         * 的是服务商此时生效的默认分账比例；2、如果为小程序的APPID，
         * 则返回的是小程序此时生效的分账比例，且分账比例为服务商分账
         * 比例，即服务商在该小程序的广告收益中的占比。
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

    class WeChatGetShareRatioResp extends WeChatBaseResp {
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
         * 服务商的分成比例
         */
        @JsonProperty("share_ratio")
        private Integer shareRatio;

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

        public Integer getShareRatio() {
            return shareRatio;
        }

        public void setShareRatio(Integer shareRatio) {
            this.shareRatio = shareRatio;
        }
    }

    class WeChatSetCustomShareRatioReq {
        /**
         * 服务商自定义分账比例。签约时，默认优先使用自定义分账比例，
         * 若不存在，则使用默认分账比例。如share_ratio为40，则代表服
         * 务商获得收益的40%，小程序商家获得收益的60%
         */
        @JsonProperty("share_ratio")
        private Integer shareRatio;
        /**
         * 针对该小程序APPID设置自定义分账比例。
         */
        @JsonProperty("appid")
        private String appid;

        public Integer getShareRatio() {
            return shareRatio;
        }

        public void setShareRatio(Integer shareRatio) {
            this.shareRatio = shareRatio;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatSetCustomShareRatioResp extends WeChatBaseResp {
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

    class WeChatGetCustomShareRatioReq {
        /**
         * 查询用于该APPID签约时所使用的自定义分账比例。默认优先使用
         * 自定义分账比例，若不存在，则使用默认分账比例。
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

    class WeChatGetCustomShareRatioResp extends WeChatBaseResp {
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
         * 服务商的分账比例
         */
        @JsonProperty("share_ratio")
        private Integer shareRatio;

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

        public Integer getShareRatio() {
            return shareRatio;
        }

        public void setShareRatio(Integer shareRatio) {
            this.shareRatio = shareRatio;
        }
    }
}
