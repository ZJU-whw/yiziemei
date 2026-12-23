package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_DA")
public class YwryDaModel implements Serializable {
    @Id
    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "YWYXM")
    private String ywyxm;

    @Column(name = "ZJLX")
    private String zjlx;

    @Column(name = "SFCDS")
    private String sfcds;

    @Column(name = "ZUGZKSJ")
    private Date zugzksj;

    @Column(name = "SBYWSJ")
    private Date sbywsj;

    @Column(name = "ZJYWSJ")
    private Date zjywsj;

    @Column(name = "GLQYSL")
    private Long glqysl;

    @Column(name = "SYGLSL")
    private Long syglsl;

    @Column(name = "YBGLSL")
    private Long ybglsl;

    @Column(name = "FXMKSL")
    private Long fxmksl;

    @Column(name = "FXDJ")
    private String fxdj;

    @Column(name = "PJJB")
    private String pjjb;

    @Column(name = "SFBASJ")
    private Date sfbasj;

    @Column(name = "ZJBG_SJ")
    private Date zjbgSj;

    @Column(name = "TJGXSJ")
    private Date tjgxsj;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "GXSJ")
    private Date gxsj;

    private static final long serialVersionUID = 1L;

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
     * @return SFCDS
     */
    public String getSfcds() {
        return sfcds;
    }

    /**
     * @param sfcds
     */
    public void setSfcds(String sfcds) {
        this.sfcds = sfcds == null ? null : sfcds.trim();
    }

    /**
     * @return ZUGZKSJ
     */
    public Date getZugzksj() {
        return zugzksj;
    }

    /**
     * @param zugzksj
     */
    public void setZugzksj(Date zugzksj) {
        this.zugzksj = zugzksj;
    }

    /**
     * @return SBYWSJ
     */
    public Date getSbywsj() {
        return sbywsj;
    }

    /**
     * @param sbywsj
     */
    public void setSbywsj(Date sbywsj) {
        this.sbywsj = sbywsj;
    }

    /**
     * @return ZJYWSJ
     */
    public Date getZjywsj() {
        return zjywsj;
    }

    /**
     * @param zjywsj
     */
    public void setZjywsj(Date zjywsj) {
        this.zjywsj = zjywsj;
    }

    /**
     * @return GLQYSL
     */
    public Long getGlqysl() {
        return glqysl;
    }

    /**
     * @param glqysl
     */
    public void setGlqysl(Long glqysl) {
        this.glqysl = glqysl;
    }

    /**
     * @return SYGLSL
     */
    public Long getSyglsl() {
        return syglsl;
    }

    /**
     * @param syglsl
     */
    public void setSyglsl(Long syglsl) {
        this.syglsl = syglsl;
    }

    /**
     * @return YBGLSL
     */
    public Long getYbglsl() {
        return ybglsl;
    }

    /**
     * @param ybglsl
     */
    public void setYbglsl(Long ybglsl) {
        this.ybglsl = ybglsl;
    }

    /**
     * @return FXMKSL
     */
    public Long getFxmksl() {
        return fxmksl;
    }

    /**
     * @param fxmksl
     */
    public void setFxmksl(Long fxmksl) {
        this.fxmksl = fxmksl;
    }

    /**
     * @return FXDJ
     */
    public String getFxdj() {
        return fxdj;
    }

    /**
     * @param fxdj
     */
    public void setFxdj(String fxdj) {
        this.fxdj = fxdj == null ? null : fxdj.trim();
    }

    /**
     * @return PJJB
     */
    public String getPjjb() {
        return pjjb;
    }

    /**
     * @param pjjb
     */
    public void setPjjb(String pjjb) {
        this.pjjb = pjjb == null ? null : pjjb.trim();
    }

    /**
     * @return SFBASJ
     */
    public Date getSfbasj() {
        return sfbasj;
    }

    /**
     * @param sfbasj
     */
    public void setSfbasj(Date sfbasj) {
        this.sfbasj = sfbasj;
    }

    /**
     * @return ZJBG_SJ
     */
    public Date getZjbgSj() {
        return zjbgSj;
    }

    /**
     * @param zjbgSj
     */
    public void setZjbgSj(Date zjbgSj) {
        this.zjbgSj = zjbgSj;
    }

    /**
     * @return TJGXSJ
     */
    public Date getTjgxsj() {
        return tjgxsj;
    }

    /**
     * @param tjgxsj
     */
    public void setTjgxsj(Date tjgxsj) {
        this.tjgxsj = tjgxsj;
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

    /**
     * @return GXSJ
     */
    public Date getGxsj() {
        return gxsj;
    }

    /**
     * @param gxsj
     */
    public void setGxsj(Date gxsj) {
        this.gxsj = gxsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zjhm=").append(zjhm);
        sb.append(", ywyxm=").append(ywyxm);
        sb.append(", zjlx=").append(zjlx);
        sb.append(", sfcds=").append(sfcds);
        sb.append(", zugzksj=").append(zugzksj);
        sb.append(", sbywsj=").append(sbywsj);
        sb.append(", zjywsj=").append(zjywsj);
        sb.append(", glqysl=").append(glqysl);
        sb.append(", syglsl=").append(syglsl);
        sb.append(", ybglsl=").append(ybglsl);
        sb.append(", fxmksl=").append(fxmksl);
        sb.append(", fxdj=").append(fxdj);
        sb.append(", pjjb=").append(pjjb);
        sb.append(", sfbasj=").append(sfbasj);
        sb.append(", zjbgSj=").append(zjbgSj);
        sb.append(", tjgxsj=").append(tjgxsj);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}