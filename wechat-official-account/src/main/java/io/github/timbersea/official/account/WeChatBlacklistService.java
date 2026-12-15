package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 黑名单管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatBlacklistService {

    /**
     * 取消拉黑用户
     * 接口英文名：batchUnblacklist
     * 本接口用来取消拉黑一批用户，黑名单列表由一串OpenID（加密后的微信号，每个用户对每个公众号的OpenID是唯一的）组成。
     */
    @POST("cgi-bin/tags/members/batchunblacklist")
    WeChatBatchUnblacklistResp batchUnblacklist(
            @Body WeChatBatchUnblacklistReq req);

    /**
     * 获取公众号的黑名单列表
     * 接口英文名：getBlacklist
     * 本接口用来获取账号的黑名单列表，黑名单列表由一串 OpenID（加密后的微信号，每个用户对每个公众号的OpenID是唯一的）组成。
     */
    @POST("cgi-bin/tags/members/getblacklist")
    WeChatGetBlacklistResp getBlacklist(
            @Body WeChatGetBlacklistReq req);

    /**
     * 拉黑用户
     * 接口英文名：batchBlacklist
     * 本接口用于拉黑一批用户，黑名单列表由一串 OpenID （加密后的微信号，每个用户对每个公众号的OpenID是唯一的）组成。
     */
    @POST("cgi-bin/tags/members/batchblacklist")
    WeChatBatchBlacklistResp batchBlacklist(
            @Body WeChatBatchBlacklistReq req);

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

    class WeChatBatchUnblacklistReq {
        /**
         * 需要取消拉黑的openid列表
         */
        @JsonProperty("openid_list")
        private List<String> openidList;

        public List<String> getOpenidList() {
            return openidList;
        }

        public void setOpenidList(List<String> openidList) {
            this.openidList = openidList;
        }
    }

    class WeChatBatchUnblacklistResp extends WeChatBaseResp {
    }

    class WeChatGetBlacklistReq {
        /**
         * 起始OpenID，为空时从开头拉取
         * 非必填
         */
        @JsonProperty("begin_openid")
        private String beginOpenid;

        public String getBeginOpenid() {
            return beginOpenid;
        }

        public void setBeginOpenid(String beginOpenid) {
            this.beginOpenid = beginOpenid;
        }
    }

    class WeChatGetBlacklistRespData {
        /**
         * openid 列表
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

    class WeChatGetBlacklistResp extends WeChatBaseResp {
        /**
         * 用户总数
         */
        @JsonProperty("total")
        private Integer total;
        /**
         * 本次返回的用户数
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 用户数据
         */
        @JsonProperty("data")
        private WeChatGetBlacklistRespData data;
        /**
         * 本次列表后一位openid
         */
        @JsonProperty("next_openid")
        private String nextOpenid;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public WeChatGetBlacklistRespData getData() {
            return data;
        }

        public void setData(WeChatGetBlacklistRespData data) {
            this.data = data;
        }

        public String getNextOpenid() {
            return nextOpenid;
        }

        public void setNextOpenid(String nextOpenid) {
            this.nextOpenid = nextOpenid;
        }
    }

    class WeChatBatchBlacklistReq {
        /**
         * 需要拉黑的openid列表
         */
        @JsonProperty("openid_list")
        private List<String> openidList;

        public List<String> getOpenidList() {
            return openidList;
        }

        public void setOpenidList(List<String> openidList) {
            this.openidList = openidList;
        }
    }

    class WeChatBatchBlacklistResp extends WeChatBaseResp {
    }
}
