package com.tl.bjts.fetch.data.model.vo.fwzx;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 智能退税-审批通知单返回对象
 * @作者: likun
 * @时间: 2022/6/22 13:32
 */
public class ZntsSptzdVO {
    private String lcslid; // 流程受理id
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date slDate; // 受理日期
    private BigDecimal shZzsAmt; // 申报退增值税额
    private BigDecimal shXfsAmt; // 申报退消费税额
    private BigDecimal shMdtse; // 申报免抵税额
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date hzDate; // 核准日期
    private BigDecimal hzZzsAmt; // 核准退增值税额
    private BigDecimal hzXfsAmt; // 核准退消费税额
    private BigDecimal hzMdtse; // 核准免抵税额
    private BigDecimal zbblZzsAmt; // 暂不办理增值税额
    private BigDecimal zbblXfsAmt; // 暂不办理消费税额
    private BigDecimal byblZzsAmt; // 不予办理增值税额
    private BigDecimal byblXfsAmt; // 不予办理消费税额
    private BigDecimal bytsZzsAmt; // 不予退税增值税额
    private BigDecimal bytsXfsAmt; // 不予退税消费税额

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public Date getSlDate() {
        return slDate;
    }

    public void setSlDate(Date slDate) {
        this.slDate = slDate;
    }

    public BigDecimal getShZzsAmt() {
        return shZzsAmt;
    }

    public void setShZzsAmt(BigDecimal shZzsAmt) {
        this.shZzsAmt = shZzsAmt;
    }

    public BigDecimal getShXfsAmt() {
        return shXfsAmt;
    }

    public void setShXfsAmt(BigDecimal shXfsAmt) {
        this.shXfsAmt = shXfsAmt;
    }

    public BigDecimal getShMdtse() {
        return shMdtse;
    }

    public void setShMdtse(BigDecimal shMdtse) {
        this.shMdtse = shMdtse;
    }

    public Date getHzDate() {
        return hzDate;
    }

    public void setHzDate(Date hzDate) {
        this.hzDate = hzDate;
    }

    public BigDecimal getHzZzsAmt() {
        return hzZzsAmt;
    }

    public void setHzZzsAmt(BigDecimal hzZzsAmt) {
        this.hzZzsAmt = hzZzsAmt;
    }

    public BigDecimal getHzXfsAmt() {
        return hzXfsAmt;
    }

    public void setHzXfsAmt(BigDecimal hzXfsAmt) {
        this.hzXfsAmt = hzXfsAmt;
    }

    public BigDecimal getHzMdtse() {
        return hzMdtse;
    }

    public void setHzMdtse(BigDecimal hzMdtse) {
        this.hzMdtse = hzMdtse;
    }

    public BigDecimal getZbblZzsAmt() {
        return zbblZzsAmt;
    }

    public void setZbblZzsAmt(BigDecimal zbblZzsAmt) {
        this.zbblZzsAmt = zbblZzsAmt;
    }

    public BigDecimal getZbblXfsAmt() {
        return zbblXfsAmt;
    }

    public void setZbblXfsAmt(BigDecimal zbblXfsAmt) {
        this.zbblXfsAmt = zbblXfsAmt;
    }

    public BigDecimal getByblZzsAmt() {
        return byblZzsAmt;
    }

    public void setByblZzsAmt(BigDecimal byblZzsAmt) {
        this.byblZzsAmt = byblZzsAmt;
    }

    public BigDecimal getByblXfsAmt() {
        return byblXfsAmt;
    }

    public void setByblXfsAmt(BigDecimal byblXfsAmt) {
        this.byblXfsAmt = byblXfsAmt;
    }

    public BigDecimal getBytsZzsAmt() {
        return bytsZzsAmt;
    }

    public void setBytsZzsAmt(BigDecimal bytsZzsAmt) {
        this.bytsZzsAmt = bytsZzsAmt;
    }

    public BigDecimal getBytsXfsAmt() {
        return bytsXfsAmt;
    }

    public void setBytsXfsAmt(BigDecimal bytsXfsAmt) {
        this.bytsXfsAmt = bytsXfsAmt;
    }
}
