package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 微信开放平台 - 注册个人小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatRegisterPersonalService {

    /**
     * 快速注册个人小程序
     * 接口英文名：fastRegisterPersonalMp
     * 本接口用于第三方快速注册个人小程序。 **注意** 1. 通过该接口注册的小程序不可绑定微信支付商户号 2.
     * 自2023年12月25日起，通过本接口新注册的账号默认为未认证状态，需完成认证后方可获得“被搜索、分享”能力，未认证不影响账号发布上架。如第三方开发者需为其发起认证，可通过[小程序认证提交]
     * (/doc/oplatform/openApi/miniprogram-management/weapp-wxverify/api_secwxaapi_wxaauth)
     * 提交申请。关于快速注册小程序的详细介绍以及使用步骤等请查看[快速注册个人小程序介绍](/doc/oplatform/Third-pa
     */
    @POST("wxa/component/fastregisterpersonalweapp")
    WeChatFastRegisterPersonalMpResp fastRegisterPersonalMp(
            @Query("action") String action,
            @Body WeChatFastRegisterPersonalMpReq req);

    /**
     * 快速注册个人升级版小程序
     * 接口英文名：fastregistertransactionweapp
     * **使用步骤** 1. 权限集准备：第三方平台需具有以下权限集。 注册小程序后会将如下权限集授权给第三方平台。 | 权限集 | 是否必填 | |--------|----------| | 18、开发管理与数据分析权限
     * | 必填 | | 30、小程序基本信息设置权限 | 必填 | | 76、违规和申诉管理权限 | 必填 | | 85、自定义版交易组件 | 必填 | 2.
     * 第三方收集用户微信openid外加第三方客服电话，方便商家与第三方联系（建议填写第三方客服电话）； 3. 平台向第三方下发用户身份验证url，链接有效期为 1 天 4. 信息收集完毕，验证通过后，即可创建个人交易小程序。第三方
     */
    @POST("wxa/component/fastregistertransactionweapp")
    WeChatFastregistertransactionweappResp fastregistertransactionweapp(
            @Query("action") String action,
            @Body WeChatFastregistertransactionweappReq req);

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

    class WeChatFastRegisterPersonalMpReq {
        /**
         * 个人用户名字
         */
        @JsonProperty("idname")
        private String idname;
        /**
         * 个人用户微信号
         */
        @JsonProperty("wxuser")
        private String wxuser;
        /**
         * 第三方联系电话
         * 非必填
         */
        @JsonProperty("component_phone")
        private String componentPhone;
        /**
         * 接口新旧版本标识，使用该新接口必须填true，不填则为false
         * 非必填
         */
        @JsonProperty("new_version")
        private Boolean newVersion;

        public String getIdname() {
            return idname;
        }

        public void setIdname(String idname) {
            this.idname = idname;
        }

        public String getWxuser() {
            return wxuser;
        }

        public void setWxuser(String wxuser) {
            this.wxuser = wxuser;
        }

        public String getComponentPhone() {
            return componentPhone;
        }

        public void setComponentPhone(String componentPhone) {
            this.componentPhone = componentPhone;
        }

        public Boolean getNewVersion() {
            return newVersion;
        }

        public void setNewVersion(Boolean newVersion) {
            this.newVersion = newVersion;
        }
    }

    class WeChatFastRegisterPersonalMpResp extends WeChatBaseResp {
        /**
         * 任务id，后面query查询需要用到
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 给用户扫码认证的验证url
         */
        @JsonProperty("authorize_url")
        private String authorizeUrl;
        /**
         * 任务的状态
         */
        @JsonProperty("status")
        private Integer status;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public String getAuthorizeUrl() {
            return authorizeUrl;
        }

        public void setAuthorizeUrl(String authorizeUrl) {
            this.authorizeUrl = authorizeUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    class WeChatFastregistertransactionweappReq {
        /**
         * 微信用户的openid（不是微信号） 获取openid的方法请查看用户
         * 管理、 微信网页开发-介绍、关于微信快速登录功能的说明
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 第三方联系电话
         */
        @JsonProperty("component_phone")
        private String componentPhone;
        /**
         * 接口新旧版本标识，使用该新接口必须填true，不填默认false
         * 非必填
         */
        @JsonProperty("new_version")
        private Boolean newVersion;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getComponentPhone() {
            return componentPhone;
        }

        public void setComponentPhone(String componentPhone) {
            this.componentPhone = componentPhone;
        }

        public Boolean getNewVersion() {
            return newVersion;
        }

        public void setNewVersion(Boolean newVersion) {
            this.newVersion = newVersion;
        }
    }

    class WeChatFastregistertransactionweappResp extends WeChatBaseResp {
        /**
         * 任务id，后面query查询需要用到
         */
        @JsonProperty("taskid")
        private String taskid;
        /**
         * 给用户扫码认证的验证url
         */
        @JsonProperty("authorize_url")
        private String authorizeUrl;
        /**
         * 任务的状态
         */
        @JsonProperty("status")
        private Integer status;

        public String getTaskid() {
            return taskid;
        }

        public void setTaskid(String taskid) {
            this.taskid = taskid;
        }

        public String getAuthorizeUrl() {
            return authorizeUrl;
        }

        public void setAuthorizeUrl(String authorizeUrl) {
            this.authorizeUrl = authorizeUrl;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }
}
