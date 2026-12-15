package io.github.timbersea.conversation.ai;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

import java.util.List;
import java.util.Map;

/**
 * 微信对话开放平台 - 机器人管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md">https://developers.weixin.qq.com/doc/aispeech/confapi/dialog/token.md</a>
 * <p>
 * 包含机器人导入/覆盖、机器人发布、查询发布进度、调用智能对话四个接口。
 * 域名：<a href="https://openaiapi.weixin.qq.com">https://openaiapi.weixin.qq.com</a> ，鉴权走请求头（X-APPID / X-OPENAI-TOKEN、request_id、timestamp、nonce、sign）。
 *
 * @author auto-gen
 */
public interface WeChatConversationBotService {

    /**
     * 机器人简单问答 Json 导入
     * 请求方法：POST /v2/bot/import/json
     * 从 Json 批量导入机器人的所有简单问答技能配置。接口会返回 task_id，可通过调用「异步任务查询」接口查询导入结果。
     *
     * @param headers 公共请求头，至少包含 X-OPENAI-TOKEN、request_id、timestamp、nonce、sign
     * @param req     请求参数
     */
    @POST("v2/bot/import/json")
    WeChatImportJsonResp importJson(@HeaderMap Map<String, String> headers,
                                    @Body WeChatImportJsonReq req);

    /**
     * 发布
     * 请求方法：POST /v2/bot/publish
     * 将机器人 Bot 发布到线上。发布进度请调用「查询机器人发布进度」接口，传入 env=online 查询发布到线上的进度。
     *
     * @param headers 公共请求头，至少包含 X-OPENAI-TOKEN、request_id、timestamp、nonce、sign
     */
    @POST("v2/bot/publish")
    WeChatPublishResp publish(@HeaderMap Map<String, String> headers);

    /**
     * 查询机器人发布进度
     * 请求方法：POST /v2/bot/effective_progress
     * 通过 env 查询机器人发布进度。
     *
     * @param headers 公共请求头，至少包含 X-OPENAI-TOKEN、request_id、timestamp、nonce、sign
     * @param req     请求参数
     */
    @POST("v2/bot/effective_progress")
    WeChatEffectiveProgressResp effectiveProgress(@HeaderMap Map<String, String> headers,
                                                  @Body WeChatEffectiveProgressReq req);

    /**
     * 调用智能对话
     * 请求方法：POST /v2/bot/query
     * 调用机器人的智能对话功能。该接口传输数据敏感，需要额外使用 AESKey 做 AES CBC 加解密，
     * 请求体与响应体都是密文，示例见官方文档。
     *
     * @param headers 公共请求头，至少包含 X-OPENAI-TOKEN、request_id、timestamp、nonce、sign
     * @param req     请求参数（未加密的原始结构，实际发送前需按文档加密）
     */
    @POST("v2/bot/query")
    WeChatQueryResp query(@HeaderMap Map<String, String> headers,
                          @Body WeChatQueryReq req);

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
     * 机器人简单问答 Json 导入 请求参数
     */
    class WeChatImportJsonReq {
        /**
         * 0:导入+覆盖(已存在的) 1:覆盖(先删除原来所有，再导入)
         */
        @JsonProperty("mode")
        private Integer mode;
        /**
         * 技能意图列表
         * 说明：是一个数组，支持在一次请求中批量导入多条意图；同一个 skill 下可以包含多条不同的 intent。
         */
        @JsonProperty("data")
        private List<SkillData> data;

        public Integer getMode() {
            return mode;
        }

        public void setMode(Integer mode) {
            this.mode = mode;
        }

        public List<SkillData> getData() {
            return data;
        }

        public void setData(List<SkillData> data) {
            this.data = data;
        }
    }

