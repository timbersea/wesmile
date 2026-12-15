package io.github.timbersea.pay.payment.app;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * APP支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayAppServiceTest extends PayApiContractTestSupport {

    @Test
    void queryOrderByOutTradeNo() {
        assertEndpoint(WeChatPayAppService.class, "queryOrderByOutTradeNo", GET.class, "/v3/pay/transactions/out" +
                "-trade-no/{out_trade_no}");
    }

    @Test
    void queryOrderByTransactionId() {
        assertEndpoint(WeChatPayAppService.class, "queryOrderByTransactionId", GET.class, "/v3/pay/transactions/id" +
                "/{transaction_id}");
    }

    @Test
    void appPrepay() {
        assertEndpoint(WeChatPayAppService.class, "appPrepay", POST.class, "/v3/pay/transactions/app");
    }

    @Test
    void closeOrder() {
        assertEndpoint(WeChatPayAppService.class, "closeOrder", POST.class, "/v3/pay/transactions/out-trade-no" +
                "/{out_trade_no}/close");
    }
}
