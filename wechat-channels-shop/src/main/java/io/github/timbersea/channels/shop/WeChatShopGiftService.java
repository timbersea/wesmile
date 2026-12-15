package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 赠品接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopGiftService {

    /**
     * 添加非卖商品
     * 接口英文名：addgiftproduct
     * 通过该接口可添加非卖商品
     */
    @POST("channels/ec/product/gift/add")
    WeChatAddgiftproductResp addgiftproduct(
            @Body WeChatAddgiftproductReq req);

    /**
     * 更新非卖商品
     * 接口英文名：updategiftproduct
     * 该接口用于对微信小店内非卖商品信息的更新
     */
    @POST("channels/ec/product/gift/update")
    WeChatUpdategiftproductResp updategiftproduct(
            @Body WeChatUpdategiftproductReq req);

    /**
     * 在售商品转赠品
     * 接口英文名：setproductasgift
     * 可通过该接口将小店在售商品转为赠品
     */
    @POST("channels/ec/product/gift/onsale/set")
    WeChatSetproductasgiftResp setproductasgift(
            @Body WeChatSetproductasgiftReq req);

    /**
     * 获取赠品
     * 接口英文名：getgiftproduct
     * 可通过指定赠品ID获取赠品具体信息
     */
    @POST("channels/ec/product/gift/get")
    WeChatGetgiftproductResp getgiftproduct(
            @Body WeChatGetgiftproductReq req);

    /**
     * 获取赠品列表
     * 接口英文名：getgiftproductlist
     * 可通过该接口获取微信小店的赠品列表
     */
    @POST("channels/ec/product/gift/list/get")
    WeChatGetgiftproductlistResp getgiftproductlist(
            @Body WeChatGetgiftproductlistReq req);

    /**
     * 更新赠品库存
     * 接口英文名：updategiftstock
     * 可通过该接口更新赠品库存
     */
    @POST("channels/ec/product/gift/stock/update")
    WeChatUpdategiftstockResp updategiftstock(
            @Body WeChatUpdategiftstockReq req);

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

    class WeChatAddgiftproductReqDescInfo {
        /**
         * 非卖商品详情文本
         * 非必填
         */
        @JsonProperty("desc")
        private String desc;
        /**
         * 非卖商品详情图片（最少 1 张，最多 20 张。其中食品饮料和生
         * 鲜类目非卖商品最少 3 张）。不得有重复图片
         * 非必填
         */
        @JsonProperty("imgs")
        private List<String> imgs;

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public List<String> getImgs() {
            return imgs;
        }

        public void setImgs(List<String> imgs) {
            this.imgs = imgs;
        }
    }

    class WeChatAddgiftproductReqCatsV2 {
        /**
         * 类目 ID ，需要先通过获取类目接口拿到可用的 cat_id ；这里的
         * cat_id 顺序与一，二，三，...， N 级类目严格一致，即数组下
         * 标为 0 的是一级类目，数组下标为 1 的是二级类目，数组下标 l
         * ength - 1 的是 N 级类目（即最后一级叶子类目）
         * 非必填
         */
        @JsonProperty("cat_id")
        private String catId;

        public String getCatId() {
            return catId;
        }

        public void setCatId(String catId) {
            this.catId = catId;
        }
    }

    class WeChatAddgiftproductReqAttrs {
        /**
         * 属性键 key （属性自定义用）
         * 非必填
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值（属性自定义用）。如果添加时没录入，回包可能不包含该
         * 字段，参数规则如下： ● 当获取类目信息接口中返回的 type ：
         * 为 select_many ， attr_value 的格式：多个选项用分号;隔开
         * 示例：某非卖商品的适用人群属性，选择了：青年、中年，则 att
         * r_value 的值为：青年;中年 ● 当获取类目信息接口中返回的 ty
         * pe ：为 integer_unit/decimal4_unit attr_value 格式：数值
         * 单位，用单个空格隔开 示例：某非卖商品的重量属性，要求 inte
         * ger_unit 属性类型，数值部分为 18 ，单位选择为 kg ，则 attr
         * _value 的值为： 18 kg ● 当获取类目信息接口中返回的 type
         * ：为 integer/decimal4 attr_value 的格式：字符串形式的数字
         * 非必填
         */
        @JsonProperty("attr_value")
        private String attrValue;

        public String getAttrKey() {
            return attrKey;
        }

        public void setAttrKey(String attrKey) {
            this.attrKey = attrKey;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }

    class WeChatAddgiftproductReqSkus {
        /**
         * 外部平台自定义 sku_id ，小店后台不作任何唯一性约束，开发者
         * 自行保证，一旦添加成功后该字段无法修改，最多 128 字符
         * 非必填
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 售卖价格，以分为单位，不超过 1000000000 （ 1000 万元）
         * 非必填
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 商家自定义的 sku 编码，最多 100 字符
         * 非必填
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 创建非卖商品初始化设置的库存
         * 非必填
         */
        @JsonProperty("stock_num")
        private Integer stockNum;

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public Integer getStockNum() {
            return stockNum;
        }

        public void setStockNum(Integer stockNum) {
            this.stockNum = stockNum;
        }
    }

    class WeChatAddgiftproductReq {
        /**
         * 外部平台自定义非卖商品 ID ，小店后台不作任何唯一性约束，开
         * 发者自行保证，一旦添加成功后该字段无法修改，最多 128 字符
         * 非必填
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 标题，应至少含 5 个有效字符数（中文文字/英文字母/数字，都
         * 各算 1 个有效字符数，且不得仅为数字或英文，不得含非法字符
         * ，允许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）-_—
         * —=+[]\【】、{} \|｜;'；’:"： ‘“”,./，。、<>?《》？\\u
         * 00A0\\u0020\\u3000 ），最多 60 字符。
         */
        @JsonProperty("title")
        private String title;
        /**
         * 主图，多张，列表，最少 3 张（食品饮料和生鲜类目非卖商品最
         * 少 4 张），最多 9 张。不得有重复图片。无形状尺寸要求，最终
         * 在商详页会显示为正方形
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * desc_info
         * 非必填
         */
        @JsonProperty("desc_info")
        private WeChatAddgiftproductReqDescInfo descInfo;
        /**
         * 非卖商品类目，新类目树结构
         */
        @JsonProperty("cats_v2")
        private List<WeChatAddgiftproductReqCatsV2> catsV2;
        /**
         * 非卖商品参数，部分类目有必填的参数，具体参考文档获取类目信
         * 息中的字段 attr.product_attr_list[].is_required
         * 非必填
         */
        @JsonProperty("attrs")
        private List<WeChatAddgiftproductReqAttrs> attrs;
        /**
         * 商家自定义的非卖商品编码
         * 非必填
         */
        @JsonProperty("spu_code")
        private String spuCode;
        /**
         * 品牌 id ，无品牌为“2100000000”
         * 非必填
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 仅支持单 sku ，长度固定为 1
         */
        @JsonProperty("skus")
        private List<WeChatAddgiftproductReqSkus> skus;
        /**
         * 添加完成后是否立即上架。 1=是，0=否；默认 0
         * 非必填
         */
        @JsonProperty("listing")
        private Integer listing;

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatAddgiftproductReqDescInfo getDescInfo() {
            return descInfo;
        }

        public void setDescInfo(WeChatAddgiftproductReqDescInfo descInfo) {
            this.descInfo = descInfo;
        }

        public List<WeChatAddgiftproductReqCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatAddgiftproductReqCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public List<WeChatAddgiftproductReqAttrs> getAttrs() {
            return attrs;
        }

        public void setAttrs(List<WeChatAddgiftproductReqAttrs> attrs) {
            this.attrs = attrs;
        }

        public String getSpuCode() {
            return spuCode;
        }

        public void setSpuCode(String spuCode) {
            this.spuCode = spuCode;
        }

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public List<WeChatAddgiftproductReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatAddgiftproductReqSkus> skus) {
            this.skus = skus;
        }

        public Integer getListing() {
            return listing;
        }

        public void setListing(Integer listing) {
            this.listing = listing;
        }
    }

    class WeChatAddgiftproductResp extends WeChatBaseResp {
        /**
         * 非卖商品 id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private String createTime;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatUpdategiftproductReqAttrs {
        /**
         * 属性键key（属性自定义用）
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值（属性自定义用）。如果添加时没录入，回包可能不包含该
         * 字段，参数规则如下： ● 当获取类目信息接口中返回的type：为
         * select_many， attr_value的格式：多个选项用分号;隔开 示例
         * ：某非卖商品的适用人群属性，选择了：青年、中年，则 attr_va
         * lue的值为：青年;中年 ● 当获取类目信息接口中返回的type：为
         * integer_unit/decimal4_unit attr_value格式：数值 单位，用
         * 单个空格隔开 示例：某非卖商品的重量属性，要求integer_unit
         * 属性类型，数值部分为 18，单位选择为kg，则 attr_value的值为
         * ：18 kg ● 当获取类目信息接口中返回的type：为 integer/deci
         * mal4 attr_value 的格式：字符串形式的数字
         */
        @JsonProperty("attr_value")
        private String attrValue;

        public String getAttrKey() {
            return attrKey;
        }

        public void setAttrKey(String attrKey) {
            this.attrKey = attrKey;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }

    class WeChatUpdategiftproductReqSkusStockDiff {
        /**
         * 库存修改类型。1: 增加；2:减少。
         * 非必填
         */
        @JsonProperty("diff_type")
        private Integer diffType;
        /**
         * 增加、减少或者设置的库存值。
         * 非必填
         */
        @JsonProperty("num")
        private Integer num;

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

    class WeChatUpdategiftproductReqSkus {
        /**
         * 若填了已存在sku_id，则进行更新sku操作，否则新增sku
         * 非必填
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 外部平台自定义sku_id，小店后台不作任何唯一性约束，开发者自
         * 行保证，一旦添加成功后该字段无法修改，最多128字符
         * 非必填
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 售卖价格，以分为单位，不超过1000000000（1000万元）
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 直接设置非卖商品库存，在高并发场景可能会出现预期外表现，更
         * 新时建议使用stock_diff
         */
        @JsonProperty("stock_num")
        private Integer stockNum;
        /**
         * 库存信息
         * 非必填
         */
        @JsonProperty("stock_diff")
        private WeChatUpdategiftproductReqSkusStockDiff stockDiff;
        /**
         * 商家自定义的sku编码，最多100字符
         * 非必填
         */
        @JsonProperty("sku_code")
        private String skuCode;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getStockNum() {
            return stockNum;
        }

        public void setStockNum(Integer stockNum) {
            this.stockNum = stockNum;
        }

        public WeChatUpdategiftproductReqSkusStockDiff getStockDiff() {
            return stockDiff;
        }

        public void setStockDiff(WeChatUpdategiftproductReqSkusStockDiff stockDiff) {
            this.stockDiff = stockDiff;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }
    }

    class WeChatUpdategiftproductReqCatsV2 {
        /**
         * 类目ID，需要先通过获取类目接口拿到可用的cat_id；这里的cat_
         * id顺序与一，二，三，...，N 级类目严格一致，即数组下标为 0
         * 的是一级类目，数组下标为 1 的是二级类目，数组下标 length -
         * 1 的是 N 级类目（即最后一级叶子类目）
         */
        @JsonProperty("cat_id")
        private String catId;

        public String getCatId() {
            return catId;
        }

        public void setCatId(String catId) {
            this.catId = catId;
        }
    }

    class WeChatUpdategiftproductReq {
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 外部平台自定义非卖商品ID，小店后台不作任何唯一性约束，开发
         * 者自行保证，一旦添加成功后该字段无法修改，最多128字符
         * 非必填
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 标题，应至少含5个有效字符数（中文文字/英文字母/数字，都各
         * 算1个有效字符数，且不得仅为数字或英文，不得含非法字符，允
         * 许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）-_——=+[
         * ]\【】、{} \|｜;'；’:"： ‘“”,./，。、<>?《》？\\u00A0\
         * \u0020\\u3000），最多60字符。 合规非卖商品标题举例： 1.糖
         * 醋排骨【预订价10元】； 2.CheddarCheese切达干酪； 3.百岁山
         * 天然矿泉水1L*15瓶。 不合规非卖商品标题举例： 1.正宗五指毛
         * 桃根√； 2.Classic Whole Wheat； 3.便携式折叠扇第Ⅲ代； 4.
         * iPhone 13； 5.Mac999； 6.[五元]扇子
         */
        @JsonProperty("title")
        private String title;
        /**
         * 主图，多张，列表，最少3张（食品饮料和生鲜类目非卖商品最少4
         * 张），最多9张。不得有重复图片。无形状尺寸要求，最终在商详
         * 页会显示为正方形
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 非卖商品详情图片（最少1张，最多20张。其中食品饮料和生鲜类
         * 目非卖商品最少3张）。不得有重复图片
         * 非必填
         */
        @JsonProperty("desc_info.imgs")
        private List<String> descInfoImgs;
        /**
         * 非卖商品详情文本
         * 非必填
         */
        @JsonProperty("desc_info.desc")
        private String descInfoDesc;
        /**
         * 非卖商品参数，部分类目有必填的参数，具体参考文档获取类目信
         * 息中的字段attr.product_attr_list[].is_required
         * 非必填
         */
        @JsonProperty("attrs")
        private List<WeChatUpdategiftproductReqAttrs> attrs;
        /**
         * 仅支持单sku，长度固定为1
         */
        @JsonProperty("skus")
        private List<WeChatUpdategiftproductReqSkus> skus;
        /**
         * 添加完成后是否立即上架。1:是；0:否；默认0
         * 非必填
         */
        @JsonProperty("listing")
        private Integer listing;
        /**
         * 非卖商品类目，新类目树结构
         */
        @JsonProperty("cats_v2")
        private List<WeChatUpdategiftproductReqCatsV2> catsV2;
        /**
         * 商家自定义的非卖商品编码
         * 非必填
         */
        @JsonProperty("spu_code")
        private String spuCode;
        /**
         * 品牌id，无品牌为“2100000000”
         * 非必填
         */
        @JsonProperty("brand_id")
        private String brandId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public List<String> getDescInfoImgs() {
            return descInfoImgs;
        }

        public void setDescInfoImgs(List<String> descInfoImgs) {
            this.descInfoImgs = descInfoImgs;
        }

        public String getDescInfoDesc() {
            return descInfoDesc;
        }

        public void setDescInfoDesc(String descInfoDesc) {
            this.descInfoDesc = descInfoDesc;
        }

        public List<WeChatUpdategiftproductReqAttrs> getAttrs() {
            return attrs;
        }

        public void setAttrs(List<WeChatUpdategiftproductReqAttrs> attrs) {
            this.attrs = attrs;
        }

        public List<WeChatUpdategiftproductReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatUpdategiftproductReqSkus> skus) {
            this.skus = skus;
        }

        public Integer getListing() {
            return listing;
        }

        public void setListing(Integer listing) {
            this.listing = listing;
        }

        public List<WeChatUpdategiftproductReqCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatUpdategiftproductReqCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public String getSpuCode() {
            return spuCode;
        }

        public void setSpuCode(String spuCode) {
            this.spuCode = spuCode;
        }

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatUpdategiftproductResp extends WeChatBaseResp {
        /**
         * 小店内部非卖商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private String updateTime;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatSetproductasgiftReqSkus {
        /**
         * 设置为原始商品 skuID，目前仅支持将单品商品设置为赠品
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 划拨给赠品的库存数量，将直接从原始商品的库存中扣除，且这部
         * 分库存不参与售卖
         * 非必填
         */
        @JsonProperty("stock_num")
        private Integer stockNum;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public Integer getStockNum() {
            return stockNum;
        }

        public void setStockNum(Integer stockNum) {
            this.stockNum = stockNum;
        }
    }

    class WeChatSetproductasgiftReq {
        /**
         * 设置为原始商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 赠品 SKU 列表
         */
        @JsonProperty("skus")
        private List<WeChatSetproductasgiftReqSkus> skus;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public List<WeChatSetproductasgiftReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatSetproductasgiftReqSkus> skus) {
            this.skus = skus;
        }
    }

    class WeChatSetproductasgiftResp extends WeChatBaseResp {
        /**
         * 赠品 id 列表
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 赠品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<Integer> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Integer> productIds) {
            this.productIds = productIds;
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

    class WeChatGetgiftproductReq {
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 默认取1 1:获取线上数据 2:获取草稿数据 3:同时获取线上和草稿
         * 数据（注意：上架过的商品才有线上数据）
         * 非必填
         */
        @JsonProperty("data_type")
        private Integer dataType;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getDataType() {
            return dataType;
        }

        public void setDataType(Integer dataType) {
            this.dataType = dataType;
        }
    }

    class WeChatGetgiftproductRespProductDescInfo {
        /**
         * 赠品详情图片(最多20张)。如果添加时没录入，回包可能不包含该
         * 字段
         */
        @JsonProperty("imgs")
        private List<String> imgs;
        /**
         * 赠品详情文字。如果添加时没录入，回包可能不包含该字段
         */
        @JsonProperty("desc")
        private String desc;

        public List<String> getImgs() {
            return imgs;
        }

        public void setImgs(List<String> imgs) {
            this.imgs = imgs;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    class WeChatGetgiftproductRespProductCatsV2 {
        /**
         * 新类目树--商家需要先申请可使用类目
         */
        @JsonProperty("cat_id")
        private String catId;

        public String getCatId() {
            return catId;
        }

        public void setCatId(String catId) {
            this.catId = catId;
        }
    }

    class WeChatGetgiftproductRespProductAttrs {
        /**
         * 属性键key（属性自定义用）。如果添加时没录入，回包可能不包
         * 含该字段
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值（属性自定义用）。如果添加时没录入，回包可能不包含该
         * 字段，参数规则如下： ● 当获取类目信息接口中返回的type：为
         * select_many， attr_value的格式：多个选项用分号;隔开 示例
         * ：某赠品的适用人群属性，选择了：青年、中年，则 attr_value
         * 的值为：青年;中年 ● 当获取类目信息接口中返回的type：为 in
         * teger_unit/decimal4_unit attr_value格式：数值 单位，用单个
         * 空格隔开 示例：某赠品的重量属性，要求integer_unit属性类型
         * ，数值部分为 18，单位选择为kg，则 attr_value的值为：18 kg
         * ● 当获取类目信息接口中返回的type：为 integer/decimal4 att
         * r_value 的格式：字符串形式的数字
         */
        @JsonProperty("attr_value")
        private String attrValue;

        public String getAttrKey() {
            return attrKey;
        }

        public void setAttrKey(String attrKey) {
            this.attrKey = attrKey;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }

    class WeChatGetgiftproductRespProductSkus {
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 外部平台自定义skuID。如果添加时没录入，回包可能不包含该字
         * 段
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * 售卖价格，以分为单位
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * sku库存
         */
        @JsonProperty("stock_num")
        private Integer stockNum;
        /**
         * 商家自定义的sku编码。如果添加时没录入，回包可能不包含该字
         * 段
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * sku状态
         */
        @JsonProperty("status")
        private Integer status;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public Integer getStockNum() {
            return stockNum;
        }

        public void setStockNum(Integer stockNum) {
            this.stockNum = stockNum;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetgiftproductRespProduct {
        /**
         * 小店内部赠品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 外部平台自定义赠品ID。如果添加时没录入，回包可能不包含该字
         * 段
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 主图,多张,列表,最多9张,每张不超过2MB
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 赠品详情
         */
        @JsonProperty("desc_info")
        private WeChatGetgiftproductRespProductDescInfo descInfo;
        /**
         * 赠品线上状态，edit_product和product都会返回该字段
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 赠品草稿状态，以edit_product字段返回的值为准，product不返
         * 回，枚举值状态可参考下文 ，在售赠品没有草稿
         */
        @JsonProperty("edit_status")
        private Integer editStatus;
        /**
         * cats_v2
         */
        @JsonProperty("cats_v2")
        private WeChatGetgiftproductRespProductCatsV2 catsV2;
        /**
         * attrs
         */
        @JsonProperty("attrs")
        private WeChatGetgiftproductRespProductAttrs attrs;
        /**
         * 商家自定义的赠品编码
         */
        @JsonProperty("spu_code")
        private String spuCode;
        /**
         * 品牌id，无品牌为“2100000000”
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * skus
         */
        @JsonProperty("skus")
        private WeChatGetgiftproductRespProductSkus skus;
        /**
         * 赠品类型。4: 在售赠品，5: 非卖赠品。注意: 在售赠品为只读数
         * 据，不支持编辑、下架操作，不支持用data_type=2的参数获取。
         */
        @JsonProperty("product_type")
        private Integer productType;
        /**
         * 赠品草稿最近一次修改时间
         */
        @JsonProperty("edit_time")
        private Integer editTime;
        /**
         * 在售赠品的来源商品id，非卖赠品没有该字段
         */
        @JsonProperty("src_product_id")
        private Integer srcProductId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatGetgiftproductRespProductDescInfo getDescInfo() {
            return descInfo;
        }

        public void setDescInfo(WeChatGetgiftproductRespProductDescInfo descInfo) {
            this.descInfo = descInfo;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getEditStatus() {
            return editStatus;
        }

        public void setEditStatus(Integer editStatus) {
            this.editStatus = editStatus;
        }

        public WeChatGetgiftproductRespProductCatsV2 getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(WeChatGetgiftproductRespProductCatsV2 catsV2) {
            this.catsV2 = catsV2;
        }

        public WeChatGetgiftproductRespProductAttrs getAttrs() {
            return attrs;
        }

        public void setAttrs(WeChatGetgiftproductRespProductAttrs attrs) {
            this.attrs = attrs;
        }

        public String getSpuCode() {
            return spuCode;
        }

        public void setSpuCode(String spuCode) {
            this.spuCode = spuCode;
        }

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public WeChatGetgiftproductRespProductSkus getSkus() {
            return skus;
        }

        public void setSkus(WeChatGetgiftproductRespProductSkus skus) {
            this.skus = skus;
        }

        public Integer getProductType() {
            return productType;
        }

        public void setProductType(Integer productType) {
            this.productType = productType;
        }

        public Integer getEditTime() {
            return editTime;
        }

        public void setEditTime(Integer editTime) {
            this.editTime = editTime;
        }

        public Integer getSrcProductId() {
            return srcProductId;
        }

        public void setSrcProductId(Integer srcProductId) {
            this.srcProductId = srcProductId;
        }
    }

    class WeChatGetgiftproductResp extends WeChatBaseResp {
        /**
         * 赠品线上数据，入参data_type==2时返回该字段；入参data_type=
         * =3时赠品从未上线过，不返回该字段、
         */
        @JsonProperty("product")
        private WeChatGetgiftproductRespProduct product;
        /**
         * 赠品草稿数据，入参data_type==1时不返回该字段（参考product
         * 返回字段）
         */
        @JsonProperty("edit_product")
        private Object editProduct;

        public WeChatGetgiftproductRespProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatGetgiftproductRespProduct product) {
            this.product = product;
        }

        public Object getEditProduct() {
            return editProduct;
        }

        public void setEditProduct(Object editProduct) {
            this.editProduct = editProduct;
        }
    }

    class WeChatGetgiftproductlistReq {
        /**
         * 商品状态，不填默认拉全部商品（不包含回收站）。0=初始值，5=
         * 获取上架商品，6=回收站（只有当传入status==6才会返回回收站
         * 中的商品，其他情况不返回），11=获取所有下架商品（包含自主
         * 下架和违规下架），对应枚举值为11、13、14、15、20 ，请参考
         * 下文
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 每页数量（默认 10 ，不超过 30 ）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 由上次请求返回，记录翻页的上下文。传入时会从上次返回的结果
         * 往后翻一页，不传默认获取第一页数据。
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

    class WeChatGetgiftproductlistResp extends WeChatBaseResp {
        /**
         * 赠品 id 列表
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 赠品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<Integer> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Integer> productIds) {
            this.productIds = productIds;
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

    class WeChatUpdategiftstockReq {
        /**
         * 内部赠品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 内部 skuID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 修改类型。1=增加，2=减少，3=设置。建议使用 1 或 2 ，不建议
         * 使用 3 ，因为使用 3 在高并发场景可能会出现预期外表现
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

    class WeChatUpdategiftstockResp extends WeChatBaseResp {
    }
}
