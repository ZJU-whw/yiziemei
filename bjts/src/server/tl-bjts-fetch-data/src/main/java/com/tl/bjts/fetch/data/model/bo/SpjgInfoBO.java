package com.tl.bjts.fetch.data.model.bo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 审批结果业务对象
 * @作者: likun
 * @时间: 2024/1/12 15:15
 */
public class SpjgInfoBO {
    /**
     *  uuid
     */
    private String uuid;
    /**
     *  流程实例id
     */
    private String lcslid;
    /**
     *  登记序号
     */
    private String djxh;
    /**
     *  所属期
     */
    private String ssq;
    /**
     *  申报批次
     */
    private String sbpc;
    /**
     *  复审日期
     */
    private Date fsrq;
    /**
     *  复审退税额
     */
    private BigDecimal fstse;
    /**
     *  复审免抵税额
     */
    private BigDecimal fsmdse;
    /**
     *  核准日期
     */
    private Date hzrq;
    /**
     *  核准退税额
     */
    private BigDecimal hztse;
    /**
     *  核准免抵税额
     */
    private BigDecimal hzmdse;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public Date getFsrq() {
        return fsrq;
    }

    public void setFsrq(Date fsrq) {
        this.fsrq = fsrq;
    }

    public BigDecimal getFstse() {
        return fstse;
    }

    public void setFstse(BigDecimal fstse) {
        this.fstse = fstse;
    }

    public BigDecimal getFsmdse() {
        return fsmdse;
    }

    public void setFsmdse(BigDecimal fsmdse) {
        this.fsmdse = fsmdse;
    }

    public Date getHzrq() {
        return hzrq;
    }

    public void setHzrq(Date hzrq) {
        this.hzrq = hzrq;
    }

    public BigDecimal getHztse() {
        return hztse;
    }

    public void setHztse(BigDecimal hztse) {
        this.hztse = hztse;
    }

    public BigDecimal getHzmdse() {
        return hzmdse;
    }

    public void setHzmdse(BigDecimal hzmdse) {
        this.hzmdse = hzmdse;
    }

    @Override
    public String toString() {
        return "SpjgInfoBO{" +
                "uuid='" + uuid + '\'' +
                ", lcslid='" + lcslid + '\'' +
                ", djxh='" + djxh + '\'' +
                ", ssq='" + ssq + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", fsrq=" + fsrq +
                ", fstse=" + fstse +
                ", fsmdse=" + fsmdse +
                ", hzrq=" + hzrq +
                ", hztse=" + hztse +
                ", hzmdse=" + hzmdse +
                '}';
    }
}
