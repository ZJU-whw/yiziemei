package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "DM_XZQH_QG")
public class DmXzqhQgModel implements Serializable {
    @Column(name = "XZQH_DM")
    private String xzqhDm;

    @Column(name = "XZQHMC")
    private String xzqhmc;

    @Column(name = "SJXZQH_DM")
    private String sjxzqhDm;

    @Column(name = "XZQHJC")
    private String xzqhjc;

    @Column(name = "YXBZ")
    private String yxbz;

    @Column(name = "SSXZQMC")
    private String ssxzqmc;

    @Column(name = "GFXBZ")
    private String gfxbz;

    private static final long serialVersionUID = 1L;

    /**
     * @return XZQH_DM
     */
    public String getXzqhDm() {
        return xzqhDm;
    }

    /**
     * @param xzqhDm
     */
    public void setXzqhDm(String xzqhDm) {
        this.xzqhDm = xzqhDm == null ? null : xzqhDm.trim();
    }

    /**
     * @return XZQHMC
     */
    public String getXzqhmc() {
        return xzqhmc;
    }

    /**
     * @param xzqhmc
     */
    public void setXzqhmc(String xzqhmc) {
        this.xzqhmc = xzqhmc == null ? null : xzqhmc.trim();
    }

    /**
     * @return SJXZQH_DM
     */
    public String getSjxzqhDm() {
        return sjxzqhDm;
    }

    /**
     * @param sjxzqhDm
     */
    public void setSjxzqhDm(String sjxzqhDm) {
        this.sjxzqhDm = sjxzqhDm == null ? null : sjxzqhDm.trim();
    }

    /**
     * @return XZQHJC
     */
    public String getXzqhjc() {
        return xzqhjc;
    }

    /**
     * @param xzqhjc
     */
    public void setXzqhjc(String xzqhjc) {
        this.xzqhjc = xzqhjc == null ? null : xzqhjc.trim();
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
     * @return SSXZQMC
     */
    public String getSsxzqmc() {
        return ssxzqmc;
    }

    /**
     * @param ssxzqmc
     */
    public void setSsxzqmc(String ssxzqmc) {
        this.ssxzqmc = ssxzqmc == null ? null : ssxzqmc.trim();
    }

    /**
     * @return GFXBZ
     */
    public String getGfxbz() {
        return gfxbz;
    }

    /**
     * @param gfxbz
     */
    public void setGfxbz(String gfxbz) {
        this.gfxbz = gfxbz == null ? null : gfxbz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", xzqhDm=").append(xzqhDm);
        sb.append(", xzqhmc=").append(xzqhmc);
        sb.append(", sjxzqhDm=").append(sjxzqhDm);
        sb.append(", xzqhjc=").append(xzqhjc);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", ssxzqmc=").append(ssxzqmc);
        sb.append(", gfxbz=").append(gfxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}