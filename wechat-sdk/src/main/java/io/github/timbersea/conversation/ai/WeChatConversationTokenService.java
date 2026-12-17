package io.github.timbersea.conversation.ai;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

import java.util.Map;

/**
 * 微信对话开放平台 - 换取 Accesstoken 接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md">https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md</a>
 * <p>
 * 注意：该套接口的域名与其他微信接口不同，为 <a href="https://openaiapi.weixin.qq.com">https://openaiapi.weixin.qq.com</a> ，
 * 鉴权走请求头（X-APPID、request_id、timestamp、nonce、sign），不走 access_token 查询参数，
 * 因此调用方需要自行构造签名并填入 {@code headers}。
 *
 * @author auto-gen
 */
public interface WeChatConversationTokenService {

    /**
     * 换取 Accesstoken
     * 请求方法：POST /v2/token
     * 通过 appid、account 换取一个 2 小时有效的 Accesstoken，用于后续请求的身份校验，后面带到 header:X-OPENAI-TOKEN 中。
     *
     * @param headers 公共请求头，至少包含 X-APPID、request_id、timestamp、nonce、sign
     * @param req     请求参数
     */
    @POST("v2/token")
    WeChatGetAccessTokenResp getAccessToken(@HeaderMap Map<String, String> headers,
                                            @Body WeChatGetAccessTokenReq req);

    /**
     * 公共响应结构
     */
    class WeChatBaseResp {
        /**
         * 返回码
         * 0-正确；else-有异常，错误详情可以参考 msg 和 data 字段
         */
        @JsonProperty("code")
        private Integer code;
        /**
         * 返回信息
         * success-正确；else-错误信息摘要
         */
        @JsonProperty("msg")
        private String msg;
        /**
         * 请求唯一标识，和 header 中的对应
         */
        @JsonProperty("request_id")
        private String requestId;

        public Integer getCode() {
            return code;
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }
    }

    /**
     * 换取 Accesstoken 请求参数
     */
    class WeChatGetAccessTokenReq {
        /**
         * 操作数据的管理员 ID，可以点击官网头像旁的箭头查看。如果不填，默认用超级管理员的身份。
         * 该字段主要用于记录操作日志。
         * 必填：否
         */
        @JsonProperty("account")
        private String account;

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }
    }

    /**
     * 换取 Accesstoken 响应
     */
    class WeChatGetAccessTokenResp extends WeChatBaseResp {
        /**
         * 业务具体响应
         */
        @JsonProperty("data")
        private Data data;

        public Data getData() {
            return data;
        }

        public void setData(Data data) {
            this.data = data;
        }

        /**
         * 业务响应数据
         */
        public static class Data {
            /**
             * 访问令牌，默认有效期为 2 小时
             * 必填：是
             */
            @JsonProperty("access_token")
            private String accessToken;

            public String getAccessToken() {
                return accessToken;
            }

            public void setAccessToken(String accessToken) {
                this.accessToken = accessToken;
            }
        }
    }
}
