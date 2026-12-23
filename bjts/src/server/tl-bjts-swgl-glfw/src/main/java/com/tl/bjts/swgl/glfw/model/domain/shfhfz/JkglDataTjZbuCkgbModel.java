package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_DATA_TJ_ZBU_CKGB")
public class JkglDataTjZbuCkgbModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Column(name = "GB_DM")
    private String gbDm;

    @Column(name = "CKEUSD")
    private BigDecimal ckeusd;

    @Column(name = "CKERMB")
    private BigDecimal ckermb;

    @Column(name = "KASL")
    private BigDecimal kasl;

    @Column(name = "SBDWSL")
    private BigDecimal sbdwsl;

    @Column(name = "YSFSSL")
    private BigDecimal ysfssl;

    @Column(name = "MGBZ")
    private String mgbz;

    private static final long serialVersionUID = 1L;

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
     * @return BGQID
     */
    public BigDecimal getBgqid() {
        return bgqid;
    }

    /**
     * @param bgqid
     */
    public void setBgqid(BigDecimal bgqid) {
        this.bgqid = bgqid;
    }

    /**
     * @return GB_DM
     */
    public String getGbDm() {
        return gbDm;
    }

    /**
     * @param gbDm
     */
    public void setGbDm(String gbDm) {
        this.gbDm = gbDm == null ? null : gbDm.trim();
    }

    /**
     * @return CKEUSD
     */
    public BigDecimal getCkeusd() {
        return ckeusd;
    }

    /**
     * @param ckeusd
     */
    public void setCkeusd(BigDecimal ckeusd) {
        this.ckeusd = ckeusd;
    }

    /**
     * @return CKERMB
     */
    public BigDecimal getCkermb() {
        return ckermb;
    }

    /**
     * @param ckermb
     */
    public void setCkermb(BigDecimal ckermb) {
        this.ckermb = ckermb;
    }

    /**
     * @return KASL
     */
    public BigDecimal getKasl() {
        return kasl;
    }

    /**
     * @param kasl
     */
    public void setKasl(BigDecimal kasl) {
        this.kasl = kasl;
    }

    /**
     * @return SBDWSL
     */
    public BigDecimal getSbdwsl() {
        return sbdwsl;
    }

    /**
     * @param sbdwsl
     */
    public void setSbdwsl(BigDecimal sbdwsl) {
        this.sbdwsl = sbdwsl;
    }

    /**
     * @return YSFSSL
     */
    public BigDecimal getYsfssl() {
        return ysfssl;
    }

    /**
     * @param ysfssl
     */
    public void setYsfssl(BigDecimal ysfssl) {
        this.ysfssl = ysfssl;
    }

    /**
     * @return MGBZ
     */
    public String getMgbz() {
        return mgbz;
    }

    /**
     * @param mgbz
     */
    public void setMgbz(String mgbz) {
        this.mgbz = mgbz == null ? null : mgbz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", bgqid=").append(bgqid);
        sb.append(", gbDm=").append(gbDm);
        sb.append(", ckeusd=").append(ckeusd);
        sb.append(", ckermb=").append(ckermb);
        sb.append(", kasl=").append(kasl);
        sb.append(", sbdwsl=").append(sbdwsl);
        sb.append(", ysfssl=").append(ysfssl);
        sb.append(", mgbz=").append(mgbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}