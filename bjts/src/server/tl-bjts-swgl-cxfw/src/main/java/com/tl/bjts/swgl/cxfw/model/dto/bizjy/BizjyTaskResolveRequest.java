package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import com.tl.common.ext.annotation.NotEmpty;

/**
 * @description 任务状态查询请求DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyTaskResolveRequest {

    /**
     * 出口业务ID
     */
    @NotEmpty(msg = "业务ID不能为空")
    private String businessId;

    /**
     * 纳税人识别号（建议传入，减少歧义）
     */
    @NotEmpty(msg = "纳税人识别号不能为空")
    private String taxpayerId;

    /**
     * 项目序号（建议传入，提升匹配准确性）
     */
    @NotEmpty(msg = "项目序号不能为空")
    private String projectSeq;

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
}
