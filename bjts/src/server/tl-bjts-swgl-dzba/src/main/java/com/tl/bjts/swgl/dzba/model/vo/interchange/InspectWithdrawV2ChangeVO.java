package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 年度单证核查作废（用于交互） vo
 * @作者: likun
 * @时间: 2022/2/19 16:48
 */
public class InspectWithdrawV2ChangeVO {
    private List<WithdrawV2ChangeVO> tasks;

    public List<WithdrawV2ChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<WithdrawV2ChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class WithdrawV2ChangeVO{
        private Long taskid;
        private Long projectNo; // 年度单证核查项目序号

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
    }
}
