package io.github.timbersea.pay.marketing.partner;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 委托营销 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayPartnerServiceTest extends PayApiContractTestSupport {

    @Test
    void queryPartnerships() {
        assertEndpoint(WeChatPayPartnerService.class, "queryPartnerships", GET.class, "/v3/marketing/partnerships");
    }

    @Test
    void buildPartnership() {
        assertEndpoint(WeChatPayPartnerService.class, "buildPartnership", POST.class, "/v3/marketing/partnerships" +
                "/build");
    }
}
