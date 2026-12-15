package io.github.timbersea.pay.payment.common;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 订单退款 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayRefundApiTest extends PayApiContractTestSupport {

    @Test
    void refund() {
        assertEndpoint(WeChatPayRefundApi.class, "refund", POST.class, "/v3/refund/domestic/refunds");
    }

    @Test
    void queryRefund() {
        assertEndpoint(WeChatPayRefundApi.class, "queryRefund", GET.class, "/v3/refund/domestic/refunds" +
                "/{out_refund_no}");
    }

    @Test
    void applyAbnormalRefund() {
        assertEndpoint(WeChatPayRefundApi.class, "applyAbnormalRefund", POST.class, "/v3/refund/domestic/refunds" +
                "/{refund_id}/apply-abnormal-refund");
    }
}
