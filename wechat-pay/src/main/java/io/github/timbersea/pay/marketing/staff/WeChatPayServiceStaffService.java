package io.github.timbersea.pay.marketing.staff;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

/**
 * 微信支付 - 支付即服务
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayServiceStaffService {

    /**
     * 用于为商户注册服务人员使用。 注意： - 调用接口前商家需完成支付即服务产品的 开通和设置。若服务商为特约商户调用接口，需在特约商户开通并完成产品设置后，与特约商户建立产品授权关系。 *
     */
    @POST("/v3/smartguide/guides")
    CreateGuideResp createGuide(@Body CreateGuideReq req);

    /**
     * 用于在顾客下单后为顾客分配服务人员使用。 注意： - 调用服务人员分配接口需在完成支付之前，若分配服务人员晚于支付完成，则将无法在支付凭证上出现服务人员名片入口。 *
     */
    @POST("/v3/smartguide/guides/{guide_id}/assign")
    Void assignGuide(@Path("guide_id") String guideId, @Body AssignGuideReq req);

    /**
     * 用于为商户更新门店服务人员的姓名、头像等信息。 注意： 个人微信商家、企业微信商家均支持服务人员信息更新
     */
    @PATCH("/v3/smartguide/guides/{guide_id}")
    Void updateGuide(@Path("guide_id") String guideId, @Body UpdateGuideReq req);

    /**
     * 用于查询已注册的服务人员ID等信息。 注意： 个人微信商家 1. 传入门店ID，查询该门店下的所有已注册服务人员的信息（每次查询不可超过10条） 2.
     * 传入服务人员的工号（服务人员注册时填写）或手机号，查询单个服务人员的信息。 企业微信商家 1. 传入门店ID，查询该门店下的所有已注册服务人员的信息（每次查询不可超过10条） 2. 传入服务人员的企业微信员工…
     */
    @GET("/v3/smartguide/guides")
    QueryGuidesResp queryGuides(@Query("store_id") Long storeId, @Query("userid") String userid,
                                @Query("mobile") String mobile, @Query("work_id") String workId,
                                @Query("limit") Long limit, @Query("offset") Long offset);

    class CreateGuideReq {
        /**
         * 【企业ID】 商户的企业微信唯一标识
         */
        @JsonProperty("corpid")
        private String corpid;
        /**
         * 【门店ID】 门店在微信支付商户平台的唯一标识
         */
        @JsonProperty("store_id")
        private Long storeId;
        /**
         * 【企业微信的员工ID】 员工在商户企业微信通讯录使用的唯一标识
         */
        @JsonProperty("userid")
        private String userid;
        /**
         * 【企业微信的员工姓名】 员工在商户企业微信通讯录上的姓名，该字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考
         * 获取平台证书序列号、 平台证书加密敏感信息指引
         */
        @JsonProperty("name")
        private String name;
        /**
         * 【手机号码】 员工在商户企业微信通讯录上设置的手机号码，该字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考
         * 获取平台证书序列号、 平台证书加密敏感信息指引
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 【员工个人二维码URL】 员工在商户企业微信通讯录上的二维码串
         */
        @JsonProperty("qr_code")
        private String qrCode;
        /**
         * 【头像URL】 员工在商户企业微信通讯录上头像的URL
         */
        @JsonProperty("avatar")
        private String avatar;
        /**
         * 【群二维码URL】 员工所在的企业微信群的“群活码”二维码
         */
        @JsonProperty("group_qrcode")
        private String groupQrcode;

        public String getCorpid() {
            return corpid;
        }

        public void setCorpid(String corpid) {
            this.corpid = corpid;
        }

        public Long getStoreId() {
            return storeId;
        }

        public void setStoreId(Long storeId) {
            this.storeId = storeId;
        }

        public String getUserid() {
            return userid;
        }

        public void setUserid(String userid) {
            this.userid = userid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getQrCode() {
            return qrCode;
        }

        public void setQrCode(String qrCode) {
            this.qrCode = qrCode;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getGroupQrcode() {
            return groupQrcode;
        }

        public void setGroupQrcode(String groupQrcode) {
            this.groupQrcode = groupQrcode;
        }

    }

    class CreateGuideResp {
        /**
         * 【服务人员ID】 导购在导购系统中的唯一标识
         */
        @JsonProperty("guide_id")
        private String guideId;

        public String getGuideId() {
            return guideId;
        }

        public void setGuideId(String guideId) {
            this.guideId = guideId;
        }

    }

    class AssignGuideReq {
        /**
         * 【商户订单号】 商户系统内部订单号，要求32个字符内，只能是数字、大小写字母_-|* ，且在同一个商户号下唯一
         */
        @JsonProperty("out_trade_no")
        private String outTradeNo;

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }

    }

    class UpdateGuideReq {
        /**
         * 【服务人员姓名】需更新的服务人员姓名，不更新不需传入，该字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考
         * 获取平台证书序列号、 平台证书加密敏感信息指引
         */
        @JsonProperty("name")
        private String name;
        /**
         * 【服务人员手机号码】需更新的服务人员手机号码，不更新不需传入，该字段需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考
         * 获取平台证书序列号、 平台证书加密敏感信息指引
         */
        @JsonProperty("mobile")
        private String mobile;
        /**
         * 【服务人员二维码URL】 需更新的服务人员二维码，不更新不需传入 企业微信商家适用，个人微信商家不可用
         */
        @JsonProperty("qr_code")
        private String qrCode;
        /**
         * 【服务人员头像URL】 需更新的服务人员头像URL，不更新不需传入
         */
        @JsonProperty("avatar")
        private String avatar;
        /**
         * 【群二维码URL】 需更新的服务人员所在的企业微信群的“群活码”二维码串
         */
        @JsonProperty("group_qrcode")
        private String groupQrcode;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getQrCode() {
            return qrCode;
        }

        public void setQrCode(String qrCode) {
            this.qrCode = qrCode;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getGroupQrcode() {
            return groupQrcode;
        }

        public void setGroupQrcode(String groupQrcode) {
            this.groupQrcode = groupQrcode;
        }

    }

    class QueryGuidesResp {
        /**
         * 【服务人员列表】
         */
        @JsonProperty("data")
        private List<Data> data;
        /**
         * 【服务人员数量】 符合条件筛选的服务人员数量
         */
        @JsonProperty("total_count")
        private Long totalCount;
        /**
         * 【最大资源条数】 该次请求可返回的最大资源条数，不大于10
         */
        @JsonProperty("limit")
        private Long limit;
        /**
         * 【请求资源起始位置】 该次请求资源的起始位置，默认值为0
         */
        @JsonProperty("offset")
        private Long offset;

        public List<Data> getData() {
            return data;
        }

        public void setData(List<Data> data) {
            this.data = data;
        }

        public Long getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
        }

        public Long getLimit() {
            return limit;
        }

        public void setLimit(Long limit) {
            this.limit = limit;
        }

        public Long getOffset() {
            return offset;
        }

        public void setOffset(Long offset) {
            this.offset = offset;
        }


        class Data {
            /**
             * 【服务人员ID】 导购在导购系统中的唯一标识
             */
            @JsonProperty("guide_id")
            private String guideId;
            /**
             * 【门店ID】 门店在微信支付商户平台的唯一标识
             */
            @JsonProperty("store_id")
            private Long storeId;
            /**
             * 【服务人员姓名】员工在商户企业微信通讯录上的姓名，该字段需进行解密处理，具体解密方法详见 如何使用API证书解密敏感字段
             */
            @JsonProperty("name")
            private String name;
            /**
             * 【手机号码】服务人员通过小程序注册时填写的手机号码，使用微信商家不返回，该字段需进行解密处理，具体解密方法详见 如何使用API证书解密敏感字段
             */
            @JsonProperty("mobile")
            private String mobile;
            /**
             * 【企业微信的员工ID】 员工在商户企业微信通讯录使用的唯一标识，使用微信商家不返回
             */
            @JsonProperty("userid")
            private String userid;
            /**
             * 【工号】 服务人员通过小程序注册时填写的工号，使用微信商家不返回
             */
            @JsonProperty("work_id")
            private String workId;

            public String getGuideId() {
                return guideId;
            }

            public void setGuideId(String guideId) {
                this.guideId = guideId;
            }

            public Long getStoreId() {
                return storeId;
            }

            public void setStoreId(Long storeId) {
                this.storeId = storeId;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getMobile() {
                return mobile;
            }

            public void setMobile(String mobile) {
                this.mobile = mobile;
            }

            public String getUserid() {
                return userid;
            }

            public void setUserid(String userid) {
                this.userid = userid;
            }

            public String getWorkId() {
                return workId;
            }

            public void setWorkId(String workId) {
                this.workId = workId;
            }

        }
    }
}
