package io.github.timbersea.pay.payment.nativepay;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * Native支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayNativeServiceTest extends PayApiContractTestSupport {

    @Test
    void nativePrepay() {
        assertEndpoint(WeChatPayNativeService.class, "nativePrepay", POST.class, "/v3/pay/transactions/native");
    }

    @Test
    void closeOrder() {
        assertEndpoint(WeChatPayNativeService.class, "closeOrder", POST.class, "/v3/pay/transactions/out-trade-no" +
                "/{out_trade_no}/close");
    }

    @Test
    void queryOrderByOutTradeNo() {
        assertEndpoint(WeChatPayNativeService.class, "queryOrderByOutTradeNo", GET.class, "/v3/pay/transactions/out" +
                "-trade-no/{out_trade_no}");
    }

    @Test
    void queryOrderByTransactionId() {
        assertEndpoint(WeChatPayNativeService.class, "queryOrderByTransactionId", GET.class, "/v3/pay/transactions/id" +
                "/{transaction_id}");
    }
}
