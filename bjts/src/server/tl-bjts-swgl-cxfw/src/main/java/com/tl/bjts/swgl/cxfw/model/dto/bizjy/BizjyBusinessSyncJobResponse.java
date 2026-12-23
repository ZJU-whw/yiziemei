package com.tl.bjts.swgl.cxfw.model.dto.bizjy;

import java.io.Serializable;

/**
 * @description 业务级同步状态查询响应DTO
 * @author: mmf
 * @date: 2026-04-23
 **/
public class BizjyBusinessSyncJobResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目信息
     */
    private ProjectInfo project;

    /**
     * 业务信息
     */
    private BusinessInfo business;

    /**
     * 作业信息
     */
    private JobInfo job;

    /**
     * true表示该业务已经刷新到本次同步窗口内
     */
    private Boolean refreshed;

    /**
     * 业务刷新状态：refreshing、ready、partial、failed
     */
    private String refreshState;

    /**
     * 项目信息内部类
     */
    public static class ProjectInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        private String projectSeq;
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

    /**
     * 业务信息内部类
     */
    public static class BusinessInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        private String businessId;

        public String getBusinessId() {
            return businessId;
        }

        public void setBusinessId(String businessId) {
            this.businessId = businessId;
        }
    }

    /**
     * 作业信息内部类
     */
    public static class JobInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 作业号
         */
        private String jobId;

        /**
         * 作业状态：pending、running、completed、partial、failed
         */
        private String status;

        /**
         * 该作业被系统受理的时间
         */
        private String acceptedAt;

        /**
         * 作业完成时间
         */
        private String completedAt;

        /**
         * 作业失败原因或补充说明
         */
        private String error;

        /**
         * 本次作业统计到的业务总数
         */
        private Integer tasksTotal;

        /**
         * 本次作业已处理的业务数
         */
        private Integer tasksProcessed;

        /**
         * 本次作业成功处理的业务数
         */
        private Integer tasksSucceeded;

        /**
         * 本次作业处理失败的业务数
         */
        private Integer tasksFailed;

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

        public String getCompletedAt() {
            return completedAt;
        }

        public void setCompletedAt(String completedAt) {
            this.completedAt = completedAt;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }

        public Integer getTasksTotal() {
            return tasksTotal;
        }

        public void setTasksTotal(Integer tasksTotal) {
            this.tasksTotal = tasksTotal;
        }

        public Integer getTasksProcessed() {
            return tasksProcessed;
        }

        public void setTasksProcessed(Integer tasksProcessed) {
            this.tasksProcessed = tasksProcessed;
        }

        public Integer getTasksSucceeded() {
            return tasksSucceeded;
        }

        public void setTasksSucceeded(Integer tasksSucceeded) {
            this.tasksSucceeded = tasksSucceeded;
        }

        public Integer getTasksFailed() {
            return tasksFailed;
        }

        public void setTasksFailed(Integer tasksFailed) {
            this.tasksFailed = tasksFailed;
        }
    }

    public ProjectInfo getProject() {
        return project;
    }

    public void setProject(ProjectInfo project) {
        this.project = project;
    }

    public BusinessInfo getBusiness() {
        return business;
    }

    public void setBusiness(BusinessInfo business) {
        this.business = business;
    }

    public JobInfo getJob() {
        return job;
    }

    public void setJob(JobInfo job) {
        this.job = job;
    }

    public Boolean getRefreshed() {
        return refreshed;
    }

    public void setRefreshed(Boolean refreshed) {
        this.refreshed = refreshed;
    }

    public String getRefreshState() {
        return refreshState;
    }

    public void setRefreshState(String refreshState) {
        this.refreshState = refreshState;
    }

    @Override
    public String toString() {
        return "BizjyBusinessSyncJobResponse{" +
                "project=" + project +
                ", business=" + business +
                ", job=" + job +
                ", refreshed=" + refreshed +
                ", refreshState='" + refreshState + '\'' +
                '}';
    }
}
