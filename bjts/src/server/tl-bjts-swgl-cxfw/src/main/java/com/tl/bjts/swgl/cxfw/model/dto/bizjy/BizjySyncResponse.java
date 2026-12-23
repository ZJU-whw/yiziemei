package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;

/**
 * @description 便捷退税系统AI比对触发响应DTO
 * @author: auto-generated
 * @date: 2026-04-20
 **/
public class BizjySyncResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 本次同步受理后的作业号，可用于问题反馈时定位
     */
    private String jobId;

    /**
     * 当前固定表示已受理
     */
    private String status;

    /**
     * 我方系统受理该请求的时间
     */
    private String acceptedAt;

    /**
     * new表示新受理；replayed表示命中同一次请求的重放结果
     */
    private String idempotencyStatus;

    /**
     * 项目信息
     */
    private ProjectInfo project;

    /**
     * true表示本次自动转为了重新同步
     */
    private Boolean resolvedFullSync;

    /**
     * 已存在的任务数量
     */
    private Integer existingTaskCount;

    /**
     * 触发来源标签
     */
    private String triggerLabel;

    /**
     * 项目信息内部类
     */
    public static class ProjectInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 项目序号
         */
        private String projectSeq;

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

        public String getTaxpayerId() {
            return taxpayerId;
        }

        public void setTaxpayerId(String taxpayerId) {
            this.taxpayerId = taxpayerId;
        }
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(String acceptedAt) {
        this.acceptedAt = acceptedAt;
    }

    public String getIdempotencyStatus() {
        return idempotencyStatus;
    }

    public void setIdempotencyStatus(String idempotencyStatus) {
        this.idempotencyStatus = idempotencyStatus;
    }

    public ProjectInfo getProject() {
        return project;
    }

    public void setProject(ProjectInfo project) {
        this.project = project;
    }

    public Boolean getResolvedFullSync() {
        return resolvedFullSync;
    }

    public void setResolvedFullSync(Boolean resolvedFullSync) {
        this.resolvedFullSync = resolvedFullSync;
    }

    public Integer getExistingTaskCount() {
        return existingTaskCount;
    }

    public void setExistingTaskCount(Integer existingTaskCount) {
        this.existingTaskCount = existingTaskCount;
    }

    public String getTriggerLabel() {
        return triggerLabel;
    }

    public void setTriggerLabel(String triggerLabel) {
        this.triggerLabel = triggerLabel;
    }

    @Override
    public String toString() {
        return "BizjySyncResponse{" +
                "jobId='" + jobId + '\'' +
                ", status='" + status + '\'' +
                ", acceptedAt='" + acceptedAt + '\'' +
                ", idempotencyStatus='" + idempotencyStatus + '\'' +
                ", resolvedFullSync=" + resolvedFullSync +
                ", existingTaskCount=" + existingTaskCount +
                ", triggerLabel='" + triggerLabel + '\'' +
                ", project=" + project +
                '}';
    }
}
