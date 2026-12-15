package io.github.timbersea.pay.payment.nativepay;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Native支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayNativeServiceLiveTest extends PayTestBase {

    private static WeChatPayNativeService api;

    private static WeChatPayNativeService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayNativeService.class);
        }
        return api;
    }

    @Test
    void nativePrepay() {
        assumeConfigured();
        call(() -> api().nativePrepay(new WeChatPayNativeService.NativePrepayReq()));
    }

    @Test
    void closeOrder() {
        assumeConfigured();
        call(() -> api().closeOrder(PayTestBase.sample("out_trade_no"), new WeChatPayNativeService.CloseOrderReq()));
    }

    @Test
    void queryOrderByOutTradeNo() {
        assumeConfigured();
        call(() -> api().queryOrderByOutTradeNo(PayTestBase.sample("out_trade_no"), PayTestBase.mchId()));
    }

    @Test
    void queryOrderByTransactionId() {
        assumeConfigured();
        call(() -> api().queryOrderByTransactionId(PayTestBase.sample("transaction_id"), PayTestBase.mchId()));
    }
}
