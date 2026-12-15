package io.github.timbersea.pay.marketing.gift;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 支付有礼 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayGiftActivityServiceLiveTest extends PayTestBase {

    private static WeChatPayGiftActivityService api;

    private static WeChatPayGiftActivityService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayGiftActivityService.class);
        }
        return api;
    }

    @Test
    void getActivity() {
        assumeConfigured();
        call(() -> api().getActivity(PayTestBase.sample("activity_id")));
    }

    @Test
    void createPayGiftActivity() {
        assumeConfigured();
        call(() -> api().createPayGiftActivity(new WeChatPayGiftActivityService.CreatePayGiftActivityReq()));
    }

    @Test
    void getActivityMerchants() {
        assumeConfigured();
        call(() -> api().getActivityMerchants(PayTestBase.sample("activity_id"), PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit")));
    }

    @Test
    void deleteActivityMerchants() {
        assumeConfigured();
        call(() -> api().deleteActivityMerchants(PayTestBase.sample("activity_id"), new WeChatPayGiftActivityService.DeleteActivityMerchantsReq()));
    }

    @Test
    void terminateActivity() {
        assumeConfigured();
        call(() -> api().terminateActivity(PayTestBase.sample("activity_id")));
    }

    @Test
    void addActivityMerchants() {
        assumeConfigured();
        call(() -> api().addActivityMerchants(PayTestBase.sample("activity_id"), new WeChatPayGiftActivityService.AddActivityMerchantsReq()));
    }

    @Test
    void getActivityGoods() {
        assumeConfigured();
        call(() -> api().getActivityGoods(PayTestBase.sample("activity_id"), PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit")));
    }

    @Test
    void queryPayGiftActivities() {
        assumeConfigured();
        call(() -> api().queryPayGiftActivities(PayTestBase.sampleLong("offset"), PayTestBase.sampleLong("limit"), PayTestBase.sample("activity_name"), PayTestBase.sample("activity_status"), PayTestBase.sample("award_type")));
    }

    @Test
    void uploadMarketingImage() {
        assumeConfigured();
        call(() -> api().uploadMarketingImage(PayTestBase.filePart(), PayTestBase.metaPart()));
    }
}
