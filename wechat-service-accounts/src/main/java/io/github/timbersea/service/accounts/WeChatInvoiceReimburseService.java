package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 发票报销接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatInvoiceReimburseService {

    /**
     * 查询报销发票信息
     * 接口英文名：invoicebxgetinvoice
     * 报销方在上一步获得用户选择提交的电子发票标识参数后，可以通过该接口查询电子发票的结构化信息，并获取发票PDF文件。
     */
    @POST("card/invoice/reimburse/getinvoiceinfo")
    WeChatInvoicebxgetinvoiceResp invoicebxgetinvoice();

    /**
     * 更新报销发票状态
     * 接口英文名：invoicebxupdatainvoicestatus
     * 报销企业和报销服务商可以通过该接口对某一张发票进行锁定、解锁和报销操作。各操作的业务含义及在用户端的表现如下：
     * 锁定：电子发票进入了企业的报销流程时应该执行锁定操作，执行锁定操作后的电子发票仍然会存在于用户卡包内，但无法重复提交报销。
     * 解锁：当电子发票由于各种原因，无法完成报销流程时，应执行解锁操作。执行锁定操作后的电子发票将恢复可以被提交的状态。
     * 报销：当电子发票报销完成后，应该使用本接口执行报销操作。执行报销操作后的电子发票将从用户的卡包中移除，用户可以在卡包的消息中查看到电子发票的核销信息。注意，报销为不可逆操作，请开发者慎重调用。
     */
    @POST("card/invoice/reimburse/updateinvoicestatus")
    WeChatInvoicebxupdatainvoicestatusResp invoicebxupdatainvoicestatus();

    /**
     * 批量更新报销发票状态
     * 接口英文名：invoicereimburseupdatestatusbatch
     * 发票平台可以通过该接口对某一张发票进行锁定、解锁和报销操作，注意，报销状态为不可逆状态，请开发者慎重调用。 注意： 1 报销方须保证在报销、锁定、解锁后及时将状态同步至微信侧，保证用户发票可以正常使用 2
     * 批量更新发票状态接口为事务性操作，如果其中一张发票更新失败，列表中的其它发票状态更新也会无法执行，恢复到接口调用前的状态
     */
    @POST("card/invoice/reimburse/updatestatusbatch")
    WeChatInvoicereimburseupdatestatusbatchResp invoicereimburseupdatestatusbatch(
            @Body WeChatInvoicereimburseupdatestatusbatchReq req);

    /**
     * 批量获取报销发票信息
     * 接口英文名：invoicereimbursegetinvoicebatch
     * 通过该接口批量查询电子发票的结构化信息，并获取发票PDF文件。
     */
    @POST("card/invoice/reimburse/getinvoicebatch")
    WeChatInvoicereimbursegetinvoicebatchResp invoicereimbursegetinvoicebatch(
            @Body WeChatInvoicereimbursegetinvoicebatchReq req);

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

    class WeChatInvoicebxgetinvoiceRespUserInfoInfo {
        /**
         * 项目的名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 项目的数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 项目的单位，如个
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 项目的单价
         */
        @JsonProperty("price")
        private Integer price;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }
    }

    class WeChatInvoicebxgetinvoiceRespUserInfo {
        /**
         * 发票的金额，以分为单位
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 发票的抬头
         */
        @JsonProperty("title")
        private String title;
        /**
         * 发票的开票时间，为10位时间戳（utc+8）
         */
        @JsonProperty("billing_time")
        private Integer billingTime;
        /**
         * 发票的发票号码；数电发票传20位发票号码
         */
        @JsonProperty("billing_no")
        private String billingNo;
        /**
         * 发票的发票代码；数电发票发票代码为空
         */
        @JsonProperty("billing_code")
        private String billingCode;
        /**
         * 商品详情结构
         */
        @JsonProperty("info")
        private List<WeChatInvoicebxgetinvoiceRespUserInfoInfo> info;
        /**
         * 不含税金额，以分为单位
         */
        @JsonProperty("fee_without_tax")
        private Integer feeWithoutTax;
        /**
         * 税额，以分为单位
         */
        @JsonProperty("tax")
        private Integer tax;
        /**
         * 这张发票对应的PDF_URL
         */
        @JsonProperty("pdf_url")
        private String pdfUrl;
        /**
         * 其它消费凭证附件对应的URL，如行程单、水单等
         */
        @JsonProperty("trip_pdf_ur")
        private String tripPdfUr;
        /**
         * 校验码，发票pdf右上角，开票日期下的校验码；数电发票发票校
         * 验码为空
         */
        @JsonProperty("check_code")
        private String checkCode;
        /**
         * 购买方纳税人识别号
         */
        @JsonProperty("buyer_number")
        private String buyerNumber;
        /**
         * 购买方地址、电话
         */
        @JsonProperty("buyer_address_and_phone")
        private String buyerAddressAndPhone;
        /**
         * 购买方开户行及账号
         */
        @JsonProperty("buyer_bank_account")
        private String buyerBankAccount;
        /**
         * 销售方纳税人识别号
         */
        @JsonProperty("seller_number")
        private String sellerNumber;
        /**
         * 销售方地址、电话
         */
        @JsonProperty("seller_address_and_phone")
        private String sellerAddressAndPhone;
        /**
         * 销售方开户行及账号
         */
        @JsonProperty("seller_bank_account")
        private String sellerBankAccount;
        /**
         * 备注，发票右下角初
         */
        @JsonProperty("remarks")
        private String remarks;
        /**
         * 收款人，发票左下角处
         */
        @JsonProperty("cashier")
        private String cashier;
        /**
         * 开票人，发票下方处
         */
        @JsonProperty("maker")
        private String maker;
        /**
         * 发票报销状态
         */
        @JsonProperty("reimburse_status")
        private String reimburseStatus;

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getBillingTime() {
            return billingTime;
        }

        public void setBillingTime(Integer billingTime) {
            this.billingTime = billingTime;
        }

        public String getBillingNo() {
            return billingNo;
        }

        public void setBillingNo(String billingNo) {
            this.billingNo = billingNo;
        }

        public String getBillingCode() {
            return billingCode;
        }

        public void setBillingCode(String billingCode) {
            this.billingCode = billingCode;
        }

        public List<WeChatInvoicebxgetinvoiceRespUserInfoInfo> getInfo() {
            return info;
        }

        public void setInfo(List<WeChatInvoicebxgetinvoiceRespUserInfoInfo> info) {
            this.info = info;
        }

        public Integer getFeeWithoutTax() {
            return feeWithoutTax;
        }

        public void setFeeWithoutTax(Integer feeWithoutTax) {
            this.feeWithoutTax = feeWithoutTax;
        }

        public Integer getTax() {
            return tax;
        }

        public void setTax(Integer tax) {
            this.tax = tax;
        }

        public String getPdfUrl() {
            return pdfUrl;
        }

        public void setPdfUrl(String pdfUrl) {
            this.pdfUrl = pdfUrl;
        }

        public String getTripPdfUr() {
            return tripPdfUr;
        }

        public void setTripPdfUr(String tripPdfUr) {
            this.tripPdfUr = tripPdfUr;
        }

        public String getCheckCode() {
            return checkCode;
        }

        public void setCheckCode(String checkCode) {
            this.checkCode = checkCode;
        }

        public String getBuyerNumber() {
            return buyerNumber;
        }

        public void setBuyerNumber(String buyerNumber) {
            this.buyerNumber = buyerNumber;
        }

        public String getBuyerAddressAndPhone() {
            return buyerAddressAndPhone;
        }

        public void setBuyerAddressAndPhone(String buyerAddressAndPhone) {
            this.buyerAddressAndPhone = buyerAddressAndPhone;
        }

        public String getBuyerBankAccount() {
            return buyerBankAccount;
        }

        public void setBuyerBankAccount(String buyerBankAccount) {
            this.buyerBankAccount = buyerBankAccount;
        }

        public String getSellerNumber() {
            return sellerNumber;
        }

        public void setSellerNumber(String sellerNumber) {
            this.sellerNumber = sellerNumber;
        }

        public String getSellerAddressAndPhone() {
            return sellerAddressAndPhone;
        }

        public void setSellerAddressAndPhone(String sellerAddressAndPhone) {
            this.sellerAddressAndPhone = sellerAddressAndPhone;
        }

        public String getSellerBankAccount() {
            return sellerBankAccount;
        }

        public void setSellerBankAccount(String sellerBankAccount) {
            this.sellerBankAccount = sellerBankAccount;
        }

        public String getRemarks() {
            return remarks;
        }

        public void setRemarks(String remarks) {
            this.remarks = remarks;
        }

        public String getCashier() {
            return cashier;
        }

        public void setCashier(String cashier) {
            this.cashier = cashier;
        }

        public String getMaker() {
            return maker;
        }

        public void setMaker(String maker) {
            this.maker = maker;
        }

        public String getReimburseStatus() {
            return reimburseStatus;
        }

        public void setReimburseStatus(String reimburseStatus) {
            this.reimburseStatus = reimburseStatus;
        }
    }

    class WeChatInvoicebxgetinvoiceResp extends WeChatBaseResp {
        /**
         * 发票id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 发票的有效期起始时间
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 发票的有效期截止时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 用户标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 发票的类型，如广东增值税普通发票
         */
        @JsonProperty("type")
        private String type;
        /**
         * 发票的收款方
         */
        @JsonProperty("payee")
        private String payee;
        /**
         * 发票详情
         */
        @JsonProperty("detail")
        private String detail;
        /**
         * 用户可在发票票面看到的主要信息
         */
        @JsonProperty("user_info")
        private WeChatInvoicebxgetinvoiceRespUserInfo userInfo;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public Integer getBeginTime() {
            return beginTime;
        }

        public void setBeginTime(Integer beginTime) {
            this.beginTime = beginTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public WeChatInvoicebxgetinvoiceRespUserInfo getUserInfo() {
            return userInfo;
        }

        public void setUserInfo(WeChatInvoicebxgetinvoiceRespUserInfo userInfo) {
            this.userInfo = userInfo;
        }
    }

    class WeChatInvoicebxupdatainvoicestatusResp extends WeChatBaseResp {
    }

    class WeChatInvoicereimburseupdatestatusbatchReqInvoiceList {
        /**
         * 发票卡券的card_id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 发票卡券的加密code，和card_id共同构成一张发票卡券的唯一标
         * 识
         */
        @JsonProperty("encrypt_code")
        private String encryptCode;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public String getEncryptCode() {
            return encryptCode;
        }

        public void setEncryptCode(String encryptCode) {
            this.encryptCode = encryptCode;
        }
    }

    class WeChatInvoicereimburseupdatestatusbatchReq {
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 发票报销状态
         */
        @JsonProperty("reimburse_status")
        private String reimburseStatus;
        /**
         * 发票列表
         */
        @JsonProperty("invoice_list")
        private List<WeChatInvoicereimburseupdatestatusbatchReqInvoiceList> invoiceList;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getReimburseStatus() {
            return reimburseStatus;
        }

        public void setReimburseStatus(String reimburseStatus) {
            this.reimburseStatus = reimburseStatus;
        }

        public List<WeChatInvoicereimburseupdatestatusbatchReqInvoiceList> getInvoiceList() {
            return invoiceList;
        }

        public void setInvoiceList(List<WeChatInvoicereimburseupdatestatusbatchReqInvoiceList> invoiceList) {
            this.invoiceList = invoiceList;
        }
    }

    class WeChatInvoicereimburseupdatestatusbatchResp extends WeChatBaseResp {
    }

    class WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfoInfo {
        /**
         * 项目的名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 项目的数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 项目的单位，如个
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 项目的单价
         */
        @JsonProperty("price")
        private Integer price;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfo {
        /**
         * 发票的金额，以分为单位
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 发票的抬头
         */
        @JsonProperty("title")
        private String title;
        /**
         * 发票的开票时间，为10位时间戳（utc+8）
         */
        @JsonProperty("billing_time")
        private Integer billingTime;
        /**
         * 发票的发票号码；数电发票传20位发票号码
         */
        @JsonProperty("billing_no")
        private String billingNo;
        /**
         * 发票的发票代码；数电发票发票代码为空
         */
        @JsonProperty("billing_code")
        private String billingCode;
        /**
         * 商品详情结构
         */
        @JsonProperty("info")
        private List<WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfoInfo> info;
        /**
         * 不含税金额，以分为单位
         */
        @JsonProperty("fee_without_tax")
        private Integer feeWithoutTax;
        /**
         * 税额，以分为单位
         */
        @JsonProperty("tax")
        private Integer tax;
        /**
         * 这张发票对应的PDF_URL
         */
        @JsonProperty("pdf_url")
        private String pdfUrl;
        /**
         * 其它消费凭证附件对应的URL，如行程单、水单等
         */
        @JsonProperty("trip_pdf_ur")
        private String tripPdfUr;
        /**
         * 校验码，发票pdf右上角，开票日期下的校验码；数电发票发票校
         * 验码为空
         */
        @JsonProperty("check_code")
        private String checkCode;
        /**
         * 购买方纳税人识别号
         */
        @JsonProperty("buyer_number")
        private String buyerNumber;
        /**
         * 购买方地址、电话
         */
        @JsonProperty("buyer_address_and_phone")
        private String buyerAddressAndPhone;
        /**
         * 购买方开户行及账号
         */
        @JsonProperty("buyer_bank_account")
        private String buyerBankAccount;
        /**
         * 销售方纳税人识别号
         */
        @JsonProperty("seller_number")
        private String sellerNumber;
        /**
         * 销售方地址、电话
         */
        @JsonProperty("seller_address_and_phone")
        private String sellerAddressAndPhone;
        /**
         * 销售方开户行及账号
         */
        @JsonProperty("seller_bank_account")
        private String sellerBankAccount;
        /**
         * 备注，发票右下角初
         */
        @JsonProperty("remarks")
        private String remarks;
        /**
         * 收款人，发票左下角处
         */
        @JsonProperty("cashier")
        private String cashier;
        /**
         * 开票人，发票下方处
         */
        @JsonProperty("maker")
        private String maker;
        /**
         * 发票报销状态
         */
        @JsonProperty("reimburse_status")
        private String reimburseStatus;

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getBillingTime() {
            return billingTime;
        }

        public void setBillingTime(Integer billingTime) {
            this.billingTime = billingTime;
        }

        public String getBillingNo() {
            return billingNo;
        }

        public void setBillingNo(String billingNo) {
            this.billingNo = billingNo;
        }

        public String getBillingCode() {
            return billingCode;
        }

        public void setBillingCode(String billingCode) {
            this.billingCode = billingCode;
        }

        public List<WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfoInfo> getInfo() {
            return info;
        }

        public void setInfo(List<WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfoInfo> info) {
            this.info = info;
        }

        public Integer getFeeWithoutTax() {
            return feeWithoutTax;
        }

        public void setFeeWithoutTax(Integer feeWithoutTax) {
            this.feeWithoutTax = feeWithoutTax;
        }

        public Integer getTax() {
            return tax;
        }

        public void setTax(Integer tax) {
            this.tax = tax;
        }

        public String getPdfUrl() {
            return pdfUrl;
        }

        public void setPdfUrl(String pdfUrl) {
            this.pdfUrl = pdfUrl;
        }

        public String getTripPdfUr() {
            return tripPdfUr;
        }

        public void setTripPdfUr(String tripPdfUr) {
            this.tripPdfUr = tripPdfUr;
        }

        public String getCheckCode() {
            return checkCode;
        }

        public void setCheckCode(String checkCode) {
            this.checkCode = checkCode;
        }

        public String getBuyerNumber() {
            return buyerNumber;
        }

        public void setBuyerNumber(String buyerNumber) {
            this.buyerNumber = buyerNumber;
        }

        public String getBuyerAddressAndPhone() {
            return buyerAddressAndPhone;
        }

        public void setBuyerAddressAndPhone(String buyerAddressAndPhone) {
            this.buyerAddressAndPhone = buyerAddressAndPhone;
        }

        public String getBuyerBankAccount() {
            return buyerBankAccount;
        }

        public void setBuyerBankAccount(String buyerBankAccount) {
            this.buyerBankAccount = buyerBankAccount;
        }

        public String getSellerNumber() {
            return sellerNumber;
        }

        public void setSellerNumber(String sellerNumber) {
            this.sellerNumber = sellerNumber;
        }

        public String getSellerAddressAndPhone() {
            return sellerAddressAndPhone;
        }

        public void setSellerAddressAndPhone(String sellerAddressAndPhone) {
            this.sellerAddressAndPhone = sellerAddressAndPhone;
        }

        public String getSellerBankAccount() {
            return sellerBankAccount;
        }

        public void setSellerBankAccount(String sellerBankAccount) {
            this.sellerBankAccount = sellerBankAccount;
        }

        public String getRemarks() {
            return remarks;
        }

        public void setRemarks(String remarks) {
            this.remarks = remarks;
        }

        public String getCashier() {
            return cashier;
        }

        public void setCashier(String cashier) {
            this.cashier = cashier;
        }

        public String getMaker() {
            return maker;
        }

        public void setMaker(String maker) {
            this.maker = maker;
        }

        public String getReimburseStatus() {
            return reimburseStatus;
        }

        public void setReimburseStatus(String reimburseStatus) {
            this.reimburseStatus = reimburseStatus;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchReqItemList {
        /**
         * 发票id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 发票的有效期起始时间
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 发票的有效期截止时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 用户标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 发票的类型，如广东增值税普通发票
         */
        @JsonProperty("type")
        private String type;
        /**
         * 发票的收款方
         */
        @JsonProperty("payee")
        private String payee;
        /**
         * 发票详情
         */
        @JsonProperty("detail")
        private String detail;
        /**
         * 用户可在发票票面看到的主要信息
         */
        @JsonProperty("user_info")
        private WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfo userInfo;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public Integer getBeginTime() {
            return beginTime;
        }

        public void setBeginTime(Integer beginTime) {
            this.beginTime = beginTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfo getUserInfo() {
            return userInfo;
        }

        public void setUserInfo(WeChatInvoicereimbursegetinvoicebatchReqItemListUserInfo userInfo) {
            this.userInfo = userInfo;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchReq {
        /**
         * 发票列表
         */
        @JsonProperty("item_list")
        private List<WeChatInvoicereimbursegetinvoicebatchReqItemList> itemList;

        public List<WeChatInvoicereimbursegetinvoicebatchReqItemList> getItemList() {
            return itemList;
        }

        public void setItemList(List<WeChatInvoicereimbursegetinvoicebatchReqItemList> itemList) {
            this.itemList = itemList;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfoInfo {
        /**
         * 项目的名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 项目的数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 项目的单位，如个
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 项目的单价
         */
        @JsonProperty("price")
        private Integer price;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfo {
        /**
         * 发票的金额，以分为单位
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 发票的抬头
         */
        @JsonProperty("title")
        private String title;
        /**
         * 发票的开票时间，为10位时间戳（utc+8）
         */
        @JsonProperty("billing_time")
        private Integer billingTime;
        /**
         * 发票的发票号码；数电发票传20位发票号码
         */
        @JsonProperty("billing_no")
        private String billingNo;
        /**
         * 发票的发票代码；数电发票发票代码为空
         */
        @JsonProperty("billing_code")
        private String billingCode;
        /**
         * 商品详情结构
         */
        @JsonProperty("info")
        private List<WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfoInfo> info;
        /**
         * 不含税金额，以分为单位
         */
        @JsonProperty("fee_without_tax")
        private Integer feeWithoutTax;
        /**
         * 税额，以分为单位
         */
        @JsonProperty("tax")
        private Integer tax;
        /**
         * 这张发票对应的PDF_URL
         */
        @JsonProperty("pdf_url")
        private String pdfUrl;
        /**
         * 其它消费凭证附件对应的URL，如行程单、水单等
         */
        @JsonProperty("trip_pdf_ur")
        private String tripPdfUr;
        /**
         * 校验码，发票pdf右上角，开票日期下的校验码；数电发票发票校
         * 验码为空
         */
        @JsonProperty("check_code")
        private String checkCode;
        /**
         * 购买方纳税人识别号
         */
        @JsonProperty("buyer_number")
        private String buyerNumber;
        /**
         * 购买方地址、电话
         */
        @JsonProperty("buyer_address_and_phone")
        private String buyerAddressAndPhone;
        /**
         * 购买方开户行及账号
         */
        @JsonProperty("buyer_bank_account")
        private String buyerBankAccount;
        /**
         * 销售方纳税人识别号
         */
        @JsonProperty("seller_number")
        private String sellerNumber;
        /**
         * 销售方地址、电话
         */
        @JsonProperty("seller_address_and_phone")
        private String sellerAddressAndPhone;
        /**
         * 销售方开户行及账号
         */
        @JsonProperty("seller_bank_account")
        private String sellerBankAccount;
        /**
         * 备注，发票右下角初
         */
        @JsonProperty("remarks")
        private String remarks;
        /**
         * 收款人，发票左下角处
         */
        @JsonProperty("cashier")
        private String cashier;
        /**
         * 开票人，发票下方处
         */
        @JsonProperty("maker")
        private String maker;
        /**
         * 发票报销状态
         */
        @JsonProperty("reimburse_status")
        private String reimburseStatus;

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getBillingTime() {
            return billingTime;
        }

        public void setBillingTime(Integer billingTime) {
            this.billingTime = billingTime;
        }

        public String getBillingNo() {
            return billingNo;
        }

        public void setBillingNo(String billingNo) {
            this.billingNo = billingNo;
        }

        public String getBillingCode() {
            return billingCode;
        }

        public void setBillingCode(String billingCode) {
            this.billingCode = billingCode;
        }

        public List<WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfoInfo> getInfo() {
            return info;
        }

        public void setInfo(List<WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfoInfo> info) {
            this.info = info;
        }

        public Integer getFeeWithoutTax() {
            return feeWithoutTax;
        }

        public void setFeeWithoutTax(Integer feeWithoutTax) {
            this.feeWithoutTax = feeWithoutTax;
        }

        public Integer getTax() {
            return tax;
        }

        public void setTax(Integer tax) {
            this.tax = tax;
        }

        public String getPdfUrl() {
            return pdfUrl;
        }

        public void setPdfUrl(String pdfUrl) {
            this.pdfUrl = pdfUrl;
        }

        public String getTripPdfUr() {
            return tripPdfUr;
        }

        public void setTripPdfUr(String tripPdfUr) {
            this.tripPdfUr = tripPdfUr;
        }

        public String getCheckCode() {
            return checkCode;
        }

        public void setCheckCode(String checkCode) {
            this.checkCode = checkCode;
        }

        public String getBuyerNumber() {
            return buyerNumber;
        }

        public void setBuyerNumber(String buyerNumber) {
            this.buyerNumber = buyerNumber;
        }

        public String getBuyerAddressAndPhone() {
            return buyerAddressAndPhone;
        }

        public void setBuyerAddressAndPhone(String buyerAddressAndPhone) {
            this.buyerAddressAndPhone = buyerAddressAndPhone;
        }

        public String getBuyerBankAccount() {
            return buyerBankAccount;
        }

        public void setBuyerBankAccount(String buyerBankAccount) {
            this.buyerBankAccount = buyerBankAccount;
        }

        public String getSellerNumber() {
            return sellerNumber;
        }

        public void setSellerNumber(String sellerNumber) {
            this.sellerNumber = sellerNumber;
        }

        public String getSellerAddressAndPhone() {
            return sellerAddressAndPhone;
        }

        public void setSellerAddressAndPhone(String sellerAddressAndPhone) {
            this.sellerAddressAndPhone = sellerAddressAndPhone;
        }

        public String getSellerBankAccount() {
            return sellerBankAccount;
        }

        public void setSellerBankAccount(String sellerBankAccount) {
            this.sellerBankAccount = sellerBankAccount;
        }

        public String getRemarks() {
            return remarks;
        }

        public void setRemarks(String remarks) {
            this.remarks = remarks;
        }

        public String getCashier() {
            return cashier;
        }

        public void setCashier(String cashier) {
            this.cashier = cashier;
        }

        public String getMaker() {
            return maker;
        }

        public void setMaker(String maker) {
            this.maker = maker;
        }

        public String getReimburseStatus() {
            return reimburseStatus;
        }

        public void setReimburseStatus(String reimburseStatus) {
            this.reimburseStatus = reimburseStatus;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchRespItemList {
        /**
         * 发票id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 发票的有效期起始时间
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 发票的有效期截止时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 用户标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 发票的类型，如广东增值税普通发票
         */
        @JsonProperty("type")
        private String type;
        /**
         * 发票的收款方
         */
        @JsonProperty("payee")
        private String payee;
        /**
         * 发票详情
         */
        @JsonProperty("detail")
        private String detail;
        /**
         * 用户可在发票票面看到的主要信息
         */
        @JsonProperty("user_info")
        private WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfo userInfo;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public Integer getBeginTime() {
            return beginTime;
        }

        public void setBeginTime(Integer beginTime) {
            this.beginTime = beginTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfo getUserInfo() {
            return userInfo;
        }

        public void setUserInfo(WeChatInvoicereimbursegetinvoicebatchRespItemListUserInfo userInfo) {
            this.userInfo = userInfo;
        }
    }

    class WeChatInvoicereimbursegetinvoicebatchResp extends WeChatBaseResp {
        /**
         * 发票信息
         */
        @JsonProperty("item_list")
        private List<WeChatInvoicereimbursegetinvoicebatchRespItemList> itemList;

        public List<WeChatInvoicereimbursegetinvoicebatchRespItemList> getItemList() {
            return itemList;
        }

        public void setItemList(List<WeChatInvoicereimbursegetinvoicebatchRespItemList> itemList) {
            this.itemList = itemList;
        }
    }
}
