package io.github.timbersea.pay.payment.combine.jsapi;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * JSAPI合单支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCombineJsapiServiceTest extends PayApiContractTestSupport {

    @Test
    void jsapiCombinePrepay() {
        assertEndpoint(WeChatPayCombineJsapiService.class, "jsapiCombinePrepay", POST.class, "/v3/combine" +
                "-transactions/jsapi");
    }

    @Test
    void closeCombineOrder() {
        assertEndpoint(WeChatPayCombineJsapiService.class, "closeCombineOrder", POST.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}/close");
    }

    @Test
    void queryCombineOrder() {
        assertEndpoint(WeChatPayCombineJsapiService.class, "queryCombineOrder", GET.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}");
    }
}
