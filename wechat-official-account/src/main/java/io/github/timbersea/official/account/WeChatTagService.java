package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 标签管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatTagService {

    /**
     * 获取标签下粉丝列表
     * 接口英文名：getTagFans
     * 本接口用于获取标签下粉丝列表。
     */
    @POST("cgi-bin/user/tag/get")
    WeChatGetTagFansResp getTagFans(
            @Body WeChatGetTagFansReq req);

    /**
     * 获取标签
     * 接口英文名：getTags
     * 本接口用于获取公众号已创建的标签列表。 开发者可以使用用户标签管理的相关接口，实现对公众号的标签进行创建、查询、修改、删除等操作，也可以对用户进行打标签、取消标签等操作。
     */
    @GET("cgi-bin/tags/get")
    WeChatGetTagsResp getTags();

    /**
     * 创建标签
     * 接口英文名：createTag
     * 本接口用于创建公众号标签。 开发者可以使用用户标签管理的相关接口，实现对公众号的标签进行创建、查询、修改、删除等操作，也可以对用户进行打标签、取消标签等操作。
     */
    @POST("cgi-bin/tags/create")
    WeChatCreateTagResp createTag(
            @Body WeChatCreateTagReq req);

    /**
     * 编辑标签
     * 接口英文名：updateTag
     * 本接口用于修改已存在的标签信息。 开发者可以使用用户标签管理的相关接口，实现对公众号的标签进行创建、查询、修改、删除等操作，也可以对用户进行打标签、取消标签等操作。
     */
    @POST("cgi-bin/tags/update")
    WeChatUpdateTagResp updateTag(
            @Body WeChatUpdateTagReq req);

    /**
     * 删除标签
     * 接口英文名：deleteTag
     * 本接口用于删除已存在的标签信息。 开发者可以使用用户标签管理的相关接口，实现对公众号的标签进行创建、查询、修改、删除等操作，也可以对用户进行打标签、取消标签等操作。
     */
    @POST("cgi-bin/tags/delete")
    WeChatDeleteTagResp deleteTag(
            @Body WeChatDeleteTagReq req);

    /**
     * 批量为用户取消标签
     * 接口英文名：batchUntagging
     * 本接口用于批量为多个用户取消标签
     */
    @POST("cgi-bin/tags/members/batchuntagging")
    WeChatBatchUntaggingResp batchUntagging(
            @Body WeChatBatchUntaggingReq req);

    /**
     * 批量为用户打标签
     * 接口英文名：batchTagging
     * 本接口用于批量为多个用户打标签。
     */
    @POST("cgi-bin/tags/members/batchtagging")
    WeChatBatchTaggingResp batchTagging(
            @Body WeChatBatchTaggingReq req);

    /**
     * 获取用户的标签列表
     * 接口英文名：getTagidList
     * 本接口用于获取粉丝用户的标签列表。
     */
    @POST("cgi-bin/tags/getidlist")
    WeChatGetTagidListResp getTagidList(
            @Body WeChatGetTagidListReq req);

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

    class WeChatGetTagFansReq {
        /**
         * 标签 ID
         * 非必填
         */
        @JsonProperty("tagid")
        private Integer tagid;
        /**
         * 第一个拉取的OPENID，不填默认从头开始拉取
         * 非必填
         */
        @JsonProperty("next_openid")
        private String nextOpenid;

        public Integer getTagid() {
            return tagid;
        }

        public void setTagid(Integer tagid) {
            this.tagid = tagid;
        }

        public String getNextOpenid() {
            return nextOpenid;
        }

        public void setNextOpenid(String nextOpenid) {
            this.nextOpenid = nextOpenid;
        }
    }

    class WeChatGetTagFansRespData {
        /**
         * 粉丝 openid 列表
         */
        @JsonProperty("openid")
        private List<String> openid;

        public List<String> getOpenid() {
            return openid;
        }

        public void setOpenid(List<String> openid) {
            this.openid = openid;
        }
    }

    class WeChatGetTagFansResp extends WeChatBaseResp {
        /**
         * 本次获取的粉丝数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 标签下粉丝数据
         */
        @JsonProperty("data")
        private WeChatGetTagFansRespData data;
        /**
         * 拉取列表最后一个用户的openid
         */
        @JsonProperty("next_openid")
        private String nextOpenid;

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public WeChatGetTagFansRespData getData() {
            return data;
        }

        public void setData(WeChatGetTagFansRespData data) {
            this.data = data;
        }

        public String getNextOpenid() {
            return nextOpenid;
        }

        public void setNextOpenid(String nextOpenid) {
            this.nextOpenid = nextOpenid;
        }
    }

    class WeChatGetTagsRespTags {
        /**
         * 标签id，由微信分配
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 标签名，UTF8编码
         */
        @JsonProperty("name")
        private String name;
        /**
         * 标签下粉丝数
         */
        @JsonProperty("count")
        private Integer count;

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

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }

    class WeChatGetTagsResp extends WeChatBaseResp {
        /**
         * 标签列表
         */
        @JsonProperty("tags")
        private List<WeChatGetTagsRespTags> tags;

        public List<WeChatGetTagsRespTags> getTags() {
            return tags;
        }

        public void setTags(List<WeChatGetTagsRespTags> tags) {
            this.tags = tags;
        }
    }

    class WeChatCreateTagReqTag {
        /**
         * 标签名（30个字符以内）
         */
        @JsonProperty("name")
        private String name;
        /**
         * 标签ID
         */
        @JsonProperty("id")
        private Integer id;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatCreateTagReq {
        /**
         * 标签信息
         */
        @JsonProperty("tag")
        private WeChatCreateTagReqTag tag;

        public WeChatCreateTagReqTag getTag() {
            return tag;
        }

        public void setTag(WeChatCreateTagReqTag tag) {
            this.tag = tag;
        }
    }

    class WeChatCreateTagRespTag {
        /**
         * 标签名（30个字符以内）
         */
        @JsonProperty("name")
        private String name;
        /**
         * 标签ID
         */
        @JsonProperty("id")
        private Integer id;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatCreateTagResp extends WeChatBaseResp {
        /**
         * 标签信息
         */
        @JsonProperty("tag")
        private WeChatCreateTagRespTag tag;

        public WeChatCreateTagRespTag getTag() {
            return tag;
        }

        public void setTag(WeChatCreateTagRespTag tag) {
            this.tag = tag;
        }
    }

    class WeChatUpdateTagReqTag {
        /**
         * 标签id，由微信分配
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 修改的标签名，UTF8编码
         */
        @JsonProperty("name")
        private String name;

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
    }

    class WeChatUpdateTagReq {
        /**
         * 标签信息
         */
        @JsonProperty("tag")
        private WeChatUpdateTagReqTag tag;

        public WeChatUpdateTagReqTag getTag() {
            return tag;
        }

        public void setTag(WeChatUpdateTagReqTag tag) {
            this.tag = tag;
        }
    }

    class WeChatUpdateTagResp extends WeChatBaseResp {
    }

    class WeChatDeleteTagReqTag {
        /**
         * 标签ID
         * 非必填
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatDeleteTagReq {
        /**
         * 标签信息
         * 非必填
         */
        @JsonProperty("tag")
        private WeChatDeleteTagReqTag tag;

        public WeChatDeleteTagReqTag getTag() {
            return tag;
        }

        public void setTag(WeChatDeleteTagReqTag tag) {
            this.tag = tag;
        }
    }

    class WeChatDeleteTagResp extends WeChatBaseResp {
    }

    class WeChatBatchUntaggingReq {
        /**
         * 粉丝openid列表
         */
        @JsonProperty("openid_list")
        private List<String> openidList;
        /**
         * 标签id
         */
        @JsonProperty("tagid")
        private Integer tagid;

        public List<String> getOpenidList() {
            return openidList;
        }

        public void setOpenidList(List<String> openidList) {
            this.openidList = openidList;
        }

        public Integer getTagid() {
            return tagid;
        }

        public void setTagid(Integer tagid) {
            this.tagid = tagid;
        }
    }

    class WeChatBatchUntaggingResp extends WeChatBaseResp {
    }

    class WeChatBatchTaggingReq {
        /**
         * 粉丝openid列表，最多50个
         */
        @JsonProperty("openid_list")
        private List<String> openidList;
        /**
         * 标签id
         */
        @JsonProperty("tagid")
        private Integer tagid;

        public List<String> getOpenidList() {
            return openidList;
        }

        public void setOpenidList(List<String> openidList) {
            this.openidList = openidList;
        }

        public Integer getTagid() {
            return tagid;
        }

        public void setTagid(Integer tagid) {
            this.tagid = tagid;
        }
    }

    class WeChatBatchTaggingResp extends WeChatBaseResp {
    }

    class WeChatGetTagidListReq {
        /**
         * 用户 openid
         */
        @JsonProperty("openid")
        private String openid;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }
    }

    class WeChatGetTagidListResp extends WeChatBaseResp {
        /**
         * 用户的标签列表
         */
        @JsonProperty("tagid_list")
        private String tagidList;

        public String getTagidList() {
            return tagidList;
        }

        public void setTagidList(String tagidList) {
            this.tagidList = tagidList;
        }
    }
}
