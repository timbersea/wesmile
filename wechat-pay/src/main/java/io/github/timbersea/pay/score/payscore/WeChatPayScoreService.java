package io.github.timbersea.pay.score.payscore;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 微信支付分
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayScoreService extends io.github.timbersea.pay.payment.common.WeChatPayRefundApi {

    /**
     * 当用户申请使用服务时，商户可通过此接口申请创建微信支付分订单，创单成功后，订单状态state为CREATED已创建。 注：该接口支持原参重入，相同参数重复调用可以返回成功。
     */
    @POST("/v3/payscore/serviceorder")
    CreateScoreOrderResp createScoreOrder(@Body CreateScoreOrderReq req);

    /**
     * 当支付分订单状态在已创建(state:CREATED)、用户已确认订单(collection.state: USER_CONFIRM)和待支付状态(collection.state: USER_PAYING)
     * 情况下，商户可以取消服务订单，调用接口后会同步返回取消结果，可参考支付分订单状态流转图做业务逻辑处理。 注意： 1.若因网络原因未获取到接口返回内容，商…
     */
    @POST("/v3/payscore/serviceorder/{out_order_no}/cancel")
    CancelScoreOrderResp cancelScoreOrder(@Path("out_order_no") String outOrderNo, @Body CancelScoreOrderReq req);

    /**
     * 当商户创建支付分订单成功后当商户创建支付分订单成功后，可以通过该接口查询订单状态，可参考支付分订单状态流转图做业务逻辑处理。
     */
    @GET("/v3/payscore/serviceorder")
    QueryScoreOrderResp queryScoreOrder(@Query("out_order_no") String outOrderNo,
                                        @Query("service_id") String serviceId, @Query("appid") String appid, @Query("query_id") String queryId);

    /**
     * 订单collection.state为USER_PAYING待支付状态时，商户可调用该接口下调收款金额。 注： 1.先免模式，用户确认订单评估不通过时交了押金/预付款/保证金来使用服务的情况，不支持修改金额。 2
     * .待支付状态的订单，若用户正在通过支付分订单页拉起收银台主动支付或者支付分正在进行自动扣款时，调用修改支付分订单金额API可能会出现"单据正在扣款中…
     */
    @POST("/v3/payscore/serviceorder/{out_order_no}/modify")
    ModifyScoreOrderAmountResp modifyScoreOrderAmount(@Path("out_order_no") String outOrderNo,
                                                      @Body ModifyScoreOrderAmountReq req);

    /**
     * 服务完成后，商户调用本接口，通知微信支付服务已结束(collection.state参数变为USER_PAYING状态，即用户待支付状态)。 注意：
     * 1、在接口参数中，商户需要通过post_payments字段，上传本笔订单实际的付费项目明细，不同的场景有不同的传值要求，详见：post_payments(后付费项目)字段传参说明。 2、完结后微信支付会按照一…
     */
    @POST("/v3/payscore/serviceorder/{out_order_no}/complete")
    CompleteScoreOrderResp completeScoreOrder(@Path("out_order_no") String outOrderNo, @Body CompleteScoreOrderReq req);

    /**
     * 订单collection.state为USER_PAYING待支付状态时，如果用户通过其他渠道支付了，商户可调用该接口将支付分订单改为已完成状态。 注： 1
     * .待支付状态的订单，若用户正在通过支付分订单页拉起收银台主动支付或者支付分正在进行自动扣款时，调用同步支付分订单API可能会出现"单据正在扣款中，请稍后再试"的报错，可等待3min后重试。 2.如果用户通…
     */
    @POST("/v3/payscore/serviceorder/{out_order_no}/sync")
    SyncScoreOrderResp syncScoreOrder(@Path("out_order_no") String outOrderNo, @Body SyncScoreOrderReq req);

    class CreateScoreOrderReq {
        /**
         * 【商户服务订单号】商户系统内部服务订单号，要求32个字符内，只能是数字、大小写字母_-| 且在同一个商户号下唯一。需要开发者特别注意，该参数不可用于申请退款接口中的 out_trade_no 参数。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
        * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，最多100条，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<String> postPayments;
        /**
         * 【商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<String> postDiscounts;
        /**
         * 【服务时间段】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【服务位置】用于描述用户使用服务的地理位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【商户数据包】商户在创建订单时传入的自定义数据包，用户不可见。用于存放订单的商户自定义数据，需要先进行urlencode编码，总长度不超过256字符。确认订单回调和支付成功回调时会回传该字段给商户。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收确认订单回调通知和支付成功回调通知的地址，创单时传入，需按照notify-url填写注意事项规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【是否需要用户确认】固定传true或者不传(不传默认是true)。
         */
        @JsonProperty("need_user_confirm")
        private Boolean needUserConfirm;
        /**
         * 【设备信息】
         */
        @JsonProperty("device")
        private Device device;

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public List<String> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<String> postPayments) {
            this.postPayments = postPayments;
        }

        public List<String> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<String> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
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

        public Boolean getNeedUserConfirm() {
            return needUserConfirm;
        }

        public void setNeedUserConfirm(Boolean needUserConfirm) {
            this.needUserConfirm = needUserConfirm;
        }

        public Device getDevice() {
            return device;
        }

        public void setDevice(Device device) {
            this.device = device;
        }


        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 "OnAccept"。
              * 传入 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 2…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
            * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务开始地点】用户开始使用服务的地点，不超过20个字符。
             */
            @JsonProperty("start_location")
            private String startLocation;
            /**
             * 【服务结束地点】用户结束使用服务的地点，不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getStartLocation() {
                return startLocation;
            }

            public void setStartLocation(String startLocation) {
                this.startLocation = startLocation;
            }

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
             * 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的tot…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class Device {
            /**
             * 【服务开始的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("start_device_id")
            private String startDeviceId;
            /**
             * 【服务结束的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("end_device_id")
            private String endDeviceId;
            /**
             * 【物料URL】 若商户参与政策，则填写微信支付运营给到商家的对应加参后的URL链接；若商家未参与政策，则填写商家自有的URL链接。
             */
            @JsonProperty("materiel_no")
            private String materielNo;

            public String getStartDeviceId() {
                return startDeviceId;
            }

            public void setStartDeviceId(String startDeviceId) {
                this.startDeviceId = startDeviceId;
            }

            public String getEndDeviceId() {
                return endDeviceId;
            }

            public void setEndDeviceId(String endDeviceId) {
                this.endDeviceId = endDeviceId;
            }

            public String getMaterielNo() {
                return materielNo;
            }

            public void setMaterielNo(String materielNo) {
                this.materielNo = materielNo;
            }

        }
    }

    class CreateScoreOrderResp {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
* 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商户服务订单号】商户系统内部服务订单号，要求32个字符内，只能是数字、大小写字母_-| 且在同一个商户号下唯一。需要开发者特别注意，该参数不可用于申请退款接口中的 out_trade_no 参数。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【服务订单状态】表示支付分订单状态 CREATED:商户已创建服务订单 DOING:服务订单进行中 DONE:服务订单完成(终态) REVOKED:商户取消服务订单(终态)
         * EXPIRED:服务订单已失效，"商户已创建服务订单"状态超过30天未变动，则订单失效(终态) 该状态需结合collection.state字段和…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【订单状态说明】此参数用于对服务订单处于DOING状态时的附加说明，非DOIING状态将不会返回该参数。具体状态如下： USER_CONFIRM：用户已确认状态，表示用户成功确认订单后所处状态。
         * MCH_COMPLETE：商户已完结状态，指商户调用完结接口成功后至扣款成功前的状态。 该状态需结合collection.s…
         */
        @JsonProperty("state_description")
        private String stateDescription;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<PostPayments> postPayments;
        /**
         * 【后付费商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<PostDiscounts> postDiscounts;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【服务时间段】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【商户数据包】商户在创建订单时传入的自定义数据包，用户不可见。用于存放订单的商户自定义数据，需要先进行urlencode编码，总长度不超过256字符。确认订单回调和支付成功回调时会回传该字段给商户。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收确认订单回调通知和支付成功回调通知的地址，创单时传入，需按照notify-url填写注意事项规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【跳转微信侧小程序订单数据】创建支付分订单成功后返回，用于拉起支付分小程序确认订单页面，由数字大小写字母_-符号组成，不超过300字符。
         */
        @JsonProperty("package")
        private String packageValue;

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

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateDescription() {
            return stateDescription;
        }

        public void setStateDescription(String stateDescription) {
            this.stateDescription = stateDescription;
        }

        public List<PostPayments> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<PostPayments> postPayments) {
            this.postPayments = postPayments;
        }

        public List<PostDiscounts> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<PostDiscounts> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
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

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getPackageValue() {
            return packageValue;
        }

        public void setPackageValue(String packageValue) {
            this.packageValue = packageValue;
        }


        class PostPayments {
            /**
             * 【付费名称】不能超过20个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【付费金额】付费项目金额，整型，大于等于0(等于0时表示不需要扣费)，单位为分。需严格按照 post_payments(后付费项目)字段传参说明 传参。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【付费说明】对付费项目的详细说明，不超过30个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【付费数量】后付费项目的数量，为整型。相同的后付费项目建议合并计算amount和count
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class PostDiscounts {
            /**
             * 【优惠名称】用于描述优惠项目，不超过20个字符，同一单多个优惠项目名称不可重复。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠说明】用于描述优惠项目使用条件，不超过30个字符。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【优惠金额】优惠金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠数量】整型，用于描述优惠项目使用数量，例如用户使用了两张同一活动优惠券，则count填2。
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】 这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
            * 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的to…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 "OnAccept"。
              * 传入 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 2…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
             * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务开始地点】用户开始使用服务的地点,不超过20个字符。
             */
            @JsonProperty("start_location")
            private String startLocation;
            /**
             * 【服务结束地点】用户结束使用服务的地点，不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getStartLocation() {
                return startLocation;
            }

            public void setStartLocation(String startLocation) {
                this.startLocation = startLocation;
            }

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }
    }

    class CancelScoreOrderReq {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【撤销原因】支付分取消订单原因，长度不能超过50个字符，用户微信收到的取消订单消息通知会展示该字段。
         */
        @JsonProperty("reason")
        private String reason;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

    }

    class CancelScoreOrderResp {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商户订单号】商户系统内部服务订单号，商户在创建支付分接口中填入的out_order_no参数。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;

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

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

    }

    class QueryScoreOrderResp {
        /**
         * 【商户服务订单号】商户系统内部服务订单号，商户在创建支付分接口中填入的out_order_no参数，调用支付分查单接口时out_order_no字段和query_id字段必填一个(不允许都填写或都不填写)。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【服务订单状态】表示支付分订单状态 CREATED:商户已创建服务订单 DOING:服务订单进行中 DONE:服务订单完成(终态) REVOKED:商户取消服务订单(终态)
         * EXPIRED:服务订单已失效，"商户已创建服务订单"状态超过30天未变动，则订单失效(终态) 该状态需结合collection.state字段和…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【订单状态说明】此参数用于对服务订单处于DOING状态时的附加说明，非DOIING状态将不会返回该参数。具体状态如下： USER_CONFIRM：用户已确认状态，表示用户成功确认订单后所处状态。
         * MCH_COMPLETE：商户已完结状态，指商户调用完结接口成功后至扣款成功前的状态。 该状态需结合collection.s…
         */
        @JsonProperty("state_description")
        private String stateDescription;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<PostPayments> postPayments;
        /**
         * 【商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<PostDiscounts> postDiscounts;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
            * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务ID风…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【是否需要收款】订单是否需要收款，固定返回true需收款。
         */
        @JsonProperty("need_collection")
        private Boolean needCollection;
        /**
         * 【收款信息】订单收款信息，仅在调用完结订单后返回(若完结订单 total_amount 等于 0 元，则不返回此字段)。
         */
        @JsonProperty("collection")
        private String collection;
        /**
         * 【服务时间】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private String timeRange;
        /**
         * 【服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【附加数据】商户在创建订单时传入的自定义数据包，用户不可见。用于存放订单的商户自定义数据，需要先进行urlencode编码，总长度不超过256字符。确认订单回调和支付成功回调时会回传该字段给商户。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收确认订单回调通知和支付成功回调通知的地址，创单时传入，需按照notify-url填写注意事项规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【服务商公众号下的用户标识】用户在商户对应appid下的唯一标识。
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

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

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateDescription() {
            return stateDescription;
        }

        public void setStateDescription(String stateDescription) {
            this.stateDescription = stateDescription;
        }

        public List<PostPayments> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<PostPayments> postPayments) {
            this.postPayments = postPayments;
        }

        public List<PostDiscounts> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<PostDiscounts> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public Boolean getNeedCollection() {
            return needCollection;
        }

        public void setNeedCollection(Boolean needCollection) {
            this.needCollection = needCollection;
        }

        public String getCollection() {
            return collection;
        }

        public void setCollection(String collection) {
            this.collection = collection;
        }

        public String getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(String timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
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

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }


        class PostPayments {
            /**
             * 【付费名称】不能超过20个字符，需严格按照 post_payments(后付费项目)字段传参说明 传参。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【付费金额】付费项目金额，整型，大于等于0(等于0时表示不需要扣费)，单位为分。需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【付费说明】对付费项目的详细说明，不超过30个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【付费数量】后付费项目的数量，为整型。相同的后付费项目建议合并计算amount和count
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class PostDiscounts {
            /**
             * 【优惠名称】用于描述优惠项目，不超过20个字符，同一单多个优惠项目名称不可重复。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠说明】用于描述优惠项目使用条件，不超过30个字符。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【优惠金额】优惠金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠数量】整型，用于描述优惠项目使用数量，例如用户使用了两张同一活动优惠券，则count填2。
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
* 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的tot…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class Location {
            /**
             * 【服务开始地点】用户开始使用服务的地点，不超过20个字符。
             */
            @JsonProperty("start_location")
            private String startLocation;
            /**
             * 【服务结束地点】用户结束使用服务的地点，不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getStartLocation() {
                return startLocation;
            }

            public void setStartLocation(String startLocation) {
                this.startLocation = startLocation;
            }

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }
    }

    class ModifyScoreOrderAmountReq {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<String> postPayments;
        /**
         * 【后付费商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<String> postDiscounts;
        /**
         * 【总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
 * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务ID风…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【修改原因】支付分修改订单原因，长度不能超过50个字符。
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 【设备信息】
         */
        @JsonProperty("device")
        private Device device;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public List<String> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<String> postPayments) {
            this.postPayments = postPayments;
        }

        public List<String> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<String> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public Device getDevice() {
            return device;
        }

        public void setDevice(Device device) {
            this.device = device;
        }


        class Device {
            /**
             * 【服务开始的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("start_device_id")
            private String startDeviceId;
            /**
             * 【服务结束的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("end_device_id")
            private String endDeviceId;
            /**
             * 【物料URL】 若商户参与政策，则填写微信支付运营给到商家的对应加参后的URL链接；若商家未参与政策，则填写商家自有的URL链接。
             */
            @JsonProperty("materiel_no")
            private String materielNo;

            public String getStartDeviceId() {
                return startDeviceId;
            }

            public void setStartDeviceId(String startDeviceId) {
                this.startDeviceId = startDeviceId;
            }

            public String getEndDeviceId() {
                return endDeviceId;
            }

            public void setEndDeviceId(String endDeviceId) {
                this.endDeviceId = endDeviceId;
            }

            public String getMaterielNo() {
                return materielNo;
            }

            public void setMaterielNo(String materielNo) {
                this.materielNo = materielNo;
            }

        }
    }

    class ModifyScoreOrderAmountResp {
        /**
         * 【商户服务订单号】商户系统内部服务订单号，商户在创建支付分接口中填入的out_order_no参数。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【服务订单状态】表示支付分订单状态 CREATED:商户已创建服务订单 DOING:服务订单进行中 DONE:服务订单完成(终态) REVOKED:商户取消服务订单(终态)
         * EXPIRED:服务订单已失效，"商户已创建服务订单"状态超过30天未变动，则订单失效(终态) 该状态需结合collection.state字段和…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【订单状态说明】此参数用于对服务订单处于DOING状态时的附加说明，非DOIING状态将不会返回该参数。具体状态如下： USER_CONFIRM：用户已确认状态，表示用户成功确认订单后所处状态。
         * MCH_COMPLETE：商户已完结状态，指商户调用完结接口成功后至扣款成功前的状态。 该状态需结合collection.s…
         */
        @JsonProperty("state_description")
        private String stateDescription;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<PostPayments> postPayments;
        /**
         * 【商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<PostDiscounts> postDiscounts;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
         * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务ID风…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【是否需要收款】订单是否需要收款，固定返回true需收款。
         */
        @JsonProperty("need_collection")
        private Boolean needCollection;
        /**
         * 【收款信息】订单收款信息，仅在调用完结订单后返回(若完结订单 total_amount 等于 0 元，则不返回此字段)。
         */
        @JsonProperty("collection")
        private Collection collection;
        /**
         * 【服务时间】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【附加数据】商户在创建订单时传入的自定义数据包，用户不可见。用于存放订单的商户自定义数据，需要先进行urlencode编码，总长度不超过256字符。确认订单回调和支付成功回调时会回传该字段给商户。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收确认订单回调通知和支付成功回调通知的地址，创单时传入，需按照notify-url填写注意事项规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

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

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateDescription() {
            return stateDescription;
        }

        public void setStateDescription(String stateDescription) {
            this.stateDescription = stateDescription;
        }

        public List<PostPayments> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<PostPayments> postPayments) {
            this.postPayments = postPayments;
        }

        public List<PostDiscounts> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<PostDiscounts> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public Boolean getNeedCollection() {
            return needCollection;
        }

        public void setNeedCollection(Boolean needCollection) {
            this.needCollection = needCollection;
        }

        public Collection getCollection() {
            return collection;
        }

        public void setCollection(Collection collection) {
            this.collection = collection;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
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

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }


        class PostPayments {
            /**
             * 【付费名称】不能超过20个字符，需严格按照不能超过20个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【付费金额】付费项目金额，整型，大于等于0(等于0时表示不需要扣费)，单位为分。需严格按照 post_payments(后付费项目)字段传参说明 传参。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【付费说明】 对付费项目的详细说明，不超过30个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【付费数量】后付费项目的数量，为整型。相同的后付费项目建议合并计算amount和count
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class PostDiscounts {
            /**
             * 【优惠名称】用于描述优惠项目，不超过20个字符，同一单多个优惠项目名称不可重复。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠说明】用于描述优惠项目使用条件，不超过30个字符。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【优惠金额】优惠金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠数量】整型，用于描述优惠项目使用数量，例如用户使用了两张同一活动优惠券，则count填2。
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
             * 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的tot…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class Collection {
            /**
             * 【收款状态】 USER_PAYING：待支付 USER_PAID：已支付 该状态需结合state字段和state_description字段一起判断，具体可参考支付分订单状态流转图。
             */
            @JsonProperty("state")
            private String state;
            /**
             * 【总收款金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
             * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务I…
             */
            @JsonProperty("total_amount")
            private Long totalAmount;
            /**
             * 【待收金额】用户待支付金额，完结成功后收款成功前，等于订单收款总金额total_amount。收款成功后为0。
             */
            @JsonProperty("paying_amount")
            private Long payingAmount;
            /**
             * 【已收金额】用户已支付金额，完结成功后收款成功前为0，收款成功后等于订单收款总金额total_amount。
             */
            @JsonProperty("paid_amount")
            private Long paidAmount;
            /**
             * 【收款明细列表】收款明细列表。
             */
            @JsonProperty("details")
            private List<Details> details;

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

            public Long getTotalAmount() {
                return totalAmount;
            }

            public void setTotalAmount(Long totalAmount) {
                this.totalAmount = totalAmount;
            }

            public Long getPayingAmount() {
                return payingAmount;
            }

            public void setPayingAmount(Long payingAmount) {
                this.payingAmount = payingAmount;
            }

            public Long getPaidAmount() {
                return paidAmount;
            }

            public void setPaidAmount(Long paidAmount) {
                this.paidAmount = paidAmount;
            }

            public List<Details> getDetails() {
                return details;
            }

            public void setDetails(List<Details> details) {
                this.details = details;
            }


            class Details {
                /**
                 * 【收款序号】收款明细编号，从1开始递增
                 */
                @JsonProperty("seq")
                private Long seq;
                /**
                 * 【单笔收款金额】本次实际收款金额
                 */
                @JsonProperty("amount")
                private Long amount;
                /**
                 * 【收款成功渠道】 NEWTON：微信支付分渠道，通过微信支付分渠道自动扣款或用户在支付分订单页主动支付后返回。 MCH：商户渠道，用户通过其他渠道支付后，商户调用同步服务订单信息接口成功后返回。
                 * 该状态需结合state字段和collection.state字段一起判断，具体可参考支付分订单状态流转图。
                 */
                @JsonProperty("paid_type")
                private String paidType;
                /**
                 * 【收款成功时间】支付分订单支付成功时间，yyyyMMddHHmmss格式。
                 */
                @JsonProperty("paid_time")
                private String paidTime;
                /**
                 * 【微信支付交易单号】通过支付分渠道收款成功后返回的微信支付订单号(通过微信支付分渠道自动扣款或用户在支付分订单页主动支付后返回)，等于普通支付接口中的transaction_id，申请退款需使用该单号。
                 */
                @JsonProperty("transaction_id")
                private String transactionId;
                /**
                 * 【优惠功能】优惠功能
                 */
                @JsonProperty("promotion_detail")
                private List<PromotionDetail> promotionDetail;

                public Long getSeq() {
                    return seq;
                }

                public void setSeq(Long seq) {
                    this.seq = seq;
                }

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

                public String getPaidType() {
                    return paidType;
                }

                public void setPaidType(String paidType) {
                    this.paidType = paidType;
                }

                public String getPaidTime() {
                    return paidTime;
                }

                public void setPaidTime(String paidTime) {
                    this.paidTime = paidTime;
                }

                public String getTransactionId() {
                    return transactionId;
                }

                public void setTransactionId(String transactionId) {
                    this.transactionId = transactionId;
                }

                public List<PromotionDetail> getPromotionDetail() {
                    return promotionDetail;
                }

                public void setPromotionDetail(List<PromotionDetail> promotionDetail) {
                    this.promotionDetail = promotionDetail;
                }


                class PromotionDetail {
                    /**
                     * 【券ID】券ID
                     */
                    @JsonProperty("coupon_id")
                    private String couponId;
                    /**
                     * 【优惠名称】优惠名称
                     */
                    @JsonProperty("name")
                    private String name;
                    /**
                     * 【优惠范围】GLOBAL：全场代金券；SINGLE：单品优惠
                     */
                    @JsonProperty("scope")
                    private String scope;
                    /**
                     * 【优惠类型】CASH：充值；NOCASH：免充值。
                     */
                    @JsonProperty("type")
                    private String type;
                    /**
                     * 【优惠券面额】优惠券面额
                     */
                    @JsonProperty("amount")
                    private Long amount;
                    /**
                     * 【活动ID】活动ID，批次ID
                     */
                    @JsonProperty("stock_id")
                    private String stockId;
                    /**
                     * 【微信出资】微信出资
                     */
                    @JsonProperty("wechatpay_contribute")
                    private Long wechatpayContribute;
                    /**
                     * 【商户出资】商户出资
                     */
                    @JsonProperty("merchant_contribute")
                    private Long merchantContribute;
                    /**
                     * 【其他出资】其他出资
                     */
                    @JsonProperty("other_contribute")
                    private Long otherContribute;
                    /**
                     * 【优惠币种】CNY：人民币，境内商户号仅支持人民币
                     */
                    @JsonProperty("currency")
                    private String currency;
                    /**
                     * 【单品列表】单品列表
                     */
                    @JsonProperty("goods_detail")
                    private List<GoodsDetail> goodsDetail;
                    /**
                     * 【商品数量】商品数量
                     */
                    @JsonProperty("quantity")
                    private Long quantity;
                    /**
                     * 【商品价格】商品价格
                     */
                    @JsonProperty("unit_price")
                    private Long unitPrice;
                    /**
                     * 【商品优惠金额】商品优惠金额
                     */
                    @JsonProperty("discount_amount")
                    private Long discountAmount;
                    /**
                     * 【商品备注】商品备注
                     */
                    @JsonProperty("goods_remark")
                    private String goodsRemark;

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


                    class GoodsDetail {
                    }
                }
            }
        }

        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 "OnAccept"。
              * 传入 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 2…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
 * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务开始地点】用户开始使用服务的地点，不超过20个字符。
             */
            @JsonProperty("start_location")
            private String startLocation;
            /**
             * 【服务结束地点】用户结束使用服务的地点，不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getStartLocation() {
                return startLocation;
            }

            public void setStartLocation(String startLocation) {
                this.startLocation = startLocation;
            }

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }
    }

    class CompleteScoreOrderReq {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
        * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，最多100条，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<String> postPayments;
        /**
         * 【商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<String> postDiscounts;
        /**
         * 【总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
         * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务ID风…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【实际服务时间段】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【实际服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【微信支付服务分账标记】支付分订单的分账标识，完结订单时传入true
 * 表示需要进行分账。订单收款成功后，资金将被冻结。商户可请求分账，将订单收款资金分配给其他商户或用户。调用完结分账接口后，剩余资金将解冻；若未进行分账且距离支付完成时间超过30天，资金也会自动解冻。
        * true：需分账 false：不需分账 注：不传默认f…
         */
        @JsonProperty("profit_sharing")
        private Boolean profitSharing;
        /**
         * 【订单优惠标记】代金券在创建时可以配置多个订单优惠标记，标记的内容由创券商户自定义设置。 如果代金券有配置订单优惠标记，则必须在该参数传任意一个配置的订单优惠标记才能使用券。
         * 如果代金券没有配置订单优惠标记，则可以不传该参数。
         */
        @JsonProperty("goods_tag")
        private String goodsTag;
        /**
         * 【设备信息】
         */
        @JsonProperty("device")
        private Device device;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public List<String> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<String> postPayments) {
            this.postPayments = postPayments;
        }

        public List<String> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<String> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
        }

        public Boolean getProfitSharing() {
            return profitSharing;
        }

        public void setProfitSharing(Boolean profitSharing) {
            this.profitSharing = profitSharing;
        }

        public String getGoodsTag() {
            return goodsTag;
        }

        public void setGoodsTag(String goodsTag) {
            this.goodsTag = goodsTag;
        }

        public Device getDevice() {
            return device;
        }

        public void setDevice(Device device) {
            this.device = device;
        }


        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
             * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225 表示 20…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间，若创单传入了该字段且和实际服务结束时间一致(无需修改)则该参数可以不填。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。
             * 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 。 传入 20091225091010 表示 2009…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务结束地点】用户结束使用服务的地点. 不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }

        class Device {
            /**
             * 【服务开始的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("start_device_id")
            private String startDeviceId;
            /**
             * 【服务结束的设备ID】 某一设备在商户对应服务ID下的唯一标识，由商户自行填写，建议采用设备SN值。售货机、充电宝、充电桩等无人自助设备行业必传。
             */
            @JsonProperty("end_device_id")
            private String endDeviceId;
            /**
             * 【物料URL】 若商户参与政策，则填写微信支付运营给到商家的对应加参后的URL链接；若商家未参与政策，则填写商家自有的URL链接。
             */
            @JsonProperty("materiel_no")
            private String materielNo;

            public String getStartDeviceId() {
                return startDeviceId;
            }

            public void setStartDeviceId(String startDeviceId) {
                this.startDeviceId = startDeviceId;
            }

            public String getEndDeviceId() {
                return endDeviceId;
            }

            public void setEndDeviceId(String endDeviceId) {
                this.endDeviceId = endDeviceId;
            }

            public String getMaterielNo() {
                return materielNo;
            }

            public void setMaterielNo(String materielNo) {
                this.materielNo = materielNo;
            }

        }
    }

    class CompleteScoreOrderResp {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见 直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【商户服务订单号】商户系统内部服务订单号，商户在创建支付分接口中填入的out_order_no参数，调用支付分查单接口时out_order_no字段和query_id字段必填一个(不允许都填写或都不填写)。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【服务订单状态】表示支付分订单状态 CREATED:商户已创建服务订单 DOING:服务订单进行中 DONE:服务订单完成(终态) REVOKED:商户取消服务订单(终态)
         * EXPIRED:服务订单已失效，"商户已创建服务订单"状态超过30天未变动，则订单失效(终态) 该状态需结合collection.state字段和…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【订单状态说明】此参数用于对服务订单处于DOING状态时的附加说明，非DOIING状态将不会返回该参数。具体状态如下： USER_CONFIRM：用户已确认状态，表示用户成功确认订单后所处状态。
         * MCH_COMPLETE：商户已完结状态，指商户调用完结接口成功后至扣款成功前的状态。 该状态需结合collection.s…
         */
        @JsonProperty("state_description")
        private String stateDescription;
        /**
         * 【商户收款总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
            * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【后付费项目】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
         */
        @JsonProperty("post_payments")
        private List<PostPayments> postPayments;
        /**
         * 【后付费商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<PostDiscounts> postDiscounts;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【服务时间段】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【是否需要收款】订单是否需要收款，固定返回true需收款。
         */
        @JsonProperty("need_collection")
        private Boolean needCollection;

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

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateDescription() {
            return stateDescription;
        }

        public void setStateDescription(String stateDescription) {
            this.stateDescription = stateDescription;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public List<PostPayments> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<PostPayments> postPayments) {
            this.postPayments = postPayments;
        }

        public List<PostDiscounts> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<PostDiscounts> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Boolean getNeedCollection() {
            return needCollection;
        }

        public void setNeedCollection(Boolean needCollection) {
            this.needCollection = needCollection;
        }


        class PostPayments {
            /**
             * 【付费名称】不能超过20个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【付费金额】付费项目金额，整型，大于等于0(等于0时表示不需要扣费)，单位为分。需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【付费说明】对付费项目的详细说明，不超过30个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【付费数量】后付费项目的数量，为整型。相同的后付费项目建议合并计算amount和count
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class PostDiscounts {
            /**
             * 【优惠名称】用于描述优惠项目，不超过20个字符，同一单多个优惠项目名称不可重复。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠说明】用于描述优惠项目使用条件，不超过30个字符。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【优惠金额】优惠项目金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【优惠数量】整型，用于描述优惠项目使用数量，例如用户使用了两张同一活动优惠券，则count填2。
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
             * 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的tot…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
             * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225 表示 20…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间，若创单传入了该字段且和实际服务结束时间一致(无需修改)则该参数可以不填。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。
             * 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 。 传入 20091225091010 表示 2009…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务结束地点】用户结束使用服务的地点. 不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }
    }

    class SyncScoreOrderReq {
        /**
         * 【公众账号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【场景类型】收款场景，商户固定传“Order_Paid”，表示订单收款成功。
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【内容信息详情】订单的收款信息详情，type=Order_Paid时为必填项。
         */
        @JsonProperty("detail")
        private Detail detail;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Detail getDetail() {
            return detail;
        }

        public void setDetail(Detail detail) {
            this.detail = detail;
        }


        class Detail {
            /**
             * 【收款成功时间】用户通过其他方式支付成功时间，支持yyyyMMddHHmmss和yyyyMMdd两种格式，yyyyMMdd格式时为当天0点0分0秒收款成功。 需满足条件：
            * 商户调用完结接口时间＜paid_time≤商户调用同步订单接口时间+60秒
             */
            @JsonProperty("paid_time")
            private String paidTime;

            public String getPaidTime() {
                return paidTime;
            }

            public void setPaidTime(String paidTime) {
                this.paidTime = paidTime;
            }

        }
    }

    class SyncScoreOrderResp {
        /**
         * 【商户服务订单号】商户系统内部服务订单号，商户在创建支付分接口中填入的out_order_no参数。
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【服务ID】商户支付分服务的唯一标识，由32位数字组成。支付分产品权限审核通过后，微信支付运营会向商户提供该ID。
         */
        @JsonProperty("service_id")
        private String serviceId;
        /**
         * 【服务商公众号ID】是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号)提供的一个唯一标识。
         * 开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见直连商户与AppID账号关联管理。完结订单和取消订单需要和创单传入的appid保持一致。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【服务商商户号】调用支付分创单接口提交的商户号，商户号需开通支付分产品权限，且与appid有绑定关系，详见直连商户与AppID账号关联管理。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【服务信息】用于介绍本订单所提供的服务 ，长度不能超过20个字符(汉字、数字、字母、特殊符号都按照1个字符计算)。
         */
        @JsonProperty("service_introduction")
        private String serviceIntroduction;
        /**
         * 【服务订单状态】表示支付分订单状态 CREATED:商户已创建服务订单 DOING:服务订单进行中 DONE:服务订单完成(终态) REVOKED:商户取消服务订单(终态)
        * EXPIRED:服务订单已失效，"商户已创建服务订单"状态超过30天未变动，则订单失效(终态) 该状态需结合collection.state字段和…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【订单状态说明】此参数用于对服务订单处于DOING状态时的附加说明，非DOIING状态将不会返回该参数。具体状态如下： USER_CONFIRM：用户已确认状态，表示用户成功确认订单后所处状态。
         * MCH_COMPLETE：商户已完结状态，指商户调用完结接口成功后至扣款成功前的状态。 该状态需结合collection.s…
         */
        @JsonProperty("state_description")
        private String stateDescription;
        /**
         * 【后付费项目】调用接口传入的后付费项目
         */
        @JsonProperty("post_payments")
        private List<PostPayments> postPayments;
        /**
         * 【商户优惠】用于展示订单优惠项目明细，最多30条，完结订单时传的收款总金额需满足计算条件(收款总金额=后付费项目amount和-优惠项目amount和)
         */
        @JsonProperty("post_discounts")
        private List<PostDiscounts> postDiscounts;
        /**
         * 【服务风险金】本笔订单的风险金额描述
         */
        @JsonProperty("risk_fund")
        private RiskFund riskFund;
        /**
         * 【总金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
         * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务ID风…
         */
        @JsonProperty("total_amount")
        private Long totalAmount;
        /**
         * 【是否需要收款】调用接口传入的是否需要收款，true：微信支付分代收款 false：无需微信支付分代收款
         */
        @JsonProperty("need_collection")
        private Boolean needCollection;
        /**
         * 【收款信息】订单是否需要收款，固定返回true需收款。
         */
        @JsonProperty("collection")
        private Collection collection;
        /**
         * 【服务时间】用于描述订单的服务开始和结束时间。
         */
        @JsonProperty("time_range")
        private TimeRange timeRange;
        /**
         * 【服务位置】服务使用的开始位置和结束位置
         */
        @JsonProperty("location")
        private Location location;
        /**
         * 【附加数据】商户在创建订单时传入的自定义数据包，用户不可见。用于存放订单的商户自定义数据，需要先进行urlencode编码，总长度不超过256字符。确认订单回调和支付成功回调时会回传该字段给商户。
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【商户回调地址】商户接收确认订单回调通知和支付成功回调通知的地址，创单时传入，需按照notify-url填写注意事项规范填写。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【服务商公众号下的用户标识】用户在商户对应appid下的唯一标识。
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【微信支付服务订单号】支付分订单在微信侧的唯一标识，31位数字，开头由1000000000+年月日组成。
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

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

        public String getServiceIntroduction() {
            return serviceIntroduction;
        }

        public void setServiceIntroduction(String serviceIntroduction) {
            this.serviceIntroduction = serviceIntroduction;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getStateDescription() {
            return stateDescription;
        }

        public void setStateDescription(String stateDescription) {
            this.stateDescription = stateDescription;
        }

        public List<PostPayments> getPostPayments() {
            return postPayments;
        }

        public void setPostPayments(List<PostPayments> postPayments) {
            this.postPayments = postPayments;
        }

        public List<PostDiscounts> getPostDiscounts() {
            return postDiscounts;
        }

        public void setPostDiscounts(List<PostDiscounts> postDiscounts) {
            this.postDiscounts = postDiscounts;
        }

        public RiskFund getRiskFund() {
            return riskFund;
        }

        public void setRiskFund(RiskFund riskFund) {
            this.riskFund = riskFund;
        }

        public Long getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Long totalAmount) {
            this.totalAmount = totalAmount;
        }

        public Boolean getNeedCollection() {
            return needCollection;
        }

        public void setNeedCollection(Boolean needCollection) {
            this.needCollection = needCollection;
        }

        public Collection getCollection() {
            return collection;
        }

        public void setCollection(Collection collection) {
            this.collection = collection;
        }

        public TimeRange getTimeRange() {
            return timeRange;
        }

        public void setTimeRange(TimeRange timeRange) {
            this.timeRange = timeRange;
        }

        public Location getLocation() {
            return location;
        }

        public void setLocation(Location location) {
            this.location = location;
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

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }


        class PostPayments {
            /**
             * 【付费名称】用于展示订单后付费项目明细，商户需要按照所属行业规程传参，详见post_payments(后付费项目)字段传参说明
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【付费金额】付费项目金额，整型，大于等于0(等于0时表示不需要扣费)，单位为分。需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【付费说明】对付费项目的详细说明，不超过30个字符，需严格按照post_payments(后付费项目)字段传参说明传参。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【付费数量】后付费项目的数量，为整型。相同的后付费项目建议合并计算amount和count
             */
            @JsonProperty("count")
            private Long count;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getCount() {
                return count;
            }

            public void setCount(Long count) {
                this.count = count;
            }

        }

        class PostDiscounts {
            /**
             * 【优惠名称】用于描述优惠项目，不超过20个字符，同一单多个优惠项目名称不可重复。
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【优惠说明】用于描述优惠项目使用条件，不超过30个字符。
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【优惠金额】优惠金额
             */
            @JsonProperty("amount")
            private Long amount;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

        }

        class RiskFund {
            /**
             * 【风险名称】 (1)、在先免模式下：只能传以下枚举值： DEPOSIT：代表押金 ADVANCE：代表预付款 CASH_DEPOSIT：代表保证金
             * 示例：若在充电宝场景传入"DEPOSIT"，当用户确认订单后，UI界面会显示“租借充电宝免押金XX元”。 (2)、先享模式：只能传“ESTIMATE_ORDER_COST”…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【风险金额】这笔订单的风险金额，风险金额大小会影响评估，理论上金额越高评估通过率越低，商户按照实际场景传入即可，评估不通过是正常风控拦截。 1、该值为整型，必须>0，单位为分。
* 2、该金额必须小于等于“服务ID风险金额”，“服务ID风险金额”上限具体请与微信支付运营确认。 3、在先免模式下，服务订单结束后，订单的tot…
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【风险说明】用于描述说明该风险金，不能超过30字符。
             */
            @JsonProperty("description")
            private String description;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

        }

        class Collection {
            /**
             * 【收款状态】 USER_PAYING：待支付 USER_PAID：已支付 该状态需结合state字段和state_description字段一起判断，具体可参考支付分订单状态流转图。
             */
            @JsonProperty("state")
            private String state;
            /**
             * 【总收款金额】订单最终收款总金额，整型，单位为分，商户调用完结订单接口和修改订单金额接口传入，受服务ID风险金额上限影响，服务ID风险金额上限具体请与BD确认。
             * 先免模式：total_amount<=创单risk_fund.amount(押金金额)<=服务ID风险金额上限。 先享模式：total_amount<=服务I…
             */
            @JsonProperty("total_amount")
            private Long totalAmount;
            /**
             * 【待收金额】用户待支付金额，完结成功后收款成功前，等于订单收款总金额total_amount。收款成功后为0。
             */
            @JsonProperty("paying_amount")
            private Long payingAmount;
            /**
             * 【已收金额】用户已支付金额，完结成功后收款成功前为0，收款成功后等于订单收款总金额total_amount。
             */
            @JsonProperty("paid_amount")
            private Long paidAmount;
            /**
             * 【收款明细列表】收款明细列表
             */
            @JsonProperty("details")
            private List<Details> details;
            /**
             * 【单笔收款金额】本次实际收款金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【收款成功渠道】 NEWTON：微信支付分渠道，通过微信支付分渠道自动扣款或用户在支付分订单页主动支付后返回。 MCH：商户渠道，用户通过其他渠道支付后，商户调用本接口成功后返回。
             * 该状态需结合state字段和collection.state字段一起判断，具体可参考 支付分订单状态流转图。
             */
            @JsonProperty("paid_type")
            private String paidType;
            /**
             * 【收款成功时间】支付分订单支付成功时间，yyyyMMddHHmmss格式。
             */
            @JsonProperty("paid_time")
            private String paidTime;
            /**
             * 【微信支付交易单号】通过支付分渠道收款成功后返回的微信支付订单号(通过微信支付分渠道自动扣款或用户在支付分订单页主动支付后返回)，等于普通支付接口中的transaction_id， 申请退款 需使用该单号。
             */
            @JsonProperty("transaction_id")
            private String transactionId;

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

            public Long getTotalAmount() {
                return totalAmount;
            }

            public void setTotalAmount(Long totalAmount) {
                this.totalAmount = totalAmount;
            }

            public Long getPayingAmount() {
                return payingAmount;
            }

            public void setPayingAmount(Long payingAmount) {
                this.payingAmount = payingAmount;
            }

            public Long getPaidAmount() {
                return paidAmount;
            }

            public void setPaidAmount(Long paidAmount) {
                this.paidAmount = paidAmount;
            }

            public List<Details> getDetails() {
                return details;
            }

            public void setDetails(List<Details> details) {
                this.details = details;
            }

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

            public String getPaidType() {
                return paidType;
            }

            public void setPaidType(String paidType) {
                this.paidType = paidType;
            }

            public String getPaidTime() {
                return paidTime;
            }

            public void setPaidTime(String paidTime) {
                this.paidTime = paidTime;
            }

            public String getTransactionId() {
                return transactionId;
            }

            public void setTransactionId(String transactionId) {
                this.transactionId = transactionId;
            }


            class Details {
            }
        }

        class TimeRange {
            /**
             * 【服务开始时间】 1、商户提供服务的开始时间。例如，用户今天下单，商户明天提供服务，这里的时间指的是明天。 2、支持格式："yyyyMMddHHmmss"、"yyyyMMdd" 和 "OnAccept"。
              * 传入 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 2…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【服务结束时间】 1、商户提供服务的结束时间。例如，商户明天提供服务，3天后结束服务，这里的时间指的是3天后的时间。 2、支持格式："yyyyMMddHHmmss"和"yyyyMMdd"。 传入
             * 20091225091010 表示 2009 年 12 月 25 日 9 点 10 分 10 秒。 传入 20091225…
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【服务开始时间备注】当有传入服务开始时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("start_time_remark")
            private String startTimeRemark;
            /**
             * 【服务结束时间备注】当有传入服务结束时间时，可添加备注说明，不超过20个字符。
             */
            @JsonProperty("end_time_remark")
            private String endTimeRemark;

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

            public String getStartTimeRemark() {
                return startTimeRemark;
            }

            public void setStartTimeRemark(String startTimeRemark) {
                this.startTimeRemark = startTimeRemark;
            }

            public String getEndTimeRemark() {
                return endTimeRemark;
            }

            public void setEndTimeRemark(String endTimeRemark) {
                this.endTimeRemark = endTimeRemark;
            }

        }

        class Location {
            /**
             * 【服务开始地点】用户开始使用服务的地点，不超过20个字符。
             */
            @JsonProperty("start_location")
            private String startLocation;
            /**
             * 【服务结束地点】用户结束使用服务的地点，不超过20个字符。
             */
            @JsonProperty("end_location")
            private String endLocation;

            public String getStartLocation() {
                return startLocation;
            }

            public void setStartLocation(String startLocation) {
                this.startLocation = startLocation;
            }

            public String getEndLocation() {
                return endLocation;
            }

            public void setEndLocation(String endLocation) {
                this.endLocation = endLocation;
            }

        }
    }
}
