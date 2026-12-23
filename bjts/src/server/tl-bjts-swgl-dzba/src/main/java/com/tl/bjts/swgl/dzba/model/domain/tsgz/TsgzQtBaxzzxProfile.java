package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "TSGZ_QT_BAXZZX")
public class TsgzQtBaxzzxProfile implements Serializable {
    @Id
    @Column(name = "XH")
    private Long xh;

    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "NY")
    private String ny;

    @Column(name = "CNT_ADD")
    private Long cntAdd;

    @Column(name = "CNT_DEL")
    private Long cntDel;

    private static final long serialVersionUID = 1L;

    /**
     * @return XH
     */
    public Long getXh() {
        return xh;
    }

    /**
     * @param xh
     */
    public void setXh(Long xh) {
        this.xh = xh;
    }

    /**
     * @return SWJG_DM
     */
    public String getSwjgDm() {
        return swjgDm;
    }

    /**
     * @param swjgDm
     */
    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm == null ? null : swjgDm.trim();
    }

    /**
     * @return NY
     */
    public String getNy() {
        return ny;
    }

    /**
     * @param ny
     */
    public void setNy(String ny) {
        this.ny = ny == null ? null : ny.trim();
    }

    /**
     * @return CNT_ADD
     */
    public Long getCntAdd() {
        return cntAdd;
    }

    /**
     * @param cntAdd
     */
    public void setCntAdd(Long cntAdd) {
        this.cntAdd = cntAdd;
    }

    /**
     * @return CNT_DEL
     */
    public Long getCntDel() {
        return cntDel;
    }

    /**
     * @param cntDel
     */
    public void setCntDel(Long cntDel) {
        this.cntDel = cntDel;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", xh=").append(xh);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", ny=").append(ny);
        sb.append(", cntAdd=").append(cntAdd);
        sb.append(", cntDel=").append(cntDel);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}