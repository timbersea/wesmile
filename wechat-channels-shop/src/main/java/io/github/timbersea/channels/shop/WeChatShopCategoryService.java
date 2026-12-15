package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 类目管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopCategoryService {

    /**
     * 获取所有类目
     * 接口英文名：getallcategory
     * 可通过该接口获取全部的类目信息、类目的资质信息、商品资质信息。 此接口新增cats_v2字段支持新类目树，详见返回参数。新旧目录树差异请参阅 [新旧类目差异说明]
     * (/doc/store/shop/guide/catalog/old_and_new_categories)
     */
    @POST("shop/ec/category/all")
    WeChatGetallcategoryResp getallcategory();

    /**
     * 获取类目信息
     * 接口英文名：getcategorydetail
     * 可通过该接口根据叶子类目ID（品类）获取类目的相关信息。
     */
    @POST("shop/ec/category/detail")
    WeChatGetcategorydetailResp getcategorydetail(
            @Body WeChatGetcategorydetailReq req);

    /**
     * 申请类目
     * 接口英文名：addcategory
     * 可通过该接口上传类目资质 此接口新增cats_v2字段支持新类目树，详见返回参数。新旧目录树差异请参阅 [新旧类目差异说明]
     * (/doc/store/shop/guide/catalog/old_and_new_categories) 相关事件通知：[类目审核结果通知]
     * (/doc/store/shop/notify/category_callback/ProductCategoryAudit)
     */
    @POST("channels/ec/category/add")
    WeChatAddcategoryResp addcategory(
            @Body WeChatAddcategoryReq req);

    /**
     * 获取店铺的类目审核单列表
     * 接口英文名：getbizcatflowlist
     * 获取店铺的类目审核单列表
     */
    @POST("shop/ec/category/getbizcatflowlist")
    WeChatGetbizcatflowlistResp getbizcatflowlist(
            @Body WeChatGetbizcatflowlistReq req);

    /**
     * 获取店铺的类目审核单详情
     * 接口英文名：getbizcatflowdetail
     * 获取店铺的类目审核单详情 相关事件通知：[类目审核结果通知](/doc/store/shop/notify/category_callback/ProductCategoryAudit)
     */
    @POST("shop/ec/category/getbizcatflowdetail")
    WeChatGetbizcatflowdetailResp getbizcatflowdetail(
            @Body WeChatGetbizcatflowdetailReq req);

    /**
     * 获取店铺的类目权限列表
     * 接口英文名：getcategoryrelationlist
     * 获取店铺的类目权限列表
     */
    @POST("shop/ec/category/get_category_relation_list")
    WeChatGetcategoryrelationlistResp getcategoryrelationlist(
            @Body WeChatGetcategoryrelationlistReq req);

    /**
     * 获取店铺的类目权限详情
     * 接口英文名：getcategoryrelationdetail
     * 通过类目 ID 获取店铺在该类目下的权限详情，包含审核材料、生效/失效时间和失效原因。
     */
    @POST("shop/ec/category/get_category_relation_detail")
    WeChatGetcategoryrelationdetailResp getcategoryrelationdetail(
            @Body WeChatGetcategoryrelationdetailReq req);

    /**
     * 撤销类目审核
     * 接口英文名：cancelauditcategory
     * 该接口可通过审核id来对类目的审核进行撤销 相关事件通知：[类目审核结果通知](/doc/store/shop/notify/category_callback/ProductCategoryAudit)
     */
    @POST("shop/ec/category/audit/cancel")
    WeChatCancelauditcategoryResp cancelauditcategory(
            @Body WeChatCancelauditcategoryReq req);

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

    class WeChatGetallcategoryRespCatsCatAndQuaCat {
        /**
         * 类目ID
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 父类目ID
         */
        @JsonProperty("f_cat_id")
        private Integer fCatId;
        /**
         * 类目等级
         */
        @JsonProperty("level")
        private Integer level;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getFCatId() {
            return fCatId;
        }

        public void setFCatId(Integer fCatId) {
            this.fCatId = fCatId;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseListLicenseFieldList {
        /**
         * 填写字段类型，详见field_key枚举
         */
        @JsonProperty("field_key")
        private String fieldKey;
        /**
         * 填写字段名称
         */
        @JsonProperty("field_name")
        private String fieldName;
        /**
         * 字段正则要求
         */
        @JsonProperty("info")
        private String info;
        /**
         * 是否必填
         */
        @JsonProperty("is_necessary")
        private Integer isNecessary;

        public String getFieldKey() {
            return fieldKey;
        }

        public void setFieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
        }

        public String getFieldName() {
            return fieldName;
        }

        public void setFieldName(String fieldName) {
            this.fieldName = fieldName;
        }

        public String getInfo() {
            return info;
        }

        public void setInfo(String info) {
            this.info = info;
        }

        public Integer getIsNecessary() {
            return isNecessary;
        }

        public void setIsNecessary(Integer isNecessary) {
            this.isNecessary = isNecessary;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseList {
        /**
         * 证照id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 证照名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 是否必填
         */
        @JsonProperty("is_necessary")
        private Integer isNecessary;
        /**
         * 填写字段
         */
        @JsonProperty("license_field_list")
        private List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseListLicenseFieldList> licenseFieldList;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getIsNecessary() {
            return isNecessary;
        }

        public void setIsNecessary(Integer isNecessary) {
            this.isNecessary = isNecessary;
        }

        public List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseListLicenseFieldList> getLicenseFieldList() {
            return licenseFieldList;
        }

        public void setLicenseFieldList(List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseListLicenseFieldList> licenseFieldList) {
            this.licenseFieldList = licenseFieldList;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupList {
        /**
         * 证照组id，证照组内的证照选一个填写提交即可
         */
        @JsonProperty("license_group_id")
        private Integer licenseGroupId;
        /**
         * 是否必填
         */
        @JsonProperty("is_necessary")
        private Integer isNecessary;
        /**
         * 证照组说明
         */
        @JsonProperty("busi_license_desc")
        private String busiLicenseDesc;
        /**
         * 证照列表
         */
        @JsonProperty("license_list")
        private List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseList> licenseList;

        public Integer getLicenseGroupId() {
            return licenseGroupId;
        }

        public void setLicenseGroupId(Integer licenseGroupId) {
            this.licenseGroupId = licenseGroupId;
        }

        public Integer getIsNecessary() {
            return isNecessary;
        }

        public void setIsNecessary(Integer isNecessary) {
            this.isNecessary = isNecessary;
        }

        public String getBusiLicenseDesc() {
            return busiLicenseDesc;
        }

        public void setBusiLicenseDesc(String busiLicenseDesc) {
            this.busiLicenseDesc = busiLicenseDesc;
        }

        public List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseList> getLicenseList() {
            return licenseList;
        }

        public void setLicenseList(List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupListLicenseList> licenseList) {
            this.licenseList = licenseList;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 该类目申请的时候是否一定要提交资质
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;
        /**
         * 证照信息
         */
        @JsonProperty("cert_group_list")
        private List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupList> certGroupList;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }

        public List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupList> getCertGroupList() {
            return certGroupList;
        }

        public void setCertGroupList(List<WeChatGetallcategoryRespCatsCatAndQuaQuaCertGroupList> certGroupList) {
            this.certGroupList = certGroupList;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaProductQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaBrandQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQuaProductQuaList {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质的描述信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;
        /**
         * 资质名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetallcategoryRespCatsCatAndQua {
        /**
         * 类目详情
         */
        @JsonProperty("cat")
        private WeChatGetallcategoryRespCatsCatAndQuaCat cat;
        /**
         * 资质详情
         */
        @JsonProperty("qua")
        private WeChatGetallcategoryRespCatsCatAndQuaQua qua;
        /**
         * 商品资质信息，将废弃，使用product_qua_list代替
         */
        @JsonProperty("product_qua")
        private WeChatGetallcategoryRespCatsCatAndQuaProductQua productQua;
        /**
         * 品牌资质信息
         */
        @JsonProperty("brand_qua")
        private WeChatGetallcategoryRespCatsCatAndQuaBrandQua brandQua;
        /**
         * 商品资质列表，替代product_qua
         */
        @JsonProperty("product_qua_list")
        private List<WeChatGetallcategoryRespCatsCatAndQuaProductQuaList> productQuaList;
        /**
         * 放心买必须打开坏损包赔
         */
        @JsonProperty("is_confidence_require_bad_must_pay")
        private Boolean isConfidenceRequireBadMustPay;

        public WeChatGetallcategoryRespCatsCatAndQuaCat getCat() {
            return cat;
        }

        public void setCat(WeChatGetallcategoryRespCatsCatAndQuaCat cat) {
            this.cat = cat;
        }

        public WeChatGetallcategoryRespCatsCatAndQuaQua getQua() {
            return qua;
        }

        public void setQua(WeChatGetallcategoryRespCatsCatAndQuaQua qua) {
            this.qua = qua;
        }

        public WeChatGetallcategoryRespCatsCatAndQuaProductQua getProductQua() {
            return productQua;
        }

        public void setProductQua(WeChatGetallcategoryRespCatsCatAndQuaProductQua productQua) {
            this.productQua = productQua;
        }

        public WeChatGetallcategoryRespCatsCatAndQuaBrandQua getBrandQua() {
            return brandQua;
        }

        public void setBrandQua(WeChatGetallcategoryRespCatsCatAndQuaBrandQua brandQua) {
            this.brandQua = brandQua;
        }

        public List<WeChatGetallcategoryRespCatsCatAndQuaProductQuaList> getProductQuaList() {
            return productQuaList;
        }

        public void setProductQuaList(List<WeChatGetallcategoryRespCatsCatAndQuaProductQuaList> productQuaList) {
            this.productQuaList = productQuaList;
        }

        public Boolean getIsConfidenceRequireBadMustPay() {
            return isConfidenceRequireBadMustPay;
        }

        public void setIsConfidenceRequireBadMustPay(Boolean isConfidenceRequireBadMustPay) {
            this.isConfidenceRequireBadMustPay = isConfidenceRequireBadMustPay;
        }
    }

    class WeChatGetallcategoryRespCats {
        /**
         * 类目数据
         */
        @JsonProperty("cat_and_qua")
        private List<WeChatGetallcategoryRespCatsCatAndQua> catAndQua;

        public List<WeChatGetallcategoryRespCatsCatAndQua> getCatAndQua() {
            return catAndQua;
        }

        public void setCatAndQua(List<WeChatGetallcategoryRespCatsCatAndQua> catAndQua) {
            this.catAndQua = catAndQua;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQuaCat {
        /**
         * 类目ID
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 父类目ID
         */
        @JsonProperty("f_cat_id")
        private Integer fCatId;
        /**
         * 类目等级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 是否为叶子类目（品类）
         */
        @JsonProperty("leaf")
        private Boolean leaf;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getFCatId() {
            return fCatId;
        }

        public void setFCatId(Integer fCatId) {
            this.fCatId = fCatId;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Boolean getLeaf() {
            return leaf;
        }

        public void setLeaf(Boolean leaf) {
            this.leaf = leaf;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQuaQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 该类目申请的时候是否一定要提交资质
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQuaProductQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQuaBrandQua {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQuaProductQuaList {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质的描述信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 申请此类目时是否必须提交资质证明
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;
        /**
         * 资质名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetallcategoryRespCatsV2CatAndQua {
        /**
         * 类目详情
         */
        @JsonProperty("cat")
        private WeChatGetallcategoryRespCatsV2CatAndQuaCat cat;
        /**
         * 资质详情
         */
        @JsonProperty("qua")
        private WeChatGetallcategoryRespCatsV2CatAndQuaQua qua;
        /**
         * 商品资质信息，将废弃，使用product_qua_list代替
         */
        @JsonProperty("product_qua")
        private WeChatGetallcategoryRespCatsV2CatAndQuaProductQua productQua;
        /**
         * 品牌资质信息
         */
        @JsonProperty("brand_qua")
        private WeChatGetallcategoryRespCatsV2CatAndQuaBrandQua brandQua;
        /**
         * 商品资质列表，替代product_qua
         */
        @JsonProperty("product_qua_list")
        private List<WeChatGetallcategoryRespCatsV2CatAndQuaProductQuaList> productQuaList;
        /**
         * 放心买必须打开坏损包赔
         */
        @JsonProperty("is_confidence_require_bad_must_pay")
        private Boolean isConfidenceRequireBadMustPay;

        public WeChatGetallcategoryRespCatsV2CatAndQuaCat getCat() {
            return cat;
        }

        public void setCat(WeChatGetallcategoryRespCatsV2CatAndQuaCat cat) {
            this.cat = cat;
        }

        public WeChatGetallcategoryRespCatsV2CatAndQuaQua getQua() {
            return qua;
        }

        public void setQua(WeChatGetallcategoryRespCatsV2CatAndQuaQua qua) {
            this.qua = qua;
        }

        public WeChatGetallcategoryRespCatsV2CatAndQuaProductQua getProductQua() {
            return productQua;
        }

        public void setProductQua(WeChatGetallcategoryRespCatsV2CatAndQuaProductQua productQua) {
            this.productQua = productQua;
        }

        public WeChatGetallcategoryRespCatsV2CatAndQuaBrandQua getBrandQua() {
            return brandQua;
        }

        public void setBrandQua(WeChatGetallcategoryRespCatsV2CatAndQuaBrandQua brandQua) {
            this.brandQua = brandQua;
        }

        public List<WeChatGetallcategoryRespCatsV2CatAndQuaProductQuaList> getProductQuaList() {
            return productQuaList;
        }

        public void setProductQuaList(List<WeChatGetallcategoryRespCatsV2CatAndQuaProductQuaList> productQuaList) {
            this.productQuaList = productQuaList;
        }

        public Boolean getIsConfidenceRequireBadMustPay() {
            return isConfidenceRequireBadMustPay;
        }

        public void setIsConfidenceRequireBadMustPay(Boolean isConfidenceRequireBadMustPay) {
            this.isConfidenceRequireBadMustPay = isConfidenceRequireBadMustPay;
        }
    }

    class WeChatGetallcategoryRespCatsV2 {
        /**
         * 类目数据
         */
        @JsonProperty("cat_and_qua")
        private List<WeChatGetallcategoryRespCatsV2CatAndQua> catAndQua;

        public List<WeChatGetallcategoryRespCatsV2CatAndQua> getCatAndQua() {
            return catAndQua;
        }

        public void setCatAndQua(List<WeChatGetallcategoryRespCatsV2CatAndQua> catAndQua) {
            this.catAndQua = catAndQua;
        }
    }

    class WeChatGetallcategoryResp extends WeChatBaseResp {
        /**
         * 旧类目信息
         */
        @JsonProperty("cats")
        private List<WeChatGetallcategoryRespCats> cats;
        /**
         * 新类目信息
         */
        @JsonProperty("cats_v2")
        private List<WeChatGetallcategoryRespCatsV2> catsV2;

        public List<WeChatGetallcategoryRespCats> getCats() {
            return cats;
        }

        public void setCats(List<WeChatGetallcategoryRespCats> cats) {
            this.cats = cats;
        }

        public List<WeChatGetallcategoryRespCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatGetallcategoryRespCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }
    }

    class WeChatGetcategorydetailReq {
        /**
         * 品类ID（叶子类目ID）。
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

    class WeChatGetcategorydetailRespInfo {
        /**
         * 类目ID
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetcategorydetailRespAttrBrandList {
        /**
         * 品牌ID
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetcategorydetailRespAttrProductAttrList {
        /**
         * 类目必填项名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 属性类型，string为自定义，select_one为多选一，该参数短期保
         * 留，用于兼容。将来废弃，使用type_v2替代
         */
        @JsonProperty("type")
        private String type;
        /**
         * 可选项列表，当type为：select_one/select_many时，为选项列表
         * 当type为：integer_unit/decimal4_unit时，为单位的列表
         */
        @JsonProperty("value")
        private String value;
        /**
         * 是否类目必填项
         */
        @JsonProperty("is_required")
        private Boolean isRequired;
        /**
         * 输入提示，请填写提示语
         */
        @JsonProperty("hint")
        private String hint;
        /**
         * 允许添加选项，当type为select_one/select_many时，标识是否允
         * 许添加新选项（value中不存在的选项）
         */
        @JsonProperty("append_allowed")
        private Boolean appendAllowed;
        /**
         * 属性类型v2，共7种类型 string：文本 select_one：单选，选项
         * 列表在value中 select_many：多选，选项列表在value中 integer
         * ：整数，数字必须为整数 decimal4：小数（4 位精度），小数部
         * 分最多 4 位 integer_unit：整数 + 单位，单位的选项列表在val
         * ue中 decimal4_unit：小数（4 位精度） + 单位，单位的选项列
         * 表在value中
         */
        @JsonProperty("type_v2")
        private String typeV2;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public Boolean getIsRequired() {
            return isRequired;
        }

        public void setIsRequired(Boolean isRequired) {
            this.isRequired = isRequired;
        }

        public String getHint() {
            return hint;
        }

        public void setHint(String hint) {
            this.hint = hint;
        }

        public Boolean getAppendAllowed() {
            return appendAllowed;
        }

        public void setAppendAllowed(Boolean appendAllowed) {
            this.appendAllowed = appendAllowed;
        }

        public String getTypeV2() {
            return typeV2;
        }

        public void setTypeV2(String typeV2) {
            this.typeV2 = typeV2;
        }
    }

    class WeChatGetcategorydetailRespAttrSaleAttrList {
        /**
         * 类目必填项名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 属性类型，string为自定义，select_one为多选一， 该参数短期
         * 保留，用于兼容。将来废弃，使用type_v2替代
         */
        @JsonProperty("type")
        private String type;
        /**
         * 可选项列表，当type为：select_one/select_many时，为选项列表
         * 当type为：integer_unit/decimal4_unit时，为单位的列表
         */
        @JsonProperty("value")
        private String value;
        /**
         * 是否类目必填项
         */
        @JsonProperty("is_required")
        private Boolean isRequired;
        /**
         * 输入提示，请填写提示语
         */
        @JsonProperty("hint")
        private String hint;
        /**
         * 允许添加选项，当type为select_one/select_many时，标识是否允
         * 许添加新选项（value中不存在的选项）
         */
        @JsonProperty("append_allowed")
        private Boolean appendAllowed;
        /**
         * 属性类型v2，共7种类型 string：文本 select_one：单选，选项
         * 列表在value中 select_many：多选，选项列表在value中 integer
         * ：整数，数字必须为整数 decimal4：小数（4 位精度），小数部
         * 分最多 4 位 integer_unit：整数 + 单位，单位的选项列表在val
         * ue中 decimal4_unit：小数（4 位精度） + 单位，单位的选项列
         * 表在value中
         */
        @JsonProperty("type_v2")
        private String typeV2;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public Boolean getIsRequired() {
            return isRequired;
        }

        public void setIsRequired(Boolean isRequired) {
            this.isRequired = isRequired;
        }

        public String getHint() {
            return hint;
        }

        public void setHint(String hint) {
            this.hint = hint;
        }

        public Boolean getAppendAllowed() {
            return appendAllowed;
        }

        public void setAppendAllowed(Boolean appendAllowed) {
            this.appendAllowed = appendAllowed;
        }

        public String getTypeV2() {
            return typeV2;
        }

        public void setTypeV2(String typeV2) {
            this.typeV2 = typeV2;
        }
    }

    class WeChatGetcategorydetailRespAttrTransactionfeeInfo {
        /**
         * 类目实收的交易佣金比例，单位万分比
         */
        @JsonProperty("basis_point")
        private Integer basisPoint;
        /**
         * 类目原始佣金比例，单位万分比
         */
        @JsonProperty("original_basis_point")
        private Integer originalBasisPoint;
        /**
         * 佣金激励类型，0：无激励措施，1：新店佣金减免
         */
        @JsonProperty("incentive_type")
        private Integer incentiveType;

        public Integer getBasisPoint() {
            return basisPoint;
        }

        public void setBasisPoint(Integer basisPoint) {
            this.basisPoint = basisPoint;
        }

        public Integer getOriginalBasisPoint() {
            return originalBasisPoint;
        }

        public void setOriginalBasisPoint(Integer originalBasisPoint) {
            this.originalBasisPoint = originalBasisPoint;
        }

        public Integer getIncentiveType() {
            return incentiveType;
        }

        public void setIncentiveType(Integer incentiveType) {
            this.incentiveType = incentiveType;
        }
    }

    class WeChatGetcategorydetailRespAttrCouponRule {
        /**
         * 最高的折扣比例，百分比, 0表示无限制
         */
        @JsonProperty("discount_ratio_limit")
        private Integer discountRatioLimit;
        /**
         * 最高的折扣金额，单位分，0表示无限制
         */
        @JsonProperty("discount_limit")
        private Integer discountLimit;

        public Integer getDiscountRatioLimit() {
            return discountRatioLimit;
        }

        public void setDiscountRatioLimit(Integer discountRatioLimit) {
            this.discountRatioLimit = discountRatioLimit;
        }

        public Integer getDiscountLimit() {
            return discountLimit;
        }

        public void setDiscountLimit(Integer discountLimit) {
            this.discountLimit = discountLimit;
        }
    }

    class WeChatGetcategorydetailRespAttrProductRequirement {
        /**
         * 商品标题的编辑要求
         */
        @JsonProperty("product_title_requirement")
        private String productTitleRequirement;
        /**
         * 商品主图的编辑要求
         */
        @JsonProperty("product_img_requirement")
        private String productImgRequirement;
        /**
         * 商品描述的编辑要求
         */
        @JsonProperty("product_desc_requirement")
        private String productDescRequirement;

        public String getProductTitleRequirement() {
            return productTitleRequirement;
        }

        public void setProductTitleRequirement(String productTitleRequirement) {
            this.productTitleRequirement = productTitleRequirement;
        }

        public String getProductImgRequirement() {
            return productImgRequirement;
        }

        public void setProductImgRequirement(String productImgRequirement) {
            this.productImgRequirement = productImgRequirement;
        }

        public String getProductDescRequirement() {
            return productDescRequirement;
        }

        public void setProductDescRequirement(String productDescRequirement) {
            this.productDescRequirement = productDescRequirement;
        }
    }

    class WeChatGetcategorydetailRespAttrSizeChartItemList {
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
         * 尺码属性值的类型，1：字符型，2：整数型，3：小数型
         */
        @JsonProperty("type")
        private String type;
        /**
         * 尺码属性值的填写格式，1：单值填写，2：区间值填写，3：支持
         * 单值或区间值
         */
        @JsonProperty("format")
        private String format;
        /**
         * 尺码属性值的限制
         */
        @JsonProperty("limit")
        private String limit;
        /**
         * 是否必填
         */
        @JsonProperty("is_required")
        private Boolean isRequired;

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

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getFormat() {
            return format;
        }

        public void setFormat(String format) {
            this.format = format;
        }

        public String getLimit() {
            return limit;
        }

        public void setLimit(String limit) {
            this.limit = limit;
        }

        public Boolean getIsRequired() {
            return isRequired;
        }

        public void setIsRequired(Boolean isRequired) {
            this.isRequired = isRequired;
        }
    }

    class WeChatGetcategorydetailRespAttrSizeChart {
        /**
         * 是否支持尺码表
         */
        @JsonProperty("is_support")
        private Boolean isSupport;
        /**
         * 尺码配置要求列表
         */
        @JsonProperty("item_list")
        private List<WeChatGetcategorydetailRespAttrSizeChartItemList> itemList;

        public Boolean getIsSupport() {
            return isSupport;
        }

        public void setIsSupport(Boolean isSupport) {
            this.isSupport = isSupport;
        }

        public List<WeChatGetcategorydetailRespAttrSizeChartItemList> getItemList() {
            return itemList;
        }

        public void setItemList(List<WeChatGetcategorydetailRespAttrSizeChartItemList> itemList) {
            this.itemList = itemList;
        }
    }

    class WeChatGetcategorydetailRespAttr {
        /**
         * 是否支持虚拟发货
         */
        @JsonProperty("shop_no_shipment")
        private Boolean shopNoShipment;
        /**
         * 是否定向准入
         */
        @JsonProperty("access_permit_required")
        private Boolean accessPermitRequired;
        /**
         * 是否支持预售
         */
        @JsonProperty("pre_sale")
        private Boolean preSale;
        /**
         * 是否必须支持7天无理由退货
         */
        @JsonProperty("seven_day_return")
        private Boolean sevenDayReturn;
        /**
         * 定准类目品牌
         */
        @JsonProperty("brand_list")
        private List<WeChatGetcategorydetailRespAttrBrandList> brandList;
        /**
         * 类目关联的保证金，单位分
         */
        @JsonProperty("deposit")
        private Integer deposit;
        /**
         * 产品属性，建议使用最新接口获取类目下商品发布规则
         */
        @JsonProperty("product_attr_list")
        private List<WeChatGetcategorydetailRespAttrProductAttrList> productAttrList;
        /**
         * 销售属性，建议使用最新接口获取类目下商品发布规则
         */
        @JsonProperty("sale_attr_list")
        private List<WeChatGetcategorydetailRespAttrSaleAttrList> saleAttrList;
        /**
         * 交易费信息
         */
        @JsonProperty("transactionfee_info")
        private WeChatGetcategorydetailRespAttrTransactionfeeInfo transactionfeeInfo;
        /**
         * 折扣规则
         */
        @JsonProperty("coupon_rule")
        private WeChatGetcategorydetailRespAttrCouponRule couponRule;
        /**
         * 价格下限，单位分，商品售价不可低于此价格
         */
        @JsonProperty("floor_price")
        private Integer floorPrice;
        /**
         * 收货时间选项
         */
        @JsonProperty("confirm_receipt_days")
        private List<String> confirmReceiptDays;
        /**
         * 是否品牌定向准入，即该类目一定要有品牌
         */
        @JsonProperty("is_limit_brand")
        private Boolean isLimitBrand;
        /**
         * 商品编辑要求
         */
        @JsonProperty("product_requirement")
        private WeChatGetcategorydetailRespAttrProductRequirement productRequirement;
        /**
         * 尺码表
         */
        @JsonProperty("size_chart")
        private WeChatGetcategorydetailRespAttrSizeChart sizeChart;
        /**
         * 放心买必须打开坏损包赔
         */
        @JsonProperty("is_confidence_require_bad_must_pay")
        private Boolean isConfidenceRequireBadMustPay;

        public Boolean getShopNoShipment() {
            return shopNoShipment;
        }

        public void setShopNoShipment(Boolean shopNoShipment) {
            this.shopNoShipment = shopNoShipment;
        }

        public Boolean getAccessPermitRequired() {
            return accessPermitRequired;
        }

        public void setAccessPermitRequired(Boolean accessPermitRequired) {
            this.accessPermitRequired = accessPermitRequired;
        }

        public Boolean getPreSale() {
            return preSale;
        }

        public void setPreSale(Boolean preSale) {
            this.preSale = preSale;
        }

        public Boolean getSevenDayReturn() {
            return sevenDayReturn;
        }

        public void setSevenDayReturn(Boolean sevenDayReturn) {
            this.sevenDayReturn = sevenDayReturn;
        }

        public List<WeChatGetcategorydetailRespAttrBrandList> getBrandList() {
            return brandList;
        }

        public void setBrandList(List<WeChatGetcategorydetailRespAttrBrandList> brandList) {
            this.brandList = brandList;
        }

        public Integer getDeposit() {
            return deposit;
        }

        public void setDeposit(Integer deposit) {
            this.deposit = deposit;
        }

        public List<WeChatGetcategorydetailRespAttrProductAttrList> getProductAttrList() {
            return productAttrList;
        }

        public void setProductAttrList(List<WeChatGetcategorydetailRespAttrProductAttrList> productAttrList) {
            this.productAttrList = productAttrList;
        }

        public List<WeChatGetcategorydetailRespAttrSaleAttrList> getSaleAttrList() {
            return saleAttrList;
        }

        public void setSaleAttrList(List<WeChatGetcategorydetailRespAttrSaleAttrList> saleAttrList) {
            this.saleAttrList = saleAttrList;
        }

        public WeChatGetcategorydetailRespAttrTransactionfeeInfo getTransactionfeeInfo() {
            return transactionfeeInfo;
        }

        public void setTransactionfeeInfo(WeChatGetcategorydetailRespAttrTransactionfeeInfo transactionfeeInfo) {
            this.transactionfeeInfo = transactionfeeInfo;
        }

        public WeChatGetcategorydetailRespAttrCouponRule getCouponRule() {
            return couponRule;
        }

        public void setCouponRule(WeChatGetcategorydetailRespAttrCouponRule couponRule) {
            this.couponRule = couponRule;
        }

        public Integer getFloorPrice() {
            return floorPrice;
        }

        public void setFloorPrice(Integer floorPrice) {
            this.floorPrice = floorPrice;
        }

        public List<String> getConfirmReceiptDays() {
            return confirmReceiptDays;
        }

        public void setConfirmReceiptDays(List<String> confirmReceiptDays) {
            this.confirmReceiptDays = confirmReceiptDays;
        }

        public Boolean getIsLimitBrand() {
            return isLimitBrand;
        }

        public void setIsLimitBrand(Boolean isLimitBrand) {
            this.isLimitBrand = isLimitBrand;
        }

        public WeChatGetcategorydetailRespAttrProductRequirement getProductRequirement() {
            return productRequirement;
        }

        public void setProductRequirement(WeChatGetcategorydetailRespAttrProductRequirement productRequirement) {
            this.productRequirement = productRequirement;
        }

        public WeChatGetcategorydetailRespAttrSizeChart getSizeChart() {
            return sizeChart;
        }

        public void setSizeChart(WeChatGetcategorydetailRespAttrSizeChart sizeChart) {
            this.sizeChart = sizeChart;
        }

        public Boolean getIsConfidenceRequireBadMustPay() {
            return isConfidenceRequireBadMustPay;
        }

        public void setIsConfidenceRequireBadMustPay(Boolean isConfidenceRequireBadMustPay) {
            this.isConfidenceRequireBadMustPay = isConfidenceRequireBadMustPay;
        }
    }

    class WeChatGetcategorydetailRespProductQuaList {
        /**
         * 资质ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;
        /**
         * 该类目是否需要申请才能用
         */
        @JsonProperty("need_to_apply")
        private Boolean needToApply;
        /**
         * 资质的描述信息
         */
        @JsonProperty("tips")
        private String tips;
        /**
         * 该类目申请的时候是否一定要提交资质
         */
        @JsonProperty("mandatory")
        private Boolean mandatory;
        /**
         * 资质名称
         */
        @JsonProperty("name")
        private String name;

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }

        public Boolean getNeedToApply() {
            return needToApply;
        }

        public void setNeedToApply(Boolean needToApply) {
            this.needToApply = needToApply;
        }

        public String getTips() {
            return tips;
        }

        public void setTips(String tips) {
            this.tips = tips;
        }

        public Boolean getMandatory() {
            return mandatory;
        }

        public void setMandatory(Boolean mandatory) {
            this.mandatory = mandatory;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetcategorydetailResp extends WeChatBaseResp {
        /**
         * 类目信息
         */
        @JsonProperty("info")
        private WeChatGetcategorydetailRespInfo info;
        /**
         * 属性信息
         */
        @JsonProperty("attr")
        private WeChatGetcategorydetailRespAttr attr;
        /**
         * 资质信息
         */
        @JsonProperty("product_qua_list")
        private List<WeChatGetcategorydetailRespProductQuaList> productQuaList;

        public WeChatGetcategorydetailRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetcategorydetailRespInfo info) {
            this.info = info;
        }

        public WeChatGetcategorydetailRespAttr getAttr() {
            return attr;
        }

        public void setAttr(WeChatGetcategorydetailRespAttr attr) {
            this.attr = attr;
        }

        public List<WeChatGetcategorydetailRespProductQuaList> getProductQuaList() {
            return productQuaList;
        }

        public void setProductQuaList(List<WeChatGetcategorydetailRespProductQuaList> productQuaList) {
            this.productQuaList = productQuaList;
        }
    }

    class WeChatAddcategoryReqCategoryInfoCatsV2 {
        /**
         * 新类目树类目ID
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

    class WeChatAddcategoryReqCategoryInfoBrandList {
        /**
         * 品牌ID，是店铺申请且已审核通过的品牌ID
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatAddcategoryReqCategoryInfoLicenseGroupListLicenseLicenseFieldList {
        /**
         * 证照填写字段key
         */
        @JsonProperty("key")
        private String key;
        /**
         * 证照填写字段value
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

    class WeChatAddcategoryReqCategoryInfoLicenseGroupListLicense {
        /**
         * 证照id
         */
        @JsonProperty("license_id")
        private Integer licenseId;
        /**
         * 证照图片
         */
        @JsonProperty("file_id_list")
        private List<Integer> fileIdList;
        /**
         * 证照详情
         */
        @JsonProperty("license_field_list")
        private List<WeChatAddcategoryReqCategoryInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList;

        public Integer getLicenseId() {
            return licenseId;
        }

        public void setLicenseId(Integer licenseId) {
            this.licenseId = licenseId;
        }

        public List<Integer> getFileIdList() {
            return fileIdList;
        }

        public void setFileIdList(List<Integer> fileIdList) {
            this.fileIdList = fileIdList;
        }

        public List<WeChatAddcategoryReqCategoryInfoLicenseGroupListLicenseLicenseFieldList> getLicenseFieldList() {
            return licenseFieldList;
        }

        public void setLicenseFieldList(List<WeChatAddcategoryReqCategoryInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList) {
            this.licenseFieldList = licenseFieldList;
        }
    }

    class WeChatAddcategoryReqCategoryInfoLicenseGroupList {
        /**
         * 证照组id
         */
        @JsonProperty("license_group_id")
        private Integer licenseGroupId;
        /**
         * 证照信息
         */
        @JsonProperty("license")
        private WeChatAddcategoryReqCategoryInfoLicenseGroupListLicense license;

        public Integer getLicenseGroupId() {
            return licenseGroupId;
        }

        public void setLicenseGroupId(Integer licenseGroupId) {
            this.licenseGroupId = licenseGroupId;
        }

        public WeChatAddcategoryReqCategoryInfoLicenseGroupListLicense getLicense() {
            return license;
        }

        public void setLicense(WeChatAddcategoryReqCategoryInfoLicenseGroupListLicense license) {
            this.license = license;
        }
    }

    class WeChatAddcategoryReqCategoryInfo {
        /**
         * 一级类目ID
         */
        @JsonProperty("level1")
        private Integer level1;
        /**
         * 二级类目ID
         */
        @JsonProperty("level2")
        private Integer level2;
        /**
         * 三级类目ID
         */
        @JsonProperty("level3")
        private Integer level3;
        /**
         * 类目树
         */
        @JsonProperty("cats_v2")
        private List<WeChatAddcategoryReqCategoryInfoCatsV2> catsV2;
        /**
         * 资质材料，图片fileid，图片类型，最多不超过10张，已废弃，请
         * 切换为新版证照组提交
         */
        @JsonProperty("certificate")
        private List<String> certificate;
        /**
         * 报备函，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("baobeihan")
        private List<String> baobeihan;
        /**
         * 经营证明，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("jingyingzhengming")
        private List<String> jingyingzhengming;
        /**
         * 带货口碑，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("daihuokoubei")
        private List<String> daihuokoubei;
        /**
         * 入住资质，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("ruzhuzhizhi")
        private List<String> ruzhuzhizhi;
        /**
         * 经营流水，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("jingyingliushui")
        private List<String> jingyingliushui;
        /**
         * 补充材料，图片fileid，图片类型，最多不超过10张
         * 非必填
         */
        @JsonProperty("buchongcailiao")
        private List<String> buchongcailiao;
        /**
         * 经营平台，仅支持taobao，jd，douyin，kuaishou，pdd，other这
         * 些取值
         * 非必填
         */
        @JsonProperty("jingyingpingtai")
        private String jingyingpingtai;
        /**
         * 账号名称
         * 非必填
         */
        @JsonProperty("zhanghaomingcheng")
        private String zhanghaomingcheng;
        /**
         * 品牌列表，获取类目信息中的attr.is_limit_brand为true时必传
         * 非必填
         */
        @JsonProperty("brand_list")
        private List<WeChatAddcategoryReqCategoryInfoBrandList> brandList;
        /**
         * 证照组
         */
        @JsonProperty("license_group_list")
        private List<WeChatAddcategoryReqCategoryInfoLicenseGroupList> licenseGroupList;
        /**
         * 是否为新版证照组申请
         */
        @JsonProperty("is_new_apply_cat")
        private Boolean isNewApplyCat;

        public Integer getLevel1() {
            return level1;
        }

        public void setLevel1(Integer level1) {
            this.level1 = level1;
        }

        public Integer getLevel2() {
            return level2;
        }

        public void setLevel2(Integer level2) {
            this.level2 = level2;
        }

        public Integer getLevel3() {
            return level3;
        }

        public void setLevel3(Integer level3) {
            this.level3 = level3;
        }

        public List<WeChatAddcategoryReqCategoryInfoCatsV2> getCatsV2() {
            return catsV2;
        }

        public void setCatsV2(List<WeChatAddcategoryReqCategoryInfoCatsV2> catsV2) {
            this.catsV2 = catsV2;
        }

        public List<String> getCertificate() {
            return certificate;
        }

        public void setCertificate(List<String> certificate) {
            this.certificate = certificate;
        }

        public List<String> getBaobeihan() {
            return baobeihan;
        }

        public void setBaobeihan(List<String> baobeihan) {
            this.baobeihan = baobeihan;
        }

        public List<String> getJingyingzhengming() {
            return jingyingzhengming;
        }

        public void setJingyingzhengming(List<String> jingyingzhengming) {
            this.jingyingzhengming = jingyingzhengming;
        }

        public List<String> getDaihuokoubei() {
            return daihuokoubei;
        }

        public void setDaihuokoubei(List<String> daihuokoubei) {
            this.daihuokoubei = daihuokoubei;
        }

        public List<String> getRuzhuzhizhi() {
            return ruzhuzhizhi;
        }

        public void setRuzhuzhizhi(List<String> ruzhuzhizhi) {
            this.ruzhuzhizhi = ruzhuzhizhi;
        }

        public List<String> getJingyingliushui() {
            return jingyingliushui;
        }

        public void setJingyingliushui(List<String> jingyingliushui) {
            this.jingyingliushui = jingyingliushui;
        }

        public List<String> getBuchongcailiao() {
            return buchongcailiao;
        }

        public void setBuchongcailiao(List<String> buchongcailiao) {
            this.buchongcailiao = buchongcailiao;
        }

        public String getJingyingpingtai() {
            return jingyingpingtai;
        }

        public void setJingyingpingtai(String jingyingpingtai) {
            this.jingyingpingtai = jingyingpingtai;
        }

        public String getZhanghaomingcheng() {
            return zhanghaomingcheng;
        }

        public void setZhanghaomingcheng(String zhanghaomingcheng) {
            this.zhanghaomingcheng = zhanghaomingcheng;
        }

        public List<WeChatAddcategoryReqCategoryInfoBrandList> getBrandList() {
            return brandList;
        }

        public void setBrandList(List<WeChatAddcategoryReqCategoryInfoBrandList> brandList) {
            this.brandList = brandList;
        }

        public List<WeChatAddcategoryReqCategoryInfoLicenseGroupList> getLicenseGroupList() {
            return licenseGroupList;
        }

        public void setLicenseGroupList(List<WeChatAddcategoryReqCategoryInfoLicenseGroupList> licenseGroupList) {
            this.licenseGroupList = licenseGroupList;
        }

        public Boolean getIsNewApplyCat() {
            return isNewApplyCat;
        }

        public void setIsNewApplyCat(Boolean isNewApplyCat) {
            this.isNewApplyCat = isNewApplyCat;
        }
    }

    class WeChatAddcategoryReq {
        /**
         * category_info
         */
        @JsonProperty("category_info")
        private WeChatAddcategoryReqCategoryInfo categoryInfo;

        public WeChatAddcategoryReqCategoryInfo getCategoryInfo() {
            return categoryInfo;
        }

        public void setCategoryInfo(WeChatAddcategoryReqCategoryInfo categoryInfo) {
            this.categoryInfo = categoryInfo;
        }
    }

    class WeChatAddcategoryResp extends WeChatBaseResp {
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatGetbizcatflowlistReq {
        /**
         * 是否过滤状态
         */
        @JsonProperty("is_filter_status")
        private Boolean isFilterStatus;
        /**
         * 当is_filter_status = true时，过滤的状态
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * offset
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * limit
         */
        @JsonProperty("limit")
        private Integer limit;

        public Boolean getIsFilterStatus() {
            return isFilterStatus;
        }

        public void setIsFilterStatus(Boolean isFilterStatus) {
            this.isFilterStatus = isFilterStatus;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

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
    }

    class WeChatGetbizcatflowlistRespListAuditInfoBrandList {
        /**
         * 品牌id
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicenseLicenseFieldList {
        /**
         * 证照填写key
         */
        @JsonProperty("key")
        private String key;
        /**
         * 证照填写value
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

    class WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicense {
        /**
         * 证照id
         */
        @JsonProperty("license_id")
        private Integer licenseId;
        /**
         * 证照材料
         */
        @JsonProperty("file_id_list")
        private List<Integer> fileIdList;
        /**
         * license_field_list
         */
        @JsonProperty("license_field_list")
        private List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList;

        public Integer getLicenseId() {
            return licenseId;
        }

        public void setLicenseId(Integer licenseId) {
            this.licenseId = licenseId;
        }

        public List<Integer> getFileIdList() {
            return fileIdList;
        }

        public void setFileIdList(List<Integer> fileIdList) {
            this.fileIdList = fileIdList;
        }

        public List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicenseLicenseFieldList> getLicenseFieldList() {
            return licenseFieldList;
        }

        public void setLicenseFieldList(List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList) {
            this.licenseFieldList = licenseFieldList;
        }
    }

    class WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupList {
        /**
         * 证照组id
         */
        @JsonProperty("license_group_id")
        private Integer licenseGroupId;
        /**
         * 证照详情
         */
        @JsonProperty("license")
        private WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicense license;

        public Integer getLicenseGroupId() {
            return licenseGroupId;
        }

        public void setLicenseGroupId(Integer licenseGroupId) {
            this.licenseGroupId = licenseGroupId;
        }

        public WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicense getLicense() {
            return license;
        }

        public void setLicense(WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupListLicense license) {
            this.license = license;
        }
    }

    class WeChatGetbizcatflowlistRespListAuditInfo {
        /**
         * 类目id
         */
        @JsonProperty("level3")
        private Integer level3;
        /**
         * 资质资料
         */
        @JsonProperty("certificate")
        private List<String> certificate;
        /**
         * brand_list
         */
        @JsonProperty("brand_list")
        private List<WeChatGetbizcatflowlistRespListAuditInfoBrandList> brandList;
        /**
         * 报备函
         */
        @JsonProperty("baobeihan")
        private List<String> baobeihan;
        /**
         * 经营证明
         */
        @JsonProperty("jingyingzhengming")
        private List<String> jingyingzhengming;
        /**
         * 经营平台
         */
        @JsonProperty("jingyingpingtai")
        private String jingyingpingtai;
        /**
         * 帐号名称
         */
        @JsonProperty("zhanghaomingcheng")
        private String zhanghaomingcheng;
        /**
         * 入驻证明
         */
        @JsonProperty("ruzhuzhizhi")
        private List<String> ruzhuzhizhi;
        /**
         * 带货口碑
         */
        @JsonProperty("daihuokoubei")
        private List<String> daihuokoubei;
        /**
         * 营流水
         */
        @JsonProperty("jingyingliushui")
        private List<String> jingyingliushui;
        /**
         * 补充材料
         */
        @JsonProperty("buchongcailiao")
        private List<String> buchongcailiao;
        /**
         * 证照信息
         */
        @JsonProperty("license_group_list")
        private List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupList> licenseGroupList;
        /**
         * 承诺函
         */
        @JsonProperty("commitment_letter_list")
        private List<String> commitmentLetterList;
        /**
         * 账号链接
         */
        @JsonProperty("account_link")
        private String accountLink;
        /**
         * 是否为新版证照组申请流程
         */
        @JsonProperty("is_new_apply_cat")
        private Boolean isNewApplyCat;

        public Integer getLevel3() {
            return level3;
        }

        public void setLevel3(Integer level3) {
            this.level3 = level3;
        }

        public List<String> getCertificate() {
            return certificate;
        }

        public void setCertificate(List<String> certificate) {
            this.certificate = certificate;
        }

        public List<WeChatGetbizcatflowlistRespListAuditInfoBrandList> getBrandList() {
            return brandList;
        }

        public void setBrandList(List<WeChatGetbizcatflowlistRespListAuditInfoBrandList> brandList) {
            this.brandList = brandList;
        }

        public List<String> getBaobeihan() {
            return baobeihan;
        }

        public void setBaobeihan(List<String> baobeihan) {
            this.baobeihan = baobeihan;
        }

        public List<String> getJingyingzhengming() {
            return jingyingzhengming;
        }

        public void setJingyingzhengming(List<String> jingyingzhengming) {
            this.jingyingzhengming = jingyingzhengming;
        }

        public String getJingyingpingtai() {
            return jingyingpingtai;
        }

        public void setJingyingpingtai(String jingyingpingtai) {
            this.jingyingpingtai = jingyingpingtai;
        }

        public String getZhanghaomingcheng() {
            return zhanghaomingcheng;
        }

        public void setZhanghaomingcheng(String zhanghaomingcheng) {
            this.zhanghaomingcheng = zhanghaomingcheng;
        }

        public List<String> getRuzhuzhizhi() {
            return ruzhuzhizhi;
        }

        public void setRuzhuzhizhi(List<String> ruzhuzhizhi) {
            this.ruzhuzhizhi = ruzhuzhizhi;
        }

        public List<String> getDaihuokoubei() {
            return daihuokoubei;
        }

        public void setDaihuokoubei(List<String> daihuokoubei) {
            this.daihuokoubei = daihuokoubei;
        }

        public List<String> getJingyingliushui() {
            return jingyingliushui;
        }

        public void setJingyingliushui(List<String> jingyingliushui) {
            this.jingyingliushui = jingyingliushui;
        }

        public List<String> getBuchongcailiao() {
            return buchongcailiao;
        }

        public void setBuchongcailiao(List<String> buchongcailiao) {
            this.buchongcailiao = buchongcailiao;
        }

        public List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupList> getLicenseGroupList() {
            return licenseGroupList;
        }

        public void setLicenseGroupList(List<WeChatGetbizcatflowlistRespListAuditInfoLicenseGroupList> licenseGroupList) {
            this.licenseGroupList = licenseGroupList;
        }

        public List<String> getCommitmentLetterList() {
            return commitmentLetterList;
        }

        public void setCommitmentLetterList(List<String> commitmentLetterList) {
            this.commitmentLetterList = commitmentLetterList;
        }

        public String getAccountLink() {
            return accountLink;
        }

        public void setAccountLink(String accountLink) {
            this.accountLink = accountLink;
        }

        public Boolean getIsNewApplyCat() {
            return isNewApplyCat;
        }

        public void setIsNewApplyCat(Boolean isNewApplyCat) {
            this.isNewApplyCat = isNewApplyCat;
        }
    }

    class WeChatGetbizcatflowlistRespList {
        /**
         * 类目id
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 审核单状态，1审核中，2审核驳回，3审核成功，4取消审核单
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 资质id
         */
        @JsonProperty("qua_id")
        private Integer quaId;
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
         * 审核材料
         */
        @JsonProperty("audit_info")
        private WeChatGetbizcatflowlistRespListAuditInfo auditInfo;
        /**
         * 审核时间
         */
        @JsonProperty("audit_time")
        private Integer auditTime;
        /**
         * 驳回原因
         */
        @JsonProperty("audit_reason")
        private String auditReason;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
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

        public WeChatGetbizcatflowlistRespListAuditInfo getAuditInfo() {
            return auditInfo;
        }

        public void setAuditInfo(WeChatGetbizcatflowlistRespListAuditInfo auditInfo) {
            this.auditInfo = auditInfo;
        }

        public Integer getAuditTime() {
            return auditTime;
        }

        public void setAuditTime(Integer auditTime) {
            this.auditTime = auditTime;
        }

        public String getAuditReason() {
            return auditReason;
        }

        public void setAuditReason(String auditReason) {
            this.auditReason = auditReason;
        }
    }

    class WeChatGetbizcatflowlistResp extends WeChatBaseResp {
        /**
         * list
         */
        @JsonProperty("list")
        private List<WeChatGetbizcatflowlistRespList> list;

        public List<WeChatGetbizcatflowlistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetbizcatflowlistRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetbizcatflowdetailReq {
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatGetbizcatflowdetailRespInfoAuditInfoBrandList {
        /**
         * 品牌id
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicenseLicenseFieldList {
        /**
         * 证照填写key
         */
        @JsonProperty("key")
        private String key;
        /**
         * 证照填写value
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

    class WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicense {
        /**
         * 证照id
         */
        @JsonProperty("license_id")
        private Integer licenseId;
        /**
         * 证照材料
         */
        @JsonProperty("file_id_list")
        private List<Integer> fileIdList;
        /**
         * license_field_list
         */
        @JsonProperty("license_field_list")
        private List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList;

        public Integer getLicenseId() {
            return licenseId;
        }

        public void setLicenseId(Integer licenseId) {
            this.licenseId = licenseId;
        }

        public List<Integer> getFileIdList() {
            return fileIdList;
        }

        public void setFileIdList(List<Integer> fileIdList) {
            this.fileIdList = fileIdList;
        }

        public List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicenseLicenseFieldList> getLicenseFieldList() {
            return licenseFieldList;
        }

        public void setLicenseFieldList(List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList) {
            this.licenseFieldList = licenseFieldList;
        }
    }

    class WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupList {
        /**
         * 证照组id
         */
        @JsonProperty("license_group_id")
        private Integer licenseGroupId;
        /**
         * 证照详细材料
         */
        @JsonProperty("license")
        private WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicense license;

        public Integer getLicenseGroupId() {
            return licenseGroupId;
        }

        public void setLicenseGroupId(Integer licenseGroupId) {
            this.licenseGroupId = licenseGroupId;
        }

        public WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicense getLicense() {
            return license;
        }

        public void setLicense(WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupListLicense license) {
            this.license = license;
        }
    }

    class WeChatGetbizcatflowdetailRespInfoAuditInfo {
        /**
         * 类目id
         */
        @JsonProperty("level3")
        private Integer level3;
        /**
         * 资质资料
         */
        @JsonProperty("certificate")
        private List<String> certificate;
        /**
         * brand_list
         */
        @JsonProperty("brand_list")
        private List<WeChatGetbizcatflowdetailRespInfoAuditInfoBrandList> brandList;
        /**
         * 报备函
         */
        @JsonProperty("baobeihan")
        private List<String> baobeihan;
        /**
         * 经营证明
         */
        @JsonProperty("jingyingzhengming")
        private List<String> jingyingzhengming;
        /**
         * 经营平台
         */
        @JsonProperty("jingyingpingtai")
        private String jingyingpingtai;
        /**
         * 帐号名称
         */
        @JsonProperty("zhanghaomingcheng")
        private String zhanghaomingcheng;
        /**
         * 入驻证明
         */
        @JsonProperty("ruzhuzhizhi")
        private List<String> ruzhuzhizhi;
        /**
         * 带货口碑
         */
        @JsonProperty("daihuokoubei")
        private List<String> daihuokoubei;
        /**
         * 经营流水
         */
        @JsonProperty("jingyingliushui")
        private List<String> jingyingliushui;
        /**
         * 补充材料
         */
        @JsonProperty("buchongcailiao")
        private List<String> buchongcailiao;
        /**
         * 证照信息
         */
        @JsonProperty("license_group_list")
        private List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupList> licenseGroupList;
        /**
         * 承诺函
         */
        @JsonProperty("commitment_letter_list")
        private List<String> commitmentLetterList;
        /**
         * 账号链接
         */
        @JsonProperty("account_link")
        private String accountLink;
        /**
         * 是否为新版证照组申请流程
         */
        @JsonProperty("is_new_apply_cat")
        private Boolean isNewApplyCat;

        public Integer getLevel3() {
            return level3;
        }

        public void setLevel3(Integer level3) {
            this.level3 = level3;
        }

        public List<String> getCertificate() {
            return certificate;
        }

        public void setCertificate(List<String> certificate) {
            this.certificate = certificate;
        }

        public List<WeChatGetbizcatflowdetailRespInfoAuditInfoBrandList> getBrandList() {
            return brandList;
        }

        public void setBrandList(List<WeChatGetbizcatflowdetailRespInfoAuditInfoBrandList> brandList) {
            this.brandList = brandList;
        }

        public List<String> getBaobeihan() {
            return baobeihan;
        }

        public void setBaobeihan(List<String> baobeihan) {
            this.baobeihan = baobeihan;
        }

        public List<String> getJingyingzhengming() {
            return jingyingzhengming;
        }

        public void setJingyingzhengming(List<String> jingyingzhengming) {
            this.jingyingzhengming = jingyingzhengming;
        }

        public String getJingyingpingtai() {
            return jingyingpingtai;
        }

        public void setJingyingpingtai(String jingyingpingtai) {
            this.jingyingpingtai = jingyingpingtai;
        }

        public String getZhanghaomingcheng() {
            return zhanghaomingcheng;
        }

        public void setZhanghaomingcheng(String zhanghaomingcheng) {
            this.zhanghaomingcheng = zhanghaomingcheng;
        }

        public List<String> getRuzhuzhizhi() {
            return ruzhuzhizhi;
        }

        public void setRuzhuzhizhi(List<String> ruzhuzhizhi) {
            this.ruzhuzhizhi = ruzhuzhizhi;
        }

        public List<String> getDaihuokoubei() {
            return daihuokoubei;
        }

        public void setDaihuokoubei(List<String> daihuokoubei) {
            this.daihuokoubei = daihuokoubei;
        }

        public List<String> getJingyingliushui() {
            return jingyingliushui;
        }

        public void setJingyingliushui(List<String> jingyingliushui) {
            this.jingyingliushui = jingyingliushui;
        }

        public List<String> getBuchongcailiao() {
            return buchongcailiao;
        }

        public void setBuchongcailiao(List<String> buchongcailiao) {
            this.buchongcailiao = buchongcailiao;
        }

        public List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupList> getLicenseGroupList() {
            return licenseGroupList;
        }

        public void setLicenseGroupList(List<WeChatGetbizcatflowdetailRespInfoAuditInfoLicenseGroupList> licenseGroupList) {
            this.licenseGroupList = licenseGroupList;
        }

        public List<String> getCommitmentLetterList() {
            return commitmentLetterList;
        }

        public void setCommitmentLetterList(List<String> commitmentLetterList) {
            this.commitmentLetterList = commitmentLetterList;
        }

        public String getAccountLink() {
            return accountLink;
        }

        public void setAccountLink(String accountLink) {
            this.accountLink = accountLink;
        }

        public Boolean getIsNewApplyCat() {
            return isNewApplyCat;
        }

        public void setIsNewApplyCat(Boolean isNewApplyCat) {
            this.isNewApplyCat = isNewApplyCat;
        }
    }

    class WeChatGetbizcatflowdetailRespInfo {
        /**
         * 类目id
         */
        @JsonProperty("cat_id")
        private Integer catId;
        /**
         * 审核单状态，1审核中，2审核驳回，3审核成功，4取消审核单
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 资质id
         */
        @JsonProperty("qua_id")
        private Integer quaId;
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
         * 审核材料
         */
        @JsonProperty("audit_info")
        private WeChatGetbizcatflowdetailRespInfoAuditInfo auditInfo;
        /**
         * 审核时间
         */
        @JsonProperty("audit_time")
        private Integer auditTime;
        /**
         * 驳回原因
         */
        @JsonProperty("audit_reason")
        private String auditReason;

        public Integer getCatId() {
            return catId;
        }

        public void setCatId(Integer catId) {
            this.catId = catId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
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

        public WeChatGetbizcatflowdetailRespInfoAuditInfo getAuditInfo() {
            return auditInfo;
        }

        public void setAuditInfo(WeChatGetbizcatflowdetailRespInfoAuditInfo auditInfo) {
            this.auditInfo = auditInfo;
        }

        public Integer getAuditTime() {
            return auditTime;
        }

        public void setAuditTime(Integer auditTime) {
            this.auditTime = auditTime;
        }

        public String getAuditReason() {
            return auditReason;
        }

        public void setAuditReason(String auditReason) {
            this.auditReason = auditReason;
        }
    }

    class WeChatGetbizcatflowdetailResp extends WeChatBaseResp {
        /**
         * 类目审核单详情
         */
        @JsonProperty("info")
        private WeChatGetbizcatflowdetailRespInfo info;

        public WeChatGetbizcatflowdetailRespInfo getInfo() {
            return info;
        }

        public void setInfo(WeChatGetbizcatflowdetailRespInfo info) {
            this.info = info;
        }
    }

    class WeChatGetcategoryrelationlistReq {
        /**
         * 是否过滤状态
         */
        @JsonProperty("is_filter_status")
        private Boolean isFilterStatus;
        /**
         * 当is_filter_status = true时，过滤的状态。
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;

        public Boolean getIsFilterStatus() {
            return isFilterStatus;
        }

        public void setIsFilterStatus(Boolean isFilterStatus) {
            this.isFilterStatus = isFilterStatus;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetcategoryrelationlistRespList {
        /**
         * 类目id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类目状态, 1生效中，2已失效
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 失效原因
         */
        @JsonProperty("uneffective_reason")
        private String uneffectiveReason;
        /**
         * 生效时间
         */
        @JsonProperty("effective_time")
        private Integer effectiveTime;
        /**
         * 失效时间
         */
        @JsonProperty("uneffective_time")
        private Integer uneffectiveTime;
        /**
         * 类目资质id
         */
        @JsonProperty("qua_id")
        private Integer quaId;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getUneffectiveReason() {
            return uneffectiveReason;
        }

        public void setUneffectiveReason(String uneffectiveReason) {
            this.uneffectiveReason = uneffectiveReason;
        }

        public Integer getEffectiveTime() {
            return effectiveTime;
        }

        public void setEffectiveTime(Integer effectiveTime) {
            this.effectiveTime = effectiveTime;
        }

        public Integer getUneffectiveTime() {
            return uneffectiveTime;
        }

        public void setUneffectiveTime(Integer uneffectiveTime) {
            this.uneffectiveTime = uneffectiveTime;
        }

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }
    }

    class WeChatGetcategoryrelationlistResp extends WeChatBaseResp {
        /**
         * 店铺类目权限列表
         */
        @JsonProperty("list")
        private List<WeChatGetcategoryrelationlistRespList> list;

        public List<WeChatGetcategoryrelationlistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetcategoryrelationlistRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetcategoryrelationdetailReq {
        /**
         * 类目 ID
         */
        @JsonProperty("category_id")
        private Integer categoryId;

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }
    }

    class WeChatGetcategoryrelationdetailRespAuditInfoBrandList {
        /**
         * 品牌 ID
         */
        @JsonProperty("brand_id")
        private Integer brandId;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicenseLicenseFieldList {
        /**
         * 证照填写字段 key
         */
        @JsonProperty("key")
        private String key;
        /**
         * 证照填写字段 value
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

    class WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicense {
        /**
         * 证照 ID
         */
        @JsonProperty("license_id")
        private Integer licenseId;
        /**
         * 证照材料
         */
        @JsonProperty("file_id_list")
        private List<Integer> fileIdList;
        /**
         * 证照填写字段列表
         */
        @JsonProperty("license_field_list")
        private List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList;

        public Integer getLicenseId() {
            return licenseId;
        }

        public void setLicenseId(Integer licenseId) {
            this.licenseId = licenseId;
        }

        public List<Integer> getFileIdList() {
            return fileIdList;
        }

        public void setFileIdList(List<Integer> fileIdList) {
            this.fileIdList = fileIdList;
        }

        public List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicenseLicenseFieldList> getLicenseFieldList() {
            return licenseFieldList;
        }

        public void setLicenseFieldList(List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicenseLicenseFieldList> licenseFieldList) {
            this.licenseFieldList = licenseFieldList;
        }
    }

    class WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupList {
        /**
         * 证照组 ID
         */
        @JsonProperty("license_group_id")
        private Integer licenseGroupId;
        /**
         * 证照详情
         */
        @JsonProperty("license")
        private WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicense license;

        public Integer getLicenseGroupId() {
            return licenseGroupId;
        }

        public void setLicenseGroupId(Integer licenseGroupId) {
            this.licenseGroupId = licenseGroupId;
        }

        public WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicense getLicense() {
            return license;
        }

        public void setLicense(WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupListLicense license) {
            this.license = license;
        }
    }

    class WeChatGetcategoryrelationdetailRespAuditInfo {
        /**
         * 类目 ID
         */
        @JsonProperty("level3")
        private Integer level3;
        /**
         * 资质资料
         */
        @JsonProperty("certificate")
        private List<String> certificate;
        /**
         * brand_list
         */
        @JsonProperty("brand_list")
        private List<WeChatGetcategoryrelationdetailRespAuditInfoBrandList> brandList;
        /**
         * 报备函
         */
        @JsonProperty("baobeihan")
        private List<String> baobeihan;
        /**
         * 经营证明
         */
        @JsonProperty("jingyingzhengming")
        private List<String> jingyingzhengming;
        /**
         * 经营平台
         */
        @JsonProperty("jingyingpingtai")
        private String jingyingpingtai;
        /**
         * 帐号名称
         */
        @JsonProperty("zhanghaomingcheng")
        private String zhanghaomingcheng;
        /**
         * 入驻证明
         */
        @JsonProperty("ruzhuzhizhi")
        private List<String> ruzhuzhizhi;
        /**
         * 带货口碑
         */
        @JsonProperty("daihuokoubei")
        private List<String> daihuokoubei;
        /**
         * 经营流水
         */
        @JsonProperty("jingyingliushui")
        private List<String> jingyingliushui;
        /**
         * 补充材料
         */
        @JsonProperty("buchongcailiao")
        private List<String> buchongcailiao;
        /**
         * 证照信息
         */
        @JsonProperty("license_group_list")
        private List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupList> licenseGroupList;
        /**
         * 承诺函
         */
        @JsonProperty("commitment_letter_list")
        private List<String> commitmentLetterList;
        /**
         * 账号链接
         */
        @JsonProperty("account_link")
        private String accountLink;
        /**
         * 是否为新版证照组申请流程
         */
        @JsonProperty("is_new_apply_cat")
        private Boolean isNewApplyCat;

        public Integer getLevel3() {
            return level3;
        }

        public void setLevel3(Integer level3) {
            this.level3 = level3;
        }

        public List<String> getCertificate() {
            return certificate;
        }

        public void setCertificate(List<String> certificate) {
            this.certificate = certificate;
        }

        public List<WeChatGetcategoryrelationdetailRespAuditInfoBrandList> getBrandList() {
            return brandList;
        }

        public void setBrandList(List<WeChatGetcategoryrelationdetailRespAuditInfoBrandList> brandList) {
            this.brandList = brandList;
        }

        public List<String> getBaobeihan() {
            return baobeihan;
        }

        public void setBaobeihan(List<String> baobeihan) {
            this.baobeihan = baobeihan;
        }

        public List<String> getJingyingzhengming() {
            return jingyingzhengming;
        }

        public void setJingyingzhengming(List<String> jingyingzhengming) {
            this.jingyingzhengming = jingyingzhengming;
        }

        public String getJingyingpingtai() {
            return jingyingpingtai;
        }

        public void setJingyingpingtai(String jingyingpingtai) {
            this.jingyingpingtai = jingyingpingtai;
        }

        public String getZhanghaomingcheng() {
            return zhanghaomingcheng;
        }

        public void setZhanghaomingcheng(String zhanghaomingcheng) {
            this.zhanghaomingcheng = zhanghaomingcheng;
        }

        public List<String> getRuzhuzhizhi() {
            return ruzhuzhizhi;
        }

        public void setRuzhuzhizhi(List<String> ruzhuzhizhi) {
            this.ruzhuzhizhi = ruzhuzhizhi;
        }

        public List<String> getDaihuokoubei() {
            return daihuokoubei;
        }

        public void setDaihuokoubei(List<String> daihuokoubei) {
            this.daihuokoubei = daihuokoubei;
        }

        public List<String> getJingyingliushui() {
            return jingyingliushui;
        }

        public void setJingyingliushui(List<String> jingyingliushui) {
            this.jingyingliushui = jingyingliushui;
        }

        public List<String> getBuchongcailiao() {
            return buchongcailiao;
        }

        public void setBuchongcailiao(List<String> buchongcailiao) {
            this.buchongcailiao = buchongcailiao;
        }

        public List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupList> getLicenseGroupList() {
            return licenseGroupList;
        }

        public void setLicenseGroupList(List<WeChatGetcategoryrelationdetailRespAuditInfoLicenseGroupList> licenseGroupList) {
            this.licenseGroupList = licenseGroupList;
        }

        public List<String> getCommitmentLetterList() {
            return commitmentLetterList;
        }

        public void setCommitmentLetterList(List<String> commitmentLetterList) {
            this.commitmentLetterList = commitmentLetterList;
        }

        public String getAccountLink() {
            return accountLink;
        }

        public void setAccountLink(String accountLink) {
            this.accountLink = accountLink;
        }

        public Boolean getIsNewApplyCat() {
            return isNewApplyCat;
        }

        public void setIsNewApplyCat(Boolean isNewApplyCat) {
            this.isNewApplyCat = isNewApplyCat;
        }
    }

    class WeChatGetcategoryrelationdetailResp extends WeChatBaseResp {
        /**
         * 类目 ID
         */
        @JsonProperty("category_id")
        private Integer categoryId;
        /**
         * 类目状态。1=生效中，2=已失效
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 失效原因
         */
        @JsonProperty("uneffective_reason")
        private String uneffectiveReason;
        /**
         * 审核材料
         */
        @JsonProperty("audit_info")
        private WeChatGetcategoryrelationdetailRespAuditInfo auditInfo;
        /**
         * 生效时间
         */
        @JsonProperty("effective_time")
        private Integer effectiveTime;
        /**
         * 失效时间
         */
        @JsonProperty("uneffective_time")
        private Integer uneffectiveTime;
        /**
         * 类目资质 ID
         */
        @JsonProperty("qua_id")
        private Integer quaId;

        public Integer getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getUneffectiveReason() {
            return uneffectiveReason;
        }

        public void setUneffectiveReason(String uneffectiveReason) {
            this.uneffectiveReason = uneffectiveReason;
        }

        public WeChatGetcategoryrelationdetailRespAuditInfo getAuditInfo() {
            return auditInfo;
        }

        public void setAuditInfo(WeChatGetcategoryrelationdetailRespAuditInfo auditInfo) {
            this.auditInfo = auditInfo;
        }

        public Integer getEffectiveTime() {
            return effectiveTime;
        }

        public void setEffectiveTime(Integer effectiveTime) {
            this.effectiveTime = effectiveTime;
        }

        public Integer getUneffectiveTime() {
            return uneffectiveTime;
        }

        public void setUneffectiveTime(Integer uneffectiveTime) {
            this.uneffectiveTime = uneffectiveTime;
        }

        public Integer getQuaId() {
            return quaId;
        }

        public void setQuaId(Integer quaId) {
            this.quaId = quaId;
        }
    }

    class WeChatCancelauditcategoryReq {
        /**
         * 提交审核时返回的id，申请类目接口获得
         */
        @JsonProperty("audit_id")
        private String auditId;

        public String getAuditId() {
            return auditId;
        }

        public void setAuditId(String auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatCancelauditcategoryResp extends WeChatBaseResp {
    }
}
