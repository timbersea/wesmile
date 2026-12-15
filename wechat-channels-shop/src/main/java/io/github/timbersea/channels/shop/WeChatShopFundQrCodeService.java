package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 资金二维码接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopFundQrCodeService {

    /**
     * 获取二维码
     * 接口英文名：ecgetqrcode
     * 可通过该接口获取二维码
     */
    @POST("shop/funds/qrcode/get")
    WeChatEcgetqrcodeResp ecgetqrcode(
            @Body WeChatEcgetqrcodeReq req);

    /**
     * 查询扫码状态
     * 接口英文名：eccheckqrcode
     * 可通过该接口查询扫码状态
     */
    @POST("shop/funds/qrcode/check")
    WeChatEccheckqrcodeResp eccheckqrcode(
            @Body WeChatEccheckqrcodeReq req);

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

    class WeChatEcgetqrcodeReq {
        /**
         * 二维码ticket，可通过生成二维码接口获取
         */
        @JsonProperty("qrcode_ticket")
        private String qrcodeTicket;

        public String getQrcodeTicket() {
            return qrcodeTicket;
        }

        public void setQrcodeTicket(String qrcodeTicket) {
            this.qrcodeTicket = qrcodeTicket;
        }
    }

    class WeChatEcgetqrcodeResp extends WeChatBaseResp {
        /**
         * 二维码(base64编码二进制,需要base64解码)
         */
        @JsonProperty("qrcode_buf")
        private String qrcodeBuf;

        public String getQrcodeBuf() {
            return qrcodeBuf;
        }

        public void setQrcodeBuf(String qrcodeBuf) {
            this.qrcodeBuf = qrcodeBuf;
        }
    }

    class WeChatEccheckqrcodeReq {
        /**
         * 二维码ticket，可从商户提现接口获取
         */
        @JsonProperty("qrcode_ticket")
        private String qrcodeTicket;

        public String getQrcodeTicket() {
            return qrcodeTicket;
        }

        public void setQrcodeTicket(String qrcodeTicket) {
            this.qrcodeTicket = qrcodeTicket;
        }
    }

    class WeChatEccheckqrcodeResp extends WeChatBaseResp {
        /**
         * 扫码状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 业务返回错误码
         */
        @JsonProperty("self_check_err_code")
        private Integer selfCheckErrCode;
        /**
         * 业务返回错误信息
         */
        @JsonProperty("self_check_err_msg")
        private String selfCheckErrMsg;
        /**
         * 扫码者身份
         */
        @JsonProperty("scan_user_type")
        private Integer scanUserType;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getSelfCheckErrCode() {
            return selfCheckErrCode;
        }

        public void setSelfCheckErrCode(Integer selfCheckErrCode) {
            this.selfCheckErrCode = selfCheckErrCode;
        }

        public String getSelfCheckErrMsg() {
            return selfCheckErrMsg;
        }

        public void setSelfCheckErrMsg(String selfCheckErrMsg) {
            this.selfCheckErrMsg = selfCheckErrMsg;
        }

        public Integer getScanUserType() {
            return scanUserType;
        }

        public void setScanUserType(Integer scanUserType) {
            this.scanUserType = scanUserType;
        }
    }
}
