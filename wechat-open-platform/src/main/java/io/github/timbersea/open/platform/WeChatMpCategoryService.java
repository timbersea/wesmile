package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 小程序类目管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpCategoryService {

    /**
     * 获取可设置的所有类目
     * 接口英文名：getAllCategories
     * 本接口可以获取该小程序允许设置的所有类目且仅支持获取一级类目和二级类目，注意不同主体所允许设置的类目不同。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @GET("cgi-bin/wxopen/getallcategories")
    WeChatGetAllCategoriesResp getAllCategories();

    /**
     * 获取已设置的所有类目
     * 接口英文名：getSettingCategories
     * 使用本接口获取小程序已设置的所有类目。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @GET("cgi-bin/wxopen/getcategory")
    WeChatGetSettingCategoriesResp getSettingCategories();

    /**
     * 获取不同类型主体可设置的类目
     * 接口英文名：getAllCategoriesByType
     * 本接口用于获取不同主体对应的可设置的类目信息，使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/wxopen/getcategoriesbytype")
    WeChatGetAllCategoriesByTypeResp getAllCategoriesByType(
            @Body WeChatGetAllCategoriesByTypeReq req);

    /**
     * 添加类目
     * 接口英文名：addCategory
     * 调用本接口可以给小程序添加类目，添加的类目需要在[所有可设置的类目列表](api_getallcategories)中。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/wxopen/addcategory")
    WeChatAddCategoryResp addCategory(
            @Body WeChatAddCategoryReq req);

    /**
     * 删除类目
     * 接口英文名：deleteCategory
     * 调用本接口可以删除小程序的指定类目。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/wxopen/deletecategory")
    WeChatDeleteCategoryResp deleteCategory(
            @Body WeChatDeleteCategoryReq req);

    /**
     * 修改类目资质信息
     * 接口英文名：modifyCategory
     * 通过[获取已设置的类目列表接口](api_getsettingcategories)
     * 可以获取当前小程序已设置的类目列表。如果某一下类目审核不通过需要补充或者修改资质信息，可以调用本接口进行处理。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("cgi-bin/wxopen/modifycategory")
    WeChatModifyCategoryResp modifyCategory(
            @Body WeChatModifyCategoryReq req);

    /**
     * 获取类目名称信息
     * 接口英文名：getAllCategoryName
     * 接口可获取已设置的二级类目及用于代码审核的可选三级类目。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @GET("wxa/get_category")
    WeChatGetAllCategoryNameResp getAllCategoryName();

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

    class WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterListInnerList {
        /**
         * 资质文件名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 资质文件示例
         */
        @JsonProperty("url")
        private String url;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterList {
        /**
         * inner_list
         */
        @JsonProperty("inner_list")
        private List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterListInnerList> innerList;

        public List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterListInnerList> getInnerList() {
            return innerList;
        }

        public void setInnerList(List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterListInnerList> innerList) {
            this.innerList = innerList;
        }
    }

    class WeChatGetAllCategoriesRespCategoriesListCategoriesQualify {
        /**
         * 资质证明列表
         */
        @JsonProperty("exter_list")
        private List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterList> exterList;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;

        public List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterList> getExterList() {
            return exterList;
        }

        public void setExterList(List<WeChatGetAllCategoriesRespCategoriesListCategoriesQualifyExterList> exterList) {
            this.exterList = exterList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatGetAllCategoriesRespCategoriesListCategories {
        /**
         * 类目 ID
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 类目层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 类目父级 ID
         */
        @JsonProperty("father")
        private Integer father;
        /**
         * 子级类目 ID
         */
        @JsonProperty("children")
        private String children;
        /**
         * 是否为敏感类目（1 为敏感类目，需要提供相应资质审核；0 为非
         * 敏感类目，无需审核）
         */
        @JsonProperty("sensitive_type")
        private Integer sensitiveType;
        /**
         * sensitive_type 为 1 的类目需要提供的资质证明,通过qualify.e
         * xter_list.inner_list.name可查看资质名称。
         */
        @JsonProperty("qualify")
        private WeChatGetAllCategoriesRespCategoriesListCategoriesQualify qualify;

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

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getFather() {
            return father;
        }

        public void setFather(Integer father) {
            this.father = father;
        }

        public String getChildren() {
            return children;
        }

        public void setChildren(String children) {
            this.children = children;
        }

        public Integer getSensitiveType() {
            return sensitiveType;
        }

        public void setSensitiveType(Integer sensitiveType) {
            this.sensitiveType = sensitiveType;
        }

        public WeChatGetAllCategoriesRespCategoriesListCategoriesQualify getQualify() {
            return qualify;
        }

        public void setQualify(WeChatGetAllCategoriesRespCategoriesListCategoriesQualify qualify) {
            this.qualify = qualify;
        }
    }

    class WeChatGetAllCategoriesRespCategoriesList {
        /**
         * 类目信息
         */
        @JsonProperty("categories")
        private List<WeChatGetAllCategoriesRespCategoriesListCategories> categories;

        public List<WeChatGetAllCategoriesRespCategoriesListCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatGetAllCategoriesRespCategoriesListCategories> categories) {
            this.categories = categories;
        }
    }

    class WeChatGetAllCategoriesResp extends WeChatBaseResp {
        /**
         * 类目信息列表
         */
        @JsonProperty("categories_list")
        private WeChatGetAllCategoriesRespCategoriesList categoriesList;

        public WeChatGetAllCategoriesRespCategoriesList getCategoriesList() {
            return categoriesList;
        }

        public void setCategoriesList(WeChatGetAllCategoriesRespCategoriesList categoriesList) {
            this.categoriesList = categoriesList;
        }
    }

    class WeChatGetSettingCategoriesRespCategories {
        /**
         * 一级类目 ID
         */
        @JsonProperty("first")
        private Integer first;
        /**
         * 一级类目名称
         */
        @JsonProperty("first_name")
        private String firstName;
        /**
         * 二级类目 ID
         */
        @JsonProperty("second")
        private Integer second;
        /**
         * 二级类目名称
         */
        @JsonProperty("second_name")
        private String secondName;
        /**
         * 审核状态（1 审核中 2 审核不通过 3 审核通过）
         */
        @JsonProperty("audit_status")
        private Integer auditStatus;
        /**
         * 审核不通过的原因
         */
        @JsonProperty("audit_reason")
        private String auditReason;

        public Integer getFirst() {
            return first;
        }

        public void setFirst(Integer first) {
            this.first = first;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public Integer getSecond() {
            return second;
        }

        public void setSecond(Integer second) {
            this.second = second;
        }

        public String getSecondName() {
            return secondName;
        }

        public void setSecondName(String secondName) {
            this.secondName = secondName;
        }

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

    class WeChatGetSettingCategoriesResp extends WeChatBaseResp {
        /**
         * 已设置的类目信息列表
         */
        @JsonProperty("categories")
        private List<WeChatGetSettingCategoriesRespCategories> categories;
        /**
         * 一个更改周期内可以添加类目的次数
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 本更改周期内还可以添加类目的次数
         */
        @JsonProperty("quota")
        private Integer quota;
        /**
         * 最多可以设置的类目数量
         */
        @JsonProperty("category_limit")
        private Integer categoryLimit;

        public List<WeChatGetSettingCategoriesRespCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatGetSettingCategoriesRespCategories> categories) {
            this.categories = categories;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public Integer getQuota() {
            return quota;
        }

        public void setQuota(Integer quota) {
            this.quota = quota;
        }

        public Integer getCategoryLimit() {
            return categoryLimit;
        }

        public void setCategoryLimit(Integer categoryLimit) {
            this.categoryLimit = categoryLimit;
        }
    }

    class WeChatGetAllCategoriesByTypeReq {
        /**
         * 如果不填，默认传0；个人主体是0；企业主体是1；政府是2；媒体
         * 是3；其他组织是4
         */
        @JsonProperty("verify_type")
        private Integer verifyType;

        public Integer getVerifyType() {
            return verifyType;
        }

        public void setVerifyType(Integer verifyType) {
            this.verifyType = verifyType;
        }
    }

    class WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterListInnerList {
        /**
         * 资质文件名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 资质文件示例
         */
        @JsonProperty("url")
        private String url;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterList {
        /**
         * inner_list
         */
        @JsonProperty("inner_list")
        private List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterListInnerList> innerList;

        public List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterListInnerList> getInnerList() {
            return innerList;
        }

        public void setInnerList(List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterListInnerList> innerList) {
            this.innerList = innerList;
        }
    }

    class WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualify {
        /**
         * 资质证明列表
         */
        @JsonProperty("exter_list")
        private List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterList> exterList;
        /**
         * 备注
         */
        @JsonProperty("remark")
        private String remark;

        public List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterList> getExterList() {
            return exterList;
        }

        public void setExterList(List<WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualifyExterList> exterList) {
            this.exterList = exterList;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }

    class WeChatGetAllCategoriesByTypeRespCategoriesListCategories {
        /**
         * 类目 ID
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类目名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 类目层级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 类目父级 ID
         */
        @JsonProperty("father")
        private Integer father;
        /**
         * 子级类目 ID
         */
        @JsonProperty("children")
        private String children;
        /**
         * 是否为敏感类目（1 为敏感类目，需要提供相应资质审核；0 为非
         * 敏感类目，无需审核）
         */
        @JsonProperty("sensitive_type")
        private Integer sensitiveType;
        /**
         * sensitive_type 为 1 的类目需要提供的资质证明,通过qualify.e
         * xter_list.inner_list.name可查看资质名称。
         */
        @JsonProperty("qualify")
        private WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualify qualify;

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

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getFather() {
            return father;
        }

        public void setFather(Integer father) {
            this.father = father;
        }

        public String getChildren() {
            return children;
        }

        public void setChildren(String children) {
            this.children = children;
        }

        public Integer getSensitiveType() {
            return sensitiveType;
        }

        public void setSensitiveType(Integer sensitiveType) {
            this.sensitiveType = sensitiveType;
        }

        public WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualify getQualify() {
            return qualify;
        }

        public void setQualify(WeChatGetAllCategoriesByTypeRespCategoriesListCategoriesQualify qualify) {
            this.qualify = qualify;
        }
    }

    class WeChatGetAllCategoriesByTypeRespCategoriesList {
        /**
         * 类目信息
         */
        @JsonProperty("categories")
        private List<WeChatGetAllCategoriesByTypeRespCategoriesListCategories> categories;

        public List<WeChatGetAllCategoriesByTypeRespCategoriesListCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatGetAllCategoriesByTypeRespCategoriesListCategories> categories) {
            this.categories = categories;
        }
    }

    class WeChatGetAllCategoriesByTypeResp extends WeChatBaseResp {
        /**
         * 类目信息列表
         */
        @JsonProperty("categories_list")
        private WeChatGetAllCategoriesByTypeRespCategoriesList categoriesList;

        public WeChatGetAllCategoriesByTypeRespCategoriesList getCategoriesList() {
            return categoriesList;
        }

        public void setCategoriesList(WeChatGetAllCategoriesByTypeRespCategoriesList categoriesList) {
            this.categoriesList = categoriesList;
        }
    }

    class WeChatAddCategoryReqCategoriesCerticates {
        /**
         * 资质名称
         */
        @JsonProperty("key")
        private String key;
        /**
         * 资质图片，要填media_id(可通过新增临时素材接口获取)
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

    class WeChatAddCategoryReqCategories {
        /**
         * 一级类目 ID
         */
        @JsonProperty("first")
        private Integer first;
        /**
         * 二级类目 ID
         */
        @JsonProperty("second")
        private Integer second;
        /**
         * 资质信息列表。如果需要资质的类目，则该字段必填
         */
        @JsonProperty("certicates")
        private List<WeChatAddCategoryReqCategoriesCerticates> certicates;

        public Integer getFirst() {
            return first;
        }

        public void setFirst(Integer first) {
            this.first = first;
        }

        public Integer getSecond() {
            return second;
        }

        public void setSecond(Integer second) {
            this.second = second;
        }

        public List<WeChatAddCategoryReqCategoriesCerticates> getCerticates() {
            return certicates;
        }

        public void setCerticates(List<WeChatAddCategoryReqCategoriesCerticates> certicates) {
            this.certicates = certicates;
        }
    }

    class WeChatAddCategoryReq {
        /**
         * 类目信息列表
         */
        @JsonProperty("categories")
        private List<WeChatAddCategoryReqCategories> categories;

        public List<WeChatAddCategoryReqCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatAddCategoryReqCategories> categories) {
            this.categories = categories;
        }
    }

    class WeChatAddCategoryResp extends WeChatBaseResp {
    }

    class WeChatDeleteCategoryReq {
        /**
         * 一级类目 ID
         */
        @JsonProperty("first")
        private Integer first;
        /**
         * 二级类目 ID
         */
        @JsonProperty("second")
        private Integer second;

        public Integer getFirst() {
            return first;
        }

        public void setFirst(Integer first) {
            this.first = first;
        }

        public Integer getSecond() {
            return second;
        }

        public void setSecond(Integer second) {
            this.second = second;
        }
    }

    class WeChatDeleteCategoryResp extends WeChatBaseResp {
    }

    class WeChatModifyCategoryReqCerticates {
        /**
         * 资质名称
         */
        @JsonProperty("key")
        private String key;
        /**
         * 资质图片，要填media_id(可通过新增临时素材接口获取)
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

    class WeChatModifyCategoryReq {
        /**
         * 一级类目 ID
         */
        @JsonProperty("first")
        private Integer first;
        /**
         * 二级类目 ID
         */
        @JsonProperty("second")
        private Integer second;
        /**
         * 资质信息列表
         */
        @JsonProperty("certicates")
        private List<WeChatModifyCategoryReqCerticates> certicates;

        public Integer getFirst() {
            return first;
        }

        public void setFirst(Integer first) {
            this.first = first;
        }

        public Integer getSecond() {
            return second;
        }

        public void setSecond(Integer second) {
            this.second = second;
        }

        public List<WeChatModifyCategoryReqCerticates> getCerticates() {
            return certicates;
        }

        public void setCerticates(List<WeChatModifyCategoryReqCerticates> certicates) {
            this.certicates = certicates;
        }
    }

    class WeChatModifyCategoryResp extends WeChatBaseResp {
    }

    class WeChatGetAllCategoryNameRespCategoryList {
        /**
         * 一级类目
         */
        @JsonProperty("first_class")
        private String firstClass;
        /**
         * 二级类目
         */
        @JsonProperty("second_class")
        private String secondClass;
        /**
         * 三级类目
         */
        @JsonProperty("third_class")
        private String thirdClass;
        /**
         * 一级类目id
         */
        @JsonProperty("first_id")
        private Integer firstId;
        /**
         * 二级类目id
         */
        @JsonProperty("second_id")
        private Integer secondId;
        /**
         * 三级类目id
         */
        @JsonProperty("third_id")
        private Integer thirdId;

        public String getFirstClass() {
            return firstClass;
        }

        public void setFirstClass(String firstClass) {
            this.firstClass = firstClass;
        }

        public String getSecondClass() {
            return secondClass;
        }

        public void setSecondClass(String secondClass) {
            this.secondClass = secondClass;
        }

        public String getThirdClass() {
            return thirdClass;
        }

        public void setThirdClass(String thirdClass) {
            this.thirdClass = thirdClass;
        }

        public Integer getFirstId() {
            return firstId;
        }

        public void setFirstId(Integer firstId) {
            this.firstId = firstId;
        }

        public Integer getSecondId() {
            return secondId;
        }

        public void setSecondId(Integer secondId) {
            this.secondId = secondId;
        }

        public Integer getThirdId() {
            return thirdId;
        }

        public void setThirdId(Integer thirdId) {
            this.thirdId = thirdId;
        }
    }

    class WeChatGetAllCategoryNameResp extends WeChatBaseResp {
        /**
         * 类目信息列表
         */
        @JsonProperty("category_list")
        private List<WeChatGetAllCategoryNameRespCategoryList> categoryList;

        public List<WeChatGetAllCategoryNameRespCategoryList> getCategoryList() {
            return categoryList;
        }

        public void setCategoryList(List<WeChatGetAllCategoryNameRespCategoryList> categoryList) {
            this.categoryList = categoryList;
        }
    }
}
