package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 商品接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopGoodsInfoService {

    /**
     * 添加商品
     * 接口英文名：addproduct
     * 通过该接口可对商品添加微信小店
     */
    @POST("channels/ec/product/add")
    WeChatAddproductResp addproduct(
            @Body WeChatAddproductReq req);

    /**
     * 删除商品
     * 接口英文名：deleteproduct
     * 可通过该接口删除微信小店商品（包括赠品），审核中的商品（包括赠品）无法删除；删除在售赠品不会影响原商品。
     */
    @POST("channels/ec/product/delete")
    WeChatDeleteproductResp deleteproduct(
            @Body WeChatDeleteproductReq req);

    /**
     * 获取商品
     * 接口英文名：getproduct
     * 可通过指定商品ID获取商品具体信息
     */
    @POST("channels/ec/product/get")
    WeChatGetproductResp getproduct(
            @Body WeChatGetproductReq req);

    /**
     * 获取商品列表
     * 接口英文名：getproductlist
     * 可通过该接口获取微信小店的商品列表
     */
    @POST("channels/ec/product/list/get")
    WeChatGetproductlistResp getproductlist(
            @Body WeChatGetproductlistReq req);

    /**
     * 更新商品
     * 接口英文名：updateproduct
     * 该接口用于对微信小店内商品信息的更新
     */
    @POST("channels/ec/product/update")
    WeChatUpdateproductResp updateproduct(
            @Body WeChatUpdateproductReq req);

    /**
     * 免审更新商品
     * 接口英文名：updateproductauditfree
     * 针对已上架的商品，通过本接口可以进行免审核更新，接口只更新线上版本的数据，不影响编辑中的草稿数据。更新成功后，将通过「商品更新」「商品上架」的回调通知商家。
     */
    @POST("channels/ec/product/auditfree")
    WeChatUpdateproductauditfreeResp updateproductauditfree(
            @Body WeChatUpdateproductauditfreeReq req);

    /**
     * 上架商品
     * 接口英文名：listingproduct
     * 通过该接口可将商品（包括非卖赠品）上架到微信小店。
     */
    @POST("channels/ec/product/listing")
    WeChatListingproductResp listingproduct(
            @Body WeChatListingproductReq req);

    /**
     * 下架商品
     * 接口英文名：delistingproduct
     * 可通过该接口将商品（包括非卖赠品）从微信小店下架。该接口只对非卖赠品生效，在售赠品状态跟随原始商品状态。
     */
    @POST("channels/ec/product/delisting")
    WeChatDelistingproductResp delistingproduct(
            @Body WeChatDelistingproductReq req);

    /**
     * 撤回商品审核
     * 接口英文名：cancelauditproduct
     * 该接口用于撤销微信小店商品（包括非卖赠品）审核申请，将商品（包括非卖赠品）状态从审核中改为未审核。
     */
    @POST("channels/ec/product/audit/cancel")
    WeChatCancelauditproductResp cancelauditproduct(
            @Body WeChatCancelauditproductReq req);

    /**
     * 获取商品H5短链
     * 接口英文名：getproducth5url
     * 通过该接口可以获取微信小店的商品 H5 短链，支持传入企业微信参数。通过带企业微信参数的短链下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/product/h5url/get")
    WeChatGetproducth5urlResp getproducth5url(
            @Body WeChatGetproducth5urlReq req);

    /**
     * 获取商品口令
     * 接口英文名：getproducttaglink
     * 通过该接口可以获取微信小店的商品微信口令，支持传入企业微信参数。通过带企业微信参数的口令下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/product/taglink/get")
    WeChatGetproducttaglinkResp getproducttaglink(
            @Body WeChatGetproducttaglinkReq req);

    /**
     * 获取商品二维码
     * 接口英文名：getproductqrcode
     * 通过该接口可以获取微信小店的商品二维码，支持传入企业微信参数。通过带企业微信参数的二维码下单的订单会在成交来源展示该企业。
     */
    @POST("channels/ec/product/qrcode/get")
    WeChatGetproductqrcodeResp getproductqrcode(
            @Body WeChatGetproductqrcodeReq req);

    /**
     * 获取商品Scheme码
     * 接口英文名：getproductscheme
     * 通过该接口可以获取微信小店的商品在移动应用中跳转 scheme 码
     */
    @POST("channels/ec/product/scheme/get")
    WeChatGetproductschemeResp getproductscheme(
            @Body WeChatGetproductschemeReq req);

    /**
     * 类目推荐
     * 接口英文名：product_classify
     * 可通过商品标题和商品主图, 获取商品类目推荐信息。可以额外传入类目 id 来判断是否类目错放。限频 500/min
     */
    @POST("channels/ec/product/category/classify")
    WeChatProductClassifyResp productClassify(
            @Body WeChatProductClassifyReq req);

    /**
     * 商品立即开售
     * 接口英文名：begintimingsale
     * 设置了定时开售的商品改为立刻开售
     */
    @POST("channels/ec/product/begintimingsale")
    WeChatBegintimingsaleResp begintimingsale(
            @Body WeChatBegintimingsaleReq req);

    /**
     * 取消商品开售
     * 接口英文名：canceltimingsale
     * 设置了定时开售的商品取消开售
     */
    @POST("channels/ec/product/canceltimingsale")
    WeChatCanceltimingsaleResp canceltimingsale(
            @Body WeChatCanceltimingsaleReq req);

    /**
     * 站内外商品属性映射
     * 接口英文名：externalproductmapping
     * 根据入参类目和站外属性/站外属性值、站外类目名称，返回启用的站内外属性映射中的站内属性/站内属性值。 **注**：推荐改用升级后的接口[商品属性映射及推荐](api_externalproductmappingnew)
     */
    @POST("channels/ec/product/externalproductmapping")
    WeChatExternalproductmappingResp externalproductmapping(
            @Body WeChatExternalproductmappingReq req);

    /**
     * 发品前校验
     * 接口英文名：categoryprecheck
     * 发品前校验接口，支持发品前查询店铺发品资质。用于提前检查店铺是否有所需类目的权限、当前类目是否暂停新增、店铺是否有发品权限（如因平台处罚导致无法发品）、店铺是否需开通运费险、保证金是否充足等，建议在发品前调用。
     * 若只想校验店铺相关，比如是否被封禁了发货权限，不要传类目参数。
     */
    @POST("channels/ec/product/categoryprecheck")
    WeChatCategoryprecheckResp categoryprecheck(
            @Body WeChatCategoryprecheckReq req);

    /**
     * 获取商品上架策略
     * 接口英文名：getproductauditstrategy
     * 上架策略为店铺维度生效，本接口用于获取店铺维度打开/关闭的上架策略情况。
     */
    @POST("channels/ec/product/auditstrategy/get")
    WeChatGetproductauditstrategyResp getproductauditstrategy();

    /**
     * 设置商品上架策略
     * 接口英文名：setproductauditstrategy
     * 用于设置店铺的上架策略打开/关闭状态，策略调整后发布的商品均会按最新配置生效。
     */
    @POST("channels/ec/product/auditstrategy/set")
    WeChatSetproductauditstrategyResp setproductauditstrategy(
            @Body WeChatSetproductauditstrategyReq req);

    /**
     * 获取商品提审限额
     * 接口英文名：getproductauditquota
     * 用于查询小店及主体当前的商品提审配额信息。小店的日新增商品数上限、日提审额度上限，会根据经营数据动态调整，开发者可通过本接口查询当前可用的提审额度。 1.
     * 店铺维度新增商品、编辑更新商品均会合并计算限额。详细说明可见：[上架商品](api_listingproduct) 2.
     * 店铺维度，商品的审核总配额与商品审核通过率相关，建议发品前先调用商品发布规则相关接口，获取规范的商品信息以提升商品审核通过率。接口建议调用流程可查询：[商品发品调用接口流程指南]
     * (/doc/store/shop/product/products/API_side_product_delivery_core_link_ca
     */
    @POST("channels/ec/product/getauditquota")
    WeChatGetproductauditquotaResp getproductauditquota(
            @Body WeChatGetproductauditquotaReq req);

    /**
     * 商品属性映射及推荐
     * 接口英文名：externalproductmappingnew
     * 根据入参类目和多个站外属性/站外属性值、站外类目名称、商品标题、主图、详情图，返回多个启用的站内外属性映射中的站内属性/站内属性值。系统返回参数值仅供参考，商家应根据商品实际情况判断是否选用，并对商品信息负责。 限频
     * 500/min 。
     */
    @POST("channels/ec/product/externalproductmappingnew")
    WeChatExternalproductmappingnewResp externalproductmappingnew(
            @Body WeChatExternalproductmappingnewReq req);

    /**
     * 商品品牌推荐
     * 接口英文名：productbrandrecommend
     * 根据商品标题、类目和主图等信息，从店铺当前有资质的品牌列表（可通过品牌资质相关接口管理）里推荐匹配的品牌信息，供发品时填入（发品接口的对应字段为 brand_id ），丰富用户决策依据、提升商品转化率。限频 500/min
     */
    @POST("channels/ec/product/productbrandrecommend")
    WeChatProductbrandrecommendResp productbrandrecommend(
            @Body WeChatProductbrandrecommendReq req);

    /**
     * 新增第三方货源信息
     * 接口英文名：addproductthirdpartysource
     * -
     */
    @POST("channels/ec/product/addproductthirdpartysource")
    WeChatAddproductthirdpartysourceResp addproductthirdpartysource(
            @Body WeChatAddproductthirdpartysourceReq req);

    /**
     * 获取商品受限场景信息
     * 接口英文名：getproductrestrictedinfo
     * 用于查询小店商品在店铺首页/搜索/商品推荐等场景的受限情况（如橱窗隐藏、上架策略限制、售卖限制、库存限制等）。商家可通过本接口按商品ID批量查询受限场景与来源。 1. 单次最多查询 50 个商品ID； 2.
     * 受限场景与来源枚举见下方字段说明； 3. 接口调用频率限制可参考[商品接口调用频率限制说明](api_listingproduct)。
     */
    @POST("channels/ec/product/getproductrestrictedinfo")
    WeChatGetproductrestrictedinfoResp getproductrestrictedinfo(
            @Body WeChatGetproductrestrictedinfoReq req);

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

    class WeChatAddproductReqDescInfo {
        /**
         * 商品详情图片（最少 1 张，最多 50 张。其中食品饮料和生鲜类
         * 目商品最少 3 张）。不得有重复图片
         */
        @JsonProperty("imgs")
        private List<String> imgs;
        /**
         * 商品详情文本
         * 非必填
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

    class WeChatAddproductReqCats {
        /**
         * 类目 ID ，需要先通过获取类目接口拿到可用的 cat_id ；这里的
         * cat_id 顺序与一，二，三级类目严格一致，即数组下标为 0 的
         * 是一级类目，数组下标为 1 的是二级类目，数组下标为 2 的是三
         * 级类目
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatAddproductReqCatsV2 {
        /**
         * 类目 ID ，需要先通过获取类目接口拿到可用的 cat_id ；这里的
         * cat_id 顺序与一，二，三，...， N 级类目严格一致，即数组下
         * 标为 0 的是一级类目，数组下标为 1 的是二级类目，数组下标 l
         * ength - 1 的是 N 级类目（即最后一级叶子类目）
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatAddproductReqAttrs {
        /**
         * 属性键 key （属性自定义用）
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值 value （属性自定义用） ● 当获取类目信息接口中返回
         * 的 type ：为 select_many ， attr_value 的格式：多个选项用
         * 分号;隔开 示例：某商品的适用人群属性，选择了：青年、中年，
         * 则 attr_value 的值为：青年;中年 ● 当获取类目信息接口中返
         * 回的 type ：为 integer_unit/decimal4_unit attr_value 格式
         * ：数值 单位，用单个空格隔开 示例：某商品的重量属性，要求 i
         * nteger_unit 属性类型，数值部分为 18 ，单位选择为 kg ，则 a
         * ttr_value 的值为： 18 kg ● 当获取类目信息接口中返回的 typ
         * e ：为 integer/decimal4 attr_value 的格式：字符串形式的数
         * 字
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

    class WeChatAddproductReqProductQuaInfos {
        /**
         * 商品资质 id ，对应获取类目信息中的字段 product_qua_list[].
         * qua_id
         * 非必填
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 商品资质图片列表（单个商品资质 id 下，最多 10 张）
         * 非必填
         */
        @JsonProperty("qua_url")
        private List<String> quaUrl;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public List<String> getQuaUrl() {
            return quaUrl;
        }

        public void setQuaUrl(List<String> quaUrl) {
            this.quaUrl = quaUrl;
        }
    }

    class WeChatAddproductReqExpressInfo {
        /**
         * 运费模板 ID （先通过获取运费模板列表接口拿到），若 deliver
         * _method=1 或 3 ，则不用填写
         * 非必填
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 商品重量，单位克，若当前运费模版计价方式为[按重量]，则必填
         * 非必填
         */
        @JsonProperty("weight")
        private Integer weight;
        /**
         * 是否开启“偏远地区中转集运”
         * 非必填
         */
        @JsonProperty("express_type")
        private Integer expressType;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public Integer getWeight() {
            return weight;
        }

        public void setWeight(Integer weight) {
            this.weight = weight;
        }

        public Integer getExpressType() {
            return expressType;
        }

        public void setExpressType(Integer expressType) {
            this.expressType = expressType;
        }
    }

    class WeChatAddproductReqLimitedInfo {
        /**
         * 0=无限购（默认）， 1=按自然日限购， 2=按自然周限购， 3=按
         * 自然月限购， 4=按自然年限购
         * 非必填
         */
        @JsonProperty("period_type")
        private Integer periodType;
        /**
         * 限购数量
         * 非必填
         */
        @JsonProperty("limited_buy_num")
        private Integer limitedBuyNum;

        public Integer getPeriodType() {
            return periodType;
        }

        public void setPeriodType(Integer periodType) {
            this.periodType = periodType;
        }

        public Integer getLimitedBuyNum() {
            return limitedBuyNum;
        }

        public void setLimitedBuyNum(Integer limitedBuyNum) {
            this.limitedBuyNum = limitedBuyNum;
        }
    }

    class WeChatAddproductReqExtraService {
        /**
         * 是否支持七天无理由退货， 0-不支持七天无理由， 1-支持七天无
         * 理由， 2-支持七天无理由(定制商品除外)， 3-支持七天无理由(
         * 使用后不支持)。管理规则请参见七天无理由退货管理规则。类目
         * 是否必须支持七天无理由退货，可参考文档获取类目信息中的字段
         * attr.seven_day_return
         */
        @JsonProperty("seven_day_return")
        private Integer sevenDayReturn;
        /**
         * 是否支持运费险， 0-不支持运费险， 1-支持运费险。需要商户先
         * 开通运费险服务，才可打开商品运费险。规则详情请参见视频号小
         * 店「运费险」管理规则
         */
        @JsonProperty("freight_insurance")
        private Integer freightInsurance;
        /**
         * 是否支持坏损包退。0=不支持坏损包退，1=支持坏损包退
         * 非必填
         */
        @JsonProperty("damage_guarantee")
        private Integer damageGuarantee;
        /**
         * 是否支持假一赔三。0=不支持假一赔三，1=支持假一赔三
         * 非必填
         */
        @JsonProperty("fake_one_pay_three")
        private Integer fakeOnePayThree;
        /**
         * 是否支持换货。0=关闭支持换货，1=打开支持换货
         * 非必填
         */
        @JsonProperty("exchange_support")
        private Integer exchangeSupport;
        /**
         * 是否支持上门安装。0=不支持，1=商家上门安装
         * 非必填
         */
        @JsonProperty("onsite_installation")
        private Integer onsiteInstallation;

        public Integer getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Integer sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public Integer getFreightInsurance() {
            return freightInsurance;
        }

        public void setFreightInsurance(Integer freightInsurance) {
            this.freightInsurance = freightInsurance;
        }

        public Integer getDamageGuarantee() {
            return damageGuarantee;
        }

        public void setDamageGuarantee(Integer damageGuarantee) {
            this.damageGuarantee = damageGuarantee;
        }

        public Integer getFakeOnePayThree() {
            return fakeOnePayThree;
        }

        public void setFakeOnePayThree(Integer fakeOnePayThree) {
            this.fakeOnePayThree = fakeOnePayThree;
        }

        public Integer getExchangeSupport() {
            return exchangeSupport;
        }

        public void setExchangeSupport(Integer exchangeSupport) {
            this.exchangeSupport = exchangeSupport;
        }

        public Integer getOnsiteInstallation() {
            return onsiteInstallation;
        }

        public void setOnsiteInstallation(Integer onsiteInstallation) {
            this.onsiteInstallation = onsiteInstallation;
        }
    }

    class WeChatAddproductReqSkusSkuAttrs {
        /**
         * 属性键 key ，最终展示为商详页 sku 规格的名称，如“尺码”、
         * “颜色”，最多 40 字符
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值 value （属性自定义用） ● 当获取类目信息接口中返回
         * 的 type ：为 select_many ， attr_value 的格式：多个选项用
         * 分号;隔开 示例：某商品的适用人群属性，选择了：青年、中年，
         * 则 attr_value 的值为：青年;中年 ● 当获取类目信息接口中返
         * 回的 type ：为 integer_unit/decimal4_unit attr_value 格式
         * ：数值 单位，用单个空格隔开 示例：某商品的重量属性，要求 i
         * nteger_unit 属性类型，数值部分为 18 ，单位选择为 kg ，则 a
         * ttr_value 的值为： 18 kg ● 当获取类目信息接口中返回的 typ
         * e ：为 integer/decimal4 attr_value 的格式：字符串形式的数
         * 字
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

    class WeChatAddproductReqSkus {
        /**
         * 商家自定义 sku_id ，小店后台不作任何唯一性约束，开发者自行
         * 保证，一旦添加成功后该字段无法修改，最多 128 字符
         * 非必填
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * sku 小图
         * 非必填
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
        /**
         * 售卖价格，以分为单位，不超过 1000000000 （ 1000 万元）
         * 非必填
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 库存
         */
        @JsonProperty("stock_num")
        private Integer stockNum;
        /**
         * sku 编码（商家自定义编码），最多 100 字符
         * 非必填
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * sku 条形码
         * 非必填
         */
        @JsonProperty("bar_code")
        private String barCode;
        /**
         * 规格
         * 非必填
         */
        @JsonProperty("sku_attrs")
        private List<WeChatAddproductReqSkusSkuAttrs> skuAttrs;
        /**
         * sku预售信息
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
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

        public String getBarCode() {
            return barCode;
        }

        public void setBarCode(String barCode) {
            this.barCode = barCode;
        }

        public List<WeChatAddproductReqSkusSkuAttrs> getSkuAttrs() {
            return skuAttrs;
        }

        public void setSkuAttrs(List<WeChatAddproductReqSkusSkuAttrs> skuAttrs) {
            this.skuAttrs = skuAttrs;
        }

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }
    }

    class WeChatAddproductReqAfterSaleInfo {
        /**
         * 售后/退货地址 id ，使用地址管理相关接口进行添加或获取
         * 非必填
         */
        @JsonProperty("after_sale_address_id")
        private Integer afterSaleAddressId;

        public Integer getAfterSaleAddressId() {
            return afterSaleAddressId;
        }

        public void setAfterSaleAddressId(Integer afterSaleAddressId) {
            this.afterSaleAddressId = afterSaleAddressId;
        }
    }

    class WeChatAddproductReqSizeChartSpecificationListValueList {
        /**
         * 尺码值，需与商品属性中的尺码规格保持一致
         */
        @JsonProperty("key")
        private String key;
        /**
         * 尺码属性值；属性值为单值时填写；不能超过 5 个字符
         * 非必填
         */
        @JsonProperty("value")
        private String value;
        /**
         * 尺码属性值的左边界，需小于右边界；属性值为区间时填写；不能
         * 超过 5 个字符
         * 非必填
         */
        @JsonProperty("left")
        private String left;
        /**
         * 尺码属性值的右边界，需大于左边界；属性值为区间时填写；不能
         * 超过 5 个字符
         * 非必填
         */
        @JsonProperty("right")
        private String right;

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

        public String getLeft() {
            return left;
        }

        public void setLeft(String left) {
            this.left = left;
        }

        public String getRight() {
            return right;
        }

        public void setRight(String right) {
            this.right = right;
        }
    }

    class WeChatAddproductReqSizeChartSpecificationList {
        /**
         * 尺码属性名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 尺码属性值的单位
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 尺码属性值是否为区间
         */
        @JsonProperty("is_range")
        private Boolean isRange;
        /**
         * 尺码值与尺码属性值的映射列表
         */
        @JsonProperty("value_list")
        private List<WeChatAddproductReqSizeChartSpecificationListValueList> valueList;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Boolean getIsRange() {
            return isRange;
        }

        public void setIsRange(Boolean isRange) {
            this.isRange = isRange;
        }

        public List<WeChatAddproductReqSizeChartSpecificationListValueList> getValueList() {
            return valueList;
        }

        public void setValueList(List<WeChatAddproductReqSizeChartSpecificationListValueList> valueList) {
            this.valueList = valueList;
        }
    }

    class WeChatAddproductReqSizeChart {
        /**
         * 是否启用尺码表
         * 非必填
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 尺码表，启用尺码表时必填
         * 非必填
         */
        @JsonProperty("specification_list")
        private List<WeChatAddproductReqSizeChartSpecificationList> specificationList;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public List<WeChatAddproductReqSizeChartSpecificationList> getSpecificationList() {
            return specificationList;
        }

        public void setSpecificationList(List<WeChatAddproductReqSizeChartSpecificationList> specificationList) {
            this.specificationList = specificationList;
        }
    }

    class WeChatAddproductReqTimingOnsaleInfo {
        /**
         * 状态枚举。0=没有待开售，1=待开售
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 开售时间，秒级时间戳， 0 为未配置时间
         * 非必填
         */
        @JsonProperty("onsale_time")
        private String onsaleTime;
        /**
         * 是否隐藏价格。0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("is_hide_price")
        private Integer isHidePrice;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getOnsaleTime() {
            return onsaleTime;
        }

        public void setOnsaleTime(String onsaleTime) {
            this.onsaleTime = onsaleTime;
        }

        public Integer getIsHidePrice() {
            return isHidePrice;
        }

        public void setIsHidePrice(Integer isHidePrice) {
            this.isHidePrice = isHidePrice;
        }
    }

    class WeChatAddproductReqHeadVideos {
        /**
         * 视频链接 url ，请先通过上传接口上传视频获取 url 。如果需要
         * 删除视频，请传入一个空的 video_url 字符串。
         * 非必填
         */
        @JsonProperty("video_url")
        private String videoUrl;

        public String getVideoUrl() {
            return videoUrl;
        }

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }
    }

    class WeChatAddproductReqSpuDeliverInfo {
        /**
         * sku 的预售配置
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;
        /**
         * 是否生效(生效情况下 sku 数组中对单 sku 的预售配置将无效,以
         * 这里为准)。0=不生效，1=生效
         * 非必填
         */
        @JsonProperty("is_spu_range")
        private Integer isSpuRange;

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getIsSpuRange() {
            return isSpuRange;
        }

        public void setIsSpuRange(Integer isSpuRange) {
            this.isSpuRange = isSpuRange;
        }
    }

    class WeChatAddproductReqSupplySource {
        /**
         * 供货来源， 0=小店自营商品，2=第三方商品
         * 非必填
         */
        @JsonProperty("supply_source")
        private Integer supplySource;
        /**
         * 第三方货源 id ，仅 supply_source==2 时有效，通过新增第三方
         * 货源信息添加
         * 非必填
         */
        @JsonProperty("third_party_source_id")
        private Integer thirdPartySourceId;

        public Integer getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(Integer supplySource) {
            this.supplySource = supplySource;
        }

        public Integer getThirdPartySourceId() {
            return thirdPartySourceId;
        }

        public void setThirdPartySourceId(Integer thirdPartySourceId) {
            this.thirdPartySourceId = thirdPartySourceId;
        }
    }

    class WeChatAddproductReqChannelInfo {
        /**
         * 商品渠道角色：0-普通商品，1-主品，2-渠道品。传 0 按普通商
         * 品处理
         * 非必填
         */
        @JsonProperty("channel_role")
        private Integer channelRole;
        /**
         * 主品商品 id ，仅 channel_role=2 时必填，且主品须为本店铺在
         * 架商品
         * 非必填
         */
        @JsonProperty("master_product_id")
        private String masterProductId;

        public Integer getChannelRole() {
            return channelRole;
        }

        public void setChannelRole(Integer channelRole) {
            this.channelRole = channelRole;
        }

        public String getMasterProductId() {
            return masterProductId;
        }

        public void setMasterProductId(String masterProductId) {
            this.masterProductId = masterProductId;
        }
    }

    class WeChatAddproductReqFaceActivation {
        /**
         * 是否开启当面激活：0-关闭，1-开启
         * 非必填
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 当面激活信息采集标准：0-未配置，1-外包装采集SN码、开机后采
         * 集SN码，2-外包装采集SN码、开机后采集IMEI码，3-外包装采集SN
         * 码、设备/机身SN码（不开机）。is_open=1 时必传且须为 1/2/3
         * ；is_open=0 时该字段会被清空
         * 非必填
         */
        @JsonProperty("collect_standard_id")
        private Integer collectStandardId;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public Integer getCollectStandardId() {
            return collectStandardId;
        }

        public void setCollectStandardId(Integer collectStandardId) {
            this.collectStandardId = collectStandardId;
        }
    }

    class WeChatAddproductReq {
        /**
         * 商家自定义商品 ID ，小店后台不作任何唯一性约束，开发者自行
         * 保证，一旦添加成功后该字段无法修改，最多 128 字符
         * 非必填
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 标题，应至少含 1 个有效字符数（中文文字/英文字母/数字，都
         * 各算 1 个有效字符数，且不得仅为数字或英文，不得含非法字符
         * ，允许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）-_—
         * —=+[]\【】、{} \|｜;'；’:"： ‘“”,./，。、<>?《》？\\u
         * 00A0\\u0020\\u3000，最多 60 字符。 合规商品标题举例： 1.糖
         * 醋排骨【预订价 10 元】； 2.CheddarCheese 切达干酪； 3.百岁
         * 山天然矿泉水 1L*15 瓶。 不合规商品标题举例： 1.正宗五指毛
         * 桃根√； 2.Classic Whole Wheat ； 3.便携式折叠扇第Ⅲ代； 4
         * .iPhone 13 ； 5.Mac999 ； 6.[五元]扇子
         */
        @JsonProperty("title")
        private String title;
        /**
         * 副标题，最多 18 字符。该字段已废弃
         * 非必填
         */
        @JsonProperty("sub_title")
        private String subTitle;
        /**
         * 商品短标题，最多 20 字符，用在礼物单等场景的对外展示上，如
         * 果没有填写该字段，默认展示商品标题 title 字段的内容。
         * 非必填
         */
        @JsonProperty("short_title")
        private String shortTitle;
        /**
         * 主图，多张，列表，最少 3 张（食品饮料和生鲜类目商品最少 4
         * 张），最多 9 张。不得有重复图片。无形状尺寸要求，最终在商
         * 详页会显示为正方形
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 发货方式： 0-快递发货，1-无需快递，手机号发货，3-无需快递
         * ，可选发货账号类型，默认为 0 ，若为无需快递，则无需填写运
         * 费模版 id
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;
        /**
         * 发货账号： 1-微信 openid ，2-QQ 号，3-手机号，4-邮箱。可多
         * 选，只有 deliver_method=3 时，本参数有意义。且当发货账号为
         * 微信、 QQ 和邮箱时，需要更新订单接口读取详情字段，详情参考
         * 订单接口的说明。
         */
        @JsonProperty("deliver_acct_type")
        private String deliverAcctType;
        /**
         * 商品详情
         * 非必填
         */
        @JsonProperty("desc_info")
        private WeChatAddproductReqDescInfo descInfo;
        /**
         * 商品类目，大小恒等于 3 （一二三级类目），商品上架后不可修
         * 改一级类目
         */
        @JsonProperty("cats")
        private List<WeChatAddproductReqCats> cats;
        /**
         * 商品类目，新类目树结构，商品上架后不可修改一级类目
         */
        @JsonProperty("cats_v2")
        private List<WeChatAddproductReqCatsV2> catsV2;
        /**
         * 商品参数，部分类目有必填的参数，具体参考获取类目信息中的字
         * 段 attr.product_attr_list[].is_required
         * 非必填
         */
        @JsonProperty("attrs")
        private List<WeChatAddproductReqAttrs> attrs;
        /**
         * 商家编码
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
         * 已废弃，该字段被 product_qua_infos 代替
         * 非必填
         */
        @JsonProperty("qualifications")
        private List<String> qualifications;
        /**
         * 商品资质列表，取代 qualifications 字段。注意：不同类目下必
         * 填的资质要求不同，具体参考文档获取类目信息中的字段 product
         * _qua_list[]
         * 非必填
         */
        @JsonProperty("product_qua_infos")
        private List<WeChatAddproductReqProductQuaInfos> productQuaInfos;
        /**
         * 运费信息
         * 非必填
         */
        @JsonProperty("express_info")
        private WeChatAddproductReqExpressInfo expressInfo;
        /**
         * 售后说明
         * 非必填
         */
        @JsonProperty("aftersale_desc")
        private String aftersaleDesc;
        /**
         * 限购信息
         * 非必填
         */
        @JsonProperty("limited_info")
        private WeChatAddproductReqLimitedInfo limitedInfo;
        /**
         * 额外服务 [ 为提升商家发品成功率，若入参信息不符合平台规则
         * （详见各种服务的相关文档），平台会将其优化至符合规则的参数
         * 值。如，某类目要求发品时关闭运费险，但商家入参为空或开启运
         * 费险，则平台会将其调整为关闭运费险。 ]
         */
        @JsonProperty("extra_service")
        private WeChatAddproductReqExtraService extraService;
        /**
         * 商品 SKU ，长度最少为 1 ，最大为 500
         */
        @JsonProperty("skus")
        private List<WeChatAddproductReqSkus> skus;
        /**
         * 添加完成后是否立即上架。 1=是，0=否；默认 0
         * 非必填
         */
        @JsonProperty("listing")
        private Integer listing;
        /**
         * 售后/退货地址
         * 非必填
         */
        @JsonProperty("after_sale_info")
        private WeChatAddproductReqAfterSaleInfo afterSaleInfo;
        /**
         * 尺码表
         * 非必填
         */
        @JsonProperty("size_chart")
        private WeChatAddproductReqSizeChart sizeChart;
        /**
         * 是否在店铺首页隐藏。 0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("hide_in_window")
        private Integer hideInWindow;
        /**
         * 发布模式。 0=普通模式，1=极简模式
         * 非必填
         */
        @JsonProperty("release_mode")
        private Integer releaseMode;
        /**
         * 商品待开售信息
         * 非必填
         */
        @JsonProperty("timing_onsale_info")
        private WeChatAddproductReqTimingOnsaleInfo timingOnsaleInfo;
        /**
         * 商品头图视频，最多上传 1 个。不传递该字段时不会删除商品原
         * 有视频，如果需要删除视频，请显式传入一个空的 video_url 字
         * 符串。
         * 非必填
         */
        @JsonProperty("head_videos")
        private WeChatAddproductReqHeadVideos headVideos;
        /**
         * spu 维度配置全部 sku 预售规则
         * 非必填
         */
        @JsonProperty("spu_deliver_info")
        private WeChatAddproductReqSpuDeliverInfo spuDeliverInfo;
        /**
         * 供货货品（商品来源）信息
         * 非必填
         */
        @JsonProperty("supply_source")
        private WeChatAddproductReqSupplySource supplySource;
        /**
         * 3:4主图，最多1张，尺寸比例要求3:4
         * 非必填
         */
        @JsonProperty("vertical_head_imgs")
        private List<String> verticalHeadImgs;
        /**
         * 纯色底图，最多1张，尺寸比例要求1:1
         * 非必填
         */
        @JsonProperty("white_bg_imgs")
        private List<String> whiteBgImgs;
        /**
         * 商品渠道角色信息，仅灰度内商家传入有效，其他商家传入时该字
         * 段被忽略
         * 非必填
         */
        @JsonProperty("channel_info")
        private WeChatAddproductReqChannelInfo channelInfo;
        /**
         * 当面激活服务设置。仅已开通当面激活服务的店铺可开启，赠品商
         * 品不支持开启，不满足条件返回 10020051
         * 非必填
         */
        @JsonProperty("face_activation")
        private WeChatAddproductReqFaceActivation faceActivation;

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

        public String getSubTitle() {
            return subTitle;
        }

        public void setSubTitle(String subTitle) {
            this.subTitle = subTitle;
        }

        public String getShortTitle() {
            return shortTitle;
        }

        public void setShortTitle(String shortTitle) {
            this.shortTitle = shortTitle;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public Integer getDeliverMethod() {
            return deliverMethod;
        }

        public void setDeliverMethod(Integer deliverMethod) {
            this.deliverMethod = deliverMethod;
        }

        public String getDeliverAcctType() {
            return deliverAcctType;
        }

        public void setDeliverAcctType(String deliverAcctType) {
            this.deliverAcctType = deliverAcctType;
        }

        public WeChatAddproductReqDescInfo getDescInfo() {
            return descInfo;
        }

        public void setDescInfo(WeChatAddproductReqDescInfo descInfo) {
            this.descInfo = descInfo;
        }

        public List<WeChatAddproductReqCats> getCats() {
            return cats;
        }

        public void setCats(List<WeChatAddproductReqCats> cats) {
            this.cats = cats;
        }

        public List<WeChatAddproductReqCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatAddproductReqCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public List<WeChatAddproductReqAttrs> getAttrs() {
            return attrs;
        }

        public void setAttrs(List<WeChatAddproductReqAttrs> attrs) {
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

        public List<String> getQualifications() {
            return qualifications;
        }

        public void setQualifications(List<String> qualifications) {
            this.qualifications = qualifications;
        }

        public List<WeChatAddproductReqProductQuaInfos> getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(List<WeChatAddproductReqProductQuaInfos> productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }

        public WeChatAddproductReqExpressInfo getExpressInfo() {
            return expressInfo;
        }

        public void setExpressInfo(WeChatAddproductReqExpressInfo expressInfo) {
            this.expressInfo = expressInfo;
        }

        public String getAftersaleDesc() {
            return aftersaleDesc;
        }

        public void setAftersaleDesc(String aftersaleDesc) {
            this.aftersaleDesc = aftersaleDesc;
        }

        public WeChatAddproductReqLimitedInfo getLimitedInfo() {
            return limitedInfo;
        }

        public void setLimitedInfo(WeChatAddproductReqLimitedInfo limitedInfo) {
            this.limitedInfo = limitedInfo;
        }

        public WeChatAddproductReqExtraService getExtraService() {
            return extraService;
        }

        public void setExtraService(WeChatAddproductReqExtraService extraService) {
            this.extraService = extraService;
        }

        public List<WeChatAddproductReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatAddproductReqSkus> skus) {
            this.skus = skus;
        }

        public Integer getListing() {
            return listing;
        }

        public void setListing(Integer listing) {
            this.listing = listing;
        }

        public WeChatAddproductReqAfterSaleInfo getAfterSaleInfo() {
            return afterSaleInfo;
        }

        public void setAfterSaleInfo(WeChatAddproductReqAfterSaleInfo afterSaleInfo) {
            this.afterSaleInfo = afterSaleInfo;
        }

        public WeChatAddproductReqSizeChart getSizeChart() {
            return sizeChart;
        }

        public void setSizeChart(WeChatAddproductReqSizeChart sizeChart) {
            this.sizeChart = sizeChart;
        }

        public Integer getHideInWindow() {
            return hideInWindow;
        }

        public void setHideInWindow(Integer hideInWindow) {
            this.hideInWindow = hideInWindow;
        }

        public Integer getReleaseMode() {
            return releaseMode;
        }

        public void setReleaseMode(Integer releaseMode) {
            this.releaseMode = releaseMode;
        }

        public WeChatAddproductReqTimingOnsaleInfo getTimingOnsaleInfo() {
            return timingOnsaleInfo;
        }

        public void setTimingOnsaleInfo(WeChatAddproductReqTimingOnsaleInfo timingOnsaleInfo) {
            this.timingOnsaleInfo = timingOnsaleInfo;
        }

        public WeChatAddproductReqHeadVideos getHeadVideos() {
            return headVideos;
        }

        public void setHeadVideos(WeChatAddproductReqHeadVideos headVideos) {
            this.headVideos = headVideos;
        }

        public WeChatAddproductReqSpuDeliverInfo getSpuDeliverInfo() {
            return spuDeliverInfo;
        }

        public void setSpuDeliverInfo(WeChatAddproductReqSpuDeliverInfo spuDeliverInfo) {
            this.spuDeliverInfo = spuDeliverInfo;
        }

        public WeChatAddproductReqSupplySource getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(WeChatAddproductReqSupplySource supplySource) {
            this.supplySource = supplySource;
        }

        public List<String> getVerticalHeadImgs() {
            return verticalHeadImgs;
        }

        public void setVerticalHeadImgs(List<String> verticalHeadImgs) {
            this.verticalHeadImgs = verticalHeadImgs;
        }

        public List<String> getWhiteBgImgs() {
            return whiteBgImgs;
        }

        public void setWhiteBgImgs(List<String> whiteBgImgs) {
            this.whiteBgImgs = whiteBgImgs;
        }

        public WeChatAddproductReqChannelInfo getChannelInfo() {
            return channelInfo;
        }

        public void setChannelInfo(WeChatAddproductReqChannelInfo channelInfo) {
            this.channelInfo = channelInfo;
        }

        public WeChatAddproductReqFaceActivation getFaceActivation() {
            return faceActivation;
        }

        public void setFaceActivation(WeChatAddproductReqFaceActivation faceActivation) {
            this.faceActivation = faceActivation;
        }
    }

    class WeChatAddproductRespData {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 创建时间，格式为 YYYY-MM-DD hh:mm:ss
         */
        @JsonProperty("create_time")
        private String createTime;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatAddproductResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatAddproductRespData data;

        public WeChatAddproductRespData getData() {
            return data;
        }

        public void setData(WeChatAddproductRespData data) {
            this.data = data;
        }
    }

    class WeChatDeleteproductReq {
        /**
         * 商品 ID （赠品 ID ）
         */
        @JsonProperty("product_id")
        private String productId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }
    }

    class WeChatDeleteproductResp extends WeChatBaseResp {
    }

    class WeChatGetproductReq {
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

    class WeChatGetproductRespProductDescInfo {
        /**
         * 商品详情图片(最多20张)。如果添加时没录入，回包可能不包含该
         * 字段
         */
        @JsonProperty("imgs")
        private List<String> imgs;
        /**
         * 商品详情文字。如果添加时没录入，回包可能不包含该字段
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

    class WeChatGetproductRespProductExpressInfo {
        /**
         * 运费模板ID。如果添加时没录入，回包可能不包含该字段
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 商品重量，单位克
         */
        @JsonProperty("weight")
        private Integer weight;
        /**
         * 是否开启“偏远地区中转集运”
         */
        @JsonProperty("express_type")
        private Integer expressType;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public Integer getWeight() {
            return weight;
        }

        public void setWeight(Integer weight) {
            this.weight = weight;
        }

        public Integer getExpressType() {
            return expressType;
        }

        public void setExpressType(Integer expressType) {
            this.expressType = expressType;
        }
    }

    class WeChatGetproductRespProductLimitedInfo {
        /**
         * 限购周期类型，0无限购，1按自然日限购，2按自然周限购，3按自
         * 然月限购
         */
        @JsonProperty("period_type")
        private Integer periodType;
        /**
         * 限购数量
         */
        @JsonProperty("limited_buy_num")
        private Integer limitedBuyNum;

        public Integer getPeriodType() {
            return periodType;
        }

        public void setPeriodType(Integer periodType) {
            this.periodType = periodType;
        }

        public Integer getLimitedBuyNum() {
            return limitedBuyNum;
        }

        public void setLimitedBuyNum(Integer limitedBuyNum) {
            this.limitedBuyNum = limitedBuyNum;
        }
    }

    class WeChatGetproductRespProductExtraService {
        /**
         * 是否支持七天无理由退货，0-不支持七天无理由，1-支持七天无理
         * 由，2-支持七天无理由(定制商品除外)，3-支持七天无理由(使用
         * 后不支持)。
         */
        @JsonProperty("seven_day_return")
        private Integer sevenDayReturn;
        /**
         * 先用后付，0-不支持先用后付，1-支持先用后付。若店铺已开通先
         * 用后付，支持先用后付的类目商品将在上架后自动打开先用后付。
         */
        @JsonProperty("pay_after_use")
        private Integer payAfterUse;
        /**
         * 是否支持运费险，0-不支持运费险，1-支持运费险。需要商户开通
         * 运费险服务，且当前类目支持运费险才会生效。
         */
        @JsonProperty("freight_insurance")
        private Integer freightInsurance;
        /**
         * 是否支持坏损包退，0-不支持坏损包退，1-支持坏损包退。
         */
        @JsonProperty("damage_guarantee")
        private Integer damageGuarantee;
        /**
         * 是否支持假一赔三，0-不支持假一赔三，1-支持假一赔三。
         */
        @JsonProperty("fake_one_pay_three")
        private Integer fakeOnePayThree;
        /**
         * 是否支持换货
         */
        @JsonProperty("exchange_support")
        private Integer exchangeSupport;
        /**
         * 是否支持上门安装，0-不支持，1-商家上门安装
         */
        @JsonProperty("onsite_installation")
        private Integer onsiteInstallation;

        public Integer getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Integer sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public Integer getPayAfterUse() {
            return payAfterUse;
        }

        public void setPayAfterUse(Integer payAfterUse) {
            this.payAfterUse = payAfterUse;
        }

        public Integer getFreightInsurance() {
            return freightInsurance;
        }

        public void setFreightInsurance(Integer freightInsurance) {
            this.freightInsurance = freightInsurance;
        }

        public Integer getDamageGuarantee() {
            return damageGuarantee;
        }

        public void setDamageGuarantee(Integer damageGuarantee) {
            this.damageGuarantee = damageGuarantee;
        }

        public Integer getFakeOnePayThree() {
            return fakeOnePayThree;
        }

        public void setFakeOnePayThree(Integer fakeOnePayThree) {
            this.fakeOnePayThree = fakeOnePayThree;
        }

        public Integer getExchangeSupport() {
            return exchangeSupport;
        }

        public void setExchangeSupport(Integer exchangeSupport) {
            this.exchangeSupport = exchangeSupport;
        }

        public Integer getOnsiteInstallation() {
            return onsiteInstallation;
        }

        public void setOnsiteInstallation(Integer onsiteInstallation) {
            this.onsiteInstallation = onsiteInstallation;
        }
    }

    class WeChatGetproductRespProductCats {
        /**
         * 商家需要先申请可使用类目
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatGetproductRespProductCatsV2 {
        /**
         * 新类目树--商家需要先申请可使用类目
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatGetproductRespProductAttrs {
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
         * ：某商品的适用人群属性，选择了：青年、中年，则 attr_value
         * 的值为：青年;中年 ● 当获取类目信息接口中返回的type：为 in
         * teger_unit/decimal4_unit attr_value格式：数值 单位，用单个
         * 空格隔开 示例：某商品的重量属性，要求integer_unit属性类型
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

    class WeChatGetproductRespProductSkusSkuAttrs {
        /**
         * 属性键key（属性自定义用）。如果添加时没录入，回包可能不包
         * 含该字段
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值（属性自定义用）。如果添加时没录入，回包可能不包含该
         * 字段，参数规则如下： ● 当获获取类目信息接口中返回的type：
         * 为 select_many， attr_value的格式：多个选项用分号;隔开 示
         * 例：某商品的适用人群属性，选择了：青年、中年，则 attr_valu
         * e的值为：青年;中年 ● 当获取类目信息接口中返回的type：为 i
         * nteger_unit/decimal4_unit attr_value格式：数值 单位，用单
         * 个空格隔开 示例：某商品的重量属性，要求integer_unit属性类
         * 型，数值部分为 18，单位选择为kg，则 attr_value的值为：18 k
         * g ● 当获取类目信息接口中返回的type：为 integer/decimal4 a
         * ttr_value 的格式：字符串形式的数字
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

    class WeChatGetproductRespProductSkusSkuDeliverInfo {
        /**
         * sku库存情况。0:现货（默认），1:全款预售。部分类目支持全款
         * 预售，具体参考文档获取类目信息中的字段attr.pre_sale
         */
        @JsonProperty("stock_type")
        private Integer stockType;
        /**
         * sku发货节点，该字段仅对stock_type=1有效。0:付款后n天发货，
         * 1:预售结束后n天发货
         */
        @JsonProperty("full_payment_presale_delivery_type")
        private Integer fullPaymentPresaleDeliveryType;
        /**
         * sku预售周期开始时间，秒级时间戳，该字段仅对delivery_type=1
         * 有效。
         */
        @JsonProperty("presale_begin_time")
        private Integer presaleBeginTime;
        /**
         * sku预售周期结束时间，秒级时间戳，该字段仅对delivery_type=1
         * 有效。
         */
        @JsonProperty("presale_end_time")
        private Integer presaleEndTime;
        /**
         * sku发货时效，即付款后/预售结束后{full_payment_presale_deli
         * very_time}天内发货，该字段仅对stock_type=1时有效。
         */
        @JsonProperty("full_payment_presale_delivery_time")
        private Integer fullPaymentPresaleDeliveryTime;
        /**
         * 是否在预售结束后自动转为现货，该字段仅对delivery_type=1有
         * 效。0: 否, 1: 是
         */
        @JsonProperty("spot_after_presale_end")
        private Integer spotAfterPresaleEnd;

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }

        public Integer getFullPaymentPresaleDeliveryType() {
            return fullPaymentPresaleDeliveryType;
        }

        public void setFullPaymentPresaleDeliveryType(Integer fullPaymentPresaleDeliveryType) {
            this.fullPaymentPresaleDeliveryType = fullPaymentPresaleDeliveryType;
        }

        public Integer getPresaleBeginTime() {
            return presaleBeginTime;
        }

        public void setPresaleBeginTime(Integer presaleBeginTime) {
            this.presaleBeginTime = presaleBeginTime;
        }

        public Integer getPresaleEndTime() {
            return presaleEndTime;
        }

        public void setPresaleEndTime(Integer presaleEndTime) {
            this.presaleEndTime = presaleEndTime;
        }

        public Integer getFullPaymentPresaleDeliveryTime() {
            return fullPaymentPresaleDeliveryTime;
        }

        public void setFullPaymentPresaleDeliveryTime(Integer fullPaymentPresaleDeliveryTime) {
            this.fullPaymentPresaleDeliveryTime = fullPaymentPresaleDeliveryTime;
        }

        public Integer getSpotAfterPresaleEnd() {
            return spotAfterPresaleEnd;
        }

        public void setSpotAfterPresaleEnd(Integer spotAfterPresaleEnd) {
            this.spotAfterPresaleEnd = spotAfterPresaleEnd;
        }
    }

    class WeChatGetproductRespProductSkus {
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 外部平台自定义skuID。如果添加时没录入，回包可能不包含该字
         * 段
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * sku小图。如果添加时没录入，回包可能不包含该字段
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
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
         * sku属性
         */
        @JsonProperty("sku_attrs")
        private List<WeChatGetproductRespProductSkusSkuAttrs> skuAttrs;
        /**
         * sku状态，类似商品状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * sku预售信息
         */
        @JsonProperty("sku_deliver_info")
        private WeChatGetproductRespProductSkusSkuDeliverInfo skuDeliverInfo;
        /**
         * sku条形码。如果添加时没录入，回包可能不包含该字段
         */
        @JsonProperty("bar_code")
        private String barCode;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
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

        public List<WeChatGetproductRespProductSkusSkuAttrs> getSkuAttrs() {
            return skuAttrs;
        }

        public void setSkuAttrs(List<WeChatGetproductRespProductSkusSkuAttrs> skuAttrs) {
            this.skuAttrs = skuAttrs;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public WeChatGetproductRespProductSkusSkuDeliverInfo getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(WeChatGetproductRespProductSkusSkuDeliverInfo skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public String getBarCode() {
            return barCode;
        }

        public void setBarCode(String barCode) {
            this.barCode = barCode;
        }
    }

    class WeChatGetproductRespProductAfterSaleInfo {
        /**
         * 商品的售后地址id，可使用获取地址详情
         */
        @JsonProperty("after_sale_address_id")
        private String afterSaleAddressId;

        public String getAfterSaleAddressId() {
            return afterSaleAddressId;
        }

        public void setAfterSaleAddressId(String afterSaleAddressId) {
            this.afterSaleAddressId = afterSaleAddressId;
        }
    }

    class WeChatGetproductRespProductProductQuaInfos {
        /**
         * 商品资质id，对应获取类目信息中的字段 product_qua_list[].qu
         * a_id
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 商品资质图片列表
         */
        @JsonProperty("qua_url")
        private List<String> quaUrl;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public List<String> getQuaUrl() {
            return quaUrl;
        }

        public void setQuaUrl(List<String> quaUrl) {
            this.quaUrl = quaUrl;
        }
    }

    class WeChatGetproductRespProductSizeChartSpecificationListValueList {
        /**
         * 尺码值
         */
        @JsonProperty("key")
        private String key;
        /**
         * 尺码属性值；尺码属性值为非区间时返回
         */
        @JsonProperty("value")
        private String value;
        /**
         * 尺码属性值的左边界；尺码属性值为区间时返回
         */
        @JsonProperty("left")
        private String left;
        /**
         * 尺码属性值的右边界；尺码属性值为区间时返回
         */
        @JsonProperty("right")
        private String right;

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

        public String getLeft() {
            return left;
        }

        public void setLeft(String left) {
            this.left = left;
        }

        public String getRight() {
            return right;
        }

        public void setRight(String right) {
            this.right = right;
        }
    }

    class WeChatGetproductRespProductSizeChartSpecificationList {
        /**
         * 尺码属性名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 尺码属性值的单位
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 尺码属性值是否为区间
         */
        @JsonProperty("is_range")
        private Boolean isRange;
        /**
         * 尺码值与尺码属性值的映射列表
         */
        @JsonProperty("value_list")
        private List<WeChatGetproductRespProductSizeChartSpecificationListValueList> valueList;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Boolean getIsRange() {
            return isRange;
        }

        public void setIsRange(Boolean isRange) {
            this.isRange = isRange;
        }

        public List<WeChatGetproductRespProductSizeChartSpecificationListValueList> getValueList() {
            return valueList;
        }

        public void setValueList(List<WeChatGetproductRespProductSizeChartSpecificationListValueList> valueList) {
            this.valueList = valueList;
        }
    }

    class WeChatGetproductRespProductSizeChart {
        /**
         * 是否启用尺码表
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 尺码表
         */
        @JsonProperty("specification_list")
        private List<WeChatGetproductRespProductSizeChartSpecificationList> specificationList;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public List<WeChatGetproductRespProductSizeChartSpecificationList> getSpecificationList() {
            return specificationList;
        }

        public void setSpecificationList(List<WeChatGetproductRespProductSizeChartSpecificationList> specificationList) {
            this.specificationList = specificationList;
        }
    }

    class WeChatGetproductRespProductTimingOnsaleInfo {
        /**
         * 状态枚举
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 开售时间，秒级时间戳，0为未配置时间
         */
        @JsonProperty("onsale_time")
        private String onsaleTime;
        /**
         * 是否隐藏价格
         */
        @JsonProperty("is_hide_price")
        private Integer isHidePrice;
        /**
         * 待开售任务ID，可用于请求立即开售
         */
        @JsonProperty("task_id")
        private Integer taskId;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getOnsaleTime() {
            return onsaleTime;
        }

        public void setOnsaleTime(String onsaleTime) {
            this.onsaleTime = onsaleTime;
        }

        public Integer getIsHidePrice() {
            return isHidePrice;
        }

        public void setIsHidePrice(Integer isHidePrice) {
            this.isHidePrice = isHidePrice;
        }

        public Integer getTaskId() {
            return taskId;
        }

        public void setTaskId(Integer taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatGetproductRespProductHeadVideos {
        /**
         * 视频url
         */
        @JsonProperty("video_url")
        private String videoUrl;

        public String getVideoUrl() {
            return videoUrl;
        }

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }
    }

    class WeChatGetproductRespProductSpuDeliverInfo {
        /**
         * sku预售配置
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;
        /**
         * 是否生效
         */
        @JsonProperty("is_spu_range")
        private Integer isSpuRange;

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getIsSpuRange() {
            return isSpuRange;
        }

        public void setIsSpuRange(Integer isSpuRange) {
            this.isSpuRange = isSpuRange;
        }
    }

    class WeChatGetproductRespProductSupplySource {
        /**
         * 供货来源
         */
        @JsonProperty("supply_source")
        private Integer supplySource;
        /**
         * 第三方货源id
         */
        @JsonProperty("third_party_source_id")
        private Integer thirdPartySourceId;

        public Integer getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(Integer supplySource) {
            this.supplySource = supplySource;
        }

        public Integer getThirdPartySourceId() {
            return thirdPartySourceId;
        }

        public void setThirdPartySourceId(Integer thirdPartySourceId) {
            this.thirdPartySourceId = thirdPartySourceId;
        }
    }

    class WeChatGetproductRespProductChannelInfo {
        /**
         * 商品渠道角色：0-普通商品，1-主品，2-渠道品
         */
        @JsonProperty("channel_role")
        private Integer channelRole;
        /**
         * 主品商品 id ，仅渠道品（channel_role=2）返回有效值
         */
        @JsonProperty("master_product_id")
        private String masterProductId;

        public Integer getChannelRole() {
            return channelRole;
        }

        public void setChannelRole(Integer channelRole) {
            this.channelRole = channelRole;
        }

        public String getMasterProductId() {
            return masterProductId;
        }

        public void setMasterProductId(String masterProductId) {
            this.masterProductId = masterProductId;
        }
    }

    class WeChatGetproductRespProductFaceActivation {
        /**
         * 是否开启当面激活：0-关闭，1-开启
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 当面激活信息采集标准：0-未配置，1-外包装采集SN码、开机后采
         * 集SN码，2-外包装采集SN码、开机后采集IMEI码，3-外包装采集SN
         * 码、设备/机身SN码（不开机）
         */
        @JsonProperty("collect_standard_id")
        private Integer collectStandardId;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public Integer getCollectStandardId() {
            return collectStandardId;
        }

        public void setCollectStandardId(Integer collectStandardId) {
            this.collectStandardId = collectStandardId;
        }
    }

    class WeChatGetproductRespProduct {
        /**
         * 小店内部商品ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 外部平台自定义商品ID。如果添加时没录入，回包可能不包含该字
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
         * 副标题。该字段已废弃
         */
        @JsonProperty("sub_title")
        private String subTitle;
        /**
         * 主图,多张,列表,最多9张,每张不超过2MB
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 商品详情
         */
        @JsonProperty("desc_info")
        private WeChatGetproductRespProductDescInfo descInfo;
        /**
         * 发货方式：0-快递发货；1-无需快递，手机号发货；3-无需快递，
         * 可选发货账号类型，默认为0，若为无需快递，则无需填写运费模
         * 版id
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;
        /**
         * 发货账号：1-微信openid；2-QQ号；3-手机号；4-邮箱。只有deli
         * ver_method=3时，本参数有意义。且当发货账号为微信、QQ和邮箱
         * 时，需要更新订单接口读取详情字段，详情参考订单接口的说明。
         */
        @JsonProperty("deliver_acct_type")
        private String deliverAcctType;
        /**
         * 运费信息
         */
        @JsonProperty("express_info")
        private WeChatGetproductRespProductExpressInfo expressInfo;
        /**
         * 售后说明
         */
        @JsonProperty("aftersale_desc")
        private String aftersaleDesc;
        /**
         * 限购信息
         */
        @JsonProperty("limited_info")
        private WeChatGetproductRespProductLimitedInfo limitedInfo;
        /**
         * 额外服务
         */
        @JsonProperty("extra_service")
        private WeChatGetproductRespProductExtraService extraService;
        /**
         * 商品线上状态，edit_product和product都会返回该字段
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 商品草稿状态，以edit_product字段返回的值为准，product不返
         * 回
         */
        @JsonProperty("edit_status")
        private Integer editStatus;
        /**
         * 商品 SKU 最小价格（单位：分）
         */
        @JsonProperty("min_price")
        private Integer minPrice;
        /**
         * 商品类目（旧）
         */
        @JsonProperty("cats")
        private List<WeChatGetproductRespProductCats> cats;
        /**
         * 新类目树--商家需要先申请可使用类目
         */
        @JsonProperty("cats_v2")
        private List<WeChatGetproductRespProductCatsV2> catsV2;
        /**
         * 属性键key（属性自定义用）
         */
        @JsonProperty("attrs")
        private List<WeChatGetproductRespProductAttrs> attrs;
        /**
         * 商家自定义的商品编码
         */
        @JsonProperty("spu_code")
        private String spuCode;
        /**
         * 品牌id，无品牌为“2100000000”
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * sku信息
         */
        @JsonProperty("skus")
        private List<WeChatGetproductRespProductSkus> skus;
        /**
         * 商品类型。1: 小店普通自营商品；2: 福袋抽奖商品；3: 直播间
         * 闪电购商品。注意: 福袋抽奖、直播间闪电购类型的商品为只读数
         * 据，不支持编辑、上架操作，不支持用data_type=2的参数获取。
         */
        @JsonProperty("product_type")
        private Integer productType;
        /**
         * 商品草稿最近一次修改时间，指定获取草稿数据的时候才会返回，
         * "data_type"字段控制
         */
        @JsonProperty("edit_time")
        private Integer editTime;
        /**
         * 商品售后信息
         */
        @JsonProperty("after_sale_info")
        private WeChatGetproductRespProductAfterSaleInfo afterSaleInfo;
        /**
         * 当商品类型位福袋抽奖商品（即product_type==2）且该抽奖商品
         * 由橱窗的自营商品导入生成时有值，表示导入的来源商品id，其他
         * 场景下该字段无值或者值为0。
         */
        @JsonProperty("src_product_id")
        private Integer srcProductId;
        /**
         * 商品资质列表
         */
        @JsonProperty("product_qua_infos")
        private List<WeChatGetproductRespProductProductQuaInfos> productQuaInfos;
        /**
         * 尺码信息
         */
        @JsonProperty("size_chart")
        private WeChatGetproductRespProductSizeChart sizeChart;
        /**
         * 是否在店铺首页隐藏。0：不隐藏；1：隐藏
         */
        @JsonProperty("hide_in_window")
        private Integer hideInWindow;
        /**
         * 商品待开售信息
         */
        @JsonProperty("timing_onsale_info")
        private WeChatGetproductRespProductTimingOnsaleInfo timingOnsaleInfo;
        /**
         * 短标题
         */
        @JsonProperty("short_title")
        private String shortTitle;
        /**
         * 销量
         */
        @JsonProperty("total_sold_num")
        private Integer totalSoldNum;
        /**
         * 发布模式，0: 普通模式；1: 极简模式
         */
        @JsonProperty("release_mode")
        private Integer releaseMode;
        /**
         * 商品头图视频，如果没有上传则不返回
         */
        @JsonProperty("head_videos")
        private WeChatGetproductRespProductHeadVideos headVideos;
        /**
         * spu维度的sku预售配置
         */
        @JsonProperty("spu_deliver_info")
        private WeChatGetproductRespProductSpuDeliverInfo spuDeliverInfo;
        /**
         * 供货货品信息
         */
        @JsonProperty("supply_source")
        private WeChatGetproductRespProductSupplySource supplySource;
        /**
         * 商品子状态
         */
        @JsonProperty("sub_status")
        private Integer subStatus;
        /**
         * 3:4主图，最多1张，尺寸比例要求3:4
         */
        @JsonProperty("vertical_head_imgs")
        private List<String> verticalHeadImgs;
        /**
         * 纯色底图，最多1张，尺寸比例要求1:1
         */
        @JsonProperty("white_bg_imgs")
        private List<String> whiteBgImgs;
        /**
         * 商品渠道角色信息，仅灰度内商家返回该字段
         */
        @JsonProperty("channel_info")
        private WeChatGetproductRespProductChannelInfo channelInfo;
        /**
         * 当面激活服务信息，仅已开启当面激活的商品返回该字段
         */
        @JsonProperty("face_activation")
        private WeChatGetproductRespProductFaceActivation faceActivation;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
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

        public String getSubTitle() {
            return subTitle;
        }

        public void setSubTitle(String subTitle) {
            this.subTitle = subTitle;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatGetproductRespProductDescInfo getDescInfo() {
            return descInfo;
        }

        public void setDescInfo(WeChatGetproductRespProductDescInfo descInfo) {
            this.descInfo = descInfo;
        }

        public Integer getDeliverMethod() {
            return deliverMethod;
        }

        public void setDeliverMethod(Integer deliverMethod) {
            this.deliverMethod = deliverMethod;
        }

        public String getDeliverAcctType() {
            return deliverAcctType;
        }

        public void setDeliverAcctType(String deliverAcctType) {
            this.deliverAcctType = deliverAcctType;
        }

        public WeChatGetproductRespProductExpressInfo getExpressInfo() {
            return expressInfo;
        }

        public void setExpressInfo(WeChatGetproductRespProductExpressInfo expressInfo) {
            this.expressInfo = expressInfo;
        }

        public String getAftersaleDesc() {
            return aftersaleDesc;
        }

        public void setAftersaleDesc(String aftersaleDesc) {
            this.aftersaleDesc = aftersaleDesc;
        }

        public WeChatGetproductRespProductLimitedInfo getLimitedInfo() {
            return limitedInfo;
        }

        public void setLimitedInfo(WeChatGetproductRespProductLimitedInfo limitedInfo) {
            this.limitedInfo = limitedInfo;
        }

        public WeChatGetproductRespProductExtraService getExtraService() {
            return extraService;
        }

        public void setExtraService(WeChatGetproductRespProductExtraService extraService) {
            this.extraService = extraService;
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

        public Integer getMinPrice() {
            return minPrice;
        }

        public void setMinPrice(Integer minPrice) {
            this.minPrice = minPrice;
        }

        public List<WeChatGetproductRespProductCats> getCats() {
            return cats;
        }

        public void setCats(List<WeChatGetproductRespProductCats> cats) {
            this.cats = cats;
        }

        public List<WeChatGetproductRespProductCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatGetproductRespProductCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public List<WeChatGetproductRespProductAttrs> getAttrs() {
            return attrs;
        }

        public void setAttrs(List<WeChatGetproductRespProductAttrs> attrs) {
            this.attrs = attrs;
        }

        public String getSpuCode() {
            return spuCode;
        }

        public void setSpuCode(String spuCode) {
            this.spuCode = spuCode;
        }

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public List<WeChatGetproductRespProductSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatGetproductRespProductSkus> skus) {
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

        public WeChatGetproductRespProductAfterSaleInfo getAfterSaleInfo() {
            return afterSaleInfo;
        }

        public void setAfterSaleInfo(WeChatGetproductRespProductAfterSaleInfo afterSaleInfo) {
            this.afterSaleInfo = afterSaleInfo;
        }

        public Integer getSrcProductId() {
            return srcProductId;
        }

        public void setSrcProductId(Integer srcProductId) {
            this.srcProductId = srcProductId;
        }

        public List<WeChatGetproductRespProductProductQuaInfos> getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(List<WeChatGetproductRespProductProductQuaInfos> productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }

        public WeChatGetproductRespProductSizeChart getSizeChart() {
            return sizeChart;
        }

        public void setSizeChart(WeChatGetproductRespProductSizeChart sizeChart) {
            this.sizeChart = sizeChart;
        }

        public Integer getHideInWindow() {
            return hideInWindow;
        }

        public void setHideInWindow(Integer hideInWindow) {
            this.hideInWindow = hideInWindow;
        }

        public WeChatGetproductRespProductTimingOnsaleInfo getTimingOnsaleInfo() {
            return timingOnsaleInfo;
        }

        public void setTimingOnsaleInfo(WeChatGetproductRespProductTimingOnsaleInfo timingOnsaleInfo) {
            this.timingOnsaleInfo = timingOnsaleInfo;
        }

        public String getShortTitle() {
            return shortTitle;
        }

        public void setShortTitle(String shortTitle) {
            this.shortTitle = shortTitle;
        }

        public Integer getTotalSoldNum() {
            return totalSoldNum;
        }

        public void setTotalSoldNum(Integer totalSoldNum) {
            this.totalSoldNum = totalSoldNum;
        }

        public Integer getReleaseMode() {
            return releaseMode;
        }

        public void setReleaseMode(Integer releaseMode) {
            this.releaseMode = releaseMode;
        }

        public WeChatGetproductRespProductHeadVideos getHeadVideos() {
            return headVideos;
        }

        public void setHeadVideos(WeChatGetproductRespProductHeadVideos headVideos) {
            this.headVideos = headVideos;
        }

        public WeChatGetproductRespProductSpuDeliverInfo getSpuDeliverInfo() {
            return spuDeliverInfo;
        }

        public void setSpuDeliverInfo(WeChatGetproductRespProductSpuDeliverInfo spuDeliverInfo) {
            this.spuDeliverInfo = spuDeliverInfo;
        }

        public WeChatGetproductRespProductSupplySource getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(WeChatGetproductRespProductSupplySource supplySource) {
            this.supplySource = supplySource;
        }

        public Integer getSubStatus() {
            return subStatus;
        }

        public void setSubStatus(Integer subStatus) {
            this.subStatus = subStatus;
        }

        public List<String> getVerticalHeadImgs() {
            return verticalHeadImgs;
        }

        public void setVerticalHeadImgs(List<String> verticalHeadImgs) {
            this.verticalHeadImgs = verticalHeadImgs;
        }

        public List<String> getWhiteBgImgs() {
            return whiteBgImgs;
        }

        public void setWhiteBgImgs(List<String> whiteBgImgs) {
            this.whiteBgImgs = whiteBgImgs;
        }

        public WeChatGetproductRespProductChannelInfo getChannelInfo() {
            return channelInfo;
        }

        public void setChannelInfo(WeChatGetproductRespProductChannelInfo channelInfo) {
            this.channelInfo = channelInfo;
        }

        public WeChatGetproductRespProductFaceActivation getFaceActivation() {
            return faceActivation;
        }

        public void setFaceActivation(WeChatGetproductRespProductFaceActivation faceActivation) {
            this.faceActivation = faceActivation;
        }
    }

    class WeChatGetproductRespSaleLimitInfo {
        /**
         * 是否受到管控，商品存在售卖限制时，固定返回1
         */
        @JsonProperty("is_limited")
        private Integer isLimited;
        /**
         * 售卖限制标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 售卖限制描述
         */
        @JsonProperty("sub_title")
        private String subTitle;

        public Integer getIsLimited() {
            return isLimited;
        }

        public void setIsLimited(Integer isLimited) {
            this.isLimited = isLimited;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSubTitle() {
            return subTitle;
        }

        public void setSubTitle(String subTitle) {
            this.subTitle = subTitle;
        }
    }

    class WeChatGetproductRespInfoScoreSubScoreList {
        /**
         * 审核备注
         */
        @JsonProperty("audit_remark")
        private String auditRemark;
        /**
         * 商品信息字段名
         */
        @JsonProperty("busi_data_field_api")
        private String busiDataFieldApi;
        /**
         * 字段描述
         */
        @JsonProperty("field_name")
        private String fieldName;

        public String getAuditRemark() {
            return auditRemark;
        }

        public void setAuditRemark(String auditRemark) {
            this.auditRemark = auditRemark;
        }

        public String getBusiDataFieldApi() {
            return busiDataFieldApi;
        }

        public void setBusiDataFieldApi(String busiDataFieldApi) {
            this.busiDataFieldApi = busiDataFieldApi;
        }

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }
    }

    class WeChatGetproductRespInfoScore {
        /**
         * 商品信息质量总分等级
         */
        @JsonProperty("score_level")
        private Integer scoreLevel;
        /**
         * 商品信息质量子项
         */
        @JsonProperty("sub_score_list")
        private List<WeChatGetproductRespInfoScoreSubScoreList> subScoreList;

        public Integer getScoreLevel() {
            return scoreLevel;
        }

        public void setScoreLevel(Integer scoreLevel) {
            this.scoreLevel = scoreLevel;
        }

        public List<WeChatGetproductRespInfoScoreSubScoreList> getSubScoreList() {
            return subScoreList;
        }

        public void setSubScoreList(List<WeChatGetproductRespInfoScoreSubScoreList> subScoreList) {
            this.subScoreList = subScoreList;
        }
    }

    class WeChatGetproductRespCmpPriceInfoSkuResultList {
        /**
         * skuID
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 是否被检测为高价
         */
        @JsonProperty("is_expensive_warning")
        private Boolean isExpensiveWarning;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public Boolean getIsExpensiveWarning() {
            return isExpensiveWarning;
        }

        public void setIsExpensiveWarning(Boolean isExpensiveWarning) {
            this.isExpensiveWarning = isExpensiveWarning;
        }
    }

    class WeChatGetproductRespCmpPriceInfo {
        /**
         * 检测状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * sku高价预警检测结果
         */
        @JsonProperty("sku_result_list")
        private List<WeChatGetproductRespCmpPriceInfoSkuResultList> skuResultList;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public List<WeChatGetproductRespCmpPriceInfoSkuResultList> getSkuResultList() {
            return skuResultList;
        }

        public void setSkuResultList(List<WeChatGetproductRespCmpPriceInfoSkuResultList> skuResultList) {
            this.skuResultList = skuResultList;
        }
    }

    class WeChatGetproductRespAuditInfo {
        /**
         * 提审携带的策略开关列表
         */
        @JsonProperty("user_strategy_flag_list")
        private String userStrategyFlagList;

        public String getUserStrategyFlagList() {
            return userStrategyFlagList;
        }

        public void setUserStrategyFlagList(String userStrategyFlagList) {
            this.userStrategyFlagList = userStrategyFlagList;
        }
    }

    class WeChatGetproductResp extends WeChatBaseResp {
        /**
         * 商品线上数据，入参data_type==2时不返回该字段；入参data_typ
         * e==3且商品从未上架过，不返回该字段
         */
        @JsonProperty("product")
        private WeChatGetproductRespProduct product;
        /**
         * 商品草稿数据，入参data_type==1时不返回该字段
         */
        @JsonProperty("edit_product")
        private Object editProduct;
        /**
         * 当日售卖上限提醒，当店铺受到售卖管控时返回，没有返回本字段
         * 表示没有无额外限制
         */
        @JsonProperty("sale_limit_info")
        private WeChatGetproductRespSaleLimitInfo saleLimitInfo;
        /**
         * 商品信息质量
         */
        @JsonProperty("info_score")
        private WeChatGetproductRespInfoScore infoScore;
        /**
         * 商品高价预警
         */
        @JsonProperty("cmp_price_info")
        private WeChatGetproductRespCmpPriceInfo cmpPriceInfo;
        /**
         * 审核信息
         */
        @JsonProperty("audit_info")
        private WeChatGetproductRespAuditInfo auditInfo;

        public WeChatGetproductRespProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatGetproductRespProduct product) {
            this.product = product;
        }

        public Object getEditProduct() {
            return editProduct;
        }

        public void setEditProduct(Object editProduct) {
            this.editProduct = editProduct;
        }

        public WeChatGetproductRespSaleLimitInfo getSaleLimitInfo() {
            return saleLimitInfo;
        }

        public void setSaleLimitInfo(WeChatGetproductRespSaleLimitInfo saleLimitInfo) {
            this.saleLimitInfo = saleLimitInfo;
        }

        public WeChatGetproductRespInfoScore getInfoScore() {
            return infoScore;
        }

        public void setInfoScore(WeChatGetproductRespInfoScore infoScore) {
            this.infoScore = infoScore;
        }

        public WeChatGetproductRespCmpPriceInfo getCmpPriceInfo() {
            return cmpPriceInfo;
        }

        public void setCmpPriceInfo(WeChatGetproductRespCmpPriceInfo cmpPriceInfo) {
            this.cmpPriceInfo = cmpPriceInfo;
        }

        public WeChatGetproductRespAuditInfo getAuditInfo() {
            return auditInfo;
        }

        public void setAuditInfo(WeChatGetproductRespAuditInfo auditInfo) {
            this.auditInfo = auditInfo;
        }
    }

    class WeChatGetproductlistReq {
        /**
         * 商品状态，不填默认拉全部商品（不包含从未上架的草稿和回收站
         * 商品）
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
        /**
         * 主品商品 id 。传入后按主品查询其关联的渠道品列表；仅灰度内
         * 商家有效，其他商家传入时被忽略
         * 非必填
         */
        @JsonProperty("master_product_id")
        private String masterProductId;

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

        public String getMasterProductId() {
            return masterProductId;
        }

        public void setMasterProductId(String masterProductId) {
            this.masterProductId = masterProductId;
        }
    }

    class WeChatGetproductlistResp extends WeChatBaseResp {
        /**
         * 商品 id 列表
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 商品总数。按主品查询渠道品时，为该主品下渠道品总数，可能大
         * 于本次实际返回的条数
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

    class WeChatUpdateproductReqDescInfo {
        /**
         * 商品详情图片（最少 1 张，最多 50 张。其中食品饮料和生鲜类
         * 目商品最少 3 张）。不得有重复图片
         */
        @JsonProperty("imgs")
        private List<String> imgs;
        /**
         * 商品详情文本
         * 非必填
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

    class WeChatUpdateproductReqCats {
        /**
         * 类目 ID ，需要先通过获取类目接口拿到可用的 cat_id ；这里的
         * cat_id 顺序与一，二，三级类目严格一致，即数组下标为 0 的
         * 是一级类目，数组下标为 1 的是二级类目，数组下标为 2 的是三
         * 级类目
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatUpdateproductReqCatsV2 {
        /**
         * 类目 ID ，需要先通过获取类目信息接口拿到可用的 cat_id ；这
         * 里的 cat_id 顺序与一，二，三，...， N 级类目严格一致，即数
         * 组下标为 0 的是一级类目，数组下标为 1 的是二级类目，数组下
         * 标 length - 1 的是 N 级类目（即最后一级叶子类目）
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

    class WeChatUpdateproductReqAttrs {
        /**
         * 属性键 key （属性自定义用）
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值 value （属性自定义用） ● 当获取类目信息接口中返回
         * 的 type ：为 select_many ， attr_value 的格式：多个选项用
         * 分号;隔开 示例：某商品的适用人群属性，选择了：青年、中年，
         * 则 attr_value 的值为：青年;中年 ● 当获取类目信息接口中返
         * 回的 type ：为 integer_unit/decimal4_unit attr_value 格式
         * ：数值 单位，用单个空格隔开 示例：某商品的重量属性，要求 i
         * nteger_unit 属性类型，数值部分为 18 ，单位选择为 kg ，则 a
         * ttr_value 的值为： 18 kg ● 当获取类目信息接口中返回的 typ
         * e ：为 integer/decimal4 attr_value 的格式：字符串形式的数
         * 字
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

    class WeChatUpdateproductReqProductQuaInfos {
        /**
         * 商品资质 id ，对应获取类目信息中的字段 product_qua_list[].
         * qua_id
         * 非必填
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 商品资质图片列表（单个商品资质 id 下，最多 10 张）
         * 非必填
         */
        @JsonProperty("qua_url")
        private List<String> quaUrl;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public List<String> getQuaUrl() {
            return quaUrl;
        }

        public void setQuaUrl(List<String> quaUrl) {
            this.quaUrl = quaUrl;
        }
    }

    class WeChatUpdateproductReqExpressInfo {
        /**
         * 运费模板 ID （先通过获取运费模板列表接口拿到），若 deliver
         * _method=1 或 3 ，则不用填写
         * 非必填
         */
        @JsonProperty("template_id")
        private String templateId;
        /**
         * 商品重量，单位克，若当前运费模版计价方式为[按重量]，则必填
         * 非必填
         */
        @JsonProperty("weight")
        private Integer weight;
        /**
         * 是否开启“偏远地区中转集运”
         * 非必填
         */
        @JsonProperty("express_type")
        private Integer expressType;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public Integer getWeight() {
            return weight;
        }

        public void setWeight(Integer weight) {
            this.weight = weight;
        }

        public Integer getExpressType() {
            return expressType;
        }

        public void setExpressType(Integer expressType) {
            this.expressType = expressType;
        }
    }

    class WeChatUpdateproductReqLimitedInfo {
        /**
         * 0=无限购（默认）， 1=按自然日限购， 2=按自然周限购， 3=按
         * 自然月限购， 4=按自然年限购
         * 非必填
         */
        @JsonProperty("period_type")
        private Integer periodType;
        /**
         * 限购数量
         * 非必填
         */
        @JsonProperty("limited_buy_num")
        private Integer limitedBuyNum;

        public Integer getPeriodType() {
            return periodType;
        }

        public void setPeriodType(Integer periodType) {
            this.periodType = periodType;
        }

        public Integer getLimitedBuyNum() {
            return limitedBuyNum;
        }

        public void setLimitedBuyNum(Integer limitedBuyNum) {
            this.limitedBuyNum = limitedBuyNum;
        }
    }

    class WeChatUpdateproductReqExtraService {
        /**
         * 是否支持七天无理由退货， 0-不支持七天无理由， 1-支持七天无
         * 理由， 2-支持七天无理由(定制商品除外)， 3-支持七天无理由(
         * 使用后不支持)。管理规则请参见七天无理由退货管理规则。类目
         * 是否必须支持七天无理由退货，可参考文档获取类目信息中的字段
         * attr.seven_day_return
         */
        @JsonProperty("seven_day_return")
        private Integer sevenDayReturn;
        /**
         * 是否支持运费险， 0-不支持运费险， 1-支持运费险。需要商户先
         * 开通运费险服务，才可打开商品运费险。规则详情请参见视频号小
         * 店「运费险」管理规则
         */
        @JsonProperty("freight_insurance")
        private Integer freightInsurance;
        /**
         * 是否支持坏损包退， 0-不支持坏损包退， 1-支持坏损包退。
         * 非必填
         */
        @JsonProperty("damage_guarantee")
        private Integer damageGuarantee;
        /**
         * 是否支持假一赔三， 0-不支持假一赔三， 1-支持假一赔三。
         * 非必填
         */
        @JsonProperty("fake_one_pay_three")
        private Integer fakeOnePayThree;
        /**
         * 是否支持换货。0=关闭支持换货，1=打开支持换货
         * 非必填
         */
        @JsonProperty("exchange_support")
        private Integer exchangeSupport;
        /**
         * 是否支持上门安装。0=不支持，1=商家上门安装
         * 非必填
         */
        @JsonProperty("onsite_installation")
        private Integer onsiteInstallation;

        public Integer getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Integer sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public Integer getFreightInsurance() {
            return freightInsurance;
        }

        public void setFreightInsurance(Integer freightInsurance) {
            this.freightInsurance = freightInsurance;
        }

        public Integer getDamageGuarantee() {
            return damageGuarantee;
        }

        public void setDamageGuarantee(Integer damageGuarantee) {
            this.damageGuarantee = damageGuarantee;
        }

        public Integer getFakeOnePayThree() {
            return fakeOnePayThree;
        }

        public void setFakeOnePayThree(Integer fakeOnePayThree) {
            this.fakeOnePayThree = fakeOnePayThree;
        }

        public Integer getExchangeSupport() {
            return exchangeSupport;
        }

        public void setExchangeSupport(Integer exchangeSupport) {
            this.exchangeSupport = exchangeSupport;
        }

        public Integer getOnsiteInstallation() {
            return onsiteInstallation;
        }

        public void setOnsiteInstallation(Integer onsiteInstallation) {
            this.onsiteInstallation = onsiteInstallation;
        }
    }

    class WeChatUpdateproductReqSkusSkuAttrs {
        /**
         * 属性键 key ，最终展示为商详页 sku 规格的名称，如“尺码”、
         * “颜色”，最多 40 字符
         */
        @JsonProperty("attr_key")
        private String attrKey;
        /**
         * 属性值 value （属性自定义用） ● 当获取类目信息接口中返回
         * 的 type ：为 select_many ， attr_value 的格式：多个选项用
         * 分号;隔开 示例：某商品的适用人群属性，选择了：青年、中年，
         * 则 attr_value 的值为：青年;中年 ● 当获取类目信息接口中返
         * 回的 type ：为 integer_unit/decimal4_unit attr_value 格式
         * ：数值 单位，用单个空格隔开 示例：某商品的重量属性，要求 i
         * nteger_unit 属性类型，数值部分为 18 ，单位选择为 kg ，则 a
         * ttr_value 的值为： 18 kg ● 当获取类目信息接口中返回的 typ
         * e ：为 integer/decimal4 attr_value 的格式：字符串形式的数
         * 字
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

    class WeChatUpdateproductReqSkus {
        /**
         * 若填了已存在 sku_id ，则进行更新 sku 操作，否则新增 sku
         * 非必填
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商家自定义 sku_id ，小店后台不作任何唯一性约束，开发者自行
         * 保证，一旦添加成功后该字段无法修改，最多 128 字符
         * 非必填
         */
        @JsonProperty("out_sku_id")
        private String outSkuId;
        /**
         * sku 小图
         * 非必填
         */
        @JsonProperty("thumb_img")
        private String thumbImg;
        /**
         * 售卖价格，以分为单位，不超过 1000000000 （ 1000 万元）
         * 非必填
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * 库存
         */
        @JsonProperty("stock_num")
        private Integer stockNum;
        /**
         * sku 编码（商家自定义编码），最多 100 字符
         * 非必填
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 商品条形码/69 码
         * 非必填
         */
        @JsonProperty("bar_code")
        private String barCode;
        /**
         * 规格
         * 非必填
         */
        @JsonProperty("sku_attrs")
        private List<WeChatUpdateproductReqSkusSkuAttrs> skuAttrs;
        /**
         * sku 上下架状态。0=默认值，5=上架，11=下架
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * sku 预售信息
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getOutSkuId() {
            return outSkuId;
        }

        public void setOutSkuId(String outSkuId) {
            this.outSkuId = outSkuId;
        }

        public String getThumbImg() {
            return thumbImg;
        }

        public void setThumbImg(String thumbImg) {
            this.thumbImg = thumbImg;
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

        public String getBarCode() {
            return barCode;
        }

        public void setBarCode(String barCode) {
            this.barCode = barCode;
        }

        public List<WeChatUpdateproductReqSkusSkuAttrs> getSkuAttrs() {
            return skuAttrs;
        }

        public void setSkuAttrs(List<WeChatUpdateproductReqSkusSkuAttrs> skuAttrs) {
            this.skuAttrs = skuAttrs;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }
    }

    class WeChatUpdateproductReqAfterSaleInfo {
        /**
         * 售后/退货地址 id ，使用地址管理相关接口进行添加或获取
         * 非必填
         */
        @JsonProperty("after_sale_address_id")
        private Integer afterSaleAddressId;

        public Integer getAfterSaleAddressId() {
            return afterSaleAddressId;
        }

        public void setAfterSaleAddressId(Integer afterSaleAddressId) {
            this.afterSaleAddressId = afterSaleAddressId;
        }
    }

    class WeChatUpdateproductReqSizeChartSpecificationListValueList {
        /**
         * 尺码值，需与商品属性中的尺码规格保持一致
         */
        @JsonProperty("key")
        private String key;
        /**
         * 尺码属性值；属性值为单值时填写；不能超过 5 个字符
         * 非必填
         */
        @JsonProperty("value")
        private String value;
        /**
         * 尺码属性值的左边界，需小于右边界；属性值为区间时填写；不能
         * 超过 5 个字符
         * 非必填
         */
        @JsonProperty("left")
        private String left;
        /**
         * 尺码属性值的右边界，需大于左边界；属性值为区间时填写；不能
         * 超过 5 个字符
         * 非必填
         */
        @JsonProperty("right")
        private String right;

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

        public String getLeft() {
            return left;
        }

        public void setLeft(String left) {
            this.left = left;
        }

        public String getRight() {
            return right;
        }

        public void setRight(String right) {
            this.right = right;
        }
    }

    class WeChatUpdateproductReqSizeChartSpecificationList {
        /**
         * 尺码属性名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 尺码属性值的单位
         */
        @JsonProperty("unit")
        private String unit;
        /**
         * 尺码属性值是否为区间
         */
        @JsonProperty("is_range")
        private Boolean isRange;
        /**
         * 尺码值与尺码属性值的映射列表
         */
        @JsonProperty("value_list")
        private List<WeChatUpdateproductReqSizeChartSpecificationListValueList> valueList;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public Boolean getIsRange() {
            return isRange;
        }

        public void setIsRange(Boolean isRange) {
            this.isRange = isRange;
        }

        public List<WeChatUpdateproductReqSizeChartSpecificationListValueList> getValueList() {
            return valueList;
        }

        public void setValueList(List<WeChatUpdateproductReqSizeChartSpecificationListValueList> valueList) {
            this.valueList = valueList;
        }
    }

    class WeChatUpdateproductReqSizeChart {
        /**
         * 是否启用尺码表
         * 非必填
         */
        @JsonProperty("enable")
        private Boolean enable;
        /**
         * 尺码表，启用尺码表时必填
         * 非必填
         */
        @JsonProperty("specification_list")
        private List<WeChatUpdateproductReqSizeChartSpecificationList> specificationList;

        public Boolean getEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        public List<WeChatUpdateproductReqSizeChartSpecificationList> getSpecificationList() {
            return specificationList;
        }

        public void setSpecificationList(List<WeChatUpdateproductReqSizeChartSpecificationList> specificationList) {
            this.specificationList = specificationList;
        }
    }

    class WeChatUpdateproductReqTimingOnsaleInfo {
        /**
         * 状态枚举。0=没有待开售，1=待开售
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 开售时间，秒级时间戳， 0 为未配置时间
         * 非必填
         */
        @JsonProperty("onsale_time")
        private String onsaleTime;
        /**
         * 是否隐藏价格。0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("is_hide_price")
        private Integer isHidePrice;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getOnsaleTime() {
            return onsaleTime;
        }

        public void setOnsaleTime(String onsaleTime) {
            this.onsaleTime = onsaleTime;
        }

        public Integer getIsHidePrice() {
            return isHidePrice;
        }

        public void setIsHidePrice(Integer isHidePrice) {
            this.isHidePrice = isHidePrice;
        }
    }

    class WeChatUpdateproductReqHeadVideos {
        /**
         * 视频链接 url ，请先通过上传接口上传视频获取 url 。如果需要
         * 删除视频，请显式传入一个空的 video_url 字符串。
         * 非必填
         */
        @JsonProperty("video_url")
        private String videoUrl;

        public String getVideoUrl() {
            return videoUrl;
        }

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }
    }

    class WeChatUpdateproductReqSpuDeliverInfo {
        /**
         * sku 预售配置
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;
        /**
         * 是否生效。0=不生效，1=生效
         * 非必填
         */
        @JsonProperty("is_spu_range")
        private Integer isSpuRange;

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getIsSpuRange() {
            return isSpuRange;
        }

        public void setIsSpuRange(Integer isSpuRange) {
            this.isSpuRange = isSpuRange;
        }
    }

    class WeChatUpdateproductReqSupplySource {
        /**
         * 供货来源， 0=小店自营商品，2=第三方商品
         * 非必填
         */
        @JsonProperty("supply_source")
        private Integer supplySource;
        /**
         * 第三方货源 id ，仅 supply_source==2 时有效，通过新增第三方
         * 货源信息添加
         * 非必填
         */
        @JsonProperty("third_party_source_id")
        private Integer thirdPartySourceId;

        public Integer getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(Integer supplySource) {
            this.supplySource = supplySource;
        }

        public Integer getThirdPartySourceId() {
            return thirdPartySourceId;
        }

        public void setThirdPartySourceId(Integer thirdPartySourceId) {
            this.thirdPartySourceId = thirdPartySourceId;
        }
    }

    class WeChatUpdateproductReqChannelInfo {
        /**
         * 商品渠道角色：0-普通商品，1-主品，2-渠道品。传 0 按普通商
         * 品处理
         * 非必填
         */
        @JsonProperty("channel_role")
        private Integer channelRole;
        /**
         * 主品商品 id ，仅 channel_role=2 时必填，且主品须为本店铺在
         * 架商品
         * 非必填
         */
        @JsonProperty("master_product_id")
        private String masterProductId;

        public Integer getChannelRole() {
            return channelRole;
        }

        public void setChannelRole(Integer channelRole) {
            this.channelRole = channelRole;
        }

        public String getMasterProductId() {
            return masterProductId;
        }

        public void setMasterProductId(String masterProductId) {
            this.masterProductId = masterProductId;
        }
    }

    class WeChatUpdateproductReqFaceActivation {
        /**
         * 是否开启当面激活：0-关闭，1-开启
         * 非必填
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 当面激活信息采集标准：0-未配置，1-外包装采集SN码、开机后采
         * 集SN码，2-外包装采集SN码、开机后采集IMEI码，3-外包装采集SN
         * 码、设备/机身SN码（不开机）。is_open=1 时必传且须为 1/2/3
         * ；is_open=0 时该字段会被清空
         * 非必填
         */
        @JsonProperty("collect_standard_id")
        private Integer collectStandardId;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public Integer getCollectStandardId() {
            return collectStandardId;
        }

        public void setCollectStandardId(Integer collectStandardId) {
            this.collectStandardId = collectStandardId;
        }
    }

    class WeChatUpdateproductReq {
        /**
         * 小店内部商品 ID
         * 非必填
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 标题，应至少含 1 个有效字符数（中文文字/英文字母/数字，都
         * 各算 1 个有效字符数，且不得仅为数字或英文，不得含非法字符
         * ，允许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）-_—
         * —=+[]\【】、{} \|｜;'；’:"： ‘“”,./，。、<>?《》？\\u
         * 00A0\\u0020\\u3000，最多 60 字符。 合规商品标题举例： 1.糖
         * 醋排骨【预订价 10 元】； 2.CheddarCheese 切达干酪； 3.百岁
         * 山天然矿泉水 1L*15 瓶。 不合规商品标题举例： 1.正宗五指毛
         * 桃根√； 2.Classic Whole Wheat ； 3.便携式折叠扇第Ⅲ代； 4
         * .iPhone 13 ； 5.Mac999 ； 6.[五元]扇子
         */
        @JsonProperty("title")
        private String title;
        /**
         * 副标题，最多 18 字符。该字段已废弃
         * 非必填
         */
        @JsonProperty("sub_title")
        private String subTitle;
        /**
         * 商品短标题，最多 20 字符，用在礼物单等场景的对外展示上，如
         * 果没有填写该字段，默认展示商品标题 title 字段的内容。
         * 非必填
         */
        @JsonProperty("short_title")
        private String shortTitle;
        /**
         * 主图，多张，列表，最少 3 张（食品饮料和生鲜类目商品最少 4
         * 张），最多 9 张。不得有重复图片。无形状尺寸要求，最终在商
         * 详页会显示为正方形
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 发货方式： 0-快递发货，1-无需快递，手机号发货，3-无需快递
         * ，可选发货账号类型，默认为 0 ，若为无需快递，则无需填写运
         * 费模版 id
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;
        /**
         * 发货账号： 1-微信 openid ，2-QQ 号，3-手机号，4-邮箱。可多
         * 选，只有 deliver_method=3 时，本参数有意义。且当发货账号为
         * 微信、 QQ 和邮箱时，需要更新订单接口读取详情字段，详情参考
         * 订单接口的说明。
         */
        @JsonProperty("deliver_acct_type")
        private String deliverAcctType;
        /**
         * 商品详情
         * 非必填
         */
        @JsonProperty("desc_info")
        private WeChatUpdateproductReqDescInfo descInfo;
        /**
         * 商品类目，大小恒等于 3 （一二三级类目），商品上架后不可修
         * 改一级类目
         */
        @JsonProperty("cats")
        private List<WeChatUpdateproductReqCats> cats;
        /**
         * 商品类目，新类目树结构，商品上架后不可修改一级类目
         */
        @JsonProperty("cats_v2")
        private List<WeChatUpdateproductReqCatsV2> catsV2;
        /**
         * 商品参数，部分类目有必填的参数，具体参考获取类目信息中的字
         * 段 attr.product_attr_list[].is_required
         * 非必填
         */
        @JsonProperty("attrs")
        private List<WeChatUpdateproductReqAttrs> attrs;
        /**
         * 商家编码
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
         * 已废弃，该字段被 product_qua_infos 代替
         * 非必填
         */
        @JsonProperty("qualifications")
        private List<String> qualifications;
        /**
         * 商品资质列表，取代 qualifications 字段。注意：不同类目下必
         * 填的资质要求不同，具体参考文档获取类目信息中的字段 product
         * _qua_list[]
         * 非必填
         */
        @JsonProperty("product_qua_infos")
        private List<WeChatUpdateproductReqProductQuaInfos> productQuaInfos;
        /**
         * 运费信息
         * 非必填
         */
        @JsonProperty("express_info")
        private WeChatUpdateproductReqExpressInfo expressInfo;
        /**
         * 售后说明
         * 非必填
         */
        @JsonProperty("aftersale_desc")
        private String aftersaleDesc;
        /**
         * 限购信息
         * 非必填
         */
        @JsonProperty("limited_info")
        private WeChatUpdateproductReqLimitedInfo limitedInfo;
        /**
         * 额外服务
         */
        @JsonProperty("extra_service")
        private WeChatUpdateproductReqExtraService extraService;
        /**
         * 商品 SKU ，长度最少为 1 ，最大为 500
         */
        @JsonProperty("skus")
        private List<WeChatUpdateproductReqSkus> skus;
        /**
         * 添加完成后是否立即上架。 1=是，0=否；默认 0
         * 非必填
         */
        @JsonProperty("listing")
        private Integer listing;
        /**
         * 售后/退货地址
         * 非必填
         */
        @JsonProperty("after_sale_info")
        private WeChatUpdateproductReqAfterSaleInfo afterSaleInfo;
        /**
         * 尺码表
         * 非必填
         */
        @JsonProperty("size_chart")
        private WeChatUpdateproductReqSizeChart sizeChart;
        /**
         * 是否在店铺首页隐藏。 0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("hide_in_window")
        private Integer hideInWindow;
        /**
         * 商品待开售信息
         * 非必填
         */
        @JsonProperty("timing_onsale_info")
        private WeChatUpdateproductReqTimingOnsaleInfo timingOnsaleInfo;
        /**
         * 发布模式。 0=普通模式，1=极简模式
         * 非必填
         */
        @JsonProperty("release_mode")
        private Integer releaseMode;
        /**
         * 商品头图视频，最多上传 1 个。不传递该字段时不会删除商品原
         * 有视频，如果需要删除视频，请显式传入一个空的 video_url 字
         * 符串。
         * 非必填
         */
        @JsonProperty("head_videos")
        private WeChatUpdateproductReqHeadVideos headVideos;
        /**
         * spu 维度配置全部 sku 预售规则
         * 非必填
         */
        @JsonProperty("spu_deliver_info")
        private WeChatUpdateproductReqSpuDeliverInfo spuDeliverInfo;
        /**
         * 供货货品（商品来源）信息
         * 非必填
         */
        @JsonProperty("supply_source")
        private WeChatUpdateproductReqSupplySource supplySource;
        /**
         * 3:4主图，最多1张，尺寸比例要求3:4
         * 非必填
         */
        @JsonProperty("vertical_head_imgs")
        private List<String> verticalHeadImgs;
        /**
         * 纯色底图，最多1张，尺寸比例要求1:1
         * 非必填
         */
        @JsonProperty("white_bg_imgs")
        private List<String> whiteBgImgs;
        /**
         * 商品渠道角色信息，仅灰度内商家传入有效，其他商家传入时该字
         * 段被忽略
         * 非必填
         */
        @JsonProperty("channel_info")
        private WeChatUpdateproductReqChannelInfo channelInfo;
        /**
         * 当面激活服务设置。仅已开通当面激活服务的店铺可开启，赠品商
         * 品不支持开启，不满足条件返回 10020051
         * 非必填
         */
        @JsonProperty("face_activation")
        private WeChatUpdateproductReqFaceActivation faceActivation;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSubTitle() {
            return subTitle;
        }

        public void setSubTitle(String subTitle) {
            this.subTitle = subTitle;
        }

        public String getShortTitle() {
            return shortTitle;
        }

        public void setShortTitle(String shortTitle) {
            this.shortTitle = shortTitle;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public Integer getDeliverMethod() {
            return deliverMethod;
        }

        public void setDeliverMethod(Integer deliverMethod) {
            this.deliverMethod = deliverMethod;
        }

        public String getDeliverAcctType() {
            return deliverAcctType;
        }

        public void setDeliverAcctType(String deliverAcctType) {
            this.deliverAcctType = deliverAcctType;
        }

        public WeChatUpdateproductReqDescInfo getDescInfo() {
            return descInfo;
        }

        public void setDescInfo(WeChatUpdateproductReqDescInfo descInfo) {
            this.descInfo = descInfo;
        }

        public List<WeChatUpdateproductReqCats> getCats() {
            return cats;
        }

        public void setCats(List<WeChatUpdateproductReqCats> cats) {
            this.cats = cats;
        }

        public List<WeChatUpdateproductReqCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatUpdateproductReqCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public List<WeChatUpdateproductReqAttrs> getAttrs() {
            return attrs;
        }

        public void setAttrs(List<WeChatUpdateproductReqAttrs> attrs) {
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

        public List<String> getQualifications() {
            return qualifications;
        }

        public void setQualifications(List<String> qualifications) {
            this.qualifications = qualifications;
        }

        public List<WeChatUpdateproductReqProductQuaInfos> getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(List<WeChatUpdateproductReqProductQuaInfos> productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }

        public WeChatUpdateproductReqExpressInfo getExpressInfo() {
            return expressInfo;
        }

        public void setExpressInfo(WeChatUpdateproductReqExpressInfo expressInfo) {
            this.expressInfo = expressInfo;
        }

        public String getAftersaleDesc() {
            return aftersaleDesc;
        }

        public void setAftersaleDesc(String aftersaleDesc) {
            this.aftersaleDesc = aftersaleDesc;
        }

        public WeChatUpdateproductReqLimitedInfo getLimitedInfo() {
            return limitedInfo;
        }

        public void setLimitedInfo(WeChatUpdateproductReqLimitedInfo limitedInfo) {
            this.limitedInfo = limitedInfo;
        }

        public WeChatUpdateproductReqExtraService getExtraService() {
            return extraService;
        }

        public void setExtraService(WeChatUpdateproductReqExtraService extraService) {
            this.extraService = extraService;
        }

        public List<WeChatUpdateproductReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatUpdateproductReqSkus> skus) {
            this.skus = skus;
        }

        public Integer getListing() {
            return listing;
        }

        public void setListing(Integer listing) {
            this.listing = listing;
        }

        public WeChatUpdateproductReqAfterSaleInfo getAfterSaleInfo() {
            return afterSaleInfo;
        }

        public void setAfterSaleInfo(WeChatUpdateproductReqAfterSaleInfo afterSaleInfo) {
            this.afterSaleInfo = afterSaleInfo;
        }

        public WeChatUpdateproductReqSizeChart getSizeChart() {
            return sizeChart;
        }

        public void setSizeChart(WeChatUpdateproductReqSizeChart sizeChart) {
            this.sizeChart = sizeChart;
        }

        public Integer getHideInWindow() {
            return hideInWindow;
        }

        public void setHideInWindow(Integer hideInWindow) {
            this.hideInWindow = hideInWindow;
        }

        public WeChatUpdateproductReqTimingOnsaleInfo getTimingOnsaleInfo() {
            return timingOnsaleInfo;
        }

        public void setTimingOnsaleInfo(WeChatUpdateproductReqTimingOnsaleInfo timingOnsaleInfo) {
            this.timingOnsaleInfo = timingOnsaleInfo;
        }

        public Integer getReleaseMode() {
            return releaseMode;
        }

        public void setReleaseMode(Integer releaseMode) {
            this.releaseMode = releaseMode;
        }

        public WeChatUpdateproductReqHeadVideos getHeadVideos() {
            return headVideos;
        }

        public void setHeadVideos(WeChatUpdateproductReqHeadVideos headVideos) {
            this.headVideos = headVideos;
        }

        public WeChatUpdateproductReqSpuDeliverInfo getSpuDeliverInfo() {
            return spuDeliverInfo;
        }

        public void setSpuDeliverInfo(WeChatUpdateproductReqSpuDeliverInfo spuDeliverInfo) {
            this.spuDeliverInfo = spuDeliverInfo;
        }

        public WeChatUpdateproductReqSupplySource getSupplySource() {
            return supplySource;
        }

        public void setSupplySource(WeChatUpdateproductReqSupplySource supplySource) {
            this.supplySource = supplySource;
        }

        public List<String> getVerticalHeadImgs() {
            return verticalHeadImgs;
        }

        public void setVerticalHeadImgs(List<String> verticalHeadImgs) {
            this.verticalHeadImgs = verticalHeadImgs;
        }

        public List<String> getWhiteBgImgs() {
            return whiteBgImgs;
        }

        public void setWhiteBgImgs(List<String> whiteBgImgs) {
            this.whiteBgImgs = whiteBgImgs;
        }

        public WeChatUpdateproductReqChannelInfo getChannelInfo() {
            return channelInfo;
        }

        public void setChannelInfo(WeChatUpdateproductReqChannelInfo channelInfo) {
            this.channelInfo = channelInfo;
        }

        public WeChatUpdateproductReqFaceActivation getFaceActivation() {
            return faceActivation;
        }

        public void setFaceActivation(WeChatUpdateproductReqFaceActivation faceActivation) {
            this.faceActivation = faceActivation;
        }
    }

    class WeChatUpdateproductRespData {
        /**
         * 小店内部商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 更新时间，格式为 YYYY-MM-DD hh:mm:ss
         */
        @JsonProperty("update_time")
        private String updateTime;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatUpdateproductResp extends WeChatBaseResp {
        /**
         * 商品信息
         */
        @JsonProperty("data")
        private WeChatUpdateproductRespData data;

        public WeChatUpdateproductRespData getData() {
            return data;
        }

        public void setData(WeChatUpdateproductRespData data) {
            this.data = data;
        }
    }

    class WeChatUpdateproductauditfreeReqSkusStockInfo {
        /**
         * 修改类型。 1=增加，2=减少，3=设置。 建议使用 1 或 2 ，不建
         * 议使用 3 ，因为使用 3 在高并发场景可能会出现预期外表现
         * 非必填
         */
        @JsonProperty("diff_type")
        private Integer diffType;
        /**
         * 增加、减少或者设置的库存值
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

    class WeChatUpdateproductauditfreeReqSkusSkuDeliverInfo {
        /**
         * sku 库存情况。 0=现货（默认）， 1=全款预售。部分类目支持全
         * 款预售，具体参考文档获取类目信息中的字段 attr.pre_sale
         * 非必填
         */
        @JsonProperty("stock_type")
        private Integer stockType;
        /**
         * sku 发货节点，该字段仅对 stock_type=1 有效。 0=付款后 n 天
         * 发货， 1=预售结束后 n 天发货
         * 非必填
         */
        @JsonProperty("full_payment_presale_delivery_type")
        private Integer fullPaymentPresaleDeliveryType;
        /**
         * sku 预售周期开始时间，秒级时间戳，该字段仅对 delivery_type
         * =1 有效。
         * 非必填
         */
        @JsonProperty("presale_begin_time")
        private Integer presaleBeginTime;
        /**
         * sku 预售周期结束时间，秒级时间戳，该字段仅对 delivery_type
         * =1 有效。限制：预售结束时间距离现在<=30 天，即 presale_end
         * _time - now <= 2592000 。预售时间区间<=15 天，即 presale_e
         * nd_time - presale_begin_time <= 1296000
         * 非必填
         */
        @JsonProperty("presale_end_time")
        private Integer presaleEndTime;
        /**
         * sku 发货时效，即付款后/预售结束后{full_payment_presale_del
         * ivery_time}天内发货，该字段仅对 stock_type=1 时有效。当发
         * 货节点选择"0=付款后 n 天发货"时，范围是[4, 15]的整数；当发
         * 货节点选择"1=预售结束后 n 天发货"时，范围是[1, 3]的整数
         * 非必填
         */
        @JsonProperty("full_payment_presale_delivery_time")
        private Integer fullPaymentPresaleDeliveryTime;
        /**
         * 是否在预售结束后自动转为现货，该字段仅对 delivery_type=1
         * 有效。 0=否，1=是
         * 非必填
         */
        @JsonProperty("spot_after_presale_end")
        private Integer spotAfterPresaleEnd;

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }

        public Integer getFullPaymentPresaleDeliveryType() {
            return fullPaymentPresaleDeliveryType;
        }

        public void setFullPaymentPresaleDeliveryType(Integer fullPaymentPresaleDeliveryType) {
            this.fullPaymentPresaleDeliveryType = fullPaymentPresaleDeliveryType;
        }

        public Integer getPresaleBeginTime() {
            return presaleBeginTime;
        }

        public void setPresaleBeginTime(Integer presaleBeginTime) {
            this.presaleBeginTime = presaleBeginTime;
        }

        public Integer getPresaleEndTime() {
            return presaleEndTime;
        }

        public void setPresaleEndTime(Integer presaleEndTime) {
            this.presaleEndTime = presaleEndTime;
        }

        public Integer getFullPaymentPresaleDeliveryTime() {
            return fullPaymentPresaleDeliveryTime;
        }

        public void setFullPaymentPresaleDeliveryTime(Integer fullPaymentPresaleDeliveryTime) {
            this.fullPaymentPresaleDeliveryTime = fullPaymentPresaleDeliveryTime;
        }

        public Integer getSpotAfterPresaleEnd() {
            return spotAfterPresaleEnd;
        }

        public void setSpotAfterPresaleEnd(Integer spotAfterPresaleEnd) {
            this.spotAfterPresaleEnd = spotAfterPresaleEnd;
        }
    }

    class WeChatUpdateproductauditfreeReqSkus {
        /**
         * 更新时必填 sku_id
         */
        @JsonProperty("sku_id")
        private Integer skuId;
        /**
         * 商品 sku 编码
         * 非必填
         */
        @JsonProperty("sku_code")
        private String skuCode;
        /**
         * 库存信息，供货商铺货商品（supply_source == 1）不支持修改库
         * 存
         * 非必填
         */
        @JsonProperty("stock_info")
        private WeChatUpdateproductauditfreeReqSkusStockInfo stockInfo;
        /**
         * 售卖价格，以分为单位，不超过 1000000000 （ 1000 万元）
         * 非必填
         */
        @JsonProperty("sale_price")
        private Integer salePrice;
        /**
         * sku_deliver_info
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private WeChatUpdateproductauditfreeReqSkusSkuDeliverInfo skuDeliverInfo;
        /**
         * 是否要删除当前 sku
         * 非必填
         */
        @JsonProperty("is_delete")
        private Integer isDelete;
        /**
         * 更新 sku 状态。0=默认值，5=上架，11=下架
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getSkuId() {
            return skuId;
        }

        public void setSkuId(Integer skuId) {
            this.skuId = skuId;
        }

        public String getSkuCode() {
            return skuCode;
        }

        public void setSkuCode(String skuCode) {
            this.skuCode = skuCode;
        }

        public WeChatUpdateproductauditfreeReqSkusStockInfo getStockInfo() {
            return stockInfo;
        }

        public void setStockInfo(WeChatUpdateproductauditfreeReqSkusStockInfo stockInfo) {
            this.stockInfo = stockInfo;
        }

        public Integer getSalePrice() {
            return salePrice;
        }

        public void setSalePrice(Integer salePrice) {
            this.salePrice = salePrice;
        }

        public WeChatUpdateproductauditfreeReqSkusSkuDeliverInfo getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(WeChatUpdateproductauditfreeReqSkusSkuDeliverInfo skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getIsDelete() {
            return isDelete;
        }

        public void setIsDelete(Integer isDelete) {
            this.isDelete = isDelete;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatUpdateproductauditfreeReqLimitedInfo {
        /**
         * 限购周期类型， 0=无限购（默认）， 1=按自然日限购， 2=按自
         * 然周限购， 3=按自然月限购， 4=按自然年限购
         * 非必填
         */
        @JsonProperty("period_type")
        private Integer periodType;
        /**
         * 限购数量
         * 非必填
         */
        @JsonProperty("limited_buy_num")
        private Integer limitedBuyNum;

        public Integer getPeriodType() {
            return periodType;
        }

        public void setPeriodType(Integer periodType) {
            this.periodType = periodType;
        }

        public Integer getLimitedBuyNum() {
            return limitedBuyNum;
        }

        public void setLimitedBuyNum(Integer limitedBuyNum) {
            this.limitedBuyNum = limitedBuyNum;
        }
    }

    class WeChatUpdateproductauditfreeReqExpressInfo {
        /**
         * 运费模板 ID （先通过获取运费模板列表接口拿到），若 deliver
         * _method=1 ，则不用填写
         * 非必填
         */
        @JsonProperty("template_id")
        private Integer templateId;
        /**
         * 商品重量，单位克，若当前运费模版计价方式为[按重量]，则必填
         * 非必填
         */
        @JsonProperty("weight")
        private Integer weight;
        /**
         * 是否开启“偏远地区中转集运”
         * 非必填
         */
        @JsonProperty("express_type")
        private Integer expressType;

        public Integer getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Integer templateId) {
            this.templateId = templateId;
        }

        public Integer getWeight() {
            return weight;
        }

        public void setWeight(Integer weight) {
            this.weight = weight;
        }

        public Integer getExpressType() {
            return expressType;
        }

        public void setExpressType(Integer expressType) {
            this.expressType = expressType;
        }
    }

    class WeChatUpdateproductauditfreeReqExtraService {
        /**
         * 是否支持七天无理由退货， 0=不支持七天无理由， 1=支持七天无
         * 理由， 2=支持七天无理由(定制商品除外)， 3=支持七天无理由(
         * 使用后不支持)。管理规则请参见七天无理由退货管理规则。类目
         * 是否必须支持七天无理由退货，可参考文档获取类目信息中的字段
         * attr.seven_day_return
         * 非必填
         */
        @JsonProperty("seven_day_return")
        private Integer sevenDayReturn;
        /**
         * 是否支持运费险， 0=不支持运费险， 1=支持运费险。需要商户开
         * 通运费险服务，非必须开通运费险类目的商品依据该字段进行设置
         * ，必须开通运费险类目中的商品将默认开启运费险保障，不依据该
         * 字段。规则详情请参见 微信小店「运费险」管理规则
         * 非必填
         */
        @JsonProperty("freight_insurance")
        private Integer freightInsurance;
        /**
         * 是否支持坏损包退， 0=不支持坏损包退， 1=支持坏损包退。
         * 非必填
         */
        @JsonProperty("damage_guarantee")
        private Integer damageGuarantee;
        /**
         * 是否支持假一赔三， 0=不支持假一赔三， 1=支持假一赔三。
         * 非必填
         */
        @JsonProperty("fake_one_pay_three")
        private Integer fakeOnePayThree;
        /**
         * 是否支持换货， 0=支持换货关， 1=支持换货开。。0=关闭支持换
         * 货，1=打开支持换货
         * 非必填
         */
        @JsonProperty("exchange_support")
        private Integer exchangeSupport;
        /**
         * 是否支持上门安装，0=不支持，1=商家上门安装。
         * 非必填
         */
        @JsonProperty("onsite_installation")
        private Integer onsiteInstallation;

        public Integer getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Integer sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public Integer getFreightInsurance() {
            return freightInsurance;
        }

        public void setFreightInsurance(Integer freightInsurance) {
            this.freightInsurance = freightInsurance;
        }

        public Integer getDamageGuarantee() {
            return damageGuarantee;
        }

        public void setDamageGuarantee(Integer damageGuarantee) {
            this.damageGuarantee = damageGuarantee;
        }

        public Integer getFakeOnePayThree() {
            return fakeOnePayThree;
        }

        public void setFakeOnePayThree(Integer fakeOnePayThree) {
            this.fakeOnePayThree = fakeOnePayThree;
        }

        public Integer getExchangeSupport() {
            return exchangeSupport;
        }

        public void setExchangeSupport(Integer exchangeSupport) {
            this.exchangeSupport = exchangeSupport;
        }

        public Integer getOnsiteInstallation() {
            return onsiteInstallation;
        }

        public void setOnsiteInstallation(Integer onsiteInstallation) {
            this.onsiteInstallation = onsiteInstallation;
        }
    }

    class WeChatUpdateproductauditfreeReqTimingOnsaleInfo {
        /**
         * 状态枚举。0=没有待开售，1=待开售
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 开售时间，秒级时间戳， 0 为未配置时间
         * 非必填
         */
        @JsonProperty("onsale_time")
        private String onsaleTime;
        /**
         * 是否隐藏价格。0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("is_hide_price")
        private Integer isHidePrice;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getOnsaleTime() {
            return onsaleTime;
        }

        public void setOnsaleTime(String onsaleTime) {
            this.onsaleTime = onsaleTime;
        }

        public Integer getIsHidePrice() {
            return isHidePrice;
        }

        public void setIsHidePrice(Integer isHidePrice) {
            this.isHidePrice = isHidePrice;
        }
    }

    class WeChatUpdateproductauditfreeReqSpuDeliverInfo {
        /**
         * sku 的预售配置
         * 非必填
         */
        @JsonProperty("sku_deliver_info")
        private Object skuDeliverInfo;
        /**
         * 是否生效。0=不生效，1=生效
         * 非必填
         */
        @JsonProperty("is_spu_range")
        private Integer isSpuRange;

        public Object getSkuDeliverInfo() {
            return skuDeliverInfo;
        }

        public void setSkuDeliverInfo(Object skuDeliverInfo) {
            this.skuDeliverInfo = skuDeliverInfo;
        }

        public Integer getIsSpuRange() {
            return isSpuRange;
        }

        public void setIsSpuRange(Integer isSpuRange) {
            this.isSpuRange = isSpuRange;
        }
    }

    class WeChatUpdateproductauditfreeReqAfterSaleInfo {
        /**
         * 售后/退货地址 id ，使用地址管理相关接口进行添加或获取
         * 非必填
         */
        @JsonProperty("after_sale_address_id")
        private Integer afterSaleAddressId;

        public Integer getAfterSaleAddressId() {
            return afterSaleAddressId;
        }

        public void setAfterSaleAddressId(Integer afterSaleAddressId) {
            this.afterSaleAddressId = afterSaleAddressId;
        }
    }

    class WeChatUpdateproductauditfreeReqFaceActivation {
        /**
         * 是否开启当面激活：0-关闭，1-开启
         * 非必填
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 当面激活信息采集标准：0-未配置，1-外包装采集SN码、开机后采
         * 集SN码，2-外包装采集SN码、开机后采集IMEI码，3-外包装采集SN
         * 码、设备/机身SN码（不开机）。is_open=1 时必传且须为 1/2/3
         * ；is_open=0 时该字段会被清空
         * 非必填
         */
        @JsonProperty("collect_standard_id")
        private Integer collectStandardId;

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public Integer getCollectStandardId() {
            return collectStandardId;
        }

        public void setCollectStandardId(Integer collectStandardId) {
            this.collectStandardId = collectStandardId;
        }
    }

    class WeChatUpdateproductauditfreeReq {
        /**
         * 平台生成的 id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品编码
         * 非必填
         */
        @JsonProperty("spu_code")
        private String spuCode;
        /**
         * 需要进行更新的 sku
         */
        @JsonProperty("skus")
        private List<WeChatUpdateproductauditfreeReqSkus> skus;
        /**
         * 限购信息
         * 非必填
         */
        @JsonProperty("limited_info")
        private WeChatUpdateproductauditfreeReqLimitedInfo limitedInfo;
        /**
         * 运费信息
         * 非必填
         */
        @JsonProperty("express_info")
        private WeChatUpdateproductauditfreeReqExpressInfo expressInfo;
        /**
         * extra_service
         * 非必填
         */
        @JsonProperty("extra_service")
        private WeChatUpdateproductauditfreeReqExtraService extraService;
        /**
         * 发货方式，若为无需快递（仅对部分类目开放），则无需填写运费
         * 模版 id 。 0=快递发货（默认）， 1=无需快递
         * 非必填
         */
        @JsonProperty("deliver_method")
        private Integer deliverMethod;
        /**
         * 是否在店铺首页隐藏。 0=不隐藏，1=隐藏
         * 非必填
         */
        @JsonProperty("hide_in_window")
        private Integer hideInWindow;
        /**
         * 商品待开售信息
         * 非必填
         */
        @JsonProperty("timing_onsale_info")
        private WeChatUpdateproductauditfreeReqTimingOnsaleInfo timingOnsaleInfo;
        /**
         * spu 维度配置全部 sku 预售规则
         * 非必填
         */
        @JsonProperty("spu_deliver_info")
        private WeChatUpdateproductauditfreeReqSpuDeliverInfo spuDeliverInfo;
        /**
         * 售后/退货地址
         * 非必填
         */
        @JsonProperty("after_sale_info")
        private WeChatUpdateproductauditfreeReqAfterSaleInfo afterSaleInfo;
        /**
         * 当面激活服务设置。不传该字段时不影响商品原有当面激活状态；
         * 传 is_open=0 关闭当面激活。仅已开通当面激活服务的店铺可开
         * 启，赠品商品不支持开启，不满足条件返回 10020051
         * 非必填
         */
        @JsonProperty("face_activation")
        private WeChatUpdateproductauditfreeReqFaceActivation faceActivation;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public String getSpuCode() {
            return spuCode;
        }

        public void setSpuCode(String spuCode) {
            this.spuCode = spuCode;
        }

        public List<WeChatUpdateproductauditfreeReqSkus> getSkus() {
            return skus;
        }

        public void setSkus(List<WeChatUpdateproductauditfreeReqSkus> skus) {
            this.skus = skus;
        }

        public WeChatUpdateproductauditfreeReqLimitedInfo getLimitedInfo() {
            return limitedInfo;
        }

        public void setLimitedInfo(WeChatUpdateproductauditfreeReqLimitedInfo limitedInfo) {
            this.limitedInfo = limitedInfo;
        }

        public WeChatUpdateproductauditfreeReqExpressInfo getExpressInfo() {
            return expressInfo;
        }

        public void setExpressInfo(WeChatUpdateproductauditfreeReqExpressInfo expressInfo) {
            this.expressInfo = expressInfo;
        }

        public WeChatUpdateproductauditfreeReqExtraService getExtraService() {
            return extraService;
        }

        public void setExtraService(WeChatUpdateproductauditfreeReqExtraService extraService) {
            this.extraService = extraService;
        }

        public Integer getDeliverMethod() {
            return deliverMethod;
        }

        public void setDeliverMethod(Integer deliverMethod) {
            this.deliverMethod = deliverMethod;
        }

        public Integer getHideInWindow() {
            return hideInWindow;
        }

        public void setHideInWindow(Integer hideInWindow) {
            this.hideInWindow = hideInWindow;
        }

        public WeChatUpdateproductauditfreeReqTimingOnsaleInfo getTimingOnsaleInfo() {
            return timingOnsaleInfo;
        }

        public void setTimingOnsaleInfo(WeChatUpdateproductauditfreeReqTimingOnsaleInfo timingOnsaleInfo) {
            this.timingOnsaleInfo = timingOnsaleInfo;
        }

        public WeChatUpdateproductauditfreeReqSpuDeliverInfo getSpuDeliverInfo() {
            return spuDeliverInfo;
        }

        public void setSpuDeliverInfo(WeChatUpdateproductauditfreeReqSpuDeliverInfo spuDeliverInfo) {
            this.spuDeliverInfo = spuDeliverInfo;
        }

        public WeChatUpdateproductauditfreeReqAfterSaleInfo getAfterSaleInfo() {
            return afterSaleInfo;
        }

        public void setAfterSaleInfo(WeChatUpdateproductauditfreeReqAfterSaleInfo afterSaleInfo) {
            this.afterSaleInfo = afterSaleInfo;
        }

        public WeChatUpdateproductauditfreeReqFaceActivation getFaceActivation() {
            return faceActivation;
        }

        public void setFaceActivation(WeChatUpdateproductauditfreeReqFaceActivation faceActivation) {
            this.faceActivation = faceActivation;
        }
    }

    class WeChatUpdateproductauditfreeResp extends WeChatBaseResp {
    }

    class WeChatListingproductReq {
        /**
         * 商品 ID （赠品 ID ）；
         */
        @JsonProperty("product_id")
        private String productId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }
    }

    class WeChatListingproductResp extends WeChatBaseResp {
    }

    class WeChatDelistingproductReq {
        /**
         * 商品 ID （赠品 ID ）
         */
        @JsonProperty("product_id")
        private String productId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }
    }

    class WeChatDelistingproductResp extends WeChatBaseResp {
    }

    class WeChatCancelauditproductReq {
        /**
         * 商品 ID （赠品 ID ）；
         */
        @JsonProperty("product_id")
        private String productId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }
    }

    class WeChatCancelauditproductResp extends WeChatBaseResp {
    }

    class WeChatGetproducth5urlReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 小店通过关联账号绑定的企业微信 id ，获取方式见获取关联账号
         * 企微 id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员 id ，获取方式见获取
         * 关联账号企微 id
         * 非必填
         */
        @JsonProperty("wecom_user_id")
        private String wecomUserId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getWecomCorpId() {
            return wecomCorpId;
        }

        public void setWecomCorpId(String wecomCorpId) {
            this.wecomCorpId = wecomCorpId;
        }

        public String getWecomUserId() {
            return wecomUserId;
        }

        public void setWecomUserId(String wecomUserId) {
            this.wecomUserId = wecomUserId;
        }
    }

    class WeChatGetproducth5urlResp extends WeChatBaseResp {
        /**
         * 商品 H5 短链
         */
        @JsonProperty("product_h5url")
        private String productH5url;

        public String getProductH5url() {
            return productH5url;
        }

        public void setProductH5url(String productH5url) {
            this.productH5url = productH5url;
        }
    }

    class WeChatGetproducttaglinkReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 小店通过关联账号绑定的企业微信 id ，获取方式见获取关联账号
         * 企微 id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员 id ，获取方式见获取
         * 关联账号企微 id
         * 非必填
         */
        @JsonProperty("wecom_user_id")
        private String wecomUserId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getWecomCorpId() {
            return wecomCorpId;
        }

        public void setWecomCorpId(String wecomCorpId) {
            this.wecomCorpId = wecomCorpId;
        }

        public String getWecomUserId() {
            return wecomUserId;
        }

        public void setWecomUserId(String wecomUserId) {
            this.wecomUserId = wecomUserId;
        }
    }

    class WeChatGetproducttaglinkResp extends WeChatBaseResp {
        /**
         * 商品微信口令（只支持微信内打开）
         */
        @JsonProperty("product_taglink")
        private String productTaglink;

        public String getProductTaglink() {
            return productTaglink;
        }

        public void setProductTaglink(String productTaglink) {
            this.productTaglink = productTaglink;
        }
    }

    class WeChatGetproductqrcodeReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 二维码类型，缺省值为 1。1=二维码，2=标准物料，3=送礼物物料
         * 非必填
         */
        @JsonProperty("qrcode_type")
        private Integer qrcodeType;
        /**
         * 小店通过关联账号绑定的企业微信 id ，获取方式见获取关联账号
         * 企微 id
         * 非必填
         */
        @JsonProperty("wecom_corp_id")
        private String wecomCorpId;
        /**
         * 小店通过关联账号绑定的企业微信下的成员 id ，获取方式见获取
         * 关联账号企微 id
         * 非必填
         */
        @JsonProperty("wecom_user_id")
        private String wecomUserId;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getQrcodeType() {
            return qrcodeType;
        }

        public void setQrcodeType(Integer qrcodeType) {
            this.qrcodeType = qrcodeType;
        }

        public String getWecomCorpId() {
            return wecomCorpId;
        }

        public void setWecomCorpId(String wecomCorpId) {
            this.wecomCorpId = wecomCorpId;
        }

        public String getWecomUserId() {
            return wecomUserId;
        }

        public void setWecomUserId(String wecomUserId) {
            this.wecomUserId = wecomUserId;
        }
    }

    class WeChatGetproductqrcodeResp extends WeChatBaseResp {
        /**
         * 商品二维码链接
         */
        @JsonProperty("product_qrcode")
        private String productQrcode;

        public String getProductQrcode() {
            return productQrcode;
        }

        public void setProductQrcode(String productQrcode) {
            this.productQrcode = productQrcode;
        }
    }

    class WeChatGetproductschemeReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 来源 appid
         */
        @JsonProperty("from_appid")
        private String fromAppid;
        /**
         * 过期时间，单位秒
         */
        @JsonProperty("expire")
        private Integer expire;
        /**
         * 附加信息
         * 非必填
         */
        @JsonProperty("ext_info")
        private String extInfo;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getFromAppid() {
            return fromAppid;
        }

        public void setFromAppid(String fromAppid) {
            this.fromAppid = fromAppid;
        }

        public Integer getExpire() {
            return expire;
        }

        public void setExpire(Integer expire) {
            this.expire = expire;
        }

        public String getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(String extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatGetproductschemeResp extends WeChatBaseResp {
        /**
         * 商品跳转 scheme 码
         */
        @JsonProperty("openlink")
        private String openlink;

        public String getOpenlink() {
            return openlink;
        }

        public void setOpenlink(String openlink) {
            this.openlink = openlink;
        }
    }

    class WeChatProductClassifyReq {
        /**
         * 请求类型。1=基于标题和主图推断商品类目，2=基于商品内容判断
         * 是否类目错放
         */
        @JsonProperty("req_type")
        private Integer reqType;
        /**
         * 商品标题
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 商品主图, 至少传入一个有效的头图 url
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 类目 id, 请求类型为 2 时必填
         * 非必填
         */
        @JsonProperty("cat_id")
        private String catId;

        public Integer getReqType() {
            return reqType;
        }

        public void setReqType(Integer reqType) {
            this.reqType = reqType;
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

        public String getCatId() {
            return catId;
        }

        public void setCatId(String catId) {
            this.catId = catId;
        }
    }

    class WeChatProductClassifyRespCategoriesCatsCatInfo {
        /**
         * 类目 id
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

    class WeChatProductClassifyRespCategoriesCats {
        /**
         * 类目信息
         */
        @JsonProperty("cat_info")
        private WeChatProductClassifyRespCategoriesCatsCatInfo catInfo;
        /**
         * 是否有该类目的权限
         */
        @JsonProperty("has_permission")
        private Boolean hasPermission;

        public WeChatProductClassifyRespCategoriesCatsCatInfo getCatInfo() {
            return catInfo;
        }

        public void setCatInfo(WeChatProductClassifyRespCategoriesCatsCatInfo catInfo) {
            this.catInfo = catInfo;
        }

        public Boolean getHasPermission() {
            return hasPermission;
        }

        public void setHasPermission(Boolean hasPermission) {
            this.hasPermission = hasPermission;
        }
    }

    class WeChatProductClassifyRespCategories {
        /**
         * 推荐的多个多级类目信息，每个类目中包含商家是否有权限
         */
        @JsonProperty("cats")
        private List<WeChatProductClassifyRespCategoriesCats> cats;

        public List<WeChatProductClassifyRespCategoriesCats> getCats() {
            return cats;
        }

        public void setCats(List<WeChatProductClassifyRespCategoriesCats> cats) {
            this.cats = cats;
        }
    }

    class WeChatProductClassifyResp extends WeChatBaseResp {
        /**
         * 推荐的多个多级类目信息，每个类目中包含商家是否有权限
         */
        @JsonProperty("categories")
        private List<WeChatProductClassifyRespCategories> categories;
        /**
         * 是否类目错放，请求类型为 2 时才返回该字段
         */
        @JsonProperty("wrong_cat")
        private Boolean wrongCat;

        public List<WeChatProductClassifyRespCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatProductClassifyRespCategories> categories) {
            this.categories = categories;
        }

        public Boolean getWrongCat() {
            return wrongCat;
        }

        public void setWrongCat(Boolean wrongCat) {
            this.wrongCat = wrongCat;
        }
    }

    class WeChatBegintimingsaleReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 定时开售任务 ID, 商品里的字段
         */
        @JsonProperty("task_id")
        private Integer taskId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getTaskId() {
            return taskId;
        }

        public void setTaskId(Integer taskId) {
            this.taskId = taskId;
        }
    }

    class WeChatBegintimingsaleResp extends WeChatBaseResp {
    }

    class WeChatCanceltimingsaleReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatCanceltimingsaleResp extends WeChatBaseResp {
    }

    class WeChatExternalproductmappingReq {
        /**
         * 叶子类目 id
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 外部商品属性 key
         */
        @JsonProperty("external_attribute_name")
        private String externalAttributeName;
        /**
         * 外部商品属性值
         * 非必填
         */
        @JsonProperty("external_attribute_value")
        private String externalAttributeValue;
        /**
         * 外部商品类目名称
         * 非必填
         */
        @JsonProperty("external_category_name")
        private String externalCategoryName;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getExternalAttributeName() {
            return externalAttributeName;
        }

        public void setExternalAttributeName(String externalAttributeName) {
            this.externalAttributeName = externalAttributeName;
        }

        public String getExternalAttributeValue() {
            return externalAttributeValue;
        }

        public void setExternalAttributeValue(String externalAttributeValue) {
            this.externalAttributeValue = externalAttributeValue;
        }

        public String getExternalCategoryName() {
            return externalCategoryName;
        }

        public void setExternalCategoryName(String externalCategoryName) {
            this.externalCategoryName = externalCategoryName;
        }
    }

    class WeChatExternalproductmappingResp extends WeChatBaseResp {
        /**
         * 外部商品属性 key
         */
        @JsonProperty("external_attribute_name")
        private String externalAttributeName;
        /**
         * 外部商品属性值
         */
        @JsonProperty("external_attribute_value")
        private String externalAttributeValue;
        /**
         * 内部商品属性 key
         */
        @JsonProperty("internal_attribute_name")
        private String internalAttributeName;
        /**
         * 内部商品属性值, 可能为多选
         */
        @JsonProperty("internal_attribute_value")
        private List<String> internalAttributeValue;

        public String getExternalAttributeName() {
            return externalAttributeName;
        }

        public void setExternalAttributeName(String externalAttributeName) {
            this.externalAttributeName = externalAttributeName;
        }

        public String getExternalAttributeValue() {
            return externalAttributeValue;
        }

        public void setExternalAttributeValue(String externalAttributeValue) {
            this.externalAttributeValue = externalAttributeValue;
        }

        public String getInternalAttributeName() {
            return internalAttributeName;
        }

        public void setInternalAttributeName(String internalAttributeName) {
            this.internalAttributeName = internalAttributeName;
        }

        public List<String> getInternalAttributeValue() {
            return internalAttributeValue;
        }

        public void setInternalAttributeValue(List<String> internalAttributeValue) {
            this.internalAttributeValue = internalAttributeValue;
        }
    }

    class WeChatCategoryprecheckReq {
        /**
         * 叶子类目 id
         * 非必填
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatCategoryprecheckResp extends WeChatBaseResp {
        /**
         * 检查类目是否可用。false=类目不可用, 请参考原因解决，true=
         * 类目正常
         */
        @JsonProperty("all_pass")
        private Boolean allPass;
        /**
         * 校验不通过的原因（可能为多个）
         */
        @JsonProperty("fail_reasons")
        private List<String> failReasons;

        public Boolean getAllPass() {
            return allPass;
        }

        public void setAllPass(Boolean allPass) {
            this.allPass = allPass;
        }

        public List<String> getFailReasons() {
            return failReasons;
        }

        public void setFailReasons(List<String> failReasons) {
            this.failReasons = failReasons;
        }
    }

    class WeChatGetproductauditstrategyRespAuditStrategy {
        /**
         * 隐藏商品信息上架， 1=打开， 2=关闭
         */
        @JsonProperty("hide_err_field_flag")
        private Integer hideErrFieldFlag;
        /**
         * 可上架相似品， 1=打开， 2=关闭
         */
        @JsonProperty("hit_duplicated_flag")
        private Integer hitDuplicatedFlag;
        /**
         * 命中低风险规则可上架， 1=打开， 2=关闭
         */
        @JsonProperty("hit_low_risk_rule_flag")
        private Integer hitLowRiskRuleFlag;

        public Integer getHideErrFieldFlag() {
            return hideErrFieldFlag;
        }

        public void setHideErrFieldFlag(Integer hideErrFieldFlag) {
            this.hideErrFieldFlag = hideErrFieldFlag;
        }

        public Integer getHitDuplicatedFlag() {
            return hitDuplicatedFlag;
        }

        public void setHitDuplicatedFlag(Integer hitDuplicatedFlag) {
            this.hitDuplicatedFlag = hitDuplicatedFlag;
        }

        public Integer getHitLowRiskRuleFlag() {
            return hitLowRiskRuleFlag;
        }

        public void setHitLowRiskRuleFlag(Integer hitLowRiskRuleFlag) {
            this.hitLowRiskRuleFlag = hitLowRiskRuleFlag;
        }
    }

    class WeChatGetproductauditstrategyResp extends WeChatBaseResp {
        /**
         * 上架策略
         */
        @JsonProperty("audit_strategy")
        private WeChatGetproductauditstrategyRespAuditStrategy auditStrategy;

        public WeChatGetproductauditstrategyRespAuditStrategy getAuditStrategy() {
            return auditStrategy;
        }

        public void setAuditStrategy(WeChatGetproductauditstrategyRespAuditStrategy auditStrategy) {
            this.auditStrategy = auditStrategy;
        }
    }

    class WeChatSetproductauditstrategyReqAuditStrategy {
        /**
         * 隐藏商品信息上架， 0=不修改， 1=打开， 2=关闭
         * 非必填
         */
        @JsonProperty("hide_err_field_flag")
        private Integer hideErrFieldFlag;
        /**
         * 可上架相似品， 0=不修改， 1=打开， 2=关闭
         * 非必填
         */
        @JsonProperty("hit_duplicated_flag")
        private Integer hitDuplicatedFlag;
        /**
         * 命中低风险规则可上架， 0=不修改， 1=打开， 2=关闭
         * 非必填
         */
        @JsonProperty("hit_low_risk_rule_flag")
        private Integer hitLowRiskRuleFlag;

        public Integer getHideErrFieldFlag() {
            return hideErrFieldFlag;
        }

        public void setHideErrFieldFlag(Integer hideErrFieldFlag) {
            this.hideErrFieldFlag = hideErrFieldFlag;
        }

        public Integer getHitDuplicatedFlag() {
            return hitDuplicatedFlag;
        }

        public void setHitDuplicatedFlag(Integer hitDuplicatedFlag) {
            this.hitDuplicatedFlag = hitDuplicatedFlag;
        }

        public Integer getHitLowRiskRuleFlag() {
            return hitLowRiskRuleFlag;
        }

        public void setHitLowRiskRuleFlag(Integer hitLowRiskRuleFlag) {
            this.hitLowRiskRuleFlag = hitLowRiskRuleFlag;
        }
    }

    class WeChatSetproductauditstrategyReq {
        /**
         * 上架策略
         */
        @JsonProperty("audit_strategy")
        private WeChatSetproductauditstrategyReqAuditStrategy auditStrategy;

        public WeChatSetproductauditstrategyReqAuditStrategy getAuditStrategy() {
            return auditStrategy;
        }

        public void setAuditStrategy(WeChatSetproductauditstrategyReqAuditStrategy auditStrategy) {
            this.auditStrategy = auditStrategy;
        }
    }

    class WeChatSetproductauditstrategyResp extends WeChatBaseResp {
    }

    class WeChatGetproductauditquotaReq {
        /**
         * 商品类目 id，须为叶子类目。传入后按该类目判定是否为特殊管
         * 控类目，命中时 audit_quota 返回该类目的限额；传入中间层级
         * 类目或不存在的类目返回错误码 10020017。不传则按店铺维度通
         * 用配额返回
         * 非必填
         */
        @JsonProperty("cat_id")
        private Integer catId;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }
    }

    class WeChatGetproductauditquotaRespAuditQuota {
        /**
         * 是否已限制提审。0=不限制；1=总提审额度耗尽，不可提审商品（
         * 新增与在架编辑提审均不支持）；2=新增商品额度耗尽（店铺与主
         * 体维度的新增额度均已耗尽），总提审额度仍有剩余，不可发布新
         * 增商品，但可编辑在架商品重新提审。 为1 或 2 时提审商品会变
         * 为提审 quota 不足状态、需要腾出 quota。免审编辑在架商品不
         * 在此限制中，总提审额度耗尽时，可免审编辑在架商品。
         */
        @JsonProperty("block_status")
        private Integer blockStatus;
        /**
         * 当日能否发布新增商品。0=不能，1=能。 新增商品额度始终受总
         * 提审额度限制：总提审额度耗尽时回参恒为 0
         */
        @JsonProperty("new_product_can_publish")
        private Integer newProductCanPublish;
        /**
         * 当日能否发布存量商品。0=不能，1=能。 发布存量商品指：编辑
         * 在架商品并提审
         */
        @JsonProperty("onsale_product_can_publish")
        private Integer onsaleProductCanPublish;
        /**
         * 当日新增商品可提审剩余额度，取总提审额度与新增商品额度较小
         * 值，与 new_product_can_publish 同时返回
         */
        @JsonProperty("new_product_quota_remaining")
        private Integer newProductQuotaRemaining;
        /**
         * 当日存量商品可提审剩余额度，取总提审额度的剩余额度，与 ons
         * ale_product_can_publish 同时返回
         */
        @JsonProperty("onsale_product_quota_remaining")
        private Integer onsaleProductQuotaRemaining;
        /**
         * 可用配额，用尽时提审商品会变为提审 quota 不足状态。即将废
         * 弃，为兼容保留，请使用 new_product_quota_remaining / onsal
         * e_product_quota_remaining
         */
        @JsonProperty("avail_quota")
        private Integer availQuota;
        /**
         * 总配额。即将废弃，为兼容保留，请使用 audit_total_quota / n
         * ew_product_total_quota
         */
        @JsonProperty("total_quota")
        private Integer totalQuota;
        /**
         * 是否不限制提审，为 1 时不限制、其他参数可忽略（该表述仅适
         * 用于本废弃字段的历史消费方式）。0=正常判断，1=不受限。即将
         * 废弃，为兼容保留。注意：为 1 时店铺仍受总提审额度限制，不
         * 可据此忽略 block_status 与 new_product_can_publish / onsal
         * e_product_can_publish 的取值
         */
        @JsonProperty("unlimited_type")
        private Integer unlimitedType;
        /**
         * 商品提审总次数
         */
        @JsonProperty("audit_total_quota")
        private Integer auditTotalQuota;
        /**
         * 商品提审剩余次数
         */
        @JsonProperty("audit_total_remaining")
        private Integer auditTotalRemaining;
        /**
         * 店铺维度，新增商品审核总额度。该字段始终按店铺通用口径返回
         * 、不随特殊类目切池；特殊类目下的新增商品可提审剩余额度请使
         * 用 new_product_quota_remaining
         */
        @JsonProperty("new_product_total_quota")
        private Integer newProductTotalQuota;
        /**
         * 店铺维度，新增商品审核剩余额度。该字段始终按店铺通用口径返
         * 回、不随特殊类目切池；特殊类目下的新增商品可提审剩余额度请
         * 使用 new_product_quota_remaining
         */
        @JsonProperty("new_product_remaining")
        private Integer newProductRemaining;
        /**
         * 同一主体开设的店铺，新增商品时是否限制提审。0=不限制，1=限
         * 制。仅生效时返回本组字段。限制规则：查看具体规则
         */
        @JsonProperty("entity_policy_active")
        private Integer entityPolicyActive;
        /**
         * 同一主体开设的店铺，在架商品数是否已达上限。0=未达上限，1=
         * 已达上限。与 entity_policy_active 同时返回，与主体日额度剩
         * 余无关
         */
        @JsonProperty("entity_reached_limit")
        private Integer entityReachedLimit;
        /**
         * 同一主体开设的店铺，新增商品审核总额度，与 entity_policy_a
         * ctive 同时返回。仅 entity_reached_limit=1 时返回
         */
        @JsonProperty("entity_pool_total_quota")
        private Integer entityPoolTotalQuota;
        /**
         * 同一主体开设的店铺，新增商品审核剩余额度。仅 entity_reache
         * d_limit=1 时返回。字段缺失表示本次查询失败，不代表额度已耗
         * 尽
         */
        @JsonProperty("entity_pool_remaining")
        private Integer entityPoolRemaining;

        public Integer getBlockStatus() {
            return blockStatus;
        }

        public void setBlockStatus(Integer blockStatus) {
            this.blockStatus = blockStatus;
        }

        public Integer getNewProductCanPublish() {
            return newProductCanPublish;
        }

        public void setNewProductCanPublish(Integer newProductCanPublish) {
            this.newProductCanPublish = newProductCanPublish;
        }

        public Integer getOnsaleProductCanPublish() {
            return onsaleProductCanPublish;
        }

        public void setOnsaleProductCanPublish(Integer onsaleProductCanPublish) {
            this.onsaleProductCanPublish = onsaleProductCanPublish;
        }

        public Integer getNewProductQuotaRemaining() {
            return newProductQuotaRemaining;
        }

        public void setNewProductQuotaRemaining(Integer newProductQuotaRemaining) {
            this.newProductQuotaRemaining = newProductQuotaRemaining;
        }

        public Integer getOnsaleProductQuotaRemaining() {
            return onsaleProductQuotaRemaining;
        }

        public void setOnsaleProductQuotaRemaining(Integer onsaleProductQuotaRemaining) {
            this.onsaleProductQuotaRemaining = onsaleProductQuotaRemaining;
        }

        public Integer getAvailQuota() {
            return availQuota;
        }

        public void setAvailQuota(Integer availQuota) {
            this.availQuota = availQuota;
        }

        public Integer getTotalQuota() {
            return totalQuota;
        }

        public void setTotalQuota(Integer totalQuota) {
            this.totalQuota = totalQuota;
        }

        public Integer getUnlimitedType() {
            return unlimitedType;
        }

        public void setUnlimitedType(Integer unlimitedType) {
            this.unlimitedType = unlimitedType;
        }

        public Integer getAuditTotalQuota() {
            return auditTotalQuota;
        }

        public void setAuditTotalQuota(Integer auditTotalQuota) {
            this.auditTotalQuota = auditTotalQuota;
        }

        public Integer getAuditTotalRemaining() {
            return auditTotalRemaining;
        }

        public void setAuditTotalRemaining(Integer auditTotalRemaining) {
            this.auditTotalRemaining = auditTotalRemaining;
        }

        public Integer getNewProductTotalQuota() {
            return newProductTotalQuota;
        }

        public void setNewProductTotalQuota(Integer newProductTotalQuota) {
            this.newProductTotalQuota = newProductTotalQuota;
        }

        public Integer getNewProductRemaining() {
            return newProductRemaining;
        }

        public void setNewProductRemaining(Integer newProductRemaining) {
            this.newProductRemaining = newProductRemaining;
        }

        public Integer getEntityPolicyActive() {
            return entityPolicyActive;
        }

        public void setEntityPolicyActive(Integer entityPolicyActive) {
            this.entityPolicyActive = entityPolicyActive;
        }

        public Integer getEntityReachedLimit() {
            return entityReachedLimit;
        }

        public void setEntityReachedLimit(Integer entityReachedLimit) {
            this.entityReachedLimit = entityReachedLimit;
        }

        public Integer getEntityPoolTotalQuota() {
            return entityPoolTotalQuota;
        }

        public void setEntityPoolTotalQuota(Integer entityPoolTotalQuota) {
            this.entityPoolTotalQuota = entityPoolTotalQuota;
        }

        public Integer getEntityPoolRemaining() {
            return entityPoolRemaining;
        }

        public void setEntityPoolRemaining(Integer entityPoolRemaining) {
            this.entityPoolRemaining = entityPoolRemaining;
        }
    }

    class WeChatGetproductauditquotaResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("audit_quota")
        private WeChatGetproductauditquotaRespAuditQuota auditQuota;

        public WeChatGetproductauditquotaRespAuditQuota getAuditQuota() {
            return auditQuota;
        }

        public void setAuditQuota(WeChatGetproductauditquotaRespAuditQuota auditQuota) {
            this.auditQuota = auditQuota;
        }
    }

    class WeChatExternalproductmappingnewReqExternalAttributes {
        /**
         * 外部属性 key
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 外部属性值
         * 非必填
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

    class WeChatExternalproductmappingnewReq {
        /**
         * 叶子类目 id
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 外部商品类目名称
         * 非必填
         */
        @JsonProperty("external_category_name")
        private String externalCategoryName;
        /**
         * 主图，至少传一张
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 详情图
         * 非必填
         */
        @JsonProperty("detail_imgs")
        private List<String> detailImgs;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 属性列表
         * 非必填
         */
        @JsonProperty("external_attributes")
        private List<WeChatExternalproductmappingnewReqExternalAttributes> externalAttributes;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getExternalCategoryName() {
            return externalCategoryName;
        }

        public void setExternalCategoryName(String externalCategoryName) {
            this.externalCategoryName = externalCategoryName;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public List<String> getDetailImgs() {
            return detailImgs;
        }

        public void setDetailImgs(List<String> detailImgs) {
            this.detailImgs = detailImgs;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<WeChatExternalproductmappingnewReqExternalAttributes> getExternalAttributes() {
            return externalAttributes;
        }

        public void setExternalAttributes(List<WeChatExternalproductmappingnewReqExternalAttributes> externalAttributes) {
            this.externalAttributes = externalAttributes;
        }
    }

    class WeChatExternalproductmappingnewRespAttributes {
        /**
         * 属性 key
         */
        @JsonProperty("key")
        private String key;
        /**
         * 属性值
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

    class WeChatExternalproductmappingnewResp extends WeChatBaseResp {
        /**
         * 映射属性结果
         */
        @JsonProperty("attributes")
        private List<WeChatExternalproductmappingnewRespAttributes> attributes;

        public List<WeChatExternalproductmappingnewRespAttributes> getAttributes() {
            return attributes;
        }

        public void setAttributes(List<WeChatExternalproductmappingnewRespAttributes> attributes) {
            this.attributes = attributes;
        }
    }

    class WeChatProductbrandrecommendReq {
        /**
         * 叶子类目 id
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 主图，至少传一张
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 详情图
         * 非必填
         */
        @JsonProperty("detail_imgs")
        private List<String> detailImgs;
        /**
         * 商品标题
         */
        @JsonProperty("title")
        private String title;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public List<String> getDetailImgs() {
            return detailImgs;
        }

        public void setDetailImgs(List<String> detailImgs) {
            this.detailImgs = detailImgs;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    class WeChatProductbrandrecommendResp extends WeChatBaseResp {
        /**
         * 品牌 id
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌中文名称
         */
        @JsonProperty("brand_name_chinese")
        private String brandNameChinese;
        /**
         * 品牌英文名称
         */
        @JsonProperty("brand_name_english")
        private String brandNameEnglish;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getBrandNameChinese() {
            return brandNameChinese;
        }

        public void setBrandNameChinese(String brandNameChinese) {
            this.brandNameChinese = brandNameChinese;
        }

        public String getBrandNameEnglish() {
            return brandNameEnglish;
        }

        public void setBrandNameEnglish(String brandNameEnglish) {
            this.brandNameEnglish = brandNameEnglish;
        }
    }

    class WeChatAddproductthirdpartysourceReqSupplier {
        /**
         * 货主主体名称
         */
        @JsonProperty("supplier_name")
        private String supplierName;
        /**
         * 货源平台类型，scene_value == 1(分销铺货) 或 scene_value ==
         * 2(商品搬家) 必填
         * 非必填
         */
        @JsonProperty("source_platform_type")
        private Integer sourcePlatformType;
        /**
         * 货源平台名称，scene_value == 1(分销铺货) 或 scene_value ==
         * 2(商品搬家) 必填，当scene_value == 3(其他场景) 时，需入参
         * 平台名称
         * 非必填
         */
        @JsonProperty("source_platform_name")
        private String sourcePlatformName;

        public String getSupplierName() {
            return supplierName;
        }

        public void setSupplierName(String supplierName) {
            this.supplierName = supplierName;
        }

        public Integer getSourcePlatformType() {
            return sourcePlatformType;
        }

        public void setSourcePlatformType(Integer sourcePlatformType) {
            this.sourcePlatformType = sourcePlatformType;
        }

        public String getSourcePlatformName() {
            return sourcePlatformName;
        }

        public void setSourcePlatformName(String sourcePlatformName) {
            this.sourcePlatformName = sourcePlatformName;
        }
    }

    class WeChatAddproductthirdpartysourceReqSupplierShopPerformance {
        /**
         * 24h揽收率
         * 非必填
         */
        @JsonProperty("accept_rate_24h")
        private Integer acceptRate24h;
        /**
         * 48h揽收率
         * 非必填
         */
        @JsonProperty("accept_rate_48h")
        private Integer acceptRate48h;
        /**
         * 近30天代发数量
         * 非必填
         */
        @JsonProperty("ship_count_30d")
        private Integer shipCount30d;
        /**
         * 近7天代发数量
         * 非必填
         */
        @JsonProperty("ship_count_7d")
        private Integer shipCount7d;
        /**
         * 铺货分销商数量
         * 非必填
         */
        @JsonProperty("distribute_product_count")
        private Integer distributeProductCount;
        /**
         * 店铺准时发货率
         * 非必填
         */
        @JsonProperty("on_time_ship_rate")
        private Integer onTimeShipRate;
        /**
         * 商家身份
         * 非必填
         */
        @JsonProperty("merchant_identity")
        private String merchantIdentity;

        public Integer getAcceptRate24h() {
            return acceptRate24h;
        }

        public void setAcceptRate24h(Integer acceptRate24h) {
            this.acceptRate24h = acceptRate24h;
        }

        public Integer getAcceptRate48h() {
            return acceptRate48h;
        }

        public void setAcceptRate48h(Integer acceptRate48h) {
            this.acceptRate48h = acceptRate48h;
        }

        public Integer getShipCount30d() {
            return shipCount30d;
        }

        public void setShipCount30d(Integer shipCount30d) {
            this.shipCount30d = shipCount30d;
        }

        public Integer getShipCount7d() {
            return shipCount7d;
        }

        public void setShipCount7d(Integer shipCount7d) {
            this.shipCount7d = shipCount7d;
        }

        public Integer getDistributeProductCount() {
            return distributeProductCount;
        }

        public void setDistributeProductCount(Integer distributeProductCount) {
            this.distributeProductCount = distributeProductCount;
        }

        public Integer getOnTimeShipRate() {
            return onTimeShipRate;
        }

        public void setOnTimeShipRate(Integer onTimeShipRate) {
            this.onTimeShipRate = onTimeShipRate;
        }

        public String getMerchantIdentity() {
            return merchantIdentity;
        }

        public void setMerchantIdentity(String merchantIdentity) {
            this.merchantIdentity = merchantIdentity;
        }
    }

    class WeChatAddproductthirdpartysourceReqProductSourceInfoAttrList {
        /**
         * 属性类型
         * 非必填
         */
        @JsonProperty("attr_type")
        private Integer attrType;
        /**
         * 属性名称
         * 非必填
         */
        @JsonProperty("attr_name")
        private String attrName;
        /**
         * 属性值
         * 非必填
         */
        @JsonProperty("attr_value")
        private String attrValue;

        public Integer getAttrType() {
            return attrType;
        }

        public void setAttrType(Integer attrType) {
            this.attrType = attrType;
        }

        public String getAttrName() {
            return attrName;
        }

        public void setAttrName(String attrName) {
            this.attrName = attrName;
        }

        public String getAttrValue() {
            return attrValue;
        }

        public void setAttrValue(String attrValue) {
            this.attrValue = attrValue;
        }
    }

    class WeChatAddproductthirdpartysourceReqProductSourceInfoSkuList {
        /**
         * sku ID
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 规格名称
         */
        @JsonProperty("spec_name")
        private String specName;
        /**
         * 规格值
         */
        @JsonProperty("spec_value")
        private String specValue;
        /**
         * sku图
         */
        @JsonProperty("sku_img")
        private String skuImg;
        /**
         * 价格
         */
        @JsonProperty("price")
        private Integer price;
        /**
         * 库存
         */
        @JsonProperty("stock")
        private Integer stock;
        /**
         * 库存类型
         */
        @JsonProperty("stock_type")
        private Integer stockType;

        public String getSkuId() {
            return skuId;
        }

        public void setSkuId(String skuId) {
            this.skuId = skuId;
        }

        public String getSpecName() {
            return specName;
        }

        public void setSpecName(String specName) {
            this.specName = specName;
        }

        public String getSpecValue() {
            return specValue;
        }

        public void setSpecValue(String specValue) {
            this.specValue = specValue;
        }

        public String getSkuImg() {
            return skuImg;
        }

        public void setSkuImg(String skuImg) {
            this.skuImg = skuImg;
        }

        public Integer getPrice() {
            return price;
        }

        public void setPrice(Integer price) {
            this.price = price;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public Integer getStockType() {
            return stockType;
        }

        public void setStockType(Integer stockType) {
            this.stockType = stockType;
        }
    }

    class WeChatAddproductthirdpartysourceReqProductSourceInfoLogisticsInfo {
        /**
         * 运费信息
         * 非必填
         */
        @JsonProperty("freight_info")
        private String freightInfo;
        /**
         * 物流模版
         * 非必填
         */
        @JsonProperty("logistics_template")
        private String logisticsTemplate;

        public String getFreightInfo() {
            return freightInfo;
        }

        public void setFreightInfo(String freightInfo) {
            this.freightInfo = freightInfo;
        }

        public String getLogisticsTemplate() {
            return logisticsTemplate;
        }

        public void setLogisticsTemplate(String logisticsTemplate) {
            this.logisticsTemplate = logisticsTemplate;
        }
    }

    class WeChatAddproductthirdpartysourceReqProductSourceInfo {
        /**
         * 可访问链接
         */
        @JsonProperty("visit_url")
        private String visitUrl;
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 主图URL（含视频URL）
         */
        @JsonProperty("head_img_urls")
        private String headImgUrls;
        /**
         * 详情图URL
         */
        @JsonProperty("detail_img_urls")
        private String detailImgUrls;
        /**
         * 商品资质列表
         * 非必填
         */
        @JsonProperty("qualification_list")
        private String qualificationList;
        /**
         * 品牌
         * 非必填
         */
        @JsonProperty("brand")
        private String brand;
        /**
         * 属性列表
         * 非必填
         */
        @JsonProperty("attr_list")
        private List<WeChatAddproductthirdpartysourceReqProductSourceInfoAttrList> attrList;
        /**
         * 规格列表
         */
        @JsonProperty("sku_list")
        private List<WeChatAddproductthirdpartysourceReqProductSourceInfoSkuList> skuList;
        /**
         * 详情描述
         * 非必填
         */
        @JsonProperty("detail_description")
        private String detailDescription;
        /**
         * 物流信息
         * 非必填
         */
        @JsonProperty("logistics_info")
        private WeChatAddproductthirdpartysourceReqProductSourceInfoLogisticsInfo logisticsInfo;
        /**
         * 支持的服务保障功能
         * 非必填
         */
        @JsonProperty("service_guarantee")
        private String serviceGuarantee;
        /**
         * 发货时效/承诺发货时间
         * 非必填
         */
        @JsonProperty("delivery_time")
        private String deliveryTime;

        public String getVisitUrl() {
            return visitUrl;
        }

        public void setVisitUrl(String visitUrl) {
            this.visitUrl = visitUrl;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getHeadImgUrls() {
            return headImgUrls;
        }

        public void setHeadImgUrls(String headImgUrls) {
            this.headImgUrls = headImgUrls;
        }

        public String getDetailImgUrls() {
            return detailImgUrls;
        }

        public void setDetailImgUrls(String detailImgUrls) {
            this.detailImgUrls = detailImgUrls;
        }

        public String getQualificationList() {
            return qualificationList;
        }

        public void setQualificationList(String qualificationList) {
            this.qualificationList = qualificationList;
        }

        public String getBrand() {
            return brand;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }

        public List<WeChatAddproductthirdpartysourceReqProductSourceInfoAttrList> getAttrList() {
            return attrList;
        }

        public void setAttrList(List<WeChatAddproductthirdpartysourceReqProductSourceInfoAttrList> attrList) {
            this.attrList = attrList;
        }

        public List<WeChatAddproductthirdpartysourceReqProductSourceInfoSkuList> getSkuList() {
            return skuList;
        }

        public void setSkuList(List<WeChatAddproductthirdpartysourceReqProductSourceInfoSkuList> skuList) {
            this.skuList = skuList;
        }

        public String getDetailDescription() {
            return detailDescription;
        }

        public void setDetailDescription(String detailDescription) {
            this.detailDescription = detailDescription;
        }

        public WeChatAddproductthirdpartysourceReqProductSourceInfoLogisticsInfo getLogisticsInfo() {
            return logisticsInfo;
        }

        public void setLogisticsInfo(WeChatAddproductthirdpartysourceReqProductSourceInfoLogisticsInfo logisticsInfo) {
            this.logisticsInfo = logisticsInfo;
        }

        public String getServiceGuarantee() {
            return serviceGuarantee;
        }

        public void setServiceGuarantee(String serviceGuarantee) {
            this.serviceGuarantee = serviceGuarantee;
        }

        public String getDeliveryTime() {
            return deliveryTime;
        }

        public void setDeliveryTime(String deliveryTime) {
            this.deliveryTime = deliveryTime;
        }
    }

    class WeChatAddproductthirdpartysourceReq {
        /**
         * 场景值
         */
        @JsonProperty("scene_value")
        private Integer sceneValue;
        /**
         * 商品发布方式，scene_value == 3(其他场景) 时 必填
         * 非必填
         */
        @JsonProperty("publish_method")
        private Integer publishMethod;
        /**
         * 货主
         */
        @JsonProperty("supplier")
        private WeChatAddproductthirdpartysourceReqSupplier supplier;
        /**
         * 货主店铺经营表现
         * 非必填
         */
        @JsonProperty("supplier_shop_performance")
        private WeChatAddproductthirdpartysourceReqSupplierShopPerformance supplierShopPerformance;
        /**
         * 商品在货源平台的信息
         */
        @JsonProperty("product_source_info")
        private WeChatAddproductthirdpartysourceReqProductSourceInfo productSourceInfo;

        public Integer getSceneValue() {
            return sceneValue;
        }

        public void setSceneValue(Integer sceneValue) {
            this.sceneValue = sceneValue;
        }

        public Integer getPublishMethod() {
            return publishMethod;
        }

        public void setPublishMethod(Integer publishMethod) {
            this.publishMethod = publishMethod;
        }

        public WeChatAddproductthirdpartysourceReqSupplier getSupplier() {
            return supplier;
        }

        public void setSupplier(WeChatAddproductthirdpartysourceReqSupplier supplier) {
            this.supplier = supplier;
        }

        public WeChatAddproductthirdpartysourceReqSupplierShopPerformance getSupplierShopPerformance() {
            return supplierShopPerformance;
        }

        public void setSupplierShopPerformance(WeChatAddproductthirdpartysourceReqSupplierShopPerformance supplierShopPerformance) {
            this.supplierShopPerformance = supplierShopPerformance;
        }

        public WeChatAddproductthirdpartysourceReqProductSourceInfo getProductSourceInfo() {
            return productSourceInfo;
        }

        public void setProductSourceInfo(WeChatAddproductthirdpartysourceReqProductSourceInfo productSourceInfo) {
            this.productSourceInfo = productSourceInfo;
        }
    }

    class WeChatAddproductthirdpartysourceResp extends WeChatBaseResp {
        /**
         * 货源id
         */
        @JsonProperty("third_party_source_id")
        private Integer thirdPartySourceId;

        public Integer getThirdPartySourceId() {
            return thirdPartySourceId;
        }

        public void setThirdPartySourceId(Integer thirdPartySourceId) {
            this.thirdPartySourceId = thirdPartySourceId;
        }
    }

    class WeChatGetproductrestrictedinfoReq {
        /**
         * -
         */
        @JsonProperty("product_ids")
        private String productIds;

        public String getProductIds() {
            return productIds;
        }

        public void setProductIds(String productIds) {
            this.productIds = productIds;
        }
    }

    class WeChatGetproductrestrictedinfoRespDataRestrictedInfoListSceneInfo {
        /**
         * 受限场景：1=直播间，2=短视频，3=店铺主页及达人橱窗，4=搜索
         * ，5=广告，6=订单及卡片，7=优选联盟，8=商品推荐，9=商品售卖
         * ，10=隐藏不合规信息
         */
        @JsonProperty("scene")
        private Integer scene;
        /**
         * 策略来源：1=上架策略-低风险，2=上架策略-相似品，3=上架策略
         * -隐藏图片，4=试运营类目，5=橱窗隐藏，6=极简模式，7=售卖限
         * 制，8=库存限制（优选联盟观察期）
         */
        @JsonProperty("source")
        private Integer source;

        public Integer getScene() {
            return scene;
        }

        public void setScene(Integer scene) {
            this.scene = scene;
        }

        public Integer getSource() {
            return source;
        }

        public void setSource(Integer source) {
            this.source = source;
        }
    }

    class WeChatGetproductrestrictedinfoRespDataRestrictedInfoList {
        /**
         * 商品ID
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 受限场景列表（同场景多来源保留全部条目）
         */
        @JsonProperty("scene_info")
        private List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoListSceneInfo> sceneInfo;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoListSceneInfo> getSceneInfo() {
            return sceneInfo;
        }

        public void setSceneInfo(List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoListSceneInfo> sceneInfo) {
            this.sceneInfo = sceneInfo;
        }
    }

    class WeChatGetproductrestrictedinfoRespData {
        /**
         * 商品受限信息列表，按请求 product_ids 顺序对齐；缺失的 prod
         * uct_id 不在列表中
         */
        @JsonProperty("restricted_info_list")
        private List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoList> restrictedInfoList;

        public List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoList> getRestrictedInfoList() {
            return restrictedInfoList;
        }

        public void setRestrictedInfoList(List<WeChatGetproductrestrictedinfoRespDataRestrictedInfoList> restrictedInfoList) {
            this.restrictedInfoList = restrictedInfoList;
        }
    }

    class WeChatGetproductrestrictedinfoResp extends WeChatBaseResp {
        /**
         * -
         */
        @JsonProperty("data")
        private WeChatGetproductrestrictedinfoRespData data;

        public WeChatGetproductrestrictedinfoRespData getData() {
            return data;
        }

        public void setData(WeChatGetproductrestrictedinfoRespData data) {
            this.data = data;
        }
    }
}
