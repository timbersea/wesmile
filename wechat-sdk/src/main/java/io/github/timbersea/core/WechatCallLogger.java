package io.github.timbersea.core;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import retrofit2.Call;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/**
 * 微信接口调用的调试日志组装器。
 * <p>
 * 只负责一件事：把一次调用（接口方法名、最终 URL、请求体、响应体）拼成人类可读的文本并以 debug 级别输出。
 * 不参与请求执行、不改变响应结果，因此调用方是否使用本类不影响业务逻辑。
 * <p>
 * 约定：
 * <ul>
 *     <li>URL 直接用最终请求地址，query string 原样保留在 URL 里；</li>
 *     <li>文件、二进制流不打印字节内容，只输出类型、文件名、大小等可读信息；</li>
 *     <li>响应流不会被读取消费，避免影响真正的下载逻辑。</li>
 * </ul>
 *
 * @author auto-gen
 */
final class WechatCallLogger {

    /**
     * 单例：本类无可变状态，无需重复创建
     */
    static final WechatCallLogger INSTANCE = new WechatCallLogger();
    private static final Logger log = LoggerFactory.getLogger(WechatCallLogger.class);
    /**
     * 仅用于日志打印的 ObjectMapper：按字段序列化，保留 @JsonProperty 的 snake_case 名称。
     * 与业务使用的转换器相互独立，不影响反序列化行为。
     */
    private static final ObjectMapper LOG_MAPPER = new ObjectMapper()
            .setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY)
            .setVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.NONE)
            .setVisibility(PropertyAccessor.IS_GETTER, JsonAutoDetect.Visibility.NONE)
            .setSerializationInclusion(JsonInclude.Include.NON_NULL)
            .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);

    /**
     * 单个 body 在日志中的最大字符数，超出截断
     */
    private static final int MAX_TEXT_LENGTH = 4000;

    private WechatCallLogger() {
    }

    /**
     * 沿继承链查找字段，找不到返回 null。
     */
    private static Field findField(Class<?> type, String name) {
        Class<?> current = type;
        while (current != null && current != Object.class) {
            try {
                return current.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            }
        }
        return null;
    }

    /**
     * 是否开启 debug 日志，调用方可据此跳过耗时的描述组装。
     */
    boolean isDebugEnabled() {
        return log.isDebugEnabled();
    }

    /**
     * 统一的调用日志：成功、HTTP 失败、业务失败都走这一个出口，字段完全一致。
     * <p>
     * 也就是说，接口名、方法名、URL、请求体、响应体是每次调用的常规 debug 输出，
     * 而不是只有出错时才补一条。
     *
     * @param call         retrofit 调用对象，用于取接口名与方法名
     * @param request      真正发出的请求（含 access_token 等拦截器追加的参数）
     * @param outcome      结果描述：成功 / HTTP失败 / 业务失败 / 请求异常
     * @param httpCode     HTTP 状态码，尚未拿到响应时为 null
     * @param requestBody  请求体可读文本
     * @param responseBody 响应体可读文本
     * @param error        非 null 时作为异常堆栈附加输出
     */
    void logCall(Call<?> call, Request request, String outcome, Integer httpCode,
                 String requestBody, String responseBody, Throwable error) {
        if (!log.isDebugEnabled()) {
            return;
        }
        String message = buildCallLog(call, request, outcome, httpCode, requestBody, responseBody);
        if (error == null) {
            log.debug(message);
        } else {
            log.debug(message, error);
        }
    }

    /**
     * 拼装调用日志正文，单独暴露出来便于单测断言字段是否齐全。
     */
    String buildCallLog(Call<?> call, Request request, String outcome, Integer httpCode,
                        String requestBody, String responseBody) {
        StringBuilder sb = new StringBuilder(256);
        sb.append("微信接口调用").append(outcome == null ? "" : outcome);
        if (request != null) {
            sb.append(' ').append(request.method());
        }
        sb.append(" -> httpCode=").append(httpCode == null ? "无" : httpCode);
        sb.append("\n  interface: ").append(resolveInterfaceName(call));
        sb.append("\n  method: ").append(resolveMethodName(call));
        sb.append("\n  url: ").append(request == null ? "无" : request.url());
        sb.append("\n  requestBody: ").append(requestBody == null ? "无" : requestBody);
        sb.append("\n  responseBody: ").append(responseBody == null ? "无" : responseBody);
        return sb.toString();
    }

    // ------------------------------------------------------------------ 接口方法名

    /**
     * 取接口名，如 {@code WeChatBaseService}。
     */
    String resolveInterfaceName(Call<?> call) {
        Method method = resolveMethod(call);
        return method == null ? "unknown" : method.getDeclaringClass().getSimpleName();
    }

    /**
     * 取接口方法名，如 {@code getApiDomainIp}。
     * <p>
     * 两个字段来自 retrofit 的私有字段 {@code OkHttpCall.requestFactory.method}，未对外暴露，只能反射读取；
     * 反射失败时降级为 {@code unknown}，不影响正常调用。
     */
    String resolveMethodName(Call<?> call) {
        Method method = resolveMethod(call);
        return method == null ? "unknown" : method.getName();
    }

    private Method resolveMethod(Call<?> call) {
        if (call == null) {
            return null;
        }
        try {
            Field requestFactoryField = findField(call.getClass(), "requestFactory");
            if (requestFactoryField == null) {
                return null;
            }
            requestFactoryField.setAccessible(true);
            Object requestFactory = requestFactoryField.get(call);
            if (requestFactory == null) {
                return null;
            }
            Field methodField = findField(requestFactory.getClass(), "method");
            if (methodField == null) {
                return null;
            }
            methodField.setAccessible(true);
            Object method = methodField.get(requestFactory);
            return method instanceof Method ? (Method) method : null;
        } catch (Throwable t) {
            // 字段被裁剪、模块访问受限等情况一律降级，不影响接口调用
            return null;
        }
    }

    // ------------------------------------------------------------------ 请求体

    /**
     * 把请求体转成可读文本：表单按字段展开，multipart 中的文件只描述文件名/类型/大小。
     * <p>
     * 调用方构造异常信息时也会复用该描述。
     */
    String describeRequestBody(RequestBody body) {
        if (body == null) {
            return "无";
        }
        try {
            if (body instanceof MultipartBody) {
                return describeMultipart((MultipartBody) body);
            }
            if (body instanceof FormBody) {
                return describeForm((FormBody) body);
            }
            MediaType contentType = body.contentType();
            if (isBinary(contentType)) {
                return "[文件] type=" + (contentType == null ? "unknown" : contentType)
                        + ", size=" + readableSize(body.contentLength());
            }
            Buffer buffer = new Buffer();
            body.writeTo(buffer);
            return truncate(buffer.readUtf8());
        } catch (IOException e) {
            return "[读取请求体失败] " + e.getMessage();
        }
    }

    private String describeMultipart(MultipartBody body) {
        StringBuilder sb = new StringBuilder("[multipart/form-data]");
        List<MultipartBody.Part> parts = body.parts();
        for (MultipartBody.Part part : parts) {
            sb.append("\n    - ");
            sb.append(describePart(part));
        }
        return sb.toString();
    }

    private String describePart(MultipartBody.Part part) {
        RequestBody partBody = part.body();
        String disposition = part.headers() == null ? null : part.headers().get("Content-Disposition");
        String fieldName = dispositionValue(disposition, "name");
        String fileName = dispositionValue(disposition, "filename");
        MediaType contentType = partBody.contentType();
        StringBuilder sb = new StringBuilder();
        sb.append("name=").append(fieldName == null ? "?" : fieldName);
        if (fileName != null) {
            sb.append(", fileName=").append(fileName);
        }
        sb.append(", type=").append(contentType == null ? "unknown" : contentType);
        sb.append(", size=").append(readableSize(safeContentLength(partBody)));
        if (fileName != null || isBinary(contentType)) {
            sb.append(" (文件，内容不打印)");
            return sb.toString();
        }
        try {
            Buffer buffer = new Buffer();
            partBody.writeTo(buffer);
            sb.append("\n      value=").append(truncate(buffer.readUtf8()));
        } catch (IOException e) {
            sb.append(" (读取失败: ").append(e.getMessage()).append(")");
        }
        return sb.toString();
    }

    /**
     * 从 Content-Disposition 头里取 name / filename 的值。
     */
    private String dispositionValue(String disposition, String key) {
        if (disposition == null) {
            return null;
        }
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile(key + "=\"([^\"]*)\"", java.util.regex.Pattern.CASE_INSENSITIVE)
                .matcher(disposition);
        return m.find() ? m.group(1) : null;
    }

    private String describeForm(FormBody body) {
        StringBuilder sb = new StringBuilder("[application/x-www-form-urlencoded]");
        for (int i = 0; i < body.size(); i++) {
            sb.append(i == 0 ? " " : "&")
                    .append(body.name(i)).append("=").append(body.value(i));
        }
        return truncate(sb.toString());
    }

    // ------------------------------------------------------------------ 响应体

    String describeResponseBody(Object body) {
        if (body == null) {
            return "无";
        }
        if (body instanceof ResponseBody) {
            return describeBinaryBody(((ResponseBody) body).contentType(),
                    ((ResponseBody) body).contentLength());
        }
        if (body instanceof byte[]) {
            return describeBinaryBody(null, ((byte[]) body).length);
        }
        if (body instanceof CharSequence) {
            return truncate(body.toString());
        }
        return toJson(body);
    }

    /**
     * 把错误响应体转成可读文本；调用方若已读取过流则不要再调用。
     */
    String describeErrorBody(ResponseBody errorBody) {
        if (errorBody == null) {
            return "无";
        }
        MediaType contentType = errorBody.contentType();
        if (isBinary(contentType)) {
            return describeBinaryBody(contentType, errorBody.contentLength());
        }
        try {
            return truncate(errorBody.string());
        } catch (IOException e) {
            return "[读取响应体失败] " + e.getMessage();
        }
    }

    // ------------------------------------------------------------------ 工具方法

    /**
     * 二进制内容的友好描述：只给类型和大小，不打印字节。
     */
    private String describeBinaryBody(MediaType contentType, long length) {
        return "[文件/二进制流] Content-Type: " + (contentType == null ? "unknown" : contentType)
                + ", size: " + readableSize(length)
                + "（内容为字节流，未读取也不打印）";
    }

    private boolean isBinary(MediaType contentType) {
        if (contentType == null) {
            return false;
        }
        String type = contentType.type().toLowerCase();
        String subtype = contentType.subtype().toLowerCase();
        if ("text".equals(type) || subtype.contains("json") || subtype.contains("xml")
                || subtype.contains("x-www-form-urlencoded")) {
            return false;
        }
        return "multipart".equals(type) || "image".equals(type) || "audio".equals(type)
                || "video".equals(type) || "application".equals(type);
    }

    private String toJson(Object obj) {
        try {
            return truncate(LOG_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj));
        } catch (Exception e) {
            String s = String.valueOf(obj);
            return s.startsWith(obj.getClass().getName() + "@")
                    ? obj.getClass().getSimpleName() + "(toString 不可读)" : truncate(s);
        }
    }

    /**
     * RequestBody#contentLength 声明了 IOException，这里静默兜底为“未知”。
     */
    private long safeContentLength(RequestBody body) {
        try {
            return body.contentLength();
        } catch (IOException e) {
            return -1L;
        }
    }

    private String readableSize(long bytes) {
        if (bytes < 0) {
            return "未知";
        }
        if (bytes < 1024) {
            return bytes + " B";
        }
        if (bytes < 1024 * 1024) {
            return String.format("%.1f KB", bytes / 1024.0);
        }
        return String.format("%.1f MB", bytes / 1024.0 / 1024.0);
    }

    private String truncate(String text) {
        if (text == null) {
            return "无";
        }
        if (text.length() <= MAX_TEXT_LENGTH) {
            return text;
        }
        return text.substring(0, MAX_TEXT_LENGTH) + "...(已截断，总长度 " + text.length() + " 字符)";
    }
}
