package io.github.timbersea.pay.marketing.staff;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 支付即服务 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayServiceStaffServiceLiveTest extends PayTestBase {

    private static WeChatPayServiceStaffService api;

    private static WeChatPayServiceStaffService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayServiceStaffService.class);
        }
        return api;
    }

    @Test
    void createGuide() {
        assumeConfigured();
        call(() -> api().createGuide(new WeChatPayServiceStaffService.CreateGuideReq()));
    }

    @Test
    void assignGuide() {
        assumeConfigured();
        call(() -> api().assignGuide(PayTestBase.sample("guide_id"), new WeChatPayServiceStaffService.AssignGuideReq()));
    }

    @Test
    void updateGuide() {
        assumeConfigured();
        call(() -> api().updateGuide(PayTestBase.sample("guide_id"), new WeChatPayServiceStaffService.UpdateGuideReq()));
    }

    @Test
    void queryGuides() {
        assumeConfigured();
        call(() -> api().queryGuides(PayTestBase.sampleLong("store_id"), PayTestBase.sample("userid"), PayTestBase.sample("mobile"), PayTestBase.sample("work_id"), PayTestBase.sampleLong("limit"), PayTestBase.sampleLong("offset")));
    }
}
