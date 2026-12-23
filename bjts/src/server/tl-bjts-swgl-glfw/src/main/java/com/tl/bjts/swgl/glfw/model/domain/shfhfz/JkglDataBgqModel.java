package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "JKGL_DATA_BGQ")
public class JkglDataBgqModel implements Serializable {
    @Id
    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "ZQLX")
    private String zqlx;

    @Column(name = "BGQ_Q")
    private Date bgqQ;

    @Column(name = "BGQ_Z")
    private Date bgqZ;

    @Column(name = "SXZT")
    private String sxzt;

    @Column(name = "TQBZ")
    private String tqbz;

    @Column(name = "TQSJ")
    private Date tqsj;

    @Column(name = "WCSJ")
    private Date wcsj;

    private static final long serialVersionUID = 1L;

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
     * @return DJXH
     */
    public BigDecimal getDjxh() {
        return djxh;
    }

    /**
     * @param djxh
     */
    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    /**
     * @return ZQLX
     */
    public String getZqlx() {
        return zqlx;
    }

    /**
     * @param zqlx
     */
    public void setZqlx(String zqlx) {
        this.zqlx = zqlx == null ? null : zqlx.trim();
    }

    /**
     * @return BGQ_Q
     */
    public Date getBgqQ() {
        return bgqQ;
    }

    /**
     * @param bgqQ
     */
    public void setBgqQ(Date bgqQ) {
        this.bgqQ = bgqQ;
    }

    /**
     * @return BGQ_Z
     */
    public Date getBgqZ() {
        return bgqZ;
    }

    /**
     * @param bgqZ
     */
    public void setBgqZ(Date bgqZ) {
        this.bgqZ = bgqZ;
    }

    /**
     * @return SXZT
     */
    public String getSxzt() {
        return sxzt;
    }

    /**
     * @param sxzt
     */
    public void setSxzt(String sxzt) {
        this.sxzt = sxzt == null ? null : sxzt.trim();
    }

    /**
     * @return TQBZ
     */
    public String getTqbz() {
        return tqbz;
    }

    /**
     * @param tqbz
     */
    public void setTqbz(String tqbz) {
        this.tqbz = tqbz == null ? null : tqbz.trim();
    }

    /**
     * @return TQSJ
     */
    public Date getTqsj() {
        return tqsj;
    }

    /**
     * @param tqsj
     */
    public void setTqsj(Date tqsj) {
        this.tqsj = tqsj;
    }

    /**
     * @return WCSJ
     */
    public Date getWcsj() {
        return wcsj;
    }

    /**
     * @param wcsj
     */
    public void setWcsj(Date wcsj) {
        this.wcsj = wcsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bgqid=").append(bgqid);
        sb.append(", djxh=").append(djxh);
        sb.append(", zqlx=").append(zqlx);
        sb.append(", bgqQ=").append(bgqQ);
        sb.append(", bgqZ=").append(bgqZ);
        sb.append(", sxzt=").append(sxzt);
        sb.append(", tqbz=").append(tqbz);
        sb.append(", tqsj=").append(tqsj);
        sb.append(", wcsj=").append(wcsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}