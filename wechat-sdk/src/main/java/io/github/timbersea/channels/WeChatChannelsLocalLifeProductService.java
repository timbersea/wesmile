package io.github.timbersea.channels;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 视频号 - 商家管理商品接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/channels/api/index.md">https://developers.weixin.qq.com/doc/channels/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatChannelsLocalLifeProductService {

    /**
     * 添加团购优惠
     * 接口英文名：addlocalproduct
     * 通过本接口可以创建本地团购优惠。创接口不支持直接设置库存，请在创建完成后调用库存管理接口进行设置。
     */
    @POST("channels/ec/product/locallife/add")
    WeChatAddlocalproductResp addlocalproduct(
            @Body WeChatAddlocalproductReq req);

    /**
     * 上架商品
     * 接口英文名：listingproduct
     * 添加或者团购优惠后，可以调用本接口进行提审，审核通过后会自动上架商品，并覆盖旧的在线版本。
     */
    @POST("channels/ec/product/listing")
    WeChatListingproductResp listingproduct(
            @Body WeChatListingproductReq req);

    /**
     * 撤回商品审核
     * 接口英文名：cancelauditproduct
     * 添加团购优惠/更新团购优惠后，如平台未审核，商家可调用本接口撤回审核。平台撤销审核成功后，将通过「团购优惠审核回调」接口通知商家。
     */
    @POST("channels/ec/product/audit/cancel")
    WeChatCancelauditproductResp cancelauditproduct(
            @Body WeChatCancelauditproductReq req);

    /**
     * 查询团购优惠列表
     * 接口英文名：getlocalproductlist
     * 查询团购优惠列表
     */
    @POST("channels/ec/product/locallife/list/get")
    WeChatGetlocalproductlistResp getlocalproductlist(
            @Body WeChatGetlocalproductlistReq req);

    /**
     * 查询团购优惠详情
     * 接口英文名：getlocalproduct
     * 查询团购优惠详情
     */
    @POST("channels/ec/product/locallife/get")
    WeChatGetlocalproductResp getlocalproduct(
            @Body WeChatGetlocalproductReq req);

    /**
     * 免审更新团购优惠
     * 接口英文名：updatelocalauditfree
     * 针对已上线的本地团购优惠，通过本接口可以进行免审核更新。更新成功后，将通过「团购优惠更新回调」接口通知商家
     */
    @POST("channels/ec/product/locallife/auditfree")
    WeChatUpdatelocalauditfreeResp updatelocalauditfree(
            @Body WeChatUpdatelocalauditfreeReq req);

    /**
     * 更新团购优惠
     * 接口英文名：updatelocalproduct
     * 更新成功后，将通过「团购优惠更新回调」接口通知商家
     */
    @POST("channels/ec/product/locallife/update")
    WeChatUpdatelocalproductResp updatelocalproduct(
            @Body WeChatUpdatelocalproductReq req);

    /**
     * 下架商品
     * 接口英文名：delistingproduct
     * 针对上架中的团购优惠，可调用本接口下架，下架后用户无法购买。下架成功后，将通过「团购优惠上下架回调」接口通知商家。
     */
    @POST("channels/ec/product/delisting")
    WeChatDelistingproductResp delistingproduct(
            @Body WeChatDelistingproductReq req);

    /**
     * 删除商品
     * 接口英文名：deleteproduct
     * 删除团购优惠
     */
    @POST("channels/ec/product/delete")
    WeChatDeleteproductResp deleteproduct(
            @Body WeChatDeleteproductReq req);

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

    class WeChatAddlocalproductReqProductQuaInfos {
        /**
         * 商品资质id，对应获取类目信息中的字段product_qua_list[].qua
         * _id
         * 非必填
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 商品资质图片列表（单个商品资质id下，最多10张）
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

    class WeChatAddlocalproductReq {
        /**
         * 外部系统id，只作为商品字段存储，不用做索引。通常为商家侧的
         * 商品id，商家需自动维护好out_product_id和平台侧生成的produc
         * t_id之间对应关系
         * 非必填
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 券类型。1. 代金券；2. 兑换券；3. 次卡。创建后不支持修改
         */
        @JsonProperty("product_type")
        private Integer productType;
        /**
         * 名称（最少3字符，最多60字符），中文文字/英文字母/数字，都
         * 各算1个有效字符数，且不得仅为数字或英文，不得含非法字符，
         * 允许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）\-_——
         * =+[\]\\【】、{}|｜;'；’:"：‘“”,./，。、<>?《》？°C\\u
         * 00A0\\u0020\\u3000\\u03B2\\u2764\\u3010\\u3011\\u300E\\u30
         * 0F\\u25C6，最多60字符。 合规商品标题举例： 1.糖醋排骨【预
         * 订价10元】； 2.CheddarCheese切达干酪； 3.百岁山天然矿泉水1
         * L*15瓶。 不合规商品标题举例： 1.正宗五指毛桃根√； 2.Class
         * ic Whole Wheat； 3.便携式折叠扇第Ⅲ代； 4.iPhone 13； 5.Ma
         * c999
         */
        @JsonProperty("product_name")
        private String productName;
        /**
         * 三级类目id，通过接口[获取所有的类目
         */
        @JsonProperty("category_id")
        private String categoryId;
        /**
         * 品牌id，店铺可用接口通过[[获取生效中的品牌资质列表
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 主图。必使用接口[上传图片
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 商品资质列表，所创建的商品需核验其他资质时填入（如酒店房间
         * 含早餐）；资质列表可参考获取类目信息中的字段product_qua_li
         * st
         * 非必填
         */
        @JsonProperty("product_qua_infos")
        private WeChatAddlocalproductReqProductQuaInfos productQuaInfos;
        /**
         * 核销跳转出口。订单详情用户可前往小程序核销。 如小程序核销
         * 流程无法满足体验规范的商家，将予以断播处罚
         * 非必填
         */
        @JsonProperty("verify_page")
        private String verifyPage;
        /**
         * 是否支持到店核销。1. 支持；0. 不支持。不填则默认1.支持。当
         * 选择0.不支持时，订单页面将不展示核销二维码，且必须填写veri
         * fy_page参数
         * 非必填
         */
        @JsonProperty("verify_at_store")
        private Integer verifyAtStore;
        /**
         * 1. 平台生成；2. 商家预存code，用户支付成功后平台发放。创建
         * 后不支持修改
         */
        @JsonProperty("code_source_type")
        private Integer codeSourceType;
        /**
         * 商品属性kv，具体字段参照团购商品结构体定义【代金券属性KV】
         * 或者【兑换券属性KV】小节
         */
        @JsonProperty("attr_kv_map")
        private String attrKvMap;
        /**
         * 售卖单元，本接口不支持直接设置库存，请调用修改团购优惠库存
         * 的接口设置库存
         */
        @JsonProperty("skus")
        private List<String> skus;

        public String getOutProductId() {
            return outProductId;
        }

        public void setOutProductId(String outProductId) {
            this.outProductId = outProductId;
        }

        public Integer getProductType() {
            return productType;
        }

        public void setProductType(Integer productType) {
            this.productType = productType;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatAddlocalproductReqProductQuaInfos getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(WeChatAddlocalproductReqProductQuaInfos productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }

        public String getVerifyPage() {
            return verifyPage;
        }

        public void setVerifyPage(String verifyPage) {
            this.verifyPage = verifyPage;
        }

        public Integer getVerifyAtStore() {
            return verifyAtStore;
        }

        public void setVerifyAtStore(Integer verifyAtStore) {
            this.verifyAtStore = verifyAtStore;
        }

        public Integer getCodeSourceType() {
            return codeSourceType;
        }

        public void setCodeSourceType(Integer codeSourceType) {
            this.codeSourceType = codeSourceType;
        }

        public String getAttrKvMap() {
            return attrKvMap;
        }

        public void setAttrKvMap(String attrKvMap) {
            this.attrKvMap = attrKvMap;
        }

        public List<String> getSkus() {
            return skus;
        }

        public void setSkus(List<String> skus) {
            this.skus = skus;
        }
    }

    class WeChatAddlocalproductRespData {
        /**
         * 平台生成的商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 和请求参数中的 sku列表顺序保持一致
         */
        @JsonProperty("sku_ids")
        private List<Integer> skuIds;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public List<Integer> getSkuIds() {
            return skuIds;
        }

        public void setSkuIds(List<Integer> skuIds) {
            this.skuIds = skuIds;
        }
    }

    class WeChatAddlocalproductResp extends WeChatBaseResp {
        /**
         * data
         */
        @JsonProperty("data")
        private WeChatAddlocalproductRespData data;

        public WeChatAddlocalproductRespData getData() {
            return data;
        }

        public void setData(WeChatAddlocalproductRespData data) {
            this.data = data;
        }
    }

    class WeChatListingproductReq {
        /**
         * 平台生成的 id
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

    class WeChatCancelauditproductReq {
        /**
         * 平台生成的 id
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

    class WeChatGetlocalproductlistReq {
        /**
         * 商品状态，不填默认拉全部商品（不包含回收站）
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 每页数量（默认10，不超过30）
         * 非必填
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

    class WeChatGetlocalproductlistResp extends WeChatBaseResp {
        /**
         * 商品id列表
         */
        @JsonProperty("product_ids")
        private List<Integer> productIds;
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

    class WeChatGetlocalproductReq {
        /**
         * 平台生成的id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 默认取1。1:获取线上数据, 2:获取草稿数据, 3:同时获取线上和
         * 草稿数据（注意：上架过的商品才有线上数据）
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

    class WeChatGetlocalproductRespOnlineDataVerifyPage {
        /**
         * 小程序appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序path
         */
        @JsonProperty("path")
        private String path;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }
    }

    class WeChatGetlocalproductRespOnlineDataAttrKvMap {
        /**
         * 有效期规则。过期自动下架
         */
        @JsonProperty("use_date_rule")
        private String useDateRule;
        /**
         * 【兑换券专属属性】兑换套餐门市价，单位分，只 (非实际售价)
         * ，门市价与子套餐价格二选一填写 价且门市价>售卖价时，原价展
         * 示为门市价。次 不生效。
         */
        @JsonProperty("total_price")
        private String totalPrice;
        /**
         * 可用门店说明，最多支持100字。示例:全国门店除机场店外可用
         */
        @JsonProperty("available_store_desc")
        private String availableStoreDesc;
        /**
         * 全天/仅指定时间可用;时间段
         */
        @JsonProperty("use_time")
        private String useTime;
        /**
         * 不可使用日期，指定周几不可用
         */
        @JsonProperty("exclusive date")
        private String exclusiveDate;
        /**
         * 代金券面额，向用户展示，不作为核销规则校验
         */
        @JsonProperty("voucher_amount")
        private String voucherAmount;
        /**
         * 当商品一级类目为“餐饮”时必填。一级类目非“餐饮”时，传入
         * 该参数无效
         */
        @JsonProperty("bring_out_type")
        private Integer bringOutType;
        /**
         * 是否需要预约;提前X天;提前X小时
         */
        @JsonProperty("appointment")
        private Integer appointment;
        /**
         * 单用户购买限制
         */
        @JsonProperty("limit_buy_rule")
        private String limitBuyRule;
        /**
         * 单笔订单限购数量，取值范围0-25，传0表示不限制，默认限制为
         * 平台最大值25。
         */
        @JsonProperty("order_limit_num")
        private Integer orderLimitNum;
        /**
         * 支持本地商家录入其他文本规则，最多支持1,000字，\\\n进行换
         * 行
         */
        @JsonProperty("additional_rule")
        private String additionalRule;
        /**
         * 是否需要用户手机号；1-是，则用户下单时候需填入手机号，才可
         * 发起支付0-否，则不需要填写手机号，后续订单信息中不会有用户
         * 手机号。默认值为0-否。
         */
        @JsonProperty("need_phone_num")
        private Integer needPhoneNum;
        /**
         * 结算对象。1. 支持核销后结算至总部（一期不支持门店）
         */
        @JsonProperty("settle_type")
        private Integer settleType;
        /**
         * -
         */
        @JsonProperty("refund_policy")
        private Integer refundPolicy;
        /**
         * 优惠券详情图片，最多10张，图片尺寸推荐3:2
         */
        @JsonProperty("detail_imgs")
        private String detailImgs;
        /**
         * 套餐内容，最多包含10个子套餐分组
         */
        @JsonProperty("set_meals")
        private String setMeals;

        public String getUseDateRule() {
            return useDateRule;
        }

        public void setUseDateRule(String useDateRule) {
            this.useDateRule = useDateRule;
        }

        public String getTotalPrice() {
            return totalPrice;
        }

        public void setTotalPrice(String totalPrice) {
            this.totalPrice = totalPrice;
        }

        public String getAvailableStoreDesc() {
            return availableStoreDesc;
        }

        public void setAvailableStoreDesc(String availableStoreDesc) {
            this.availableStoreDesc = availableStoreDesc;
        }

        public String getUseTime() {
            return useTime;
        }

        public void setUseTime(String useTime) {
            this.useTime = useTime;
        }

        public String getExclusiveDate() {
            return exclusiveDate;
        }

        public void setExclusiveDate(String exclusiveDate) {
            this.exclusiveDate = exclusiveDate;
        }

        public String getVoucherAmount() {
            return voucherAmount;
        }

        public void setVoucherAmount(String voucherAmount) {
            this.voucherAmount = voucherAmount;
        }

        public Integer getBringOutType() {
            return bringOutType;
        }

        public void setBringOutType(Integer bringOutType) {
            this.bringOutType = bringOutType;
        }

        public Integer getAppointment() {
            return appointment;
        }

        public void setAppointment(Integer appointment) {
            this.appointment = appointment;
        }

        public String getLimitBuyRule() {
            return limitBuyRule;
        }

        public void setLimitBuyRule(String limitBuyRule) {
            this.limitBuyRule = limitBuyRule;
        }

        public Integer getOrderLimitNum() {
            return orderLimitNum;
        }

        public void setOrderLimitNum(Integer orderLimitNum) {
            this.orderLimitNum = orderLimitNum;
        }

        public String getAdditionalRule() {
            return additionalRule;
        }

        public void setAdditionalRule(String additionalRule) {
            this.additionalRule = additionalRule;
        }

        public Integer getNeedPhoneNum() {
            return needPhoneNum;
        }

        public void setNeedPhoneNum(Integer needPhoneNum) {
            this.needPhoneNum = needPhoneNum;
        }

        public Integer getSettleType() {
            return settleType;
        }

        public void setSettleType(Integer settleType) {
            this.settleType = settleType;
        }

        public Integer getRefundPolicy() {
            return refundPolicy;
        }

        public void setRefundPolicy(Integer refundPolicy) {
            this.refundPolicy = refundPolicy;
        }

        public String getDetailImgs() {
            return detailImgs;
        }

        public void setDetailImgs(String detailImgs) {
            this.detailImgs = detailImgs;
        }

        public String getSetMeals() {
            return setMeals;
        }

        public void setSetMeals(String setMeals) {
            this.setMeals = setMeals;
        }
    }

    class WeChatGetlocalproductRespOnlineDataAuditResult {
        /**
         * 审核状态: 1. 等待审核中 2.审核失败 3.审核成功
         */
        @JsonProperty("audit_status")
        private Integer auditStatus;
        /**
         * 审核失败时表示失败原因
         */
        @JsonProperty("audit_reason")
        private String auditReason;

        public Integer getAuditStatus() {
            return auditStatus;
        }

        public void setAuditStatus(Integer auditStatus) {
            this.auditStatus = auditStatus;
        }

        public String getAuditReason() {
            return auditReason;
        }

        public void setAuditReason(String auditReason) {
            this.auditReason = auditReason;
        }
    }

    class WeChatGetlocalproductRespOnlineDataProductQuaInfos {
        /**
         * 商品资质id，可参考获取类目信息
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 商品资质图片列表（单个商品资质id下，最多10张）；必使用接口
         * 上传图片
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

    class WeChatGetlocalproductRespOnlineData {
        /**
         * 平台生成的id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 外部系统id，只作为商品字段存储，不用做索引。通常为商家侧的
         * 商品id，商家需自动维护好out_product_id和平台侧生成的produc
         * t_id之间对应关系。
         */
        @JsonProperty("out_product_id")
        private String outProductId;
        /**
         * 券类型。1. 代金券；2. 兑换券；3. 次卡
         */
        @JsonProperty("product_type")
        private Integer productType;
        /**
         * 名称
         */
        @JsonProperty("product_name")
        private String productName;
        /**
         * 三级类目id
         */
        @JsonProperty("category_id")
        private Integer categoryId;
        /**
         * 品牌id
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 主图
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 核销跳转出口
         */
        @JsonProperty("verify_page")
        private WeChatGetlocalproductRespOnlineDataVerifyPage verifyPage;
        /**
         * 1. 平台生成；2. 商家自定义；3. 发券实时传code （实时发券模
         * 式暂不开放）
         */
        @JsonProperty("code_source_type")
        private Integer codeSourceType;
        /**
         * 商品属性KV
         */
        @JsonProperty("attr_kv_map")
        private WeChatGetlocalproductRespOnlineDataAttrKvMap attrKvMap;
        /**
         * 商品草稿状态，具体枚举值参考下文
         */
        @JsonProperty("draft_status")
        private Integer draftStatus;
        /**
         * 商品线上状态，具体枚举值参考下文
         */
        @JsonProperty("online_status")
        private Integer onlineStatus;
        /**
         * 商品审核结果
         */
        @JsonProperty("audit_result")
        private WeChatGetlocalproductRespOnlineDataAuditResult auditResult;
        /**
         * 是否支持到店核销。1. 支持，0. 不支持。默认1.支持。当选择0.
         * 不支持时，订单页面将不展示核销二维码，且必须填写verify_pag
         * e参数。
         */
        @JsonProperty("verify_at_store")
        private Integer verifyAtStore;
        /**
         * 商品资质列表，所创建的商品需核验其他资质时填入（如酒店房间
         * 含早餐）； 资质列表可参考获取类目信息
         */
        @JsonProperty("product_qua_infos")
        private List<WeChatGetlocalproductRespOnlineDataProductQuaInfos> productQuaInfos;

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

        public Integer getProductType() {
            return productType;
        }

        public void setProductType(Integer productType) {
            this.productType = productType;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatGetlocalproductRespOnlineDataVerifyPage getVerifyPage() {
            return verifyPage;
        }

        public void setVerifyPage(WeChatGetlocalproductRespOnlineDataVerifyPage verifyPage) {
            this.verifyPage = verifyPage;
        }

        public Integer getCodeSourceType() {
            return codeSourceType;
        }

        public void setCodeSourceType(Integer codeSourceType) {
            this.codeSourceType = codeSourceType;
        }

        public WeChatGetlocalproductRespOnlineDataAttrKvMap getAttrKvMap() {
            return attrKvMap;
        }

        public void setAttrKvMap(WeChatGetlocalproductRespOnlineDataAttrKvMap attrKvMap) {
            this.attrKvMap = attrKvMap;
        }

        public Integer getDraftStatus() {
            return draftStatus;
        }

        public void setDraftStatus(Integer draftStatus) {
            this.draftStatus = draftStatus;
        }

        public Integer getOnlineStatus() {
            return onlineStatus;
        }

        public void setOnlineStatus(Integer onlineStatus) {
            this.onlineStatus = onlineStatus;
        }

        public WeChatGetlocalproductRespOnlineDataAuditResult getAuditResult() {
            return auditResult;
        }

        public void setAuditResult(WeChatGetlocalproductRespOnlineDataAuditResult auditResult) {
            this.auditResult = auditResult;
        }

        public Integer getVerifyAtStore() {
            return verifyAtStore;
        }

        public void setVerifyAtStore(Integer verifyAtStore) {
            this.verifyAtStore = verifyAtStore;
        }

        public List<WeChatGetlocalproductRespOnlineDataProductQuaInfos> getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(List<WeChatGetlocalproductRespOnlineDataProductQuaInfos> productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }
    }

    class WeChatGetlocalproductResp extends WeChatBaseResp {
        /**
         * 商品线上数据，入参data_type==2时不返回该字段；入参data_typ
         * e==3且商品从未上架过，不返回该字段
         */
        @JsonProperty("online_data")
        private WeChatGetlocalproductRespOnlineData onlineData;
        /**
         * 商品草稿数据，入参data_type==1时不返回该字段
         */
        @JsonProperty("draft_data")
        private Object draftData;

        public WeChatGetlocalproductRespOnlineData getOnlineData() {
            return onlineData;
        }

        public void setOnlineData(WeChatGetlocalproductRespOnlineData onlineData) {
            this.onlineData = onlineData;
        }

        public Object getDraftData() {
            return draftData;
        }

        public void setDraftData(Object draftData) {
            this.draftData = draftData;
        }
    }

    class WeChatUpdatelocalauditfreeReqSkus {
        /**
         * 平台自动生成的sku_id，更新时必须填写本参数。
         */
        @JsonProperty("sku_id")
        private String skuId;
        /**
         * 实际售卖价格，单位分
         */
        @JsonProperty("sale_price")
        private Integer salePrice;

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
    }

    class WeChatUpdatelocalauditfreeReq {
        /**
         * 平台生成的id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 售卖单元，更新时sku_id为必填项。本接口不支持直接设置库存数
         * 量，请调用修改团购优惠库存的接口设置库存数量
         */
        @JsonProperty("skus")
        private WeChatUpdatelocalauditfreeReqSkus skus;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public WeChatUpdatelocalauditfreeReqSkus getSkus() {
            return skus;
        }

        public void setSkus(WeChatUpdatelocalauditfreeReqSkus skus) {
            this.skus = skus;
        }
    }

    class WeChatUpdatelocalauditfreeResp extends WeChatBaseResp {
    }

    class WeChatUpdatelocalproductReqProductQuaInfos {
        /**
         * 商品资质id，可参考获取类目信息接口中的product_qua_list[].q
         * ua_id字段
         * 非必填
         */
        @JsonProperty("qua_id")
        private String quaId;
        /**
         * 商品资质图片列表（单个商品资质id下，最多10张）； 必使用接
         * 口上传图片上传图片（参数resp_type=1），并将返回的img_url填
         * 入此处，不接受其他任何格式的图片url。若url曾经做过转换（ u
         * rl前缀为mmecimage.cn/p/），则可以直接提交。
         * 非必填
         */
        @JsonProperty("qua_url")
        private List<String> quaUrl;

        public String getQuaId() {
            return quaId;
        }

        public void setQuaId(String quaId) {
            this.quaId = quaId;
        }

        public List<String> getQuaUrl() {
            return quaUrl;
        }

        public void setQuaUrl(List<String> quaUrl) {
            this.quaUrl = quaUrl;
        }
    }

    class WeChatUpdatelocalproductReq {
        /**
         * 平台生成的id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 券类型。1. 代金券；2. 兑换券；3. 次卡。创建后不支持修改。
         */
        @JsonProperty("product_type")
        private Integer productType;
        /**
         * 名称（最少3字符，最多60字符），中文文字/英文字母/数字，都
         * 各算1个有效字符数，且不得仅为数字或英文，不得含非法字符，
         * 允许的特殊字符集为：·~～!@#$%^&()！@#￥%……&*（）\-_——
         * =+[\]\\【】、{}|｜;'；’:"：‘“”,./，。、<>?《》？°C\\u
         * 00A0\\u0020\\u3000\\u03B2\\u2764\\u3010\\u3011\\u300E\\u30
         * 0F\\u25C6，最多60字符。 合规商品标题举例： 1.糖醋排骨【预
         * 订价10元】； 2.CheddarCheese切达干酪； 3.百岁山天然矿泉水1
         * L*15瓶。 不合规商品标题举例： 1.正宗五指毛桃根√； 2.Class
         * ic Whole Wheat； 3.便携式折叠扇第Ⅲ代； 4.iPhone 13； 5.Ma
         * c999
         */
        @JsonProperty("product_name")
        private String productName;
        /**
         * 三级类目id，通过接口[获取所有的类目
         */
        @JsonProperty("category_id")
        private String categoryId;
        /**
         * 品牌id，店铺可用接口通过[获取生效中的品牌资质列表
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 主图。必使用接口[上传图片
         */
        @JsonProperty("head_imgs")
        private List<String> headImgs;
        /**
         * 商品资质列表，所创建的商品需核验其他资质时填入（如酒店房间
         * 含早餐）；资质列表可参考获取类目信息中的参数product_qua_li
         * st
         * 非必填
         */
        @JsonProperty("product_qua_infos")
        private WeChatUpdatelocalproductReqProductQuaInfos productQuaInfos;
        /**
         * 核销跳转出口，订单详情页可跳转至商家小程序核销
         * 非必填
         */
        @JsonProperty("verify_page")
        private String verifyPage;
        /**
         * 是否支持到店核销。1. 支持，0. 不支持。默认1.支持。当选择0.
         * 不支持时，订单页面将不展示核销二维码，且必须填写verify_pag
         * e参数。
         * 非必填
         */
        @JsonProperty("verify_at_store")
        private Integer verifyAtStore;
        /**
         * 1. 平台生成；2. 商家自定义；3. 发券实时传code （实时发券模
         * 式暂不开放） 。创建后不支持修改。
         */
        @JsonProperty("code_source_type")
        private Integer codeSourceType;
        /**
         * 商品属性kv，具体字段参照结构体定义【代金券属性KV】或者【兑
         * 换券属性KV】小节
         */
        @JsonProperty("attr_kv_map")
        private String attrKvMap;
        /**
         * 售卖单元，更新时sku_id为必填项。本接口不支持直接设置库存数
         * 量，请调用修改团购优惠库存的接口设置库存数量。
         */
        @JsonProperty("skus")
        private List<String> skus;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getProductType() {
            return productType;
        }

        public void setProductType(Integer productType) {
            this.productType = productType;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public List<String> getHeadImgs() {
            return headImgs;
        }

        public void setHeadImgs(List<String> headImgs) {
            this.headImgs = headImgs;
        }

        public WeChatUpdatelocalproductReqProductQuaInfos getProductQuaInfos() {
            return productQuaInfos;
        }

        public void setProductQuaInfos(WeChatUpdatelocalproductReqProductQuaInfos productQuaInfos) {
            this.productQuaInfos = productQuaInfos;
        }

        public String getVerifyPage() {
            return verifyPage;
        }

        public void setVerifyPage(String verifyPage) {
            this.verifyPage = verifyPage;
        }

        public Integer getVerifyAtStore() {
            return verifyAtStore;
        }

        public void setVerifyAtStore(Integer verifyAtStore) {
            this.verifyAtStore = verifyAtStore;
        }

        public Integer getCodeSourceType() {
            return codeSourceType;
        }

        public void setCodeSourceType(Integer codeSourceType) {
            this.codeSourceType = codeSourceType;
        }

        public String getAttrKvMap() {
            return attrKvMap;
        }

        public void setAttrKvMap(String attrKvMap) {
            this.attrKvMap = attrKvMap;
        }

        public List<String> getSkus() {
            return skus;
        }

        public void setSkus(List<String> skus) {
            this.skus = skus;
        }
    }

    class WeChatUpdatelocalproductResp extends WeChatBaseResp {
    }

    class WeChatDelistingproductReq {
        /**
         * 平台生成的 id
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

    class WeChatDeleteproductReq {
        /**
         * 平台生成的 id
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
}
