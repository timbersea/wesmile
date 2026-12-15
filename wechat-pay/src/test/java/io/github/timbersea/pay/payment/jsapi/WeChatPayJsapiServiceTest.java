package io.github.timbersea.pay.payment.jsapi;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * JSAPI支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayJsapiServiceTest extends PayApiContractTestSupport {

    @Test
    void queryOrderByOutTradeNo() {
        assertEndpoint(WeChatPayJsapiService.class, "queryOrderByOutTradeNo", GET.class, "/v3/pay/transactions/out" +
                "-trade-no/{out_trade_no}");
    }

    @Test
    void jsapiPrepay() {
        assertEndpoint(WeChatPayJsapiService.class, "jsapiPrepay", POST.class, "/v3/pay/transactions/jsapi");
    }

    @Test
    void closeOrder() {
        assertEndpoint(WeChatPayJsapiService.class, "closeOrder", POST.class, "/v3/pay/transactions/out-trade-no" +
                "/{out_trade_no}/close");
    }

    @Test
    void queryOrderByTransactionId() {
        assertEndpoint(WeChatPayJsapiService.class, "queryOrderByTransactionId", GET.class, "/v3/pay/transactions/id" +
                "/{transaction_id}");
    }
}
