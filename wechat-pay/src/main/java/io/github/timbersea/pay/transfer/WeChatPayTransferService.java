package io.github.timbersea.pay.transfer;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 商家转账
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayTransferService {

    /**
     * 商家转账用户确认模式下，商户可通过此接口申请创建转账单 - 接口返回的HTTP状态码及错误码，仅代表本次请求的结果。当HTTP状态码是200时，可通过返回参数中的“单据状态”字段来判断当前转账单据状态。 -
     * 接口返回的HTTP状态码为200，且状态为WAIT_USER_CONFIRM时，可认为创建转账单成功，可引导用户确认收款。其余状态请参考商家转账开发指引…
     */
    @POST("/v3/fund-app/mch-transfer/transfer-bills")
    CreateTransferResp createTransfer(@Body CreateTransferReq req);

    /**
     * 商户通过转账接口发起付款后，在用户确认收款之前可以通过该接口撤销付款。该接口返回成功仅表示撤销请求已受理，系统会异步处理退款等操作，以最终查询单据返回状态为准。
     */
    @POST("/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/{out_bill_no}/cancel")
    CancelTransferResp cancelTransfer(@Path("out_bill_no") String outBillNo);

    /**
     * 根据商户单号查询转账单的详细信息。 注意 - API只支持查询最近30天内的转账单。超过30天的单据可通过申请资金账单获取详情，可通过资金账单详细说明了解文件详细内容。 - 转账单中涉及金额的字段单位为“分”。 -
     * 如果遇到新的错误码，请务必不要换单重试，当查询原订单结果明确为失败时，再更换商户订单号进行重试。否则会有重复转账的资金风险。 - 错误码描述字段…
     */
    @GET("/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/{out_bill_no}")
    QueryTransferByOutBillNoResp queryTransferByOutBillNo(@Path("out_bill_no") String outBillNo);

    /**
     * 根据微信转账单号查询转账单的详细信息。 注意 - API只支持查询最近30天内的转账单。超过30天的单据可通过申请资金账单获取详情，可通过资金账单详细说明了解文件详细内容。 - 转账单中涉及金额的字段单位为“分”。 -
     * 如果遇到新的错误码，请务必不要换单重试，当查询原订单结果明确为失败时，再更换商户订单号进行重试。否则会有重复转账的资金风险。 - 错误码描述…
     */
    @GET("/v3/fund-app/mch-transfer/transfer-bills/transfer-bill-no/{transfer_bill_no}")
    QueryTransferByTransferBillNoResp queryTransferByTransferBillNo(@Path("transfer_bill_no") String transferBillNo);

    /**
     * 商户可以通过该接口查看回单申请进度 | 回单状态 | 含义 | 建议处理方式 | | --- | --- | --- | | GENERATING | 表示电子回单正在生成中 |
     * 过段时间重试查询，建议查询时间间隔不低于2分钟 | | FINISHED | 回单已成功生成，会返回回单文件的下载地址和摘要信息 | 通过返回的下载地址下载回单文件数据并比较摘要值…
     */
    @GET("/v3/fund-app/mch-transfer/elecsign/out-bill-no/{out_bill_no}")
    QueryReceiptByOutBillNoResp queryReceiptByOutBillNo(@Path("out_bill_no") String outBillNo);

    /**
     * 商户可以通过该接口查看回单申请进度 | 回单状态 | 含义 | 建议处理方式 | | --- | --- | --- | | GENERATING | 表示电子回单正在生成中 |
     * 过段时间重试查询，建议查询时间间隔不低于2分钟 | | FINISHED | 回单已成功生成，会返回回单文件的下载地址和摘要信息 | 通过返回的下载地址下载回单文件数据并比较摘要值…
     */
    @GET("/v3/fund-app/mch-transfer/elecsign/transfer-bill-no/{transfer_bill_no}")
    QueryReceiptByTransferBillNoResp queryReceiptByTransferBillNo(@Path("transfer_bill_no") String transferBillNo);

    /**
     * 商家转账用户确认模式下，用户申请收款时，商户可通过此接口申请创建转账单。若传入免确认收款授权信息，在用户确认收款的过程中会同时引导用户进行免确认收款授权。 -
     * 接口返回的HTTP状态码及错误码，仅代表本次请求的结果，不能代表订单状态。 - 接口返回的HTTP状态码为200，且状态为WAIT_USER_CONFIRM时，可认为发起商家转账预下单成功，可引导用户…
     */
    @POST("/v3/fund-app/mch-transfer/transfer-bills/pre-transfer-with-authorization")
    TransferWithAuthorizationResp transferWithAuthorization(@Body TransferWithAuthorizationReq req);

    /**
     * 商户可以 指定微信转账单号通过该接口申请 商家转账用户确认模式转账单据 对应的电子回单。 微信支付会在校验满足回单申请条件后受理回单的申请，商户后续可以通过电子回单查询接口查询回单处理进度。
     * 申请回单前，请先确认是否满足回单申请的条件，不满足回单申请条件时，多次重试申请无意义： 1. 仅支持状态为SUCCESS的转账单据申请电子回单. 2. 仅支持传入了收款…
     */
    @POST("/v3/fund-app/mch-transfer/elecsign/transfer-bill-no")
    ApplyReceiptByTransferBillNoResp applyReceiptByTransferBillNo(@Body ApplyReceiptByTransferBillNoReq req);

    /**
     * 通过该接口，商户可以下载商家转账业务的电子回单。 - 下载电子回单后，需将实际电子回单的哈希值与从接口返回的哈希值进行比对，以确保数据的完整性。
     */
    @GET("/v3/transferdownload/signfile")
    Void downloadReceipt();

    /**
     * 商户调用该接口申请免确认收款授权，用户需在申请的有效期内完成授权，过期未完成需更换授权单号重新发起 - 授权申请的有效期为24小时 -
     * 用户未确认的授权记录仅保留30天，超期后原商户授权单号out_authorization_no可被再次使用，以重新发起申请 - 同一微信号在当前商户的转账场景下，处于待确认（WAIT_USER_CONFIRM） 和 已授权（…
     */
    @POST("/v3/fund-app/mch-transfer/user-confirm-authorization")
    CreateAuthorizationResp createAuthorization(@Body CreateAuthorizationReq req);

    /**
     * 商户可以 指定商户转账单号通过该接口申请 商家转账用户确认模式转账单据 对应的电子回单。 微信支付会在校验满足回单申请条件后受理回单的申请，商户后续可以通过电子回单查询接口查询回单处理进度。
     * 申请回单前，请先确认是否满足回单申请的条件，不满足回单申请条件时，多次重试申请无意义： 1. 仅支持状态为SUCCESS的转账单据申请电子回单. 2. 仅支持传入了收款…
     */
    @POST("/v3/fund-app/mch-transfer/elecsign/out-bill-no")
    ApplyReceiptByOutBillNoResp applyReceiptByOutBillNo(@Body ApplyReceiptByOutBillNoReq req);

    /**
     * 商户可调用该接口转账给免确认收款授权对应的用户。 - 接口返回的HTTP状态码及错误码，仅代表本次请求的结果，不能代表订单状态。 - 接口返回的HTTP状态码为200，且转账订单状态为已成功时，可认为转账成功。 -
     * 接口返回的HTTP状态码为200，但转账订单状态不为成功为非预期结果，请联系微信支付客服确认后再做后续处理。 - 接口返回的HTTP状态码不为2…
     */
    @POST("/v3/fund-app/mch-transfer/transfer-bills/transfer")
    TransferAfterAuthorizationResp transferAfterAuthorization(@Body TransferAfterAuthorizationReq req);

    /**
     * 根据商户单号查询用户免确认收款的授权结果。 一、通过发起免确认收款授权 获取授权的查询规则 - 对于用户超期未确认而关闭的授权记录，系统设有 30天​ 的数据保留期 -
     * 保留期内查询：接口会正常返回授权详情，其中授权状态为 CLOSED ，关闭原因为 USER_OVERDUE_UNCONFIRMED - 超期后查询：接口将返回 NOT_FOUND 错误 二、…
     */
    @GET("/v3/fund-app/mch-transfer/user-confirm-authorization/out-authorization-no/{out_authorization_no}")
    QueryAuthorizationByOutNoResp queryAuthorizationByOutNo(@Path("out_authorization_no") String outAuthorizationNo,
                                                            @Query("is_display_authorization") String isDisplayAuthorization);

    /**
     * 根据商户单号解除免确认收款授权。 注：单个商户的接口频率限制为50次/s
     */
    @POST("/v3/fund-app/mch-transfer/user-confirm-authorization/out-authorization-no/{out_authorization_no}/close")
    CloseAuthorizationResp closeAuthorization(@Path("out_authorization_no") String outAuthorizationNo);

    class CreateTransferReq {
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关系。参考 微信支付普通商户与AppID账号关联管理
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【转账场景ID】 该笔转账使用的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识。发起转账前需获取到用户的OpenID，参考 接口参数说明
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【收款用户姓名】 收款方真实姓名。若传入收款用户姓名，微信支付会校验收款用户与输入姓名是否一致。转账金额>=2,000元时，必须传入该值。 该字段需要加密传入，参考 微信支付公钥加密敏感信息指引(推荐)、
         * 平台证书加密敏感信息指引
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【转账金额】 转账金额，单位为“分”。参考 转账额度说明
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 转账备注，用户收款时可见该备注信息，UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【通知地址】 异步接收商家转账结果的回调地址，通知url必须为公网可访问的URL，必须为HTTPS，不能携带参数。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【用户收款感知】 用户收款时感知的收款原因。不填或填空，将展示转账场景的默认内容。如有其他展示需求，参考 商家转账产品介绍
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【转账场景报备信息】 需按转账场景准确填写报备信息，参考 转账场景报备信息字段说明
         */
        @JsonProperty("transfer_scene_report_infos")
        private List<TransferSceneReportInfos> transferSceneReportInfos;
        /**
         * 【用户收款样式】 用户收款样式，支持收款确认页、红包。不填，按收款确认页样式展示
         */
        @JsonProperty("user_recv_style")
        private UserRecvStyle userRecvStyle;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public List<TransferSceneReportInfos> getTransferSceneReportInfos() {
            return transferSceneReportInfos;
        }

        public void setTransferSceneReportInfos(List<TransferSceneReportInfos> transferSceneReportInfos) {
            this.transferSceneReportInfos = transferSceneReportInfos;
        }

        public UserRecvStyle getUserRecvStyle() {
            return userRecvStyle;
        }

        public void setUserRecvStyle(UserRecvStyle userRecvStyle) {
            this.userRecvStyle = userRecvStyle;
        }


        class TransferSceneReportInfos {
            /**
             * 【信息类型】 不能超过15个字符，商户所属转账场景下的信息类型，此字段内容为固定值，需严格按照 转账场景报备信息字段说明 传参。
             */
            @JsonProperty("info_type")
            private String infoType;
            /**
             * 【信息内容】 不能超过32个字符，商户所属转账场景下的信息内容，商户可按实际业务场景自定义传参，需严格按照 转账场景报备信息字段说明 传参。
             */
            @JsonProperty("info_content")
            private String infoContent;

            public String getInfoType() {
                return infoType;
            }

            public void setInfoType(String infoType) {
                this.infoType = infoType;
            }

            public String getInfoContent() {
                return infoContent;
            }

            public void setInfoContent(String infoContent) {
                this.infoContent = infoContent;
            }

        }

        class UserRecvStyle {
            /**
             * 【用户收款样式类型】 用户收款样式类型，可选取值可能新增，请兼容新增值并关注接口文档更新 可选取值 CONFIRM_PAGE: 收款确认页样式，用户收款时以标准收款确认页的形式展示 RED_PACKET:
             * 红包样式，用户收款时以红包形式展示，单笔金额需小于等于200元，仅支持部分转账场景使用，参考 商家转账产品介绍
             */
            @JsonProperty("type")
            private String type;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

        }
    }

    class CreateTransferResp {
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 微信转账单号，微信商家转账系统返回的唯一标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【单据状态】 商家转账订单状态 可选取值 ACCEPTED: 转账已受理，可原单重试（非终态）。 PROCESSING:
         * 转账锁定资金中。如果一直停留在该状态，建议检查账户余额是否足够，如余额不足，可充值后再原单重试（非终态）。 WAIT_USER_CONFIRM: 待收款用户确认，当前转账单据资金已锁定，可拉起微信收…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【跳转领取页面的package信息】 跳转微信支付收款页的package信息， APP调起用户确认收款 或者 JSAPI调起用户确认收款
         * 时需要使用的参数。仅当转账单据状态为WAIT_USER_CONFIRM时返回。 单据创建后，用户24小时内不领取将过期关闭，建议拉起用户确认收款页面前，先查单据状态：如单据状态为WA…
         */
        @JsonProperty("package_info")
        private String packageInfo;

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPackageInfo() {
            return packageInfo;
        }

        public void setPackageInfo(String packageInfo) {
            this.packageInfo = packageInfo;
        }

    }

    class CancelTransferResp {
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 商家转账订单的主键，唯一定义此资源的标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【单据状态】 CANCELING: 撤销中；CANCELLED:已撤销
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【最后一次单据状态变更时间】 按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

    }

    class QueryTransferByOutBillNoResp {
        /**
         * 【商户号】 微信支付分配的商户号
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 微信转账单号，微信商家转账系统返回的唯一标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关系。详见： 普通商户模式开发必要参数说明。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【单据状态】 可选取值 ACCEPTED: 转账已受理，可原单重试（非终态）。 PROCESSING: 转账锁定资金中。如果一直停留在该状态，建议检查账户余额是否足够，如余额不足，可充值后再原单重试（非终态）。
         * WAIT_USER_CONFIRM: 待收款用户确认，当前转账单据资金已锁定，可拉起微信收款确认页面进行收款…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【转账金额】 转账金额单位为“分”。
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 单条转账备注（微信用户会收到该备注），UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【失败原因】 订单已失败或者已退资金时，会返回 订单失败原因
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识。发起转账前需获取到用户的OpenID，获取方式详见 参数说明。注意：若发起转账时未传入OpenID，查询转账单时将不会返回该字段。
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【收款用户姓名】 若商户在发起转账时传入了收款用户姓名，则查询接口中会返回，转账成功后并提供电子回单。字段解密参考 如何使用API证书解密敏感字段
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【最后一次状态变更时间】单据最后更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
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

    class QueryTransferByTransferBillNoResp {
        /**
         * 【商户号】 微信支付分配的商户号
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 微信转账单号，微信商家转账系统返回的唯一标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关系。详见： 普通商户模式开发必要参数说明。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【单据状态】 可选取值 ACCEPTED: 转账已受理，可原单重试（非终态）。 PROCESSING: 转账锁定资金中。如果一直停留在该状态，建议检查账户余额是否足够，如余额不足，可充值后再原单重试（非终态）。
         * WAIT_USER_CONFIRM: 待收款用户确认，当前转账单据资金已锁定，可拉起微信收款确认页面进行收款…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【转账金额】 转账金额单位为“分”。
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 单条转账备注（微信用户会收到该备注），UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【失败原因】 订单已失败或者已退资金时，会返回 订单失败原因
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识。发起转账前需获取到用户的OpenID，获取方式详见 参数说明。注意：若发起转账时未传入OpenID，查询转账单时将不会返回该字段。
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【收款用户姓名】若商户在发起转账时传入了收款用户姓名，则查询接口中会返回，转账成功后并提供电子回单。字段解密参考 如何使用API证书解密敏感字段
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【最后一次状态变更时间】 单据最后更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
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

    class QueryReceiptByOutBillNoResp {
        /**
         * 【申请单状态】 GENERATING：生成中，FINISHED: 已完成，FAILED：已失败 可选取值 GENERATING: 表示当前电子回单已受理成功并在处理中 FINISHED:
         * 表示当前电子回单已处理完成 FAILED: 表示当前电子回单生成失败，失败原因字段会返回具体的失败原因
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【申请单创建时间】 申请单的创建时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【申请单更新时间】 申请单最近的更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;
        /**
         * 【回单文件摘要类型】 申请单状态为已完成时返回 可选取值 SHA256: SHA256摘要算法 SM3: 国密SM3摘要算法
         */
        @JsonProperty("hash_type")
        private String hashType;
        /**
         * 【回单文件摘要值】 申请单状态为已完成时返回，请务必将下载的回单文件摘要值与该值进行对比，以保证回单文件的完整性和真实性
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【回单文件下载地址】 申请单状态为已完成时返回，有效期10分钟，过期后可以重新通过该接口获取；下载地址的域名，路径，参数都可能变化，请不要自行拼接
         */
        @JsonProperty("download_url")
        private String downloadUrl;

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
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

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

    }

    class QueryReceiptByTransferBillNoResp {
        /**
         * 【申请单状态】 GENERATING：生成中，FINISHED: 已完成，FAILED：已失败 可选取值 GENERATING: 表示当前电子回单已受理成功并在处理中 FINISHED:
         * 表示当前电子回单已处理完成 FAILED: 表示当前电子回单生成失败，失败原因字段会返回具体的失败原因
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【申请单创建时间】 申请单的创建时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【申请单更新时间】 申请单最近的更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;
        /**
         * 【回单文件摘要类型】 申请单状态为已完成时返回 可选取值 SHA256: SHA256摘要算法 SM3: 国密SM3摘要算法
         */
        @JsonProperty("hash_type")
        private String hashType;
        /**
         * 【回单文件摘要值】 申请单状态为已完成时返回，请务必将下载的回单文件摘要值与该值进行对比，以保证回单文件的完整性和真实性
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【回单文件下载地址】 申请单状态为已完成时返回，有效期10分钟，过期后可以重新通过该接口获取；下载地址的域名，路径，参数都可能变化，请不要自行拼接
         */
        @JsonProperty("download_url")
        private String downloadUrl;

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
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

        public String getHashType() {
            return hashType;
        }

        public void setHashType(String hashType) {
            this.hashType = hashType;
        }

        public String getHashValue() {
            return hashValue;
        }

        public void setHashValue(String hashValue) {
            this.hashValue = hashValue;
        }

        public String getDownloadUrl() {
            return downloadUrl;
        }

        public void setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
        }

    }

    class TransferWithAuthorizationReq {
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关。参考 微信支付普通商户与AppID账号关联管理
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【转账场景ID】 该笔转账使用的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识。发起转账前需获取到用户的OpenID，参考 接口参数说明
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【收款用户姓名】 收款方真实姓名。若传入收款用户姓名，微信支付会校验收款用户与输入姓名是否一致。转账金额>=2,000元时，必须传入该值。 该字段需要加密传入，参考 微信支付公钥加密敏感信息指引(推荐)、
         * 平台证书加密敏感信息指引
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【转账金额】 转账金额，单位为“分”。参考 转账额度说明
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 转账备注，用户收款时可见该备注信息，UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【通知地址】 异步接收商家转账结果的回调地址，通知url必须为公网可访问的URL，必须为HTTPS，不能携带参数。
         */
        @JsonProperty("notify_url")
        private String notifyUrl;
        /**
         * 【用户收款感知】 用户收款时感知的收款原因。不填或填空，将展示转账场景的默认内容。如有其他展示需求，参考 商家转账产品介绍
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【转账场景报备信息】 需按转账场景准确填写报备信息，参考 转账场景报备信息字段说明
         */
        @JsonProperty("transfer_scene_report_infos")
        private List<TransferSceneReportInfos> transferSceneReportInfos;
        /**
         * 【免确认收款授权信息】 如希望在用户确认收款后获取免确认收款授权，需要传入免确认收款授权信息
         */
        @JsonProperty("authorization_info")
        private AuthorizationInfo authorizationInfo;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getNotifyUrl() {
            return notifyUrl;
        }

        public void setNotifyUrl(String notifyUrl) {
            this.notifyUrl = notifyUrl;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public List<TransferSceneReportInfos> getTransferSceneReportInfos() {
            return transferSceneReportInfos;
        }

        public void setTransferSceneReportInfos(List<TransferSceneReportInfos> transferSceneReportInfos) {
            this.transferSceneReportInfos = transferSceneReportInfos;
        }

        public AuthorizationInfo getAuthorizationInfo() {
            return authorizationInfo;
        }

        public void setAuthorizationInfo(AuthorizationInfo authorizationInfo) {
            this.authorizationInfo = authorizationInfo;
        }


        class TransferSceneReportInfos {
            /**
             * 【信息类型】 不能超过15个字符，商户所属转账场景下的信息类型，此字段内容为固定值，需严格按照 转账场景报备信息字段说明 传参。
             */
            @JsonProperty("info_type")
            private String infoType;
            /**
             * 【信息内容】 不能超过32个字符，商户所属转账场景下的信息内容，商户可按实际业务场景自定义传参，需严格按照 转账场景报备信息字段说明 传参。
             */
            @JsonProperty("info_content")
            private String infoContent;

            public String getInfoType() {
                return infoType;
            }

            public void setInfoType(String infoType) {
                this.infoType = infoType;
            }

            public String getInfoContent() {
                return infoContent;
            }

            public void setInfoContent(String infoContent) {
                this.infoContent = infoContent;
            }

        }

        class AuthorizationInfo {
            /**
             * 【用户展示名称】 用户免确认收款授权详情中展示的昵称，区分用户在商户侧的不同账号。不支持非utf8编码的字符和表情等特殊字符。
             */
            @JsonProperty("user_display_name")
            private String userDisplayName;
            /**
             * 【商户侧授权单号】 商户系统内部的免确认收款授权单号，商户需保证在系统内唯一且一个用户账号对应唯一一个生效中的授权。
             */
            @JsonProperty("out_authorization_no")
            private String outAuthorizationNo;
            /**
             * 【免确认收款授权结果通知地址】 异步接收免确认收款授权结果通知的回调地址，通知url必须为公网可访问的URL，必须为HTTPS，不能携带参数。
             */
            @JsonProperty("authorization_notify_url")
            private String authorizationNotifyUrl;

            public String getUserDisplayName() {
                return userDisplayName;
            }

            public void setUserDisplayName(String userDisplayName) {
                this.userDisplayName = userDisplayName;
            }

            public String getOutAuthorizationNo() {
                return outAuthorizationNo;
            }

            public void setOutAuthorizationNo(String outAuthorizationNo) {
                this.outAuthorizationNo = outAuthorizationNo;
            }

            public String getAuthorizationNotifyUrl() {
                return authorizationNotifyUrl;
            }

            public void setAuthorizationNotifyUrl(String authorizationNotifyUrl) {
                this.authorizationNotifyUrl = authorizationNotifyUrl;
            }

        }
    }

    class TransferWithAuthorizationResp {
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 微信转账单号，微信商家转账系统返回的唯一标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【单据状态】 商家转账订单状态 可选取值 ACCEPTED: 转账已受理，可原单重试（非终态）。 PROCESSING:
         * 转账锁定资金中。如果一直停留在该状态，建议检查账户余额是否足够，如余额不足，可充值后再原单重试（非终态）。 WAIT_USER_CONFIRM: 待收款用户确认，当前转账单据资金已锁定，可拉起微信收…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【跳转领取页面的package信息】 跳转微信支付收款页的package信息， APP调起用户确认收款 或者 JSAPI调起用户确认收款
         * 时需要使用的参数。仅当转账单据状态为WAIT_USER_CONFIRM时返回。 单据创建后，用户24小时内不领取将过期关闭，建议拉起用户确认收款页面前，先查单据状态：如单据状态为WA…
         */
        @JsonProperty("package_info")
        private String packageInfo;
        /**
         * 【用户展示昵称】 用户免确认收款授权详情中展示的昵称
         */
        @JsonProperty("user_display_name")
        private String userDisplayName;
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPackageInfo() {
            return packageInfo;
        }

        public void setPackageInfo(String packageInfo) {
            this.packageInfo = packageInfo;
        }

        public String getUserDisplayName() {
            return userDisplayName;
        }

        public void setUserDisplayName(String userDisplayName) {
            this.userDisplayName = userDisplayName;
        }

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
        }

    }

    class ApplyReceiptByTransferBillNoReq {
        /**
         * 【微信转账单号】 转账单据对应的微信支付单号
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

    }

    class ApplyReceiptByTransferBillNoResp {
        /**
         * 【申请单状态】 GENERATING：生成中，FINISHED: 已完成，FAILED: 已失败 可选取值 GENERATING: 表示当前电子回单已受理成功并在处理中 FINISHED:
         * 表示当前电子回单已处理完成 FAILED: 表示当前电子回单生成失败，失败原因字段会返回具体的失败原因
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【申请单创建时间】 申请单的创建时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

    }

    class CreateAuthorizationReq {
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号，商户需保证在系统内唯一且一个用户账号对应唯一一个生效中的授权。
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;
        /**
         * 【商户AppID】 商户应用唯一标识
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识。参考 接口参数说明
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【转账场景ID】 用户授权后免确认收款的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【用户展示名称】 免确认收款授权详情中展示的“开通账号”，用于区分用户在商户侧的不同账号。不支持非utf8编码的字符和表情等特殊字符。
         */
        @JsonProperty("user_display_name")
        private String userDisplayName;
        /**
         * 【用户收款感知】 用户收款时感知到的收款原因，可查看产品文档了解，各场景展示的默认内容和支持传入的内容
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【授权结果通知地址】 异步接收免确认收款授权结果通知的回调地址，通知url必须为公网可访问的URL，必须为HTTPS，不能携带参数。
         */
        @JsonProperty("authorization_notify_url")
        private String authorizationNotifyUrl;
        /**
         * 【场景信息】 用户端场景信息
         */
        @JsonProperty("scene_info")
        private SceneInfo sceneInfo;

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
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

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getUserDisplayName() {
            return userDisplayName;
        }

        public void setUserDisplayName(String userDisplayName) {
            this.userDisplayName = userDisplayName;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public String getAuthorizationNotifyUrl() {
            return authorizationNotifyUrl;
        }

        public void setAuthorizationNotifyUrl(String authorizationNotifyUrl) {
            this.authorizationNotifyUrl = authorizationNotifyUrl;
        }

        public SceneInfo getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(SceneInfo sceneInfo) {
            this.sceneInfo = sceneInfo;
        }


        class SceneInfo {
            /**
             * 【用户终端IP】 用户端实际IP，支持IPv4和IPv6两种格式的IP地址
             */
            @JsonProperty("client_ip")
            private String clientIp;
            /**
             * 【用户设备ID】 用户设备ID
             */
            @JsonProperty("device_id")
            private String deviceId;
            /**
             * 【用户设备类型】 用户设备类型 可选取值 IOS: 苹果设备 ANDROID: 安卓设备 HARMONY: 鸿蒙设备 OTHER: 其他设备
             */
            @JsonProperty("device_type")
            private String deviceType;

            public String getClientIp() {
                return clientIp;
            }

            public void setClientIp(String clientIp) {
                this.clientIp = clientIp;
            }

            public String getDeviceId() {
                return deviceId;
            }

            public void setDeviceId(String deviceId) {
                this.deviceId = deviceId;
            }

            public String getDeviceType() {
                return deviceType;
            }

            public void setDeviceType(String deviceType) {
                this.deviceType = deviceType;
            }

        }
    }

    class CreateAuthorizationResp {
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号，商户需保证在系统内唯一，并且一个用户账号对应一个生效中的授权。
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;
        /**
         * 【授权状态】 授权状态 可选取值 WAIT_USER_CONFIRM: 已受理商户的授权申请，待用户确认
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【跳转授权页面的package信息】 JSAPI调起用户确认收款
         * 时需要使用的参数。单据创建后，用户需在规定时间内完成授权。建议拉起用户授权页面前，先查单据状态。如果单据状态为待收款用户确认，可用之前获取到的package信息。单据到终态或已过期，需更换单号重新申请。
         */
        @JsonProperty("package_info")
        private String packageInfo;

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getPackageInfo() {
            return packageInfo;
        }

        public void setPackageInfo(String packageInfo) {
            this.packageInfo = packageInfo;
        }

    }

    class ApplyReceiptByOutBillNoReq {
        /**
         * 【商户转账单号】 商户创建转账单据使用的单号
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

    }

    class ApplyReceiptByOutBillNoResp {
        /**
         * 【申请单状态】 GENERATING：生成中，FINISHED: 已完成，FAILED: 已失败 可选取值 GENERATING: 表示当前电子回单已受理成功并在处理中 FINISHED:
         * 表示当前电子回单已处理完成 FAILED: 表示当前电子回单生成失败，失败原因字段会返回具体的失败原因
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【申请单创建时间】 申请单的创建时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

    }

    class TransferAfterAuthorizationReq {
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关。参考 微信支付普通商户与AppID账号关联管理
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【转账场景ID】 该笔转账使用的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【收款用户姓名】 收款方真实姓名。若传入收款用户姓名，微信支付会校验收款用户与输入姓名是否一致。转账金额>=2,000元时，必须传入该值。 该字段需要加密传入，参考 微信支付公钥加密敏感信息指引(推荐)、
         * 平台证书加密敏感信息指引
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【转账金额】 转账金额，单位为“分”。参考 转账额度说明
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 转账备注，用户收款时可见该备注信息，UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【用户收款感知】 用户收款时感知的收款原因。不填或填空，将展示转账场景的默认内容。如有其他展示需求，参考 商家转账产品介绍
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【转账场景报备信息】 需按转账场景准确填写报备信息，参考 转账场景报备信息字段说明 属性 info_type 必填 string(15) 【信息类型】
         * 不能超过15个字符，商户所属转账场景下的信息类型，此字段内容为固定值，需严格按照 转账场景报备信息字段说明 传参。 * * * info_content 必填 stri…
         */
        @JsonProperty("transfer_scene_report_infos")
        private List<TransferSceneReportInfos> transferSceneReportInfos;
        /**
         * 【微信免确认收款授权单号】 用户确认授权后微信支付返回的授权单号，与out_authorization_no二选一必填。系统将转账到该授权对应的用户账户
         */
        @JsonProperty("authorization_id")
        private String authorizationId;
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号，与authorization_id二选一必填。系统将转账到该授权对应的用户账户
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public List<TransferSceneReportInfos> getTransferSceneReportInfos() {
            return transferSceneReportInfos;
        }

        public void setTransferSceneReportInfos(List<TransferSceneReportInfos> transferSceneReportInfos) {
            this.transferSceneReportInfos = transferSceneReportInfos;
        }

        public String getAuthorizationId() {
            return authorizationId;
        }

        public void setAuthorizationId(String authorizationId) {
            this.authorizationId = authorizationId;
        }

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
        }


        class TransferSceneReportInfos {
        }
    }

    class TransferAfterAuthorizationResp {
        /**
         * 【商户号】 微信支付分配的商户号
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 【商户单号】 商户系统内部的商家单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
         */
        @JsonProperty("out_bill_no")
        private String outBillNo;
        /**
         * 【微信转账单号】 微信商家转账系统返回的唯一标识
         */
        @JsonProperty("transfer_bill_no")
        private String transferBillNo;
        /**
         * 【商户AppID】 是微信开放平台和微信公众平台为开发者的应用程序(APP、小程序、公众号、企业号corpid即为此AppID)
         * 提供的一个唯一标识。此处，可以填写这四种类型中的任意一种APPID，但请确保该appid与商户号有绑定关系。详见： 普通商户模式开发必要参数说明。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【单据状态】 可选取值 ACCEPTED: 转账已受理，可原单重试（非终态）。 PROCESSING: 转账锁定资金中。如果一直停留在该状态，建议检查账户余额是否足够，如余额不足，可充值后再原单重试（非终态）。
         * TRANSFERING: 转账中，可拉起收款页面再次重试确认收款（非终态）。 SUCCESS: 转账成功，表…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【转账金额】 转账金额单位为“分”。
         */
        @JsonProperty("transfer_amount")
        private Long transferAmount;
        /**
         * 【转账备注】 单条转账备注（微信用户会收到该备注），UTF8编码，最多允许32个字符
         */
        @JsonProperty("transfer_remark")
        private String transferRemark;
        /**
         * 【失败原因】 订单已失败或者已退资金时，会返回 订单失败原因
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 【收款用户姓名】 若商户在发起转账时传入了收款用户姓名，则查询接口中会返回，转账成功后提供电子回单。字段解密参考 如何使用API证书解密敏感字段
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 【单据创建时间】 单据受理成功时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【最后一次状态变更时间】 单据最后更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getOutBillNo() {
            return outBillNo;
        }

        public void setOutBillNo(String outBillNo) {
            this.outBillNo = outBillNo;
        }

        public String getTransferBillNo() {
            return transferBillNo;
        }

        public void setTransferBillNo(String transferBillNo) {
            this.transferBillNo = transferBillNo;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public Long getTransferAmount() {
            return transferAmount;
        }

        public void setTransferAmount(Long transferAmount) {
            this.transferAmount = transferAmount;
        }

        public String getTransferRemark() {
            return transferRemark;
        }

        public void setTransferRemark(String transferRemark) {
            this.transferRemark = transferRemark;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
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

    class QueryAuthorizationByOutNoResp {
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号。
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;
        /**
         * 【商户AppID】 商户应用唯一标识
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【用户展示昵称】 用户免确认收款授权详情中展示的昵称
         */
        @JsonProperty("user_display_name")
        private String userDisplayName;
        /**
         * 【微信免确认收款授权单号】 用户确认授权后微信支付返回的授权单号
         */
        @JsonProperty("authorization_id")
        private String authorizationId;
        /**
         * 【授权状态】 授权状态 可选取值 TAKING_EFFECT: 用户已确认授权，授权生效中，可发起转账到授权对应的用户 CLOSED: 用户或商户系统关闭，无法转账至该授权对应的用户
         * WAIT_USER_CONFIRM: 已受理商户的授权申请，待用户确认
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【用户确认授权的时间】 用户确认授权后返回。按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("authorize_time")
        private String authorizeTime;
        /**
         * 【免确认收款授权的关闭信息】 当状态为已关闭时返回，如关闭原因、关闭时间等
         */
        @JsonProperty("close_info")
        private CloseInfo closeInfo;
        /**
         * 【转账场景ID】 用户授权后免确认收款的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【用户收款感知】 商户申请免确认收款授权时传入的内容
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【单据创建时间】 商户申请授权的时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【跳转授权信息页的package信息】 跳转用户授权信息页的package信息， JSAPI调起用户授权信息页 或 APP调起用户授权信息页
         * 时需要使用的参数。授权单状态为生效中时返回，package信息的有效期为10分钟，过期后须重新获取。
         */
        @JsonProperty("package_info")
        private String packageInfo;

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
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

        public String getUserDisplayName() {
            return userDisplayName;
        }

        public void setUserDisplayName(String userDisplayName) {
            this.userDisplayName = userDisplayName;
        }

        public String getAuthorizationId() {
            return authorizationId;
        }

        public void setAuthorizationId(String authorizationId) {
            this.authorizationId = authorizationId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getAuthorizeTime() {
            return authorizeTime;
        }

        public void setAuthorizeTime(String authorizeTime) {
            this.authorizeTime = authorizeTime;
        }

        public CloseInfo getCloseInfo() {
            return closeInfo;
        }

        public void setCloseInfo(CloseInfo closeInfo) {
            this.closeInfo = closeInfo;
        }

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getPackageInfo() {
            return packageInfo;
        }

        public void setPackageInfo(String packageInfo) {
            this.packageInfo = packageInfo;
        }


        class CloseInfo {
            /**
             * 【关闭时间】 当状态为已关闭时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
             */
            @JsonProperty("close_time")
            private String closeTime;
            /**
             * 【免确认收款授权的原因】 当状态为已关闭时返回 可选取值 CLOSE_VIA_MCH_API: 商户通过API主动关闭授权 USER_CLOSE: 用户确认后，主动关闭授权
             * USER_OVERDUE_UNCONFIRMED: 用户超时未确认授权
             */
            @JsonProperty("close_reason")
            private String closeReason;

            public String getCloseTime() {
                return closeTime;
            }

            public void setCloseTime(String closeTime) {
                this.closeTime = closeTime;
            }

            public String getCloseReason() {
                return closeReason;
            }

            public void setCloseReason(String closeReason) {
                this.closeReason = closeReason;
            }

        }
    }

    class CloseAuthorizationResp {
        /**
         * 【商户侧授权单号】 商户系统内部的免确认收款授权单号。
         */
        @JsonProperty("out_authorization_no")
        private String outAuthorizationNo;
        /**
         * 【商户AppID】 商户应用唯一标识
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【收款用户OpenID】 用户在商户appid下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【用户展示昵称】 用户免确认收款授权详情中展示的昵称
         */
        @JsonProperty("user_display_name")
        private String userDisplayName;
        /**
         * 【微信免确认收款授权单号】 用户确认授权后微信支付返回的授权单号
         */
        @JsonProperty("authorization_id")
        private String authorizationId;
        /**
         * 【授权状态】 授权状态 可选取值 CLOSED: 用户或商户系统关闭，无法转账至该授权对应的用户
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【用户确认授权的时间】 用户确认授权后返回。按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("authorize_time")
        private String authorizeTime;
        /**
         * 【免确认收款授权的关闭信息】 当状态为已关闭时返回，如关闭原因、关闭时间等
         */
        @JsonProperty("close_info")
        private CloseInfo closeInfo;
        /**
         * 【转账场景ID】 用户授权后免确认收款的转账场景，可前往“商户平台-产品中心-商家转账”中申请。如：1000（现金营销），1006（企业报销）等
         */
        @JsonProperty("transfer_scene_id")
        private String transferSceneId;
        /**
         * 【用户收款感知】 商户申请免确认收款授权时传入的内容
         */
        @JsonProperty("user_recv_perception")
        private String userRecvPerception;
        /**
         * 【单据创建时间】 商户申请授权的时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getOutAuthorizationNo() {
            return outAuthorizationNo;
        }

        public void setOutAuthorizationNo(String outAuthorizationNo) {
            this.outAuthorizationNo = outAuthorizationNo;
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

        public String getUserDisplayName() {
            return userDisplayName;
        }

        public void setUserDisplayName(String userDisplayName) {
            this.userDisplayName = userDisplayName;
        }

        public String getAuthorizationId() {
            return authorizationId;
        }

        public void setAuthorizationId(String authorizationId) {
            this.authorizationId = authorizationId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getAuthorizeTime() {
            return authorizeTime;
        }

        public void setAuthorizeTime(String authorizeTime) {
            this.authorizeTime = authorizeTime;
        }

        public CloseInfo getCloseInfo() {
            return closeInfo;
        }

        public void setCloseInfo(CloseInfo closeInfo) {
            this.closeInfo = closeInfo;
        }

        public String getTransferSceneId() {
            return transferSceneId;
        }

        public void setTransferSceneId(String transferSceneId) {
            this.transferSceneId = transferSceneId;
        }

        public String getUserRecvPerception() {
            return userRecvPerception;
        }

        public void setUserRecvPerception(String userRecvPerception) {
            this.userRecvPerception = userRecvPerception;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }


        class CloseInfo {
            /**
             * 【关闭时间】 当状态为已关闭时返回，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
             */
            @JsonProperty("close_time")
            private String closeTime;
            /**
             * 【免确认收款授权的原因】 当状态为已关闭时返回 可选取值 CLOSE_VIA_MCH_API: 商户通过API主动关闭授权
             */
            @JsonProperty("close_reason")
            private String closeReason;

            public String getCloseTime() {
                return closeTime;
            }

            public void setCloseTime(String closeTime) {
                this.closeTime = closeTime;
            }

            public String getCloseReason() {
                return closeReason;
            }

            public void setCloseReason(String closeReason) {
                this.closeReason = closeReason;
            }

        }
    }
}
