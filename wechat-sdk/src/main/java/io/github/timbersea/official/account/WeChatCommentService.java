package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 留言管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCommentService {

    /**
     * 打开已群发文章评论
     * 接口英文名：openArticleComment
     * 本接口用于打开已群发图文的评论功能，公众号需具备留言功能权限
     */
    @POST("cgi-bin/comment/open")
    WeChatOpenArticleCommentResp openArticleComment(
            @Body WeChatOpenArticleCommentReq req);

    /**
     * 查看指定文章的评论数据
     * 接口英文名：listComment
     * 本接口用于查看指定文章的评论数据
     */
    @POST("cgi-bin/comment/list")
    WeChatListCommentResp listComment(
            @Body WeChatListCommentReq req);

    /**
     * 关闭已群发文章评论
     * 接口英文名：closecomment
     * 本接口用于关闭已群发文章评论
     */
    @POST("cgi-bin/comment/close")
    WeChatClosecommentResp closecomment(
            @Body WeChatClosecommentReq req);

    /**
     * 评论标记精选
     * 接口英文名：electcomment
     * 本接口用于将评论标记精选
     */
    @POST("cgi-bin/comment/markelect")
    WeChatElectcommentResp electcomment(
            @Body WeChatElectcommentReq req);

    /**
     * 评论取消精选
     * 接口英文名：unelectcomment
     * 本接口将评论取消精选
     */
    @POST("cgi-bin/comment/unmarkelect")
    WeChatUnelectcommentResp unelectcomment(
            @Body WeChatUnelectcommentReq req);

    /**
     * 删除评论
     * 接口英文名：delcomment
     * 本接口用于删除评论
     */
    @POST("cgi-bin/comment/delete")
    WeChatDelcommentResp delcomment(
            @Body WeChatDelcommentReq req);

    /**
     * 回复评论
     * 接口英文名：replycomment
     * 本接口用于回复评论
     */
    @POST("cgi-bin/comment/reply/add")
    WeChatReplycommentResp replycomment(
            @Body WeChatReplycommentReq req);

    /**
     * 删除回复
     * 接口英文名：delreplycomment
     * 本接口用于删除评论的回复内容
     */
    @POST("cgi-bin/comment/reply/delete")
    WeChatDelreplycommentResp delreplycomment(
            @Body WeChatDelreplycommentReq req);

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

    class WeChatOpenArticleCommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }
    }

    class WeChatOpenArticleCommentResp extends WeChatBaseResp {
    }

    class WeChatListCommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认返回该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 起始位置
         */
        @JsonProperty("begin")
        private Integer begin;
        /**
         * 获取数目（>=50会被拒绝）
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * type=0 普通评论&精选评论 type=1 普通评论 type=2 精选评论
         */
        @JsonProperty("type")
        private Integer type;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getBegin() {
            return begin;
        }

        public void setBegin(Integer begin) {
            this.begin = begin;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }
    }

    class WeChatListCommentRespCommentReply {
        /**
         * 回复内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 回复时间
         */
        @JsonProperty("create_time")
        private Integer createTime;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }
    }

    class WeChatListCommentRespComment {
        /**
         * 用户评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;
        /**
         * 评论时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 评论内容
         */
        @JsonProperty("content")
        private String content;
        /**
         * 是否精选评论，0为即非精选，1为true，即精选
         */
        @JsonProperty("comment_type")
        private Integer commentType;
        /**
         * openid，用户如果用非微信身份评论，不返回openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 回复信息
         */
        @JsonProperty("reply")
        private WeChatListCommentRespCommentReply reply;

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public Integer getCommentType() {
            return commentType;
        }

        public void setCommentType(Integer commentType) {
            this.commentType = commentType;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public WeChatListCommentRespCommentReply getReply() {
            return reply;
        }

        public void setReply(WeChatListCommentRespCommentReply reply) {
            this.reply = reply;
        }
    }

    class WeChatListCommentResp extends WeChatBaseResp {
        /**
         * 评论列表
         */
        @JsonProperty("comment")
        private List<WeChatListCommentRespComment> comment;
        /**
         * 评论总数
         */
        @JsonProperty("total")
        private Integer total;

        public List<WeChatListCommentRespComment> getComment() {
            return comment;
        }

        public void setComment(List<WeChatListCommentRespComment> comment) {
            this.comment = comment;
        }

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }
    }

    class WeChatClosecommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }
    }

    class WeChatClosecommentResp extends WeChatBaseResp {
    }

    class WeChatElectcommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 用户评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }
    }

    class WeChatElectcommentResp extends WeChatBaseResp {
    }

    class WeChatUnelectcommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 用户评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }
    }

    class WeChatUnelectcommentResp extends WeChatBaseResp {
    }

    class WeChatDelcommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }
    }

    class WeChatDelcommentResp extends WeChatBaseResp {
    }

    class WeChatReplycommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;
        /**
         * 回复内容
         */
        @JsonProperty("content")
        private String content;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatReplycommentResp extends WeChatBaseResp {
    }

    class WeChatDelreplycommentReq {
        /**
         * 群发返回的msg_data_id
         */
        @JsonProperty("msg_data_id")
        private Integer msgDataId;
        /**
         * 多图文时，用来指定第几篇图文，从0开始，不带默认操作该msg_d
         * ata_id的第一篇图文
         * 非必填
         */
        @JsonProperty("index")
        private Integer index;
        /**
         * 评论id
         */
        @JsonProperty("user_comment_id")
        private Integer userCommentId;

        public Integer getMsgDataId() {
            return msgDataId;
        }

        public void setMsgDataId(Integer msgDataId) {
            this.msgDataId = msgDataId;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }

        public Integer getUserCommentId() {
            return userCommentId;
        }

        public void setUserCommentId(Integer userCommentId) {
            this.userCommentId = userCommentId;
        }
    }

    class WeChatDelreplycommentResp extends WeChatBaseResp {
    }
}
