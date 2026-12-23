package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @description 跨单证比对查询请求DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyCrossCheckRequest {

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
     * 是否返回时间线
     */
    private Boolean includeTimeline = true;

    /**
     * 是否返回文档预览地址
     */
    private Boolean includePreviewUrls = false;

    /**
     * 是否刷新操作
     */
    private Boolean isRefreshOperation;

    private String triggerLabelPath;

    public Boolean getIsRefreshOperation() {
        return this.isRefreshOperation;

    }

    public void setIsRefreshOperation(Boolean refreshOperation) {
        this.isRefreshOperation = refreshOperation;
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

    public Boolean getIncludeTimeline() {
        return includeTimeline;
    }

    public void setIncludeTimeline(Boolean includeTimeline) {
        this.includeTimeline = includeTimeline;
    }

    public Boolean getIncludePreviewUrls() {
        return includePreviewUrls;
    }

    public void setIncludePreviewUrls(Boolean includePreviewUrls) {
        this.includePreviewUrls = includePreviewUrls;
    }

    public void setTriggerLabelPath(String triggerLabelPath) {
        this.triggerLabelPath = triggerLabelPath;
    }

    public String getTriggerLabelPath() {
        return triggerLabelPath;
    }
}
