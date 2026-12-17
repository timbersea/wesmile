package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 小程序成员管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpMemberService {

    /**
     * 绑定体验者
     * 接口英文名：bindTester
     * 本接口用于将微信用户绑定为小程序体验成员。 第三方平台在帮助旗下授权的小程序[提交代码审核]
     * (/doc/oplatform/openApi/miniprogram-management/code-management/api_submitaudit)
     * 之前，可先让小程序用户体验，体验之前需要将个人微信号添加到该小程序的体验者名单中。
     */
    @POST("wxa/bind_tester")
    WeChatBindTesterResp bindTester(
            @Body WeChatBindTesterReq req);

    /**
     * 解除绑定体验者
     * 接口英文名：unbindTester
     * 调用本接口可以将特定微信用户从小程序的体验者列表中解绑
     */
    @POST("wxa/unbind_tester")
    WeChatUnbindTesterResp unbindTester(
            @Body WeChatUnbindTesterReq req);

    /**
     * 获取体验者列表
     * 接口英文名：getTester
     * 通过本接口可以获取小程序所有已绑定的体验者列表
     */
    @POST("wxa/memberauth")
    WeChatGetTesterResp getTester(
            @Body WeChatGetTesterReq req);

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

    class WeChatBindTesterReq {
        /**
         * 微信号
         */
        @JsonProperty("wechatid")
        private String wechatid;

        public String getWechatid() {
            return wechatid;
        }

        public void setWechatid(String wechatid) {
            this.wechatid = wechatid;
        }
    }

    class WeChatBindTesterResp extends WeChatBaseResp {
        /**
         * 人员对应的唯一字符串
         */
        @JsonProperty("userstr")
        private String userstr;

        public String getUserstr() {
            return userstr;
        }

        public void setUserstr(String userstr) {
            this.userstr = userstr;
        }
    }

    class WeChatUnbindTesterReq {
        /**
         * 微信号。 userstr 和 wechatid 填写其中一个即可
         * 非必填
         */
        @JsonProperty("wechatid")
        private String wechatid;
        /**
         * 人员对应的唯一字符串， 可通过getTester接口获取人员对应的字
         * 符串
         * 非必填
         */
        @JsonProperty("userstr")
        private String userstr;

        public String getWechatid() {
            return wechatid;
        }

        public void setWechatid(String wechatid) {
            this.wechatid = wechatid;
        }

        public String getUserstr() {
            return userstr;
        }

        public void setUserstr(String userstr) {
            this.userstr = userstr;
        }
    }

    class WeChatUnbindTesterResp extends WeChatBaseResp {
    }

    class WeChatGetTesterReq {
        /**
         * 填 "get_experiencer" 即可
         */
        @JsonProperty("action")
        private String action;

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }
    }

    class WeChatGetTesterRespMembers {
        /**
         * 人员对应的唯一字符串
         */
        @JsonProperty("userstr")
        private String userstr;

        public String getUserstr() {
            return userstr;
        }

        public void setUserstr(String userstr) {
            this.userstr = userstr;
        }
    }

    class WeChatGetTesterResp extends WeChatBaseResp {
        /**
         * 人员信息列表
         */
        @JsonProperty("members")
        private List<WeChatGetTesterRespMembers> members;

        public List<WeChatGetTesterRespMembers> getMembers() {
            return members;
        }

        public void setMembers(List<WeChatGetTesterRespMembers> members) {
            this.members = members;
        }
    }
}
