package io.github.timbersea.pay.payment.common;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;

/**
 * 下载账单 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayBillApiTest extends PayApiContractTestSupport {

    @Test
    void applyTradeBill() {
        assertEndpoint(WeChatPayBillApi.class, "applyTradeBill", GET.class, "/v3/bill/tradebill");
    }

    @Test
    void applyFundBill() {
        assertEndpoint(WeChatPayBillApi.class, "applyFundBill", GET.class, "/v3/bill/fundflowbill");
    }

    @Test
    void downloadBill() {
        assertEndpoint(WeChatPayBillApi.class, "downloadBill", GET.class, "");
    }
}
