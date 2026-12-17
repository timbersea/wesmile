package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 公众号服务平台 - 开放接口接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAiService {

    /**
     * 微信翻译
     * 接口英文名：translateContent
     * 本接口用于文本内容翻译
     */
    @POST("cgi-bin/media/voice/translatecontent")
    WeChatTranslateContentResp translateContent(
            @Query("lfrom") String lfrom,
            @Query("lto") String lto,
            @Body WeChatTranslateContentReq req);

    /**
     * 上传语音文件
     * 接口英文名：addVoiceTorecoForText
     * 本接口用于上传语音文件进行转文字识别
     */
    @POST("cgi-bin/media/voice/addvoicetorecofortext")
    WeChatAddVoiceTorecoForTextResp addVoiceTorecoForText(
            @Query("format") String format,
            @Query("voice_id") String voiceId,
            @Query("lang") String lang,
            @Body WeChatAddVoiceTorecoForTextReq req);

    /**
     * 获取语音识别结果
     * 接口英文名：queryRecoResultForText
     * 本接口用于查询语音转文字结果
     */
    @POST("cgi-bin/media/voice/queryrecoresultfortext")
    WeChatQueryRecoResultForTextResp queryRecoResultForText(
            @Query("voice_id") String voiceId,
            @Query("lang") String lang);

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

    class WeChatTranslateContentReq {
        /**
         * 源内容(utf8格式，最大600Byte)
         */
        @JsonProperty("content")
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    class WeChatTranslateContentResp extends WeChatBaseResp {
        /**
         * 原文内容
         */
        @JsonProperty("from_content")
        private String fromContent;
        /**
         * 译文内容
         */
        @JsonProperty("to_content")
        private String toContent;

        public String getFromContent() {
            return fromContent;
        }

        public void setFromContent(String fromContent) {
            this.fromContent = fromContent;
        }

        public String getToContent() {
            return toContent;
        }

        public void setToContent(String toContent) {
            this.toContent = toContent;
        }
    }

    class WeChatAddVoiceTorecoForTextReq {
        /**
         * 语音内容
         */
        @JsonProperty("media")
        private String media;

        public String getMedia() {
            return media;
        }

        public void setMedia(String media) {
            this.media = media;
        }
    }

    class WeChatAddVoiceTorecoForTextResp extends WeChatBaseResp {
    }

    class WeChatQueryRecoResultForTextResp extends WeChatBaseResp {
        /**
         * 识别结果
         */
        @JsonProperty("result")
        private String result;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }
    }
}
