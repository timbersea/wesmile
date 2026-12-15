package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 商品限时抢购接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopFlashSaleService {

    /**
     * 添加限时抢购任务
     * 接口英文名：addlimiteddiscounttask
     * 可通过该接口添加限时抢购任务
     */
    @POST("channels/ec/product/limiteddiscounttask/add")
    WeChatAddlimiteddiscounttaskResp addlimiteddiscounttask(
            @Body WeChatAddlimiteddiscounttaskReq req);

    /**
     * 获取限时抢购任务列表
     * 接口英文名：getlimiteddiscounttasklist
     * 可通过该接口获取限时抢购任务
     */
    @POST("channels/ec/product/limiteddiscounttask/list/get")
    WeChatGetlimiteddiscounttasklistResp getlimiteddiscounttasklist(
            @Body WeChatGetlimiteddiscounttasklistReq req);

    /**
     * 停止限时抢购任务
     * 接口英文名：stoplimiteddiscounttask
     * 可通过该接口**提前结束**限时抢购任务
     */
    @POST("channels/ec/product/limiteddiscounttask/stop")
    WeChatStoplimiteddiscounttaskResp stoplimiteddiscounttask(
            @Body WeChatStoplimiteddiscounttaskReq req);

    /**
     * 删除限时抢购任务
     * 接口英文名：deletelimiteddiscounttask
     * 通过该接口可删除**已结束**的限时抢购任务。
     */
    @POST("channels/ec/product/limiteddiscounttask/delete")
    WeChatDeletelimiteddiscounttaskResp deletelimiteddiscounttask(
            @Body WeChatDeletelimiteddiscounttaskReq req);

    /**
     * 更新限时抢购任务
     * 接口英文名：updatelimiteddiscounttask
     * 可通过该接口更新限时抢购任务
     */
    @POST("channels/ec/product/limiteddiscounttask/update")
    WeChatUpdatelimiteddiscounttaskResp updatelimiteddiscounttask(
            @Body WeChatUpdatelimiteddiscounttaskReq req);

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

    class WeChatAddlimiteddiscounttaskReqLimitedDiscountSkus {
        /**
         * 参与抢购的商品 ID 下，不同规格（ SKU ）的商品信息
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * SKU 的抢购价格，必须小于原价（原价为 1 分钱的商品无法创建
         * 抢购任务）
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 参与抢购的商品库存，必须小于等于现有库存
         */
        @JsonProperty("sale_stock")
        private Integer saleStock;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getSaleStock() {
            return saleStock;
        }

        public void setSaleStock(Integer saleStock) {
            this.saleStock = saleStock;
        }
    }

    class WeChatAddlimiteddiscounttaskReq {
        /**
         * 参与抢购的商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 限时抢购任务开始时间(秒级时间戳)，只能取大于等于当前时间的
         * 值(允许有最多十分钟的误差)，且距离当前时间不得超过一年（ 3
         * 65 天）
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 限时抢购任务结束时间(秒级时间戳)，必须大于当前时间以及 sta
         * rt_time ，且距离当前时间不得超过一年（ 365 天）
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * limited_discount_skus
         */
        @JsonProperty("limited_discount_skus")
        private List<WeChatAddlimiteddiscounttaskReqLimitedDiscountSkus> limitedDiscountSkus;
        /**
         * 活动名称(仅商家可见，最长 50 个字符)
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 是否开启限购
         * 非必填
         */
        @JsonProperty("is_limit_purchase")
        private Boolean isLimitPurchase;
        /**
         * 限购数量（ is_limit_purchase 为 true 时有效，需大于 0 ）
         * 非必填
         */
        @JsonProperty("limit_purchase_num")
        private Integer limitPurchaseNum;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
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

        public List<WeChatAddlimiteddiscounttaskReqLimitedDiscountSkus> getLimitedDiscountSkus() {
            return limitedDiscountSkus;
        }

        public void setLimitedDiscountSkus(List<WeChatAddlimiteddiscounttaskReqLimitedDiscountSkus> limitedDiscountSkus) {
            this.limitedDiscountSkus = limitedDiscountSkus;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Boolean getIsLimitPurchase() {
            return isLimitPurchase;
        }

        public void setIsLimitPurchase(Boolean isLimitPurchase) {
            this.isLimitPurchase = isLimitPurchase;
        }

        public Integer getLimitPurchaseNum() {
            return limitPurchaseNum;
        }

        public void setLimitPurchaseNum(Integer limitPurchaseNum) {
            this.limitPurchaseNum = limitPurchaseNum;
        }
    }

    class WeChatAddlimiteddiscounttaskResp extends WeChatBaseResp {
        /**
         * 限时抢购任务 ID ，创建成功后返回
         */
        @JsonProperty("task_id")
        private String taskId;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatGetlimiteddiscounttasklistReq {
        /**
         * 指定获取某个 status 状态下的限时抢购任务列表，如果不填，则
         * 获取所有状态下的限时抢购任务列表。0=限时抢购任务创建完成，
         * 未开始，此时不能直接调用删除接口，1=限时抢购任务进行中，此
         * 时不能直接调用删除接口，2=限时抢购任务已结束
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 每页数量(默认 10 ，不超过 50)
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 由上次请求返回，记录翻页的上下文，传入时会从上次返回的结果
         * 往后翻一页，不传默认获取第一页数据
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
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

    class WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasksLimitedDiscountSkus {
        /**
         * 限时抢购任务下不同的 sku_id
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 该 sku_id 的抢购价格
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 该 sku_id 设置的抢购数量
         */
        @JsonProperty("sale_stock")
        private Integer saleStock;
        /**
         * SKU 所属商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * SKU 剩余抢购库存
         */
        @JsonProperty("remaining_stock")
        private Integer remainingStock;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getSaleStock() {
            return saleStock;
        }

        public void setSaleStock(Integer saleStock) {
            this.saleStock = saleStock;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getRemainingStock() {
            return remainingStock;
        }

        public void setRemainingStock(Integer remainingStock) {
            this.remainingStock = remainingStock;
        }
    }

    class WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasks {
        /**
         * 限时抢购任务 ID
         */
        @JsonProperty("task_id")
        private String taskId;
        /**
         * 抢购商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 限时抢购任务状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 限时抢购任务创建时间(秒级时间戳)
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 限时抢购任务开始时间(秒级时间戳)
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 限时抢购任务结束时间(秒级时间戳)
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * limited_discount_skus
         */
        @JsonProperty("limited_discount_skus")
        private List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasksLimitedDiscountSkus> limitedDiscountSkus;
        /**
         * 活动名称
         */
        @JsonProperty("title")
        private String title;
        /**
         * 限购数量（ 0 表示不限购）
         */
        @JsonProperty("limit_purchase_num")
        private Integer limitPurchaseNum;
        /**
         * 活动支付 GMV
         */
        @JsonProperty("discount_pay_gmv")
        private Integer discountPayGmv;
        /**
         * 活动支付 UV
         */
        @JsonProperty("discount_pay_uv")
        private Integer discountPayUv;
        /**
         * 活动支付订单数
         */
        @JsonProperty("discount_pay_order_cnt")
        private Integer discountPayOrderCnt;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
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

        public List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasksLimitedDiscountSkus> getLimitedDiscountSkus() {
            return limitedDiscountSkus;
        }

        public void setLimitedDiscountSkus(List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasksLimitedDiscountSkus> limitedDiscountSkus) {
            this.limitedDiscountSkus = limitedDiscountSkus;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Integer getLimitPurchaseNum() {
            return limitPurchaseNum;
        }

        public void setLimitPurchaseNum(Integer limitPurchaseNum) {
            this.limitPurchaseNum = limitPurchaseNum;
        }

        public Integer getDiscountPayGmv() {
            return discountPayGmv;
        }

        public void setDiscountPayGmv(Integer discountPayGmv) {
            this.discountPayGmv = discountPayGmv;
        }

        public Integer getDiscountPayUv() {
            return discountPayUv;
        }

        public void setDiscountPayUv(Integer discountPayUv) {
            this.discountPayUv = discountPayUv;
        }

        public Integer getDiscountPayOrderCnt() {
            return discountPayOrderCnt;
        }

        public void setDiscountPayOrderCnt(Integer discountPayOrderCnt) {
            this.discountPayOrderCnt = discountPayOrderCnt;
        }
    }

    class WeChatGetlimiteddiscounttasklistResp extends WeChatBaseResp {
        /**
         * 限时抢购信息
         */
        @JsonProperty("limited_discount_tasks")
        private List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasks> limitedDiscountTasks;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 商品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasks> getLimitedDiscountTasks() {
            return limitedDiscountTasks;
        }

        public void setLimitedDiscountTasks(List<WeChatGetlimiteddiscounttasklistRespLimitedDiscountTasks> limitedDiscountTasks) {
            this.limitedDiscountTasks = limitedDiscountTasks;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatStoplimiteddiscounttaskReq {
        /**
         * 限时抢购任务 ID
         */
        @JsonProperty("task_id")
        private String taskId;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatStoplimiteddiscounttaskResp extends WeChatBaseResp {
    }

    class WeChatDeletelimiteddiscounttaskReq {
        /**
         * 限时抢购任务 ID
         */
        @JsonProperty("task_id")
        private String taskId;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatDeletelimiteddiscounttaskResp extends WeChatBaseResp {
    }

    class WeChatUpdatelimiteddiscounttaskReqLimitedDiscountSkus {
        /**
         * SKU所属商品ID（修改SKU时必传）
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * SKU ID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * SKU的抢购价格
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 参与抢购的商品库存
         */
        @JsonProperty("sale_stock")
        private Integer saleStock;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getSaleStock() {
            return saleStock;
        }

        public void setSaleStock(Integer saleStock) {
            this.saleStock = saleStock;
        }
    }

    class WeChatUpdatelimiteddiscounttaskReq {
        /**
         * 限时抢购任务ID
         */
        @JsonProperty("task_id")
        private String taskId;
        /**
         * 当前活动状态（乐观锁校验，传入时校验与实际状态是否一致。0=
         * 待开始, 1=进行中）
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 限时抢购任务开始时间(秒级时间戳)
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 限时抢购任务结束时间(秒级时间戳)
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 活动名称(仅商家可见，最长50个字符)
         */
        @JsonProperty("title")
        private String title;
        /**
         * SKU抢购信息列表，修改SKU时必须传入product_id
         */
        @JsonProperty("limited_discount_skus")
        private List<WeChatUpdatelimiteddiscounttaskReqLimitedDiscountSkus> limitedDiscountSkus;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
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

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<WeChatUpdatelimiteddiscounttaskReqLimitedDiscountSkus> getLimitedDiscountSkus() {
            return limitedDiscountSkus;
        }

        public void setLimitedDiscountSkus(List<WeChatUpdatelimiteddiscounttaskReqLimitedDiscountSkus> limitedDiscountSkus) {
            this.limitedDiscountSkus = limitedDiscountSkus;
        }
    }

    class WeChatUpdatelimiteddiscounttaskResp extends WeChatBaseResp {
        /**
         * 限时抢购任务ID
         */
        @JsonProperty("task_id")
        private Integer taskId;
        /**
         * 活动名称
         */
        @JsonProperty("title")
        private String title;

        public Integer getTaskId() {
            return taskId;
        }

        public void setTaskId(Integer taskId) {
            this.taskId = taskId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }
}
