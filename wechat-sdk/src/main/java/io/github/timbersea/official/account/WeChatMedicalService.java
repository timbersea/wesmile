package io.github.timbersea.official.account;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 微信就医助手接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/subscription/api/index.md">https://developers.weixin.qq.com/doc/subscription/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMedicalService {

    /**
     * 消息推送接口
     * 接口英文名：cityservice_sendchannelmsg
     * 用于下发就医助手消息，结合通用参数和不同子状态status参数组合实现各类业务消息推送，要获取所有status参数，请查看<a href="https://docs.qq.com/doc/DQXRyQURVdHJsaGJy">微信就医助手开发文档</a>。
     */
    @POST("cityservice/sendchannelmsg")
    WeChatCityserviceSendchannelmsgResp cityserviceSendchannelmsg(
            @Body WeChatCityserviceSendchannelmsgReq req);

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

    class WeChatCityserviceSendchannelmsgReqBusinessInfoRedirectPage {
        /**
         * 页面路径类型，如果有redirect_page字段需要填，则必填page_ty
         * pe; 否则不用填
         * 非必填
         */
        @JsonProperty("page_type")
        private String pageType;
        /**
         * 网页网址，page_type为web类型时必填，url需为业务域名
         * 非必填
         */
        @JsonProperty("url")
        private String url;
        /**
         * 小程序appid，page_type为小程序时必填，小程序类型时需与当前
         * 账号关联主体
         * 非必填
         */
        @JsonProperty("app_id")
        private String appId;
        /**
         * 小程序路径，page_type为小程序时必填
         * 非必填
         */
        @JsonProperty("fullpath")
        private String fullpath;

        public String getPageType() {
            return pageType;
        }

        public void setPageType(String pageType) {
            this.pageType = pageType;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getAppId() {
            return appId;
        }

        public void setAppId(String appId) {
            this.appId = appId;
        }

        public String getFullpath() {
            return fullpath;
        }

        public void setFullpath(String fullpath) {
            this.fullpath = fullpath;
        }
    }

    class WeChatCityserviceSendchannelmsgReqBusinessInfo {
        /**
         * 用户在该医院就诊卡号
         */
        @JsonProperty("pat_hospital_id")
        private String patHospitalId;
        /**
         * 用户姓名
         */
        @JsonProperty("pat_name")
        private String patName;
        /**
         * 医生姓名，如果暂无具体分配的医生，则填医生级别（如主治医生
         * ）
         * 非必填
         */
        @JsonProperty("doc_name")
        private String docName;
        /**
         * 科室名称，含楼栋楼层（如果有）
         */
        @JsonProperty("department_name")
        private String departmentName;
        /**
         * 科室位置
         * 非必填
         */
        @JsonProperty("department_location")
        private String departmentLocation;
        /**
         * 预约时间
         */
        @JsonProperty("appointment_time")
        private String appointmentTime;
        /**
         * 就医须知
         * 非必填
         */
        @JsonProperty("memo")
        private String memo;
        /**
         * 医院跳转页面信息
         * 非必填
         */
        @JsonProperty("redirect_page")
        private WeChatCityserviceSendchannelmsgReqBusinessInfoRedirectPage redirectPage;
        /**
         * 医院适老化页面的跳转信息
         * 非必填
         */
        @JsonProperty("elder_redirect_page")
        private Object elderRedirectPage;

        public String getPatHospitalId() {
            return patHospitalId;
        }

        public void setPatHospitalId(String patHospitalId) {
            this.patHospitalId = patHospitalId;
        }

        public String getPatName() {
            return patName;
        }

        public void setPatName(String patName) {
            this.patName = patName;
        }

        public String getDocName() {
            return docName;
        }

        public void setDocName(String docName) {
            this.docName = docName;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        public String getDepartmentLocation() {
            return departmentLocation;
        }

        public void setDepartmentLocation(String departmentLocation) {
            this.departmentLocation = departmentLocation;
        }

        public String getAppointmentTime() {
            return appointmentTime;
        }

        public void setAppointmentTime(String appointmentTime) {
            this.appointmentTime = appointmentTime;
        }

        public String getMemo() {
            return memo;
        }

        public void setMemo(String memo) {
            this.memo = memo;
        }

        public WeChatCityserviceSendchannelmsgReqBusinessInfoRedirectPage getRedirectPage() {
            return redirectPage;
        }

        public void setRedirectPage(WeChatCityserviceSendchannelmsgReqBusinessInfoRedirectPage redirectPage) {
            this.redirectPage = redirectPage;
        }

        public Object getElderRedirectPage() {
            return elderRedirectPage;
        }

        public void setElderRedirectPage(Object elderRedirectPage) {
            this.elderRedirectPage = elderRedirectPage;
        }
    }

    class WeChatCityserviceSendchannelmsgReq {
        /**
         * 消息子状态(如：1501001-预约挂号成功通知)
         */
        @JsonProperty("status")
        private Integer status;
        /**
         * 用户openid(公众号/小程序)
         */
        @JsonProperty("open_id")
        private String openId;
        /**
         * 业务方生成的唯一订单ID
         */
        @JsonProperty("order_id")
        private String orderId;
        /**
         * 消息唯一标识(需保证同用户同order_id下唯一)
         */
        @JsonProperty("msg_id")
        private String msgId;
        /**
         * 公众号appid(需开通就医助手)
         */
        @JsonProperty("app_id")
        private String appId;
        /**
         * 固定值150
         */
        @JsonProperty("business_id")
        private Integer businessId;
        /**
         * 业务字段(不同status对应不同结构)
         * 非必填
         */
        @JsonProperty("business_info")
        private WeChatCityserviceSendchannelmsgReqBusinessInfo businessInfo;

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getOpenId() {
            return openId;
        }

        public void setOpenId(String openId) {
            this.openId = openId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getMsgId() {
            return msgId;
        }

        public void setMsgId(String msgId) {
            this.msgId = msgId;
        }

        public String getAppId() {
            return appId;
        }

        public void setAppId(String appId) {
            this.appId = appId;
        }

        public Integer getBusinessId() {
            return businessId;
        }

        public void setBusinessId(Integer businessId) {
            this.businessId = businessId;
        }

        public WeChatCityserviceSendchannelmsgReqBusinessInfo getBusinessInfo() {
            return businessInfo;
        }

        public void setBusinessInfo(WeChatCityserviceSendchannelmsgReqBusinessInfo businessInfo) {
            this.businessInfo = businessInfo;
        }
    }

    class WeChatCityserviceSendchannelmsgResp extends WeChatBaseResp {
    }
}
