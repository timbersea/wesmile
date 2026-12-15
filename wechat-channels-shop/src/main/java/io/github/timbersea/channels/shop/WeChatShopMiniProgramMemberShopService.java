package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 小店相关接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMiniProgramMemberShopService {

    /**
     * 小店获取关联小程序信息
     * 接口英文名：v3_getwxainfo
     * 通过该接口可获取关联的小程序信息。 原有的接口「设置关联小程序信息」和「删除关联小程序信息」已经停用，改为小店电脑管理端操作。详见 [小程序会员开发指南]
     * (/doc/store/shop/guide/marketing/miniprogram_vip) 中的「测试上线流程」部分 **注意**：小店 API 请使用小店身份，即小店的 access_token 调用
     */
    @POST("channels/ec/vip/v3/wxa/info/get")
    WeChatV3GetwxainfoResp v3Getwxainfo();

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

    class WeChatV3GetwxainfoRespInfoPaths {
        /**
         * 小程序会员注册页面路径
         */
        @JsonProperty("register_path")
        private String registerPath;
        /**
         * 小程序会员权益页面路径
         */
        @JsonProperty("rights_path")
        private String rightsPath;

        public String getRegisterPath() {
            return registerPath;
        }

        public void setRegisterPath(String registerPath) {
            this.registerPath = registerPath;
        }

        public String getRightsPath() {
            return rightsPath;
        }

        public void setRightsPath(String rightsPath) {
            this.rightsPath = rightsPath;
        }
    }

    class WeChatV3GetwxainfoRespInfoDisplayInfo {
        /**
         * 下单页权益展示开关，1 为开，2 为关
         */
        @JsonProperty("order_page_display")
        private Integer orderPageDisplay;

        public Integer getOrderPageDisplay() {
            return orderPageDisplay;
        }

        public void setOrderPageDisplay(Integer orderPageDisplay) {
            this.orderPageDisplay = orderPageDisplay;
        }
    }

    class WeChatV3GetwxainfoRespInfo {
        /**
         * 小程序会员信息
         */
        @JsonProperty("paths")
        private WeChatV3GetwxainfoRespInfoPaths paths;
        /**
         * 小程序测试白名单用户 openid 列表
         */
        @JsonProperty("whitelist_openids")
        private List<String> whitelistOpenids;
        /**
         * 下单页权益
         */
        @JsonProperty("display_info")
        private WeChatV3GetwxainfoRespInfoDisplayInfo displayInfo;

        public WeChatV3GetwxainfoRespInfoPaths getPaths() {
            return paths;
        }

        public void setPaths(WeChatV3GetwxainfoRespInfoPaths paths) {
            this.paths = paths;
        }

        public List<String> getWhitelistOpenids() {
            return whitelistOpenids;
        }

        public void setWhitelistOpenids(List<String> whitelistOpenids) {
            this.whitelistOpenids = whitelistOpenids;
        }

        public WeChatV3GetwxainfoRespInfoDisplayInfo getDisplayInfo() {
            return displayInfo;
        }

        public void setDisplayInfo(WeChatV3GetwxainfoRespInfoDisplayInfo displayInfo) {
            this.displayInfo = displayInfo;
        }
    }

    class WeChatV3GetwxainfoResp extends WeChatBaseResp {
        /**
         * 关联的小程序 appid
         */
        @JsonProperty("wxa_appid")
        private String wxaAppid;
        /**
         * 关联小程序信息
         */
        @JsonProperty("info")
        private WeChatV3GetwxainfoRespInfo info;
        /**
         * 状态，1:上线,2:未上线,3:上线前测试状态 说明：状态为 2、3
         * 时，只有白名单用户可以在小店看到会员入口。
         */
        @JsonProperty("state")
        private Integer state;

        public String getWxaAppid() {
            return wxaAppid;
        }

        public void setWxaAppid(String wxaAppid) {
            this.wxaAppid = wxaAppid;
        }

        public WeChatV3GetwxainfoRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatV3GetwxainfoRespInfo info) {
            this.info = info;
        }

        public Integer getState() {
            return state;
        }

        public void setState(Integer state) {
            this.state = state;
        }
    }
}
