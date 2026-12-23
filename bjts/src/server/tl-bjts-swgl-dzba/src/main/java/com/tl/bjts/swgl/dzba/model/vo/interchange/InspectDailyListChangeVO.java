package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.Date;
import java.util.List;

/**
 * @描述: 日常审单核查（用于交互）
 * @作者: likun
 * @时间: 2022/2/15 11:17
 */
public class InspectDailyListChangeVO {
    private List<InspectDailyChangeVO> tasks;

    public List<InspectDailyChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<InspectDailyChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class InspectDailyChangeVO{
        private Long taskid;
        private String nsrsbh; // 税号
        private String nsrmc; // 企业名称
        private Date deadline; // 资料报送期限
        private String lxr; // 联系人
        private String lxdh; // 联系电话
        BusinessChangeVO business; // 出口业务明细
        List<InspectYjxxChangeVO> yjxx; // 预警信息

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

        public String getNsrmc() {
            return nsrmc;
        }

        public void setNsrmc(String nsrmc) {
            this.nsrmc = nsrmc;
        }

        public Date getDeadline() {
            return deadline;
        }

        public void setDeadline(Date deadline) {
            this.deadline = deadline;
        }

        public String getLxr() {
            return lxr;
        }

        public void setLxr(String lxr) {
            this.lxr = lxr;
        }

        public String getLxdh() {
            return lxdh;
        }

        public void setLxdh(String lxdh) {
            this.lxdh = lxdh;
        }

        public BusinessChangeVO getBusiness() {
            return business;
        }

        public void setBusiness(BusinessChangeVO business) {
            this.business = business;
        }

        public List<InspectYjxxChangeVO> getYjxx() {
            return yjxx;
        }

        public void setYjxx(List<InspectYjxxChangeVO> yjxx) {
            this.yjxx = yjxx;
        }
    }
}
