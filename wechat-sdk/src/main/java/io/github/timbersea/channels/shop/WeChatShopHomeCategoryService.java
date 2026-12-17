package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 商品分类接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopHomeCategoryService {

    /**
     * 获取在店铺主页展示的商品分类
     * 接口英文名：getclassificationtree
     * 通过该接口可获取在店铺主页展示的商品分类。商品分类由 2 部分数据组成，分别是分类树和分类商品。这个接口是获取分类树的数据，不能获取分类节点跟商品的关联数据。分类树目前支持 2 级树结构。
     */
    @POST("channels/ec/store/classification/tree/get")
    WeChatGetclassificationtreeResp getclassificationtree();

    /**
     * 获取分类关联的商品ID列表
     * 接口英文名：GetClassificationProductList
     * 通过该接口可获取分类关联的商品 ID 列表。商品分类由 2 部分数据组成，分别是分类树和分类商品。这个接口是获取分类关联的商品 ID 列表。一个分类最多关联 500 个商品。
     */
    @POST("channels/ec/store/classification/tree/product/get")
    WeChatGetClassificationProductListResp getClassificationProductList(
            @Body WeChatGetClassificationProductListReq req);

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

    class WeChatGetclassificationtreeRespTreeLevel1Level2 {
        /**
         * 二级分类 ID
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 二级分类名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 分类图标
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatGetclassificationtreeRespTreeLevel1 {
        /**
         * 一级分类 ID
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 一级分类名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 二级分类列表
         */
        @JsonProperty("level_2")
        private List<WeChatGetclassificationtreeRespTreeLevel1Level2> level2;
        /**
         * 分类图标
         */
        @JsonProperty("img_url")
        private String imgUrl;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<WeChatGetclassificationtreeRespTreeLevel1Level2> getLevel2() {
            return level2;
        }

        public void setLevel2(List<WeChatGetclassificationtreeRespTreeLevel1Level2> level2) {
            this.level2 = level2;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }
    }

    class WeChatGetclassificationtreeRespTree {
        /**
         * 一级分类列表
         */
        @JsonProperty("level_1")
        private List<WeChatGetclassificationtreeRespTreeLevel1> level1;
        /**
         * 分类树名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 分类树 ID
         */
        @JsonProperty("tree_id")
        private Integer treeId;

        public List<WeChatGetclassificationtreeRespTreeLevel1> getLevel1() {
            return level1;
        }

        public void setLevel1(List<WeChatGetclassificationtreeRespTreeLevel1> level1) {
            this.level1 = level1;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public Integer getTreeId() {
            return treeId;
        }

        public void setTreeId(Integer treeId) {
            this.treeId = treeId;
        }
    }

    class WeChatGetclassificationtreeResp extends WeChatBaseResp {
        /**
         * 分类树
         */
        @JsonProperty("tree")
        private WeChatGetclassificationtreeRespTree tree;
        /**
         * 分类树版本号
         */
        @JsonProperty("version")
        private Integer version;

        public WeChatGetclassificationtreeRespTree getTree() {
            return tree;
        }

        public void setTree(WeChatGetclassificationtreeRespTree tree) {
            this.tree = tree;
        }

        public Integer getVersion() {
            return version;
        }

        public void setVersion(Integer version) {
            this.version = version;
        }
    }

    class WeChatGetClassificationProductListReqReq {
        /**
         * 一级分类 ID，通过 获取在店铺主页展示的商品分类 接口获取
         */
        @JsonProperty("level_1_id")
        private Integer level1Id;
        /**
         * 二级分类 ID，通过 获取在店铺主页展示的商品分类 接口获取
         */
        @JsonProperty("level_2_id")
        private Integer level2Id;
        /**
         * 翻页上下文，由上次请求返回
         */
        @JsonProperty("page_context")
        private String pageContext;
        /**
         * 每页数量
         */
        @JsonProperty("page_size")
        private Integer pageSize;

        public Integer getLevel1Id() {
            return level1Id;
        }

        public void setLevel1Id(Integer level1Id) {
            this.level1Id = level1Id;
        }

        public Integer getLevel2Id() {
            return level2Id;
        }

        public void setLevel2Id(Integer level2Id) {
            this.level2Id = level2Id;
        }

        public String getPageContext() {
            return pageContext;
        }

        public void setPageContext(String pageContext) {
            this.pageContext = pageContext;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }
    }

    class WeChatGetClassificationProductListReq {
        /**
         * -
         */
        @JsonProperty("req")
        private WeChatGetClassificationProductListReqReq req;

        public WeChatGetClassificationProductListReqReq getReq() {
            return req;
        }

        public void setReq(WeChatGetClassificationProductListReqReq req) {
            this.req = req;
        }
    }

    class WeChatGetClassificationProductListResp extends WeChatBaseResp {
        /**
         * 分类关联的商品 ID 列表
         */
        @JsonProperty("product_ids")
        private String productIds;
        /**
         * 翻页上下文，用于请求下一页。为空表示已到最后一页
         */
        @JsonProperty("page_context")
        private String pageContext;

        public String getProductIds() {
            return productIds;
        }

        public void setProductIds(String productIds) {
            this.productIds = productIds;
        }

        public String getPageContext() {
            return pageContext;
        }

        public void setPageContext(String pageContext) {
            this.pageContext = pageContext;
        }
    }
}
