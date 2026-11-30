package io.github.easy.esign.utils;

import io.github.easy.esign.struct.ESignResp;
import io.github.easy.esign.struct.sign.resp.SignFlowAppendSignFieldsResp;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class JsonUtilTest {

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
