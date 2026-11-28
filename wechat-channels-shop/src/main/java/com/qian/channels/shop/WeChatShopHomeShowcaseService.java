package com.qian.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 精选展示位接口
 * 官方文档地址：https://developers.weixin.qq.com/doc/store/shop/API/index.md
 *
 * @author auto-gen
 */
public interface WeChatShopHomeShowcaseService {

    /**
     * 提交精选展示位申请
     * 接口英文名：submitbannerapply
     * 通过该接口提交精选展示位申请，审核通过后会展示在店铺主页。 配置链接和描述信息，向用户展示你精选的商品或内容。 ![](https://res.wx.qq
     * .com/shop/public/2024-08-23/6b2fec40-38dc-425b-a413-10f166e38bf0.png)
     */
    @POST("channels/ec/basics/homepage/banner/apply/submit")
    WeChatSubmitbannerapplyResp submitbannerapply(
            @Body WeChatSubmitbannerapplyReq req);

    /**
     * 查询精选展示位
     * 接口英文名：getbanner
     * 通过该接口可查询当前生效的精选展示位和流程中的申请。
     */
    @POST("channels/ec/basics/homepage/banner/get")
    WeChatGetbannerResp getbanner();

    /**
     * 清空精选展示位并撤销流程中的申请
     * 接口英文名：removebanner
     * 通过该接口可清空当前生效的精选展示位并撤销流程中的申请。
     */
    @POST("channels/ec/basics/homepage/banner/remove")
    WeChatRemovebannerResp removebanner();

    /**
     * 撤销精选展示位申请
     * 接口英文名：cancelbannerapply
     * 通过该接口可撤销流程中的精选展示位申请。
     */
    @POST("channels/ec/basics/homepage/banner/apply/cancel")
    WeChatCancelbannerapplyResp cancelbannerapply(
            @Body WeChatCancelbannerapplyReq req);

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

    class WeChatSubmitbannerapplyReqBannerBannerBanner {
        /**
         * 图片 url。请务必使用 上传图片 接口上传图片（参数 resp_type
         * =1），并将返回的 img_url 填入此处，不接受其他任何格式的图
         * 片 url。若 url 曾经做过转换（url 前缀为 mmecimage.cn/p/）
         * ，则可以直接提交
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 标题。当 scale 为 1（小图模式）时最多 12 字，为 2（大图模
         * 式）时最多 40 字
         */
        @JsonProperty("title")
        private String title;
        /**
         * 描述。当 scale 为 2（大图模式）时可设置，最多 100 个字。当
         * scale 为 1（小图模式）时不可设置
         * 非必填
         */
        @JsonProperty("description")
        private String description;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    class WeChatSubmitbannerapplyReqBannerBannerProduct {
        /**
         * 商品 ID。可通过 获取商品列表 接口查询本店铺的商品 ID
         * 非必填
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatSubmitbannerapplyReqBannerBannerFinder {
        /**
         * 视频号 ID。可参考下文查询视频号 ID
         * 非必填
         */
        @JsonProperty("finder_user_name")
        private String finderUserName;
        /**
         * 视频 ID。视频号视频的唯一标识。可参考下文查询视频 ID
         * 非必填
         */
        @JsonProperty("feed_id")
        private String feedId;

        public String getFinderUserName() {
            return finderUserName;
        }

        public void setFinderUserName(String finderUserName) {
            this.finderUserName = finderUserName;
        }

        public String getFeedId() {
            return feedId;
        }

        public void setFeedId(String feedId) {
            this.feedId = feedId;
        }
    }

    class WeChatSubmitbannerapplyReqBannerBannerOfficialAccount {
        /**
         * 公众号文章链接。可参考下文查询公众号文章链接
         * 非必填
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatSubmitbannerapplyReqBannerBanner {
        /**
         * 精选展示位
         * 非必填
         */
        @JsonProperty("banner")
        private WeChatSubmitbannerapplyReqBannerBannerBanner banner;
        /**
         * 展示位类型。1=商品，3=视频号，4=公众号
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * -
         * 非必填
         */
        @JsonProperty("product")
        private WeChatSubmitbannerapplyReqBannerBannerProduct product;
        /**
         * -
         * 非必填
         */
        @JsonProperty("finder")
        private WeChatSubmitbannerapplyReqBannerBannerFinder finder;
        /**
         * -
         * 非必填
         */
        @JsonProperty("official_account")
        private WeChatSubmitbannerapplyReqBannerBannerOfficialAccount officialAccount;

        public WeChatSubmitbannerapplyReqBannerBannerBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatSubmitbannerapplyReqBannerBannerBanner banner) {
            this.banner = banner;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatSubmitbannerapplyReqBannerBannerProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatSubmitbannerapplyReqBannerBannerProduct product) {
            this.product = product;
        }

        public WeChatSubmitbannerapplyReqBannerBannerFinder getFinder() {
            return finder;
        }

        public void setFinder(WeChatSubmitbannerapplyReqBannerBannerFinder finder) {
            this.finder = finder;
        }

