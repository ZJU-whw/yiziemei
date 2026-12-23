package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "ZB_TSJHXD_WH")
public class ZbTsjhxdWhModel implements Serializable {
    @Id
    @Column(name = "TSZB_YN")
    private String tszbYn;

    @Id
    @Column(name = "TSZB_PC")
    private String tszbPc;

    @Id
    @Column(name = "ZBJG_DM")
    private String zbjgDm;

    @Column(name = "TSZBJE")
    private BigDecimal tszbje;

    @Column(name = "LRR_DM")
    private String lrrDm;

    @Column(name = "LRSJ")
    private Date lrsj;

    @Column(name = "XGR_DM")
    private String xgrDm;

    @Column(name = "XGSJ")
    private Date xgsj;

    @Column(name = "SXBZ")
    private String sxbz;

    @Column(name = "WHQX")
    private String whqx;

    private static final long serialVersionUID = 1L;

    /**
     * @return TSZB_YN
     */
    public String getTszbYn() {
        return tszbYn;
    }

    /**
     * @param tszbYn
     */
    public void setTszbYn(String tszbYn) {
        this.tszbYn = tszbYn == null ? null : tszbYn.trim();
    }

    /**
     * @return TSZB_PC
     */
    public String getTszbPc() {
        return tszbPc;
    }

    /**
     * @param tszbPc
     */
    public void setTszbPc(String tszbPc) {
        this.tszbPc = tszbPc == null ? null : tszbPc.trim();
    }

    /**
     * @return ZBJG_DM
     */
    public String getZbjgDm() {
        return zbjgDm;
    }

    /**
     * @param zbjgDm
     */
    public void setZbjgDm(String zbjgDm) {
        this.zbjgDm = zbjgDm == null ? null : zbjgDm.trim();
    }

    /**
     * @return TSZBJE
     */
    public BigDecimal getTszbje() {
        return tszbje;
    }

    /**
     * @param tszbje
     */
    public void setTszbje(BigDecimal tszbje) {
        this.tszbje = tszbje;
    }

    /**
     * @return LRR_DM
     */
    public String getLrrDm() {
        return lrrDm;
    }

    /**
     * @param lrrDm
     */
    public void setLrrDm(String lrrDm) {
        this.lrrDm = lrrDm == null ? null : lrrDm.trim();
    }

    /**
     * @return LRSJ
     */
    public Date getLrsj() {
        return lrsj;
    }

    /**
     * @param lrsj
     */
    public void setLrsj(Date lrsj) {
        this.lrsj = lrsj;
    }

    /**
     * @return XGR_DM
     */
    public String getXgrDm() {
        return xgrDm;
    }

    /**
     * @param xgrDm
     */
    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm == null ? null : xgrDm.trim();
    }

    /**
     * @return XGSJ
     */
    public Date getXgsj() {
        return xgsj;
    }

    /**
     * @param xgsj
     */
    public void setXgsj(Date xgsj) {
        this.xgsj = xgsj;
    }

    /**
     * @return SXBZ
     */
    public String getSxbz() {
        return sxbz;
    }

    /**
     * @param sxbz
     */
    public void setSxbz(String sxbz) {
        this.sxbz = sxbz == null ? null : sxbz.trim();
    }

    /**
     * @return WHQX
     */
    public String getWhqx() {
        return whqx;
    }

    /**
     * @param whqx
     */
    public void setWhqx(String whqx) {
        this.whqx = whqx == null ? null : whqx.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", tszbYn=").append(tszbYn);
        sb.append(", tszbPc=").append(tszbPc);
        sb.append(", zbjgDm=").append(zbjgDm);
        sb.append(", tszbje=").append(tszbje);
        sb.append(", lrrDm=").append(lrrDm);
        sb.append(", lrsj=").append(lrsj);
        sb.append(", xgrDm=").append(xgrDm);
        sb.append(", xgsj=").append(xgsj);
        sb.append(", sxbz=").append(sxbz);
        sb.append(", whqx=").append(whqx);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}