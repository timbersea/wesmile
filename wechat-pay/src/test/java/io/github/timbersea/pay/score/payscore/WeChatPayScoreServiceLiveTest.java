package io.github.timbersea.pay.score.payscore;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 微信支付分 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayScoreServiceLiveTest extends PayTestBase {

    private static WeChatPayScoreService api;

    private static WeChatPayScoreService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayScoreService.class);
        }
        return api;
    }

    @Test
    void createScoreOrder() {
        assumeConfigured();
        call(() -> api().createScoreOrder(new WeChatPayScoreService.CreateScoreOrderReq()));
    }

    @Test
    void cancelScoreOrder() {
        assumeConfigured();
        call(() -> api().cancelScoreOrder(PayTestBase.sample("out_order_no"), new WeChatPayScoreService.CancelScoreOrderReq()));
    }

    @Test
    void queryScoreOrder() {
        assumeConfigured();
        call(() -> api().queryScoreOrder(PayTestBase.sample("out_order_no"), PayTestBase.sample("service_id"), PayTestBase.sample("appid"), PayTestBase.sample("query_id")));
    }

    @Test
    void modifyScoreOrderAmount() {
        assumeConfigured();
        call(() -> api().modifyScoreOrderAmount(PayTestBase.sample("out_order_no"), new WeChatPayScoreService.ModifyScoreOrderAmountReq()));
    }

    @Test
    void completeScoreOrder() {
        assumeConfigured();
        call(() -> api().completeScoreOrder(PayTestBase.sample("out_order_no"), new WeChatPayScoreService.CompleteScoreOrderReq()));
    }

    @Test
    void syncScoreOrder() {
        assumeConfigured();
        call(() -> api().syncScoreOrder(PayTestBase.sample("out_order_no"), new WeChatPayScoreService.SyncScoreOrderReq()));
    }
}
