package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 开票平台接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatInvoicePlatformService {

    /**
     * 获取开票平台识别码
     * 接口英文名：setinvoiceurl
     * 开票平台可以通过此接口获得本开票平台的预开票url，进而获取s_pappid。开票平台将该s_pappid并透传给商户，商户可以通过该s_pappid参数在微信电子发票方案中标识出为自身提供开票服务的开票平台。
     */
    @POST("card/invoice/seturl")
    WeChatSetinvoiceurlResp setinvoiceurl();

    /**
     * 查询已上传的PDF文件
     * 接口英文名：invoiceplatformgetpdf
     * 本接口用于供发票PDF的上传方查询已经上传的发票或消费凭证PDF。
     */
    @POST("card/invoice/platform/getpdf")
    WeChatInvoiceplatformgetpdfResp invoiceplatformgetpdf(
            @Body WeChatInvoiceplatformgetpdfReq req);

    /**
     * 更新发票卡券状态
     * 接口英文名：invoicekpupdatainvoicestatus
     * 发票平台在获知发票状态变化（如被冲红、被报销）时，需更新在用户卡包中发票卡券的状态。确保发票卡券可用性，避免无效报销、重复报销。
     * 本接口主要用于发票平台更新从其他渠道或者的发票报销状态变更，企业报销接口请见企业报销电子发票章节。
     * 目前电子发票冲红在微信中表现为对应的发票卡券被核销，调用该接口并将发票卡券状态置为“INVOICE_REIMBURSE_CANCEL”即可 具体发票状态见发票状态一览表。
     */
    @POST("card/invoice/platform/updatestatus")
    WeChatInvoicekpupdatainvoicestatusResp invoicekpupdatainvoicestatus(
            @Body WeChatInvoicekpupdatainvoicestatusReq req);

    /**
     * 上传发票PDF
     * 接口英文名：invoiceplatformsetpdf
     * 商户或开票平台可以通过该接口上传PDF。PDF上传成功后将获得发票文件的标识，后续可以通过插卡接口将PDF关联到用户的发票卡券上，一并插入到收票用户的卡包中。
     * 注意：若上传成功的PDF在三天内没有被关联到发票卡券发送到用户卡包上，将会被清理。若商户或开票平台需要在三天后再关联发票卡券的话，需要重新上传。
     */
    @POST("card/invoice/platform/setpdf")
    WeChatInvoiceplatformsetpdfResp invoiceplatformsetpdf(
            @Body WeChatInvoiceplatformsetpdfReq req);

    /**
     * 创建发票卡券模板
     * 接口英文名：invoiceplatformcreatecard
     * 通过本接口可以为创建一个商户的发票卡券模板，为该商户配置发票卡券模板上的自定义栏位。创建发票卡券模板生成的card_id将在创建发票卡券时被引用，故创建发票卡券模板是创建发票卡券的基础。
     */
    @POST("card/invoice/platform/createcard")
    WeChatInvoiceplatformcreatecardResp invoiceplatformcreatecard(
            @Body WeChatInvoiceplatformcreatecardReq req);

    /**
     * 将电子发票卡券插入用户卡包
     * 接口英文名：insertinvoice
     * 本接口由开票平台或自建平台商户调用。对用户已经授权过的开票请求，开票平台可以使用本接口将发票制成发票卡券放入用户的微信卡包中。
     * 值得关注的是，如果授权页由商户拉起，而插卡递送发票的动作由开票平台来完成的话，商户需要将需要存入微信卡包的标识和order_id在开票请求中发送给开票平台。
     * 注意：需要使用之前调用获取s_pappid接口时的开票平台公众号appid调用本接口，否则会造成报错，插卡失败。
     */
    @POST("card/invoice/insert")
    WeChatInsertinvoiceResp insertinvoice(
            @Body WeChatInsertinvoiceReq req);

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

    class WeChatSetinvoiceurlResp extends WeChatBaseResp {
        /**
         * 该开票平台专用的授权链接。开票平台须将 invoice_url 内的 s_
         * pappid 给到服务的商户，商户在请求授权链接时会向微信传入该
         * 参数，标识所使用的开票平台是哪家
         */
        @JsonProperty("invoice_url")
        private String invoiceUrl;

        public String getInvoiceUrl() {
            return invoiceUrl;
        }

        public void setInvoiceUrl(String invoiceUrl) {
            this.invoiceUrl = invoiceUrl;
        }
    }

    class WeChatInvoiceplatformgetpdfReq {
        /**
         * 填“get_url”
         */
        @JsonProperty("action")
        private String action;
        /**
         * 发票s_media_id
         */
        @JsonProperty("s_media_id")
        private String sMediaId;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getSMediaId() {
            return sMediaId;
        }

        public void setSMediaId(String sMediaId) {
            this.sMediaId = sMediaId;
        }
    }

    class WeChatInvoiceplatformgetpdfResp extends WeChatBaseResp {
        /**
         * pdf 的 url ，两个小时有效期
         */
        @JsonProperty("pdf_url")
        private String pdfUrl;
        /**
         * pdf_url 过期时间， 7200 秒
         */
        @JsonProperty("pdf_url_expire_time")
        private Integer pdfUrlExpireTime;

        public String getPdfUrl() {
            return pdfUrl;
        }

        public void setPdfUrl(String pdfUrl) {
            this.pdfUrl = pdfUrl;
        }

        public Integer getPdfUrlExpireTime() {
            return pdfUrlExpireTime;
        }

        public void setPdfUrlExpireTime(Integer pdfUrlExpireTime) {
            this.pdfUrlExpireTime = pdfUrlExpireTime;
        }
    }

    class WeChatInvoicekpupdatainvoicestatusReq {
        /**
         * 发票 id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 发票 code
         */
        @JsonProperty("code")
        private String code;
        /**
         * 发票报销状态
         */
        @JsonProperty("reimburse_status")
        private String reimburseStatus;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getReimburseStatus() {
            return reimburseStatus;
        }

        public void setReimburseStatus(String reimburseStatus) {
            this.reimburseStatus = reimburseStatus;
        }
    }

    class WeChatInvoicekpupdatainvoicestatusResp extends WeChatBaseResp {
    }

    class WeChatInvoiceplatformsetpdfReq {
        /**
         * form-data中媒体文件标识，有filename、filelength、content-t
         * ype等信息
         */
        @JsonProperty("pdf")
        private String pdf;

        public String getPdf() {
            return pdf;
        }

        public void setPdf(String pdf) {
            this.pdf = pdf;
        }
    }

    class WeChatInvoiceplatformsetpdfResp extends WeChatBaseResp {
        /**
         * 64位整数，在 将发票卡券插入用户卡包 时使用用于关联pdf和发
         * 票卡券，s_media_id有效期有3天，3天内若未将s_media_id关联到
         * 发票卡券，pdf将自动销毁
         */
        @JsonProperty("s_media_id")
        private String sMediaId;

        public String getSMediaId() {
            return sMediaId;
        }

        public void setSMediaId(String sMediaId) {
            this.sMediaId = sMediaId;
        }
    }

    class WeChatInvoiceplatformcreatecardReqInvoiceInfoBaseInfo {
        /**
         * 发票商家 LOGO，请使用永久素材接口
         */
        @JsonProperty("logo_url")
        private String logoUrl;
        /**
         * 收款方（显示在列表），上限为 9 个汉字，建议填入商户简称
         */
        @JsonProperty("title")
        private String title;
        /**
         * 开票平台自定义入口名称，与 custom_url 字段共同使用，长度限
         * 制在 5 个汉字内
         * 非必填
         */
        @JsonProperty("custom_url_name")
        private String customUrlName;
        /**
         * 开票平台自定义入口跳转外链的地址链接 , 发票外跳的链接会带
         * 有发票参数，用于标识是从哪张发票跳出的链接
         * 非必填
         */
        @JsonProperty("custom_url")
        private String customUrl;
        /**
         * 显示在入口右侧的 tips ，长度限制在 6 个汉字内
         * 非必填
         */
        @JsonProperty("custom_url_sub_title")
        private String customUrlSubTitle;
        /**
         * 营销场景的自定义入口
         * 非必填
         */
        @JsonProperty("promotion_url_name")
        private String promotionUrlName;
        /**
         * 入口跳转外链的地址链接，发票外跳的链接会带有发票参数，用于
         * 标识是从那张发票跳出的链接
         * 非必填
         */
        @JsonProperty("promotion_url")
        private String promotionUrl;
        /**
         * 显示在入口右侧的 tips ，长度限制在 6 个汉字内
         * 非必填
         */
        @JsonProperty("promotion_url_sub_title")
        private String promotionUrlSubTitle;

        public String getLogoUrl() {
            return logoUrl;
        }

        public void setLogoUrl(String logoUrl) {
            this.logoUrl = logoUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getCustomUrlName() {
            return customUrlName;
        }

        public void setCustomUrlName(String customUrlName) {
            this.customUrlName = customUrlName;
        }

        public String getCustomUrl() {
            return customUrl;
        }

        public void setCustomUrl(String customUrl) {
            this.customUrl = customUrl;
        }

        public String getCustomUrlSubTitle() {
            return customUrlSubTitle;
        }

        public void setCustomUrlSubTitle(String customUrlSubTitle) {
            this.customUrlSubTitle = customUrlSubTitle;
        }

        public String getPromotionUrlName() {
            return promotionUrlName;
        }

        public void setPromotionUrlName(String promotionUrlName) {
            this.promotionUrlName = promotionUrlName;
        }

        public String getPromotionUrl() {
            return promotionUrl;
        }

        public void setPromotionUrl(String promotionUrl) {
            this.promotionUrl = promotionUrl;
        }

        public String getPromotionUrlSubTitle() {
            return promotionUrlSubTitle;
        }

        public void setPromotionUrlSubTitle(String promotionUrlSubTitle) {
            this.promotionUrlSubTitle = promotionUrlSubTitle;
        }
    }

    class WeChatInvoiceplatformcreatecardReqInvoiceInfo {
        /**
         * 发票卡券模板基础信息
         */
        @JsonProperty("base_info")
        private WeChatInvoiceplatformcreatecardReqInvoiceInfoBaseInfo baseInfo;
        /**
         * 收款方（开票方）全称，显示在发票详情内。故建议一个收款方对
         * 应一个发票卡券模板
         */
        @JsonProperty("payee")
        private String payee;
        /**
         * 发票类型
         */
        @JsonProperty("type")
        private String type;

        public WeChatInvoiceplatformcreatecardReqInvoiceInfoBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatInvoiceplatformcreatecardReqInvoiceInfoBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    class WeChatInvoiceplatformcreatecardReq {
        /**
         * 发票模板对象
         */
        @JsonProperty("invoice_info")
        private WeChatInvoiceplatformcreatecardReqInvoiceInfo invoiceInfo;

        public WeChatInvoiceplatformcreatecardReqInvoiceInfo getInvoiceInfo() {
            return invoiceInfo;
        }

        public void setInvoiceInfo(WeChatInvoiceplatformcreatecardReqInvoiceInfo invoiceInfo) {
            this.invoiceInfo = invoiceInfo;
        }
    }

    class WeChatInvoiceplatformcreatecardResp extends WeChatBaseResp {
        /**
         * 当错误码为 0 时，返回发票卡券模板的编号，用于后续该商户发
         * 票生成后，作为必填参数在调用插卡接口时传入
         */
        @JsonProperty("card_id")
        private String cardId;

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }
    }

    class WeChatInsertinvoiceReqCardExtUserCardInvoiceUserDataInfo {
        /**
         * 项目的名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 项目的数量
         * 非必填
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 项目的单位，如个
         * 非必填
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

    class WeChatInsertinvoiceReqCardExtUserCardInvoiceUserData {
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
         * 非必填
         */
        @JsonProperty("info")
        private List<WeChatInsertinvoiceReqCardExtUserCardInvoiceUserDataInfo> info;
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
         * 发票pdf文件上传到微信发票平台后，会生成一个发票s_media_id
         * ，该s_media_id可以直接用于关联发票PDF和发票卡券。
         */
        @JsonProperty("s_pdf_media_id")
        private String sPdfMediaId;
        /**
         * 其它消费附件的PDF，如行程单、水单等
         * 非必填
         */
        @JsonProperty("s_trip_pdf_media_id")
        private String sTripPdfMediaId;
        /**
         * 校验码，发票pdf右上角，开票日期下的校验码；数电发票发票校
         * 验码为空
         */
        @JsonProperty("check_code")
        private String checkCode;
        /**
         * 购买方纳税人识别号
         * 非必填
         */
        @JsonProperty("buyer_number")
        private String buyerNumber;
        /**
         * 购买方地址、电话
         * 非必填
         */
        @JsonProperty("buyer_address_and_phone")
        private String buyerAddressAndPhone;
        /**
         * 购买方开户行及账号
         * 非必填
         */
        @JsonProperty("buyer_bank_account")
        private String buyerBankAccount;
        /**
         * 销售方纳税人识别号
         * 非必填
         */
        @JsonProperty("seller_number")
        private String sellerNumber;
        /**
         * 销售方地址、电话
         * 非必填
         */
        @JsonProperty("seller_address_and_phone")
        private String sellerAddressAndPhone;
        /**
         * 销售方开户行及账号
         * 非必填
         */
        @JsonProperty("seller_bank_account")
        private String sellerBankAccount;
        /**
         * 备注，发票右下角初
         * 非必填
         */
        @JsonProperty("remarks")
        private String remarks;
        /**
         * 收款人，发票左下角处
         * 非必填
         */
        @JsonProperty("cashier")
        private String cashier;
        /**
         * 开票人，发票下方处
         * 非必填
         */
        @JsonProperty("maker")
        private String maker;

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

        public List<WeChatInsertinvoiceReqCardExtUserCardInvoiceUserDataInfo> getInfo() {
            return info;
        }

        public void setInfo(List<WeChatInsertinvoiceReqCardExtUserCardInvoiceUserDataInfo> info) {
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

        public String getSPdfMediaId() {
            return sPdfMediaId;
        }

        public void setSPdfMediaId(String sPdfMediaId) {
            this.sPdfMediaId = sPdfMediaId;
        }

        public String getSTripPdfMediaId() {
            return sTripPdfMediaId;
        }

        public void setSTripPdfMediaId(String sTripPdfMediaId) {
            this.sTripPdfMediaId = sTripPdfMediaId;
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
    }

    class WeChatInsertinvoiceReqCardExtUserCard {
        /**
         * 用户信息
         */
        @JsonProperty("invoice_user_data")
        private WeChatInsertinvoiceReqCardExtUserCardInvoiceUserData invoiceUserData;

        public WeChatInsertinvoiceReqCardExtUserCardInvoiceUserData getInvoiceUserData() {
            return invoiceUserData;
        }

        public void setInvoiceUserData(WeChatInsertinvoiceReqCardExtUserCardInvoiceUserData invoiceUserData) {
            this.invoiceUserData = invoiceUserData;
        }
    }

    class WeChatInsertinvoiceReqCardExt {
        /**
         * 随机字符串，防止重复
         */
        @JsonProperty("nonce_str")
        private String nonceStr;
        /**
         * 用户信息结构体
         */
        @JsonProperty("user_card")
        private WeChatInsertinvoiceReqCardExtUserCard userCard;

        public String getNonceStr() {
            return nonceStr;
        }

        public void setNonceStr(String nonceStr) {
            this.nonceStr = nonceStr;
        }

        public WeChatInsertinvoiceReqCardExtUserCard getUserCard() {
            return userCard;
        }

        public void setUserCard(WeChatInsertinvoiceReqCardExtUserCard userCard) {
            this.userCard = userCard;
        }
    }

    class WeChatInsertinvoiceReq {
        /**
         * 发票order_id，既商户给用户授权开票的订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 发票card_id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 该订单号授权时使用的appid，一般为商户appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 发票具体内容
         */
        @JsonProperty("card_ext")
        private WeChatInsertinvoiceReqCardExt cardExt;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public WeChatInsertinvoiceReqCardExt getCardExt() {
            return cardExt;
        }

        public void setCardExt(WeChatInsertinvoiceReqCardExt cardExt) {
            this.cardExt = cardExt;
        }
    }

    class WeChatInsertinvoiceResp extends WeChatBaseResp {
        /**
         * 发票code
         */
        @JsonProperty("code")
        private String code;
        /**
         * 获得发票用户的openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 只有在用户将公众号绑定到微信开放平台账号后，才会出现该字段
         */
        @JsonProperty("unionid")
        private String unionid;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }
    }
}
