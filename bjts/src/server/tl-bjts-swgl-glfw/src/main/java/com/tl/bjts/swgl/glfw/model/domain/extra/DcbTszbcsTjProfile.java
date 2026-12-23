package com.tl.bjts.swgl.glfw.model.domain.extra;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "DCB_TSZBCS_TJ")
public class DcbTszbcsTjProfile implements Serializable {
    @Id
    @Column(name = "NSRDZDAH")
    private BigDecimal nsrdzdah;

    @Id
    @Column(name = "TJND")
    private String tjnd;

    @Id
    @Column(name = "TJYF")
    private String tjyf;

    @Column(name = "TSJSFS_DM")
    private String tsjsfsDm;

    @Column(name = "KSB_CKE")
    private BigDecimal ksbCke;

    @Column(name = "SYSB_CKE")
    private BigDecimal sysbCke;

    @Column(name = "SYSB_MDE")
    private BigDecimal sysbMde;

    @Column(name = "SYSB_TSE")
    private BigDecimal sysbTse;

    @Column(name = "WSB_JXFPSE")
    private BigDecimal wsbJxfpse;

    @Column(name = "SYKP_XXSE")
    private BigDecimal sykpXxse;

    @Column(name = "SYKP_JXSE")
    private BigDecimal sykpJxse;

    @Column(name = "SQLDSE")
    private BigDecimal sqldse;

    @Column(name = "MDTYTSE")
    private BigDecimal mdtytse;

    @Column(name = "QMLDSE")
    private BigDecimal qmldse;

    @Column(name = "TJBZ")
    private String tjbz;

    @Column(name = "TJSTIME")
    private Date tjstime;

    @Column(name = "TJETIME")
    private Date tjetime;

    @Column(name = "SYKP_RZDK")
    private BigDecimal sykpRzdk;

    @Column(name = "BZ")
    private String bz;

    private static final long serialVersionUID = 1L;

    /**
     * @return NSRDZDAH
     */
    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    /**
     * @param nsrdzdah
     */
    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    /**
     * @return TJND
     */
    public String getTjnd() {
        return tjnd;
    }

    /**
     * @param tjnd
     */
    public void setTjnd(String tjnd) {
        this.tjnd = tjnd == null ? null : tjnd.trim();
    }

    /**
     * @return TJYF
     */
    public String getTjyf() {
        return tjyf;
    }

    /**
     * @param tjyf
     */
    public void setTjyf(String tjyf) {
        this.tjyf = tjyf == null ? null : tjyf.trim();
    }

    /**
     * @return TSJSFS_DM
     */
    public String getTsjsfsDm() {
        return tsjsfsDm;
    }

    /**
     * @param tsjsfsDm
     */
    public void setTsjsfsDm(String tsjsfsDm) {
        this.tsjsfsDm = tsjsfsDm == null ? null : tsjsfsDm.trim();
    }

    /**
     * @return KSB_CKE
     */
    public BigDecimal getKsbCke() {
        return ksbCke;
    }

    /**
     * @param ksbCke
     */
    public void setKsbCke(BigDecimal ksbCke) {
        this.ksbCke = ksbCke;
    }

    /**
     * @return SYSB_CKE
     */
    public BigDecimal getSysbCke() {
        return sysbCke;
    }

    /**
     * @param sysbCke
     */
    public void setSysbCke(BigDecimal sysbCke) {
        this.sysbCke = sysbCke;
    }

    /**
     * @return SYSB_MDE
     */
    public BigDecimal getSysbMde() {
        return sysbMde;
    }

    /**
     * @param sysbMde
     */
    public void setSysbMde(BigDecimal sysbMde) {
        this.sysbMde = sysbMde;
    }

    /**
     * @return SYSB_TSE
     */
    public BigDecimal getSysbTse() {
        return sysbTse;
    }

    /**
     * @param sysbTse
     */
    public void setSysbTse(BigDecimal sysbTse) {
        this.sysbTse = sysbTse;
    }

