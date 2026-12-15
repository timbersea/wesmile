package io.github.timbersea.pay.marketing.coupon;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 代金券 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCouponServiceTest extends PayApiContractTestSupport {

    @Test
    void activateCouponStock() {
        assertEndpoint(WeChatPayCouponService.class, "activateCouponStock", POST.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}/start");
    }

    @Test
    void pauseCouponStock() {
        assertEndpoint(WeChatPayCouponService.class, "pauseCouponStock", POST.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}/pause");
    }

    @Test
    void restartCouponStock() {
        assertEndpoint(WeChatPayCouponService.class, "restartCouponStock", POST.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}/restart");
    }

    @Test
    void createCouponStock() {
        assertEndpoint(WeChatPayCouponService.class, "createCouponStock", POST.class, "/v3/marketing/favor/coupon" +
                "-stocks");
    }

    @Test
    void queryCouponStock() {
        assertEndpoint(WeChatPayCouponService.class, "queryCouponStock", GET.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}");
    }

    @Test
    void queryCouponStockMerchants() {
        assertEndpoint(WeChatPayCouponService.class, "queryCouponStockMerchants", GET.class, "/v3/marketing/favor" +
                "/stocks/{stock_id}/merchants");
    }

    @Test
    void queryCouponStocks() {
        assertEndpoint(WeChatPayCouponService.class, "queryCouponStocks", GET.class, "/v3/marketing/favor/stocks");
    }

    @Test
    void issueCoupon() {
        assertEndpoint(WeChatPayCouponService.class, "issueCoupon", POST.class, "/v3/marketing/favor/users/{openid" +
                "}/coupons");
    }

    @Test
    void getCouponCallback() {
        assertEndpoint(WeChatPayCouponService.class, "getCouponCallback", GET.class, "/v3/marketing/favor/callbacks");
    }

    @Test
    void queryUserCoupons() {
        assertEndpoint(WeChatPayCouponService.class, "queryUserCoupons", GET.class, "/v3/marketing/favor/users" +
                "/{openid}/coupons");
    }

    @Test
    void queryCouponStockItems() {
        assertEndpoint(WeChatPayCouponService.class, "queryCouponStockItems", GET.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}/items");
    }

    @Test
    void downloadCouponUseFlow() {
        assertEndpoint(WeChatPayCouponService.class, "downloadCouponUseFlow", GET.class, "/v3/marketing/favor/stocks" +
                "/{stock_id}/use-flow");
    }

    @Test
    void queryCouponDetail() {
        assertEndpoint(WeChatPayCouponService.class, "queryCouponDetail", GET.class, "/v3/marketing/favor/users" +
                "/{openid}/coupons/{coupon_id}");
    }

    @Test
    void downloadCouponRefundFlow() {
        assertEndpoint(WeChatPayCouponService.class, "downloadCouponRefundFlow", GET.class, "/v3/marketing/favor" +
                "/stocks/{stock_id}/refund-flow");
    }

    @Test
    void uploadMarketingImage() {
        assertEndpoint(WeChatPayCouponService.class, "uploadMarketingImage", POST.class, "/v3/marketing/favor/media" +
                "/image-upload");
    }

    @Test
    void setCouponCallback() {
        assertEndpoint(WeChatPayCouponService.class, "setCouponCallback", POST.class, "/v3/marketing/favor/callbacks");
    }
}
