package io.github.timbersea.pay.score.parking;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 微信支付分停车服务
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayScoreParkingService extends io.github.timbersea.pay.payment.common.WeChatPayRefundApi {

    /**
     * 车辆入场以后，商户调用该接口，创建停车入场信息。
     */
    @POST("/v3/vehicle/parking/parkings")
    CreateParkingEntryResp createParkingEntry(@Body CreateParkingEntryReq req);

    /**
     * 商户通过商户订单号，来查询订单信息
     */
    @GET("/v3/vehicle/transactions/out-trade-no/{out_trade_no}")
    QueryParkingOrderResp queryParkingOrder(@Path("out_trade_no") String outTradeNo);

    /**
     * 该接口仅支持停车场景，商户首先请求查询车牌服务开通信息接口，确认该车牌，是否被该用户开通车主服务，以及车牌具体服务开通状态，包括正常服务，和暂停服务，以及未开通三个状态。
     */
    @GET("/v3/vehicle/parking/services/find")
    QueryParkingServiceResp queryParkingService(@Query("appid") String appid,
                                                @Query("plate_number") String plateNumber,
                                                @Query("openid") String openid,
                                                @Query("plate_color") String plateColor);

    /**
     * 商户请求扣费受理接口，会完成订单受理。微信支付进行异步扣款，支付完成后，会将订单支付结果发送给商户。
     */
    @POST("/v3/vehicle/transactions/parking")
    AcceptParkingDeductionResp acceptParkingDeduction(@Body AcceptParkingDeductionReq req);

    class CreateParkingEntryReq {
        /**
         * 【商户入场ID】商户侧入场标识ID，在同一个商户号下唯一
         */
        @JsonProperty("out_parking_no")
        private String outParkingNo;
        /**
         * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
         */
        @JsonProperty("plate_number")
        private String plateNumber;
        /**
         * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
         */
        @JsonProperty("plate_color")
        private String plateColor;
        /**
         * 【回调通知URL】接受入场状态变更回调通知的URL，注意回调url只接受HTTPS
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【入场时间】入场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
         * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-…
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 【停车场名称】所在停车位车场的名称
         */
        @JsonProperty("parking_name")
        private String parkingName;
        /**
         * 【免费时长】停车场的免费停车时长，单位为秒
         */
        @JsonProperty("free_duration")
        private Long freeDuration;

        public String getOutParkingNo() {
            return outParkingNo;
        }

        public void setOutParkingNo(String outParkingNo) {
            this.outParkingNo = outParkingNo;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getPlateColor() {
            return plateColor;
        }

        public void setPlateColor(String plateColor) {
            this.plateColor = plateColor;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public String getParkingName() {
            return parkingName;
        }

        public void setParkingName(String parkingName) {
            this.parkingName = parkingName;
        }

        public Long getFreeDuration() {
            return freeDuration;
        }

        public void setFreeDuration(Long freeDuration) {
            this.freeDuration = freeDuration;
        }

    }

    class CreateParkingEntryResp {
        /**
         * 【停车入场ID】车主服务为商户分配的入场ID
         */
        @JsonProperty("id")
        private String id;
        /**
         * 【商户入场ID】商户侧入场标识ID，在同一个商户号下唯一
         */
        @JsonProperty("out_parking_no")
        private String outParkingNo;
        /**
         * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
         */
        @JsonProperty("plate_number")
        private String plateNumber;
        /**
         * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
         */
        @JsonProperty("plate_color")
        private String plateColor;
        /**
         * 【入场时间】入场时间，按照使用rfc3339所定义的格式，格式为YYYY-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 【停车场名称】所在停车位车场的名称
         */
        @JsonProperty("parking_name")
        private String parkingName;
        /**
         * 【免费时长】停车场的免费停车时长，单位为秒
         */
        @JsonProperty("free_duration")
        private Long freeDuration;
        /**
         * 【停车入场状态】本次入场车牌的服务状态， NORMAL:正常状态，可以使用微信支付分停车服务， BLOCKED 不可用状态，暂时不可以使用微信支付分停车服务
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【不可用状态描述】block服务状态描述，返回车牌状态为BLOCKED，会返回该字段，描述具体BLOCKED的原因， PAUSE：已暂停微信支付分停车服务； OVERDUE：已授权签约但欠费，不能提供服务,
         * OUT_SERVICE : 车牌未开通微信支付分停车服务， EVALUATION_FAILED 综合评估未通过，…
         */
        @JsonProperty("block_reason")
        private String blockReason;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getOutParkingNo() {
            return outParkingNo;
        }

        public void setOutParkingNo(String outParkingNo) {
            this.outParkingNo = outParkingNo;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getPlateColor() {
            return plateColor;
        }

        public void setPlateColor(String plateColor) {
            this.plateColor = plateColor;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public String getParkingName() {
            return parkingName;
        }

        public void setParkingName(String parkingName) {
            this.parkingName = parkingName;
        }

        public Long getFreeDuration() {
            return freeDuration;
        }

        public void setFreeDuration(Long freeDuration) {
            this.freeDuration = freeDuration;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getBlockReason() {
            return blockReason;
        }

        public void setBlockReason(String blockReason) {
            this.blockReason = blockReason;
        }

    }

    class QueryParkingOrderResp {
        /**
         * 【公众账号ID】AppID是商户在微信申请公众号或移动应用成功后分配的账号ID，登录平台为mp.weixin.qq.com或open.weixin.qq.com
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】微信支付分配的商户号
         */
        @JsonProperty("sp_mchid")
        private String spMchid;
        /**
         * 【服务描述】商户自定义字段，用于交易账单中对扣费服务的描述。
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【订单创建时间】订单成功创建时返回，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【商户订单号】商户系统内部订单号，只能是数字、大小写字母_-*且在同一个商户号下唯一
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【微信支付订单号】微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【交易状态】SUCCESS—支付成功 ACCEPTED—已接收，等待扣款 PAY_FAIL–支付失败(其他原因，如银行返回失败) REFUND—转入退款
         */
        @JsonProperty("trade_state")
        private String tradeState;
        /**
         * 【交易状态描述】对当前订单状态的描述和下一步操作的指引
         */
        @JsonProperty("trade_state_description")
        private String tradeStateDescription;
        /**
         * 【支付完成时间】订单支付完成时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【付款银行】银行类型，采用字符串类型的银行标识。BPA：该笔订单由微信进行垫付
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 【用户是否已还款】枚举值： Y：用户已还款 N：用户未还款 注意：使用此字段前需先确认bank_type字段值为BPA以及 trade_state字段值为SUCCESS。
         */
        @JsonProperty("user_repaid")
        private String userRepaid;
        /**
         * 【附加数据】附加数据，在查询API和支付通知中原样返回，可作为自定义参数使用
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【交易场景】交易场景值，目前支持 ：PARKING：车场停车场景
         */
        @JsonProperty("trade_scene")
        private String tradeScene;
        /**
         * 【停车场景信息】返回信息中的trade_scene为PARKING，返回该场景信息
         */
        @JsonProperty("parking_info")
        private ParkingInfo parkingInfo;
        /**
         * 【支付者信息】支付者信息
         */
        @JsonProperty("payer")
        private Payer payer;
        /**
         * 【订单金额信息】订单金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【优惠信息】优惠信息
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getSpMchid() {
            return spMchid;
        }

        public void setSpMchid(String spMchid) {
            this.spMchid = spMchid;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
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

        public String getTradeState() {
            return tradeState;
        }

        public void setTradeState(String tradeState) {
            this.tradeState = tradeState;
        }

        public String getTradeStateDescription() {
            return tradeStateDescription;
        }

        public void setTradeStateDescription(String tradeStateDescription) {
            this.tradeStateDescription = tradeStateDescription;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getUserRepaid() {
            return userRepaid;
        }

        public void setUserRepaid(String userRepaid) {
            this.userRepaid = userRepaid;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getTradeScene() {
            return tradeScene;
        }

        public void setTradeScene(String tradeScene) {
            this.tradeScene = tradeScene;
        }

        public ParkingInfo getParkingInfo() {
            return parkingInfo;
        }

        public void setParkingInfo(ParkingInfo parkingInfo) {
            this.parkingInfo = parkingInfo;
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

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class ParkingInfo {
            /**
             * 【入场ID】微信支付分停车服务为商户分配的入场ID，商户通过入场通知接口获取入场ID
             */
            @JsonProperty("parking_id")
            private String parkingId;
            /**
             * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
             */
            @JsonProperty("plate_number")
            private String plateNumber;
            /**
             * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
             */
            @JsonProperty("plate_color")
            private String plateColor;
            /**
             * 【入场时间】用户入场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【出场时间】用户出场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【停车场名称】所在停车位车场的名称
             */
            @JsonProperty("parking_name")
            private String parkingName;
            /**
             * 【计费时长】计费的时间长，单位为秒
             */
            @JsonProperty("charging_duration")
            private Long chargingDuration;
            /**
             * 【停车场设备ID】停车场设备ID
             */
            @JsonProperty("device_id")
            private String deviceId;

            public String getParkingId() {
                return parkingId;
            }

            public void setParkingId(String parkingId) {
                this.parkingId = parkingId;
            }

            public String getPlateNumber() {
                return plateNumber;
            }

            public void setPlateNumber(String plateNumber) {
                this.plateNumber = plateNumber;
            }

            public String getPlateColor() {
                return plateColor;
            }

            public void setPlateColor(String plateColor) {
                this.plateColor = plateColor;
            }

            public String getStartTime() {
                return startTime;
            }

            public void setStartTime(String startTime) {
                this.startTime = startTime;
            }

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public String getParkingName() {
                return parkingName;
            }

            public void setParkingName(String parkingName) {
                this.parkingName = parkingName;
            }

            public Long getChargingDuration() {
                return chargingDuration;
            }

            public void setChargingDuration(Long chargingDuration) {
                this.chargingDuration = chargingDuration;
            }

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

        }

        class Payer {
            /**
             * 【用户在AppID下的标识】用户在AppID下的唯一标识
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
             * 【订单金额】订单总金额，单位为分，只能为整数，详见支付金额
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【货币类型】符合ISO 4217标准的三位字母代码，目前只支持人民币：CNY
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【用户实际支付金额】用户实际支付金额，单位为分，只能为整数，详见支付金额
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【折扣】订单折扣
             */
            @JsonProperty("discount_total")
            private Long discountTotal;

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

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public Long getDiscountTotal() {
                return discountTotal;
            }

            public void setDiscountTotal(Long discountTotal) {
                this.discountTotal = discountTotal;
            }

        }

        class PromotionDetail {
            /**
             * 【券ID】券或者立减优惠ID
             */
            @JsonProperty("coupon_id")
            private String couponId;
            /**
             * 【优惠名称】优惠名称
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠范围】GLOBAL-全场代金券， SINGLE-单品优惠
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】枚举值： CASH：充值型代金券 NOCASH：免充值型代金券
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【活动ID】在微信商户后台配置的批次ID
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【优惠券面额】用户享受优惠的金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【微信出资】特指由微信支付商户平台创建的优惠，出资金额等于本项优惠总金额，单位为分
             */
            @JsonProperty("wechatpay_contribute")
            private Long wechatpayContribute;
            /**
             * 【商户出资】特指商户自己创建的优惠，出资金额等于本项优惠总金额，单位为分
             */
            @JsonProperty("merchant_contribute")
            private Long merchantContribute;
            /**
             * 【其他出资】其他出资方出资金额，单位为分
             */
            @JsonProperty("other_contribute")
            private Long otherContribute;
            /**
             * 【优惠币种】CNY：人民币，境内商户号仅支持人民币。
             */
            @JsonProperty("currency")
            private String currency;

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

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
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

        }
    }

    class QueryParkingServiceResp {
        /**
         * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
         */
        @JsonProperty("plate_number")
        private String plateNumber;
        /**
         * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
         */
        @JsonProperty("plate_color")
        private String plateColor;
        /**
         * 【车牌服务开通时间】车牌服务开通时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
         * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。…
         */
        @JsonProperty("service_open_time")
        private String serviceOpenTime;
        /**
         * 【用户标识】用户在商户对应AppID下的唯一标识，此处返回商户请求中的OpenID
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【车牌服务开通状态】车牌服务开通状态， NORMAL 正常服务 PAUSE 暂停服务 OUT_SERVICE 未开通 商户根据状态带用户跳转至对应的微信支付分停车服务小程序页面。 其中NORMAL 和
         * PAUSE状态，可跳转至车牌管理页，进行车牌服务状态管理。OUT_SERVICE状态，可跳转至服务开通页面。
         */
        @JsonProperty("service_state")
        private String serviceState;

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getPlateColor() {
            return plateColor;
        }

        public void setPlateColor(String plateColor) {
            this.plateColor = plateColor;
        }

        public String getServiceOpenTime() {
            return serviceOpenTime;
        }

        public void setServiceOpenTime(String serviceOpenTime) {
            this.serviceOpenTime = serviceOpenTime;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getServiceState() {
            return serviceState;
        }

        public void setServiceState(String serviceState) {
            this.serviceState = serviceState;
        }

    }

    class AcceptParkingDeductionReq {
        /**
         * 【公众账号ID】 AppID是商户在微信申请公众号或移动应用成功后分配的账号ID，登录平台为mp.weixin.qq.com或open.weixin.qq.com
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务描述】商户自定义字段，用于交易账单中对扣费服务的描述。
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【附加数据】附加数据，在查询API和支付通知中原样返回，可作为自定义参数使用
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户订单号】商户系统内部订单号，只能是数字、大小写字母_-*且在同一个商户号下唯一
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【交易场景】交易场景值，目前支持 ：PARKING：车场停车场景
         */
        @JsonProperty("trade_scene")
        private String tradeScene;
        /**
         * 【订单优惠标记】代金券或立减优惠功能的参数，说明详见代金券或立减优惠
         */
        @JsonProperty("goods_tag")
        private String goodsTag;
        /**
         * 【回调通知URL】接受扣款结果异步回调通知的URL，注意回调URL只接受HTTPS
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【分账标识】Y：是，需要分账 N：否，不分账 字母要求大写，不传默认不分账，分账详细说明见直连分账API、服务商分账API文档
         */
        @JsonProperty("profit_sharing")
        private String profitSharing;
        /**
         * 【订单金额】订单金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【停车场景信息】当交易场景为PARKING时，需要在该字段添加停车场景信息
         */
        @JsonProperty("parking_info")
        private ParkingInfo parkingInfo;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getTradeScene() {
            return tradeScene;
        }

        public void setTradeScene(String tradeScene) {
            this.tradeScene = tradeScene;
        }

        public String getGoodsTag() {
            return goodsTag;
        }

        public void setGoodsTag(String goodsTag) {
            this.goodsTag = goodsTag;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getProfitSharing() {
            return profitSharing;
        }

        public void setProfitSharing(String profitSharing) {
            this.profitSharing = profitSharing;
        }

        public Amount getAmount() {
            return amount;
        }

        public void setAmount(Amount amount) {
            this.amount = amount;
        }

        public ParkingInfo getParkingInfo() {
            return parkingInfo;
        }

        public void setParkingInfo(ParkingInfo parkingInfo) {
            this.parkingInfo = parkingInfo;
        }


        class Amount {
            /**
             * 【订单金额】订单总金额，单位为分，只能为整数
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【货币类型】符合ISO 4217标准的三位字母代码，目前只支持人民币：CNY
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

        class ParkingInfo {
            /**
             * 【入场ID】微信支付分停车服务为商户分配的入场ID，商户通过入场通知接口获取入场ID
             */
            @JsonProperty("parking_id")
            private String parkingId;
            /**
             * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
             */
            @JsonProperty("plate_number")
            private String plateNumber;
            /**
             * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
             */
            @JsonProperty("plate_color")
            private String plateColor;
            /**
             * 【入场时间】用户入场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【出场时间】用户出场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【停车场名称】所在停车位车场的名称
             */
            @JsonProperty("parking_name")
            private String parkingName;
            /**
             * 【计费时长】计费的时间长，单位为秒
             */
            @JsonProperty("charging_duration")
            private Long chargingDuration;
            /**
             * 【停车场设备ID】停车场设备ID
             */
            @JsonProperty("device_id")
            private String deviceId;

            public String getParkingId() {
                return parkingId;
            }

            public void setParkingId(String parkingId) {
                this.parkingId = parkingId;
            }

            public String getPlateNumber() {
                return plateNumber;
            }

            public void setPlateNumber(String plateNumber) {
                this.plateNumber = plateNumber;
            }

            public String getPlateColor() {
                return plateColor;
            }

            public void setPlateColor(String plateColor) {
                this.plateColor = plateColor;
            }

            public String getStartTime() {
                return startTime;
            }

            public void setStartTime(String startTime) {
                this.startTime = startTime;
            }

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public String getParkingName() {
                return parkingName;
            }

            public void setParkingName(String parkingName) {
                this.parkingName = parkingName;
            }

            public Long getChargingDuration() {
                return chargingDuration;
            }

            public void setChargingDuration(Long chargingDuration) {
                this.chargingDuration = chargingDuration;
            }

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

        }
    }

    class AcceptParkingDeductionResp {
        /**
         * 【公众账号ID】AppID是商户在微信申请公众号或移动应用成功后分配的账号ID，登录平台为mp.weixin.qq.com或open.weixin.qq.com
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】微信支付分配的商户号
         */
        @JsonProperty("sp_mchid")
        private String spMchid;
        /**
         * 【服务描述】商户自定义字段，用于交易账单中对扣费服务的描述。
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【订单创建时间】订单成功创建时返回，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【商户订单号】商户系统内部订单号，只能是数字、大小写字母_-*且在同一个商户号下唯一
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【微信支付订单号】微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【交易状态】SUCCESS—支付成功 ACCEPTED—已接收，等待扣款 PAY_FAIL–支付失败(其他原因，如银行返回失败) REFUND—转入退款
         */
        @JsonProperty("trade_state")
        private String tradeState;
        /**
         * 【交易状态描述】对当前订单状态的描述和下一步操作的指引
         */
        @JsonProperty("trade_state_description")
        private String tradeStateDescription;
        /**
         * 【支付完成时间】订单支付完成时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如…
         */
        @JsonProperty("success_time")
        private String successTime;
        /**
         * 【付款银行】银行类型，采用字符串类型的银行标识。BPA：该笔订单由微信进行垫付
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 【用户是否已还款】枚举值： Y：用户已还款 N：用户未还款 注意：使用此字段前需先确认bank_type字段值为BPA以及 trade_state字段值为SUCCESS。
         */
        @JsonProperty("user_repaid")
        private String userRepaid;
        /**
         * 【附加数据】附加数据，在查询API和支付通知中原样返回，可作为自定义参数使用
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【交易场景】交易场景值，目前支持 ：PARKING：车场停车场景
         */
        @JsonProperty("trade_scene")
        private String tradeScene;
        /**
         * 【停车场景信息】返回信息中的trade_scene为PARKING，返回该场景信息
         */
        @JsonProperty("parking_info")
        private ParkingInfo parkingInfo;
        /**
         * 【支付者信息】支付者信息
         */
        @JsonProperty("payer")
        private Payer payer;
        /**
         * 【订单金额信息】订单金额信息
         */
        @JsonProperty("amount")
        private Amount amount;
        /**
         * 【优惠信息】优惠信息
         */
        @JsonProperty("promotion_detail")
        private List<PromotionDetail> promotionDetail;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getSpMchid() {
            return spMchid;
        }

        public void setSpMchid(String spMchid) {
            this.spMchid = spMchid;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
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

        public String getTradeState() {
            return tradeState;
        }

        public void setTradeState(String tradeState) {
            this.tradeState = tradeState;
        }

        public String getTradeStateDescription() {
            return tradeStateDescription;
        }

        public void setTradeStateDescription(String tradeStateDescription) {
            this.tradeStateDescription = tradeStateDescription;
        }

        public String getSuccessTime() {
            return successTime;
        }

        public void setSuccessTime(String successTime) {
            this.successTime = successTime;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getUserRepaid() {
            return userRepaid;
        }

        public void setUserRepaid(String userRepaid) {
            this.userRepaid = userRepaid;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getTradeScene() {
            return tradeScene;
        }

        public void setTradeScene(String tradeScene) {
            this.tradeScene = tradeScene;
        }

        public ParkingInfo getParkingInfo() {
            return parkingInfo;
        }

        public void setParkingInfo(ParkingInfo parkingInfo) {
            this.parkingInfo = parkingInfo;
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

        public List<PromotionDetail> getPromotionDetail() {
            return promotionDetail;
        }

        public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
        }


        class ParkingInfo {
            /**
             * 【入场ID】微信支付分停车服务为商户分配的入场ID，商户通过入场通知接口获取入场ID
             */
            @JsonProperty("parking_id")
            private String parkingId;
            /**
             * 【车牌号】车牌号，仅包括省份+车牌，不包括特殊字符。
             */
            @JsonProperty("plate_number")
            private String plateNumber;
            /**
             * 【车牌颜色】车牌颜色 可选取值： BLUE: 蓝色 GREEN: 绿色 YELLOW: 黄色 BLACK: 黑色 WHITE: 白色 LIMEGREEN: 黄绿色
             */
            @JsonProperty("plate_color")
            private String plateColor;
            /**
             * 【入场时间】用户入场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【出场时间】用户出场时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：201…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【停车场名称】所在停车位车场的名称
             */
            @JsonProperty("parking_name")
            private String parkingName;
            /**
             * 【计费时长】计费的时间长，单位为秒
             */
            @JsonProperty("charging_duration")
            private Long chargingDuration;
            /**
             * 【停车场设备ID】停车场设备ID
             */
            @JsonProperty("device_id")
            private String deviceId;

            public String getParkingId() {
                return parkingId;
            }

            public void setParkingId(String parkingId) {
                this.parkingId = parkingId;
            }

            public String getPlateNumber() {
                return plateNumber;
            }

            public void setPlateNumber(String plateNumber) {
                this.plateNumber = plateNumber;
            }

            public String getPlateColor() {
                return plateColor;
            }

            public void setPlateColor(String plateColor) {
                this.plateColor = plateColor;
            }

            public String getStartTime() {
                return startTime;
            }

            public void setStartTime(String startTime) {
                this.startTime = startTime;
            }

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public String getParkingName() {
                return parkingName;
            }

            public void setParkingName(String parkingName) {
                this.parkingName = parkingName;
            }

            public Long getChargingDuration() {
                return chargingDuration;
            }

            public void setChargingDuration(Long chargingDuration) {
                this.chargingDuration = chargingDuration;
            }

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

        }

        class Payer {
            /**
             * 【用户在AppID下的标识】 用户在AppID下的唯一标识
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
             * 【订单金额】订单总金额，单位为分，只能为整数，详见支付金额
             */
            @JsonProperty("total")
            private Long total;
            /**
             * 【货币类型】符合ISO 4217标准的三位字母代码，目前只支持人民币：CNY
             */
            @JsonProperty("currency")
            private String currency;
            /**
             * 【用户实际支付金额】用户实际支付金额，单位为分，只能为整数，详见支付金额
             */
            @JsonProperty("payer_total")
            private Long payerTotal;
            /**
             * 【折扣】订单折扣
             */
            @JsonProperty("discount_total")
            private Long discountTotal;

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

            public Long getPayerTotal() {
                return payerTotal;
            }

            public void setPayerTotal(Long payerTotal) {
                this.payerTotal = payerTotal;
            }

            public Long getDiscountTotal() {
                return discountTotal;
            }

            public void setDiscountTotal(Long discountTotal) {
                this.discountTotal = discountTotal;
            }

        }

        class PromotionDetail {
            /**
             * 【券ID】券或者立减优惠ID
             */
            @JsonProperty("coupon_id")
            private String couponId;
            /**
             * 【优惠名称】优惠名称
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠范围】GLOBAL-全场代金券， SINGLE-单品优惠
             */
            @JsonProperty("scope")
            private String scope;
            /**
             * 【优惠类型】枚举值： CASH：充值型代金券 NOCASH：免充值型代金券
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【活动ID】在微信商户后台配置的批次ID
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【优惠券面额】用户享受优惠的金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【微信出资】特指由微信支付商户平台创建的优惠，出资金额等于本项优惠总金额，单位为分
             */
            @JsonProperty("wechatpay_contribute")
            private Long wechatpayContribute;
            /**
             * 【商户出资】特指商户自己创建的优惠，出资金额等于本项优惠总金额，单位为分
             */
            @JsonProperty("merchant_contribute")
            private Long merchantContribute;
            /**
             * 【其他出资】其他出资方出资金额，单位为分
             */
            @JsonProperty("other_contribute")
            private Long otherContribute;
            /**
             * 【优惠币种】CNY：人民币，境内商户号仅支持人民币。
             */
            @JsonProperty("currency")
            private String currency;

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

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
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

        }
    }
}
