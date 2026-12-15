package io.github.timbersea.pay.marketing.smartcircle;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 智慧商圈 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPaySmartCircleServiceLiveTest extends PayTestBase {

    private static WeChatPaySmartCircleService api;

    private static WeChatPaySmartCircleService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPaySmartCircleService.class);
        }
        return api;
    }

    @Test
    void queryCircleAuthorization() {
        assumeConfigured();
        call(() -> api().queryCircleAuthorization(PayTestBase.sample("openid"), PayTestBase.sample("appid")));
    }

    @Test
    void syncCirclePoints() {
        assumeConfigured();
        call(() -> api().syncCirclePoints(new WeChatPaySmartCircleService.SyncCirclePointsReq()));
    }

    @Test
    void queryCirclePointsCommitStatus() {
        assumeConfigured();
        call(() -> api().queryCirclePointsCommitStatus(PayTestBase.sample("openid"), PayTestBase.sample("sub_mchid"), PayTestBase.sampleLong("brandid"), PayTestBase.sample("appid")));
    }

    @Test
    void syncCircleParking() {
        assumeConfigured();
        call(() -> api().syncCircleParking(new WeChatPaySmartCircleService.SyncCircleParkingReq()));
    }
}
