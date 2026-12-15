package io.github.timbersea.pay.payment.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.util.List;

/**
 * 微信支付 - 订单退款
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayRefundApi {

    /**
     * 在交易完成后的一年内（以支付成功时间为起点+365天计算），若因用户或商户方面导致需进行订单退款，商户可通过此接口将支付金额的全部或部分原路退还至用户。详细介绍参考：订单退款-产品介绍。 注意：
     * 1、一笔订单最多支持50次部分退款（若需多次部分退款，请更换商户退款单号并间隔1分钟后再次调用）。 2、在申请退款失败后进行重试时，请务必使用原商户退款单号，以避免…
     */
    @POST("/v3/refund/domestic/refunds")
    RefundResp refund(@Body RefundReq req);

    /**
     * 提交退款申请后，推荐每间隔1分钟调用该接口查询一次退款状态，若超过5分钟仍是退款处理中状态，建议开始逐步衰减查询频率(比如之后间隔5分钟、10分钟、20分钟、30分钟……查询一次)。 1.
     * 退款有一定延时，零钱支付的订单退款一般5分钟内到账，银行卡支付的订单退款一般1-3个工作日到账。 2. 同一商户号查询退款频率限制为300qps，如返回FREQUENCY…
     */
    @GET("/v3/refund/domestic/refunds/{out_refund_no}")
    QueryRefundResp queryRefund(@Path("out_refund_no") String outRefundNo);

    /**
     * 提交退款申请后，退款结果通知或查询退款确认状态为退款异常，可调用此接口发起异常退款处理。支持退款至用户、退款至交易商户银行账户两种处理方式。 注意： 1.
     * 退款至用户时，仅支持以下银行的借记卡：招行、交通银行、农行、建行、工商、中行、平安、浦发、中信、光大、民生、兴业、广发、邮储、宁波银行。 2. 请求频率限制：150qps，即每秒钟正常的申请退款请求次数不…
     */
    @POST("/v3/refund/domestic/refunds/{refund_id}/apply-abnormal-refund")
    ApplyAbnormalRefundResp applyAbnormalRefund(@Path("refund_id") String refundId, @Body ApplyAbnormalRefundReq req);

    class RefundReq {
        /**
         * 【微信支付订单号】微信支付侧订单的唯一标识，订单支付成功后，查询订单和支付成功回调通知会返回该参数。 transaction_id和out_trade_no必须二选一进行传参。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。 transaction_id和out_trade_no必须二选一进行传参。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【商户退款单号】 商户系统内部的退款单号，商户系统内部唯一，只能是数字、大小写字母_-|*@ ，同一商户退款单号多次请求只退一笔。不可超过64个字节数。
         */
        @JsonProperty("out_refund_no")
        private String outRefundNo;
        /**
         * 【退款原因】 若商户传了退款原因，该原因将在下发给用户的退款消息中显示，具体展示可参见 退款通知UI示意图。
         * 请注意：1、该退款原因参数的长度不得超过80个字节；2、当订单退款金额小于等于1元且为部分退款时，退款原因将不会在消息中体现。
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 【退款结果回调url】 异步接收微信支付退款结果通知的回调地址，通知url必须为外网可访问的url，不能携带参数。 如果传了该参数，则商户平台上配置的回调地址（
         * 商户平台-交易中心-退款管理-退款配置）将不会生效，优先回调当前传的这个地址。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【退款资金来源】 若传递此参数则使用对应的资金账户退款。 可选取值： AVAILABLE: 仅对旧资金流商户适用(请参考 旧资金流介绍 区分)，传此枚举指定从可用余额账户出资，否则默认使用未结算资金退款。
         * UNSETTLED: 仅对出行预付押金退款适用，指定从未结算资金出资。
         */
        @JsonProperty("funds_account")
        private String fundsAccount;
        /**
         * 【金额信息】订单退款金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【退款商品】 请填写需要指定退款的商品信息，所指定的商品信息需要与下单时传入的单品列表 goods_detail 中的对应商品信息一致，如无需按照指定商品退款，本字段不填。
         */
        @JsonProperty("goods_detail")
        private List<String> goodsDetail;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getOutRefundNo() {
            return outRefundNo;
        }

        public void setOutRefundNo(String outRefundNo) {
            this.outRefundNo = outRefundNo;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getFundsAccount() {
            return fundsAccount;
        }

        public void setFundsAccount(String fundsAccount) {
            this.fundsAccount = fundsAccount;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public List<String> getGoodsDetail() {
            return goodsDetail;
        }

        public void setGoodsDetail(List<String> goodsDetail) {
            this.goodsDetail = goodsDetail;
        }


        class Amount {
            /**
             * 【退款金额】 退款金额，币种的最小单位，只能为整数，不能超过原订单支付金额。
             */
            @JsonProperty("refund")
            private Long refund;
            /**
             * 【退款出资账户及金额】退款需从指定账户出资时，可传递该参数以指定出资金额（币种最小单位，仅限整数）。 多账户出资退款需满足：1、未开通退款支出分离功能；2、订单为待分账或分账中的分账订单。
             * 传递参数需确保：1、基本账户可用与不可用余额之和等于退款金额；2、账户类型不重复。不符条件将返回错误。
             */
            @JsonProperty("from")
            private List<From> from;
            /**
             * 【原订单金额】 原支付交易的订单总金额，币种的最小单位，只能为整数
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【退款币种】 符合ISO 4217标准的三位字母代码，固定传：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;

            public Long getRefund() {
                return refund;
            }

            public void setRefund(Long refund) {
                this.refund = refund;
            }

            public List<From> getFrom() {
                return from;
            }

            public void setFrom(List<From> from) {
                this.from = from;
            }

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


            class From {
                /**
                 * 【出资账户类型】 退款出资的账户类型。 可选取值： AVAILABLE : 可用余额 UNAVAILABLE : 不可用余额
                 */
                @JsonProperty("account")
                private String account;
                /**
                 * 【出资金额】对应账户出资金额
                 */
                @JsonProperty("amount")
                private Long amount;

                public String getAccount() {
                    return account;
                }

                public void setAccount(String account) {
                    this.account = account;
                }

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

            }
        }
    }

    class RefundResp {
        /**
         * 【微信支付退款单号】申请退款受理成功时，该笔退款单在微信支付侧生成的唯一标识。
         */
        @JsonProperty("refund_id")
        private String refundId;
        /**
         * 【商户退款单号】 商户申请退款时传的商户系统内部退款单号。
         */
        @JsonProperty("out_refund_no")
        private String outRefundNo;
        /**
         * 【微信支付订单号】微信支付侧订单的唯一标识。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【退款渠道】 订单退款渠道 以下枚举： ORIGINAL: 原路退款 BALANCE: 退回到余额 OTHER_BALANCE: 原账户异常退到其他余额账户 OTHER_BANKCARD:
         * 原银行卡异常退到其他银行卡(发起异常退款成功后返回)
         */
        @JsonProperty("channel")
        private String channel;
        /**
         * 【退款入账账户】 取当前退款单的退款入账方，有以下几种情况： 1）退回银行卡：{银行名称}{卡类型} 2）退回支付用户零钱:支付用户零钱 3）退还商户:商户基本账户商户结算银行账户
         * 4）退回支付用户零钱通:支付用户零钱通 5）退回支付用户银行电子账户:支付用户银行电子账户 6）退回支付用户零花钱:支付用户零花钱 7）退…
         */
        @JsonProperty("user_received_account")
        private String userReceivedAccount;
        /**
         * 【退款成功时间】 1、定义：退款成功的时间，该字段在退款状态status为SUCCESS（退款成功）时返回。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。
         * yyyy-MM-DD 表示年月日； T 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； T…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【退款创建时间】 1、定义：提交退款申请成功，微信受理退款申请单的时间。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yyyy-MM-DD 表示年月日； T
         * 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； TIMEZONE 表示时区（例如， +…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【退款状态】退款单的退款处理状态。 SUCCESS: 退款成功 CLOSED: 退款关闭 PROCESSING: 退款处理中 ABNORMAL:
         * 退款异常，退款到银行发现用户的卡作废或者冻结了，导致原路退款银行卡失败，可前往商户平台-交易中心，手动处理此笔退款，可参考： 退款异常的处理，或者通过 发起异常退款 接口进行…
         */
        @JsonProperty("status")
        private String status;
        /**
         * 【资金账户】 退款所使用资金对应的资金账户类型 UNSETTLED: 未结算资金 AVAILABLE: 可用余额 UNAVAILABLE: 不可用余额 OPERATION: 运营账户 BASIC:
         * 基本账户（含可用余额和不可用余额） ECNY_BASIC: 数字人民币基本账户
         */
        @JsonProperty("funds_account")
        private String fundsAccount;
        /**
         * 【金额信息】订单退款金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【优惠退款详情】 订单各个代金券的退款详情，订单使用了代金券且代金券发生退款时返回。
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getRefundId() {
            return refundId;
        }

        public void setRefundId(String refundId) {
            this.refundId = refundId;
        }

        public String getOutRefundNo() {
            return outRefundNo;
        }

        public void setOutRefundNo(String outRefundNo) {
            this.outRefundNo = outRefundNo;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getChannel() {
            return channel;
        }

        public void setChannel(String channel) {
            this.channel = channel;
        }

        public String getUserReceivedAccount() {
            return userReceivedAccount;
        }

        public void setUserReceivedAccount(String userReceivedAccount) {
            this.userReceivedAccount = userReceivedAccount;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getFundsAccount() {
            return fundsAccount;
        }

        public void setFundsAccount(String fundsAccount) {
            this.fundsAccount = fundsAccount;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class Amount {
            /**
             * 【订单金额】 订单总金额，单位为分
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【退款金额】退款金额，单位为分，只能为整数，可以做部分退款，不能超过原订单支付金额。
             */
            @JsonProperty("refund")
            private Long refund;
            /**
             * 【退款出资账户及金额】 退款出资的账户类型及金额信息，若此接口请求时未传该参数，则不会返回。
             */
            @JsonProperty("from")
            private List<From> from;
            /**
             * 【用户实际支付金额】用户现金支付金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，则该金额为用户实际支付的8元。
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【用户退款金额】指用户实际收到的现金退款金额，数据类型为整型，单位为分。例如在一个10元的订单中，用户使用了2元的全场代金券，若商户申请退款5元，则用户将收到4元的现金退款(即该字段所示金额)
             * 和1元的代金券退款。 注：部分退款用户无法继续使用代金券，只有在订单全额退款且代金券未过期的情况下，且全场券属于银行立减金用户才…
             */
            @JsonProperty("payer_refund")
            private Long payerRefund;
            /**
             * 【应结退款金额】 去掉免充值代金券退款金额后的退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，商户申请退款5元，则该金额为 退款金额5元 - 0
             * .5元免充值代金券退款金额 = 4.5元。
             */
            @JsonProperty("settlement_refund")
            private Long settlementRefund;
            /**
             * 【应结订单金额】去除免充值代金券金额后的订单金额，整型，单位为分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，则该金额为 订单金额10元 - 免充值代金券金额1元 = 9元。
             */
            @JsonProperty("settlement_total")
            private Long settlementTotal;
            /**
             * 【优惠退款金额】申请退款后用户收到的代金券退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，商户申请退款5元，用户收到的是4元现金 + 1元代金券退款金额(该字段) 。
             */
            @JsonProperty("discount_refund")
            private Long discountRefund;
            /**
             * 【退款币种】 固定返回：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【手续费退款金额】订单退款时退还的手续费金额，整型，单位为分，例如一笔100元的订单收了0.6元手续费，商户申请退款50元，该金额为等比退还的0.3元手续费。
             */
            @JsonProperty("refund_fee")
            private Long refundFee;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public Long getRefund() {
                return refund;
            }

            public void setRefund(Long refund) {
                this.refund = refund;
            }

            public List<From> getFrom() {
                return from;
            }

            public void setFrom(List<From> from) {
                this.from = from;
            }

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public Long getPayerRefund() {
                return payerRefund;
            }

            public void setPayerRefund(Long payerRefund) {
                this.payerRefund = payerRefund;
            }

            public Long getSettlementRefund() {
                return settlementRefund;
            }

            public void setSettlementRefund(Long settlementRefund) {
                this.settlementRefund = settlementRefund;
            }

            public Long getSettlementTotal() {
                return settlementTotal;
            }

            public void setSettlementTotal(Long settlementTotal) {
                this.settlementTotal = settlementTotal;
            }

            public Long getDiscountRefund() {
                return discountRefund;
            }

            public void setDiscountRefund(Long discountRefund) {
                this.discountRefund = discountRefund;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public Long getRefundFee() {
                return refundFee;
            }

            public void setRefundFee(Long refundFee) {
                this.refundFee = refundFee;
            }


            class From {
                /**
                 * 【出资账户类型】下面枚举值多选一。 枚举值： AVAILABLE : 可用余额 UNAVAILABLE : 不可用余额
                 */
                @JsonProperty("account")
                private String account;
                /**
                 * 【出资金额】 对应账户出资金额，单位为分
                 */
                @JsonProperty("amount")
                private Long amount;

                public String getAccount() {
                    return account;
                }

                public void setAccount(String account) {
                    this.account = account;
                }

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

            }
        }

        class PromotionDetail {
            /**
             * 【券ID】代金券id，单张代金券的编号
             */
            @JsonProperty("promotion_id")
            private String promotionId;
            /**
             * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券； SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】代金券资金类型，优惠活动中代金券的结算资金类型，分为两种类型： CASH：预充值-带有结算资金的代金券，会随订单结算给订单收款商户；
             * NOCASH：免充值-不带有结算资金的代金券，无资金结算给订单收款商户。
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【代金券面额】 代金券优惠的金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠退款金额】 代金券退款的金额
             */
            @JsonProperty("refund_amount")
            private Long refundAmount;
            /**
             * 【退款商品】 指定商品退款时传的退款商品信息。
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public String getPromotionId() {
                return promotionId;
            }

            public void setPromotionId(String promotionId) {
                this.promotionId = promotionId;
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

            public Long getRefundAmount() {
                return refundAmount;
            }

            public void setRefundAmount(Long refundAmount) {
                this.refundAmount = refundAmount;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商户侧商品编码】 申请退款的商户侧商品编码。
                 */
                @JsonProperty("merchant_goods_id")
                private String merchantGoodsId;
                /**
                 * 【微信侧商品编码】 申请退款的微信侧商品编码。（申请退款时没传则不返回）
                 */
                @JsonProperty("wechatpay_goods_id")
                private String wechatpayGoodsId;
                /**
                 * 【商品名称】 申请退款的商品名称。（申请退款时没传则不返回）
                 */
                @JsonProperty("goods_name")
                private String goodsName;
                /**
                 * 【商品单价】申请退款的商品单价。
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;
                /**
                 * 【商品退款金额】申请退款的商品退款金额。
                 */
                @JsonProperty("refund_amount")
                private Long refundAmount;
                /**
                 * 【商品退货数量】申请退款的商品退货数量。
                 */
                @JsonProperty("refund_quantity")
                private Long refundQuantity;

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

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

                public Long getRefundAmount() {
                    return refundAmount;
                }

                public void setRefundAmount(Long refundAmount) {
                    this.refundAmount = refundAmount;
                }

                public Long getRefundQuantity() {
                    return refundQuantity;
                }

                public void setRefundQuantity(Long refundQuantity) {
                    this.refundQuantity = refundQuantity;
                }

            }
        }
    }

    class QueryRefundResp {
        /**
         * 【微信支付退款单号】申请退款受理成功时，该笔退款单在微信支付侧生成的唯一标识。
         */
        @JsonProperty("refund_id")
        private String refundId;
        /**
         * 【商户退款单号】商户 申请退款 时传入的商户系统内部退款单号。
         */
        @JsonProperty("out_refund_no")
        private String outRefundNo;
        /**
         * 【微信支付订单号】微信支付侧订单的唯一标识。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【退款渠道】 订单退款渠道 以下枚举： ORIGINAL: 原路退款 BALANCE: 退回到余额 OTHER_BALANCE: 原账户异常退到其他余额账户 OTHER_BANKCARD:
         * 原银行卡异常退到其他银行卡(发起异常退款成功后返回)
         */
        @JsonProperty("channel")
        private String channel;
        /**
         * 【退款入账账户】 当前退款单的退款入账方，取值有以下几种情况： 1）退回银行卡：{银行名称}{卡类型} 2）退回支付用户零钱:支付用户零钱 3）退还商户:商户基本账户商户结算银行账户
         * 4）退回支付用户零钱通:支付用户零钱通 5）退回支付用户银行电子账户:支付用户银行电子账户 6）退回支付用户零花钱:支付用户零花钱 7）…
         */
        @JsonProperty("user_received_account")
        private String userReceivedAccount;
        /**
         * 【退款成功时间】 1、定义：退款成功的时间，该字段在退款状态status为SUCCESS（退款成功）时返回。
         * 2、格式：遵循rfc3339标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZO…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【退款创建时间】 1、定义：提交退款申请成功，微信受理退款申请单的时间。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yyyy-MM-DD 表示年月日； T
         * 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； TIMEZONE 表示时区（例如， +…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【退款状态】退款单的退款处理状态。 SUCCESS: 退款成功 CLOSED: 退款关闭 PROCESSING: 退款处理中 ABNORMAL:
         * 退款异常，退款到银行发现用户的卡作废或者冻结了，导致原路退款银行卡失败，可前往商户平台-交易中心，手动处理此笔退款，可参考： 退款异常的处理，或者通过 发起异常退款 接口进行…
         */
        @JsonProperty("status")
        private String status;
        /**
         * 【资金账户】 退款所使用资金对应的资金账户类型 UNSETTLED: 未结算资金 AVAILABLE: 可用余额 UNAVAILABLE: 不可用余额 OPERATION: 运营账户 BASIC:
         * 基本账户（含可用余额和不可用余额） ECNY_BASIC: 数字人民币基本账户
         */
        @JsonProperty("funds_account")
        private String fundsAccount;
        /**
         * 【金额信息】订单退款金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【优惠退款详情】 订单各个代金券的退款详情，订单使用了代金券且代金券发生退款时返回。
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getRefundId() {
            return refundId;
        }

        public void setRefundId(String refundId) {
            this.refundId = refundId;
        }

        public String getOutRefundNo() {
            return outRefundNo;
        }

        public void setOutRefundNo(String outRefundNo) {
            this.outRefundNo = outRefundNo;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getChannel() {
            return channel;
        }

        public void setChannel(String channel) {
            this.channel = channel;
        }

        public String getUserReceivedAccount() {
            return userReceivedAccount;
        }

        public void setUserReceivedAccount(String userReceivedAccount) {
            this.userReceivedAccount = userReceivedAccount;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getFundsAccount() {
            return fundsAccount;
        }

        public void setFundsAccount(String fundsAccount) {
            this.fundsAccount = fundsAccount;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class Amount {
            /**
             * 【订单金额】 订单总金额，单位为分
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【退款金额】退款金额，单位为分，只能为整数，可以做部分退款，不能超过原订单支付金额。
             */
            @JsonProperty("refund")
            private Long refund;
            /**
             * 【退款出资账户及金额】 退款出资的账户类型及金额信息，若申请退款时未传该参数，则不会返回。
             */
            @JsonProperty("from")
            private List<From> from;
            /**
             * 【用户实际支付金额】用户现金支付金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，则该金额为用户实际支付的8元。
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【用户退款金额】指用户实际收到的现金退款金额，数据类型为整型，单位为分。例如在一个10元的订单中，用户使用了2元的全场代金券，若商户申请退款5元，则用户将收到4元的现金退款(即该字段所示金额)
             * 和1元的代金券退款。 注：部分退款用户无法继续使用代金券，只有在订单全额退款且代金券未过期的情况下，如果该全场券属于银行立减金用…
             */
            @JsonProperty("payer_refund")
            private Long payerRefund;
            /**
             * 【应结退款金额】去掉免充值代金券退款金额后的退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，商户申请退款5元，则该金额为 退款金额5元 - 0
             * .5元免充值代金券退款金额 = 4.5元。
             */
            @JsonProperty("settlement_refund")
            private Long settlementRefund;
            /**
             * 【应结订单金额】分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，则该金额为 订单金额10元 - 免充值代金券金额1元 = 9元。去除免充值代金券金额后的订单金额，整型，单位为
             */
            @JsonProperty("settlement_total")
            private Long settlementTotal;
            /**
             * 【优惠退款金额】申请退款后用户收到的代金券退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，商户申请退款5元，用户收到的是4元现金 + 1元代金券退款金额(该字段) 。
             */
            @JsonProperty("discount_refund")
            private Long discountRefund;
            /**
             * 【退款币种】 固定返回：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【手续费退款金额】订单退款时退还的手续费金额，整型，单位为分，例如一笔100元的订单收了0.6元手续费，商户申请退款50元，该金额为等比退还的0.3元手续费。
             */
            @JsonProperty("refund_fee")
            private Long refundFee;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public Long getRefund() {
                return refund;
            }

            public void setRefund(Long refund) {
                this.refund = refund;
            }

            public List<From> getFrom() {
                return from;
            }

            public void setFrom(List<From> from) {
                this.from = from;
            }

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public Long getPayerRefund() {
                return payerRefund;
            }

            public void setPayerRefund(Long payerRefund) {
                this.payerRefund = payerRefund;
            }

            public Long getSettlementRefund() {
                return settlementRefund;
            }

            public void setSettlementRefund(Long settlementRefund) {
                this.settlementRefund = settlementRefund;
            }

            public Long getSettlementTotal() {
                return settlementTotal;
            }

            public void setSettlementTotal(Long settlementTotal) {
                this.settlementTotal = settlementTotal;
            }

            public Long getDiscountRefund() {
                return discountRefund;
            }

            public void setDiscountRefund(Long discountRefund) {
                this.discountRefund = discountRefund;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public Long getRefundFee() {
                return refundFee;
            }

            public void setRefundFee(Long refundFee) {
                this.refundFee = refundFee;
            }


            class From {
                /**
                 * 【出资账户类型】下面枚举值多选一。 枚举值： AVAILABLE : 可用余额 UNAVAILABLE : 不可用余额
                 */
                @JsonProperty("account")
                private String account;
                /**
                 * 【出资金额】 对应账户出资金额，单位为分
                 */
                @JsonProperty("amount")
                private Long amount;

                public String getAccount() {
                    return account;
                }

                public void setAccount(String account) {
                    this.account = account;
                }

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

            }
        }

        class PromotionDetail {
            /**
             * 【券ID】代金券id，单张代金券的编号
             */
            @JsonProperty("promotion_id")
            private String promotionId;
            /**
             * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券； SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】代金券资金类型，优惠活动中代金券的结算资金类型，分为两种类型： CASH：预充值-带有结算资金的代金券，会随订单结算给订单收款商户；
             * NOCASH：免充值-不带有结算资金的代金券，无资金结算给订单收款商户。
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【代金券面额】 代金券优惠的金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠退款金额】 代金券退款的金额
             */
            @JsonProperty("refund_amount")
            private Long refundAmount;
            /**
             * 【退款商品】 指定商品退款时传的退款商品信息。
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public String getPromotionId() {
                return promotionId;
            }

            public void setPromotionId(String promotionId) {
                this.promotionId = promotionId;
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

            public Long getRefundAmount() {
                return refundAmount;
            }

            public void setRefundAmount(Long refundAmount) {
                this.refundAmount = refundAmount;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商户侧商品编码】 申请退款的商户侧商品编码。
                 */
                @JsonProperty("merchant_goods_id")
                private String merchantGoodsId;
                /**
                 * 【微信侧商品编码】 申请退款的微信侧商品编码。（申请退款时没传则不返回）
                 */
                @JsonProperty("wechatpay_goods_id")
                private String wechatpayGoodsId;
                /**
                 * 【商品名称】 申请退款的商品名称。（申请退款时没传则不返回）
                 */
                @JsonProperty("goods_name")
                private String goodsName;
                /**
                 * 【商品单价】申请退款的商品单价。
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;
                /**
                 * 【商品退款金额】申请退款的商品退款金额。
                 */
                @JsonProperty("refund_amount")
                private Long refundAmount;
                /**
                 * 【商品退货数量】申请退款的商品退货数量。
                 */
                @JsonProperty("refund_quantity")
                private Long refundQuantity;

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

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

                public Long getRefundAmount() {
                    return refundAmount;
                }

                public void setRefundAmount(Long refundAmount) {
                    this.refundAmount = refundAmount;
                }

                public Long getRefundQuantity() {
                    return refundQuantity;
                }

                public void setRefundQuantity(Long refundQuantity) {
                    this.refundQuantity = refundQuantity;
                }

            }
        }
    }

    class ApplyAbnormalRefundReq {
        /**
         * 【商户退款单号】商户 申请退款 时传入的商户系统内部退款单号。
         */
        @JsonProperty("out_refund_no")
        private String outRefundNo;
        /**
         * 【异常退款处理方式】 可选：退款至用户银行卡、退款至交易商户银行账户 可选取值 USER_BANK_CARD: 退款到用户银行卡 MERCHANT_BANK_CARD: 退款至交易商户银行账户
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【开户银行】 银行类型，采用字符串类型的银行标识，值列表详见 银行类型。仅支持招行、交通银行、农行、建行、工商、中行、平安、浦发、中信、光大、民生、兴业、广发、邮储、宁波银行的借记卡。 若退款至用户此字段必填。
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 【收款银行卡号】用户的银行卡账号，该字段需要使用微信支付公钥加密（推荐），请参考获取微信支付公钥ID
         * 说明以及如何使用微信支付公钥加密敏感字段，也可以使用微信支付平台证书公钥加密，参考平台证书简介与使用说明、如何使用平台证书加密敏感字段 若退款至用户此字段必填。
         */
        @JsonProperty("bank_account")
        private String bankAccount;
        /**
         * 【收款用户姓名】 收款用户姓名，该字段需要使用微信支付公钥加密（推荐），请参考获取微信支付公钥ID
         * 说明以及如何使用微信支付公钥加密敏感字段，也可以使用微信支付平台证书公钥加密，参考平台证书简介与使用说明、如何使用平台证书加密敏感字段 若退款至用户此字段必填。
         */
        @JsonProperty("real_name")
        private String realName;

        public String getOutRefundNo() {
            return outRefundNo;
        }

        public void setOutRefundNo(String outRefundNo) {
            this.outRefundNo = outRefundNo;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getBankAccount() {
            return bankAccount;
        }

        public void setBankAccount(String bankAccount) {
            this.bankAccount = bankAccount;
        }

        public String getRealName() {
            return realName;
        }

        public void setRealName(String realName) {
            this.realName = realName;
        }

    }

    class ApplyAbnormalRefundResp {
        /**
         * 【微信支付退款单号】申请退款受理成功时，该笔退款单在微信支付侧生成的唯一标识。
         */
        @JsonProperty("refund_id")
        private String refundId;
        /**
         * 【商户退款单号】商户 申请退款 时传入的商户系统内部退款单号。
         */
        @JsonProperty("out_refund_no")
        private String outRefundNo;
        /**
         * 【微信支付订单号】微信支付侧订单的唯一标识。
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户订单号】商户下单时传入的商户系统内部订单号。
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【退款渠道】 退款渠道 ORIGINAL: 原路退款 BALANCE: 退回到余额 OTHER_BALANCE: 原账户异常退到其他余额账户 OTHER_BANKCARD: 原银行卡异常退到其他银行卡
         * (发起异常退款成功后返回)
         */
        @JsonProperty("channel")
        private String channel;
        /**
         * 【退款入账账户】 取当前退款单的退款入账方，有以下几种情况： 1）退回银行卡：{银行名称}{卡类型} 2）退回支付用户零钱:支付用户零钱 3）退还商户:商户基本账户商户结算银行账户
         * 4）退回支付用户零钱通:支付用户零钱通 5）退回支付用户银行电子账户:支付用户银行电子账户 6）退回支付用户零花钱:支付用户零花钱 7）退…
         */
        @JsonProperty("user_received_account")
        private String userReceivedAccount;
        /**
         * 【退款成功时间】 1、定义：退款成功的时间，该字段在退款状态status为SUCCESS（退款成功）时返回。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。
         * yyyy-MM-DD 表示年月日； T 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； T…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【退款创建时间】 1、定义：提交退款申请成功，微信受理退款申请单的时间。 2、格式：遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。 yyyy-MM-DD 表示年月日； T
         * 字符用于分隔日期和时间部分； HH:mm:ss 表示具体的时分秒； TIMEZONE 表示时区（例如， +…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【退款状态】 退款单的退款处理状态。 SUCCESS: 退款成功 CLOSED: 退款关闭 PROCESSING: 退款处理中 ABNORMAL:
         * 退款异常，退款到银行发现用户的卡作废或者冻结了，导致原路退款银行卡失败，可前往商户平台-交易中心，手动处理此笔退款，可参考： 退款异常的处理，或者通过该接口处理。 注：状态…
         */
        @JsonProperty("status")
        private String status;
        /**
         * 【资金账户】 退款所使用资金对应的资金账户类型 UNSETTLED: 未结算资金 AVAILABLE: 可用余额 UNAVAILABLE: 不可用余额 OPERATION: 运营账户 BASIC:
         * 基本账户（含可用余额和不可用余额） ECNY_BASIC: 数字人民币基本账户
         */
        @JsonProperty("funds_account")
        private String fundsAccount;
        /**
         * 【金额信息】订单退款金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【优惠退款详情】 订单各个代金券的退款详情，订单使用了代金券且代金券发生退款时返回。
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getRefundId() {
            return refundId;
        }

        public void setRefundId(String refundId) {
            this.refundId = refundId;
        }

        public String getOutRefundNo() {
            return outRefundNo;
        }

        public void setOutRefundNo(String outRefundNo) {
            this.outRefundNo = outRefundNo;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getChannel() {
            return channel;
        }

        public void setChannel(String channel) {
            this.channel = channel;
        }

        public String getUserReceivedAccount() {
            return userReceivedAccount;
        }

        public void setUserReceivedAccount(String userReceivedAccount) {
            this.userReceivedAccount = userReceivedAccount;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getFundsAccount() {
            return fundsAccount;
        }

        public void setFundsAccount(String fundsAccount) {
            this.fundsAccount = fundsAccount;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class Amount {
            /**
             * 【订单金额】 订单总金额，单位为分
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【退款金额】退款金额，单位为分，只能为整数，可以做部分退款，不能超过原订单支付金额。
             */
            @JsonProperty("refund")
            private Long refund;
            /**
             * 【退款出资账户及金额】 退款出资的账户类型及金额信息，若申请退款时未传该参数，则不会返回。
             */
            @JsonProperty("from")
            private List<From> from;
            /**
             * 【用户实际支付金额】用户现金支付金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，则该金额为用户实际支付的8元。
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【用户退款金额】指用户实际收到的现金退款金额，数据类型为整型，单位为分。例如在一个10元的订单中，用户使用了2元的全场代金券，若商户申请退款5元，则用户将收到4元的现金退款(即该字段所示金额)
             * 和1元的代金券退款。 注：部分退款用户无法继续使用代金券，只有在订单全额退款且代金券未过期的情况下，且全场券属于银行立减金用户才…
             */
            @JsonProperty("payer_refund")
            private Long payerRefund;
            /**
             * 【应结退款金额】去掉免充值代金券退款金额后的退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，商户申请退款5元，则该金额为 退款金额5元 - 0
             * .5元免充值代金券退款金额 = 4.5元。
             */
            @JsonProperty("settlement_refund")
            private Long settlementRefund;
            /**
             * 【应结订单金额】去除免充值代金券金额后的订单金额，整型，单位为分，例如10元订单用户使用了2元全场代金券(一张免充值1元 + 一张预充值1元)，则该金额为 订单金额10元 - 免充值代金券金额1元 = 9元。
             */
            @JsonProperty("settlement_total")
            private Long settlementTotal;
            /**
             * 【优惠退款金额】申请退款后用户收到的代金券退款金额，整型，单位为分，例如10元订单用户使用了2元全场代金券，商户申请退款5元，用户收到的是4元现金 + 1元代金券退款金额(该字段) 。
             */
            @JsonProperty("discount_refund")
            private Long discountRefund;
            /**
             * 【退款币种】 固定返回：CNY，代表人民币。
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【手续费退款金额】订单退款时退还的手续费金额，整型，单位为分，例如一笔100元的订单收了0.6元手续费，商户申请退款50元，该金额为等比退还的0.3元手续费。
             */
            @JsonProperty("refund_fee")
            private Long refundFee;

            public Long getTotal() {
                return total;
            }

            public void setTotal(Long total) {
                this.total = total;
            }

            public Long getRefund() {
                return refund;
            }

            public void setRefund(Long refund) {
                this.refund = refund;
            }

            public List<From> getFrom() {
                return from;
            }

            public void setFrom(List<From> from) {
                this.from = from;
            }

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public Long getPayerRefund() {
                return payerRefund;
            }

            public void setPayerRefund(Long payerRefund) {
                this.payerRefund = payerRefund;
            }

            public Long getSettlementRefund() {
                return settlementRefund;
            }

            public void setSettlementRefund(Long settlementRefund) {
                this.settlementRefund = settlementRefund;
            }

            public Long getSettlementTotal() {
                return settlementTotal;
            }

            public void setSettlementTotal(Long settlementTotal) {
                this.settlementTotal = settlementTotal;
            }

            public Long getDiscountRefund() {
                return discountRefund;
            }

            public void setDiscountRefund(Long discountRefund) {
                this.discountRefund = discountRefund;
            }

            public String getCurrency() {
                return currency;
            }

            public void setCurrency(String currency) {
                this.currency = currency;
            }

            public Long getRefundFee() {
                return refundFee;
            }

            public void setRefundFee(Long refundFee) {
                this.refundFee = refundFee;
            }


            class From {
                /**
                 * 【出资账户类型】下面枚举值多选一。 枚举值： AVAILABLE : 可用余额 UNAVAILABLE : 不可用余额
                 */
                @JsonProperty("account")
                private String account;
                /**
                 * 【出资金额】 对应账户出资金额，单位为分
                 */
                @JsonProperty("amount")
                private Long amount;

                public String getAccount() {
                    return account;
                }

                public void setAccount(String account) {
                    this.account = account;
                }

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

            }
        }

        class PromotionDetail {
            /**
             * 【券ID】代金券id，单张代金券的编号
             */
            @JsonProperty("promotion_id")
            private String promotionId;
            /**
             * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券； SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】代金券资金类型，优惠活动中代金券的结算资金类型，分为两种类型： CASH：预充值-带有结算资金的代金券，会随订单结算给订单收款商户；
             * NOCASH：免充值-不带有结算资金的代金券，无资金结算给订单收款商户。
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【代金券面额】 代金券优惠的金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠退款金额】 代金券退款的金额
             */
            @JsonProperty("refund_amount")
            private Long refundAmount;
            /**
             * 【退款商品】 指定商品退款时传的退款商品信息。
             */
            @JsonProperty("goods_detail")
            private List<GoodsDetail> goodsDetail;

            public String getPromotionId() {
                return promotionId;
            }

            public void setPromotionId(String promotionId) {
                this.promotionId = promotionId;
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

            public Long getRefundAmount() {
                return refundAmount;
            }

            public void setRefundAmount(Long refundAmount) {
                this.refundAmount = refundAmount;
            }

            public List<GoodsDetail> getGoodsDetail() {
                return goodsDetail;
            }

            public void setGoodsDetail(List<GoodsDetail> goodsDetail) {
                this.goodsDetail = goodsDetail;
            }


            class GoodsDetail {
                /**
                 * 【商户侧商品编码】 申请退款的商户侧商品编码。
                 */
                @JsonProperty("merchant_goods_id")
                private String merchantGoodsId;
                /**
                 * 【微信侧商品编码】 申请退款的微信侧商品编码。（申请退款时没传则不返回）
                 */
                @JsonProperty("wechatpay_goods_id")
                private String wechatpayGoodsId;
                /**
                 * 【商品名称】 申请退款的商品名称。（申请退款时没传则不返回）
                 */
                @JsonProperty("goods_name")
                private String goodsName;
                /**
                 * 【商品单价】申请退款的商品单价。
                 */
                @JsonProperty("unit_price")
                private Long unitPrice;
                /**
                 * 【商品退款金额】申请退款的商品退款金额。
                 */
                @JsonProperty("refund_amount")
                private Long refundAmount;
                /**
                 * 【商品退货数量】申请退款的商品退货数量。
                 */
                @JsonProperty("refund_quantity")
                private Long refundQuantity;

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

                public Long getUnitPrice() {
                    return unitPrice;
                }

                public void setUnitPrice(Long unitPrice) {
                    this.unitPrice = unitPrice;
                }

                public Long getRefundAmount() {
                    return refundAmount;
                }

                public void setRefundAmount(Long refundAmount) {
                    this.refundAmount = refundAmount;
                }

                public Long getRefundQuantity() {
                    return refundQuantity;
                }

                public void setRefundQuantity(Long refundQuantity) {
                    this.refundQuantity = refundQuantity;
                }

            }
        }
    }
}
