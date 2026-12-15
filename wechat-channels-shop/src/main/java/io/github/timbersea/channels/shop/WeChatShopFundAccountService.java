package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 资金账户接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopFundAccountService {

    /**
     * 获取账户余额
     * 接口英文名：getbalance
     * 可通过该接口获取账户余额
     */
    @POST("channels/ec/funds/getbalance")
    WeChatGetbalanceResp getbalance();

    /**
     * 获取结算账户
     * 接口英文名：getbankacct
     * 可通过该接口获取结算账户
     */
    @POST("channels/ec/funds/getbankacct")
    WeChatGetbankacctResp getbankacct();

    /**
     * 获取资金流水详情
     * 接口英文名：getfundsflowdetail
     * 可通过该接口获取资金流水详情
     */
    @POST("channels/ec/funds/getfundsflowdetail")
    WeChatGetfundsflowdetailResp getfundsflowdetail(
            @Body WeChatGetfundsflowdetailReq req);

    /**
     * 获取资金流水列表
     * 接口英文名：getfundsflowlist
     * 可通过该接口获取资金流水列表。当日资金流水出账时间为次日16点后，先用后付订单需用户确认收货自动付款后才会产生资金流水。
     */
    @POST("channels/ec/funds/getfundsflowlist")
    WeChatGetfundsflowlistResp getfundsflowlist(
            @Body WeChatGetfundsflowlistReq req);

    /**
     * 获取提现记录
     * 接口英文名：getwithdrawdetail
     * 可通过该接口获取提现记录
     */
    @POST("channels/ec/funds/getwithdrawdetail")
    WeChatGetwithdrawdetailResp getwithdrawdetail(
            @Body WeChatGetwithdrawdetailReq req);

    /**
     * 获取提现记录列表
     * 接口英文名：getwithdrawlist
     * 可通过该接口获取提现记录列表
     */
    @POST("channels/ec/funds/getwithdrawlist")
    WeChatGetwithdrawlistResp getwithdrawlist(
            @Body WeChatGetwithdrawlistReq req);

    /**
     * 修改结算账户
     * 接口英文名：setbankacct
     * 可通过该接口修改结算账户 相关事件通知：[结算账户变更回调](/doc/store/shop/notify/funds_callback/channels_ec_acct_notify)
     */
    @POST("channels/ec/funds/setbankacct")
    WeChatSetbankacctResp setbankacct(
            @Body WeChatSetbankacctReq req);

    /**
     * 商户提现
     * 接口英文名：submitwithdraw
     * 可通过该接口进行商户提现 相关事件回调：
     */
    @POST("channels/ec/funds/submitwithdraw")
    WeChatSubmitwithdrawResp submitwithdraw(
            @Body WeChatSubmitwithdrawReq req);

    /**
     * 查询订单流水列表
     * 接口英文名：listorderflow
     * 可通过该接口可获取订单的结算信息列表
     */
    @POST("channels/ec/funds/listorderflow")
    WeChatListorderflowResp listorderflow(
            @Body WeChatListorderflowReq req);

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

    class WeChatGetbalanceResp extends WeChatBaseResp {
        /**
         * 可提现余额
         */
        @JsonProperty("available_amount")
        private Integer availableAmount;
        /**
         * 待结算余额
         */
        @JsonProperty("pending_amount")
        private Integer pendingAmount;
        /**
         * 二级商户号
         */
        @JsonProperty("sub_mchid")
        private String subMchid;

        public Integer getAvailableAmount() {
            return availableAmount;
        }

        public void setAvailableAmount(Integer availableAmount) {
            this.availableAmount = availableAmount;
        }

        public Integer getPendingAmount() {
            return pendingAmount;
        }

        public void setPendingAmount(Integer pendingAmount) {
            this.pendingAmount = pendingAmount;
        }

        public String getSubMchid() {
            return subMchid;
        }

        public void setSubMchid(String subMchid) {
            this.subMchid = subMchid;
        }
    }

    class WeChatGetbankacctRespAccountInfo {
        /**
         * 账户类型
         */
        @JsonProperty("bank_account_type")
        private String bankAccountType;
        /**
         * 开户银行
         */
        @JsonProperty("account_bank")
        private String accountBank;
        /**
         * 开户银行省市编码
         */
        @JsonProperty("bank_address_code")
        private String bankAddressCode;
        /**
         * 开户银行联行号
         */
        @JsonProperty("bank_branch_id")
        private String bankBranchId;
        /**
         * 开户银行全称
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 银行账号
         */
        @JsonProperty("account_number")
        private String accountNumber;
        /**
         * 账户名称
         */
        @JsonProperty("account_name")
        private String accountName;

        public String getBankAccountType() {
            return bankAccountType;
        }

        public void setBankAccountType(String bankAccountType) {
            this.bankAccountType = bankAccountType;
        }

        public String getAccountBank() {
            return accountBank;
        }

        public void setAccountBank(String accountBank) {
            this.accountBank = accountBank;
        }

        public String getBankAddressCode() {
            return bankAddressCode;
        }

        public void setBankAddressCode(String bankAddressCode) {
            this.bankAddressCode = bankAddressCode;
        }

        public String getBankBranchId() {
            return bankBranchId;
        }

        public void setBankBranchId(String bankBranchId) {
            this.bankBranchId = bankBranchId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public String getAccountName() {
            return accountName;
        }

        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }
    }

    class WeChatGetbankacctResp extends WeChatBaseResp {
        /**
         * account_info
         */
        @JsonProperty("account_info")
        private WeChatGetbankacctRespAccountInfo accountInfo;

        public WeChatGetbankacctRespAccountInfo getAccountInfo() {
            return accountInfo;
        }

        public void setAccountInfo(WeChatGetbankacctRespAccountInfo accountInfo) {
            this.accountInfo = accountInfo;
        }
    }

    class WeChatGetfundsflowdetailReq {
        /**
         * 流水id，可通过获取资金流水列表获取
         */
        @JsonProperty("flow_id")
        private String flowId;

        public String getFlowId() {
            return flowId;
        }

        public void setFlowId(String flowId) {
            this.flowId = flowId;
        }
    }

    class WeChatGetfundsflowdetailRespFundsFlowRelatedInfoList {
        /**
         * 关联类型, 1 订单， 2售后，3 提现，4 运费险， 5 服务保障，
         * 6 送礼物, 7 群送礼关联订单号列表, 8 同城配送门店 id，12 平
         * 台补贴
         */
        @JsonProperty("related_type")
        private Integer relatedType;
        /**
         * 关联订单号
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 关联售后单号
         */
        @JsonProperty("aftersale_id")
        private String aftersaleId;
        /**
         * 关联提现单号
         */
        @JsonProperty("withdraw_id")
        private String withdrawId;
        /**
         * 记账时间
         */
        @JsonProperty("bookkeeping_time")
        private String bookkeepingTime;
        /**
         * 关联运费险单号
         */
        @JsonProperty("insurance_id")
        private String insuranceId;
        /**
         * 关联支付单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 关联保障单号
         */
        @JsonProperty("guarantee_id")
        private Integer guaranteeId;
        /**
         * 关联礼物单号
         */
        @JsonProperty("present_id")
        private Integer presentId;
        /**
         * 群送礼关联订单号列表（群礼物与订单之间是一对多关系，因此多
         * 个订单号通过","来分隔）
         */
        @JsonProperty("group_present_sub_order_id_list")
        private String groupPresentSubOrderIdList;
        /**
         * 同城配送门店 id
         */
        @JsonProperty("intra_city_shop_id")
        private Integer intraCityShopId;

        public Integer getRelatedType() {
            return relatedType;
        }

        public void setRelatedType(Integer relatedType) {
            this.relatedType = relatedType;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getAftersaleId() {
            return aftersaleId;
        }

        public void setAftersaleId(String aftersaleId) {
            this.aftersaleId = aftersaleId;
        }

        public String getWithdrawId() {
            return withdrawId;
        }

        public void setWithdrawId(String withdrawId) {
            this.withdrawId = withdrawId;
        }

        public String getBookkeepingTime() {
            return bookkeepingTime;
        }

        public void setBookkeepingTime(String bookkeepingTime) {
            this.bookkeepingTime = bookkeepingTime;
        }

        public String getInsuranceId() {
            return insuranceId;
        }

        public void setInsuranceId(String insuranceId) {
            this.insuranceId = insuranceId;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public Integer getGuaranteeId() {
            return guaranteeId;
        }

        public void setGuaranteeId(Integer guaranteeId) {
            this.guaranteeId = guaranteeId;
        }

        public Integer getPresentId() {
            return presentId;
        }

        public void setPresentId(Integer presentId) {
            this.presentId = presentId;
        }

        public String getGroupPresentSubOrderIdList() {
            return groupPresentSubOrderIdList;
        }

        public void setGroupPresentSubOrderIdList(String groupPresentSubOrderIdList) {
            this.groupPresentSubOrderIdList = groupPresentSubOrderIdList;
        }

        public Integer getIntraCityShopId() {
            return intraCityShopId;
        }

        public void setIntraCityShopId(Integer intraCityShopId) {
            this.intraCityShopId = intraCityShopId;
        }
    }

    class WeChatGetfundsflowdetailRespFundsFlow {
        /**
         * 流水id
         */
        @JsonProperty("flow_id")
        private String flowId;
        /**
         * 资金类型
         */
        @JsonProperty("funds_type")
        private Integer fundsType;
        /**
         * 流水类型, 1 收入，2 支出
         */
        @JsonProperty("flow_type")
        private Integer flowType;
        /**
         * 流水金额
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 余额
         */
        @JsonProperty("balance")
        private Integer balance;
        /**
         * 流水关联信息
         */
        @JsonProperty("related_info_list")
        private List<WeChatGetfundsflowdetailRespFundsFlowRelatedInfoList> relatedInfoList;
        /**
         * 记账时间
         */
        @JsonProperty("bookkeeping_time")
        private String bookkeepingTime;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 资金类型描述
         */
        @JsonProperty("funds_type_desc")
        private String fundsTypeDesc;

        public String getFlowId() {
            return flowId;
        }

        public void setFlowId(String flowId) {
            this.flowId = flowId;
        }

        public Integer getFundsType() {
            return fundsType;
        }

        public void setFundsType(Integer fundsType) {
            this.fundsType = fundsType;
        }

        public Integer getFlowType() {
            return flowType;
        }

        public void setFlowType(Integer flowType) {
            this.flowType = flowType;
        }

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public Integer getBalance() {
            return balance;
        }

        public void setBalance(Integer balance) {
            this.balance = balance;
        }

        public List<WeChatGetfundsflowdetailRespFundsFlowRelatedInfoList> getRelatedInfoList() {
            return relatedInfoList;
        }

        public void setRelatedInfoList(List<WeChatGetfundsflowdetailRespFundsFlowRelatedInfoList> relatedInfoList) {
            this.relatedInfoList = relatedInfoList;
        }

        public String getBookkeepingTime() {
            return bookkeepingTime;
        }

        public void setBookkeepingTime(String bookkeepingTime) {
            this.bookkeepingTime = bookkeepingTime;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getFundsTypeDesc() {
            return fundsTypeDesc;
        }

        public void setFundsTypeDesc(String fundsTypeDesc) {
            this.fundsTypeDesc = fundsTypeDesc;
        }
    }

    class WeChatGetfundsflowdetailResp extends WeChatBaseResp {
        /**
         * 流水信息
         */
        @JsonProperty("funds_flow")
        private WeChatGetfundsflowdetailRespFundsFlow fundsFlow;

        public WeChatGetfundsflowdetailRespFundsFlow getFundsFlow() {
            return fundsFlow;
        }

        public void setFundsFlow(WeChatGetfundsflowdetailRespFundsFlow fundsFlow) {
            this.fundsFlow = fundsFlow;
        }
    }

    class WeChatGetfundsflowlistReq {
        /**
         * 页码，从1开始
         * 非必填
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 页数，不填默认为10
         * 非必填
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 分页参数，翻页时写入上一页返回的next_key(page为上一页加一
         * ，并且page_size与上一页相同的时候才生效)，page * page_size
         * >= 10000时必填
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 流水产生的开始时间，uinx时间戳
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 流水产生的结束时间，unix时间戳。当日资金流水出账时间为次日
         * 16点后，因此16点前end_time最大值为前1天的0点0分0秒，16点后
         * end_time最大值为当天0点0分0秒。如果end_time超过最大值将按
         * 最大值进行查询。
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 支付单号
         * 非必填
         */
        @JsonProperty("transaction_id")
        private String transactionId;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public Integer getStartTime() {
            return startTime;
        }

        public void setStartTime(Integer startTime) {
            this.startTime = startTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
    }

    class WeChatGetfundsflowlistResp extends WeChatBaseResp {
        /**
         * 流水单号列表
         */
        @JsonProperty("flow_ids")
        private List<Integer> flowIds;
        /**
         * 是否还有下一页
         */
        @JsonProperty("has_more")
        private Boolean hasMore;
        /**
         * 分页参数，深翻页时使用
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<Integer> getFlowIds() {
            return flowIds;
        }

        public void setFlowIds(List<Integer> flowIds) {
            this.flowIds = flowIds;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetwithdrawdetailReq {
        /**
         * 提现单号，可从获取提现记录列表接口获取
         */
        @JsonProperty("withdraw_id")
        private String withdrawId;

        public String getWithdrawId() {
            return withdrawId;
        }

        public void setWithdrawId(String withdrawId) {
            this.withdrawId = withdrawId;
        }
    }

    class WeChatGetwithdrawdetailResp extends WeChatBaseResp {
        /**
         * 金额（分）
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 失败原因
         */
        @JsonProperty("reason")
        private String reason;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 银行附言
         */
        @JsonProperty("bank_memo")
        private String bankMemo;
        /**
         * 银行名称
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 银行账户
         */
        @JsonProperty("bank_num")
        private String bankNum;
        /**
         * 提现状态
         */
        @JsonProperty("status")
        private String status;

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getBankMemo() {
            return bankMemo;
        }

        public void setBankMemo(String bankMemo) {
            this.bankMemo = bankMemo;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getBankNum() {
            return bankNum;
        }

        public void setBankNum(String bankNum) {
            this.bankNum = bankNum;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    class WeChatGetwithdrawlistReq {
        /**
         * 页码
         */
        @JsonProperty("page_num")
        private Integer pageNum;
        /**
         * 每页大小
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 开始时间
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;

        public Integer getPageNum() {
            return pageNum;
        }

        public void setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public Integer getStartTime() {
            return startTime;
        }

        public void setStartTime(Integer startTime) {
            this.startTime = startTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }
    }

    class WeChatGetwithdrawlistResp extends WeChatBaseResp {
        /**
         * 提现单号列表
         */
        @JsonProperty("withdraw_ids")
        private List<Integer> withdrawIds;
        /**
         * 提现单号总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<Integer> getWithdrawIds() {
            return withdrawIds;
        }

        public void setWithdrawIds(List<Integer> withdrawIds) {
            this.withdrawIds = withdrawIds;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatSetbankacctReqAccountInfo {
        /**
         * 账户类型,企业类型只能绑定对公账户，个体工商户可以绑定对公
         * 或者对私账户
         */
        @JsonProperty("bank_account_type")
        private String bankAccountType;
        /**
         * 开户银行（获取开户银行, 搜索银行列表)
         */
        @JsonProperty("account_bank")
        private String accountBank;
        /**
         * 开户银行省市编码（获取城市列表）
         */
        @JsonProperty("bank_address_code")
        private String bankAddressCode;
        /**
         * 开户银行联行号(获取支行联号)
         * 非必填
         */
        @JsonProperty("bank_branch_id")
        private String bankBranchId;
        /**
         * 开户银行全称（若开户银行为“其他银行”，则需二选一填写“开
         * 户银行全称（含支行）”或“开户银行联行号”）(获取支行信息)
         * )
         * 非必填
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 银行账号
         */
        @JsonProperty("account_number")
        private String accountNumber;
        /**
         * 开户银行名称前端展示值（为空时默认用account_bank字段）
         * 非必填
         */
        @JsonProperty("account_bank4show")
        private String accountBank4show;
        /**
         * 账户名称，需要修改结算账户名称的时候传入，对公账户需要与公
         * 司名称一致，对私账户需要与法人姓名一致
         * 非必填
         */
        @JsonProperty("account_name")
        private String accountName;

        public String getBankAccountType() {
            return bankAccountType;
        }

        public void setBankAccountType(String bankAccountType) {
            this.bankAccountType = bankAccountType;
        }

        public String getAccountBank() {
            return accountBank;
        }

        public void setAccountBank(String accountBank) {
            this.accountBank = accountBank;
        }

        public String getBankAddressCode() {
            return bankAddressCode;
        }

        public void setBankAddressCode(String bankAddressCode) {
            this.bankAddressCode = bankAddressCode;
        }

        public String getBankBranchId() {
            return bankBranchId;
        }

        public void setBankBranchId(String bankBranchId) {
            this.bankBranchId = bankBranchId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public String getAccountBank4show() {
            return accountBank4show;
        }

        public void setAccountBank4show(String accountBank4show) {
            this.accountBank4show = accountBank4show;
        }

        public String getAccountName() {
            return accountName;
        }

        public void setAccountName(String accountName) {
            this.accountName = accountName;
        }
    }

    class WeChatSetbankacctReq {
        /**
         * account_info
         */
        @JsonProperty("account_info")
        private WeChatSetbankacctReqAccountInfo accountInfo;

        public WeChatSetbankacctReqAccountInfo getAccountInfo() {
            return accountInfo;
        }

        public void setAccountInfo(WeChatSetbankacctReqAccountInfo accountInfo) {
            this.accountInfo = accountInfo;
        }
    }

    class WeChatSetbankacctResp extends WeChatBaseResp {
    }

    class WeChatSubmitwithdrawReq {
        /**
         * 提现金额（单位：分）
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 提现备注
         * 非必填
         */
        @JsonProperty("remark")
        private String remark;
        /**
         * 银行附言
         * 非必填
         */
        @JsonProperty("bank_memo")
        private String bankMemo;

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getBankMemo() {
            return bankMemo;
        }

        public void setBankMemo(String bankMemo) {
            this.bankMemo = bankMemo;
        }
    }

    class WeChatSubmitwithdrawResp extends WeChatBaseResp {
        /**
         * 二维码ticket,可用于获取二维码和查询二维码状态
         */
        @JsonProperty("withdraw_id")
        private String withdrawId;
        /**
         * 提现单号
         */
        @JsonProperty("qrcode_ticket")
        private String qrcodeTicket;

        public String getWithdrawId() {
            return withdrawId;
        }

        public void setWithdrawId(String withdrawId) {
            this.withdrawId = withdrawId;
        }

        public String getQrcodeTicket() {
            return qrcodeTicket;
        }

        public void setQrcodeTicket(String qrcodeTicket) {
            this.qrcodeTicket = qrcodeTicket;
        }
    }

    class WeChatListorderflowReqPaginationInfo {
        /**
         * 页大小, 最大值100
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 偏移量
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 是否使用分页上下文，可以保证翻页的过程中订单不会遗漏和重复
         * ，此时 offset 不生效。
         * 非必填
         */
        @JsonProperty("use_page_ctx")
        private Boolean usePageCtx;
        /**
         * 分页上下文，每次翻页传入上一页回参的 page_ctx，第一页可不
         * 传或者传空字符串
         * 非必填
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Boolean getUsePageCtx() {
            return usePageCtx;
        }

        public void setUsePageCtx(Boolean usePageCtx) {
            this.usePageCtx = usePageCtx;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatListorderflowReqOrderCreateTimeRange {
        /**
         * 起始时间，闭区间
         * 非必填
         */
        @JsonProperty("begin")
        private String begin;
        /**
         * 结束时间，开区间
         * 非必填
         */
        @JsonProperty("end")
        private String end;

        public String getBegin() {
            return begin;
        }

        public void setBegin(String begin) {
            this.begin = begin;
        }

        public String getEnd() {
            return end;
        }

        public void setEnd(String end) {
            this.end = end;
        }
    }

    class WeChatListorderflowReq {
        /**
         * 订单结算状态
         */
        @JsonProperty("order_settle_state")
        private Integer orderSettleState;
        /**
         * 订单状态
         * 非必填
         */
        @JsonProperty("order_state")
        private Integer orderState;
        /**
         * 订单支付方式
         * 非必填
         */
        @JsonProperty("order_pay_method")
        private Integer orderPayMethod;
        /**
         * 指定订单id查询
         * 非必填
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 分页信息
         * 非必填
         */
        @JsonProperty("pagination_info")
        private WeChatListorderflowReqPaginationInfo paginationInfo;
        /**
         * 订单创建时间范围
         * 非必填
         */
        @JsonProperty("order_create_time_range")
        private WeChatListorderflowReqOrderCreateTimeRange orderCreateTimeRange;

        public Integer getOrderSettleState() {
            return orderSettleState;
        }

        public void setOrderSettleState(Integer orderSettleState) {
            this.orderSettleState = orderSettleState;
        }

        public Integer getOrderState() {
            return orderState;
        }

        public void setOrderState(Integer orderState) {
            this.orderState = orderState;
        }

        public Integer getOrderPayMethod() {
            return orderPayMethod;
        }

        public void setOrderPayMethod(Integer orderPayMethod) {
            this.orderPayMethod = orderPayMethod;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public WeChatListorderflowReqPaginationInfo getPaginationInfo() {
            return paginationInfo;
        }

        public void setPaginationInfo(WeChatListorderflowReqPaginationInfo paginationInfo) {
            this.paginationInfo = paginationInfo;
        }

        public WeChatListorderflowReqOrderCreateTimeRange getOrderCreateTimeRange() {
            return orderCreateTimeRange;
        }

        public void setOrderCreateTimeRange(WeChatListorderflowReqOrderCreateTimeRange orderCreateTimeRange) {
            this.orderCreateTimeRange = orderCreateTimeRange;
        }
    }

    class WeChatListorderflowRespDataListProductListParamList {
        /**
         * 规格名称
         */
        @JsonProperty("key")
        private String key;
        /**
         * 规格值
         */
        @JsonProperty("value")
        private String value;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

    class WeChatListorderflowRespDataListProductList {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品规格列表
         */
        @JsonProperty("param_list")
        private List<WeChatListorderflowRespDataListProductListParamList> paramList;
        /**
         * 商品销售价格,单位分
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 商品数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 商品名称
         */
        @JsonProperty("product_name")
        private String productName;
        /**
         * 是否赠品
         */
        @JsonProperty("is_gift")
        private Boolean isGift;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public List<WeChatListorderflowRespDataListProductListParamList> getParamList() {
            return paramList;
        }

        public void setParamList(List<WeChatListorderflowRespDataListProductListParamList> paramList) {
            this.paramList = paramList;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public Boolean getIsGift() {
            return isGift;
        }

        public void setIsGift(Boolean isGift) {
            this.isGift = isGift;
        }
    }

    class WeChatListorderflowRespDataListPostSettlementExpense {
        /**
         * 买家退款
         */
        @JsonProperty("buyer_refund_amount")
        private Integer buyerRefundAmount;
        /**
         * 平台优惠退款金额
         */
        @JsonProperty("platform_discount_refund_amount")
        private Integer platformDiscountRefundAmount;
        /**
         * 达人退款金额
         */
        @JsonProperty("promoter_refund_amount")
        private Integer promoterRefundAmount;
        /**
         * 运费险保费
         */
        @JsonProperty("freight_insurance_make_up_amount")
        private Integer freightInsuranceMakeUpAmount;
        /**
         * 运费险补缴本单结算状态
         */
        @JsonProperty("freight_insurance_make_up_settle_state")
        private Integer freightInsuranceMakeUpSettleState;
        /**
         * 运费险补缴本单的订单id
         */
        @JsonProperty("freight_insurance_make_up_order_id")
        private Integer freightInsuranceMakeUpOrderId;

        public Integer getBuyerRefundAmount() {
            return buyerRefundAmount;
        }

        public void setBuyerRefundAmount(Integer buyerRefundAmount) {
            this.buyerRefundAmount = buyerRefundAmount;
        }

        public Integer getPlatformDiscountRefundAmount() {
            return platformDiscountRefundAmount;
        }

        public void setPlatformDiscountRefundAmount(Integer platformDiscountRefundAmount) {
            this.platformDiscountRefundAmount = platformDiscountRefundAmount;
        }

        public Integer getPromoterRefundAmount() {
            return promoterRefundAmount;
        }

        public void setPromoterRefundAmount(Integer promoterRefundAmount) {
            this.promoterRefundAmount = promoterRefundAmount;
        }

        public Integer getFreightInsuranceMakeUpAmount() {
            return freightInsuranceMakeUpAmount;
        }

        public void setFreightInsuranceMakeUpAmount(Integer freightInsuranceMakeUpAmount) {
            this.freightInsuranceMakeUpAmount = freightInsuranceMakeUpAmount;
        }

        public Integer getFreightInsuranceMakeUpSettleState() {
            return freightInsuranceMakeUpSettleState;
        }

        public void setFreightInsuranceMakeUpSettleState(Integer freightInsuranceMakeUpSettleState) {
            this.freightInsuranceMakeUpSettleState = freightInsuranceMakeUpSettleState;
        }

        public Integer getFreightInsuranceMakeUpOrderId() {
            return freightInsuranceMakeUpOrderId;
        }

        public void setFreightInsuranceMakeUpOrderId(Integer freightInsuranceMakeUpOrderId) {
            this.freightInsuranceMakeUpOrderId = freightInsuranceMakeUpOrderId;
        }
    }

    class WeChatListorderflowRespDataListSupplierPlatformCommission {
        /**
         * (预计)结算金额
         */
        @JsonProperty("settle_amount")
        private Integer settleAmount;
        /**
         * (预计)结算时间,单位(s)
         */
        @JsonProperty("settle_time")
        private Integer settleTime;
        /**
         * 结算状态
         */
        @JsonProperty("settle_state")
        private Integer settleState;

        public Integer getSettleAmount() {
            return settleAmount;
        }

        public void setSettleAmount(Integer settleAmount) {
            this.settleAmount = settleAmount;
        }

        public Integer getSettleTime() {
            return settleTime;
        }

        public void setSettleTime(Integer settleTime) {
            this.settleTime = settleTime;
        }

        public Integer getSettleState() {
            return settleState;
        }

        public void setSettleState(Integer settleState) {
            this.settleState = settleState;
        }
    }

    class WeChatListorderflowRespDataList {
        /**
         * 订单id
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 订单状态
         */
        @JsonProperty("order_state")
        private Integer orderState;
        /**
         * 订单结算状态
         */
        @JsonProperty("order_settle_state")
        private Integer orderSettleState;
        /**
         * 订单创建时间,单位(s)
         */
        @JsonProperty("order_create_time")
        private Integer orderCreateTime;
        /**
         * 订单支付时间,单位(s)
         */
        @JsonProperty("order_paid_time")
        private Integer orderPaidTime;
        /**
         * 订单支付方式
         */
        @JsonProperty("order_pay_method")
        private Integer orderPayMethod;
        /**
         * 订单类型
         */
        @JsonProperty("order_type")
        private Integer orderType;
        /**
         * 商户实收金额,单位(分)
         */
        @JsonProperty("mch_received_amount")
        private Integer mchReceivedAmount;
        /**
         * 支出金额,单位(分)
         */
        @JsonProperty("expense_amount")
        private Integer expenseAmount;
        /**
         * (预计)结算金额,单位(分)
         */
        @JsonProperty("mch_settle_amount")
        private Integer mchSettleAmount;
        /**
         * (预计)商家货款结算时间
         */
        @JsonProperty("mch_settle_time")
        private Integer mchSettleTime;
        /**
         * 商品列表
         */
        @JsonProperty("product_list")
        private List<WeChatListorderflowRespDataListProductList> productList;
        /**
         * 商品总金额,单位(分)
         */
        @JsonProperty("product_total_amount")
        private Integer productTotalAmount;
        /**
         * 运费金额,单位(分)
         */
        @JsonProperty("freight_amount")
        private Integer freightAmount;
        /**
         * 改价金额,单位(分)
         */
        @JsonProperty("change_down_price")
        private Integer changeDownPrice;
        /**
         * 商户优惠金额,单位(分)
         */
        @JsonProperty("mch_discount_amount")
        private Integer mchDiscountAmount;
        /**
         * 积分抵扣金额,单位(分)
         */
        @JsonProperty("score_discount_amount")
        private Integer scoreDiscountAmount;
        /**
         * 用户实付金额,单位(分)
         */
        @JsonProperty("buyer_paid_amount")
        private Integer buyerPaidAmount;
        /**
         * 达人优惠金额,单位(分)
         */
        @JsonProperty("promoter_discount_amount")
        private Integer promoterDiscountAmount;
        /**
         * 平台优惠金额,单位(分)
         */
        @JsonProperty("platform_discount_amount")
        private Integer platformDiscountAmount;
        /**
         * 国家补贴金额,单位(分)
         */
        @JsonProperty("national_subsidy_discount_amount")
        private Integer nationalSubsidyDiscountAmount;
        /**
         * 补交运费
         */
        @JsonProperty("freight_make_up_amount")
        private Integer freightMakeUpAmount;
        /**
         * 跨店优惠金额,单位(分)
         */
        @JsonProperty("cross_shop_discount_amount")
        private Integer crossShopDiscountAmount;
        /**
         * 用户退款金额,单位(分)
         */
        @JsonProperty("buyer_refund_amount")
        private Integer buyerRefundAmount;
        /**
         * (预计)平台优惠退款金额,单位(分)
         */
        @JsonProperty("platform_discount_refund_amount")
        private Integer platformDiscountRefundAmount;
        /**
         * 达人优惠退款金额,单位(分)
         */
        @JsonProperty("promoter_discount_refund_amount")
        private Integer promoterDiscountRefundAmount;
        /**
         * 原技术服务费,单位(分)
         */
        @JsonProperty("original_platform_commission_amount")
        private Integer originalPlatformCommissionAmount;
        /**
         * (预计)技术服务费,单位(分)
         */
        @JsonProperty("platform_commission_amount")
        private Integer platformCommissionAmount;
        /**
         * 运费险补贴减免技术服务费,单位(分)
         */
        @JsonProperty("freight_insurance_subsidy_amount")
        private Integer freightInsuranceSubsidyAmount;
        /**
         * (预计)机构服务费,单位(分)
         */
        @JsonProperty("supplier_commission_amount")
        private Integer supplierCommissionAmount;
        /**
         * 机构服务费结算状态
         */
        @JsonProperty("supplier_commission_settle_state")
        private Integer supplierCommissionSettleState;
        /**
         * (预计)达人服务费,单位(分)
         */
        @JsonProperty("promoter_commission_amount")
        private Integer promoterCommissionAmount;
        /**
         * 达人服务费结算状态
         */
        @JsonProperty("promoter_commission_settle_state")
        private Integer promoterCommissionSettleState;
        /**
         * (预计)运费险金额,单位(分)
         */
        @JsonProperty("freight_insurance_amount")
        private Integer freightInsuranceAmount;
        /**
         * 运费险结算状态
         */
        @JsonProperty("freight_insurance_settle_state")
        private Integer freightInsuranceSettleState;
        /**
         * 运费险补缴他单金额,单位(分)
         */
        @JsonProperty("freight_insurance_make_up_amount")
        private Integer freightInsuranceMakeUpAmount;
        /**
         * 运费险补缴他单订单id列表
         */
        @JsonProperty("freight_insurance_make_up_order_id_list")
        private List<Integer> freightInsuranceMakeUpOrderIdList;
        /**
         * (预计)技术服务费结算时间,单位(s)
         */
        @JsonProperty("platform_commission_settle_time")
        private Integer platformCommissionSettleTime;
        /**
         * (预计)达人服务费结算时间,单位(s)
         */
        @JsonProperty("promoter_commission_settle_time")
        private Integer promoterCommissionSettleTime;
        /**
         * (预计)机构服务费结算时间,单位(s)
         */
        @JsonProperty("supplier_commission_settle_time")
        private Integer supplierCommissionSettleTime;
        /**
         * (预计)运费险结算时间
         */
        @JsonProperty("freight_insurance_settle_time")
        private Integer freightInsuranceSettleTime;
        /**
         * (预计)运费险补缴他单结算时间
         */
        @JsonProperty("freight_insurance_make_up_settle_time")
        private Integer freightInsuranceMakeUpSettleTime;
        /**
         * 预付运费退回金额
         */
        @JsonProperty("pre_freight_refund_amount")
        private Integer preFreightRefundAmount;
        /**
         * 结算后支出
         */
        @JsonProperty("post_settlement_expense")
        private WeChatListorderflowRespDataListPostSettlementExpense postSettlementExpense;
        /**
         * 结算前退款
         */
        @JsonProperty("refund_before_settlement")
        private Integer refundBeforeSettlement;
        /**
         * 其他支出
         */
        @JsonProperty("other_expense_amount")
        private Integer otherExpenseAmount;
        /**
         * 平台服务费结算状态
         */
        @JsonProperty("platform_commission_settle_state")
        private Integer platformCommissionSettleState;
        /**
         * 运费险补缴他单结算状态
         */
        @JsonProperty("freight_insurance_make_up_settle_state")
        private Integer freightInsuranceMakeUpSettleState;
        /**
         * 同城配送门店id
         */
        @JsonProperty("intra_city_shop_id")
        private Integer intraCityShopId;
        /**
         * 供货商平台结算信息
         */
        @JsonProperty("supplier_platform_commission")
        private WeChatListorderflowRespDataListSupplierPlatformCommission supplierPlatformCommission;
        /**
         * 首次商家货款结算时间,单位(s)
         */
        @JsonProperty("first_mch_settle_time")
        private Integer firstMchSettleTime;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public Integer getOrderState() {
            return orderState;
        }

        public void setOrderState(Integer orderState) {
            this.orderState = orderState;
        }

        public Integer getOrderSettleState() {
            return orderSettleState;
        }

        public void setOrderSettleState(Integer orderSettleState) {
            this.orderSettleState = orderSettleState;
        }

        public Integer getOrderCreateTime() {
            return orderCreateTime;
        }

        public void setOrderCreateTime(Integer orderCreateTime) {
            this.orderCreateTime = orderCreateTime;
        }

        public Integer getOrderPaidTime() {
            return orderPaidTime;
        }

        public void setOrderPaidTime(Integer orderPaidTime) {
            this.orderPaidTime = orderPaidTime;
        }

        public Integer getOrderPayMethod() {
            return orderPayMethod;
        }

        public void setOrderPayMethod(Integer orderPayMethod) {
            this.orderPayMethod = orderPayMethod;
        }

        public Integer getOrderType() {
            return orderType;
        }

        public void setOrderType(Integer orderType) {
            this.orderType = orderType;
        }

        public Integer getMchReceivedAmount() {
            return mchReceivedAmount;
        }

        public void setMchReceivedAmount(Integer mchReceivedAmount) {
            this.mchReceivedAmount = mchReceivedAmount;
        }

        public Integer getExpenseAmount() {
            return expenseAmount;
        }

        public void setExpenseAmount(Integer expenseAmount) {
            this.expenseAmount = expenseAmount;
        }

        public Integer getMchSettleAmount() {
            return mchSettleAmount;
        }

        public void setMchSettleAmount(Integer mchSettleAmount) {
            this.mchSettleAmount = mchSettleAmount;
        }

        public Integer getMchSettleTime() {
            return mchSettleTime;
        }

        public void setMchSettleTime(Integer mchSettleTime) {
            this.mchSettleTime = mchSettleTime;
        }

        public List<WeChatListorderflowRespDataListProductList> getProductList() {
            return productList;
        }

        public void setProductList(List<WeChatListorderflowRespDataListProductList> productList) {
            this.productList = productList;
        }

        public Integer getProductTotalAmount() {
            return productTotalAmount;
        }

        public void setProductTotalAmount(Integer productTotalAmount) {
            this.productTotalAmount = productTotalAmount;
        }

        public Integer getFreightAmount() {
            return freightAmount;
        }

        public void setFreightAmount(Integer freightAmount) {
            this.freightAmount = freightAmount;
        }

        public Integer getChangeDownPrice() {
            return changeDownPrice;
        }

        public void setChangeDownPrice(Integer changeDownPrice) {
            this.changeDownPrice = changeDownPrice;
        }

        public Integer getMchDiscountAmount() {
            return mchDiscountAmount;
        }

        public void setMchDiscountAmount(Integer mchDiscountAmount) {
            this.mchDiscountAmount = mchDiscountAmount;
        }

        public Integer getScoreDiscountAmount() {
            return scoreDiscountAmount;
        }

        public void setScoreDiscountAmount(Integer scoreDiscountAmount) {
            this.scoreDiscountAmount = scoreDiscountAmount;
        }

        public Integer getBuyerPaidAmount() {
            return buyerPaidAmount;
        }

        public void setBuyerPaidAmount(Integer buyerPaidAmount) {
            this.buyerPaidAmount = buyerPaidAmount;
        }

        public Integer getPromoterDiscountAmount() {
            return promoterDiscountAmount;
        }

        public void setPromoterDiscountAmount(Integer promoterDiscountAmount) {
            this.promoterDiscountAmount = promoterDiscountAmount;
        }

        public Integer getPlatformDiscountAmount() {
            return platformDiscountAmount;
        }

        public void setPlatformDiscountAmount(Integer platformDiscountAmount) {
            this.platformDiscountAmount = platformDiscountAmount;
        }

        public Integer getNationalSubsidyDiscountAmount() {
            return nationalSubsidyDiscountAmount;
        }

        public void setNationalSubsidyDiscountAmount(Integer nationalSubsidyDiscountAmount) {
            this.nationalSubsidyDiscountAmount = nationalSubsidyDiscountAmount;
        }

        public Integer getFreightMakeUpAmount() {
            return freightMakeUpAmount;
        }

        public void setFreightMakeUpAmount(Integer freightMakeUpAmount) {
            this.freightMakeUpAmount = freightMakeUpAmount;
        }

        public Integer getCrossShopDiscountAmount() {
            return crossShopDiscountAmount;
        }

        public void setCrossShopDiscountAmount(Integer crossShopDiscountAmount) {
            this.crossShopDiscountAmount = crossShopDiscountAmount;
        }

        public Integer getBuyerRefundAmount() {
            return buyerRefundAmount;
        }

        public void setBuyerRefundAmount(Integer buyerRefundAmount) {
            this.buyerRefundAmount = buyerRefundAmount;
        }

        public Integer getPlatformDiscountRefundAmount() {
            return platformDiscountRefundAmount;
        }

        public void setPlatformDiscountRefundAmount(Integer platformDiscountRefundAmount) {
            this.platformDiscountRefundAmount = platformDiscountRefundAmount;
        }

        public Integer getPromoterDiscountRefundAmount() {
            return promoterDiscountRefundAmount;
        }

        public void setPromoterDiscountRefundAmount(Integer promoterDiscountRefundAmount) {
            this.promoterDiscountRefundAmount = promoterDiscountRefundAmount;
        }

        public Integer getOriginalPlatformCommissionAmount() {
            return originalPlatformCommissionAmount;
        }

        public void setOriginalPlatformCommissionAmount(Integer originalPlatformCommissionAmount) {
            this.originalPlatformCommissionAmount = originalPlatformCommissionAmount;
        }

        public Integer getPlatformCommissionAmount() {
            return platformCommissionAmount;
        }

        public void setPlatformCommissionAmount(Integer platformCommissionAmount) {
            this.platformCommissionAmount = platformCommissionAmount;
        }

        public Integer getFreightInsuranceSubsidyAmount() {
            return freightInsuranceSubsidyAmount;
        }

        public void setFreightInsuranceSubsidyAmount(Integer freightInsuranceSubsidyAmount) {
            this.freightInsuranceSubsidyAmount = freightInsuranceSubsidyAmount;
        }

        public Integer getSupplierCommissionAmount() {
            return supplierCommissionAmount;
        }

        public void setSupplierCommissionAmount(Integer supplierCommissionAmount) {
            this.supplierCommissionAmount = supplierCommissionAmount;
        }

        public Integer getSupplierCommissionSettleState() {
            return supplierCommissionSettleState;
        }

        public void setSupplierCommissionSettleState(Integer supplierCommissionSettleState) {
            this.supplierCommissionSettleState = supplierCommissionSettleState;
        }

        public Integer getPromoterCommissionAmount() {
            return promoterCommissionAmount;
        }

        public void setPromoterCommissionAmount(Integer promoterCommissionAmount) {
            this.promoterCommissionAmount = promoterCommissionAmount;
        }

        public Integer getPromoterCommissionSettleState() {
            return promoterCommissionSettleState;
        }

        public void setPromoterCommissionSettleState(Integer promoterCommissionSettleState) {
            this.promoterCommissionSettleState = promoterCommissionSettleState;
        }

        public Integer getFreightInsuranceAmount() {
            return freightInsuranceAmount;
        }

        public void setFreightInsuranceAmount(Integer freightInsuranceAmount) {
            this.freightInsuranceAmount = freightInsuranceAmount;
        }

        public Integer getFreightInsuranceSettleState() {
            return freightInsuranceSettleState;
        }

        public void setFreightInsuranceSettleState(Integer freightInsuranceSettleState) {
            this.freightInsuranceSettleState = freightInsuranceSettleState;
        }

        public Integer getFreightInsuranceMakeUpAmount() {
            return freightInsuranceMakeUpAmount;
        }

        public void setFreightInsuranceMakeUpAmount(Integer freightInsuranceMakeUpAmount) {
            this.freightInsuranceMakeUpAmount = freightInsuranceMakeUpAmount;
        }

        public List<Integer> getFreightInsuranceMakeUpOrderIdList() {
            return freightInsuranceMakeUpOrderIdList;
        }

        public void setFreightInsuranceMakeUpOrderIdList(List<Integer> freightInsuranceMakeUpOrderIdList) {
            this.freightInsuranceMakeUpOrderIdList = freightInsuranceMakeUpOrderIdList;
        }

        public Integer getPlatformCommissionSettleTime() {
            return platformCommissionSettleTime;
        }

        public void setPlatformCommissionSettleTime(Integer platformCommissionSettleTime) {
            this.platformCommissionSettleTime = platformCommissionSettleTime;
        }

        public Integer getPromoterCommissionSettleTime() {
            return promoterCommissionSettleTime;
        }

        public void setPromoterCommissionSettleTime(Integer promoterCommissionSettleTime) {
            this.promoterCommissionSettleTime = promoterCommissionSettleTime;
        }

        public Integer getSupplierCommissionSettleTime() {
            return supplierCommissionSettleTime;
        }

        public void setSupplierCommissionSettleTime(Integer supplierCommissionSettleTime) {
            this.supplierCommissionSettleTime = supplierCommissionSettleTime;
        }

        public Integer getFreightInsuranceSettleTime() {
            return freightInsuranceSettleTime;
        }

        public void setFreightInsuranceSettleTime(Integer freightInsuranceSettleTime) {
            this.freightInsuranceSettleTime = freightInsuranceSettleTime;
        }

        public Integer getFreightInsuranceMakeUpSettleTime() {
            return freightInsuranceMakeUpSettleTime;
        }

        public void setFreightInsuranceMakeUpSettleTime(Integer freightInsuranceMakeUpSettleTime) {
            this.freightInsuranceMakeUpSettleTime = freightInsuranceMakeUpSettleTime;
        }

        public Integer getPreFreightRefundAmount() {
            return preFreightRefundAmount;
        }

        public void setPreFreightRefundAmount(Integer preFreightRefundAmount) {
            this.preFreightRefundAmount = preFreightRefundAmount;
        }

        public WeChatListorderflowRespDataListPostSettlementExpense getPostSettlementExpense() {
            return postSettlementExpense;
        }

        public void setPostSettlementExpense(WeChatListorderflowRespDataListPostSettlementExpense postSettlementExpense) {
            this.postSettlementExpense = postSettlementExpense;
        }

        public Integer getRefundBeforeSettlement() {
            return refundBeforeSettlement;
        }

        public void setRefundBeforeSettlement(Integer refundBeforeSettlement) {
            this.refundBeforeSettlement = refundBeforeSettlement;
        }

        public Integer getOtherExpenseAmount() {
            return otherExpenseAmount;
        }

        public void setOtherExpenseAmount(Integer otherExpenseAmount) {
            this.otherExpenseAmount = otherExpenseAmount;
        }

        public Integer getPlatformCommissionSettleState() {
            return platformCommissionSettleState;
        }

        public void setPlatformCommissionSettleState(Integer platformCommissionSettleState) {
            this.platformCommissionSettleState = platformCommissionSettleState;
        }

        public Integer getFreightInsuranceMakeUpSettleState() {
            return freightInsuranceMakeUpSettleState;
        }

        public void setFreightInsuranceMakeUpSettleState(Integer freightInsuranceMakeUpSettleState) {
            this.freightInsuranceMakeUpSettleState = freightInsuranceMakeUpSettleState;
        }

        public Integer getIntraCityShopId() {
            return intraCityShopId;
        }

        public void setIntraCityShopId(Integer intraCityShopId) {
            this.intraCityShopId = intraCityShopId;
        }

        public WeChatListorderflowRespDataListSupplierPlatformCommission getSupplierPlatformCommission() {
            return supplierPlatformCommission;
        }

        public void setSupplierPlatformCommission(WeChatListorderflowRespDataListSupplierPlatformCommission supplierPlatformCommission) {
            this.supplierPlatformCommission = supplierPlatformCommission;
        }

        public Integer getFirstMchSettleTime() {
            return firstMchSettleTime;
        }

        public void setFirstMchSettleTime(Integer firstMchSettleTime) {
            this.firstMchSettleTime = firstMchSettleTime;
        }
    }

    class WeChatListorderflowResp extends WeChatBaseResp {
        /**
         * 满足条件的总数量，仅供参考（翻页的过程可能变动）
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 订单流水列表
         */
        @JsonProperty("data_list")
        private List<WeChatListorderflowRespDataList> dataList;
        /**
         * 如果使用分页上下文，则返回此字段，当返回空字符串时认为翻页
         * 结束
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public List<WeChatListorderflowRespDataList> getDataList() {
            return dataList;
        }

        public void setDataList(List<WeChatListorderflowRespDataList> dataList) {
            this.dataList = dataList;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }
}
