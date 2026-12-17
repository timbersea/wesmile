package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 商家管理库存接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeStockService {

    /**
     * 上传团购优惠code
     * 接口英文名：uploadvouchercode
     * 上传团购优惠code（仅商家预存code模式需要） 如添加团购优惠时选择code_source_type=2，需要商家先预存code，用户支付成功后平台从code库中分配。
     */
    @POST("channels/ec/voucher/codes/upload")
    WeChatUploadvouchercodeResp uploadvouchercode(
            @Body WeChatUploadvouchercodeReq req);

    /**
     * 快速更新库存
     * 接口英文名：updatestock
     * 可通过该接口快速更新微信小店商品的库存
     */
    @POST("channels/ec/product/stock/update")
    WeChatUpdatestockResp updatestock(
            @Body WeChatUpdatestockReq req);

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

    class WeChatUploadvouchercodeReq {
        /**
         * 通过本地生活api或页面创建的商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 创建的商品时返回的sku_id
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 商户上传的券code列表 一次最多200个 单个code不超过48位 code
         * 仅支持由数字和字母组成
         */
        @JsonProperty("codes")
        private List<String> codes;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public List<String> getCodes() {
            return codes;
        }

        public void setCodes(List<String> codes) {
            this.codes = codes;
        }
    }

    class WeChatUploadvouchercodeRespFailCodes {
        /**
         * 商家自定义券code，代表唯一一张券
         */
        @JsonProperty("code")
        private String code;
        /**
         * 对应券code上传失败的错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 上传失败的错误信息描述
         */
        @JsonProperty("errmsg")
        private String errmsg;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }
    }

    class WeChatUploadvouchercodeResp extends WeChatBaseResp {
        /**
         * 通过本地生活api或页面创建的商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 本次上传去重后的code总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 本次上传操作上传成功个数
         */
        @JsonProperty("success_count")
        private Integer successCount;
        /**
         * 上传成功的code列表
         */
        @JsonProperty("success_codes")
        private List<String> successCodes;
        /**
         * 本次上传操作上传失败的code数
         */
        @JsonProperty("fail_count")
        private Integer failCount;
        /**
         * 本次导入失败的code信息，请参照错误信息，修改后重试
         */
        @JsonProperty("fail_codes")
        private List<WeChatUploadvouchercodeRespFailCodes> failCodes;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public Integer getSuccessCount() {
            return successCount;
        }

        public void setSuccessCount(Integer successCount) {
            this.successCount = successCount;
        }

        public List<String> getSuccessCodes() {
            return successCodes;
        }

        public void setSuccessCodes(List<String> successCodes) {
            this.successCodes = successCodes;
        }

        public Integer getFailCount() {
            return failCount;
        }

        public void setFailCount(Integer failCount) {
            this.failCount = failCount;
        }

        public List<WeChatUploadvouchercodeRespFailCodes> getFailCodes() {
            return failCodes;
        }

        public void setFailCodes(List<WeChatUploadvouchercodeRespFailCodes> failCodes) {
            this.failCodes = failCodes;
        }
    }

    class WeChatUpdatestockReq {
        /**
         * 内部商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 内部 sku_id
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 修改类型。 1=增加，2=减少，3=设置。 建议使用 1 或 2 ，不建
         * 议使用 3 ，因为使用 3 在高并发场景可能会出现预期外表现
         */
        @JsonProperty("diff_type")
        private Integer diffType;
        /**
         * 增加、减少或者设置的库存值。
         */
        @JsonProperty("num")
        private Integer num;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getDiffType() {
            return diffType;
        }

        public void setDiffType(Integer diffType) {
            this.diffType = diffType;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }
    }

    class WeChatUpdatestockResp extends WeChatBaseResp {
    }
}
