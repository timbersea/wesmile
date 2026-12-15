package io.github.timbersea.pay.transfer;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 商家转账 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayTransferServiceLiveTest extends PayTestBase {

    private static WeChatPayTransferService api;

    private static WeChatPayTransferService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayTransferService.class);
        }
        return api;
    }

    @Test
    void createTransfer() {
        assumeConfigured();
        call(() -> api().createTransfer(new WeChatPayTransferService.CreateTransferReq()));
    }

    @Test
    void cancelTransfer() {
        assumeConfigured();
        call(() -> api().cancelTransfer(PayTestBase.sample("out_bill_no")));
    }

    @Test
    void queryTransferByOutBillNo() {
        assumeConfigured();
        call(() -> api().queryTransferByOutBillNo(PayTestBase.sample("out_bill_no")));
    }

    @Test
    void queryTransferByTransferBillNo() {
        assumeConfigured();
        call(() -> api().queryTransferByTransferBillNo(PayTestBase.sample("transfer_bill_no")));
    }

    @Test
    void queryReceiptByOutBillNo() {
        assumeConfigured();
        call(() -> api().queryReceiptByOutBillNo(PayTestBase.sample("out_bill_no")));
    }

    @Test
    void queryReceiptByTransferBillNo() {
        assumeConfigured();
        call(() -> api().queryReceiptByTransferBillNo(PayTestBase.sample("transfer_bill_no")));
    }

    @Test
    void transferWithAuthorization() {
        assumeConfigured();
        call(() -> api().transferWithAuthorization(new WeChatPayTransferService.TransferWithAuthorizationReq()));
    }

    @Test
    void applyReceiptByTransferBillNo() {
        assumeConfigured();
        call(() -> api().applyReceiptByTransferBillNo(new WeChatPayTransferService.ApplyReceiptByTransferBillNoReq()));
    }

    @Test
    void downloadReceipt() {
        assumeConfigured();
        call(() -> api().downloadReceipt());
    }

    @Test
    void createAuthorization() {
        assumeConfigured();
        call(() -> api().createAuthorization(new WeChatPayTransferService.CreateAuthorizationReq()));
    }

    @Test
    void applyReceiptByOutBillNo() {
        assumeConfigured();
        call(() -> api().applyReceiptByOutBillNo(new WeChatPayTransferService.ApplyReceiptByOutBillNoReq()));
    }

    @Test
    void transferAfterAuthorization() {
        assumeConfigured();
        call(() -> api().transferAfterAuthorization(new WeChatPayTransferService.TransferAfterAuthorizationReq()));
    }

    @Test
    void queryAuthorizationByOutNo() {
        assumeConfigured();
        call(() -> api().queryAuthorizationByOutNo(PayTestBase.sample("out_authorization_no"), PayTestBase.sample("is_display_authorization")));
    }

    @Test
    void closeAuthorization() {
        assumeConfigured();
        call(() -> api().closeAuthorization(PayTestBase.sample("out_authorization_no")));
    }
}
