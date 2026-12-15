package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 营销管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMarketingService {

    /**
     * 创建优惠券
     * 接口英文名：createcoupon
     * 可通过此接口创建优惠券。
     */
    @POST("channels/ec/coupon/create")
    WeChatCreatecouponResp createcoupon(
            @Body WeChatCreatecouponReq req);

    /**
     * 获取优惠券详情
     * 接口英文名：getcoupon
     * 通过该接口可获取优惠券详情信息。
     */
    @POST("channels/ec/coupon/get")
    WeChatGetcouponResp getcoupon(
            @Body WeChatGetcouponReq req);

    /**
     * 获取优惠券ID列表
     * 接口英文名：getcouponlist
     * 通过此接口可以获取优惠券 ID 列表。
     */
    @POST("channels/ec/coupon/get_list")
    WeChatGetcouponlistResp getcouponlist(
            @Body WeChatGetcouponlistReq req);

    /**
     * 获取用户优惠券详情
     * 接口英文名：getusercoupon
     * 通过此接口可获取用户优惠券详情。
     */
    @POST("channels/ec/coupon/get_user_coupon")
    WeChatGetusercouponResp getusercoupon(
            @Body WeChatGetusercouponReq req);

    /**
     * 获取用户优惠券ID列表
     * 接口英文名：getusercouponlist
     * 通过此接口可以获取用户优惠券 ID 列表。
     */
    @POST("channels/ec/coupon/get_user_coupon_list")
    WeChatGetusercouponlistResp getusercouponlist(
            @Body WeChatGetusercouponlistReq req);

    /**
     * 更新优惠券内容
     * 接口英文名：updatecoupon
     * 通过该接口可对优惠券内容进行更新。
     */
    @POST("channels/ec/coupon/update")
    WeChatUpdatecouponResp updatecoupon(
            @Body WeChatUpdatecouponReq req);

    /**
     * 更新优惠券状态
     * 接口英文名：updatecouponstatus
     * 通过此接口可更新优惠券状态。
     */
    @POST("channels/ec/coupon/update_status")
    WeChatUpdatecouponstatusResp updatecouponstatus(
            @Body WeChatUpdatecouponstatusReq req);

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

    class WeChatCreatecouponReqPromoteInfo {
        /**
         * 推广类型。1=小店内推广，9=会员券，10=会员开卡礼券
         */
        @JsonProperty("promote_type")
        private Integer promoteType;

        public Integer getPromoteType() {
            return promoteType;
        }

        public void setPromoteType(Integer promoteType) {
            this.promoteType = promoteType;
        }
    }

    class WeChatCreatecouponReqDiscountInfoDiscountCondition {
        /**
         * 商品件数门槛，不能和价格门槛同时设置
         * 非必填
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 商品价格门槛，单位为分，不能和件数门槛同时设置
         * 非必填
         */
        @JsonProperty("product_price")
        private Integer productPrice;
        /**
         * 商品 id 列表，商品券必填，最多 200 个
         * 非必填
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public Integer getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(Integer productPrice) {
            this.productPrice = productPrice;
        }

        public List<Integer> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Integer> productIds) {
            this.productIds = productIds;
        }
    }

    class WeChatCreatecouponReqDiscountInfo {
        /**
         * 优惠门槛
         * 非必填
         */
        @JsonProperty("discount_condition")
        private WeChatCreatecouponReqDiscountInfoDiscountCondition discountCondition;
        /**
         * 折扣数，5000=5折，范围 1000~10000，必须是 100 的整数倍，不
         * 可低于 2 折
         * 非必填
         */
        @JsonProperty("discount_num")
        private Integer discountNum;
        /**
         * 减免金额，单位为分，不可超过200元，同时如果是商品券，适用
         * 商品优惠后不可低于原价2折，如果是店铺满减券，不可低于价格
         * 门槛的2折。
         * 非必填
         */
        @JsonProperty("discount_fee")
        private Integer discountFee;

        public WeChatCreatecouponReqDiscountInfoDiscountCondition getDiscountCondition() {
            return discountCondition;
        }

        public void setDiscountCondition(WeChatCreatecouponReqDiscountInfoDiscountCondition discountCondition) {
            this.discountCondition = discountCondition;
        }

        public Integer getDiscountNum() {
            return discountNum;
        }

        public void setDiscountNum(Integer discountNum) {
            this.discountNum = discountNum;
        }

        public Integer getDiscountFee() {
            return discountFee;
        }

        public void setDiscountFee(Integer discountFee) {
            this.discountFee = discountFee;
        }
    }

    class WeChatCreatecouponReqReceiveInfo {
        /**
         * 优惠券领用开始时间（秒级时间戳）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 优惠券领用结束时间（秒级时间戳）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 单人限领张数
         */
        @JsonProperty("limit_num_one_person")
        private Integer limitNumOnePerson;
        /**
         * 优惠券领用总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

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

        public Integer getLimitNumOnePerson() {
            return limitNumOnePerson;
        }

        public void setLimitNumOnePerson(Integer limitNumOnePerson) {
            this.limitNumOnePerson = limitNumOnePerson;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatCreatecouponReqValidInfo {
        /**
         * 有效期类型。1=指定时间范围生效，2=生效天数
         */
        @JsonProperty("valid_type")
        private Integer validType;
        /**
         * 优惠券有效期天数，valid_type=2 时必填
         * 非必填
         */
        @JsonProperty("valid_day_num")
        private Integer validDayNum;
        /**
         * 优惠券有效期开始时间（秒级时间戳），valid_type=1 时必填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 优惠券有效期结束时间（秒级时间戳），valid_type=1 时必填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;

        public Integer getValidType() {
            return validType;
        }

        public void setValidType(Integer validType) {
            this.validType = validType;
        }

        public Integer getValidDayNum() {
            return validDayNum;
        }

        public void setValidDayNum(Integer validDayNum) {
            this.validDayNum = validDayNum;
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

    class WeChatCreatecouponReqExtInfo {
        /**
         * 商品折扣券领取后跳转的商品 id
         * 非必填
         */
        @JsonProperty("jump_product_id")
        private Integer jumpProductId;
        /**
         * 备注信息
         * 非必填
         */
        @JsonProperty("notes")
        private String notes;

        public Integer getJumpProductId() {
            return jumpProductId;
        }

        public void setJumpProductId(Integer jumpProductId) {
            this.jumpProductId = jumpProductId;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }
    }

    class WeChatCreatecouponReqAutoValidInfo {
        /**
         * 自动生效类型。0=不启用，1=启用（自动生效时间为 receive_inf
         * o.start_time）
         */
        @JsonProperty("auto_valid_type")
        private Integer autoValidType;

        public Integer getAutoValidType() {
            return autoValidType;
        }

        public void setAutoValidType(Integer autoValidType) {
            this.autoValidType = autoValidType;
        }
    }

    class WeChatCreatecouponReq {
        /**
         * 优惠券类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 优惠券名称，最长 10 个中文字符
         */
        @JsonProperty("name")
        private String name;
        /**
         * 推广信息
         */
        @JsonProperty("promote_info")
        private WeChatCreatecouponReqPromoteInfo promoteInfo;
        /**
         * 优惠信息
         * 非必填
         */
        @JsonProperty("discount_info")
        private WeChatCreatecouponReqDiscountInfo discountInfo;
        /**
         * 领取信息
         */
        @JsonProperty("receive_info")
        private WeChatCreatecouponReqReceiveInfo receiveInfo;
        /**
         * 有效期信息
         * 非必填
         */
        @JsonProperty("valid_info")
        private WeChatCreatecouponReqValidInfo validInfo;
        /**
         * 扩展信息
         * 非必填
         */
        @JsonProperty("ext_info")
        private WeChatCreatecouponReqExtInfo extInfo;
        /**
         * 自动生效信息
         * 非必填
         */
        @JsonProperty("auto_valid_info")
        private WeChatCreatecouponReqAutoValidInfo autoValidInfo;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatCreatecouponReqPromoteInfo getPromoteInfo() {
            return promoteInfo;
        }

        public void setPromoteInfo(WeChatCreatecouponReqPromoteInfo promoteInfo) {
            this.promoteInfo = promoteInfo;
        }

        public WeChatCreatecouponReqDiscountInfo getDiscountInfo() {
            return discountInfo;
        }

        public void setDiscountInfo(WeChatCreatecouponReqDiscountInfo discountInfo) {
            this.discountInfo = discountInfo;
        }

        public WeChatCreatecouponReqReceiveInfo getReceiveInfo() {
            return receiveInfo;
        }

        public void setReceiveInfo(WeChatCreatecouponReqReceiveInfo receiveInfo) {
            this.receiveInfo = receiveInfo;
        }

        public WeChatCreatecouponReqValidInfo getValidInfo() {
            return validInfo;
        }

        public void setValidInfo(WeChatCreatecouponReqValidInfo validInfo) {
            this.validInfo = validInfo;
        }

        public WeChatCreatecouponReqExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatCreatecouponReqExtInfo extInfo) {
            this.extInfo = extInfo;
        }

        public WeChatCreatecouponReqAutoValidInfo getAutoValidInfo() {
            return autoValidInfo;
        }

        public void setAutoValidInfo(WeChatCreatecouponReqAutoValidInfo autoValidInfo) {
            this.autoValidInfo = autoValidInfo;
        }
    }

    class WeChatCreatecouponRespData {
        /**
         * 优惠券 ID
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

    class WeChatCreatecouponResp extends WeChatBaseResp {
        /**
         * 返回数据
         */
        @JsonProperty("data")
        private WeChatCreatecouponRespData data;

        public WeChatCreatecouponRespData getData() {
            return data;
        }

        public void setData(WeChatCreatecouponRespData data) {
            this.data = data;
        }
    }

    class WeChatGetcouponReq {
        /**
         * 优惠券 ID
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

    class WeChatGetcouponRespCouponCouponInfoPromoteInfo {
        /**
         * 推广类型。1=小店内推广，9=会员券，10=会员开卡礼券
         */
        @JsonProperty("promote_type")
        private Integer promoteType;

        public Integer getPromoteType() {
            return promoteType;
        }

        public void setPromoteType(Integer promoteType) {
            this.promoteType = promoteType;
        }
    }

    class WeChatGetcouponRespCouponCouponInfoDiscountInfoDiscountCondition {
        /**
         * 件数门槛
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 价格门槛，单位为分
         */
        @JsonProperty("product_price")
        private Integer productPrice;
        /**
         * 指定商品 id 列表
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public Integer getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(Integer productPrice) {
            this.productPrice = productPrice;
        }

        public List<Integer> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Integer> productIds) {
            this.productIds = productIds;
        }
    }

    class WeChatGetcouponRespCouponCouponInfoDiscountInfo {
        /**
         * 优惠门槛
         */
        @JsonProperty("discount_condition")
        private WeChatGetcouponRespCouponCouponInfoDiscountInfoDiscountCondition discountCondition;
        /**
         * 折扣数，5000=5折
         */
        @JsonProperty("discount_num")
        private Integer discountNum;
        /**
         * 减免金额，单位为分
         */
        @JsonProperty("discount_fee")
        private Integer discountFee;

        public WeChatGetcouponRespCouponCouponInfoDiscountInfoDiscountCondition getDiscountCondition() {
            return discountCondition;
        }

        public void setDiscountCondition(WeChatGetcouponRespCouponCouponInfoDiscountInfoDiscountCondition discountCondition) {
            this.discountCondition = discountCondition;
        }

        public Integer getDiscountNum() {
            return discountNum;
        }

        public void setDiscountNum(Integer discountNum) {
            this.discountNum = discountNum;
        }

        public Integer getDiscountFee() {
            return discountFee;
        }

        public void setDiscountFee(Integer discountFee) {
            this.discountFee = discountFee;
        }
    }

    class WeChatGetcouponRespCouponCouponInfoReceiveInfo {
        /**
         * 领用开始时间（秒级时间戳）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 领用结束时间（秒级时间戳）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 单人限领张数
         */
        @JsonProperty("limit_num_one_person")
        private Integer limitNumOnePerson;
        /**
         * 领用总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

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

        public Integer getLimitNumOnePerson() {
            return limitNumOnePerson;
        }

        public void setLimitNumOnePerson(Integer limitNumOnePerson) {
            this.limitNumOnePerson = limitNumOnePerson;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetcouponRespCouponCouponInfoValidInfo {
        /**
         * 有效期类型。1=指定时间范围，2=生效天数
         */
        @JsonProperty("valid_type")
        private Integer validType;
        /**
         * 有效天数，valid_type=2 时有意义
         */
        @JsonProperty("valid_day_num")
        private Integer validDayNum;
        /**
         * 有效期开始时间，valid_type=1 时有意义
         */
        @JsonProperty("start_time")
        private String startTime;
        /**
         * 有效期结束时间，valid_type=1 时有意义
         */
        @JsonProperty("end_time")
        private String endTime;

        public Integer getValidType() {
            return validType;
        }

        public void setValidType(Integer validType) {
            this.validType = validType;
        }

        public Integer getValidDayNum() {
            return validDayNum;
        }

        public void setValidDayNum(Integer validDayNum) {
            this.validDayNum = validDayNum;
        }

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
    }

    class WeChatGetcouponRespCouponCouponInfoExtInfo {
        /**
         * 领取后跳转的商品 id
         */
        @JsonProperty("jump_product_id")
        private String jumpProductId;
        /**
         * 备注信息
         */
        @JsonProperty("notes")
        private String notes;
        /**
         * 优惠券有效时间（秒级时间戳）
         */
        @JsonProperty("valid_time")
        private Integer validTime;
        /**
         * 优惠券失效时间（秒级时间戳）
         */
        @JsonProperty("invalid_time")
        private Integer invalidTime;

        public String getJumpProductId() {
            return jumpProductId;
        }

        public void setJumpProductId(String jumpProductId) {
            this.jumpProductId = jumpProductId;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

        public Integer getValidTime() {
            return validTime;
        }

        public void setValidTime(Integer validTime) {
            this.validTime = validTime;
        }

        public Integer getInvalidTime() {
            return invalidTime;
        }

        public void setInvalidTime(Integer invalidTime) {
            this.invalidTime = invalidTime;
        }
    }

    class WeChatGetcouponRespCouponCouponInfo {
        /**
         * 优惠券名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 推广信息
         */
        @JsonProperty("promote_info")
        private WeChatGetcouponRespCouponCouponInfoPromoteInfo promoteInfo;
        /**
         * 优惠信息
         */
        @JsonProperty("discount_info")
        private WeChatGetcouponRespCouponCouponInfoDiscountInfo discountInfo;
        /**
         * 领取信息
         */
        @JsonProperty("receive_info")
        private WeChatGetcouponRespCouponCouponInfoReceiveInfo receiveInfo;
        /**
         * 有效期信息
         */
        @JsonProperty("valid_info")
        private WeChatGetcouponRespCouponCouponInfoValidInfo validInfo;
        /**
         * 扩展信息
         */
        @JsonProperty("ext_info")
        private WeChatGetcouponRespCouponCouponInfoExtInfo extInfo;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatGetcouponRespCouponCouponInfoPromoteInfo getPromoteInfo() {
            return promoteInfo;
        }

        public void setPromoteInfo(WeChatGetcouponRespCouponCouponInfoPromoteInfo promoteInfo) {
            this.promoteInfo = promoteInfo;
        }

        public WeChatGetcouponRespCouponCouponInfoDiscountInfo getDiscountInfo() {
            return discountInfo;
        }

        public void setDiscountInfo(WeChatGetcouponRespCouponCouponInfoDiscountInfo discountInfo) {
            this.discountInfo = discountInfo;
        }

        public WeChatGetcouponRespCouponCouponInfoReceiveInfo getReceiveInfo() {
            return receiveInfo;
        }

        public void setReceiveInfo(WeChatGetcouponRespCouponCouponInfoReceiveInfo receiveInfo) {
            this.receiveInfo = receiveInfo;
        }

        public WeChatGetcouponRespCouponCouponInfoValidInfo getValidInfo() {
            return validInfo;
        }

        public void setValidInfo(WeChatGetcouponRespCouponCouponInfoValidInfo validInfo) {
            this.validInfo = validInfo;
        }

        public WeChatGetcouponRespCouponCouponInfoExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatGetcouponRespCouponCouponInfoExtInfo extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatGetcouponRespCouponStockInfo {
        /**
         * 优惠券剩余量
         */
        @JsonProperty("issued_num")
        private Integer issuedNum;
        /**
         * 优惠券领用量
         */
        @JsonProperty("receive_num")
        private Integer receiveNum;
        /**
         * 优惠券已用量
         */
        @JsonProperty("used_num")
        private Integer usedNum;

        public Integer getIssuedNum() {
            return issuedNum;
        }

        public void setIssuedNum(Integer issuedNum) {
            this.issuedNum = issuedNum;
        }

        public Integer getReceiveNum() {
            return receiveNum;
        }

        public void setReceiveNum(Integer receiveNum) {
            this.receiveNum = receiveNum;
        }

        public Integer getUsedNum() {
            return usedNum;
        }

        public void setUsedNum(Integer usedNum) {
            this.usedNum = usedNum;
        }
    }

    class WeChatGetcouponRespCoupon {
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private String couponId;
        /**
         * 优惠券类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 优惠券状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 优惠券创建时间（秒级时间戳）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 优惠券更新时间（秒级时间戳）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 优惠券内容信息
         */
        @JsonProperty("coupon_info")
        private WeChatGetcouponRespCouponCouponInfo couponInfo;
        /**
         * 库存信息
         */
        @JsonProperty("stock_info")
        private WeChatGetcouponRespCouponStockInfo stockInfo;

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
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

        public WeChatGetcouponRespCouponCouponInfo getCouponInfo() {
            return couponInfo;
        }

        public void setCouponInfo(WeChatGetcouponRespCouponCouponInfo couponInfo) {
            this.couponInfo = couponInfo;
        }

        public WeChatGetcouponRespCouponStockInfo getStockInfo() {
            return stockInfo;
        }

        public void setStockInfo(WeChatGetcouponRespCouponStockInfo stockInfo) {
            this.stockInfo = stockInfo;
        }
    }

    class WeChatGetcouponResp extends WeChatBaseResp {
        /**
         * 优惠券信息
         */
        @JsonProperty("coupon")
        private WeChatGetcouponRespCoupon coupon;

        public WeChatGetcouponRespCoupon getCoupon() {
            return coupon;
        }

        public void setCoupon(WeChatGetcouponRespCoupon coupon) {
            this.coupon = coupon;
        }
    }

    class WeChatGetcouponlistReq {
        /**
         * 优惠券状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 页码（最小填 1）
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 每页数量（不超过 200）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页上下文，第一次请求填空，后续请求填上次返回值
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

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

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatGetcouponlistRespCoupons {
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private Integer couponId;

        public Integer getCouponId() {
            return couponId;
        }

        public void setCouponId(Integer couponId) {
            this.couponId = couponId;
        }
    }

    class WeChatGetcouponlistResp extends WeChatBaseResp {
        /**
         * 优惠券列表
         */
        @JsonProperty("coupons")
        private List<WeChatGetcouponlistRespCoupons> coupons;
        /**
         * 优惠券总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 翻页上下文
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public List<WeChatGetcouponlistRespCoupons> getCoupons() {
            return coupons;
        }

        public void setCoupons(List<WeChatGetcouponlistRespCoupons> coupons) {
            this.coupons = coupons;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatGetusercouponReq {
        /**
         * 用户优惠券 ID
         */
        @JsonProperty("user_coupon_id")
        private String userCouponId;
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getUserCouponId() {
            return userCouponId;
        }

        public void setUserCouponId(String userCouponId) {
            this.userCouponId = userCouponId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetusercouponRespUserCouponExtInfo {
        /**
         * 优惠券核销时间（秒级时间戳）
         */
        @JsonProperty("use_time")
        private Integer useTime;

        public Integer getUseTime() {
            return useTime;
        }

        public void setUseTime(Integer useTime) {
            this.useTime = useTime;
        }
    }

    class WeChatGetusercouponRespUserCoupon {
        /**
         * 用户优惠券 ID
         */
        @JsonProperty("user_coupon_id")
        private String userCouponId;
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private String couponId;
        /**
         * 优惠券状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 优惠券派发时间（秒级时间戳）
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 优惠券更新时间（秒级时间戳）
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 优惠券生效时间（秒级时间戳）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 优惠券失效时间（秒级时间戳）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 优惠券使用的订单 ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 扩展信息
         */
        @JsonProperty("ext_info")
        private WeChatGetusercouponRespUserCouponExtInfo extInfo;

        public String getUserCouponId() {
            return userCouponId;
        }

        public void setUserCouponId(String userCouponId) {
            this.userCouponId = userCouponId;
        }

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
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

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public WeChatGetusercouponRespUserCouponExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatGetusercouponRespUserCouponExtInfo extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatGetusercouponResp extends WeChatBaseResp {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 用户 unionid，小店接入 open 平台后生成的用户券会返回
         */
        @JsonProperty("unionid")
        private String unionid;
        /**
         * 用户优惠券详情
         */
        @JsonProperty("user_coupon")
        private WeChatGetusercouponRespUserCoupon userCoupon;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getUnionid() {
            return unionid;
        }

        public void setUnionid(String unionid) {
            this.unionid = unionid;
        }

        public WeChatGetusercouponRespUserCoupon getUserCoupon() {
            return userCoupon;
        }

        public void setUserCoupon(WeChatGetusercouponRespUserCoupon userCoupon) {
            this.userCoupon = userCoupon;
        }
    }

    class WeChatGetusercouponlistReq {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 优惠券状态，不填时获取所有状态
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 页码
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 每页数量
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页上下文，第一次请求填空，后续请求填上次返回值
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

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

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatGetusercouponlistRespUserCouponList {
        /**
         * 用户优惠券 ID
         */
        @JsonProperty("user_coupon_id")
        private Integer userCouponId;
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private Integer couponId;

        public Integer getUserCouponId() {
            return userCouponId;
        }

        public void setUserCouponId(Integer userCouponId) {
            this.userCouponId = userCouponId;
        }

        public Integer getCouponId() {
            return couponId;
        }

        public void setCouponId(Integer couponId) {
            this.couponId = couponId;
        }
    }

    class WeChatGetusercouponlistResp extends WeChatBaseResp {
        /**
         * 优惠券列表
         */
        @JsonProperty("user_coupon_list")
        private List<WeChatGetusercouponlistRespUserCouponList> userCouponList;
        /**
         * 翻页上下文
         */
        @JsonProperty("page_ctx")
        private String pageCtx;

        public List<WeChatGetusercouponlistRespUserCouponList> getUserCouponList() {
            return userCouponList;
        }

        public void setUserCouponList(List<WeChatGetusercouponlistRespUserCouponList> userCouponList) {
            this.userCouponList = userCouponList;
        }

        public String getPageCtx() {
            return pageCtx;
        }

        public void setPageCtx(String pageCtx) {
            this.pageCtx = pageCtx;
        }
    }

    class WeChatUpdatecouponReqPromoteInfo {
        /**
         * 推广类型。1=小店内推广，9=会员券，10=会员开卡礼券
         */
        @JsonProperty("promote_type")
        private Integer promoteType;

        public Integer getPromoteType() {
            return promoteType;
        }

        public void setPromoteType(Integer promoteType) {
            this.promoteType = promoteType;
        }
    }

    class WeChatUpdatecouponReqDiscountInfoDiscountCondition {
        /**
         * 商品件数门槛，不能和价格门槛同时设置
         * 非必填
         */
        @JsonProperty("product_cnt")
        private Integer productCnt;
        /**
         * 商品价格门槛，单位为分，不能和件数门槛同时设置
         * 非必填
         */
        @JsonProperty("product_price")
        private Integer productPrice;
        /**
         * 商品 id 列表，商品券必填，最多 200 个
         * 非必填
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;

        public Integer getProductCnt() {
            return productCnt;
        }

        public void setProductCnt(Integer productCnt) {
            this.productCnt = productCnt;
        }

        public Integer getProductPrice() {
            return productPrice;
        }

        public void setProductPrice(Integer productPrice) {
            this.productPrice = productPrice;
        }

        public List<Integer> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Integer> productIds) {
            this.productIds = productIds;
        }
    }

    class WeChatUpdatecouponReqDiscountInfo {
        /**
         * 优惠门槛
         * 非必填
         */
        @JsonProperty("discount_condition")
        private WeChatUpdatecouponReqDiscountInfoDiscountCondition discountCondition;
        /**
         * 折扣数，5000=5折，范围 1000~10000，必须是 100 的整数倍，不
         * 可低于 2 折
         * 非必填
         */
        @JsonProperty("discount_num")
        private Integer discountNum;
        /**
         * 优惠减免金额，单位为分，不可超过200元，同时如果是商品券，
         * 适用商品优惠后不可低于原价2折，如果是店铺满减券，不可低于
         * 价格门槛的2折。
         * 非必填
         */
        @JsonProperty("discount_fee")
        private Integer discountFee;

        public WeChatUpdatecouponReqDiscountInfoDiscountCondition getDiscountCondition() {
            return discountCondition;
        }

        public void setDiscountCondition(WeChatUpdatecouponReqDiscountInfoDiscountCondition discountCondition) {
            this.discountCondition = discountCondition;
        }

        public Integer getDiscountNum() {
            return discountNum;
        }

        public void setDiscountNum(Integer discountNum) {
            this.discountNum = discountNum;
        }

        public Integer getDiscountFee() {
            return discountFee;
        }

        public void setDiscountFee(Integer discountFee) {
            this.discountFee = discountFee;
        }
    }

    class WeChatUpdatecouponReqReceiveInfo {
        /**
         * 领用开始时间（秒级时间戳）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 领用结束时间（秒级时间戳）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 单人限领张数
         */
        @JsonProperty("limit_num_one_person")
        private Integer limitNumOnePerson;
        /**
         * 领用总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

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

        public Integer getLimitNumOnePerson() {
            return limitNumOnePerson;
        }

        public void setLimitNumOnePerson(Integer limitNumOnePerson) {
            this.limitNumOnePerson = limitNumOnePerson;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatUpdatecouponReqValidInfo {
        /**
         * 有效期类型。1=指定时间范围，2=生效天数
         */
        @JsonProperty("valid_type")
        private Integer validType;
        /**
         * 有效期天数，valid_type=2 时必填
         * 非必填
         */
        @JsonProperty("valid_day_num")
        private Integer validDayNum;
        /**
         * 有效期开始时间（秒级时间戳），valid_type=1 时必填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 有效期结束时间（秒级时间戳），valid_type=1 时必填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;

        public Integer getValidType() {
            return validType;
        }

        public void setValidType(Integer validType) {
            this.validType = validType;
        }

        public Integer getValidDayNum() {
            return validDayNum;
        }

        public void setValidDayNum(Integer validDayNum) {
            this.validDayNum = validDayNum;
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

    class WeChatUpdatecouponReqExtInfo {
        /**
         * 商品折扣券领取后跳转的商品 id
         * 非必填
         */
        @JsonProperty("jump_product_id")
        private String jumpProductId;
        /**
         * 备注信息
         * 非必填
         */
        @JsonProperty("notes")
        private String notes;

        public String getJumpProductId() {
            return jumpProductId;
        }

        public void setJumpProductId(String jumpProductId) {
            this.jumpProductId = jumpProductId;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }
    }

    class WeChatUpdatecouponReq {
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private String couponId;
        /**
         * 优惠券类型
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 优惠券名称，最长 10 个中文字符
         */
        @JsonProperty("name")
        private String name;
        /**
         * 推广信息
         */
        @JsonProperty("promote_info")
        private WeChatUpdatecouponReqPromoteInfo promoteInfo;
        /**
         * 优惠信息
         * 非必填
         */
        @JsonProperty("discount_info")
        private WeChatUpdatecouponReqDiscountInfo discountInfo;
        /**
         * 领取信息
         */
        @JsonProperty("receive_info")
        private WeChatUpdatecouponReqReceiveInfo receiveInfo;
        /**
         * 有效期信息
         */
        @JsonProperty("valid_info")
        private WeChatUpdatecouponReqValidInfo validInfo;
        /**
         * 扩展信息
         * 非必填
         */
        @JsonProperty("ext_info")
        private WeChatUpdatecouponReqExtInfo extInfo;

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public WeChatUpdatecouponReqPromoteInfo getPromoteInfo() {
            return promoteInfo;
        }

        public void setPromoteInfo(WeChatUpdatecouponReqPromoteInfo promoteInfo) {
            this.promoteInfo = promoteInfo;
        }

        public WeChatUpdatecouponReqDiscountInfo getDiscountInfo() {
            return discountInfo;
        }

        public void setDiscountInfo(WeChatUpdatecouponReqDiscountInfo discountInfo) {
            this.discountInfo = discountInfo;
        }

        public WeChatUpdatecouponReqReceiveInfo getReceiveInfo() {
            return receiveInfo;
        }

        public void setReceiveInfo(WeChatUpdatecouponReqReceiveInfo receiveInfo) {
            this.receiveInfo = receiveInfo;
        }

        public WeChatUpdatecouponReqValidInfo getValidInfo() {
            return validInfo;
        }

        public void setValidInfo(WeChatUpdatecouponReqValidInfo validInfo) {
            this.validInfo = validInfo;
        }

        public WeChatUpdatecouponReqExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatUpdatecouponReqExtInfo extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatUpdatecouponRespData {
        /**
         * 优惠券 ID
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

    class WeChatUpdatecouponResp extends WeChatBaseResp {
        /**
         * 返回数据
         */
        @JsonProperty("data")
        private WeChatUpdatecouponRespData data;

        public WeChatUpdatecouponRespData getData() {
            return data;
        }

        public void setData(WeChatUpdatecouponRespData data) {
            this.data = data;
        }
    }

    class WeChatUpdatecouponstatusReq {
        /**
         * 优惠券 ID
         */
        @JsonProperty("coupon_id")
        private String couponId;
        /**
         * 目标状态。2=生效，4=作废，5=删除
         */
        @JsonProperty("status")
        private Integer status;

        public String getCouponId() {
            return couponId;
        }

        public void setCouponId(String couponId) {
            this.couponId = couponId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatUpdatecouponstatusResp extends WeChatBaseResp {
    }
}
