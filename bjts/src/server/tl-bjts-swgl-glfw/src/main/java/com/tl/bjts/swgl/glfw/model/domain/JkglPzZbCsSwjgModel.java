package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JKGL_PZ_ZB_CS_SWJG")
public class JkglPzZbCsSwjgModel implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Id
    @Column(name = "CSBM")
    private String csbm;

    @Column(name = "VAL_DEF")
    private String valDef;

    @Column(name = "YXBZ")
    private String yxbz;

    private static final long serialVersionUID = 1L;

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
     * @return CSBM
     */
    public String getCsbm() {
        return csbm;
    }

    /**
     * @param csbm
     */
    public void setCsbm(String csbm) {
        this.csbm = csbm == null ? null : csbm.trim();
    }

    /**
     * @return VAL_DEF
     */
    public String getValDef() {
        return valDef;
    }

    /**
     * @param valDef
     */
    public void setValDef(String valDef) {
        this.valDef = valDef == null ? null : valDef.trim();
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", csbm=").append(csbm);
        sb.append(", valDef=").append(valDef);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}