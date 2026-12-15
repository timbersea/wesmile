package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 带货者操作接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopAlliancePromoterService {

    /**
     * 获取带货者详情信息
     * 接口英文名：getpromoter
     * 可通过该接口获取带货者详细信息
     */
    @POST("channels/ec/league/promoter/get")
    WeChatGetpromoterResp getpromoter(
            @Body WeChatGetpromoterReq req);

    /**
     * 获取带货者列表
     * 接口英文名：getpromoterlist
     * 可通过该接口获取商家带货者列表
     */
    @POST("channels/ec/league/promoter/list/get")
    WeChatGetpromoterlistResp getpromoterlist(
            @Body WeChatGetpromoterlistReq req);

    /**
     * 获取带货者商品数据列表
     * 接口英文名：gettalentproductdata
     * 获取合作管理列表中带货者商品数据列表
     */
    @POST("channels/ec/league/talent/getproductdatalist")
    WeChatGettalentproductdataResp gettalentproductdata(
            @Body WeChatGettalentproductdataReq req);

    /**
     * 编辑带货者
     * 接口英文名：updatetalent
     * 编辑带货者
     */
    @POST("channels/ec/league/talent/update")
    WeChatUpdatetalentResp updatetalent(
            @Body WeChatUpdatetalentReq req);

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

    class WeChatGetpromoterReq {
        /**
         * 带货者appid
         * 非必填
         */
        @JsonProperty("talent_appid")
        private String talentAppid;
        /**
         * 带货者搜索参数，支持带货者appid和 视频号finder_id
         * 非必填
         */
        @JsonProperty("talent_search_key")
        private String talentSearchKey;

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }

        public String getTalentSearchKey() {
            return talentSearchKey;
        }

        public void setTalentSearchKey(String talentSearchKey) {
            this.talentSearchKey = talentSearchKey;
        }
    }

    class WeChatGetpromoterRespTalentBaseTalentInfo {
        /**
         * 带货者昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 带货者头像
         */
        @JsonProperty("head_img")
        private String headImg;
        /**
         * 带货者appid
         */
        @JsonProperty("talent_appid")
        private String talentAppid;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadImg() {
            return headImg;
        }

        public void setHeadImg(String headImg) {
            this.headImg = headImg;
        }

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }
    }

    class WeChatGetpromoterRespTalentData {
        /**
         * 累计销售额
         */
        @JsonProperty("total_sale_gmv")
        private Integer totalSaleGmv;
        /**
         * 近30日销售额
         */
        @JsonProperty("sale_gmv_30d")
        private Integer saleGmv30d;
        /**
         * 累计订单数
         */
        @JsonProperty("total_order_num")
        private Integer totalOrderNum;
        /**
         * 近30日成交订单数
         */
        @JsonProperty("order_num_30d")
        private Integer orderNum30d;
        /**
         * 近30日成交商品数
         */
        @JsonProperty("sale_product_num_30d")
        private Integer saleProductNum30d;
        /**
         * 橱窗商品数
         */
        @JsonProperty("window_product_num")
        private Integer windowProductNum;

        public Integer getTotalSaleGmv() {
            return totalSaleGmv;
        }

        public void setTotalSaleGmv(Integer totalSaleGmv) {
            this.totalSaleGmv = totalSaleGmv;
        }

        public Integer getSaleGmv30d() {
            return saleGmv30d;
        }

        public void setSaleGmv30d(Integer saleGmv30d) {
            this.saleGmv30d = saleGmv30d;
        }

        public Integer getTotalOrderNum() {
            return totalOrderNum;
        }

        public void setTotalOrderNum(Integer totalOrderNum) {
            this.totalOrderNum = totalOrderNum;
        }

        public Integer getOrderNum30d() {
            return orderNum30d;
        }

        public void setOrderNum30d(Integer orderNum30d) {
            this.orderNum30d = orderNum30d;
        }

        public Integer getSaleProductNum30d() {
            return saleProductNum30d;
        }

        public void setSaleProductNum30d(Integer saleProductNum30d) {
            this.saleProductNum30d = saleProductNum30d;
        }

        public Integer getWindowProductNum() {
            return windowProductNum;
        }

        public void setWindowProductNum(Integer windowProductNum) {
            this.windowProductNum = windowProductNum;
        }
    }

    class WeChatGetpromoterRespTalentFeatureInfo {
        /**
         * 带货者等级
         */
        @JsonProperty("level")
        private Integer level;
        /**
         * 是否被拉黑
         */
        @JsonProperty("is_blacklisted")
        private Boolean isBlacklisted;

        public Integer getLevel() {
            return level;
        }

        public void setLevel(Integer level) {
            this.level = level;
        }

        public Boolean getIsBlacklisted() {
            return isBlacklisted;
        }

        public void setIsBlacklisted(Boolean isBlacklisted) {
            this.isBlacklisted = isBlacklisted;
        }
    }

    class WeChatGetpromoterRespTalent {
        /**
         * 带货者基础信息
         */
        @JsonProperty("base_talent_info")
        private WeChatGetpromoterRespTalentBaseTalentInfo baseTalentInfo;
        /**
         * 带货者数据信息
         */
        @JsonProperty("data")
        private WeChatGetpromoterRespTalentData data;
        /**
         * 带货者特征信息
         */
        @JsonProperty("feature_info")
        private WeChatGetpromoterRespTalentFeatureInfo featureInfo;

        public WeChatGetpromoterRespTalentBaseTalentInfo getBaseTalentInfo() {
            return baseTalentInfo;
        }

        public void setBaseTalentInfo(WeChatGetpromoterRespTalentBaseTalentInfo baseTalentInfo) {
            this.baseTalentInfo = baseTalentInfo;
        }

        public WeChatGetpromoterRespTalentData getData() {
            return data;
        }

        public void setData(WeChatGetpromoterRespTalentData data) {
            this.data = data;
        }

        public WeChatGetpromoterRespTalentFeatureInfo getFeatureInfo() {
            return featureInfo;
        }

        public void setFeatureInfo(WeChatGetpromoterRespTalentFeatureInfo featureInfo) {
            this.featureInfo = featureInfo;
        }
    }

    class WeChatGetpromoterResp extends WeChatBaseResp {
        /**
         * 带货者信息
         */
        @JsonProperty("talent")
        private WeChatGetpromoterRespTalent talent;

        public WeChatGetpromoterRespTalent getTalent() {
            return talent;
        }

        public void setTalent(WeChatGetpromoterRespTalent talent) {
            this.talent = talent;
        }
    }

    class WeChatGetpromoterlistReq {
        /**
         * 页面下标，下标从1开始，默认为1
         * 非必填
         */
        @JsonProperty("page_index")
        private Integer pageIndex;
        /**
         * 单页带货者数（不超过20）
         */
        @JsonProperty("page_size")
        private Integer pageSize;

        public Integer getPageIndex() {
            return pageIndex;
        }

        public void setPageIndex(Integer pageIndex) {
            this.pageIndex = pageIndex;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }
    }

    class WeChatGetpromoterlistRespList {
        /**
         * 带货者appid
         */
        @JsonProperty("talent_appid")
        private String talentAppid;
        /**
         * 带货者昵称
         */
        @JsonProperty("nickname")
        private String nickname;

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }
    }

    class WeChatGetpromoterlistResp extends WeChatBaseResp {
        /**
         * 带货者总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 后面是否还有（true: 还有内容; false: 已结束）
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;
        /**
         * 带货者列表信息
         */
        @JsonProperty("list")
        private List<WeChatGetpromoterlistRespList> list;

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }

        public List<WeChatGetpromoterlistRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetpromoterlistRespList> list) {
            this.list = list;
        }
    }

    class WeChatGettalentproductdataReq {
        /**
         * 获取的商品数据类型
         */
        @JsonProperty("get_data_type")
        private Integer getDataType;
        /**
         * 页面下标，下标从1开始，默认为1
         */
        @JsonProperty("page_index")
        private Integer pageIndex;
        /**
         * 单页带货者数（不超过20）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 带货者appid
         */
        @JsonProperty("talent_appid")
        private String talentAppid;

        public Integer getGetDataType() {
            return getDataType;
        }

        public void setGetDataType(Integer getDataType) {
            this.getDataType = getDataType;
        }

        public Integer getPageIndex() {
            return pageIndex;
        }

        public void setPageIndex(Integer pageIndex) {
            this.pageIndex = pageIndex;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }
    }

    class WeChatGettalentproductdataRespListProductData {
        /**
         * 销售额
         */
        @JsonProperty("total_sale_gmv")
        private Integer totalSaleGmv;
        /**
         * 30天销售额
         */
        @JsonProperty("sale_gmv_30d")
        private Integer saleGmv30d;
        /**
         * 成交订单数
         */
        @JsonProperty("total_order_num")
        private Integer totalOrderNum;
        /**
         * 30天成交订单数
         */
        @JsonProperty("order_num_30d")
        private Integer orderNum30d;

        public Integer getTotalSaleGmv() {
            return totalSaleGmv;
        }

        public void setTotalSaleGmv(Integer totalSaleGmv) {
            this.totalSaleGmv = totalSaleGmv;
        }

        public Integer getSaleGmv30d() {
            return saleGmv30d;
        }

        public void setSaleGmv30d(Integer saleGmv30d) {
            this.saleGmv30d = saleGmv30d;
        }

        public Integer getTotalOrderNum() {
            return totalOrderNum;
        }

        public void setTotalOrderNum(Integer totalOrderNum) {
            this.totalOrderNum = totalOrderNum;
        }

        public Integer getOrderNum30d() {
            return orderNum30d;
        }

        public void setOrderNum30d(Integer orderNum30d) {
            this.orderNum30d = orderNum30d;
        }
    }

    class WeChatGettalentproductdataRespListTalentCommissionInfo {
        /**
         * 佣金类型
         */
        @JsonProperty("commission_type")
        private Integer commissionType;
        /**
         * 佣金率[0, 1000000]，1000000 = 100%
         */
        @JsonProperty("ratio")
        private Integer ratio;

        public Integer getCommissionType() {
            return commissionType;
        }

        public void setCommissionType(Integer commissionType) {
            this.commissionType = commissionType;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }
    }

    class WeChatGettalentproductdataRespList {
        /**
         * 商品id
         */
        @JsonProperty("spu_id")
        private Integer spuId;
        /**
         * 商品数据
         */
        @JsonProperty("product_data")
        private WeChatGettalentproductdataRespListProductData productData;
        /**
         * 带货者佣金信息
         */
        @JsonProperty("talent_commission_info")
        private WeChatGettalentproductdataRespListTalentCommissionInfo talentCommissionInfo;

        public Integer getSpuId() {
            return spuId;
        }

        public void setSpuId(Integer spuId) {
            this.spuId = spuId;
        }

        public WeChatGettalentproductdataRespListProductData getProductData() {
            return productData;
        }

        public void setProductData(WeChatGettalentproductdataRespListProductData productData) {
            this.productData = productData;
        }

        public WeChatGettalentproductdataRespListTalentCommissionInfo getTalentCommissionInfo() {
            return talentCommissionInfo;
        }

        public void setTalentCommissionInfo(WeChatGettalentproductdataRespListTalentCommissionInfo talentCommissionInfo) {
            this.talentCommissionInfo = talentCommissionInfo;
        }
    }

    class WeChatGettalentproductdataResp extends WeChatBaseResp {
        /**
         * 商品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 后面是否还有（true: 还有内容; false: 已结束）
         */
        @JsonProperty("continue_flag")
        private Boolean continueFlag;
        /**
         * 商品信息列表
         */
        @JsonProperty("list")
        private List<WeChatGettalentproductdataRespList> list;

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public Boolean getContinueFlag() {
            return continueFlag;
        }

        public void setContinueFlag(Boolean continueFlag) {
            this.continueFlag = continueFlag;
        }

        public List<WeChatGettalentproductdataRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGettalentproductdataRespList> list) {
            this.list = list;
        }
    }

    class WeChatUpdatetalentReq {
        /**
         * 带货者appid
         */
        @JsonProperty("talent_appid")
        private String talentAppid;
        /**
         * 编辑操作类型
         */
        @JsonProperty("upd_talent_type")
        private Integer updTalentType;

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }

        public Integer getUpdTalentType() {
            return updTalentType;
        }

        public void setUpdTalentType(Integer updTalentType) {
            this.updTalentType = updTalentType;
        }
    }

    class WeChatUpdatetalentResp extends WeChatBaseResp {
    }
}
