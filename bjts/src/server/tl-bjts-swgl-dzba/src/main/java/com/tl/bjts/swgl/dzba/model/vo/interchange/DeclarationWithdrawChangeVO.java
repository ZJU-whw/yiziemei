package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.List;

/**
 * @描述: 申报撤回（用于交互）的vo
 * @作者: likun
 * @时间: 2021/7/20 13:56
 */
public class DeclarationWithdrawChangeVO {
    private List<WithdrawChangeVO> tasks;

    public List<WithdrawChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<WithdrawChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class WithdrawChangeVO{
        private Long taskid;
        private String nsrsbh;
        private String sbywzl;
        private String sbnypc;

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

        public String getSbywzl() {
            return sbywzl;
        }

        public void setSbywzl(String sbywzl) {
            this.sbywzl = sbywzl;
        }

        public String getSbnypc() {
            return sbnypc;
        }

        public void setSbnypc(String sbnypc) {
            this.sbnypc = sbnypc;
        }
    }
}
