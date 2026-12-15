package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 微信开放平台 - 开通与权限管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatCloudCommonAdminService {

    /**
     * 开通云开发
     * 接口英文名：createCloudUser
     * 通过本接口可以开通云开发。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/createclouduser")
    WeChatCreateCloudUserResp createCloudUser();

    /**
     * 获取腾讯云API调用凭证
     * 接口英文名：getCloudToken
     * 通过本接口可以获取腾讯云API调用凭证,腾讯云可用 API 概览
     */
    @POST("tcb/getqcloudtoken")
    WeChatGetCloudTokenResp getCloudToken(
            @Body WeChatGetCloudTokenReq req);

    /**
     * 查询是否绑定手机号
     * 接口英文名：checkMobileConfig
     * 通过本接口可以查询小程序是否绑定了手机号，并支持推送模版消息给小程序管理员收集手机号。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流。
     */
    @POST("tcb/checkmobile")
    WeChatCheckMobileConfigResp checkMobileConfig(
            @Body WeChatCheckMobileConfigReq req);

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

    class WeChatCreateCloudUserResp extends WeChatBaseResp {
    }

    class WeChatGetCloudTokenReq {
        /**
         * 有效期（单位为秒，最大7200）
         */
        @JsonProperty("lifespan")
        private Integer lifespan;

        public Integer getLifespan() {
            return lifespan;
        }

        public void setLifespan(Integer lifespan) {
            this.lifespan = lifespan;
        }
    }

    class WeChatGetCloudTokenResp extends WeChatBaseResp {
        /**
         * secretid
         */
        @JsonProperty("secretid")
        private String secretid;
        /**
         * secretkey
         */
        @JsonProperty("secretkey")
        private String secretkey;
        /**
         * token
         */
        @JsonProperty("token")
        private String token;
        /**
         * 过期时间戳
         */
        @JsonProperty("expired_time")
        private Integer expiredTime;

        public String getSecretid() {
            return secretid;
        }

        public void setSecretid(String secretid) {
            this.secretid = secretid;
        }

        public String getSecretkey() {
            return secretkey;
        }

        public void setSecretkey(String secretkey) {
            this.secretkey = secretkey;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public Integer getExpiredTime() {
            return expiredTime;
        }

        public void setExpiredTime(Integer expiredTime) {
            this.expiredTime = expiredTime;
        }
    }

    class WeChatCheckMobileConfigReq {
        /**
         * 是否在小程序未绑定手机号时推送模版消息给管理员收集手机号
         * 非必填
         */
        @JsonProperty("push_tmpl")
        private Boolean pushTmpl;

        public Boolean getPushTmpl() {
            return pushTmpl;
        }

        public void setPushTmpl(Boolean pushTmpl) {
            this.pushTmpl = pushTmpl;
        }
    }

    class WeChatCheckMobileConfigResp extends WeChatBaseResp {
        /**
         * 是否绑定了手机号
         */
        @JsonProperty("has_mobile")
        private Boolean hasMobile;

        public Boolean getHasMobile() {
            return hasMobile;
        }

        public void setHasMobile(Boolean hasMobile) {
            this.hasMobile = hasMobile;
        }
    }
}
