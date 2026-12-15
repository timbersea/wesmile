package io.github.timbersea.pay.payment.common;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 订单退款 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayRefundApiLiveTest extends PayTestBase {

    private static WeChatPayRefundApi api;

    private static WeChatPayRefundApi api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayRefundApi.class);
        }
        return api;
    }

    @Test
    void refund() {
        assumeConfigured();
        call(() -> api().refund(new WeChatPayRefundApi.RefundReq()));
    }

    @Test
    void queryRefund() {
        assumeConfigured();
        call(() -> api().queryRefund(PayTestBase.sample("out_refund_no")));
    }

    @Test
    void applyAbnormalRefund() {
        assumeConfigured();
        call(() -> api().applyAbnormalRefund(PayTestBase.sample("refund_id"), new WeChatPayRefundApi.ApplyAbnormalRefundReq()));
    }
}