        public WeChatSubmitbannerapplyReqBannerBannerOfficialAccount getOfficialAccount() {
            return officialAccount;
        }

        public void setOfficialAccount(WeChatSubmitbannerapplyReqBannerBannerOfficialAccount officialAccount) {
            this.officialAccount = officialAccount;
        }
    }

    class WeChatSubmitbannerapplyReqBanner {
        /**
         * 精选展示位。最多 5 个，小图模式最少 3 个
         */
        @JsonProperty("banner")
        private List<WeChatSubmitbannerapplyReqBannerBanner> banner;
        /**
         * 展示位的展示样式。1=小图模式，2=大图模式
         */
        @JsonProperty("scale")
        private Integer scale;
        /**
         * 模块标题。最多 32 字
         * 非必填
         */
        @JsonProperty("title")
        private String title;

        public List<WeChatSubmitbannerapplyReqBannerBanner> getBanner() {
            return banner;
        }

        public void setBanner(List<WeChatSubmitbannerapplyReqBannerBanner> banner) {
            this.banner = banner;
        }

        public Integer getScale() {
            return scale;
        }

        public void setScale(Integer scale) {
            this.scale = scale;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    class WeChatSubmitbannerapplyReq {
        /**
         * 精选展示位。
         */
        @JsonProperty("banner")
        private WeChatSubmitbannerapplyReqBanner banner;

        public WeChatSubmitbannerapplyReqBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatSubmitbannerapplyReqBanner banner) {
            this.banner = banner;
        }
    }

    class WeChatSubmitbannerapplyResp extends WeChatBaseResp {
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

    class WeChatGetbannerRespBannerBannerBanner {
        /**
         * 图片 url
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 描述
         */
        @JsonProperty("description")
        private String description;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    class WeChatGetbannerRespBannerBannerProduct {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatGetbannerRespBannerBannerFinder {
        /**
         * 视频号 ID
         */
        @JsonProperty("finder_user_name")
        private String finderUserName;
        /**
         * 视频号视频的唯一标识
         */
        @JsonProperty("feed_id")
        private String feedId;

        public String getFinderUserName() {
            return finderUserName;
        }

        public void setFinderUserName(String finderUserName) {
            this.finderUserName = finderUserName;
        }

        public String getFeedId() {
            return feedId;
        }

        public void setFeedId(String feedId) {
            this.feedId = feedId;
        }
    }

    class WeChatGetbannerRespBannerBannerOfficialAccount {
        /**
         * 公众号文章 url
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetbannerRespBannerBanner {
        /**
         * 精选展示位
         */
        @JsonProperty("banner")
        private WeChatGetbannerRespBannerBannerBanner banner;
        /**
         * 展示位类型。1=商品，3=视频号，4=公众号
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * -
         */
        @JsonProperty("product")
        private WeChatGetbannerRespBannerBannerProduct product;
        /**
         * -
         */
        @JsonProperty("finder")
        private WeChatGetbannerRespBannerBannerFinder finder;
        /**
         * -
         */
        @JsonProperty("official_account")
        private WeChatGetbannerRespBannerBannerOfficialAccount officialAccount;

        public WeChatGetbannerRespBannerBannerBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatGetbannerRespBannerBannerBanner banner) {
            this.banner = banner;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetbannerRespBannerBannerProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatGetbannerRespBannerBannerProduct product) {
            this.product = product;
        }

        public WeChatGetbannerRespBannerBannerFinder getFinder() {
            return finder;
        }

        public void setFinder(WeChatGetbannerRespBannerBannerFinder finder) {
            this.finder = finder;
        }

        public WeChatGetbannerRespBannerBannerOfficialAccount getOfficialAccount() {
            return officialAccount;
        }

        public void setOfficialAccount(WeChatGetbannerRespBannerBannerOfficialAccount officialAccount) {
            this.officialAccount = officialAccount;
        }
    }

    class WeChatGetbannerRespBanner {
        /**
         * 精选展示位
         */
        @JsonProperty("banner")
        private List<WeChatGetbannerRespBannerBanner> banner;
        /**
         * 当前生效的展示位的展示样式。1=小图模式，2=大图模式
         */
        @JsonProperty("scale")
        private Integer scale;

        public List<WeChatGetbannerRespBannerBanner> getBanner() {
            return banner;
        }

        public void setBanner(List<WeChatGetbannerRespBannerBanner> banner) {
            this.banner = banner;
        }

        public Integer getScale() {
            return scale;
        }

        public void setScale(Integer scale) {
            this.scale = scale;
        }
    }

    class WeChatGetbannerRespApplyBannerBannerBanner {
        /**
         * 图片 url
         */
        @JsonProperty("img_url")
        private String imgUrl;
        /**
         * 标题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 描述
         */
        @JsonProperty("description")
        private String description;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    class WeChatGetbannerRespApplyBannerBannerProduct {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private Integer productId;

        public Integer getProductId() {
            return productId;
        }

        public void setProductId(Integer productId) {
            this.productId = productId;
        }
    }

