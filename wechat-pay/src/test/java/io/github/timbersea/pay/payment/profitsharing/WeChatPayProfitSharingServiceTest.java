package io.github.timbersea.pay.payment.profitsharing;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 分账 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayProfitSharingServiceTest extends PayApiContractTestSupport {

    @Test
    void queryProfitSharingReturn() {
        assertEndpoint(WeChatPayProfitSharingService.class, "queryProfitSharingReturn", GET.class, "/v3/profitsharing" +
                "/return-orders/{out_return_no}");
    }

    @Test
    void queryProfitSharingAmounts() {
        assertEndpoint(WeChatPayProfitSharingService.class, "queryProfitSharingAmounts", GET.class, "/v3" +
                "/profitsharing/transactions/{transaction_id}/amounts");
    }

    @Test
    void addProfitSharingReceiver() {
        assertEndpoint(WeChatPayProfitSharingService.class, "addProfitSharingReceiver", POST.class, "/v3" +
                "/profitsharing/receivers/add");
    }

    @Test
    void requestProfitSharingReturn() {
        assertEndpoint(WeChatPayProfitSharingService.class, "requestProfitSharingReturn", POST.class, "/v3" +
                "/profitsharing/return-orders");
    }

    @Test
    void unfreezeProfitSharing() {
        assertEndpoint(WeChatPayProfitSharingService.class, "unfreezeProfitSharing", POST.class, "/v3/profitsharing" +
                "/orders/unfreeze");
    }

    @Test
    void deleteProfitSharingReceiver() {
        assertEndpoint(WeChatPayProfitSharingService.class, "deleteProfitSharingReceiver", POST.class, "/v3" +
                "/profitsharing/receivers/delete");
    }

    @Test
    void downloadBill() {
        assertEndpoint(WeChatPayProfitSharingService.class, "downloadBill", GET.class, "");
    }

    @Test
    void queryProfitSharingResult() {
        assertEndpoint(WeChatPayProfitSharingService.class, "queryProfitSharingResult", GET.class, "/v3/profitsharing" +
                "/orders/{out_order_no}");
    }

    @Test
    void applyProfitSharingBill() {
        assertEndpoint(WeChatPayProfitSharingService.class, "applyProfitSharingBill", GET.class, "/v3/profitsharing" +
                "/bills");
    }

    @Test
    void requestProfitSharing() {
        assertEndpoint(WeChatPayProfitSharingService.class, "requestProfitSharing", POST.class, "/v3/profitsharing" +
                "/orders");
    }
}
