package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 商品操作接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopAllianceGoodsService {

    /**
     * 批量新增联盟商品
     * 接口英文名：batchadditem
     * 可通过该接口批量新增联盟商品
     */
    @POST("channels/ec/league/item/batchadd")
    WeChatBatchadditemResp batchadditem(
            @Body WeChatBatchadditemReq req);

    /**
     * 获取联盟推广计划详情
     * 接口英文名：getitem
     * 可通过该接口获取联盟推广计划详情
     */
    @POST("channels/ec/league/item/get")
    WeChatGetitemResp getitem(
            @Body WeChatGetitemReq req);

    /**
     * 批量新增联盟机构推广
     * 接口英文名：batchaddheadsupplieritem
     * 可通过该接口批量新增联盟机构推广
     */
    @POST("channels/ec/league/item/headsupplier/batchadd")
    WeChatBatchaddheadsupplieritemResp batchaddheadsupplieritem(
            @Body WeChatBatchaddheadsupplieritemReq req);

    /**
     * 获取联盟商品列表
     * 接口英文名：getitemlist
     * 可通过该接口获取联盟商品列表
     */
    @POST("channels/ec/league/item/list/get")
    WeChatGetitemlistResp getitemlist(
            @Body WeChatGetitemlistReq req);

    /**
     * 更新联盟推广计划信息
     * 接口英文名：upditem
     * 可通过该接口更新联盟推广计划信息
     */
    @POST("channels/ec/league/item/upd")
    WeChatUpditemResp upditem(
            @Body WeChatUpditemReq req);

    /**
     * 获取商品推广计划列表
     * 接口英文名：listspupromotionplans
     * 获取商品推广计划列表数据
     */
    @POST("channels/ec/league/promotion/plan/list")
    WeChatListspupromotionplansResp listspupromotionplans(
            @Body WeChatListspupromotionplansReq req);

    /**
     * 获取商品推广带货者列表
     * 接口英文名：listspupromotiontalents
     * 获取商品推广带货者列表数据
     */
    @POST("channels/ec/league/promotion/talent/list")
    WeChatListspupromotiontalentsResp listspupromotiontalents(
            @Body WeChatListspupromotiontalentsReq req);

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

    class WeChatBatchadditemReqList {
        /**
         * 商品id，不可重复数量不超过20
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 推广佣金[0, 90]%，操作为编辑时必填
         */
        @JsonProperty("ratio")
        private Integer ratio;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }
    }

    class WeChatBatchadditemReq {
        /**
         * 获取商品推广类别
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 商品列表
         */
        @JsonProperty("list")
        private List<WeChatBatchadditemReqList> list;
        /**
         * 推广开始时间戳
         * 非必填
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 推广结束时间戳
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否永久推广
         * 非必填
         */
        @JsonProperty("is_forerver")
        private Boolean isForerver;
        /**
         * 带货者appid列表
         * 非必填
         */
        @JsonProperty("talent_appids")
        private List<String> talentAppids;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public List<WeChatBatchadditemReqList> getList() {
            return list;
        }

        public void setList(List<WeChatBatchadditemReqList> list) {
            this.list = list;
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

        public Boolean getIsForerver() {
            return isForerver;
        }

        public void setIsForerver(Boolean isForerver) {
            this.isForerver = isForerver;
        }

        public List<String> getTalentAppids() {
            return talentAppids;
        }

        public void setTalentAppids(List<String> talentAppids) {
            this.talentAppids = talentAppids;
        }
    }

    class WeChatBatchadditemRespResultInfoList {
        /**
         * 单个商品添加错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 单个商品错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 推广失败带货者列表
         */
        @JsonProperty("fail_talent_appids")
        private List<String> failTalentAppids;

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public List<String> getFailTalentAppids() {
            return failTalentAppids;
        }

        public void setFailTalentAppids(List<String> failTalentAppids) {
            this.failTalentAppids = failTalentAppids;
        }
    }

    class WeChatBatchadditemResp extends WeChatBaseResp {
        /**
         * 信息
         */
        @JsonProperty("result_info_list")
        private List<WeChatBatchadditemRespResultInfoList> resultInfoList;

        public List<WeChatBatchadditemRespResultInfoList> getResultInfoList() {
            return resultInfoList;
        }

        public void setResultInfoList(List<WeChatBatchadditemRespResultInfoList> resultInfoList) {
            this.resultInfoList = resultInfoList;
        }
    }

    class WeChatGetitemReq {
        /**
         * 获取商品推广类别
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 推广计划id
         * 非必填
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }
    }

    class WeChatGetitemRespItemExclusiveInfo {
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * -
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * -
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * -
         */
        @JsonProperty("is_forerver")
        private Boolean isForerver;
        /**
         * 推广带货者数量
         */
        @JsonProperty("talent_num")
        private Integer talentNum;

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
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

        public Boolean getIsForerver() {
            return isForerver;
        }

        public void setIsForerver(Boolean isForerver) {
            this.isForerver = isForerver;
        }

        public Integer getTalentNum() {
            return talentNum;
        }

        public void setTalentNum(Integer talentNum) {
            this.talentNum = talentNum;
        }
    }

    class WeChatGetitemRespItemExtInfo {
        /**
         * 是否被官方封禁
         */
        @JsonProperty("is_banned")
        private Boolean isBanned;

        public Boolean getIsBanned() {
            return isBanned;
        }

        public void setIsBanned(Boolean isBanned) {
            this.isBanned = isBanned;
        }
    }

    class WeChatGetitemRespItem {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品推广类别
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 商品推广状态
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 推广佣金[0, 90]%
         */
        @JsonProperty("ratio")
        private Integer ratio;
        /**
         * 推广信息
         */
        @JsonProperty("exclusive_info")
        private WeChatGetitemRespItemExclusiveInfo exclusiveInfo;
        /**
         * 扩展信息
         */
        @JsonProperty("ext_info")
        private WeChatGetitemRespItemExtInfo extInfo;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }

        public WeChatGetitemRespItemExclusiveInfo getExclusiveInfo() {
            return exclusiveInfo;
        }

        public void setExclusiveInfo(WeChatGetitemRespItemExclusiveInfo exclusiveInfo) {
            this.exclusiveInfo = exclusiveInfo;
        }

        public WeChatGetitemRespItemExtInfo getExtInfo() {
            return extInfo;
        }

        public void setExtInfo(WeChatGetitemRespItemExtInfo extInfo) {
            this.extInfo = extInfo;
        }
    }

    class WeChatGetitemResp extends WeChatBaseResp {
        /**
         * 推广计划信息
         */
        @JsonProperty("item")
        private WeChatGetitemRespItem item;

        public WeChatGetitemRespItem getItem() {
            return item;
        }

        public void setItem(WeChatGetitemRespItem item) {
            this.item = item;
        }
    }

    class WeChatBatchaddheadsupplieritemReqList {
        /**
         * 商品id，不可重复数量不超过20
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 推广佣金[0, 90]%
         */
        @JsonProperty("ratio")
        private Integer ratio;
        /**
         * 推广服务费[0, 90]%
         */
        @JsonProperty("service_ratio")
        private Integer serviceRatio;
        /**
         * 机构计划类型
         * 非必填
         */
        @JsonProperty("commission_type")
        private Integer commissionType;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }

        public Integer getServiceRatio() {
            return serviceRatio;
        }

        public void setServiceRatio(Integer serviceRatio) {
            this.serviceRatio = serviceRatio;
        }

        public Integer getCommissionType() {
            return commissionType;
        }

        public void setCommissionType(Integer commissionType) {
            this.commissionType = commissionType;
        }
    }

    class WeChatBatchaddheadsupplieritemReq {
        /**
         * 机构开放唯一凭证，即 账号ID，机构可在「微信小店·联盟带货
         * 机构管理平台 - 设置 - 开放信息」中获得。（需要已完成机构开
         * 通，且账号没有异常状态）
         */
        @JsonProperty("headsupplier_appid")
        private String headsupplierAppid;
        /**
         * 商品列表
         */
        @JsonProperty("list")
        private List<WeChatBatchaddheadsupplieritemReqList> list;
        /**
         * 推广开始时间戳
         * 非必填
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 推广结束时间戳
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否永久推广
         * 非必填
         */
        @JsonProperty("is_forerver")
        private Boolean isForerver;

        public String getHeadsupplierAppid() {
            return headsupplierAppid;
        }

        public void setHeadsupplierAppid(String headsupplierAppid) {
            this.headsupplierAppid = headsupplierAppid;
        }

        public List<WeChatBatchaddheadsupplieritemReqList> getList() {
            return list;
        }

        public void setList(List<WeChatBatchaddheadsupplieritemReqList> list) {
            this.list = list;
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

        public Boolean getIsForerver() {
            return isForerver;
        }

        public void setIsForerver(Boolean isForerver) {
            this.isForerver = isForerver;
        }
    }

    class WeChatBatchaddheadsupplieritemRespResultInfoList {
        /**
         * 单个商品添加错误码
         */
        @JsonProperty("errcode")
        private Integer errcode;
        /**
         * 单个商品错误信息
         */
        @JsonProperty("errmsg")
        private String errmsg;
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatBatchaddheadsupplieritemResp extends WeChatBaseResp {
        /**
         * 信息
         */
        @JsonProperty("result_info_list")
        private List<WeChatBatchaddheadsupplieritemRespResultInfoList> resultInfoList;

        public List<WeChatBatchaddheadsupplieritemRespResultInfoList> getResultInfoList() {
            return resultInfoList;
        }

        public void setResultInfoList(List<WeChatBatchaddheadsupplieritemRespResultInfoList> resultInfoList) {
            this.resultInfoList = resultInfoList;
        }
    }

    class WeChatGetitemlistReq {
        /**
         * 单页商品数（不超过100）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 页面下标，下标从1开始，默认为1
         * 非必填
         */
        @JsonProperty("page_index")
        private Integer pageIndex;
        /**
         * 商品id，获取特殊推广商品时有效
         * 非必填
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 是否需要返回满足筛选条件的商品总数（填last_buffer后该值无
         * 效）
         * 非必填
         */
        @JsonProperty("need_total_num")
        private Boolean needTotalNum;

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public Integer getPageIndex() {
            return pageIndex;
        }

        public void setPageIndex(Integer pageIndex) {
            this.pageIndex = pageIndex;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Boolean getNeedTotalNum() {
            return needTotalNum;
        }

        public void setNeedTotalNum(Boolean needTotalNum) {
            this.needTotalNum = needTotalNum;
        }
    }

    class WeChatGetitemlistRespItems {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 商品状态
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetitemlistResp extends WeChatBaseResp {
        /**
         * 商品信息
         */
        @JsonProperty("items")
        private List<WeChatGetitemlistRespItems> items;
        /**
         * 是否还有剩余商品
         */
        @JsonProperty("has_more")
        private Boolean hasMore;
        /**
         * 商品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatGetitemlistRespItems> getItems() {
            return items;
        }

        public void setItems(List<WeChatGetitemlistRespItems> items) {
            this.items = items;
        }

        public Boolean getHasMore() {
            return hasMore;
        }

        public void setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatUpditemReqExclusiveInfo {
        /**
         * 推广开始时间戳
         * 非必填
         */
        @JsonProperty("begin_time")
        private Integer beginTime;
        /**
         * 推广结束时间戳
         * 非必填
         */
        @JsonProperty("end_time")
        private Integer endTime;
        /**
         * 是否永久推广
         * 非必填
         */
        @JsonProperty("is_forerver")
        private Boolean isForerver;
        /**
         * 用于新增推广达人列表，不超过20个
         * 非必填
         */
        @JsonProperty("add_talent_appids")
        private List<String> addTalentAppids;
        /**
         * 删除推广达人列表，不超过20个
         * 非必填
         */
        @JsonProperty("del_talent_appids")
        private List<String> delTalentAppids;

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

        public Boolean getIsForerver() {
            return isForerver;
        }

        public void setIsForerver(Boolean isForerver) {
            this.isForerver = isForerver;
        }

        public List<String> getAddTalentAppids() {
            return addTalentAppids;
        }

        public void setAddTalentAppids(List<String> addTalentAppids) {
            this.addTalentAppids = addTalentAppids;
        }

        public List<String> getDelTalentAppids() {
            return delTalentAppids;
        }

        public void setDelTalentAppids(List<String> delTalentAppids) {
            this.delTalentAppids = delTalentAppids;
        }
    }

    class WeChatUpditemReq {
        /**
         * 获取商品推广类别
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * 商品id，可从获取联盟商品推广列表接口中获取
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 更新操作类别
         */
        @JsonProperty("operate_type")
        private Integer operateType;
        /**
         * 推广佣金[0, 90]%，操作为编辑时必填
         * 非必填
         */
        @JsonProperty("ratio")
        private Integer ratio;
        /**
         * 特殊推广信息
         * 非必填
         */
        @JsonProperty("exclusive_info")
        private WeChatUpditemReqExclusiveInfo exclusiveInfo;

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public Integer getOperateType() {
            return operateType;
        }

        public void setOperateType(Integer operateType) {
            this.operateType = operateType;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }

        public WeChatUpditemReqExclusiveInfo getExclusiveInfo() {
            return exclusiveInfo;
        }

        public void setExclusiveInfo(WeChatUpditemReqExclusiveInfo exclusiveInfo) {
            this.exclusiveInfo = exclusiveInfo;
        }
    }

    class WeChatUpditemResp extends WeChatBaseResp {
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 更新失败的达人appid列表
         */
        @JsonProperty("fail_talent_appids")
        private List<String> failTalentAppids;

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public List<String> getFailTalentAppids() {
            return failTalentAppids;
        }

        public void setFailTalentAppids(List<String> failTalentAppids) {
            this.failTalentAppids = failTalentAppids;
        }
    }

    class WeChatListspupromotionplansReq {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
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
         * 推广计划类型
         * 非必填
         */
        @JsonProperty("promotion_plan_type")
        private Integer promotionPlanType;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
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

        public Integer getPromotionPlanType() {
            return promotionPlanType;
        }

        public void setPromotionPlanType(Integer promotionPlanType) {
            this.promotionPlanType = promotionPlanType;
        }
    }

    class WeChatListspupromotionplansRespList {
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 推广计划类型
         */
        @JsonProperty("promotion_plan_type")
        private Integer promotionPlanType;

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public Integer getPromotionPlanType() {
            return promotionPlanType;
        }

        public void setPromotionPlanType(Integer promotionPlanType) {
            this.promotionPlanType = promotionPlanType;
        }
    }

    class WeChatListspupromotionplansResp extends WeChatBaseResp {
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
        private List<WeChatListspupromotionplansRespList> list;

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

        public List<WeChatListspupromotionplansRespList> getList() {
            return list;
        }

        public void setList(List<WeChatListspupromotionplansRespList> list) {
            this.list = list;
        }
    }

    class WeChatListspupromotiontalentsReq {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private Integer productId;
        /**
         * 页面下标，下标从1开始，默认为1
         */
        @JsonProperty("page_index")
        private Integer pageIndex;
        /**
         * 单页带货者数（不超过10）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 带货者appid
         * 非必填
         */
        @JsonProperty("talent_appid")
        private String talentAppid;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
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

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public String getTalentAppid() {
            return talentAppid;
        }

        public void setTalentAppid(String talentAppid) {
            this.talentAppid = talentAppid;
        }
    }

    class WeChatListspupromotiontalentsRespListBaseTalentInfo {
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

    class WeChatListspupromotiontalentsRespListCommissionInfo {
        /**
         * 推广计划id
         */
        @JsonProperty("promotion_plan_id")
        private Integer promotionPlanId;
        /**
         * 推广计划类型
         */
        @JsonProperty("promotion_plan_type")
        private Integer promotionPlanType;
        /**
         * 推广佣金率[0, 1000000]%，1000000 = 100%
         */
        @JsonProperty("ratio")
        private Integer ratio;

        public Integer getPromotionPlanId() {
            return promotionPlanId;
        }

        public void setPromotionPlanId(Integer promotionPlanId) {
            this.promotionPlanId = promotionPlanId;
        }

        public Integer getPromotionPlanType() {
            return promotionPlanType;
        }

        public void setPromotionPlanType(Integer promotionPlanType) {
            this.promotionPlanType = promotionPlanType;
        }

        public Integer getRatio() {
            return ratio;
        }

        public void setRatio(Integer ratio) {
            this.ratio = ratio;
        }
    }

    class WeChatListspupromotiontalentsRespList {
        /**
         * 带货者基础信息
         */
        @JsonProperty("base_talent_info")
        private WeChatListspupromotiontalentsRespListBaseTalentInfo baseTalentInfo;
        /**
         * 带货者佣金信息
         */
        @JsonProperty("commission_info")
        private WeChatListspupromotiontalentsRespListCommissionInfo commissionInfo;
        /**
         * 带货者推广状态
         */
        @JsonProperty("talent_relation_status")
        private Integer talentRelationStatus;

        public WeChatListspupromotiontalentsRespListBaseTalentInfo getBaseTalentInfo() {
            return baseTalentInfo;
        }

        public void setBaseTalentInfo(WeChatListspupromotiontalentsRespListBaseTalentInfo baseTalentInfo) {
            this.baseTalentInfo = baseTalentInfo;
        }

        public WeChatListspupromotiontalentsRespListCommissionInfo getCommissionInfo() {
            return commissionInfo;
        }

        public void setCommissionInfo(WeChatListspupromotiontalentsRespListCommissionInfo commissionInfo) {
            this.commissionInfo = commissionInfo;
        }

        public Integer getTalentRelationStatus() {
            return talentRelationStatus;
        }

        public void setTalentRelationStatus(Integer talentRelationStatus) {
            this.talentRelationStatus = talentRelationStatus;
        }
    }

    class WeChatListspupromotiontalentsResp extends WeChatBaseResp {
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
        private List<WeChatListspupromotiontalentsRespList> list;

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

        public List<WeChatListspupromotiontalentsRespList> getList() {
            return list;
        }

        public void setList(List<WeChatListspupromotiontalentsRespList> list) {
            this.list = list;
        }
    }
}
