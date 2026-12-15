package io.github.timbersea.pay.payment.h5;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * H5支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayH5ServiceTest extends PayApiContractTestSupport {

    @Test
    void queryOrderByTransactionId() {
        assertEndpoint(WeChatPayH5Service.class, "queryOrderByTransactionId", GET.class, "/v3/pay/transactions/id" +
                "/{transaction_id}");
    }

    @Test
    void h5Prepay() {
        assertEndpoint(WeChatPayH5Service.class, "h5Prepay", POST.class, "/v3/pay/transactions/h5");
    }

    @Test
    void queryOrderByOutTradeNo() {
        assertEndpoint(WeChatPayH5Service.class, "queryOrderByOutTradeNo", GET.class, "/v3/pay/transactions/out-trade" +
                "-no/{out_trade_no}");
    }

    @Test
    void closeOrder() {
        assertEndpoint(WeChatPayH5Service.class, "closeOrder", POST.class, "/v3/pay/transactions/out-trade-no" +
                "/{out_trade_no}/close");
    }
}
