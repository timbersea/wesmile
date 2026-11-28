package com.qian.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信小店 - 主页背景图接口
 * 官方文档地址：https://developers.weixin.qq.com/doc/store/shop/API/index.md
 *
 * @author auto-gen
 */
public interface WeChatShopHomeBackgroundService {

    /**
     * 提交背景图申请
     * 接口英文名：submitbackgroundapply
     * 通过该接口提交主页背景图申请，审核通过后背景图会展示在店铺主页。 可上传一张背景图，按16:9比例展示在主页顶部。 ![](https://res.wx.qq
     * .com/shop/public/2024-08-25/1fb57b60-a45d-4dd6-9029-590706296506.png)
     */
    @POST("channels/ec/basics/homepage/background/apply/submit")
    WeChatSubmitbackgroundapplyResp submitbackgroundapply(
            @Body WeChatSubmitbackgroundapplyReq req);

    /**
     * 查询背景图
     * 接口英文名：getbackground
     * 通过该接口可查询当前生效的背景图和流程中的申请。
     */
    @POST("channels/ec/basics/homepage/background/get")
    WeChatGetbackgroundResp getbackground();

    /**
     * 清空主页背景图并撤销流程中的申请
     * 接口英文名：removebackground
     * 通过该接口可清空当前生效的主页背景图并撤销流程中的申请。
     */
    @POST("channels/ec/basics/homepage/background/remove")
    WeChatRemovebackgroundResp removebackground();

    /**
     * 撤销主页背景图申请
     * 接口英文名：cancelbackgroundapply
     * 通过该接口可撤销流程中的主页背景图申请。
     */
    @POST("channels/ec/basics/homepage/background/apply/cancel")
    WeChatCancelbackgroundapplyResp cancelbackgroundapply(
            @Body WeChatCancelbackgroundapplyReq req);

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

    class WeChatSubmitbackgroundapplyReq {
        /**
         * 图片链接。请务必使用 上传图片 接口上传图片，并将返回的 img
         * _url 填入此处，不接受其他任何格式的图片 url。若 url 曾经做
         * 过转换（url 前缀为 mmecimage.cn/p/），则可以直接提交。
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatSubmitbackgroundapplyResp extends WeChatBaseResp {
        /**
         * 申请编号
         */
        @JsonProperty("apply_id")
        private Integer applyId;

        public Integer getApplyId() {
            return applyId;
        }

        public void setApplyId(Integer applyId) {
            this.applyId = applyId;
        }
    }

    class WeChatGetbackgroundRespApply {
        /**
         * 申请编号
         */
        @JsonProperty("apply_id")
        private Integer applyId;
        /**
         * 申请状态
         */
        @JsonProperty("state")
        private Integer state;
        /**
         * 审核结果描述。state为审核驳回时有值。
         */
        @JsonProperty("audit_desc")
        private String auditDesc;
        /**
         * 图片url
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public Integer getApplyId() {
            return applyId;
        }

        public void setApplyId(Integer applyId) {
            this.applyId = applyId;
        }

        public Integer getState() {
            return state;
        }

        public void setState(Integer state) {
            this.state = state;
        }

        public String getAuditDesc() {
            return auditDesc;
        }

        public void setAuditDesc(String auditDesc) {
            this.auditDesc = auditDesc;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatGetbackgroundResp extends WeChatBaseResp {
        /**
         * 当前生效的背景图片url。
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 最近一次流程中的申请。已生效/已撤销的申请不返回。
         */
        @JsonProperty("apply")
        private WeChatGetbackgroundRespApply apply;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public WeChatGetbackgroundRespApply getApply() {
            return apply;
        }

        public void setApply(WeChatGetbackgroundRespApply apply) {
            this.apply = apply;
        }
    }

    class WeChatRemovebackgroundResp extends WeChatBaseResp {
    }

    class WeChatCancelbackgroundapplyReq {
        /**
         * 申请编号
         */
        @JsonProperty("apply_id")
        private Integer applyId;

        public Integer getApplyId() {
            return applyId;
        }

        public void setApplyId(Integer applyId) {
            this.applyId = applyId;
        }
    }

    class WeChatCancelbackgroundapplyResp extends WeChatBaseResp {
    }
}
