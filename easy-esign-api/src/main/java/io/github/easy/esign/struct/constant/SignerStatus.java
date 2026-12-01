package io.github.easy.esign.struct.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 签署流程详情中签署方的 signStatus。
 */
@Getter
@AllArgsConstructor
public enum SignerStatus {

    WAITING(0, "等待签署"),
    SIGNING(1, "签署中"),
    SIGNED(2, "已签署"),
    PENDING_APPROVAL(3, "等待审批"),
    REFUSED(4, "已拒签");

    private final int code;
    private final String description;

    public boolean matches(Integer code) {
        return code != null && this.code == code;
    }
}
