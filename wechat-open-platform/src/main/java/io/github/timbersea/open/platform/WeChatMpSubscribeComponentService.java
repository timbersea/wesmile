package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信开放平台 - 扫码关注公众号接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpSubscribeComponentService {

    /**
     * 获取已设置公众号信息
     * 接口英文名：getShowItem
     * 使用本接口可以[获取扫码关注组件](/miniprogram/dev/component/official-account.md)所展示的公众号信息。使用过程中如遇到问题，可在[开放平台服务商专区]
     * (<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595</a>)发帖交流。
     */
    @GET("wxa/getshowwxaitem")
    WeChatGetShowItemResp getShowItem();

    /**
     * 获取可设置公众号列表
     * 接口英文名：getLinkForShow
     * 通过本接口可以获取[扫码关注组件](/miniprogram/dev/component/official-account.md)允许展示的公众号列表
     * 注：文档标注该参数位于请求体，受 Retrofit 限制改为 Query 参数传递。
     */
    @GET("wxa/getwxamplinkforshow")
    WeChatGetLinkForShowResp getLinkForShow(
            @Query("page") Integer page,
            @Query("num") Integer num);

    /**
     * 设置扫码关注的公众号
     * 接口英文名：setShowItem
     * 使用本接口可以设置[扫码关注组件](/miniprogram/dev/component/official-account.md)所展示的公众号信息
     */
    @POST("wxa/updateshowwxaitem")
    WeChatSetShowItemResp setShowItem(
            @Body WeChatSetShowItemReq req);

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

    class WeChatGetShowItemResp extends WeChatBaseResp {
        /**
         * 是否可以设置 1 可以，0，不可以
         */
        @JsonProperty("can_open")
        private Integer canOpen;
        /**
         * 是否已经设置，1 已设置，0，未设置
         */
        @JsonProperty("is_open")
        private Integer isOpen;
        /**
         * 展示的公众号 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 展示的公众号 nickname
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 展示的公众号头像
         */
        @JsonProperty("headimg")
        private String headimg;

        public Integer getCanOpen() {
            return canOpen;
        }

        public void setCanOpen(Integer canOpen) {
            this.canOpen = canOpen;
        }

        public Integer getIsOpen() {
            return isOpen;
        }

        public void setIsOpen(Integer isOpen) {
            this.isOpen = isOpen;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getHeadimg() {
            return headimg;
        }

        public void setHeadimg(String headimg) {
            this.headimg = headimg;
        }
    }

    class WeChatGetLinkForShowRespBizInfoList {
        /**
         * 公众号昵称
         */
        @JsonProperty("nickname")
        private String nickname;
        /**
         * 公众号 appid
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 公众号头像
         */
        @JsonProperty("headimg")
        private String headimg;

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getHeadimg() {
            return headimg;
        }

        public void setHeadimg(String headimg) {
            this.headimg = headimg;
        }
    }

    class WeChatGetLinkForShowResp extends WeChatBaseResp {
        /**
         * 总记录数
         */
        @JsonProperty("total_num")
        private Integer totalNum;
        /**
         * 公众号信息列表
         */
        @JsonProperty("biz_info_list")
        private List<WeChatGetLinkForShowRespBizInfoList> bizInfoList;

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }

        public List<WeChatGetLinkForShowRespBizInfoList> getBizInfoList() {
            return bizInfoList;
        }

        public void setBizInfoList(List<WeChatGetLinkForShowRespBizInfoList> bizInfoList) {
            this.bizInfoList = bizInfoList;
        }
    }

    class WeChatSetShowItemReq {
        /**
         * 是否打开扫码关注组件，0 关闭，1 开启
         */
        @JsonProperty("wxa_subscribe_biz_flag")
        private Integer wxaSubscribeBizFlag;
        /**
         * 如果开启，需要传新的公众号 appid
         * 非必填
         */
        @JsonProperty("appid")
        private String appid;

        public Integer getWxaSubscribeBizFlag() {
            return wxaSubscribeBizFlag;
        }

        public void setWxaSubscribeBizFlag(Integer wxaSubscribeBizFlag) {
            this.wxaSubscribeBizFlag = wxaSubscribeBizFlag;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatSetShowItemResp extends WeChatBaseResp {
    }
}
