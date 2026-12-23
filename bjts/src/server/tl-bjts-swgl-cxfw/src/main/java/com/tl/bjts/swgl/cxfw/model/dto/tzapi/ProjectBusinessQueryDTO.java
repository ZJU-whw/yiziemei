package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.common.ext.annotation.NotNull;
import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @description 年度单证核查-业务查询
 * @author: Mamf
 * @date: 2026/1/9 10:42
 */
public class ProjectBusinessQueryDTO extends BaseListDTO {

    private String swjgdm;
    /**
     * 单证核查项目序号
     */
    @NotNull(msg="项目序号不能为空")
    private Long id;
    /**
     * 报关单号
     */
    private String entryId;
    /**
     * 出口日期起
     */
    private Date ckrqq;
    /**
     * 出口日期止
     */
    private Date ckrqz;

    private String reportTime;

    private Date reportTimeDate;

    private String nsrsbh;

    private Long busid;

    public Long getBusid() {
        return this.busid;

    }

    public void setBusid(Long busid) {
        this.busid = busid;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public Date getReportTimeDate() {
        return this.reportTimeDate;

    }

    public void setReportTimeDate(Date reportTimeDate) {
        this.reportTimeDate = reportTimeDate;
    }

    public String getReportTime() {
        return this.reportTime;

    }

    public void setReportTime(String reportTime) {
        this.reportTime = reportTime;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public Long getId() {
        return this.id;

    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntryId() {
        return this.entryId;

    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Date getCkrqq() {
        return this.ckrqq;

    }

    public void setCkrqq(Date ckrqq) {
        this.ckrqq = ckrqq;
    }

    public Date getCkrqz() {
        return this.ckrqz;

    }

    public void setCkrqz(Date ckrqz) {
        this.ckrqz = ckrqz;
    }



    @Override
    public String toString() {
        return "ProjectBusinessQueryDTO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", id=" + id +
                ", entryId='" + entryId + '\'' +
                ", ckrqq=" + ckrqq +
                ", ckrqz=" + ckrqz +
                '}';
    }
}
