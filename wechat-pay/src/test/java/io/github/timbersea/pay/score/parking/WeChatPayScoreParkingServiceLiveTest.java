package io.github.timbersea.pay.score.parking;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 微信支付分停车服务 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayScoreParkingServiceLiveTest extends PayTestBase {

    private static WeChatPayScoreParkingService api;

    private static WeChatPayScoreParkingService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayScoreParkingService.class);
        }
        return api;
    }

    @Test
    void createParkingEntry() {
        assumeConfigured();
        call(() -> api().createParkingEntry(new WeChatPayScoreParkingService.CreateParkingEntryReq()));
    }

    @Test
    void queryParkingOrder() {
        assumeConfigured();
        call(() -> api().queryParkingOrder(PayTestBase.sample("out_trade_no")));
    }

    @Test
    void queryParkingService() {
        assumeConfigured();
        call(() -> api().queryParkingService(PayTestBase.sample("appid"), PayTestBase.sample("plate_number"), PayTestBase.sample("openid"), PayTestBase.sample("plate_color")));
    }

    @Test
    void acceptParkingDeduction() {
        assumeConfigured();
        call(() -> api().acceptParkingDeduction(new WeChatPayScoreParkingService.AcceptParkingDeductionReq()));
    }
}
