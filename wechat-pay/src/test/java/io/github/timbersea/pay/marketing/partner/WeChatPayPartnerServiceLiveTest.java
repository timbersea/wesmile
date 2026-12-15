package io.github.timbersea.pay.marketing.partner;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 委托营销 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayPartnerServiceLiveTest extends PayTestBase {

    private static WeChatPayPartnerService api;

    private static WeChatPayPartnerService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayPartnerService.class);
        }
        return api;
    }

    @Test
    void queryPartnerships() {
        assumeConfigured();
        call(() -> api().queryPartnerships(PayTestBase.sampleLong("limit"), PayTestBase.sampleLong("offset"), PayTestBase.sample("partner"), PayTestBase.sample("authorized_data")));
    }

    @Test
    void buildPartnership() {
        assumeConfigured();
        call(() -> api().buildPartnership(new WeChatPayPartnerService.BuildPartnershipReq()));
    }
}
