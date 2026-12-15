package io.github.timbersea.pay.trade.complaint;

import io.github.timbersea.pay.PayTestBase;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 消费者投诉2.0 真实请求测试：读取环境变量里的商户证书直连微信支付。
 * <p>
 * 未配置凭证时整类 skipped；配置后如返回签名/鉴权错误则失败，业务错误码视为请求已到达网关。
 */
class WeChatPayComplaintServiceLiveTest extends PayTestBase {

    private static WeChatPayComplaintService api;

    private static WeChatPayComplaintService api() {
        if (api == null) {
            api = PayTestBase.api(WeChatPayComplaintService.class);
        }
        return api;
    }

    @Test
    void queryComplaint() {
        assumeConfigured();
        call(() -> api().queryComplaint(PayTestBase.sample("complaint_id")));
    }

    @Test
    void queryComplaints() {
        assumeConfigured();
        call(() -> api().queryComplaints(PayTestBase.sampleLong("limit"), PayTestBase.sampleLong("offset"), PayTestBase.sample("begin_date"), PayTestBase.sample("end_date"), PayTestBase.sample("complainted_mchid")));
    }

    @Test
    void createComplaintCallback() {
        assumeConfigured();
        call(() -> api().createComplaintCallback(new WeChatPayComplaintService.CreateComplaintCallbackReq()));
    }

    @Test
    void getComplaintCallback() {
        assumeConfigured();
        call(() -> api().getComplaintCallback());
    }

    @Test
    void queryComplaintNegotiationHistory() {
        assumeConfigured();
        call(() -> api().queryComplaintNegotiationHistory(PayTestBase.sample("complaint_id"), PayTestBase.sampleLong("limit"), PayTestBase.sampleLong("offset")));
    }

    @Test
    void deleteComplaintCallback() {
        assumeConfigured();
        call(() -> api().deleteComplaintCallback());
    }

    @Test
    void updateRefundApproval() {
        assumeConfigured();
        call(() -> api().updateRefundApproval(PayTestBase.sample("complaint_id"), new WeChatPayComplaintService.UpdateRefundApprovalReq()));
    }

    @Test
    void replyComplaint() {
        assumeConfigured();
        call(() -> api().replyComplaint(PayTestBase.sample("complaint_id"), new WeChatPayComplaintService.ReplyComplaintReq()));
    }

    @Test
    void updateComplaintCallback() {
        assumeConfigured();
        call(() -> api().updateComplaintCallback(new WeChatPayComplaintService.UpdateComplaintCallbackReq()));
    }

    @Test
    void completeComplaint() {
        assumeConfigured();
        call(() -> api().completeComplaint(PayTestBase.sample("complaint_id"), new WeChatPayComplaintService.CompleteComplaintReq()));
    }

    @Test
    void uploadComplaintImage() {
        assumeConfigured();
        call(() -> api().uploadComplaintImage(PayTestBase.filePart(), PayTestBase.metaPart()));
    }

    @Test
    void replyComplaintImmediate() {
        assumeConfigured();
        call(() -> api().replyComplaintImmediate(PayTestBase.sample("complaint_id"), new WeChatPayComplaintService.ReplyComplaintImmediateReq()));
    }

    @Test
    void downloadComplaintImage() {
        assumeConfigured();
        call(() -> api().downloadComplaintImage(PayTestBase.sample("media_id")));
    }
}
