package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 非税票据接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatNonTaxInvoiceService {

    /**
     * 获取授权页链接
     * 接口英文名：notaxinvoicegetauthurl
     * 此接口用于获取授权页链接，让用户跳转到授权页。
     */
    @POST("nontax/getbillauthurl")
    WeChatNotaxinvoicegetauthurlResp notaxinvoicegetauthurl(
            @Body WeChatNotaxinvoicegetauthurlReq req);

    /**
     * 创建财政电子票据模板
     * 接口英文名：notaxinvoicecreatecard
     * 财政局可以通过这个接口帮助执收单位创建一张财政电子票据模板。同一个财政局可以对应多个执收单位，同一个执收单位，使用同一个card_id，不同的执收单位，使用不同的card_id。
     */
    @POST("nontax/createbillcard")
    WeChatNotaxinvoicecreatecardResp notaxinvoicecreatecard(
            @Body WeChatNotaxinvoicecreatecardReq req);

    /**
     * 票据插入用户卡包
     * 接口英文名：notaxinvoiceinsert
     * 执收单位完成用户插卡授权后，向财政局请求给某一个订单号进行领取财政电子票据，财政局须调用该接口对用户进行开票。
     */
    @POST("nontax/insertbill")
    WeChatNotaxinvoiceinsertResp notaxinvoiceinsert(
            @Body WeChatNotaxinvoiceinsertReq req);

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

    class WeChatNotaxinvoicegetauthurlReq {
        /**
         * 财政局id，需要找财政局提供
         */
        @JsonProperty("s_pappid")
        private String sPappid;
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 订单金额，以分为单位
         */
        @JsonProperty("money")
        private Integer money;
        /**
         * 时间戳
         */
        @JsonProperty("timestamp")
        private Integer timestamp;
        /**
         * 开票来源，web：公众号开票，app：app开票
         */
        @JsonProperty("source")
        private String source;
        /**
         * 授权成功后跳转页面
         * 非必填
         */
        @JsonProperty("redirect_url")
        private String redirectUrl;
        /**
         * Api_ticket，参考获取api_ticket接口获取
         */
        @JsonProperty("ticket")
        private String ticket;

        public String getSPappid() {
            return sPappid;
        }

        public void setSPappid(String sPappid) {
            this.sPappid = sPappid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Integer getMoney() {
            return money;
        }

        public void setMoney(Integer money) {
            this.money = money;
        }

        public Integer getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(Integer timestamp) {
            this.timestamp = timestamp;
        }

        public String getSource() {
            return source;
        }

        public void setSource(String source) {
            this.source = source;
        }

        public String getRedirectUrl() {
            return redirectUrl;
        }

        public void setRedirectUrl(String redirectUrl) {
            this.redirectUrl = redirectUrl;
        }

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }
    }

    class WeChatNotaxinvoicegetauthurlResp extends WeChatBaseResp {
        /**
         * 授权链接
         */
        @JsonProperty("auth_url")
        private String authUrl;
        /**
         * 过期时间，单位为秒，授权链接会在一段时间之后过期
         */
        @JsonProperty("expire_time")
        private Integer expireTime;

        public String getAuthUrl() {
            return authUrl;
        }

        public void setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
        }

        public Integer getExpireTime() {
            return expireTime;
        }

        public void setExpireTime(Integer expireTime) {
            this.expireTime = expireTime;
        }
    }

    class WeChatNotaxinvoicecreatecardReqBaseInfo {
        /**
         * 财政局LOGO，请参考上传图片接口
         */
        @JsonProperty("logo_url")
        private String logoUrl;

        public String getLogoUrl() {
            return logoUrl;
        }

        public void setLogoUrl(String logoUrl) {
            this.logoUrl = logoUrl;
        }
    }

    class WeChatNotaxinvoicecreatecardReq {
        /**
         * 财政电子票据信息
         */
        @JsonProperty("base_info")
        private WeChatNotaxinvoicecreatecardReqBaseInfo baseInfo;
        /**
         * 收款方（开票方）全称，显示在财政电子票据详情内
         */
        @JsonProperty("payee")
        private String payee;

        public WeChatNotaxinvoicecreatecardReqBaseInfo getBaseInfo() {
            return baseInfo;
        }

        public void setBaseInfo(WeChatNotaxinvoicecreatecardReqBaseInfo baseInfo) {
            this.baseInfo = baseInfo;
        }

        public String getPayee() {
            return payee;
        }

        public void setPayee(String payee) {
            this.payee = payee;
        }
    }

    class WeChatNotaxinvoicecreatecardResp extends WeChatBaseResp {
        /**
         * 票据card_id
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

    class WeChatNotaxinvoiceinsertReqCardExtUserCard {
        /**
         * 财政电子票据的金额，以分为单位
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 财政电子票据的缴费单位
         */
        @JsonProperty("title")
        private String title;
        /**
         * 财政电子票据的开票时间，为10位时间戳（utc+8）
         */
        @JsonProperty("billing_time")
        private Integer billingTime;
        /**
         * 财政电子票据代码
         */
        @JsonProperty("billing_no")
        private String billingNo;
        /**
         * 财政电子票据号码
         */
        @JsonProperty("billing_code")
        private String billingCode;
        /**
         * 财政电子票据pdf文件上传到微信财政电子票据平台后，会生成一
         * 个财政电子票据s_media_id，该s_media_id可以直接用于开财政电
         * 子票据，上传参考“5、上传pdf”
         */
        @JsonProperty("s_pdf_media_id")
        private String sPdfMediaId;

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

        public String getSPdfMediaId() {
            return sPdfMediaId;
        }

        public void setSPdfMediaId(String sPdfMediaId) {
            this.sPdfMediaId = sPdfMediaId;
        }
    }

    class WeChatNotaxinvoiceinsertReqCardExt {
        /**
         * 用户信息结构体
         */
        @JsonProperty("user_card")
        private WeChatNotaxinvoiceinsertReqCardExtUserCard userCard;

        public WeChatNotaxinvoiceinsertReqCardExtUserCard getUserCard() {
            return userCard;
        }

        public void setUserCard(WeChatNotaxinvoiceinsertReqCardExtUserCard userCard) {
            this.userCard = userCard;
        }
    }

    class WeChatNotaxinvoiceinsertReq {
        /**
         * 财政电子票据order_id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 财政电子票据card_id
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 该订单号授权时使用的appid，一般为执收单位appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 财政电子票据具体内容
         */
        @JsonProperty("card_ext")
        private WeChatNotaxinvoiceinsertReqCardExt cardExt;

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

        public WeChatNotaxinvoiceinsertReqCardExt getCardExt() {
            return cardExt;
        }

        public void setCardExt(WeChatNotaxinvoiceinsertReqCardExt cardExt) {
            this.cardExt = cardExt;
        }
    }

    class WeChatNotaxinvoiceinsertResp extends WeChatBaseResp {
        /**
         * 财政电子票据code
         */
        @JsonProperty("code")
        private String code;
        /**
         * 用户标识，即领取到财政电子票据的openid
         */
        @JsonProperty("openid")
        private String openid;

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
    }
}
