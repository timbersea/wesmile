package io.github.timbersea.pay.core;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 端到端验证客户端：签名头、JSON 序列化、错误码映射、204 空应答。
 * 使用 JDK 自带 HttpServer 做桩，不依赖真实商户证书与第三方测试库。
 */
class WeChatPayClientTest {

    private static HttpServer http;
    private static DemoService service;

    private static volatile int stubStatus = 200;
    private static volatile String stubBody = "{}";
    private static volatile String lastPath;
    private static volatile String lastAuthorization;
    private static volatile String lastRequestBody;

    @BeforeAll
    static void setUp() throws Exception {
        http = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        http.createContext("/", new StubHandler());
        http.start();

        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair keyPair = generator.generateKeyPair();

        WeChatPayConfig config = WeChatPayConfig.create()
                .mchId("1900000001")
                .serialNo("TEST_SERIAL")
                .privateKey(keyPair.getPrivate())
                .apiV3Key("01234567890123456789012345678901")
                .publicKeyId("TEST_SERIAL")
                .publicKey(keyPair.getPublic())
                .baseUrl("http://127.0.0.1:" + http.getAddress().getPort() + "/");

        service = WeChatPayClient.create(config).create(DemoService.class);
    }

    @AfterAll
    static void tearDown() {
        http.stop(0);
    }

    @BeforeEach
    void resetStub() {
        stubStatus = 200;
        stubBody = "{}";
        lastPath = null;
        lastAuthorization = null;
        lastRequestBody = null;
    }

    @Test
    void addsAuthorizationHeaderAndSignsPath() {
        stubBody = "{\"appid\":\"wx123\"}";
        DemoResp resp = service.get("ORDER_1", "1900000001");
        assertEquals("wx123", resp.getAppid());

        assertTrue(lastAuthorization.startsWith("WECHATPAY2-SHA256-RSA2048 "), lastAuthorization);
        assertTrue(lastAuthorization.contains("mchid=\"1900000001\""), lastAuthorization);
        assertTrue(lastAuthorization.contains("serial_no=\"TEST_SERIAL\""), lastAuthorization);
        assertEquals("/v3/demo/ORDER_1?mchid=1900000001", lastPath);
    }

    @Test
    void serializesBodyAsJson() {
        stubBody = "{\"appid\":\"wx123\"}";
        DemoReq req = new DemoReq();
        req.setOutTradeNo("ORDER_1");
        assertEquals("wx123", service.post(req).getAppid());
        assertEquals("{\"out_trade_no\":\"ORDER_1\"}", lastRequestBody.trim());
    }

    @Test
    void mapsErrorBodyToException() {
        stubStatus = 400;
        stubBody = "{\"code\":\"PARAM_ERROR\",\"message\":\"参数错误\"}";
        WeChatPayApiException e = assertThrows(WeChatPayApiException.class,
                () -> service.get("ORDER_1", "1900000001"));
        assertEquals(Integer.valueOf(400), e.getHttpCode());
        assertEquals("PARAM_ERROR", e.getCode());
        assertEquals("参数错误", e.getDetailMessage());
        assertTrue(e.getMessage().contains("PARAM_ERROR"), e.getMessage());
    }

    @Test
    void returnsNullFor204Response() {
        stubStatus = 204;
        stubBody = "";
        assertNull(service.close());
    }

    interface DemoService {

        @GET("/v3/demo/{id}")
        DemoResp get(@Path("id") String id, @Query("mchid") String mchid);

        @POST("/v3/demo")
        DemoResp post(@Body DemoReq req);

        @POST("/v3/demo/close")
        Void close();
    }

    static class DemoReq {
        @JsonProperty("out_trade_no")
        private String outTradeNo;

        public String getOutTradeNo() {
            return outTradeNo;
        }

        public void setOutTradeNo(String outTradeNo) {
            this.outTradeNo = outTradeNo;
        }
    }

    static class DemoResp {
        @JsonProperty("appid")
        private String appid;

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }
    }

    /**
     * 记录请求并返回预设应答
     */
    static class StubHandler implements HttpHandler {
        private static String read(InputStream in) throws IOException {
            java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
            byte[] chunk = new byte[1024];
            int len;
            while ((len = in.read(chunk)) != -1) {
                buffer.write(chunk, 0, len);
            }
            return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            lastPath = exchange.getRequestURI().getPath()
                    + (exchange.getRequestURI().getRawQuery() == null ? "" : "?"
                    + exchange.getRequestURI().getRawQuery());
            lastAuthorization = exchange.getRequestHeaders().getFirst("Authorization");
            lastRequestBody = read(exchange.getRequestBody());

            byte[] bytes = stubBody.getBytes(StandardCharsets.UTF_8);
            if (stubStatus == 204 || bytes.length == 0) {
                exchange.sendResponseHeaders(stubStatus, -1);
            } else {
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(stubStatus, bytes.length);
                try (OutputStream out = exchange.getResponseBody()) {
                    out.write(bytes);
                }
            }
            exchange.close();
        }
    }
}
