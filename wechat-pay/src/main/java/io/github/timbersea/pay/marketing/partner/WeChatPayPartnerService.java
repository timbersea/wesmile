package io.github.timbersea.pay.marketing.partner;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 委托营销
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayPartnerService {

    /**
     * 为商户提供合作关系列表的查询能力。
     */
    @GET("/v3/marketing/partnerships")
    QueryPartnershipsResp queryPartnerships(@Query("limit") Long limit, @Query("offset") Long offset, @Query("partner"
    ) String partner, @Query("authorized_data") String authorizedData);

    /**
     * 建立合作关系接口主要为商户提供营销资源的授权能力，可授权给其他商户或小程序，方便商户间的互利合作。
     */
    @POST("/v3/marketing/partnerships/build")
    BuildPartnershipResp buildPartnership(@Body BuildPartnershipReq req);

    class QueryPartnershipsResp {
        /**
         * 【合作关系结果集】 合作关系查询结果集。如查询结果为0，将在控制流返回错误
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【分页页码】 分页页码
         */
        @JsonProperty("offset")
        private Long offset;
        /**
         * 【分页大小】 分页大小
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【总数量】 总数量，当offset=0或者当前查询为空时返回
         */
        @JsonProperty("total_count")
        private Long totalCount;

        public List<Data> getData() {
            return data;
        }

        public void setData(List<Data> data) {
            this.data = data;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }


        class Data {
            /**
             * 【合作方信息】 合作方信息
             */
            @JsonProperty("partner")
            private Partner partner;
            /**
             * 【被授权数据】 被授权数据
             */
            @JsonProperty("authorized_data")
            private AuthorizedData authorizedData;
            /**
             * 【建立合作关系时间】 建立合作关系时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UT…
             */
            @JsonProperty("build_time")
            private String buildTime;
            /**
             * 【终止合作关系时间】 终止合作关系时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UT…
             */
            @JsonProperty("terminate_time")
            private String terminateTime;
            /**
             * 【创建时间】 创建时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
             * .sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北…
             */
            @JsonProperty("create_time")
            private String createTime;
            /**
             * 【更新时间】 更新时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
             * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss
             * .sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC 8小时，即北…
             */
            @JsonProperty("update_time")
            private String updateTime;

            public Partner getPartner() {
                return partner;
            }

            public void setPartner(Partner partner) {
                this.partner = partner;
            }

            public AuthorizedData getAuthorizedData() {
                return authorizedData;
            }

            public void setAuthorizedData(AuthorizedData authorizedData) {
                this.authorizedData = authorizedData;
            }

            public String getBuildTime() {
                return buildTime;
            }

            public void setBuildTime(String buildTime) {
                this.buildTime = buildTime;
            }

            public String getTerminateTime() {
                return terminateTime;
            }

            public void setTerminateTime(String terminateTime) {
                this.terminateTime = terminateTime;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(String updateTime) {
                this.updateTime = updateTime;
            }


            class Partner {
                /**
                 * 【合作方类别】 合作方类别，枚举值见文档 可选取值： APPID: 合作方为Appid MERCHANT: 合作方为商户
                 */
                @JsonProperty("type")
                private String type;
                /**
                 * 【合作方Appid】 合作方Appid,合作方类别为APPID时必填
                 */
                @JsonProperty("appid")
                private String appid;
                /**
                 * 【合作方商户ID】 合作方商户ID，合作方类别为MERCHANT时必填
                 */
                @JsonProperty("merchant_id")
                private String merchantId;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getAppid() {
                    return appid;
                }

                public void setAppid(String appid) {
                    this.appid = appid;
                }

                public String getMerchantId() {
                    return merchantId;
                }

                public void setMerchantId(String merchantId) {
                    this.merchantId = merchantId;
                }

            }

            class AuthorizedData {
                /**
                 * 【授权业务类别】 授权业务类别，枚举值见文档 可选取值： FAVOR_STOCK: 授权业务类型-代金券批次 BUSIFAVOR_STOCK: 授权业务类型-商家券批次
                 */
                @JsonProperty("business_type")
                private String businessType;
                /**
                 * 【授权批次ID】 授权批次ID，授权业务类别为券批次时必填
                 */
                @JsonProperty("stock_id")
                private String stockId;

                public String getBusinessType() {
                    return businessType;
                }

                public void setBusinessType(String businessType) {
                    this.businessType = businessType;
                }

                public String getStockId() {
                    return stockId;
                }

                public void setStockId(String stockId) {
                    this.stockId = stockId;
                }

            }
        }
    }

    class BuildPartnershipReq {
        /**
         * 【合作方信息】 合作方信息
         */
        @JsonProperty("partner")
        private Partner partner;
        /**
         * 【被授权数据】 被授权数据
         */
        @JsonProperty("authorized_data")
        private AuthorizedData authorizedData;

        public Partner getPartner() {
            return partner;
        }

        public void setPartner(Partner partner) {
            this.partner = partner;
        }

        public AuthorizedData getAuthorizedData() {
            return authorizedData;
        }

        public void setAuthorizedData(AuthorizedData authorizedData) {
            this.authorizedData = authorizedData;
        }


        class Partner {
            /**
             * 【合作方类别】 合作方类别，枚举值见文档 可选取值 APPID: 合作方为Appid MERCHANT: 合作方为商户
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【合作方Appid】 合作方Appid，合作方类别为APPID时必填，需要与 stock_id 对应的“归属商户号”存在绑定关系，详见： 管理商户号绑定的APPID账号
             */
            @JsonProperty("appid")
            private String appid;
            /**
             * 【合作方商户ID】 合作方商户ID，合作方类别为MERCHANT时必填
             */
            @JsonProperty("merchant_id")
            private String merchantId;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAppid() {
                return appid;
            }

            public void setAppid(String appid) {
                this.appid = appid;
            }

            public String getMerchantId() {
                return merchantId;
            }

            public void setMerchantId(String merchantId) {
                this.merchantId = merchantId;
            }

        }

        class AuthorizedData {
            /**
             * 【授权业务类别】 授权业务类别，枚举值见文档 可选取值 FAVOR_STOCK: 授权业务类型-代金券批次 BUSIFAVOR_STOCK: 授权业务类型-商家券批次
             */
            @JsonProperty("business_type")
            private String businessType;
            /**
             * 【授权批次ID】 授权批次ID，授权业务类别为券批次时必填
             */
            @JsonProperty("stock_id")
            private String stockId;

            public String getBusinessType() {
                return businessType;
            }

            public void setBusinessType(String businessType) {
                this.businessType = businessType;
            }

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

        }
    }

    class BuildPartnershipResp {
        /**
         * 【合作方信息】 合作方信息
         */
        @JsonProperty("partner")
        private Partner partner;
        /**
         * 【被授权数据】 被授权数据
         */
        @JsonProperty("authorized_data")
        private AuthorizedData authorizedData;
        /**
         * 【合作状态】 合作状态，枚举值见文档 可选取值 ESTABLISHED: 合作状态-已建立 TERMINATED: 合作状态-已终止
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【建立合作关系时间】 建立合作关系时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UT…
         */
        @JsonProperty("build_time")
        private String buildTime;
        /**
         * 【创建时间】 创建时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC
         * 8小时，即北…
         */
        @JsonProperty("create_time")
        private String createTime;
        /**
         * 【更新时间】 更新时间，遵循 rfc3339 标准格式，格式为yyyy-MM-DDTHH:mm:ss
         * .sss+TIMEZONE，yyyy-MM-DD表示年月日，T出现在字符串中，表示time元素的开头，HH:mm:ss.sss表示时分秒毫秒，TIMEZONE表示时区（+08:00表示东八区时间，领先UTC
         * 8小时，即北…
         */
        @JsonProperty("update_time")
        private String updateTime;

        public Partner getPartner() {
            return partner;
        }

        public void setPartner(Partner partner) {
            this.partner = partner;
        }

        public AuthorizedData getAuthorizedData() {
            return authorizedData;
        }

        public void setAuthorizedData(AuthorizedData authorizedData) {
            this.authorizedData = authorizedData;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getBuildTime() {
            return buildTime;
        }

        public void setBuildTime(String buildTime) {
            this.buildTime = buildTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }


        class Partner {
            /**
             * 【合作方类别】 合作方类别，枚举值见文档 可选取值 APPID: 合作方为Appid MERCHANT: 合作方为商户
             */
            @JsonProperty("type")
            private String type;
            /**
             * 【合作方Appid】 合作方Appid，合作方类别为APPID时必填，需要与 stock_id 对应的“归属商户号”存在绑定关系，详见： 管理商户号绑定的APPID账号
             */
            @JsonProperty("appid")
            private String appid;
            /**
             * 【合作方商户ID】 合作方商户ID，合作方类别为MERCHANT时必填
             */
            @JsonProperty("merchant_id")
            private String merchantId;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getAppid() {
                return appid;
            }

            public void setAppid(String appid) {
                this.appid = appid;
            }

            public String getMerchantId() {
                return merchantId;
            }

            public void setMerchantId(String merchantId) {
                this.merchantId = merchantId;
            }

        }

        class AuthorizedData {
            /**
             * 【授权业务类别】 授权业务类别，枚举值见文档 可选取值 FAVOR_STOCK: 授权业务类型-代金券批次 BUSIFAVOR_STOCK: 授权业务类型-商家券批次
             */
            @JsonProperty("business_type")
            private String businessType;
            /**
             * 【授权批次ID】 授权批次ID，授权业务类别为券批次时必填
             */
            @JsonProperty("stock_id")
            private String stockId;

            public String getBusinessType() {
                return businessType;
            }

            public void setBusinessType(String businessType) {
                this.businessType = businessType;
            }

            public String getStockId() {
                return stockId;
            }

            public void setStockId(String stockId) {
                this.stockId = stockId;
            }

        }
    }
}
