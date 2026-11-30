package io.github.easy.esign.struct.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 签署类回调通知事件。
 */
@Getter
@AllArgsConstructor
public enum SignAction {

    OPERATOR_READ("OPERATOR_READ", "签署方-已读通知"),

    SIGN_MISSON_COMPLETE("SIGN_MISSON_COMPLETE", "签署方-签署结果通知"),

    SIGN_FLOW_COMPLETE("SIGN_FLOW_COMPLETE", "流程结束通知"),

    SIGN_FLOW_INITIATED("SIGN_FLOW_INITIATED", "签署发起成功通知"),

    OPERATOR_CORRECT_IDENTITY("OPERATOR_CORRECT_IDENTITY", "签署人更正个人信息回调通知"),

    TRANSMISS_SIGN("TRANSMISS_SIGN", "经办人转交签署任务通知"),

    SIGN_SEAL_EXAMINE_REJECTED("SIGN_SEAL_EXAMINE_REJECTED", "用印审批驳回通知"),

    SIGN_FILE_RESCISSION_INITIATE("SIGN_FILE_RESCISSION_INITIATE", "合同发起解约通知"),

    SIGN_FILE_RESCINDED("SIGN_FILE_RESCINDED", "合同解约成功通知"),

    COPIER_READ("COPIER_READ", "抄送方-已读通知"),

    BATCH_SIGN_FLOW_COMPLETE("BATCH_SIGN_FLOW_COMPLETE", "批量签署结果通知");

    private final String action;
    private final String description;

    /**
     * 根据回调事件值获取对应的签署通知事件。
     *
     * @param action 回调事件值
     * @return 对应事件；不存在时返回 {@code null}
     */
    public static SignAction getByAction(String action) {
        for (SignAction value : values()) {
            if (value.action.equals(action)) {
                return value;
            }
        }
        return null;
    }
}
