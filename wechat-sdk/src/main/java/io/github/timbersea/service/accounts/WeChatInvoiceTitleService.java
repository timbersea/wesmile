package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * 公众号服务平台 - 极速开发票接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatInvoiceTitleService {

    /**
     * 录入抬头到用户微信
     * 接口英文名：invoicebizgetusertitleurl
     * 本接口用于获取添加存储发票抬头信息的链接，需将返回链接发送给用户确认
     */
    @POST("card/invoice/biz/getusertitleurl")
    WeChatInvoicebizgetusertitleurlResp invoicebizgetusertitleurl(
            @Body WeChatInvoicebizgetusertitleurlReq req);

    /**
     * 获取商户专属抬头链接
     * 接口英文名：invoicebizgetselecttitleurl
     * 本接口用于获取商户专属二维码链接用于用户选择抬头，需将链接转为二维码展示
     */
    @POST("card/invoice/biz/getselecttitleurl")
    WeChatInvoicebizgetselecttitleurlResp invoicebizgetselecttitleurl(
            @Body WeChatInvoicebizgetselecttitleurlReq req);

    /**
     * 解析扫描的抬头二维码
     * 接口英文名：invoicescantitle
     * 商户扫用户“我的—个人信息—我的发票抬头”里面的抬头二维码后，通过调用本接口，可以获取用户抬头信息。
     */
    @POST("card/invoice/scantitle")
    WeChatInvoicescantitleResp invoicescantitle(
            @Body WeChatInvoicescantitleReq req);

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

    class WeChatInvoicebizgetusertitleurlReq {
        /**
         * 发票抬头，user_fill为0时必填
         * 非必填
         */
        @JsonProperty("title")
        private String title;
        /**
         * 联系方式，必须是数字或“-”
         * 非必填
         */
        @JsonProperty("phone")
        private String phone;
        /**
         * 税号，必须是15-20位数字或者英文字母
         * 非必填
         */
        @JsonProperty("tax_no")
        private String taxNo;
        /**
         * 地址
         * 非必填
         */
        @JsonProperty("addr")
        private String addr;
        /**
         * 银行类型
         * 非必填
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 银行号码
         * 非必填
         */
        @JsonProperty("bank_no")
        private String bankNo;
        /**
         * 0:企业设置的抬头，1:用户自己填写抬头
         * 非必填
         */
        @JsonProperty("user_fill")
        private Integer userFill;
        /**
         * 开票码
         * 非必填
         */
        @JsonProperty("out_title_id")
        private String outTitleId;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getTaxNo() {
            return taxNo;
        }

        public void setTaxNo(String taxNo) {
            this.taxNo = taxNo;
        }

        public String getAddr() {
            return addr;
        }

        public void setAddr(String addr) {
            this.addr = addr;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getBankNo() {
            return bankNo;
        }

        public void setBankNo(String bankNo) {
            this.bankNo = bankNo;
        }

        public Integer getUserFill() {
            return userFill;
        }

        public void setUserFill(Integer userFill) {
            this.userFill = userFill;
        }

        public String getOutTitleId() {
            return outTitleId;
        }

        public void setOutTitleId(String outTitleId) {
            this.outTitleId = outTitleId;
        }
    }

    class WeChatInvoicebizgetusertitleurlResp extends WeChatBaseResp {
        /**
         * 用户确认链接
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatInvoicebizgetselecttitleurlReq {
        /**
         * 附加字段，用户提交发票时会发给商户
         * 非必填
         */
        @JsonProperty("attach")
        private String attach;
        /**
         * 将商户名称显示给用户看
         * 非必填
         */
        @JsonProperty("biz_name")
        private String bizName;

        public String getAttach() {
            return attach;
        }

        public void setAttach(String attach) {
            this.attach = attach;
        }

        public String getBizName() {
            return bizName;
        }

        public void setBizName(String bizName) {
            this.bizName = bizName;
        }
    }

    class WeChatInvoicebizgetselecttitleurlResp extends WeChatBaseResp {
        /**
         * 专属抬头链接
         */
        @JsonProperty("url")
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    class WeChatInvoicescantitleReq {
        /**
         * 扫码获取的原始数据
         */
        @JsonProperty("scan_text")
        private String scanText;

        public String getScanText() {
            return scanText;
        }

        public void setScanText(String scanText) {
            this.scanText = scanText;
        }
    }

    class WeChatInvoicescantitleResp extends WeChatBaseResp {
        /**
         * 0-单位抬头，1-个人抬头
         */
        @JsonProperty("title_type")
        private Integer titleType;
        /**
         * 发票抬头
         */
        @JsonProperty("title")
        private String title;
        /**
         * 联系方式
         */
        @JsonProperty("phone")
        private String phone;
        /**
         * 税号
         */
        @JsonProperty("tax_no")
        private String taxNo;
        /**
         * 地址
         */
        @JsonProperty("addr")
        private String addr;
        /**
         * 银行类型
         */
        @JsonProperty("bank_type")
        private String bankType;
        /**
         * 银行号码
         */
        @JsonProperty("bank_no")
        private String bankNo;

        public Integer getTitleType() {
            return titleType;
        }

        public void setTitleType(Integer titleType) {
            this.titleType = titleType;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getTaxNo() {
            return taxNo;
        }

        public void setTaxNo(String taxNo) {
            this.taxNo = taxNo;
        }

        public String getAddr() {
            return addr;
        }

        public void setAddr(String addr) {
            this.addr = addr;
        }

        public String getBankType() {
            return bankType;
        }

        public void setBankType(String bankType) {
            this.bankType = bankType;
        }

        public String getBankNo() {
            return bankNo;
        }

        public void setBankNo(String bankNo) {
            this.bankNo = bankNo;
        }
    }
}
