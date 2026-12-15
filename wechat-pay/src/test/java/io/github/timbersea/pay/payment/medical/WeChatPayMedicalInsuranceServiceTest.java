package io.github.timbersea.pay.payment.medical;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 医保支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayMedicalInsuranceServiceTest extends PayApiContractTestSupport {

    @Test
    void queryMedicalOrderByOutTradeNo() {
        assertEndpoint(WeChatPayMedicalInsuranceService.class, "queryMedicalOrderByOutTradeNo", GET.class, "/v3/med" +
                "-ins/orders/out-trade-no/{out_trade_no}");
    }

    @Test
    void queryMedicalOrderByMixTradeNo() {
        assertEndpoint(WeChatPayMedicalInsuranceService.class, "queryMedicalOrderByMixTradeNo", GET.class, "/v3/med" +
                "-ins/orders/mix-trade-no/{mix_trade_no}");
    }

    @Test
    void createMedicalOrder() {
        assertEndpoint(WeChatPayMedicalInsuranceService.class, "createMedicalOrder", POST.class, "/v3/med-ins/orders");
    }
}
