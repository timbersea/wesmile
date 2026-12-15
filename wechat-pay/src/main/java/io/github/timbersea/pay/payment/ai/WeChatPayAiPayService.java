package io.github.timbersea.pay.payment.ai;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信支付 - AI支付
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayAiPayService {

    /**
     * Agent 触发 x402 支付的场景下，服务开发者需调用该接口在微信支付侧完成预下单，生成用于触发支付的一次性支付凭证(payment_code)。
     */
    @POST("/aipay/preorder")
    X402PreorderResp x402Preorder(@Body X402PreorderReq req);

    class X402PreorderReq {
        /**
         * 【预下单信息】x402 预下单的业务信息主体，所有业务字段均包含在该对象内。
         */
        @JsonProperty("payment_required")
        private PaymentRequired paymentRequired;

        public PaymentRequired getPaymentRequired() {
            return paymentRequired;
        }

        public void setPaymentRequired(PaymentRequired paymentRequired) {
            this.paymentRequired = paymentRequired;
        }


        class PaymentRequired {
            /**
             * 【Skill 信息】Skill 信息对象。SKILLHUB 平台必填。
             */
            @JsonProperty("skill_info")
            private SkillInfo skillInfo;
            /**
             * 【支付类型】当前支持的取值： GOODS_PAY：商品付费，即按商业支付订单付费。
             */
            @JsonProperty("pay_type")
            private String payType;
            /**
             * 【付费方式】当前支持的取值： AUTH_AND_PAY：授权即支付，当前仅支持该方式。
             */
            @JsonProperty("pay_mode")
            private String payMode;
            /**
             * 【授权超时时间】Unix 秒级时间戳字符串，用户须在该时间之前完成授权，最长 15 分钟。该时间同时作为应答返回的 payment_code 的有效期（仅为请求字段，应答不回显）。示例：1747901100
             */
            @JsonProperty("expires_at")
            private String expiresAt;
            /**
             * 【支付信息列表】支付信息列表，至少传入 1 条。
             */
            @JsonProperty("pay_items")
            private List<PayItems> payItems;

            public SkillInfo getSkillInfo() {
                return skillInfo;
            }

            public void setSkillInfo(SkillInfo skillInfo) {
                this.skillInfo = skillInfo;
            }

            public String getPayType() {
                return payType;
            }

            public void setPayType(String payType) {
                this.payType = payType;
            }

            public String getPayMode() {
                return payMode;
            }

            public void setPayMode(String payMode) {
                this.payMode = payMode;
            }

            public String getExpiresAt() {
                return expiresAt;
            }

            public void setExpiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
            }

            public List<PayItems> getPayItems() {
                return payItems;
            }

            public void setPayItems(List<PayItems> payItems) {
                this.payItems = payItems;
            }


            class SkillInfo {
                /**
                 * 【Skill 标识】Skill 标识，对应 Skill 定义中的 name。SKILLHUB 平台必填。
                 */
                @JsonProperty("skill_id")
                private String skillId;
                /**
                 * 【Skill 版本号】Skill 的版本号。SKILLHUB 平台必填。示例：1.0.0
                 */
                @JsonProperty("skill_version")
                private String skillVersion;

                public String getSkillId() {
                    return skillId;
                }

                public void setSkillId(String skillId) {
                    this.skillId = skillId;
                }

                public String getSkillVersion() {
                    return skillVersion;
                }

                public void setSkillVersion(String skillVersion) {
                    this.skillVersion = skillVersion;
                }

            }

            class PayItems {
                /**
                 * 【产品标识】产品标识。SKILLHUB 平台必填。
                 */
                @JsonProperty("product_id")
                private String productId;
                /**
                 * 【支付信息】支付信息对象。
                 */
                @JsonProperty("pay_data")
                private PayData payData;

                public String getProductId() {
                    return productId;
                }

                public void setProductId(String productId) {
                    this.productId = productId;
                }

                public PayData getPayData() {
                    return payData;
                }

                public void setPayData(PayData payData) {
                    this.payData = payData;
                }


                class PayData {
                    /**
                     * 【支付信息类型】支持的取值： code_url / prepay_id / h5_url。
                     */
                    @JsonProperty("type")
                    private String type;
                    /**
                     * 【支付信息内容】按 type 填入对应下单接口的返回值。
                     */
                    @JsonProperty("value")
                    private String value;

                    public String getType() {
                        return type;
                    }

                    public void setType(String type) {
                        this.type = type;
                    }

                    public String getValue() {
                        return value;
                    }

                    public void setValue(String value) {
                        this.value = value;
                    }

                }
            }
        }
    }

    class X402PreorderResp {
        /**
         * 【一次性支付凭证】用于触发支付的一次性凭证。有效期对应请求传入的 expires_at（最长 15 分钟）；凭证过期或已被使用后，需重新调用本接口获取新的 payment_code。
         */
        @JsonProperty("payment_code")
        private String paymentCode;

        public String getPaymentCode() {
            return paymentCode;
        }

        public void setPaymentCode(String paymentCode) {
            this.paymentCode = paymentCode;
        }

    }
}