    class WeChatGetbannerRespApplyBannerBannerFinder {
        /**
         * 视频号 ID
         */
        @JsonProperty("finder_user_name")
        private String finderUserName;
        /**
         * 视频号视频的唯一标识
         */
        @JsonProperty("feed_id")
        private String feedId;

        public String getFinderUserName() {
            return finderUserName;
        }

        public void setFinderUserName(String finderUserName) {
            this.finderUserName = finderUserName;
        }

        public String getFeedId() {
            return feedId;
        }

        public void setFeedId(String feedId) {
            this.feedId = feedId;
        }
    }

    class WeChatGetbannerRespApplyBannerBannerOfficialAccount {
        /**
         * 公众号文章 url
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatGetbannerRespApplyBannerBanner {
        /**
         * 精选展示位
         */
        @JsonProperty("banner")
        private WeChatGetbannerRespApplyBannerBannerBanner banner;
        /**
         * 展示位类型。1=商品，3=视频号，4=公众号
         */
        @JsonProperty("type")
        private Integer type;
        /**
         * -
         */
        @JsonProperty("product")
        private WeChatGetbannerRespApplyBannerBannerProduct product;
        /**
         * -
         */
        @JsonProperty("finder")
        private WeChatGetbannerRespApplyBannerBannerFinder finder;
        /**
         * -
         */
        @JsonProperty("official_account")
        private WeChatGetbannerRespApplyBannerBannerOfficialAccount officialAccount;

        public WeChatGetbannerRespApplyBannerBannerBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatGetbannerRespApplyBannerBannerBanner banner) {
            this.banner = banner;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public WeChatGetbannerRespApplyBannerBannerProduct getProduct() {
            return product;
        }

        public void setProduct(WeChatGetbannerRespApplyBannerBannerProduct product) {
            this.product = product;
        }

        public WeChatGetbannerRespApplyBannerBannerFinder getFinder() {
            return finder;
        }

        public void setFinder(WeChatGetbannerRespApplyBannerBannerFinder finder) {
            this.finder = finder;
        }

        public WeChatGetbannerRespApplyBannerBannerOfficialAccount getOfficialAccount() {
            return officialAccount;
        }

        public void setOfficialAccount(WeChatGetbannerRespApplyBannerBannerOfficialAccount officialAccount) {
            this.officialAccount = officialAccount;
        }
    }

    class WeChatGetbannerRespApplyBanner {
        /**
         * 精选展示位
         */
        @JsonProperty("banner")
        private WeChatGetbannerRespApplyBannerBanner banner;
        /**
         * 审核状态。1=审核中，2=审核驳回
         */
        @JsonProperty("audit_state")
        private Integer auditState;
        /**
         * 审核结果描述。audit_state 为驳回时有值
         */
        @JsonProperty("audit_desc")
        private String auditDesc;

        public WeChatGetbannerRespApplyBannerBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatGetbannerRespApplyBannerBanner banner) {
            this.banner = banner;
        }

        public Integer getAuditState() {
            return auditState;
        }

        public void setAuditState(Integer auditState) {
            this.auditState = auditState;
        }

        public String getAuditDesc() {
            return auditDesc;
        }

        public void setAuditDesc(String auditDesc) {
            this.auditDesc = auditDesc;
        }
    }

    class WeChatGetbannerRespApply {
        /**
         * 申请编号
         */
        @JsonProperty("apply_id")
        private Integer applyId;
        /**
         * 申请状态。1=审核中，2=审核驳回
         */
        @JsonProperty("state")
        private Integer state;
        /**
         * 精选展示位申请明细
         */
        @JsonProperty("banner")
        private List<WeChatGetbannerRespApplyBanner> banner;
        /**
         * 展示位的展示样式。1=小图模式，2=大图模式
         */
        @JsonProperty("scale")
        private Integer scale;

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

        public List<WeChatGetbannerRespApplyBanner> getBanner() {
            return banner;
        }

        public void setBanner(List<WeChatGetbannerRespApplyBanner> banner) {
            this.banner = banner;
        }

        public Integer getScale() {
            return scale;
        }

        public void setScale(Integer scale) {
            this.scale = scale;
        }
    }

    class WeChatGetbannerResp extends WeChatBaseResp {
        /**
         * 当前生效的展示位
         */
        @JsonProperty("banner")
        private WeChatGetbannerRespBanner banner;
        /**
         * 最近一次流程中的申请。不返回已生效或已撤销的申请
         */
        @JsonProperty("apply")
        private WeChatGetbannerRespApply apply;

        public WeChatGetbannerRespBanner getBanner() {
            return banner;
        }

        public void setBanner(WeChatGetbannerRespBanner banner) {
            this.banner = banner;
        }

        public WeChatGetbannerRespApply getApply() {
            return apply;
        }

        public void setApply(WeChatGetbannerRespApply apply) {
            this.apply = apply;
        }
    }

    class WeChatRemovebannerResp extends WeChatBaseResp {
    }

    class WeChatCancelbannerapplyReq {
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

    class WeChatCancelbannerapplyResp extends WeChatBaseResp {
    }
}
