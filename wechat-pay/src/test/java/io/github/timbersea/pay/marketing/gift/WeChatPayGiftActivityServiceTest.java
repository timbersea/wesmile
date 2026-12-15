package io.github.timbersea.pay.marketing.gift;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 支付有礼 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayGiftActivityServiceTest extends PayApiContractTestSupport {

    @Test
    void getActivity() {
        assertEndpoint(WeChatPayGiftActivityService.class, "getActivity", GET.class, "/v3/marketing/paygiftactivity" +
                "/activities/{activity_id}");
    }

    @Test
    void createPayGiftActivity() {
        assertEndpoint(WeChatPayGiftActivityService.class, "createPayGiftActivity", POST.class, "/v3/marketing" +
                "/paygiftactivity/unique-threshold-activity");
    }

    @Test
    void getActivityMerchants() {
        assertEndpoint(WeChatPayGiftActivityService.class, "getActivityMerchants", GET.class, "/v3/marketing" +
                "/paygiftactivity/activities/{activity_id}/merchants");
    }

    @Test
    void deleteActivityMerchants() {
        assertEndpoint(WeChatPayGiftActivityService.class, "deleteActivityMerchants", POST.class, "/v3/marketing" +
                "/paygiftactivity/activities/{activity_id}/merchants/delete");
    }

    @Test
    void terminateActivity() {
        assertEndpoint(WeChatPayGiftActivityService.class, "terminateActivity", POST.class, "/v3/marketing" +
                "/paygiftactivity/activities/{activity_id}/terminate");
    }

    @Test
    void addActivityMerchants() {
        assertEndpoint(WeChatPayGiftActivityService.class, "addActivityMerchants", POST.class, "/v3/marketing" +
                "/paygiftactivity/activities/{activity_id}/merchants/add");
    }

    @Test
    void getActivityGoods() {
        assertEndpoint(WeChatPayGiftActivityService.class, "getActivityGoods", GET.class, "/v3/marketing" +
                "/paygiftactivity/activities/{activity_id}/goods");
    }

    @Test
    void queryPayGiftActivities() {
        assertEndpoint(WeChatPayGiftActivityService.class, "queryPayGiftActivities", GET.class, "/v3/marketing" +
                "/paygiftactivity/activities");
    }

    @Test
    void uploadMarketingImage() {
        assertEndpoint(WeChatPayGiftActivityService.class, "uploadMarketingImage", POST.class, "/v3/marketing/favor" +
                "/media/image-upload");
    }
}
