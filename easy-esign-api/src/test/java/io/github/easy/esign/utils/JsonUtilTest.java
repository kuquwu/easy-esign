package io.github.easy.esign.utils;

import io.github.easy.esign.struct.ESignResp;
import io.github.easy.esign.struct.sign.resp.SignFlowAppendSignFieldsResp;
import io.github.easy.esign.struct.sign.resp.SignFlowDetailResp;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class JsonUtilTest {

    @Test
    void parsesNestedOrganizationTransactorAndRetainsAccountAccess() {
        String json = """
                {"code":0,"data":{"signers":[{"orgSigner":{
                    "transactor":{"psnId":"operator-id","psnName":"测试经办人","psnAccount":{
                        "accountMobile":"13000000000","accountEmail":"operator@example.test"
                    }}
                }}]}}
                """;

        SignFlowDetailResp.OrgSigner signer = JsonUtil.parseESignResp(json, SignFlowDetailResp.class)
                .getData().getSigners().get(0).getOrgSigner();
        assertEquals("operator-id", signer.getTransactorInfo().getPsnId());
        assertEquals("测试经办人", signer.getTransactorInfo().getPsnName());
        assertEquals("operator@example.test", signer.getTransactorInfo().getPsnAccount().getAccountEmail());
        assertEquals("13000000000", signer.getTransactor().getAccountMobile());
    }

    @Test
    void parsesFlatOrganizationTransactorAccount() {
        SignFlowDetailResp.OrgSigner signer = JsonUtil.parseObject(
                "{\"transactor\":{\"accountMobile\":\"13000000000\"}}", SignFlowDetailResp.OrgSigner.class);
        assertEquals("13000000000", signer.getTransactor().getAccountMobile());
    }

    @Test
    void parsesESignResponseWhoseDataIsAList() {
        String json = "{\"code\":0,\"message\":\"成功\",\"data\":[{"
                + "\"signFieldId\":\"sign-field-id\","
                + "\"fileId\":\"file-id\","
                + "\"psnId\":null,"
                + "\"psnAccount\":null,"
                + "\"orgId\":\"org-id\","
                + "\"orgName\":null}]}";

        ESignResp<List<SignFlowAppendSignFieldsResp>> response =
                JsonUtil.parseESignRespList(json, SignFlowAppendSignFieldsResp.class);

        assertEquals(0, response.getCode());
        assertEquals("成功", response.getMessage());
        assertEquals(1, response.getData().size());
        assertEquals("sign-field-id", response.getData().get(0).getSignFieldId());
        assertEquals("file-id", response.getData().get(0).getFileId());
        assertEquals("org-id", response.getData().get(0).getOrgId());
        assertNull(response.getData().get(0).getPsnId());
    }
}
