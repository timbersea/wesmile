package io.github.timbersea.open.platform;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信开放平台 - 用户隐私保护指引管理接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/oplatform/openApi/index.md">https://developers.weixin.qq.com/doc/oplatform/openApi/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatMpPrivacyService {

    /**
     * 设置小程序用户隐私保护指引
     * 接口英文名：setPrivacySetting
     * 本接口用于配置第三方代开发小程序的用户隐私保护指引
     */
    @POST("cgi-bin/component/setprivacysetting")
    WeChatSetPrivacySettingResp setPrivacySetting(
            @Body WeChatSetPrivacySettingReq req);

    /**
     * 获取小程序用户隐私保护指引
     * 接口英文名：getPrivacySetting
     * 本接口用于查询第三方代开发小程序的用户隐私保护指引，也可以用来查询有哪些privacy_key可以进行配置
     */
    @POST("cgi-bin/component/getprivacysetting")
    WeChatGetPrivacySettingResp getPrivacySetting(
            @Body WeChatGetPrivacySettingReq req);

    /**
     * 上传小程序用户隐私保护指引
     * 接口英文名：uploadPrivacySetting
     * 本接口用于上传自定义的小程序的用户隐私保护指引
     */
    @POST("cgi-bin/component/uploadprivacyextfile")
    WeChatUploadPrivacySettingResp uploadPrivacySetting(
            @Body WeChatUploadPrivacySettingReq req);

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

    class WeChatSetPrivacySettingReqSettingList {
        /**
         * 官方的可选值参考下方说明；该字段也支持自定义。同适用于sdk
         * 收集的信息描述。
         */
        @JsonProperty("privacy_key")
        private String privacyKey;
        /**
         * 请填写收集该信息的用途。例如privacy_key=Location（位置信息
         * ），那么privacy_text则填写收集位置信息的用途。无需再带上“
         * 为了”或者“用于”这些字眼，小程序端的显示格式是为了xxx，
         * 因此开发者只需要直接填写用途即可。同适用于sdk收集的信息用
         * 途描述。
         */
        @JsonProperty("privacy_text")
        private String privacyText;

        public String getPrivacyKey() {
            return privacyKey;
        }

        public void setPrivacyKey(String privacyKey) {
            this.privacyKey = privacyKey;
        }

        public String getPrivacyText() {
            return privacyText;
        }

        public void setPrivacyText(String privacyText) {
            this.privacyText = privacyText;
        }
    }

    class WeChatSetPrivacySettingReqOwnerSetting {
        /**
         * 信息收集方（开发者）的手机号，4种联系方式至少要填一种
         * 非必填
         */
        @JsonProperty("contact_phone")
        private String contactPhone;
        /**
         * 信息收集方（开发者）的邮箱地址，4种联系方式至少要填一种
         * 非必填
         */
        @JsonProperty("contact_email")
        private String contactEmail;
        /**
         * 信息收集方（开发者）的qq号，4种联系方式至少要填一种
         * 非必填
         */
        @JsonProperty("contact_qq")
        private String contactQq;
        /**
         * 信息收集方（开发者）的微信号，4种联系方式至少要填一种
         * 非必填
         */
        @JsonProperty("contact_weixin")
        private String contactWeixin;
        /**
         * 存储期限，指的是开发者收集用户信息存储多久。如果不填则展示
         * 为【开发者承诺，除法律法规另有规定，开发者对你的信息保存期
         * 限应当为实现处理目的所必要的最短时间】，如果填请填数字+天
         * ，例如“30天”，否则会出现87072的报错。
         * 非必填
         */
        @JsonProperty("store_expire_timestamp")
        private String storeExpireTimestamp;
        /**
         * 如果开发者不使用微信提供的标准化用户隐私保护指引模板，也可
         * 以上传自定义的用户隐私保护指引，通过uploadPrivacySetting接
         * 口上传后可获取media_id
         * 非必填
         */
        @JsonProperty("ext_file_media_id")
        private String extFileMediaId;
        /**
         * 通知方式，指的是当开发者收集信息有变动时，通过该方式通知用
         * 户。这里服务商需要按照实际情况填写，例如通过弹窗或者公告或
         * 者其他方式。
         */
        @JsonProperty("notice_method")
        private String noticeMethod;
        /**
         * 存储地区；境外主体小程序需要补充「用户隐私保护指引」中「存
         * 储地区」的相关信息，否则小程序审核会被驳回。
         * 非必填
         */
        @JsonProperty("store_region")
        private Integer storeRegion;

        public String getContactPhone() {
            return contactPhone;
        }

        public void setContactPhone(String contactPhone) {
            this.contactPhone = contactPhone;
        }

        public String getContactEmail() {
            return contactEmail;
        }

        public void setContactEmail(String contactEmail) {
            this.contactEmail = contactEmail;
        }

        public String getContactQq() {
            return contactQq;
        }

        public void setContactQq(String contactQq) {
            this.contactQq = contactQq;
        }

        public String getContactWeixin() {
            return contactWeixin;
        }

        public void setContactWeixin(String contactWeixin) {
            this.contactWeixin = contactWeixin;
        }

        public String getStoreExpireTimestamp() {
            return storeExpireTimestamp;
        }

        public void setStoreExpireTimestamp(String storeExpireTimestamp) {
            this.storeExpireTimestamp = storeExpireTimestamp;
        }

        public String getExtFileMediaId() {
            return extFileMediaId;
        }

        public void setExtFileMediaId(String extFileMediaId) {
            this.extFileMediaId = extFileMediaId;
        }

        public String getNoticeMethod() {
            return noticeMethod;
        }

        public void setNoticeMethod(String noticeMethod) {
            this.noticeMethod = noticeMethod;
        }

        public Integer getStoreRegion() {
            return storeRegion;
        }

        public void setStoreRegion(Integer storeRegion) {
            this.storeRegion = storeRegion;
        }
    }

    class WeChatSetPrivacySettingReqSdkPrivacyInfoListSdkList {
        /**
         * 官方的可选值参考下方说明；该字段也支持自定义。同适用于sdk
         * 收集的信息描述。
         */
        @JsonProperty("privacy_key")
        private String privacyKey;
        /**
         * 请填写收集该信息的用途。例如privacy_key=Location（位置信息
         * ），那么privacy_text则填写收集位置信息的用途。无需再带上“
         * 为了”或者“用于”这些字眼，小程序端的显示格式是为了xxx，
         * 因此开发者只需要直接填写用途即可。同适用于sdk收集的信息用
         * 途描述。
         */
        @JsonProperty("privacy_text")
        private String privacyText;

        public String getPrivacyKey() {
            return privacyKey;
        }

        public void setPrivacyKey(String privacyKey) {
            this.privacyKey = privacyKey;
        }

        public String getPrivacyText() {
            return privacyText;
        }

        public void setPrivacyText(String privacyText) {
            this.privacyText = privacyText;
        }
    }

    class WeChatSetPrivacySettingReqSdkPrivacyInfoList {
        /**
         * sdk的名称
         */
        @JsonProperty("sdk_name")
        private String sdkName;
        /**
         * sdk提供方的主体名称
         */
        @JsonProperty("sdk_biz_name")
        private String sdkBizName;
        /**
         * sdk收集的信息以及用途
         */
        @JsonProperty("sdk_list")
        private List<WeChatSetPrivacySettingReqSdkPrivacyInfoListSdkList> sdkList;

        public String getSdkName() {
            return sdkName;
        }

        public void setSdkName(String sdkName) {
            this.sdkName = sdkName;
        }

        public String getSdkBizName() {
            return sdkBizName;
        }

        public void setSdkBizName(String sdkBizName) {
            this.sdkBizName = sdkBizName;
        }

        public List<WeChatSetPrivacySettingReqSdkPrivacyInfoListSdkList> getSdkList() {
            return sdkList;
        }

        public void setSdkList(List<WeChatSetPrivacySettingReqSdkPrivacyInfoListSdkList> sdkList) {
            this.sdkList = sdkList;
        }
    }

    class WeChatSetPrivacySettingReq {
        /**
         * 用户隐私保护指引的版本，1表示现网版本；2表示开发版。默认是
         * 2开发版。
         * 非必填
         */
        @JsonProperty("privacy_ver")
        private Integer privacyVer;
        /**
         * 要收集的用户信息配置，可选择的用户信息类型参考下方详情。当
         * privacy_ver传2或者不传时，setting_list是必填；当privacy_ve
         * r传1时，该参数不可传，否则会报错
         * 非必填
         */
        @JsonProperty("setting_list")
        private List<WeChatSetPrivacySettingReqSettingList> settingList;
        /**
         * 收集方（开发者）信息配置
         */
        @JsonProperty("owner_setting")
        private WeChatSetPrivacySettingReqOwnerSetting ownerSetting;
        /**
         * 该小程序中引用了第三方sdk的信息说明
         * 非必填
         */
        @JsonProperty("sdk_privacy_info_list")
        private List<WeChatSetPrivacySettingReqSdkPrivacyInfoList> sdkPrivacyInfoList;

        public Integer getPrivacyVer() {
            return privacyVer;
        }

        public void setPrivacyVer(Integer privacyVer) {
            this.privacyVer = privacyVer;
        }

        public List<WeChatSetPrivacySettingReqSettingList> getSettingList() {
            return settingList;
        }

        public void setSettingList(List<WeChatSetPrivacySettingReqSettingList> settingList) {
            this.settingList = settingList;
        }

        public WeChatSetPrivacySettingReqOwnerSetting getOwnerSetting() {
            return ownerSetting;
        }

        public void setOwnerSetting(WeChatSetPrivacySettingReqOwnerSetting ownerSetting) {
            this.ownerSetting = ownerSetting;
        }

        public List<WeChatSetPrivacySettingReqSdkPrivacyInfoList> getSdkPrivacyInfoList() {
            return sdkPrivacyInfoList;
        }

        public void setSdkPrivacyInfoList(List<WeChatSetPrivacySettingReqSdkPrivacyInfoList> sdkPrivacyInfoList) {
            this.sdkPrivacyInfoList = sdkPrivacyInfoList;
        }
    }

    class WeChatSetPrivacySettingResp extends WeChatBaseResp {
    }

    class WeChatGetPrivacySettingReq {
        /**
         * 1表示现网版本，即，传1则该接口返回的内容是现网版本的；2表
         * 示开发版，即，传2则该接口返回的内容是开发版本的。默认是2。
         */
        @JsonProperty("privacy_ver")
        private Integer privacyVer;

        public Integer getPrivacyVer() {
            return privacyVer;
        }

        public void setPrivacyVer(Integer privacyVer) {
            this.privacyVer = privacyVer;
        }
    }

    class WeChatGetPrivacySettingRespSettingList {
        /**
         * 官方的可选值参考下方说明；该字段也支持自定义。同适用于sdk
         * 收集的信息描述。
         */
        @JsonProperty("privacy_key")
        private String privacyKey;
        /**
         * 请填写收集该信息的用途。例如privacy_key=Location（位置信息
         * ），那么privacy_text则填写收集位置信息的用途。无需再带上“
         * 为了”或者“用于”这些字眼，小程序端的显示格式是为了xxx，
         * 因此开发者只需要直接填写用途即可。同适用于sdk收集的信息用
         * 途描述。
         */
        @JsonProperty("privacy_text")
        private String privacyText;

        public String getPrivacyKey() {
            return privacyKey;
        }

        public void setPrivacyKey(String privacyKey) {
            this.privacyKey = privacyKey;
        }

        public String getPrivacyText() {
            return privacyText;
        }

        public void setPrivacyText(String privacyText) {
            this.privacyText = privacyText;
        }
    }

    class WeChatGetPrivacySettingRespOwnerSetting {
        /**
         * 信息收集方（开发者）的手机号，4种联系方式至少要填一种
         */
        @JsonProperty("contact_phone")
        private String contactPhone;
        /**
         * 信息收集方（开发者）的邮箱地址，4种联系方式至少要填一种
         */
        @JsonProperty("contact_email")
        private String contactEmail;
        /**
         * 信息收集方（开发者）的qq号，4种联系方式至少要填一种
         */
        @JsonProperty("contact_qq")
        private String contactQq;
        /**
         * 信息收集方（开发者）的微信号，4种联系方式至少要填一种
         */
        @JsonProperty("contact_weixin")
        private String contactWeixin;
        /**
         * 存储期限，指的是开发者收集用户信息存储多久。如果不填则展示
         * 为【开发者承诺，除法律法规另有规定，开发者对你的信息保存期
         * 限应当为实现处理目的所必要的最短时间】，如果填请填数字+天
         * ，例如“30天”，否则会出现87072的报错。
         */
        @JsonProperty("store_expire_timestamp")
        private String storeExpireTimestamp;
        /**
         * 如果开发者不使用微信提供的标准化用户隐私保护指引模板，也可
         * 以上传自定义的用户隐私保护指引，通过uploadPrivacySetting接
         * 口上传后可获取media_id
         */
        @JsonProperty("ext_file_media_id")
        private String extFileMediaId;
        /**
         * 通知方式，指的是当开发者收集信息有变动时，通过该方式通知用
         * 户。这里服务商需要按照实际情况填写，例如通过弹窗或者公告或
         * 者其他方式。
         */
        @JsonProperty("notice_method")
        private String noticeMethod;
        /**
         * 存储地区；境外主体小程序需要补充「用户隐私保护指引」中「存
         * 储地区」的相关信息，否则小程序审核会被驳回。
         */
        @JsonProperty("store_region")
        private Integer storeRegion;

        public String getContactPhone() {
            return contactPhone;
        }

        public void setContactPhone(String contactPhone) {
            this.contactPhone = contactPhone;
        }

        public String getContactEmail() {
            return contactEmail;
        }

        public void setContactEmail(String contactEmail) {
            this.contactEmail = contactEmail;
        }

        public String getContactQq() {
            return contactQq;
        }

        public void setContactQq(String contactQq) {
            this.contactQq = contactQq;
        }

        public String getContactWeixin() {
            return contactWeixin;
        }

        public void setContactWeixin(String contactWeixin) {
            this.contactWeixin = contactWeixin;
        }

        public String getStoreExpireTimestamp() {
            return storeExpireTimestamp;
        }

        public void setStoreExpireTimestamp(String storeExpireTimestamp) {
            this.storeExpireTimestamp = storeExpireTimestamp;
        }

        public String getExtFileMediaId() {
            return extFileMediaId;
        }

        public void setExtFileMediaId(String extFileMediaId) {
            this.extFileMediaId = extFileMediaId;
        }

        public String getNoticeMethod() {
            return noticeMethod;
        }

        public void setNoticeMethod(String noticeMethod) {
            this.noticeMethod = noticeMethod;
        }

        public Integer getStoreRegion() {
            return storeRegion;
        }

        public void setStoreRegion(Integer storeRegion) {
            this.storeRegion = storeRegion;
        }
    }

    class WeChatGetPrivacySettingRespSdkPrivacyInfoListSdkList {
        /**
         * 官方的可选值参考下方说明；该字段也支持自定义。同适用于sdk
         * 收集的信息描述。
         */
        @JsonProperty("privacy_key")
        private String privacyKey;
        /**
         * 请填写收集该信息的用途。例如privacy_key=Location（位置信息
         * ），那么privacy_text则填写收集位置信息的用途。无需再带上“
         * 为了”或者“用于”这些字眼，小程序端的显示格式是为了xxx，
         * 因此开发者只需要直接填写用途即可。同适用于sdk收集的信息用
         * 途描述。
         */
        @JsonProperty("privacy_text")
        private String privacyText;

        public String getPrivacyKey() {
            return privacyKey;
        }

        public void setPrivacyKey(String privacyKey) {
            this.privacyKey = privacyKey;
        }

        public String getPrivacyText() {
            return privacyText;
        }

        public void setPrivacyText(String privacyText) {
            this.privacyText = privacyText;
        }
    }

    class WeChatGetPrivacySettingRespSdkPrivacyInfoList {
        /**
         * sdk的名称
         */
        @JsonProperty("sdk_name")
        private String sdkName;
        /**
         * sdk提供方的主体名称
         */
        @JsonProperty("sdk_biz_name")
        private String sdkBizName;
        /**
         * sdk收集的信息以及用途
         */
        @JsonProperty("sdk_list")
        private List<WeChatGetPrivacySettingRespSdkPrivacyInfoListSdkList> sdkList;

        public String getSdkName() {
            return sdkName;
        }

        public void setSdkName(String sdkName) {
            this.sdkName = sdkName;
        }

        public String getSdkBizName() {
            return sdkBizName;
        }

        public void setSdkBizName(String sdkBizName) {
            this.sdkBizName = sdkBizName;
        }

        public List<WeChatGetPrivacySettingRespSdkPrivacyInfoListSdkList> getSdkList() {
            return sdkList;
        }

        public void setSdkList(List<WeChatGetPrivacySettingRespSdkPrivacyInfoListSdkList> sdkList) {
            this.sdkList = sdkList;
        }
    }

    class WeChatGetPrivacySettingResp extends WeChatBaseResp {
        /**
         * 代码是否存在， 0 不存在， 1 存在 。如果最近没有通过commit
         * 接口上传代码，则会出现 code_exist=0的情况。
         */
        @JsonProperty("code_exist")
        private Integer codeExist;
        /**
         * 代码检测出来的用户信息类型（privacy_key）
         */
        @JsonProperty("privacy_list")
        private List<String> privacyList;
        /**
         * 要收集的用户信息配置
         */
        @JsonProperty("setting_list")
        private List<WeChatGetPrivacySettingRespSettingList> settingList;
        /**
         * 更新时间
         */
        @JsonProperty("update_time")
        private Integer updateTime;
        /**
         * 收集方（开发者）信息配置
         */
        @JsonProperty("owner_setting")
        private WeChatGetPrivacySettingRespOwnerSetting ownerSetting;
        /**
         * 用户信息类型对应的中英文描述
         */
        @JsonProperty("privacy_desc")
        private Object privacyDesc;
        /**
         * 该小程序中引用了第三方sdk的信息说明
         */
        @JsonProperty("sdk_privacy_info_list")
        private List<WeChatGetPrivacySettingRespSdkPrivacyInfoList> sdkPrivacyInfoList;

        public Integer getCodeExist() {
            return codeExist;
        }

        public void setCodeExist(Integer codeExist) {
            this.codeExist = codeExist;
        }

        public List<String> getPrivacyList() {
            return privacyList;
        }

        public void setPrivacyList(List<String> privacyList) {
            this.privacyList = privacyList;
        }

        public List<WeChatGetPrivacySettingRespSettingList> getSettingList() {
            return settingList;
        }

        public void setSettingList(List<WeChatGetPrivacySettingRespSettingList> settingList) {
            this.settingList = settingList;
        }

        public Integer getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(Integer updateTime) {
            this.updateTime = updateTime;
        }

        public WeChatGetPrivacySettingRespOwnerSetting getOwnerSetting() {
            return ownerSetting;
        }

        public void setOwnerSetting(WeChatGetPrivacySettingRespOwnerSetting ownerSetting) {
            this.ownerSetting = ownerSetting;
        }

        public Object getPrivacyDesc() {
            return privacyDesc;
        }

        public void setPrivacyDesc(Object privacyDesc) {
            this.privacyDesc = privacyDesc;
        }

        public List<WeChatGetPrivacySettingRespSdkPrivacyInfoList> getSdkPrivacyInfoList() {
            return sdkPrivacyInfoList;
        }

        public void setSdkPrivacyInfoList(List<WeChatGetPrivacySettingRespSdkPrivacyInfoList> sdkPrivacyInfoList) {
            this.sdkPrivacyInfoList = sdkPrivacyInfoList;
        }
    }

    class WeChatUploadPrivacySettingReq {
        /**
         * 只支持传txt文件
         */
        @JsonProperty("file")
        private String file;

        public String getFile() {
            return file;
        }

        public void setFile(String file) {
            this.file = file;
        }
    }

    class WeChatUploadPrivacySettingResp extends WeChatBaseResp {
        /**
         * 文件的media_id
         */
        @JsonProperty("ext_file_media_id")
        private String extFileMediaId;

        public String getExtFileMediaId() {
            return extFileMediaId;
        }

        public void setExtFileMediaId(String extFileMediaId) {
            this.extFileMediaId = extFileMediaId;
        }
    }
}
