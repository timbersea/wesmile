package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 公众号服务平台 - 门店小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatStoreService {

    /**
     * 拉取门店小程序类目
     * 接口英文名：getwxastorecatelist
     * 本接口用于获取门店小程序的一级和二级类目信息。返回数据包含类目层级关系及资质要求
     */
    @GET("wxa/get_merchant_category")
    WeChatGetwxastorecatelistResp getwxastorecatelist();

    /**
     * 创建门店小程序
     * 接口英文名：applywxastore
     * 本接口用于创建门店小程序主体信息。 需公众号管理员确认后才会进入审核流程
     */
    @POST("wxa/apply_merchant")
    WeChatApplywxastoreResp applywxastore(
            @Body WeChatApplywxastoreReq req);

    /**
     * 获取门店小程序审核结果
     * 接口英文名：getwxastoreauditinfo
     * 本接口用于获取门店小程序审核结果
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/get_merchant_audit_info")
    WeChatGetwxastoreauditinfoResp getwxastoreauditinfo(
            @Query("audit_id") Integer auditId);

    /**
     * 修改门店小程序信息
     * 接口英文名：modifywxastore
     * 本接口用于修改门店小程序信息
     */
    @POST("wxa/modify_merchant")
    WeChatModifywxastoreResp modifywxastore(
            @Body WeChatModifywxastoreReq req);

    /**
     * 获取省市区信息
     * 接口英文名：getdistrictlist
     * 本接口用于获取省市区信息
     */
    @GET("wxa/get_district")
    WeChatGetdistrictlistResp getdistrictlist();

    /**
     * 搜索门店地图信息
     * 接口英文名：poilistsearch
     * 本接口用于搜索门店地图信息
     */
    @POST("wxa/search_map_poi")
    WeChatPoilistsearchResp poilistsearch(
            @Body WeChatPoilistsearchReq req);

    /**
     * 新增门店
     * 接口英文名：addentityshop
     * 本接口用于新增门店
     */
    @POST("wxa/add_store")
    WeChatAddentityshopResp addentityshop(
            @Body WeChatAddentityshopReq req);

    /**
     * 获取门店详情
     * 接口英文名：newgetpoi
     * 本接口用于获取门店详情
     */
    @POST("wxa/get_store_info")
    WeChatNewgetpoiResp newgetpoi(
            @Body WeChatNewgetpoiReq req);

    /**
     * 获取门店列表
     * 接口英文名：newgetpoilist
     * 本接口用于获取门店列表
     */
    @POST("wxa/get_store_list")
    WeChatNewgetpoilistResp newgetpoilist(
            @Body WeChatNewgetpoilistReq req);

    /**
     * 删除门店
     * 接口英文名：newdelpoi
     * 本接口用于删除门店
     */
    @POST("wxa/del_store")
    WeChatNewdelpoiResp newdelpoi(
            @Body WeChatNewdelpoiReq req);

    /**
     * 更新门店信息
     * 接口英文名：newupdatepoi
     * 本接口用于更新门店信息
     */
    @POST("wxa/update_store")
    WeChatNewupdatepoiResp newupdatepoi(
            @Body WeChatNewupdatepoiReq req);

    /**
     * 在地图中创建门店
     * 接口英文名：createnewpoid
     * 本接口用于在腾讯地图中创建门店
     */
    @POST("wxa/create_map_poi")
    WeChatCreatenewpoidResp createnewpoid(
            @Body WeChatCreatenewpoidReq req);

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

    class WeChatGetwxastorecatelistRespDataAllCategoryInfoCategories {
        /**
         * 类目id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类目的级别，一级或者二级类目
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 0或者1， 0表示不用特殊处理 1表示创建该类目的门店小程序时，
         * 需要添加相关证件
         */
        @JsonProperty("sensitive_type")
        private Integer sensitiveType;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Integer getSensitiveType() {
            return sensitiveType;
        }

        public void setSensitiveType(Integer sensitiveType) {
            this.sensitiveType = sensitiveType;
        }
    }

    class WeChatGetwxastorecatelistRespDataAllCategoryInfo {
        /**
         * 类目列表
         */
        @JsonProperty("categories")
        private List<WeChatGetwxastorecatelistRespDataAllCategoryInfoCategories> categories;

        public List<WeChatGetwxastorecatelistRespDataAllCategoryInfoCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatGetwxastorecatelistRespDataAllCategoryInfoCategories> categories) {
            this.categories = categories;
        }
    }

    class WeChatGetwxastorecatelistRespData {
        /**
         * 类目信息
         */
        @JsonProperty("all_category_info")
        private WeChatGetwxastorecatelistRespDataAllCategoryInfo allCategoryInfo;

        public WeChatGetwxastorecatelistRespDataAllCategoryInfo getAllCategoryInfo() {
            return allCategoryInfo;
        }

        public void setAllCategoryInfo(WeChatGetwxastorecatelistRespDataAllCategoryInfo allCategoryInfo) {
            this.allCategoryInfo = allCategoryInfo;
        }
    }

    class WeChatGetwxastorecatelistResp extends WeChatBaseResp {
        /**
         * 数据
         */
        @JsonProperty("data")
        private WeChatGetwxastorecatelistRespData data;

        public WeChatGetwxastorecatelistRespData getData() {
            return data;
        }

        public void setData(WeChatGetwxastorecatelistRespData data) {
            this.data = data;
        }
    }

    class WeChatApplywxastoreReq {
        /**
         * 一级类目id
         */
        @JsonProperty("first_catid")
        private Integer firstCatid;
        /**
         * 二级类目id
         */
        @JsonProperty("second_catid")
        private Integer secondCatid;
        /**
         * 头像临时素材mediaid( 支持jpg和png格式的图片)
         */
        @JsonProperty("headimg_mediaid")
        private String headimgMediaid;
        /**
         * 门店小程序的昵称 名称长度为4-30个字符（中文算两个字符）
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 门店小程序的介绍
         */
        @JsonProperty("intro")
        private String intro;
        /**
         * 类目相关证件，临时素材mediaid
         */
        @JsonProperty("qualification_list")
        private String qualificationList;
        /**
         * 营业执照或组织代码证，临时素材mediaid
         * 非必填
         */
        @JsonProperty("org_code")
        private String orgCode;
        /**
         * 补充材料，临时素材mediaid
         * 非必填
         */
        @JsonProperty("other_files")
        private String otherFiles;

        public Integer getFirstCatid() {
            return firstCatid;
        }

        public void setFirstCatid(Integer firstCatid) {
            this.firstCatid = firstCatid;
        }

        public Integer getSecondCatid() {
            return secondCatid;
        }

        public void setSecondCatid(Integer secondCatid) {
            this.secondCatid = secondCatid;
        }

        public String getHeadimgMediaid() {
            return headimgMediaid;
        }

        public void setHeadimgMediaid(String headimgMediaid) {
            this.headimgMediaid = headimgMediaid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }

        public String getQualificationList() {
            return qualificationList;
        }

        public void setQualificationList(String qualificationList) {
            this.qualificationList = qualificationList;
        }

        public String getOrgCode() {
            return orgCode;
        }

        public void setOrgCode(String orgCode) {
            this.orgCode = orgCode;
        }

        public String getOtherFiles() {
            return otherFiles;
        }

        public void setOtherFiles(String otherFiles) {
            this.otherFiles = otherFiles;
        }
    }

    class WeChatApplywxastoreResp extends WeChatBaseResp {
    }

    class WeChatGetwxastoreauditinfoRespData {
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;
        /**
         * 审核状态，0：未提交审核，1：审核成功，2：审核中，3：审核失
         * 败，4：管理员拒绝
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 审核状态为3或者4时，reason列出审核失败的原因
         */
        @JsonProperty("reason")
        private Integer reason;

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getReason() {
            return reason;
        }

        public void setReason(Integer reason) {
            this.reason = reason;
        }
    }

    class WeChatGetwxastoreauditinfoResp extends WeChatBaseResp {
        /**
         * 审核结果
         */
        @JsonProperty("data")
        private WeChatGetwxastoreauditinfoRespData data;

        public WeChatGetwxastoreauditinfoRespData getData() {
            return data;
        }

        public void setData(WeChatGetwxastoreauditinfoRespData data) {
            this.data = data;
        }
    }

    class WeChatModifywxastoreReq {
        /**
         * 门店头像的临时素材mediaid，不改可传空值
         */
        @JsonProperty("headimg_mediaid")
        private String headimgMediaid;
        /**
         * 门店小程序的介绍，不改可传空值
         */
        @JsonProperty("intro")
        private String intro;

        public String getHeadimgMediaid() {
            return headimgMediaid;
        }

        public void setHeadimgMediaid(String headimgMediaid) {
            this.headimgMediaid = headimgMediaid;
        }

        public String getIntro() {
            return intro;
        }

        public void setIntro(String intro) {
            this.intro = intro;
        }
    }

    class WeChatModifywxastoreResp extends WeChatBaseResp {
    }

    class WeChatGetdistrictlistRespResultLocation {
        /**
         * 纬度坐标
         */
        @JsonProperty("lat")
        private String lat;
        /**
         * 经度坐标
         */
        @JsonProperty("lng")
        private String lng;

        public String getLat() {
            return lat;
        }

        public void setLat(String lat) {
            this.lat = lat;
        }

        public String getLng() {
            return lng;
        }

        public void setLng(String lng) {
            this.lng = lng;
        }
    }

    class WeChatGetdistrictlistRespResult {
        /**
         * 区域id，也叫做 districtid
         */
        @JsonProperty("id")
        private String id;
        /**
         * 省市区简要名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 省市区完整名称
         */
        @JsonProperty("fullname")
        private String fullname;
        /**
         * 省市区拼音列表
         */
        @JsonProperty("pinyin")
        private List<String> pinyin;
        /**
         * 坐标
         */
        @JsonProperty("location")
        private WeChatGetdistrictlistRespResultLocation location;
        /**
         * 下属地区所有id，可通过此id获取下属地区
         */
        @JsonProperty("cidx")
        private String cidx;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getFullname() {
            return fullname;
        }

        public void setFullname(String fullname) {
            this.fullname = fullname;
        }

        public List<String> getPinyin() {
            return pinyin;
        }

        public void setPinyin(List<String> pinyin) {
            this.pinyin = pinyin;
        }

        public WeChatGetdistrictlistRespResultLocation getLocation() {
            return location;
        }

        public void setLocation(WeChatGetdistrictlistRespResultLocation location) {
            this.location = location;
        }

        public String getCidx() {
            return cidx;
        }

        public void setCidx(String cidx) {
            this.cidx = cidx;
        }
    }

    class WeChatGetdistrictlistResp extends WeChatBaseResp {
        /**
         * 状态码
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 状态描述
         */
        @JsonProperty("message")
        private String message;
        /**
         * 数据版本
         */
        @JsonProperty("data_version")
        private String dataVersion;
        /**
         * 数据内容，此数组是二维数组，分别代表省市区的信息
         */
        @JsonProperty("result")
        private List<WeChatGetdistrictlistRespResult> result;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getDataVersion() {
            return dataVersion;
        }

        public void setDataVersion(String dataVersion) {
            this.dataVersion = dataVersion;
        }

        public List<WeChatGetdistrictlistRespResult> getResult() {
            return result;
        }

        public void setResult(List<WeChatGetdistrictlistRespResult> result) {
            this.result = result;
        }
    }

    class WeChatPoilistsearchReq {
        /**
         * 对应 拉取省市区信息接口 中的id字段
         */
        @JsonProperty("districtid")
        private Integer districtid;
        /**
         * 搜索的关键词
         */
        @JsonProperty("keyword")
        private String keyword;

        public Integer getDistrictid() {
            return districtid;
        }

        public void setDistrictid(Integer districtid) {
            this.districtid = districtid;
        }

        public String getKeyword() {
            return keyword;
        }

        public void setKeyword(String keyword) {
            this.keyword = keyword;
        }
    }

    class WeChatPoilistsearchRespDataItem {
        /**
         * 门店名称
         */
        @JsonProperty("branch_name")
        private String branchName;
        /**
         * 地址描述
         */
        @JsonProperty("address")
        private String address;
        /**
         * 经度
         */
        @JsonProperty("longitude")
        private Integer longitude;
        /**
         * 纬度
         */
        @JsonProperty("latitude")
        private Integer latitude;
        /**
         * 电话号码
         */
        @JsonProperty("telephone")
        private String telephone;
        /**
         * 类目
         */
        @JsonProperty("category")
        private String category;
        /**
         * 地图点位id
         */
        @JsonProperty("sosomap_poi_uid")
        private String sosomapPoiUid;
        /**
         * 地图数据
         */
        @JsonProperty("data_supply")
        private Integer dataSupply;
        /**
         * 门店图片列表
         */
        @JsonProperty("pic_urls")
        private List<String> picUrls;
        /**
         * 门店相应卡券列表
         */
        @JsonProperty("card_id_list")
        private List<Integer> cardIdList;

        public String getBranchName() {
            return branchName;
        }

        public void setBranchName(String branchName) {
            this.branchName = branchName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public Integer getLongitude() {
            return longitude;
        }

        public void setLongitude(Integer longitude) {
            this.longitude = longitude;
        }

        public Integer getLatitude() {
            return latitude;
        }

        public void setLatitude(Integer latitude) {
            this.latitude = latitude;
        }

        public String getTelephone() {
            return telephone;
        }

        public void setTelephone(String telephone) {
            this.telephone = telephone;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getSosomapPoiUid() {
            return sosomapPoiUid;
        }

        public void setSosomapPoiUid(String sosomapPoiUid) {
            this.sosomapPoiUid = sosomapPoiUid;
        }

        public Integer getDataSupply() {
            return dataSupply;
        }

        public void setDataSupply(Integer dataSupply) {
            this.dataSupply = dataSupply;
        }

        public List<String> getPicUrls() {
            return picUrls;
        }

        public void setPicUrls(List<String> picUrls) {
            this.picUrls = picUrls;
        }

        public List<Integer> getCardIdList() {
            return cardIdList;
        }

        public void setCardIdList(List<Integer> cardIdList) {
            this.cardIdList = cardIdList;
        }
    }

    class WeChatPoilistsearchRespData {
        /**
         * 信息数组
         */
        @JsonProperty("item")
        private List<WeChatPoilistsearchRespDataItem> item;

        public List<WeChatPoilistsearchRespDataItem> getItem() {
            return item;
        }

        public void setItem(List<WeChatPoilistsearchRespDataItem> item) {
            this.item = item;
        }
    }

    class WeChatPoilistsearchResp extends WeChatBaseResp {
        /**
         * 地图信息
         */
        @JsonProperty("data")
        private WeChatPoilistsearchRespData data;

        public WeChatPoilistsearchRespData getData() {
            return data;
        }

        public void setData(WeChatPoilistsearchRespData data) {
            this.data = data;
        }
    }

    class WeChatAddentityshopReq {
        /**
         * 从腾讯地图换取的位置点id， 即search_map_poi接口返回的sosom
         * ap_poi_uid字段
         */
        @JsonProperty("map_poi_id")
        private String mapPoiId;
        /**
         * 门店图片，可传多张图片，字段是一个 json 字符串
         */
        @JsonProperty("pic_list")
        private String picList;
        /**
         * 联系电话
         */
        @JsonProperty("contract_phone")
        private String contractPhone;
        /**
         * 营业时间，格式11:11-12:12
         */
        @JsonProperty("hour")
        private String hour;
        /**
         * 经营资质证件号
         */
        @JsonProperty("credential")
        private String credential;
        /**
         * 主体名字，如果复用公众号主体，则company_name为空，如果不复
         * 用公众号主体，则company_name为具体的主体名字
         * 非必填
         */
        @JsonProperty("company_name")
        private String companyName;
        /**
         * 卡券id，如果不需要添加卡券，该参数可为空 目前仅开放支持会
         * 员卡、买单和刷卡支付券，不支持自定义code，需要先去公众平台
         * 卡券后台创建cardid
         */
        @JsonProperty("card_id")
        private String cardId;
        /**
         * 相关证明材料 临时素材mediaid 不复用公众号主体时，才需要填
         * 支持0~5个mediaid，例如mediaid1 或 mediaid2
         * 非必填
         */
        @JsonProperty("qualification_list")
        private List<String> qualificationList;
        /**
         * 如果是从门店管理迁移门店到门店小程序，则需要填该字段
         * 非必填
         */
        @JsonProperty("poi_id")
        private String poiId;

        public String getMapPoiId() {
            return mapPoiId;
        }

        public void setMapPoiId(String mapPoiId) {
            this.mapPoiId = mapPoiId;
        }

        public String getPicList() {
            return picList;
        }

        public void setPicList(String picList) {
            this.picList = picList;
        }

        public String getContractPhone() {
            return contractPhone;
        }

        public void setContractPhone(String contractPhone) {
            this.contractPhone = contractPhone;
        }

        public String getHour() {
            return hour;
        }

        public void setHour(String hour) {
            this.hour = hour;
        }

        public String getCredential() {
            return credential;
        }

        public void setCredential(String credential) {
            this.credential = credential;
        }

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }

        public List<String> getQualificationList() {
            return qualificationList;
        }

        public void setQualificationList(List<String> qualificationList) {
            this.qualificationList = qualificationList;
        }

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }
    }

    class WeChatAddentityshopRespData {
        /**
         * 审核id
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

    class WeChatAddentityshopResp extends WeChatBaseResp {
        /**
         * 新增信息
         */
        @JsonProperty("data")
        private WeChatAddentityshopRespData data;

        public WeChatAddentityshopRespData getData() {
            return data;
        }

        public void setData(WeChatAddentityshopRespData data) {
            this.data = data;
        }
    }

    class WeChatNewgetpoiReq {
        /**
         * 为门店小程序添加门店，审核成功后返回的门店id
         */
        @JsonProperty("poi_id")
        private String poiId;

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }
    }

    class WeChatNewgetpoiResp extends WeChatBaseResp {
    }

    class WeChatNewgetpoilistReq {
        /**
         * 获取门店列表的初始偏移位置，从0开始计数
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 获取门店个数
         */
        @JsonProperty("limit")
        private Integer limit;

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

    class WeChatNewgetpoilistRespBusinessListPhotoList {
        /**
         * 图片url
         */
        @JsonProperty("photo_url")
        private String photoUrl;

        public String getPhotoUrl() {
            return photoUrl;
        }

        public void setPhotoUrl(String photoUrl) {
            this.photoUrl = photoUrl;
        }
    }

    class WeChatNewgetpoilistRespBusinessList {
        /**
         * 门店id
         */
        @JsonProperty("poi_id")
        private String poiId;
        /**
         * 门店名称
         */
        @JsonProperty("business_name")
        private String businessName;
        /**
         * 经度
         */
        @JsonProperty("longitude")
        private String longitude;
        /**
         * 纬度
         */
        @JsonProperty("latitude")
        private String latitude;
        /**
         * 省份
         */
        @JsonProperty("province")
        private String province;
        /**
         * 城市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 区
         */
        @JsonProperty("district")
        private String district;
        /**
         * 详细地址
         */
        @JsonProperty("address")
        private String address;
        /**
         * 电话，可多个，使用英文分号间隔 010-6666666-111; 010-666666
         * 6; 010- 6666666-222
         */
        @JsonProperty("telephone")
        private String telephone;
        /**
         * 门店图片列表
         */
        @JsonProperty("photo_list")
        private List<WeChatNewgetpoilistRespBusinessListPhotoList> photoList;
        /**
         * 营业执照的名称
         */
        @JsonProperty("qualification_name")
        private String qualificationName;
        /**
         * 营业执照号
         */
        @JsonProperty("qualification_num")
        private String qualificationNum;
        /**
         * 门店开放时间
         */
        @JsonProperty("open_time")
        private String openTime;
        /**
         * 审核结果，1-审核通过，2-审核中，3-审核失败
         */
        @JsonProperty("status")
        private Integer status;

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }

        public String getBusinessName() {
            return businessName;
        }

        public void setBusinessName(String businessName) {
            this.businessName = businessName;
        }

        public String getLongitude() {
            return longitude;
        }

        public void setLongitude(String longitude) {
            this.longitude = longitude;
        }

        public String getLatitude() {
            return latitude;
        }

        public void setLatitude(String latitude) {
            this.latitude = latitude;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getDistrict() {
            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getTelephone() {
            return telephone;
        }

        public void setTelephone(String telephone) {
            this.telephone = telephone;
        }

        public List<WeChatNewgetpoilistRespBusinessListPhotoList> getPhotoList() {
            return photoList;
        }

        public void setPhotoList(List<WeChatNewgetpoilistRespBusinessListPhotoList> photoList) {
            this.photoList = photoList;
        }

        public String getQualificationName() {
            return qualificationName;
        }

        public void setQualificationName(String qualificationName) {
            this.qualificationName = qualificationName;
        }

        public String getQualificationNum() {
            return qualificationNum;
        }

        public void setQualificationNum(String qualificationNum) {
            this.qualificationNum = qualificationNum;
        }

        public String getOpenTime() {
            return openTime;
        }

        public void setOpenTime(String openTime) {
            this.openTime = openTime;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatNewgetpoilistResp extends WeChatBaseResp {
        /**
         * 门店列表
         */
        @JsonProperty("business_list")
        private List<WeChatNewgetpoilistRespBusinessList> businessList;
        /**
         * 门店总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatNewgetpoilistRespBusinessList> getBusinessList() {
            return businessList;
        }

        public void setBusinessList(List<WeChatNewgetpoilistRespBusinessList> businessList) {
            this.businessList = businessList;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatNewdelpoiReq {
        /**
         * 为门店小程序添加门店，审核成功后返回的门店id
         */
        @JsonProperty("poi_id")
        private String poiId;

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }
    }

    class WeChatNewdelpoiResp extends WeChatBaseResp {
    }

    class WeChatNewupdatepoiReq {
        /**
         * 为门店小程序添加门店，审核成功后返回的门店id
         */
        @JsonProperty("poi_id")
        private String poiId;
        /**
         * 门店图片，可传多张图片，字段是一个 json 字符串
         */
        @JsonProperty("pic_list")
        private String picList;
        /**
         * 联系电话
         */
        @JsonProperty("contract_phone")
        private String contractPhone;
        /**
         * 营业时间，格式11:11-12:12
         */
        @JsonProperty("hour")
        private String hour;
        /**
         * 卡券id，如果不需要添加卡券，该参数可为空 目前仅开放支持会
         * 员卡、买单和刷卡支付券，不支持自定义code，需要先去公众平台
         * 卡券后台创建cardid
         */
        @JsonProperty("card_id")
        private String cardId;

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }

        public String getPicList() {
            return picList;
        }

        public void setPicList(String picList) {
            this.picList = picList;
        }

        public String getContractPhone() {
            return contractPhone;
        }

        public void setContractPhone(String contractPhone) {
            this.contractPhone = contractPhone;
        }

        public String getHour() {
            return hour;
        }

        public void setHour(String hour) {
            this.hour = hour;
        }

        public String getCardId() {
            return cardId;
        }

        public void setCardId(String cardId) {
            this.cardId = cardId;
        }
    }

    class WeChatNewupdatepoiRespData {
        /**
         * 是否需要审核(1表示需要，0表示不需要)
         */
        @JsonProperty("has_audit_id")
        private Integer hasAuditId;
        /**
         * 审核单id
         */
        @JsonProperty("audit_id")
        private Integer auditId;

        public Integer getHasAuditId() {
            return hasAuditId;
        }

        public void setHasAuditId(Integer hasAuditId) {
            this.hasAuditId = hasAuditId;
        }

        public Integer getAuditId() {
            return auditId;
        }

        public void setAuditId(Integer auditId) {
            this.auditId = auditId;
        }
    }

    class WeChatNewupdatepoiResp extends WeChatBaseResp {
        /**
         * 更新信息
         */
        @JsonProperty("data")
        private WeChatNewupdatepoiRespData data;

        public WeChatNewupdatepoiRespData getData() {
            return data;
        }

        public void setData(WeChatNewupdatepoiRespData data) {
            this.data = data;
        }
    }

    class WeChatCreatenewpoidReq {
        /**
         * 名字
         */
        @JsonProperty("name")
        private String name;
        /**
         * 经度
         */
        @JsonProperty("longitude")
        private String longitude;
        /**
         * 纬度
         */
        @JsonProperty("latitude")
        private String latitude;
        /**
         * 省份
         */
        @JsonProperty("province")
        private String province;
        /**
         * 城市
         */
        @JsonProperty("city")
        private String city;
        /**
         * 区
         */
        @JsonProperty("district")
        private String district;
        /**
         * 详细地址
         */
        @JsonProperty("address")
        private String address;
        /**
         * 类目，比如美食:中餐厅
         */
        @JsonProperty("category")
        private String category;
        /**
         * 电话，可多个，使用英文分号间隔 010-6666666-111; 010-666666
         * 6; 010- 6666666-222
         */
        @JsonProperty("telephone")
        private String telephone;
        /**
         * 门店图片url
         */
        @JsonProperty("photo")
        private String photo;
        /**
         * 营业执照url
         */
        @JsonProperty("license")
        private String license;
        /**
         * 介绍
         */
        @JsonProperty("introduct")
        private String introduct;
        /**
         * 腾讯地图拉取省市区信息接口返回的id
         */
        @JsonProperty("districtid")
        private String districtid;
        /**
         * 如果是迁移门店， 必须填 poi_id字段
         */
        @JsonProperty("poi_id")
        private String poiId;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getLongitude() {
            return longitude;
        }

        public void setLongitude(String longitude) {
            this.longitude = longitude;
        }

        public String getLatitude() {
            return latitude;
        }

        public void setLatitude(String latitude) {
            this.latitude = latitude;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getDistrict() {
            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getTelephone() {
            return telephone;
        }

        public void setTelephone(String telephone) {
            this.telephone = telephone;
        }

        public String getPhoto() {
            return photo;
        }

        public void setPhoto(String photo) {
            this.photo = photo;
        }

        public String getLicense() {
            return license;
        }

        public void setLicense(String license) {
            this.license = license;
        }

        public String getIntroduct() {
            return introduct;
        }

        public void setIntroduct(String introduct) {
            this.introduct = introduct;
        }

        public String getDistrictid() {
            return districtid;
        }

        public void setDistrictid(String districtid) {
            this.districtid = districtid;
        }

        public String getPoiId() {
            return poiId;
        }

        public void setPoiId(String poiId) {
            this.poiId = poiId;
        }
    }

    class WeChatCreatenewpoidRespData {
        /**
         * 审核单id
         */
        @JsonProperty("base_id")
        private Integer baseId;
        /**
         * -
         */
        @JsonProperty("rich_id")
        private Integer richId;

        public Integer getBaseId() {
            return baseId;
        }

        public void setBaseId(Integer baseId) {
            this.baseId = baseId;
        }

        public Integer getRichId() {
            return richId;
        }

        public void setRichId(Integer richId) {
            this.richId = richId;
        }
    }

    class WeChatCreatenewpoidResp extends WeChatBaseResp {
        /**
         * 数据
         */
        @JsonProperty("data")
        private WeChatCreatenewpoidRespData data;

        public WeChatCreatenewpoidRespData getData() {
            return data;
        }

        public void setData(WeChatCreatenewpoidRespData data) {
            this.data = data;
        }
    }
}
