package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 微信非税缴费接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatNonTaxPayService {

    /**
     * 查询应收信息
     * 接口英文名：nontaxqueryfee
     * 本接口提供给委办局用于查询应收信息
     */
    @POST("nontax/queryfee")
    WeChatNontaxqueryfeeResp nontaxqueryfee(
            @Body WeChatNontaxqueryfeeReq req);

    /**
     * 缴费支付下单
     * 接口英文名：nontaxunifiedorder
     * 本接口提供给委办局用于支付下单。
     */
    @POST("nontax/unifiedorder")
    WeChatNontaxunifiedorderResp nontaxunifiedorder(
            @Body WeChatNontaxunifiedorderReq req);

    /**
     * 下载缴费对帐单
     * 接口英文名：nontaxdownloadbill
     * 本接口用于下载缴费对帐单，请每天早上6点后拉取。
     */
    @POST("nontax/downloadbill")
    WeChatNontaxdownloadbillResp nontaxdownloadbill(
            @Body WeChatNontaxdownloadbillReq req);

    /**
     * 通知不一致订单
     * 接口英文名：nontaxnotifyinconsistentorder
     * 调用这个接口会触发微信后台调用支付通知接口（如果之前没有通知成功的话）。 一般使用场景：对账的时候，如果发现微信的对账单有某个订单，而你们那边没有记录到这个订单，就调用这个接口触发微信这边重新通知你们。
     */
    @POST("nontax/notifyinconsistentorder")
    WeChatNontaxnotifyinconsistentorderResp nontaxnotifyinconsistentorder(
            @Body WeChatNontaxnotifyinconsistentorderReq req);

    /**
     * 模拟支付结果通知
     * 接口英文名：nontaxmocknotification
     * 此接口提供给接入方在联调前自己调试支付通知接口的加解密和其它基本逻辑。 若version为1，会通知两次，分别测试加解密是否正确和是否有验签。 调用此接口会触发微信后台向 url 发送支付结果通知的测试数据。
     */
    @POST("nontax/mocknotification")
    WeChatNontaxmocknotificationResp nontaxmocknotification(
            @Body WeChatNontaxmocknotificationReq req);

    /**
     * 模拟查询应收信息
     * 接口英文名：nontaxmockqueryfee
     * 此接口提供给接入方在联调前自己调试查询应收信息接口的加解密和其它基本逻辑。 若version为1，会通知两次，分别测试加解密是否正确和是否有验签。 调用此接口会触发微信后台向 url 发送查询应收信息的测试数据。
     */
    @POST("nontax/mockqueryfee")
    WeChatNontaxmockqueryfeeResp nontaxmockqueryfee(
            @Body WeChatNontaxmockqueryfeeReq req);

    /**
     * 提交刷卡支付
     * 接口英文名：nontaxmicropay
     * 提交支付请求后微信会同步返回支付结果。 接口返回系统失败时，等待5秒重新调用看返回码。 当结果返回用户支付中需要输入密码时，可每间隔一段时间(建议10秒)重新调用该接口，直到有明确成功、失败，或者超时（建议30秒）
     */
    @POST("nontax/micropay")
    WeChatNontaxmicropayResp nontaxmicropay(
            @Body WeChatNontaxmicropayReq req);

    /**
     * 获取缴费订单列表
     * 接口英文名：nontaxgetorderlist
     * 本接口用于获取缴费订单列表
     */
    @POST("nontax/getorderlist")
    WeChatNontaxgetorderlistResp nontaxgetorderlist(
            @Body WeChatNontaxgetorderlistReq req);

    /**
     * 缴费订单退款
     * 接口英文名：nontaxrefund
     * 本接口用于缴费订单退款
     */
    @POST("nontax/refund")
    WeChatNontaxrefundResp nontaxrefund(
            @Body WeChatNontaxrefundReq req);

    /**
     * 获取缴费订单详情
     * 接口英文名：nontaxgetorder
     * 本接口用于获取缴费订单详情
     */
    @POST("nontax/getorder")
    WeChatNontaxgetorderResp nontaxgetorder(
            @Body WeChatNontaxgetorderReq req);

    class WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("errcode")
        private Integer errCode;
        /**
         * 错误信息
         */
        @JsonProperty("errmsg")
        private String errMsg;

        public Integer getErrCode() {
            return errCode;
        }

        public void setErrCode(Integer errCode) {
            this.errCode = errCode;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatNontaxqueryfeeReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 服务id
         */
        @JsonProperty("service_id")
        private Integer serviceId;
        /**
         * 银行id（由微信非税平台分配的全局唯一id），不指定时在已配置
         * 的银行列表中随机选择
         * 非必填
         */
        @JsonProperty("bank_id")
        private String bankId;
        /**
         * 缴费通知书编号
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 通知书类型，1：普通通知书类型；2：处罚通知书类型
         * 非必填
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getServiceId() {
            return serviceId;
        }

        public void setServiceId(Integer serviceId) {
            this.serviceId = serviceId;
        }

        public String getBankId() {
            return bankId;
        }

        public void setBankId(String bankId) {
            this.bankId = bankId;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }
    }

    class WeChatNontaxqueryfeeRespItems {
        /**
         * 项目号，如1，2，3
         */
        @JsonProperty("no")
        private Integer no;
        /**
         * 项目编码
         */
        @JsonProperty("item_id")
        private String itemId;
        /**
         * 项目名称
         */
        @JsonProperty("item_name")
        private String itemName;
        /**
         * 滞纳金（单位是分）
         */
        @JsonProperty("overdue")
        private Integer overdue;
        /**
         * 加罚金额（单位是分）
         */
        @JsonProperty("penalty")
        private Integer penalty;
        /**
         * 金额（包含滞纳金和加罚金额，单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;

        public Integer getNo() {
            return no;
        }

        public void setNo(Integer no) {
            this.no = no;
        }

        public String getItemId() {
            return itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public Integer getOverdue() {
            return overdue;
        }

        public void setOverdue(Integer overdue) {
            this.overdue = overdue;
        }

        public Integer getPenalty() {
            return penalty;
        }

        public void setPenalty(Integer penalty) {
            this.penalty = penalty;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }
    }

    class WeChatNontaxqueryfeeResp extends WeChatBaseResp {
        /**
         * 用户姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 总金额（单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 缴费子项目详情
         */
        @JsonProperty("items")
        private List<WeChatNontaxqueryfeeRespItems> items;
        /**
         * 缴费通知书编号
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 执收单位名称
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 通知书类型
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 缴费通知书创建时间（时间戳，单位是秒
         */
        @JsonProperty("payment_notice_create_time")
        private Integer paymentNoticeCreateTime;
        /**
         * 限缴日期，格式YYYYMMDD
         */
        @JsonProperty("payment_expire_date")
        private String paymentExpireDate;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public List<WeChatNontaxqueryfeeRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatNontaxqueryfeeRespItems> items) {
            this.items = items;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public Integer getPaymentNoticeCreateTime() {
            return paymentNoticeCreateTime;
        }

        public void setPaymentNoticeCreateTime(Integer paymentNoticeCreateTime) {
            this.paymentNoticeCreateTime = paymentNoticeCreateTime;
        }

        public String getPaymentExpireDate() {
            return paymentExpireDate;
        }

        public void setPaymentExpireDate(String paymentExpireDate) {
            this.paymentExpireDate = paymentExpireDate;
        }
    }

    class WeChatNontaxunifiedorderReqItems {
        /**
         * 项目号，如1，2，3
         */
        @JsonProperty("no")
        private Integer no;
        /**
         * 项目编码
         */
        @JsonProperty("item_id")
        private String itemId;
        /**
         * 项目名称
         */
        @JsonProperty("item_name")
        private String itemName;
        /**
         * 滞纳金（单位是分）
         * 非必填
         */
        @JsonProperty("overdue")
        private Integer overdue;
        /**
         * 加罚金额（单位是分）
         * 非必填
         */
        @JsonProperty("penalty")
        private Integer penalty;
        /**
         * 金额（包含滞纳金和加罚金额，单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;

        public Integer getNo() {
            return no;
        }

        public void setNo(Integer no) {
            this.no = no;
        }

        public String getItemId() {
            return itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public Integer getOverdue() {
            return overdue;
        }

        public void setOverdue(Integer overdue) {
            this.overdue = overdue;
        }

        public Integer getPenalty() {
            return penalty;
        }

        public void setPenalty(Integer penalty) {
            this.penalty = penalty;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }
    }

    class WeChatNontaxunifiedorderReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 服务id
         * 非必填
         */
        @JsonProperty("service_id")
        private Integer serviceId;
        /**
         * 银行id（由微信非税平台分配的全局唯一id），不指定时在已配置
         * 的银行列表中随机选择；不填时默认生产环境，测试环境需填上
         * 非必填
         */
        @JsonProperty("bank_id")
        private String bankId;
        /**
         * 清分银行账号（不使用清分机制的不用填）
         * 非必填
         */
        @JsonProperty("bank_account")
        private String bankAccount;
        /**
         * 指定资金结算到mch_id。只能结算到 bank_id 下绑定的mch_id。
         * 不填时自动从 bank_id 下绑定的 mch_id 选择一个。
         * 非必填
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 用户标识。当 trade_type 为 MWEB 时，不需要填；其它情况，必
         * 填。
         * 非必填
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 描述（服务名称）
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 总金额（单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 支付中间页支付完成后跳转的页面（小程序下单非必填，其他必填
         * ）
         * 非必填
         */
        @JsonProperty("return_url")
        private String returnUrl;
        /**
         * 用户端ip
         */
        @JsonProperty("ip")
        private String ip;
        /**
         * 订单号。（缴费通知书编号和订单号必须二选一。如果没有缴费通
         * 知书编号，则填订单号）
         * 非必填
         */
        @JsonProperty("order_no")
        private String orderNo;
        /**
         * 缴费通知书编号（缴费通知书编号和订单号必须二选一。如果没有
         * 缴费通知书编号，则填订单号）
         * 非必填
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 执收单位名称
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 通知书类型
         * 非必填
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 用户姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 缴费子项目详情
         */
        @JsonProperty("items")
        private List<WeChatNontaxunifiedorderReqItems> items;
        /**
         * 缴款通知书创建时间（时间戳，单位是秒）
         */
        @JsonProperty("payment_notice_create_time")
        private Integer paymentNoticeCreateTime;
        /**
         * 限缴日期，格式YYYYMMDD
         * 非必填
         */
        @JsonProperty("payment_expire_date")
        private String paymentExpireDate;
        /**
         * 场景。"biz":微信公众号"ctiyservice":城市服务"miniprogram":
         * 小程序
         */
        @JsonProperty("scene")
        private String scene;
        /**
         * app的appid，app下单时必填
         * 非必填
         */
        @JsonProperty("app_appid")
        private String appAppid;
        /**
         * 默认是JSAPI类型，非微信浏览器的H5下单请填MWEB。
         * 非必填
         */
        @JsonProperty("trade_type")
        private String tradeType;
        /**
         * 支付中间页/小程序是否自动调起支付
         * 非必填
         */
        @JsonProperty("auto_call_pay")
        private Boolean autoCallPay;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getServiceId() {
            return serviceId;
        }

        public void setServiceId(Integer serviceId) {
            this.serviceId = serviceId;
        }

        public String getBankId() {
            return bankId;
        }

        public void setBankId(String bankId) {
            this.bankId = bankId;
        }

        public String getBankAccount() {
            return bankAccount;
        }

        public void setBankAccount(String bankAccount) {
            this.bankAccount = bankAccount;
        }

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public String getReturnUrl() {
            return returnUrl;
        }

        public void setReturnUrl(String returnUrl) {
            this.returnUrl = returnUrl;
        }

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }

        public String getOrderNo() {
            return orderNo;
        }

        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public List<WeChatNontaxunifiedorderReqItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatNontaxunifiedorderReqItems> items) {
            this.items = items;
        }

        public Integer getPaymentNoticeCreateTime() {
            return paymentNoticeCreateTime;
        }

        public void setPaymentNoticeCreateTime(Integer paymentNoticeCreateTime) {
            this.paymentNoticeCreateTime = paymentNoticeCreateTime;
        }

        public String getPaymentExpireDate() {
            return paymentExpireDate;
        }

        public void setPaymentExpireDate(String paymentExpireDate) {
            this.paymentExpireDate = paymentExpireDate;
        }

        public String getScene() {
            return scene;
        }

        public void setScene(String scene) {
            this.scene = scene;
        }

        public String getAppAppid() {
            return appAppid;
        }

        public void setAppAppid(String appAppid) {
            this.appAppid = appAppid;
        }

        public String getTradeType() {
            return tradeType;
        }

        public void setTradeType(String tradeType) {
            this.tradeType = tradeType;
        }

        public Boolean getAutoCallPay() {
            return autoCallPay;
        }

        public void setAutoCallPay(Boolean autoCallPay) {
            this.autoCallPay = autoCallPay;
        }
    }

    class WeChatNontaxunifiedorderRespItems {
        /**
         * 项目号，如1，2，3
         */
        @JsonProperty("no")
        private Integer no;
        /**
         * 项目编码
         */
        @JsonProperty("item_id")
        private String itemId;
        /**
         * 项目名称
         */
        @JsonProperty("item_name")
        private String itemName;
        /**
         * 滞纳金（单位是分）
         * 非必填
         */
        @JsonProperty("overdue")
        private Integer overdue;
        /**
         * 加罚金额（单位是分）
         * 非必填
         */
        @JsonProperty("penalty")
        private Integer penalty;
        /**
         * 金额（包含滞纳金和加罚金额，单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;

        public Integer getNo() {
            return no;
        }

        public void setNo(Integer no) {
            this.no = no;
        }

        public String getItemId() {
            return itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public Integer getOverdue() {
            return overdue;
        }

        public void setOverdue(Integer overdue) {
            this.overdue = overdue;
        }

        public Integer getPenalty() {
            return penalty;
        }

        public void setPenalty(Integer penalty) {
            this.penalty = penalty;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }
    }

    class WeChatNontaxunifiedorderResp extends WeChatBaseResp {
        /**
         * 用户姓名
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 总金额（单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 缴费子项目详情
         */
        @JsonProperty("items")
        private List<WeChatNontaxunifiedorderRespItems> items;
        /**
         * 缴费通知书编号
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 执收单位名称
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 通知书类型
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 缴费通知书创建时间（时间戳，单位是秒）
         */
        @JsonProperty("payment_notice_create_time")
        private Integer paymentNoticeCreateTime;
        /**
         * 限缴日期，格式YYYYMMDD
         */
        @JsonProperty("payment_expire_date")
        private String paymentExpireDate;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public List<WeChatNontaxunifiedorderRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatNontaxunifiedorderRespItems> items) {
            this.items = items;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public Integer getPaymentNoticeCreateTime() {
            return paymentNoticeCreateTime;
        }

        public void setPaymentNoticeCreateTime(Integer paymentNoticeCreateTime) {
            this.paymentNoticeCreateTime = paymentNoticeCreateTime;
        }

        public String getPaymentExpireDate() {
            return paymentExpireDate;
        }

        public void setPaymentExpireDate(String paymentExpireDate) {
            this.paymentExpireDate = paymentExpireDate;
        }
    }

    class WeChatNontaxdownloadbillReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 商户号
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 对账单日期，格式：20170903
         */
        @JsonProperty("bill_date")
        private String billDate;
        /**
         * ALL，返回当日所有订单信息，默认值；SUCCESS，返回当日成功支
         * 付的订单；REFUND，返回当日退款订单
         * 非必填
         */
        @JsonProperty("bill_type")
        private String billType;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getBillDate() {
            return billDate;
        }

        public void setBillDate(String billDate) {
            this.billDate = billDate;
        }

        public String getBillType() {
            return billType;
        }

        public void setBillType(String billType) {
            this.billType = billType;
        }
    }

    class WeChatNontaxdownloadbillResp extends WeChatBaseResp {
    }

    class WeChatNontaxnotifyinconsistentorderReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatNontaxnotifyinconsistentorderResp extends WeChatBaseResp {
    }

    class WeChatNontaxmocknotificationReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 接收通知的url
         */
        @JsonProperty("url")
        private String url;
        /**
         * 协议版本号，默认为1
         */
        @JsonProperty("version")
        private Integer version;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatNontaxmocknotificationResp extends WeChatBaseResp {
    }

    class WeChatNontaxmockqueryfeeReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 接收通知的url
         */
        @JsonProperty("url")
        private String url;
        /**
         * 协议版本号，默认为1
         */
        @JsonProperty("version")
        private Integer version;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatNontaxmockqueryfeeResp extends WeChatBaseResp {
    }

    class WeChatNontaxmicropayReqItems {
        /**
         * 项目号，如1，2，3
         */
        @JsonProperty("no")
        private Integer no;
        /**
         * 项目编码
         */
        @JsonProperty("item_id")
        private String itemId;
        /**
         * 项目名称
         */
        @JsonProperty("item_name")
        private String itemName;
        /**
         * 滞纳金（单位是分）
         * 非必填
         */
        @JsonProperty("overdue")
        private Integer overdue;
        /**
         * 加罚金额（单位是分）
         * 非必填
         */
        @JsonProperty("penalty")
        private Integer penalty;
        /**
         * 金额（包含滞纳金和加罚金额，单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;

        public Integer getNo() {
            return no;
        }

        public void setNo(Integer no) {
            this.no = no;
        }

        public String getItemId() {
            return itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public Integer getOverdue() {
            return overdue;
        }

        public void setOverdue(Integer overdue) {
            this.overdue = overdue;
        }

        public Integer getPenalty() {
            return penalty;
        }

        public void setPenalty(Integer penalty) {
            this.penalty = penalty;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }
    }

    class WeChatNontaxmicropayReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 银行id（由微信非税平台分配的全局唯一id），不指定时在已配置
         * 的银行列表中随机选择；不填时默认生产环境，测试环境需填上
         * 非必填
         */
        @JsonProperty("bank_id")
        private String bankId;
        /**
         * 清分银行账号（不使用清分机制的不用填）
         * 非必填
         */
        @JsonProperty("bank_account")
        private String bankAccount;
        /**
         * 指定资金结算到mch_id。只能结算到 bank_id 下绑定的mch_id。
         * 不填时自动从 bank_id 下绑定的 mch_id 选择一个。
         * 非必填
         */
        @JsonProperty("mch_id")
        private String mchId;
        /**
         * 描述（服务名称）
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 总金额（单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 用户姓名
         * 非必填
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 缴费子项目详情
         */
        @JsonProperty("items")
        private WeChatNontaxmicropayReqItems items;
        /**
         * 缴款通知书创建时间（时间戳，单位是秒）
         */
        @JsonProperty("payment_notice_create_time")
        private Integer paymentNoticeCreateTime;
        /**
         * 限缴日期，格式YYYYMMDD
         * 非必填
         */
        @JsonProperty("payment_expire_date")
        private String paymentExpireDate;
        /**
         * 缴费通知书编号（缴费通知书编号和订单号必须二选一。如果没有
         * 缴费通知书编号，则填订单号）
         * 非必填
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 订单号。（缴费通知书编号和订单号必须二选一。如果没有缴费通
         * 知书编号，则填订单号）
         * 非必填
         */
        @JsonProperty("order_no")
        private String orderNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 执收单位名称
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 通知书类型
         * 非必填
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 扫码支付授权码，设备读取用户微信中的条码或者二维码信息（注
         * ：用户刷卡条形码规则：18位纯数字，以10、11、12、13、14、15
         * 开头）
         */
        @JsonProperty("auth_code")
        private String authCode;
        /**
         * 订单号（之前请求有返回订单号则填上）
         * 非必填
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getBankId() {
            return bankId;
        }

        public void setBankId(String bankId) {
            this.bankId = bankId;
        }

        public String getBankAccount() {
            return bankAccount;
        }

        public void setBankAccount(String bankAccount) {
            this.bankAccount = bankAccount;
        }

        public String getMchId() {
            return mchId;
        }

        public void setMchId(String mchId) {
            this.mchId = mchId;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public WeChatNontaxmicropayReqItems getItems() {
            return items;
        }

        public void setItems(WeChatNontaxmicropayReqItems items) {
            this.items = items;
        }

        public Integer getPaymentNoticeCreateTime() {
            return paymentNoticeCreateTime;
        }

        public void setPaymentNoticeCreateTime(Integer paymentNoticeCreateTime) {
            this.paymentNoticeCreateTime = paymentNoticeCreateTime;
        }

        public String getPaymentExpireDate() {
            return paymentExpireDate;
        }

        public void setPaymentExpireDate(String paymentExpireDate) {
            this.paymentExpireDate = paymentExpireDate;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getOrderNo() {
            return orderNo;
        }

        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public String getAuthCode() {
            return authCode;
        }

        public void setAuthCode(String authCode) {
            this.authCode = authCode;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatNontaxmicropayResp extends WeChatBaseResp {
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatNontaxgetorderlistReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 缴费通知书编号（缴费通知书编号和订单号必须二选一。如果没有
         * 缴费通知书编号，则填订单号）
         * 非必填
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }
    }

    class WeChatNontaxgetorderlistResp extends WeChatBaseResp {
        /**
         * 已下单的订单id列表
         */
        @JsonProperty("order_id_list")
        private List<Integer> orderIdList;
        /**
         * 已支付的订单id
         */
        @JsonProperty("paid_order_id")
        private String paidOrderId;

        public List<Integer> getOrderIdList() {
            return orderIdList;
        }

        public void setOrderIdList(List<Integer> orderIdList) {
            this.orderIdList = orderIdList;
        }

        public String getPaidOrderId() {
            return paidOrderId;
        }

        public void setPaidOrderId(String paidOrderId) {
            this.paidOrderId = paidOrderId;
        }
    }

    class WeChatNontaxrefundReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 退款原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 退款金额（单位是分），部分退款时必填
         * 非必填
         */
        @JsonProperty("refund_fee")
        private Integer refundFee;
        /**
         * 退款单号（每笔部分退款唯一），部分退款时必填
         * 非必填
         */
        @JsonProperty("refund_out_id")
        private String refundOutId;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public Integer getRefundFee() {
            return refundFee;
        }

        public void setRefundFee(Integer refundFee) {
            this.refundFee = refundFee;
        }

        public String getRefundOutId() {
            return refundOutId;
        }

        public void setRefundOutId(String refundOutId) {
            this.refundOutId = refundOutId;
        }
    }

    class WeChatNontaxrefundResp extends WeChatBaseResp {
        /**
         * 退款订单号
         */
        @JsonProperty("refund_order_id")
        private String refundOrderId;

        public String getRefundOrderId() {
            return refundOrderId;
        }

        public void setRefundOrderId(String refundOrderId) {
            this.refundOrderId = refundOrderId;
        }
    }

    class WeChatNontaxgetorderReq {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 服务id
         * 非必填
         */
        @JsonProperty("service_id")
        private Integer serviceId;
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getServiceId() {
            return serviceId;
        }

        public void setServiceId(Integer serviceId) {
            this.serviceId = serviceId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatNontaxgetorderRespItems {
        /**
         * 项目号，如1，2，3
         */
        @JsonProperty("no")
        private Integer no;
        /**
         * 项目编码
         */
        @JsonProperty("item_id")
        private String itemId;
        /**
         * 项目名称
         */
        @JsonProperty("item_name")
        private String itemName;
        /**
         * 滞纳金（单位是分）
         */
        @JsonProperty("overdue")
        private Integer overdue;
        /**
         * 加罚金额（单位是分）
         */
        @JsonProperty("penalty")
        private Integer penalty;
        /**
         * 金额（包含滞纳金和加罚金额，单位是分）
         */
        @JsonProperty("fee")
        private Integer fee;

        public Integer getNo() {
            return no;
        }

        public void setNo(Integer no) {
            this.no = no;
        }

        public String getItemId() {
            return itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public Integer getOverdue() {
            return overdue;
        }

        public void setOverdue(Integer overdue) {
            this.overdue = overdue;
        }

        public Integer getPenalty() {
            return penalty;
        }

        public void setPenalty(Integer penalty) {
            this.penalty = penalty;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }
    }

    class WeChatNontaxgetorderRespPartialRefundInfo {
        /**
         * 退款订单号
         */
        @JsonProperty("refund_order_id")
        private String refundOrderId;
        /**
         * 退款原因
         */
        @JsonProperty("refund_reason")
        private String refundReason;
        /**
         * 退款金额（单位是分）
         */
        @JsonProperty("refund_fee")
        private Integer refundFee;
        /**
         * 退款完成时间（时间戳，单位是秒）
         */
        @JsonProperty("refund_finish_time")
        private Integer refundFinishTime;
        /**
         * 退款时传入的外部单号
         */
        @JsonProperty("refund_out_id")
        private String refundOutId;
        /**
         * 退款状态;5：已退款;6：退款中
         */
        @JsonProperty("refund_status")
        private Integer refundStatus;

        public String getRefundOrderId() {
            return refundOrderId;
        }

        public void setRefundOrderId(String refundOrderId) {
            this.refundOrderId = refundOrderId;
        }

        public String getRefundReason() {
            return refundReason;
        }

        public void setRefundReason(String refundReason) {
            this.refundReason = refundReason;
        }

        public Integer getRefundFee() {
            return refundFee;
        }

        public void setRefundFee(Integer refundFee) {
            this.refundFee = refundFee;
        }

        public Integer getRefundFinishTime() {
            return refundFinishTime;
        }

        public void setRefundFinishTime(Integer refundFinishTime) {
            this.refundFinishTime = refundFinishTime;
        }

        public String getRefundOutId() {
            return refundOutId;
        }

        public void setRefundOutId(String refundOutId) {
            this.refundOutId = refundOutId;
        }

        public Integer getRefundStatus() {
            return refundStatus;
        }

        public void setRefundStatus(Integer refundStatus) {
            this.refundStatus = refundStatus;
        }
    }

    class WeChatNontaxgetorderRespNotifyHistoryNotifyDetail {
        /**
         * 通知时间（时间戳，单位是秒）
         */
        @JsonProperty("notify_time")
        private Integer notifyTime;
        /**
         * 微信后台通知总返回码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 微信后台通知总返回信息
         */
        @JsonProperty("ret_errmsg")
        private String retErrmsg;
        /**
         * 耗时（单位是毫秒）
         */
        @JsonProperty("cost_time")
        private Integer costTime;
        /**
         * 带在url参数上的一次请求的随机字符串
         */
        @JsonProperty("wxnontaxstr")
        private String wxnontaxstr;
        /**
         * 订单状态;3或4：支付成功;5：已退款
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 第三方接收通知的url
         */
        @JsonProperty("url")
        private String url;
        /**
         * 第三方返回码;0– 成功;210 – 数据格式错误;232 – 缴款通知
         * 书已缴费;236 – 不允许在该银行缴费;298 – 解密失败;299 –
         * 系统错误;300 – 签名错误
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 第三方返回信息，如非空，为错误原因
         */
        @JsonProperty("errmsg")
        private String errmsg;
        /**
         * 第三方的返回
         */
        @JsonProperty("third_resp")
        private String thirdResp;
        /**
         * 第三方的返回解密出的data
         */
        @JsonProperty("third_resp_data")
        private String thirdRespData;

        public Integer getNotifyTime() {
            return notifyTime;
        }

        public void setNotifyTime(Integer notifyTime) {
            this.notifyTime = notifyTime;
        }

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getRetErrmsg() {
            return retErrmsg;
        }

        public void setRetErrmsg(String retErrmsg) {
            this.retErrmsg = retErrmsg;
        }

        public Integer getCostTime() {
            return costTime;
        }

        public void setCostTime(Integer costTime) {
            this.costTime = costTime;
        }

        public String getWxnontaxstr() {
            return wxnontaxstr;
        }

        public void setWxnontaxstr(String wxnontaxstr) {
            this.wxnontaxstr = wxnontaxstr;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }

        public String getThirdResp() {
            return thirdResp;
        }

        public void setThirdResp(String thirdResp) {
            this.thirdResp = thirdResp;
        }

        public String getThirdRespData() {
            return thirdRespData;
        }

        public void setThirdRespData(String thirdRespData) {
            this.thirdRespData = thirdRespData;
        }
    }

    class WeChatNontaxgetorderRespNotifyHistory {
        /**
         * 第三方appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 第三方名字
         */
        @JsonProperty("name")
        private String name;
        /**
         * 通知详情（第一次和最后一次通知）
         */
        @JsonProperty("notify_detail")
        private List<WeChatNontaxgetorderRespNotifyHistoryNotifyDetail> notifyDetail;
        /**
         * 通知次数
         */
        @JsonProperty("notify_cnt")
        private Integer notifyCnt;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatNontaxgetorderRespNotifyHistoryNotifyDetail> getNotifyDetail() {
            return notifyDetail;
        }

        public void setNotifyDetail(List<WeChatNontaxgetorderRespNotifyHistoryNotifyDetail> notifyDetail) {
            this.notifyDetail = notifyDetail;
        }

        public Integer getNotifyCnt() {
            return notifyCnt;
        }

        public void setNotifyCnt(Integer notifyCnt) {
            this.notifyCnt = notifyCnt;
        }
    }

    class WeChatNontaxgetorderResp extends WeChatBaseResp {
        /**
         * appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 用户标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 订单创建时间（时间戳，单位是秒）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 订单支付成功时间（时间戳，单位是秒）
         */
        @JsonProperty("pay_finish_time")
        private Integer payFinishTime;
        /**
         * 描述（服务名称）
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 总金额(单位是分)
         */
        @JsonProperty("fee")
        private Integer fee;
        /**
         * 币种1：人民币2：美元
         */
        @JsonProperty("fee_type")
        private Integer feeType;
        /**
         * 支付交易单号
         */
        @JsonProperty("trans_id")
        private String transId;
        /**
         * 订单总状态1：还没支付;3或4：支付成功;5：已退款;6：退款中;1
         * 2：超时未支付订单自动关闭（若部分退款只退了一部分金额，订
         * 单总状态不会变，只有全部退完总状态才会变成已退款）
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 银行id（由微信非税平台分配的全局唯一id）
         */
        @JsonProperty("bank_id")
        private String bankId;
        /**
         * 银行名称
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 银行账号
         */
        @JsonProperty("bank_account")
        private String bankAccount;
        /**
         * 退款完成时间（时间戳，单位是秒）
         */
        @JsonProperty("refund_finish_time")
        private Integer refundFinishTime;
        /**
         * 退款原因
         */
        @JsonProperty("refund_reason")
        private String refundReason;
        /**
         * 退款订单号
         */
        @JsonProperty("refund_order_id")
        private String refundOrderId;
        /**
         * 退款时传入的外部单号
         */
        @JsonProperty("refund_out_id")
        private String refundOutId;
        /**
         * 缴费通知书编号（根据下单请求的参数返回）
         */
        @JsonProperty("payment_notice_no")
        private String paymentNoticeNo;
        /**
         * 订单号。（根据下单请求的参数返回）
         */
        @JsonProperty("order_no")
        private String orderNo;
        /**
         * 执收单位编码
         */
        @JsonProperty("department_code")
        private String departmentCode;
        /**
         * 执收单位名称
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 通知书类型
         */
        @JsonProperty("payment_notice_type")
        private Integer paymentNoticeType;
        /**
         * 行政区划代码
         */
        @JsonProperty("region_code")
        private String regionCode;
        /**
         * 缴费子项目详情
         */
        @JsonProperty("items")
        private List<WeChatNontaxgetorderRespItems> items;
        /**
         * 票据类型编码
         */
        @JsonProperty("bill_type_code")
        private String billTypeCode;
        /**
         * 票据号码
         */
        @JsonProperty("bill_no")
        private String billNo;
        /**
         * 应收款信息来源，1：财政2：委办局
         */
        @JsonProperty("payment_info_source")
        private Integer paymentInfoSource;
        /**
         * 部分退款信息
         */
        @JsonProperty("partial_refund_info")
        private WeChatNontaxgetorderRespPartialRefundInfo partialRefundInfo;
        /**
         * 通知历史
         */
        @JsonProperty("notify_history")
        private List<WeChatNontaxgetorderRespNotifyHistory> notifyHistory;
        /**
         * 场景。"biz":微信公众号"ctiyservice":城市服务"miniprogram":
         * 小程序"offline":线下二维码"pc":pc机"app":手机app"other":其
         * 它
         */
        @JsonProperty("scene")
        private String scene;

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

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getPayFinishTime() {
            return payFinishTime;
        }

        public void setPayFinishTime(Integer payFinishTime) {
            this.payFinishTime = payFinishTime;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public Integer getFee() {
            return fee;
        }

        public void setFee(Integer fee) {
            this.fee = fee;
        }

        public Integer getFeeType() {
            return feeType;
        }

        public void setFeeType(Integer feeType) {
            this.feeType = feeType;
        }

        public String getTransId() {
            return transId;
        }

        public void setTransId(String transId) {
            this.transId = transId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getBankId() {
            return bankId;
        }

        public void setBankId(String bankId) {
            this.bankId = bankId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getBankAccount() {
            return bankAccount;
        }

        public void setBankAccount(String bankAccount) {
            this.bankAccount = bankAccount;
        }

        public Integer getRefundFinishTime() {
            return refundFinishTime;
        }

        public void setRefundFinishTime(Integer refundFinishTime) {
            this.refundFinishTime = refundFinishTime;
        }

        public String getRefundReason() {
            return refundReason;
        }

        public void setRefundReason(String refundReason) {
            this.refundReason = refundReason;
        }

        public String getRefundOrderId() {
            return refundOrderId;
        }

        public void setRefundOrderId(String refundOrderId) {
            this.refundOrderId = refundOrderId;
        }

        public String getRefundOutId() {
            return refundOutId;
        }

        public void setRefundOutId(String refundOutId) {
            this.refundOutId = refundOutId;
        }

        public String getPaymentNoticeNo() {
            return paymentNoticeNo;
        }

        public void setPaymentNoticeNo(String paymentNoticeNo) {
            this.paymentNoticeNo = paymentNoticeNo;
        }

        public String getOrderNo() {
            return orderNo;
        }

        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }

        public String getDepartmentCode() {
            return departmentCode;
        }

        public void setDepartmentCode(String departmentCode) {
            this.departmentCode = departmentCode;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public Integer getPaymentNoticeType() {
            return paymentNoticeType;
        }

        public void setPaymentNoticeType(Integer paymentNoticeType) {
            this.paymentNoticeType = paymentNoticeType;
        }

        public String getRegionCode() {
            return regionCode;
        }

        public void setRegionCode(String regionCode) {
            this.regionCode = regionCode;
        }

        public List<WeChatNontaxgetorderRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatNontaxgetorderRespItems> items) {
            this.items = items;
        }

        public String getBillTypeCode() {
            return billTypeCode;
        }

        public void setBillTypeCode(String billTypeCode) {
            this.billTypeCode = billTypeCode;
        }

        public String getBillNo() {
            return billNo;
        }

        public void setBillNo(String billNo) {
            this.billNo = billNo;
        }

        public Integer getPaymentInfoSource() {
            return paymentInfoSource;
        }

        public void setPaymentInfoSource(Integer paymentInfoSource) {
            this.paymentInfoSource = paymentInfoSource;
        }

        public WeChatNontaxgetorderRespPartialRefundInfo getPartialRefundInfo() {
            return partialRefundInfo;
        }

        public void setPartialRefundInfo(WeChatNontaxgetorderRespPartialRefundInfo partialRefundInfo) {
            this.partialRefundInfo = partialRefundInfo;
        }

        public List<WeChatNontaxgetorderRespNotifyHistory> getNotifyHistory() {
            return notifyHistory;
        }

        public void setNotifyHistory(List<WeChatNontaxgetorderRespNotifyHistory> notifyHistory) {
            this.notifyHistory = notifyHistory;
        }

        public String getScene() {
            return scene;
        }

        public void setScene(String scene) {
            this.scene = scene;
        }
    }
}
