package io.github.timbersea.pay.payment.common;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 下载账单 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayBillApiLiveTest extends PayTestBase {

    private static WeChatPayBillApi api;

    private static WeChatPayBillApi api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayBillApi.class);
        }
        return api;
    }

    @Test
    void applyTradeBill() {
        assumeConfigured();
        call(() -> api().applyTradeBill(PayTestBase.sample("bill_date"), PayTestBase.sample("bill_type"), PayTestBase.sample("tar_type")));
    }

    @Test
    void applyFundBill() {
        assumeConfigured();
        call(() -> api().applyFundBill(PayTestBase.sample("bill_date"), PayTestBase.sample("account_type"), PayTestBase.sample("tar_type")));
    }

    @Test
    void downloadBill() {
        assumeConfigured();
        call(() -> api().downloadBill(PayTestBase.downloadUrl()));
    }
}
