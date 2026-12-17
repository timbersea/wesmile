package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 商品排序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopHomeGoodsSortService {

    /**
     * 获取主页展示商品列表
     * 接口英文名：getstorewindowproductlist
     * 通过该接口可获取微信小店主页对用户展示的商品列表，仅返回上架中的商品。
     */
    @POST("channels/ec/store/window/product/list/get")
    WeChatGetstorewindowproductlistResp getstorewindowproductlist(
            @Body WeChatGetstorewindowproductlistReq req);

    /**
     * 重新排序主页展示商品
     * 接口英文名：reorderstorewindowproduct
     * 通过该接口改变小店主页展示商品的排序。
     */
    @POST("channels/ec/store/window/product/reorder")
    WeChatReorderstorewindowproductResp reorderstorewindowproduct(
            @Body WeChatReorderstorewindowproductReq req);

    /**
     * 隐藏小店主页商品
     * 接口英文名：hidestorewindowproduct
     * 通过该接口将小店主页展示的商品设置隐藏或取消隐藏。隐藏后的商品不会下架，仍可以通过其他渠道购买。
     */
    @POST("channels/ec/store/window/product/hide")
    WeChatHidestorewindowproductResp hidestorewindowproduct(
            @Body WeChatHidestorewindowproductReq req);

    /**
     * 置顶小店主页商品
     * 接口英文名：settopstorewindowproduct
     * 通过该接口将小店主页展示的某个商品设置置顶或取消置顶。
     */
    @POST("channels/ec/store/window/product/settop")
    WeChatSettopstorewindowproductResp settopstorewindowproduct(
            @Body WeChatSettopstorewindowproductReq req);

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

    class WeChatGetstorewindowproductlistReq {
        /**
         * 每页数量（默认 10，不超过 30）
         */
        @JsonProperty("page_size")
        private Integer pageSize;
        /**
         * 翻页上下文，由上次请求返回。不传默认获取第一页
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

    class WeChatGetstorewindowproductlistRespProducts {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 是否隐藏，设置为隐藏的商品只在首页不可见，并不代表下架
         */
        @JsonProperty("is_set_hide")
        private Integer isSetHide;
        /**
         * 是否置顶
         */
        @JsonProperty("is_set_top")
        private Integer isSetTop;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getIsSetHide() {
            return isSetHide;
        }

        public void setIsSetHide(Integer isSetHide) {
            this.isSetHide = isSetHide;
        }

        public Integer getIsSetTop() {
            return isSetTop;
        }

        public void setIsSetTop(Integer isSetTop) {
            this.isSetTop = isSetTop;
        }
    }

    class WeChatGetstorewindowproductlistResp extends WeChatBaseResp {
        /**
         * 商品信息
         */
        @JsonProperty("products")
        private List<WeChatGetstorewindowproductlistRespProducts> products;
        /**
         * 本次翻页的上下文，用于请求下一页
         */
        @JsonProperty("next_key")
        private String nextKey;
        /**
         * 商品总数
         */
        @JsonProperty("total_num")
        private Integer totalNum;

        public List<WeChatGetstorewindowproductlistRespProducts> getProducts() {
            return products;
        }

        public void setProducts(List<WeChatGetstorewindowproductlistRespProducts> products) {
            this.products = products;
        }

        public String getNextKey() {
            return nextKey;
        }

        public void setNextKey(String nextKey) {
            this.nextKey = nextKey;
        }

        public Integer getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(Integer totalNum) {
            this.totalNum = totalNum;
        }
    }

    class WeChatReorderstorewindowproductReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 商品重新排序后的新序号，最大移动步长为 500
         */
        @JsonProperty("index_num")
        private Integer indexNum;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getIndexNum() {
            return indexNum;
        }

        public void setIndexNum(Integer indexNum) {
            this.indexNum = indexNum;
        }
    }

    class WeChatReorderstorewindowproductResp extends WeChatBaseResp {
    }

    class WeChatHidestorewindowproductReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 是否隐藏。1=隐藏，0=取消隐藏
         */
        @JsonProperty("is_set_hide")
        private Integer isSetHide;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getIsSetHide() {
            return isSetHide;
        }

        public void setIsSetHide(Integer isSetHide) {
            this.isSetHide = isSetHide;
        }
    }

    class WeChatHidestorewindowproductResp extends WeChatBaseResp {
    }

    class WeChatSettopstorewindowproductReq {
        /**
         * 商品 ID
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 是否置顶。1=置顶，0=取消置顶
         */
        @JsonProperty("is_set_top")
        private Integer isSetTop;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public Integer getIsSetTop() {
            return isSetTop;
        }

        public void setIsSetTop(Integer isSetTop) {
            this.isSetTop = isSetTop;
        }
    }

    class WeChatSettopstorewindowproductResp extends WeChatBaseResp {
    }
}
