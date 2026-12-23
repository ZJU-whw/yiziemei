package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_FX_ZHZBSX_YSTJ")
public class JkglFxZhzbsxYstjModel implements Serializable {
    @Id
    @Column(name = "ZID")
    private BigDecimal zid;

    @Column(name = "SWJG")
    private String swjg;

    @Column(name = "SWJG_STR")
    private String swjgStr;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "FLGLCD_STR")
    private String flglcdStr;

    @Column(name = "DJZCLX")
    private String djzclx;

    @Column(name = "DJZCLX_STR")
    private String djzclxStr;

    @Column(name = "HY")
    private String hy;

    @Column(name = "HY_STR")
    private String hyStr;

    @Column(name = "NSRZT")
    private String nsrzt;

    @Column(name = "NSRZT_STR")
    private String nsrztStr;

    @Column(name = "CKGM")
    private String ckgm;

    @Column(name = "CKGM_STR")
    private String ckgmStr;

    private static final long serialVersionUID = 1L;

    /**
     * @return ZID
     */
    public BigDecimal getZid() {
        return zid;
    }

    /**
     * @param zid
     */
    public void setZid(BigDecimal zid) {
        this.zid = zid;
    }

    /**
     * @return SWJG
     */
    public String getSwjg() {
        return swjg;
    }

    /**
     * @param swjg
     */
    public void setSwjg(String swjg) {
        this.swjg = swjg == null ? null : swjg.trim();
    }

    /**
     * @return SWJG_STR
     */
    public String getSwjgStr() {
        return swjgStr;
    }

    /**
     * @param swjgStr
     */
    public void setSwjgStr(String swjgStr) {
        this.swjgStr = swjgStr == null ? null : swjgStr.trim();
    }

    /**
     * @return FLGLCD
     */
    public String getFlglcd() {
        return flglcd;
    }

    /**
     * @param flglcd
     */
    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd == null ? null : flglcd.trim();
    }

    /**
     * @return FLGLCD_STR
     */
    public String getFlglcdStr() {
        return flglcdStr;
    }

    /**
     * @param flglcdStr
     */
    public void setFlglcdStr(String flglcdStr) {
        this.flglcdStr = flglcdStr == null ? null : flglcdStr.trim();
    }

    /**
     * @return DJZCLX
     */
    public String getDjzclx() {
        return djzclx;
    }

    /**
     * @param djzclx
     */
    public void setDjzclx(String djzclx) {
        this.djzclx = djzclx == null ? null : djzclx.trim();
    }

    /**
     * @return DJZCLX_STR
     */
    public String getDjzclxStr() {
        return djzclxStr;
    }

    /**
     * @param djzclxStr
     */
    public void setDjzclxStr(String djzclxStr) {
        this.djzclxStr = djzclxStr == null ? null : djzclxStr.trim();
    }

    /**
     * @return HY
     */
    public String getHy() {
        return hy;
    }

    /**
     * @param hy
     */
    public void setHy(String hy) {
        this.hy = hy == null ? null : hy.trim();
    }

    /**
     * @return HY_STR
     */
    public String getHyStr() {
        return hyStr;
    }

    /**
     * @param hyStr
     */
    public void setHyStr(String hyStr) {
        this.hyStr = hyStr == null ? null : hyStr.trim();
    }

    /**
     * @return NSRZT
     */
    public String getNsrzt() {
        return nsrzt;
    }

    /**
     * @param nsrzt
     */
    public void setNsrzt(String nsrzt) {
        this.nsrzt = nsrzt == null ? null : nsrzt.trim();
    }

    /**
     * @return NSRZT_STR
     */
    public String getNsrztStr() {
        return nsrztStr;
    }

    /**
     * @param nsrztStr
     */
    public void setNsrztStr(String nsrztStr) {
        this.nsrztStr = nsrztStr == null ? null : nsrztStr.trim();
    }

    /**
     * @return CKGM
     */
    public String getCkgm() {
        return ckgm;
    }

    /**
     * @param ckgm
     */
    public void setCkgm(String ckgm) {
        this.ckgm = ckgm == null ? null : ckgm.trim();
    }

    /**
     * @return CKGM_STR
     */
    public String getCkgmStr() {
        return ckgmStr;
    }

    /**
     * @param ckgmStr
     */
    public void setCkgmStr(String ckgmStr) {
        this.ckgmStr = ckgmStr == null ? null : ckgmStr.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zid=").append(zid);
        sb.append(", swjg=").append(swjg);
        sb.append(", swjgStr=").append(swjgStr);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", flglcdStr=").append(flglcdStr);
        sb.append(", djzclx=").append(djzclx);
        sb.append(", djzclxStr=").append(djzclxStr);
        sb.append(", hy=").append(hy);
        sb.append(", hyStr=").append(hyStr);
        sb.append(", nsrzt=").append(nsrzt);
        sb.append(", nsrztStr=").append(nsrztStr);
        sb.append(", ckgm=").append(ckgm);
        sb.append(", ckgmStr=").append(ckgmStr);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}