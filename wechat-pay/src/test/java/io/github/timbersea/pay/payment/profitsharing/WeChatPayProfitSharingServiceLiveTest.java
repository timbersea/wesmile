package io.github.timbersea.pay.payment.profitsharing;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 分账 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayProfitSharingServiceLiveTest extends PayTestBase {

    private static WeChatPayProfitSharingService api;

    private static WeChatPayProfitSharingService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayProfitSharingService.class);
        }
        return api;
    }

    @Test
    void queryProfitSharingReturn() {
        assumeConfigured();
        call(() -> api().queryProfitSharingReturn(PayTestBase.sample("out_return_no"), PayTestBase.sample("out_order_no")));
    }

    @Test
    void queryProfitSharingAmounts() {
        assumeConfigured();
        call(() -> api().queryProfitSharingAmounts(PayTestBase.sample("transaction_id")));
    }

    @Test
    void addProfitSharingReceiver() {
        assumeConfigured();
        call(() -> api().addProfitSharingReceiver(new WeChatPayProfitSharingService.AddProfitSharingReceiverReq()));
    }

    @Test
    void requestProfitSharingReturn() {
        assumeConfigured();
        call(() -> api().requestProfitSharingReturn(new WeChatPayProfitSharingService.RequestProfitSharingReturnReq()));
    }

    @Test
    void unfreezeProfitSharing() {
        assumeConfigured();
        call(() -> api().unfreezeProfitSharing(new WeChatPayProfitSharingService.UnfreezeProfitSharingReq()));
    }

    @Test
    void deleteProfitSharingReceiver() {
        assumeConfigured();
        call(() -> api().deleteProfitSharingReceiver(new WeChatPayProfitSharingService.DeleteProfitSharingReceiverReq()));
    }

    @Test
    void downloadBill() {
        assumeConfigured();
        call(() -> api().downloadBill(PayTestBase.downloadUrl()));
    }

    @Test
    void queryProfitSharingResult() {
        assumeConfigured();
        call(() -> api().queryProfitSharingResult(PayTestBase.sample("out_order_no"), PayTestBase.sample("transaction_id")));
    }

    @Test
    void applyProfitSharingBill() {
        assumeConfigured();
        call(() -> api().applyProfitSharingBill(PayTestBase.sample("bill_date"), PayTestBase.sample("tar_type")));
    }

    @Test
    void requestProfitSharing() {
        assumeConfigured();
        call(() -> api().requestProfitSharing(new WeChatPayProfitSharingService.RequestProfitSharingReq()));
    }
}
