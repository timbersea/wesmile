package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 发票管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopSubsidyInvoiceService {

    /**
     * 获取国补订单开票信息
     * 接口英文名：query_invoicing_info
     * 1. `order_id`必须是使用了国补的订单id。 2. 该接口只能在订单确认收货之后调用。 3. 同一笔订单最多可以上传5次。 4. 返回的`goods_name`,`goods_model`,
     * `brand_name`仅作为开票信息“规格型号”的参考。
     */
    @POST("channels/ec/subsidy/query_invoicing_info")
    WeChatQueryInvoicingInfoResp queryInvoicingInfo(
            @Body WeChatQueryInvoicingInfoReq req);

    /**
     * 上传国补订单发票信息
     * 接口英文名：upload_invoice_info
     * 1. `order_id`必须是使用了国补的订单id。 2. 该接口只能在订单确认收货之后调用。 3. 同一笔订单最多可以上传5次 4. 更多要求请参考[国家补贴发票要求说明]
     * (/doc/store/shop/product/subsidy/invoice_requirements)
     */
    @POST("channels/ec/subsidy/upload_invoice_info")
    WeChatUploadInvoiceInfoResp uploadInvoiceInfo(
            @Body WeChatUploadInvoiceInfoReq req);

    /**
     * 上传国补订单发票文件
     * 接口英文名：upload_invoice_file
     * 为了防止发票文件失效导致审核失败的情况，请使用该接口上传发票文件。
     */
    @POST("channels/ec/subsidy/upload_invoice_file")
    WeChatUploadInvoiceFileResp uploadInvoiceFile(
            @Body WeChatUploadInvoiceFileReq req);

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

    class WeChatQueryInvoicingInfoReq {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatQueryInvoicingInfoRespData {
        /**
         * 发票抬头, 订单归属人姓名
         */
        @JsonProperty("name")
        private String name;
        /**
         * 发票税号, 订单归属人身份证号
         */
        @JsonProperty("tax_no")
        private String taxNo;
        /**
         * 用户实付金额
         */
        @JsonProperty("payment_amount")
        private Integer paymentAmount;
        /**
         * 国家补贴金额
         */
        @JsonProperty("subsidy_amount")
        private Integer subsidyAmount;
        /**
         * 开票总金额
         */
        @JsonProperty("invoice_total_amount")
        private Integer invoiceTotalAmount;
        /**
         * 69码
         */
        @JsonProperty("bar_code")
        private String barCode;
        /**
         * sn码
         */
        @JsonProperty("sn_code")
        private String snCode;
        /**
         * imei码
         */
        @JsonProperty("imei1")
        private String imei1;
        /**
         * imei码
         */
        @JsonProperty("imei2")
        private String imei2;
        /**
         * 微信支付单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 是否已上传发票信息
         */
        @JsonProperty("is_invoice_uploaded")
        private Boolean isInvoiceUploaded;
        /**
         * 能效/水效等级
         */
        @JsonProperty("efficiency")
        private String efficiency;
        /**
         * 商品型号，从广东银联接口获得
         */
        @JsonProperty("goods_model")
        private String goodsModel;
        /**
         * 商品名称，从广东银联接口获得
         */
        @JsonProperty("goods_name")
        private String goodsName;
        /**
         * 商品品牌，从广东银联接口获得
         */
        @JsonProperty("brand_name")
        private String brandName;
        /**
         * 购买人电话
         */
        @JsonProperty("buyer_phone")
        private String buyerPhone;
        /**
         * 商家让利金额
         */
        @JsonProperty("give_profit_amount")
        private Integer giveProfitAmount;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getTaxNo() {
            return taxNo;
        }

        public void setTaxNo(String taxNo) {
            this.taxNo = taxNo;
        }

        public Integer getPaymentAmount() {
            return paymentAmount;
        }

        public void setPaymentAmount(Integer paymentAmount) {
            this.paymentAmount = paymentAmount;
        }

        public Integer getSubsidyAmount() {
            return subsidyAmount;
        }

        public void setSubsidyAmount(Integer subsidyAmount) {
            this.subsidyAmount = subsidyAmount;
        }

        public Integer getInvoiceTotalAmount() {
            return invoiceTotalAmount;
        }

        public void setInvoiceTotalAmount(Integer invoiceTotalAmount) {
            this.invoiceTotalAmount = invoiceTotalAmount;
        }

        public String getBarCode() {
            return barCode;
        }

        public void setBarCode(String barCode) {
            this.barCode = barCode;
        }

        public String getSnCode() {
            return snCode;
        }

        public void setSnCode(String snCode) {
            this.snCode = snCode;
        }

        public String getImei1() {
            return imei1;
        }

        public void setImei1(String imei1) {
            this.imei1 = imei1;
        }

        public String getImei2() {
            return imei2;
        }

        public void setImei2(String imei2) {
            this.imei2 = imei2;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public Boolean getIsInvoiceUploaded() {
            return isInvoiceUploaded;
        }

        public void setIsInvoiceUploaded(Boolean isInvoiceUploaded) {
            this.isInvoiceUploaded = isInvoiceUploaded;
        }

        public String getEfficiency() {
            return efficiency;
        }

        public void setEfficiency(String efficiency) {
            this.efficiency = efficiency;
        }

        public String getGoodsModel() {
            return goodsModel;
        }

        public void setGoodsModel(String goodsModel) {
            this.goodsModel = goodsModel;
        }

        public String getGoodsName() {
            return goodsName;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }

        public String getBrandName() {
            return brandName;
        }

        public void setBrandName(String brandName) {
            this.brandName = brandName;
        }

        public String getBuyerPhone() {
            return buyerPhone;
        }

        public void setBuyerPhone(String buyerPhone) {
            this.buyerPhone = buyerPhone;
        }

        public Integer getGiveProfitAmount() {
            return giveProfitAmount;
        }

        public void setGiveProfitAmount(Integer giveProfitAmount) {
            this.giveProfitAmount = giveProfitAmount;
        }
    }

    class WeChatQueryInvoicingInfoResp extends WeChatBaseResp {
        /**
         * 回包信息
         */
        @JsonProperty("data")
        private WeChatQueryInvoicingInfoRespData data;

        public WeChatQueryInvoicingInfoRespData getData() {
            return data;
        }

        public void setData(WeChatQueryInvoicingInfoRespData data) {
            this.data = data;
        }
    }

    class WeChatUploadInvoiceInfoReq {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 发票代码, 发票类型为90可以选填。
         * 非必填
         */
        @JsonProperty("invoice_code")
        private String invoiceCode;
        /**
         * 发票号码
         */
        @JsonProperty("invoice_no")
        private String invoiceNo;
        /**
         * 开票时间，秒级时间戳，要求小于当前时间
         */
        @JsonProperty("invoice_date")
        private String invoiceDate;
        /**
         * media_id, 需要调用上传国补订单发票上传获得
         */
        @JsonProperty("invoice_media_id")
        private String invoiceMediaId;
        /**
         * 发票类型
         */
        @JsonProperty("invoice_type")
        private String invoiceType;
        /**
         * 发票校验码; 发票类型为10或者04时，校验码必填; 发票类型01、
         * 09、90时，校验码选填;
         * 非必填
         */
        @JsonProperty("invoice_check_code")
        private String invoiceCheckCode;
        /**
         * 税价合计, 单位(分)
         */
        @JsonProperty("invoice_total_amount")
        private Integer invoiceTotalAmount;
        /**
         * 发票税额, 单位(分)
         */
        @JsonProperty("invoice_tax_amount")
        private Integer invoiceTaxAmount;
        /**
         * 销售企业名称
         */
        @JsonProperty("sales_enterprise_name")
        private String salesEnterpriseName;
        /**
         * 销售方纳税人识别号
         */
        @JsonProperty("tax_payer")
        private String taxPayer;
        /**
         * 数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 货物或应税劳务服务名
         */
        @JsonProperty("service_name")
        private String serviceName;
        /**
         * 请参考国家补贴发票要求说明-备注事项
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 请参考国家补贴发票要求说明-规格型号
         */
        @JsonProperty("invoice_goods_model")
        private String invoiceGoodsModel;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getInvoiceCode() {
            return invoiceCode;
        }

        public void setInvoiceCode(String invoiceCode) {
            this.invoiceCode = invoiceCode;
        }

        public String getInvoiceNo() {
            return invoiceNo;
        }

        public void setInvoiceNo(String invoiceNo) {
            this.invoiceNo = invoiceNo;
        }

        public String getInvoiceDate() {
            return invoiceDate;
        }

        public void setInvoiceDate(String invoiceDate) {
            this.invoiceDate = invoiceDate;
        }

        public String getInvoiceMediaId() {
            return invoiceMediaId;
        }

        public void setInvoiceMediaId(String invoiceMediaId) {
            this.invoiceMediaId = invoiceMediaId;
        }

        public String getInvoiceType() {
            return invoiceType;
        }

        public void setInvoiceType(String invoiceType) {
            this.invoiceType = invoiceType;
        }

        public String getInvoiceCheckCode() {
            return invoiceCheckCode;
        }

        public void setInvoiceCheckCode(String invoiceCheckCode) {
            this.invoiceCheckCode = invoiceCheckCode;
        }

        public Integer getInvoiceTotalAmount() {
            return invoiceTotalAmount;
        }

        public void setInvoiceTotalAmount(Integer invoiceTotalAmount) {
            this.invoiceTotalAmount = invoiceTotalAmount;
        }

        public Integer getInvoiceTaxAmount() {
            return invoiceTaxAmount;
        }

        public void setInvoiceTaxAmount(Integer invoiceTaxAmount) {
            this.invoiceTaxAmount = invoiceTaxAmount;
        }

        public String getSalesEnterpriseName() {
            return salesEnterpriseName;
        }

        public void setSalesEnterpriseName(String salesEnterpriseName) {
            this.salesEnterpriseName = salesEnterpriseName;
        }

        public String getTaxPayer() {
            return taxPayer;
        }

        public void setTaxPayer(String taxPayer) {
            this.taxPayer = taxPayer;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public String getServiceName() {
            return serviceName;
        }

        public void setServiceName(String serviceName) {
            this.serviceName = serviceName;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getInvoiceGoodsModel() {
            return invoiceGoodsModel;
        }

        public void setInvoiceGoodsModel(String invoiceGoodsModel) {
            this.invoiceGoodsModel = invoiceGoodsModel;
        }
    }

    class WeChatUploadInvoiceInfoResp extends WeChatBaseResp {
    }

    class WeChatUploadInvoiceFileReq {
        /**
         * 文件链接，需保证公网可访问
         */
        @JsonProperty("file_link")
        private String fileLink;

        public String getFileLink() {
            return fileLink;
        }

        public void setFileLink(String fileLink) {
            this.fileLink = fileLink;
        }
    }

    class WeChatUploadInvoiceFileRespData {
        /**
         * 对应一个文件
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }
    }

    class WeChatUploadInvoiceFileResp extends WeChatBaseResp {
        /**
         * 回包信息
         */
        @JsonProperty("data")
        private WeChatUploadInvoiceFileRespData data;

        public WeChatUploadInvoiceFileRespData getData() {
            return data;
        }

        public void setData(WeChatUploadInvoiceFileRespData data) {
            this.data = data;
        }
    }
}
