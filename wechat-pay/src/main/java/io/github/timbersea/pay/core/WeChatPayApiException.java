package io.github.timbersea.pay.core;

/**
 * 微信支付 APIv3 调用异常。
 * <p>
 * 与公众号/小程序体系的 {@code WechatApiException}（errcode 为整型）不同，
 * 支付 v3 的业务错误码是字符串 {@code code}，且 HTTP 状态码本身携带语义，
 * 因此单独定义。
 */
public class WeChatPayApiException extends RuntimeException {

    private final Integer httpCode;
    private final String code;
    private final String detailMessage;
    private final String url;
    private final String requestBody;
    private final String responseBody;

    public WeChatPayApiException(Integer httpCode, String code, String detailMessage, String url,
                                 String requestBody, String responseBody) {
        super(buildMessage(httpCode, code, detailMessage, url));
        this.httpCode = httpCode;
        this.code = code;
        this.detailMessage = detailMessage;
        this.url = url;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
    }

    public WeChatPayApiException(Integer httpCode, String code, String detailMessage, String url,
                                 String requestBody, String responseBody, Throwable cause) {
        this(httpCode, code, detailMessage, url, requestBody, responseBody);
        initCause(cause);
    }

    private static String buildMessage(Integer httpCode, String code, String detailMessage, String url) {
        StringBuilder sb = new StringBuilder("微信支付接口返回错误");
        if (httpCode != null) {
            sb.append(": httpCode=").append(httpCode);
            sb.append(", code=").append(code == null ? "无" : code);
        } else if (code != null) {
            sb.append(": code=").append(code);
        }
        if (detailMessage != null && !detailMessage.trim().isEmpty()) {
            sb.append(", message=").append(detailMessage.trim());
        }
        if (url != null && !url.isEmpty()) {
            sb.append(", url=").append(url);
        }
        return sb.toString();
    }

    public Integer getHttpCode() {
        return httpCode;
    }

    /**
     * 业务错误码，如 PARAM_ERROR、ORDER_NOT_EXIST
     */
    public String getCode() {
        return code;
    }

    /**
     * 微信返回的错误描述
     */
    public String getDetailMessage() {
        return detailMessage;
    }

    public String getUrl() {
        return url;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public String getResponseBody() {
        return responseBody;
    }

    @Override
    public String toString() {
        return "WeChatPayApiException{" +
                "httpCode=" + httpCode +
                ", code='" + code + '\'' +
                ", message='" + detailMessage + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
