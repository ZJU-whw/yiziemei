package com.tl.bjts.swgl.dzba.model.vo.interchange;

import java.util.Date;
import java.util.List;

/**
 * @描述: 年度单证核查（用于交互）
 * @作者: likun
 * @时间: 2022/2/19 16:21
 */
public class InspectYearListChangeVO {
    private List<InspectYearChangeVO> tasks;

    public List<InspectYearChangeVO> getTasks() {
        return tasks;
    }

    public void setTasks(List<InspectYearChangeVO> tasks) {
        this.tasks = tasks;
    }

    public class InspectYearChangeVO{
        private Long taskid;
        private Long projectNo; // 单证核查项目序号
        private String nsrsbh; // 税号
        private String nsrmc; // 企业名称
        private String year; // 立项年度
        private Date approveTime; // 立项日期
        private Date deadline; // 资料报送期限
        private Integer ywbs; // 业务笔数
        private String taxNotice; // 税务事项通知书(base64编码)
        private String lxr; // 联系人
        private String lxdh; // 联系电话
        List<BusinessChangeVO> business; // 出口业务明细（数组）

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

        public String getYear() {
            return year;
        }

        public void setYear(String year) {
            this.year = year;
        }

        public Date getApproveTime() {
            return approveTime;
        }

        public void setApproveTime(Date approveTime) {
            this.approveTime = approveTime;
        }

        public Date getDeadline() {
            return deadline;
        }

        public void setDeadline(Date deadline) {
            this.deadline = deadline;
        }

        public Integer getYwbs() {
            return ywbs;
        }

        public void setYwbs(Integer ywbs) {
            this.ywbs = ywbs;
        }

        public String getTaxNotice() {
            return taxNotice;
        }

        public void setTaxNotice(String taxNotice) {
            this.taxNotice = taxNotice;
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

        public List<BusinessChangeVO> getBusiness() {
            return business;
        }

        public void setBusiness(List<BusinessChangeVO> business) {
            this.business = business;
        }
    }
}
