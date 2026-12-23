package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_FXMK_LS")
public class YwryFxmkLsModel implements Serializable {
    @Id
    @Column(name = "LSID")
    private BigDecimal lsid;

    @Column(name = "FXMKID")
    private BigDecimal fxmkid;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "CZLX")
    private String czlx;

    @Column(name = "CZYY")
    private String czyy;

    @Column(name = "CZR")
    private String czr;

    @Column(name = "CZSJ")
    private Date czsj;

    @Column(name = "CJJGDM")
    private String cjjgdm;

    @Column(name = "XGQNR")
    private String xgqnr;

    @Column(name = "XGHNR")
    private String xghnr;

    private static final long serialVersionUID = 1L;

    /**
     * @return LSID
     */
    public BigDecimal getLsid() {
        return lsid;
    }

    /**
     * @param lsid
     */
    public void setLsid(BigDecimal lsid) {
        this.lsid = lsid;
    }

    /**
     * @return FXMKID
     */
    public BigDecimal getFxmkid() {
        return fxmkid;
    }

    /**
     * @param fxmkid
     */
    public void setFxmkid(BigDecimal fxmkid) {
        this.fxmkid = fxmkid;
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
     * @return CZLX
     */
    public String getCzlx() {
        return czlx;
    }

    /**
     * @param czlx
     */
    public void setCzlx(String czlx) {
        this.czlx = czlx == null ? null : czlx.trim();
    }

    /**
     * @return CZYY
     */
    public String getCzyy() {
        return czyy;
    }

    /**
     * @param czyy
     */
    public void setCzyy(String czyy) {
        this.czyy = czyy == null ? null : czyy.trim();
    }

    /**
     * @return CZR
     */
    public String getCzr() {
        return czr;
    }

    /**
     * @param czr
     */
    public void setCzr(String czr) {
        this.czr = czr == null ? null : czr.trim();
    }

    /**
     * @return CZSJ
     */
    public Date getCzsj() {
        return czsj;
    }

    /**
     * @param czsj
     */
    public void setCzsj(Date czsj) {
        this.czsj = czsj;
    }

    /**
     * @return CJJGDM
     */
    public String getCjjgdm() {
        return cjjgdm;
    }

    /**
     * @param cjjgdm
     */
    public void setCjjgdm(String cjjgdm) {
        this.cjjgdm = cjjgdm == null ? null : cjjgdm.trim();
    }

    /**
     * @return XGQNR
     */
    public String getXgqnr() {
        return xgqnr;
    }

    /**
     * @param xgqnr
     */
    public void setXgqnr(String xgqnr) {
        this.xgqnr = xgqnr == null ? null : xgqnr.trim();
    }

    /**
     * @return XGHNR
     */
    public String getXghnr() {
        return xghnr;
    }

    /**
     * @param xghnr
     */
    public void setXghnr(String xghnr) {
        this.xghnr = xghnr == null ? null : xghnr.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", lsid=").append(lsid);
        sb.append(", fxmkid=").append(fxmkid);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", czlx=").append(czlx);
        sb.append(", czyy=").append(czyy);
        sb.append(", czr=").append(czr);
        sb.append(", czsj=").append(czsj);
        sb.append(", cjjgdm=").append(cjjgdm);
        sb.append(", xgqnr=").append(xgqnr);
        sb.append(", xghnr=").append(xghnr);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}