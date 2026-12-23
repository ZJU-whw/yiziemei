package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.MaxLength;
import com.tl.common.ext.annotation.NotEmpty;
import com.tl.common.ext.annotation.RegexCheck;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Table(name = "RCGL_SDQY_9810")
public class RcglSdqyModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @NotEmpty(msg = "企业税号不能为空")
    @MaxLength(length = 20,msg = "企业税号长度不能超过20位")
    @RegexCheck(pattern = "^[A-Za-z0-9]+$",msg = "企业税号只能由数字和字母组合")
    @ExcelSetting(colTitleName = "企业税号")
    @Column(name = "NSRSBH")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称")
    @Column(name = "NSRMC")
    private String nsrmc;

    @ExcelSetting(colTitleName = "税务机关代码")
    @Column(name = "SWJGDM")
    private String swjgdm;

    @ExcelSetting(colTitleName = "启用标志")
    @Column(name = "QYBJ")
    private String qybj;

    @ExcelSetting(colTitleName = "创建人")
    @Column(name = "CJR")
    private String cjr;

    @ExcelSetting(colTitleName = "创建日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @Column(name = "CRTIME")
    private Date crtime;

    @ExcelSetting(colTitleName = "更新日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @Column(name = "UPTIME")
    private Date uptime;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    private static final long serialVersionUID = 1L;

    public BigDecimal getDjxh() {
        return this.djxh;

    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
    }

    /**
     * @return QYBJ
     */
    public String getQybj() {
        return qybj;
    }

    /**
     * @param qybj
     */
    public void setQybj(String qybj) {
        this.qybj = qybj == null ? null : qybj.trim();
    }

    /**
     * @return CJR
     */
    public String getCjr() {
        return cjr;
    }

    /**
     * @param cjr
     */
    public void setCjr(String cjr) {
        this.cjr = cjr == null ? null : cjr.trim();
    }

    /**
     * @return CRTIME
     */
    public Date getCrtime() {
        return crtime;
    }

    /**
     * @param crtime
     */
    public void setCrtime(Date crtime) {
        this.crtime = crtime;
    }

    /**
     * @return UPTIME
     */
    public Date getUptime() {
        return uptime;
    }

    /**
     * @param uptime
     */
    public void setUptime(Date uptime) {
        this.uptime = uptime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", qybj=").append(qybj);
        sb.append(", cjr=").append(cjr);
        sb.append(", crtime=").append(crtime);
        sb.append(", uptime=").append(uptime);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}