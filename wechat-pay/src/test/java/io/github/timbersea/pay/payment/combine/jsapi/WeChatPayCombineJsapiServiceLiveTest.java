package io.github.timbersea.pay.payment.combine.jsapi;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * JSAPI合单支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayCombineJsapiServiceLiveTest extends PayTestBase {

    private static WeChatPayCombineJsapiService api;

    private static WeChatPayCombineJsapiService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayCombineJsapiService.class);
        }
        return api;
    }

    @Test
    void jsapiCombinePrepay() {
        assumeConfigured();
        call(() -> api().jsapiCombinePrepay(new WeChatPayCombineJsapiService.JsapiCombinePrepayReq()));
    }

    @Test
    void closeCombineOrder() {
        assumeConfigured();
        call(() -> api().closeCombineOrder(PayTestBase.sample("combine_out_trade_no"), new WeChatPayCombineJsapiService.CloseCombineOrderReq()));
    }

    @Test
    void queryCombineOrder() {
        assumeConfigured();
        call(() -> api().queryCombineOrder(PayTestBase.sample("combine_out_trade_no")));
    }
}