    /**
     * @return WSB_JXFPSE
     */
    public BigDecimal getWsbJxfpse() {
        return wsbJxfpse;
    }

    /**
     * @param wsbJxfpse
     */
    public void setWsbJxfpse(BigDecimal wsbJxfpse) {
        this.wsbJxfpse = wsbJxfpse;
    }

    /**
     * @return SYKP_XXSE
     */
    public BigDecimal getSykpXxse() {
        return sykpXxse;
    }

    /**
     * @param sykpXxse
     */
    public void setSykpXxse(BigDecimal sykpXxse) {
        this.sykpXxse = sykpXxse;
    }

    /**
     * @return SYKP_JXSE
     */
    public BigDecimal getSykpJxse() {
        return sykpJxse;
    }

    /**
     * @param sykpJxse
     */
    public void setSykpJxse(BigDecimal sykpJxse) {
        this.sykpJxse = sykpJxse;
    }

    /**
     * @return SQLDSE
     */
    public BigDecimal getSqldse() {
        return sqldse;
    }

    /**
     * @param sqldse
     */
    public void setSqldse(BigDecimal sqldse) {
        this.sqldse = sqldse;
    }

    /**
     * @return MDTYTSE
     */
    public BigDecimal getMdtytse() {
        return mdtytse;
    }

    /**
     * @param mdtytse
     */
    public void setMdtytse(BigDecimal mdtytse) {
        this.mdtytse = mdtytse;
    }

    /**
     * @return QMLDSE
     */
    public BigDecimal getQmldse() {
        return qmldse;
    }

    /**
     * @param qmldse
     */
    public void setQmldse(BigDecimal qmldse) {
        this.qmldse = qmldse;
    }

    /**
     * @return TJBZ
     */
    public String getTjbz() {
        return tjbz;
    }

    /**
     * @param tjbz
     */
    public void setTjbz(String tjbz) {
        this.tjbz = tjbz == null ? null : tjbz.trim();
    }

    /**
     * @return TJSTIME
     */
    public Date getTjstime() {
        return tjstime;
    }

    /**
     * @param tjstime
     */
    public void setTjstime(Date tjstime) {
        this.tjstime = tjstime;
    }

    /**
     * @return TJETIME
     */
    public Date getTjetime() {
        return tjetime;
    }

    /**
     * @param tjetime
     */
    public void setTjetime(Date tjetime) {
        this.tjetime = tjetime;
    }

    /**
     * @return SYKP_RZDK
     */
    public BigDecimal getSykpRzdk() {
        return sykpRzdk;
    }

    /**
     * @param sykpRzdk
     */
    public void setSykpRzdk(BigDecimal sykpRzdk) {
        this.sykpRzdk = sykpRzdk;
    }

    /**
     * @return BZ
     */
    public String getBz() {
        return bz;
    }

    /**
     * @param bz
     */
    public void setBz(String bz) {
        this.bz = bz == null ? null : bz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", nsrdzdah=").append(nsrdzdah);
        sb.append(", tjnd=").append(tjnd);
        sb.append(", tjyf=").append(tjyf);
        sb.append(", tsjsfsDm=").append(tsjsfsDm);
        sb.append(", ksbCke=").append(ksbCke);
        sb.append(", sysbCke=").append(sysbCke);
        sb.append(", sysbMde=").append(sysbMde);
        sb.append(", sysbTse=").append(sysbTse);
        sb.append(", wsbJxfpse=").append(wsbJxfpse);
        sb.append(", sykpXxse=").append(sykpXxse);
        sb.append(", sykpJxse=").append(sykpJxse);
        sb.append(", sqldse=").append(sqldse);
        sb.append(", mdtytse=").append(mdtytse);
        sb.append(", qmldse=").append(qmldse);
        sb.append(", tjbz=").append(tjbz);
        sb.append(", tjstime=").append(tjstime);
        sb.append(", tjetime=").append(tjetime);
        sb.append(", sykpRzdk=").append(sykpRzdk);
        sb.append(", bz=").append(bz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}