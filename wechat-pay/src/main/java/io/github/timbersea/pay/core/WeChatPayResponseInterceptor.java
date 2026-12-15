package io.github.timbersea.pay.core;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import java.io.IOException;

/**
 * 应答处理拦截器：
 * <ol>
 *   <li>校验 Wechatpay-Signature 应答签名，防篡改</li>
 *   <li>非 2xx 时把微信支付的 {code,message} 错误体转成 {@link WeChatPayApiException}</li>
 * </ol>
 */
public class WeChatPayResponseInterceptor implements Interceptor {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final WeChatPayConfig config;
    private final WeChatPaySigner signer;

    public WeChatPayResponseInterceptor(WeChatPayConfig config, WeChatPaySigner signer) {
        this.config = config;
        this.signer = signer;
    }

    private static String text(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value == null || value.isNull() ? null : value.asText();
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Response response = chain.proceed(chain.request());

        String bodyString = null;
        ResponseBody body = response.body();
        if (body != null) {
            bodyString = body.string();
        }

        if (config.isVerifySignature()) {
            verifyOrThrow(response, bodyString);
        }

        if (!response.isSuccessful()) {
            throw buildException(response, bodyString, chain.request());
        }

        if (body == null) {
            return response;
        }
        MediaType contentType = body.contentType();
        return response.newBuilder()
                .body(ResponseBody.create(bodyString, contentType))
                .build();
    }

    private void verifyOrThrow(Response response, String bodyString) {
        String signature = response.header("Wechatpay-Signature");
        String timestamp = response.header("Wechatpay-Timestamp");
        String nonce = response.header("Wechatpay-Nonce");
        String serial = response.header("Wechatpay-Serial");
        if (signature == null || timestamp == null || nonce == null) {
            // 无签名头的应答（如 204 关单）不校验
            return;
        }
        if (!signer.verify(timestamp, nonce, bodyString, signature, serial)) {
            if (config.isStrictVerify()) {
                throw new WeChatPayApiException(response.code(), null, "微信支付应答签名验证失败",
                        response.request().url().toString(), null, bodyString);
            }
        }
    }

    private WeChatPayApiException buildException(Response response, String bodyString, Request request) {
        String code = null;
        String message = null;
        if (bodyString != null && !bodyString.trim().isEmpty()) {
            try {
                JsonNode node = MAPPER.readTree(bodyString);
                code = text(node, "code");
                message = text(node, "message");
            } catch (IOException ignored) {
                // 非 JSON 错误体，保留原文
            }
        }
        String detail = message;
        if (detail == null || detail.trim().isEmpty()) {
            detail = code == null ? "HTTP " + response.code() : code;
        }
        String reqBody = "";
        try {
            reqBody = WeChatPayAuthInterceptor.readBody(request);
        } catch (IOException ignored) {
            // 读不到请求体不影响异常信息
        }
        return new WeChatPayApiException(response.code(), code, detail,
                request.url().toString(), reqBody, bodyString);
    }
}

