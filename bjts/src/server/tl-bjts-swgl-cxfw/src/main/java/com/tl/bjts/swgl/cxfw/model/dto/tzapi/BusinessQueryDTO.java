package com.tl.bjts.swgl.cxfw.model.dto.tzapi;

import com.tl.common.ext.model.BaseListDTO;

import java.util.Date;

/**
 * @description 日常审单核查查询接口参数
 * @author: Mamf
 * @date: 2026/7/20 16:53
 */
public class BusinessQueryDTO  extends BaseListDTO {

    private String swjgdm;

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

    private Long bussid;

    public Long getBussid() {
        return this.bussid;

    }

    public void setBussid(Long bussid) {
        this.bussid = bussid;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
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

    public String getReportTime() {
        return this.reportTime;

    }

    public void setReportTime(String reportTime) {
        this.reportTime = reportTime;
    }

    public Date getReportTimeDate() {
        return this.reportTimeDate;

    }

    public void setReportTimeDate(Date reportTimeDate) {
        this.reportTimeDate = reportTimeDate;
    }

    public String getNsrsbh() {
        return this.nsrsbh;

    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }
}
