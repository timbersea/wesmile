package io.github.timbersea.pay.payment.combine.nativepay;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Native合单支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayCombineNativeServiceLiveTest extends PayTestBase {

    private static WeChatPayCombineNativeService api;

    private static WeChatPayCombineNativeService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayCombineNativeService.class);
        }
        return api;
    }

    @Test
    void nativeCombinePrepay() {
        assumeConfigured();
        call(() -> api().nativeCombinePrepay(new WeChatPayCombineNativeService.NativeCombinePrepayReq()));
    }

    @Test
    void queryCombineOrder() {
        assumeConfigured();
        call(() -> api().queryCombineOrder(PayTestBase.sample("combine_out_trade_no")));
    }

    @Test
    void closeCombineOrder() {
        assumeConfigured();
        call(() -> api().closeCombineOrder(PayTestBase.sample("combine_out_trade_no"), new WeChatPayCombineNativeService.CloseCombineOrderReq()));
    }
}
