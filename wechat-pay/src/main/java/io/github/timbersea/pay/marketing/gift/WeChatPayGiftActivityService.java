package io.github.timbersea.pay.marketing.gift;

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
 * 微信支付 - 支付有礼
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayGiftActivityService {

    /**
     * 使用场景：商户创建活动后，可以通过该接口查询支付有礼的活动详情，用于管理活动。 可调用商户：商户/服务商/渠道商
     */
    @GET("/v3/marketing/paygiftactivity/activities/{activity_id}")
    GetActivityResp getActivity(@Path("activity_id") String activityId);

    /**
     * 使用场景：商户可以创建满额送活动，用户支付后送全场券，提升交易额。 可调用商户：商户/服务商/渠道商
     */
    @POST("/v3/marketing/paygiftactivity/unique-threshold-activity")
    CreatePayGiftActivityResp createPayGiftActivity(@Body CreatePayGiftActivityReq req);

    /**
     * 使用场景：商户创建活动后，可以通过该接口查询支付有礼的发券商户号，用于管理活动。 可调用商户：商户/服务商/渠道商
     */
    @GET("/v3/marketing/paygiftactivity/activities/{activity_id}/merchants")
    GetActivityMerchantsResp getActivityMerchants(@Path("activity_id") String activityId,
                                                  @Query("offset") Long offset, @Query("limit") Long limit);

    /**
     * 使用场景：商户创建活动后，可以通过该接口删除支付有礼的发券商户号，用于管理活动。 可调用商户：商户/服务商/渠道商
     */
    @POST("/v3/marketing/paygiftactivity/activities/{activity_id}/merchants/delete")
    DeleteActivityMerchantsResp deleteActivityMerchants(@Path("activity_id") String activityId,
                                                        @Body DeleteActivityMerchantsReq req);

    /**
     * 使用场景：商户可以通过该接口停止支付有礼活动。 可调用商户：商户/服务商/渠道商
     */
    @POST("/v3/marketing/paygiftactivity/activities/{activity_id}/terminate")
    TerminateActivityResp terminateActivity(@Path("activity_id") String activityId);

    /**
     * 使用场景：商户创建活动后，可以通过该接口增加支付有礼的发券商户号，用于管理活动。 可调用商户：商户/服务商/渠道商
     */
    @POST("/v3/marketing/paygiftactivity/activities/{activity_id}/merchants/add")
    AddActivityMerchantsResp addActivityMerchants(@Path("activity_id") String activityId,
                                                  @Body AddActivityMerchantsReq req);

    /**
     * 使用场景：商户创建活动后，可以通过该接口查询支付有礼的活动指定商品，用于管理活动。 可调用商户：商户/服务商/渠道商
     */
    @GET("/v3/marketing/paygiftactivity/activities/{activity_id}/goods")
    GetActivityGoodsResp getActivityGoods(@Path("activity_id") String activityId, @Query("offset") Long offset,
                                          @Query("limit") Long limit);

    /**
     * 使用场景：商户根据一定过滤条件，查询已创建的支付有礼活动。 可调用商户：商户/服务商/渠道商
     */
    @GET("/v3/marketing/paygiftactivity/activities")
    QueryPayGiftActivitiesResp queryPayGiftActivities(@Query("offset") Long offset, @Query("limit") Long limit,
                                                      @Query("activity_name") String activityName, @Query(
                                                              "activity_status") String activityStatus, @Query(
                                                                      "award_type") String awardType);

    /**
     * 通过本接口上传图片后可获得图片url地址。图片url可在微信支付营销相关的API使用，包括商家券、代金券、支付有礼等。 接口频率：100/min
     */
    @Multipart
    @POST("/v3/marketing/favor/media/image-upload")
    UploadMarketingImageResp uploadMarketingImage(@Part MultipartBody.Part file, @Part("meta") RequestBody meta);

    class GetActivityResp {
        /**
         * 【活动Id】 活动Id
         */
        @JsonProperty("activity_id")
        private String activityId;
        /**
         * 【活动类型】 活动类型 可选取值： FULL_SEND_ACT_TYPE: 满额送 STEP_SEND_ACT_TYPE: 阶梯送 SPECIFIC_SEND_ACT_TYPE: 满A送B
         */
        @JsonProperty("activity_type")
        private String activityType;
        /**
         * 【活动基本信息】 创建活动时录入的基本信息
         */
        @JsonProperty("activity_base_info")
        private ActivityBaseInfo activityBaseInfo;
        /**
         * 【活动奖品发放规则】 奖品派送规则，分别对应满送、阶梯送、满A送B中的一种
         */
        @JsonProperty("award_send_rule")
        private AwardSendRule awardSendRule;
        /**
         * 【活动高级设置】 创建时传入的高级设置信息
         */
        @JsonProperty("advanced_setting")
        private AdvancedSetting advancedSetting;
        /**
         * 【活动状态】 活动当前状态枚举值 可选取值： ACT_STATUS_UNKNOWN: 状态未知 CREATE_ACT_STATUS: 已创建 ONGOING_ACT_STATUS: 运行中
         * TERMINATE_ACT_STATUS: 已终止 STOP_ACT_STATUS: 已暂停 OVER_TIME_ACT_STAT…
         */
        @JsonProperty("activity_status")
        private String activityStatus;
        /**
         * 【创建商户号】 创建商户号
         */
        @JsonProperty("creator_merchant_id")
        private String creatorMerchantId;
        /**
         * 【所属商户号】 所属商户号
         */
        @JsonProperty("belong_merchant_id")
        private String belongMerchantId;
        /**
         * 【活动暂停时间】 活动暂停时间
         */
        @JsonProperty("pause_time")
        private String pauseTime;
        /**
         * 【活动恢复时间】 活动恢复时间
         */
        @JsonProperty("recovery_time")
        private String recoveryTime;
        /**
         * 【活动创建时间】 活动创建时间
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【活动更新时间】 活动更新时间
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }

        public String getActivityType() {
            return activityType;
        }

        public void setActivityType(String activityType) {
            this.activityType = activityType;
        }

        public ActivityBaseInfo getActivityBaseInfo() {
            return activityBaseInfo;
        }

        public void setActivityBaseInfo(ActivityBaseInfo activityBaseInfo) {
            this.activityBaseInfo = activityBaseInfo;
        }

        public AwardSendRule getAwardSendRule() {
            return awardSendRule;
        }

        public void setAwardSendRule(AwardSendRule awardSendRule) {
            this.awardSendRule = awardSendRule;
        }

        public AdvancedSetting getAdvancedSetting() {
            return advancedSetting;
        }

        public void setAdvancedSetting(AdvancedSetting advancedSetting) {
            this.advancedSetting = advancedSetting;
        }

        public String getActivityStatus() {
            return activityStatus;
        }

        public void setActivityStatus(String activityStatus) {
            this.activityStatus = activityStatus;
        }

        public String getCreatorMerchantId() {
            return creatorMerchantId;
        }

        public void setCreatorMerchantId(String creatorMerchantId) {
            this.creatorMerchantId = creatorMerchantId;
        }

        public String getBelongMerchantId() {
            return belongMerchantId;
        }

        public void setBelongMerchantId(String belongMerchantId) {
            this.belongMerchantId = belongMerchantId;
        }

        public String getPauseTime() {
            return pauseTime;
        }

        public void setPauseTime(String pauseTime) {
            this.pauseTime = pauseTime;
        }

        public String getRecoveryTime() {
            return recoveryTime;
        }

        public void setRecoveryTime(String recoveryTime) {
            this.recoveryTime = recoveryTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }


        class ActivityBaseInfo {
            /**
             * 【活动名称】 活动名称
             */
            @JsonProperty("activity_name")
            private String activityName;
            /**
             * 【活动副标题】 活动副标题
             */
            @JsonProperty("activity_second_title")
            private String activitySecondTitle;
            /**
             * 【商户logo】 商户logo，送出优惠券时展示
             */
            @JsonProperty("merchant_logo_url")
            private String merchantLogoUrl;
            /**
             * 【背景颜色】 代金券的背景颜色，可设置10种颜色，颜色取值可参考 开发指引 3.2.1 background_color取值，默认为微信支付绿色， 颜色取值为颜色图中的颜色名称。
             */
            @JsonProperty("background_color")
            private String backgroundColor;
            /**
             * 【活动开始时间】 活动开始时间，最长可以配置1年内的活动，活动有效期最长90天
             */
            @JsonProperty("begin_time")
            private String beginTime;
            /**
             * 【活动结束时间】 活动结束时间，最长可以配置1年内的活动，活动有效期最长90天
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【可用时间段】 可自定义活动有效时间内可用的多个时间段以及天内时间点
             */
            @JsonProperty("available_periods")
            private AvailablePeriods availablePeriods;
            /**
             * 【商户请求单号】 商户创建批次凭据号（格式：商户id+日期+流水号），商户侧需保持唯一性，可包含英文字母，数字，｜，_，*，-等内容，不允许出现其他不合法符号
             */
            @JsonProperty("out_request_no")
            private String outRequestNo;
            /**
             * 【投放目的】 OFF_LINE_PAY：拉用户回店消费；JUMP_MINI_APP：引导用户前往小程序消费 可选取值： OFF_LINE_PAY: 拉用户回店消费 JUMP_MINI_APP:
             * 引导用户前往小程序消费
             */
            @JsonProperty("delivery_purpose")
            private String deliveryPurpose;
            /**
             * 【商家小程序appid】 投放目的为跳转小程序时必填
             */
            @JsonProperty("mini_programs_appid")
            private String miniProgramsAppid;
            /**
             * 【商家小程序path】 投放目的为跳转小程序必填
             */
            @JsonProperty("mini_programs_path")
            private String miniProgramsPath;

            public String getActivityName() {
                return activityName;
            }

            public void setActivityName(String activityName) {
                this.activityName = activityName;
            }

            public String getActivitySecondTitle() {
                return activitySecondTitle;
            }

            public void setActivitySecondTitle(String activitySecondTitle) {
                this.activitySecondTitle = activitySecondTitle;
            }

            public String getMerchantLogoUrl() {
                return merchantLogoUrl;
            }

            public void setMerchantLogoUrl(String merchantLogoUrl) {
                this.merchantLogoUrl = merchantLogoUrl;
            }

            public String getBackgroundColor() {
                return backgroundColor;
            }

            public void setBackgroundColor(String backgroundColor) {
                this.backgroundColor = backgroundColor;
            }

            public String getBeginTime() {
                return beginTime;
            }

            public void setBeginTime(String beginTime) {
                this.beginTime = beginTime;
            }

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public AvailablePeriods getAvailablePeriods() {
                return availablePeriods;
            }

            public void setAvailablePeriods(AvailablePeriods availablePeriods) {
                this.availablePeriods = availablePeriods;
            }

            public String getOutRequestNo() {
                return outRequestNo;
            }

            public void setOutRequestNo(String outRequestNo) {
                this.outRequestNo = outRequestNo;
            }

            public String getDeliveryPurpose() {
                return deliveryPurpose;
            }

            public void setDeliveryPurpose(String deliveryPurpose) {
                this.deliveryPurpose = deliveryPurpose;
            }

            public String getMiniProgramsAppid() {
                return miniProgramsAppid;
            }

            public void setMiniProgramsAppid(String miniProgramsAppid) {
                this.miniProgramsAppid = miniProgramsAppid;
            }

            public String getMiniProgramsPath() {
                return miniProgramsPath;
            }

            public void setMiniProgramsPath(String miniProgramsPath) {
                this.miniProgramsPath = miniProgramsPath;
            }


            class AvailablePeriods {
                /**
                 * 【可用时间】 可用时间
                 */
                @JsonProperty("available_time")
                private List<AvailableTime> availableTime;
                /**
                 * 【每日可用时间】 每日可用时间
                 */
                @JsonProperty("available_day_time")
                private List<AvailableDayTime> availableDayTime;

                public List<AvailableTime> getAvailableTime() {
                    return availableTime;
                }

                public void setAvailableTime(List<AvailableTime> availableTime) {
                    this.availableTime = availableTime;
                }

                public List<AvailableDayTime> getAvailableDayTime() {
                    return availableDayTime;
                }

                public void setAvailableDayTime(List<AvailableDayTime> availableDayTime) {
                    this.availableDayTime = availableDayTime;
                }


                class AvailableTime {
                    /**
                     * 【可用开始时间】 可用开始时间
                     */
                    @JsonProperty("begin_time")
                    private String beginTime;
                    /**
                     * 【可用结束时间】 可用结束时间
                     */
                    @JsonProperty("end_time")
                    private String endTime;

                    public String getBeginTime() {
                        return beginTime;
                    }

                    public void setBeginTime(String beginTime) {
                        this.beginTime = beginTime;
                    }

                    public String getEndTime() {
                        return endTime;
                    }

                    public void setEndTime(String endTime) {
                        this.endTime = endTime;
                    }

                }

                class AvailableDayTime {
                    /**
                     * 【每日可用开始时间】 每日可用开始时间(格式:110000,表示11:00:00)
                     */
                    @JsonProperty("begin_day_time")
                    private String beginDayTime;
                    /**
                     * 【每日可用结束时间】 每日可用结束时间 (格式:135959,表示13:59:59)
                     */
                    @JsonProperty("end_day_time")
                    private String endDayTime;

                    public String getBeginDayTime() {
                        return beginDayTime;
                    }

                    public void setBeginDayTime(String beginDayTime) {
                        this.beginDayTime = beginDayTime;
                    }

                    public String getEndDayTime() {
                        return endDayTime;
                    }

                    public void setEndDayTime(String endDayTime) {
                        this.endDayTime = endDayTime;
                    }

                }
            }
        }

        class AwardSendRule {
            /**
             * 【满送活动奖品发放规则】
             */
            @JsonProperty("full_send_rule")
            private FullSendRule fullSendRule;

            public FullSendRule getFullSendRule() {
                return fullSendRule;
            }

            public void setFullSendRule(FullSendRule fullSendRule) {
                this.fullSendRule = fullSendRule;
            }


            class FullSendRule {
                /**
                 * 【消费金额门槛】 消费金额门槛 单位分
                 */
                @JsonProperty("transaction_amount_minimum")
                private Long transactionAmountMinimum;
                /**
                 * 【发放内容】 发放内容，可选单张券或礼包，选礼包时奖品限定3-5个 可选取值： SINGLE_COUPON: 单张券 GIFT_PACKAGE: 礼包
                 */
                @JsonProperty("send_content")
                private String sendContent;
                /**
                 * 【奖品类型】 奖品类型，暂时只支持商家券 可选取值： BUSIFAVOR: 商家券
                 */
                @JsonProperty("award_type")
                private String awardType;
                /**
                 * 【奖品基本信息列表】 奖品基本信息列表
                 */
                @JsonProperty("award_list")
                private List<AwardList> awardList;
                /**
                 * 【发券商户号选项】 发券商户号选取规则，支持选择在用券商户或手动输入商户号两种，选择手动时，发券商户号必填（商家券只支持手动输入） 可选取值： IN_SEVICE_COUPON_MERCHANT:
                 * 在用券商户号 MANUAL_INPUT_MERCHANT: 手动输入发券商户号
                 */
                @JsonProperty("merchant_option")
                private String merchantOption;
                /**
                 * 【发券商户号】 发券商户号，列表
                 */
                @JsonProperty("merchant_id_list")
                private List<String> merchantIdList;

                public Long getTransactionAmountMinimum() {
                    return transactionAmountMinimum;
                }

                public void setTransactionAmountMinimum(Long transactionAmountMinimum) {
                    this.transactionAmountMinimum = transactionAmountMinimum;
                }

                public String getSendContent() {
                    return sendContent;
                }

                public void setSendContent(String sendContent) {
                    this.sendContent = sendContent;
                }

                public String getAwardType() {
                    return awardType;
                }

                public void setAwardType(String awardType) {
                    this.awardType = awardType;
                }

                public List<AwardList> getAwardList() {
                    return awardList;
                }

                public void setAwardList(List<AwardList> awardList) {
                    this.awardList = awardList;
                }

                public String getMerchantOption() {
                    return merchantOption;
                }

                public void setMerchantOption(String merchantOption) {
                    this.merchantOption = merchantOption;
                }

                public List<String> getMerchantIdList() {
                    return merchantIdList;
                }

                public void setMerchantIdList(List<String> merchantIdList) {
                    this.merchantIdList = merchantIdList;
                }


                class AwardList {
                    /**
                     * 【代金券批次Id】 代金券批次Id
                     */
                    @JsonProperty("stock_id")
                    private String stockId;
                    /**
                     * 【奖品原始图（大图）】 奖品大图，必填
                     */
                    @JsonProperty("original_image_url")
                    private String originalImageUrl;
                    /**
                     * 【奖品缩略图（小图）】 奖品小图，当选多张券时必填
                     */
                    @JsonProperty("thumbnail_url")
                    private String thumbnailUrl;

                    public String getStockId() {
                        return stockId;
                    }

                    public void setStockId(String stockId) {
                        this.stockId = stockId;
                    }

                    public String getOriginalImageUrl() {
                        return originalImageUrl;
                    }

                    public void setOriginalImageUrl(String originalImageUrl) {
                        this.originalImageUrl = originalImageUrl;
                    }

                    public String getThumbnailUrl() {
                        return thumbnailUrl;
                    }

                    public void setThumbnailUrl(String thumbnailUrl) {
                        this.thumbnailUrl = thumbnailUrl;
                    }

                }
            }
        }

        class AdvancedSetting {
            /**
             * 【投放用户类别】 DELIVERY_ALL_PERSON:所有用户；DELIVERY_MEMBER_PERSON：会员用户 可选取值： DELIVERY_ALL_PERSON: 所有用户
             * DELIVERY_MEMBER_PERSON: 会员用户
             */
            @JsonProperty("delivery_user_category")
            private String deliveryUserCategory;
            /**
             * 【商家会员appid】 当投放用户类别为会员用户时必填
             */
            @JsonProperty("merchant_member_appid")
            private String merchantMemberAppid;
            /**
             * 【支付模式】 主要用于指定可用的支付场景，不限制支付模式不填，限制选填（商家券暂不开放）
             */
            @JsonProperty("payment_mode")
            private PaymentMode paymentMode;
            /**
             * 【支付方式信息】 支付方式信息，不填为不限制（商家券暂不开放）
             */
            @JsonProperty("payment_method_information")
            private PaymentMethodInformation paymentMethodInformation;
            /**
             * 【订单优惠标记】 商户下单时需要传入相同的标记(goods_tag)，用户同时符合其他规则才能享受优惠
             */
            @JsonProperty("goods_tags")
            private List<String> goodsTags;

            public String getDeliveryUserCategory() {
                return deliveryUserCategory;
            }

            public void setDeliveryUserCategory(String deliveryUserCategory) {
                this.deliveryUserCategory = deliveryUserCategory;
            }

            public String getMerchantMemberAppid() {
                return merchantMemberAppid;
            }

            public void setMerchantMemberAppid(String merchantMemberAppid) {
                this.merchantMemberAppid = merchantMemberAppid;
            }

            public PaymentMode getPaymentMode() {
                return paymentMode;
            }

            public void setPaymentMode(PaymentMode paymentMode) {
                this.paymentMode = paymentMode;
            }

            public PaymentMethodInformation getPaymentMethodInformation() {
                return paymentMethodInformation;
            }

            public void setPaymentMethodInformation(PaymentMethodInformation paymentMethodInformation) {
                this.paymentMethodInformation = paymentMethodInformation;
            }

            public List<String> getGoodsTags() {
                return goodsTags;
            }

            public void setGoodsTags(List<String> goodsTags) {
                this.goodsTags = goodsTags;
            }


            class PaymentMode {
                /**
                 * 【支付场景列表】 APP_SCENE：App场景；SWING_CARD:刷卡;NO_SECRET_SCENE:免密支付;MINIAPP_SCENE:小程序;FACE_PAY_SCENE:人脸支付;
                 * OTHER_SCENE:其他支付场景 可选取值： APP_SCENE: app场景 SWING_CARD_SCENE: 刷…
                 */
                @JsonProperty("payment_scene_list")
                private List<String> paymentSceneList;

                public List<String> getPaymentSceneList() {
                    return paymentSceneList;
                }

                public void setPaymentSceneList(List<String> paymentSceneList) {
                    this.paymentSceneList = paymentSceneList;
                }

            }

            class PaymentMethodInformation {
                /**
                 * 【支付方式】 支付方式，可以指定银行卡或零钱 可选取值： CFT: 零钱 SPECIFIC_BANK_CARD: 指定银行卡
                 */
                @JsonProperty("payment_method")
                private String paymentMethod;
                /**
                 * 【银行简称】 银行简称，指定支付方式为银行卡必填，详询附录
                 */
                @JsonProperty("bank_abbreviation")
                private String bankAbbreviation;

                public String getPaymentMethod() {
                    return paymentMethod;
                }

                public void setPaymentMethod(String paymentMethod) {
                    this.paymentMethod = paymentMethod;
                }

                public String getBankAbbreviation() {
                    return bankAbbreviation;
                }

                public void setBankAbbreviation(String bankAbbreviation) {
                    this.bankAbbreviation = bankAbbreviation;
                }

            }
        }
    }

    class CreatePayGiftActivityReq {
        /**
         * 【活动基本信息】 用于创建活动的基本信息
         */
        @JsonProperty("activity_base_info")
        private ActivityBaseInfo activityBaseInfo;
        /**
         * 【活动奖品发放规则】 满送活动规则
         */
        @JsonProperty("award_send_rule")
        private AwardSendRule awardSendRule;
        /**
         * 【活动高级设置】 其他高级配置项
         */
        @JsonProperty("advanced_setting")
        private AdvancedSetting advancedSetting;

        public ActivityBaseInfo getActivityBaseInfo() {
            return activityBaseInfo;
        }

        public void setActivityBaseInfo(ActivityBaseInfo activityBaseInfo) {
            this.activityBaseInfo = activityBaseInfo;
        }

        public AwardSendRule getAwardSendRule() {
            return awardSendRule;
        }

        public void setAwardSendRule(AwardSendRule awardSendRule) {
            this.awardSendRule = awardSendRule;
        }

        public AdvancedSetting getAdvancedSetting() {
            return advancedSetting;
        }

        public void setAdvancedSetting(AdvancedSetting advancedSetting) {
            this.advancedSetting = advancedSetting;
        }


        class ActivityBaseInfo {
            /**
             * 【活动名称】 活动名称
             */
            @JsonProperty("activity_name")
            private String activityName;
            /**
             * 【活动副标题】 活动副标题
             */
            @JsonProperty("activity_second_title")
            private String activitySecondTitle;
            /**
             * 【商户logo】 商户logo，送出优惠券时展示
             */
            @JsonProperty("merchant_logo_url")
            private String merchantLogoUrl;
            /**
             * 【背景颜色】 代金券的背景颜色，可设置10种颜色，颜色取值可参考 开发指引 3.2.1 background_color取值，默认为微信支付绿色， 颜色取值为颜色图中的颜色名称。
             */
            @JsonProperty("background_color")
            private String backgroundColor;
            /**
             * 【活动开始时间】 活动开始时间，最长可以配置1年内的活动，活动有效期最长90天
             */
            @JsonProperty("begin_time")
            private String beginTime;
            /**
             * 【活动结束时间】 活动结束时间，最长可以配置1年内的活动，活动有效期最长90天
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 【可用时间段】 可自定义活动有效时间内可用的多个时间段以及天内时间点
             */
            @JsonProperty("available_periods")
            private AvailablePeriods availablePeriods;
            /**
             * 【商户请求单号】 商户创建批次凭据号（格式：商户id+日期+流水号），商户侧需保持唯一性，可包含英文字母，数字，｜，_，*，-等内容，不允许出现其他不合法符号
             */
            @JsonProperty("out_request_no")
            private String outRequestNo;
            /**
             * 【投放目的】 OFF_LINE_PAY：拉用户回店消费；JUMP_MINI_APP：引导用户前往小程序消费 可选取值： OFF_LINE_PAY: 拉用户回店消费 JUMP_MINI_APP:
             * 引导用户前往小程序消费
             */
            @JsonProperty("delivery_purpose")
            private String deliveryPurpose;
            /**
             * 【商家小程序appid】 投放目的为跳转小程序时必填
             */
            @JsonProperty("mini_programs_appid")
            private String miniProgramsAppid;
            /**
             * 【商家小程序path】 投放目的为跳转小程序必填
             */
            @JsonProperty("mini_programs_path")
            private String miniProgramsPath;

            public String getActivityName() {
                return activityName;
            }

            public void setActivityName(String activityName) {
                this.activityName = activityName;
            }

            public String getActivitySecondTitle() {
                return activitySecondTitle;
            }

            public void setActivitySecondTitle(String activitySecondTitle) {
                this.activitySecondTitle = activitySecondTitle;
            }

            public String getMerchantLogoUrl() {
                return merchantLogoUrl;
            }

            public void setMerchantLogoUrl(String merchantLogoUrl) {
                this.merchantLogoUrl = merchantLogoUrl;
            }

            public String getBackgroundColor() {
                return backgroundColor;
            }

            public void setBackgroundColor(String backgroundColor) {
                this.backgroundColor = backgroundColor;
            }

            public String getBeginTime() {
                return beginTime;
            }

            public void setBeginTime(String beginTime) {
                this.beginTime = beginTime;
            }

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public AvailablePeriods getAvailablePeriods() {
                return availablePeriods;
            }

            public void setAvailablePeriods(AvailablePeriods availablePeriods) {
                this.availablePeriods = availablePeriods;
            }

            public String getOutRequestNo() {
                return outRequestNo;
            }

            public void setOutRequestNo(String outRequestNo) {
                this.outRequestNo = outRequestNo;
            }

            public String getDeliveryPurpose() {
                return deliveryPurpose;
            }

            public void setDeliveryPurpose(String deliveryPurpose) {
                this.deliveryPurpose = deliveryPurpose;
            }

            public String getMiniProgramsAppid() {
                return miniProgramsAppid;
            }

            public void setMiniProgramsAppid(String miniProgramsAppid) {
                this.miniProgramsAppid = miniProgramsAppid;
            }

            public String getMiniProgramsPath() {
                return miniProgramsPath;
            }

            public void setMiniProgramsPath(String miniProgramsPath) {
                this.miniProgramsPath = miniProgramsPath;
            }


            class AvailablePeriods {
                /**
                 * 【可用时间】 可用时间
                 */
                @JsonProperty("available_time")
                private List<AvailableTime> availableTime;
                /**
                 * 【每日可用时间】 每日可用时间
                 */
                @JsonProperty("available_day_time")
                private List<AvailableDayTime> availableDayTime;

                public List<AvailableTime> getAvailableTime() {
                    return availableTime;
                }

                public void setAvailableTime(List<AvailableTime> availableTime) {
                    this.availableTime = availableTime;
                }

                public List<AvailableDayTime> getAvailableDayTime() {
                    return availableDayTime;
                }

                public void setAvailableDayTime(List<AvailableDayTime> availableDayTime) {
                    this.availableDayTime = availableDayTime;
                }


                class AvailableTime {
                    /**
                     * 【可用开始时间】 可用开始时间
                     */
                    @JsonProperty("begin_time")
                    private String beginTime;
                    /**
                     * 【可用结束时间】 可用结束时间
                     */
                    @JsonProperty("end_time")
                    private String endTime;

                    public String getBeginTime() {
                        return beginTime;
                    }

                    public void setBeginTime(String beginTime) {
                        this.beginTime = beginTime;
                    }

                    public String getEndTime() {
                        return endTime;
                    }

                    public void setEndTime(String endTime) {
                        this.endTime = endTime;
                    }

                }

                class AvailableDayTime {
                    /**
                     * 【每日可用开始时间】 每日可用开始时间(格式:110000,表示11:00:00)
                     */
                    @JsonProperty("begin_day_time")
                    private String beginDayTime;
                    /**
                     * 【每日可用结束时间】 每日可用结束时间 (格式:135959,表示13:59:59)
                     */
                    @JsonProperty("end_day_time")
                    private String endDayTime;

                    public String getBeginDayTime() {
                        return beginDayTime;
                    }

                    public void setBeginDayTime(String beginDayTime) {
                        this.beginDayTime = beginDayTime;
                    }

                    public String getEndDayTime() {
                        return endDayTime;
                    }

                    public void setEndDayTime(String endDayTime) {
                        this.endDayTime = endDayTime;
                    }

                }
            }
        }

        class AwardSendRule {
            /**
             * 【消费金额门槛】 消费金额门槛 单位分
             */
            @JsonProperty("transaction_amount_minimum")
            private Long transactionAmountMinimum;
            /**
             * 【发放内容】 发放内容，可选单张券或礼包，选礼包时奖品限定3-5个 可选取值： SINGLE_COUPON: 单张券 GIFT_PACKAGE: 礼包
             */
            @JsonProperty("send_content")
            private String sendContent;
            /**
             * 【奖品类型】 奖品类型，暂时只支持商家券 可选取值： BUSIFAVOR: 商家券
             */
            @JsonProperty("award_type")
            private String awardType;
            /**
             * 【奖品基本信息列表】 奖品基本信息列表
             */
            @JsonProperty("award_list")
            private List<AwardList> awardList;
            /**
             * 【发券商户号选项】 发券商户号选取规则，支持选择在用券商户或手动输入商户号两种，选择手动时，发券商户号必填（商家券只支持手动输入） 可选取值： IN_SEVICE_COUPON_MERCHANT:
             * 在用券商户号 MANUAL_INPUT_MERCHANT: 手动输入发券商户号
             */
            @JsonProperty("merchant_option")
            private String merchantOption;
            /**
             * 【发券商户号】 发券商户号，列表
             */
            @JsonProperty("merchant_id_list")
            private List<String> merchantIdList;

            public Long getTransactionAmountMinimum() {
                return transactionAmountMinimum;
            }

            public void setTransactionAmountMinimum(Long transactionAmountMinimum) {
                this.transactionAmountMinimum = transactionAmountMinimum;
            }

            public String getSendContent() {
                return sendContent;
            }

            public void setSendContent(String sendContent) {
                this.sendContent = sendContent;
            }

            public String getAwardType() {
                return awardType;
            }

            public void setAwardType(String awardType) {
                this.awardType = awardType;
            }

            public List<AwardList> getAwardList() {
                return awardList;
            }

            public void setAwardList(List<AwardList> awardList) {
                this.awardList = awardList;
            }

            public String getMerchantOption() {
                return merchantOption;
            }

            public void setMerchantOption(String merchantOption) {
                this.merchantOption = merchantOption;
            }

            public List<String> getMerchantIdList() {
                return merchantIdList;
            }

            public void setMerchantIdList(List<String> merchantIdList) {
                this.merchantIdList = merchantIdList;
            }


            class AwardList {
                /**
                 * 【代金券批次Id】 代金券批次Id
                 */
                @JsonProperty("stock_id")
                private String stockId;
                /**
                 * 【奖品原始图（大图）】 奖品大图，必填
                 */
                @JsonProperty("original_image_url")
                private String originalImageUrl;
                /**
                 * 【奖品缩略图（小图）】 奖品小图，当选多张券时必填
                 */
                @JsonProperty("thumbnail_url")
                private String thumbnailUrl;

                public String getStockId() {
                    return stockId;
                }

                public void setStockId(String stockId) {
                    this.stockId = stockId;
                }

                public String getOriginalImageUrl() {
                    return originalImageUrl;
                }

                public void setOriginalImageUrl(String originalImageUrl) {
                    this.originalImageUrl = originalImageUrl;
                }

                public String getThumbnailUrl() {
                    return thumbnailUrl;
                }

                public void setThumbnailUrl(String thumbnailUrl) {
                    this.thumbnailUrl = thumbnailUrl;
                }

            }
        }

        class AdvancedSetting {
            /**
             * 【投放用户类别】 DELIVERY_ALL_PERSON:所有用户；DELIVERY_MEMBER_PERSON：会员用户 可选取值： DELIVERY_ALL_PERSON: 所有用户
             * DELIVERY_MEMBER_PERSON: 会员用户
             */
            @JsonProperty("delivery_user_category")
            private String deliveryUserCategory;
            /**
             * 【商家会员appid】 当投放用户类别为会员用户时必填
             */
            @JsonProperty("merchant_member_appid")
            private String merchantMemberAppid;
            /**
             * 【支付模式】 主要用于指定可用的支付场景，不限制支付模式不填，限制选填（商家券暂不开放）
             */
            @JsonProperty("payment_mode")
            private PaymentMode paymentMode;
            /**
             * 【支付方式信息】 支付方式信息，不填为不限制（商家券暂不开放）
             */
            @JsonProperty("payment_method_information")
            private PaymentMethodInformation paymentMethodInformation;
            /**
             * 【订单优惠标记】 商户下单时需要传入相同的标记(goods_tag)，用户同时符合其他规则才能享受优惠
             */
            @JsonProperty("goods_tags")
            private List<String> goodsTags;

            public String getDeliveryUserCategory() {
                return deliveryUserCategory;
            }

            public void setDeliveryUserCategory(String deliveryUserCategory) {
                this.deliveryUserCategory = deliveryUserCategory;
            }

            public String getMerchantMemberAppid() {
                return merchantMemberAppid;
            }

            public void setMerchantMemberAppid(String merchantMemberAppid) {
                this.merchantMemberAppid = merchantMemberAppid;
            }

            public PaymentMode getPaymentMode() {
                return paymentMode;
            }

            public void setPaymentMode(PaymentMode paymentMode) {
                this.paymentMode = paymentMode;
            }

            public PaymentMethodInformation getPaymentMethodInformation() {
                return paymentMethodInformation;
            }

            public void setPaymentMethodInformation(PaymentMethodInformation paymentMethodInformation) {
                this.paymentMethodInformation = paymentMethodInformation;
            }

            public List<String> getGoodsTags() {
                return goodsTags;
            }

            public void setGoodsTags(List<String> goodsTags) {
                this.goodsTags = goodsTags;
            }


            class PaymentMode {
                /**
                 * 【支付场景列表】 APP_SCENE：App场景；SWING_CARD:刷卡;NO_SECRET_SCENE:免密支付;MINIAPP_SCENE:小程序;FACE_PAY_SCENE:人脸支付;
                 * OTHER_SCENE:其他支付场景 可选取值： APP_SCENE: app场景 SWING_CARD_SCENE: 刷…
                 */
                @JsonProperty("payment_scene_list")
                private List<String> paymentSceneList;

                public List<String> getPaymentSceneList() {
                    return paymentSceneList;
                }

                public void setPaymentSceneList(List<String> paymentSceneList) {
                    this.paymentSceneList = paymentSceneList;
                }

            }

            class PaymentMethodInformation {
                /**
                 * 【支付方式】 支付方式，可以指定银行卡或零钱 可选取值： CFT: 零钱 SPECIFIC_BANK_CARD: 指定银行卡
                 */
                @JsonProperty("payment_method")
                private String paymentMethod;
                /**
                 * 【银行简称】 银行简称，指定支付方式为银行卡必填，详询附录
                 */
                @JsonProperty("bank_abbreviation")
                private String bankAbbreviation;

                public String getPaymentMethod() {
                    return paymentMethod;
                }

                public void setPaymentMethod(String paymentMethod) {
                    this.paymentMethod = paymentMethod;
                }

                public String getBankAbbreviation() {
                    return bankAbbreviation;
                }

                public void setBankAbbreviation(String bankAbbreviation) {
                    this.bankAbbreviation = bankAbbreviation;
                }

            }
        }
    }

    class CreatePayGiftActivityResp {
        /**
         * 【活动id】 活动id
         */
        @JsonProperty("activity_id")
        private String activityId;
        /**
         * 【创建时间】 创建时间
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

    }

    class GetActivityMerchantsResp {
        /**
         * 【结果集】 商户信息列表
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【总数】 商户数量
         */
        @JsonProperty("total_count")
        private Long totalCount;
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
         * 【活动Id】 活动Id
         */
        @JsonProperty("activity_id")
        private String activityId;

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

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }


        class Data {
            /**
             * 【商户Id】 商户Id
             */
            @JsonProperty("mchid")
            private String mchid;
            /**
             * 【商户名称】 商户名称
             */
            @JsonProperty("merchant_name")
            private String merchantName;
            /**
             * 【创建时间】 创建时间
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【更新时间】 更新时间
             */
            @JsonProperty("update_time")
            private String updateTime;

            public String getMchid() {
                return mchid;
            }

            public void setMchid(String mchid) {
                this.mchid = mchid;
            }

            public String getMerchantName() {
                return merchantName;
            }

            public void setMerchantName(String merchantName) {
                this.merchantName = merchantName;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(String updateTime) {
                this.updateTime = updateTime;
            }

        }
    }

    class DeleteActivityMerchantsReq {
        /**
         * 【删除的发券商户号】 从活动已有的发券商户号中移除的商户号列表
         */
        @JsonProperty("merchant_id_list")
        private List<String> merchantIdList;
        /**
         * 【请求业务单据号】 商户添加发券商户号的凭据号，商户侧需保持唯一性
         */
        @JsonProperty("delete_request_no")
        private String deleteRequestNo;

        public List<String> getMerchantIdList() {
            return merchantIdList;
        }

        public void setMerchantIdList(List<String> merchantIdList) {
            this.merchantIdList = merchantIdList;
        }

        public String getDeleteRequestNo() {
            return deleteRequestNo;
        }

        public void setDeleteRequestNo(String deleteRequestNo) {
            this.deleteRequestNo = deleteRequestNo;
        }

    }

    class DeleteActivityMerchantsResp {
        /**
         * 【活动Id】 活动Id
         */
        @JsonProperty("activity_id")
        private String activityId;
        /**
         * 【删除时间】 成功删除发券商户号的时间
         */
        @JsonProperty("delete_time")
        private String deleteTime;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }

        public String getDeleteTime() {
            return deleteTime;
        }

        public void setDeleteTime(String deleteTime) {
            this.deleteTime = deleteTime;
        }

    }

    class TerminateActivityResp {
        /**
         * 【生效时间】 生效时间
         */
        @JsonProperty("terminate_time")
        private String terminateTime;
        /**
         * 【活动Id】 活动Id
         */
        @JsonProperty("activity_id")
        private String activityId;

        public String getTerminateTime() {
            return terminateTime;
        }

        public void setTerminateTime(String terminateTime) {
            this.terminateTime = terminateTime;
        }

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }

    }

    class AddActivityMerchantsReq {
        /**
         * 【添加的发券商户号】 新增到活动中的发券商户号列表
         */
        @JsonProperty("merchant_id_list")
        private List<String> merchantIdList;
        /**
         * 【请求业务单据号】 商户添加发券商户号的凭据号，商户侧需保持唯一性
         */
        @JsonProperty("add_request_no")
        private String addRequestNo;

        public List<String> getMerchantIdList() {
            return merchantIdList;
        }

        public void setMerchantIdList(List<String> merchantIdList) {
            this.merchantIdList = merchantIdList;
        }

        public String getAddRequestNo() {
            return addRequestNo;
        }

        public void setAddRequestNo(String addRequestNo) {
            this.addRequestNo = addRequestNo;
        }

    }

    class AddActivityMerchantsResp {
        /**
         * 【活动Id】 活动Id
         */
        @JsonProperty("activity_id")
        private String activityId;
        /**
         * 【校验失败的发券商户号】 未通过规则校验的发券商户号列表
         */
        @JsonProperty("invalid_merchant_id_list")
        private List<InvalidMerchantIdList> invalidMerchantIdList;
        /**
         * 【添加时间】 成功添加发券商户号的时间
         */
        @JsonProperty("add_time")
        private String addTime;

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }

        public List<InvalidMerchantIdList> getInvalidMerchantIdList() {
            return invalidMerchantIdList;
        }

        public void setInvalidMerchantIdList(List<InvalidMerchantIdList> invalidMerchantIdList) {
            this.invalidMerchantIdList = invalidMerchantIdList;
        }

        public String getAddTime() {
            return addTime;
        }

        public void setAddTime(String addTime) {
            this.addTime = addTime;
        }


        class InvalidMerchantIdList {
            /**
             * 【商户Id】 商户Id
             */
            @JsonProperty("mchid")
            private String mchid;
            /**
             * 【无效原因】 活动参与商户校验失败的原因
             */
            @JsonProperty("invalid_reason")
            private String invalidReason;

            public String getMchid() {
                return mchid;
            }

            public void setMchid(String mchid) {
                this.mchid = mchid;
            }

            public String getInvalidReason() {
                return invalidReason;
            }

            public void setInvalidReason(String invalidReason) {
                this.invalidReason = invalidReason;
            }

        }
    }

    class GetActivityGoodsResp {
        /**
         * 【结果集】 商品信息列表(sku信息列表)
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【总数量】
         */
        @JsonProperty("total_count")
        private Long totalCount;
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
         * 【活动ID】 活动ID
         */
        @JsonProperty("activity_id")
        private String activityId;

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

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }


        class Data {
            /**
             * 【指定商品】 指定商品（商品sku）
             */
            @JsonProperty("goods_id")
            private String goodsId;
            /**
             * 【创建时间】 创建时间
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【更新时间】 更新时间
             */
            @JsonProperty("update_time")
            private String updateTime;

            public String getGoodsId() {
                return goodsId;
            }

            public void setGoodsId(String goodsId) {
                this.goodsId = goodsId;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(String updateTime) {
                this.updateTime = updateTime;
            }

        }
    }

    class QueryPayGiftActivitiesResp {
        /**
         * 【结果集】 支付有礼活动列表
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【总数】 总数
         */
        @JsonProperty("total_count")
        private Long totalCount;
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


        class Data {
            /**
             * 【活动Id】 活动Id
             */
            @JsonProperty("activity_id")
            private String activityId;
            /**
             * 【活动类型】 活动类型 可选取值： FULL_SEND_ACT_TYPE: 满额送 STEP_SEND_ACT_TYPE: 阶梯送 SPECIFIC_SEND_ACT_TYPE: 满A送B
             */
            @JsonProperty("activity_type")
            private String activityType;
            /**
             * 【活动基本信息】 创建活动时录入的基本信息
             */
            @JsonProperty("activity_base_info")
            private ActivityBaseInfo activityBaseInfo;
            /**
             * 【活动奖品发放规则】 奖品派送规则，分别对应满送、阶梯送、满A送B中的一种
             */
            @JsonProperty("award_send_rule")
            private AwardSendRule awardSendRule;
            /**
             * 【活动高级设置】 创建时传入的高级设置信息
             */
            @JsonProperty("advanced_setting")
            private AdvancedSetting advancedSetting;
            /**
             * 【活动状态】 活动当前状态枚举值 可选取值： ACT_STATUS_UNKNOWN: 状态未知 CREATE_ACT_STATUS: 已创建 ONGOING_ACT_STATUS: 运行中
             * TERMINATE_ACT_STATUS: 已终止 STOP_ACT_STATUS: 已暂停 OVER_TIME_ACT_STAT…
             */
            @JsonProperty("activity_status")
            private String activityStatus;
            /**
             * 【创建商户号】 创建商户号
             */
            @JsonProperty("creator_merchant_id")
            private String creatorMerchantId;
            /**
             * 【所属商户号】 所属商户号
             */
            @JsonProperty("belong_merchant_id")
            private String belongMerchantId;
            /**
             * 【活动创建时间】 活动创建时间
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【活动更新时间】 活动更新时间
             */
            @JsonProperty("update_time")
            private String updateTime;

            public String getActivityId() {
                return activityId;
            }

            public void setActivityId(String activityId) {
                this.activityId = activityId;
            }

            public String getActivityType() {
                return activityType;
            }

            public void setActivityType(String activityType) {
                this.activityType = activityType;
            }

            public ActivityBaseInfo getActivityBaseInfo() {
                return activityBaseInfo;
            }

            public void setActivityBaseInfo(ActivityBaseInfo activityBaseInfo) {
                this.activityBaseInfo = activityBaseInfo;
            }

            public AwardSendRule getAwardSendRule() {
                return awardSendRule;
            }

            public void setAwardSendRule(AwardSendRule awardSendRule) {
                this.awardSendRule = awardSendRule;
            }

            public AdvancedSetting getAdvancedSetting() {
                return advancedSetting;
            }

            public void setAdvancedSetting(AdvancedSetting advancedSetting) {
                this.advancedSetting = advancedSetting;
            }

            public String getActivityStatus() {
                return activityStatus;
            }

            public void setActivityStatus(String activityStatus) {
                this.activityStatus = activityStatus;
            }

            public String getCreatorMerchantId() {
                return creatorMerchantId;
            }

            public void setCreatorMerchantId(String creatorMerchantId) {
                this.creatorMerchantId = creatorMerchantId;
            }

            public String getBelongMerchantId() {
                return belongMerchantId;
            }

            public void setBelongMerchantId(String belongMerchantId) {
                this.belongMerchantId = belongMerchantId;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(String updateTime) {
                this.updateTime = updateTime;
            }


            class ActivityBaseInfo {
                /**
                 * 【活动名称】 活动名称
                 */
                @JsonProperty("activity_name")
                private String activityName;
                /**
                 * 【活动副标题】 活动副标题
                 */
                @JsonProperty("activity_second_title")
                private String activitySecondTitle;
                /**
                 * 【商户logo】 商户logo，送出优惠券时展示
                 */
                @JsonProperty("merchant_logo_url")
                private String merchantLogoUrl;
                /**
                 * 【背景颜色】 代金券的背景颜色，可设置10种颜色，颜色取值可参考 开发指引 3.2.1 background_color取值，默认为微信支付绿色， 颜色取值为颜色图中的颜色名称。
                 */
                @JsonProperty("background_color")
                private String backgroundColor;
                /**
                 * 【活动开始时间】 活动开始时间，最长可以配置1年内的活动，活动有效期最长90天
                 */
                @JsonProperty("begin_time")
                private String beginTime;
                /**
                 * 【活动结束时间】 活动结束时间，最长可以配置1年内的活动，活动有效期最长90天
                 */
                @JsonProperty("end_time")
                private String endTime;
                /**
                 * 【可用时间段】 可自定义活动有效时间内可用的多个时间段以及天内时间点
                 */
                @JsonProperty("available_periods")
                private AvailablePeriods availablePeriods;
                /**
                 * 【商户请求单号】 商户创建批次凭据号（格式：商户id+日期+流水号），商户侧需保持唯一性，可包含英文字母，数字，｜，_，*，-等内容，不允许出现其他不合法符号
                 */
                @JsonProperty("out_request_no")
                private String outRequestNo;
                /**
                 * 【投放目的】 OFF_LINE_PAY：拉用户回店消费；JUMP_MINI_APP：引导用户前往小程序消费 可选取值： OFF_LINE_PAY: 拉用户回店消费 JUMP_MINI_APP:
                 * 引导用户前往小程序消费
                 */
                @JsonProperty("delivery_purpose")
                private String deliveryPurpose;
                /**
                 * 【商家小程序appid】 投放目的为跳转小程序时必填
                 */
                @JsonProperty("mini_programs_appid")
                private String miniProgramsAppid;
                /**
                 * 【商家小程序path】 投放目的为跳转小程序必填
                 */
                @JsonProperty("mini_programs_path")
                private String miniProgramsPath;

                public String getActivityName() {
                    return activityName;
                }

                public void setActivityName(String activityName) {
                    this.activityName = activityName;
                }

                public String getActivitySecondTitle() {
                    return activitySecondTitle;
                }

                public void setActivitySecondTitle(String activitySecondTitle) {
                    this.activitySecondTitle = activitySecondTitle;
                }

                public String getMerchantLogoUrl() {
                    return merchantLogoUrl;
                }

                public void setMerchantLogoUrl(String merchantLogoUrl) {
                    this.merchantLogoUrl = merchantLogoUrl;
                }

                public String getBackgroundColor() {
                    return backgroundColor;
                }

                public void setBackgroundColor(String backgroundColor) {
                    this.backgroundColor = backgroundColor;
                }

                public String getBeginTime() {
                    return beginTime;
                }

                public void setBeginTime(String beginTime) {
                    this.beginTime = beginTime;
                }

                public String getEndTime() {
                    return endTime;
                }

                public void setEndTime(String endTime) {
                    this.endTime = endTime;
                }

                public AvailablePeriods getAvailablePeriods() {
                    return availablePeriods;
                }

                public void setAvailablePeriods(AvailablePeriods availablePeriods) {
                    this.availablePeriods = availablePeriods;
                }

                public String getOutRequestNo() {
                    return outRequestNo;
                }

                public void setOutRequestNo(String outRequestNo) {
                    this.outRequestNo = outRequestNo;
                }

                public String getDeliveryPurpose() {
                    return deliveryPurpose;
                }

                public void setDeliveryPurpose(String deliveryPurpose) {
                    this.deliveryPurpose = deliveryPurpose;
                }

                public String getMiniProgramsAppid() {
                    return miniProgramsAppid;
                }

                public void setMiniProgramsAppid(String miniProgramsAppid) {
                    this.miniProgramsAppid = miniProgramsAppid;
                }

                public String getMiniProgramsPath() {
                    return miniProgramsPath;
                }

                public void setMiniProgramsPath(String miniProgramsPath) {
                    this.miniProgramsPath = miniProgramsPath;
                }


                class AvailablePeriods {
                    /**
                     * 【可用时间】 可用时间
                     */
                    @JsonProperty("available_time")
                    private List<AvailableTime> availableTime;
                    /**
                     * 【每日可用时间】 每日可用时间
                     */
                    @JsonProperty("available_day_time")
                    private List<AvailableDayTime> availableDayTime;

                    public List<AvailableTime> getAvailableTime() {
                        return availableTime;
                    }

                    public void setAvailableTime(List<AvailableTime> availableTime) {
                        this.availableTime = availableTime;
                    }

                    public List<AvailableDayTime> getAvailableDayTime() {
                        return availableDayTime;
                    }

                    public void setAvailableDayTime(List<AvailableDayTime> availableDayTime) {
                        this.availableDayTime = availableDayTime;
                    }


                    class AvailableTime {
                        /**
                         * 【可用开始时间】 可用开始时间
                         */
                        @JsonProperty("begin_time")
                        private String beginTime;
                        /**
                         * 【可用结束时间】 可用结束时间
                         */
                        @JsonProperty("end_time")
                        private String endTime;

                        public String getBeginTime() {
                            return beginTime;
                        }

                        public void setBeginTime(String beginTime) {
                            this.beginTime = beginTime;
                        }

                        public String getEndTime() {
                            return endTime;
                        }

                        public void setEndTime(String endTime) {
                            this.endTime = endTime;
                        }

                    }

                    class AvailableDayTime {
                        /**
                         * 【每日可用开始时间】 每日可用开始时间(格式:110000,表示11:00:00)
                         */
                        @JsonProperty("begin_day_time")
                        private String beginDayTime;
                        /**
                         * 【每日可用结束时间】 每日可用结束时间 (格式:135959,表示13:59:59)
                         */
                        @JsonProperty("end_day_time")
                        private String endDayTime;

                        public String getBeginDayTime() {
                            return beginDayTime;
                        }

                        public void setBeginDayTime(String beginDayTime) {
                            this.beginDayTime = beginDayTime;
                        }

                        public String getEndDayTime() {
                            return endDayTime;
                        }

                        public void setEndDayTime(String endDayTime) {
                            this.endDayTime = endDayTime;
                        }

                    }
                }
            }

            class AwardSendRule {
                /**
                 * 【满送活动奖品发放规则】
                 */
                @JsonProperty("full_send_rule")
                private FullSendRule fullSendRule;

                public FullSendRule getFullSendRule() {
                    return fullSendRule;
                }

                public void setFullSendRule(FullSendRule fullSendRule) {
                    this.fullSendRule = fullSendRule;
                }


                class FullSendRule {
                    /**
                     * 【消费金额门槛】 消费金额门槛 单位分
                     */
                    @JsonProperty("transaction_amount_minimum")
                    private Long transactionAmountMinimum;
                    /**
                     * 【发放内容】 发放内容，可选单张券或礼包，选礼包时奖品限定3-5个 可选取值： SINGLE_COUPON: 单张券 GIFT_PACKAGE: 礼包
                     */
                    @JsonProperty("send_content")
                    private String sendContent;
                    /**
                     * 【奖品类型】 奖品类型，暂时只支持商家券 可选取值： BUSIFAVOR: 商家券
                     */
                    @JsonProperty("award_type")
                    private String awardType;
                    /**
                     * 【奖品基本信息列表】 奖品基本信息列表
                     */
                    @JsonProperty("award_list")
                    private List<AwardList> awardList;
                    /**
                     * 【发券商户号选项】 发券商户号选取规则，支持选择在用券商户或手动输入商户号两种，选择手动时，发券商户号必填（商家券只支持手动输入） 可选取值：
                     * IN_SEVICE_COUPON_MERCHANT: 在用券商户号 MANUAL_INPUT_MERCHANT: 手动输入发券商户号
                     */
                    @JsonProperty("merchant_option")
                    private String merchantOption;
                    /**
                     * 【发券商户号】 发券商户号，列表
                     */
                    @JsonProperty("merchant_id_list")
                    private List<String> merchantIdList;

                    public Long getTransactionAmountMinimum() {
                        return transactionAmountMinimum;
                    }

                    public void setTransactionAmountMinimum(Long transactionAmountMinimum) {
                        this.transactionAmountMinimum = transactionAmountMinimum;
                    }

                    public String getSendContent() {
                        return sendContent;
                    }

                    public void setSendContent(String sendContent) {
                        this.sendContent = sendContent;
                    }

                    public String getAwardType() {
                        return awardType;
                    }

                    public void setAwardType(String awardType) {
                        this.awardType = awardType;
                    }

                    public List<AwardList> getAwardList() {
                        return awardList;
                    }

                    public void setAwardList(List<AwardList> awardList) {
                        this.awardList = awardList;
                    }

                    public String getMerchantOption() {
                        return merchantOption;
                    }

                    public void setMerchantOption(String merchantOption) {
                        this.merchantOption = merchantOption;
                    }

                    public List<String> getMerchantIdList() {
                        return merchantIdList;
                    }

                    public void setMerchantIdList(List<String> merchantIdList) {
                        this.merchantIdList = merchantIdList;
                    }


                    class AwardList {
                        /**
                         * 【代金券批次Id】 代金券批次Id
                         */
                        @JsonProperty("stock_id")
                        private String stockId;
                        /**
                         * 【奖品原始图（大图）】 奖品大图，必填
                         */
                        @JsonProperty("original_image_url")
                        private String originalImageUrl;
                        /**
                         * 【奖品缩略图（小图）】 奖品小图，当选多张券时必填
                         */
                        @JsonProperty("thumbnail_url")
                        private String thumbnailUrl;

                        public String getStockId() {
                            return stockId;
                        }

                        public void setStockId(String stockId) {
                            this.stockId = stockId;
                        }

                        public String getOriginalImageUrl() {
                            return originalImageUrl;
                        }

                        public void setOriginalImageUrl(String originalImageUrl) {
                            this.originalImageUrl = originalImageUrl;
                        }

                        public String getThumbnailUrl() {
                            return thumbnailUrl;
                        }

                        public void setThumbnailUrl(String thumbnailUrl) {
                            this.thumbnailUrl = thumbnailUrl;
                        }

                    }
                }
            }

            class AdvancedSetting {
                /**
                 * 【投放用户类别】 DELIVERY_ALL_PERSON:所有用户；DELIVERY_MEMBER_PERSON：会员用户 可选取值： DELIVERY_ALL_PERSON: 所有用户
                 * DELIVERY_MEMBER_PERSON: 会员用户
                 */
                @JsonProperty("delivery_user_category")
                private String deliveryUserCategory;
                /**
                 * 【商家会员appid】 当投放用户类别为会员用户时必填
                 */
                @JsonProperty("merchant_member_appid")
                private String merchantMemberAppid;
                /**
                 * 【支付模式】 主要用于指定可用的支付场景，不限制支付模式不填，限制选填（商家券暂不开放）
                 */
                @JsonProperty("payment_mode")
                private PaymentMode paymentMode;
                /**
                 * 【支付方式信息】 支付方式信息，不填为不限制（商家券暂不开放）
                 */
                @JsonProperty("payment_method_information")
                private PaymentMethodInformation paymentMethodInformation;
                /**
                 * 【订单优惠标记】 商户下单时需要传入相同的标记(goods_tag)，用户同时符合其他规则才能享受优惠
                 */
                @JsonProperty("goods_tags")
                private List<String> goodsTags;

                public String getDeliveryUserCategory() {
                    return deliveryUserCategory;
                }

                public void setDeliveryUserCategory(String deliveryUserCategory) {
                    this.deliveryUserCategory = deliveryUserCategory;
                }

                public String getMerchantMemberAppid() {
                    return merchantMemberAppid;
                }

                public void setMerchantMemberAppid(String merchantMemberAppid) {
                    this.merchantMemberAppid = merchantMemberAppid;
                }

                public PaymentMode getPaymentMode() {
                    return paymentMode;
                }

                public void setPaymentMode(PaymentMode paymentMode) {
                    this.paymentMode = paymentMode;
                }

                public PaymentMethodInformation getPaymentMethodInformation() {
                    return paymentMethodInformation;
                }

                public void setPaymentMethodInformation(PaymentMethodInformation paymentMethodInformation) {
                    this.paymentMethodInformation = paymentMethodInformation;
                }

                public List<String> getGoodsTags() {
                    return goodsTags;
                }

                public void setGoodsTags(List<String> goodsTags) {
                    this.goodsTags = goodsTags;
                }


                class PaymentMode {
                    /**
                     * 【支付场景列表】 APP_SCENE：App场景；SWING_CARD:刷卡;NO_SECRET_SCENE:免密支付;MINIAPP_SCENE:小程序;
                     * FACE_PAY_SCENE:人脸支付; OTHER_SCENE:其他支付场景 可选取值： APP_SCENE: app场景 SWING_CARD_SCENE: 刷…
                     */
                    @JsonProperty("payment_scene_list")
                    private List<String> paymentSceneList;

                    public List<String> getPaymentSceneList() {
                        return paymentSceneList;
                    }

                    public void setPaymentSceneList(List<String> paymentSceneList) {
                        this.paymentSceneList = paymentSceneList;
                    }

                }

                class PaymentMethodInformation {
                    /**
                     * 【支付方式】 支付方式，可以指定银行卡或零钱 可选取值： CFT: 零钱 SPECIFIC_BANK_CARD: 指定银行卡
                     */
                    @JsonProperty("payment_method")
                    private String paymentMethod;
                    /**
                     * 【银行简称】 银行简称，指定支付方式为银行卡必填，详询附录
                     */
                    @JsonProperty("bank_abbreviation")
                    private String bankAbbreviation;

                    public String getPaymentMethod() {
                        return paymentMethod;
                    }

                    public void setPaymentMethod(String paymentMethod) {
                        this.paymentMethod = paymentMethod;
                    }

                    public String getBankAbbreviation() {
                        return bankAbbreviation;
                    }

                    public void setBankAbbreviation(String bankAbbreviation) {
                        this.bankAbbreviation = bankAbbreviation;
                    }

                }
            }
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
}