    /**
     * 导入的技能意图条目
     */
    class SkillData {
        /**
         * 技能名称，分类
         */
        @JsonProperty("skill")
        private String skill;
        /**
         * 意图名称（标准问法）
         */
        @JsonProperty("intent")
        private String intent;
        /**
         * 是否关闭(禁用)
         */
        @JsonProperty("disable")
        private Boolean disable;
        /**
         * 问题（相似问法列表，用于扩展该意图的匹配范围）
         */
        @JsonProperty("questions")
        private List<String> questions;
        /**
         * 回答（可配置多个，由 answer_mode 控制回复策略）
         */
        @JsonProperty("answers")
        private List<String> answers;
        /**
         * 回答模式。0:随机回复（默认）1:全部回复
         */
        @JsonProperty("answer_mode")
        private Integer answerMode;
        /**
         * 为 true 时禁止推荐
         */
        @JsonProperty("disable_rec")
        private Boolean disableRec;

        public String getSkill() {
            return skill;
        }

        public void setSkill(String skill) {
            this.skill = skill;
        }

        public String getIntent() {
            return intent;
        }

        public void setIntent(String intent) {
            this.intent = intent;
        }

        public Boolean getDisable() {
            return disable;
        }

        public void setDisable(Boolean disable) {
            this.disable = disable;
        }

        public List<String> getQuestions() {
            return questions;
        }

        public void setQuestions(List<String> questions) {
            this.questions = questions;
        }

        public List<String> getAnswers() {
            return answers;
        }

        public void setAnswers(List<String> answers) {
            this.answers = answers;
        }

        public Integer getAnswerMode() {
            return answerMode;
        }

        public void setAnswerMode(Integer answerMode) {
            this.answerMode = answerMode;
        }

        public Boolean getDisableRec() {
            return disableRec;
        }

        public void setDisableRec(Boolean disableRec) {
            this.disableRec = disableRec;
        }
    }

    /**
     * 机器人简单问答 Json 导入 响应
     */
    class WeChatImportJsonResp extends WeChatBaseResp {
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
             * 异步任务 ID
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
    }

    /**
     * 发布 响应
     */
    class WeChatPublishResp extends WeChatBaseResp {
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
             * 异步任务 ID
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
    }

