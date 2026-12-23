package com.tl.bjts.swgl.dzba.model.vo.inspect.edit;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 可用的备案单证目录列表(核查任务)显示对象
 * @作者: likun
 * @时间: 2021/3/14 16:25
 */
public class InspectAvailableListVO {
    @Dict("dzlx")
    private String sbywzl;
    private String sbywzlName;
    private String sbnypc;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date slrq; //受理日期
    private String entryId; //报关单号
    private BigDecimal je;
    private BigDecimal se;
    private String hth;
    private String ywgjz; //业务关键字  生产企业为申报序号，外贸企业为关联号
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date ckrq; //出口日期

    /**
     * 业务类型
     */
    private String ywlxCode;
    private String ywlxName;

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

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Date getSlrq() {
        return slrq;
    }

    public void setSlrq(Date slrq) {
        this.slrq = slrq;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public BigDecimal getJe() {
        return je;
    }

    public void setJe(BigDecimal je) {
        this.je = je;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public String getSbywzlName() {
        return sbywzlName;
    }

    public void setSbywzlName(String sbywzlName) {
        this.sbywzlName = sbywzlName;
    }

    public String getHth() {
        return hth;
    }

    public void setHth(String hth) {
        this.hth = hth;
    }

    public String getYwgjz() {
        return ywgjz;
    }

    public void setYwgjz(String ywgjz) {
        this.ywgjz = ywgjz;
    }

    public Date getCkrq() {
        return ckrq;
    }

    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    public String getYwlxCode() {
        return ywlxCode;
    }

    public void setYwlxCode(String ywlxCode) {
        this.ywlxCode = ywlxCode;
    }

    public String getYwlxName() {
        return ywlxName;
    }

    public void setYwlxName(String ywlxName) {
        this.ywlxName = ywlxName;
    }
}
