package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 品牌资质接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopBrandQualificationService {

    /**
     * 新增品牌资质
     * 接口英文名：addbrandlogic
     * 通过该接口可以新增品牌资质。调用该接口会自动提交审核，审核结果通过品牌资质事件通知推送。
     */
    @POST("shop/ec/brand/add")
    WeChatAddbrandlogicResp addbrandlogic(
            @Body WeChatAddbrandlogicReq req);

    /**
     * 获取品牌库列表
     * 接口英文名：getallbrandslogic
     * 通过该接口可以获取微信小店的品牌库列表。品牌库是微信小店维护的全局品牌数据，新增品牌资质前需先通过本接口获取目标品牌的 brand_id。
     */
    @POST("shop/ec/brand/all")
    WeChatGetallbrandslogicResp getallbrandslogic(
            @Body WeChatGetallbrandslogicReq req);

    /**
     * 撤回品牌资质审核
     * 接口英文名：cancelauditbrandlogic
     * 通过该接口可以撤回品牌资质审核。处于审核中状态的品牌资质，需先撤回审核后才能重新提交更新。
     */
    @POST("shop/ec/brand/audit/cancel")
    WeChatCancelauditbrandlogicResp cancelauditbrandlogic(
            @Body WeChatCancelauditbrandlogicReq req);

    /**
     * 删除品牌资质
     * 接口英文名：deletebrandlogic
     * 通过该接口可以删除品牌资质。
     */
    @POST("channels/ec/brand/delete")
    WeChatDeletebrandlogicResp deletebrandlogic(
            @Body WeChatDeletebrandlogicReq req);

    /**
     * 获取品牌资质申请详情
     * 接口英文名：getbrandlogic
     * 通过该接口可以获取指定品牌资质申请单的详情。
     */
    @POST("channels/ec/brand/get")
    WeChatGetbrandlogicResp getbrandlogic(
            @Body WeChatGetbrandlogicReq req);

    /**
     * 获取品牌资质申请列表
     * 接口英文名：getbrandlistlogic
     * 通过该接口可以分页拉取品牌资质申请单列表，可按状态筛选。
     */
    @POST("channels/ec/brand/list/get")
    WeChatGetbrandlistlogicResp getbrandlistlogic(
            @Body WeChatGetbrandlistlogicReq req);

    /**
     * 更新品牌资质
     * 接口英文名：updatebrandlogic
     * 通过该接口可以更新品牌资质。调用该接口会自动提交审核，审核结果通过品牌资质事件通知推送。
     */
    @POST("channels/ec/brand/update")
    WeChatUpdatebrandlogicResp updatebrandlogic(
            @Body WeChatUpdatebrandlogicReq req);

    /**
     * 获取生效中的品牌资质列表
     * 接口英文名：getvalidbrandlistlogic
     * 通过该接口可以获取当前生效中（含即将过期）的品牌资质列表，可用于发布商品时选择品牌。
     */
    @POST("channels/ec/brand/valid/list/get")
    WeChatGetvalidbrandlistlogicResp getvalidbrandlistlogic(
            @Body WeChatGetvalidbrandlistlogicReq req);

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

    class WeChatAddbrandlogicReqBrandRegisterDetails {
        /**
         * 商标注册人，R 标时必填
         */
        @JsonProperty("registrant")
        private String registrant;
        /**
         * 商标注册号，R 标时必填
         */
        @JsonProperty("register_no")
        private String registerNo;
        /**
         * 商标注册有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 商标注册有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 商标注册证的 file_id，R 标时必填，限制最多传 1 张，需要先
         * 调用 [API] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("register_certifications")
        private List<String> registerCertifications;
        /**
         * 变更 / 续展证明的 file_id，限制最多传 5 张，需要先调用 [AP
         * I] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("renew_certifications")
        private List<String> renewCertifications;

        public String getRegistrant() {
            return registrant;
        }

        public void setRegistrant(String registrant) {
            this.registrant = registrant;
        }

        public String getRegisterNo() {
            return registerNo;
        }

        public void setRegisterNo(String registerNo) {
            this.registerNo = registerNo;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getRegisterCertifications() {
            return registerCertifications;
        }

        public void setRegisterCertifications(List<String> registerCertifications) {
            this.registerCertifications = registerCertifications;
        }

        public List<String> getRenewCertifications() {
            return renewCertifications;
        }

        public void setRenewCertifications(List<String> renewCertifications) {
            this.renewCertifications = renewCertifications;
        }
    }

    class WeChatAddbrandlogicReqBrandApplicationDetails {
        /**
         * 商标申请受理时间，TM 标时必填
         */
        @JsonProperty("acceptance_time")
        private Integer acceptanceTime;
        /**
         * 商标注册申请受理书 file_id，TM 标时必填，限制最多传 1 张，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("acceptance_certification")
        private List<String> acceptanceCertification;
        /**
         * 商标申请号，TM 标时必填
         */
        @JsonProperty("acceptance_no")
        private String acceptanceNo;

        public Integer getAcceptanceTime() {
            return acceptanceTime;
        }

        public void setAcceptanceTime(Integer acceptanceTime) {
            this.acceptanceTime = acceptanceTime;
        }

        public List<String> getAcceptanceCertification() {
            return acceptanceCertification;
        }

        public void setAcceptanceCertification(List<String> acceptanceCertification) {
            this.acceptanceCertification = acceptanceCertification;
        }

        public String getAcceptanceNo() {
            return acceptanceNo;
        }

        public void setAcceptanceNo(String acceptanceNo) {
            this.acceptanceNo = acceptanceNo;
        }
    }

    class WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv1 {
        /**
         * （分级结构）品牌销售授权书的 file_id，多于一级授权时必填，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv2 {
        /**
         * （分级结构）品牌销售授权书的 file_id，多于二级授权时必填，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv3 {
        /**
         * （分级结构）品牌销售授权书的 file_id，三级授权时必填，需要
         * 先调用 [API] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatAddbrandlogicReqBrandGrantDetailsContactInfoList {
        /**
         * 联系方式类型，如联系电话
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 联系方式内容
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

    class WeChatAddbrandlogicReqBrandGrantDetails {
        /**
         * （旧结构）品牌销售授权书的 file_id，授权品牌必填，限制最多
         * 传 9 张，需要先调用 [API] 上传资质图片 / qualificationuplo
         * ad 接口上传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * 授权级数，授权品牌必填，取值 1-3
         * 非必填
         */
        @JsonProperty("grant_level")
        private Integer grantLevel;
        /**
         * （旧结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （旧结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （旧结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 品牌权利人证件照的 file_id，限制最多传 2 张，需要先调用 [A
         * PI] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("brand_owner_id_photos")
        private List<String> brandOwnerIdPhotos;
        /**
         * 是否使用分级授权书结构，大于 0 即使用。如果使用分级结构，
         * 也会兼容填充到旧结构
         * 非必填
         */
        @JsonProperty("use_split_grant_info")
        private Integer useSplitGrantInfo;
        /**
         * 一级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv1")
        private WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv1 grantInfoLv1;
        /**
         * 二级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv2")
        private WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv2 grantInfoLv2;
        /**
         * 三级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv3")
        private WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv3 grantInfoLv3;
        /**
         * 联系方式
         * 非必填
         */
        @JsonProperty("contact_info_list")
        private List<WeChatAddbrandlogicReqBrandGrantDetailsContactInfoList> contactInfoList;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
        }

        public Integer getGrantLevel() {
            return grantLevel;
        }

        public void setGrantLevel(Integer grantLevel) {
            this.grantLevel = grantLevel;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getBrandOwnerIdPhotos() {
            return brandOwnerIdPhotos;
        }

        public void setBrandOwnerIdPhotos(List<String> brandOwnerIdPhotos) {
            this.brandOwnerIdPhotos = brandOwnerIdPhotos;
        }

        public Integer getUseSplitGrantInfo() {
            return useSplitGrantInfo;
        }

        public void setUseSplitGrantInfo(Integer useSplitGrantInfo) {
            this.useSplitGrantInfo = useSplitGrantInfo;
        }

        public WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv1 getGrantInfoLv1() {
            return grantInfoLv1;
        }

        public void setGrantInfoLv1(WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv1 grantInfoLv1) {
            this.grantInfoLv1 = grantInfoLv1;
        }

        public WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv2 getGrantInfoLv2() {
            return grantInfoLv2;
        }

        public void setGrantInfoLv2(WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv2 grantInfoLv2) {
            this.grantInfoLv2 = grantInfoLv2;
        }

        public WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv3 getGrantInfoLv3() {
            return grantInfoLv3;
        }

        public void setGrantInfoLv3(WeChatAddbrandlogicReqBrandGrantDetailsGrantInfoLv3 grantInfoLv3) {
            this.grantInfoLv3 = grantInfoLv3;
        }

        public List<WeChatAddbrandlogicReqBrandGrantDetailsContactInfoList> getContactInfoList() {
            return contactInfoList;
        }

        public void setContactInfoList(List<WeChatAddbrandlogicReqBrandGrantDetailsContactInfoList> contactInfoList) {
            this.contactInfoList = contactInfoList;
        }
    }

    class WeChatAddbrandlogicReqBrand {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌商标中文名，从品牌库获取
         * 非必填
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名，从品牌库获取
         * 非必填
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 商标分类号，取值范围 1-45
         */
        @JsonProperty("classification_no")
        private String classificationNo;
        /**
         * 商标类型。1=R 标，2=TM 标
         */
        @JsonProperty("trade_mark_symbol")
        private Integer tradeMarkSymbol;
        /**
         * 注册信息
         * 非必填
         */
        @JsonProperty("register_details")
        private WeChatAddbrandlogicReqBrandRegisterDetails registerDetails;
        /**
         * 申请信息
         * 非必填
         */
        @JsonProperty("application_details")
        private WeChatAddbrandlogicReqBrandApplicationDetails applicationDetails;
        /**
         * 商标授权类型。1=自有品牌，2=授权品牌
         * 非必填
         */
        @JsonProperty("grant_type")
        private Integer grantType;
        /**
         * 品牌信息
         * 非必填
         */
        @JsonProperty("grant_details")
        private WeChatAddbrandlogicReqBrandGrantDetails grantDetails;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public String getClassificationNo() {
            return classificationNo;
        }

        public void setClassificationNo(String classificationNo) {
            this.classificationNo = classificationNo;
        }

        public Integer getTradeMarkSymbol() {
            return tradeMarkSymbol;
        }

        public void setTradeMarkSymbol(Integer tradeMarkSymbol) {
            this.tradeMarkSymbol = tradeMarkSymbol;
        }

        public WeChatAddbrandlogicReqBrandRegisterDetails getRegisterDetails() {
            return registerDetails;
        }

        public void setRegisterDetails(WeChatAddbrandlogicReqBrandRegisterDetails registerDetails) {
            this.registerDetails = registerDetails;
        }

        public WeChatAddbrandlogicReqBrandApplicationDetails getApplicationDetails() {
            return applicationDetails;
        }

        public void setApplicationDetails(WeChatAddbrandlogicReqBrandApplicationDetails applicationDetails) {
            this.applicationDetails = applicationDetails;
        }

        public Integer getGrantType() {
            return grantType;
        }

        public void setGrantType(Integer grantType) {
            this.grantType = grantType;
        }

        public WeChatAddbrandlogicReqBrandGrantDetails getGrantDetails() {
            return grantDetails;
        }

        public void setGrantDetails(WeChatAddbrandlogicReqBrandGrantDetails grantDetails) {
            this.grantDetails = grantDetails;
        }
    }

    class WeChatAddbrandlogicReq {
        /**
         * 品牌详情
         */
        @JsonProperty("brand")
        private WeChatAddbrandlogicReqBrand brand;

        public WeChatAddbrandlogicReqBrand getBrand() {
            return brand;
        }

        public void setBrand(WeChatAddbrandlogicReqBrand brand) {
            this.brand = brand;
        }
    }

    class WeChatAddbrandlogicResp extends WeChatBaseResp {
        /**
         * 审核单 ID，提交审核成功后返回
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

    class WeChatGetallbrandslogicReq {
        /**
         * 每页数量，默认 10，不超过 50
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 由上次请求返回，记录翻页的上下文，传入时会从上次返回的结果
         * 往后翻一页，不传则默认获取第一页数据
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

    class WeChatGetallbrandslogicRespBrands {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 品牌商标中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名
         */
        @JsonProperty("en_name")
        private String enName;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }
    }

    class WeChatGetallbrandslogicResp extends WeChatBaseResp {
        /**
         * 品牌库中的品牌信息
         */
        @JsonProperty("brands")
        private List<WeChatGetallbrandslogicRespBrands> brands;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 是否还有下一页内容
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;

        public List<WeChatGetallbrandslogicRespBrands> getBrands() {
            return brands;
        }

        public void setBrands(List<WeChatGetallbrandslogicRespBrands> brands) {
            this.brands = brands;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }
    }

    class WeChatCancelauditbrandlogicReq {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private String brandId;
        /**
         * 要撤销的审核单 ID，提交审核成功后返回
         */
        @JsonProperty("audit_id")
        private String auditId;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }

        public String getAuditId() {
            return auditId;
        }

        public void setAuditId(String auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatCancelauditbrandlogicResp extends WeChatBaseResp {
    }

    class WeChatDeletebrandlogicReq {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private String brandId;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatDeletebrandlogicResp extends WeChatBaseResp {
    }

    class WeChatGetbrandlogicReq {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private String brandId;

        public String getBrandId() {
            return brandId;
        }

        public void setBrandId(String brandId) {
            this.brandId = brandId;
        }
    }

    class WeChatGetbrandlogicRespBrandRegisterDetails {
        /**
         * 商标注册人
         */
        @JsonProperty("registrant")
        private String registrant;
        /**
         * 商标注册号
         */
        @JsonProperty("register_no")
        private String registerNo;
        /**
         * 商标注册有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 商标注册有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 商标注册证的 file_id
         */
        @JsonProperty("register_certifications")
        private List<String> registerCertifications;
        /**
         * 变更 / 续展证明的 file_id
         */
        @JsonProperty("renew_certifications")
        private List<String> renewCertifications;

        public String getRegistrant() {
            return registrant;
        }

        public void setRegistrant(String registrant) {
            this.registrant = registrant;
        }

        public String getRegisterNo() {
            return registerNo;
        }

        public void setRegisterNo(String registerNo) {
            this.registerNo = registerNo;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getRegisterCertifications() {
            return registerCertifications;
        }

        public void setRegisterCertifications(List<String> registerCertifications) {
            this.registerCertifications = registerCertifications;
        }

        public List<String> getRenewCertifications() {
            return renewCertifications;
        }

        public void setRenewCertifications(List<String> renewCertifications) {
            this.renewCertifications = renewCertifications;
        }
    }

    class WeChatGetbrandlogicRespBrandApplicationDetails {
        /**
         * 商标申请受理时间
         */
        @JsonProperty("acceptance_time")
        private Integer acceptanceTime;
        /**
         * 商标注册申请受理书 file_id
         */
        @JsonProperty("acceptance_certification")
        private List<String> acceptanceCertification;
        /**
         * 商标申请号
         */
        @JsonProperty("acceptance_no")
        private String acceptanceNo;

        public Integer getAcceptanceTime() {
            return acceptanceTime;
        }

        public void setAcceptanceTime(Integer acceptanceTime) {
            this.acceptanceTime = acceptanceTime;
        }

        public List<String> getAcceptanceCertification() {
            return acceptanceCertification;
        }

        public void setAcceptanceCertification(List<String> acceptanceCertification) {
            this.acceptanceCertification = acceptanceCertification;
        }

        public String getAcceptanceNo() {
            return acceptanceNo;
        }

        public void setAcceptanceNo(String acceptanceNo) {
            this.acceptanceNo = acceptanceNo;
        }
    }

    class WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv1 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv2 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv3 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlogicRespBrandGrantDetailsContactInfoList {
        /**
         * 联系方式类型，如联系电话
         */
        @JsonProperty("key")
        private String key;
        /**
         * 联系方式内容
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

    class WeChatGetbrandlogicRespBrandGrantDetails {
        /**
         * （旧结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * 授权级数，取值 1-3
         */
        @JsonProperty("grant_level")
        private Integer grantLevel;
        /**
         * （旧结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （旧结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （旧结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 品牌权利人证件照的 file_id
         */
        @JsonProperty("brand_owner_id_photos")
        private List<String> brandOwnerIdPhotos;
        /**
         * 是否使用分级授权书结构，大于 0 即使用
         */
        @JsonProperty("use_split_grant_info")
        private Integer useSplitGrantInfo;
        /**
         * 一级结构
         */
        @JsonProperty("grant_info_lv1")
        private WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv1 grantInfoLv1;
        /**
         * 二级结构
         */
        @JsonProperty("grant_info_lv2")
        private WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv2 grantInfoLv2;
        /**
         * 三级结构
         */
        @JsonProperty("grant_info_lv3")
        private WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv3 grantInfoLv3;
        /**
         * 联系方式
         */
        @JsonProperty("contact_info_list")
        private List<WeChatGetbrandlogicRespBrandGrantDetailsContactInfoList> contactInfoList;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
        }

        public Integer getGrantLevel() {
            return grantLevel;
        }

        public void setGrantLevel(Integer grantLevel) {
            this.grantLevel = grantLevel;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getBrandOwnerIdPhotos() {
            return brandOwnerIdPhotos;
        }

        public void setBrandOwnerIdPhotos(List<String> brandOwnerIdPhotos) {
            this.brandOwnerIdPhotos = brandOwnerIdPhotos;
        }

        public Integer getUseSplitGrantInfo() {
            return useSplitGrantInfo;
        }

        public void setUseSplitGrantInfo(Integer useSplitGrantInfo) {
            this.useSplitGrantInfo = useSplitGrantInfo;
        }

        public WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv1 getGrantInfoLv1() {
            return grantInfoLv1;
        }

        public void setGrantInfoLv1(WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv1 grantInfoLv1) {
            this.grantInfoLv1 = grantInfoLv1;
        }

        public WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv2 getGrantInfoLv2() {
            return grantInfoLv2;
        }

        public void setGrantInfoLv2(WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv2 grantInfoLv2) {
            this.grantInfoLv2 = grantInfoLv2;
        }

        public WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv3 getGrantInfoLv3() {
            return grantInfoLv3;
        }

        public void setGrantInfoLv3(WeChatGetbrandlogicRespBrandGrantDetailsGrantInfoLv3 grantInfoLv3) {
            this.grantInfoLv3 = grantInfoLv3;
        }

        public List<WeChatGetbrandlogicRespBrandGrantDetailsContactInfoList> getContactInfoList() {
            return contactInfoList;
        }

        public void setContactInfoList(List<WeChatGetbrandlogicRespBrandGrantDetailsContactInfoList> contactInfoList) {
            this.contactInfoList = contactInfoList;
        }
    }

    class WeChatGetbrandlogicRespBrandAuditResult {
        /**
         * 审核单 ID
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 审核不通过原因
         */
        @JsonProperty("reject_reason")
        private String rejectReason;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }
    }

    class WeChatGetbrandlogicRespBrand {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌商标中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 商标分类号，取值范围 1-45
         */
        @JsonProperty("classification_no")
        private String classificationNo;
        /**
         * 商标类型。1=R 标，2=TM 标
         */
        @JsonProperty("trade_mark_symbol")
        private Integer tradeMarkSymbol;
        /**
         * 注册信息
         */
        @JsonProperty("register_details")
        private WeChatGetbrandlogicRespBrandRegisterDetails registerDetails;
        /**
         * 申请信息
         */
        @JsonProperty("application_details")
        private WeChatGetbrandlogicRespBrandApplicationDetails applicationDetails;
        /**
         * 商标授权类型。1=自有品牌，2=授权品牌
         */
        @JsonProperty("grant_type")
        private Integer grantType;
        /**
         * 品牌信息
         */
        @JsonProperty("grant_details")
        private WeChatGetbrandlogicRespBrandGrantDetails grantDetails;
        /**
         * 品牌资质申请单状态
         */
        @JsonProperty("status")
        private Integer status;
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
         * 审核结果
         */
        @JsonProperty("audit_result")
        private WeChatGetbrandlogicRespBrandAuditResult auditResult;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public String getClassificationNo() {
            return classificationNo;
        }

        public void setClassificationNo(String classificationNo) {
            this.classificationNo = classificationNo;
        }

        public Integer getTradeMarkSymbol() {
            return tradeMarkSymbol;
        }

        public void setTradeMarkSymbol(Integer tradeMarkSymbol) {
            this.tradeMarkSymbol = tradeMarkSymbol;
        }

        public WeChatGetbrandlogicRespBrandRegisterDetails getRegisterDetails() {
            return registerDetails;
        }

        public void setRegisterDetails(WeChatGetbrandlogicRespBrandRegisterDetails registerDetails) {
            this.registerDetails = registerDetails;
        }

        public WeChatGetbrandlogicRespBrandApplicationDetails getApplicationDetails() {
            return applicationDetails;
        }

        public void setApplicationDetails(WeChatGetbrandlogicRespBrandApplicationDetails applicationDetails) {
            this.applicationDetails = applicationDetails;
        }

        public Integer getGrantType() {
            return grantType;
        }

        public void setGrantType(Integer grantType) {
            this.grantType = grantType;
        }

        public WeChatGetbrandlogicRespBrandGrantDetails getGrantDetails() {
            return grantDetails;
        }

        public void setGrantDetails(WeChatGetbrandlogicRespBrandGrantDetails grantDetails) {
            this.grantDetails = grantDetails;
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

        public WeChatGetbrandlogicRespBrandAuditResult getAuditResult() {
            return auditResult;
        }

        public void setAuditResult(WeChatGetbrandlogicRespBrandAuditResult auditResult) {
            this.auditResult = auditResult;
        }
    }

    class WeChatGetbrandlogicResp extends WeChatBaseResp {
        /**
         * 品牌资质详情
         */
        @JsonProperty("brand")
        private WeChatGetbrandlogicRespBrand brand;

        public WeChatGetbrandlogicRespBrand getBrand() {
            return brand;
        }

        public void setBrand(WeChatGetbrandlogicRespBrand brand) {
            this.brand = brand;
        }
    }

    class WeChatGetbrandlistlogicReq {
        /**
         * 每页数量，默认 10，不超过 50
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 品牌资质申请单状态筛选，不传或传 0 时返回全部
         * 非必填
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 翻页游标，首次请求传空，后续传上一次返回的 next_key，当 ne
         * xt_key 返回空时表示已到最后一页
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

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsRegisterDetails {
        /**
         * 商标注册人
         */
        @JsonProperty("registrant")
        private String registrant;
        /**
         * 商标注册号
         */
        @JsonProperty("register_no")
        private String registerNo;
        /**
         * 商标注册有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 商标注册有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 商标注册证的 file_id
         */
        @JsonProperty("register_certifications")
        private List<String> registerCertifications;
        /**
         * 变更 / 续展证明的 file_id
         */
        @JsonProperty("renew_certifications")
        private List<String> renewCertifications;

        public String getRegistrant() {
            return registrant;
        }

        public void setRegistrant(String registrant) {
            this.registrant = registrant;
        }

        public String getRegisterNo() {
            return registerNo;
        }

        public void setRegisterNo(String registerNo) {
            this.registerNo = registerNo;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getRegisterCertifications() {
            return registerCertifications;
        }

        public void setRegisterCertifications(List<String> registerCertifications) {
            this.registerCertifications = registerCertifications;
        }

        public List<String> getRenewCertifications() {
            return renewCertifications;
        }

        public void setRenewCertifications(List<String> renewCertifications) {
            this.renewCertifications = renewCertifications;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsApplicationDetails {
        /**
         * 商标申请受理时间
         */
        @JsonProperty("acceptance_time")
        private Integer acceptanceTime;
        /**
         * 商标注册申请受理书 file_id
         */
        @JsonProperty("acceptance_certification")
        private List<String> acceptanceCertification;
        /**
         * 商标申请号
         */
        @JsonProperty("acceptance_no")
        private String acceptanceNo;

        public Integer getAcceptanceTime() {
            return acceptanceTime;
        }

        public void setAcceptanceTime(Integer acceptanceTime) {
            this.acceptanceTime = acceptanceTime;
        }

        public List<String> getAcceptanceCertification() {
            return acceptanceCertification;
        }

        public void setAcceptanceCertification(List<String> acceptanceCertification) {
            this.acceptanceCertification = acceptanceCertification;
        }

        public String getAcceptanceNo() {
            return acceptanceNo;
        }

        public void setAcceptanceNo(String acceptanceNo) {
            this.acceptanceNo = acceptanceNo;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsGrantDetailsContactInfoList {
        /**
         * 联系方式类型，如联系电话
         */
        @JsonProperty("key")
        private String key;
        /**
         * 联系方式内容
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

    class WeChatGetbrandlistlogicRespBrandsGrantDetails {
        /**
         * （旧结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * 授权级数，取值 1-3
         */
        @JsonProperty("grant_level")
        private Integer grantLevel;
        /**
         * （旧结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （旧结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （旧结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 品牌权利人证件照的 file_id
         */
        @JsonProperty("brand_owner_id_photos")
        private List<String> brandOwnerIdPhotos;
        /**
         * 是否使用分级授权书结构，大于 0 即使用
         */
        @JsonProperty("use_split_grant_info")
        private Integer useSplitGrantInfo;
        /**
         * 一级结构
         */
        @JsonProperty("grant_info_lv1")
        private WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 grantInfoLv1;
        /**
         * 二级结构
         */
        @JsonProperty("grant_info_lv2")
        private WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 grantInfoLv2;
        /**
         * 三级结构
         */
        @JsonProperty("grant_info_lv3")
        private WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 grantInfoLv3;
        /**
         * 联系方式
         */
        @JsonProperty("contact_info_list")
        private List<WeChatGetbrandlistlogicRespBrandsGrantDetailsContactInfoList> contactInfoList;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
        }

        public Integer getGrantLevel() {
            return grantLevel;
        }

        public void setGrantLevel(Integer grantLevel) {
            this.grantLevel = grantLevel;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getBrandOwnerIdPhotos() {
            return brandOwnerIdPhotos;
        }

        public void setBrandOwnerIdPhotos(List<String> brandOwnerIdPhotos) {
            this.brandOwnerIdPhotos = brandOwnerIdPhotos;
        }

        public Integer getUseSplitGrantInfo() {
            return useSplitGrantInfo;
        }

        public void setUseSplitGrantInfo(Integer useSplitGrantInfo) {
            this.useSplitGrantInfo = useSplitGrantInfo;
        }

        public WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 getGrantInfoLv1() {
            return grantInfoLv1;
        }

        public void setGrantInfoLv1(WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 grantInfoLv1) {
            this.grantInfoLv1 = grantInfoLv1;
        }

        public WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 getGrantInfoLv2() {
            return grantInfoLv2;
        }

        public void setGrantInfoLv2(WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 grantInfoLv2) {
            this.grantInfoLv2 = grantInfoLv2;
        }

        public WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 getGrantInfoLv3() {
            return grantInfoLv3;
        }

        public void setGrantInfoLv3(WeChatGetbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 grantInfoLv3) {
            this.grantInfoLv3 = grantInfoLv3;
        }

        public List<WeChatGetbrandlistlogicRespBrandsGrantDetailsContactInfoList> getContactInfoList() {
            return contactInfoList;
        }

        public void setContactInfoList(List<WeChatGetbrandlistlogicRespBrandsGrantDetailsContactInfoList> contactInfoList) {
            this.contactInfoList = contactInfoList;
        }
    }

    class WeChatGetbrandlistlogicRespBrandsAuditResult {
        /**
         * 审核单 ID
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 审核不通过原因
         */
        @JsonProperty("reject_reason")
        private String rejectReason;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }
    }

    class WeChatGetbrandlistlogicRespBrands {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌商标中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 商标分类号，取值范围 1-45
         */
        @JsonProperty("classification_no")
        private String classificationNo;
        /**
         * 商标类型。1=R 标，2=TM 标
         */
        @JsonProperty("trade_mark_symbol")
        private Integer tradeMarkSymbol;
        /**
         * 注册信息
         */
        @JsonProperty("register_details")
        private WeChatGetbrandlistlogicRespBrandsRegisterDetails registerDetails;
        /**
         * 申请信息
         */
        @JsonProperty("application_details")
        private WeChatGetbrandlistlogicRespBrandsApplicationDetails applicationDetails;
        /**
         * 商标授权类型。1=自有品牌，2=授权品牌
         */
        @JsonProperty("grant_type")
        private Integer grantType;
        /**
         * 品牌信息
         */
        @JsonProperty("grant_details")
        private WeChatGetbrandlistlogicRespBrandsGrantDetails grantDetails;
        /**
         * 品牌资质申请单状态
         */
        @JsonProperty("status")
        private Integer status;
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
         * 审核结果
         */
        @JsonProperty("audit_result")
        private WeChatGetbrandlistlogicRespBrandsAuditResult auditResult;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public String getClassificationNo() {
            return classificationNo;
        }

        public void setClassificationNo(String classificationNo) {
            this.classificationNo = classificationNo;
        }

        public Integer getTradeMarkSymbol() {
            return tradeMarkSymbol;
        }

        public void setTradeMarkSymbol(Integer tradeMarkSymbol) {
            this.tradeMarkSymbol = tradeMarkSymbol;
        }

        public WeChatGetbrandlistlogicRespBrandsRegisterDetails getRegisterDetails() {
            return registerDetails;
        }

        public void setRegisterDetails(WeChatGetbrandlistlogicRespBrandsRegisterDetails registerDetails) {
            this.registerDetails = registerDetails;
        }

        public WeChatGetbrandlistlogicRespBrandsApplicationDetails getApplicationDetails() {
            return applicationDetails;
        }

        public void setApplicationDetails(WeChatGetbrandlistlogicRespBrandsApplicationDetails applicationDetails) {
            this.applicationDetails = applicationDetails;
        }

        public Integer getGrantType() {
            return grantType;
        }

        public void setGrantType(Integer grantType) {
            this.grantType = grantType;
        }

        public WeChatGetbrandlistlogicRespBrandsGrantDetails getGrantDetails() {
            return grantDetails;
        }

        public void setGrantDetails(WeChatGetbrandlistlogicRespBrandsGrantDetails grantDetails) {
            this.grantDetails = grantDetails;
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

        public WeChatGetbrandlistlogicRespBrandsAuditResult getAuditResult() {
            return auditResult;
        }

        public void setAuditResult(WeChatGetbrandlistlogicRespBrandsAuditResult auditResult) {
            this.auditResult = auditResult;
        }
    }

    class WeChatGetbrandlistlogicResp extends WeChatBaseResp {
        /**
         * 品牌资质申请单列表
         */
        @JsonProperty("brands")
        private List<WeChatGetbrandlistlogicRespBrands> brands;
        /**
         * 符合条件的申请单总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 翻页游标，返回空表示已到最后一页
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<WeChatGetbrandlistlogicRespBrands> getBrands() {
            return brands;
        }

        public void setBrands(List<WeChatGetbrandlistlogicRespBrands> brands) {
            this.brands = brands;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }

    class WeChatUpdatebrandlogicReqBrandRegisterDetails {
        /**
         * 商标注册人，R 标时必填
         */
        @JsonProperty("registrant")
        private String registrant;
        /**
         * 商标注册号，R 标时必填
         */
        @JsonProperty("register_no")
        private String registerNo;
        /**
         * 商标注册有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 商标注册有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 商标注册证的 file_id，R 标时必填，限制最多传 1 张，需要先
         * 调用 [API] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("register_certifications")
        private List<String> registerCertifications;
        /**
         * 变更 / 续展证明的 file_id，限制最多传 5 张，需要先调用 [AP
         * I] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("renew_certifications")
        private List<String> renewCertifications;

        public String getRegistrant() {
            return registrant;
        }

        public void setRegistrant(String registrant) {
            this.registrant = registrant;
        }

        public String getRegisterNo() {
            return registerNo;
        }

        public void setRegisterNo(String registerNo) {
            this.registerNo = registerNo;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getRegisterCertifications() {
            return registerCertifications;
        }

        public void setRegisterCertifications(List<String> registerCertifications) {
            this.registerCertifications = registerCertifications;
        }

        public List<String> getRenewCertifications() {
            return renewCertifications;
        }

        public void setRenewCertifications(List<String> renewCertifications) {
            this.renewCertifications = renewCertifications;
        }
    }

    class WeChatUpdatebrandlogicReqBrandApplicationDetails {
        /**
         * 商标申请受理时间，TM 标时必填
         */
        @JsonProperty("acceptance_time")
        private Integer acceptanceTime;
        /**
         * 商标注册申请受理书 file_id，TM 标时必填，限制最多传 1 张，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("acceptance_certification")
        private List<String> acceptanceCertification;
        /**
         * 商标申请号，TM 标时必填
         */
        @JsonProperty("acceptance_no")
        private String acceptanceNo;

        public Integer getAcceptanceTime() {
            return acceptanceTime;
        }

        public void setAcceptanceTime(Integer acceptanceTime) {
            this.acceptanceTime = acceptanceTime;
        }

        public List<String> getAcceptanceCertification() {
            return acceptanceCertification;
        }

        public void setAcceptanceCertification(List<String> acceptanceCertification) {
            this.acceptanceCertification = acceptanceCertification;
        }

        public String getAcceptanceNo() {
            return acceptanceNo;
        }

        public void setAcceptanceNo(String acceptanceNo) {
            this.acceptanceNo = acceptanceNo;
        }
    }

    class WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv1 {
        /**
         * （分级结构）品牌销售授权书的 file_id，多于一级授权时必填，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv2 {
        /**
         * （分级结构）品牌销售授权书的 file_id，多于二级授权时必填，
         * 需要先调用 [API] 上传资质图片 / qualificationupload 接口上
         * 传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv3 {
        /**
         * （分级结构）品牌销售授权书的 file_id，三级授权时必填，需要
         * 先调用 [API] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatUpdatebrandlogicReqBrandGrantDetailsContactInfoList {
        /**
         * 联系方式类型，如联系电话
         * 非必填
         */
        @JsonProperty("key")
        private String key;
        /**
         * 联系方式内容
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

    class WeChatUpdatebrandlogicReqBrandGrantDetails {
        /**
         * （旧结构）品牌销售授权书的 file_id，授权品牌必填，限制最多
         * 传 9 张，需要先调用 [API] 上传资质图片 / qualificationuplo
         * ad 接口上传
         * 非必填
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * 授权级数，授权品牌必填，取值 1-3
         * 非必填
         */
        @JsonProperty("grant_level")
        private Integer grantLevel;
        /**
         * （旧结构）授权有效期开始时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （旧结构）授权有效期结束时间，长期有效可不填
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （旧结构）是否长期有效
         * 非必填
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 品牌权利人证件照的 file_id，限制最多传 2 张，需要先调用 [A
         * PI] 上传资质图片 / qualificationupload 接口上传
         * 非必填
         */
        @JsonProperty("brand_owner_id_photos")
        private List<String> brandOwnerIdPhotos;
        /**
         * 是否使用分级授权书结构，大于 0 即使用。如果使用分级结构，
         * 也会兼容填充到旧结构
         * 非必填
         */
        @JsonProperty("use_split_grant_info")
        private Integer useSplitGrantInfo;
        /**
         * 一级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv1")
        private WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv1 grantInfoLv1;
        /**
         * 二级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv2")
        private WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv2 grantInfoLv2;
        /**
         * 三级结构
         * 非必填
         */
        @JsonProperty("grant_info_lv3")
        private WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv3 grantInfoLv3;
        /**
         * 联系方式
         * 非必填
         */
        @JsonProperty("contact_info_list")
        private List<WeChatUpdatebrandlogicReqBrandGrantDetailsContactInfoList> contactInfoList;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
        }

        public Integer getGrantLevel() {
            return grantLevel;
        }

        public void setGrantLevel(Integer grantLevel) {
            this.grantLevel = grantLevel;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getBrandOwnerIdPhotos() {
            return brandOwnerIdPhotos;
        }

        public void setBrandOwnerIdPhotos(List<String> brandOwnerIdPhotos) {
            this.brandOwnerIdPhotos = brandOwnerIdPhotos;
        }

        public Integer getUseSplitGrantInfo() {
            return useSplitGrantInfo;
        }

        public void setUseSplitGrantInfo(Integer useSplitGrantInfo) {
            this.useSplitGrantInfo = useSplitGrantInfo;
        }

        public WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv1 getGrantInfoLv1() {
            return grantInfoLv1;
        }

        public void setGrantInfoLv1(WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv1 grantInfoLv1) {
            this.grantInfoLv1 = grantInfoLv1;
        }

        public WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv2 getGrantInfoLv2() {
            return grantInfoLv2;
        }

        public void setGrantInfoLv2(WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv2 grantInfoLv2) {
            this.grantInfoLv2 = grantInfoLv2;
        }

        public WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv3 getGrantInfoLv3() {
            return grantInfoLv3;
        }

        public void setGrantInfoLv3(WeChatUpdatebrandlogicReqBrandGrantDetailsGrantInfoLv3 grantInfoLv3) {
            this.grantInfoLv3 = grantInfoLv3;
        }

        public List<WeChatUpdatebrandlogicReqBrandGrantDetailsContactInfoList> getContactInfoList() {
            return contactInfoList;
        }

        public void setContactInfoList(List<WeChatUpdatebrandlogicReqBrandGrantDetailsContactInfoList> contactInfoList) {
            this.contactInfoList = contactInfoList;
        }
    }

    class WeChatUpdatebrandlogicReqBrand {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌商标中文名，从品牌库获取
         * 非必填
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名，从品牌库获取
         * 非必填
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 商标分类号，取值范围 1-45
         */
        @JsonProperty("classification_no")
        private String classificationNo;
        /**
         * 商标类型。1=R 标，2=TM 标
         */
        @JsonProperty("trade_mark_symbol")
        private Integer tradeMarkSymbol;
        /**
         * 注册信息
         * 非必填
         */
        @JsonProperty("register_details")
        private WeChatUpdatebrandlogicReqBrandRegisterDetails registerDetails;
        /**
         * 申请信息
         * 非必填
         */
        @JsonProperty("application_details")
        private WeChatUpdatebrandlogicReqBrandApplicationDetails applicationDetails;
        /**
         * 商标授权类型。1=自有品牌，2=授权品牌
         * 非必填
         */
        @JsonProperty("grant_type")
        private Integer grantType;
        /**
         * 品牌信息
         * 非必填
         */
        @JsonProperty("grant_details")
        private WeChatUpdatebrandlogicReqBrandGrantDetails grantDetails;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public String getClassificationNo() {
            return classificationNo;
        }

        public void setClassificationNo(String classificationNo) {
            this.classificationNo = classificationNo;
        }

        public Integer getTradeMarkSymbol() {
            return tradeMarkSymbol;
        }

        public void setTradeMarkSymbol(Integer tradeMarkSymbol) {
            this.tradeMarkSymbol = tradeMarkSymbol;
        }

        public WeChatUpdatebrandlogicReqBrandRegisterDetails getRegisterDetails() {
            return registerDetails;
        }

        public void setRegisterDetails(WeChatUpdatebrandlogicReqBrandRegisterDetails registerDetails) {
            this.registerDetails = registerDetails;
        }

        public WeChatUpdatebrandlogicReqBrandApplicationDetails getApplicationDetails() {
            return applicationDetails;
        }

        public void setApplicationDetails(WeChatUpdatebrandlogicReqBrandApplicationDetails applicationDetails) {
            this.applicationDetails = applicationDetails;
        }

        public Integer getGrantType() {
            return grantType;
        }

        public void setGrantType(Integer grantType) {
            this.grantType = grantType;
        }

        public WeChatUpdatebrandlogicReqBrandGrantDetails getGrantDetails() {
            return grantDetails;
        }

        public void setGrantDetails(WeChatUpdatebrandlogicReqBrandGrantDetails grantDetails) {
            this.grantDetails = grantDetails;
        }
    }

    class WeChatUpdatebrandlogicReq {
        /**
         * 品牌详情
         */
        @JsonProperty("brand")
        private WeChatUpdatebrandlogicReqBrand brand;

        public WeChatUpdatebrandlogicReqBrand getBrand() {
            return brand;
        }

        public void setBrand(WeChatUpdatebrandlogicReqBrand brand) {
            this.brand = brand;
        }
    }

    class WeChatUpdatebrandlogicResp extends WeChatBaseResp {
        /**
         * 审核单 ID，提交审核成功后返回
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

    class WeChatGetvalidbrandlistlogicReq {
        /**
         * 每页数量，默认 10，不超过 50
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页游标，由上次请求返回，传入时从上次返回的结果往后翻一页
         * ，不传则默认获取第一页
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

    class WeChatGetvalidbrandlistlogicRespBrandsRegisterDetails {
        /**
         * 商标注册人
         */
        @JsonProperty("registrant")
        private String registrant;
        /**
         * 商标注册号
         */
        @JsonProperty("register_no")
        private String registerNo;
        /**
         * 商标注册有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * 商标注册有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 商标注册证的 file_id
         */
        @JsonProperty("register_certifications")
        private List<String> registerCertifications;
        /**
         * 变更 / 续展证明的 file_id
         */
        @JsonProperty("renew_certifications")
        private List<String> renewCertifications;

        public String getRegistrant() {
            return registrant;
        }

        public void setRegistrant(String registrant) {
            this.registrant = registrant;
        }

        public String getRegisterNo() {
            return registerNo;
        }

        public void setRegisterNo(String registerNo) {
            this.registerNo = registerNo;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getRegisterCertifications() {
            return registerCertifications;
        }

        public void setRegisterCertifications(List<String> registerCertifications) {
            this.registerCertifications = registerCertifications;
        }

        public List<String> getRenewCertifications() {
            return renewCertifications;
        }

        public void setRenewCertifications(List<String> renewCertifications) {
            this.renewCertifications = renewCertifications;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsApplicationDetails {
        /**
         * 商标申请受理时间
         */
        @JsonProperty("acceptance_time")
        private Integer acceptanceTime;
        /**
         * 商标注册申请受理书 file_id
         */
        @JsonProperty("acceptance_certification")
        private List<String> acceptanceCertification;
        /**
         * 商标申请号
         */
        @JsonProperty("acceptance_no")
        private String acceptanceNo;

        public Integer getAcceptanceTime() {
            return acceptanceTime;
        }

        public void setAcceptanceTime(Integer acceptanceTime) {
            this.acceptanceTime = acceptanceTime;
        }

        public List<String> getAcceptanceCertification() {
            return acceptanceCertification;
        }

        public void setAcceptanceCertification(List<String> acceptanceCertification) {
            this.acceptanceCertification = acceptanceCertification;
        }

        public String getAcceptanceNo() {
            return acceptanceNo;
        }

        public void setAcceptanceNo(String acceptanceNo) {
            this.acceptanceNo = acceptanceNo;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 {
        /**
         * （分级结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * （分级结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （分级结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （分级结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsContactInfoList {
        /**
         * 联系方式类型，如联系电话
         */
        @JsonProperty("key")
        private String key;
        /**
         * 联系方式内容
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

    class WeChatGetvalidbrandlistlogicRespBrandsGrantDetails {
        /**
         * （旧结构）品牌销售授权书的 file_id
         */
        @JsonProperty("grant_certifications")
        private List<String> grantCertifications;
        /**
         * 授权级数，取值 1-3
         */
        @JsonProperty("grant_level")
        private Integer grantLevel;
        /**
         * （旧结构）授权有效期开始时间
         */
        @JsonProperty("start_time")
        private Integer startTime;
        /**
         * （旧结构）授权有效期结束时间
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * （旧结构）是否长期有效
         */
        @JsonProperty("is_permanent")
        private Boolean isPermanent;
        /**
         * 品牌权利人证件照的 file_id
         */
        @JsonProperty("brand_owner_id_photos")
        private List<String> brandOwnerIdPhotos;
        /**
         * 是否使用分级授权书结构，大于 0 即使用
         */
        @JsonProperty("use_split_grant_info")
        private Integer useSplitGrantInfo;
        /**
         * 一级结构
         */
        @JsonProperty("grant_info_lv1")
        private WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 grantInfoLv1;
        /**
         * 二级结构
         */
        @JsonProperty("grant_info_lv2")
        private WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 grantInfoLv2;
        /**
         * 三级结构
         */
        @JsonProperty("grant_info_lv3")
        private WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 grantInfoLv3;
        /**
         * 联系方式
         */
        @JsonProperty("contact_info_list")
        private List<WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsContactInfoList> contactInfoList;

        public List<String> getGrantCertifications() {
            return grantCertifications;
        }

        public void setGrantCertifications(List<String> grantCertifications) {
            this.grantCertifications = grantCertifications;
        }

        public Integer getGrantLevel() {
            return grantLevel;
        }

        public void setGrantLevel(Integer grantLevel) {
            this.grantLevel = grantLevel;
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

        public Boolean getIsPermanent() {
            return isPermanent;
        }

        public void setIsPermanent(Boolean isPermanent) {
            this.isPermanent = isPermanent;
        }

        public List<String> getBrandOwnerIdPhotos() {
            return brandOwnerIdPhotos;
        }

        public void setBrandOwnerIdPhotos(List<String> brandOwnerIdPhotos) {
            this.brandOwnerIdPhotos = brandOwnerIdPhotos;
        }

        public Integer getUseSplitGrantInfo() {
            return useSplitGrantInfo;
        }

        public void setUseSplitGrantInfo(Integer useSplitGrantInfo) {
            this.useSplitGrantInfo = useSplitGrantInfo;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 getGrantInfoLv1() {
            return grantInfoLv1;
        }

        public void setGrantInfoLv1(WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv1 grantInfoLv1) {
            this.grantInfoLv1 = grantInfoLv1;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 getGrantInfoLv2() {
            return grantInfoLv2;
        }

        public void setGrantInfoLv2(WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv2 grantInfoLv2) {
            this.grantInfoLv2 = grantInfoLv2;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 getGrantInfoLv3() {
            return grantInfoLv3;
        }

        public void setGrantInfoLv3(WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsGrantInfoLv3 grantInfoLv3) {
            this.grantInfoLv3 = grantInfoLv3;
        }

        public List<WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsContactInfoList> getContactInfoList() {
            return contactInfoList;
        }

        public void setContactInfoList(List<WeChatGetvalidbrandlistlogicRespBrandsGrantDetailsContactInfoList> contactInfoList) {
            this.contactInfoList = contactInfoList;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrandsAuditResult {
        /**
         * 审核单 ID
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 审核不通过原因
         */
        @JsonProperty("reject_reason")
        private String rejectReason;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public String getRejectReason() {
            return rejectReason;
        }

        public void setRejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
        }
    }

    class WeChatGetvalidbrandlistlogicRespBrands {
        /**
         * 品牌库中的品牌编号
         */
        @JsonProperty("brand_id")
        private Integer brandId;
        /**
         * 品牌商标中文名
         */
        @JsonProperty("ch_name")
        private String chName;
        /**
         * 品牌商标英文名
         */
        @JsonProperty("en_name")
        private String enName;
        /**
         * 商标分类号，取值范围 1-45
         */
        @JsonProperty("classification_no")
        private String classificationNo;
        /**
         * 商标类型。1=R 标，2=TM 标
         */
        @JsonProperty("trade_mark_symbol")
        private Integer tradeMarkSymbol;
        /**
         * 注册信息
         */
        @JsonProperty("register_details")
        private WeChatGetvalidbrandlistlogicRespBrandsRegisterDetails registerDetails;
        /**
         * 申请信息
         */
        @JsonProperty("application_details")
        private WeChatGetvalidbrandlistlogicRespBrandsApplicationDetails applicationDetails;
        /**
         * 商标授权类型。1=自有品牌，2=授权品牌
         */
        @JsonProperty("grant_type")
        private Integer grantType;
        /**
         * 品牌信息
         */
        @JsonProperty("grant_details")
        private WeChatGetvalidbrandlistlogicRespBrandsGrantDetails grantDetails;
        /**
         * 品牌资质状态。3=生效中，5=即将过期
         */
        @JsonProperty("status")
        private Integer status;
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
         * 审核结果
         */
        @JsonProperty("audit_result")
        private WeChatGetvalidbrandlistlogicRespBrandsAuditResult auditResult;

        public Integer getBrandId() {
            return brandId;
        }

        public void setBrandId(Integer brandId) {
            this.brandId = brandId;
        }

        public String getChName() {
            return chName;
        }

        public void setChName(String chName) {
            this.chName = chName;
        }

        public String getEnName() {
            return enName;
        }

        public void setEnName(String enName) {
            this.enName = enName;
        }

        public String getClassificationNo() {
            return classificationNo;
        }

        public void setClassificationNo(String classificationNo) {
            this.classificationNo = classificationNo;
        }

        public Integer getTradeMarkSymbol() {
            return tradeMarkSymbol;
        }

        public void setTradeMarkSymbol(Integer tradeMarkSymbol) {
            this.tradeMarkSymbol = tradeMarkSymbol;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsRegisterDetails getRegisterDetails() {
            return registerDetails;
        }

        public void setRegisterDetails(WeChatGetvalidbrandlistlogicRespBrandsRegisterDetails registerDetails) {
            this.registerDetails = registerDetails;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsApplicationDetails getApplicationDetails() {
            return applicationDetails;
        }

        public void setApplicationDetails(WeChatGetvalidbrandlistlogicRespBrandsApplicationDetails applicationDetails) {
            this.applicationDetails = applicationDetails;
        }

        public Integer getGrantType() {
            return grantType;
        }

        public void setGrantType(Integer grantType) {
            this.grantType = grantType;
        }

        public WeChatGetvalidbrandlistlogicRespBrandsGrantDetails getGrantDetails() {
            return grantDetails;
        }

        public void setGrantDetails(WeChatGetvalidbrandlistlogicRespBrandsGrantDetails grantDetails) {
            this.grantDetails = grantDetails;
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

        public WeChatGetvalidbrandlistlogicRespBrandsAuditResult getAuditResult() {
            return auditResult;
        }

        public void setAuditResult(WeChatGetvalidbrandlistlogicRespBrandsAuditResult auditResult) {
            this.auditResult = auditResult;
        }
    }

    class WeChatGetvalidbrandlistlogicResp extends WeChatBaseResp {
        /**
         * 生效中的品牌资质列表
         */
        @JsonProperty("brands")
        private List<WeChatGetvalidbrandlistlogicRespBrands> brands;
        /**
         * 符合条件的品牌资质总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 翻页游标，返回空表示已到最后一页
         */
        @JsonProperty("next_key")
        private String nextKey;

        public List<WeChatGetvalidbrandlistlogicRespBrands> getBrands() {
            return brands;
        }

        public void setBrands(List<WeChatGetvalidbrandlistlogicRespBrands> brands) {
            this.brands = brands;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }
    }
}
