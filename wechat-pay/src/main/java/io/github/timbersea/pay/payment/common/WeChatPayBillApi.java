package io.github.timbersea.pay.payment.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.ResponseBody;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/**
 * 微信支付 - 下载账单
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayBillApi {

    /**
     * 微信支付在每日10点后生成昨日交易账单文件，商户可通过接口获取账单下载链接。账单包含交易金额、时间及营销信息，利于订单核对、退款审查及银行到账确认。详细介绍参考：下载账单-产品介绍。 注意： -
     * 仅支付成功的订单包含在账单内。 - 账单金额单位为人民币“元”。 - 此接口仅可下载三个月内的账单。
     */
    @GET("/v3/bill/tradebill")
    ApplyTradeBillResp applyTradeBill(@Query("bill_date") String billDate, @Query("bill_type") String billType,
                                      @Query("tar_type") String tarType);

    /**
     * ## 下载接口说明
     * 微信支付按天提供商户各账户的资金流水账单文件，商户可以通过该接口获取账单文件的下载地址。账单文件详细记录了账户资金操作的相关信息，包括业务单号、收支金额及记账时间等，以便商户进行核对与确认。详细介绍参考：下载账单-产品介绍。 注意： - 资金账单中的数据反映的是商户微信账户资金变动情况； - 当日账单将在次日上午9点开始生成，建议商户在次…
     */
    @GET("/v3/bill/fundflowbill")
    ApplyFundBillResp applyFundBill(@Query("bill_date") String billDate, @Query("account_type") String accountType,
                                    @Query("tar_type") String tarType);

    /**
     * 下载账单
     * <p>
     * 使用接口返回的 download_url（动态地址）直接下载。
     */
    @GET
    ResponseBody downloadBill(@Url String downloadUrl);

    class ApplyTradeBillResp {
        /**
         * 【哈希类型】 哈希类型，固定为SHA1。
         */
        @JsonProperty("hash_type")
        private String hashType;
        /**
         * 【哈希值】 账单文件的SHA1摘要值，用于商户侧校验文件的一致性。
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【下载地址】 供下一步请求账单文件的下载地址，该地址5min内有效。参考 下载账单
         */
        @JsonProperty("download_url")
        private String downloadUrl;

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

    }

    class ApplyFundBillResp {
        /**
         * 【哈希类型】 哈希类型，固定为SHA1。
         */
        @JsonProperty("hash_type")
        private String hashType;
        /**
         * 【哈希值】账单文件的SHA1摘要值，用于商户侧校验文件的一致性。
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【下载地址】 供下一步请求账单文件的下载地址，该地址5min内有效。参考 下载账单
         */
        @JsonProperty("download_url")
        private String downloadUrl;

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

    }
}
