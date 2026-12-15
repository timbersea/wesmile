package io.github.timbersea.pay.payment.profitsharing;

import com.fasterxml.jackson.annotation.JsonProperty;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

import java.util.List;

/**
 * 微信支付 - 分账
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayProfitSharingService {

    /**
     * 商户需要核实回退结果，可调用此接口查询回退结果。 1. 如果分账回退接口返回状态为处理中，可调用此接口查询回退结果
     */
    @GET("/v3/profitsharing/return-orders/{out_return_no}")
    QueryProfitSharingReturnResp queryProfitSharingReturn(@Path("out_return_no") String outReturnNo, @Query(
            "out_order_no") String outOrderNo);

    /**
     * 可调用此接口查询订单剩余待分金额
     */
    @GET("/v3/profitsharing/transactions/{transaction_id}/amounts")
    QueryProfitSharingAmountsResp queryProfitSharingAmounts(@Path("transaction_id") String transactionId);

    /**
     * 商户发起添加分账接收方请求，建立分账接收方列表。后续可通过发起分账请求，将分账方商户结算后的资金，分到该分账接收方 1. 商户需确保向微信支付传输用户身份信息和账号标识信息做一致性校验已合法征得用户授权 2.
     * 商户的分账接收方数量上限为2万。若已达到上限，可删除部分未使用的接收方后重新添加。
     */
    @POST("/v3/profitsharing/receivers/add")
    AddProfitSharingReceiverResp addProfitSharingReceiver(@Body AddProfitSharingReceiverReq req);

    /**
     * 如果订单已经分账，在退款时，可以先调此接口，将已分账的资金从分账接收方的账户回退给分账方，再发起退款 1. 分账回退以原分账单为依据，支持多次回退，申请回退总金额不能超过原分账单分给该接收方的金额 2.
     * 此接口采用同步处理模式，即在接收到商户请求后，会实时返回处理结果 3. 对同一笔分账单最多能发起50次分账回退请求 4. 退款和分账回退没有耦合，分账回退可…
     */
    @POST("/v3/profitsharing/return-orders")
    RequestProfitSharingReturnResp requestProfitSharingReturn(@Body RequestProfitSharingReturnReq req);

    /**
     * 不需要进行分账的订单，可直接调用本接口将订单的金额全部解冻给本商户 1. 调用分账接口后，需要解冻剩余资金时，调用本接口将剩余的分账金额全部解冻给本商户 2.
     * 此接口采用异步处理模式，即在接收到商户请求后，优先受理请求再异步处理，最终的分账结果可以通过查询分账接口获取
     */
    @POST("/v3/profitsharing/orders/unfreeze")
    UnfreezeProfitSharingResp unfreezeProfitSharing(@Body UnfreezeProfitSharingReq req);

    /**
     * 商户发起删除分账接收方请求。删除后，不支持将分账方商户结算后的资金，分到该分账接收方
     */
    @POST("/v3/profitsharing/receivers/delete")
    DeleteProfitSharingReceiverResp deleteProfitSharingReceiver(@Body DeleteProfitSharingReceiverReq req);

    /**
     * 下载账单
     * <p>
     * 使用接口返回的 download_url（动态地址）直接下载。
     */
    @GET
    ResponseBody downloadBill(@Url String downloadUrl);

    /**
     * 发起分账请求后，可调用此接口查询分账结果 1. 发起解冻剩余资金请求后，可调用此接口查询解冻剩余资金的结果
     */
    @GET("/v3/profitsharing/orders/{out_order_no}")
    QueryProfitSharingResultResp queryProfitSharingResult(@Path("out_order_no") String outOrderNo, @Query(
            "transaction_id") String transactionId);

    /**
     * 分账账单已于2025年1月15日修复部分数据没有展示“\”的问题 微信支付按天提供分账账单文件，商户可以通过该接口获取账单文件的下载地址。文件内包含分账相关的金额、时间等信息，供商户核对到账等情况。 1.
     * 微信侧未成功的分账单不会出现在对账单中。 2. 对账单中涉及金额的字段单位为“元”； 3. 对账单接口只能下载三个月以内的账单。 4. 账单文件包括明细数…
     */
    @GET("/v3/profitsharing/bills")
    ApplyProfitSharingBillResp applyProfitSharingBill(@Query("bill_date") String billDate,
                                                      @Query("tar_type") String tarType);

    /**
     * 微信订单支付成功后，商户发起分账请求，将结算后的资金分到分账接收方 1. 对同一笔订单最多能发起50次分账请求，每次请求最多分给50个接收方 2.
     * 此接口采用异步处理模式，即在接收到商户请求后，会先受理请求再异步处理，最终的分账结果可以通过查询分账接口获取 3. 商户需确保向微信支付传输用户身份信息和账号标识信息做一致性校验已合法征得用户授权
     */
    @POST("/v3/profitsharing/orders")
    RequestProfitSharingResp requestProfitSharing(@Body RequestProfitSharingReq req);

    class QueryProfitSharingReturnResp {
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【商户分账单号】 商户系统内部的分账单号，在商户系统内部唯一，同一分账单号多次请求等同一次
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【商户回退单号】 此回退单号是商户在自己后台生成的一个新的回退单号，在商户后台唯一。取值范围：\[0-9a-zA-Z_*@-\]
         */
        @JsonProperty("out_return_no")
        private String outReturnNo;
        /**
         * 【微信回退单号】 微信分账回退单号，微信系统返回的唯一标识
         */
        @JsonProperty("return_id")
        private String returnId;
        /**
         * 【回退商户号】 对应请求分账接口时传入的receiver_account：分账接收方账号
         */
        @JsonProperty("return_mchid")
        private String returnMchid;
        /**
         * 【回退金额】 需要从分账接收方回退的金额，单位为分，只能为整数
         */
        @JsonProperty("amount")
        private Long amount;
        /**
         * 【回退描述】 分账回退的原因描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【回退结果】
         * 如果请求返回为处理中，则商户可以通过调用回退结果查询接口获取请求的最终处理结果。如果查询到回退结果在处理中，请勿变更商户回退单号，使用相同的参数再次发起分账回退，否则会出现资金风险。在处理中状态的回退单如果5
         * 天没有成功，会因为超时被设置为已失败 可选取值 PROCESSING: 处理中，非终态 SUCCE…
         */
        @JsonProperty("result")
        private String result;
        /**
         * 【失败原因】 在回退结果为FAILED（已失败）时返回 可选取值 ACCOUNT_ABNORMAL: 原分账接收方账户异常 BALANCE_NOT_ENOUGH: 余额不足 TIME_OUT_CLOSED:
         * 超时关单 PAYER_ACCOUNT_ABNORMAL: 原分账分出方账户异常 INVALID_REQUEST:…
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 【创建时间】 分账回退创建时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss
         * 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【完成时间】 分账回退完成时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss
         * 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
         */
        @JsonProperty("finish_time")
        private String finishTime;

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

        public String getOutReturnNo() {
            return outReturnNo;
        }

        public void setOutReturnNo(String outReturnNo) {
            this.outReturnNo = outReturnNo;
        }

        public String getReturnId() {
            return returnId;
        }

        public void setReturnId(String returnId) {
            this.returnId = returnId;
        }

        public String getReturnMchid() {
            return returnMchid;
        }

        public void setReturnMchid(String returnMchid) {
            this.returnMchid = returnMchid;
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

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getFinishTime() {
            return finishTime;
        }

        public void setFinishTime(String finishTime) {
            this.finishTime = finishTime;
        }

    }

    class QueryProfitSharingAmountsResp {
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【订单剩余待分金额】 订单剩余待分金额，整数，单元为分
         */
        @JsonProperty("unsplit_amount")
        private Long unsplitAmount;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public Long getUnsplitAmount() {
            return unsplitAmount;
        }

        public void setUnsplitAmount(Long unsplitAmount) {
            this.unsplitAmount = unsplitAmount;
        }

    }

    class AddProfitSharingReceiverReq {
        /**
         * 【公众账号ID】 APPID是微信开放平台(移动应用)或微信公众平台(小程序、公众号)
         * 为开发者的应用程序提供的唯一标识。此处，可以填写这三种类型中的任意一种APPID，但请确保该appid与mchid有绑定关系。详见： 开发必要参数说明。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【接收方类型】 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
         */
        @JsonProperty("account")
        private String account;
        /**
         * 【分账接收方全称】 分账接收方类型是MERCHANT_ID时，是商户全称（必传），当商户是小微商户或个体户时，是开户人姓名 分账接收方类型是PERSONAL_OPENID时，是个人姓名（选传，传则会检查与
         * name 是否实名匹配，不匹配会拒绝请求） 此字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说…
         */
        @JsonProperty("name")
        private String name;
        /**
         * 【与分账方的关系类型】 分账发起方商户与分账接收方的关系。 可选取值 STORE: 门店 STAFF: 员工 STORE_OWNER: 店主 PARTNER: 合作伙伴 HEADQUARTER: 总部
         * BRAND: 品牌方 DISTRIBUTOR: 分销商 USER: 用户 SUPPLIER: 供应商 CUSTOM:…
         */
        @JsonProperty("relation_type")
        private String relationType;
        /**
         * 【自定义的分账关系】 特约商户与接收方具体的关系，本字段最多10个字。 当字段relation_type的值为CUSTOM时，本字段必填 当字段relation_type的值不为CUSTOM时，本字段无需填写
         */
        @JsonProperty("custom_relation")
        private String customRelation;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRelationType() {
            return relationType;
        }

        public void setRelationType(String relationType) {
            this.relationType = relationType;
        }

        public String getCustomRelation() {
            return customRelation;
        }

        public void setCustomRelation(String customRelation) {
            this.customRelation = customRelation;
        }

    }

    class AddProfitSharingReceiverResp {
        /**
         * 【接收方类型】 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
         */
        @JsonProperty("account")
        private String account;
        /**
         * 【分账接收方全称】 该字段已做加密处理，具体解密方法详见 如何使用API证书解密敏感字段
         */
        @JsonProperty("name")
        private String name;
        /**
         * 【与分账方的关系类型】 分账发起方商户与分账接收方的关系。 可选取值 STORE: 门店 STAFF: 员工 STORE_OWNER: 店主 PARTNER: 合作伙伴 HEADQUARTER: 总部
         * BRAND: 品牌方 DISTRIBUTOR: 分销商 USER: 用户 SUPPLIER: 供应商 CUSTOM:…
         */
        @JsonProperty("relation_type")
        private String relationType;
        /**
         * 【自定义的分账关系】 特约商户与接收方具体的关系，本字段最多10个字。 当字段relation_type的值为CUSTOM时，本字段必填 当字段relation_type的值不为CUSTOM时，本字段无需填写
         */
        @JsonProperty("custom_relation")
        private String customRelation;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRelationType() {
            return relationType;
        }

        public void setRelationType(String relationType) {
            this.relationType = relationType;
        }

        public String getCustomRelation() {
            return customRelation;
        }

        public void setCustomRelation(String customRelation) {
            this.customRelation = customRelation;
        }

    }

    class RequestProfitSharingReturnReq {
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识。微信分账单号和商户分账单号二选一填写
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【商户分账单号】 商户系统内部的分账单号，在商户系统内部唯一，同一分账单号多次请求等同一次。微信分账单号和商户分账单号二选一填写 取值范围：\[0-9a-zA-Z_*@-\]
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【商户回退单号】 此回退单号是商户在自己后台生成的一个新的回退单号，在商户后台唯一。取值范围：\[0-9a-zA-Z_*@-\]
         */
        @JsonProperty("out_return_no")
        private String outReturnNo;
        /**
         * 【回退商户号】 对应请求分账接口时传入的receiver_account：分账接收方账号
         */
        @JsonProperty("return_mchid")
        private String returnMchid;
        /**
         * 【回退金额】 需要从分账接收方回退的金额，单位为分，只能为整数，不能超过原始分账单分出给该接收方的金额
         */
        @JsonProperty("amount")
        private Long amount;
        /**
         * 【回退描述】 分账回退原因描述，会在查询分账回退结果接口和分账账单中原样返回
         */
        @JsonProperty("description")
        private String description;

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

        public String getOutReturnNo() {
            return outReturnNo;
        }

        public void setOutReturnNo(String outReturnNo) {
            this.outReturnNo = outReturnNo;
        }

        public String getReturnMchid() {
            return returnMchid;
        }

        public void setReturnMchid(String returnMchid) {
            this.returnMchid = returnMchid;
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

    class RequestProfitSharingReturnResp {
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【商户分账单号】 商户系统内部的分账单号，在商户系统内部唯一，同一分账单号多次请求等同一次
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【商户回退单号】 此回退单号是商户在自己后台生成的一个新的回退单号，在商户后台唯一。取值范围：\[0-9a-zA-Z_*@-\]
         */
        @JsonProperty("out_return_no")
        private String outReturnNo;
        /**
         * 【微信回退单号】 微信分账回退单号，微信系统返回的唯一标识
         */
        @JsonProperty("return_id")
        private String returnId;
        /**
         * 【回退商户号】 对应请求分账接口时传入的receiver_account：分账接收方账号
         */
        @JsonProperty("return_mchid")
        private String returnMchid;
        /**
         * 【回退金额】 需要从分账接收方回退的金额，单位为分，只能为整数
         */
        @JsonProperty("amount")
        private Long amount;
        /**
         * 【回退描述】 分账回退的原因描述
         */
        @JsonProperty("description")
        private String description;
        /**
         * 【回退结果】
         * 如果请求返回为处理中，则商户可以通过调用回退结果查询接口获取请求的最终处理结果。如果查询到回退结果在处理中，请勿变更商户回退单号，使用相同的参数再次发起分账回退，否则会出现资金风险。在处理中状态的回退单如果5
         * 天没有成功，会因为超时被设置为已失败 可选取值 PROCESSING: 处理中，非终态 SUCCE…
         */
        @JsonProperty("result")
        private String result;
        /**
         * 【失败原因】 在回退结果为FAILED（已失败）时返回 可选取值 ACCOUNT_ABNORMAL: 原分账接收方账户异常 BALANCE_NOT_ENOUGH: 余额不足 TIME_OUT_CLOSED:
         * 超时关单 PAYER_ACCOUNT_ABNORMAL: 原分账分出方账户异常 INVALID_REQUEST:…
         */
        @JsonProperty("fail_reason")
        private String failReason;
        /**
         * 【创建时间】 分账回退创建时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss
         * 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【完成时间】 分账回退完成时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T 字符用于分隔日期和时间部分；HH:mm:ss
         * 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
         */
        @JsonProperty("finish_time")
        private String finishTime;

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

        public String getOutReturnNo() {
            return outReturnNo;
        }

        public void setOutReturnNo(String outReturnNo) {
            this.outReturnNo = outReturnNo;
        }

        public String getReturnId() {
            return returnId;
        }

        public void setReturnId(String returnId) {
            this.returnId = returnId;
        }

        public String getReturnMchid() {
            return returnMchid;
        }

        public void setReturnMchid(String returnMchid) {
            this.returnMchid = returnMchid;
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

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }

        public String getFailReason() {
            return failReason;
        }

        public void setFailReason(String failReason) {
            this.failReason = failReason;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getFinishTime() {
            return finishTime;
        }

        public void setFinishTime(String finishTime) {
            this.finishTime = finishTime;
        }

    }

    class UnfreezeProfitSharingReq {
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户分账单号】 商户系统内部的分账单号，在商户系统内部唯一，同一分账单号多次请求等同一次。只能是数字、大小写字母_-|*@
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【解冻剩余资金描述】 描述解冻剩余资金的原因
         */
        @JsonProperty("description")
        private String description;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

    }

    class UnfreezeProfitSharingResp {
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户分账单号】 请求分账时的商户分账单号
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【分账单状态】 分账单状态（每个接收方的分账结果请查看receivers中的result字段） 可选取值 PROCESSING: 处理中，非终态，分账结果存在非终态，可稍后再次查询，直到状态为FINISHED。
         * FINISHED: 分账完成，终态，仅代表分账动账执行完毕，每个接收方的分账结果请查看receivers中的…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【分账接收方列表】 分账接收方列表
         */
        @JsonProperty("receivers")
        private List<Receivers> receivers;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public List<Receivers> getReceivers() {
            return receivers;
        }

        public void setReceivers(List<Receivers> receivers) {
            this.receivers = receivers;
        }


        class Receivers {
            /**
             * 【分账金额】 分账金额，单位为分，只能为整数，不能超过原订单支付金额及最大分账比例金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【解冻剩余资金描述】 描述解冻剩余资金的原因
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【接收方类型】 接收方类型 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
             */
            @JsonProperty("account")
            private String account;
            /**
             * 【分账结果】 分账结果 可选取值 PENDING: 待分账，非终态 SUCCESS: 分账成功，终态 CLOSED: 已关闭，终态
             */
            @JsonProperty("result")
            private String result;
            /**
             * 【分账失败原因】 分账失败原因，当分账结果result为CLOSED（已关闭）时，返回该字段，具体处理方案请参考 分账失败处理指引。 可选取值 ACCOUNT_ABNORMAL: 分账接收账户异常
             * NO_RELATION: 分账关系已解除 RECEIVER_HIGH_RISK: 高风险接收方 RECEIVER_REAL…
             */
            @JsonProperty("fail_reason")
            private String failReason;
            /**
             * 【分账创建时间】 分账创建时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【分账完成时间】 分账完成时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("finish_time")
            private String finishTime;
            /**
             * 【分账明细单号】 微信分账明细单号，每笔分账业务执行的明细单号，可与资金账单对账使用，对应资金账单中的“业务凭证号”
             */
            @JsonProperty("detail_id")
            private String detailId;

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

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public String getResult() {
                return result;
            }

            public void setResult(String result) {
                this.result = result;
            }

            public String getFailReason() {
                return failReason;
            }

            public void setFailReason(String failReason) {
                this.failReason = failReason;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getFinishTime() {
                return finishTime;
            }

            public void setFinishTime(String finishTime) {
                this.finishTime = finishTime;
            }

            public String getDetailId() {
                return detailId;
            }

            public void setDetailId(String detailId) {
                this.detailId = detailId;
            }

        }
    }

    class DeleteProfitSharingReceiverReq {
        /**
         * 【公众账号ID】 APPID是微信开放平台(移动应用)或微信公众平台(小程序、公众号)
         * 为开发者的应用程序提供的唯一标识。此处，可以填写这三种类型中的任意一种APPID，但请确保该appid与mchid有绑定关系。详见： 开发必要参数说明
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【接收方类型】 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
         */
        @JsonProperty("account")
        private String account;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

    }

    class DeleteProfitSharingReceiverResp {
        /**
         * 【接收方类型】 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
         */
        @JsonProperty("type")
        private String type;
        /**
         * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
         */
        @JsonProperty("account")
        private String account;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

    }

    class QueryProfitSharingResultResp {
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户分账单号】 请求分账时的商户分账单号
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【分账单状态】 分账单状态（每个接收方的分账结果请查看receivers中的result字段） 可选取值 PROCESSING: 处理中，非终态，分账结果存在非终态，可稍后再次查询，直到状态为FINISHED。
         * FINISHED: 分账完成，终态，仅代表分账动账执行完毕，每个接收方的分账结果请查看receivers中的…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【分账接收方列表】 分账接收方列表
         */
        @JsonProperty("receivers")
        private List<Receivers> receivers;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public List<Receivers> getReceivers() {
            return receivers;
        }

        public void setReceivers(List<Receivers> receivers) {
            this.receivers = receivers;
        }


        class Receivers {
            /**
             * 【分账金额】 分账金额，单位为分，只能为整数，不能超过原订单支付金额及最大分账比例金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【解冻剩余资金描述】 描述解冻剩余资金的原因
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【接收方类型】 接收方类型 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
             */
            @JsonProperty("account")
            private String account;
            /**
             * 【分账结果】 分账结果 可选取值 PENDING: 待分账，非终态 SUCCESS: 分账成功，终态 CLOSED: 已关闭，终态
             */
            @JsonProperty("result")
            private String result;
            /**
             * 【分账失败原因】 分账失败原因，当分账结果result为CLOSED（已关闭）时，返回该字段，具体处理方案请参考 分账失败处理指引。 可选取值 ACCOUNT_ABNORMAL: 分账接收账户异常
             * NO_RELATION: 分账关系已解除 RECEIVER_HIGH_RISK: 高风险接收方 RECEIVER_REAL…
             */
            @JsonProperty("fail_reason")
            private String failReason;
            /**
             * 【分账创建时间】 分账创建时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【分账完成时间】 分账完成时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("finish_time")
            private String finishTime;
            /**
             * 【分账明细单号】 微信分账明细单号，每笔分账业务执行的明细单号，可与资金账单对账使用，对应资金账单中的“业务凭证号”
             */
            @JsonProperty("detail_id")
            private String detailId;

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

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public String getResult() {
                return result;
            }

            public void setResult(String result) {
                this.result = result;
            }

            public String getFailReason() {
                return failReason;
            }

            public void setFailReason(String failReason) {
                this.failReason = failReason;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getFinishTime() {
                return finishTime;
            }

            public void setFinishTime(String finishTime) {
                this.finishTime = finishTime;
            }

            public String getDetailId() {
                return detailId;
            }

            public void setDetailId(String detailId) {
                this.detailId = detailId;
            }

        }
    }

    class ApplyProfitSharingBillResp {
        /**
         * 【哈希类型】 原始账单（gzip需要解压缩）的摘要算法，用于校验文件的完整性 可选取值 SHA1: Secure Hash Algorithm 1
         */
        @JsonProperty("hash_type")
        private String hashType;
        /**
         * 【哈希值】 原始账单（gzip需要解压缩）的摘要值，用于校验文件的完整性
         */
        @JsonProperty("hash_value")
        private String hashValue;
        /**
         * 【下载地址】 供下一步请求账单文件的下载地址，该地址30s内有效
         */
        @JsonProperty("download_url")
        private String downloadUrl;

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

    class RequestProfitSharingReq {
        /**
         * 【公众账号ID】 APPID是微信开放平台(移动应用)或微信公众平台(小程序、公众号)
         * 为开发者的应用程序提供的唯一标识。此处，可以填写这三种类型中的任意一种APPID，但请确保该appid与mchid有绑定关系。详见： 开发必要参数说明，只有含PERSONAL_OPENID接收方的情况下该参数必填。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户分账单号】 商户系统内部的分账单号，在商户系统内部唯一，同一分账单号多次请求等同一次。只能是数字、大小写字母_-|*@
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【分账接收方列表】 分账接收方列表，可以设置出资商户作为分账接受方，最多可有50个分账接收方
         */
        @JsonProperty("receivers")
        private List<Receivers> receivers;
        /**
         * 【是否解冻剩余未分资金】 如果设置为true，则该笔订单剩余未分账的金额会解冻回分账发起方商户，解冻后不支持对该笔订单再次进行分账；
         * 如果设置为false，则该笔订单剩余未分账的金额不会解冻回分账发起方商户，可以对该笔订单再次进行分账。
         */
        @JsonProperty("unfreeze_unsplit")
        private Boolean unfreezeUnsplit;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public List<Receivers> getReceivers() {
            return receivers;
        }

        public void setReceivers(List<Receivers> receivers) {
            this.receivers = receivers;
        }

        public Boolean getUnfreezeUnsplit() {
            return unfreezeUnsplit;
        }

        public void setUnfreezeUnsplit(Boolean unfreezeUnsplit) {
            this.unfreezeUnsplit = unfreezeUnsplit;
        }


        class Receivers {
            /**
             * 【分账接收方类型】 MERCHANT_ID：商户号 PERSONAL_OPENID：个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【分账接收方帐号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
             */
            @JsonProperty("account")
            private String account;
            /**
             * 【分账个人接收方姓名】 分账接收方类型是MERCHANT_ID时，是商户全称（必传），当商户是小微商户或个体户时，是开户人姓名
             * 分账接收方类型是PERSONAL_OPENID时，是个人姓名（选传，传则会检查与 name 是否实名匹配，不匹配会拒绝分账请求） 此字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公…
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【分账金额】 分账金额，单位为分，只能为整数，不能超过原订单支付金额及最大分账比例金额。调整最大分账比例：登录商户平台，进入以下页面：产品中心-分账-分账管理比例
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【分账描述】 分账的原因描述，会在查询分账结果接口和分账账单中原样返回
             */
            @JsonProperty("description")
            private String description;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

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
    }

    class RequestProfitSharingResp {
        /**
         * 【微信订单号】 微信支付订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【商户分账单号】 请求分账时的商户分账单号
         */
        @JsonProperty("out_order_no")
        private String outOrderNo;
        /**
         * 【微信分账单号】 微信分账单号，微信系统返回的唯一标识
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 【分账单状态】 分账单状态（每个接收方的分账结果请查看receivers中的result字段） 可选取值 PROCESSING: 处理中，非终态，分账结果存在非终态，可稍后再次查询，直到状态为FINISHED。
         * FINISHED: 分账完成，终态，仅代表分账动账执行完毕，每个接收方的分账结果请查看receivers中的…
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【分账接收方列表】 分账接收方列表
         */
        @JsonProperty("receivers")
        private List<Receivers> receivers;

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getOutOrderNo() {
            return outOrderNo;
        }

        public void setOutOrderNo(String outOrderNo) {
            this.outOrderNo = outOrderNo;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public List<Receivers> getReceivers() {
            return receivers;
        }

        public void setReceivers(List<Receivers> receivers) {
            this.receivers = receivers;
        }


        class Receivers {
            /**
             * 【分账金额】 分账金额，单位为分，只能为整数，不能超过原订单支付金额及最大分账比例金额
             */
            @JsonProperty("amount")
            private Long amount;
            /**
             * 【解冻剩余资金描述】 描述解冻剩余资金的原因
             */
            @JsonProperty("description")
            private String description;
            /**
             * 【接收方类型】 接收方类型 可选取值 MERCHANT_ID: 商户号 PERSONAL_OPENID: 个人openid（用户在商户appid下的唯一标识，详见 OpenID获取）
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【接收方账号】 分账接收方类型为MERCHANT_ID时，分账接收方账号为商户号 分账接收方类型为PERSONAL_OPENID时，分账接收方账号为个人OpenID（由商户的AppID转换得到）
             */
            @JsonProperty("account")
            private String account;
            /**
             * 【分账结果】 分账结果 可选取值 PENDING: 待分账，非终态 SUCCESS: 分账成功，终态 CLOSED: 已关闭，终态
             */
            @JsonProperty("result")
            private String result;
            /**
             * 【分账失败原因】 分账失败原因，当分账结果result为CLOSED（已关闭）时，返回该字段，具体处理方案请参考 分账失败处理指引。 可选取值 ACCOUNT_ABNORMAL: 分账接收账户异常
             * NO_RELATION: 分账关系已解除 RECEIVER_HIGH_RISK: 高风险接收方 RECEIVER_REAL…
             */
            @JsonProperty("fail_reason")
            private String failReason;
            /**
             * 【分账创建时间】 分账创建时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【分账完成时间】 分账完成时间，需遵循 RFC3339 标准格式：yyyy-MM-DDTHH:mm:ss+TIMEZONE。yyyy-MM-DD 表示年月日；T
             * 字符用于分隔日期和时间部分；HH:mm:ss 表示具体的时分秒；TIMEZONE 表示时区（例如，+08:00 对应东八区时间，即北京时间）。示例：2015-…
             */
            @JsonProperty("finish_time")
            private String finishTime;
            /**
             * 【分账明细单号】 微信分账明细单号，每笔分账业务执行的明细单号，可与资金账单对账使用，对应资金账单中的“业务凭证号”
             */
            @JsonProperty("detail_id")
            private String detailId;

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

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public String getResult() {
                return result;
            }

            public void setResult(String result) {
                this.result = result;
            }

            public String getFailReason() {
                return failReason;
            }

            public void setFailReason(String failReason) {
                this.failReason = failReason;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getFinishTime() {
                return finishTime;
            }

            public void setFinishTime(String finishTime) {
                this.finishTime = finishTime;
            }

            public String getDetailId() {
                return detailId;
            }

            public void setDetailId(String detailId) {
                this.detailId = detailId;
            }

        }
    }
}
