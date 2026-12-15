package io.github.timbersea.pay.payment.h5;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - H5支付
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayH5Service extends io.github.timbersea.pay.payment.common.WeChatPayRefundApi,
        io.github.timbersea.pay.payment.common.WeChatPayBillApi {

    /**
     * 订单支付成功后，商户可通过微信交易订单号或使用商户订单号查询订单；若订单未支付，则只能使用商户订单号查询订单。
     */
    @GET("/v3/pay/transactions/id/{transaction_id}")
    QueryOrderByTransactionIdResp queryOrderByTransactionId(@Path("transaction_id") String transactionId, @Query(
            "mchid") String mchid);

    /**
     * 用户在商户H5页面选择微信支付后，商户需调用该接口在微信支付下单，生成用于调起支付的H5支付链接（h5_url）。
     */
    @POST("/v3/pay/transactions/h5")
    H5PrepayResp h5Prepay(@Body H5PrepayReq req);

    /**
     * 订单支付成功后，商户可使用微信订单号查询订单或商户订单号查询订单；若订单未支付，则只能使用商户订单号查询订单。
     */
    @GET("/v3/pay/transactions/out-trade-no/{out_trade_no}")
    QueryOrderByOutTradeNoResp queryOrderByOutTradeNo(@Path("out_trade_no") String outTradeNo,
                                                      @Query("mchid") String mchid);

    /**
     * 未支付状态的订单，可在无需支付时调用此接口关闭订单。常见关单情况包括： - 用户在商户系统提交取消订单请求，商户需执行关单操作。 -
     * 订单超时未支付（超出商户系统设定的可支付时间或下单时的time_expire支付截止时间），商户需进行关单处理。
     */
    @POST("/v3/pay/transactions/out-trade-no/{out_trade_no}/close")
    Void closeOrder(@Path("out_trade_no") String outTradeNo, @Body CloseOrderReq req);

    class QueryOrderByTransactionIdResp {
        /**
         * 【公众账号ID】商户下单时传入的公众账号ID。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】商户下单时传入的商户号。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【微信支付订单号】 微信支付侧订单的唯一标识。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【交易类型】 返回当前订单的交易类型，枚举值： JSAPI：公众号支付、小程序支付 NATIVE：Native支付 APP：APP支付 MICROPAY：付款码支付 MWEB：H5支付 FACEPAY：刷脸支付
         */
        @JsonProperty("trade_type")
        private String tradeType;
        /**
         * 【交易状态】 返回订单当前交易状态。详细业务流转状态处理请参考开发指引-订单状态流转图。枚举值： SUCCESS：支付成功 REFUND：转入退款 NOTPAY：未支付 CLOSED：已关闭
         * REVOKED：已撤销（仅付款码支付会返回） USERPAYING：用户支付中（仅付款码支付会返回） PAYERROR：支付失败…
         */
        @JsonProperty("trade_state")
        private String tradeState;
        /**
         * 【交易状态描述】 对交易状态的详细说明。
         */
        @JsonProperty("trade_state_desc")
        private String tradeStateDesc;
        /**
         * 【银行类型】用户支付方式说明，订单支付成功后返回，格式为银行简码_具体类型(DEBIT借记卡/CREDIT信用卡/ECNY数字人民币)，例如ICBC_DEBIT代表工商银行借记卡，非银行卡支付类型
         * (例如余额/零钱通等)统一为OTHERS，具体请参考《银行类型对照表》。
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 【商户数据包】商户下单时传入的自定义数据包，用户不可见，长度不超过128字符，若下单传入该参数，则订单支付成功后此接口和 支付成功回调通知 以及 交易账单 中会原样返回；若下单未传该参数，则不会返回。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【支付完成时间】 1、定义：用户完成订单支付的时间。该参数在订单支付成功后返回。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yyyy-MM-DD
         * 表示年月日； T 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； TIMEZONE 表示时区（例…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【支付者信息】 订单的支付者信息。
         */
        @JsonProperty("payer")
        private Payer payer;
        /**
         * 【订单金额】 订单金额信息。
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【场景信息】 下单时传入的支付场景描述，若下单传入该参数，则原样返回；若下单未传该参数，则不会返回。
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;
        /**
         * 【优惠功能】 代金券 信息，当订单有使用代金券时，该字段将返回所使用的代金券信息。
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getTradeType() {
            return tradeType;
        }

        public void setTradeType(String tradeType) {
            this.tradeType = tradeType;
        }

        public String getTradeState() {
            return tradeState;
        }

        public void setTradeState(String tradeState) {
            this.tradeState = tradeState;
        }

        public String getTradeStateDesc() {
            return tradeStateDesc;
        }

        public void setTradeStateDesc(String tradeStateDesc) {
            this.tradeStateDesc = tradeStateDesc;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public Payer getPayer() {
            return payer;
        }

        public void setPayer(Payer payer) {
            this.payer = payer;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class Payer {
            /**
             * 【用户标识】用户在商户下单的appid下唯一标识。
             */
            @JsonProperty("openid")
            private String openid;

            public String getOpenid() {
                return openid;
            }

            public void setOpenid(String openid) {
                this.openid = openid;
            }

        }

        class Amount {
            /**
             * 【总金额】订单总金额，单位为分，整型。
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【用户支付金额】用户实际支付金额，整型，单位为分，用户支付金额=总金额-代金券金额。
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【货币类型】固定返回：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【用户支付币种】 订单支付成功后固定返回：CNY，代表人民币。
             */
            @JsonProperty("payer_currency")
            private String payerCurrency;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public String getPayerCurrency() {
                return payerCurrency;
            }

            public void setPayerCurrency(String payerCurrency) {
                this.payerCurrency = payerCurrency;
            }

        }

        class SceneInfo {
            /**
             * 【商户端设备号】 商户下单时传入的商户端设备号（门店号或收银设备ID）。
             */
            @JsonProperty("device_id")
            private String deviceId;

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

        }

        class PromotionDetail {
            /**
             * 【券ID】 代金券id，微信为代金券分配的唯一标识，创券商户调用发放指定批次的代金券时返回的代金券ID coupon_id。
             */
            @JsonProperty("coupon_id")
            private String couponId;
            /**
             * 【优惠名称】 优惠名称，创券商户创建代金券批次时传入的批次名称stock_name。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： 1、GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券； 2、SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】代金券资金类型，优惠活动中代金券的结算资金类型，分为两种类型： 1、CASH：预充值-带有结算资金的代金券，会随订单结算给订单收款商户；
             * 2、NOCASH：免充值-不带有结算资金的代金券，无资金结算给订单收款商户。
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【优惠券面额】代金券优惠的金额。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【活动ID】单张代金券所对应的批次号
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【微信出资】 代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“微信出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contri…
             */
            @JsonProperty("wechatpay_contribute")
            private Long wechatpayContribute;
            /**
             * 【商户出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“商户出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contrib…
             */
            @JsonProperty("merchant_contribute")
            private Long merchantContribute;
            /**
             * 【其他出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“其他出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contrib…
             */
            @JsonProperty("other_contribute")
            private Long otherContribute;
            /**
             * 【优惠币种】 代金券金额所对应的货币种类：固定为：CNY，人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【单品列表】 单品列表。scope为SINGLE（单品优惠）时返回该参数
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public String getCouponId() {
                return couponId;
            }

            public void setCouponId(String couponId) {
                this.couponId = couponId;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getScope() {
                return scope;
            }

            public void setScope(String scope) {
                this.scope = scope;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public Long getWechatpayContribute() {
                return wechatpayContribute;
            }

            public void setWechatpayContribute(Long wechatpayContribute) {
                this.wechatpayContribute = wechatpayContribute;
            }

            public Long getMerchantContribute() {
                return merchantContribute;
            }

            public void setMerchantContribute(Long merchantContribute) {
                this.merchantContribute = merchantContribute;
            }

            public Long getOtherContribute() {
                return otherContribute;
            }

            public void setOtherContribute(Long otherContribute) {
                this.otherContribute = otherContribute;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商品编码】 商品编码。
                 */
                @JsonProperty("goods_id")
                private String goodsId;
                /**
                 * 【商品数量】 商品数量。
                 */
                @JsonProperty("quantity")
                private Long quantity;
                /**
                 * 【商品单价】 商品单价，单位为分。
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;
                /**
                 * 【商品优惠金额】 商品优惠金额。
                 */
                @JsonProperty("discount_amount")
                private Long discountAmount;
                /**
                 * 【商品备注】 商品备注。创券商户在商户平台创建单品券时，若设置了商品备注则会返回。
                 */
                @JsonProperty("goods_remark")
                private String goodsRemark;

                public String getGoodsId() {
                    return goodsId;
                }

                public void setGoodsId(String goodsId) {
                    this.goodsId = goodsId;
                }

                public Long getQuantity() {
                    return quantity;
                }

                public void setQuantity(Long quantity) {
                    this.quantity = quantity;
                }

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

                public Long getDiscountAmount() {
                    return discountAmount;
                }

                public void setDiscountAmount(Long discountAmount) {
                    this.discountAmount = discountAmount;
                }

                public String getGoodsRemark() {
                    return goodsRemark;
                }

                public void setGoodsRemark(String goodsRemark) {
                    this.goodsRemark = goodsRemark;
                }

            }
        }
    }

    class H5PrepayReq {
        /**
         * 【公众账号ID】APPID是微信开放平台(移动应用)或微信公众平台(小程序、公众号)
         * 为开发者的应用程序提供的唯一标识。此处，可以填写这三种类型中的任意一种APPID，但请确保该appid与mchid有绑定关系。详见：普通商户模式开发必要参数说明。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】是由微信支付系统生成并分配给每个商户的唯一标识符。商户号获取方式请参考：普通商户模式开发必要参数说明。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商品描述】商品信息描述，用户微信账单的商品字段中可见(可参考H5支付示例说明-账单示意图)，商户需传递能真实代表商品信息的描述，不能超过127个字符。
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【商户订单号】商户系统内部订单号，要求6-32个字符内，只能是数字、大小写字母_-|* 且在同一个商户号下唯一。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【交易结束时间】 1、定义：支付结束时间是指用户能够完成该笔订单支付的最后时限，并非订单关闭的时间。超过此时间后，用户将无法对该笔订单进行支付。如商户需在超时后关闭订单，请调用关闭订单API接口。
         * 2、格式要求：支付结束时间需遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yy…
         */
        @JsonProperty("time_expire")
        private String timeExpire;
        /**
         * 【商户数据包】商户在创建订单时可传入自定义数据包，该数据对用户不可见，用于存储订单相关的商户自定义信息，其总长度限制在128字符以内。支付成功后查询订单API
         * 和支付成功回调通知均会将此字段返回给商户，并且该字段还会体现在交易账单。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收 支付成功回调通知 的地址，创单时传入，需按照 notify_url填写注意事项 规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【订单优惠标记】 代金券 在创建时可以配置多个订单优惠标记，标记的内容由创券商户自定义设置。详细参考： 创建代金券批次API。 如果代金券有配置订单优惠标记，则必须在该参数传任意一个配置的订单优惠标记才能使用券。
         * 如果代金券没有配置订单优惠标记，则可以不传该参数。 示例： 如有两个活动，活动A设置了两个优惠标记：WXG…
         */
        @JsonProperty("goods_tag")
        private String goodsTag;
        /**
         * 【电子发票入口开放标识】 传入true时，支付成功消息和支付详情页将出现开票入口。需要在微信支付商户平台或微信公众平台开通电子发票功能，传此字段才可生效。 详细参考：电子发票介绍 true：是 false：否
         */
        @JsonProperty("support_fapiao")
        private Boolean supportFapiao;
        /**
         * 【订单金额】订单金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【商品详情】 商品详情描述，该结构去除多余空格换行压缩后，总长度不能超过6144字节。
         */
        @JsonProperty("detail")
        private Detail detail;
        /**
         * 【场景信息】 场景信息
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;
        /**
         * 【结算信息】 结算信息
         */
        @JsonProperty("settle_info")
        private SettleInfo settleInfo;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getTimeExpire() {
            return timeExpire;
        }

        public void setTimeExpire(String timeExpire) {
            this.timeExpire = timeExpire;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getGoodsTag() {
            return goodsTag;
        }

        public void setGoodsTag(String goodsTag) {
            this.goodsTag = goodsTag;
        }

        public Boolean getSupportFapiao() {
            return supportFapiao;
        }

        public void setSupportFapiao(Boolean supportFapiao) {
            this.supportFapiao = supportFapiao;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public Detail getDetail() {
            return detail;
        }

        public void setDetail(Detail detail) {
            this.detail = detail;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }

        public SettleInfo getSettleInfo() {
            return settleInfo;
        }

        public void setSettleInfo(SettleInfo settleInfo) {
            this.settleInfo = settleInfo;
        }


        class Amount {
            /**
             * 【总金额】 订单总金额，单位为分，整型，必须大于0。 示例：1元应填写 100
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【货币类型】符合ISO 4217标准的三位字母代码，固定传：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

        }

        class Detail {
            /**
             * 【订单原价】 1、商户侧一张小票订单可能被分多次支付，订单原价用于记录整张小票的交易金额。 2、当订单原价与支付金额不相等，则不享受优惠。
             * 3、该字段主要用于防止同一张小票分多次支付，以享受多次优惠的情况，正常支付订单不必上传此参数。
             */
            @JsonProperty("cost_price")
            private Long costPrice;
            /**
             * 【商品小票ID】 商家小票ID
             */
            @JsonProperty("invoice_id")
            private String invoiceId;
            /**
             * 【单品列表】 订单商品明细列表，至少传入1条
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public Long getCostPrice() {
                return costPrice;
            }

            public void setCostPrice(Long costPrice) {
                this.costPrice = costPrice;
            }

            public String getInvoiceId() {
                return invoiceId;
            }

            public void setInvoiceId(String invoiceId) {
                this.invoiceId = invoiceId;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商户侧商品编码】 由半角的大小写字母、数字、中划线、下划线中的一种或几种组成。
                 */
                @JsonProperty("merchant_goods_id")
                private String merchantGoodsId;
                /**
                 * 【微信支付商品编码】 微信支付定义的统一商品编号（没有可不传）
                 */
                @JsonProperty("wechatpay_goods_id")
                private String wechatpayGoodsId;
                /**
                 * 【商品名称】 商品的实际名称
                 */
                @JsonProperty("goods_name")
                private String goodsName;
                /**
                 * 【商品数量】 用户购买的数量
                 */
                @JsonProperty("quantity")
                private Long quantity;
                /**
                 * 【商品单价】整型，单位为：分。如果商户有优惠，需传输商户优惠后的单价(例如：用户对一笔100元的订单使用了商场发的纸质优惠券100-50，则活动商品的单价应为原单价-50)
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;

                public String getMerchantGoodsId() {
                    return merchantGoodsId;
                }

                public void setMerchantGoodsId(String merchantGoodsId) {
                    this.merchantGoodsId = merchantGoodsId;
                }

                public String getWechatpayGoodsId() {
                    return wechatpayGoodsId;
                }

                public void setWechatpayGoodsId(String wechatpayGoodsId) {
                    this.wechatpayGoodsId = wechatpayGoodsId;
                }

                public String getGoodsName() {
                    return goodsName;
                }

                public void setGoodsName(String goodsName) {
                    this.goodsName = goodsName;
                }

                public Long getQuantity() {
                    return quantity;
                }

                public void setQuantity(Long quantity) {
                    this.quantity = quantity;
                }

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

            }
        }

        class SceneInfo {
            /**
             * 【用户终端IP】 用户的客户端IP，支持IPv4和IPv6两种格式的IP地址。获取方式详见 获取用户ip指引
             */
            @JsonProperty("payer_client_ip")
            private String payerClientIp;
            /**
             * 【商户端设备号】 商户端设备号（门店号或收银设备ID）。
             */
            @JsonProperty("device_id")
            private String deviceId;
            /**
             * 【商户门店信息】 商户门店信息
             */
            @JsonProperty("store_info")
            private StoreInfo storeInfo;
            /**
             * 【H5场景信息】
             */
            @JsonProperty("h5_info")
            private H5Info h5Info;

            public String getPayerClientIp() {
                return payerClientIp;
            }

            public void setPayerClientIp(String payerClientIp) {
                this.payerClientIp = payerClientIp;
            }

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

            public StoreInfo getStoreInfo() {
                return storeInfo;
            }

            public void setStoreInfo(StoreInfo storeInfo) {
                this.storeInfo = storeInfo;
            }

            public H5Info getH5Info() {
                return h5Info;
            }

            public void setH5Info(H5Info h5Info) {
                this.h5Info = h5Info;
            }


            class StoreInfo {
                /**
                 * 【门店编号】商户侧门店编号，总长度不超过32字符，由商户自定义。
                 */
                @JsonProperty("id")
                private String id;
                /**
                 * 【门店名称】 商户侧门店名称，由商户自定义。
                 */
                @JsonProperty("name")
                private String name;
                /**
                 * 【地区编码】 地区编码，详细请见 省市区编号对照表。
                 */
                @JsonProperty("area_code")
                private String areaCode;
                /**
                 * 【详细地址】 详细的商户门店地址，由商户自定义。
                 */
                @JsonProperty("address")
                private String address;

                public String getId() {
                    return id;
                }

                public void setId(String id) {
                    this.id = id;
                }

                public String getName() {
                    return name;
                }

                public void setName(String name) {
                    this.name = name;
                }

                public String getAreaCode() {
                    return areaCode;
                }

                public void setAreaCode(String areaCode) {
                    this.areaCode = areaCode;
                }

                public String getAddress() {
                    return address;
                }

                public void setAddress(String address) {
                    this.address = address;
                }

            }

            class H5Info {
                /**
                 * 【场景类型】 场景类型，使用H5支付的场景：Wap、iOS、Android
                 */
                @JsonProperty("type")
                private String type;
                /**
                 * 【应用名称】 应用名称
                 */
                @JsonProperty("app_name")
                private String appName;
                /**
                 * 【网站URL】 网站URL
                 */
                @JsonProperty("app_url")
                private String appUrl;
                /**
                 * 【iOS平台BundleID】 iOS平台BundleID
                 */
                @JsonProperty("bundle_id")
                private String bundleId;
                /**
                 * 【Android平台PackageName】 Android平台PackageName
                 */
                @JsonProperty("package_name")
                private String packageName;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getAppName() {
                    return appName;
                }

                public void setAppName(String appName) {
                    this.appName = appName;
                }

                public String getAppUrl() {
                    return appUrl;
                }

                public void setAppUrl(String appUrl) {
                    this.appUrl = appUrl;
                }

                public String getBundleId() {
                    return bundleId;
                }

                public void setBundleId(String bundleId) {
                    this.bundleId = bundleId;
                }

                public String getPackageName() {
                    return packageName;
                }

                public void setPackageName(String packageName) {
                    this.packageName = packageName;
                }

            }
        }

        class SettleInfo {
            /**
             * 【分账标识】订单的分账标识在下单时设置，传入 true 表示在订单支付成功后可进行分账操作。以下是详细说明： 需要分账（传入 true）：
             * 订单收款成功后，资金将被冻结并转入基本账户的不可用余额。商户可通过请求分账API，将收款资金分配给其他商户或用户。完成分账操作后，可通过接口 解冻剩余资金，或在支付成功30天后自动…
             */
            @JsonProperty("profit_sharing")
            private Boolean profitSharing;

            public Boolean getProfitSharing() {
                return profitSharing;
            }

            public void setProfitSharing(Boolean profitSharing) {
                this.profitSharing = profitSharing;
            }

        }
    }

    class H5PrepayResp {
        /**
         * 【支付跳转链接】 h5_url为拉起微信支付收银台的中间页面，商户的H5页面内可通过访问该URL来拉起微信客户端，完成支付，h5_url的有效期为5分钟。超过有效期则需要重新请求下单接口以获取新的h5_url。
         * 注意：微信支付会根据业务实际情况，调整支付跳转链接的长度和参数数量，因此该参数严禁篡改、拆分或截断。若需支付…
         */
        @JsonProperty("h5_url")
        private String h5Url;

        public String getH5Url() {
            return h5Url;
        }

        public void setH5Url(String h5Url) {
            this.h5Url = h5Url;
        }

    }

    class QueryOrderByOutTradeNoResp {
        /**
         * 【公众账号ID】商户下单时传入的公众账号ID。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】商户下单时传入的商户号。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【微信支付订单号】微信支付侧订单的唯一标识，订单支付成功后返回。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【交易类型】返回当前订单的交易类型，枚举值： JSAPI：公众号支付、小程序支付 NATIVE：Native支付 APP：APP支付 MICROPAY：付款码支付 MWEB：H5支付 FACEPAY：刷脸支付
         */
        @JsonProperty("trade_type")
        private String tradeType;
        /**
         * 【交易状态】 交易状态，详细业务流转状态处理请参考开发指引-订单状态流转图。枚举值： SUCCESS：支付成功 REFUND：转入退款 NOTPAY：未支付 CLOSED：已关闭
         * REVOKED：已撤销（仅付款码支付会返回） USERPAYING：用户支付中（仅付款码支付会返回） PAYERROR：支付失败（仅付款码支…
         */
        @JsonProperty("trade_state")
        private String tradeState;
        /**
         * 【交易状态描述】 对交易状态的详细说明。
         */
        @JsonProperty("trade_state_desc")
        private String tradeStateDesc;
        /**
         * 【银行类型】用户支付方式说明，订单支付成功后返回，格式为银行简码_具体类型(DEBIT借记卡/CREDIT信用卡/ECNY数字人民币)，例如ICBC_DEBIT代表工商银行借记卡，非银行卡支付类型
         * (例如余额/零钱通等)统一为OTHERS，具体请参考《 银行类型对照表》。
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 【商户数据包】商户下单时传入的自定义数据包，用户不可见，长度不超过128字符，若下单传入该参数，则订单支付成功后此接口和 支付成功回调通知 以及交易账单中会原样返回；若下单未传该参数，则不会返回。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【支付完成时间】 1、定义：用户完成订单支付的时间。该参数在订单支付成功后返回。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yyyy-MM-DD
         * 表示年月日； T 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； TIMEZONE 表示时区（例…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【支付者信息】订单的支付者信息，订单支付成功后返回。
         */
        @JsonProperty("payer")
        private Payer payer;
        /**
         * 【订单金额】 订单金额信息。
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【场景信息】下单时传入的支付场景描述，若下单传入该参数，则原样返回；若下单未传该参数，则不会返回。
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;
        /**
         * 【优惠功能】 代金券 信息，当订单支付时，有使用代金券时，该字段将返回所使用的代金券信息。
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getTradeType() {
            return tradeType;
        }

        public void setTradeType(String tradeType) {
            this.tradeType = tradeType;
        }

        public String getTradeState() {
            return tradeState;
        }

        public void setTradeState(String tradeState) {
            this.tradeState = tradeState;
        }

        public String getTradeStateDesc() {
            return tradeStateDesc;
        }

        public void setTradeStateDesc(String tradeStateDesc) {
            this.tradeStateDesc = tradeStateDesc;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public Payer getPayer() {
            return payer;
        }

        public void setPayer(Payer payer) {
            this.payer = payer;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class Payer {
            /**
             * 【用户标识】用户在商户下单的appid下唯一标识。
             */
            @JsonProperty("openid")
            private String openid;

            public String getOpenid() {
                return openid;
            }

            public void setOpenid(String openid) {
                this.openid = openid;
            }

        }

        class Amount {
            /**
             * 【总金额】订单总金额，单位为分，整型。
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【用户支付金额】用户实际支付金额，整型，单位为分，用户支付金额=总金额-代金券金额。
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【货币类型】固定返回：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【用户支付币种】 订单支付成功后固定返回：CNY，代表人民币。
             */
            @JsonProperty("payer_currency")
            private String payerCurrency;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public String getPayerCurrency() {
                return payerCurrency;
            }

            public void setPayerCurrency(String payerCurrency) {
                this.payerCurrency = payerCurrency;
            }

        }

        class SceneInfo {
            /**
             * 【商户端设备号】商户下单时传入的商户端设备号（门店号或收银设备ID）。
             */
            @JsonProperty("device_id")
            private String deviceId;

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

        }

        class PromotionDetail {
            /**
             * 【券ID】代金券id，微信为代金券分配的唯一标识，创券商户调用发放指定批次的代金券时返回的代金券ID coupon_id。
             */
            @JsonProperty("coupon_id")
            private String couponId;
            /**
             * 【优惠名称】优惠名称，创券商户创建代金券批次时传入的批次名称stock_name。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： 1、GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券； 2、SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】代金券资金类型，优惠活动中代金券的结算资金类型，分为两种类型： 1、CASH：预充值-带有结算资金的代金券，会随订单结算给订单收款商户；
             * 2、NOCASH：免充值-不带有结算资金的代金券，无资金结算给订单收款商户。
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【优惠券面额】代金券优惠的金额。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【活动ID】单张代金券所对应的批次号
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【微信出资】 代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“微信出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contri…
             */
            @JsonProperty("wechatpay_contribute")
            private Long wechatpayContribute;
            /**
             * 【商户出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“商户出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contrib…
             */
            @JsonProperty("merchant_contribute")
            private Long merchantContribute;
            /**
             * 【其他出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“其他出资类型”时的优惠券面额。 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。
             * 2、在 wechatpay_contribute、merchant_contribute 和 other_contrib…
             */
            @JsonProperty("other_contribute")
            private Long otherContribute;
            /**
             * 【优惠币种】 代金券金额所对应的货币种类：固定为：CNY，人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【单品列表】单品列表。scope为SINGLE（单品优惠）时返回该参数
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public String getCouponId() {
                return couponId;
            }

            public void setCouponId(String couponId) {
                this.couponId = couponId;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getScope() {
                return scope;
            }

            public void setScope(String scope) {
                this.scope = scope;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public Long getWechatpayContribute() {
                return wechatpayContribute;
            }

            public void setWechatpayContribute(Long wechatpayContribute) {
                this.wechatpayContribute = wechatpayContribute;
            }

            public Long getMerchantContribute() {
                return merchantContribute;
            }

            public void setMerchantContribute(Long merchantContribute) {
                this.merchantContribute = merchantContribute;
            }

            public Long getOtherContribute() {
                return otherContribute;
            }

            public void setOtherContribute(Long otherContribute) {
                this.otherContribute = otherContribute;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商品编码】 商品编码。
                 */
                @JsonProperty("goods_id")
                private String goodsId;
                /**
                 * 【商品数量】 商品数量。
                 */
                @JsonProperty("quantity")
                private Long quantity;
                /**
                 * 【商品单价】 商品单价，单位为分。
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;
                /**
                 * 【商品优惠金额】 商品优惠金额。
                 */
                @JsonProperty("discount_amount")
                private Long discountAmount;
                /**
                 * 【商品备注】 商品备注。创券商户在商户平台创建单品券时，若设置了商品备注则会返回。
                 */
                @JsonProperty("goods_remark")
                private String goodsRemark;

                public String getGoodsId() {
                    return goodsId;
                }

                public void setGoodsId(String goodsId) {
                    this.goodsId = goodsId;
                }

                public Long getQuantity() {
                    return quantity;
                }

                public void setQuantity(Long quantity) {
                    this.quantity = quantity;
                }

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

                public Long getDiscountAmount() {
                    return discountAmount;
                }

                public void setDiscountAmount(Long discountAmount) {
                    this.discountAmount = discountAmount;
                }

                public String getGoodsRemark() {
                    return goodsRemark;
                }

                public void setGoodsRemark(String goodsRemark) {
                    this.goodsRemark = goodsRemark;
                }

            }
        }
    }

    class CloseOrderReq {
        /**
         * 【商户号】商户下单时传入的商户号。
         */
        @JsonProperty("mchid")
        private String mchid;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

    }
}
