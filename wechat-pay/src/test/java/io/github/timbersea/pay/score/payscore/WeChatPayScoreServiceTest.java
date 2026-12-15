package io.github.timbersea.pay.score.payscore;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 微信支付分 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayScoreServiceTest extends PayApiContractTestSupport {

    @Test
    void createScoreOrder() {
        assertEndpoint(WeChatPayScoreService.class, "createScoreOrder", POST.class, "/v3/payscore/serviceorder");
    }

    @Test
    void cancelScoreOrder() {
        assertEndpoint(WeChatPayScoreService.class, "cancelScoreOrder", POST.class, "/v3/payscore/serviceorder" +
                "/{out_order_no}/cancel");
    }

    @Test
    void queryScoreOrder() {
        assertEndpoint(WeChatPayScoreService.class, "queryScoreOrder", GET.class, "/v3/payscore/serviceorder");
    }

    @Test
    void modifyScoreOrderAmount() {
        assertEndpoint(WeChatPayScoreService.class, "modifyScoreOrderAmount", POST.class, "/v3/payscore/serviceorder" +
                "/{out_order_no}/modify");
    }

    @Test
    void completeScoreOrder() {
        assertEndpoint(WeChatPayScoreService.class, "completeScoreOrder", POST.class, "/v3/payscore/serviceorder" +
                "/{out_order_no}/complete");
    }

    @Test
    void syncScoreOrder() {
        assertEndpoint(WeChatPayScoreService.class, "syncScoreOrder", POST.class, "/v3/payscore/serviceorder" +
                "/{out_order_no}/sync");
    }
}
