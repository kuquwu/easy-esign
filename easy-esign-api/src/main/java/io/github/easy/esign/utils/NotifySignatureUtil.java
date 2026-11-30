package io.github.easy.esign.utils;

import io.github.easy.esign.error.ESignException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * e签宝回调通知签名工具。
 *
 * @see <a href="https://open.esign.cn/doc/opendoc/notify3/pmy852">e签宝回调通知接收说明</a>
 */
public final class NotifySignatureUtil {
    private static final String HMAC_SHA256 = "HmacSHA256";

    private NotifySignatureUtil() {
    }

    /**
     * 验证回调通知签名。
     *
     * @param signature 请求头 {@code X-Tsign-Open-SIGNATURE} 的值
     * @param timestamp 请求头 {@code X-Tsign-Open-TIMESTAMP} 的值
     * @param queryParams 回调地址中配置的 Query 参数；可为 null
     * @param body 未经重新序列化或修改的原始请求体；可为 null
     * @param secret 回调所属应用的 Secret
     */
    public static boolean verify(String signature, String timestamp,
                                 Map<String, String> queryParams, String body, String secret) {
        if (signature == null) {
            return false;
        }
        String expected = sign(timestamp, queryParams, body, secret);
        return MessageDigest.isEqual(
                expected.getBytes(StandardCharsets.US_ASCII),
                signature.getBytes(StandardCharsets.US_ASCII));
    }

    /**
     * 计算回调通知签名，结果为小写十六进制字符串。
     */
    public static String sign(String timestamp, Map<String, String> queryParams,
                              String body, String secret) {
        if (timestamp == null) {
            throw new IllegalArgumentException("timestamp cannot be null");
        }
        if (secret == null) {
            throw new IllegalArgumentException("secret cannot be null");
        }

        String source = timestamp + joinQueryValues(queryParams) + (body == null ? "" : body);
        return hmacSha256Hex(source, secret);
    }

    private static String joinQueryValues(Map<String, String> queryParams) {
        if (queryParams == null || queryParams.isEmpty()) {
            return "";
        }
        StringBuilder values = new StringBuilder();
        queryParams.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> values.append(entry.getValue() == null ? "" : entry.getValue()));
        return values.toString();
    }

    private static String hmacSha256Hex(String source, String secret) {
        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), HMAC_SHA256));
            byte[] digest = mac.doFinal(source.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte value : digest) {
                hex.append(Character.forDigit((value >>> 4) & 0x0f, 16));
                hex.append(Character.forDigit(value & 0x0f, 16));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new ESignException("Failed to calculate callback signature", e);
        }
    }
}
