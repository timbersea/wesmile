package io.github.timbersea.core;

public class WechatApiException extends RuntimeException {
    private Integer httpCode;
    private Integer errcode;
    private String errmsg;
    private String url;
    private String requestBody;
    private String responseBody;

    public WechatApiException(Integer errcode, String errmsg, String url, String requestBody, String responseBody) {
        this(null, errcode, errmsg, url, requestBody, responseBody);
    }

    /**
     * @param httpCode HTTP 状态码；业务错误时也是 200，只有连接失败/解析失败才为空
     */
    public WechatApiException(Integer httpCode, Integer errcode, String errmsg, String url,
                              String requestBody, String responseBody) {
        super(buildMessage(httpCode, errcode, errmsg, url));
        this.httpCode = httpCode;
        this.errcode = errcode;
        this.errmsg = errmsg;
        this.url = url;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
    }

    /**
     * 生成可读的异常 message，避免 getMessage() 为 null（堆栈里只剩一个 null，看起来像 NPE）。
     */
    private static String buildMessage(Integer httpCode, Integer errcode, String errmsg, String url) {
        StringBuilder sb = new StringBuilder("微信接口返回错误");
        if (httpCode != null) {
            sb.append(": httpCode=").append(httpCode);
            sb.append(", errcode=").append(errcode == null ? "无" : errcode);
        } else if (errcode != null) {
            sb.append(": errcode=").append(errcode);
        }
        if (errmsg != null && !errmsg.trim().isEmpty()) {
            sb.append(", errmsg=").append(errmsg.trim());
        }
        if (url != null && !url.isEmpty()) {
            sb.append(", url=").append(url);
        }
        return sb.toString();
    }

    public Integer getHttpCode() {
        return httpCode;
    }

    public Integer getErrcode() {
        return errcode;
    }

    public String getErrmsg() {
        return errmsg;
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
        return "WechatApiException{" +
                "httpCode=" + httpCode +
                ", errcode=" + errcode +
                ", errmsg='" + errmsg + '\'' +
                ", url='" + url + '\'' +
                ", requestBody='" + requestBody + '\'' +
                ", responseBody='" + responseBody + '\'' +
                '}';
    }
}
