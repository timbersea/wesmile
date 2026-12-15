package io.github.timbersea.pay.security;

import com.fasterxml.jackson.annotation.JsonProperty;
import retrofit2.http.GET;

import java.util.List;

/**
 * 微信支付 - 平台证书
 * 官方文档：<a href="https://pay.weixin.qq.com/doc/v3/merchant/">https://pay.weixin.qq.com/doc/v3/merchant/</a>
 *
 * @author auto-gen
 */
public interface WeChatPayCertificateService {

    /**
     * 提示 如果自行实现验证平台签名逻辑的话，需要注意以下事项: - 程序实现定期更新平台证书的逻辑，不要硬编码验证应答消息签名的平台证书。 - 定期调用该接口，间隔时间小于12 小时。 -
     * 加密请求消息中的敏感信息时，使用最新的平台证书（即：证书启用时间较晚的证书）。 - 首次下载证书，可以使用微信支付提供的证书下载工具。 - 该接口没有query参数或者pat…
     */
    @GET("/v3/certificates")
    DownloadCertificatesResp downloadCertificates();

    class DownloadCertificatesResp {
        /**
         * 【验签时使用的平台证书序列号】 平台证书的详情，包括此资源的所有定义，业务方需要自行添加
         */
        @JsonProperty("data")
        private List<Data> data;

        public List<Data> getData() {
            return data;
        }

        public void setData(List<Data> data) {
            this.data = data;
        }


        class Data {
            /**
             * 【证书序列号】 平台证书的主键，唯一定义此资源的标识
             */
            @JsonProperty("serial_no")
            private String serialNo;
            /**
             * 【证书启用时间】 启用证书的时间，时间格式为RFC3339。每个平台证书的启用时间是固定的。
             */
            @JsonProperty("effective_time")
            private Long effectiveTime;
            /**
             * 【证书弃用时间】 弃用证书的时间，时间格式为RFC3339。更换平台证书前，会提前24小时修改老证书的弃用时间，接口返回新老两个平台证书。更换完成后，接口会返回最新的平台证书。
             */
            @JsonProperty("expire_time")
            private Long expireTime;
            /**
             * 【证书信息】 证书内容
             */
            @JsonProperty("encrypt_certificate")
            private EncryptCertificate encryptCertificate;

            public String getSerialNo() {
                return serialNo;
            }

            public void setSerialNo(String serialNo) {
                this.serialNo = serialNo;
            }

            public Long getEffectiveTime() {
                return effectiveTime;
            }

            public void setEffectiveTime(Long effectiveTime) {
                this.effectiveTime = effectiveTime;
            }

            public Long getExpireTime() {
                return expireTime;
            }

            public void setExpireTime(Long expireTime) {
                this.expireTime = expireTime;
            }

            public EncryptCertificate getEncryptCertificate() {
                return encryptCertificate;
            }

            public void setEncryptCertificate(EncryptCertificate encryptCertificate) {
                this.encryptCertificate = encryptCertificate;
            }


            class EncryptCertificate {
                /**
                 * 【加密证书的算法】 对开启结果数据进行加密的加密算法，目前只支持AEAD_AES_256_GCM。
                 */
                @JsonProperty("algorithm")
                private String algorithm;
                /**
                 * 【加密证书的随机串】 对应到加密算法中的IV。
                 */
                @JsonProperty("nonce")
                private String nonce;
                /**
                 * 【加密证书的附加数据】 加密证书的附加数据，固定为“certificate"。
                 */
                @JsonProperty("associated_data")
                private String associatedData;
                /**
                 * 【加密后的证书内容】 使用API KEY和上述参数，可以解密出平台证书的明文。证书明文为PEM格式。（注意：更换证书时会出现PEM格式中的证书失效时间与接口返回的证书弃用时间不一致的情况）
                 */
                @JsonProperty("ciphertext")
                private String ciphertext;

                public String getAlgorithm() {
                    return algorithm;
                }

                public void setAlgorithm(String algorithm) {
                    this.algorithm = algorithm;
                }

                public String getNonce() {
                    return nonce;
                }

                public void setNonce(String nonce) {
                    this.nonce = nonce;
                }

                public String getAssociatedData() {
                    return associatedData;
                }

                public void setAssociatedData(String associatedData) {
                    this.associatedData = associatedData;
                }

                public String getCiphertext() {
                    return ciphertext;
                }

                public void setCiphertext(String ciphertext) {
                    this.ciphertext = ciphertext;
                }

            }
        }
    }
}
