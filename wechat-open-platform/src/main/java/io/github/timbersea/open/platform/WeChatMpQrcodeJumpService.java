package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 扫普通二维码打开小程序接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpQrcodeJumpService {

    /**
     * 获取已设置的二维码规则
     * 接口英文名：qrcodeJumpGet
     * 该接口用于获取已设置的二维码规则
     */
    @POST("cgi-bin/wxopen/qrcodejumpget")
    WeChatQrcodeJumpGetResp qrcodeJumpGet(
            @Body WeChatQrcodeJumpGetReq req);

    /**
     * 增加或修改二维码规则
     * 接口英文名：qrcodeJumpAdd
     * 该接口用于增加或修改二维码规则
     */
    @POST("cgi-bin/wxopen/qrcodejumpadd")
    WeChatQrcodeJumpAddResp qrcodeJumpAdd(
            @Body WeChatQrcodeJumpAddReq req);

    /**
     * 发布已设置的二维码规则
     * 接口英文名：qrcodeJumpPublish
     * 需要先调接口[添加二维码规则](api_qrcodejumpadd)，然后调用本接口将二维码规则发布生效，发布后用户扫码命中该规则的二维码时将跳转到正式版小程序指定的页面
     */
    @POST("cgi-bin/wxopen/qrcodejumppublish")
    WeChatQrcodeJumpPublishResp qrcodeJumpPublish(
            @Body WeChatQrcodeJumpPublishReq req);

    /**
     * 删除已设置的二维码规则
     * 接口英文名：qrcodeJumpDelete
     * 该接口用于删除已设置的二维码规则
     */
    @POST("cgi-bin/wxopen/qrcodejumpdelete")
    WeChatQrcodeJumpDeleteResp qrcodeJumpDelete(
            @Body WeChatQrcodeJumpDeleteReq req);

    /**
     * 获取校验文件名称及内容
     * 接口英文名：downloadQRCodeText
     * 通过本接口下载随机校验文件，并将文件上传至服务器指定位置的目录下，方可通过所属权校验
     */
    @POST("cgi-bin/wxopen/qrcodejumpdownload")
    WeChatDownloadQRCodeTextResp downloadQRCodeText();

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

    class WeChatQrcodeJumpGetReq {
        /**
         * 小程序的appid。获取“扫服务号二维码打开小程序”已设置的二
         * 维码规则才需要传这个参数。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 默认值为0。 0：查询最近新增 10000 条（数量大建议用1或者2）
         * ；1：prefix查询；2：分页查询，按新增顺序返回。获取“扫服务
         * 号二维码打开小程序”已设置的二维码规则才需要传这个参数。
         */
        @JsonProperty("get_type")
        private Integer getType;
        /**
         * prefix查询，get_type=1 必传，最多传 200 个前缀。获取“扫服
         * 务号二维码打开小程序”已设置的二维码规则才需要传这个参数。
         * 非必填
         */
        @JsonProperty("prefix_list")
        private List<String> prefixList;
        /**
         * 页码，get_type=2 必传，从 1 开始。获取“扫服务号二维码打开
         * 小程序”已设置的二维码规则才需要传这个参数。
         * 非必填
         */
        @JsonProperty("page_num")
        private Integer pageNum;
        /**
         * 每页数量，get_type=2 必传，最大为 200。获取“扫服务号二维
         * 码打开小程序”已设置的二维码规则才需要传这个参数。
         * 非必填
         */
        @JsonProperty("page_size")
        private Integer pageSize;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public Integer getGetType() {
            return getType;
        }

        public void setGetType(Integer getType) {
            this.getType = getType;
        }

        public List<String> getPrefixList() {
            return prefixList;
        }

        public void setPrefixList(List<String> prefixList) {
            this.prefixList = prefixList;
        }

        public Integer getPageNum() {
            return pageNum;
        }

        public void setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
        }

        public Integer getPageSize() {
            return pageSize;
        }

        public void setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
        }
    }

    class WeChatQrcodeJumpGetRespRuleList {
        /**
         * 二维码规则，说明，服务号二维码规则已过滤不展示。
         */
        @JsonProperty("prefix")
        private String prefix;
        /**
         * 小程序功能页面。
         */
        @JsonProperty("path")
        private String path;
        /**
         * 发布标志位，1 表示未发布，2 表示已发布。
         */
        @JsonProperty("state")
        private Integer state;
        /**
         * 测试范围。 获取“扫普通二维码打开小程序”已设置的二维码规
         * 则才返回这个参数。 1表示开发版（配置只对开发者生效）；2表
         * 示体验版（配置对管理员、体验者生效)；3表示正式版（配置对开
         * 发者、管理员和体验者生效）。 特别说明，不管普通二维码规则
         * 是否发布，开发者/体验者/管理员在扫描 debug_url 所对应的二
         * 维码时，都会根据 open_version 来决定打开开发版、体验版或正
         * 式版
         */
        @JsonProperty("open_version")
        private Integer openVersion;
        /**
         * 测试链接（选填）可填写不多于 5 个用于测试的二维码完整链接
         * ，此链接必须符合已填写的二维码规则。获取“扫普通二维码打开
         * 小程序”已设置的二维码规则才返回这个参数。
         */
        @JsonProperty("debug_url")
        private List<String> debugUrl;

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Integer getState() {
            return state;
        }

        public void setState(Integer state) {
            this.state = state;
        }

        public Integer getOpenVersion() {
            return openVersion;
        }

        public void setOpenVersion(Integer openVersion) {
            this.openVersion = openVersion;
        }

        public List<String> getDebugUrl() {
            return debugUrl;
        }

        public void setDebugUrl(List<String> debugUrl) {
            this.debugUrl = debugUrl;
        }
    }

    class WeChatQrcodeJumpGetResp extends WeChatBaseResp {
        /**
         * 二维码规则详情列表
         */
        @JsonProperty("rule_list")
        private List<WeChatQrcodeJumpGetRespRuleList> ruleList;
        /**
         * 是否已经打开二维码跳转链接设置
         */
        @JsonProperty("qrcodejump_open")
        private Integer qrcodejumpOpen;
        /**
         * 二维码规则数量
         */
        @JsonProperty("list_size")
        private Integer listSize;
        /**
         * 本月还可发布的次数
         */
        @JsonProperty("qrcodejump_pub_quota")
        private Integer qrcodejumpPubQuota;
        /**
         * 二维码规则总数据量，用于分页查询
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatQrcodeJumpGetRespRuleList> getRuleList() {
            return ruleList;
        }

        public void setRuleList(List<WeChatQrcodeJumpGetRespRuleList> ruleList) {
            this.ruleList = ruleList;
        }

        public Integer getQrcodejumpOpen() {
            return qrcodejumpOpen;
        }

        public void setQrcodejumpOpen(Integer qrcodejumpOpen) {
            this.qrcodejumpOpen = qrcodejumpOpen;
        }

        public Integer getListSize() {
            return listSize;
        }

        public void setListSize(Integer listSize) {
            this.listSize = listSize;
        }

        public Integer getQrcodejumpPubQuota() {
            return qrcodejumpPubQuota;
        }

        public void setQrcodejumpPubQuota(Integer qrcodejumpPubQuota) {
            this.qrcodejumpPubQuota = qrcodejumpPubQuota;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatQrcodeJumpAddReq {
        /**
         * 二维码规则。
         */
        @JsonProperty("prefix")
        private String prefix;
        /**
         * 扫了服务号二维码之后要跳转的小程序的appid。增加或修改“扫
         * 服务号二维码打开小程序”的二维码规则才需要传这个参数。
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 小程序功能页面。
         */
        @JsonProperty("path")
        private String path;
        /**
         * 编辑标志位，0 表示新增二维码规则，1 表示修改已有二维码规则
         * （注意，已经发布的规则，不支持修改）
         */
        @JsonProperty("is_edit")
        private Integer isEdit;
        /**
         * 测试范围。 1表示开发版（配置只对开发者生效）；2表示体验版
         * （配置对管理员、体验者生效)；3表示正式版（配置对开发者、管
         * 理员和体验者生效）。 增加或修改“扫普通二维码打开小程序”
         * 的二维码规则才需要传这个参数。
         */
        @JsonProperty("open_version")
        private Integer openVersion;
        /**
         * 测试链接，至多 5 个用于测试的二维码完整链接，此链接必须符
         * 合已填写的二维码规则。 增加或修改“扫普通二维码打开小程序
         * ”的二维码规则才需要传这个参数。
         * 非必填
         */
        @JsonProperty("debug_url")
        private List<String> debugUrl;
        /**
         * 是否独占符合二维码前缀匹配规则的所有子规 1 为不占用，2 为
         * 占用。查看详细规则 增加或修改“扫普通二维码打开小程序”的
         * 二维码规则才需要传这个参数。
         */
        @JsonProperty("permit_sub_rule")
        private Integer permitSubRule;

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public Integer getIsEdit() {
            return isEdit;
        }

        public void setIsEdit(Integer isEdit) {
            this.isEdit = isEdit;
        }

        public Integer getOpenVersion() {
            return openVersion;
        }

        public void setOpenVersion(Integer openVersion) {
            this.openVersion = openVersion;
        }

        public List<String> getDebugUrl() {
            return debugUrl;
        }

        public void setDebugUrl(List<String> debugUrl) {
            this.debugUrl = debugUrl;
        }

        public Integer getPermitSubRule() {
            return permitSubRule;
        }

        public void setPermitSubRule(Integer permitSubRule) {
            this.permitSubRule = permitSubRule;
        }
    }

    class WeChatQrcodeJumpAddResp extends WeChatBaseResp {
    }

    class WeChatQrcodeJumpPublishReq {
        /**
         * 二维码规则。如果是服务号，则是服务号的带参的二维码url。
         */
        @JsonProperty("prefix")
        private String prefix;

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }
    }

    class WeChatQrcodeJumpPublishResp extends WeChatBaseResp {
    }

    class WeChatQrcodeJumpDeleteReq {
        /**
         * 二维码规则
         */
        @JsonProperty("prefix")
        private String prefix;
        /**
         * 小程序appid。 删除“扫服务号二维码打开小程序”的二维码规则
         * 才需要传这个参数。
         */
        @JsonProperty("appid")
        private String appid;

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    class WeChatQrcodeJumpDeleteResp extends WeChatBaseResp {
    }

    class WeChatDownloadQRCodeTextResp extends WeChatBaseResp {
        /**
         * 文件名称
         */
        @JsonProperty("file_name")
        private String fileName;
        /**
         * 文件内容
         */
        @JsonProperty("file_content")
        private String fileContent;

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public String getFileContent() {
            return fileContent;
        }

        public void setFileContent(String fileContent) {
            this.fileContent = fileContent;
        }
    }
}
