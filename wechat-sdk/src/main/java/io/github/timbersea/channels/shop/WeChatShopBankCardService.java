package io.github.timbersea.channels.shop;


import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.List;

/**
 * 微信小店 - 银行卡接口
 * 官方文档地址：<a href="https://developers.weixin.qq.com/doc/store/shop/API/index.md">https://developers.weixin.qq.com/doc/store/shop/API/index.md</a>
 *
 * @author auto-gen
 */
public interface WeChatShopBankCardService {

    /**
     * 根据卡号查银行信息
     * 接口英文名：ecgetbankbynum
     * 该接口可根据卡号查询银行信息
     */
    @POST("shop/funds/getbankbynum")
    WeChatEcgetbankbynumResp ecgetbankbynum(
            @Body WeChatEcgetbankbynumReq req);

    /**
     * 搜索银行列表
     * 接口英文名：ecgetbanklist
     * 可通过该接口搜索银行列表
     */
    @POST("shop/funds/getbanklist")
    WeChatEcgetbanklistResp ecgetbanklist(
            @Body WeChatEcgetbanklistReq req);

    /**
     * 查询城市列表
     * 接口英文名：ecgetcity
     * 可通过该接口查询省份的所有城市
     */
    @POST("shop/funds/getcity")
    WeChatEcgetcityResp ecgetcity(
            @Body WeChatEcgetcityReq req);

    /**
     * 查询大陆银行省份列表
     * 接口英文名：ecgetprovince
     * 可通过该接口查询大陆银行省份列表
     */
    @POST("shop/funds/getprovince")
    WeChatEcgetprovinceResp ecgetprovince();

    /**
     * 查询支行列表
     * 接口英文名：ecgetsubbranch
     * 可通过该接口查询支行列表
     */
    @POST("shop/funds/getsubbranch")
    WeChatEcgetsubbranchResp ecgetsubbranch(
            @Body WeChatEcgetsubbranchReq req);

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

