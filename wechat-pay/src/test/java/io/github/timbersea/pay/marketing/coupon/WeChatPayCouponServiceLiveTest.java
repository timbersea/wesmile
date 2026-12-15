package io.github.timbersea.pay.marketing.coupon;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 代金券 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayCouponServiceLiveTest extends PayTestBase {

    private static WeChatPayCouponService api;

    private static WeChatPayCouponService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayCouponService.class);
        }
        return api;
    }

    @Test
    void activateCouponStock() {
        assumeConfigured();
        call(() -> api().activateCouponStock(PayTestBase.sample("stock_id"), new WeChatPayCouponService.ActivateCouponStockReq()));
    }

    @Test
    void pauseCouponStock() {
        assumeConfigured();
        call(() -> api().pauseCouponStock(PayTestBase.sample("stock_id"), new WeChatPayCouponService.PauseCouponStockReq()));
    }

    @Test
    void restartCouponStock() {
        assumeConfigured();
        call(() -> api().restartCouponStock(PayTestBase.sample("stock_id"), new WeChatPayCouponService.RestartCouponStockReq()));
    }

    @Test
    void createCouponStock() {
        assumeConfigured();
        call(() -> api().createCouponStock(new WeChatPayCouponService.CreateCouponStockReq()));
    }

    @Test
    void queryCouponStock() {
        assumeConfigured();
        call(() -> api().queryCouponStock(PayTestBase.sample("stock_id"), PayTestBase.sample("stock_creator_mchid")));
    }

    @Test
    void queryCouponStockMerchants() {
        assumeConfigured();
        call(() -> api().queryCouponStockMerchants(PayTestBase.sample("stock_id"), PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit"), PayTestBase.sample("stock_creator_mchid")));
    }

    @Test
    void queryCouponStocks() {
        assumeConfigured();
        call(() -> api().queryCouponStocks(PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit"), PayTestBase.sample("stock_creator_mchid"), PayTestBase.sample("create_start_time"), PayTestBase.sample("create_end_time"), PayTestBase.sample("status")));
    }

    @Test
    void issueCoupon() {
        assumeConfigured();
        call(() -> api().issueCoupon(PayTestBase.sample("openid"), new WeChatPayCouponService.IssueCouponReq()));
    }

    @Test
    void getCouponCallback() {
        assumeConfigured();
        call(() -> api().getCouponCallback(PayTestBase.mchId()));
    }

    @Test
    void queryUserCoupons() {
        assumeConfigured();
        call(() -> api().queryUserCoupons(PayTestBase.sample("openid"), PayTestBase.sample("appid"), PayTestBase.sample("stock_id"), PayTestBase.sample("status"), PayTestBase.sample("business_type"), PayTestBase.sample("creator_mchid"), PayTestBase.sample("available_mchid"), PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit")));
    }

    @Test
    void queryCouponStockItems() {
        assumeConfigured();
        call(() -> api().queryCouponStockItems(PayTestBase.sample("stock_id"), PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit"), PayTestBase.sample("stock_creator_mchid")));
    }

    @Test
    void downloadCouponUseFlow() {
        assumeConfigured();
        call(() -> api().downloadCouponUseFlow(PayTestBase.sample("stock_id")));
    }

    @Test
    void queryCouponDetail() {
        assumeConfigured();
        call(() -> api().queryCouponDetail(PayTestBase.sample("openid"), PayTestBase.sample("coupon_id"), PayTestBase.sample("appid")));
    }

    @Test
    void downloadCouponRefundFlow() {
        assumeConfigured();
        call(() -> api().downloadCouponRefundFlow(PayTestBase.sample("stock_id")));
    }

    @Test
    void uploadMarketingImage() {
        assumeConfigured();
        call(() -> api().uploadMarketingImage(PayTestBase.filePart(), PayTestBase.metaPart()));
    }

    @Test
    void setCouponCallback() {
        assumeConfigured();
        call(() -> api().setCouponCallback(new WeChatPayCouponService.SetCouponCallbackReq()));
    }
}
