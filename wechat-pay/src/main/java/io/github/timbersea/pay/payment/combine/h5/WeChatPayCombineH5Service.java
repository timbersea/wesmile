package io.github.timbersea.pay.payment.combine.h5;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.util.List;

/**
 * 微信支付 - H5合单支付
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayCombineH5Service extends io.github.timbersea.pay.payment.common.WeChatPayRefundApi,
        io.github.timbersea.pay.payment.common.WeChatPayBillApi {

    /**
     * 未支付状态的订单，合单发起方商户可在无需支付时调用此接口关闭订单。常见关单情况包括： - 用户在商户系统提交取消订单请求，商户需执行关单操作。 -
     * 订单超时未支付（超出商户系统设定的可支付时间或下单时的time_expire支付截止时间），商户需进行关单处理。 注意 此接口只能整单关闭，不支持关闭部分子单，关单的合单发起方商户号、合单商户订单号、子单个数、子…
     */
    @POST("/v3/combine-transactions/out-trade-no/{combine_out_trade_no}/close")
    Void closeCombineOrder(@Path("combine_out_trade_no") String combineOutTradeNo, @Body CloseCombineOrderReq req);

    /**
     * 合单支付下单成功后，合单发起方可调用该接口查询合单订单的交易状态。 注意： 请勿使用非合单支付的查单接口查询合单订单。
     */
    @GET("/v3/combine-transactions/out-trade-no/{combine_out_trade_no}")
    QueryCombineOrderResp queryCombineOrder(@Path("combine_out_trade_no") String combineOutTradeNo);

    /**
     * 用户在商户H5页面选择微信支付后，商户需调用该接口在微信支付下单，生成用于调起支付的H5支付链接（h5_url）。 注意 普通商户模式只支持2-10笔订单进行合单支付。
     */
    @POST("/v3/combine-transactions/h5")
    H5CombinePrepayResp h5CombinePrepay(@Body H5CombinePrepayReq req);

    class CloseCombineOrderReq {
        /**
         * 【合单商户公众账号ID】合单下单时传入的combine_appid。
         */
        @JsonProperty("combine_appid")
        private String combineAppid;
        /**
         * 【商品单信息】商品单列表。
         */
        @JsonProperty("sub_orders")
        private List<String> subOrders;

        public String getCombineAppid() {
            return combineAppid;
        }

        public void setCombineAppid(String combineAppid) {
            this.combineAppid = combineAppid;
        }

        public List<String> getSubOrders() {
            return subOrders;
        }

        public void setSubOrders(List<String> subOrders) {
            this.subOrders = subOrders;
        }

    }

    class QueryCombineOrderResp {
        /**
         * 【合单商户公众账号ID】下单时传入的合单发起方的APPID。
         */
        @JsonProperty("combine_appid")
        private String combineAppid;
        /**
         * 【合单商户号】下单时传入的合单发起方商户号。
         */
        @JsonProperty("combine_mchid")
        private String combineMchid;
        /**
         * 【合单支付者信息】合单订单支付者的信息，支付成功后返回。
         */
        @JsonProperty("combine_payer_info")
        private CombinePayerInfo combinePayerInfo;
        /**
         * 【商品单信息列表】商品单列表。
         */
        @JsonProperty("sub_orders")
        private List<SubOrders> subOrders;
        /**
         * 【场景信息】 下单时传入的支付场景描述，若下单传入该参数，则原样返回；若下单未传该参数，则不会返回。
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;
        /**
         * 【合单商户订单号】下单时传入的合单商户订单号
         */
        @JsonProperty("combine_out_trade_no")
        private String combineOutTradeNo;

        public String getCombineAppid() {
            return combineAppid;
        }

        public void setCombineAppid(String combineAppid) {
            this.combineAppid = combineAppid;
        }

        public String getCombineMchid() {
            return combineMchid;
        }

        public void setCombineMchid(String combineMchid) {
            this.combineMchid = combineMchid;
        }

        public CombinePayerInfo getCombinePayerInfo() {
            return combinePayerInfo;
        }

        public void setCombinePayerInfo(CombinePayerInfo combinePayerInfo) {
            this.combinePayerInfo = combinePayerInfo;
        }

        public List<SubOrders> getSubOrders() {
            return subOrders;
        }

        public void setSubOrders(List<SubOrders> subOrders) {
            this.subOrders = subOrders;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }

        public String getCombineOutTradeNo() {
            return combineOutTradeNo;
        }

        public void setCombineOutTradeNo(String combineOutTradeNo) {
            this.combineOutTradeNo = combineOutTradeNo;
        }


        class CombinePayerInfo {
            /**
             * 【用户标识】实际支付的用户在 combine_appid 下对应的 openid。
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

        class SubOrders {
            /**
             * 【商品单商户号】下单时传入的商品单商户号。
             */
            @JsonProperty("mchid")
            private String mchid;
            /**
             * 【交易类型】 当前订单的交易类型，支付成功后返回，枚举值： JSAPI：JSAPI合单支付、小程序合单支付 NATIVE：Native合单支付 APP：APP合单支付 MWEB：H5合单支付
             */
            @JsonProperty("trade_type")
            private String tradeType;
            /**
             * 【交易状态】交易状态，详细业务流转状态处理请参考开发指引-订单状态流转图。枚举值： SUCCESS：支付成功 NOTPAY：未支付 CLOSED：已关闭
             */
            @JsonProperty("trade_state")
            private String tradeState;
            /**
             * 【银行类型】 用户支付方式，订单支付成功后返回， 1、使用银行卡支付，例如工商银行借记卡，该字段返回 ICBC_DEBIT，更多银行类型请参考《 银行类型对照表》。
             * 2、使用非银行卡支付，例如余额/零钱通等，该字段统一返回 OTHERS。
             */
            @JsonProperty("bank_type")
            private String bankType;
            /**
             * 【商户数据包】商户下单时传入的自定义数据包，用户不可见，长度不超过128字符，若下单传入该参数，则订单支付成功后此接口和 合单订单支付成功回调通知 以及交易账单中会原样返回；若下单未传该参数，则不会返回。
             */
            @JsonProperty("attach")
            private String attach;
            /**
             * 【支付完成时间】 1、定义：用户完成订单支付的时间。该参数在订单支付成功后返回。 2、格式：遵循 rfc3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD
             * 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+…
             */
            @JsonProperty("success_time")
            private String successTime;
            /**
             * 【商品单金额信息】 商品单收款金额信息，订单支付成功后返回。
             */
            @JsonProperty("amount")
            private Amount amount;
            /**
             * 【商品单微信支付订单号】 微信支付侧为每个商品单分配的唯一标识，订单支付成功后返回。
             */
            @JsonProperty("transaction_id")
            private String transactionId;
            /**
             * 【商品单商户订单号】商户下单时传入的商品单商户订单号。
             */
            @JsonProperty("out_trade_no")
            private String outTradeNo;
            /**
             * 【优惠功能】 代金券 信息，当订单支付时，有使用代金券时，该字段将返回所使用的代金券信息。
             */
            @JsonProperty("promotion_detail")
            private List<PromotionDetail> promotionDetail;

            public String getMchid() {
                return mchid;
            }

            public void setMchid(String mchid) {
                this.mchid = mchid;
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

            public Amount getAmount() {
                return amount;
            }

            public void setAmount(Amount amount) {
                this.amount = amount;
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

            public List<PromotionDetail> getPromotionDetail() {
                return promotionDetail;
            }

            public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
                this.promotionDetail = promotionDetail;
            }


            class Amount {
                /**
                 * 【标价金额】商品单的金额，整型，单位为分。
                 */
                @JsonProperty("total_amount")
                private Long totalAmount;
                /**
                 * 【用户支付金额】用户实际支付金额，整型，单位为分； 用户支付金额 = 标价金额 total_amount \- 代金券金额 promotion_detail.amount。
                 */
                @JsonProperty("payer_amount")
                private Long payerAmount;
                /**
                 * 【标价币种】合单下单时传入的标价币种。
                 */
                @JsonProperty("currency")
                private String currency;
                /**
                 * 【用户支付币种】用户实际支付的币种，符合ISO 4217标准的三位字母代码。例如：CNY，代表人民币。
                 */
                @JsonProperty("payer_currency")
                private String payerCurrency;
                /**
                 * 【结算汇率】结算汇率，即标价币种和结算币种的汇率，例如，美元（USD）与人民币（CNY）之间的汇率为6
                 * .5，则汇率值为650000000（汇率值是汇率乘以10的8次方），标价币种和商品单商户号结算币种不一致时才返回。
                 */
                @JsonProperty("settlement_rate")
                private Long settlementRate;

                public Long getTotalAmount() {
                    return totalAmount;
                }

                public void setTotalAmount(Long totalAmount) {
                    this.totalAmount = totalAmount;
                }

                public Long getPayerAmount() {
                    return payerAmount;
                }

                public void setPayerAmount(Long payerAmount) {
                    this.payerAmount = payerAmount;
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

                public Long getSettlementRate() {
                    return settlementRate;
                }

                public void setSettlementRate(Long settlementRate) {
                    this.settlementRate = settlementRate;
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
                 * 【优惠范围】优惠活动中代金券的适用范围，分为两种类型： 1、GLOBAL：全场代金券-以订单整体可优惠的金额为优惠门槛的代金券；
                 * 2、SINGLE：单品优惠-以订单中具体某个单品的总金额为优惠门槛的代金券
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
                 * 【微信出资】 代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“微信出资类型”时的优惠券面额。
                 * 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。 2、在 wechatpay_contribute、merchant_contribute 和
                 * other_contri…
                 */
                @JsonProperty("wechatpay_contribute")
                private Long wechatpayContribute;
                /**
                 * 【商户出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“商户出资类型”时的优惠券面额。
                 * 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。 2、在 wechatpay_contribute、merchant_contribute 和
                 * other_contrib…
                 */
                @JsonProperty("merchant_contribute")
                private Long merchantContribute;
                /**
                 * 【其他出资】代金券有三种出资类型：微信出资、商户出资和其他出资。本参数将返回选择“其他出资类型”时的优惠券面额。
                 * 1、创建代金券后默认为商户出资类型。如需使用其他两种类型，请与相关行业运营进行沟通。 2、在 wechatpay_contribute、merchant_contribute 和
                 * other_contrib…
                 */
                @JsonProperty("other_contribute")
                private Long otherContribute;
                /**
                 * 【优惠币种】 代金券金额所对应的货币种类：固定返回：CNY，代表人民币。
                 */
                @JsonProperty("currency")
                private String currency;
                /**
                 * 【单品列表】 单品列表。scope为SINGLE（单品优惠）时返回该参数。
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
                     * 【商品数量】 用户购买商品的数量。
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
    }

    class H5CombinePrepayReq {
        /**
         * 【合单商户公众账号ID】合单发起方的APPID。APPID是微信开放平台(移动应用)或微信公众平台(小程序、公众号)为开发者的应用程序提供的唯一标识。此处可以填写这三种类型中的任意一种APPID，并确保该
         * combine_appid 与 combine_mchid 有绑定关系。详见：商户号绑定APPID账号操作指南。
         */
        @JsonProperty("combine_appid")
        private String combineAppid;
        /**
         * 【合单商户订单号】合单发起方商户系统内部订单号，要求6~32个字符内，只能是数字、大小写字母_-|*，且在同一个合单商户号下唯一。
         */
        @JsonProperty("combine_out_trade_no")
        private String combineOutTradeNo;
        /**
         * 【合单商户号】 合单发起方的商户号，是由微信支付系统生成并分配给每个商户的唯一标识符，商户号获取方式请参考普通商户模式开发必要参数说明。
         */
        @JsonProperty("combine_mchid")
        private String combineMchid;
        /**
         * 【场景信息】场景信息
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;
        /**
         * 【商品单信息】 商品单列表，一笔合单支付订单可支持2-10笔商品单交易。
         */
        @JsonProperty("sub_orders")
        private List<String> subOrders;
        /**
         * 【支付结束时间】 1、定义：支付结束时间是指用户能够完成该笔订单支付的最后时限，并非订单关闭的时间。超过此时间后，用户将无法对该笔订单进行支付。如商户需在超时后关闭订单，请调用关闭合单订单API接口。
         * 2、格式要求：支付结束时间需遵循rfc3339标准格式： yyyy-MM-DDTHH:mm:ss+TIMEZONE。…
         */
        @JsonProperty("time_expire")
        private String timeExpire;
        /**
         * 【商户回调地址】商户接收合单订单支付成功回调通知的地址，需按照 notify_url填写注意事项 规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;

        public String getCombineAppid() {
            return combineAppid;
        }

        public void setCombineAppid(String combineAppid) {
            this.combineAppid = combineAppid;
        }

        public String getCombineOutTradeNo() {
            return combineOutTradeNo;
        }

        public void setCombineOutTradeNo(String combineOutTradeNo) {
            this.combineOutTradeNo = combineOutTradeNo;
        }

        public String getCombineMchid() {
            return combineMchid;
        }

        public void setCombineMchid(String combineMchid) {
            this.combineMchid = combineMchid;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }

        public List<String> getSubOrders() {
            return subOrders;
        }

        public void setSubOrders(List<String> subOrders) {
            this.subOrders = subOrders;
        }

        public String getTimeExpire() {
            return timeExpire;
        }

        public void setTimeExpire(String timeExpire) {
            this.timeExpire = timeExpire;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }


        class SceneInfo {
            /**
             * 【用户终端IP】用户端实际IP，支持IPv4和IPv6两种格式的IP地址。IP获取请参考 获取用户IP指引
             */
            @JsonProperty("payer_client_ip")
            private String payerClientIp;
            /**
             * 【商户端设备号】 终端设备号(门店号或收银设备ID)
             */
            @JsonProperty("device_id")
            private String deviceId;
            /**
             * 【H5场景信息】H5场景信息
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

            public H5Info getH5Info() {
                return h5Info;
            }

            public void setH5Info(H5Info h5Info) {
                this.h5Info = h5Info;
            }


            class H5Info {
                /**
                 * 【场景类型】 场景类型，使用H5合单支付的场景：Wap、iOS、Android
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
    }

    class H5CombinePrepayResp {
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
}
