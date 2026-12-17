package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 广告位管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAmsAdUnitService {

    /**
     * 创建广告单元
     * 接口英文名：AgencyCreateAdunit
     * 该 API 用于为小程序创建广告单元。 使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatAgencyCreateAdunitResp agencyCreateAdunit(
            @Body WeChatAgencyCreateAdunitReq req);

    /**
     * 更新广告单元
     * 接口英文名：AgencyUpdateAdunit
     * 该 API 用于为小程序更新广告单元。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatAgencyUpdateAdunitResp agencyUpdateAdunit(
            @Body WeChatAgencyUpdateAdunitReq req);

    /**
     * 获取原生模板广告模板类型
     * 接口英文名：AgencyGetTmplType
     * 该 API 用于查询原生模板广告模板类型。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatAgencyGetTmplTypeResp agencyGetTmplType(
            @Body WeChatAgencyGetTmplTypeReq req);

    /**
     * 获取原生模板广告自定义模板绑定情况
     * 接口英文名：GetAgencyTmplIdList
     * 该 API 用于查询服务商自定义创建的原生模板绑定的广告单元列表。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAgencyTmplIdListResp getAgencyTmplIdList(
            @Body WeChatGetAgencyTmplIdListReq req);

    /**
     * 设置封面广告位开关状态
     * 接口英文名：SetCoverAdposStatus
     * 该 API 用于设置小程序封面广告位开关状态。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatSetCoverAdposStatusResp setCoverAdposStatus(
            @Body WeChatSetCoverAdposStatusReq req);

    /**
     * 设置封面广告位场景值
     * 接口英文名：SetCoverAdposScene
     * 该 API 用于设置小程序封面广告位场景值。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatSetCoverAdposSceneResp setCoverAdposScene(
            @Body WeChatSetCoverAdposSceneReq req);

    /**
     * 获取封面广告位状态
     * 接口英文名：GetCoverAdposStatus
     * 该 API 用于查询小程序封面广告位状态。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetCoverAdposStatusResp getCoverAdposStatus();

    /**
     * 获取封面广告位场景设置
     * 接口英文名：GetCoverAdposScene
     * 该 API 用于查询小程序封面广告场景值。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetCoverAdposSceneResp getCoverAdposScene();

    /**
     * 获取广告位或指定广告单元的信息
     * 接口英文名：GetAdunitList
     * 该 API 用于查询广告位（除封面广告位）或指定广告单元的信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAdunitListResp getAdunitList(
            @Body WeChatGetAdunitListReq req);

    /**
     * 获取广告单元代码
     * 接口英文名：GetAdunitCode
     * 该 API 用于查询广告单元代码。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区交流专区 | 微信开放社区</a>发帖交流。
     */
    @POST("wxa/operationams")
    WeChatGetAdunitCodeResp getAdunitCode(
            @Body WeChatGetAdunitCodeReq req);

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

    class WeChatAgencyCreateAdunitReq {
        /**
         * 广告单元名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 广告单元类型
         */
        @JsonProperty("type")
        private String type;
        /**
         * 模板广告位必填tmpl_type或tmpl_id。方式一：tmpl_type 选择固
         * 定模板样式，当前可选值：6竖版上图下文，7竖版上文下图，12竖
         * 版上图下文叠加A，13竖版上图下文叠加B，2横幅上图下文，3横幅
         * 下图上文，4横板上图下文叠加A，11横板上图下文叠加B，9横幅左
         * 图右文，10横幅右图左文，20横幅单图，100001单格子无动画，10
         * 0003多格子无轮播
         * 非必填
         */
        @JsonProperty("tmpl_type")
        private Integer tmplType;
        /**
         * 模板广告位必填tmpl_type或tmpl_id。方式二：自定义创建模板，
         * 填入变现专区-原生模板管理自定义创建的模板ID。操作指引见：
         * 原生模板编辑能力指引
         * 非必填
         */
        @JsonProperty("tmpl_id")
        private Integer tmplId;
        /**
         * 激励视频广告位必填，解锁激励时长。目前可选值：15/30
         * 非必填
         */
        @JsonProperty("unlock_reward_duration")
        private Integer unlockRewardDuration;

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

        public Integer getTmplType() {
            return tmplType;
        }

        public void setTmplType(Integer tmplType) {
            this.tmplType = tmplType;
        }

        public Integer getTmplId() {
            return tmplId;
        }

        public void setTmplId(Integer tmplId) {
            this.tmplId = tmplId;
        }

        public Integer getUnlockRewardDuration() {
            return unlockRewardDuration;
        }

        public void setUnlockRewardDuration(Integer unlockRewardDuration) {
            this.unlockRewardDuration = unlockRewardDuration;
        }
    }

    class WeChatAgencyCreateAdunitResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }
    }

    class WeChatAgencyUpdateAdunitReq {
        /**
         * 广告单元名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;
        /**
         * 广告单元开关状态：AD_UNIT_STATUS_ON开通，AD_UNIT_STATUS_OF
         * F关闭
         */
        @JsonProperty("status")
        private String status;
        /**
         * 原生模板广告位必填tmpl_type或tmpl_id。方式一：tmpl_type 选
         * 择固定模板样式，当前可选值：6竖版上图下文，7竖版上文下图，
         * 12竖版上图下文叠加A，13竖版上图下文叠加B，2横幅上图下文，3
         * 横幅下图上文，4横板上图下文叠加A，11横板上图下文叠加B，9横
         * 幅左图右文，10横幅右图左文，20横幅单图，100001单格子无动画
         * ，100003多格子无轮播
         * 非必填
         */
        @JsonProperty("tmpl_type")
        private Integer tmplType;
        /**
         * 原生模板模板广告位必填tmpl_type或tmpl_id。方式二：自定义创
         * 建模板，填入【第三方平台->变现专区->原生模板广告位管理中】
         * 自定义创建的模板ID。操作指引见：服务商-原生模板编辑能力指
         * 引
         * 非必填
         */
        @JsonProperty("tmpl_id")
        private Integer tmplId;
        /**
         * 激励视频广告位必填，解锁激励时长。目前可选值：15/30
         * 非必填
         */
        @JsonProperty("unlock_reward_duration")
        private Integer unlockRewardDuration;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Integer getTmplType() {
            return tmplType;
        }

        public void setTmplType(Integer tmplType) {
            this.tmplType = tmplType;
        }

        public Integer getTmplId() {
            return tmplId;
        }

        public void setTmplId(Integer tmplId) {
            this.tmplId = tmplId;
        }

        public Integer getUnlockRewardDuration() {
            return unlockRewardDuration;
        }

        public void setUnlockRewardDuration(Integer unlockRewardDuration) {
            this.unlockRewardDuration = unlockRewardDuration;
        }
    }

    class WeChatAgencyUpdateAdunitResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatAgencyGetTmplTypeReq {
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }
    }

    class WeChatAgencyGetTmplTypeResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 模板类型：5全屏模板，6竖版上图下文，7竖版上文下图，12竖版
         * 上图下文叠加A，13竖版上图下文叠加B，2横幅上图下文，3横幅下
         * 图上文，4横板上图下文叠加A，11横板上图下文叠加B，9横幅左图
         * 右文，10横幅右图左文，20横幅单图，100001单格子无动画，1000
         * 02单格子有动画，100003多格子无轮播，100004多格子有轮播，10
         * 0005矩阵格子展示型，100006矩阵格子触发型，15看一看沉浸式，
         * 14小年糕自适应，23支付页面定制
         */
        @JsonProperty("tmpl_type")
        private String tmplType;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public String getTmplType() {
            return tmplType;
        }

        public void setTmplType(String tmplType) {
            this.tmplType = tmplType;
        }
    }

    class WeChatGetAgencyTmplIdListReq {
        /**
         * 返回第几页数据
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 当页返回数据条数
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 模板广告单元ID
         * 非必填
         */
        @JsonProperty("tmpl_id")
        private String tmplId;
        /**
         * 是否返回该模板广告单元ID绑定的商户广告单元信息
         * 非必填
         */
        @JsonProperty("is_return_tmpl_bind_list")
        private Integer isReturnTmplBindList;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getTmplId() {
            return tmplId;
        }

        public void setTmplId(String tmplId) {
            this.tmplId = tmplId;
        }

        public Integer getIsReturnTmplBindList() {
            return isReturnTmplBindList;
        }

        public void setIsReturnTmplBindList(Integer isReturnTmplBindList) {
            this.isReturnTmplBindList = isReturnTmplBindList;
        }
    }

    class WeChatGetAgencyTmplIdListRespAdUnitListTmplBindListAdUnitSize {
        /**
         * 广告单元开关状态 1：开启 2：关闭
         */
        @JsonProperty("ad_unit_status")
        private Integer adUnitStatus;
        /**
         * 广告展示时长最大值
         */
        @JsonProperty("video_duration_max")
        private Integer videoDurationMax;
        /**
         * 广告展示时长最小值
         */
        @JsonProperty("video_duration_min")
        private Integer videoDurationMin;

        public Integer getAdUnitStatus() {
            return adUnitStatus;
        }

        public void setAdUnitStatus(Integer adUnitStatus) {
            this.adUnitStatus = adUnitStatus;
        }

        public Integer getVideoDurationMax() {
            return videoDurationMax;
        }

        public void setVideoDurationMax(Integer videoDurationMax) {
            this.videoDurationMax = videoDurationMax;
        }

        public Integer getVideoDurationMin() {
            return videoDurationMin;
        }

        public void setVideoDurationMin(Integer videoDurationMin) {
            this.videoDurationMin = videoDurationMin;
        }
    }

    class WeChatGetAgencyTmplIdListRespAdUnitListTmplBindList {
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;
        /**
         * 广告单元名称
         */
        @JsonProperty("ad_unit_name")
        private String adUnitName;
        /**
         * 广告单元大小
         */
        @JsonProperty("ad_unit_size")
        private WeChatGetAgencyTmplIdListRespAdUnitListTmplBindListAdUnitSize adUnitSize;

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }

        public String getAdUnitName() {
            return adUnitName;
        }

        public void setAdUnitName(String adUnitName) {
            this.adUnitName = adUnitName;
        }

        public WeChatGetAgencyTmplIdListRespAdUnitListTmplBindListAdUnitSize getAdUnitSize() {
            return adUnitSize;
        }

        public void setAdUnitSize(WeChatGetAgencyTmplIdListRespAdUnitListTmplBindListAdUnitSize adUnitSize) {
            this.adUnitSize = adUnitSize;
        }
    }

    class WeChatGetAgencyTmplIdListRespAdUnitList {
        /**
         * 模板广告ID
         */
        @JsonProperty("tmpl_id")
        private String tmplId;
        /**
         * 模板广告单元名称
         */
        @JsonProperty("ad_unit_name")
        private String adUnitName;
        /**
         * 广告位类型名称
         */
        @JsonProperty("slot_id")
        private String slotId;
        /**
         * 该模板广告单元绑定的商户广告单元数量
         */
        @JsonProperty("tmpl_bind_total_num")
        private Integer tmplBindTotalNum;
        /**
         * tmpl_bind_list
         */
        @JsonProperty("tmpl_bind_list")
        private List<WeChatGetAgencyTmplIdListRespAdUnitListTmplBindList> tmplBindList;

        public String getTmplId() {
            return tmplId;
        }

        public void setTmplId(String tmplId) {
            this.tmplId = tmplId;
        }

        public String getAdUnitName() {
            return adUnitName;
        }

        public void setAdUnitName(String adUnitName) {
            this.adUnitName = adUnitName;
        }

        public String getSlotId() {
            return slotId;
        }

        public void setSlotId(String slotId) {
            this.slotId = slotId;
        }

        public Integer getTmplBindTotalNum() {
            return tmplBindTotalNum;
        }

        public void setTmplBindTotalNum(Integer tmplBindTotalNum) {
            this.tmplBindTotalNum = tmplBindTotalNum;
        }

        public List<WeChatGetAgencyTmplIdListRespAdUnitListTmplBindList> getTmplBindList() {
            return tmplBindList;
        }

        public void setTmplBindList(List<WeChatGetAgencyTmplIdListRespAdUnitListTmplBindList> tmplBindList) {
            this.tmplBindList = tmplBindList;
        }
    }

    class WeChatGetAgencyTmplIdListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 服务商的总模板广告单元数据量
         */
        @JsonProperty("total_num")
        private String totalNum;
        /**
         * ad_unit_list
         */
        @JsonProperty("ad_unit_list")
        private List<WeChatGetAgencyTmplIdListRespAdUnitList> adUnitList;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public String getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(String totalNum) {
            this.totalNum = totalNum;
        }

        public List<WeChatGetAgencyTmplIdListRespAdUnitList> getAdUnitList() {
            return adUnitList;
        }

        public void setAdUnitList(List<WeChatGetAgencyTmplIdListRespAdUnitList> adUnitList) {
            this.adUnitList = adUnitList;
        }
    }

    class WeChatSetCoverAdposStatusReq {
        /**
         * 开关状态：1开启，4关闭
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatSetCoverAdposStatusResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatSetCoverAdposSceneReq {
        /**
         * 封面广告场景值
         */
        @JsonProperty("cover_scene_list")
        private String coverSceneList;

        public String getCoverSceneList() {
            return coverSceneList;
        }

        public void setCoverSceneList(String coverSceneList) {
            this.coverSceneList = coverSceneList;
        }
    }

    class WeChatSetCoverAdposSceneResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatGetCoverAdposStatusResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 下次允许开启的封面广告位的时间
         */
        @JsonProperty("next_open_time")
        private Integer nextOpenTime;
        /**
         * 封面广告位开关状态
         */
        @JsonProperty("status")
        private Integer status;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public Integer getNextOpenTime() {
            return nextOpenTime;
        }

        public void setNextOpenTime(Integer nextOpenTime) {
            this.nextOpenTime = nextOpenTime;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatGetCoverAdposSceneResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 封面广告场景值
         */
        @JsonProperty("scene_list")
        private String sceneList;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public String getSceneList() {
            return sceneList;
        }

        public void setSceneList(String sceneList) {
            this.sceneList = sceneList;
        }
    }

    class WeChatGetAdunitListReq {
        /**
         * 返回第几页数据
         */
        @JsonProperty("page")
        private Integer page;
        /**
         * 当页返回数据条数
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 广告位类型名称
         * 非必填
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 广告单元ID
         * 非必填
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;

        public Integer getPage() {
            return page;
        }

        public void setPage(Integer page) {
            this.page = page;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }
    }

    class WeChatGetAdunitListRespAdUnitAdUnitSize {
        /**
         * 广告单元开关状态 1：开启 2：关闭
         */
        @JsonProperty("ad_unit_status")
        private Integer adUnitStatus;
        /**
         * 广告展示时长最大值
         */
        @JsonProperty("video_duration_max")
        private Integer videoDurationMax;
        /**
         * 广告展示时长最小值
         */
        @JsonProperty("video_duration_min")
        private Integer videoDurationMin;

        public Integer getAdUnitStatus() {
            return adUnitStatus;
        }

        public void setAdUnitStatus(Integer adUnitStatus) {
            this.adUnitStatus = adUnitStatus;
        }

        public Integer getVideoDurationMax() {
            return videoDurationMax;
        }

        public void setVideoDurationMax(Integer videoDurationMax) {
            this.videoDurationMax = videoDurationMax;
        }

        public Integer getVideoDurationMin() {
            return videoDurationMin;
        }

        public void setVideoDurationMin(Integer videoDurationMin) {
            this.videoDurationMin = videoDurationMin;
        }
    }

    class WeChatGetAdunitListRespAdUnit {
        /**
         * 广告位类型名称
         */
        @JsonProperty("ad_slot")
        private String adSlot;
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;
        /**
         * 广告单元名称
         */
        @JsonProperty("ad_unit_name")
        private String adUnitName;
        /**
         * 广告单元大小
         */
        @JsonProperty("ad_unit_size")
        private List<WeChatGetAdunitListRespAdUnitAdUnitSize> adUnitSize;
        /**
         * 广告单元开关状态 1：开启 2：关闭
         */
        @JsonProperty("ad_unit_status")
        private Integer adUnitStatus;
        /**
         * 广告展示时长最大值
         */
        @JsonProperty("video_duration_max")
        private Integer videoDurationMax;
        /**
         * 广告展示时长最小值
         */
        @JsonProperty("video_duration_min")
        private Integer videoDurationMin;

        public String getAdSlot() {
            return adSlot;
        }

        public void setAdSlot(String adSlot) {
            this.adSlot = adSlot;
        }

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }

        public String getAdUnitName() {
            return adUnitName;
        }

        public void setAdUnitName(String adUnitName) {
            this.adUnitName = adUnitName;
        }

        public List<WeChatGetAdunitListRespAdUnitAdUnitSize> getAdUnitSize() {
            return adUnitSize;
        }

        public void setAdUnitSize(List<WeChatGetAdunitListRespAdUnitAdUnitSize> adUnitSize) {
            this.adUnitSize = adUnitSize;
        }

        public Integer getAdUnitStatus() {
            return adUnitStatus;
        }

        public void setAdUnitStatus(Integer adUnitStatus) {
            this.adUnitStatus = adUnitStatus;
        }

        public Integer getVideoDurationMax() {
            return videoDurationMax;
        }

        public void setVideoDurationMax(Integer videoDurationMax) {
            this.videoDurationMax = videoDurationMax;
        }

        public Integer getVideoDurationMin() {
            return videoDurationMin;
        }

        public void setVideoDurationMin(Integer videoDurationMin) {
            this.videoDurationMin = videoDurationMin;
        }
    }

    class WeChatGetAdunitListResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * ad_unit
         */
        @JsonProperty("ad_unit")
        private List<WeChatGetAdunitListRespAdUnit> adUnit;
        /**
         * 总广告单元数据量
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public List<WeChatGetAdunitListRespAdUnit> getAdUnit() {
            return adUnit;
        }

        public void setAdUnit(List<WeChatGetAdunitListRespAdUnit> adUnit) {
            this.adUnit = adUnit;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatGetAdunitCodeReq {
        /**
         * 广告单元ID
         */
        @JsonProperty("ad_unit_id")
        private String adUnitId;

        public String getAdUnitId() {
            return adUnitId;
        }

        public void setAdUnitId(String adUnitId) {
            this.adUnitId = adUnitId;
        }
    }

    class WeChatGetAdunitCodeResp extends WeChatBaseResp {
        /**
         * 错误码
         */
        @JsonProperty("ret")
        private Integer ret;
        /**
         * 错误信息
         */
        @JsonProperty("err_msg")
        private String errMsg;
        /**
         * 广告单元ID对应代码
         */
        @JsonProperty("code")
        private String code;

        public Integer getRet() {
            return ret;
        }

        public void setRet(Integer ret) {
            this.ret = ret;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }
    }
}
