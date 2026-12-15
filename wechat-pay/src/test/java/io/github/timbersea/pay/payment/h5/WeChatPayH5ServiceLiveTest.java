package io.github.timbersea.pay.payment.h5;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * H5支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayH5ServiceLiveTest extends PayTestBase {

    private static WeChatPayH5Service api;

    private static WeChatPayH5Service api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayH5Service.class);
        }
        return api;
    }

    @Test
    void queryOrderByTransactionId() {
        assumeConfigured();
        call(() -> api().queryOrderByTransactionId(PayTestBase.sample("transaction_id"), PayTestBase.mchId()));
    }

    @Test
    void h5Prepay() {
        assumeConfigured();
        call(() -> api().h5Prepay(new WeChatPayH5Service.H5PrepayReq()));
    }

    @Test
    void queryOrderByOutTradeNo() {
        assumeConfigured();
        call(() -> api().queryOrderByOutTradeNo(PayTestBase.sample("out_trade_no"), PayTestBase.mchId()));
    }

    @Test
    void closeOrder() {
        assumeConfigured();
        call(() -> api().closeOrder(PayTestBase.sample("out_trade_no"), new WeChatPayH5Service.CloseOrderReq()));
    }
}
