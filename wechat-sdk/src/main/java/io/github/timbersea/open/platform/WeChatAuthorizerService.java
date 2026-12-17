package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 授权账号管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatAuthorizerService {

    /**
     * 拉取已授权的账号信息
     * 接口英文名：getAuthorizerList
     * 使用本 API 拉取当前所有已授权的账号基本信息。
     */
    @POST("cgi-bin/component/api_get_authorizer_list")
    WeChatGetAuthorizerListResp getAuthorizerList(
            @Body WeChatGetAuthorizerListReq req);

    /**
     * 获取授权账号详情
     * 接口英文名：getAuthorizerInfo
     * 该 API 用于获取授权方的基本信息，包括头像、昵称、账号类型、认证类型、原始ID等信息。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("cgi-bin/component/api_get_authorizer_info")
    WeChatGetAuthorizerInfoResp getAuthorizerInfo(
            @Body WeChatGetAuthorizerInfoReq req);

    /**
     * 设置授权方选项信息
     * 接口英文名：setAuthorizerOptionInfo
     * 本 API 用于设置授权方的公众号/小程序的选项信息，如：地理位置上报，语音识别开关，多客服开关。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("cgi-bin/component/set_authorizer_option")
    WeChatSetAuthorizerOptionInfoResp setAuthorizerOptionInfo(
            @Body WeChatSetAuthorizerOptionInfoReq req);

    /**
     * 获取授权方选项信息
     * 接口英文名：getAuthorizerOptionInfo
     * 本 API 用于获取授权方的公众号/小程序的选项设置信息，如：地理位置上报，语音识别开关，多客服开关。使用过程中如遇到问题，可在<a href="https://developers.weixin.qq.com/community/minihome/mixflow/1355698687267438595">开放平台服务商专区</a>发帖交流
     */
    @POST("cgi-bin/component/get_authorizer_option")
    WeChatGetAuthorizerOptionInfoResp getAuthorizerOptionInfo(
            @Body WeChatGetAuthorizerOptionInfoReq req);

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

    class WeChatGetAuthorizerListReq {
        /**
         * 第三方平台 APPID
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 偏移位置/起始位置
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 拉取数量，最大为 500
         */
        @JsonProperty("count")
        private Integer count;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }

    class WeChatGetAuthorizerListRespList {
        /**
         * 已授权账号的 appid
         */
        @JsonProperty("authorizer_appid")
        private String authorizerAppid;
        /**
         * 刷新令牌authorizer_refresh_token
         */
        @JsonProperty("refresh_token")
        private String refreshToken;
        /**
         * 授权的时间
         */
        @JsonProperty("auth_time")
        private Integer authTime;

        public String getAuthorizerAppid() {
            return authorizerAppid;
        }

        public void setAuthorizerAppid(String authorizerAppid) {
            this.authorizerAppid = authorizerAppid;
        }

        public String getRefreshToken() {
            return refreshToken;
        }

        public void setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
        }

        public Integer getAuthTime() {
            return authTime;
        }

        public void setAuthTime(Integer authTime) {
            this.authTime = authTime;
        }
    }

    class WeChatGetAuthorizerListResp extends WeChatBaseResp {
        /**
         * 授权的账号总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 当前查询的帐号基本信息列表
         */
        @JsonProperty("list")
        private List<WeChatGetAuthorizerListRespList> list;

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public List<WeChatGetAuthorizerListRespList> getList() {
            return list;
        }

        public void setList(List<WeChatGetAuthorizerListRespList> list) {
            this.list = list;
        }
    }

    class WeChatGetAuthorizerInfoReq {
        /**
         * 第三方平台 appid
         */
        @JsonProperty("component_appid")
        private String componentAppid;
        /**
         * 授权的公众号或者小程序的appid
         */
        @JsonProperty("authorizer_appid")
        private String authorizerAppid;

        public String getComponentAppid() {
            return componentAppid;
        }

        public void setComponentAppid(String componentAppid) {
            this.componentAppid = componentAppid;
        }

        public String getAuthorizerAppid() {
            return authorizerAppid;
        }

        public void setAuthorizerAppid(String authorizerAppid) {
            this.authorizerAppid = authorizerAppid;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoServiceTypeInfo {
        /**
         * 类型id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类型说明
         */
        @JsonProperty("name")
        private String name;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoVerifyTypeInfo {
        /**
         * 类型id
         */
        @JsonProperty("id")
        private Integer id;
        /**
         * 类型说明
         */
        @JsonProperty("name")
        private String name;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoBusinessInfo {
        /**
         * 是否开通微信支付功能
         */
        @JsonProperty("open_pay")
        private Integer openPay;
        /**
         * 是否开通微信摇一摇功能
         */
        @JsonProperty("open_shake")
        private Integer openShake;
        /**
         * 是否开通微信扫商品功能
         */
        @JsonProperty("open_scan")
        private Integer openScan;
        /**
         * 是否开通微信卡券功能
         */
        @JsonProperty("open_card")
        private Integer openCard;
        /**
         * 是否开通微信门店功能
         */
        @JsonProperty("open_store")
        private Integer openStore;

        public Integer getOpenPay() {
            return openPay;
        }

        public void setOpenPay(Integer openPay) {
            this.openPay = openPay;
        }

        public Integer getOpenShake() {
            return openShake;
        }

        public void setOpenShake(Integer openShake) {
            this.openShake = openShake;
        }

        public Integer getOpenScan() {
            return openScan;
        }

        public void setOpenScan(Integer openScan) {
            this.openScan = openScan;
        }

        public Integer getOpenCard() {
            return openCard;
        }

        public void setOpenCard(Integer openCard) {
            this.openCard = openCard;
        }

        public Integer getOpenStore() {
            return openStore;
        }

        public void setOpenStore(Integer openStore) {
            this.openStore = openStore;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoNetwork {
        /**
         * request合法域名
         */
        @JsonProperty("RequestDomain")
        private List<String> requestDomain;
        /**
         * socket合法域名
         */
        @JsonProperty("WsRequestDomain")
        private List<String> wsRequestDomain;
        /**
         * uploadFile合法域名
         */
        @JsonProperty("UploadDomain")
        private List<String> uploadDomain;
        /**
         * downloadFile合法域名
         */
        @JsonProperty("DownloadDomain")
        private List<String> downloadDomain;
        /**
         * udp合法域名
         */
        @JsonProperty("UDPDomain")
        private List<String> uDPDomain;
        /**
         * tcp合法域名
         */
        @JsonProperty("TCPDomain")
        private List<String> tCPDomain;

        public List<String> getRequestDomain() {
            return requestDomain;
        }

        public void setRequestDomain(List<String> requestDomain) {
            this.requestDomain = requestDomain;
        }

        public List<String> getWsRequestDomain() {
            return wsRequestDomain;
        }

        public void setWsRequestDomain(List<String> wsRequestDomain) {
            this.wsRequestDomain = wsRequestDomain;
        }

        public List<String> getUploadDomain() {
            return uploadDomain;
        }

        public void setUploadDomain(List<String> uploadDomain) {
            this.uploadDomain = uploadDomain;
        }

        public List<String> getDownloadDomain() {
            return downloadDomain;
        }

        public void setDownloadDomain(List<String> downloadDomain) {
            this.downloadDomain = downloadDomain;
        }

        public List<String> getUDPDomain() {
            return uDPDomain;
        }

        public void setUDPDomain(List<String> uDPDomain) {
            this.uDPDomain = uDPDomain;
        }

        public List<String> getTCPDomain() {
            return tCPDomain;
        }

        public void setTCPDomain(List<String> tCPDomain) {
            this.tCPDomain = tCPDomain;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoCategories {
        /**
         * 一级类目
         */
        @JsonProperty("first")
        private String first;
        /**
         * 二级类目
         */
        @JsonProperty("second")
        private String second;

        public String getFirst() {
            return first;
        }

        public void setFirst(String first) {
            this.first = first;
        }

        public String getSecond() {
            return second;
        }

        public void setSecond(String second) {
            this.second = second;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfo {
        /**
         * 小程序配置的合法域名信息
         */
        @JsonProperty("network")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoNetwork network;
        /**
         * 小程序配置的类目信息
         */
        @JsonProperty("categories")
        private List<WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoCategories> categories;
        /**
         * 废弃参数
         */
        @JsonProperty("visit_status")
        private Integer visitStatus;

        public WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoNetwork getNetwork() {
            return network;
        }

        public void setNetwork(WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoNetwork network) {
            this.network = network;
        }

        public List<WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoCategories> getCategories() {
            return categories;
        }

        public void setCategories(List<WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfoCategories> categories) {
            this.categories = categories;
        }

        public Integer getVisitStatus() {
            return visitStatus;
        }

        public void setVisitStatus(Integer visitStatus) {
            this.visitStatus = visitStatus;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoBasicConfig {
        /**
         * 是否已经绑定手机号
         */
        @JsonProperty("is_phone_configured")
        private Boolean isPhoneConfigured;
        /**
         * 是否已经绑定邮箱，不绑定邮箱账号的不可登录微信公众平台
         */
        @JsonProperty("is_email_configured")
        private Boolean isEmailConfigured;

        public Boolean getIsPhoneConfigured() {
            return isPhoneConfigured;
        }

        public void setIsPhoneConfigured(Boolean isPhoneConfigured) {
            this.isPhoneConfigured = isPhoneConfigured;
        }

        public Boolean getIsEmailConfigured() {
            return isEmailConfigured;
        }

        public void setIsEmailConfigured(Boolean isEmailConfigured) {
            this.isEmailConfigured = isEmailConfigured;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoChannelsInfo {
        /**
         * 视频号类型
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoStoreInfo {
        /**
         * 小店类型
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoTalentInfo {
        /**
         * 带货助手类型
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfoSupplierInfo {
        /**
         * 供货商类型
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizerInfo {
        /**
         * 昵称
         */
        @JsonProperty("nick_name")
        private String nickName;
        /**
         * 头像
         */
        @JsonProperty("head_img")
        private String headImg;
        /**
         * 公众号/小程序类型
         */
        @JsonProperty("service_type_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoServiceTypeInfo serviceTypeInfo;
        /**
         * 公众号/小程序认证类型
         */
        @JsonProperty("verify_type_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoVerifyTypeInfo verifyTypeInfo;
        /**
         * 原始 ID
         */
        @JsonProperty("user_name")
        private String userName;
        /**
         * 公众号所设置的微信号，可能为空
         */
        @JsonProperty("alias")
        private String alias;
        /**
         * 二维码图片的 URL
         */
        @JsonProperty("qrcode_url")
        private String qrcodeUrl;
        /**
         * 用以了解功能的开通状况（0代表未开通，1代表已开通）
         */
        @JsonProperty("business_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoBusinessInfo businessInfo;
        /**
         * 废弃参数
         */
        @JsonProperty("idc")
        private Integer idc;
        /**
         * 主体名称
         */
        @JsonProperty("principal_name")
        private String principalName;
        /**
         * 小程序账号介绍
         */
        @JsonProperty("signature")
        private String signature;
        /**
         * 小程序配置信息，可根据这个字段判断是否为小程序类型授权
         */
        @JsonProperty("MiniProgramInfo")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfo miniProgramInfo;
        /**
         * 小程序注册方式
         */
        @JsonProperty("register_type")
        private Integer registerType;
        /**
         * 账号状态，该字段小程序也返回
         */
        @JsonProperty("account_status")
        private Integer accountStatus;
        /**
         * 基础配置信息
         */
        @JsonProperty("basic_config")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoBasicConfig basicConfig;
        /**
         * 视频号账号类型；如果该授权账号为视频号则返回该字段
         */
        @JsonProperty("channels_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoChannelsInfo channelsInfo;
        /**
         * 小店账号类型；如果该授权账号为小店则返回该字段
         */
        @JsonProperty("store_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoStoreInfo storeInfo;
        /**
         * 带货助手账号类型；如果该授权账号为带货助手则返回该字段
         */
        @JsonProperty("talent_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoTalentInfo talentInfo;
        /**
         * 供货商账号类型；如果该授权账号为供货商则返回该字段
         */
        @JsonProperty("supplier_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfoSupplierInfo supplierInfo;

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public String getHeadImg() {
            return headImg;
        }

        public void setHeadImg(String headImg) {
            this.headImg = headImg;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoServiceTypeInfo getServiceTypeInfo() {
            return serviceTypeInfo;
        }

        public void setServiceTypeInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoServiceTypeInfo serviceTypeInfo) {
            this.serviceTypeInfo = serviceTypeInfo;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoVerifyTypeInfo getVerifyTypeInfo() {
            return verifyTypeInfo;
        }

        public void setVerifyTypeInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoVerifyTypeInfo verifyTypeInfo) {
            this.verifyTypeInfo = verifyTypeInfo;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getAlias() {
            return alias;
        }

        public void setAlias(String alias) {
            this.alias = alias;
        }

        public String getQrcodeUrl() {
            return qrcodeUrl;
        }

        public void setQrcodeUrl(String qrcodeUrl) {
            this.qrcodeUrl = qrcodeUrl;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoBusinessInfo getBusinessInfo() {
            return businessInfo;
        }

        public void setBusinessInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoBusinessInfo businessInfo) {
            this.businessInfo = businessInfo;
        }

        public Integer getIdc() {
            return idc;
        }

        public void setIdc(Integer idc) {
            this.idc = idc;
        }

        public String getPrincipalName() {
            return principalName;
        }

        public void setPrincipalName(String principalName) {
            this.principalName = principalName;
        }

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfo getMiniProgramInfo() {
            return miniProgramInfo;
        }

        public void setMiniProgramInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoMiniProgramInfo miniProgramInfo) {
            this.miniProgramInfo = miniProgramInfo;
        }

        public Integer getRegisterType() {
            return registerType;
        }

        public void setRegisterType(Integer registerType) {
            this.registerType = registerType;
        }

        public Integer getAccountStatus() {
            return accountStatus;
        }

        public void setAccountStatus(Integer accountStatus) {
            this.accountStatus = accountStatus;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoBasicConfig getBasicConfig() {
            return basicConfig;
        }

        public void setBasicConfig(WeChatGetAuthorizerInfoRespAuthorizerInfoBasicConfig basicConfig) {
            this.basicConfig = basicConfig;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoChannelsInfo getChannelsInfo() {
            return channelsInfo;
        }

        public void setChannelsInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoChannelsInfo channelsInfo) {
            this.channelsInfo = channelsInfo;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoStoreInfo getStoreInfo() {
            return storeInfo;
        }

        public void setStoreInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoStoreInfo storeInfo) {
            this.storeInfo = storeInfo;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoTalentInfo getTalentInfo() {
            return talentInfo;
        }

        public void setTalentInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoTalentInfo talentInfo) {
            this.talentInfo = talentInfo;
        }

        public WeChatGetAuthorizerInfoRespAuthorizerInfoSupplierInfo getSupplierInfo() {
            return supplierInfo;
        }

        public void setSupplierInfo(WeChatGetAuthorizerInfoRespAuthorizerInfoSupplierInfo supplierInfo) {
            this.supplierInfo = supplierInfo;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfoFuncscopeCategory {
        /**
         * 权限集id
         */
        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfo {
        /**
         * 授权给开发者的权限集详情
         */
        @JsonProperty("funcscope_category")
        private WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfoFuncscopeCategory funcscopeCategory;

        public WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfoFuncscopeCategory getFuncscopeCategory() {
            return funcscopeCategory;
        }

        public void setFuncscopeCategory(WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfoFuncscopeCategory funcscopeCategory) {
            this.funcscopeCategory = funcscopeCategory;
        }
    }

    class WeChatGetAuthorizerInfoRespAuthorizationInfo {
        /**
         * 授权的公众号或者小程序 appid
         */
        @JsonProperty("authorizer_appid")
        private String authorizerAppid;
        /**
         * 刷新令牌（在授权的公众号具备API权限时，才有此返回值），刷
         * 新令牌主要用于第三方平台获取和刷新已授权用户的 authorizer_
         * access_token。一旦丢失，只能让用户重新授权，才能再次拿到新
         * 的刷新令牌。用户重新授权后，之前的刷新令牌会失效
         */
        @JsonProperty("authorizer_refresh_token")
        private String authorizerRefreshToken;
        /**
         * 授权给第三方平台的权限集id列表，权限集id的含义可查看权限集
         * 介绍
         */
        @JsonProperty("func_info")
        private List<WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfo> funcInfo;

        public String getAuthorizerAppid() {
            return authorizerAppid;
        }

        public void setAuthorizerAppid(String authorizerAppid) {
            this.authorizerAppid = authorizerAppid;
        }

        public String getAuthorizerRefreshToken() {
            return authorizerRefreshToken;
        }

        public void setAuthorizerRefreshToken(String authorizerRefreshToken) {
            this.authorizerRefreshToken = authorizerRefreshToken;
        }

        public List<WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfo> getFuncInfo() {
            return funcInfo;
        }

        public void setFuncInfo(List<WeChatGetAuthorizerInfoRespAuthorizationInfoFuncInfo> funcInfo) {
            this.funcInfo = funcInfo;
        }
    }

    class WeChatGetAuthorizerInfoResp extends WeChatBaseResp {
        /**
         * 授权账号信息
         */
        @JsonProperty("authorizer_info")
        private WeChatGetAuthorizerInfoRespAuthorizerInfo authorizerInfo;
        /**
         * 授权信息
         */
        @JsonProperty("authorization_info")
        private WeChatGetAuthorizerInfoRespAuthorizationInfo authorizationInfo;

        public WeChatGetAuthorizerInfoRespAuthorizerInfo getAuthorizerInfo() {
            return authorizerInfo;
        }

        public void setAuthorizerInfo(WeChatGetAuthorizerInfoRespAuthorizerInfo authorizerInfo) {
            this.authorizerInfo = authorizerInfo;
        }

        public WeChatGetAuthorizerInfoRespAuthorizationInfo getAuthorizationInfo() {
            return authorizationInfo;
        }

        public void setAuthorizationInfo(WeChatGetAuthorizerInfoRespAuthorizationInfo authorizationInfo) {
            this.authorizationInfo = authorizationInfo;
        }
    }

    class WeChatSetAuthorizerOptionInfoReq {
        /**
         * 选项名称
         */
        @JsonProperty("option_name")
        private String optionName;
        /**
         * 设置的选项值
         */
        @JsonProperty("option_value")
        private String optionValue;

        public String getOptionName() {
            return optionName;
        }

        public void setOptionName(String optionName) {
            this.optionName = optionName;
        }

        public String getOptionValue() {
            return optionValue;
        }

        public void setOptionValue(String optionValue) {
            this.optionValue = optionValue;
        }
    }

    class WeChatSetAuthorizerOptionInfoResp extends WeChatBaseResp {
    }

    class WeChatGetAuthorizerOptionInfoReq {
        /**
         * 选项名称
         */
        @JsonProperty("option_name")
        private String optionName;

        public String getOptionName() {
            return optionName;
        }

        public void setOptionName(String optionName) {
            this.optionName = optionName;
        }
    }

    class WeChatGetAuthorizerOptionInfoResp extends WeChatBaseResp {
        /**
         * 选项名称
         */
        @JsonProperty("option_name")
        private String optionName;
        /**
         * 选项值
         */
        @JsonProperty("option_value")
        private String optionValue;

        public String getOptionName() {
            return optionName;
        }

        public void setOptionName(String optionName) {
            this.optionName = optionName;
        }

        public String getOptionValue() {
            return optionValue;
        }

        public void setOptionValue(String optionValue) {
            this.optionValue = optionValue;
        }
    }
}
