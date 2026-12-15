package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 用户使用流程接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeVoucherService {

    /**
     * 查询用户的团购优惠详情
     * 接口英文名：getvoucher
     * 查询用户的团购优惠详情,单商户限频200QPS
     */
    @POST("channels/ec/voucher/get")
    WeChatGetvoucherResp getvoucher(
            @Body WeChatGetvoucherReq req);

    /**
     * 查询用户的团购优惠列表
     * 接口英文名：findvoucher
     * 查询用户的团购优惠列表。
     */
    @POST("channels/ec/voucher/get_list")
    WeChatFindvoucherResp findvoucher(
            @Body WeChatFindvoucherReq req);

    /**
     * 核销用户的团购优惠
     * 接口英文名：consumevoucher
     * 接口使用说明： 1、单商户限频200QPS。 2、请在收到系统失败时，不要换单重试，避免系统原单超时成功后，换单无法成功，导致商家侧与平台侧券状态不同。建议核销失败后，以幂等方式重试 或
     * 先反查券（调用接口14、查询用户的团购优惠详情）确认当前券状态和最新的核销单号，明确核销是否成功后再决策。 3、每张券最多可反复操作核销-撤销核销10次 核销资金说明：
     * 1、券核销成功后，到达资金结算时间点未发生撤销核销，平台将发起分账结算，从订单资金扣除平台技术服务费、达人带货佣金（如有）、团长带货服务费（如有）后，解冻剩余订单资金。分账结算批处理有额外耗时，通常在24
     * 小时内全部完成，分账结算后商家即可提现
     */
    @POST("channels/ec/voucher/consume")
    WeChatConsumevoucherResp consumevoucher(
            @Body WeChatConsumevoucherReq req);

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

    class WeChatGetvoucherReq {
        /**
         * 用户订单详情页展示的二维码，需要进行URL解码。code和encrypt
         * ed_data二者选其一
         * 非必填
         */
        @JsonProperty("encrypted_code")
        private String encryptedCode;
        /**
         * 用户的券code，查询用户的券接口返回的code。code和encrypted_
         * data二者选其一
         * 非必填
         */
        @JsonProperty("code")
        private String code;
        /**
         * 使用encrypted_code查询时，不用传sku_id
         * 非必填
         */
        @JsonProperty("sku_id")
        private String skuId;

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
    }

    class WeChatGetvoucherRespVoucher {
        /**
         * 券code，平台生成的code是数字加字母的组合，最长32位，商家自
         * 定义code不超过48位，也是数字加字母的组合
         */
        @JsonProperty("code")
        private String code;
        /**
         * 券状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 发放时间，时间戳
         */
        @JsonProperty("send_time")
        private Integer sendTime;
        /**
         * 最近更新时间，时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 核销生效时间，时间戳
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 核销结束时间，时间戳
         */
        @JsonProperty("end_time")
        private Integer endTime;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getSendTime() {
            return sendTime;
        }

        public void setSendTime(Integer sendTime) {
            this.sendTime = sendTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public Integer getStartTime() {
            return startTime;
        }

        public void setStartTime(Integer startTime) {
            this.startTime = startTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }
    }

    class WeChatGetvoucherResp extends WeChatBaseResp {
        /**
         * 用户券详情
         */
        @JsonProperty("voucher")
        private WeChatGetvoucherRespVoucher voucher;

        public WeChatGetvoucherRespVoucher getVoucher() {
            return voucher;
        }

        public void setVoucher(WeChatGetvoucherRespVoucher voucher) {
            this.voucher = voucher;
        }
    }

    class WeChatFindvoucherReq {
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 不填代表查所有券
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 页大小值限制: 1 ≤ value ≤ 50
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页上下文，第一次请求填空，后续请求值为上次请求的返回
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatFindvoucherResp extends WeChatBaseResp {
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户券列表
         */
        @JsonProperty("voucher_list")
        private List<String> voucherList;
        /**
         * 翻页上下文，第一次请求填空，后续请求值为上次请求的返回
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public List<String> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<String> voucherList) {
            this.voucherList = voucherList;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatConsumevoucherReq {
        /**
         * 核销操作幂等串，商户自定义，请保证在小店下唯一 size最长128
         * 字节
         */
        @JsonProperty("consume_request_no")
        private String consumeRequestNo;
        /**
         * 用户订单详情页跳转商家上小程序时可以从path上获取。codes +
         * sku_id组合和encrypted_codes二者选其一。对于次卡类型商品，
         * 如果传多次相同的encrypted_code，代表核销多次。核销多次/多
         * 张同时成功或同时失败，不会部分成功。array_size最大为10
         * 非必填
         */
        @JsonProperty("encrypted_codes")
        private List<String> encryptedCodes;
        /**
         * 用户的券code，用户订单详情页面的二维码扫码后获得，查询用户
         * 的团购优惠详情接口返回的code。codes+ sku_id组合和encrypted
         * _codes二者选其一。对于次卡类型商品，如果传多次相同的code，
         * 代表核销多次。核销多次/多张同时成功或同时失败，不会部分成
         * 功。array_size最大为10
         * 非必填
         */
        @JsonProperty("codes")
        private List<String> codes;
        /**
         * 如果不是使用encrypted_code核销，sku_id必传
         * 非必填
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 如果需要在C端展示券的核销门店名称，可以选填（仅作为展示）s
         * ize最长128字节
         * 非必填
         */
        @JsonProperty("consume_store_name")
        private String consumeStoreName;
        /**
         * 核销渠道。仅供商家用于标记用户核销的途径是通过小程序核销/
         * 线下识别二维码核销，平台侧无额外校验规则。
         */
        @JsonProperty("consume_channel")
        private Integer consumeChannel;
        /**
         * 核销门店id，商家自定义的门店id（仅作为商家门店标记）
         * 非必填
         */
        @JsonProperty("out_store_id")
        private String outStoreId;
        /**
         * 如果商家在预约白名单内，且商品开启了预约，则一定要先预约才
         * 能核销。
         * 非必填
         */
        @JsonProperty("reserve_no")
        private String reserveNo;

        public String getConsumeRequestNo() {
            return consumeRequestNo;
        }

        public void setConsumeRequestNo(String consumeRequestNo) {
            this.consumeRequestNo = consumeRequestNo;
        }

        public List<String> getEncryptedCodes() {
            return encryptedCodes;
        }

        public void setEncryptedCodes(List<String> encryptedCodes) {
            this.encryptedCodes = encryptedCodes;
        }

        public List<String> getCodes() {
            return codes;
        }

        public void setCodes(List<String> codes) {
            this.codes = codes;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getConsumeStoreName() {
            return consumeStoreName;
        }

        public void setConsumeStoreName(String consumeStoreName) {
            this.consumeStoreName = consumeStoreName;
        }

        public Integer getConsumeChannel() {
            return consumeChannel;
        }

        public void setConsumeChannel(Integer consumeChannel) {
            this.consumeChannel = consumeChannel;
        }

        public String getOutStoreId() {
            return outStoreId;
        }

        public void setOutStoreId(String outStoreId) {
            this.outStoreId = outStoreId;
        }

        public String getReserveNo() {
            return reserveNo;
        }

        public void setReserveNo(String reserveNo) {
            this.reserveNo = reserveNo;
        }
    }

    class WeChatConsumevoucherRespFailVoucherList {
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

    class WeChatConsumevoucherResp extends WeChatBaseResp {
        /**
         * 用户券详情
         */
        @JsonProperty("voucher_list")
        private List<String> voucherList;
        /**
         * 无法操作的券，在明确有券无法核销时返回，含无法核销原因,当A
         * PI返回10027061时返回
         */
        @JsonProperty("fail_voucher_list")
        private List<WeChatConsumevoucherRespFailVoucherList> failVoucherList;

        public List<String> getVoucherList() {
            return voucherList;
        }

        public void setVoucherList(List<String> voucherList) {
            this.voucherList = voucherList;
        }

        public List<WeChatConsumevoucherRespFailVoucherList> getFailVoucherList() {
            return failVoucherList;
        }

        public void setFailVoucherList(List<WeChatConsumevoucherRespFailVoucherList> failVoucherList) {
            this.failVoucherList = failVoucherList;
        }
    }
}
