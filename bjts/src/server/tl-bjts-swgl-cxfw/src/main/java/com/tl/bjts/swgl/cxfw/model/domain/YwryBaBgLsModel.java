package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_BA_BGLS")
public class YwryBaBgLsModel implements Serializable {
    @Id
    @Column(name = "BGLSID")
    private BigDecimal bglsid;

    @Column(name = "BAID")
    private BigDecimal baid;

    @Column(name = "DJXH")
    private String djxh;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "YWYXM")
    private String ywyxm;

    @Column(name = "BGLX")
    private String bglx;

    @Column(name = "BGLY")
    private String bgly;

    @Column(name = "SQZT")
    private String sqzt;

    @Column(name = "HTYY")
    private String htyy;

    @Column(name = "BHYY")
    private String bhyy;

    @Column(name = "BIZID")
    private String bizid;

    @Column(name = "SJSJ")
    private Date sjsj;

    @Column(name = "SJR")
    private String sjr;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "CL_SJ")
    private Date clSj;

    @Column(name = "CLR")
    private String clr;

    @Column(name = "GBLSID")
    private BigDecimal gblsid;

    @Column(name = "GJJY_JSON")
    private String gjjyJson;

    private static final long serialVersionUID = 1L;

    /**
     * @return BGLSID
     */
    public BigDecimal getBglsid() {
        return bglsid;
    }

    /**
     * @param bglsid
     */
    public void setBglsid(BigDecimal bglsid) {
        this.bglsid = bglsid;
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
     * @return DJXH
     */
    public String getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(String djxh) {
        this.djxh = djxh == null ? null : djxh.trim();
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
     * @return YWYXM
     */
    public String getYwyxm() {
        return ywyxm;
    }

    /**
     * @param ywyxm
     */
    public void setYwyxm(String ywyxm) {
        this.ywyxm = ywyxm == null ? null : ywyxm.trim();
    }

    /**
     * @return BGLX
     */
    public String getBglx() {
        return bglx;
    }

    /**
     * @param bglx
     */
    public void setBglx(String bglx) {
        this.bglx = bglx == null ? null : bglx.trim();
    }

    /**
     * @return BGLY
     */
    public String getBgly() {
        return bgly;
    }

    /**
     * @param bgly
     */
    public void setBgly(String bgly) {
        this.bgly = bgly == null ? null : bgly.trim();
    }

    /**
     * @return SQZT
     */
    public String getSqzt() {
        return sqzt;
    }

    /**
     * @param sqzt
     */
    public void setSqzt(String sqzt) {
        this.sqzt = sqzt == null ? null : sqzt.trim();
    }

    /**
     * @return HTYY
     */
    public String getHtyy() {
        return htyy;
    }

    /**
     * @param htyy
     */
    public void setHtyy(String htyy) {
        this.htyy = htyy == null ? null : htyy.trim();
    }

    /**
     * @return BHYY
     */
    public String getBhyy() {
        return bhyy;
    }

    /**
     * @param bhyy
     */
    public void setBhyy(String bhyy) {
        this.bhyy = bhyy == null ? null : bhyy.trim();
    }

    /**
     * @return BIZID
     */
    public String getBizid() {
        return bizid;
    }

    /**
     * @param bizid
     */
    public void setBizid(String bizid) {
        this.bizid = bizid == null ? null : bizid.trim();
    }

    /**
     * @return SJSJ
     */
    public Date getSjsj() {
        return sjsj;
    }

    /**
     * @param sjsj
     */
    public void setSjsj(Date sjsj) {
        this.sjsj = sjsj;
    }

    /**
     * @return SJR
     */
    public String getSjr() {
        return sjr;
    }

    /**
     * @param sjr
     */
    public void setSjr(String sjr) {
        this.sjr = sjr == null ? null : sjr.trim();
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
     * @return CL_SJ
     */
    public Date getClSj() {
        return clSj;
    }

    /**
     * @param clSj
     */
    public void setClSj(Date clSj) {
        this.clSj = clSj;
    }

    /**
     * @return CLR
     */
    public String getClr() {
        return clr;
    }

    /**
     * @param clr
     */
    public void setClr(String clr) {
        this.clr = clr == null ? null : clr.trim();
    }

    /**
     * @return GBLSID
     */
    public BigDecimal getGblsid() {
        return gblsid;
    }

    /**
     * @param gblsid
     */
    public void setGblsid(BigDecimal gblsid) {
        this.gblsid = gblsid;
    }

    /**
     * @return GJJY_JSON
     */
    public String getGjjyJson() {
        return gjjyJson;
    }

    /**
     * @param gjjyJson
     */
    public void setGjjyJson(String gjjyJson) {
        this.gjjyJson = gjjyJson == null ? null : gjjyJson.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bglsid=").append(bglsid);
        sb.append(", baid=").append(baid);
        sb.append(", djxh=").append(djxh);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", ywyxm=").append(ywyxm);
        sb.append(", bglx=").append(bglx);
        sb.append(", bgly=").append(bgly);
        sb.append(", sqzt=").append(sqzt);
        sb.append(", htyy=").append(htyy);
        sb.append(", bhyy=").append(bhyy);
        sb.append(", bizid=").append(bizid);
        sb.append(", sjsj=").append(sjsj);
        sb.append(", sjr=").append(sjr);
        sb.append(", swjgdm=").append(swjgdm);
        sb.append(", clSj=").append(clSj);
        sb.append(", clr=").append(clr);
        sb.append(", gblsid=").append(gblsid);
        sb.append(", gjjyJson=").append(gjjyJson);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}