package io.github.timbersea.pay.marketing.smartcircle;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * 微信支付 - 智慧商圈
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPaySmartCircleService {

    /**
     * 通过此API，商圈商户/服务商可自行查询用户的商圈会员积分服务授权状态。 - 接口频率：150QPS - 前置条件：商圈商户/服务商已开通支付即积分产品功能
     */
    @GET("/v3/businesscircle/user-authorizations/{openid}")
    QueryCircleAuthorizationResp queryCircleAuthorization(@Path("openid") String openid, @Query("appid") String appid);

    /**
     * 通过此API，商圈商户/服务商可针对微信支付前序推送给商圈系统的会员支付结果通知，告知微信支付系统该笔交易的会员积分情况。 注意： 接入顺序 1. “商圈会员快速积分”小程序插件开发文档 2.
     * 商圈会员积分服务授权结果通知（用户在商圈小程序完成会员积分服务授权后，会将用户的授权情况发送至开通时配置的会员积分服务开通回调地址） 3. 商圈会员场内支付结果通知（…
     */
    @POST("/v3/businesscircle/points/notify")
    Void syncCirclePoints(@Body SyncCirclePointsReq req);

    /**
     * 通过此API，商圈商户/服务商可以自行查询已授权“商圈会员积分服务”的会员用户当日在该商圈的待积分状态。 注意： - 商户上送敏感信息时需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明 以及
     * 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考 获取平台证书序列号、 平台证书加密敏感信息指引 - 商圈已对接完成商圈会员3.…
     */
    @GET("/v3/businesscircle/users/{openid}/points/commit_status")
    QueryCirclePointsCommitStatusResp queryCirclePointsCommitStatus(@Path("openid") String openid,
                                                                    @Query("sub_mchid") String subMchid, @Query(
                                                                            "brandid") Long brandid,
                                                                    @Query("appid") String appid);

    /**
     * 通过此API，商圈商户/服务商可将会员的停车状态同步给微信支付，以辅助判断用户到场，用户在商圈内门店消费可自动积商圈会员积分。 注意： 商户上送敏感信息时需要使用微信支付公钥加密（推荐），请参考 获取微信支付公钥ID说明
     * 以及 微信支付公钥加密敏感信息指引，也可以使用微信支付平台证书公钥加密，参考 获取平台证书序列号、 平台证书加密敏感信息指引 接入顺序 1…
     */
    @POST("/v3/businesscircle/parkings")
    Void syncCircleParking(@Body SyncCircleParkingReq req);

    class QueryCircleAuthorizationResp {
        /**
         * 【顾客OpenID】 顾客授权时使用的小程序上的OpenID
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【授权状态】 顾客授权商圈积分结果，1."UNAUTHORIZED":未授权 ，2."AUTHORIZED":已授权 ，3."DEAUTHORIZED":已取消授权 可选取值： - UNAUTHORIZED:
         * 顾客无授权商圈进行支付即积分的记录 - AUTHORIZED: 顾客已授权商圈进行支付即积分的能力 - DEA…
         */
        @JsonProperty("authorize_state")
        private String authorizeState;
        /**
         * 【授权时间】 顾客成功授权商圈积分的时间
         */
        @JsonProperty("authorize_time")
        private String authorizeTime;
        /**
         * 【取消授权时间】 顾客关闭授权商圈积分的时间
         */
        @JsonProperty("deauthorize_time")
        private String deauthorizeTime;

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getAuthorizeState() {
            return authorizeState;
        }

        public void setAuthorizeState(String authorizeState) {
            this.authorizeState = authorizeState;
        }

        public String getAuthorizeTime() {
            return authorizeTime;
        }

        public void setAuthorizeTime(String authorizeTime) {
            this.authorizeTime = authorizeTime;
        }

        public String getDeauthorizeTime() {
            return deauthorizeTime;
        }

        public void setDeauthorizeTime(String deauthorizeTime) {
            this.deauthorizeTime = deauthorizeTime;
        }

    }

    class SyncCirclePointsReq {
        /**
         * 【商圈商户ID】 当以服务商模式管理商圈积分能力时，则要带上商圈商户ID，否则留空
         */
        @JsonProperty("sub_mchid")
        private String subMchid;
        /**
         * 【微信订单号】 积分类型为WECHATPAY_POINTS时，须为微信支付推送的商圈内交易通知里携带的微信订单号；积分类型为UNIFIED_MCH_POINTS时，须为顾客在该商圈统收商户号下支付成功的微信订单号
         */
        @JsonProperty("transaction_id")
        private String transactionId;
        /**
         * 【小程序AppID】 顾客授权积分时使用的小程序的AppID。积分类型为WECHATPAY_POINTS时必填；积分类型为UNIFIED_MCH_POINTS时选填
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【顾客OpenID】 顾客授权时使用的小程序上的OpenID。积分类型为WECHATPAY_POINTS时必填；积分类型为UNIFIED_MCH_POINTS时选填，但填写了appid
         * 时必填，填写后用于校验该交易是否属于该OpenID对应的顾客
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【是否获得积分】 用于标明此单是否获得积分，true为获得积分，false为未获得
         */
        @JsonProperty("earn_points")
        private Boolean earnPoints;
        /**
         * 【订单新增积分值】 顾客此笔交易新增的积分值
         */
        @JsonProperty("increased_points")
        private Long increasedPoints;
        /**
         * 【积分更新时间】 为顾客此笔交易成功积分的时间
         */
        @JsonProperty("points_update_time")
        private String pointsUpdateTime;
        /**
         * 【未获得积分的备注信息】 当未获得积分时，提供未获得积分的原因等备注信息
         */
        @JsonProperty("no_points_remarks")
        private String noPointsRemarks;
        /**
         * 【顾客积分总额】 当前顾客积分总额
         */
        @JsonProperty("total_points")
        private Long totalPoints;
        /**
         * 【门店名称】 顾客此笔交易所在的门店名称，用于积分到账消息中的门店展示。积分类型为UNIFIED_MCH_POINTS时必填；积分类型为WECHATPAY_POINTS时选填。
         */
        @JsonProperty("shop_name")
        private String shopName;
        /**
         * 【积分类型】 此笔积分对应的交易类型，不传时默认按WECHATPAY_POINTS处理 可选取值 WECHATPAY_POINTS: 微信支付推送的商圈内交易通知所对应的积分，不传积分类型时默认按此类型处理
         * UNIFIED_MCH_POINTS: 商圈可识别的统收商户号交易所对应的积分，需同时传入门店名称
         */
        @JsonProperty("point_type")
        private String pointType;
        /**
         * 【门店编号】 顾客此笔交易所在门店在商圈系统中的门店编号，用于跟商圈自身已有的商户识别码对齐
         */
        @JsonProperty("shop_number")
        private String shopNumber;

        public String getSubMchid() {
            return subMchid;
        }

        public void setSubMchid(String subMchid) {
            this.subMchid = subMchid;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Boolean getEarnPoints() {
            return earnPoints;
        }

        public void setEarnPoints(Boolean earnPoints) {
            this.earnPoints = earnPoints;
        }

        public Long getIncreasedPoints() {
            return increasedPoints;
        }

        public void setIncreasedPoints(Long increasedPoints) {
            this.increasedPoints = increasedPoints;
        }

        public String getPointsUpdateTime() {
            return pointsUpdateTime;
        }

        public void setPointsUpdateTime(String pointsUpdateTime) {
            this.pointsUpdateTime = pointsUpdateTime;
        }

        public String getNoPointsRemarks() {
            return noPointsRemarks;
        }

        public void setNoPointsRemarks(String noPointsRemarks) {
            this.noPointsRemarks = noPointsRemarks;
        }

        public Long getTotalPoints() {
            return totalPoints;
        }

        public void setTotalPoints(Long totalPoints) {
            this.totalPoints = totalPoints;
        }

        public String getShopName() {
            return shopName;
        }

        public void setShopName(String shopName) {
            this.shopName = shopName;
        }

        public String getPointType() {
            return pointType;
        }

        public void setPointType(String pointType) {
            this.pointType = pointType;
        }

        public String getShopNumber() {
            return shopNumber;
        }

        public void setShopNumber(String shopNumber) {
            this.shopNumber = shopNumber;
        }

    }

    class QueryCirclePointsCommitStatusResp {
        /**
         * 【商圈会员待积分状态】 商圈会员待积分状态 可选取值： - PENDING: 商圈会员有待提交的积分记录，可引导会员跳转插件提交积分申请 - FINISHED: 商圈会员没有待提交的积分记录
         */
        @JsonProperty("points_commit_status")
        private String pointsCommitStatus;

        public String getPointsCommitStatus() {
            return pointsCommitStatus;
        }

        public void setPointsCommitStatus(String pointsCommitStatus) {
            this.pointsCommitStatus = pointsCommitStatus;
        }

    }

    class SyncCircleParkingReq {
        /**
         * 【子商户号】 微信支付分配的子商户号，服务商模式下必传
         */
        @JsonProperty("sub_mchid")
        private String subMchid;
        /**
         * 【品牌ID】 调用方商户号对应的品牌brandid，调用方商户号需为此品牌brandid的品牌主商户号或品牌服务商商户号
         */
        @JsonProperty("brandid")
        private Long brandid;
        /**
         * 【应用ID】 支持服务号、小程序等类型的AppID，需已与brandid完成下单AppID绑定
         */
        @JsonProperty("appid")
        private String appid;
        /**
         * 【用户标识】 用户在商户对应AppID下的唯一标识
         */
        @JsonProperty("openid")
        private String openid;
        /**
         * 【车牌号】 首位需为省份的中文简称，第二位起支持大写字母、数字、中文
         */
        @JsonProperty("plate_number")
        private String plateNumber;
        /**
         * 【状态】 停车状态，服务商模式下必传 可选取值： - IN: 用户开车进入商圈 - OUT: 用户开车离开商圈
         */
        @JsonProperty("state")
        private String state;
        /**
         * 【时间】 在场状态更新时间，按照使用rfc3339所定义的格式，格式为yyyy-MM-DDThh:mm:ss+TIMEZONE
         */
        @JsonProperty("time")
        private String time;

        public String getSubMchid() {
            return subMchid;
        }

        public void setSubMchid(String subMchid) {
            this.subMchid = subMchid;
        }

        public Long getBrandid() {
            return brandid;
        }

        public void setBrandid(Long brandid) {
            this.brandid = brandid;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

    }
}
