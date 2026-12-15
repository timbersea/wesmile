package io.github.timbersea.pay.payment.combine.nativepay;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * Native合单支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCombineNativeServiceTest extends PayApiContractTestSupport {

    @Test
    void nativeCombinePrepay() {
        assertEndpoint(WeChatPayCombineNativeService.class, "nativeCombinePrepay", POST.class, "/v3/combine" +
                "-transactions/native");
    }

    @Test
    void queryCombineOrder() {
        assertEndpoint(WeChatPayCombineNativeService.class, "queryCombineOrder", GET.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}");
    }

    @Test
    void closeCombineOrder() {
        assertEndpoint(WeChatPayCombineNativeService.class, "closeCombineOrder", POST.class, "/v3/combine" +
                "-transactions/out-trade-no/{combine_out_trade_no}/close");
    }
}
