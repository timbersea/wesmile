package io.github.timbersea.pay.payment.combine.h5;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * H5合单支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCombineH5ServiceTest extends PayApiContractTestSupport {

    @Test
    void closeCombineOrder() {
        assertEndpoint(WeChatPayCombineH5Service.class, "closeCombineOrder", POST.class, "/v3/combine-transactions" +
                "/out-trade-no/{combine_out_trade_no}/close");
    }

    @Test
    void queryCombineOrder() {
        assertEndpoint(WeChatPayCombineH5Service.class, "queryCombineOrder", GET.class, "/v3/combine-transactions/out" +
                "-trade-no/{combine_out_trade_no}");
    }

    @Test
    void h5CombinePrepay() {
        assertEndpoint(WeChatPayCombineH5Service.class, "h5CombinePrepay", POST.class, "/v3/combine-transactions/h5");
    }
}
