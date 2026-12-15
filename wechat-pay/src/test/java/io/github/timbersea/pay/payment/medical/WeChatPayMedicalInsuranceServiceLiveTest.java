package io.github.timbersea.pay.payment.medical;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 医保支付 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayMedicalInsuranceServiceLiveTest extends PayTestBase {

    private static WeChatPayMedicalInsuranceService api;

    private static WeChatPayMedicalInsuranceService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayMedicalInsuranceService.class);
        }
        return api;
    }

    @Test
    void queryMedicalOrderByOutTradeNo() {
        assumeConfigured();
        call(() -> api().queryMedicalOrderByOutTradeNo(PayTestBase.sample("out_trade_no")));
    }

    @Test
    void queryMedicalOrderByMixTradeNo() {
        assumeConfigured();
        call(() -> api().queryMedicalOrderByMixTradeNo(PayTestBase.sample("mix_trade_no")));
    }

    @Test
    void createMedicalOrder() {
        assumeConfigured();
        call(() -> api().createMedicalOrder(new WeChatPayMedicalInsuranceService.CreateMedicalOrderReq()));
    }
}
