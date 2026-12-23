package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;

/**
 * @description 任务状态查询响应DTO
 * @author: mmf
 * @date: 2026-04-21
 **/
public class BizjyTaskResolveResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 任务ID（仅用于联调或问题反馈时辅助定位，不建议当长期业务主键保存）
     */
    private String taskId;

    /**
     * 任务状态
     */
    private String taskStatus;

    /**
     * 纳税人识别号
     */
    private String taxpayerId;

    /**
     * 出口业务ID
     */
    private String businessId;

    /**
     * 项目序号
     */
    private String projectSeq;

    /**
     * 匹配策略
     */
    private String matchStrategy;

    /**
     * 解析时间
     */
    private String resolvedAt;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }

    public String getTaxpayerId() {
        return taxpayerId;
    }

    public void setTaxpayerId(String taxpayerId) {
        this.taxpayerId = taxpayerId;
    }

    public String getBusinessId() {
        return businessId;
    }

    public void setBusinessId(String businessId) {
        this.businessId = businessId;
    }

    public String getProjectSeq() {
        return projectSeq;
    }

    public void setProjectSeq(String projectSeq) {
        this.projectSeq = projectSeq;
    }

    public String getMatchStrategy() {
        return matchStrategy;
    }

    public void setMatchStrategy(String matchStrategy) {
        this.matchStrategy = matchStrategy;
    }

    public String getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(String resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    @Override
    public String toString() {
        return "BizjyTaskResolveResponse{" +
                "taskId='" + taskId + '\'' +
                ", taskStatus='" + taskStatus + '\'' +
                ", taxpayerId='" + taxpayerId + '\'' +
                ", businessId='" + businessId + '\'' +
                ", projectSeq='" + projectSeq + '\'' +
                ", matchStrategy='" + matchStrategy + '\'' +
                ", resolvedAt='" + resolvedAt + '\'' +
                '}';
    }
}
