package io.github.timbersea.pay.marketing.smartcircle;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * 智慧商圈 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPaySmartCircleServiceTest extends PayApiContractTestSupport {

    @Test
    void queryCircleAuthorization() {
        assertEndpoint(WeChatPaySmartCircleService.class, "queryCircleAuthorization", GET.class, "/v3/businesscircle" +
                "/user-authorizations/{openid}");
    }

    @Test
    void syncCirclePoints() {
        assertEndpoint(WeChatPaySmartCircleService.class, "syncCirclePoints", POST.class, "/v3/businesscircle/points" +
                "/notify");
    }

    @Test
    void queryCirclePointsCommitStatus() {
        assertEndpoint(WeChatPaySmartCircleService.class, "queryCirclePointsCommitStatus", GET.class, "/v3" +
                "/businesscircle/users/{openid}/points/commit_status");
    }

    @Test
    void syncCircleParking() {
        assertEndpoint(WeChatPaySmartCircleService.class, "syncCircleParking", POST.class, "/v3/businesscircle" +
                "/parkings");
    }
}
