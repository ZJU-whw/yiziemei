package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 核查任务撤回（用于交互） vo
 * @作者: likun
 * @时间: 2021/7/30 16:36
 */
public class InspectWithdrawChangeVO {
    private List<WithdrawChangeVO> tasks;

    public List<WithdrawChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<WithdrawChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class WithdrawChangeVO{
        private Long taskid;
        private Long inspectNo;

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public Long getInspectNo() {
            return inspectNo;
        }

        public void setInspectNo(Long inspectNo) {
            this.inspectNo = inspectNo;
        }
    }
}
