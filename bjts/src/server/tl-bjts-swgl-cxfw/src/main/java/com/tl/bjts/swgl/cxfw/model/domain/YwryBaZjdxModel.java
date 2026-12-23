package com.tl.bjts.swgl.cxfw.model.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "YWRY_BA_ZJDX")
public class YwryBaZjdxModel implements Serializable {
    @Id
    @Column(name = "ZJDXID")
    private BigDecimal zjdxid;

    @Column(name = "BAID")
    private BigDecimal baid;

    @Column(name = "DJXH")
    private String djxh;

    @Column(name = "ZJHM")
    private String zjhm;

    @Column(name = "OSS_PATH")
    private String ossPath;

    @Column(name = "WJGS")
    private String wjgs;

    @Column(name = "WJDX")
    private Long wjdx;

    @Column(name = "SYDJXH")
    private String sydjxh;

    @Column(name = "SXRQ")
    private Date sxrq;

    @Column(name = "SCR")
    private String scr;

    @Column(name = "YXBZ")
    private String yxbz;

    @Column(name = "CJSJ")
    private Date cjsj;

    @Column(name = "GXSJ")
    private Date gxsj;

    private static final long serialVersionUID = 1L;

    /**
     * @return ZJDXID
     */
    public BigDecimal getZjdxid() {
        return zjdxid;
    }

    /**
     * @param zjdxid
     */
    public void setZjdxid(BigDecimal zjdxid) {
        this.zjdxid = zjdxid;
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
     * @return OSS_PATH
     */
    public String getOssPath() {
        return ossPath;
    }

    /**
     * @param ossPath
     */
    public void setOssPath(String ossPath) {
        this.ossPath = ossPath == null ? null : ossPath.trim();
    }

    /**
     * @return WJGS
     */
    public String getWjgs() {
        return wjgs;
    }

    /**
     * @param wjgs
     */
    public void setWjgs(String wjgs) {
        this.wjgs = wjgs == null ? null : wjgs.trim();
    }

    /**
     * @return WJDX
     */
    public Long getWjdx() {
        return wjdx;
    }

    /**
     * @param wjdx
     */
    public void setWjdx(Long wjdx) {
        this.wjdx = wjdx;
    }

    /**
     * @return SYDJXH
     */
    public String getSydjxh() {
        return sydjxh;
    }

    /**
     * @param sydjxh
     */
    public void setSydjxh(String sydjxh) {
        this.sydjxh = sydjxh == null ? null : sydjxh.trim();
    }

    /**
     * @return SXRQ
     */
    public Date getSxrq() {
        return sxrq;
    }

    /**
     * @param sxrq
     */
    public void setSxrq(Date sxrq) {
        this.sxrq = sxrq;
    }

    /**
     * @return SCR
     */
    public String getScr() {
        return scr;
    }

    /**
     * @param scr
     */
    public void setScr(String scr) {
        this.scr = scr == null ? null : scr.trim();
    }

    /**
     * @return YXBZ
     */
    public String getYxbz() {
        return yxbz;
    }

    /**
     * @param yxbz
     */
    public void setYxbz(String yxbz) {
        this.yxbz = yxbz == null ? null : yxbz.trim();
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
        sb.append(", zjdxid=").append(zjdxid);
        sb.append(", baid=").append(baid);
        sb.append(", djxh=").append(djxh);
        sb.append(", zjhm=").append(zjhm);
        sb.append(", ossPath=").append(ossPath);
        sb.append(", wjgs=").append(wjgs);
        sb.append(", wjdx=").append(wjdx);
        sb.append(", sydjxh=").append(sydjxh);
        sb.append(", sxrq=").append(sxrq);
        sb.append(", scr=").append(scr);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}