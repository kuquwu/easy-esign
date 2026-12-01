package io.github.easy.esign.struct.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 签署方签署结果通知中的 signResult。
 */
@Getter
@AllArgsConstructor
public enum SignResult {

    COMPLETED(2, "签署完成");

    private final int code;
    private final String description;

    public boolean matches(Integer code) {
        return code != null && this.code == code;
    }
}
