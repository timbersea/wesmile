package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 商品卡片接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatProductCardService {

    /**
     * 获取商品卡片的DOM结构
     * 接口英文名：ecsgetproductcardinfo
     * 本接口用于获取在文章中插入商品卡片所需的DOM结构 注：不同文章类型支持的卡片类型范围不同
     */
    @POST("channels/ec/service/product/getcardinfo")
    WeChatEcsgetproductcardinfoResp ecsgetproductcardinfo(
            @Body WeChatEcsgetproductcardinfoReq req);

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

    class WeChatEcsgetproductcardinfoReq {
        /**
         * 商品id
         */
        @JsonProperty("product_id")
        private String productId;
        /**
         * 文章类型，当前支持：图片消息(newspic)、图文消息(news)
         */
        @JsonProperty("article_type")
        private String articleType;
        /**
         * 卡片类型，当前支持：大卡(0)、小卡(1)、文字链接(2)、条卡(3)
         */
        @JsonProperty("card_type")
        private Integer cardType;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getArticleType() {
            return articleType;
        }

        public void setArticleType(String articleType) {
            this.articleType = articleType;
        }

        public Integer getCardType() {
            return cardType;
        }

        public void setCardType(Integer cardType) {
            this.cardType = cardType;
        }
    }

    class WeChatEcsgetproductcardinfoResp extends WeChatBaseResp {
        /**
         * 商品 key，部分文章类型插入商品卡片需要该 key
         */
        @JsonProperty("product_key")
        private String productKey;
        /**
         * 商品卡DOM结构，多数文章类型插入商品卡片需要DOM结构
         */
        @JsonProperty("DOM")
        private String dom;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }

        public String getDom() {
            return dom;
        }

        public void setDom(String dom) {
            this.dom = dom;
        }
    }
}
