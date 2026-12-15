package io.github.timbersea.pay.transfer;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 商家转账 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayTransferServiceTest extends PayApiContractTestSupport {

    @Test
    void createTransfer() {
        assertEndpoint(WeChatPayTransferService.class, "createTransfer", POST.class, "/v3/fund-app/mch-transfer" +
                "/transfer-bills");
    }

    @Test
    void cancelTransfer() {
        assertEndpoint(WeChatPayTransferService.class, "cancelTransfer", POST.class, "/v3/fund-app/mch-transfer" +
                "/transfer-bills/out-bill-no/{out_bill_no}/cancel");
    }

    @Test
    void queryTransferByOutBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "queryTransferByOutBillNo", GET.class, "/v3/fund-app/mch" +
                "-transfer/transfer-bills/out-bill-no/{out_bill_no}");
    }

    @Test
    void queryTransferByTransferBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "queryTransferByTransferBillNo", GET.class, "/v3/fund-app/mch" +
                "-transfer/transfer-bills/transfer-bill-no/{transfer_bill_no}");
    }

    @Test
    void queryReceiptByOutBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "queryReceiptByOutBillNo", GET.class, "/v3/fund-app/mch" +
                "-transfer/elecsign/out-bill-no/{out_bill_no}");
    }

    @Test
    void queryReceiptByTransferBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "queryReceiptByTransferBillNo", GET.class, "/v3/fund-app/mch" +
                "-transfer/elecsign/transfer-bill-no/{transfer_bill_no}");
    }

    @Test
    void transferWithAuthorization() {
        assertEndpoint(WeChatPayTransferService.class, "transferWithAuthorization", POST.class, "/v3/fund-app/mch" +
                "-transfer/transfer-bills/pre-transfer-with-authorization");
    }

    @Test
    void applyReceiptByTransferBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "applyReceiptByTransferBillNo", POST.class, "/v3/fund-app/mch" +
                "-transfer/elecsign/transfer-bill-no");
    }

    @Test
    void downloadReceipt() {
        assertEndpoint(WeChatPayTransferService.class, "downloadReceipt", GET.class, "/v3/transferdownload/signfile");
    }

    @Test
    void createAuthorization() {
        assertEndpoint(WeChatPayTransferService.class, "createAuthorization", POST.class, "/v3/fund-app/mch-transfer" +
                "/user-confirm-authorization");
    }

    @Test
    void applyReceiptByOutBillNo() {
        assertEndpoint(WeChatPayTransferService.class, "applyReceiptByOutBillNo", POST.class, "/v3/fund-app/mch" +
                "-transfer/elecsign/out-bill-no");
    }

    @Test
    void transferAfterAuthorization() {
        assertEndpoint(WeChatPayTransferService.class, "transferAfterAuthorization", POST.class, "/v3/fund-app/mch" +
                "-transfer/transfer-bills/transfer");
    }

    @Test
    void queryAuthorizationByOutNo() {
        assertEndpoint(WeChatPayTransferService.class, "queryAuthorizationByOutNo", GET.class, "/v3/fund-app/mch" +
                "-transfer/user-confirm-authorization/out-authorization-no/{out_authorization_no}");
    }

    @Test
    void closeAuthorization() {
        assertEndpoint(WeChatPayTransferService.class, "closeAuthorization", POST.class, "/v3/fund-app/mch-transfer" +
                "/user-confirm-authorization/out-authorization-no/{out_authorization_no}/close");
    }
}
