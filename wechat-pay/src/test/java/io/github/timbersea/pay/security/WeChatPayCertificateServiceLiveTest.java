package io.github.timbersea.pay.security;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 平台证书 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayCertificateServiceLiveTest extends PayTestBase {

    private static WeChatPayCertificateService api;

    private static WeChatPayCertificateService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayCertificateService.class);
        }
        return api;
    }

    @Test
    void downloadCertificates() {
        assumeConfigured();
        call(() -> api().downloadCertificates());
    }
}
