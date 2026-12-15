package io.github.timbersea.pay.score.parking;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 微信支付分停车服务 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayScoreParkingServiceTest extends PayApiContractTestSupport {

    @Test
    void createParkingEntry() {
        assertEndpoint(WeChatPayScoreParkingService.class, "createParkingEntry", POST.class, "/v3/vehicle/parking" +
                "/parkings");
    }

    @Test
    void queryParkingOrder() {
        assertEndpoint(WeChatPayScoreParkingService.class, "queryParkingOrder", GET.class, "/v3/vehicle/transactions" +
                "/out-trade-no/{out_trade_no}");
    }

    @Test
    void queryParkingService() {
        assertEndpoint(WeChatPayScoreParkingService.class, "queryParkingService", GET.class, "/v3/vehicle/parking" +
                "/services/find");
    }

    @Test
    void acceptParkingDeduction() {
        assertEndpoint(WeChatPayScoreParkingService.class, "acceptParkingDeduction", POST.class, "/v3/vehicle" +
                "/transactions/parking");
    }
}
