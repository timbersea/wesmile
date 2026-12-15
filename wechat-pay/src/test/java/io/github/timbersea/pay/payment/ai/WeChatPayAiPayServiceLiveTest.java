package io.github.timbersea.pay.payment.ai;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * AI支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayAiPayServiceLiveTest extends PayTestBase {

    private static WeChatPayAiPayService api;

    private static WeChatPayAiPayService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayAiPayService.class);
        }
        return api;
    }

    @Test
    void x402Preorder() {
        assumeConfigured();
        call(() -> api().x402Preorder(new WeChatPayAiPayService.X402PreorderReq()));
    }
}
