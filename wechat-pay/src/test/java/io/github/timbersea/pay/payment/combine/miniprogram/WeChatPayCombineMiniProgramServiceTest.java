package io.github.timbersea.pay.payment.combine.miniprogram;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 小程序合单支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCombineMiniProgramServiceTest extends PayApiContractTestSupport {

    @Test
    void closeCombineOrder() {
        assertEndpoint(WeChatPayCombineMiniProgramService.class, "closeCombineOrder", POST.class, "/v3/combine" +
                "-transactions/out-trade-no/{combine_out_trade_no}/close");
    }

    @Test
    void queryCombineOrder() {
        assertEndpoint(WeChatPayCombineMiniProgramService.class, "queryCombineOrder", GET.class, "/v3/combine" +
                "-transactions/out-trade-no/{combine_out_trade_no}");
    }

    @Test
    void miniProgramCombinePrepay() {
        assertEndpoint(WeChatPayCombineMiniProgramService.class, "miniProgramCombinePrepay", POST.class, "/v3/combine" +
                "-transactions/jsapi");
    }
}
