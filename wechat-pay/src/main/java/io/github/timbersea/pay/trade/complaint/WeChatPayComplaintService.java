package io.github.timbersea.pay.trade.complaint;

import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 消费者投诉2.0
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayComplaintService {

    /**
     * 商户可通过调用此接口，查询指定投诉单的用户投诉详情，包含投诉关联订单信息、支付分服务单信息、投诉的问题类型、问题描述、投诉人联系方式等信息，方便商户处理投诉。
     */
    @GET("/v3/merchant-service/complaints-v2/{complaint_id}")
    QueryComplaintResp queryComplaint(@Path("complaint_id") String complaintId);

    /**
     * 商户可通过调用此接口，查询指定时间段的所有用户投诉信息，以分页输出查询结果。对于服务商、渠道商，可通过调用此接口，查询指定特约商户号下的投诉信息，若不指定，则查询的是名下所有特约商户投诉信息。
     */
    @GET("/v3/merchant-service/complaints-v2")
    QueryComplaintsResp queryComplaints(@Query("limit") Long limit, @Query("offset") Long offset,
                                        @Query("begin_date") String beginDate, @Query("end_date") String endDate,
                                        @Query("complainted_mchid") String complaintedMchid);

    /**
     * 商户通过调用此接口创建投诉通知回调URL，当用户产生新投诉且投诉状态已变更时，微信支付会通过回调URL通知商户。对于服务商、渠道商，会收到所有子商户的投诉信息推送。
     */
    @POST("/v3/merchant-service/complaint-notifications")
    CreateComplaintCallbackResp createComplaintCallback(@Body CreateComplaintCallbackReq req);

    /**
     * 商户通过调用此接口查询投诉通知的回调URL。
     */
    @GET("/v3/merchant-service/complaint-notifications")
    GetComplaintCallbackResp getComplaintCallback();

    /**
     * 商户可通过调用此接口，查询指定投诉单的用户与商户的协商历史，以分页输出查询结果，方便商户根据处理历史来制定后续处理方案。
     */
    @GET("/v3/merchant-service/complaints-v2/{complaint_id}/negotiation-historys")
    QueryComplaintNegotiationHistoryResp queryComplaintNegotiationHistory(@Path("complaint_id") String complaintId,
                                                                          @Query("limit") Long limit, @Query("offset") Long offset);

    /**
     * 当商户不再需要推送通知时，可通过调用此接口删除投诉通知的回调URL，取消通知回调。
     */
    @DELETE("/v3/merchant-service/complaint-notifications")
    Void deleteComplaintCallback();

    /**
     * 针对“申请退款单”，需要商户明确返回是否可退款的审批结果。
     * 若根据用户描述，核实可以退款，审批动作传入“APPROVE”，同意退款，并给出一个预计退款时间。传入“同意退款”后，需要额外调退款接口发起原路退款。退款到账后，投诉单的状态将自动扭转为“处理完成”。
     * 若根据用户描述，核实不能退款，审批动作传入“REJECT”，拒绝退款，并说明拒绝退款原因。驳回退款后…
     */
    @POST("/v3/merchant-service/complaints-v2/{complaint_id}/update-refund-progress")
    Void updateRefundApproval(@Path("complaint_id") String complaintId, @Body UpdateRefundApprovalReq req);

    /**
     * 商户可通过调用此接口，提交内容回复用户。其中上传图片凭证需首先调用商户上传反馈图片接口，得到图片id，再将id填入请求。 回复可配置文字链，传入跳转链接文案和跳转链接字段，用户点击即可跳转对应页面。
     * 首次回复用户后，投诉单状态将由待处理更新为处理中。
     */
    @POST("/v3/merchant-service/complaints-v2/{complaint_id}/response")
    Void replyComplaint(@Path("complaint_id") String complaintId, @Body ReplyComplaintReq req);

    /**
     * 商户通过调用此接口更新投诉通知的回调URL。
     */
    @PUT("/v3/merchant-service/complaint-notifications")
    UpdateComplaintCallbackResp updateComplaintCallback(@Body UpdateComplaintCallbackReq req);

    /**
     * 商户可通过调用此接口，反馈投诉单已处理完成。投诉单处理完成后系统将对用户下发满意度评价。 请务必在真实处理完用户投诉后再调此接口，避免因投诉未妥善处理造成用户重复投诉。重复投诉率将是考核客诉处理质量的重要指标之一。
     */
    @POST("/v3/merchant-service/complaints-v2/{complaint_id}/complete")
    Void completeComplaint(@Path("complaint_id") String complaintId, @Body CompleteComplaintReq req);

    /**
     * 商户上传反馈图片的接口。 将媒体图片进行二进制转换，得到的媒体图片二进制内容，在请求body中上传此二进制内容。 媒体图片只支持JPG、BMP、PNG格式，文件大小不能超过2M。
     */
    @Multipart
    @POST("/v3/merchant-service/images/upload")
    UploadComplaintImageResp uploadComplaintImage(@Part MultipartBody.Part file, @Part("meta") RequestBody meta);

    /**
     * 商户可通过调用此接口，针对需要即时服务的投诉单（need_immediate_service为true）提交内容回复用户。此接口支持使用新版消息格式（NormalMessage
     * ），可发送富文本、图片、按钮组等多种消息类型。其中上传图片凭证需首先调用商户上传反馈图片接口，得到图片id，再将id填入请求。 首次回复用户后，投诉单状态将由待处理更新为处理中。
     */
    @POST("/v3/merchant-service/complaints-v2/{complaint_id}/response-immediate-service")
    ReplyComplaintImmediateResp replyComplaintImmediate(@Path("complaint_id") String complaintId,
     @Body ReplyComplaintImmediateReq req);

    /**
     * 根据查询接口获取到的media_id，获取图片数据
     */
    @GET("/v3/merchant-service/images/{media_id}")
    ResponseBody downloadComplaintImage(@Path("media_id") String mediaId);

    class QueryComplaintResp {
        /**
         * 【投诉单号】 投诉单对应的投诉单号
         */
        @JsonProperty("complaint_id")
        private String complaintId;
        /**
         * 【投诉时间】 投诉时间
         */
        @JsonProperty("complaint_time")
        private String complaintTime;
        /**
         * 【投诉详情】 投诉的具体描述
         */
        @JsonProperty("complaint_detail")
        private String complaintDetail;
        /**
         * 【投诉单状态】 标识当前投诉单所处的处理阶段，具体状态如下所示： PENDING-待处理 PROCESSING-处理中 PROCESSED-已处理完成
         */
        @JsonProperty("complaint_state")
        private String complaintState;
        /**
         * 【投诉人联系方式】 投诉人联系方式。该字段已做加密处理，具体解密方法详见 如何使用API证书解密敏感字段
         */
        @JsonProperty("payer_phone")
        private String payerPhone;
        /**
         * 【投诉人OpenID】 投诉人在商户AppID下的唯一标识，支付分服务单类型无
         */
        @JsonProperty("payer_openid")
        private String payerOpenid;
        /**
         * 【投诉单关联订单信息】 投诉单关联订单信息
         */
        @JsonProperty("complaint_order_info")
        private List<ComplaintOrderInfo> complaintOrderInfo;
        /**
         * 【投诉单是否已全额退款】 投诉单下所有订单是否已全部全额退款
         */
        @JsonProperty("complaint_full_refunded")
        private Boolean complaintFullRefunded;
        /**
         * 【是否有待回复的用户留言】 投诉单是否有待回复的用户留言
         */
        @JsonProperty("incoming_user_response")
        private Boolean incomingUserResponse;
        /**
         * 【用户投诉次数】 用户投诉次数。用户首次发起投诉记为1次，用户每有一次继续投诉就加1
         */
        @JsonProperty("user_complaint_times")
        private Long userComplaintTimes;
        /**
         * 【投诉资料列表】 用户上传的投诉相关资料，包括图片凭证等
         */
        @JsonProperty("complaint_media_list")
        private List<ComplaintMediaList> complaintMediaList;
        /**
         * 【问题描述】 用户发起投诉前选择的faq标题（2021年7月15日之后的投诉单均包含此信息）
         */
        @JsonProperty("problem_description")
        private String problemDescription;
        /**
         * 【问题类型】 问题类型为申请退款的单据是需要最高优先处理的单据 可选取值 REFUND: 申请退款 SERVICE_NOT_WORK: 服务权益未生效 OTHERS: 其他类型
         */
        @JsonProperty("problem_type")
        private String problemType;
        /**
         * 【申请退款金额】 仅当问题类型为申请退款时, 有值, (单位:分)
         */
        @JsonProperty("apply_refund_amount")
        private Long applyRefundAmount;
        /**
         * 【用户标签列表】 用户标签列表 可选取值 TRUSTED: 此类用户满足极速退款条件 HIGH_RISK: 高风险投诉，请按照运营要求优先妥善处理
         */
        @JsonProperty("user_tag_list")
        private List<String> userTagList;
        /**
         * 【投诉单关联服务单信息】
         */
        @JsonProperty("service_order_info")
        private List<ServiceOrderInfo> serviceOrderInfo;
        /**
         * 【补充信息】 用在特定行业或场景下返回的补充信息
         */
        @JsonProperty("additional_info")
        private AdditionalInfo additionalInfo;
        /**
         * 【是否在平台协助中】 标识当前投诉单是否正处在平台协助流程中。注：在协助期间由微信支付客服为用户服务，期间商户向用户发送的留言用户不可见
         */
        @JsonProperty("in_platform_service")
        private Boolean inPlatformService;
        /**
         * 【是否需即时服务用户】 因用户诉求紧急度、用户界面差异等因素，部分投诉单建议商户更即时地响应用户诉求。如此处标识为“是”，建议商户提升服务时效，给用户带来更好的体验
         */
        @JsonProperty("need_immediate_service")
        private Boolean needImmediateService;
        /**
         * 【是否是智能体投诉】 对接商家智能体的商户，用户针对某笔订单下的智能服务质量产生投诉，商户需要结合投诉内容，在智能体服务内更加及时、妥善地服务用户
         */
        @JsonProperty("is_agent_mode")
        private Boolean isAgentMode;

        public String getComplaintId() {
            return complaintId;
        }

        public void setComplaintId(String complaintId) {
            this.complaintId = complaintId;
        }

        public String getComplaintTime() {
            return complaintTime;
        }

        public void setComplaintTime(String complaintTime) {
            this.complaintTime = complaintTime;
        }

        public String getComplaintDetail() {
            return complaintDetail;
        }

        public void setComplaintDetail(String complaintDetail) {
            this.complaintDetail = complaintDetail;
        }

        public String getComplaintState() {
            return complaintState;
        }

        public void setComplaintState(String complaintState) {
            this.complaintState = complaintState;
        }

        public String getPayerPhone() {
            return payerPhone;
        }

        public void setPayerPhone(String payerPhone) {
            this.payerPhone = payerPhone;
        }

        public String getPayerOpenid() {
            return payerOpenid;
        }

        public void setPayerOpenid(String payerOpenid) {
            this.payerOpenid = payerOpenid;
        }

        public List<ComplaintOrderInfo> getComplaintOrderInfo() {
            return complaintOrderInfo;
        }

        public void setComplaintOrderInfo(List<ComplaintOrderInfo> complaintOrderInfo) {
            this.complaintOrderInfo = complaintOrderInfo;
        }

        public Boolean getComplaintFullRefunded() {
            return complaintFullRefunded;
        }

        public void setComplaintFullRefunded(Boolean complaintFullRefunded) {
            this.complaintFullRefunded = complaintFullRefunded;
        }

        public Boolean getIncomingUserResponse() {
            return incomingUserResponse;
        }

        public void setIncomingUserResponse(Boolean incomingUserResponse) {
            this.incomingUserResponse = incomingUserResponse;
        }

        public Long getUserComplaintTimes() {
            return userComplaintTimes;
        }

        public void setUserComplaintTimes(Long userComplaintTimes) {
            this.userComplaintTimes = userComplaintTimes;
        }

        public List<ComplaintMediaList> getComplaintMediaList() {
            return complaintMediaList;
        }

        public void setComplaintMediaList(List<ComplaintMediaList> complaintMediaList) {
            this.complaintMediaList = complaintMediaList;
        }

        public String getProblemDescription() {
            return problemDescription;
        }

        public void setProblemDescription(String problemDescription) {
            this.problemDescription = problemDescription;
        }

        public String getProblemType() {
            return problemType;
        }

        public void setProblemType(String problemType) {
            this.problemType = problemType;
        }

        public Long getApplyRefundAmount() {
            return applyRefundAmount;
        }

        public void setApplyRefundAmount(Long applyRefundAmount) {
            this.applyRefundAmount = applyRefundAmount;
        }

        public List<String> getUserTagList() {
            return userTagList;
        }

        public void setUserTagList(List<String> userTagList) {
            this.userTagList = userTagList;
        }

        public List<ServiceOrderInfo> getServiceOrderInfo() {
            return serviceOrderInfo;
        }

        public void setServiceOrderInfo(List<ServiceOrderInfo> serviceOrderInfo) {
            this.serviceOrderInfo = serviceOrderInfo;
        }

        public AdditionalInfo getAdditionalInfo() {
            return additionalInfo;
        }

        public void setAdditionalInfo(AdditionalInfo additionalInfo) {
            this.additionalInfo = additionalInfo;
        }

        public Boolean getInPlatformService() {
            return inPlatformService;
        }

        public void setInPlatformService(Boolean inPlatformService) {
            this.inPlatformService = inPlatformService;
        }

        public Boolean getNeedImmediateService() {
            return needImmediateService;
        }

        public void setNeedImmediateService(Boolean needImmediateService) {
            this.needImmediateService = needImmediateService;
        }

        public Boolean getIsAgentMode() {
            return isAgentMode;
        }

        public void setIsAgentMode(Boolean isAgentMode) {
            this.isAgentMode = isAgentMode;
        }


        class ComplaintOrderInfo {
            /**
             * 【微信订单号】 投诉单关联的微信订单号
             */
            @JsonProperty("transaction_id")
            private String transactionId;
            /**
             * 【商户订单号】 投诉单关联的商户订单号
             */
            @JsonProperty("out_trade_no")
            private String outTradeNo;
            /**
             * 【订单金额】 订单金额，单位（分）
             */
            @JsonProperty("amount")
            private Long amount;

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

            public Long getAmount() {
                return amount;
            }

            public void setAmount(Long amount) {
                this.amount = amount;
            }

        }

        class ComplaintMediaList {
            /**
             * 【媒体文件业务类型】 媒体文件对应的业务类型 可选取值 USER_COMPLAINT_IMAGE: 用户提交投诉时上传的图片凭证 OPERATION_IMAGE:
             * 用户、商户、微信支付客服在协商解决投诉时，上传的图片凭证
             */
            @JsonProperty("media_type")
            private String mediaType;
            /**
             * 【媒体文件请求url】 微信返回的媒体文件请求url，详细调用请参考： 图片请求接口 示例 " <a href="https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx">https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx</a>" 中 "xxxxx" 代表媒体文件标识 ID(meida_id)
             */
            @JsonProperty("media_url")
            private List<String> mediaUrl;

            public String getMediaType() {
                return mediaType;
            }

            public void setMediaType(String mediaType) {
                this.mediaType = mediaType;
            }

            public List<String> getMediaUrl() {
                return mediaUrl;
            }

            public void setMediaUrl(List<String> mediaUrl) {
                this.mediaUrl = mediaUrl;
            }

        }

        class ServiceOrderInfo {
            /**
             * 【微信支付服务订单号】 微信支付服务订单号，每个微信支付服务订单号与商户号下对应的商户服务订单号一一对应
             */
            @JsonProperty("order_id")
            private String orderId;
            /**
             * 【商户服务订单号】 商户系统内部服务订单号（不是交易单号），与创建订单时一致
             */
            @JsonProperty("out_order_no")
            private String outOrderNo;
            /**
             * 【支付分服务单状态】 此处上传的是用户发起投诉时的服务单状态，不会实时更新 可选取值 DOING: 服务订单进行中 REVOKED: 服务订单已取消 WAITPAY: 服务订单待支付 DONE: 服务订单已完成
             */
            @JsonProperty("state")
            private String state;

            public String getOrderId() {
                return orderId;
            }

            public void setOrderId(String orderId) {
                this.orderId = orderId;
            }

            public String getOutOrderNo() {
                return outOrderNo;
            }

            public void setOutOrderNo(String outOrderNo) {
                this.outOrderNo = outOrderNo;
            }

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

        }

        class AdditionalInfo {
            /**
             * 【补充信息类型】 补充信息类型 可选取值 SHARE_POWER_TYPE: 充电宝投诉相关行业
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【充电宝投诉相关信息】 当type为充电宝投诉相关时有值
             */
            @JsonProperty("share_power_info")
            private SharePowerInfo sharePowerInfo;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public SharePowerInfo getSharePowerInfo() {
                return sharePowerInfo;
            }

            public void setSharePowerInfo(SharePowerInfo sharePowerInfo) {
                this.sharePowerInfo = sharePowerInfo;
            }


            class SharePowerInfo {
                /**
                 * 【归还时间】 遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
                 * 表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-2…
                 */
                @JsonProperty("return_time")
                private String returnTime;
                /**
                 * 【归还地点信息】 归还地点信息，选填
                 */
                @JsonProperty("return_address_info")
                private ReturnAddressInfo returnAddressInfo;
                /**
                 * 【是否归还同一柜机】 用户声明是否将充电宝归还至与借取时同一柜机
                 */
                @JsonProperty("is_returned_to_same_machine")
                private Boolean isReturnedToSameMachine;

                public String getReturnTime() {
                    return returnTime;
                }

                public void setReturnTime(String returnTime) {
                    this.returnTime = returnTime;
                }

                public ReturnAddressInfo getReturnAddressInfo() {
                    return returnAddressInfo;
                }

                public void setReturnAddressInfo(ReturnAddressInfo returnAddressInfo) {
                    this.returnAddressInfo = returnAddressInfo;
                }

                public Boolean getIsReturnedToSameMachine() {
                    return isReturnedToSameMachine;
                }

                public void setIsReturnedToSameMachine(Boolean isReturnedToSameMachine) {
                    this.isReturnedToSameMachine = isReturnedToSameMachine;
                }


                class ReturnAddressInfo {
                    /**
                     * 【归还地点】 归还地点
                     */
                    @JsonProperty("return_address")
                    private String returnAddress;
                    /**
                     * 【归还地点经度】 经度，字符串，范围为-180~180，负数表示西经。使用GCJ-02坐标系
                     */
                    @JsonProperty("longitude")
                    private String longitude;
                    /**
                     * 【归还地点纬度】 纬度，字符串，范围为-90~90，负数表示南纬。使用GCJ-02坐标系
                     */
                    @JsonProperty("latitude")
                    private String latitude;

                    public String getReturnAddress() {
                        return returnAddress;
                    }

                    public void setReturnAddress(String returnAddress) {
                        this.returnAddress = returnAddress;
                    }

                    public String getLongitude() {
                        return longitude;
                    }

                    public void setLongitude(String longitude) {
                        this.longitude = longitude;
                    }

                    public String getLatitude() {
                        return latitude;
                    }

                    public void setLatitude(String latitude) {
                        this.latitude = latitude;
                    }

                }
            }
        }
    }

    class QueryComplaintsResp {
        /**
         * 【用户投诉信息详情】 用户投诉信息详情
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【分页大小】 设置该次请求返回的最大投诉条数，范围\[1,50\]
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【分页开始位置】 该次请求的分页开始位置，从0开始计数，例如offset=10，表示从第11条记录开始返回。
         */
        @JsonProperty("offset")
        private Long offset;
        /**
         * 【投诉总条数】 投诉总条数，当offset=0时返回
         */
        @JsonProperty("total_count")
        private Long totalCount;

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

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }


        class Data {
            /**
             * 【投诉单号】 投诉单对应的投诉单号
             */
            @JsonProperty("complaint_id")
            private String complaintId;
            /**
             * 【投诉时间】 投诉时间
             */
            @JsonProperty("complaint_time")
            private String complaintTime;
            /**
             * 【投诉详情】 投诉的具体描述
             */
            @JsonProperty("complaint_detail")
            private String complaintDetail;
            /**
             * 【投诉单状态】 标识当前投诉单所处的处理阶段，具体状态如下所示： PENDING-待处理 PROCESSING-处理中 PROCESSED-已处理完成
             */
            @JsonProperty("complaint_state")
            private String complaintState;
            /**
             * 【投诉人联系方式】 投诉人联系方式。该字段已做加密处理，具体解密方法详见 如何使用API证书解密敏感字段
             */
            @JsonProperty("payer_phone")
            private String payerPhone;
            /**
             * 【投诉单关联订单信息】 投诉单关联订单信息
             */
            @JsonProperty("complaint_order_info")
            private List<ComplaintOrderInfo> complaintOrderInfo;
            /**
             * 【投诉单是否已全额退款】 投诉单下所有订单是否已全部全额退款
             */
            @JsonProperty("complaint_full_refunded")
            private Boolean complaintFullRefunded;
            /**
             * 【是否有待回复的用户留言】 投诉单是否有待回复的用户留言
             */
            @JsonProperty("incoming_user_response")
            private Boolean incomingUserResponse;
            /**
             * 【用户投诉次数】 用户投诉次数。用户首次发起投诉记为1次，用户每有一次继续投诉就加1
             */
            @JsonProperty("user_complaint_times")
            private Long userComplaintTimes;
            /**
             * 【投诉资料列表】 用户上传的投诉相关资料，包括图片凭证等
             */
            @JsonProperty("complaint_media_list")
            private List<ComplaintMediaList> complaintMediaList;
            /**
             * 【问题描述】 用户发起投诉前选择的faq标题（2021年7月15日之后的投诉单均包含此信息）
             */
            @JsonProperty("problem_description")
            private String problemDescription;
            /**
             * 【问题类型】 问题类型为申请退款的单据是需要最高优先处理的单据 可选取值 REFUND: 申请退款 SERVICE_NOT_WORK: 服务权益未生效 OTHERS: 其他类型
             */
            @JsonProperty("problem_type")
            private String problemType;
            /**
             * 【申请退款金额】 仅当问题类型为申请退款时, 有值, (单位:分)
             */
            @JsonProperty("apply_refund_amount")
            private Long applyRefundAmount;
            /**
             * 【用户标签列表】 用户标签列表 可选取值 TRUSTED: 此类用户满足极速退款条件 HIGH_RISK: 高风险投诉，请按照运营要求优先妥善处理
             */
            @JsonProperty("user_tag_list")
            private List<String> userTagList;
            /**
             * 【投诉单关联服务单信息】
             */
            @JsonProperty("service_order_info")
            private List<ServiceOrderInfo> serviceOrderInfo;
            /**
             * 【补充信息】 用在特定行业或场景下返回的补充信息
             */
            @JsonProperty("additional_info")
            private AdditionalInfo additionalInfo;
            /**
             * 【是否在平台协助中】 标识当前投诉单是否正处在平台协助流程中。注：在协助期间由微信支付客服为用户服务，期间商户向用户发送的留言用户不可见
             */
            @JsonProperty("in_platform_service")
            private Boolean inPlatformService;
            /**
             * 【是否需即时服务用户】 因用户诉求紧急度、用户界面差异等因素，部分投诉单建议商户更即时地响应用户诉求。如此处标识为“是”，建议商户提升服务时效，给用户带来更好的体验
             */
            @JsonProperty("need_immediate_service")
            private Boolean needImmediateService;
            /**
             * 【是否是智能体投诉】 对接商家智能体的商户，用户针对某笔订单下的智能服务质量产生投诉，商户需要结合投诉内容，在智能体服务内更加及时、妥善地服务用户
             */
            @JsonProperty("is_agent_mode")
            private Boolean isAgentMode;

            public String getComplaintId() {
                return complaintId;
            }

            public void setComplaintId(String complaintId) {
                this.complaintId = complaintId;
            }

            public String getComplaintTime() {
                return complaintTime;
            }

            public void setComplaintTime(String complaintTime) {
                this.complaintTime = complaintTime;
            }

            public String getComplaintDetail() {
                return complaintDetail;
            }

            public void setComplaintDetail(String complaintDetail) {
                this.complaintDetail = complaintDetail;
            }

            public String getComplaintState() {
                return complaintState;
            }

            public void setComplaintState(String complaintState) {
                this.complaintState = complaintState;
            }

            public String getPayerPhone() {
                return payerPhone;
            }

            public void setPayerPhone(String payerPhone) {
                this.payerPhone = payerPhone;
            }

            public List<ComplaintOrderInfo> getComplaintOrderInfo() {
                return complaintOrderInfo;
            }

            public void setComplaintOrderInfo(List<ComplaintOrderInfo> complaintOrderInfo) {
                this.complaintOrderInfo = complaintOrderInfo;
            }

            public Boolean getComplaintFullRefunded() {
                return complaintFullRefunded;
            }

            public void setComplaintFullRefunded(Boolean complaintFullRefunded) {
                this.complaintFullRefunded = complaintFullRefunded;
            }

            public Boolean getIncomingUserResponse() {
                return incomingUserResponse;
            }

            public void setIncomingUserResponse(Boolean incomingUserResponse) {
                this.incomingUserResponse = incomingUserResponse;
            }

            public Long getUserComplaintTimes() {
                return userComplaintTimes;
            }

            public void setUserComplaintTimes(Long userComplaintTimes) {
                this.userComplaintTimes = userComplaintTimes;
            }

            public List<ComplaintMediaList> getComplaintMediaList() {
                return complaintMediaList;
            }

            public void setComplaintMediaList(List<ComplaintMediaList> complaintMediaList) {
                this.complaintMediaList = complaintMediaList;
            }

            public String getProblemDescription() {
                return problemDescription;
            }

            public void setProblemDescription(String problemDescription) {
                this.problemDescription = problemDescription;
            }

            public String getProblemType() {
                return problemType;
            }

            public void setProblemType(String problemType) {
                this.problemType = problemType;
            }

            public Long getApplyRefundAmount() {
                return applyRefundAmount;
            }

            public void setApplyRefundAmount(Long applyRefundAmount) {
                this.applyRefundAmount = applyRefundAmount;
            }

            public List<String> getUserTagList() {
                return userTagList;
            }

            public void setUserTagList(List<String> userTagList) {
                this.userTagList = userTagList;
            }

            public List<ServiceOrderInfo> getServiceOrderInfo() {
                return serviceOrderInfo;
            }

            public void setServiceOrderInfo(List<ServiceOrderInfo> serviceOrderInfo) {
                this.serviceOrderInfo = serviceOrderInfo;
            }

            public AdditionalInfo getAdditionalInfo() {
                return additionalInfo;
            }

            public void setAdditionalInfo(AdditionalInfo additionalInfo) {
                this.additionalInfo = additionalInfo;
            }

            public Boolean getInPlatformService() {
                return inPlatformService;
            }

            public void setInPlatformService(Boolean inPlatformService) {
                this.inPlatformService = inPlatformService;
            }

            public Boolean getNeedImmediateService() {
                return needImmediateService;
            }

            public void setNeedImmediateService(Boolean needImmediateService) {
                this.needImmediateService = needImmediateService;
            }

            public Boolean getIsAgentMode() {
                return isAgentMode;
            }

            public void setIsAgentMode(Boolean isAgentMode) {
                this.isAgentMode = isAgentMode;
            }


            class ComplaintOrderInfo {
                /**
                 * 【微信订单号】 投诉单关联的微信订单号
                 */
                @JsonProperty("transaction_id")
                private String transactionId;
                /**
                 * 【商户订单号】 投诉单关联的商户订单号
                 */
                @JsonProperty("out_trade_no")
                private String outTradeNo;
                /**
                 * 【订单金额】 订单金额，单位（分）
                 */
                @JsonProperty("amount")
                private Long amount;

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

                public Long getAmount() {
                    return amount;
                }

                public void setAmount(Long amount) {
                    this.amount = amount;
                }

            }

            class ComplaintMediaList {
                /**
                 * 【媒体文件业务类型】 媒体文件对应的业务类型 可选取值 USER_COMPLAINT_IMAGE: 用户提交投诉时上传的图片凭证 OPERATION_IMAGE:
                 * 用户、商户、微信支付客服在协商解决投诉时，上传的图片凭证
                 */
                @JsonProperty("media_type")
                private String mediaType;
                /**
                 * 【媒体文件请求url】 微信返回的媒体文件请求url，详细调用请参考： 图片请求接口 示例 " <a href="https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx">https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx</a>" 中 "xxxxx" 代表媒体文件标识 ID(meida_id)
                 */
                @JsonProperty("media_url")
                private List<String> mediaUrl;

                public String getMediaType() {
                    return mediaType;
                }

                public void setMediaType(String mediaType) {
                    this.mediaType = mediaType;
                }

                public List<String> getMediaUrl() {
                    return mediaUrl;
                }

                public void setMediaUrl(List<String> mediaUrl) {
                    this.mediaUrl = mediaUrl;
                }

            }

            class ServiceOrderInfo {
                /**
                 * 【微信支付服务订单号】 微信支付服务订单号，每个微信支付服务订单号与商户号下对应的商户服务订单号一一对应
                 */
                @JsonProperty("order_id")
                private String orderId;
                /**
                 * 【商户服务订单号】 商户系统内部服务订单号（不是交易单号），与创建订单时一致
                 */
                @JsonProperty("out_order_no")
                private String outOrderNo;
                /**
                 * 【支付分服务单状态】 此处上传的是用户发起投诉时的服务单状态，不会实时更新 可选取值 DOING: 服务订单进行中 REVOKED: 服务订单已取消 WAITPAY: 服务订单待支付 DONE:
* 服务订单已完成
                 */
                @JsonProperty("state")
                private String state;

                public String getOrderId() {
                    return orderId;
                }

                public void setOrderId(String orderId) {
                    this.orderId = orderId;
                }

                public String getOutOrderNo() {
                    return outOrderNo;
                }

                public void setOutOrderNo(String outOrderNo) {
                    this.outOrderNo = outOrderNo;
                }

                public String getState() {
                    return state;
                }

                public void setState(String state) {
                    this.state = state;
                }

            }

            class AdditionalInfo {
                /**
                 * 【补充信息类型】 补充信息类型 可选取值 SHARE_POWER_TYPE: 充电宝投诉相关行业
                 */
                @JsonProperty("type")
                private String type;
                /**
                 * 【充电宝投诉相关信息】 当type为充电宝投诉相关时有值
                 */
                @JsonProperty("share_power_info")
                private SharePowerInfo sharePowerInfo;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public SharePowerInfo getSharePowerInfo() {
                    return sharePowerInfo;
                }

                public void setSharePowerInfo(SharePowerInfo sharePowerInfo) {
                    this.sharePowerInfo = sharePowerInfo;
                }


                class SharePowerInfo {
                    /**
                     * 【归还时间】 遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
                     * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-2…
                     */
                    @JsonProperty("return_time")
                    private String returnTime;
                    /**
                     * 【归还地点信息】 归还地点信息，选填
                     */
                    @JsonProperty("return_address_info")
                    private ReturnAddressInfo returnAddressInfo;
                    /**
                     * 【是否归还同一柜机】 用户声明是否将充电宝归还至与借取时同一柜机
                     */
                    @JsonProperty("is_returned_to_same_machine")
                    private Boolean isReturnedToSameMachine;

                    public String getReturnTime() {
                        return returnTime;
                    }

                    public void setReturnTime(String returnTime) {
                        this.returnTime = returnTime;
                    }

                    public ReturnAddressInfo getReturnAddressInfo() {
                        return returnAddressInfo;
                    }

                    public void setReturnAddressInfo(ReturnAddressInfo returnAddressInfo) {
                        this.returnAddressInfo = returnAddressInfo;
                    }

                    public Boolean getIsReturnedToSameMachine() {
                        return isReturnedToSameMachine;
                    }

                    public void setIsReturnedToSameMachine(Boolean isReturnedToSameMachine) {
                        this.isReturnedToSameMachine = isReturnedToSameMachine;
                    }


                    class ReturnAddressInfo {
                        /**
                         * 【归还地点】 归还地点
                         */
                        @JsonProperty("return_address")
                        private String returnAddress;
                        /**
                         * 【归还地点经度】 经度，字符串，范围为-180~180，负数表示西经。使用GCJ-02坐标系
                         */
                        @JsonProperty("longitude")
                        private String longitude;
                        /**
                         * 【归还地点纬度】 纬度，字符串，范围为-90~90，负数表示南纬。使用GCJ-02坐标系
                         */
                        @JsonProperty("latitude")
                        private String latitude;

                        public String getReturnAddress() {
                            return returnAddress;
                        }

                        public void setReturnAddress(String returnAddress) {
                            this.returnAddress = returnAddress;
                        }

                        public String getLongitude() {
                            return longitude;
                        }

                        public void setLongitude(String longitude) {
                            this.longitude = longitude;
                        }

                        public String getLatitude() {
                            return latitude;
                        }

                        public void setLatitude(String latitude) {
                            this.latitude = latitude;
                        }

                    }
                }
            }
        }
    }

    class CreateComplaintCallbackReq {
        /**
         * 【通知地址】 通知地址，仅支持HTTPS
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

    }

    class CreateComplaintCallbackResp {
        /**
         * 【商户号】 操作成功的商户号
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【通知地址】 创建成功的通知地址
         */
        @JsonProperty("url")
        private String url;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

    }

    class GetComplaintCallbackResp {
        /**
         * 【商户号】 返回创建回调地址的商户号，由微信支付生成并下发。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【通知地址】 通知地址，仅支持HTTPS。
         */
        @JsonProperty("url")
        private String url;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

    }

    class QueryComplaintNegotiationHistoryResp {
        /**
         * 【投诉协商历史】 投诉协商历史
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【分页大小】 设置该次请求返回的最大协商历史条数，范围\[1,300\]
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【分页开始位置】 设置该次请求返回的最大协商历史条数，范围\[1,300\]
         */
        @JsonProperty("offset")
        private Long offset;
        /**
         * 【投诉协商历史总条数】 投诉协商历史总条数，当offset=0时返回
         */
        @JsonProperty("total_count")
        private Long totalCount;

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

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }


        class Data {
            /**
             * 【操作流水号】 操作流水号
             */
            @JsonProperty("log_id")
            private String logId;
            /**
             * 【操作人】 当前投诉协商记录的操作人
             */
            @JsonProperty("operator")
            private String operator;
            /**
             * 【操作时间】 当前投诉协商记录的操作时间
             */
            @JsonProperty("operate_time")
            private String operateTime;
            /**
             * 【操作类型】 当前投诉协商记录的操作类型，对应枚举ComplaintNegotiationOperateType 可选取值 USER_CREATE_COMPLAINT: 用户提交投诉
             * USER_CONTINUE_COMPLAINT: 用户继续投诉 USER_RESPONSE: 用户留言 PLATFORM_RESPONS…
             */
            @JsonProperty("operate_type")
            private String operateType;
            /**
             * 【操作内容】 当前投诉协商记录的具体内容
             */
            @JsonProperty("operate_details")
            private String operateDetails;
            /**
             * 【图片凭证】 商户或微信支付客服上传的图片，以URL形式返回。注：此字段不包含用户提交的图片凭证，建议统一使用complaint_media_list字段接收和请求资料凭证，未来该字段将废弃
             */
            @JsonProperty("image_list")
            private List<String> imageList;
            /**
             * 【操作资料列表】 对投诉单执行操作时上传的资料凭证，包含用户、商户、微信支付客服等角色操作
             */
            @JsonProperty("complaint_media_list")
            private ComplaintMediaList complaintMediaList;
            /**
             * 【用户申请平台协助原因】 用户此次申请平台协助时选择的申请协助原因（已废弃）
             */
            @JsonProperty("user_appy_platform_service_reason")
            private String userAppyPlatformServiceReason;
            /**
             * 【用户申请平台协助原因描述】 用户此次申请平台协助时填写的具体申请协助原因描述（已废弃）
             */
            @JsonProperty("user_appy_platform_service_reason_description")
            private String userAppyPlatformServiceReasonDescription;
            /**
             * 【普通消息内容】 当operate_type为MERCHANT_RESPONSE且商户使用即时服务回复接口ResponseComplaintImmediateService
 * 发送商户回复时，此字段有值。与发送消息的结构一致
             */
            @JsonProperty("normal_message")
            private NormalMessage normalMessage;
            /**
             * 【用户点击回复消息】 用户点击回复消息，当operate_type为USER_CLICK_RESPONSE时，此字段有值
             */
            @JsonProperty("click_message")
            private ClickMessage clickMessage;

            public String getLogId() {
                return logId;
            }

            public void setLogId(String logId) {
                this.logId = logId;
            }

            public String getOperator() {
                return operator;
            }

            public void setOperator(String operator) {
                this.operator = operator;
            }

            public String getOperateTime() {
                return operateTime;
            }

            public void setOperateTime(String operateTime) {
                this.operateTime = operateTime;
            }

            public String getOperateType() {
                return operateType;
            }

            public void setOperateType(String operateType) {
                this.operateType = operateType;
            }

            public String getOperateDetails() {
                return operateDetails;
            }

            public void setOperateDetails(String operateDetails) {
                this.operateDetails = operateDetails;
            }

            public List<String> getImageList() {
                return imageList;
            }

            public void setImageList(List<String> imageList) {
                this.imageList = imageList;
            }

            public ComplaintMediaList getComplaintMediaList() {
                return complaintMediaList;
            }

            public void setComplaintMediaList(ComplaintMediaList complaintMediaList) {
                this.complaintMediaList = complaintMediaList;
            }

            public String getUserAppyPlatformServiceReason() {
                return userAppyPlatformServiceReason;
            }

            public void setUserAppyPlatformServiceReason(String userAppyPlatformServiceReason) {
                this.userAppyPlatformServiceReason = userAppyPlatformServiceReason;
            }

            public String getUserAppyPlatformServiceReasonDescription() {
                return userAppyPlatformServiceReasonDescription;
            }

            public void setUserAppyPlatformServiceReasonDescription(String userAppyPlatformServiceReasonDescription) {
                this.userAppyPlatformServiceReasonDescription = userAppyPlatformServiceReasonDescription;
            }

            public NormalMessage getNormalMessage() {
                return normalMessage;
            }

            public void setNormalMessage(NormalMessage normalMessage) {
                this.normalMessage = normalMessage;
            }

            public ClickMessage getClickMessage() {
                return clickMessage;
            }

            public void setClickMessage(ClickMessage clickMessage) {
                this.clickMessage = clickMessage;
            }


            class ComplaintMediaList {
                /**
                 * 【媒体文件业务类型】 媒体文件对应的业务类型 可选取值 USER_COMPLAINT_IMAGE: 用户提交投诉时上传的图片凭证 OPERATION_IMAGE:
                 * 用户、商户、微信支付客服在协商解决投诉时，上传的图片凭证
                 */
                @JsonProperty("media_type")
                private String mediaType;
                /**
                 * 【媒体文件请求url】 微信返回的媒体文件请求url，详细调用请参考： 图片请求接口 示例 " <a href="https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx">https://api.mch.weixin.qq.com/v3/merchant-service/images/xxxxx</a>" 中 "xxxxx" 代表媒体文件标识 ID(meida_id)
                 */
                @JsonProperty("media_url")
                private List<String> mediaUrl;

                public String getMediaType() {
                    return mediaType;
                }

                public void setMediaType(String mediaType) {
                    this.mediaType = mediaType;
                }

                public List<String> getMediaUrl() {
                    return mediaUrl;
                }

                public void setMediaUrl(List<String> mediaUrl) {
                    this.mediaUrl = mediaUrl;
                }

            }

            class NormalMessage {
                /**
                 * 【消息内容】 消息内容块列表，支持文本、图片、链接、推荐FAQ、按钮和按钮组等多种类型的消息块
                 */
                @JsonProperty("blocks")
                private List<Blocks> blocks;
                /**
                 * 【发送者身份类别】 发送者身份类别，标识消息是由人工还是机器发送 可选取值 UNKNOWN: 未知 MANUAL: 人工 MACHINE: 机器
                 */
                @JsonProperty("sender_identity")
                private String senderIdentity;
                /**
                 * 【自定义透传信息】 商户自定义的透传数据，用于传递业务相关信息
                 */
                @JsonProperty("custom_data")
                private String customData;

                public List<Blocks> getBlocks() {
                    return blocks;
                }

                public void setBlocks(List<Blocks> blocks) {
                    this.blocks = blocks;
                }

                public String getSenderIdentity() {
                    return senderIdentity;
                }

                public void setSenderIdentity(String senderIdentity) {
                    this.senderIdentity = senderIdentity;
                }

                public String getCustomData() {
                    return customData;
                }

                public void setCustomData(String customData) {
                    this.customData = customData;
                }


                class Blocks {
                    /**
                     * 【消息块类型】 消息块类型，用于标识当前消息块的内容类型 可选取值 TEXT: 文本 IMAGE: 图片 LINK: 链接 FAQ_LIST: FAQ列表 BUTTON: 按钮
                     * BUTTON_GROUP: 按钮组
                     */
                    @JsonProperty("type")
                    private String type;
                    /**
                     * 【文本】 文本消息块，当type为TEXT时使用
                     */
                    @JsonProperty("text")
                    private Text text;
                    /**
                     * 【图片】 图片消息块，当type为IMAGE时使用
                     */
                    @JsonProperty("image")
                    private Image image;
                    /**
                     * 【链接】 链接消息块，当type为LINK时使用
                     */
                    @JsonProperty("link")
                    private Link link;
                    /**
                     * 【FAQ列表】 FAQ列表，当type为FAQ_LIST时使用
                     */
                    @JsonProperty("faq_list")
                    private FaqList faqList;
                    /**
                     * 【按钮】 按钮消息块，当type为BUTTON时使用
                     */
                    @JsonProperty("button")
                    private Button button;
                    /**
                     * 【按钮组】 按钮组消息块，当type为BUTTON_GROUP时使用
                     */
                    @JsonProperty("button_group")
                    private ButtonGroup buttonGroup;

                    public String getType() {
                        return type;
                    }

                    public void setType(String type) {
                        this.type = type;
                    }

                    public Text getText() {
                        return text;
                    }

                    public void setText(Text text) {
                        this.text = text;
                    }

                    public Image getImage() {
                        return image;
                    }

                    public void setImage(Image image) {
                        this.image = image;
                    }

                    public Link getLink() {
                        return link;
                    }

                    public void setLink(Link link) {
                        this.link = link;
                    }

                    public FaqList getFaqList() {
                        return faqList;
                    }

                    public void setFaqList(FaqList faqList) {
                        this.faqList = faqList;
                    }

                    public Button getButton() {
                        return button;
                    }

                    public void setButton(Button button) {
                        this.button = button;
                    }

                    public ButtonGroup getButtonGroup() {
                        return buttonGroup;
                    }

                    public void setButtonGroup(ButtonGroup buttonGroup) {
                        this.buttonGroup = buttonGroup;
                    }


                    class Text {
                        /**
                         * 【文字内容】 文字内容
                         */
                        @JsonProperty("text")
                        private String text;
                        /**
                         * 【文本颜色】 文本颜色 可选取值 DEFAULT: 默认文本内容颜色 SECONDARY: 次要文本内容颜色
                         */
                        @JsonProperty("color")
                        private String color;
                        /**
                         * 【是否粗体】 是否粗体
                         */
                        @JsonProperty("is_bold")
                        private Boolean isBold;

                        public String getText() {
                            return text;
                        }

                        public void setText(String text) {
                            this.text = text;
                        }

                        public String getColor() {
                            return color;
                        }

                        public void setColor(String color) {
                            this.color = color;
                        }

                        public Boolean getIsBold() {
                            return isBold;
                        }

                        public void setIsBold(Boolean isBold) {
                            this.isBold = isBold;
                        }

                    }

                    class Image {
                        /**
                         * 【媒体ID】 媒体ID
                         */
                        @JsonProperty("media_id")
                        private String mediaId;
                        /**
                         * 【图片样式类型】 图片样式类型 可选取值 IMAGE_STYLE_TYPE_NARROW: 窄图 IMAGE_STYLE_TYPE_WIDE: 宽图
                         */
                        @JsonProperty("image_style_type")
                        private String imageStyleType;

                        public String getMediaId() {
                            return mediaId;
                        }

                        public void setMediaId(String mediaId) {
                            this.mediaId = mediaId;
                        }

                        public String getImageStyleType() {
                            return imageStyleType;
                        }

                        public void setImageStyleType(String imageStyleType) {
                            this.imageStyleType = imageStyleType;
                        }

                    }

                    class Link {
                        /**
                         * 【链接文案】 链接文案
                         */
                        @JsonProperty("text")
                        private String text;
                        /**
                         * 【动作】 动作
                         */
                        @JsonProperty("action")
                        private Action action;
                        /**
                         * 【失效配置】 失效配置
                         */
                        @JsonProperty("invalid_info")
                        private InvalidInfo invalidInfo;

                        public String getText() {
                            return text;
                        }

                        public void setText(String text) {
                            this.text = text;
                        }

                        public Action getAction() {
                            return action;
                        }

                        public void setAction(Action action) {
                            this.action = action;
                        }

                        public InvalidInfo getInvalidInfo() {
                            return invalidInfo;
                        }

                        public void setInvalidInfo(InvalidInfo invalidInfo) {
                            this.invalidInfo = invalidInfo;
                        }


                        class Action {
                            /**
                             * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                             * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                             */
                            @JsonProperty("action_type")
                            private String actionType;
                            /**
                             * 跳转链接
                             */
                            @JsonProperty("jump_url")
                            private String jumpUrl;
                            /**
                             * 跳转的小程序
                             */
                            @JsonProperty("mini_program_jump_info")
                            private MiniProgramJumpInfo miniProgramJumpInfo;
                            /**
                             * 回复消息内容
                             */
                            @JsonProperty("message_info")
                            private MessageInfo messageInfo;
                            /**
                             * 动作id
                             */
                            @JsonProperty("action_id")
                            private String actionId;

                            public String getActionType() {
                                return actionType;
                            }

                            public void setActionType(String actionType) {
                                this.actionType = actionType;
                            }

                            public String getJumpUrl() {
                                return jumpUrl;
                            }

                            public void setJumpUrl(String jumpUrl) {
                                this.jumpUrl = jumpUrl;
                            }

                            public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                return miniProgramJumpInfo;
                            }

                            public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                this.miniProgramJumpInfo = miniProgramJumpInfo;
                            }

                            public MessageInfo getMessageInfo() {
                                return messageInfo;
                            }

                            public void setMessageInfo(MessageInfo messageInfo) {
                                this.messageInfo = messageInfo;
                            }

                            public String getActionId() {
                                return actionId;
                            }

                            public void setActionId(String actionId) {
                                this.actionId = actionId;
                            }


                            class MiniProgramJumpInfo {
                                /**
                                 * 小程序appid
                                 */
                                @JsonProperty("appid")
                                private String appid;
                                /**
                                 * 小程序path
                                 */
                                @JsonProperty("path")
                                private String path;

                                public String getAppid() {
                                    return appid;
                                }

                                public void setAppid(String appid) {
                                    this.appid = appid;
                                }

                                public String getPath() {
                                    return path;
                                }

                                public void setPath(String path) {
                                    this.path = path;
                                }

                            }

                            class MessageInfo {
                                /**
                                 * 回复的消息内容
                                 */
                                @JsonProperty("content")
                                private String content;
                                /**
                                 * 自定义透传字段
                                 */
                                @JsonProperty("custom_data")
                                private String customData;

                                public String getContent() {
                                    return content;
                                }

                                public void setContent(String content) {
                                    this.content = content;
                                }

                                public String getCustomData() {
                                    return customData;
                                }

                                public void setCustomData(String customData) {
                                    this.customData = customData;
                                }

                            }
                        }

                        class InvalidInfo {
                            /**
                             * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time
                             * 元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                             */
                            @JsonProperty("expired_time")
                            private String expiredTime;
                            /**
                             * 是否可以多次点击
                             */
                            @JsonProperty("multi_clickable")
                            private Boolean multiClickable;

                            public String getExpiredTime() {
                                return expiredTime;
                            }

                            public void setExpiredTime(String expiredTime) {
                                this.expiredTime = expiredTime;
                            }

                            public Boolean getMultiClickable() {
                                return multiClickable;
                            }

                            public void setMultiClickable(Boolean multiClickable) {
                                this.multiClickable = multiClickable;
                            }

                        }
                    }

                    class FaqList {
                        /**
                         * 【FAQ列表】 FAQ列表
                         */
                        @JsonProperty("faqs")
                        private List<Faqs> faqs;

                        public List<Faqs> getFaqs() {
                            return faqs;
                        }

                        public void setFaqs(List<Faqs> faqs) {
                            this.faqs = faqs;
                        }


                        class Faqs {
                            /**
                             * 【faq的id】 faq的id
                             */
                            @JsonProperty("faq_id")
                            private String faqId;
                            /**
                             * 【faq内容】 faq内容
                             */
                            @JsonProperty("faq_title")
                            private String faqTitle;
                            /**
                             * 【动作】 动作
                             */
                            @JsonProperty("action")
                            private Action action;

                            public String getFaqId() {
                                return faqId;
                            }

                            public void setFaqId(String faqId) {
                                this.faqId = faqId;
                            }

                            public String getFaqTitle() {
                                return faqTitle;
                            }

                            public void setFaqTitle(String faqTitle) {
                                this.faqTitle = faqTitle;
                            }

                            public Action getAction() {
                                return action;
                            }

                            public void setAction(Action action) {
                                this.action = action;
                            }


                            class Action {
                                /**
                                 * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                                 * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                                 */
                                @JsonProperty("action_type")
                                private String actionType;
                                /**
                                 * 跳转链接
                                 */
                                @JsonProperty("jump_url")
                                private String jumpUrl;
                                /**
                                 * 跳转的小程序
                                 */
                                @JsonProperty("mini_program_jump_info")
                                private MiniProgramJumpInfo miniProgramJumpInfo;
                                /**
                                 * 回复消息内容
                                 */
                                @JsonProperty("message_info")
                                private MessageInfo messageInfo;
                                /**
                                 * 动作id
                                 */
                                @JsonProperty("action_id")
                                private String actionId;

                                public String getActionType() {
                                    return actionType;
                                }

                                public void setActionType(String actionType) {
                                    this.actionType = actionType;
                                }

                                public String getJumpUrl() {
                                    return jumpUrl;
                                }

                                public void setJumpUrl(String jumpUrl) {
                                    this.jumpUrl = jumpUrl;
                                }

                                public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                    return miniProgramJumpInfo;
                                }

                                public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                    this.miniProgramJumpInfo = miniProgramJumpInfo;
                                }

                                public MessageInfo getMessageInfo() {
                                    return messageInfo;
                                }

                                public void setMessageInfo(MessageInfo messageInfo) {
                                    this.messageInfo = messageInfo;
                                }

                                public String getActionId() {
                                    return actionId;
                                }

                                public void setActionId(String actionId) {
                                    this.actionId = actionId;
                                }


                                class MiniProgramJumpInfo {
                                    /**
                                     * 小程序appid
                                     */
                                    @JsonProperty("appid")
                                    private String appid;
                                    /**
                                     * 小程序path
                                     */
                                    @JsonProperty("path")
                                    private String path;

                                    public String getAppid() {
                                        return appid;
                                    }

                                    public void setAppid(String appid) {
                                        this.appid = appid;
                                    }

                                    public String getPath() {
                                        return path;
                                    }

                                    public void setPath(String path) {
                                        this.path = path;
                                    }

                                }

                                class MessageInfo {
                                    /**
                                     * 回复的消息内容
                                     */
                                    @JsonProperty("content")
                                    private String content;
                                    /**
                                     * 自定义透传字段
                                     */
                                    @JsonProperty("custom_data")
                                    private String customData;

                                    public String getContent() {
                                        return content;
                                    }

                                    public void setContent(String content) {
                                        this.content = content;
                                    }

                                    public String getCustomData() {
                                        return customData;
                                    }

                                    public void setCustomData(String customData) {
                                        this.customData = customData;
                                    }

                                }
                            }
                        }
                    }

                    class Button {
                        /**
                         * 【按钮文本】 按钮文本
                         */
                        @JsonProperty("text")
                        private String text;
                        /**
                         * 【动作】 动作
                         */
                        @JsonProperty("action")
                        private Action action;
                        /**
                         * 【失效配置】 失效配置
                         */
                        @JsonProperty("invalid_info")
                        private InvalidInfo invalidInfo;

                        public String getText() {
                            return text;
                        }

                        public void setText(String text) {
                            this.text = text;
                        }

                        public Action getAction() {
                            return action;
                        }

                        public void setAction(Action action) {
                            this.action = action;
                        }

                        public InvalidInfo getInvalidInfo() {
                            return invalidInfo;
                        }

                        public void setInvalidInfo(InvalidInfo invalidInfo) {
                            this.invalidInfo = invalidInfo;
                        }


                        class Action {
                            /**
                             * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                             * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                             */
                            @JsonProperty("action_type")
                            private String actionType;
                            /**
                             * 跳转链接
                             */
                            @JsonProperty("jump_url")
                            private String jumpUrl;
                            /**
                             * 跳转的小程序
                             */
                            @JsonProperty("mini_program_jump_info")
                            private MiniProgramJumpInfo miniProgramJumpInfo;
                            /**
                             * 回复消息内容
                             */
                            @JsonProperty("message_info")
                            private MessageInfo messageInfo;
                            /**
                             * 动作id
                             */
                            @JsonProperty("action_id")
                            private String actionId;

                            public String getActionType() {
                                return actionType;
                            }

                            public void setActionType(String actionType) {
                                this.actionType = actionType;
                            }

                            public String getJumpUrl() {
                                return jumpUrl;
                            }

                            public void setJumpUrl(String jumpUrl) {
                                this.jumpUrl = jumpUrl;
                            }

                            public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                return miniProgramJumpInfo;
                            }

                            public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                this.miniProgramJumpInfo = miniProgramJumpInfo;
                            }

                            public MessageInfo getMessageInfo() {
                                return messageInfo;
                            }

                            public void setMessageInfo(MessageInfo messageInfo) {
                                this.messageInfo = messageInfo;
                            }

                            public String getActionId() {
                                return actionId;
                            }

                            public void setActionId(String actionId) {
                                this.actionId = actionId;
                            }


                            class MiniProgramJumpInfo {
                                /**
                                 * 小程序appid
                                 */
                                @JsonProperty("appid")
                                private String appid;
                                /**
                                 * 小程序path
                                 */
                                @JsonProperty("path")
                                private String path;

                                public String getAppid() {
                                    return appid;
                                }

                                public void setAppid(String appid) {
                                    this.appid = appid;
                                }

                                public String getPath() {
                                    return path;
                                }

                                public void setPath(String path) {
                                    this.path = path;
                                }

                            }

                            class MessageInfo {
                                /**
                                 * 回复的消息内容
                                 */
                                @JsonProperty("content")
                                private String content;
                                /**
                                 * 自定义透传字段
                                 */
                                @JsonProperty("custom_data")
                                private String customData;

                                public String getContent() {
                                    return content;
                                }

                                public void setContent(String content) {
                                    this.content = content;
                                }

                                public String getCustomData() {
                                    return customData;
                                }

                                public void setCustomData(String customData) {
                                    this.customData = customData;
                                }

                            }
                        }

                        class InvalidInfo {
                            /**
                             * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time
                             * 元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                             */
                            @JsonProperty("expired_time")
                            private String expiredTime;
                            /**
                             * 是否可以多次点击
                             */
                            @JsonProperty("multi_clickable")
                            private Boolean multiClickable;

                            public String getExpiredTime() {
                                return expiredTime;
                            }

                            public void setExpiredTime(String expiredTime) {
                                this.expiredTime = expiredTime;
                            }

                            public Boolean getMultiClickable() {
                                return multiClickable;
                            }

                            public void setMultiClickable(Boolean multiClickable) {
                                this.multiClickable = multiClickable;
                            }

                        }
                    }

                    class ButtonGroup {
                        /**
                         * 【按钮组】 按钮组
                         */
                        @JsonProperty("buttons")
                        private List<Buttons> buttons;
                        /**
                         * 【按钮布局方式】 按钮布局方式，默认 LAYOUT_HORIZONTAL 可选取值 LAYOUT_UNKNOWN: LAYOUT_HORIZONTAL: 水平排列
                         * LAYOUT_VERTICAL: 垂直排列
                         */
                        @JsonProperty("button_layout")
                        private String buttonLayout;
                        /**
                         * 【失效配置】 失效配置
                         */
                        @JsonProperty("invalid_info")
                        private InvalidInfo invalidInfo;

                        public List<Buttons> getButtons() {
                            return buttons;
                        }

                        public void setButtons(List<Buttons> buttons) {
                            this.buttons = buttons;
                        }

                        public String getButtonLayout() {
                            return buttonLayout;
                        }

                        public void setButtonLayout(String buttonLayout) {
                            this.buttonLayout = buttonLayout;
                        }

                        public InvalidInfo getInvalidInfo() {
                            return invalidInfo;
                        }

                        public void setInvalidInfo(InvalidInfo invalidInfo) {
                            this.invalidInfo = invalidInfo;
                        }


                        class Buttons {
                            /**
                             * 【按钮文本】 按钮文本
                             */
                            @JsonProperty("text")
                            private String text;
                            /**
                             * 【动作】 动作
                             */
                            @JsonProperty("action")
                            private Action action;

                            public String getText() {
                                return text;
                            }

                            public void setText(String text) {
                                this.text = text;
                            }

                            public Action getAction() {
                                return action;
                            }

                            public void setAction(Action action) {
                                this.action = action;
                            }


                            class Action {
                                /**
                                 * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                                 * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                                 */
                                @JsonProperty("action_type")
                                private String actionType;
                                /**
                                 * 跳转链接
                                 */
                                @JsonProperty("jump_url")
                                private String jumpUrl;
                                /**
                                 * 跳转的小程序
                                 */
                                @JsonProperty("mini_program_jump_info")
                                private MiniProgramJumpInfo miniProgramJumpInfo;
                                /**
                                 * 回复消息内容
                                 */
                                @JsonProperty("message_info")
                                private MessageInfo messageInfo;
                                /**
                                 * 动作id
                                 */
                                @JsonProperty("action_id")
                                private String actionId;

                                public String getActionType() {
                                    return actionType;
                                }

                                public void setActionType(String actionType) {
                                    this.actionType = actionType;
                                }

                                public String getJumpUrl() {
                                    return jumpUrl;
                                }

                                public void setJumpUrl(String jumpUrl) {
                                    this.jumpUrl = jumpUrl;
                                }

                                public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                    return miniProgramJumpInfo;
                                }

                                public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                    this.miniProgramJumpInfo = miniProgramJumpInfo;
                                }

                                public MessageInfo getMessageInfo() {
                                    return messageInfo;
                                }

                                public void setMessageInfo(MessageInfo messageInfo) {
                                    this.messageInfo = messageInfo;
                                }

                                public String getActionId() {
                                    return actionId;
                                }

                                public void setActionId(String actionId) {
                                    this.actionId = actionId;
                                }


                                class MiniProgramJumpInfo {
                                    /**
                                     * 小程序appid
                                     */
                                    @JsonProperty("appid")
                                    private String appid;
                                    /**
                                     * 小程序path
                                     */
                                    @JsonProperty("path")
                                    private String path;

                                    public String getAppid() {
                                        return appid;
                                    }

                                    public void setAppid(String appid) {
                                        this.appid = appid;
                                    }

                                    public String getPath() {
                                        return path;
                                    }

                                    public void setPath(String path) {
                                        this.path = path;
                                    }

                                }

                                class MessageInfo {
                                    /**
                                     * 回复的消息内容
                                     */
                                    @JsonProperty("content")
                                    private String content;
                                    /**
                                     * 自定义透传字段
                                     */
                                    @JsonProperty("custom_data")
                                    private String customData;

                                    public String getContent() {
                                        return content;
                                    }

                                    public void setContent(String content) {
                                        this.content = content;
                                    }

                                    public String getCustomData() {
                                        return customData;
                                    }

                                    public void setCustomData(String customData) {
                                        this.customData = customData;
                                    }

                                }
                            }
                        }

                        class InvalidInfo {
                            /**
                             * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time
                             * 元素的开头，HH:mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                             */
                            @JsonProperty("expired_time")
                            private String expiredTime;
                            /**
                             * 是否可以多次点击
                             */
                            @JsonProperty("multi_clickable")
                            private Boolean multiClickable;

                            public String getExpiredTime() {
                                return expiredTime;
                            }

                            public void setExpiredTime(String expiredTime) {
                                this.expiredTime = expiredTime;
                            }

                            public Boolean getMultiClickable() {
                                return multiClickable;
                            }

                            public void setMultiClickable(Boolean multiClickable) {
                                this.multiClickable = multiClickable;
                            }

                        }
                    }
                }
            }

            class ClickMessage {
                /**
                 * 【回复的消息内容】
                 */
                @JsonProperty("message_content")
                private String messageContent;
                /**
                 * 【自定义透传数据】 动作id
                 */
                @JsonProperty("action_id")
                private String actionId;
                /**
                 * 【被点击的操作流水号】 唯一标识本次点击事件所关联的操作或消息的流水号，用于事件追踪和溯源
                 */
                @JsonProperty("clicked_log_id")
                private String clickedLogId;

                public String getMessageContent() {
                    return messageContent;
                }

                public void setMessageContent(String messageContent) {
                    this.messageContent = messageContent;
                }

                public String getActionId() {
                    return actionId;
                }

                public void setActionId(String actionId) {
                    this.actionId = actionId;
                }

                public String getClickedLogId() {
                    return clickedLogId;
                }

                public void setClickedLogId(String clickedLogId) {
                    this.clickedLogId = clickedLogId;
                }

            }
        }
    }

    class UpdateRefundApprovalReq {
        /**
         * 【审批动作】 同意 或 拒绝 可选取值 REJECT: 拒绝退款 APPROVE: 同意退款
         */
        @JsonProperty("action")
        private String action;
        /**
         * 【预计发起退款时间】 在同意退款时返回，预计将在多少个工作日内能发起退款, 0代表当天
         */
        @JsonProperty("launch_refund_day")
        private Long launchRefundDay;
        /**
         * 【拒绝退款原因】 在拒绝退款时返回拒绝退款的原因
         */
        @JsonProperty("reject_reason")
        private String rejectReason;
        /**
         * 【拒绝退款的举证图片列表】 在拒绝退款时，如果有拒绝的图片举证，可以提供 最多上传4张图片, 传入调用“商户上传反馈图片”接口返回的media_id，最多上传4张图片凭证
         */
        @JsonProperty("reject_media_list")
        private List<String> rejectMediaList;
        /**
         * 【备注】 任何需要向微信支付客服反馈的信息
         */
        @JsonProperty("remark")
        private String remark;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public Long getLaunchRefundDay() {
            return launchRefundDay;
        }

        public void setLaunchRefundDay(Long launchRefundDay) {
            this.launchRefundDay = launchRefundDay;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }

        public List<String> getRejectMediaList() {
            return rejectMediaList;
        }

        public void setRejectMediaList(List<String> rejectMediaList) {
            this.rejectMediaList = rejectMediaList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

    }

    class ReplyComplaintReq {
        /**
         * 【被诉商户号】 投诉单对应的被诉商户号
         */
        @JsonProperty("complainted_mchid")
        private String complaintedMchid;
        /**
         * 【回复内容】 具体的投诉处理方案，限制500个字符以内。
         */
        @JsonProperty("response_content")
        private String responseContent;
        /**
         * 【回复图片】 传入调用“商户上传反馈图片”接口返回的media_id，最多上传4张图片凭证
         */
        @JsonProperty("response_images")
        private List<String> responseImages;
        /**
         * 【跳转链接】 商户可在回复中附加跳转链接，引导用户跳转至商户客诉处理页面，链接需满足HTTPS格式。注：配置文字链属于灰度功能，若有需要请联系对接的行业运营进行咨询。
         */
        @JsonProperty("jump_url")
        private String jumpUrl;
        /**
         * 【跳转链接文案】 实际展示给用户的文案，附在回复内容之后。用户点击文案，即可进行跳转。 注：若传入跳转链接，则跳转链接文案为必传项，二者缺一不可。
         */
        @JsonProperty("jump_url_text")
        private String jumpUrlText;
        /**
         * 【跳转小程序信息】 商户可在回复中附加小程序信息，引导用户跳转至商户客诉处理小程序。注：配置小程序属于灰度功能，若有需要请联系对接的行业运营进行咨询。
         */
        @JsonProperty("mini_program_jump_info")
        private MiniProgramJumpInfo miniProgramJumpInfo;

        public String getComplaintedMchid() {
            return complaintedMchid;
        }

        public void setComplaintedMchid(String complaintedMchid) {
            this.complaintedMchid = complaintedMchid;
        }

        public String getResponseContent() {
            return responseContent;
        }

        public void setResponseContent(String responseContent) {
            this.responseContent = responseContent;
        }

        public List<String> getResponseImages() {
            return responseImages;
        }

        public void setResponseImages(List<String> responseImages) {
            this.responseImages = responseImages;
        }

        public String getJumpUrl() {
            return jumpUrl;
        }

        public void setJumpUrl(String jumpUrl) {
            this.jumpUrl = jumpUrl;
        }

        public String getJumpUrlText() {
            return jumpUrlText;
        }

        public void setJumpUrlText(String jumpUrlText) {
            this.jumpUrlText = jumpUrlText;
        }

        public MiniProgramJumpInfo getMiniProgramJumpInfo() {
            return miniProgramJumpInfo;
        }

        public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
            this.miniProgramJumpInfo = miniProgramJumpInfo;
        }


        class MiniProgramJumpInfo {
            /**
             * 【跳转小程序APPID】 商户可在回复中附加小程序页面路径，引导用户跳转至商户服务工具页面。该字段为小程序APPID。
             */
            @JsonProperty("appid")
            private String appid;
            /**
             * 【跳转小程序页面PATH】 商户可在回复中附加小程序页面路径，引导用户跳转至商户服务工具页面。该字段为小程序路径。
             */
            @JsonProperty("path")
            private String path;
            /**
             * 【跳转小程序页面名称】 商户可在回复中附加小程序页面路径，引导用户跳转至商户服务工具页面。该字段为商户可自定义的页面名称。
             */
            @JsonProperty("text")
            private String text;

            public String getAppid() {
                return appid;
            }

            public void setAppid(String appid) {
                this.appid = appid;
            }

            public String getPath() {
                return path;
            }

            public void setPath(String path) {
                this.path = path;
            }

            public String getText() {
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }

        }
    }

    class UpdateComplaintCallbackReq {
        /**
         * 【通知地址】 通知地址，仅支持HTTPS
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

    }

    class UpdateComplaintCallbackResp {
        /**
         * 【商户号】 返回创建回调地址的商户号，由微信支付生成并下发。
         */
        @JsonProperty("mchid")
        private String mchid;
        /**
         * 【通知地址】 更新成功的通知地址，仅支持HTTPS。
         */
        @JsonProperty("url")
        private String url;

        public String getMchid() {
            return mchid;
        }

        public void setMchid(String mchid) {
            this.mchid = mchid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

    }

    class CompleteComplaintReq {
        /**
         * 【被诉商户号】 投诉单对应的被诉商户号
         */
        @JsonProperty("complainted_mchid")
        private String complaintedMchid;

        public String getComplaintedMchid() {
            return complaintedMchid;
        }

        public void setComplaintedMchid(String complaintedMchid) {
            this.complaintedMchid = complaintedMchid;
        }

    }

    class UploadComplaintImageResp {
        /**
         * 【媒体文件标识Id】 微信返回的媒体文件标识Id，用于提交交易投诉反馈时填写
         */
        @JsonProperty("media_id")
        private String mediaId;

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

    }

    class ReplyComplaintImmediateReq {
        /**
         * 【被诉商户号】 投诉单对应的被诉商户号
         */
        @JsonProperty("complainted_mchid")
        private String complaintedMchid;
        /**
         * 【消息内容】 使用新版消息格式的消息内容，支持文本、图片、链接、推荐问题、按钮和按钮组等多种消息类型。商户可通过组合不同的消息块来构建丰富的回复内容
         */
        @JsonProperty("message")
        private Message message;
        /**
         * 【幂等ID】 幂等性控制ID，用于保证同一请求的重复提交不会产生重复操作。建议使用UUID或时间戳+随机字符串的组合，确保唯一性。相同idempotent_id的请求只会被处理一次
         */
        @JsonProperty("idempotent_id")
        private String idempotentId;

        public String getComplaintedMchid() {
            return complaintedMchid;
        }

        public void setComplaintedMchid(String complaintedMchid) {
            this.complaintedMchid = complaintedMchid;
        }

        public Message getMessage() {
            return message;
        }

        public void setMessage(Message message) {
            this.message = message;
        }

        public String getIdempotentId() {
            return idempotentId;
        }

        public void setIdempotentId(String idempotentId) {
            this.idempotentId = idempotentId;
        }


        class Message {
            /**
             * 【消息内容】 消息内容块列表，支持文本、图片、链接、推荐FAQ、按钮和按钮组等多种类型的消息块
             */
            @JsonProperty("blocks")
            private List<Blocks> blocks;
            /**
             * 【发送者身份类别】 发送者身份类别，标识消息是由人工还是机器发送 可选取值 UNKNOWN: 未知 MANUAL: 人工 MACHINE: 机器
             */
            @JsonProperty("sender_identity")
            private String senderIdentity;
            /**
             * 【自定义透传信息】 商户自定义的透传数据，用于传递业务相关信息
             */
            @JsonProperty("custom_data")
            private String customData;

            public List<Blocks> getBlocks() {
                return blocks;
            }

            public void setBlocks(List<Blocks> blocks) {
                this.blocks = blocks;
            }

            public String getSenderIdentity() {
                return senderIdentity;
            }

            public void setSenderIdentity(String senderIdentity) {
                this.senderIdentity = senderIdentity;
            }

            public String getCustomData() {
                return customData;
            }

            public void setCustomData(String customData) {
                this.customData = customData;
            }


            class Blocks {
                /**
                 * 【消息块类型】 消息块类型，用于标识当前消息块的内容类型 可选取值 TEXT: 文本 IMAGE: 图片 LINK: 链接 FAQ_LIST: FAQ列表 BUTTON: 按钮
                 * BUTTON_GROUP: 按钮组
                 */
                @JsonProperty("type")
                private String type;
                /**
                 * 【文本】 文本消息块，当type为TEXT时使用
                 */
                @JsonProperty("text")
                private Text text;
                /**
                 * 【图片】 图片消息块，当type为IMAGE时使用
                 */
                @JsonProperty("image")
                private Image image;
                /**
                 * 【链接】 链接消息块，当type为LINK时使用
                 */
                @JsonProperty("link")
                private Link link;
                /**
                 * 【FAQ列表】 FAQ列表，当type为FAQ_LIST时使用
                 */
                @JsonProperty("faq_list")
                private FaqList faqList;
                /**
                 * 【按钮】 按钮消息块，当type为BUTTON时使用
                 */
                @JsonProperty("button")
                private Button button;
                /**
                 * 【按钮组】 按钮组消息块，当type为BUTTON_GROUP时使用
                 */
                @JsonProperty("button_group")
                private ButtonGroup buttonGroup;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public Text getText() {
                    return text;
                }

                public void setText(Text text) {
                    this.text = text;
                }

                public Image getImage() {
                    return image;
                }

                public void setImage(Image image) {
                    this.image = image;
                }

                public Link getLink() {
                    return link;
                }

                public void setLink(Link link) {
                    this.link = link;
                }

                public FaqList getFaqList() {
                    return faqList;
                }

                public void setFaqList(FaqList faqList) {
                    this.faqList = faqList;
                }

                public Button getButton() {
                    return button;
                }

                public void setButton(Button button) {
                    this.button = button;
                }

                public ButtonGroup getButtonGroup() {
                    return buttonGroup;
                }

                public void setButtonGroup(ButtonGroup buttonGroup) {
                    this.buttonGroup = buttonGroup;
                }


                class Text {
                    /**
                     * 【文字内容】 文字内容
                     */
                    @JsonProperty("text")
                    private String text;
                    /**
                     * 【文本颜色】 文本颜色 可选取值 DEFAULT: 默认文本内容颜色 SECONDARY: 次要文本内容颜色
                     */
                    @JsonProperty("color")
                    private String color;
                    /**
                     * 【是否粗体】 是否粗体
                     */
                    @JsonProperty("is_bold")
                    private Boolean isBold;

                    public String getText() {
                        return text;
                    }

                    public void setText(String text) {
                        this.text = text;
                    }

                    public String getColor() {
                        return color;
                    }

                    public void setColor(String color) {
                        this.color = color;
                    }

                    public Boolean getIsBold() {
                        return isBold;
                    }

                    public void setIsBold(Boolean isBold) {
                        this.isBold = isBold;
                    }

                }

                class Image {
                    /**
                     * 【媒体ID】 媒体ID
                     */
                    @JsonProperty("media_id")
                    private String mediaId;
                    /**
                     * 【图片样式类型】 图片样式类型 可选取值 IMAGE_STYLE_TYPE_NARROW: 窄图 IMAGE_STYLE_TYPE_WIDE: 宽图
                     */
                    @JsonProperty("image_style_type")
                    private String imageStyleType;

                    public String getMediaId() {
                        return mediaId;
                    }

                    public void setMediaId(String mediaId) {
                        this.mediaId = mediaId;
                    }

                    public String getImageStyleType() {
                        return imageStyleType;
                    }

                    public void setImageStyleType(String imageStyleType) {
                        this.imageStyleType = imageStyleType;
                    }

                }

                class Link {
                    /**
                     * 【链接文案】 链接文案
                     */
                    @JsonProperty("text")
                    private String text;
                    /**
                     * 【动作】 动作
                     */
                    @JsonProperty("action")
                    private Action action;
                    /**
                     * 【失效配置】 失效配置
                     */
                    @JsonProperty("invalid_info")
                    private InvalidInfo invalidInfo;

                    public String getText() {
                        return text;
                    }

                    public void setText(String text) {
                        this.text = text;
                    }

                    public Action getAction() {
                        return action;
                    }

                    public void setAction(Action action) {
                        this.action = action;
                    }

                    public InvalidInfo getInvalidInfo() {
                        return invalidInfo;
                    }

                    public void setInvalidInfo(InvalidInfo invalidInfo) {
                        this.invalidInfo = invalidInfo;
                    }


                    class Action {
                        /**
                         * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                         * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                         */
                        @JsonProperty("action_type")
                        private String actionType;
                        /**
                         * 跳转链接
                         */
                        @JsonProperty("jump_url")
                        private String jumpUrl;
                        /**
                         * 跳转的小程序
                         */
                        @JsonProperty("mini_program_jump_info")
                        private MiniProgramJumpInfo miniProgramJumpInfo;
                        /**
                         * 回复消息内容
                         */
                        @JsonProperty("message_info")
                        private MessageInfo messageInfo;
                        /**
                         * 动作id
                         */
                        @JsonProperty("action_id")
                        private String actionId;

                        public String getActionType() {
                            return actionType;
                        }

                        public void setActionType(String actionType) {
                            this.actionType = actionType;
                        }

                        public String getJumpUrl() {
                            return jumpUrl;
                        }

                        public void setJumpUrl(String jumpUrl) {
                            this.jumpUrl = jumpUrl;
                        }

                        public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                            return miniProgramJumpInfo;
                        }

                        public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                            this.miniProgramJumpInfo = miniProgramJumpInfo;
                        }

                        public MessageInfo getMessageInfo() {
                            return messageInfo;
                        }

                        public void setMessageInfo(MessageInfo messageInfo) {
                            this.messageInfo = messageInfo;
                        }

                        public String getActionId() {
                            return actionId;
                        }

                        public void setActionId(String actionId) {
                            this.actionId = actionId;
                        }


                        class MiniProgramJumpInfo {
                            /**
                             * 小程序appid
                             */
                            @JsonProperty("appid")
                            private String appid;
                            /**
                             * 小程序path
                             */
                            @JsonProperty("path")
                            private String path;

                            public String getAppid() {
                                return appid;
                            }

                            public void setAppid(String appid) {
                                this.appid = appid;
                            }

                            public String getPath() {
                                return path;
                            }

                            public void setPath(String path) {
                                this.path = path;
                            }

                        }

                        class MessageInfo {
                            /**
                             * 回复的消息内容
                             */
                            @JsonProperty("content")
                            private String content;
                            /**
                             * 自定义透传字段
                             */
                            @JsonProperty("custom_data")
                            private String customData;

                            public String getContent() {
                                return content;
                            }

                            public void setContent(String content) {
                                this.content = content;
                            }

                            public String getCustomData() {
                                return customData;
                            }

                            public void setCustomData(String customData) {
                                this.customData = customData;
                            }

                        }
                    }

                    class InvalidInfo {
                        /**
                         * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
                         * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                         */
                        @JsonProperty("expired_time")
                        private String expiredTime;
                        /**
                         * 是否可以多次点击
                         */
                        @JsonProperty("multi_clickable")
                        private Boolean multiClickable;

                        public String getExpiredTime() {
                            return expiredTime;
                        }

                        public void setExpiredTime(String expiredTime) {
                            this.expiredTime = expiredTime;
                        }

                        public Boolean getMultiClickable() {
                            return multiClickable;
                        }

                        public void setMultiClickable(Boolean multiClickable) {
                            this.multiClickable = multiClickable;
                        }

                    }
                }

                class FaqList {
                    /**
                     * 【FAQ列表】 FAQ列表
                     */
                    @JsonProperty("faqs")
                    private List<Faqs> faqs;

                    public List<Faqs> getFaqs() {
                        return faqs;
                    }

                    public void setFaqs(List<Faqs> faqs) {
                        this.faqs = faqs;
                    }


                    class Faqs {
                        /**
                         * 【faq的id】 faq的id
                         */
                        @JsonProperty("faq_id")
                        private String faqId;
                        /**
                         * 【faq内容】 faq内容
                         */
                        @JsonProperty("faq_title")
                        private String faqTitle;
                        /**
                         * 【动作】 动作
                         */
                        @JsonProperty("action")
                        private Action action;

                        public String getFaqId() {
                            return faqId;
                        }

                        public void setFaqId(String faqId) {
                            this.faqId = faqId;
                        }

                        public String getFaqTitle() {
                            return faqTitle;
                        }

                        public void setFaqTitle(String faqTitle) {
                            this.faqTitle = faqTitle;
                        }

                        public Action getAction() {
                            return action;
                        }

                        public void setAction(Action action) {
                            this.action = action;
                        }


                        class Action {
                            /**
                             * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                             * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                             */
                            @JsonProperty("action_type")
                            private String actionType;
                            /**
                             * 跳转链接
                             */
                            @JsonProperty("jump_url")
                            private String jumpUrl;
                            /**
                             * 跳转的小程序
                             */
                            @JsonProperty("mini_program_jump_info")
                            private MiniProgramJumpInfo miniProgramJumpInfo;
                            /**
                             * 回复消息内容
                             */
                            @JsonProperty("message_info")
                            private MessageInfo messageInfo;
                            /**
                             * 动作id
                             */
                            @JsonProperty("action_id")
                            private String actionId;

                            public String getActionType() {
                                return actionType;
                            }

                            public void setActionType(String actionType) {
                                this.actionType = actionType;
                            }

                            public String getJumpUrl() {
                                return jumpUrl;
                            }

                            public void setJumpUrl(String jumpUrl) {
                                this.jumpUrl = jumpUrl;
                            }

                            public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                return miniProgramJumpInfo;
                            }

                            public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                this.miniProgramJumpInfo = miniProgramJumpInfo;
                            }

                            public MessageInfo getMessageInfo() {
                                return messageInfo;
                            }

                            public void setMessageInfo(MessageInfo messageInfo) {
                                this.messageInfo = messageInfo;
                            }

                            public String getActionId() {
                                return actionId;
                            }

                            public void setActionId(String actionId) {
                                this.actionId = actionId;
                            }


                            class MiniProgramJumpInfo {
                                /**
                                 * 小程序appid
                                 */
                                @JsonProperty("appid")
                                private String appid;
                                /**
                                 * 小程序path
                                 */
                                @JsonProperty("path")
                                private String path;

                                public String getAppid() {
                                    return appid;
                                }

                                public void setAppid(String appid) {
                                    this.appid = appid;
                                }

                                public String getPath() {
                                    return path;
                                }

                                public void setPath(String path) {
                                    this.path = path;
                                }

                            }

                            class MessageInfo {
                                /**
                                 * 回复的消息内容
                                 */
                                @JsonProperty("content")
                                private String content;
                                /**
                                 * 自定义透传字段
                                 */
                                @JsonProperty("custom_data")
                                private String customData;

                                public String getContent() {
                                    return content;
                                }

                                public void setContent(String content) {
                                    this.content = content;
                                }

                                public String getCustomData() {
                                    return customData;
                                }

                                public void setCustomData(String customData) {
                                    this.customData = customData;
                                }

                            }
                        }
                    }
                }

                class Button {
                    /**
                     * 【按钮文本】 按钮文本
                     */
                    @JsonProperty("text")
                    private String text;
                    /**
                     * 【动作】 动作
                     */
                    @JsonProperty("action")
                    private Action action;
                    /**
                     * 【失效配置】 失效配置
                     */
                    @JsonProperty("invalid_info")
                    private InvalidInfo invalidInfo;

                    public String getText() {
                        return text;
                    }

                    public void setText(String text) {
                        this.text = text;
                    }

                    public Action getAction() {
                        return action;
                    }

                    public void setAction(Action action) {
                        this.action = action;
                    }

                    public InvalidInfo getInvalidInfo() {
                        return invalidInfo;
                    }

                    public void setInvalidInfo(InvalidInfo invalidInfo) {
                        this.invalidInfo = invalidInfo;
                    }


                    class Action {
                        /**
                         * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                         * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                         */
                        @JsonProperty("action_type")
                        private String actionType;
                        /**
                         * 跳转链接
                         */
                        @JsonProperty("jump_url")
                        private String jumpUrl;
                        /**
                         * 跳转的小程序
                         */
                        @JsonProperty("mini_program_jump_info")
                        private MiniProgramJumpInfo miniProgramJumpInfo;
                        /**
                         * 回复消息内容
                         */
                        @JsonProperty("message_info")
                        private MessageInfo messageInfo;
                        /**
                         * 动作id
                         */
                        @JsonProperty("action_id")
                        private String actionId;

                        public String getActionType() {
                            return actionType;
                        }

                        public void setActionType(String actionType) {
                            this.actionType = actionType;
                        }

                        public String getJumpUrl() {
                            return jumpUrl;
                        }

                        public void setJumpUrl(String jumpUrl) {
                            this.jumpUrl = jumpUrl;
                        }

                        public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                            return miniProgramJumpInfo;
                        }

                        public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                            this.miniProgramJumpInfo = miniProgramJumpInfo;
                        }

                        public MessageInfo getMessageInfo() {
                            return messageInfo;
                        }

                        public void setMessageInfo(MessageInfo messageInfo) {
                            this.messageInfo = messageInfo;
                        }

                        public String getActionId() {
                            return actionId;
                        }

                        public void setActionId(String actionId) {
                            this.actionId = actionId;
                        }


                        class MiniProgramJumpInfo {
                            /**
                             * 小程序appid
                             */
                            @JsonProperty("appid")
                            private String appid;
                            /**
                             * 小程序path
                             */
                            @JsonProperty("path")
                            private String path;

                            public String getAppid() {
                                return appid;
                            }

                            public void setAppid(String appid) {
                                this.appid = appid;
                            }

                            public String getPath() {
                                return path;
                            }

                            public void setPath(String path) {
                                this.path = path;
                            }

                        }

                        class MessageInfo {
                            /**
                             * 回复的消息内容
                             */
                            @JsonProperty("content")
                            private String content;
                            /**
                             * 自定义透传字段
                             */
                            @JsonProperty("custom_data")
                            private String customData;

                            public String getContent() {
                                return content;
                            }

                            public void setContent(String content) {
                                this.content = content;
                            }

                            public String getCustomData() {
                                return customData;
                            }

                            public void setCustomData(String customData) {
                                this.customData = customData;
                            }

                        }
                    }

                    class InvalidInfo {
                        /**
                         * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
                         * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                         */
                        @JsonProperty("expired_time")
                        private String expiredTime;
                        /**
                         * 是否可以多次点击
                         */
                        @JsonProperty("multi_clickable")
                        private Boolean multiClickable;

                        public String getExpiredTime() {
                            return expiredTime;
                        }

                        public void setExpiredTime(String expiredTime) {
                            this.expiredTime = expiredTime;
                        }

                        public Boolean getMultiClickable() {
                            return multiClickable;
                        }

                        public void setMultiClickable(Boolean multiClickable) {
                            this.multiClickable = multiClickable;
                        }

                    }
                }

                class ButtonGroup {
                    /**
                     * 【按钮组】 按钮组
                     */
                    @JsonProperty("buttons")
                    private List<Buttons> buttons;
                    /**
                     * 【按钮布局方式】 按钮布局方式，默认 LAYOUT_HORIZONTAL 可选取值 LAYOUT_UNKNOWN: LAYOUT_HORIZONTAL: 水平排列
                     * LAYOUT_VERTICAL: 垂直排列
                     */
                    @JsonProperty("button_layout")
                    private String buttonLayout;
                    /**
                     * 【失效配置】 失效配置
                     */
                    @JsonProperty("invalid_info")
                    private InvalidInfo invalidInfo;

                    public List<Buttons> getButtons() {
                        return buttons;
                    }

                    public void setButtons(List<Buttons> buttons) {
                        this.buttons = buttons;
                    }

                    public String getButtonLayout() {
                        return buttonLayout;
                    }

                    public void setButtonLayout(String buttonLayout) {
                        this.buttonLayout = buttonLayout;
                    }

                    public InvalidInfo getInvalidInfo() {
                        return invalidInfo;
                    }

                    public void setInvalidInfo(InvalidInfo invalidInfo) {
                        this.invalidInfo = invalidInfo;
                    }


                    class Buttons {
                        /**
                         * 【按钮文本】 按钮文本
                         */
                        @JsonProperty("text")
                        private String text;
                        /**
                         * 【动作】 动作
                         */
                        @JsonProperty("action")
                        private Action action;

                        public String getText() {
                            return text;
                        }

                        public void setText(String text) {
                            this.text = text;
                        }

                        public Action getAction() {
                            return action;
                        }

                        public void setAction(Action action) {
                            this.action = action;
                        }


                        class Action {
                            /**
                             * ActionType 动作类型 可选取值 ACTION_TYPE_SEND_MESSAGE: 回复消息，用户点击后会发送消息，此时message_info必填
                             * ACTION_TYPE_JUMP_URL: 链接，用户点击后跳转链接，此时jump_url必填 ACTION_TYPE_JUMP_MINI_PROGRAM: 小…
                             */
                            @JsonProperty("action_type")
                            private String actionType;
                            /**
                             * 跳转链接
                             */
                            @JsonProperty("jump_url")
                            private String jumpUrl;
                            /**
                             * 跳转的小程序
                             */
                            @JsonProperty("mini_program_jump_info")
                            private MiniProgramJumpInfo miniProgramJumpInfo;
                            /**
                             * 回复消息内容
                             */
                            @JsonProperty("message_info")
                            private MessageInfo messageInfo;
                            /**
                             * 动作id
                             */
                            @JsonProperty("action_id")
                            private String actionId;

                            public String getActionType() {
                                return actionType;
                            }

                            public void setActionType(String actionType) {
                                this.actionType = actionType;
                            }

                            public String getJumpUrl() {
                                return jumpUrl;
                            }

                            public void setJumpUrl(String jumpUrl) {
                                this.jumpUrl = jumpUrl;
                            }

                            public MiniProgramJumpInfo getMiniProgramJumpInfo() {
                                return miniProgramJumpInfo;
                            }

                            public void setMiniProgramJumpInfo(MiniProgramJumpInfo miniProgramJumpInfo) {
                                this.miniProgramJumpInfo = miniProgramJumpInfo;
                            }

                            public MessageInfo getMessageInfo() {
                                return messageInfo;
                            }

                            public void setMessageInfo(MessageInfo messageInfo) {
                                this.messageInfo = messageInfo;
                            }

                            public String getActionId() {
                                return actionId;
                            }

                            public void setActionId(String actionId) {
                                this.actionId = actionId;
                            }


                            class MiniProgramJumpInfo {
                                /**
                                 * 小程序appid
                                 */
                                @JsonProperty("appid")
                                private String appid;
                                /**
                                 * 小程序path
                                 */
                                @JsonProperty("path")
                                private String path;

                                public String getAppid() {
                                    return appid;
                                }

                                public void setAppid(String appid) {
                                    this.appid = appid;
                                }

                                public String getPath() {
                                    return path;
                                }

                                public void setPath(String path) {
                                    this.path = path;
                                }

                            }

                            class MessageInfo {
                                /**
                                 * 回复的消息内容
                                 */
                                @JsonProperty("content")
                                private String content;
                                /**
                                 * 自定义透传字段
                                 */
                                @JsonProperty("custom_data")
                                private String customData;

                                public String getContent() {
                                    return content;
                                }

                                public void setContent(String content) {
                                    this.content = content;
                                }

                                public String getCustomData() {
                                    return customData;
                                }

                                public void setCustomData(String customData) {
                                    this.customData = customData;
                                }

                            }
                        }
                    }

                    class InvalidInfo {
                        /**
                         * 过期时间，遵循rfc3339标准格式，格式为yyyy-MM-DDTHH:mm:ss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH
                        * :mm:ss表示时分秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北京时间）。例如：2015-05-20T…
                         */
                        @JsonProperty("expired_time")
                        private String expiredTime;
                        /**
                         * 是否可以多次点击
                         */
                        @JsonProperty("multi_clickable")
                        private Boolean multiClickable;

                        public String getExpiredTime() {
                            return expiredTime;
                        }

                        public void setExpiredTime(String expiredTime) {
                            this.expiredTime = expiredTime;
                        }

                        public Boolean getMultiClickable() {
                            return multiClickable;
                        }

                        public void setMultiClickable(Boolean multiClickable) {
                            this.multiClickable = multiClickable;
                        }

                    }
                }
            }
        }
    }

    class ReplyComplaintImmediateResp {
        /**
         * 【操作流水号】 本次回复操作的操作流水号，可用于查询该操作的详细信息。该流水号与查询投诉单协商历史接口返回的log_id对应，可用于追踪和去重
         */
        @JsonProperty("log_id")
        private String logId;

        public String getLogId() {
            return logId;
        }

        public void setLogId(String logId) {
            this.logId = logId;
        }

    }
}
