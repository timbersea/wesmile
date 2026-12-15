package io.github.timbersea.pay.payment.medical;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.util.List;

/**
 * 微信支付 - 医保支付
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayMedicalInsuranceService {

    /**
     * 商户使用商户订单号，通过该接口主动查询订单状态，完成下一步的业务逻辑。当下单没有返回信息时，可以通过此接口查询下单结果，如果查询返回订单不存在，则可以重试下单。
     */
    @GET("/v3/med-ins/orders/out-trade-no/{out_trade_no}")
    QueryMedicalOrderByOutTradeNoResp queryMedicalOrderByOutTradeNo(@Path("out_trade_no") String outTradeNo);

    /**
     * 商户使用混合下单订单号，通过该接口主动查询订单状态，完成下一步的业务逻辑。
     */
    @GET("/v3/med-ins/orders/mix-trade-no/{mix_trade_no}")
    QueryMedicalOrderByMixTradeNoResp queryMedicalOrderByMixTradeNo(@Path("mix_trade_no") String mixTradeNo);

    /**
     * 商户调用该接口向微信医保后台下单
     */
    @POST("/v3/med-ins/orders")
    CreateMedicalOrderResp createMedicalOrder(@Body CreateMedicalOrderReq req);

    class QueryMedicalOrderByOutTradeNoResp {
        /**
         * 【医保自费混合订单号】 唯一定义此资源的标识
         */
        @JsonProperty("mix_trade_no")
        private String mixTradeNo;
        /**
         * 【医保自费混合订单支付状态】 医保自费混合订单支付状态 可选取值 UNKNOWN_MIX_PAY_STATUS: 未知类型，需报错 MIX_PAY_CREATED: 等待支付 MIX_PAY_SUCCESS:
         * 支付成功 MIX_PAY_REFUND: 自费和医保均已退款 MIX_PAY_FAIL: 支付失败
         */
        @JsonProperty("mix_pay_status")
        private String mixPayStatus;
        /**
         * 【混合订单中自费部分的支付状态】 混合订单中自费部分的支付状态 可选取值 UNKNOWN_SELF_PAY_STATUS: 未知类型，需报错 SELF_PAY_CREATED: 等待支付
         * SELF_PAY_SUCCESS: 支付成功 SELF_PAY_REFUND: 已退款 SELF_PAY_FAIL: 支付失败 NO…
         */
        @JsonProperty("self_pay_status")
        private String selfPayStatus;
        /**
         * 【混合订单中医保部分的支付状态】 混合订单中医保部分的支付状态 可选取值 UNKNOWN_MED_INS_PAY_STATUS: 未知类型，需报错 MED_INS_PAY_CREATED: 等待支付
         * MED_INS_PAY_SUCCESS: 支付成功 MED_INS_PAY_REFUND: 已退款 MED_INS_PA…
         */
        @JsonProperty("med_ins_pay_status")
        private String medInsPayStatus;
        /**
         * 【订单支付时间】 遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE
         */
        @JsonProperty("paid_time")
        private String paidTime;
        /**
         * 【支付完成后医保局返回内容】 支付完成后医保局返回内容（透传给医疗机构）
         */
        @JsonProperty("passthrough_response_content")
        private String passthroughResponseContent;
        /**
         * 【混合支付类型】 混合支付类型 可选取值 UNKNOWN_MIX_PAY_TYPE: 未知的混合支付类型，会被拦截。 CASH_ONLY:
         * 只向微信支付下单，没有向医保局下单。包括没有向医保局上传费用明细、预结算。 - med_ins_gov_fee、 med_ins_self_fee、 med_ins_other_f…
         */
        @JsonProperty("mix_pay_type")
        private String mixPayType;
        /**
         * 【订单类型】 订单类型 可选取值 UNKNOWN_ORDER_TYPE: 未知类型，会被拦截 REG_PAY: 挂号支付 DIAG_PAY: 诊间支付 COVID_EXAM_PAY: 新冠检测费用（核酸）
         * IN_HOSP_PAY: 住院费支付 PHARMACY_PAY: 药店支付 INSURANCE_PAY: 保险费支…
         */
        @JsonProperty("order_type")
        private String orderType;
        /**
         * 【医疗机构的公众号ID】 医疗机构的公众号ID
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【用户在appid下的唯一标识】 用户在appid下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【是否代亲属支付】 不传默认替本人支付 代亲属支付：true 本人支付：false
         */
        @JsonProperty("pay_for_relatives")
        private Boolean payForRelatives;
        /**
         * 【商户订单号】 纯自费支付和医保自费混合支付场景均涉及向微信支付下单，商户需要调两次接口： 商户向微信支付下单获取微信支付凭证，请求中会带上out_trade_no。
         * 下单成功后，商户调用混合下单的接口（即该接口），请求中也会带上out_trade_no。 需要注意： 1和2请求中的out_trade_no应该一致，不…
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【医疗机构订单号】 例如医院HIS系统订单号。传与【6201】费用明细上传中medOrgOrd字段一样的值，局端会校验，不一致将会支付失败。
         * 多个out_trade_no可以对应同一个serial_no。比如用户第一次下单漏算了快递费，导致实际需要用户微信支付的金额（wechat_pay_cash_fee）填错了。此时…
         */
        @JsonProperty("serial_no")
        private String serialNo;
        /**
         * 【医保局返回的支付单ID】 含医保下单时，医保局返回的支付单ID。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_order_id")
        private String payOrderId;
        /**
         * 【医保局返回的支付授权码】 含医保下单时，医保局返回的支付授权码。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_auth_no")
        private String payAuthNo;
        /**
         * 【用户定位信息】 含医保下单时必填，用户定位信息，经纬度。格式：经度,纬度。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("geo_location")
        private String geoLocation;
        /**
         * 【城市ID】 一般为申请接入城市的编码，由腾讯侧对接时提供，部分地区与标准地区编码有差异。 详细城市ID可查看 微信医保移动支付接口文档，附录-统一下单接口城市ID。
         */
        @JsonProperty("city_id")
        private String cityId;
        /**
         * 【医疗机构名称】 医疗机构名称
         */
        @JsonProperty("med_inst_name")
        private String medInstName;
        /**
         * 【医疗机构编码】 医保局提供的医疗机构编码
         */
        @JsonProperty("med_inst_no")
        private String medInstNo;
        /**
         * 【医保下单时间】 医保下单必填，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_order_create_time")
        private String medInsOrderCreateTime;
        /**
         * 【使用该接口下单的总金额】 单位分，使用该接口下单的总金额。 订单总金额（total_fee） = 医保统筹支付金额（med_ins_gov_fee）+ 医保个账支付金额（med_ins_self_fee）+
         * 医保其他支付金额（med_ins_other_fee） + 需要微信支付的金额（wechat_pay_cash…
         */
        @JsonProperty("total_fee")
        private Long totalFee;
        /**
         * 【医保局结算后，医保统筹支付金额】 单位分，医保局结算后，医保统筹支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_gov_fee")
        private Long medInsGovFee;
        /**
         * 【医保局结算后，医保个账支付金额】 单位分，医保局结算后，医保个账支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_self_fee")
        private Long medInsSelfFee;
        /**
         * 【医保局结算后，医保其他支付金额】 单位分，医保局结算后，医保统筹、个账之外的其他津贴支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_other_fee")
        private Long medInsOtherFee;
        /**
         * 【医保局结算后，需要自费的金额】 单位分，医保局结算后，需要自费的金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_cash_fee")
        private Long medInsCashFee;
        /**
         * 【实际需要用户微信支付的金额】 单位分，实际需要用户微信支付的金额。 纯自费支付或医保自费混合支付时必填，纯医保支付时禁止填写。 实际需要用户微信支付的金额（wechat_pay_cash_fee）=
         * 医保结算后需要自费的金额（med_ins_cash_fee）+ 现金补充金额（cash_add_detail） - 现…
         */
        @JsonProperty("wechat_pay_cash_fee")
        private Long wechatPayCashFee;
        /**
         * 【现金补充列表】 有运费等医保订单外加收的费用时必填。在接口说明示例中，该值为快递费20元。
         */
        @JsonProperty("cash_add_detail")
        private List<CashAddDetail> cashAddDetail;
        /**
         * 【现金减免列表】 有预交金等医保订单外减免的费用时必填。在接口说明示例中，该值为预存款100元。
         */
        @JsonProperty("cash_reduce_detail")
        private List<CashReduceDetail> cashReduceDetail;
        /**
         * 【回调通知URL】 通知URL必须为直接可访问的URL，不允许携带查询串，要求必须为HTTPS地址。
         */
        @JsonProperty("callback_url")
        private String callbackUrl;
        /**
         * 【自费预下单ID】 微信支付预支付交易会话标识。用于后续接口调用中使用，该值有效期为2小时
         */
        @JsonProperty("prepay_id")
        private String prepayId;
        /**
         * 【医疗机构透传给医保的数据】 沿用地方医保局定义，不包含 pay_auth_no、 pay_ord_id、 setl_latlnt
         */
        @JsonProperty("passthrough_request_content")
        private String passthroughRequestContent;
        /**
         * 【扩展字段】 医疗机构与微信医保约定的扩展字段
         */
        @JsonProperty("extends")
        private String extendsValue;
        /**
         * 【附加数据】 查询与通知中返回，医疗机构可用于自定义业务逻辑
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【渠道号】 由腾讯工程师分配的渠道号，给医疗机构使用，标记医保支付渠道信息。
         */
        @JsonProperty("channel_no")
        private String channelNo;
        /**
         * 【是否到医保局测试环境下单】 true：到医保局测试环境下医保单 false或不填：到医保局正式环境下医保单 该字段主要为了方便接入。医疗机构在联调阶段： 医疗机构可能在微信支付正式环境下自费单。
         * 医疗机构只能在医保局测试环境下医保单。 如果此字段为true，即使医疗机构在微信支付正式环境下自费单，仍然到医保局的测试环…
         */
        @JsonProperty("med_ins_test_env")
        private Boolean medInsTestEnv;
        /**
         * 【医保支付失败原因】 仅在医保支付状态为MED_INS_PAY_FAIL时返回，描述医保支付失败的原因。
         */
        @JsonProperty("med_ins_fail_reason")
        private String medInsFailReason;

        public String getMixTradeNo() {
            return mixTradeNo;
        }

        public void setMixTradeNo(String mixTradeNo) {
            this.mixTradeNo = mixTradeNo;
        }

        public String getMixPayStatus() {
            return mixPayStatus;
        }

        public void setMixPayStatus(String mixPayStatus) {
            this.mixPayStatus = mixPayStatus;
        }

        public String getSelfPayStatus() {
            return selfPayStatus;
        }

        public void setSelfPayStatus(String selfPayStatus) {
            this.selfPayStatus = selfPayStatus;
        }

        public String getMedInsPayStatus() {
            return medInsPayStatus;
        }

        public void setMedInsPayStatus(String medInsPayStatus) {
            this.medInsPayStatus = medInsPayStatus;
        }

        public String getPaidTime() {
            return paidTime;
        }

        public void setPaidTime(String paidTime) {
            this.paidTime = paidTime;
        }

        public String getPassthroughResponseContent() {
            return passthroughResponseContent;
        }

        public void setPassthroughResponseContent(String passthroughResponseContent) {
            this.passthroughResponseContent = passthroughResponseContent;
        }

        public String getMixPayType() {
            return mixPayType;
        }

        public void setMixPayType(String mixPayType) {
            this.mixPayType = mixPayType;
        }

        public String getOrderType() {
            return orderType;
        }

        public void setOrderType(String orderType) {
            this.orderType = orderType;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Boolean getPayForRelatives() {
            return payForRelatives;
        }

        public void setPayForRelatives(Boolean payForRelatives) {
            this.payForRelatives = payForRelatives;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getSerialNo() {
            return serialNo;
        }

        public void setSerialNo(String serialNo) {
            this.serialNo = serialNo;
        }

        public String getPayOrderId() {
            return payOrderId;
        }

        public void setPayOrderId(String payOrderId) {
            this.payOrderId = payOrderId;
        }

        public String getPayAuthNo() {
            return payAuthNo;
        }

        public void setPayAuthNo(String payAuthNo) {
            this.payAuthNo = payAuthNo;
        }

        public String getGeoLocation() {
            return geoLocation;
        }

        public void setGeoLocation(String geoLocation) {
            this.geoLocation = geoLocation;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getMedInstName() {
            return medInstName;
        }

        public void setMedInstName(String medInstName) {
            this.medInstName = medInstName;
        }

        public String getMedInstNo() {
            return medInstNo;
        }

        public void setMedInstNo(String medInstNo) {
            this.medInstNo = medInstNo;
        }

        public String getMedInsOrderCreateTime() {
            return medInsOrderCreateTime;
        }

        public void setMedInsOrderCreateTime(String medInsOrderCreateTime) {
            this.medInsOrderCreateTime = medInsOrderCreateTime;
        }

        public Long getTotalFee() {
            return totalFee;
        }

        public void setTotalFee(Long totalFee) {
            this.totalFee = totalFee;
        }

        public Long getMedInsGovFee() {
            return medInsGovFee;
        }

        public void setMedInsGovFee(Long medInsGovFee) {
            this.medInsGovFee = medInsGovFee;
        }

        public Long getMedInsSelfFee() {
            return medInsSelfFee;
        }

        public void setMedInsSelfFee(Long medInsSelfFee) {
            this.medInsSelfFee = medInsSelfFee;
        }

        public Long getMedInsOtherFee() {
            return medInsOtherFee;
        }

        public void setMedInsOtherFee(Long medInsOtherFee) {
            this.medInsOtherFee = medInsOtherFee;
        }

        public Long getMedInsCashFee() {
            return medInsCashFee;
        }

        public void setMedInsCashFee(Long medInsCashFee) {
            this.medInsCashFee = medInsCashFee;
        }

        public Long getWechatPayCashFee() {
            return wechatPayCashFee;
        }

        public void setWechatPayCashFee(Long wechatPayCashFee) {
            this.wechatPayCashFee = wechatPayCashFee;
        }

        public List<CashAddDetail> getCashAddDetail() {
            return cashAddDetail;
        }

        public void setCashAddDetail(List<CashAddDetail> cashAddDetail) {
            this.cashAddDetail = cashAddDetail;
        }

        public List<CashReduceDetail> getCashReduceDetail() {
            return cashReduceDetail;
        }

        public void setCashReduceDetail(List<CashReduceDetail> cashReduceDetail) {
            this.cashReduceDetail = cashReduceDetail;
        }

        public String getCallbackUrl() {
            return callbackUrl;
        }

        public void setCallbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
        }

        public String getPrepayId() {
            return prepayId;
        }

        public void setPrepayId(String prepayId) {
            this.prepayId = prepayId;
        }

        public String getPassthroughRequestContent() {
            return passthroughRequestContent;
        }

        public void setPassthroughRequestContent(String passthroughRequestContent) {
            this.passthroughRequestContent = passthroughRequestContent;
        }

        public String getExtendsValue() {
            return extendsValue;
        }

        public void setExtendsValue(String extendsValue) {
            this.extendsValue = extendsValue;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getChannelNo() {
            return channelNo;
        }

        public void setChannelNo(String channelNo) {
            this.channelNo = channelNo;
        }

        public Boolean getMedInsTestEnv() {
            return medInsTestEnv;
        }

        public void setMedInsTestEnv(Boolean medInsTestEnv) {
            this.medInsTestEnv = medInsTestEnv;
        }

        public String getMedInsFailReason() {
            return medInsFailReason;
        }

        public void setMedInsFailReason(String medInsFailReason) {
            this.medInsFailReason = medInsFailReason;
        }


        class CashAddDetail {
            /**
             * 【现金补充金额】 单位分，现金补充金额
             */
            @JsonProperty("cash_add_fee")
            private Long cashAddFee;
            /**
             * 【现金补充类型】 现金补充类型 可选取值 DEFAULT_ADD_TYPE: 默认显示“机构加收费用” FREIGHT: 运费 OTHER_MEDICAL_EXPENSES: 其他医疗费用
             */
            @JsonProperty("cash_add_type")
            private String cashAddType;

            public Long getCashAddFee() {
                return cashAddFee;
            }

            public void setCashAddFee(Long cashAddFee) {
                this.cashAddFee = cashAddFee;
            }

            public String getCashAddType() {
                return cashAddType;
            }

            public void setCashAddType(String cashAddType) {
                this.cashAddType = cashAddType;
            }

        }

        class CashReduceDetail {
            /**
             * 【现金减免金额】 现金减免金额
             */
            @JsonProperty("cash_reduce_fee")
            private Long cashReduceFee;
            /**
             * 【现金减免类型】 现金减免类型 可选取值 DEFAULT_REDUCE_TYPE: 默认为“机构优惠金额” HOSPITAL_REDUCE: 医院减免 PHARMACY_DISCOUNT: 药店优惠
             * DISCOUNT: 优惠金 PRE_PAYMENT: 预缴金 DEPOSIT_DEDUCTION: 押金抵扣
             */
            @JsonProperty("cash_reduce_type")
            private String cashReduceType;

            public Long getCashReduceFee() {
                return cashReduceFee;
            }

            public void setCashReduceFee(Long cashReduceFee) {
                this.cashReduceFee = cashReduceFee;
            }

            public String getCashReduceType() {
                return cashReduceType;
            }

            public void setCashReduceType(String cashReduceType) {
                this.cashReduceType = cashReduceType;
            }

        }
    }

    class QueryMedicalOrderByMixTradeNoResp {
        /**
         * 【医保自费混合订单号】 唯一定义此资源的标识
         */
        @JsonProperty("mix_trade_no")
        private String mixTradeNo;
        /**
         * 【医保自费混合订单支付状态】 医保自费混合订单支付状态 可选取值 UNKNOWN_MIX_PAY_STATUS: 未知类型，需报错 MIX_PAY_CREATED: 等待支付 MIX_PAY_SUCCESS:
         * 支付成功 MIX_PAY_REFUND: 自费和医保均已退款 MIX_PAY_FAIL: 支付失败
         */
        @JsonProperty("mix_pay_status")
        private String mixPayStatus;
        /**
         * 【混合订单中自费部分的支付状态】 混合订单中自费部分的支付状态 可选取值 UNKNOWN_SELF_PAY_STATUS: 未知类型，需报错 SELF_PAY_CREATED: 等待支付
         * SELF_PAY_SUCCESS: 支付成功 SELF_PAY_REFUND: 已退款 SELF_PAY_FAIL: 支付失败 NO…
         */
        @JsonProperty("self_pay_status")
        private String selfPayStatus;
        /**
         * 【混合订单中医保部分的支付状态】 混合订单中医保部分的支付状态 可选取值 UNKNOWN_MED_INS_PAY_STATUS: 未知类型，需报错 MED_INS_PAY_CREATED: 等待支付
         * MED_INS_PAY_SUCCESS: 支付成功 MED_INS_PAY_REFUND: 已退款 MED_INS_PA…
         */
        @JsonProperty("med_ins_pay_status")
        private String medInsPayStatus;
        /**
         * 【订单支付时间】 遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE
         */
        @JsonProperty("paid_time")
        private String paidTime;
        /**
         * 【支付完成后医保局返回内容】 支付完成后医保局返回内容（透传给医疗机构）
         */
        @JsonProperty("passthrough_response_content")
        private String passthroughResponseContent;
        /**
         * 【混合支付类型】 混合支付类型 可选取值 UNKNOWN_MIX_PAY_TYPE: 未知的混合支付类型，会被拦截。 CASH_ONLY:
         * 只向微信支付下单，没有向医保局下单。包括没有向医保局上传费用明细、预结算。 - med_ins_gov_fee、 med_ins_self_fee、 med_ins_other_f…
         */
        @JsonProperty("mix_pay_type")
        private String mixPayType;
        /**
         * 【订单类型】 订单类型 可选取值 UNKNOWN_ORDER_TYPE: 未知类型，会被拦截 REG_PAY: 挂号支付 DIAG_PAY: 诊间支付 COVID_EXAM_PAY: 新冠检测费用（核酸）
         * IN_HOSP_PAY: 住院费支付 PHARMACY_PAY: 药店支付 INSURANCE_PAY: 保险费支…
         */
        @JsonProperty("order_type")
        private String orderType;
        /**
         * 【医疗机构的公众号ID】 医疗机构的公众号ID
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【用户在appid下的唯一标识】 用户在appid下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【是否代亲属支付】 不传默认替本人支付 代亲属支付：true 本人支付：false
         */
        @JsonProperty("pay_for_relatives")
        private Boolean payForRelatives;
        /**
         * 【商户订单号】 纯自费支付和医保自费混合支付场景均涉及向微信支付下单，商户需要调两次接口： 商户向微信支付下单获取微信支付凭证，请求中会带上out_trade_no。
         * 下单成功后，商户调用混合下单的接口（即该接口），请求中也会带上out_trade_no。 需要注意： 1和2请求中的out_trade_no应该一致，不…
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【医疗机构订单号】 例如医院HIS系统订单号。传与【6201】费用明细上传中medOrgOrd字段一样的值，局端会校验，不一致将会支付失败。
         * 多个out_trade_no可以对应同一个serial_no。比如用户第一次下单漏算了快递费，导致实际需要用户微信支付的金额（wechat_pay_cash_fee）填错了。此时…
         */
        @JsonProperty("serial_no")
        private String serialNo;
        /**
         * 【医保局返回的支付单ID】 含医保下单时，医保局返回的支付单ID。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_order_id")
        private String payOrderId;
        /**
         * 【医保局返回的支付授权码】 含医保下单时，医保局返回的支付授权码。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_auth_no")
        private String payAuthNo;
        /**
         * 【用户定位信息】 含医保下单时必填，用户定位信息，经纬度。格式：经度,纬度。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("geo_location")
        private String geoLocation;
        /**
         * 【城市ID】 一般为申请接入城市的编码，由腾讯侧对接时提供，部分地区与标准地区编码有差异。 详细城市ID可查看 微信医保移动支付接口文档，附录-统一下单接口城市ID。
         */
        @JsonProperty("city_id")
        private String cityId;
        /**
         * 【医疗机构名称】 医疗机构名称
         */
        @JsonProperty("med_inst_name")
        private String medInstName;
        /**
         * 【医疗机构编码】 医保局提供的医疗机构编码
         */
        @JsonProperty("med_inst_no")
        private String medInstNo;
        /**
         * 【医保下单时间】 医保下单必填，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_order_create_time")
        private String medInsOrderCreateTime;
        /**
         * 【使用该接口下单的总金额】 单位分，使用该接口下单的总金额。 订单总金额（total_fee） = 医保统筹支付金额（med_ins_gov_fee）+ 医保个账支付金额（med_ins_self_fee）+
         * 医保其他支付金额（med_ins_other_fee） + 需要微信支付的金额（wechat_pay_cash…
         */
        @JsonProperty("total_fee")
        private Long totalFee;
        /**
         * 【医保局结算后，医保统筹支付金额】 单位分，医保局结算后，医保统筹支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_gov_fee")
        private Long medInsGovFee;
        /**
         * 【医保局结算后，医保个账支付金额】 单位分，医保局结算后，医保个账支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_self_fee")
        private Long medInsSelfFee;
        /**
         * 【医保局结算后，医保其他支付金额】 单位分，医保局结算后，医保统筹、个账之外的其他津贴支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_other_fee")
        private Long medInsOtherFee;
        /**
         * 【医保局结算后，需要自费的金额】 单位分，医保局结算后，需要自费的金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_cash_fee")
        private Long medInsCashFee;
        /**
         * 【实际需要用户微信支付的金额】 单位分，实际需要用户微信支付的金额。 纯自费支付或医保自费混合支付时必填，纯医保支付时禁止填写。 实际需要用户微信支付的金额（wechat_pay_cash_fee）=
         * 医保结算后需要自费的金额（med_ins_cash_fee）+ 现金补充金额（cash_add_detail） - 现…
         */
        @JsonProperty("wechat_pay_cash_fee")
        private Long wechatPayCashFee;
        /**
         * 【现金补充列表】 有运费等医保订单外加收的费用时必填。在接口说明示例中，该值为快递费20元。
         */
        @JsonProperty("cash_add_detail")
        private List<CashAddDetail> cashAddDetail;
        /**
         * 【现金减免列表】 有预交金等医保订单外减免的费用时必填。在接口说明示例中，该值为预存款100元。
         */
        @JsonProperty("cash_reduce_detail")
        private List<CashReduceDetail> cashReduceDetail;
        /**
         * 【回调通知URL】 通知URL必须为直接可访问的URL，不允许携带查询串，要求必须为HTTPS地址。
         */
        @JsonProperty("callback_url")
        private String callbackUrl;
        /**
         * 【自费预下单ID】 微信支付预支付交易会话标识。用于后续接口调用中使用，该值有效期为2小时
         */
        @JsonProperty("prepay_id")
        private String prepayId;
        /**
         * 【医疗机构透传给医保的数据】 沿用地方医保局定义，不包含 pay_auth_no、 pay_ord_id、 setl_latlnt
         */
        @JsonProperty("passthrough_request_content")
        private String passthroughRequestContent;
        /**
         * 【扩展字段】 医疗机构与微信医保约定的扩展字段
         */
        @JsonProperty("extends")
        private String extendsValue;
        /**
         * 【附加数据】 查询与通知中返回，医疗机构可用于自定义业务逻辑
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【渠道号】 由腾讯工程师分配的渠道号，给医疗机构使用，标记医保支付渠道信息。
         */
        @JsonProperty("channel_no")
        private String channelNo;
        /**
         * 【是否到医保局测试环境下单】 true：到医保局测试环境下医保单 false或不填：到医保局正式环境下医保单 该字段主要为了方便接入。医疗机构在联调阶段： 医疗机构可能在微信支付正式环境下自费单。
         * 医疗机构只能在医保局测试环境下医保单。 如果此字段为true，即使医疗机构在微信支付正式环境下自费单，仍然到医保局的测试环…
         */
        @JsonProperty("med_ins_test_env")
        private Boolean medInsTestEnv;
        /**
         * 【医保支付失败原因】 仅在医保支付状态为MED_INS_PAY_FAIL时返回，描述医保支付失败的原因。
         */
        @JsonProperty("med_ins_fail_reason")
        private String medInsFailReason;

        public String getMixTradeNo() {
            return mixTradeNo;
        }

        public void setMixTradeNo(String mixTradeNo) {
            this.mixTradeNo = mixTradeNo;
        }

        public String getMixPayStatus() {
            return mixPayStatus;
        }

        public void setMixPayStatus(String mixPayStatus) {
            this.mixPayStatus = mixPayStatus;
        }

        public String getSelfPayStatus() {
            return selfPayStatus;
        }

        public void setSelfPayStatus(String selfPayStatus) {
            this.selfPayStatus = selfPayStatus;
        }

        public String getMedInsPayStatus() {
            return medInsPayStatus;
        }

        public void setMedInsPayStatus(String medInsPayStatus) {
            this.medInsPayStatus = medInsPayStatus;
        }

        public String getPaidTime() {
            return paidTime;
        }

        public void setPaidTime(String paidTime) {
            this.paidTime = paidTime;
        }

        public String getPassthroughResponseContent() {
            return passthroughResponseContent;
        }

        public void setPassthroughResponseContent(String passthroughResponseContent) {
            this.passthroughResponseContent = passthroughResponseContent;
        }

        public String getMixPayType() {
            return mixPayType;
        }

        public void setMixPayType(String mixPayType) {
            this.mixPayType = mixPayType;
        }

        public String getOrderType() {
            return orderType;
        }

        public void setOrderType(String orderType) {
            this.orderType = orderType;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Boolean getPayForRelatives() {
            return payForRelatives;
        }

        public void setPayForRelatives(Boolean payForRelatives) {
            this.payForRelatives = payForRelatives;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getSerialNo() {
            return serialNo;
        }

        public void setSerialNo(String serialNo) {
            this.serialNo = serialNo;
        }

        public String getPayOrderId() {
            return payOrderId;
        }

        public void setPayOrderId(String payOrderId) {
            this.payOrderId = payOrderId;
        }

        public String getPayAuthNo() {
            return payAuthNo;
        }

        public void setPayAuthNo(String payAuthNo) {
            this.payAuthNo = payAuthNo;
        }

        public String getGeoLocation() {
            return geoLocation;
        }

        public void setGeoLocation(String geoLocation) {
            this.geoLocation = geoLocation;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getMedInstName() {
            return medInstName;
        }

        public void setMedInstName(String medInstName) {
            this.medInstName = medInstName;
        }

        public String getMedInstNo() {
            return medInstNo;
        }

        public void setMedInstNo(String medInstNo) {
            this.medInstNo = medInstNo;
        }

        public String getMedInsOrderCreateTime() {
            return medInsOrderCreateTime;
        }

        public void setMedInsOrderCreateTime(String medInsOrderCreateTime) {
            this.medInsOrderCreateTime = medInsOrderCreateTime;
        }

        public Long getTotalFee() {
            return totalFee;
        }

        public void setTotalFee(Long totalFee) {
            this.totalFee = totalFee;
        }

        public Long getMedInsGovFee() {
            return medInsGovFee;
        }

        public void setMedInsGovFee(Long medInsGovFee) {
            this.medInsGovFee = medInsGovFee;
        }

        public Long getMedInsSelfFee() {
            return medInsSelfFee;
        }

        public void setMedInsSelfFee(Long medInsSelfFee) {
            this.medInsSelfFee = medInsSelfFee;
        }

        public Long getMedInsOtherFee() {
            return medInsOtherFee;
        }

        public void setMedInsOtherFee(Long medInsOtherFee) {
            this.medInsOtherFee = medInsOtherFee;
        }

        public Long getMedInsCashFee() {
            return medInsCashFee;
        }

        public void setMedInsCashFee(Long medInsCashFee) {
            this.medInsCashFee = medInsCashFee;
        }

        public Long getWechatPayCashFee() {
            return wechatPayCashFee;
        }

        public void setWechatPayCashFee(Long wechatPayCashFee) {
            this.wechatPayCashFee = wechatPayCashFee;
        }

        public List<CashAddDetail> getCashAddDetail() {
            return cashAddDetail;
        }

        public void setCashAddDetail(List<CashAddDetail> cashAddDetail) {
            this.cashAddDetail = cashAddDetail;
        }

        public List<CashReduceDetail> getCashReduceDetail() {
            return cashReduceDetail;
        }

        public void setCashReduceDetail(List<CashReduceDetail> cashReduceDetail) {
            this.cashReduceDetail = cashReduceDetail;
        }

        public String getCallbackUrl() {
            return callbackUrl;
        }

        public void setCallbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
        }

        public String getPrepayId() {
            return prepayId;
        }

        public void setPrepayId(String prepayId) {
            this.prepayId = prepayId;
        }

        public String getPassthroughRequestContent() {
            return passthroughRequestContent;
        }

        public void setPassthroughRequestContent(String passthroughRequestContent) {
            this.passthroughRequestContent = passthroughRequestContent;
        }

        public String getExtendsValue() {
            return extendsValue;
        }

        public void setExtendsValue(String extendsValue) {
            this.extendsValue = extendsValue;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getChannelNo() {
            return channelNo;
        }

        public void setChannelNo(String channelNo) {
            this.channelNo = channelNo;
        }

        public Boolean getMedInsTestEnv() {
            return medInsTestEnv;
        }

        public void setMedInsTestEnv(Boolean medInsTestEnv) {
            this.medInsTestEnv = medInsTestEnv;
        }

        public String getMedInsFailReason() {
            return medInsFailReason;
        }

        public void setMedInsFailReason(String medInsFailReason) {
            this.medInsFailReason = medInsFailReason;
        }


        class CashAddDetail {
            /**
             * 【现金补充金额】 单位分，现金补充金额
             */
            @JsonProperty("cash_add_fee")
            private Long cashAddFee;
            /**
             * 【现金补充类型】 现金补充类型 可选取值 DEFAULT_ADD_TYPE: 默认显示“机构加收费用” FREIGHT: 运费 OTHER_MEDICAL_EXPENSES: 其他医疗费用
             */
            @JsonProperty("cash_add_type")
            private String cashAddType;

            public Long getCashAddFee() {
                return cashAddFee;
            }

            public void setCashAddFee(Long cashAddFee) {
                this.cashAddFee = cashAddFee;
            }

            public String getCashAddType() {
                return cashAddType;
            }

            public void setCashAddType(String cashAddType) {
                this.cashAddType = cashAddType;
            }

        }

        class CashReduceDetail {
            /**
             * 【现金减免金额】 现金减免金额
             */
            @JsonProperty("cash_reduce_fee")
            private Long cashReduceFee;
            /**
             * 【现金减免类型】 现金减免类型 可选取值 DEFAULT_REDUCE_TYPE: 默认为“机构优惠金额” HOSPITAL_REDUCE: 医院减免 PHARMACY_DISCOUNT: 药店优惠
             * DISCOUNT: 优惠金 PRE_PAYMENT: 预缴金 DEPOSIT_DEDUCTION: 押金抵扣
             */
            @JsonProperty("cash_reduce_type")
            private String cashReduceType;

            public Long getCashReduceFee() {
                return cashReduceFee;
            }

            public void setCashReduceFee(Long cashReduceFee) {
                this.cashReduceFee = cashReduceFee;
            }

            public String getCashReduceType() {
                return cashReduceType;
            }

            public void setCashReduceType(String cashReduceType) {
                this.cashReduceType = cashReduceType;
            }

        }
    }

    class CreateMedicalOrderReq {
        /**
         * 【混合支付类型】 混合支付类型 可选取值 UNKNOWN_MIX_PAY_TYPE: 未知的混合支付类型，会被拦截。 CASH_ONLY:
         * 只向微信支付下单，没有向医保局下单。包括没有向医保局上传费用明细、预结算。 - med_ins_gov_fee、 med_ins_self_fee、 med_ins_other_f…
         */
        @JsonProperty("mix_pay_type")
        private String mixPayType;
        /**
         * 【订单类型】 订单类型 可选取值 UNKNOWN_ORDER_TYPE: 未知类型，会被拦截 REG_PAY: 挂号支付 DIAG_PAY: 诊间支付 COVID_EXAM_PAY: 新冠检测费用（核酸）
         * IN_HOSP_PAY: 住院费支付 PHARMACY_PAY: 药店支付 INSURANCE_PAY: 保险费支…
         */
        @JsonProperty("order_type")
        private String orderType;
        /**
         * 【医疗机构的公众号ID】 医疗机构的公众号ID
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【用户在appid下的唯一标识】 用户在appid下的唯一标识。获取方式详见 参数说明。
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【支付人身份信息】 支付人身份信息
         */
        @JsonProperty("payer")
        private Payer payer;
        /**
         * 【是否代亲属支付】 不传默认替本人支付 代亲属支付：true 本人支付：false
         */
        @JsonProperty("pay_for_relatives")
        private Boolean payForRelatives;
        /**
         * 【亲属身份信息】 pay_for_relatives为true时，该字段必填。
         */
        @JsonProperty("relative")
        private Relative relative;
        /**
         * 【商户订单号】 纯自费支付和医保自费混合支付场景均涉及向微信支付下单，商户需要调两次接口： 商户向微信支付下单获取微信支付凭证，请求中会带上out_trade_no。
         * 下单成功后，商户调用混合下单的接口（即该接口），请求中也会带上out_trade_no。 需要注意： 1和2请求中的out_trade_no应该一致，不…
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【医疗机构订单号】 例如医院HIS系统订单号。传与【6201】费用明细上传中medOrgOrd字段一样的值，局端会校验，不一致将会支付失败。
         * 多个out_trade_no可以对应同一个serial_no。比如用户第一次下单漏算了快递费，导致实际需要用户微信支付的金额（wechat_pay_cash_fee）填错了。此时…
         */
        @JsonProperty("serial_no")
        private String serialNo;
        /**
         * 【医保局返回的支付单ID】 含医保下单时，医保局返回的支付单ID。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_order_id")
        private String payOrderId;
        /**
         * 【医保局返回的支付授权码】 含医保下单时，医保局返回的支付授权码。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_auth_no")
        private String payAuthNo;
        /**
         * 【用户定位信息】 含医保下单时必填，用户定位信息，经纬度。格式：经度,纬度。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("geo_location")
        private String geoLocation;
        /**
         * 【城市ID】 一般为申请接入城市的编码，由腾讯侧对接时提供，部分地区与标准地区编码有差异。 详细城市ID可查看 微信医保移动支付接口文档，附录-统一下单接口城市ID。
         */
        @JsonProperty("city_id")
        private String cityId;
        /**
         * 【医疗机构名称】 医疗机构名称
         */
        @JsonProperty("med_inst_name")
        private String medInstName;
        /**
         * 【医疗机构编码】 医保局提供的医疗机构编码
         */
        @JsonProperty("med_inst_no")
        private String medInstNo;
        /**
         * 【医保下单时间】 医院向医保中台下单的时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE。纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_order_create_time")
        private String medInsOrderCreateTime;
        /**
         * 【使用该接口下单的总金额】 单位分，使用该接口下单的总金额。 订单总金额（total_fee） = 医保统筹支付金额（med_ins_gov_fee） + 医保个账支付金额（med_ins_self_fee） +
         * 医保其他支付金额（med_ins_other_fee） + 需要微信支付的金额（wechat_pay_ca…
         */
        @JsonProperty("total_fee")
        private Long totalFee;
        /**
         * 【医保局结算后，医保统筹支付金额】 单位分，医保局结算后，医保统筹支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_gov_fee")
        private Long medInsGovFee;
        /**
         * 【医保局结算后，医保个账支付金额】 单位分，医保局结算后，医保个账支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_self_fee")
        private Long medInsSelfFee;
        /**
         * 【医保局结算后，医保其他支付金额】 单位分，医保局结算后，医保统筹、个账之外的其他津贴支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_other_fee")
        private Long medInsOtherFee;
        /**
         * 【医保局结算后，需要自费的金额】 单位分，医保局结算后，需要自费的金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_cash_fee")
        private Long medInsCashFee;
        /**
         * 【实际需要用户微信支付的金额】 单位分，实际需要用户微信支付的金额。 纯自费支付或医保自费混合支付时必填，纯医保支付时禁止填写。 实际需要用户微信支付的金额（wechat_pay_cash_fee）=
         * 医保结算后需要自费的金额（med_ins_cash_fee）+ 现金补充金额（cash_add_detail） - 现…
         */
        @JsonProperty("wechat_pay_cash_fee")
        private Long wechatPayCashFee;
        /**
         * 【现金补充列表】 有运费等医保订单外加收的费用时必填。在接口说明示例中，该值为快递费20元。
         */
        @JsonProperty("cash_add_detail")
        private List<CashAddDetail> cashAddDetail;
        /**
         * 【现金减免列表】 有预交金等医保订单外减免的费用时必填。在接口说明示例中，该值为预存款100元。
         */
        @JsonProperty("cash_reduce_detail")
        private List<CashReduceDetail> cashReduceDetail;
        /**
         * 【回调通知URL】 通知URL必须为直接可访问的URL，不允许携带查询串，要求必须为HTTPS地址。
         */
        @JsonProperty("callback_url")
        private String callbackUrl;
        /**
         * 【自费预下单ID】 微信支付预支付交易会话标识。用于后续接口调用中使用，该值有效期为2小时。 纯自费支付或医保自费混合支付时必填，纯医保支付时禁止填写。
         */
        @JsonProperty("prepay_id")
        private String prepayId;
        /**
         * 【医疗机构透传给医保的数据】 沿用地方医保局定义。
         */
        @JsonProperty("passthrough_request_content")
        private String passthroughRequestContent;
        /**
         * 【扩展字段】 医疗机构与微信医保约定的扩展字段
         */
        @JsonProperty("extends")
        private String extendsValue;
        /**
         * 【附加数据】 查询与通知中返回，医疗机构可用于自定义业务逻辑
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【渠道号】 由腾讯工程师分配的渠道号，给医疗机构使用，标记医保支付渠道信息。
         */
        @JsonProperty("channel_no")
        private String channelNo;
        /**
         * 【是否到医保局测试环境下单】 true：到医保局测试环境下医保单 false或不填：到医保局正式环境下医保单 该字段主要为了方便接入。医疗机构在联调阶段： 医疗机构可能在微信支付正式环境下自费单。
         * 医疗机构只能在医保局测试环境下医保单。 如果此字段为true，即使医疗机构在微信支付正式环境下自费单，仍然到医保局的测试环…
         */
        @JsonProperty("med_ins_test_env")
        private Boolean medInsTestEnv;

        public String getMixPayType() {
            return mixPayType;
        }

        public void setMixPayType(String mixPayType) {
            this.mixPayType = mixPayType;
        }

        public String getOrderType() {
            return orderType;
        }

        public void setOrderType(String orderType) {
            this.orderType = orderType;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Payer getPayer() {
            return payer;
        }

        public void setPayer(Payer payer) {
            this.payer = payer;
        }

        public Boolean getPayForRelatives() {
            return payForRelatives;
        }

        public void setPayForRelatives(Boolean payForRelatives) {
            this.payForRelatives = payForRelatives;
        }

        public Relative getRelative() {
            return relative;
        }

        public void setRelative(Relative relative) {
            this.relative = relative;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getSerialNo() {
            return serialNo;
        }

        public void setSerialNo(String serialNo) {
            this.serialNo = serialNo;
        }

        public String getPayOrderId() {
            return payOrderId;
        }

        public void setPayOrderId(String payOrderId) {
            this.payOrderId = payOrderId;
        }

        public String getPayAuthNo() {
            return payAuthNo;
        }

        public void setPayAuthNo(String payAuthNo) {
            this.payAuthNo = payAuthNo;
        }

        public String getGeoLocation() {
            return geoLocation;
        }

        public void setGeoLocation(String geoLocation) {
            this.geoLocation = geoLocation;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getMedInstName() {
            return medInstName;
        }

        public void setMedInstName(String medInstName) {
            this.medInstName = medInstName;
        }

        public String getMedInstNo() {
            return medInstNo;
        }

        public void setMedInstNo(String medInstNo) {
            this.medInstNo = medInstNo;
        }

        public String getMedInsOrderCreateTime() {
            return medInsOrderCreateTime;
        }

        public void setMedInsOrderCreateTime(String medInsOrderCreateTime) {
            this.medInsOrderCreateTime = medInsOrderCreateTime;
        }

        public Long getTotalFee() {
            return totalFee;
        }

        public void setTotalFee(Long totalFee) {
            this.totalFee = totalFee;
        }

        public Long getMedInsGovFee() {
            return medInsGovFee;
        }

        public void setMedInsGovFee(Long medInsGovFee) {
            this.medInsGovFee = medInsGovFee;
        }

        public Long getMedInsSelfFee() {
            return medInsSelfFee;
        }

        public void setMedInsSelfFee(Long medInsSelfFee) {
            this.medInsSelfFee = medInsSelfFee;
        }

        public Long getMedInsOtherFee() {
            return medInsOtherFee;
        }

        public void setMedInsOtherFee(Long medInsOtherFee) {
            this.medInsOtherFee = medInsOtherFee;
        }

        public Long getMedInsCashFee() {
            return medInsCashFee;
        }

        public void setMedInsCashFee(Long medInsCashFee) {
            this.medInsCashFee = medInsCashFee;
        }

        public Long getWechatPayCashFee() {
            return wechatPayCashFee;
        }

        public void setWechatPayCashFee(Long wechatPayCashFee) {
            this.wechatPayCashFee = wechatPayCashFee;
        }

        public List<CashAddDetail> getCashAddDetail() {
            return cashAddDetail;
        }

        public void setCashAddDetail(List<CashAddDetail> cashAddDetail) {
            this.cashAddDetail = cashAddDetail;
        }

        public List<CashReduceDetail> getCashReduceDetail() {
            return cashReduceDetail;
        }

        public void setCashReduceDetail(List<CashReduceDetail> cashReduceDetail) {
            this.cashReduceDetail = cashReduceDetail;
        }

        public String getCallbackUrl() {
            return callbackUrl;
        }

        public void setCallbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
        }

        public String getPrepayId() {
            return prepayId;
        }

        public void setPrepayId(String prepayId) {
            this.prepayId = prepayId;
        }

        public String getPassthroughRequestContent() {
            return passthroughRequestContent;
        }

        public void setPassthroughRequestContent(String passthroughRequestContent) {
            this.passthroughRequestContent = passthroughRequestContent;
        }

        public String getExtendsValue() {
            return extendsValue;
        }

        public void setExtendsValue(String extendsValue) {
            this.extendsValue = extendsValue;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getChannelNo() {
            return channelNo;
        }

        public void setChannelNo(String channelNo) {
            this.channelNo = channelNo;
        }

        public Boolean getMedInsTestEnv() {
            return medInsTestEnv;
        }

        public void setMedInsTestEnv(Boolean medInsTestEnv) {
            this.medInsTestEnv = medInsTestEnv;
        }


        class Payer {
            /**
             * 【真实姓名】 需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考 获取平台证书序列号、 平台证书加密敏感信息指引
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【个人身份ID摘要】 证件号码MD5摘要，摘要为数字和小写字母组合，并使用微信支付公钥加密。证件号码中如有字母，需要转成大写后再计算MD5；居民身份证为15位时需先转换为18位。 例如居民身份证：
             * 44030019000101123x 按照规则计算后为 09eb26e839ff3a2e3980352ae45ef09e…
             */
            @JsonProperty("id_digest")
            private String idDigest;
            /**
             * 【证件类型】 证件类型。支持居民身份证、澳门居民往来内地通行证、台湾居民来往大陆通行证、香港居民往来内地通行证、外国人永久居留证、外国人护照、户口本、港澳居民居住证、台湾居民居住证。 可选取值
             * UNKNOWN_USER_CARD_TYPE: 未知证件类型 ID_CARD: 居民身份证 MAINLAND_TRAVEL_P…
             */
            @JsonProperty("card_type")
            private String cardType;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getIdDigest() {
                return idDigest;
            }

            public void setIdDigest(String idDigest) {
                this.idDigest = idDigest;
            }

            public String getCardType() {
                return cardType;
            }

            public void setCardType(String cardType) {
                this.cardType = cardType;
            }

        }

        class Relative {
            /**
             * 【真实姓名】 需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考 获取平台证书序列号、 平台证书加密敏感信息指引
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【个人身份ID摘要】 证件号码MD5摘要，摘要为数字和小写字母组合，并使用微信支付公钥加密。证件号码中如有字母，需要转成大写后再计算MD5；居民身份证为15位时需先转换为18位。 例如居民身份证：
             * 44030019000101123x 按照规则计算后为 09eb26e839ff3a2e3980352ae45ef09e…
             */
            @JsonProperty("id_digest")
            private String idDigest;
            /**
             * 【证件类型】 证件类型。支持居民身份证、澳门居民往来内地通行证、台湾居民来往大陆通行证、香港居民往来内地通行证、外国人永久居留证、外国人护照、户口本、港澳居民居住证、台湾居民居住证。 可选取值
             * UNKNOWN_USER_CARD_TYPE: 未知证件类型 ID_CARD: 居民身份证 MAINLAND_TRAVEL_P…
             */
            @JsonProperty("card_type")
            private String cardType;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getIdDigest() {
                return idDigest;
            }

            public void setIdDigest(String idDigest) {
                this.idDigest = idDigest;
            }

            public String getCardType() {
                return cardType;
            }

            public void setCardType(String cardType) {
                this.cardType = cardType;
            }

        }

        class CashAddDetail {
            /**
             * 【现金补充金额】 单位分，现金补充金额
             */
            @JsonProperty("cash_add_fee")
            private Long cashAddFee;
            /**
             * 【现金补充类型】 现金补充类型 可选取值 DEFAULT_ADD_TYPE: 默认显示“机构加收费用” FREIGHT: 运费 OTHER_MEDICAL_EXPENSES: 其他医疗费用
             */
            @JsonProperty("cash_add_type")
            private String cashAddType;

            public Long getCashAddFee() {
                return cashAddFee;
            }

            public void setCashAddFee(Long cashAddFee) {
                this.cashAddFee = cashAddFee;
            }

            public String getCashAddType() {
                return cashAddType;
            }

            public void setCashAddType(String cashAddType) {
                this.cashAddType = cashAddType;
            }

        }

        class CashReduceDetail {
            /**
             * 【现金减免金额】 现金减免金额
             */
            @JsonProperty("cash_reduce_fee")
            private Long cashReduceFee;
            /**
             * 【现金减免类型】 现金减免类型 可选取值 DEFAULT_REDUCE_TYPE: 默认为“机构优惠金额” HOSPITAL_REDUCE: 医院减免 PHARMACY_DISCOUNT: 药店优惠
             * DISCOUNT: 优惠金 PRE_PAYMENT: 预缴金 DEPOSIT_DEDUCTION: 押金抵扣
             */
            @JsonProperty("cash_reduce_type")
            private String cashReduceType;

            public Long getCashReduceFee() {
                return cashReduceFee;
            }

            public void setCashReduceFee(Long cashReduceFee) {
                this.cashReduceFee = cashReduceFee;
            }

            public String getCashReduceType() {
                return cashReduceType;
            }

            public void setCashReduceType(String cashReduceType) {
                this.cashReduceType = cashReduceType;
            }

        }
    }

    class CreateMedicalOrderResp {
        /**
         * 【医保自费混合订单号】 唯一定义此资源的标识
         */
        @JsonProperty("mix_trade_no")
        private String mixTradeNo;
        /**
         * 【医保自费混合订单支付状态】 医保自费混合订单支付状态 可选取值 UNKNOWN_MIX_PAY_STATUS: 未知类型，需报错 MIX_PAY_CREATED: 等待支付 MIX_PAY_SUCCESS:
         * 支付成功 MIX_PAY_REFUND: 自费和医保均已退款 MIX_PAY_FAIL: 支付失败
         */
        @JsonProperty("mix_pay_status")
        private String mixPayStatus;
        /**
         * 【混合订单中自费部分的支付状态】 混合订单中自费部分的支付状态 可选取值 UNKNOWN_SELF_PAY_STATUS: 未知类型，需报错 SELF_PAY_CREATED: 等待支付
         * SELF_PAY_SUCCESS: 支付成功 SELF_PAY_REFUND: 已退款 SELF_PAY_FAIL: 支付失败 NO…
         */
        @JsonProperty("self_pay_status")
        private String selfPayStatus;
        /**
         * 【混合订单中医保部分的支付状态】 混合订单中医保部分的支付状态 可选取值 UNKNOWN_MED_INS_PAY_STATUS: 未知类型，需报错 MED_INS_PAY_CREATED: 等待支付
         * MED_INS_PAY_SUCCESS: 支付成功 MED_INS_PAY_REFUND: 已退款 MED_INS_PA…
         */
        @JsonProperty("med_ins_pay_status")
        private String medInsPayStatus;
        /**
         * 【订单支付时间】 遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE
         */
        @JsonProperty("paid_time")
        private String paidTime;
        /**
         * 【支付完成后医保局返回内容】 支付完成后医保局返回内容（透传给医疗机构）
         */
        @JsonProperty("passthrough_response_content")
        private String passthroughResponseContent;
        /**
         * 【混合支付类型】 混合支付类型 可选取值 UNKNOWN_MIX_PAY_TYPE: 未知的混合支付类型，会被拦截。 CASH_ONLY:
         * 只向微信支付下单，没有向医保局下单。包括没有向医保局上传费用明细、预结算。 - med_ins_gov_fee、 med_ins_self_fee、 med_ins_other_f…
         */
        @JsonProperty("mix_pay_type")
        private String mixPayType;
        /**
         * 【订单类型】 订单类型 可选取值 UNKNOWN_ORDER_TYPE: 未知类型，会被拦截 REG_PAY: 挂号支付 DIAG_PAY: 诊间支付 COVID_EXAM_PAY: 新冠检测费用（核酸）
         * IN_HOSP_PAY: 住院费支付 PHARMACY_PAY: 药店支付 INSURANCE_PAY: 保险费支…
         */
        @JsonProperty("order_type")
        private String orderType;
        /**
         * 【医疗机构的公众号ID】 医疗机构的公众号ID
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【用户在appid下的唯一标识】 用户在appid下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【是否代亲属支付】 不传默认替本人支付 代亲属支付：true 本人支付：false
         */
        @JsonProperty("pay_for_relatives")
        private Boolean payForRelatives;
        /**
         * 【商户订单号】 纯自费支付和医保自费混合支付场景均涉及向微信支付下单，商户需要调两次接口： 商户向微信支付下单获取微信支付凭证，请求中会带上out_trade_no。
         * 下单成功后，商户调用混合下单的接口（即该接口），请求中也会带上out_trade_no。 需要注意： 1和2请求中的out_trade_no应该一致，不…
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;
        /**
         * 【医疗机构订单号】 例如医院HIS系统订单号。传与【6201】费用明细上传中medOrgOrd字段一样的值，局端会校验，不一致将会支付失败。
         * 多个out_trade_no可以对应同一个serial_no。比如用户第一次下单漏算了快递费，导致实际需要用户微信支付的金额（wechat_pay_cash_fee）填错了。此时…
         */
        @JsonProperty("serial_no")
        private String serialNo;
        /**
         * 【医保局返回的支付单ID】 含医保下单时，医保局返回的支付单ID。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_order_id")
        private String payOrderId;
        /**
         * 【医保局返回的支付授权码】 含医保下单时，医保局返回的支付授权码。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("pay_auth_no")
        private String payAuthNo;
        /**
         * 【用户定位信息】 含医保下单时必填，用户定位信息，经纬度。格式：经度,纬度。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("geo_location")
        private String geoLocation;
        /**
         * 【城市ID】 一般为申请接入城市的编码，由腾讯侧对接时提供，部分地区与标准地区编码有差异。 详细城市ID可查看 微信医保移动支付接口文档，附录-统一下单接口城市ID。
         */
        @JsonProperty("city_id")
        private String cityId;
        /**
         * 【医疗机构名称】 医疗机构名称
         */
        @JsonProperty("med_inst_name")
        private String medInstName;
        /**
         * 【医疗机构编码】 医保局提供的医疗机构编码
         */
        @JsonProperty("med_inst_no")
        private String medInstNo;
        /**
         * 【医保下单时间】 医保下单必填，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_order_create_time")
        private String medInsOrderCreateTime;
        /**
         * 【使用该接口下单的总金额】 单位分，使用该接口下单的总金额。 订单总金额（total_fee） = 医保统筹支付金额（med_ins_gov_fee）+ 医保个账支付金额（med_ins_self_fee）+
         * 医保其他支付金额（med_ins_other_fee） + 需要微信支付的金额（wechat_pay_cash…
         */
        @JsonProperty("total_fee")
        private Long totalFee;
        /**
         * 【医保局结算后，医保统筹支付金额】 单位分，医保局结算后，医保统筹支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_gov_fee")
        private Long medInsGovFee;
        /**
         * 【医保局结算后，医保个账支付金额】 单位分，医保局结算后，医保个账支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_self_fee")
        private Long medInsSelfFee;
        /**
         * 【医保局结算后，医保其他支付金额】 单位分，医保局结算后，医保统筹、个账之外的其他津贴支付金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_other_fee")
        private Long medInsOtherFee;
        /**
         * 【医保局结算后，需要自费的金额】 单位分，医保局结算后，需要自费的金额，结算后金额为0也需要填写。 纯医保支付或医保自费混合支付时该字段必填，纯自费支付时禁止填写。
         */
        @JsonProperty("med_ins_cash_fee")
        private Long medInsCashFee;
        /**
         * 【实际需要用户微信支付的金额】 单位分，实际需要用户微信支付的金额。 纯自费支付或医保自费混合支付时必填，纯医保支付时禁止填写。 实际需要用户微信支付的金额（wechat_pay_cash_fee）=
         * 医保结算后需要自费的金额（med_ins_cash_fee）+ 现金补充金额（cash_add_detail） - 现…
         */
        @JsonProperty("wechat_pay_cash_fee")
        private Long wechatPayCashFee;
        /**
         * 【现金补充列表】 有运费等医保订单外加收的费用时必填。在接口说明示例中，该值为快递费20元。
         */
        @JsonProperty("cash_add_detail")
        private List<CashAddDetail> cashAddDetail;
        /**
         * 【现金减免列表】 有预交金等医保订单外减免的费用时必填。在接口说明示例中，该值为预存款100元。
         */
        @JsonProperty("cash_reduce_detail")
        private List<CashReduceDetail> cashReduceDetail;
        /**
         * 【回调通知URL】 通知URL必须为直接可访问的URL，不允许携带查询串，要求必须为HTTPS地址。
         */
        @JsonProperty("callback_url")
        private String callbackUrl;
        /**
         * 【自费预下单ID】 微信支付预支付交易会话标识。用于后续接口调用中使用，该值有效期为2小时
         */
        @JsonProperty("prepay_id")
        private String prepayId;
        /**
         * 【医疗机构透传给医保的数据】 沿用地方医保局定义，不包含 pay_auth_no、 pay_ord_id、 setl_latlnt
         */
        @JsonProperty("passthrough_request_content")
        private String passthroughRequestContent;
        /**
         * 【扩展字段】 医疗机构与微信医保约定的扩展字段
         */
        @JsonProperty("extends")
        private String extendsValue;
        /**
         * 【附加数据】 查询与通知中返回，医疗机构可用于自定义业务逻辑
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 【渠道号】 由腾讯工程师分配的渠道号，给医疗机构使用，标记医保支付渠道信息。
         */
        @JsonProperty("channel_no")
        private String channelNo;
        /**
         * 【是否到医保局测试环境下单】 true：到医保局测试环境下医保单 false或不填：到医保局正式环境下医保单 该字段主要为了方便接入。医疗机构在联调阶段： 医疗机构可能在微信支付正式环境下自费单。
         * 医疗机构只能在医保局测试环境下医保单。 如果此字段为true，即使医疗机构在微信支付正式环境下自费单，仍然到医保局的测试环…
         */
        @JsonProperty("med_ins_test_env")
        private Boolean medInsTestEnv;
        /**
         * 【医保支付失败原因】 仅在医保支付状态为MED_INS_PAY_FAIL时返回，描述医保支付失败的原因。
         */
        @JsonProperty("med_ins_fail_reason")
        private String medInsFailReason;

        public String getMixTradeNo() {
            return mixTradeNo;
        }

        public void setMixTradeNo(String mixTradeNo) {
            this.mixTradeNo = mixTradeNo;
        }

        public String getMixPayStatus() {
            return mixPayStatus;
        }

        public void setMixPayStatus(String mixPayStatus) {
            this.mixPayStatus = mixPayStatus;
        }

        public String getSelfPayStatus() {
            return selfPayStatus;
        }

        public void setSelfPayStatus(String selfPayStatus) {
            this.selfPayStatus = selfPayStatus;
        }

        public String getMedInsPayStatus() {
            return medInsPayStatus;
        }

        public void setMedInsPayStatus(String medInsPayStatus) {
            this.medInsPayStatus = medInsPayStatus;
        }

        public String getPaidTime() {
            return paidTime;
        }

        public void setPaidTime(String paidTime) {
            this.paidTime = paidTime;
        }

        public String getPassthroughResponseContent() {
            return passthroughResponseContent;
        }

        public void setPassthroughResponseContent(String passthroughResponseContent) {
            this.passthroughResponseContent = passthroughResponseContent;
        }

        public String getMixPayType() {
            return mixPayType;
        }

        public void setMixPayType(String mixPayType) {
            this.mixPayType = mixPayType;
        }

        public String getOrderType() {
            return orderType;
        }

        public void setOrderType(String orderType) {
            this.orderType = orderType;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Boolean getPayForRelatives() {
            return payForRelatives;
        }

        public void setPayForRelatives(Boolean payForRelatives) {
            this.payForRelatives = payForRelatives;
        }

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

        public String getSerialNo() {
            return serialNo;
        }

        public void setSerialNo(String serialNo) {
            this.serialNo = serialNo;
        }

        public String getPayOrderId() {
            return payOrderId;
        }

        public void setPayOrderId(String payOrderId) {
            this.payOrderId = payOrderId;
        }

        public String getPayAuthNo() {
            return payAuthNo;
        }

        public void setPayAuthNo(String payAuthNo) {
            this.payAuthNo = payAuthNo;
        }

        public String getGeoLocation() {
            return geoLocation;
        }

        public void setGeoLocation(String geoLocation) {
            this.geoLocation = geoLocation;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getMedInstName() {
            return medInstName;
        }

        public void setMedInstName(String medInstName) {
            this.medInstName = medInstName;
        }

        public String getMedInstNo() {
            return medInstNo;
        }

        public void setMedInstNo(String medInstNo) {
            this.medInstNo = medInstNo;
        }

        public String getMedInsOrderCreateTime() {
            return medInsOrderCreateTime;
        }

        public void setMedInsOrderCreateTime(String medInsOrderCreateTime) {
            this.medInsOrderCreateTime = medInsOrderCreateTime;
        }

        public Long getTotalFee() {
            return totalFee;
        }

        public void setTotalFee(Long totalFee) {
            this.totalFee = totalFee;
        }

        public Long getMedInsGovFee() {
            return medInsGovFee;
        }

        public void setMedInsGovFee(Long medInsGovFee) {
            this.medInsGovFee = medInsGovFee;
        }

        public Long getMedInsSelfFee() {
            return medInsSelfFee;
        }

        public void setMedInsSelfFee(Long medInsSelfFee) {
            this.medInsSelfFee = medInsSelfFee;
        }

        public Long getMedInsOtherFee() {
            return medInsOtherFee;
        }

        public void setMedInsOtherFee(Long medInsOtherFee) {
            this.medInsOtherFee = medInsOtherFee;
        }

        public Long getMedInsCashFee() {
            return medInsCashFee;
        }

        public void setMedInsCashFee(Long medInsCashFee) {
            this.medInsCashFee = medInsCashFee;
        }

        public Long getWechatPayCashFee() {
            return wechatPayCashFee;
        }

        public void setWechatPayCashFee(Long wechatPayCashFee) {
            this.wechatPayCashFee = wechatPayCashFee;
        }

        public List<CashAddDetail> getCashAddDetail() {
            return cashAddDetail;
        }

        public void setCashAddDetail(List<CashAddDetail> cashAddDetail) {
            this.cashAddDetail = cashAddDetail;
        }

        public List<CashReduceDetail> getCashReduceDetail() {
            return cashReduceDetail;
        }

        public void setCashReduceDetail(List<CashReduceDetail> cashReduceDetail) {
            this.cashReduceDetail = cashReduceDetail;
        }

        public String getCallbackUrl() {
            return callbackUrl;
        }

        public void setCallbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
        }

        public String getPrepayId() {
            return prepayId;
        }

        public void setPrepayId(String prepayId) {
            this.prepayId = prepayId;
        }

        public String getPassthroughRequestContent() {
            return passthroughRequestContent;
        }

        public void setPassthroughRequestContent(String passthroughRequestContent) {
            this.passthroughRequestContent = passthroughRequestContent;
        }

        public String getExtendsValue() {
            return extendsValue;
        }

        public void setExtendsValue(String extendsValue) {
            this.extendsValue = extendsValue;
        }

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getChannelNo() {
            return channelNo;
        }

        public void setChannelNo(String channelNo) {
            this.channelNo = channelNo;
        }

        public Boolean getMedInsTestEnv() {
            return medInsTestEnv;
        }

        public void setMedInsTestEnv(Boolean medInsTestEnv) {
            this.medInsTestEnv = medInsTestEnv;
        }

        public String getMedInsFailReason() {
            return medInsFailReason;
        }

        public void setMedInsFailReason(String medInsFailReason) {
            this.medInsFailReason = medInsFailReason;
        }


        class CashAddDetail {
            /**
             * 【现金补充金额】 单位分，现金补充金额
             */
            @JsonProperty("cash_add_fee")
            private Long cashAddFee;
            /**
             * 【现金补充类型】 现金补充类型 可选取值 DEFAULT_ADD_TYPE: 默认显示“机构加收费用” FREIGHT: 运费 OTHER_MEDICAL_EXPENSES: 其他医疗费用
             */
            @JsonProperty("cash_add_type")
            private String cashAddType;

            public Long getCashAddFee() {
                return cashAddFee;
            }

            public void setCashAddFee(Long cashAddFee) {
                this.cashAddFee = cashAddFee;
            }

            public String getCashAddType() {
                return cashAddType;
            }

            public void setCashAddType(String cashAddType) {
                this.cashAddType = cashAddType;
            }

        }

        class CashReduceDetail {
            /**
             * 【现金减免金额】 现金减免金额
             */
            @JsonProperty("cash_reduce_fee")
            private Long cashReduceFee;
            /**
             * 【现金减免类型】 现金减免类型 可选取值 DEFAULT_REDUCE_TYPE: 默认为“机构优惠金额” HOSPITAL_REDUCE: 医院减免 PHARMACY_DISCOUNT: 药店优惠
             * DISCOUNT: 优惠金 PRE_PAYMENT: 预缴金 DEPOSIT_DEDUCTION: 押金抵扣
             */
            @JsonProperty("cash_reduce_type")
            private String cashReduceType;

            public Long getCashReduceFee() {
                return cashReduceFee;
            }

            public void setCashReduceFee(Long cashReduceFee) {
                this.cashReduceFee = cashReduceFee;
            }

            public String getCashReduceType() {
                return cashReduceType;
            }

            public void setCashReduceType(String cashReduceType) {
                this.cashReduceType = cashReduceType;
            }

        }
    }
}
