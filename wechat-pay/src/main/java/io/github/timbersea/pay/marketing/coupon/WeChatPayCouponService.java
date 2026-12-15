package io.github.timbersea.pay.marketing.coupon;

import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 代金券
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayCouponService {

    /**
     * 制券成功后，通过调用此接口激活批次，如果是预充值代金券，激活时会从商户账户余额中锁定本批次的营销资金。 接口频率：不区分来源 1000/min 单ip 60/min 接口耗时：1s 幂等规则：接口支持幂等重入
     */
    @POST("/v3/marketing/favor/stocks/{stock_id}/start")
    ActivateCouponStockResp activateCouponStock(@Path("stock_id") String stockId, @Body ActivateCouponStockReq req);

    /**
     * 通过此接口可暂停指定代金券批次。暂停后，该代金券批次暂停发放，用户无法通过任何渠道再领取该批次的券。 接口频率：不区分来源 1000/min 单ip 60/min 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @POST("/v3/marketing/favor/stocks/{stock_id}/pause")
    PauseCouponStockResp pauseCouponStock(@Path("stock_id") String stockId, @Body PauseCouponStockReq req);

    /**
     * 通过此接口可重启指定代金券批次。重启后，该代金券批次可以再次发放。 接口频率：不区分来源 1000/min 单ip 60/min 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @POST("/v3/marketing/favor/stocks/{stock_id}/restart")
    RestartCouponStockResp restartCouponStock(@Path("stock_id") String stockId, @Body RestartCouponStockReq req);

    /**
     * 商户可以通过调用此接口创建微信支付代金券批次，包括预充值&免充值代金券；创建完成后将获得代金券批次id，将可用于各个营销场景的活动投放。 接口频率：单个商户号调用频率60/min，所有商户号调用频率为1000/min
     * 接口耗时：500ms
     */
    @POST("/v3/marketing/favor/coupon-stocks")
    CreateCouponStockResp createCouponStock(@Body CreateCouponStockReq req);

    /**
     * 通过此接口可查询批次信息，包括批次的配置信息以及批次概况数据。 注意：该接口支持批次创建商户号与批次发放商户调用 接口频率：不区分来源 1000/s 单ip 500/s 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @GET("/v3/marketing/favor/stocks/{stock_id}")
    QueryCouponStockResp queryCouponStock(@Path("stock_id") String stockId,
                                          @Query("stock_creator_mchid") String stockCreatorMchid);

    /**
     * 通过调用此接口可查询批次的可用商户号，判断券是否在某商户号可用，来决定是否展示。 接口频率：不区分来源 1000/min，单ip 200/min 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @GET("/v3/marketing/favor/stocks/{stock_id}/merchants")
    QueryCouponStockMerchantsResp queryCouponStockMerchants(@Path("stock_id") String stockId,
                                                            @Query("offset") Long offset, @Query("limit") Long limit, @Query("stock_creator_mchid") String stockCreatorMchid);

    /**
     * 通过此接口可查询多个批次的信息，包括批次的配置信息以及批次概况数据。 接口频率： 不区分来源 1000/s 单ip 500/s 接口耗时： 1S 幂等规则： 接口支持幂等重入
     */
    @GET("/v3/marketing/favor/stocks")
    QueryCouponStocksResp queryCouponStocks(@Query("offset") Long offset, @Query("limit") Long limit, @Query(
            "stock_creator_mchid") String stockCreatorMchid, @Query("create_start_time") String createStartTime,
                                            @Query("create_end_time") String createEndTime, @Query("status") String status);

    /**
     * 商户平台/API完成制券后，可使用发放代金券接口发券。通过调用此接口可发放指定批次给指定用户，发券场景可以是小程序、H5、APP等。 注意： 1.
     * 商户可在H5活动页面、商户小程序、商户APP等自有场景内调用该接口完成发券，商户默认只允许发放本商户号（调用发券接口的商户号）创建的代金券，如需发放其他商户商户创建的代金券，请参考 常见问题 Q1。 2. 跨商户…
     */
    @POST("/v3/marketing/favor/users/{openid}/coupons")
    IssueCouponResp issueCoupon(@Path("openid") String openid, @Body IssueCouponReq req);

    /**
     * 通过此接口查询营销事件通知的回调URL地址 接口频率： 2000QPS
     */
    @GET("/v3/marketing/favor/callbacks")
    GetCouponCallbackResp getCouponCallback(@Query("mchid") String mchid);

    /**
     * 可通过该接口查询用户在某商户号可用的全部券，可用于商户的小程序/H5
* 中，用户"我的代金券"或"提交订单页"展示优惠信息。无法查询到微信支付立减金。本接口查不到用户的微信支付立减金（又称“全平台通用券”），即在所有商户都可以使用的券，例如：摇摇乐红包；当按可用商户号查询时，无法查询用户已经核销的券 接口频率：不区分来源 2000/s 单ip 500/s 接口耗…
     */
    @GET("/v3/marketing/favor/users/{openid}/coupons")
    QueryUserCouponsResp queryUserCoupons(@Path("openid") String openid, @Query("appid") String appid, @Query(
            "stock_id") String stockId, @Query("status") String status, @Query("business_type") String businessType,
                                          @Query("creator_mchid") String creatorMchid, @Query("available_mchid") String availableMchid, @Query(
                     "offset") Long offset, @Query("limit") Long limit);

    /**
     * 通过此接口可查询批次的可用商品编码，判断券是否可用于某些商品，来决定是否展示。 接口频率：不区分来源 1000/min，单ip 200/min 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @GET("/v3/marketing/favor/stocks/{stock_id}/items")
    QueryCouponStockItemsResp queryCouponStockItems(@Path("stock_id") String stockId, @Query("offset") Long offset,
     @Query("limit") Long limit, @Query("stock_creator_mchid") String stockCreatorMchid);

    /**
     * 可获取到某批次的核销明细数据，包括订单号、单品信息、银行流水号等，用于对账/数据分析。 注意： 1. 账单文件的下载地址的有效时间为30s。 2.
     * 强烈建议商户将实际账单文件的哈希值和之前从接口获取到的哈希值进行比对，以确认数据的完整性。 3. 该接口响应的信息请求头中不包含微信接口响应的签名值，因此需要跳过验签的流程。 4. 该接口需要活动结束后次日10点…
     */
    @GET("/v3/marketing/favor/stocks/{stock_id}/use-flow")
    DownloadCouponUseFlowResp downloadCouponUseFlow(@Path("stock_id") String stockId);

    /**
     * 通过此接口可查询代金券信息，包括代金券的基础信息、状态。 注意：该接口支持批次创建商户号与批次发放商户调用 接口频率：不区分来源 1000/s， 单ip 500/s 接口耗时：1S 幂等规则：接口支持幂等重入
     */
    @GET("/v3/marketing/favor/users/{openid}/coupons/{coupon_id}")
    QueryCouponDetailResp queryCouponDetail(@Path("openid") String openid, @Path("coupon_id") String couponId,
     @Query("appid") String appid);

    /**
     * 可获取到某批次的退款明细数据，包括订单号、单品信息、银行流水号等，用于对账/数据分析。 注意： 1. 账单文件的下载地址的有效时间为30s。 2.
     * 强烈建议商户将实际账单文件的哈希值和之前从接口获取到的哈希值进行比对，以确认数据的完整性。 3. 该接口响应的信息请求头中不包含微信接口响应的签名值，因此需要跳过验签的流程 4. 该接口需要活动结束后次日10点才…
     */
    @GET("/v3/marketing/favor/stocks/{stock_id}/refund-flow")
    DownloadCouponRefundFlowResp downloadCouponRefundFlow(@Path("stock_id") String stockId);

    /**
     * 通过本接口上传图片后可获得图片url地址。图片url可在微信支付营销相关的API使用，包括商家券、代金券、支付有礼等。 接口频率：100/min
     */
    @Multipart
    @POST("/v3/marketing/favor/media/image-upload")
    UploadMarketingImageResp uploadMarketingImage(@Part MultipartBody.Part file, @Part("meta") RequestBody meta);

    /**
     * 用于设置接收营销事件通知的URL，可接收营销相关的事件通知:核销通知 注意：该接口只能创建商户号进行设置 接口频率： 不区分来源 1000/min 单ip 5/min 幂等规则： 接口支持幂等重入 接口耗时： 100ms
     */
    @POST("/v3/marketing/favor/callbacks")
    SetCouponCallbackResp setCouponCallback(@Body SetCouponCallbackReq req);

    class ActivateCouponStockReq {
        /**
         * 【创建批次的商户号】 批次创建方商户号。 校验规则：接口传入的批次号需由stock_creator_mchid所创建。
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

    }

    class ActivateCouponStockResp {
        /**
         * 【生效时间】 生效时间，遵循 rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC
         * 8小时，即北京时间）。例如…
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 【批次号】 批次号
         */
        @JsonProperty("stock_id")
        private String stockId;

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

    }

    class PauseCouponStockReq {
        /**
         * 【创建批次的商户号】 批次创建方商户号。 校验规则：接口传入的批次号需由stock_creator_mchid所创建。
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

    }

    class PauseCouponStockResp {
        /**
         * 【暂停时间】 暂停时间，遵循 rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss
    * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC
         * 8小时，即北京时间）。例如…
         */
        @JsonProperty("pause_time")
        private String pauseTime;
        /**
         * 【批次号】 批次号
         */
        @JsonProperty("stock_id")
        private String stockId;

        public String getPauseTime() {
            return pauseTime;
        }

        public void setPauseTime(String pauseTime) {
            this.pauseTime = pauseTime;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

    }

    class RestartCouponStockReq {
        /**
         * 【创建批次的商户号】 批次创建方商户号。 校验规则：接口传入的批次号需由stock_creator_mchid所创建。
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

    }

    class RestartCouponStockResp {
        /**
         * 【生效时间】 生效时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
         * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：20…
         */
        @JsonProperty("restart_time")
        private String restartTime;
        /**
         * 【批次号】 微信为每个代金券批次分配的唯一id。
         */
        @JsonProperty("stock_id")
        private String stockId;

        public String getRestartTime() {
            return restartTime;
        }

        public void setRestartTime(String restartTime) {
            this.restartTime = restartTime;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

    }

    class CreateCouponStockReq {
        /**
         * 【批次名称】 批次名称 校验规则： 1、批次名称最多9个中文汉字 2、批次名称最多20个字母 3、批次名称中不能包含不当内容和特殊字符 _ , ; |
         */
        @JsonProperty("stock_name")
        private String stockName;
        /**
         * 【批次备注】 仅配置商户可见，用于自定义信息
         */
        @JsonProperty("comment")
        private String comment;
        /**
         * 【归属商户号】 批次归属商户号 本字段暂未开放生效，但入参时请设置为当前创建代金券商户号即不会报错，暂时不支持入参其他的商户号
         */
        @JsonProperty("belong_merchant")
        private String belongMerchant;
        /**
         * 【可用时间-开始时间】 批次开始时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
         * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间…
         */
        @JsonProperty("available_begin_time")
        private String availableBeginTime;
        /**
         * 【可用时间-结束时间】 批次结束时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
         * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间…
         */
        @JsonProperty("available_end_time")
        private String availableEndTime;
        /**
         * 【发放规则】 批次使用规则
         */
        @JsonProperty("stock_use_rule")
        private StockUseRule stockUseRule;
        /**
         * 【代金券详情页】 代金券详情页
         */
        @JsonProperty("pattern_info")
        private PatternInfo patternInfo;
        /**
         * 【核销规则】
         */
        @JsonProperty("coupon_use_rule")
        private CouponUseRule couponUseRule;
        /**
         * 【营销经费】 营销经费。 枚举值： true：免充值 false：预充值
         * 1、免充值：制券方无需提前充值资金，用户核销代金券时，直接从订单原价中扣除优惠减价金额，最终只将用户实际支付的金额结算给核销商户，商户实收少于订单原价。
            * 2、预充值：制券方需将优惠预算提前充值到微信支付商户可用余额中，用户核销代金券时，系统从制券…
         */
        @JsonProperty("no_cash")
        private Boolean noCash;
        /**
         * 【批次类型】 批次类型，仅支持： NORMAL：固定面额满减券批次
         */
        @JsonProperty("stock_type")
        private String stockType;
        /**
         * 【商户单据号】 商户创建批次凭据号（格式：商户id+日期+流水号），可包含英文字母，数字，|，_，*，-等内容，不允许出现其他不合法符号，商户侧需保持商户单据号全局唯一。
         */
        @JsonProperty("out_request_no")
        private String outRequestNo;
        /**
         * 【扩展属性】 扩展属性字段，按json格式，如无需要则不填写。 该字段暂未开放
         */
        @JsonProperty("ext_info")
        private String extInfo;

        public String getStockName() {
            return stockName;
        }

        public void setStockName(String stockName) {
            this.stockName = stockName;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public String getBelongMerchant() {
            return belongMerchant;
        }

        public void setBelongMerchant(String belongMerchant) {
            this.belongMerchant = belongMerchant;
        }

        public String getAvailableBeginTime() {
            return availableBeginTime;
        }

        public void setAvailableBeginTime(String availableBeginTime) {
            this.availableBeginTime = availableBeginTime;
        }

        public String getAvailableEndTime() {
            return availableEndTime;
        }

        public void setAvailableEndTime(String availableEndTime) {
            this.availableEndTime = availableEndTime;
        }

        public StockUseRule getStockUseRule() {
            return stockUseRule;
        }

        public void setStockUseRule(StockUseRule stockUseRule) {
            this.stockUseRule = stockUseRule;
        }

        public PatternInfo getPatternInfo() {
            return patternInfo;
        }

        public void setPatternInfo(PatternInfo patternInfo) {
            this.patternInfo = patternInfo;
        }

        public CouponUseRule getCouponUseRule() {
            return couponUseRule;
        }

        public void setCouponUseRule(CouponUseRule couponUseRule) {
            this.couponUseRule = couponUseRule;
        }

        public Boolean getNoCash() {
            return noCash;
        }

        public void setNoCash(Boolean noCash) {
            this.noCash = noCash;
        }

        public String getStockType() {
            return stockType;
        }

        public void setStockType(String stockType) {
            this.stockType = stockType;
        }

        public String getOutRequestNo() {
            return outRequestNo;
        }

        public void setOutRequestNo(String outRequestNo) {
            this.outRequestNo = outRequestNo;
        }

        public String getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(String extInfo) {
            this.extInfo = extInfo;
        }


        class StockUseRule {
            /**
             * 【发放总上限】 最大发券数 校验规则： 1、发放总个数最少5个 2、发放总个数最多1000万个
             */
            @JsonProperty("max_coupons")
            private Long maxCoupons;
            /**
             * 【总预算】 最大发券预算，当营销经费no_cash选择预充值false时，激活批次时会从制券商户的余额中扣除预算，请保证账户金额充足，单位：分
             * max_amount需要等于coupon_amount（面额） × max_coupons（发放总上限）
             */
            @JsonProperty("max_amount")
            private Long maxAmount;
            /**
             * 【单天预算发放上限】 设置此字段，允许指定单天最大发券预算，单位：分。 校验规则： 1、不能大于总预算 2、max_amount_by_day不可以为0
             */
            @JsonProperty("max_amount_by_day")
            private Long maxAmountByDay;
            /**
             * 【单个用户可领个数】 活动期间每个用户可领个数，当开启了自然人限领时，多个微信号同属于一个身份证时，视为同一用户。 校验规则： 1、不能大于发放总个数 2、最少为1个，最多为60个
             */
            @JsonProperty("max_coupons_per_user")
            private Long maxCouponsPerUser;
            /**
             * 【是否开启自然人限制】 当开启了自然人限领时，多个微信号同属于一个身份证时，视为同一用户。 枚举值 true：是 false：否
             */
            @JsonProperty("natural_person_limit")
            private Boolean naturalPersonLimit;
            /**
             * 【是否开启防刷拦截】 若开启防刷拦截，当用户命中恶意、小号、机器、羊毛党、黑产等风险行为时，无法成功发放代金券。 枚举值 true：是 false：否
             */
            @JsonProperty("prevent_api_abuse")
            private Boolean preventApiAbuse;

            public Long getMaxCoupons() {
                return maxCoupons;
            }

            public void setMaxCoupons(Long maxCoupons) {
                this.maxCoupons = maxCoupons;
            }

            public Long getMaxAmount() {
                return maxAmount;
            }

            public void setMaxAmount(Long maxAmount) {
                this.maxAmount = maxAmount;
            }

            public Long getMaxAmountByDay() {
                return maxAmountByDay;
            }

            public void setMaxAmountByDay(Long maxAmountByDay) {
                this.maxAmountByDay = maxAmountByDay;
            }

            public Long getMaxCouponsPerUser() {
                return maxCouponsPerUser;
            }

            public void setMaxCouponsPerUser(Long maxCouponsPerUser) {
                this.maxCouponsPerUser = maxCouponsPerUser;
            }

            public Boolean getNaturalPersonLimit() {
                return naturalPersonLimit;
            }

            public void setNaturalPersonLimit(Boolean naturalPersonLimit) {
                this.naturalPersonLimit = naturalPersonLimit;
            }

            public Boolean getPreventApiAbuse() {
                return preventApiAbuse;
            }

            public void setPreventApiAbuse(Boolean preventApiAbuse) {
                this.preventApiAbuse = preventApiAbuse;
            }

        }

        class PatternInfo {
            /**
             * 【使用说明】 用于说明详细的活动规则，会展示在代金券详情页。 校验规则：最多1000个UTF8字符
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【商户logo】 商户logo ，仅支持通过《 图片上传API》接口获取的图片URL地址。1、商户logo大小需为120像素*120像素。2、支持JPG/JPEG/PNG格式，且图片小于1M。3
             * 、最多128个UTF8字符*
             */
            @JsonProperty("merchant_logo")
            private String merchantLogo;
            /**
             * 【品牌名称】 品牌名称，展示在用户卡包 校验规则： 1、最多12个中文汉字 2、最多36个英文字符
             */
            @JsonProperty("merchant_name")
            private String merchantName;
            /**
             * 【背景颜色】 券的背景颜色，可设置14种颜色，色值请参考下方说明。颜色取值为颜色图中的颜色名称。可选枚举字段不用则不传，不可以传空值 可选取值： COLOR010: 色值 #63b359
             * COLOR020: 色值 #2c9f67 COLOR030: 色值 #509fc9 COLOR040: 色值 #5885cf COL…
             */
            @JsonProperty("background_color")
            private String backgroundColor;
            /**
             * 【券详情图片】 券详情图片，850像素*350像素，且图片大小不超过2M，支持JPG/PNG格式，仅支持通过《 图片上传API》接口获取的图片URL地址。*
             */
            @JsonProperty("coupon_image")
            private String couponImage;
            /**
             * 【卡包跳转目标】 枚举值：PAYMENT_CODE：跳转至微信支付付款码，点击“立即使用”跳转至微信支付付款码
             * MINI_PROGRAM：跳转至小程序，点击“立即使用”跳转至配置的商家小程序（需要指定小程序appid和path） DEFAULT_PAGE：跳转至默认页， 点击“立即使用”跳转至默认页面 如未传该参数，则…
             */
            @JsonProperty("jump_target")
            private String jumpTarget;
            /**
             * 【小程序appid】 跳转的小程序appid，跳转至小程序时必填。跳转的小程序appid需至少和一个可核销商户有绑定关系。
             */
            @JsonProperty("mini_program_appid")
            private String miniProgramAppid;
            /**
             * 【小程序path】 跳转的小程序path，跳转至小程序时必填。
             */
            @JsonProperty("mini_program_path")
            private String miniProgramPath;

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public String getMerchantLogo() {
                return merchantLogo;
            }

            public void setMerchantLogo(String merchantLogo) {
                this.merchantLogo = merchantLogo;
            }

            public String getMerchantName() {
                return merchantName;
            }

            public void setMerchantName(String merchantName) {
                this.merchantName = merchantName;
            }

            public String getBackgroundColor() {
                return backgroundColor;
            }

            public void setBackgroundColor(String backgroundColor) {
                this.backgroundColor = backgroundColor;
            }

            public String getCouponImage() {
                return couponImage;
            }

            public void setCouponImage(String couponImage) {
                this.couponImage = couponImage;
            }

            public String getJumpTarget() {
                return jumpTarget;
            }

            public void setJumpTarget(String jumpTarget) {
                this.jumpTarget = jumpTarget;
            }

            public String getMiniProgramAppid() {
                return miniProgramAppid;
            }

            public void setMiniProgramAppid(String miniProgramAppid) {
                this.miniProgramAppid = miniProgramAppid;
            }

            public String getMiniProgramPath() {
                return miniProgramPath;
            }

            public void setMiniProgramPath(String miniProgramPath) {
                this.miniProgramPath = miniProgramPath;
            }

        }

        class CouponUseRule {
            /**
             * 【券生效时间】 允许指定券的特殊生效时间规则。 该字段暂未开放
             */
            @JsonProperty("coupon_available_time")
            private CouponAvailableTime couponAvailableTime;
            /**
             * 【固定面额满减券使用规则】 stock_type为NORMAL时必填
             */
            @JsonProperty("fixed_normal_coupon")
            private FixedNormalCoupon fixedNormalCoupon;
            /**
             * 【订单优惠标记】 订单优惠标记，按json格式。 商户下单时需要传入相同的标记(goods_tag)，用户同时符合其他规则才能享受优惠 校验规则： 1、最多允许录入50个
            * 2、每个订单优惠标记支持字母/数字/下划线，不超过128个UTF8字符。
             */
            @JsonProperty("goods_tag")
            private List<String> goodsTag;
            /**
             * 【指定支付模式】 允许指定支付方式的交易才可核销/使用代金券，不填则默认“不限”。 枚举值： MICROAPP：小程序支付 APPPAY：APP支付 PPAY：免密支付 CARD：刷卡支付
            * FACE：人脸支付 OTHER：其他支付 可选取值： MICROAPP: 小程序支付 APPPAY: APP支付 PPAY: 免密…
             */
            @JsonProperty("trade_type")
            private List<String> tradeType;
            /**
             * 【是否可叠加其他优惠】 允许指定本优惠是否可以和本商户号创建的其他券同时使用，不填则默认为：“不允许同时使用”。枚举值：true：是false：否
             */
            @JsonProperty("combine_use")
            private Boolean combineUse;
            /**
             * 【可核销商品编码】 包含指定SKU商品编码的交易才可核销/使用代金券：活动商户在交易下单时，需传入用户购买的所有SKU商品编码，当命中代金券中设置的商品编码时可享受优惠。 校验规则：
                * 1、单个商品编码的字符长度为【1，128】 2、条目个数限制为【1，50】
             */
            @JsonProperty("available_items")
            private List<String> availableItems;
            /**
             * 【不参与优惠商品编码】 该字段暂未开放 包含指定SKU商品编码的交易不可核销/使用代金券。 校验规则： 1、单个商品编码的字符长度为【1，128】 2、条目个数限制为【1，50】
             */
            @JsonProperty("unavailable_items")
            private List<String> unavailableItems;
            /**
             * 【可核销商户号】 可用商户的交易才可核销/使用代金券。当营销经费no_cash=false时，可用商户允许填入任何类型的特约商户或普通商户 当营销经费no_cash=true时，分为以下几种情况：
             * 1、创建商户是普通商户或服务商特约商户(子商户)：可添加本商户号或同品牌商户。 说明：若可用商户中，有特约商户(子商户)，…
             */
            @JsonProperty("available_merchants")
            private List<String> availableMerchants;
            /**
             * 【指定银行卡BIN】 指定银行卡bin付款的交易可核销/使用代金券，当批次限定了指定银行卡时方可生效
             */
            @JsonProperty("limit_card")
            private LimitCard limitCard;

            public CouponAvailableTime getCouponAvailableTime() {
                return couponAvailableTime;
            }

            public void setCouponAvailableTime(CouponAvailableTime couponAvailableTime) {
                this.couponAvailableTime = couponAvailableTime;
            }

            public FixedNormalCoupon getFixedNormalCoupon() {
                return fixedNormalCoupon;
            }

            public void setFixedNormalCoupon(FixedNormalCoupon fixedNormalCoupon) {
                this.fixedNormalCoupon = fixedNormalCoupon;
            }

            public List<String> getGoodsTag() {
                return goodsTag;
            }

            public void setGoodsTag(List<String> goodsTag) {
                this.goodsTag = goodsTag;
            }

            public List<String> getTradeType() {
                return tradeType;
            }

            public void setTradeType(List<String> tradeType) {
                this.tradeType = tradeType;
            }

            public Boolean getCombineUse() {
                return combineUse;
            }

            public void setCombineUse(Boolean combineUse) {
                this.combineUse = combineUse;
            }

            public List<String> getAvailableItems() {
                return availableItems;
            }

            public void setAvailableItems(List<String> availableItems) {
                this.availableItems = availableItems;
            }

            public List<String> getUnavailableItems() {
                return unavailableItems;
            }

            public void setUnavailableItems(List<String> unavailableItems) {
                this.unavailableItems = unavailableItems;
            }

            public List<String> getAvailableMerchants() {
                return availableMerchants;
            }

            public void setAvailableMerchants(List<String> availableMerchants) {
                this.availableMerchants = availableMerchants;
            }

            public LimitCard getLimitCard() {
                return limitCard;
            }

            public void setLimitCard(LimitCard limitCard) {
                this.limitCard = limitCard;
            }


            class CouponAvailableTime {
                /**
                 * 【固定时间段可用】 允许指定券在特殊时间段生效。当设置固定时间段可用时不可设置领取后N天有效 该字段暂未开放
                 */
                @JsonProperty("fix_available_time")
                private FixAvailableTime fixAvailableTime;
                /**
                 * 【领取第二天生效】 领取后，券的开始时间为领券后第二天，如7月1日领券，那么在7月2日00:00:00开始。 当设置领取后N天有效时，不可设置固定时间段可用。 枚举值： true：是
                 * false：否 该字段暂未开放
                 */
                @JsonProperty("second_day_available")
                private Boolean secondDayAvailable;
                /**
                 * 【领取后有效时间】 领取后，券的结束时间为领取N天后，如设置领取后7天有效，那么7月1日领券，在7月7日23:59:59失效（在可用时间内计算失效时间，若券还未到领取后N
                * 天，但是已经到了可用结束时间，那么也会过期） 领取后有效时间，单位：天。 该字段暂未开放
                 */
                @JsonProperty("available_time_after_receive")
                private Long availableTimeAfterReceive;

                public FixAvailableTime getFixAvailableTime() {
                    return fixAvailableTime;
                }

                public void setFixAvailableTime(FixAvailableTime fixAvailableTime) {
                    this.fixAvailableTime = fixAvailableTime;
                }

                public Boolean getSecondDayAvailable() {
                    return secondDayAvailable;
                }

                public void setSecondDayAvailable(Boolean secondDayAvailable) {
                    this.secondDayAvailable = secondDayAvailable;
                }

                public Long getAvailableTimeAfterReceive() {
                    return availableTimeAfterReceive;
                }

                public void setAvailableTimeAfterReceive(Long availableTimeAfterReceive) {
                    this.availableTimeAfterReceive = availableTimeAfterReceive;
                }


                class FixAvailableTime {
                    /**
                     * 【可用星期数】 允许指定每周固定星期数生效，0代表周日生效，1代表周一生效，以此类推。 该字段暂未开放
                     */
                    @JsonProperty("available_week_day")
                    private List<Long> availableWeekDay;
                    /**
                     * 【当天开始时间】 允许指定特殊生效星期数中的具体生效的时间段。 当天开始时间，单位：秒。 该字段暂未开放
                     */
                    @JsonProperty("begin_time")
                    private Long beginTime;
                    /**
                     * 【当天结束时间】 允许指定特殊生效星期数中的具体生效的时间段。 当天结束时间，单位：秒，默认为23点59分59秒。 该字段暂未开放
                     */
                    @JsonProperty("end_time")
                    private Long endTime;

                    public List<Long> getAvailableWeekDay() {
                        return availableWeekDay;
                    }

                    public void setAvailableWeekDay(List<Long> availableWeekDay) {
                        this.availableWeekDay = availableWeekDay;
                    }

                    public Long getBeginTime() {
                        return beginTime;
                    }

                    public void setBeginTime(Long beginTime) {
                        this.beginTime = beginTime;
                    }

                    public Long getEndTime() {
                        return endTime;
                    }

                    public void setEndTime(Long endTime) {
                        this.endTime = endTime;
                    }

                }
            }

            class FixedNormalCoupon {
                /**
                 * 【面额】 面额，单位：分。
                 */
                @JsonProperty("coupon_amount")
                private Long couponAmount;
                /**
                 * 【门槛】 使用券金额门槛，单位：分。
                 */
                @JsonProperty("transaction_minimum")
                private Long transactionMinimum;

                public Long getCouponAmount() {
                    return couponAmount;
                }

                public void setCouponAmount(Long couponAmount) {
                    this.couponAmount = couponAmount;
                }

                public Long getTransactionMinimum() {
                    return transactionMinimum;
                }

                public void setTransactionMinimum(Long transactionMinimum) {
                    this.transactionMinimum = transactionMinimum;
                }

            }

            class LimitCard {
                /**
                 * 【银行卡名字】 当批次指定付款方式为银行卡且配置了指定银行卡BIN，该字段必填，最多4个中文字符。并将在微信支付收银台中展示给用户。
                 */
                @JsonProperty("name")
                private String name;
                /**
                 * 【银行卡BIN】 当批次指定付款方式为银行卡且配置了指定银行卡BIN，该字段必填，按json格式。 特殊规则：单个卡BIN的字符长度为【6,9】，条目个数限制为【1,10】。
                 */
                @JsonProperty("bin")
                private List<String> bin;

                public String getName() {
                    return name;
                }

                public void setName(String name) {
                    this.name = name;
                }

                public List<String> getBin() {
                    return bin;
                }

                public void setBin(List<String> bin) {
                    this.bin = bin;
                }

            }
        }
    }

    class CreateCouponStockResp {
        /**
         * 【批次号】 微信为每个代金券批次分配的唯一ID。
         */
        @JsonProperty("stock_id")
        private String stockId;
        /**
         * 【创建时间】 创建时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
            * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：20…
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

    }

    class QueryCouponStockResp {
        /**
         * 【批次号】 微信为每个代金券批次分配的唯一id。
         */
        @JsonProperty("stock_id")
        private String stockId;
        /**
         * 【批次创建方商户号】 微信为创建方商户分配的商户号
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;
        /**
         * 【批次名称】 批次名称
         */
        @JsonProperty("stock_name")
        private String stockName;
        /**
         * 【批次状态】 批次状态，枚举值： unactivated：未激活 audit：审核中 running：运行中 stoped：已停止 paused：暂停发放
         */
        @JsonProperty("status")
        private String status;
        /**
         * 【创建时间】 批次创建时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【使用说明】 批次描述信息
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【满减券/消费金批次使用规则】 满减券或消费金批次特定信息。
         */
        @JsonProperty("stock_use_rule")
        private StockUseRule stockUseRule;
        /**
         * 【可用开始时间】 可用开始时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小…
         */
        @JsonProperty("available_begin_time")
        private String availableBeginTime;
        /**
         * 【可用结束时间】 可用结束时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
        * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小…
         */
        @JsonProperty("available_end_time")
        private String availableEndTime;
        /**
         * 【已发券或消费金数量】 已发券或消费金数量
         */
        @JsonProperty("distributed_coupons")
        private Long distributedCoupons;
        /**
         * 【是否无资金流】 是否无资金流。枚举值： ture：是 false：否
         */
        @JsonProperty("no_cash")
        private Boolean noCash;
        /**
         * 【激活批次的时间】 批次激活开启时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
 * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC…
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 【终止批次的时间】 批次永久停止时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC…
         */
        @JsonProperty("stop_time")
        private String stopTime;
        /**
         * 【减至批次特定信息】 单品优惠特定信息
         */
        @JsonProperty("cut_to_message")
        private CutToMessage cutToMessage;
        /**
         * 【是否单品优惠】 枚举值： true：是 false：否
         */
        @JsonProperty("singleitem")
        private Boolean singleitem;
        /**
         * 【批次类型】 批次类型 枚举值： NORMAL：代金券批次 DISCOUNT_CUT：立减与折扣 OTHER：其他
         */
        @JsonProperty("stock_type")
        private String stockType;
        /**
         * 【卡包ID】 微信卡包ID
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 【业务类型】 细分业务类型，仅有当business_type=MULTIUSE时，才会返回，枚举值： MULTIUSE：消费金 可选取值 MULTIUSE: 消费金类型
         */
        @JsonProperty("business_type")
        private String businessType;
        /**
         * 【消费金可用地域】 消费金可用地域列表，仅有当business_type=MULTIUSE时，才会返回
         */
        @JsonProperty("available_region_list")
        private List<AvailableRegionList> availableRegionList;
        /**
         * 【消费金可用行业】 消费金可用行业列表，仅有当business_type=MULTIUSE时，才会返回
         */
        @JsonProperty("available_industry_list")
        private List<String> availableIndustryList;

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

        public String getStockName() {
            return stockName;
        }

        public void setStockName(String stockName) {
            this.stockName = stockName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public StockUseRule getStockUseRule() {
            return stockUseRule;
        }

        public void setStockUseRule(StockUseRule stockUseRule) {
            this.stockUseRule = stockUseRule;
        }

        public String getAvailableBeginTime() {
            return availableBeginTime;
        }

        public void setAvailableBeginTime(String availableBeginTime) {
            this.availableBeginTime = availableBeginTime;
        }

        public String getAvailableEndTime() {
            return availableEndTime;
        }

        public void setAvailableEndTime(String availableEndTime) {
            this.availableEndTime = availableEndTime;
        }

        public Long getDistributedCoupons() {
            return distributedCoupons;
        }

        public void setDistributedCoupons(Long distributedCoupons) {
            this.distributedCoupons = distributedCoupons;
        }

        public Boolean getNoCash() {
            return noCash;
        }

        public void setNoCash(Boolean noCash) {
            this.noCash = noCash;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public String getStopTime() {
            return stopTime;
        }

        public void setStopTime(String stopTime) {
            this.stopTime = stopTime;
        }

        public CutToMessage getCutToMessage() {
            return cutToMessage;
        }

        public void setCutToMessage(CutToMessage cutToMessage) {
            this.cutToMessage = cutToMessage;
        }

        public Boolean getSingleitem() {
            return singleitem;
        }

        public void setSingleitem(Boolean singleitem) {
            this.singleitem = singleitem;
        }

        public String getStockType() {
            return stockType;
        }

        public void setStockType(String stockType) {
            this.stockType = stockType;
        }

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public String getBusinessType() {
            return businessType;
        }

        public void setBusinessType(String businessType) {
            this.businessType = businessType;
        }

        public List<AvailableRegionList> getAvailableRegionList() {
            return availableRegionList;
        }

        public void setAvailableRegionList(List<AvailableRegionList> availableRegionList) {
            this.availableRegionList = availableRegionList;
        }

        public List<String> getAvailableIndustryList() {
            return availableIndustryList;
        }

        public void setAvailableIndustryList(List<String> availableIndustryList) {
            this.availableIndustryList = availableIndustryList;
        }


        class StockUseRule {
            /**
             * 【发放总上限】 最大发券数
             */
            @JsonProperty("max_coupons")
            private Long maxCoupons;
            /**
             * 【总预算】 总消耗金额，单位：分。
             */
            @JsonProperty("max_amount")
            private Long maxAmount;
            /**
             * 【单天发放上限金额】 单天最高消耗金额，单位：分。
             */
            @JsonProperty("max_amount_by_day")
            private Long maxAmountByDay;
            /**
             * 【固定面额批次特定信息】 固定面额发券或消费金批次特定信息。
             */
            @JsonProperty("fixed_normal_coupon")
            private FixedNormalCoupon fixedNormalCoupon;
            /**
             * 【单个用户可领个数】 单个用户可领个数
             */
            @JsonProperty("max_coupons_per_user")
            private Long maxCouponsPerUser;
            /**
             * 【券或消费金类型】 券或消费金类型 枚举值： NORMAL：满减券 CUT_TO：减至券
             */
            @JsonProperty("coupon_type")
            private String couponType;
            /**
             * 【订单优惠标记】 订单优惠标记 (该字段暂未开放返回) 特殊规则：单个优惠标记的字符长度为【1，128】,条目个数限制为【1，50】。
             */
            @JsonProperty("goods_tag")
            private List<String> goodsTag;
            /**
             * 【指定支付模式】 默认不限制，枚举值： MICROAPP：小程序支付 APPPAY：APP支付 PPAY：免密支付 CARD：付款码支付 FACE：人脸支付 OTHER：（公众号、扫码等） 可选取值
            * MICROAPP: 小程序支付 APPPAY: APP支付 PPAY: 免密支付 CARD: 刷卡支付 FACE: 人脸…
             */
            @JsonProperty("trade_type")
            private List<String> tradeType;
            /**
             * 【是否可叠加其他优惠】 枚举值： true：是 false：否
             */
            @JsonProperty("combine_use")
            private Boolean combineUse;
            /**
             * 【固定折扣特定信息】
             */
            @JsonProperty("fixed_discount_coupon")
            private FixedDiscountCoupon fixedDiscountCoupon;

            public Long getMaxCoupons() {
                return maxCoupons;
            }

            public void setMaxCoupons(Long maxCoupons) {
                this.maxCoupons = maxCoupons;
            }

            public Long getMaxAmount() {
                return maxAmount;
            }

            public void setMaxAmount(Long maxAmount) {
                this.maxAmount = maxAmount;
            }

            public Long getMaxAmountByDay() {
                return maxAmountByDay;
            }

            public void setMaxAmountByDay(Long maxAmountByDay) {
                this.maxAmountByDay = maxAmountByDay;
            }

            public FixedNormalCoupon getFixedNormalCoupon() {
                return fixedNormalCoupon;
            }

            public void setFixedNormalCoupon(FixedNormalCoupon fixedNormalCoupon) {
                this.fixedNormalCoupon = fixedNormalCoupon;
            }

            public Long getMaxCouponsPerUser() {
                return maxCouponsPerUser;
            }

            public void setMaxCouponsPerUser(Long maxCouponsPerUser) {
                this.maxCouponsPerUser = maxCouponsPerUser;
            }

            public String getCouponType() {
                return couponType;
            }

            public void setCouponType(String couponType) {
                this.couponType = couponType;
            }

            public List<String> getGoodsTag() {
                return goodsTag;
            }

            public void setGoodsTag(List<String> goodsTag) {
                this.goodsTag = goodsTag;
            }

            public List<String> getTradeType() {
                return tradeType;
            }

            public void setTradeType(List<String> tradeType) {
                this.tradeType = tradeType;
            }

            public Boolean getCombineUse() {
                return combineUse;
            }

            public void setCombineUse(Boolean combineUse) {
                this.combineUse = combineUse;
            }

            public FixedDiscountCoupon getFixedDiscountCoupon() {
                return fixedDiscountCoupon;
            }

            public void setFixedDiscountCoupon(FixedDiscountCoupon fixedDiscountCoupon) {
                this.fixedDiscountCoupon = fixedDiscountCoupon;
            }


            class FixedNormalCoupon {
                /**
                 * 【面额】 面额，单位：分。
                 */
                @JsonProperty("coupon_amount")
                private Long couponAmount;
                /**
                 * 【门槛】 使用券金额门槛，单位：分。
                 */
                @JsonProperty("transaction_minimum")
                private Long transactionMinimum;

                public Long getCouponAmount() {
                    return couponAmount;
                }

                public void setCouponAmount(Long couponAmount) {
                    this.couponAmount = couponAmount;
                }

                public Long getTransactionMinimum() {
                    return transactionMinimum;
                }

                public void setTransactionMinimum(Long transactionMinimum) {
                    this.transactionMinimum = transactionMinimum;
                }

            }

            class FixedDiscountCoupon {
                /**
                 * 【最高折扣金额】 最高折扣金额，单位分
                 */
                @JsonProperty("discount_amount_max")
                private Long discountAmountMax;
                /**
                 * 【折扣百分比】 折扣百分比，例如88-八八折
                 */
                @JsonProperty("discount_percent")
                private Long discountPercent;
                /**
                 * 【门槛】 使用券金额门槛，单位分
                 */
                @JsonProperty("transaction_minimum")
                private Long transactionMinimum;

                public Long getDiscountAmountMax() {
                    return discountAmountMax;
                }

                public void setDiscountAmountMax(Long discountAmountMax) {
                    this.discountAmountMax = discountAmountMax;
                }

                public Long getDiscountPercent() {
                    return discountPercent;
                }

                public void setDiscountPercent(Long discountPercent) {
                    this.discountPercent = discountPercent;
                }

                public Long getTransactionMinimum() {
                    return transactionMinimum;
                }

                public void setTransactionMinimum(Long transactionMinimum) {
                    this.transactionMinimum = transactionMinimum;
                }

            }
        }

        class CutToMessage {
            /**
             * 【可用优惠的商品最高单价】 可用优惠的商品最高单价，单位：分。
             */
            @JsonProperty("single_price_max")
            private Long singlePriceMax;
            /**
             * 【减至后的优惠单价】 减至后的优惠单价，单位：分。
             */
            @JsonProperty("cut_to_price")
            private Long cutToPrice;

            public Long getSinglePriceMax() {
                return singlePriceMax;
            }

            public void setSinglePriceMax(Long singlePriceMax) {
                this.singlePriceMax = singlePriceMax;
            }

            public Long getCutToPrice() {
                return cutToPrice;
            }

            public void setCutToPrice(Long cutToPrice) {
                this.cutToPrice = cutToPrice;
            }

        }

        class AvailableRegionList {
            /**
             * 【类型】 消费金可用地域的类型，COUNTRY表示国家级别可用，PROVINCE表示省级可用，CITY表示市级可用，DISTRICT表示区级可用。 可选取值 PROVINCE: 地域信息精确到省级
             * CITY: 地域信息精确到市级 DISTRICT: 地域信息精确到区级 COUNTRY: 地域信息精确到国家级
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【省】 消费金可用省
             */
            @JsonProperty("province")
            private String province;
            /**
             * 【市】 消费金可用
             */
            @JsonProperty("city")
            private String city;
            /**
             * 【区】 消费金可用区
             */
            @JsonProperty("district")
            private String district;
            /**
             * 【国家】 消费金可用国家
             */
            @JsonProperty("country")
            private String country;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getProvince() {
                return province;
            }

            public void setProvince(String province) {
                this.province = province;
            }

            public String getCity() {
                return city;
            }

            public void setCity(String city) {
                this.city = city;
            }

            public String getDistrict() {
                return district;
            }

            public void setDistrict(String district) {
                this.district = district;
            }

            public String getCountry() {
                return country;
            }

            public void setCountry(String country) {
                this.country = country;
            }

        }
    }

    class QueryCouponStockMerchantsResp {
        /**
         * 【可用商户总数量】 可用商户总数量
         */
        @JsonProperty("total_count")
        private Long totalCount;
        /**
         * 【可用商户列表】 可用商户列表 特殊规则：单个商户号的字符长度为【1，20】,条目个数限制为【1，50】。
         */
        @JsonProperty("data")
        private List<String> data;
        /**
         * 【分页页码】 分页页码
         */
        @JsonProperty("offset")
        private Long offset;
        /**
         * 【分页大小】 分页大小
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【批次号】 批次号
         */
        @JsonProperty("stock_id")
        private String stockId;

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }

        public List<String> getData() {
            return data;
        }

        public void setData(List<String> data) {
            this.data = data;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

    }

    class QueryCouponStocksResp {
        /**
         * 【批次总数】 经过条件筛选，查询到的批次总数量。
         */
        @JsonProperty("total_count")
        private Long totalCount;
        /**
         * 【批次详情】 批次详情
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【分页大小】 分页大小，最大10
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【分页页码】 页码从0开始，默认第0页
         */
        @JsonProperty("offset")
        private Long offset;

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }

        public List<Data> getData() {
            return data;
        }

        public void setData(List<Data> data) {
            this.data = data;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }


        class Data {
            /**
             * 【批次号】 微信为每个代金券批次分配的唯一id。
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【批次创建方商户号】 微信为创建方商户分配的商户号
             */
            @JsonProperty("stock_creator_mchid")
            private String stockCreatorMchid;
            /**
             * 【批次名称】 批次名称
             */
            @JsonProperty("stock_name")
            private String stockName;
            /**
             * 【批次状态】 批次状态，枚举值： unactivated：未激活 audit：审核中 running：运行中 stoped：已停止 paused：暂停发放
             */
            @JsonProperty("status")
            private String status;
            /**
             * 【创建时间】 批次创建时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
            * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
            * .sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【使用说明】 批次描述信息
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【满减券/消费金批次使用规则】 满减券或消费金批次特定信息。
             */
            @JsonProperty("stock_use_rule")
            private StockUseRule stockUseRule;
            /**
             * 【可用开始时间】 可用开始时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
            * .sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小…
             */
            @JsonProperty("available_begin_time")
            private String availableBeginTime;
            /**
             * 【可用结束时间】 可用结束时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
            * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
             * .sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小…
             */
            @JsonProperty("available_end_time")
            private String availableEndTime;
            /**
             * 【已发券或消费金数量】 已发券或消费金数量
             */
            @JsonProperty("distributed_coupons")
            private Long distributedCoupons;
            /**
             * 【是否无资金流】 是否无资金流。枚举值： ture：是 false：否
             */
            @JsonProperty("no_cash")
            private Boolean noCash;
            /**
             * 【激活批次的时间】 批次激活开启时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
* .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC…
             */
            @JsonProperty("start_time")
            private String startTime;
            /**
             * 【终止批次的时间】 批次永久停止时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC…
             */
            @JsonProperty("stop_time")
            private String stopTime;
            /**
             * 【减至批次特定信息】 单品优惠特定信息
             */
            @JsonProperty("cut_to_message")
            private CutToMessage cutToMessage;
            /**
             * 【是否单品优惠】 枚举值： true：是 false：否
             */
            @JsonProperty("singleitem")
            private Boolean singleitem;
            /**
             * 【批次类型】 批次类型 枚举值： NORMAL：代金券批次 DISCOUNT_CUT：立减与折扣 OTHER：其他
             */
            @JsonProperty("stock_type")
            private String stockType;
            /**
             * 【卡包ID】 微信卡包ID
             */
            @JsonProperty("card_id")
            private String cardId;
            /**
             * 【业务类型】 细分业务类型，仅有当business_type=MULTIUSE时，才会返回，枚举值： MULTIUSE：消费金 可选取值 MULTIUSE: 消费金类型
             */
            @JsonProperty("business_type")
            private String businessType;
            /**
             * 【消费金可用地域】 消费金可用地域列表，仅有当business_type=MULTIUSE时，才会返回
             */
            @JsonProperty("available_region_list")
            private List<AvailableRegionList> availableRegionList;
            /**
             * 【消费金可用行业】 消费金可用行业列表，仅有当business_type=MULTIUSE时，才会返回
             */
            @JsonProperty("available_industry_list")
            private List<String> availableIndustryList;

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public String getStockCreatorMchid() {
                return stockCreatorMchid;
            }

            public void setStockCreatorMchid(String stockCreatorMchid) {
                this.stockCreatorMchid = stockCreatorMchid;
            }

            public String getStockName() {
                return stockName;
            }

            public void setStockName(String stockName) {
                this.stockName = stockName;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getDescription() {
                return description;
            }

            public void setDescription(String description) {
                this.description = description;
            }

            public StockUseRule getStockUseRule() {
                return stockUseRule;
            }

            public void setStockUseRule(StockUseRule stockUseRule) {
                this.stockUseRule = stockUseRule;
            }

            public String getAvailableBeginTime() {
                return availableBeginTime;
            }

            public void setAvailableBeginTime(String availableBeginTime) {
                this.availableBeginTime = availableBeginTime;
            }

            public String getAvailableEndTime() {
                return availableEndTime;
            }

            public void setAvailableEndTime(String availableEndTime) {
                this.availableEndTime = availableEndTime;
            }

            public Long getDistributedCoupons() {
                return distributedCoupons;
            }

            public void setDistributedCoupons(Long distributedCoupons) {
                this.distributedCoupons = distributedCoupons;
            }

            public Boolean getNoCash() {
                return noCash;
            }

            public void setNoCash(Boolean noCash) {
                this.noCash = noCash;
            }

            public String getStartTime() {
                return startTime;
            }

            public void setStartTime(String startTime) {
                this.startTime = startTime;
            }

            public String getStopTime() {
                return stopTime;
            }

            public void setStopTime(String stopTime) {
                this.stopTime = stopTime;
            }

            public CutToMessage getCutToMessage() {
                return cutToMessage;
            }

            public void setCutToMessage(CutToMessage cutToMessage) {
                this.cutToMessage = cutToMessage;
            }

            public Boolean getSingleitem() {
                return singleitem;
            }

            public void setSingleitem(Boolean singleitem) {
                this.singleitem = singleitem;
            }

            public String getStockType() {
                return stockType;
            }

            public void setStockType(String stockType) {
                this.stockType = stockType;
            }

            public String getCardId() {
                return cardId;
            }

            public void setCardId(String cardId) {
                this.cardId = cardId;
            }

            public String getBusinessType() {
                return businessType;
            }

            public void setBusinessType(String businessType) {
                this.businessType = businessType;
            }

            public List<AvailableRegionList> getAvailableRegionList() {
                return availableRegionList;
            }

            public void setAvailableRegionList(List<AvailableRegionList> availableRegionList) {
                this.availableRegionList = availableRegionList;
            }

            public List<String> getAvailableIndustryList() {
                return availableIndustryList;
            }

            public void setAvailableIndustryList(List<String> availableIndustryList) {
                this.availableIndustryList = availableIndustryList;
            }


            class StockUseRule {
                /**
                 * 【发放总上限】 最大发券数
                 */
                @JsonProperty("max_coupons")
                private Long maxCoupons;
                /**
                 * 【总预算】 总消耗金额，单位：分。
                 */
                @JsonProperty("max_amount")
                private Long maxAmount;
                /**
                 * 【单天发放上限金额】 单天最高消耗金额，单位：分。
                 */
                @JsonProperty("max_amount_by_day")
                private Long maxAmountByDay;
                /**
                 * 【固定面额批次特定信息】 固定面额发券或消费金批次特定信息。
                 */
                @JsonProperty("fixed_normal_coupon")
                private FixedNormalCoupon fixedNormalCoupon;
                /**
                 * 【单个用户可领个数】 单个用户可领个数
                 */
                @JsonProperty("max_coupons_per_user")
                private Long maxCouponsPerUser;
                /**
                 * 【券或消费金类型】 券或消费金类型 枚举值： NORMAL：满减券 CUT_TO：减至券
                 */
                @JsonProperty("coupon_type")
                private String couponType;
                /**
                 * 【订单优惠标记】 订单优惠标记 (该字段暂未开放返回) 特殊规则：单个优惠标记的字符长度为【1，128】,条目个数限制为【1，50】。
                 */
                @JsonProperty("goods_tag")
                private List<String> goodsTag;
                /**
                 * 【指定支付模式】 默认不限制，枚举值： MICROAPP：小程序支付 APPPAY：APP支付 PPAY：免密支付 CARD：付款码支付 FACE：人脸支付 OTHER：（公众号、扫码等）
                 * 可选取值 MICROAPP: 小程序支付 APPPAY: APP支付 PPAY: 免密支付 CARD: 刷卡支付 FACE: 人脸…
                 */
                @JsonProperty("trade_type")
                private List<String> tradeType;
                /**
                 * 【是否可叠加其他优惠】 枚举值： true：是 false：否
                 */
                @JsonProperty("combine_use")
                private Boolean combineUse;
                /**
                 * 【固定折扣特定信息】
                 */
                @JsonProperty("fixed_discount_coupon")
                private FixedDiscountCoupon fixedDiscountCoupon;

                public Long getMaxCoupons() {
                    return maxCoupons;
                }

                public void setMaxCoupons(Long maxCoupons) {
                    this.maxCoupons = maxCoupons;
                }

                public Long getMaxAmount() {
                    return maxAmount;
                }

                public void setMaxAmount(Long maxAmount) {
                    this.maxAmount = maxAmount;
                }

                public Long getMaxAmountByDay() {
                    return maxAmountByDay;
                }

                public void setMaxAmountByDay(Long maxAmountByDay) {
                    this.maxAmountByDay = maxAmountByDay;
                }

                public FixedNormalCoupon getFixedNormalCoupon() {
                    return fixedNormalCoupon;
                }

                public void setFixedNormalCoupon(FixedNormalCoupon fixedNormalCoupon) {
                    this.fixedNormalCoupon = fixedNormalCoupon;
                }

                public Long getMaxCouponsPerUser() {
                    return maxCouponsPerUser;
                }

                public void setMaxCouponsPerUser(Long maxCouponsPerUser) {
                    this.maxCouponsPerUser = maxCouponsPerUser;
                }

                public String getCouponType() {
                    return couponType;
                }

                public void setCouponType(String couponType) {
                    this.couponType = couponType;
                }

                public List<String> getGoodsTag() {
                    return goodsTag;
                }

                public void setGoodsTag(List<String> goodsTag) {
                    this.goodsTag = goodsTag;
                }

                public List<String> getTradeType() {
                    return tradeType;
                }

                public void setTradeType(List<String> tradeType) {
                    this.tradeType = tradeType;
                }

                public Boolean getCombineUse() {
                    return combineUse;
                }

                public void setCombineUse(Boolean combineUse) {
                    this.combineUse = combineUse;
                }

                public FixedDiscountCoupon getFixedDiscountCoupon() {
                    return fixedDiscountCoupon;
                }

                public void setFixedDiscountCoupon(FixedDiscountCoupon fixedDiscountCoupon) {
                    this.fixedDiscountCoupon = fixedDiscountCoupon;
                }


                class FixedNormalCoupon {
                    /**
                     * 【面额】 面额，单位：分。
                     */
                    @JsonProperty("coupon_amount")
                    private Long couponAmount;
                    /**
                     * 【门槛】 使用券金额门槛，单位：分。
                     */
                    @JsonProperty("transaction_minimum")
                    private Long transactionMinimum;

                    public Long getCouponAmount() {
                        return couponAmount;
                    }

                    public void setCouponAmount(Long couponAmount) {
                        this.couponAmount = couponAmount;
                    }

                    public Long getTransactionMinimum() {
                        return transactionMinimum;
                    }

                    public void setTransactionMinimum(Long transactionMinimum) {
                        this.transactionMinimum = transactionMinimum;
                    }

                }

                class FixedDiscountCoupon {
                    /**
                     * 【最高折扣金额】 最高折扣金额，单位分
                     */
                    @JsonProperty("discount_amount_max")
                    private Long discountAmountMax;
                    /**
                     * 【折扣百分比】 折扣百分比，例如88-八八折
                     */
                    @JsonProperty("discount_percent")
                    private Long discountPercent;
                    /**
                     * 【门槛】 使用券金额门槛，单位分
                     */
                    @JsonProperty("transaction_minimum")
                    private Long transactionMinimum;

                    public Long getDiscountAmountMax() {
                        return discountAmountMax;
                    }

                    public void setDiscountAmountMax(Long discountAmountMax) {
                        this.discountAmountMax = discountAmountMax;
                    }

                    public Long getDiscountPercent() {
                        return discountPercent;
                    }

                    public void setDiscountPercent(Long discountPercent) {
                        this.discountPercent = discountPercent;
                    }

                    public Long getTransactionMinimum() {
                        return transactionMinimum;
                    }

                    public void setTransactionMinimum(Long transactionMinimum) {
                        this.transactionMinimum = transactionMinimum;
                    }

                }
            }

            class CutToMessage {
                /**
                 * 【可用优惠的商品最高单价】 可用优惠的商品最高单价，单位：分。
                 */
                @JsonProperty("single_price_max")
                private Long singlePriceMax;
                /**
                 * 【减至后的优惠单价】 减至后的优惠单价，单位：分。
                 */
                @JsonProperty("cut_to_price")
                private Long cutToPrice;

                public Long getSinglePriceMax() {
                    return singlePriceMax;
                }

                public void setSinglePriceMax(Long singlePriceMax) {
                    this.singlePriceMax = singlePriceMax;
                }

                public Long getCutToPrice() {
                    return cutToPrice;
                }

                public void setCutToPrice(Long cutToPrice) {
                    this.cutToPrice = cutToPrice;
                }

            }

            class AvailableRegionList {
                /**
                 * 【类型】 消费金可用地域的类型，COUNTRY表示国家级别可用，PROVINCE表示省级可用，CITY表示市级可用，DISTRICT表示区级可用。 可选取值 PROVINCE: 地域信息精确到省级
                 * CITY: 地域信息精确到市级 DISTRICT: 地域信息精确到区级 COUNTRY: 地域信息精确到国家级
                 */
                @JsonProperty("type")
                private String type;
                /**
                 * 【省】 消费金可用省
                 */
                @JsonProperty("province")
                private String province;
                /**
                 * 【市】 消费金可用
                 */
                @JsonProperty("city")
                private String city;
                /**
                 * 【区】 消费金可用区
                 */
                @JsonProperty("district")
                private String district;
                /**
                 * 【国家】 消费金可用国家
                 */
                @JsonProperty("country")
                private String country;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getProvince() {
                    return province;
                }

                public void setProvince(String province) {
                    this.province = province;
                }

                public String getCity() {
                    return city;
                }

                public void setCity(String city) {
                    this.city = city;
                }

                public String getDistrict() {
                    return district;
                }

                public void setDistrict(String district) {
                    this.district = district;
                }

                public String getCountry() {
                    return country;
                }

                public void setCountry(String country) {
                    this.country = country;
                }

            }
        }
    }

    class IssueCouponReq {
        /**
         * 【批次id】 微信为每个批次分配的唯一id。 校验规则：必须为代金券（全场券或单品券）批次号，不支持立减与折扣。
         */
        @JsonProperty("stock_id")
        private String stockId;
        /**
         * 【商户单据号】 商户此次发放凭据号（格式：商户id+日期+流水号），商户侧需保持唯一性
         */
        @JsonProperty("out_request_no")
        private String outRequestNo;
        /**
         * 【公众账号ID】 微信为发券方商户分配的公众账号ID，接口传入的所有appid应该为公众号的appid或者小程序的appid（在mp.weixin.qq.com申请的）或APP的appid（在open
         * .weixin.qq.com申请的）。 校验规则： 1、该appid需要与接口传入中的openid有对应关系； 2、该a…
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【创建批次的商户号】 批次创建方商户号。 校验规则：接口传入的批次号需由stock_creator_mchid所创建。
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;
        /**
         * 【指定面额发券，面额】 指定面额发券场景，券面额，其他场景不需要填，单位：分。 （该字段暂未开放 ） 校验规则：仅在发券时指定面额及门槛的场景才生效，常规发券场景请勿传入该信息。
         */
        @JsonProperty("coupon_value")
        private Long couponValue;
        /**
         * 【指定面额发券，券门槛】 指定面额发券批次门槛，其他场景不需要，单位：分。 （该字段暂未开放 ） 校验规则：仅在发券时指定面额及门槛的场景才生效，常规发券场景请勿传入该信息。
         */
        @JsonProperty("coupon_minimum")
        private Long couponMinimum;

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

        public String getOutRequestNo() {
            return outRequestNo;
        }

        public void setOutRequestNo(String outRequestNo) {
            this.outRequestNo = outRequestNo;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

        public Long getCouponValue() {
            return couponValue;
        }

        public void setCouponValue(Long couponValue) {
            this.couponValue = couponValue;
        }

        public Long getCouponMinimum() {
            return couponMinimum;
        }

        public void setCouponMinimum(Long couponMinimum) {
            this.couponMinimum = couponMinimum;
        }

    }

    class IssueCouponResp {
        /**
         * 【代金券id】 微信为代金券唯一分配的id。
         */
        @JsonProperty("coupon_id")
        private String couponId;

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

    }

    class GetCouponCallbackResp {
        /**
         * 【通知地址】 通知地址
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【公众账号ID】 消息通知对应的appid，未设置时不返回；设置后原样返回appid，代金券核销通知将回传该appid下的用户openid。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户号】 微信支付商户号
         */
        @JsonProperty("mchid")
        private String mchid;

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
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

    }

    class QueryUserCouponsResp {
        /**
         * 【结果集】 结果集
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【查询结果总数】 查询结果总数
         */
        @JsonProperty("total_count")
        private Long totalCount;
        /**
         * 【分页大小】 分页大小，该字段仅在按批次创建方商户号查询时返回
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【分页页码】 分页页码，该字段仅在按批次创建方商户号查询时返回
         */
        @JsonProperty("offset")
        private Long offset;

        public List<Data> getData() {
            return data;
        }

        public void setData(List<Data> data) {
            this.data = data;
        }

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }


        class Data {
            /**
             * 【创建批次的商户号】 微信为创建方商户分配的商户号
             */
            @JsonProperty("stock_creator_mchid")
            private String stockCreatorMchid;
            /**
             * 【批次号】 微信为每个代金券批次分配的唯一id。
             */
            @JsonProperty("stock_id")
            private String stockId;
            /**
             * 【代金券或消费金id】 微信为代金券或消费金唯一分配的id
             */
            @JsonProperty("coupon_id")
            private String couponId;
            /**
             * 【单品优惠特定信息】 单品优惠特定信息
             */
            @JsonProperty("cut_to_message")
            private CutToMessage cutToMessage;
            /**
             * 【券或消费金名称】 券或消费金名称
             */
            @JsonProperty("coupon_name")
            private String couponName;
            /**
             * 【券或消费金状态】 券或消费金状态： SENDED：可用 USED：已实扣 EXPIRED：已过期 RECOVER：已回收 REVOKED: 已失效
             */
            @JsonProperty("status")
            private String status;
            /**
             * 【使用说明】 券或消费金描述说明字段
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【领券时间】 领券时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
             * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：20…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【券或消费金类型】 券或消费金类型： NORMAL：满减券 CUT_TO：减至券
             */
            @JsonProperty("coupon_type")
            private String couponType;
            /**
             * 【是否无资金流】 枚举值： true：是 false：否
             */
            @JsonProperty("no_cash")
            private Boolean noCash;
            /**
             * 【可用开始时间】 可用开始时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time
            * 元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
             */
            @JsonProperty("available_begin_time")
            private String availableBeginTime;
            /**
             * 【可用结束时间】 可用结束时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time
            * 元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
             */
            @JsonProperty("available_end_time")
            private String availableEndTime;
            /**
             * 【是否单品优惠】 枚举值： true：是 false：否
             */
            @JsonProperty("singleitem")
            private Boolean singleitem;
            /**
             * 【满减券或消费金信息】 普通满减券或消费金面额、门槛信息。
             */
            @JsonProperty("normal_coupon_information")
            private NormalCouponInformation normalCouponInformation;
            /**
             * 【商户单据号】 商户此次发放凭据号
             */
            @JsonProperty("out_request_no")
            private String outRequestNo;
            /**
             * 【剩余金额】 可用余额，单位：分。 仅有当business_type=MULTIUSE时，才会返回。
             */
            @JsonProperty("available_balance")
            private Long availableBalance;
            /**
             * 【业务类型】 细分业务类型，仅当business_type=MULTIUSE时才返回，枚举值： MULTIUSE：消费金 可选取值 MULTIUSE: 消费金类型
             */
            @JsonProperty("business_type")
            private String businessType;
            /**
             * 【折扣券信息】 折扣券金面额、门槛信息。
             */
            @JsonProperty("discount_msg")
            private DiscountMsg discountMsg;

            public String getStockCreatorMchid() {
                return stockCreatorMchid;
            }

            public void setStockCreatorMchid(String stockCreatorMchid) {
                this.stockCreatorMchid = stockCreatorMchid;
            }

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

            public String getCouponId() {
                return couponId;
            }

            public void setCouponId(String couponId) {
                this.couponId = couponId;
            }

            public CutToMessage getCutToMessage() {
                return cutToMessage;
            }

            public void setCutToMessage(CutToMessage cutToMessage) {
                this.cutToMessage = cutToMessage;
            }

            public String getCouponName() {
                return couponName;
            }

            public void setCouponName(String couponName) {
                this.couponName = couponName;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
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

            public String getCouponType() {
                return couponType;
            }

            public void setCouponType(String couponType) {
                this.couponType = couponType;
            }

            public Boolean getNoCash() {
                return noCash;
            }

            public void setNoCash(Boolean noCash) {
                this.noCash = noCash;
            }

            public String getAvailableBeginTime() {
                return availableBeginTime;
            }

            public void setAvailableBeginTime(String availableBeginTime) {
                this.availableBeginTime = availableBeginTime;
            }

            public String getAvailableEndTime() {
                return availableEndTime;
            }

            public void setAvailableEndTime(String availableEndTime) {
                this.availableEndTime = availableEndTime;
            }

            public Boolean getSingleitem() {
                return singleitem;
            }

            public void setSingleitem(Boolean singleitem) {
                this.singleitem = singleitem;
            }

            public NormalCouponInformation getNormalCouponInformation() {
                return normalCouponInformation;
            }

            public void setNormalCouponInformation(NormalCouponInformation normalCouponInformation) {
                this.normalCouponInformation = normalCouponInformation;
            }

            public String getOutRequestNo() {
                return outRequestNo;
            }

            public void setOutRequestNo(String outRequestNo) {
                this.outRequestNo = outRequestNo;
            }

            public Long getAvailableBalance() {
                return availableBalance;
            }

            public void setAvailableBalance(Long availableBalance) {
                this.availableBalance = availableBalance;
            }

            public String getBusinessType() {
                return businessType;
            }

            public void setBusinessType(String businessType) {
                this.businessType = businessType;
            }

            public DiscountMsg getDiscountMsg() {
                return discountMsg;
            }

            public void setDiscountMsg(DiscountMsg discountMsg) {
                this.discountMsg = discountMsg;
            }


            class CutToMessage {
                /**
                 * 【可用优惠的商品最高单价】 可用优惠的商品最高单价，单位：分。
                 */
                @JsonProperty("single_price_max")
                private Long singlePriceMax;
                /**
                 * 【减至后的优惠单价】 减至后的优惠单价，单位：分。
                 */
                @JsonProperty("cut_to_price")
                private Long cutToPrice;

                public Long getSinglePriceMax() {
                    return singlePriceMax;
                }

                public void setSinglePriceMax(Long singlePriceMax) {
                    this.singlePriceMax = singlePriceMax;
                }

                public Long getCutToPrice() {
                    return cutToPrice;
                }

                public void setCutToPrice(Long cutToPrice) {
                    this.cutToPrice = cutToPrice;
                }

            }

            class NormalCouponInformation {
                /**
                 * 【面额】 面额，单位：分。
                 */
                @JsonProperty("coupon_amount")
                private Long couponAmount;
                /**
                 * 【门槛】 使用券金额门槛，单位：分。
                 */
                @JsonProperty("transaction_minimum")
                private Long transactionMinimum;

                public Long getCouponAmount() {
                    return couponAmount;
                }

                public void setCouponAmount(Long couponAmount) {
                    this.couponAmount = couponAmount;
                }

                public Long getTransactionMinimum() {
                    return transactionMinimum;
                }

                public void setTransactionMinimum(Long transactionMinimum) {
                    this.transactionMinimum = transactionMinimum;
                }

            }

            class DiscountMsg {
                /**
                 * 【最高折扣金额】 最高折扣金额，单位分
                 */
                @JsonProperty("discount_amount_max")
                private Long discountAmountMax;
                /**
                 * 【折扣百分比】 折扣百分比，例如88-八八折
                 */
                @JsonProperty("discount_percent")
                private Long discountPercent;
                /**
                 * 【门槛】 使用券金额门槛，单位分
                 */
                @JsonProperty("transaction_minimum")
                private Long transactionMinimum;

                public Long getDiscountAmountMax() {
                    return discountAmountMax;
                }

                public void setDiscountAmountMax(Long discountAmountMax) {
                    this.discountAmountMax = discountAmountMax;
                }

                public Long getDiscountPercent() {
                    return discountPercent;
                }

                public void setDiscountPercent(Long discountPercent) {
                    this.discountPercent = discountPercent;
                }

                public Long getTransactionMinimum() {
                    return transactionMinimum;
                }

                public void setTransactionMinimum(Long transactionMinimum) {
                    this.transactionMinimum = transactionMinimum;
                }

            }
        }
    }

    class QueryCouponStockItemsResp {
        /**
         * 【可用单品编码总数】 可用单品编码总数
         */
        @JsonProperty("total_count")
        private Long totalCount;
        /**
         * 【可用单品编码】 可用单品编码 特殊规则：单个商品编码的字符长度为【1，128】,条目个数限制为【1，100】。
         */
        @JsonProperty("data")
        private List<String> data;
        /**
         * 【分页页码】 分页页码
         */
        @JsonProperty("offset")
        private Long offset;
        /**
         * 【分页大小】 分页大小
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【批次号】 批次号
         */
        @JsonProperty("stock_id")
        private String stockId;

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }

        public List<String> getData() {
            return data;
        }

        public void setData(List<String> data) {
            this.data = data;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

    }

    class DownloadCouponUseFlowResp {
        /**
         * 【下载链接】 流水文件下载链接，30s内有效
         */
        @JsonProperty("url")
        private String url;
        /**
         * 【安全校验码】 文件内容的哈希值，防止篡改
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【哈希算法类型】 哈希算法类型，目前只支持sha1
         */
        @JsonProperty("hash_type")
        private String hashType;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

    }

    class QueryCouponDetailResp {
        /**
         * 【创建批次的商户号】 微信为创建方商户分配的商户号
         */
        @JsonProperty("stock_creator_mchid")
        private String stockCreatorMchid;
        /**
         * 【批次号】 微信为每个代金券批次分配的唯一id。
         */
        @JsonProperty("stock_id")
        private String stockId;
        /**
         * 【代金券或消费金id】 微信为代金券或消费金唯一分配的id
         */
        @JsonProperty("coupon_id")
        private String couponId;
        /**
         * 【单品优惠特定信息】 单品优惠特定信息
         */
        @JsonProperty("cut_to_message")
        private CutToMessage cutToMessage;
        /**
         * 【券或消费金名称】 券或消费金名称
         */
        @JsonProperty("coupon_name")
        private String couponName;
        /**
         * 【券或消费金状态】 券或消费金状态： SENDED：可用 USED：已实扣 EXPIRED：已过期 RECOVER：已回收 REVOKED: 已失效
         */
        @JsonProperty("status")
        private String status;
        /**
         * 【使用说明】 券或消费金描述说明字段
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【领券时间】 领券时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
         * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：20…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【券或消费金类型】 券或消费金类型： NORMAL：满减券 CUT_TO：减至券
         */
        @JsonProperty("coupon_type")
        private String couponType;
        /**
         * 【是否无资金流】 枚举值： true：是 false：否
         */
        @JsonProperty("no_cash")
        private Boolean noCash;
        /**
         * 【可用开始时间】 可用开始时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
         */
        @JsonProperty("available_begin_time")
        private String availableBeginTime;
        /**
         * 【可用结束时间】 可用结束时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm
         * :ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例…
         */
        @JsonProperty("available_end_time")
        private String availableEndTime;
        /**
         * 【是否单品优惠】 枚举值： true：是 false：否
         */
        @JsonProperty("singleitem")
        private Boolean singleitem;
        /**
         * 【满减券或消费金信息】 普通满减券或消费金面额、门槛信息。
         */
        @JsonProperty("normal_coupon_information")
        private NormalCouponInformation normalCouponInformation;
        /**
         * 【商户单据号】 商户此次发放凭据号
         */
        @JsonProperty("out_request_no")
        private String outRequestNo;
        /**
         * 【剩余金额】 可用余额，单位：分。 仅有当business_type=MULTIUSE时，才会返回。
         */
        @JsonProperty("available_balance")
        private Long availableBalance;
        /**
         * 【业务类型】 细分业务类型，仅当business_type=MULTIUSE时才返回，枚举值： MULTIUSE：消费金 可选取值 MULTIUSE: 消费金类型
         */
        @JsonProperty("business_type")
        private String businessType;
        /**
         * 【折扣券信息】 折扣券金面额、门槛信息。
         */
        @JsonProperty("discount_msg")
        private DiscountMsg discountMsg;

        public String getStockCreatorMchid() {
            return stockCreatorMchid;
        }

        public void setStockCreatorMchid(String stockCreatorMchid) {
            this.stockCreatorMchid = stockCreatorMchid;
        }

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

        public CutToMessage getCutToMessage() {
            return cutToMessage;
        }

        public void setCutToMessage(CutToMessage cutToMessage) {
            this.cutToMessage = cutToMessage;
        }

        public String getCouponName() {
            return couponName;
        }

        public void setCouponName(String couponName) {
            this.couponName = couponName;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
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

        public String getCouponType() {
            return couponType;
        }

        public void setCouponType(String couponType) {
            this.couponType = couponType;
        }

        public Boolean getNoCash() {
            return noCash;
        }

        public void setNoCash(Boolean noCash) {
            this.noCash = noCash;
        }

        public String getAvailableBeginTime() {
            return availableBeginTime;
        }

        public void setAvailableBeginTime(String availableBeginTime) {
            this.availableBeginTime = availableBeginTime;
        }

        public String getAvailableEndTime() {
            return availableEndTime;
        }

        public void setAvailableEndTime(String availableEndTime) {
            this.availableEndTime = availableEndTime;
        }

        public Boolean getSingleitem() {
            return singleitem;
        }

        public void setSingleitem(Boolean singleitem) {
            this.singleitem = singleitem;
        }

        public NormalCouponInformation getNormalCouponInformation() {
            return normalCouponInformation;
        }

        public void setNormalCouponInformation(NormalCouponInformation normalCouponInformation) {
            this.normalCouponInformation = normalCouponInformation;
        }

        public String getOutRequestNo() {
            return outRequestNo;
        }

        public void setOutRequestNo(String outRequestNo) {
            this.outRequestNo = outRequestNo;
        }

        public Long getAvailableBalance() {
            return availableBalance;
        }

        public void setAvailableBalance(Long availableBalance) {
            this.availableBalance = availableBalance;
        }

        public String getBusinessType() {
            return businessType;
        }

        public void setBusinessType(String businessType) {
            this.businessType = businessType;
        }

        public DiscountMsg getDiscountMsg() {
            return discountMsg;
        }

        public void setDiscountMsg(DiscountMsg discountMsg) {
            this.discountMsg = discountMsg;
        }


        class CutToMessage {
            /**
             * 【可用优惠的商品最高单价】 可用优惠的商品最高单价，单位：分。
             */
            @JsonProperty("single_price_max")
            private Long singlePriceMax;
            /**
             * 【减至后的优惠单价】 减至后的优惠单价，单位：分。
             */
            @JsonProperty("cut_to_price")
            private Long cutToPrice;

            public Long getSinglePriceMax() {
                return singlePriceMax;
            }

            public void setSinglePriceMax(Long singlePriceMax) {
                this.singlePriceMax = singlePriceMax;
            }

            public Long getCutToPrice() {
                return cutToPrice;
            }

            public void setCutToPrice(Long cutToPrice) {
                this.cutToPrice = cutToPrice;
            }

        }

        class NormalCouponInformation {
            /**
             * 【面额】 面额，单位：分。
             */
            @JsonProperty("coupon_amount")
            private Long couponAmount;
            /**
             * 【门槛】 使用券金额门槛，单位：分。
             */
            @JsonProperty("transaction_minimum")
            private Long transactionMinimum;

            public Long getCouponAmount() {
                return couponAmount;
            }

            public void setCouponAmount(Long couponAmount) {
                this.couponAmount = couponAmount;
            }

            public Long getTransactionMinimum() {
                return transactionMinimum;
            }

            public void setTransactionMinimum(Long transactionMinimum) {
                this.transactionMinimum = transactionMinimum;
            }

        }

        class DiscountMsg {
            /**
             * 【最高折扣金额】 最高折扣金额，单位分
             */
            @JsonProperty("discount_amount_max")
            private Long discountAmountMax;
            /**
             * 【折扣百分比】 折扣百分比，例如88-八八折
             */
            @JsonProperty("discount_percent")
            private Long discountPercent;
            /**
             * 【门槛】 使用券金额门槛，单位分
             */
            @JsonProperty("transaction_minimum")
            private Long transactionMinimum;

            public Long getDiscountAmountMax() {
                return discountAmountMax;
            }

            public void setDiscountAmountMax(Long discountAmountMax) {
                this.discountAmountMax = discountAmountMax;
            }

            public Long getDiscountPercent() {
                return discountPercent;
            }

            public void setDiscountPercent(Long discountPercent) {
                this.discountPercent = discountPercent;
            }

            public Long getTransactionMinimum() {
                return transactionMinimum;
            }

            public void setTransactionMinimum(Long transactionMinimum) {
                this.transactionMinimum = transactionMinimum;
            }

        }
    }

    class DownloadCouponRefundFlowResp {
        /**
         * 【下载链接】 流水文件下载链接，30s内有效
         */
        @JsonProperty("url")
        private String url;
        /**
         * 【安全校验码】 文件内容的哈希值，防止篡改
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【哈希算法类型】 哈希算法类型，目前只支持SHA1。
         */
        @JsonProperty("hash_type")
        private String hashType;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

    }

    class UploadMarketingImageResp {
        /**
         * 【媒体文件URL地址】微信返回的媒体文件标识url。有效期为永久
         */
        @JsonProperty("media_url")
        private String mediaUrl;

        public String getMediaUrl() {
            return mediaUrl;
        }

        public void setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
        }

    }

    class SetCouponCallbackReq {
        /**
         * 【商户号】 微信支付商户号 校验规则：该商户号必须为创建商户号进行配置
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【通知url地址】 支付通知商户url地址。 校验规则： 1、notify_url必须为https 2、地址要是一个可访问的地址 3、不能携带参数。示例： “ <a href="https://pay.weixin.qq.com/wxpay/pay.action”">https://pay.weixin.qq.com/wxpay/pay.action”</a>
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【回调开关】 如果商户不需要再接收营销事件通知，可通过该开关关闭。 枚举值： true：开启推送 false：停止推送 校验规则： 1、该参数设置为false暂不支持使用 2、如果想关闭通知请在商户平台关闭券的回调通知
         */
        @JsonProperty("switch")
        private Boolean switchValue;
        /**
         * 【公众账号ID】 公众账号ID也称 AppID，是（ 微信开放平台、
            * 微信公众平台）为开发者提供的一个唯一标识，用于识别开发者的应用程序（APP、小程序、公众号）。开发者需要先在微信开放平台或微信公众平台中申请ID，然后在商户平台中绑定，详见： 管理商户号绑定的APPID账号。
         * 传入本字段时会更新配置，可填 AppID…
         */
        @JsonProperty("appid")
        private String appid;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public Boolean getSwitchValue() {
            return switchValue;
        }

        public void setSwitchValue(Boolean switchValue) {
            this.switchValue = switchValue;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

    }

    class SetCouponCallbackResp {
        /**
         * 【修改时间】 修改时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
         * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：20…
         */
        @JsonProperty("update_time")
        private String updateTime;
        /**
         * 【通知地址】 通知地址
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【公众账号ID】 消息通知对应的appid，未设置时不返回；设置后原样返回appid，代金券核销通知将回传该appid下的用户openid。
         */
        @JsonProperty("appid")
        private String appid;

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

    }
}
