package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 库存接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopStockService {

    /**
     * 获取库存
     * 接口英文名：getstock
     * 通过该接口可以获取微信小店的商品库存信息
     */
    @POST("channels/ec/product/stock/get")
    WeChatGetstockResp getstock(
            @Body WeChatGetstockReq req);

    /**
     * 批量获取库存信息
     * 接口英文名：batchgetstock
     * 通过该接口可以根据商品 ID 获取当前商品下所有 sku 的库存
     */
    @POST("channels/ec/product/stock/batchget")
    WeChatBatchgetstockResp batchgetstock(
            @Body WeChatBatchgetstockReq req);

    /**
     * 获取库存流水
     * 接口英文名：getstockflow
     * 通过该接口可以获取视频号小店的商品库存流水
     */
    @POST("channels/ec/product/stock/getflow")
    WeChatGetstockflowResp getstockflow(
            @Body WeChatGetstockflowReq req);

    /**
     * 快速更新库存
     * 接口英文名：updatestock
     * 可通过该接口快速更新微信小店商品的库存
     */
    @POST("channels/ec/product/stock/update")
    WeChatUpdatestockResp updatestock(
            @Body WeChatUpdatestockReq req);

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

    class WeChatGetstockReq {
        /**
         * 内部商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 内部 sku_id
         */
        @JsonProperty("sku_id")
        private String skuId;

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
    }

    class WeChatGetstockRespDataWarehouseStocks {
        /**
         * 区域库存外部 id
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 区域库存数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 区域库存的锁定库存（已下单未支付的库存）数量
         */
        @JsonProperty("lock_stock")
        private Integer lockStock;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public Integer getLockStock() {
            return lockStock;
        }

        public void setLockStock(Integer lockStock) {
            this.lockStock = lockStock;
        }
    }

    class WeChatGetstockRespData {
        /**
         * 限时抢购库存数量（已废弃，默认返回 0 ）
         */
        @JsonProperty("limited_discount_stock_num")
        private Integer limitedDiscountStockNum;
        /**
         * 通用库存数量
         */
        @JsonProperty("normal_stock_num")
        private Integer normalStockNum;
        /**
         * 库存总量：通用库存数量 + 区域库存总量
         */
        @JsonProperty("total_stock_num")
        private Integer totalStockNum;
        /**
         * 区域库存
         */
        @JsonProperty("warehouse_stocks")
        private List<WeChatGetstockRespDataWarehouseStocks> warehouseStocks;

        public Integer getLimitedDiscountStockNum() {
            return limitedDiscountStockNum;
        }

        public void setLimitedDiscountStockNum(Integer limitedDiscountStockNum) {
            this.limitedDiscountStockNum = limitedDiscountStockNum;
        }

        public Integer getNormalStockNum() {
            return normalStockNum;
        }

        public void setNormalStockNum(Integer normalStockNum) {
            this.normalStockNum = normalStockNum;
        }

        public Integer getTotalStockNum() {
            return totalStockNum;
        }

        public void setTotalStockNum(Integer totalStockNum) {
            this.totalStockNum = totalStockNum;
        }

        public List<WeChatGetstockRespDataWarehouseStocks> getWarehouseStocks() {
            return warehouseStocks;
        }

        public void setWarehouseStocks(List<WeChatGetstockRespDataWarehouseStocks> warehouseStocks) {
            this.warehouseStocks = warehouseStocks;
        }
    }

    class WeChatGetstockResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetstockRespData data;

        public WeChatGetstockRespData getData() {
            return data;
        }

        public void setData(WeChatGetstockRespData data) {
            this.data = data;
        }
    }

    class WeChatBatchgetstockReq {
        /**
         * 商品 ID 列表，上限为 50
         */
        @JsonProperty("product_id")
        private List<String> productId;
        /**
         * 不填默认为 0
         * 非必填
         */
        @JsonProperty("stock_type")
        private Integer stockType;
        /**
         * 达人的视频号 finder_id ，若 StockType 为 1 则必填
         * 非必填
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 库存类型 id ，若 StockType 不为 0 且不为 1 则必填
         * 非必填
         */
        @JsonProperty("stock_type_id")
        private String stockTypeId;

        public List<String> getProductId() {
            return productId;
        }

        public void setProductId(List<String> productId) {
            this.productId = productId;
        }

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public String getStockTypeId() {
            return stockTypeId;
        }

        public void setStockTypeId(String stockTypeId) {
            this.stockTypeId = stockTypeId;
        }
    }

    class WeChatBatchgetstockRespDataSpuStockListSkuStockWarehouseStocks {
        /**
         * 区域库存外部 id
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 区域库存数量
         */
        @JsonProperty("num")
        private Integer num;
        /**
         * 区域库存的锁定库存（已下单未支付的库存）数量
         */
        @JsonProperty("lock_stock")
        private Integer lockStock;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }

        public Integer getLockStock() {
            return lockStock;
        }

        public void setLockStock(Integer lockStock) {
            this.lockStock = lockStock;
        }
    }

    class WeChatBatchgetstockRespDataSpuStockListSkuStock {
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 普通/通用库存数量
         */
        @JsonProperty("normal_stock_num")
        private Integer normalStockNum;
        /**
         * 限时抢购库存数量（已废弃，默认返回 0 ）
         */
        @JsonProperty("limited_discount_stock_num")
        private Integer limitedDiscountStockNum;
        /**
         * 区域库存
         */
        @JsonProperty("warehouse_stocks")
        private List<WeChatBatchgetstockRespDataSpuStockListSkuStockWarehouseStocks> warehouseStocks;
        /**
         * 达人专属计划营销库存数量
         */
        @JsonProperty("finder_total_num")
        private Integer finderTotalNum;
        /**
         * 库存总量：普通/通用库存数量 + 区域库存总量 + 直播预热/专享
         * 库存
         */
        @JsonProperty("total_stock_num")
        private Integer totalStockNum;
        /**
         * 直播预热专属库存
         */
        @JsonProperty("exclusive_num")
        private Integer exclusiveNum;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public Integer getNormalStockNum() {
            return normalStockNum;
        }

        public void setNormalStockNum(Integer normalStockNum) {
            this.normalStockNum = normalStockNum;
        }

        public Integer getLimitedDiscountStockNum() {
            return limitedDiscountStockNum;
        }

        public void setLimitedDiscountStockNum(Integer limitedDiscountStockNum) {
            this.limitedDiscountStockNum = limitedDiscountStockNum;
        }

        public List<WeChatBatchgetstockRespDataSpuStockListSkuStockWarehouseStocks> getWarehouseStocks() {
            return warehouseStocks;
        }

        public void setWarehouseStocks(List<WeChatBatchgetstockRespDataSpuStockListSkuStockWarehouseStocks> warehouseStocks) {
            this.warehouseStocks = warehouseStocks;
        }

        public Integer getFinderTotalNum() {
            return finderTotalNum;
        }

        public void setFinderTotalNum(Integer finderTotalNum) {
            this.finderTotalNum = finderTotalNum;
        }

        public Integer getTotalStockNum() {
            return totalStockNum;
        }

        public void setTotalStockNum(Integer totalStockNum) {
            this.totalStockNum = totalStockNum;
        }

        public Integer getExclusiveNum() {
            return exclusiveNum;
        }

        public void setExclusiveNum(Integer exclusiveNum) {
            this.exclusiveNum = exclusiveNum;
        }
    }

    class WeChatBatchgetstockRespDataSpuStockList {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * sku 库存
         */
        @JsonProperty("sku_stock")
        private List<WeChatBatchgetstockRespDataSpuStockListSkuStock> skuStock;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public List<WeChatBatchgetstockRespDataSpuStockListSkuStock> getSkuStock() {
            return skuStock;
        }

        public void setSkuStock(List<WeChatBatchgetstockRespDataSpuStockListSkuStock> skuStock) {
            this.skuStock = skuStock;
        }
    }

    class WeChatBatchgetstockRespData {
        /**
         * spu 库存
         */
        @JsonProperty("spu_stock_list")
        private List<WeChatBatchgetstockRespDataSpuStockList> spuStockList;

        public List<WeChatBatchgetstockRespDataSpuStockList> getSpuStockList() {
            return spuStockList;
        }

        public void setSpuStockList(List<WeChatBatchgetstockRespDataSpuStockList> spuStockList) {
            this.spuStockList = spuStockList;
        }
    }

    class WeChatBatchgetstockResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatBatchgetstockRespData data;

        public WeChatBatchgetstockRespData getData() {
            return data;
        }

        public void setData(WeChatBatchgetstockRespData data) {
            this.data = data;
        }
    }

    class WeChatGetstockflowReq {
        /**
         * 内部商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 内部 sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 库存类型
         */
        @JsonProperty("stock_type")
        private Integer stockType;
        /**
         * 达人的视频号 finder_id ，若 StockType 为 1 则必填
         * 非必填
         */
        @JsonProperty("finder_id")
        private String finderId;
        /**
         * 时间范围开始时间戳，秒级
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 时间范围结束时间戳，秒级
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 库存事件类型
         * 非必填
         */
        @JsonProperty("op_type_list")
        private String opTypeList;
        /**
         * 每页数量
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 由上次请求返回，记录翻页的上下文。传入时会从上次返回的结果
         * 往后翻一页，不传默认获取第一页数据
         * 非必填
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 库存类型 id ，若 StockType 不为 0 且不为 1 则必填
         * 非必填
         */
        @JsonProperty("stock_type_id")
        private String stockTypeId;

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

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }

        public Integer getBeginTime() {
            return beginTime;
        }

        public void setBeginTime(Integer beginTime) {
            this.beginTime = beginTime;
        }

        public Integer getEndTime() {
            return endTime;
        }

        public void setEndTime(Integer endTime) {
            this.endTime = endTime;
        }

        public String getOpTypeList() {
            return opTypeList;
        }

        public void setOpTypeList(String opTypeList) {
            this.opTypeList = opTypeList;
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

        public String getStockTypeId() {
            return stockTypeId;
        }

        public void setStockTypeId(String stockTypeId) {
            this.stockTypeId = stockTypeId;
        }
    }

    class WeChatGetstockflowRespDataStockFlowInfoListExtInfo {
        /**
         * 归还的源库存子类型，枚举值参考下文，该字段仅对仅对 op_type
         * =7 生效
         */
        @JsonProperty("unmove_from_stock_sub_type")
        private Integer unmoveFromStockSubType;
        /**
         * 分配的目标库存子类型，枚举值参考下文，该字段仅对仅对 op_ty
         * pe=6 生效
         */
        @JsonProperty("move_to_stock_sub_type")
        private Integer moveToStockSubType;
        /**
         * 操作来源，该字段仅对 op_type=1/2/3 生效。2=API（开发者调用
         * ），3=API（服务商代调用），5=手机端，6=web端
         */
        @JsonProperty("upload_source")
        private Integer uploadSource;
        /**
         * 订单 id ，该字段仅对 op_type=4/5 生效
         */
        @JsonProperty("order_id")
        private Integer orderId;
        /**
         * 区域仓库 id ，该字段仅对 stock_sub_type=3 生效
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 限时抢购任务 id ，该字段仅对 stock_sub_type=2 生效
         */
        @JsonProperty("limited_discount_id")
        private Integer limitedDiscountId;
        /**
         * 达人的视频号 finder_id ，该字段仅对 move_to_stock_sub_type
         * =4 和 unmove_from_stock_sub_type=4 生效
         */
        @JsonProperty("finder_id")
        private String finderId;

        public Integer getUnmoveFromStockSubType() {
            return unmoveFromStockSubType;
        }

        public void setUnmoveFromStockSubType(Integer unmoveFromStockSubType) {
            this.unmoveFromStockSubType = unmoveFromStockSubType;
        }

        public Integer getMoveToStockSubType() {
            return moveToStockSubType;
        }

        public void setMoveToStockSubType(Integer moveToStockSubType) {
            this.moveToStockSubType = moveToStockSubType;
        }

        public Integer getUploadSource() {
            return uploadSource;
        }

        public void setUploadSource(Integer uploadSource) {
            this.uploadSource = uploadSource;
        }

        public Integer getOrderId() {
            return orderId;
        }

        public void setOrderId(Integer orderId) {
            this.orderId = orderId;
        }

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public Integer getLimitedDiscountId() {
            return limitedDiscountId;
        }

        public void setLimitedDiscountId(Integer limitedDiscountId) {
            this.limitedDiscountId = limitedDiscountId;
        }

        public String getFinderId() {
            return finderId;
        }

        public void setFinderId(String finderId) {
            this.finderId = finderId;
        }
    }

    class WeChatGetstockflowRespDataStockFlowInfoList {
        /**
         * 操作数量
         */
        @JsonProperty("amount")
        private Integer amount;
        /**
         * 开始数量
         */
        @JsonProperty("beginning_amount")
        private Integer beginningAmount;
        /**
         * 结束数量
         */
        @JsonProperty("ending_amount")
        private Integer endingAmount;
        /**
         * 本次开始结束数量的库存子类型
         */
        @JsonProperty("stock_sub_type")
        private Integer stockSubType;
        /**
         * 库存事件类型
         */
        @JsonProperty("op_type")
        private Integer opType;
        /**
         * 流水发生时间，秒级时间戳
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 额外信息
         */
        @JsonProperty("ext_info")
        private WeChatGetstockflowRespDataStockFlowInfoListExtInfo extInfo;

        public Integer getAmount() {
            return amount;
        }

        public void setAmount(Integer amount) {
            this.amount = amount;
        }

        public Integer getBeginningAmount() {
            return beginningAmount;
        }

        public void setBeginningAmount(Integer beginningAmount) {
            this.beginningAmount = beginningAmount;
        }

        public Integer getEndingAmount() {
            return endingAmount;
        }

        public void setEndingAmount(Integer endingAmount) {
            this.endingAmount = endingAmount;
        }

        public Integer getStockSubType() {
            return stockSubType;
        }

        public void setStockSubType(Integer stockSubType) {
            this.stockSubType = stockSubType;
        }

        public Integer getOpType() {
            return opType;
        }

        public void setOpType(Integer opType) {
            this.opType = opType;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public WeChatGetstockflowRespDataStockFlowInfoListExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatGetstockflowRespDataStockFlowInfoListExtInfo extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatGetstockflowRespData {
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 库存流水
         */
        @JsonProperty("stock_flow_info_list")
        private List<WeChatGetstockflowRespDataStockFlowInfoList> stockFlowInfoList;

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public List<WeChatGetstockflowRespDataStockFlowInfoList> getStockFlowInfoList() {
            return stockFlowInfoList;
        }

        public void setStockFlowInfoList(List<WeChatGetstockflowRespDataStockFlowInfoList> stockFlowInfoList) {
            this.stockFlowInfoList = stockFlowInfoList;
        }
    }

    class WeChatGetstockflowResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetstockflowRespData data;

        public WeChatGetstockflowRespData getData() {
            return data;
        }

        public void setData(WeChatGetstockflowRespData data) {
            this.data = data;
        }
    }

    class WeChatUpdatestockReq {
        /**
         * 内部商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 内部 sku_id
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 修改类型。 1=增加，2=减少，3=设置。 建议使用 1 或 2 ，不建
         * 议使用 3 ，因为使用 3 在高并发场景可能会出现预期外表现
         */
        @JsonProperty("diff_type")
        private Integer diffType;
        /**
         * 增加、减少或者设置的库存值。
         */
        @JsonProperty("num")
        private Integer num;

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

        public Integer getDiffType() {
            return diffType;
        }

        public void setDiffType(Integer diffType) {
            this.diffType = diffType;
        }

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }
    }

    class WeChatUpdatestockResp extends WeChatBaseResp {
    }
}
