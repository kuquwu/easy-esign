package io.github.easy.esign.struct.sign.resp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 追加签署方和签署区响应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignFlowAppendSignFieldsResp {

    /**
     * 签署区ID
     */
    private String signFieldId;

    /**
     * 文件ID
     */
    private String fileId;

    /**
     * 个人账号ID
     */
    private String psnId;

    /**
     * 个人账号标识
     */
    private String psnAccount;

    /**
     * 机构账号ID
     */
    private String orgId;

    /**
     * 机构名称
     */
    private String orgName;
}
