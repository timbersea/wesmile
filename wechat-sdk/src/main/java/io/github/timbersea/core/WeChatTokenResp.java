package io.github.timbersea.core;


/**
 * 获取 access_token 的响应。
 * <p>
 * 成功时返回 access_token / expires_in；失败时微信返回 errcode / errmsg（此时不会有前两个字段）。
 */
public class WeChatTokenResp {
    /**
     * 接口调用凭证
     */
    private String access_token;
    /**
     * 凭证有效期，单位秒
     */
    private Integer expires_in;
    /**
     * 错误码，成功时不返回
     */
    private Integer errcode;
    /**
     * 错误信息，成功时不返回
     */
    private String errmsg;

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }

    public Integer getExpires_in() {
        return expires_in;
    }

    public void setExpires_in(Integer expires_in) {
        this.expires_in = expires_in;
    }

    public Integer getErrcode() {
        return errcode;
    }

    public void setErrcode(Integer errcode) {
        this.errcode = errcode;
    }

    public String getErrmsg() {
        return errmsg;
    }

    public void setErrmsg(String errmsg) {
        this.errmsg = errmsg;
    }
}
