package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @description 业务级同步请求参数DTO
 * @author: mmf
 * @date: 2026-04-23
 **/
public class BizjyBusinessSyncDTO {

    /**
     * 项目序号
     */
    @NotEmpty(msg = "项目序号不能为空")
    private String projectSeq;

    /**
     * 业务ID
     */
    @NotEmpty(msg = "业务ID不能为空")
    private String businessId;

    /**
     * 纳税人识别号
     */
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String taxpayerId;

    /**
     * 用于触发业务级同步的标签路径，防止不同接口调用时进行SIGH值相同
     */
    private String triggerLabelPath;

    public String getTriggerLabelPath() {
        return this.triggerLabelPath;

    }

    public void setTriggerLabelPath(String triggerLabelPath) {
        this.triggerLabelPath = triggerLabelPath;
    }

    public String getProjectSeq() {
        return projectSeq;
    }

    public void setProjectSeq(String projectSeq) {
        this.projectSeq = projectSeq;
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

}
