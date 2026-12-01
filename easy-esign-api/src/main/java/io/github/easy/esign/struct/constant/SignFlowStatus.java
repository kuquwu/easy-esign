package io.github.easy.esign.struct.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 签署流程详情中的 signFlowStatus。
 */
@Getter
@AllArgsConstructor
public enum SignFlowStatus {

    DRAFT(0, "草稿"),
    SIGNING(1, "签署中"),
    COMPLETED(2, "已完成"),
    REVOKED(3, "已撤销"),
    EXPIRED(5, "已过期"),
    REFUSED(7, "已拒签");

    private final int code;
    private final String description;

    public boolean matches(Integer code) {
        return code != null && this.code == code;
    }
}
