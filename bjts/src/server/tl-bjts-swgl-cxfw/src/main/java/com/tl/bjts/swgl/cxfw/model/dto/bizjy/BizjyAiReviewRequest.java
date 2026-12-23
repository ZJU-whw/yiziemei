package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @description 智审详情查询请求DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyAiReviewRequest {

    /**
     * 出口业务ID
     */
    @NotEmpty(msg = "业务ID不能为空")
    private String businessId;

    /**
     * 纳税人识别号（建议传入，减少歧义）
     */
    private String taxpayerId;

    /**
     * 项目序号（建议传入，提升匹配准确性）
     */
    private String projectSeq;

    /**
     * 是否返回文档摘要
     */
    private Boolean includeDocuments = false;

    /**
     * 是否返回预览地址
     */
    private Boolean includePreviewUrls = false;

    /**
     * 是否返回规则原始快照
     */
    private Boolean includeRawRules = false;

    private String triggerLabelPath;

    /**
     * 是否刷新操作
     */
    private Boolean isRefreshOperation;

    public String getTriggerLabelPath() {
        return this.triggerLabelPath;

    }

    public Boolean getIsRefreshOperation() {
        return this.isRefreshOperation;

    }

    public void setIsRefreshOperation(Boolean refreshOperation) {
        this.isRefreshOperation = refreshOperation;
    }

    public void setTriggerLabelPath(String triggerLabelPath) {
        this.triggerLabelPath = triggerLabelPath;
    }

    public String getBusinessId() {
        return businessId;
    }

    public void setBusinessId(String businessId) {
        this.businessId = businessId;
    }

    public String getTaxpayerId() {
        return taxpayerId;
    }

    public void setTaxpayerId(String taxpayerId) {
        this.taxpayerId = taxpayerId;
    }

    public String getProjectSeq() {
        return projectSeq;
    }

    public void setProjectSeq(String projectSeq) {
        this.projectSeq = projectSeq;
    }

    public Boolean getIncludeDocuments() {
        return includeDocuments;
    }

    public void setIncludeDocuments(Boolean includeDocuments) {
        this.includeDocuments = includeDocuments;
    }

    public Boolean getIncludePreviewUrls() {
        return includePreviewUrls;
    }

    public void setIncludePreviewUrls(Boolean includePreviewUrls) {
        this.includePreviewUrls = includePreviewUrls;
    }

    public Boolean getIncludeRawRules() {
        return includeRawRules;
    }

    public void setIncludeRawRules(Boolean includeRawRules) {
        this.includeRawRules = includeRawRules;
    }
}
