package io.github.timbersea.pay.security;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.GET;

/**
 * 平台证书 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayCertificateServiceTest extends PayApiContractTestSupport {

    @Test
    void downloadCertificates() {
        assertEndpoint(WeChatPayCertificateService.class, "downloadCertificates", GET.class, "/v3/certificates");
    }
}
