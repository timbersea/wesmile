package io.github.timbersea.service.accounts;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 公众号服务平台 - 微信“一物一码”接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/service/api/index.md">https://developers.weixin.qq.com/doc/service/api/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatOneCodeService {

    /**
     * 查询二维码申请单接口
     * 接口英文名：intp_marketcode_applycodequery
     * 查询二维码申请单状态及详细信息
     */
    @POST("intp/marketcode/applycodequery")
    WeChatIntpMarketcodeApplycodequeryResp intpMarketcodeApplycodequery(
            @Body WeChatIntpMarketcodeApplycodequeryReq req);

    /**
     * 下载二维码包接口
     * 接口英文名：intp_marketcode_applycodedownload
     * 下载生成的二维码数据包
     */
    @POST("intp/marketcode/applycodedownload")
    WeChatIntpMarketcodeApplycodedownloadResp intpMarketcodeApplycodedownload(
            @Body WeChatIntpMarketcodeApplycodedownloadReq req);

    /**
     * 激活二维码接口
     * 接口英文名：intp_marketcode_codeactive
     * 激活指定范围的二维码用于实际营销活动
     */
    @POST("intp/marketcode/codeactive")
    WeChatIntpMarketcodeCodeactiveResp intpMarketcodeCodeactive(
            @Body WeChatIntpMarketcodeCodeactiveReq req);

    /**
     * 查询二维码激活状态接口
     * 接口英文名：intp_marketcode_codeactivequery
     * 查询二维码激活状态及关联信息
     */
    @POST("intp/marketcode/codeactivequery")
    WeChatIntpMarketcodeCodeactivequeryResp intpMarketcodeCodeactivequery(
            @Body WeChatIntpMarketcodeCodeactivequeryReq req);

    /**
     * CODE_TICKET换CODE接口
     * 接口英文名：intp_marketcode_tickettocode
     * 将用户扫码获得的临时票据转换为正式营销码
     */
    @POST("intp/marketcode/tickettocode")
    WeChatIntpMarketcodeTickettocodeResp intpMarketcodeTickettocode(
            @Body WeChatIntpMarketcodeTickettocodeReq req);

    /**
     * 申请二维码接口
     * 接口英文名：intp_marketcode_applycode
     * 申请二维码接口用于批量生成指定数量的营销码
     */
    @POST("intp/marketcode/applycode")
    WeChatIntpMarketcodeApplycodeResp intpMarketcodeApplycode(
            @Body WeChatIntpMarketcodeApplycodeReq req);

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

    class WeChatIntpMarketcodeApplycodequeryReq {
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 外部单号，相同isv_application_id视为同一申请单
         */
        @JsonProperty("isv_application_id")
        private String isvApplicationId;

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public String getIsvApplicationId() {
            return isvApplicationId;
        }

        public void setIsvApplicationId(String isvApplicationId) {
            this.isvApplicationId = isvApplicationId;
        }
    }

    class WeChatIntpMarketcodeApplycodequeryRespCodeGenerateList {
        /**
         * 开始位置
         */
        @JsonProperty("code_start")
        private Integer codeStart;
        /**
         * 结束位置
         */
        @JsonProperty("code_end")
        private Integer codeEnd;

        public Integer getCodeStart() {
            return codeStart;
        }

        public void setCodeStart(Integer codeStart) {
            this.codeStart = codeStart;
        }

        public Integer getCodeEnd() {
            return codeEnd;
        }

        public void setCodeEnd(Integer codeEnd) {
            this.codeEnd = codeEnd;
        }
    }

    class WeChatIntpMarketcodeApplycodequeryResp extends WeChatBaseResp {
        /**
         * 申请单状态
         */
        @JsonProperty("status")
        private String status;
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 外部单号，相同isv_application_id视为同一申请单
         */
        @JsonProperty("isv_application_id")
        private String isvApplicationId;
        /**
         * 二维码信息
         */
        @JsonProperty("code_generate_list")
        private List<WeChatIntpMarketcodeApplycodequeryRespCodeGenerateList> codeGenerateList;
        /**
         * 创建时间
         */
        @JsonProperty("create_time")
        private Integer createTime;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public String getIsvApplicationId() {
            return isvApplicationId;
        }

        public void setIsvApplicationId(String isvApplicationId) {
            this.isvApplicationId = isvApplicationId;
        }

        public List<WeChatIntpMarketcodeApplycodequeryRespCodeGenerateList> getCodeGenerateList() {
            return codeGenerateList;
        }

        public void setCodeGenerateList(List<WeChatIntpMarketcodeApplycodequeryRespCodeGenerateList> codeGenerateList) {
            this.codeGenerateList = codeGenerateList;
        }

        public Integer getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Integer createTime) {
            this.createTime = createTime;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }
    }

    class WeChatIntpMarketcodeApplycodedownloadReq {
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 开始位置，来自查询二维码申请接口
         */
        @JsonProperty("code_start")
        private Integer codeStart;
        /**
         * 结束位置，来自查询二维码申请接口
         */
        @JsonProperty("code_end")
        private Integer codeEnd;

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public Integer getCodeStart() {
            return codeStart;
        }

        public void setCodeStart(Integer codeStart) {
            this.codeStart = codeStart;
        }

        public Integer getCodeEnd() {
            return codeEnd;
        }

        public void setCodeEnd(Integer codeEnd) {
            this.codeEnd = codeEnd;
        }
    }

    class WeChatIntpMarketcodeApplycodedownloadResp extends WeChatBaseResp {
        /**
         * 文件buffer，需要先base64 decode，再做解密操作（解密参见3.1
         * ）
         */
        @JsonProperty("buffer")
        private String buffer;

        public String getBuffer() {
            return buffer;
        }

        public void setBuffer(String buffer) {
            this.buffer = buffer;
        }
    }

    class WeChatIntpMarketcodeCodeactiveReq {
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 活动名称,数据分析活动区分依据，请规范命名
         */
        @JsonProperty("activity_name")
        private String activityName;
        /**
         * 商品品牌,数据分析品牌区分依据，请规范命名
         */
        @JsonProperty("product_brand")
        private String productBrand;
        /**
         * 商品标题,数据分析商品区分依据，请规范命名
         */
        @JsonProperty("product_title")
        private String productTitle;
        /**
         * 商品条码,EAN商品条码，请规范填写
         */
        @JsonProperty("product_code")
        private String productCode;
        /**
         * 小程序的appid,扫码跳转小程序的appid
         */
        @JsonProperty("wxa_appid")
        private String wxaAppid;
        /**
         * 小程序的path,扫码跳转小程序的path
         */
        @JsonProperty("wxa_path")
        private String wxaPath;
        /**
         * 小程序版本,默认为0正式版，开发版为1，体验版为2
         * 非必填
         */
        @JsonProperty("wxa_type")
        private Integer wxaType;
        /**
         * 激活码段的起始位,如0（包含该值）
         */
        @JsonProperty("code_start")
        private Integer codeStart;
        /**
         * 激活码段的结束位,如9999（包含该值）
         */
        @JsonProperty("code_end")
        private Integer codeEnd;

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public String getActivityName() {
            return activityName;
        }

        public void setActivityName(String activityName) {
            this.activityName = activityName;
        }

        public String getProductBrand() {
            return productBrand;
        }

        public void setProductBrand(String productBrand) {
            this.productBrand = productBrand;
        }

        public String getProductTitle() {
            return productTitle;
        }

        public void setProductTitle(String productTitle) {
            this.productTitle = productTitle;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public String getWxaAppid() {
            return wxaAppid;
        }

        public void setWxaAppid(String wxaAppid) {
            this.wxaAppid = wxaAppid;
        }

        public String getWxaPath() {
            return wxaPath;
        }

        public void setWxaPath(String wxaPath) {
            this.wxaPath = wxaPath;
        }

        public Integer getWxaType() {
            return wxaType;
        }

        public void setWxaType(Integer wxaType) {
            this.wxaType = wxaType;
        }

        public Integer getCodeStart() {
            return codeStart;
        }

        public void setCodeStart(Integer codeStart) {
            this.codeStart = codeStart;
        }

        public Integer getCodeEnd() {
            return codeEnd;
        }

        public void setCodeEnd(Integer codeEnd) {
            this.codeEnd = codeEnd;
        }
    }

    class WeChatIntpMarketcodeCodeactiveResp extends WeChatBaseResp {
    }

    class WeChatIntpMarketcodeCodeactivequeryReq {
        /**
         * 申请单号
         * 非必填
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 该码在批次中的偏移量,传入application_id时必填
         * 非必填
         */
        @JsonProperty("code_index")
        private Integer codeIndex;
        /**
         * 28位普通码字符,code与code_url二选一
         * 非必填
         */
        @JsonProperty("code_url")
        private String codeUrl;
        /**
         * 九位的字符串原始码,code与code_url二选一
         * 非必填
         */
        @JsonProperty("code")
        private String code;

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public Integer getCodeIndex() {
            return codeIndex;
        }

        public void setCodeIndex(Integer codeIndex) {
            this.codeIndex = codeIndex;
        }

        public String getCodeUrl() {
            return codeUrl;
        }

        public void setCodeUrl(String codeUrl) {
            this.codeUrl = codeUrl;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }
    }

    class WeChatIntpMarketcodeCodeactivequeryResp extends WeChatBaseResp {
        /**
         * 原始码,返回原始码数据，并返回对应的激活信息
         */
        @JsonProperty("code")
        private String code;
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 外部单号
         */
        @JsonProperty("isv_application_id")
        private String isvApplicationId;
        /**
         * 活动名称
         */
        @JsonProperty("activity_name")
        private String activityName;
        /**
         * 商品品牌
         */
        @JsonProperty("product_brand")
        private String productBrand;
        /**
         * 商品标题
         */
        @JsonProperty("product_title")
        private String productTitle;
        /**
         * 小程序的appid
         */
        @JsonProperty("wxa_appid")
        private String wxaAppid;
        /**
         * 小程序的path
         */
        @JsonProperty("wxa_path")
        private String wxaPath;
        /**
         * 小程序版本
         */
        @JsonProperty("wxa_type")
        private Integer wxaType;
        /**
         * 激活码段的起始位,如0（包含该值）
         */
        @JsonProperty("code_start")
        private Integer codeStart;
        /**
         * 激活码段的结束位,如9999（包含该值）
         */
        @JsonProperty("code_end")
        private Integer codeEnd;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public String getIsvApplicationId() {
            return isvApplicationId;
        }

        public void setIsvApplicationId(String isvApplicationId) {
            this.isvApplicationId = isvApplicationId;
        }

        public String getActivityName() {
            return activityName;
        }

        public void setActivityName(String activityName) {
            this.activityName = activityName;
        }

        public String getProductBrand() {
            return productBrand;
        }

        public void setProductBrand(String productBrand) {
            this.productBrand = productBrand;
        }

        public String getProductTitle() {
            return productTitle;
        }

        public void setProductTitle(String productTitle) {
            this.productTitle = productTitle;
        }

        public String getWxaAppid() {
            return wxaAppid;
        }

        public void setWxaAppid(String wxaAppid) {
            this.wxaAppid = wxaAppid;
        }

        public String getWxaPath() {
            return wxaPath;
        }

        public void setWxaPath(String wxaPath) {
            this.wxaPath = wxaPath;
        }

        public Integer getWxaType() {
            return wxaType;
        }

        public void setWxaType(Integer wxaType) {
            this.wxaType = wxaType;
        }

        public Integer getCodeStart() {
            return codeStart;
        }

        public void setCodeStart(Integer codeStart) {
            this.codeStart = codeStart;
        }

        public Integer getCodeEnd() {
            return codeEnd;
        }

        public void setCodeEnd(Integer codeEnd) {
            this.codeEnd = codeEnd;
        }
    }

    class WeChatIntpMarketcodeTickettocodeReq {
        /**
         * 用户的openid
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 跳转时带上的code_ticket参数
         */
        @JsonProperty("code_ticket")
        private String codeTicket;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getCodeTicket() {
            return codeTicket;
        }

        public void setCodeTicket(String codeTicket) {
            this.codeTicket = codeTicket;
        }
    }

    class WeChatIntpMarketcodeTickettocodeResp extends WeChatBaseResp {
        /**
         * 原始码,返回原始码数据，并返回对应的激活信息
         */
        @JsonProperty("code")
        private String code;
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;
        /**
         * 外部单号
         */
        @JsonProperty("isv_application_id")
        private String isvApplicationId;
        /**
         * 活动名称
         */
        @JsonProperty("activity_name")
        private String activityName;
        /**
         * 商品品牌
         */
        @JsonProperty("product_brand")
        private String productBrand;
        /**
         * 商品标题
         */
        @JsonProperty("product_title")
        private String productTitle;
        /**
         * 小程序的appid
         */
        @JsonProperty("wxa_appid")
        private String wxaAppid;
        /**
         * 小程序的path
         */
        @JsonProperty("wxa_path")
        private String wxaPath;
        /**
         * 激活码段的起始位,如0（包含该值）
         */
        @JsonProperty("code_start")
        private Integer codeStart;
        /**
         * 激活码段的结束位,如9999（包含该值）
         */
        @JsonProperty("code_end")
        private Integer codeEnd;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }

        public String getIsvApplicationId() {
            return isvApplicationId;
        }

        public void setIsvApplicationId(String isvApplicationId) {
            this.isvApplicationId = isvApplicationId;
        }

        public String getActivityName() {
            return activityName;
        }

        public void setActivityName(String activityName) {
            this.activityName = activityName;
        }

        public String getProductBrand() {
            return productBrand;
        }

        public void setProductBrand(String productBrand) {
            this.productBrand = productBrand;
        }

        public String getProductTitle() {
            return productTitle;
        }

        public void setProductTitle(String productTitle) {
            this.productTitle = productTitle;
        }

        public String getWxaAppid() {
            return wxaAppid;
        }

        public void setWxaAppid(String wxaAppid) {
            this.wxaAppid = wxaAppid;
        }

        public String getWxaPath() {
            return wxaPath;
        }

        public void setWxaPath(String wxaPath) {
            this.wxaPath = wxaPath;
        }

        public Integer getCodeStart() {
            return codeStart;
        }

        public void setCodeStart(Integer codeStart) {
            this.codeStart = codeStart;
        }

        public Integer getCodeEnd() {
            return codeEnd;
        }

        public void setCodeEnd(Integer codeEnd) {
            this.codeEnd = codeEnd;
        }
    }

    class WeChatIntpMarketcodeApplycodeReq {
        /**
         * 申请码的数量，≥10000，≤20000000，10000的整数倍
         */
        @JsonProperty("code_count")
        private Integer codeCount;
        /**
         * 外部单号，相同isv_application_id视为同一申请单
         */
        @JsonProperty("isv_application_id")
        private String isvApplicationId;

        public Integer getCodeCount() {
            return codeCount;
        }

        public void setCodeCount(Integer codeCount) {
            this.codeCount = codeCount;
        }

        public String getIsvApplicationId() {
            return isvApplicationId;
        }

        public void setIsvApplicationId(String isvApplicationId) {
            this.isvApplicationId = isvApplicationId;
        }
    }

    class WeChatIntpMarketcodeApplycodeResp extends WeChatBaseResp {
        /**
         * 申请单号
         */
        @JsonProperty("application_id")
        private Integer applicationId;

        public Integer getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(Integer applicationId) {
            this.applicationId = applicationId;
        }
    }
}
