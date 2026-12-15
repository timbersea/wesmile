package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.POST;

/**
 * 微信小店 - 店铺收藏接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopStoreFavoriteService {

    /**
     * 获取店铺收藏的人数
     * 接口英文名：GetFavoritesCount
     * 获取店铺收藏的人数 及 各渠道收藏人数。此接口使用离线数据进行统计，结果可能存在延迟。
     */
    @POST("channels/ec/favorites/count/get")
    WeChatGetFavoritesCountResp getFavoritesCount();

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

    class WeChatGetFavoritesCountResp extends WeChatBaseResp {
        /**
         * 店铺首页收藏用户数
         */
        @JsonProperty("favor_uv_acc_shop_homepage")
        private Integer favorUvAccShopHomepage;
        /**
         * 订单详情页收藏用户数
         */
        @JsonProperty("favor_uv_acc_order_detail")
        private Integer favorUvAccOrderDetail;
        /**
         * 商品详情页收藏用户数
         */
        @JsonProperty("favor_uv_acc_product_detail")
        private Integer favorUvAccProductDetail;
        /**
         * 其他场景收藏用户数
         */
        @JsonProperty("favor_uv_acc_other_scene")
        private Integer favorUvAccOtherScene;
        /**
         * 所有收藏用户数
         */
        @JsonProperty("favor_uv_acc_all")
        private Integer favorUvAccAll;

        public Integer getFavorUvAccShopHomepage() {
            return favorUvAccShopHomepage;
        }

        public void setFavorUvAccShopHomepage(Integer favorUvAccShopHomepage) {
            this.favorUvAccShopHomepage = favorUvAccShopHomepage;
        }

        public Integer getFavorUvAccOrderDetail() {
            return favorUvAccOrderDetail;
        }

        public void setFavorUvAccOrderDetail(Integer favorUvAccOrderDetail) {
            this.favorUvAccOrderDetail = favorUvAccOrderDetail;
        }

        public Integer getFavorUvAccProductDetail() {
            return favorUvAccProductDetail;
        }

        public void setFavorUvAccProductDetail(Integer favorUvAccProductDetail) {
            this.favorUvAccProductDetail = favorUvAccProductDetail;
        }

        public Integer getFavorUvAccOtherScene() {
            return favorUvAccOtherScene;
        }

        public void setFavorUvAccOtherScene(Integer favorUvAccOtherScene) {
            this.favorUvAccOtherScene = favorUvAccOtherScene;
        }

        public Integer getFavorUvAccAll() {
            return favorUvAccAll;
        }

        public void setFavorUvAccAll(Integer favorUvAccAll) {
            this.favorUvAccAll = favorUvAccAll;
        }
    }
}