    class WeChatEcgetbankbynumReq {
        /**
         * 银行卡号
         */
        @JsonProperty("account_number")
        private String accountNumber;

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }
    }

    class WeChatEcgetbankbynumRespData {
        /**
         * 银行编码
         */
        @JsonProperty("bank_code")
        private String bankCode;
        /**
         * 银行联号
         */
        @JsonProperty("bank_id")
        private Integer bankId;
        /**
         * 银行名称（不包括支行）
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 是否需要填写支行信息
         */
        @JsonProperty("need_branch")
        private Boolean needBranch;
        /**
         * 开户银行
         */
        @JsonProperty("account_bank")
        private String accountBank;

        public String getBankCode() {
            return bankCode;
        }

        public void setBankCode(String bankCode) {
            this.bankCode = bankCode;
        }

        public Integer getBankId() {
            return bankId;
        }

        public void setBankId(Integer bankId) {
            this.bankId = bankId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public Boolean getNeedBranch() {
            return needBranch;
        }

        public void setNeedBranch(Boolean needBranch) {
            this.needBranch = needBranch;
        }

        public String getAccountBank() {
            return accountBank;
        }

        public void setAccountBank(String accountBank) {
            this.accountBank = accountBank;
        }
    }

    class WeChatEcgetbankbynumResp extends WeChatBaseResp {
        /**
         * 银行信息
         */
        @JsonProperty("data")
        private List<WeChatEcgetbankbynumRespData> data;
        /**
         * 总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatEcgetbankbynumRespData> getData() {
            return data;
        }

        public void setData(List<WeChatEcgetbankbynumRespData> data) {
            this.data = data;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatEcgetbanklistReq {
        /**
         * 偏移量
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 每页数据大小
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;
        /**
         * 银行关键字
         * 非必填
         */
        @JsonProperty("key_words")
        private String keyWords;
        /**
         * 银行类型(1:对私银行,2:对公银行; 默认对公)
         * 非必填
         */
        @JsonProperty("bank_type")
        private Integer bankType;

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }

        public String getKeyWords() {
            return keyWords;
        }

        public void setKeyWords(String keyWords) {
            this.keyWords = keyWords;
        }

        public Integer getBankType() {
            return bankType;
        }

        public void setBankType(Integer bankType) {
            this.bankType = bankType;
        }
    }

    class WeChatEcgetbanklistRespData {
        /**
         * 银行编码
         */
        @JsonProperty("bank_code")
        private String bankCode;
        /**
         * 银行联号
         */
        @JsonProperty("bank_id")
        private Integer bankId;
        /**
         * 银行名称（不包括支行）
         */
        @JsonProperty("bank_name")
        private String bankName;
        /**
         * 是否需要填写支行信息
         */
        @JsonProperty("need_branch")
        private Boolean needBranch;
        /**
         * 银行类型(1.对公，2.对私)
         */
        @JsonProperty("bank_type")
        private Integer bankType;
        /**
         * 开户银行
         */
        @JsonProperty("account_bank")
        private String accountBank;

        public String getBankCode() {
            return bankCode;
        }

        public void setBankCode(String bankCode) {
            this.bankCode = bankCode;
        }

        public Integer getBankId() {
            return bankId;
        }

        public void setBankId(Integer bankId) {
            this.bankId = bankId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }

        public Boolean getNeedBranch() {
            return needBranch;
        }

        public void setNeedBranch(Boolean needBranch) {
            this.needBranch = needBranch;
        }

        public Integer getBankType() {
            return bankType;
        }

        public void setBankType(Integer bankType) {
            this.bankType = bankType;
        }

        public String getAccountBank() {
            return accountBank;
        }

        public void setAccountBank(String accountBank) {
            this.accountBank = accountBank;
        }
    }

    class WeChatEcgetbanklistResp extends WeChatBaseResp {
        /**
         * 银行账号数据
         */
        @JsonProperty("data")
        private List<WeChatEcgetbanklistRespData> data;

        public List<WeChatEcgetbanklistRespData> getData() {
            return data;
        }

        public void setData(List<WeChatEcgetbanklistRespData> data) {
            this.data = data;
        }
    }

    class WeChatEcgetcityReq {
        /**
         * 省份编码
         */
        @JsonProperty("province_code")
        private Integer provinceCode;

        public Integer getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(Integer provinceCode) {
            this.provinceCode = provinceCode;
        }
    }

    class WeChatEcgetcityRespData {
        /**
         * 城市名称
         */
        @JsonProperty("city_name")
        private String cityName;
        /**
         * 城市编号(获取支行参数)
         */
        @JsonProperty("city_code")
        private Integer cityCode;
        /**
         * 开户银行省市编码
         */
        @JsonProperty("bank_address_code")
        private String bankAddressCode;

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public Integer getCityCode() {
            return cityCode;
        }

        public void setCityCode(Integer cityCode) {
            this.cityCode = cityCode;
        }

        public String getBankAddressCode() {
            return bankAddressCode;
        }

        public void setBankAddressCode(String bankAddressCode) {
            this.bankAddressCode = bankAddressCode;
        }
    }

    class WeChatEcgetcityResp extends WeChatBaseResp {
        /**
         * 城市信息列表
         */
        @JsonProperty("data")
        private List<WeChatEcgetcityRespData> data;
        /**
         * 总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatEcgetcityRespData> getData() {
            return data;
        }

        public void setData(List<WeChatEcgetcityRespData> data) {
            this.data = data;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatEcgetprovinceRespData {
        /**
         * 省份简称
         */
        @JsonProperty("province_name")
        private String provinceName;
        /**
         * 省份编码（可用于获取城市列表）
         */
        @JsonProperty("province_code")
        private Integer provinceCode;

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public Integer getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(Integer provinceCode) {
            this.provinceCode = provinceCode;
        }
    }

    class WeChatEcgetprovinceResp extends WeChatBaseResp {
        /**
         * 省份信息
         */
        @JsonProperty("data")
        private List<WeChatEcgetprovinceRespData> data;
        /**
         * 总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;

        public List<WeChatEcgetprovinceRespData> getData() {
            return data;
        }

        public void setData(List<WeChatEcgetprovinceRespData> data) {
            this.data = data;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }
    }

    class WeChatEcgetsubbranchReq {
        /**
         * 银行编码,通过查询银行信息或者搜索银行信息获取
         */
        @JsonProperty("bank_code")
        private String bankCode;
        /**
         * 城市编号,通过查询城市列表获取
         */
        @JsonProperty("city_code")
        private Integer cityCode;
        /**
         * 偏移量
         * 非必填
         */
        @JsonProperty("offset")
        private Integer offset;
        /**
         * 限制个数
         * 非必填
         */
        @JsonProperty("limit")
        private Integer limit;

        public String getBankCode() {
            return bankCode;
        }

        public void setBankCode(String bankCode) {
            this.bankCode = bankCode;
        }

        public Integer getCityCode() {
            return cityCode;
        }

        public void setCityCode(Integer cityCode) {
            this.cityCode = cityCode;
        }

        public Integer getOffset() {
            return offset;
        }

        public void setOffset(Integer offset) {
            this.offset = offset;
        }

        public Integer getLimit() {
            return limit;
        }

        public void setLimit(Integer limit) {
            this.limit = limit;
        }
    }

    class WeChatEcgetsubbranchRespData {
        /**
         * 银行联号
         */
        @JsonProperty("bank_id")
        private Integer bankId;
        /**
         * 银行名称（不包括支行）
         */
        @JsonProperty("bank_name")
        private String bankName;

        public Integer getBankId() {
            return bankId;
        }

        public void setBankId(Integer bankId) {
            this.bankId = bankId;
        }

        public String getBankName() {
            return bankName;
        }

        public void setBankName(String bankName) {
            this.bankName = bankName;
        }
    }

    class WeChatEcgetsubbranchResp extends WeChatBaseResp {
        /**
         * 其他银行信息
         */
        @JsonProperty("data")
        private List<WeChatEcgetsubbranchRespData> data;
        /**
         * 总数
         */
        @JsonProperty("total_count")
        private Integer totalCount;
        /**
         * 当前分页数量
         */
        @JsonProperty("count")
        private Integer count;
        /**
         * 银行编码
         */
        @JsonProperty("account_bank_code")
        private Integer accountBankCode;
        /**
         * 银行别名
         */
        @JsonProperty("bank_alias")
        private String bankAlias;
        /**
         * 银行别名编码
         */
        @JsonProperty("bank_alias_code")
        private String bankAliasCode;
        /**
         * 银行名称
         */
        @JsonProperty("account_bank")
        private String accountBank;

        public List<WeChatEcgetsubbranchRespData> getData() {
            return data;
        }

        public void setData(List<WeChatEcgetsubbranchRespData> data) {
            this.data = data;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }

        public Integer getAccountBankCode() {
            return accountBankCode;
        }

        public void setAccountBankCode(Integer accountBankCode) {
            this.accountBankCode = accountBankCode;
        }

        public String getBankAlias() {
            return bankAlias;
        }

        public void setBankAlias(String bankAlias) {
            this.bankAlias = bankAlias;
        }

        public String getBankAliasCode() {
            return bankAliasCode;
        }

        public void setBankAliasCode(String bankAliasCode) {
            this.bankAliasCode = bankAliasCode;
        }

        public String getAccountBank() {
            return accountBank;
        }

        public void setAccountBank(String accountBank) {
            this.accountBank = accountBank;
        }
    }
}
