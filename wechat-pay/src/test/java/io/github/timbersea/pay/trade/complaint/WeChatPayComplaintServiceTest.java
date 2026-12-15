package io.github.timbersea.pay.trade.complaint;

import io.github.timbersea.pay.PayApiContractTestSupport;
import org.junit.jupiter.api.Test;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;

/**
 * 消费者投诉2.0 接口契约测试：校验方法名、HTTP 方法与路径与官方文档一致（不发起网络请求）。
 */
class WeChatPayComplaintServiceTest extends PayApiContractTestSupport {

    @Test
    void queryComplaint() {
        assertEndpoint(WeChatPayComplaintService.class, "queryComplaint", GET.class, "/v3/merchant-service/complaints" +
                "-v2/{complaint_id}");
    }

    @Test
    void queryComplaints() {
        assertEndpoint(WeChatPayComplaintService.class, "queryComplaints", GET.class, "/v3/merchant-service" +
                "/complaints-v2");
    }

    @Test
    void createComplaintCallback() {
        assertEndpoint(WeChatPayComplaintService.class, "createComplaintCallback", POST.class, "/v3/merchant-service" +
                "/complaint-notifications");
    }

    @Test
    void getComplaintCallback() {
        assertEndpoint(WeChatPayComplaintService.class, "getComplaintCallback", GET.class, "/v3/merchant-service" +
                "/complaint-notifications");
    }

    @Test
    void queryComplaintNegotiationHistory() {
        assertEndpoint(WeChatPayComplaintService.class, "queryComplaintNegotiationHistory", GET.class, "/v3/merchant" +
                "-service/complaints-v2/{complaint_id}/negotiation-historys");
    }

    @Test
    void deleteComplaintCallback() {
        assertEndpoint(WeChatPayComplaintService.class, "deleteComplaintCallback", DELETE.class, "/v3/merchant" +
                "-service/complaint-notifications");
    }

    @Test
    void updateRefundApproval() {
        assertEndpoint(WeChatPayComplaintService.class, "updateRefundApproval", POST.class, "/v3/merchant-service" +
                "/complaints-v2/{complaint_id}/update-refund-progress");
    }

    @Test
    void replyComplaint() {
        assertEndpoint(WeChatPayComplaintService.class, "replyComplaint", POST.class, "/v3/merchant-service" +
                "/complaints-v2/{complaint_id}/response");
    }

    @Test
    void updateComplaintCallback() {
        assertEndpoint(WeChatPayComplaintService.class, "updateComplaintCallback", PUT.class, "/v3/merchant-service" +
                "/complaint-notifications");
    }

    @Test
    void completeComplaint() {
        assertEndpoint(WeChatPayComplaintService.class, "completeComplaint", POST.class, "/v3/merchant-service" +
                "/complaints-v2/{complaint_id}/complete");
    }

    @Test
    void uploadComplaintImage() {
        assertEndpoint(WeChatPayComplaintService.class, "uploadComplaintImage", POST.class, "/v3/merchant-service" +
                "/images/upload");
    }

    @Test
    void replyComplaintImmediate() {
        assertEndpoint(WeChatPayComplaintService.class, "replyComplaintImmediate", POST.class, "/v3/merchant-service" +
                "/complaints-v2/{complaint_id}/response-immediate-service");
    }

    @Test
    void downloadComplaintImage() {
        assertEndpoint(WeChatPayComplaintService.class, "downloadComplaintImage", GET.class, "/v3/merchant-service" +
                "/images/{media_id}");
    }
}
