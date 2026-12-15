package io.github.timbersea.pay.payment.ai;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.POST;

/**
 * AI支付 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayAiPayServiceTest extends PayApiContractTestSupport {

    @Test
    void x402Preorder() {
        assertEndpoint(WeChatPayAiPayService.class, "x402Preorder", POST.class, "/aipay/preorder");
    }
}
