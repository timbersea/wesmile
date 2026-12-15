package io.github.timbersea.pay.payment.combine.app;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * APP合单支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCombineAppServiceTest extends PayApiContractTestSupport {

    @Test
    void queryCombineOrder() {
        assertEndpoint(WeChatPayCombineAppService.class, "queryCombineOrder", GET.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}");
    }

    @Test
    void appCombinePrepay() {
        assertEndpoint(WeChatPayCombineAppService.class, "appCombinePrepay", POST.class, "/v3/combine-transactions" +
                "/app");
    }

    @Test
    void closeCombineOrder() {
        assertEndpoint(WeChatPayCombineAppService.class, "closeCombineOrder", POST.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}/close");
    }
}
