package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 年度单证核查-发放结果(交互对象)
 * @作者: likun
 * @时间: 2022/2/22 18:41
 */
public class InspectIssueListChangeVO {
    private List<InspectIssueChangeVO> tasks;

    public List<InspectIssueChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<InspectIssueChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class InspectIssueChangeVO{
        private Long taskid;
        private Long projectNo; // 年度单证核查项目序号
        private String projectResult; // 项目结论(1合格 2整改后合格 3不合格)
        private String inspectNote; // 核查意见
        private String inspectTime; // 核查完成时间
        private List<InspectIssueBusinessChangeVO> business; //出口业务明细审核信息(数组)

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public Long getProjectNo() {
            return projectNo;
        }

        public void setProjectNo(Long projectNo) {
            this.projectNo = projectNo;
        }

        public String getProjectResult() {
            return projectResult;
        }

        public void setProjectResult(String projectResult) {
            this.projectResult = projectResult;
        }

        public String getInspectNote() {
            return inspectNote;
        }

        public void setInspectNote(String inspectNote) {
            this.inspectNote = inspectNote;
        }

        public String getInspectTime() {
            return inspectTime;
        }

        public void setInspectTime(String inspectTime) {
            this.inspectTime = inspectTime;
        }

        public List<InspectIssueBusinessChangeVO> getBusiness() {
            return business;
        }

        public void setBusiness(List<InspectIssueBusinessChangeVO> business) {
            this.business = business;
        }
    }


}
