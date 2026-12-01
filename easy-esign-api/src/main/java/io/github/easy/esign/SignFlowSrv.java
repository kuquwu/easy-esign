package io.github.easy.esign;

import io.github.easy.esign.core.AbstractSrv;
import io.github.easy.esign.error.ESignException;
import io.github.easy.esign.struct.ESignResp;
import io.github.easy.esign.struct.doc.resp.FilesCreateByDocTemplateReq;
import io.github.easy.esign.struct.doc.resp.FilesCreateByDocTemplateResp;
import io.github.easy.esign.struct.sign.req.*;
import io.github.easy.esign.struct.sign.resp.*;
import io.github.easy.esign.utils.StrUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 签署
 */
public class SignFlowSrv extends AbstractSrv {

    /**
     * 填写模板生成文件
     */
    public ESignResp<FilesCreateByDocTemplateResp> filesCreateByDocTemplate(FilesCreateByDocTemplateReq request) {
        String path = "/v3/files/create-by-doc-template";
        return execute().post(path, request, FilesCreateByDocTemplateResp.class);
    }

    /**
     * 基于文件发起签署
     */
    public ESignResp<SignFlowCreateByFileResp> createByFile(SignFlowCreateByFileReq request) {
        String path = "/v3/sign-flow/create-by-file";
        return execute().post(path, request, SignFlowCreateByFileResp.class);
    }

    /**
     * 通过流程模板创建合同拟定和签署流程
     */
    public ESignResp<SignFlowCreateBySignTemplateResp> createBySignTemplate(SignFlowCreateBySignTemplateReq request) {
        String path = "/v3/sign-flow/create-by-sign-template";
        return execute().post(path, request, SignFlowCreateBySignTemplateResp.class);
    }

    /**
     * 添加平台方自动盖章签署区
     */
    public ESignResp<SignflowsSignfieldsPlatformSignResp> signFieldsPlatformSign(SignflowsSignfieldsPlatformSignReq request) {
        String path = "/v1/signflows/" + request.getSignFlowId() + "/signfields/platformSign";
        return execute().post(path, request, SignflowsSignfieldsPlatformSignResp.class);
    }

    /**
     * 获取签署页面链接
     */
    public ESignResp<SignFlowSignUrlResp> signUrl(SignFlowSignUrlReq request) {
        String path = "/v3/sign-flow/" + request.getSignFlowId() + "/sign-url";
        return execute().post(path, request, SignFlowSignUrlResp.class);
    }

    /**
     * 获取填写页面链接
     */
    public ESignResp<SignFlowDraftUrlResp> draftUrl(SignFlowDraftUrlReq request) {
        String path = "/v3/sign-flow/" + request.getSignFlowId() + "/draft-url";
        return execute().post(path, request, SignFlowDraftUrlResp.class);
    }

    /**
     * 查询签署流程详情
     */
    public ESignResp<SignFlowDetailResp> detail(String signFlowId) {
        String path = "/v3/sign-flow/" + signFlowId + "/detail";
        return execute().get(path, SignFlowDetailResp.class);
    }

    /**
     * 开启签署流程
     */
    public ESignResp<String> start(String signFlowId) {
        String path = "/v3/sign-flow/" + signFlowId + "/start";
        return execute().post(path, "", String.class);
    }

    /**
     * 追加签署方和签署区
     */
    public ESignResp<List<SignFlowAppendSignFieldsResp>> appendSignFields(
            String signFlowId, List<SignFlowCreateByFileReq.Signers> signers) {
        String path = "/v3/sign-flow/" + signFlowId + "/signers/sign-fields";
        Map<String, Object> request = new HashMap<>();
        request.put("signers", signers);
        return execute().postForList(path, request, SignFlowAppendSignFieldsResp.class);
    }

    /**
     * 完结签署流程
     */
    public ESignResp<String> finish(String signFlowId) {
        String path = "/v3/sign-flow/" + signFlowId + "/finish";
        return execute().post(path, "", String.class);
    }

    /**
     * 获取签署流程文件预览下载地址
     */
    public ESignResp<Map> previewFileDownloadUrl(String signFlowId, String fileId) {
        String path = "/v3/sign-flow/" + signFlowId
                + "/preview-file-download-url?docFileId=" + fileId;
        return execute().get(path, Map.class);
    }

    /**
     * 获取合同链接
     */
    public ESignResp<SignFlowFileDownloadUrlResp> fileDownloadUrl(String signFlowId) {
        String path = "/v3/sign-flow/" + signFlowId + "/file-download-url";
        return execute().get(path, SignFlowFileDownloadUrlResp.class);
    }

    /**
     * 撤销签署流程
     */
    public ESignResp<String> revoke(SignFlowRevokeReq revokeReq) {
        if (revokeReq == null || StrUtil.isBlank(revokeReq.getSignFlowId())) {
            throw new ESignException("签约流程ID不能为空");
        }

        String path = "/v3/sign-flow/" + revokeReq.getSignFlowId() + "/revoke";
        Map<String, String> body = new HashMap<>();
        if (StrUtil.isNotBlank(revokeReq.getOperatorId())) {
            body.put("operatorId", revokeReq.getOperatorId());
        }
        if (StrUtil.isNotBlank(revokeReq.getRevokeReason())) {
            body.put("revokeReason", revokeReq.getRevokeReason());
        }
        return execute().post(path, body, String.class);
    }
}
