package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 带参二维码接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatQrcodeService {

    /**
     * 生成带参数的二维码
     * 接口英文名：createQRCode
     * 创建二维码ticket，用于生成带参数的二维码 目前有2种类型的二维码： 1.
     * 临时二维码，是有过期时间的，最长可以设置为在二维码生成后的30天（即2592000秒）后过期，但能够生成较多数量。临时二维码主要用于账号绑定等不要求二维码永久保存的业务场景。 2.
     * 永久二维码，是无过期时间的，但数量较少（目前为最多10万个）。永久二维码主要用于适用于账号绑定、用户来源统计等场景。 用户扫描带场景值二维码时，可能推送以下两种事件： 1.
     * 如果用户还未关注公众号，则用户可以关注公众号，关注后微信会将带场景值关注事件推送给开发者。 2. 如果用户已经关注公众号，在用户扫描后会自动进入会话，微信也会将带场
     */
    @POST("cgi-bin/qrcode/create")
    WeChatCreateQRCodeResp createQRCode(
            @Body WeChatCreateQRCodeReq req);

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

    class WeChatCreateQRCodeReqActionInfoScene {
        /**
         * 场景值ID，临时二维码时为32位非0整型，永久二维码时最大值为1
         * 00000（目前参数只支持1--100000）
         * 非必填
         */
        @JsonProperty("scene_id")
        private Integer sceneId;
        /**
         * 场景值ID（字符串形式的ID），字符串类型，长度限制为1到64
         * 非必填
         */
        @JsonProperty("scene_str")
        private String sceneStr;

        public Integer getSceneId() {
            return sceneId;
        }

        public void setSceneId(Integer sceneId) {
            this.sceneId = sceneId;
        }

        public String getSceneStr() {
            return sceneStr;
        }

        public void setSceneStr(String sceneStr) {
            this.sceneStr = sceneStr;
        }
    }

    class WeChatCreateQRCodeReqActionInfo {
        /**
         * 场景信息
         * 非必填
         */
        @JsonProperty("scene")
        private WeChatCreateQRCodeReqActionInfoScene scene;

        public WeChatCreateQRCodeReqActionInfoScene getScene() {
            return scene;
        }

        public void setScene(WeChatCreateQRCodeReqActionInfoScene scene) {
            this.scene = scene;
        }
    }

    class WeChatCreateQRCodeReq {
        /**
         * 二维码有效时间（秒），最大2592000，仅临时二维码需要
         * 非必填
         */
        @JsonProperty("expire_seconds")
        private Integer expireSeconds;
        /**
         * 二维码类型：QR_SCENE(临时整型)/QR_STR_SCENE(临时字符串)/QR
         * _LIMIT_SCENE(永久整型)/QR_LIMIT_STR_SCENE(永久字符串)
         */
        @JsonProperty("action_name")
        private String actionName;
        /**
         * 二维码详细信息
         */
        @JsonProperty("action_info")
        private WeChatCreateQRCodeReqActionInfo actionInfo;

        public Integer getExpireSeconds() {
            return expireSeconds;
        }

        public void setExpireSeconds(Integer expireSeconds) {
            this.expireSeconds = expireSeconds;
        }

        public String getActionName() {
            return actionName;
        }

        public void setActionName(String actionName) {
            this.actionName = actionName;
        }

        public WeChatCreateQRCodeReqActionInfo getActionInfo() {
            return actionInfo;
        }

        public void setActionInfo(WeChatCreateQRCodeReqActionInfo actionInfo) {
            this.actionInfo = actionInfo;
        }
    }

    class WeChatCreateQRCodeResp extends WeChatBaseResp {
        /**
         * 获取的二维码ticket，凭借此ticket可以在有效时间内换取二维码
         * 。
         */
        @JsonProperty("ticket")
        private String ticket;
        /**
         * 该二维码有效时间，以秒为单位。 最大不超过2592000（即30天）
         * 。
         */
        @JsonProperty("expire_seconds")
        private Integer expireSeconds;
        /**
         * 二维码图片解析后的地址，开发者可根据该地址自行生成需要的二
         * 维码图片
         */
        @JsonProperty("url")
        private String url;

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }

        public Integer getExpireSeconds() {
            return expireSeconds;
        }

        public void setExpireSeconds(Integer expireSeconds) {
            this.expireSeconds = expireSeconds;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }
}
