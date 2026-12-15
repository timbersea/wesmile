package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 合作商家为小程序发放礼物接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopMiniProgramGiftService {

    /**
     * 查询小店礼物活动列表
     * 接口英文名：list_present_activity
     * 通过该接口查询小店授权送礼活动列表。
     */
    @POST("channels/ec/b2c/activity/list/promoter/get")
    WeChatListPresentActivityResp listPresentActivity(
            @Body WeChatListPresentActivityReq req);

    /**
     * 查询礼物活动详情
     * 接口英文名：get_activity
     * 通过该接口查询小店授权送礼活动详情。
     */
    @POST("channels/ec/b2c/activity/info/promoter/get")
    WeChatGetActivityResp getActivity(
            @Body WeChatGetActivityReq req);

    /**
     * 指定礼物收礼者
     * 接口英文名：set_present_receiver
     * 通过该接口可以指定使用当前小程序发放的小店礼物单的收礼者。
     */
    @POST("channels/ec/order/presentorder/receiver/set")
    WeChatSetPresentReceiverResp setPresentReceiver(
            @Body WeChatSetPresentReceiverReq req);

    /**
     * 创建并发送礼物
     * 接口英文名：create_present_order
     * 通过该接口创建并发送小店授权送礼商品给指定用户
     */
    @POST("channels/ec/order/presentorder/create")
    WeChatCreatePresentOrderResp createPresentOrder(
            @Body WeChatCreatePresentOrderReq req);

    /**
     * 查询礼物订单列表
     * 接口英文名：get_present_list
     * 可通过该接口获取使用当前小程序发放的小店礼物单列表。
     */
    @POST("channels/ec/order/presentlist/get")
    WeChatGetPresentListResp getPresentList(
            @Body WeChatGetPresentListReq req);

    /**
     * 查询收礼者订单列表
     * 接口英文名：get_receiver_order_list
     * 通过该接口查询使用当前小程序发放给某位收礼者的小店订单列表。
     */
    @POST("channels/ec/order/receiverorderlist/get")
    WeChatGetReceiverOrderListResp getReceiverOrderList(
            @Body WeChatGetReceiverOrderListReq req);

    /**
     * 查询礼物订单详情
     * 接口英文名：get_present
     * 通过该接口查询使用当前小程序发放的小店礼物单详情。
     */
    @POST("channels/ec/order/present/get")
    WeChatGetPresentResp getPresent(
            @Body WeChatGetPresentReq req);

    /**
     * 指定礼物单祝福语
     * 接口英文名：set_present_wishmessage
     * 通过该接口可以修改当前小程序发放的小店礼物单祝福语信息。允许在/channels/ec/order/presentorder/receiver/set指定礼物收礼者接口调用前修改，指定收礼者后不允许修改。
     */
    @POST("channels/ec/order/presentorder/wishmessage/set")
    WeChatSetPresentWishmessageResp setPresentWishmessage(
            @Body WeChatSetPresentWishmessageReq req);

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

    class WeChatListPresentActivityReq {
        /**
         * 偏移量
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 单次请求个数，最大为100
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 小店appid
         * 非必填
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 活动状态：1 未开始，2 进行中，4 已开奖，5 失效
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 类型：0 小店授权，1 自购，2 全部，默认为0
         * 非必填
         */
        @JsonProperty("type")
        private Integer type;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }
    }

    class WeChatListPresentActivityRespList {
        /**
         * 小店appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 小店昵称
         */
        @JsonProperty("shop_nickname")
        private String shopNickname;
        /**
         * 小店活动id
         */
        @JsonProperty("activity_id")
        private Integer activityId;
        /**
         * 活动状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 类型
         */
        @JsonProperty("type")
        private Integer type;

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }

        public String getShopNickname() {
            return shopNickname;
        }

        public void setShopNickname(String shopNickname) {
            this.shopNickname = shopNickname;
        }

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }
    }

    class WeChatListPresentActivityResp extends WeChatBaseResp {
        /**
         * 信息列表
         */
        @JsonProperty("list")
        private List<WeChatListPresentActivityRespList> list;
        /**
         * 总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatListPresentActivityRespList> getList() {
            return list;
        }

        public void setList(List<WeChatListPresentActivityRespList> list) {
            this.list = list;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetActivityReq {
        /**
         * 小店appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 小店活动id
         */
        @JsonProperty("activity_id")
        private Integer activityId;

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }
    }

    class WeChatGetActivityRespActivityInfoBasicInfoShopInfo {
        /**
         * 小店昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 小店appid
         */
        @JsonProperty("appid")
        private String appid;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatGetActivityRespActivityInfoBasicInfo {
        /**
         * 活动开始时间，单位为秒
         */
        @JsonProperty("activity_start_time")
        private Integer activityStartTime;
        /**
         * 活动结束时间，单位为秒
         */
        @JsonProperty("activity_end_time")
        private Integer activityEndTime;
        /**
         * 小店信息
         */
        @JsonProperty("shop_info")
        private WeChatGetActivityRespActivityInfoBasicInfoShopInfo shopInfo;

        public Integer getActivityStartTime() {
            return activityStartTime;
        }

        public void setActivityStartTime(Integer activityStartTime) {
            this.activityStartTime = activityStartTime;
        }

        public Integer getActivityEndTime() {
            return activityEndTime;
        }

        public void setActivityEndTime(Integer activityEndTime) {
            this.activityEndTime = activityEndTime;
        }

        public WeChatGetActivityRespActivityInfoBasicInfoShopInfo getShopInfo() {
            return shopInfo;
        }

        public void setShopInfo(WeChatGetActivityRespActivityInfoBasicInfoShopInfo shopInfo) {
            this.shopInfo = shopInfo;
        }
    }

    class WeChatGetActivityRespActivityInfoPrizeInfoProductInfoList {
        /**
         * 商品spuid
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品skuid
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商品图片url
         */
        @JsonProperty("product_img_url")
        private String productImgUrl;
        /**
         * 商品名称
         */
        @JsonProperty("product_name")
        private String productName;
        /**
         * 售卖单价，单位为分
         */
        @JsonProperty("price")
        private Integer price;
        /**
         * 商品sku名称
         */
        @JsonProperty("sku_name")
        private String skuName;
        /**
         * 活动sku总库存
         */
        @JsonProperty("stock_num")
        private Integer stockNum;
        /**
         * 活动sku剩余库存，小店授权类型才有
         */
        @JsonProperty("can_use_stock_num")
        private Integer canUseStockNum;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getProductImgUrl() {
            return productImgUrl;
        }

        public void setProductImgUrl(String productImgUrl) {
            this.productImgUrl = productImgUrl;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }

        public String getSkuName() {
            return skuName;
        }

        public void setSkuName(String skuName) {
            this.skuName = skuName;
        }

        public Integer getStockNum() {
            return stockNum;
        }

        public void setStockNum(Integer stockNum) {
            this.stockNum = stockNum;
        }

        public Integer getCanUseStockNum() {
            return canUseStockNum;
        }

        public void setCanUseStockNum(Integer canUseStockNum) {
            this.canUseStockNum = canUseStockNum;
        }
    }

    class WeChatGetActivityRespActivityInfoPrizeInfo {
        /**
         * 商品信息列表
         */
        @JsonProperty("product_info_list")
        private List<WeChatGetActivityRespActivityInfoPrizeInfoProductInfoList> productInfoList;
        /**
         * 礼物订单号，自购类型才有
         */
        @JsonProperty("present_order_id")
        private Integer presentOrderId;

        public List<WeChatGetActivityRespActivityInfoPrizeInfoProductInfoList> getProductInfoList() {
            return productInfoList;
        }

        public void setProductInfoList(List<WeChatGetActivityRespActivityInfoPrizeInfoProductInfoList> productInfoList) {
            this.productInfoList = productInfoList;
        }

        public Integer getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(Integer presentOrderId) {
            this.presentOrderId = presentOrderId;
        }
    }

    class WeChatGetActivityRespActivityInfo {
        /**
         * 活动基础信息
         */
        @JsonProperty("basic_info")
        private WeChatGetActivityRespActivityInfoBasicInfo basicInfo;
        /**
         * 活动礼物商品信息
         */
        @JsonProperty("prize_info")
        private WeChatGetActivityRespActivityInfoPrizeInfo prizeInfo;

        public WeChatGetActivityRespActivityInfoBasicInfo getBasicInfo() {
            return basicInfo;
        }

        public void setBasicInfo(WeChatGetActivityRespActivityInfoBasicInfo basicInfo) {
            this.basicInfo = basicInfo;
        }

        public WeChatGetActivityRespActivityInfoPrizeInfo getPrizeInfo() {
            return prizeInfo;
        }

        public void setPrizeInfo(WeChatGetActivityRespActivityInfoPrizeInfo prizeInfo) {
            this.prizeInfo = prizeInfo;
        }
    }

    class WeChatGetActivityRespActivity {
        /**
         * 活动id
         */
        @JsonProperty("activity_id")
        private Integer activityId;
        /**
         * 活动信息
         */
        @JsonProperty("info")
        private WeChatGetActivityRespActivityInfo info;
        /**
         * 活动状态
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }

        public WeChatGetActivityRespActivityInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetActivityRespActivityInfo info) {
            this.info = info;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetActivityResp extends WeChatBaseResp {
        /**
         * 活动信息
         */
        @JsonProperty("activity")
        private WeChatGetActivityRespActivity activity;

        public WeChatGetActivityRespActivity getActivity() {
            return activity;
        }

        public void setActivity(WeChatGetActivityRespActivity activity) {
            this.activity = activity;
        }
    }

    class WeChatSetPresentReceiverReqSubOrderList {
        /**
         * 礼物单子单订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 收礼者openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatSetPresentReceiverReq {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;
        /**
         * 礼物单子单列表
         */
        @JsonProperty("sub_order_list")
        private List<WeChatSetPresentReceiverReqSubOrderList> subOrderList;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public List<WeChatSetPresentReceiverReqSubOrderList> getSubOrderList() {
            return subOrderList;
        }

        public void setSubOrderList(List<WeChatSetPresentReceiverReqSubOrderList> subOrderList) {
            this.subOrderList = subOrderList;
        }
    }

    class WeChatSetPresentReceiverResp extends WeChatBaseResp {
    }

    class WeChatCreatePresentOrderReq {
        /**
         * 活动id
         */
        @JsonProperty("activity_id")
        private Integer activityId;
        /**
         * 用户openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 合作小店appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 礼物祝福语信息，最大100字符
         */
        @JsonProperty("wishmessage")
        private String wishmessage;
        /**
         * 指定活动商品
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 指定活动sku
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 幂等id
         * 非必填
         */
        @JsonProperty("idempotent_id")
        private String idempotentId;

        public Integer getActivityId() {
            return activityId;
        }

        public void setActivityId(Integer activityId) {
            this.activityId = activityId;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }

        public String getWishmessage() {
            return wishmessage;
        }

        public void setWishmessage(String wishmessage) {
            this.wishmessage = wishmessage;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getIdempotentId() {
            return idempotentId;
        }

        public void setIdempotentId(String idempotentId) {
            this.idempotentId = idempotentId;
        }
    }

    class WeChatCreatePresentOrderResp extends WeChatBaseResp {
        /**
         * 礼物单id
         */
        @JsonProperty("present_order_id")
        private Integer presentOrderId;
        /**
         * 外部app跳转业务类型(仅外部应用身份调用返回)
         */
        @JsonProperty("business_type")
        private String businessType;
        /**
         * 外部app跳转参数(仅外部应用身份调用返回)
         */
        @JsonProperty("query")
        private String query;

        public Integer getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(Integer presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public String getBusinessType() {
            return businessType;
        }

        public void setBusinessType(String businessType) {
            this.businessType = businessType;
        }

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }
    }

    class WeChatGetPresentListReqCreateTimeRange {
        /**
         * 开始时间，秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间，秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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

    class WeChatGetPresentListReqUpdateTimeRange {
        /**
         * 开始时间，秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间，秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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

    class WeChatGetPresentListReq {
        /**
         * 礼物单创建时间范围，时间范围至少填一个
         * 非必填
         */
        @JsonProperty("create_time_range")
        private WeChatGetPresentListReqCreateTimeRange createTimeRange;
        /**
         * 礼物单更新时间范围，时间范围至少填一个
         * 非必填
         */
        @JsonProperty("update_time_range")
        private WeChatGetPresentListReqUpdateTimeRange updateTimeRange;
        /**
         * 小店appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 每页数量(不超过100)
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 分页参数，上一页请求返回，首次置空即可
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;

        public WeChatGetPresentListReqCreateTimeRange getCreateTimeRange() {
            return createTimeRange;
        }

        public void setCreateTimeRange(WeChatGetPresentListReqCreateTimeRange createTimeRange) {
            this.createTimeRange = createTimeRange;
        }

        public WeChatGetPresentListReqUpdateTimeRange getUpdateTimeRange() {
            return updateTimeRange;
        }

        public void setUpdateTimeRange(WeChatGetPresentListReqUpdateTimeRange updateTimeRange) {
            this.updateTimeRange = updateTimeRange;
        }

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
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
    }

    class WeChatGetPresentListRespPresentOrderList {
        /**
         * -
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }
    }

    class WeChatGetPresentListResp extends WeChatBaseResp {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_list")
        private List<WeChatGetPresentListRespPresentOrderList> presentOrderList;
        /**
         * 分页参数，下一页请求时传入
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<WeChatGetPresentListRespPresentOrderList> getPresentOrderList() {
            return presentOrderList;
        }

        public void setPresentOrderList(List<WeChatGetPresentListRespPresentOrderList> presentOrderList) {
            this.presentOrderList = presentOrderList;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetReceiverOrderListReqCreateTimeRange {
        /**
         * 开始时间，秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间，秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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

    class WeChatGetReceiverOrderListReqUpdateTimeRange {
        /**
         * 开始时间，秒级时间戳（距离end_time不可超过7天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 结束时间，秒级时间戳（距离start_time不可超过7天）
         */
        @JsonProperty("end_time")
        private Integer endTime;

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

    class WeChatGetReceiverOrderListReq {
        /**
         * 订单创建时间范围，时间范围至少填一个
         * 非必填
         */
        @JsonProperty("create_time_range")
        private WeChatGetReceiverOrderListReqCreateTimeRange createTimeRange;
        /**
         * 订单更新时间范围，时间范围至少填一个
         * 非必填
         */
        @JsonProperty("update_time_range")
        private WeChatGetReceiverOrderListReqUpdateTimeRange updateTimeRange;
        /**
         * 小店appid
         */
        @JsonProperty("shop_appid")
        private String shopAppid;
        /**
         * 收礼者openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 每页数量(不超过100)
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 分页参数，上一页请求返回，首次置空即可
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;

        public WeChatGetReceiverOrderListReqCreateTimeRange getCreateTimeRange() {
            return createTimeRange;
        }

        public void setCreateTimeRange(WeChatGetReceiverOrderListReqCreateTimeRange createTimeRange) {
            this.createTimeRange = createTimeRange;
        }

        public WeChatGetReceiverOrderListReqUpdateTimeRange getUpdateTimeRange() {
            return updateTimeRange;
        }

        public void setUpdateTimeRange(WeChatGetReceiverOrderListReqUpdateTimeRange updateTimeRange) {
            this.updateTimeRange = updateTimeRange;
        }

        public String getShopAppid() {
            return shopAppid;
        }

        public void setShopAppid(String shopAppid) {
            this.shopAppid = shopAppid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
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
    }

    class WeChatGetReceiverOrderListRespOrderList {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;
        /**
         * 订单ID
         */
        @JsonProperty("order_id")
        private String orderId;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }
    }

    class WeChatGetReceiverOrderListResp extends WeChatBaseResp {
        /**
         * 订单列表
         */
        @JsonProperty("order_list")
        private List<WeChatGetReceiverOrderListRespOrderList> orderList;
        /**
         * 分页参数
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<WeChatGetReceiverOrderListRespOrderList> getOrderList() {
            return orderList;
        }

        public void setOrderList(List<WeChatGetReceiverOrderListRespOrderList> orderList) {
            this.orderList = orderList;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetPresentReq {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }
    }

    class WeChatGetPresentRespPresentPresentDetailPriceInfo {
        /**
         * 礼物单价格
         */
        @JsonProperty("order_price")
        private Integer orderPrice;

        public Integer getOrderPrice() {
            return orderPrice;
        }

        public void setOrderPrice(Integer orderPrice) {
            this.orderPrice = orderPrice;
        }
    }

    class WeChatGetPresentRespPresentPresentDetailPayInfo {
        /**
         * 礼物单支付时间
         */
        @JsonProperty("pay_time")
        private Integer payTime;

        public Integer getPayTime() {
            return payTime;
        }

        public void setPayTime(Integer payTime) {
            this.payTime = payTime;
        }
    }

    class WeChatGetPresentRespPresentPresentDetail {
        /**
         * 价格信息
         */
        @JsonProperty("price_info")
        private WeChatGetPresentRespPresentPresentDetailPriceInfo priceInfo;
        /**
         * 支付信息
         */
        @JsonProperty("pay_info")
        private WeChatGetPresentRespPresentPresentDetailPayInfo payInfo;
        /**
         * 祝福语
         */
        @JsonProperty("wishmessage")
        private String wishmessage;

        public WeChatGetPresentRespPresentPresentDetailPriceInfo getPriceInfo() {
            return priceInfo;
        }

        public void setPriceInfo(WeChatGetPresentRespPresentPresentDetailPriceInfo priceInfo) {
            this.priceInfo = priceInfo;
        }

        public WeChatGetPresentRespPresentPresentDetailPayInfo getPayInfo() {
            return payInfo;
        }

        public void setPayInfo(WeChatGetPresentRespPresentPresentDetailPayInfo payInfo) {
            this.payInfo = payInfo;
        }

        public String getWishmessage() {
            return wishmessage;
        }

        public void setWishmessage(String wishmessage) {
            this.wishmessage = wishmessage;
        }
    }

    class WeChatGetPresentRespPresentSubOrderList {
        /**
         * 子单订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 收礼者openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 子单订单状态
         */
        @JsonProperty("status")
        private Integer status;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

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
    }

    class WeChatGetPresentRespPresent {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;
        /**
         * 创建时间，秒级时间戳
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 礼物单详情
         */
        @JsonProperty("present_detail")
        private WeChatGetPresentRespPresentPresentDetail presentDetail;
        /**
         * 礼物单中的子单列表
         */
        @JsonProperty("sub_order_list")
        private List<WeChatGetPresentRespPresentSubOrderList> subOrderList;
        /**
         * 礼物单是否付款 0：已付款 1：无需付款。商家选择自己店铺的商
         * 品在公众号/服务号/企业微信/小程序/小游戏/直播间等场景送礼
         * 物时，无需付款
         */
        @JsonProperty("is_b2c_free_present")
        private Boolean isB2cFreePresent;
        /**
         * 礼物单关联的活动ID
         */
        @JsonProperty("activity_id")
        private String activityId;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public WeChatGetPresentRespPresentPresentDetail getPresentDetail() {
            return presentDetail;
        }

        public void setPresentDetail(WeChatGetPresentRespPresentPresentDetail presentDetail) {
            this.presentDetail = presentDetail;
        }

        public List<WeChatGetPresentRespPresentSubOrderList> getSubOrderList() {
            return subOrderList;
        }

        public void setSubOrderList(List<WeChatGetPresentRespPresentSubOrderList> subOrderList) {
            this.subOrderList = subOrderList;
        }

        public Boolean getIsB2cFreePresent() {
            return isB2cFreePresent;
        }

        public void setIsB2cFreePresent(Boolean isB2cFreePresent) {
            this.isB2cFreePresent = isB2cFreePresent;
        }

        public String getActivityId() {
            return activityId;
        }

        public void setActivityId(String activityId) {
            this.activityId = activityId;
        }
    }

    class WeChatGetPresentResp extends WeChatBaseResp {
        /**
         * 礼物单结构
         */
        @JsonProperty("present")
        private WeChatGetPresentRespPresent present;

        public WeChatGetPresentRespPresent getPresent() {
            return present;
        }

        public void setPresent(WeChatGetPresentRespPresent present) {
            this.present = present;
        }
    }

    class WeChatSetPresentWishmessageReq {
        /**
         * 礼物单ID
         */
        @JsonProperty("present_order_id")
        private String presentOrderId;
        /**
         * 祝福语信息
         */
        @JsonProperty("wish_message")
        private String wishMessage;

        public String getPresentOrderId() {
            return presentOrderId;
        }

        public void setPresentOrderId(String presentOrderId) {
            this.presentOrderId = presentOrderId;
        }

        public String getWishMessage() {
            return wishMessage;
        }

        public void setWishMessage(String wishMessage) {
            this.wishMessage = wishMessage;
        }
    }

    class WeChatSetPresentWishmessageResp extends WeChatBaseResp {
    }
}
