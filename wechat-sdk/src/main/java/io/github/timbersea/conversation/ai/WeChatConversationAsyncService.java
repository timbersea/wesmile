package io.github.timbersea.conversation.ai;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

import java.util.Map;

/**
 * 微信对话开放平台 - 异步任务接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md">https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md</a>
 * <p>
 * 域名：<a href="https://openaiapi.weixin.qq.com">https://openaiapi.weixin.qq.com</a> ，鉴权走请求头（X-OPENAI-TOKEN / X-APPID、request_id、timestamp、nonce、sign）。
 *
 * @author auto-gen
 */
public interface WeChatConversationAsyncService {

    /**
     * 异步任务查询
     * 请求方法：POST /v2/async/fetch
     * 通过一个 task_id，查询该任务的执行状态。
     *
     * @param headers 公共请求头，至少包含 X-OPENAI-TOKEN、request_id、timestamp、nonce、sign
     * @param req     请求参数
     */
    @POST("v2/async/fetch")
    WeChatFetchResp fetch(@HeaderMap Map<String, String> headers,
                          @Body WeChatFetchReq req);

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
     * 异步任务查询 请求参数
     */
    class WeChatFetchReq {
        /**
         * 任务 ID
         * 必填：是
         */
        @JsonProperty("task_id")
        private String taskId;

        public String getTaskId() {
            return taskId;
        }

        public void setTaskId(String taskId) {
            this.taskId = taskId;
        }
    }

    /**
     * 异步任务查询 响应
     */
    class WeChatFetchResp extends WeChatBaseResp {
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
             * 1 进行中， 2 成功， 3 失败
             */
            @JsonProperty("state")
            private Integer state;
            /**
             * 错误信息
             */
            @JsonProperty("msg")
            private String msg;
            /**
             * 进度,百分比
             */
            @JsonProperty("progress")
            private Integer progress;
            /**
             * 任务开始时间
             */
            @JsonProperty("start")
            private Long start;
            /**
             * 任务结束时间
             */
            @JsonProperty("end")
            private Long end;
            /**
             * 导出任务的下载链接
             */
            @JsonProperty("url")
            private String url;
            /**
             * 导入 bot 时候成功的技能名字和 ID 映射表
             * 说明：文档标注为 map，实际返回示例为数组，结构见官方文档，故用 Object 承接
             */
            @JsonProperty("success_skill_info")
            private Object successSkillInfo;

            public Integer getState() {
                return state;
            }

            public void setState(Integer state) {
                this.state = state;
            }

            public String getMsg() {
                return msg;
            }

            public void setMsg(String msg) {
                this.msg = msg;
            }

            public Integer getProgress() {
                return progress;
            }

            public void setProgress(Integer progress) {
                this.progress = progress;
            }

            public Long getStart() {
                return start;
            }

            public void setStart(Long start) {
                this.start = start;
            }

            public Long getEnd() {
                return end;
            }

            public void setEnd(Long end) {
                this.end = end;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }

            public Object getSuccessSkillInfo() {
                return successSkillInfo;
            }

            public void setSuccessSkillInfo(Object successSkillInfo) {
                this.successSkillInfo = successSkillInfo;
            }
        }
    }
}
