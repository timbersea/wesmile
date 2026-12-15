package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 转换openid接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatOpenIdService {

    /**
     * 转换openid
     * 接口英文名：changeopenid
     * 该接口用于公众号、服务号之后进行 openid 转换。 公众号/服务号账号迁移后，关注用户的 openid 会变化，微信用户关注不同的公众号或服务号，对应的openid是不一样的，迁移成功后，关注用户的openid
     * 以目标账号（即新账号）对应的 openid 为准。原账号非个人主体的，可以通过当前接口转换openid。 当账号迁移后，可以通过该接口： 1. 将原账号关注用户的openid转换为新账号的openid。 2.
     * 将有授权关系用户的openid转换为新账号的openid。 3. 将卡券关联用户的openid转换为新账号的openid。 1. 原账号为个人主体的，不支持使用该接口进行。
     */
    @POST("cgi-bin/changeopenid")
    WeChatChangeopenidResp changeopenid(
            @Body WeChatChangeopenidReq req);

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

    class WeChatChangeopenidReq {
        /**
         * 原账号的原始id，不是appid
         */
        @JsonProperty("from_appid")
        private String fromAppid;
        /**
         * 第1步中拉取的原账号用户列表，这些必须是旧账号目前关注的才
         * 行，否则会出错；一次最多100个。
         */
        @JsonProperty("openid_list")
        private List<String> openidList;

        public String getFromAppid() {
            return fromAppid;
        }

        public void setFromAppid(String fromAppid) {
            this.fromAppid = fromAppid;
        }

        public List<String> getOpenidList() {
            return openidList;
        }

        public void setOpenidList(List<String> openidList) {
            this.openidList = openidList;
        }
    }

    class WeChatChangeopenidRespResultList {
        /**
         * 旧openid
         */
        @JsonProperty("ori_openid")
        private String oriOpenid;
        /**
         * 新openid
         */
        @JsonProperty("new_openid")
        private String newOpenid;
        /**
         * 错误描述。"ori_openid error"则表示这个openid目前没有关注旧
         * 账号。
         */
        @JsonProperty("err_msg")
        private String errMsg;

        public String getOriOpenid() {
            return oriOpenid;
        }

        public void setOriOpenid(String oriOpenid) {
            this.oriOpenid = oriOpenid;
        }

        public String getNewOpenid() {
            return newOpenid;
        }

        public void setNewOpenid(String newOpenid) {
            this.newOpenid = newOpenid;
        }

        public String getErrMsg() {
            return errMsg;
        }

        public void setErrMsg(String errMsg) {
            this.errMsg = errMsg;
        }
    }

    class WeChatChangeopenidResp extends WeChatBaseResp {
        /**
         * openid结果列表
         */
        @JsonProperty("result_list")
        private List<WeChatChangeopenidRespResultList> resultList;

        public List<WeChatChangeopenidRespResultList> getResultList() {
            return resultList;
        }

        public void setResultList(List<WeChatChangeopenidRespResultList> resultList) {
            this.resultList = resultList;
        }
    }
}