    /**
     * 查询机器人发布进度 请求参数
     */
    class WeChatEffectiveProgressReq {
        /**
         * 查询环境（online 正式环境，debug 调试环境）
         * 必填：是
         */
        @JsonProperty("env")
        private String env;

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }
    }

    /**
     * 查询机器人发布进度 响应
     */
    class WeChatEffectiveProgressResp extends WeChatBaseResp {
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
             * 任务开始时间
             */
            @JsonProperty("end_time")
            private String endTime;
            /**
             * 进度,百分比
             */
            @JsonProperty("progress")
            private Integer progress;
            /**
             * 1 成功， 2 失败，3 发布中
             */
            @JsonProperty("status")
            private Integer status;

            public String getEndTime() {
                return endTime;
            }

            public void setEndTime(String endTime) {
                this.endTime = endTime;
            }

            public Integer getProgress() {
                return progress;
            }

            public void setProgress(Integer progress) {
                this.progress = progress;
            }

            public Integer getStatus() {
                return status;
            }

            public void setStatus(Integer status) {
                this.status = status;
            }
        }
    }

    /**
     * 调用智能对话 请求参数
     */
    class WeChatQueryReq {
        /**
         * 用户发送的消息
         */
        @JsonProperty("query")
        private String query;
        /**
         * 默认是 online, debug 是测试环境, online 是线上环境
         */
        @JsonProperty("env")
        private String env;
        /**
         * 限定技能命中范围 比如：["技能 1"]，只匹配命中“技能 1”中的所有问答内容
         */
        @JsonProperty("first_priority_skills")
        private List<String> firstPrioritySkills;
        /**
         * 限定技能命中范围 比如：["技能 2"]，只匹配命中“技能 2”中的所有问答内容,比 first_priority_skills 命中优先级低
         */
        @JsonProperty("second_priority_skills")
        private List<String> secondPrioritySkills;
        /**
         * 用户昵称
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 用户头像
         */
        @JsonProperty("avatar")
        private String avatar;
        /**
         * 用户 ID(可以是任何值)
         */
        @JsonProperty("userid")
        private String userid;

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }

        public String getEnv() {
            return env;
        }

        public void setEnv(String env) {
            this.env = env;
        }

        public List<String> getFirstPrioritySkills() {
            return firstPrioritySkills;
        }

        public void setFirstPrioritySkills(List<String> firstPrioritySkills) {
            this.firstPrioritySkills = firstPrioritySkills;
        }

        public List<String> getSecondPrioritySkills() {
            return secondPrioritySkills;
        }

        public void setSecondPrioritySkills(List<String> secondPrioritySkills) {
            this.secondPrioritySkills = secondPrioritySkills;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getUserid() {
            return userid;
        }

        public void setUserid(String userid) {
            this.userid = userid;
        }
    }

    /**
     * 调用智能对话 响应
     */
    class WeChatQueryResp extends WeChatBaseResp {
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
             * 命中的回答
             * 说明：除文本外，其他类型回答的 answer 是 JSON 字符串，JSON.parse 后可查看具体结构
             */
            @JsonProperty("answer")
            private String answer;
            /**
             * 回答的类型
             */
            @JsonProperty("answer_type")
            private String answerType;
            /**
             * 技能名
             */
            @JsonProperty("skill_name")
            private String skillName;
            /**
             * 意图名
             */
            @JsonProperty("intent_name")
            private String intentName;
            /**
             * 消息 id
             */
            @JsonProperty("msg_id")
            private String msgId;
            /**
             * 推荐问题列表 (有推荐时才出现该字段)
             */
            @JsonProperty("options")
            private List<Option> options;
            /**
             * 机器人回复的状态, 可能的数值：FAQ、NOMATCH、CONTEXT_FAQ、GENERAL_FAQ、FAQ_RECOMMEND
             */
            @JsonProperty("status")
            private String status;
            /**
             * 槽位数据
             */
            @JsonProperty("slots")
            private List<SlotDetail> slots;

            public String getAnswer() {
                return answer;
            }

            public void setAnswer(String answer) {
                this.answer = answer;
            }

            public String getAnswerType() {
                return answerType;
            }

            public void setAnswerType(String answerType) {
                this.answerType = answerType;
            }

            public String getSkillName() {
                return skillName;
            }

            public void setSkillName(String skillName) {
                this.skillName = skillName;
            }

            public String getIntentName() {
                return intentName;
            }

            public void setIntentName(String intentName) {
                this.intentName = intentName;
            }

            public String getMsgId() {
                return msgId;
            }

            public void setMsgId(String msgId) {
                this.msgId = msgId;
            }

            public List<Option> getOptions() {
                return options;
            }

            public void setOptions(List<Option> options) {
                this.options = options;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public List<SlotDetail> getSlots() {
                return slots;
            }

            public void setSlots(List<SlotDetail> slots) {
                this.slots = slots;
            }
        }
    }

    /**
     * 推荐问题
     */
    class Option {
        /**
         * 推荐的分类
         */
        @JsonProperty("ans_node_name")
        private String ansNodeName;
        /**
         * 推荐标准问题
         */
        @JsonProperty("title")
        private String title;
        /**
         * 推荐回答
         */
        @JsonProperty("answer")
        private String answer;
        /**
         * 推荐信息指数
         */
        @JsonProperty("confidence")
        private Float confidence;

        public String getAnsNodeName() {
            return ansNodeName;
        }

        public void setAnsNodeName(String ansNodeName) {
            this.ansNodeName = ansNodeName;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAnswer() {
            return answer;
        }

        public void setAnswer(String answer) {
            this.answer = answer;
        }

        public Float getConfidence() {
            return confidence;
        }

        public void setConfidence(Float confidence) {
            this.confidence = confidence;
        }
    }

    /**
     * 槽位数据
     */
    class SlotDetail {
        /**
         * 槽位名称
         */
        @JsonProperty("name")
        private String name;
        /**
         * 槽位值
         */
        @JsonProperty("value")
        private String value;
        /**
         * 归一化的值
         */
        @JsonProperty("norm")
        private String norm;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getNorm() {
            return norm;
        }

        public void setNorm(String norm) {
            this.norm = norm;
        }
    }
}
