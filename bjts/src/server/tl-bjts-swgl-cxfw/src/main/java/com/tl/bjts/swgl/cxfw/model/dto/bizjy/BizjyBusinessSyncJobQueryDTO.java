package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

/**
 * @description 业务级同步状态查询请求参数DTO
 * @author: mmf
 * @date: 2026-04-23
 **/
public class BizjyBusinessSyncJobQueryDTO {

    /**
     * 项目序号
     */
    private String projectSeq;

    /**
     * 业务ID
     */
    private String businessId;

    /**
     * 作业号
     */
    private String jobId;

    /**
     * 纳税人识别号
     */
    private String taxpayerId;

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

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getTaxpayerId() {
        return taxpayerId;
    }

    public void setTaxpayerId(String taxpayerId) {
        this.taxpayerId = taxpayerId;
    }
}
