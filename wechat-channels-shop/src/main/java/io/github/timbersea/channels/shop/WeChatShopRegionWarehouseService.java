package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 区域仓库接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopRegionWarehouseService {

    /**
     * 创建区域仓库
     * 接口英文名：createwarehouse
     * 通过该接口可创建区域仓库。
     */
    @POST("channels/ec/warehouse/create")
    WeChatCreatewarehouseResp createwarehouse(
            @Body WeChatCreatewarehouseReq req);

    /**
     * 查询区域仓库列表
     * 接口英文名：getwarehouselist
     * 通过该接口可对区域仓库列表进行查询，查询结果将按照创建时间升序排序。
     */
    @POST("channels/ec/warehouse/list/get")
    WeChatGetwarehouselistResp getwarehouselist(
            @Body WeChatGetwarehouselistReq req);

    /**
     * 获取区域仓库
     * 接口英文名：getwarehouse
     * 通过该接口可获取区域仓库信息。
     */
    @POST("channels/ec/warehouse/get")
    WeChatGetwarehouseResp getwarehouse(
            @Body WeChatGetwarehouseReq req);

    /**
     * 修改区域仓库详情
     * 接口英文名：updatewarehousedetail
     * 通过此接口可对区域仓库详情信息进行修改。
     */
    @POST("channels/ec/warehouse/detail/update")
    WeChatUpdatewarehousedetailResp updatewarehousedetail(
            @Body WeChatUpdatewarehousedetailReq req);

    /**
     * 批量增加覆盖区域
     * 接口英文名：addcoverlocations
     * 通过该接口区域仓库可进行批量增加覆盖区域操作。
     */
    @POST("channels/ec/warehouse/coverlocations/add")
    WeChatAddcoverlocationsResp addcoverlocations(
            @Body WeChatAddcoverlocationsReq req);

    /**
     * 批量删除覆盖区域
     * 接口英文名：delcoverlocations
     * 通过该接口区域仓库可进行批量删除覆盖区域操作。
     */
    @POST("channels/ec/warehouse/coverlocations/del")
    WeChatDelcoverlocationsResp delcoverlocations(
            @Body WeChatDelcoverlocationsReq req);

    /**
     * 获取指定地址下区域仓库的优先级
     * 接口英文名：getaddressprioritysort
     * 通过该接口可获取指定地址下区域仓库的优先级。
     */
    @POST("channels/ec/warehouse/address/prioritysort/get")
    WeChatGetaddressprioritysortResp getaddressprioritysort(
            @Body WeChatGetaddressprioritysortReq req);

    /**
     * 设置指定地址下区域仓库的优先级
     * 接口英文名：setaddressprioritysort
     * 可通过该接口对指定地址下区域仓库的优先级进行设置。
     */
    @POST("channels/ec/warehouse/address/prioritysort/set")
    WeChatSetaddressprioritysortResp setaddressprioritysort(
            @Body WeChatSetaddressprioritysortReq req);

    /**
     * 更新区域仓库存数量
     * 接口英文名：updatewarehousestock
     * 通过该接口区域仓库可对区域仓库存数量进行更新操作。
     */
    @POST("channels/ec/warehouse/stock/update")
    WeChatUpdatewarehousestockResp updatewarehousestock(
            @Body WeChatUpdatewarehousestockReq req);

    /**
     * 获取区域仓库存数量
     * 接口英文名：getwarehousestock
     * 通过该接口可获取区域仓库存数量。
     */
    @POST("channels/ec/warehouse/stock/get")
    WeChatGetwarehousestockResp getwarehousestock(
            @Body WeChatGetwarehousestockReq req);

    /**
     * 获取地址行政编码
     * 接口英文名：getaddresscode
     * 通过该接口可获取地址行政编码信息，最多获取4级地址的行政编码。
     */
    @POST("channels/ec/basics/addresscode/get")
    WeChatGetaddresscodeResp getaddresscode(
            @Body WeChatGetaddresscodeReq req);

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

    class WeChatCreatewarehouseReqCoverLocations {
        /**
         * 省份地址编码
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码
         * 非必填
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码
         * 非必填
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码
         * 非必填
         */
        @JsonProperty("address_id4")
        private Integer addressId4;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }
    }

    class WeChatCreatewarehouseReq {
        /**
         * 外部仓库ID，一个店铺下，同一个外部ID只能创建一个仓库，最大
         * 128字符
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 仓库名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 仓库介绍
         */
        @JsonProperty("intro")
        private String intro;
        /**
         * 覆盖区域，可以在创建后添加
         * 非必填
         */
        @JsonProperty("cover_locations")
        private List<WeChatCreatewarehouseReqCoverLocations> coverLocations;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }

        public List<WeChatCreatewarehouseReqCoverLocations> getCoverLocations() {
            return coverLocations;
        }

        public void setCoverLocations(List<WeChatCreatewarehouseReqCoverLocations> coverLocations) {
            this.coverLocations = coverLocations;
        }
    }

    class WeChatCreatewarehouseResp extends WeChatBaseResp {
    }

    class WeChatGetwarehouselistReq {
        /**
         * 每页数量（最大不超过10）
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

    class WeChatGetwarehouselistRespData {
        /**
         * 外部仓库ID
         */
        @JsonProperty("out_warehouse_ids")
        private List<Integer> outWarehouseIds;
        /**
         * 本次翻页的上下文，用于请求下一页，如果是空，则当前是最后一
         * 页
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<Integer> getOutWarehouseIds() {
            return outWarehouseIds;
        }

        public void setOutWarehouseIds(List<Integer> outWarehouseIds) {
            this.outWarehouseIds = outWarehouseIds;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetwarehouselistResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetwarehouselistRespData data;

        public WeChatGetwarehouselistRespData getData() {
            return data;
        }

        public void setData(WeChatGetwarehouselistRespData data) {
            this.data = data;
        }
    }

    class WeChatGetwarehouseReq {
        /**
         * 外部仓库ID，参考查询区域仓库列表接口
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }
    }

    class WeChatGetwarehouseRespDataCoverLocations {
        /**
         * 省份地址编码
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码
         */
        @JsonProperty("address_id4")
        private Integer addressId4;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }
    }

    class WeChatGetwarehouseRespData {
        /**
         * 外部仓库ID
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 仓库名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 仓库介绍
         */
        @JsonProperty("intro")
        private String intro;
        /**
         * 覆盖区域
         */
        @JsonProperty("cover_locations")
        private List<WeChatGetwarehouseRespDataCoverLocations> coverLocations;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }

        public List<WeChatGetwarehouseRespDataCoverLocations> getCoverLocations() {
            return coverLocations;
        }

        public void setCoverLocations(List<WeChatGetwarehouseRespDataCoverLocations> coverLocations) {
            this.coverLocations = coverLocations;
        }
    }

    class WeChatGetwarehouseResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatGetwarehouseRespData data;

        public WeChatGetwarehouseRespData getData() {
            return data;
        }

        public void setData(WeChatGetwarehouseRespData data) {
            this.data = data;
        }
    }

    class WeChatUpdatewarehousedetailReq {
        /**
         * 外部仓库ID，参考查询区域仓库列表接口
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 仓库名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 仓库介绍
         */
        @JsonProperty("intro")
        private String intro;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }
    }

    class WeChatUpdatewarehousedetailResp extends WeChatBaseResp {
    }

    class WeChatAddcoverlocationsReqCoverLocations {
        /**
         * 省份地址编码，可从获取区域仓库接口获得
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码，可从获取区域仓库获得
         * 非必填
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id4")
        private Integer addressId4;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }
    }

    class WeChatAddcoverlocationsReq {
        /**
         * 外部仓库ID，参考查询区域仓库列表接口
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 覆盖区域，可从获取区域仓库接口获得
         */
        @JsonProperty("cover_locations")
        private List<WeChatAddcoverlocationsReqCoverLocations> coverLocations;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public List<WeChatAddcoverlocationsReqCoverLocations> getCoverLocations() {
            return coverLocations;
        }

        public void setCoverLocations(List<WeChatAddcoverlocationsReqCoverLocations> coverLocations) {
            this.coverLocations = coverLocations;
        }
    }

    class WeChatAddcoverlocationsResp extends WeChatBaseResp {
    }

    class WeChatDelcoverlocationsReqCoverLocations {
        /**
         * 省份地址编码，可从获取区域仓库接口获得
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码，可从获取区域仓库获得
         * 非必填
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id4")
        private Integer addressId4;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }
    }

    class WeChatDelcoverlocationsReq {
        /**
         * 外部仓库ID，参考查询区域仓库列表接口
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 覆盖区域，可从获取区域仓库接口获得
         */
        @JsonProperty("cover_locations")
        private List<WeChatDelcoverlocationsReqCoverLocations> coverLocations;

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }

        public List<WeChatDelcoverlocationsReqCoverLocations> getCoverLocations() {
            return coverLocations;
        }

        public void setCoverLocations(List<WeChatDelcoverlocationsReqCoverLocations> coverLocations) {
            this.coverLocations = coverLocations;
        }
    }

    class WeChatDelcoverlocationsResp extends WeChatBaseResp {
    }

    class WeChatGetaddressprioritysortReq {
        /**
         * 省份地址编码
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码
         * 非必填
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码
         * 非必填
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码
         * 非必填
         */
        @JsonProperty("address_id4")
        private Integer addressId4;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }
    }

    class WeChatGetaddressprioritysortRespData {
        /**
         * 按照out_warehouse_id排序优先级从高到低
         */
        @JsonProperty("priority_sort")
        private List<String> prioritySort;

        public List<String> getPrioritySort() {
            return prioritySort;
        }

        public void setPrioritySort(List<String> prioritySort) {
            this.prioritySort = prioritySort;
        }
    }

    class WeChatGetaddressprioritysortResp extends WeChatBaseResp {
        /**
         * 数据信息
         */
        @JsonProperty("data")
        private WeChatGetaddressprioritysortRespData data;

        public WeChatGetaddressprioritysortRespData getData() {
            return data;
        }

        public void setData(WeChatGetaddressprioritysortRespData data) {
            this.data = data;
        }
    }

    class WeChatSetaddressprioritysortReq {
        /**
         * 省份地址编码，可从获取区域仓库接口获得
         */
        @JsonProperty("address_id1")
        private Integer addressId1;
        /**
         * 市地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id2")
        private Integer addressId2;
        /**
         * 区地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id3")
        private Integer addressId3;
        /**
         * 街道地址编码，可从获取区域仓库接口获得
         * 非必填
         */
        @JsonProperty("address_id4")
        private Integer addressId4;
        /**
         * 按照out_warehouse_id排序优先级从高到低
         * 非必填
         */
        @JsonProperty("priority_sort")
        private List<String> prioritySort;

        public Integer getAddressId1() {
            return addressId1;
        }

        public void setAddressId1(Integer addressId1) {
            this.addressId1 = addressId1;
        }

        public Integer getAddressId2() {
            return addressId2;
        }

        public void setAddressId2(Integer addressId2) {
            this.addressId2 = addressId2;
        }

        public Integer getAddressId3() {
            return addressId3;
        }

        public void setAddressId3(Integer addressId3) {
            this.addressId3 = addressId3;
        }

        public Integer getAddressId4() {
            return addressId4;
        }

        public void setAddressId4(Integer addressId4) {
            this.addressId4 = addressId4;
        }

        public List<String> getPrioritySort() {
            return prioritySort;
        }

        public void setPrioritySort(List<String> prioritySort) {
            this.prioritySort = prioritySort;
        }
    }

    class WeChatSetaddressprioritysortResp extends WeChatBaseResp {
    }

    class WeChatUpdatewarehousestockReq {
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 外部仓库ID
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;
        /**
         * 修改类型。1: 增加；2:减少；3:设置
         */
        @JsonProperty("diff_type")
        private Integer diffType;
        /**
         * 增加、减少或者设置的库存值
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

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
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

    class WeChatUpdatewarehousestockResp extends WeChatBaseResp {
    }

    class WeChatGetwarehousestockReq {
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 外部仓库ID
         */
        @JsonProperty("out_warehouse_id")
        private String outWarehouseId;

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

        public String getOutWarehouseId() {
            return outWarehouseId;
        }

        public void setOutWarehouseId(String outWarehouseId) {
            this.outWarehouseId = outWarehouseId;
        }
    }

    class WeChatGetwarehousestockRespData {
        /**
         * 库存数量
         */
        @JsonProperty("num")
        private Integer num;

        public Integer getNum() {
            return num;
        }

        public void setNum(Integer num) {
            this.num = num;
        }
    }

    class WeChatGetwarehousestockResp extends WeChatBaseResp {
        /**
         * 库存信息
         */
        @JsonProperty("data")
        private WeChatGetwarehousestockRespData data;

        public WeChatGetwarehousestockRespData getData() {
            return data;
        }

        public void setData(WeChatGetwarehousestockRespData data) {
            this.data = data;
        }
    }

    class WeChatGetaddresscodeReq {
        /**
         * 地址行政编码，不填或者填0时，获取全国的省级行政编码
         * 非必填
         */
        @JsonProperty("addr_code")
        private Integer addrCode;

        public Integer getAddrCode() {
            return addrCode;
        }

        public void setAddrCode(Integer addrCode) {
            this.addrCode = addrCode;
        }
    }

    class WeChatGetaddresscodeRespAddrsMsg {
        /**
         * 地址名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 地址行政编码
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 地址级别 1-省级 2-市级 3-区县级 4-街道
         */
        @JsonProperty("level")
        private Integer level;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }
    }

    class WeChatGetaddresscodeRespNextLevelAddrs {
        /**
         * 地址名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 地址行政编码
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 地址级别 1-省级 2-市级 3-区县级 4-街道
         */
        @JsonProperty("level")
        private Integer level;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }
    }

    class WeChatGetaddresscodeResp extends WeChatBaseResp {
        /**
         * 本行政编码地址信息
         */
        @JsonProperty("addrs_msg")
        private WeChatGetaddresscodeRespAddrsMsg addrsMsg;
        /**
         * 下一级所有地址信息
         */
        @JsonProperty("next_level_addrs")
        private List<WeChatGetaddresscodeRespNextLevelAddrs> nextLevelAddrs;

        public WeChatGetaddresscodeRespAddrsMsg getAddrsMsg() {
            return addrsMsg;
        }

        public void setAddrsMsg(WeChatGetaddresscodeRespAddrsMsg addrsMsg) {
            this.addrsMsg = addrsMsg;
        }

        public List<WeChatGetaddresscodeRespNextLevelAddrs> getNextLevelAddrs() {
            return nextLevelAddrs;
        }

        public void setNextLevelAddrs(List<WeChatGetaddresscodeRespNextLevelAddrs> nextLevelAddrs) {
            this.nextLevelAddrs = nextLevelAddrs;
        }
    }
}
