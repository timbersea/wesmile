package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 商家撤销核销接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeRevokeService {

    /**
     * 撤销用户已核销团购优惠
     * 接口英文名：withdrawconsume
     * 撤销用户已核销团购优惠
     */
    @POST("channels/ec/voucher/revoke")
    WeChatWithdrawconsumeResp withdrawconsume(
            @Body WeChatWithdrawconsumeReq req);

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

    class WeChatWithdrawconsumeReqReovkeVouchers {
        /**
         * 券加密code，和券code二选一
         * 非必填
         */
        @JsonProperty("encrypted_code")
        private String encryptedCode;
        /**
         * 券code，和券加密code二选一
         * 非必填
         */
        @JsonProperty("code")
        private String code;
        /**
         * 商品下的skuid,填写code时必填
         * 非必填
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 已废弃
         * 非必填
         */
        @JsonProperty("cancel_count")
        private Integer cancelCount;

        public String getEncryptedCode() {
            return encryptedCode;
        }

        public void setEncryptedCode(String encryptedCode) {
            this.encryptedCode = encryptedCode;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getCancelCount() {
            return cancelCount;
        }

        public void setCancelCount(Integer cancelCount) {
            this.cancelCount = cancelCount;
        }
    }

    class WeChatWithdrawconsumeReq {
        /**
         * 撤销操作幂等串，商户自定义，请保证在小店下唯一
         */
        @JsonProperty("revoke_request_no")
        private String revokeRequestNo;
        /**
         * 待撤回核销的券列表，最多10张，需要属于同一个订单，不能为空
         * 。对于次卡类型商品，如果传多个相同的ReovkeVoucher，代表撤
         * 销多次。撤销核销多次/多张同时成功或同时失败，不会部分成功
         * 。
         */
        @JsonProperty("reovke_vouchers")
        private List<WeChatWithdrawconsumeReqReovkeVouchers> reovkeVouchers;
        /**
         * 撤销核销次卡时必须要传此字段，说明撤销的核销单号
         * 非必填
         */
        @JsonProperty("consume_request_no")
        private String consumeRequestNo;

        public String getRevokeRequestNo() {
            return revokeRequestNo;
        }

        public void setRevokeRequestNo(String revokeRequestNo) {
            this.revokeRequestNo = revokeRequestNo;
        }

        public List<WeChatWithdrawconsumeReqReovkeVouchers> getReovkeVouchers() {
            return reovkeVouchers;
        }

        public void setReovkeVouchers(List<WeChatWithdrawconsumeReqReovkeVouchers> reovkeVouchers) {
            this.reovkeVouchers = reovkeVouchers;
        }

        public String getConsumeRequestNo() {
            return consumeRequestNo;
        }

        public void setConsumeRequestNo(String consumeRequestNo) {
            this.consumeRequestNo = consumeRequestNo;
        }
    }

    class WeChatWithdrawconsumeRespFailVoucherList {
        /**
         * 操作的券code，核销时传code时或者传了有效的加密code时返回
         */
        @JsonProperty("code")
        private String code;
        /**
         * 操作的券sku_id，核销时传code时或者传了有效的加密code时返回
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 核销时传的加密code非法返回
         */
        @JsonProperty("encrypted_code")
        private String encryptedCode;
        /**
         * 操作结果
         */
        @JsonProperty("ret_code")
        private String retCode;
        /**
         * 操作结果说明
         */
        @JsonProperty("ret_msg")
        private String retMsg;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getEncryptedCode() {
            return encryptedCode;
        }

        public void setEncryptedCode(String encryptedCode) {
            this.encryptedCode = encryptedCode;
        }

        public String getRetCode() {
            return retCode;
        }

        public void setRetCode(String retCode) {
            this.retCode = retCode;
        }

        public String getRetMsg() {
            return retMsg;
        }

        public void setRetMsg(String retMsg) {
            this.retMsg = retMsg;
        }
    }

    class WeChatWithdrawconsumeResp extends WeChatBaseResp {
        /**
         * 用户券详情
         */
        @JsonProperty("voucher_list")
        private List<String> voucherList;
        /**
         * 无法操作的券，在明确有券无法核销时返回，含无法核销原因
         */
        @JsonProperty("fail_voucher_list")
        private List<WeChatWithdrawconsumeRespFailVoucherList> failVoucherList;

        public List<String> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<String> voucherList) {
            this.voucherList = voucherList;
        }

        public List<WeChatWithdrawconsumeRespFailVoucherList> getFailVoucherList() {
            return failVoucherList;
        }

        public void setFailVoucherList(List<WeChatWithdrawconsumeRespFailVoucherList> failVoucherList) {
            this.failVoucherList = failVoucherList;
        }
    }
}
