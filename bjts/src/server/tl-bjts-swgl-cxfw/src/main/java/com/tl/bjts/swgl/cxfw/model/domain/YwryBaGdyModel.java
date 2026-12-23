package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_BA_GDY")
public class YwryBaGdyModel implements Serializable {
    @Id
    @Column(name = "GDYID")
    private BigDecimal gdyid;

    @Column(name = "BAID")
    private BigDecimal baid;

    @Column(name = "XM")
    private String xm;

    @Column(name = "ZJLX")
    private String zjlx;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "SJHM")
    private String sjhm;

    @Column(name = "CJSJ")
    private Date cjsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return GDYID
     */
    public BigDecimal getGdyid() {
        return gdyid;
    }

    /**
     * @param gdyid
     */
    public void setGdyid(BigDecimal gdyid) {
        this.gdyid = gdyid;
    }

    /**
     * @return BAID
     */
    public BigDecimal getBaid() {
        return baid;
    }

    /**
     * @param baid
     */
    public void setBaid(BigDecimal baid) {
        this.baid = baid;
    }

    /**
     * @return XM
     */
    public String getXm() {
        return xm;
    }

    /**
     * @param xm
     */
    public void setXm(String xm) {
        this.xm = xm == null ? null : xm.trim();
    }

    /**
     * @return ZJLX
     */
    public String getZjlx() {
        return zjlx;
    }

    /**
     * @param zjlx
     */
    public void setZjlx(String zjlx) {
        this.zjlx = zjlx == null ? null : zjlx.trim();
    }

    /**
     * @return ZJHM
     */
    public String getZjhm() {
        return zjhm;
    }

    /**
     * @param zjhm
     */
    public void setZjhm(String zjhm) {
        this.zjhm = zjhm == null ? null : zjhm.trim();
    }

    /**
     * @return SJHM
     */
    public String getSjhm() {
        return sjhm;
    }

    /**
     * @param sjhm
     */
    public void setSjhm(String sjhm) {
        this.sjhm = sjhm == null ? null : sjhm.trim();
    }

    /**
     * @return CJSJ
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * @param cjsj
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", gdyid=").append(gdyid);
        sb.append(", baid=").append(baid);
        sb.append(", xm=").append(xm);
        sb.append(", zjlx=").append(zjlx);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", sjhm=").append(sjhm);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}