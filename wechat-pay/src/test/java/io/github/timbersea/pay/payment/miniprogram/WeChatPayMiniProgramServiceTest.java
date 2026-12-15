package io.github.timbersea.pay.payment.miniprogram;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 小程序支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayMiniProgramServiceTest extends PayApiContractTestSupport {

    @Test
    void queryOrderByTransactionId() {
        assertEndpoint(WeChatPayMiniProgramService.class, "queryOrderByTransactionId", GET.class, "/v3/pay" +
                "/transactions/id/{transaction_id}");
    }

    @Test
    void closeOrder() {
        assertEndpoint(WeChatPayMiniProgramService.class, "closeOrder", POST.class, "/v3/pay/transactions/out-trade" +
                "-no/{out_trade_no}/close");
    }

    @Test
    void queryOrderByOutTradeNo() {
        assertEndpoint(WeChatPayMiniProgramService.class, "queryOrderByOutTradeNo", GET.class, "/v3/pay/transactions" +
                "/out-trade-no/{out_trade_no}");
    }

    @Test
    void jsapiPrepay() {
        assertEndpoint(WeChatPayMiniProgramService.class, "jsapiPrepay", POST.class, "/v3/pay/transactions/jsapi");
    }
}
