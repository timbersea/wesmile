package io.github.timbersea.pay.marketing.staff;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/**
 * 支付即服务 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayServiceStaffServiceTest extends PayApiContractTestSupport {

    @Test
    void createGuide() {
        assertEndpoint(WeChatPayServiceStaffService.class, "createGuide", POST.class, "/v3/smartguide/guides");
    }

    @Test
    void assignGuide() {
        assertEndpoint(WeChatPayServiceStaffService.class, "assignGuide", POST.class, "/v3/smartguide/guides" +
                "/{guide_id}/assign");
    }

    @Test
    void updateGuide() {
        assertEndpoint(WeChatPayServiceStaffService.class, "updateGuide", PATCH.class, "/v3/smartguide/guides" +
                "/{guide_id}");
    }

    @Test
    void queryGuides() {
        assertEndpoint(WeChatPayServiceStaffService.class, "queryGuides", GET.class, "/v3/smartguide/guides");
    }
}
