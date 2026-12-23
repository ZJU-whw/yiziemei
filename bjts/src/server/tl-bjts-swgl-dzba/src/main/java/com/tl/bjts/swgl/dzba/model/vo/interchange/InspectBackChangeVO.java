package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 核查任务退回（用于交互） vo
 * @作者: likun
 * @时间: 2021/7/20 13:41
 */
public class InspectBackChangeVO {
    private List<BackChangeVO> tasks;

    public List<BackChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<BackChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class BackChangeVO{
        private Long taskid;
        private String nsrsbh;
        private Long inspectNo;
        private String withdrawReason;

        public Long getTaskid() {
            return taskid;
        }

        public void setTaskid(Long taskid) {
            this.taskid = taskid;
        }

        public String getNsrsbh() {
            return nsrsbh;
        }

        public void setNsrsbh(String nsrsbh) {
            this.nsrsbh = nsrsbh;
        }

        public Long getInspectNo() {
            return inspectNo;
        }

        public void setInspectNo(Long inspectNo) {
            this.inspectNo = inspectNo;
        }

        public String getWithdrawReason() {
            return withdrawReason;
        }

        public void setWithdrawReason(String withdrawReason) {
            this.withdrawReason = withdrawReason;
        }
    }
}
