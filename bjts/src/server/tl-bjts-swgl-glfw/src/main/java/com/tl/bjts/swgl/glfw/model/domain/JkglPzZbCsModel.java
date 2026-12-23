package com.tl.bjts.swgl.glfw.model.domain;

import com.tl.common.ext.annotation.NotEmpty;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "JKGL_PZ_ZB_CS")
public class JkglPzZbCsModel implements Serializable {
    @Id
    @Column(name = "CSBM")
    private String csbm;

    @Column(name = "CSMC")
    private String csmc;

    @Column(name = "ZB_ID")
    private String zbId;

    @Column(name = "DATATYPE")
    private String datatype;

    @Column(name = "VAL_DEF")
    private String valDef;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "YXBZ")
    private String yxbz;

    @Transient
    private String customValDef;

    /**
     * 操作标识：1-新增，2-修改
     */
    @Transient
    @NotEmpty
    private String operation;

    private static final long serialVersionUID = 1L;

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
     * @return CSMC
     */
    public String getCsmc() {
        return csmc;
    }

    /**
     * @param csmc
     */
    public void setCsmc(String csmc) {
        this.csmc = csmc == null ? null : csmc.trim();
    }

    /**
     * @return ZB_ID
     */
    public String getZbId() {
        return zbId;
    }

    /**
     * @param zbId
     */
    public void setZbId(String zbId) {
        this.zbId = zbId == null ? null : zbId.trim();
    }

    /**
     * @return DATATYPE
     */
    public String getDatatype() {
        return datatype;
    }

    /**
     * @param datatype
     */
    public void setDatatype(String datatype) {
        this.datatype = datatype == null ? null : datatype.trim();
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
     * @return NOTE
     */
    public String getNote() {
        return note;
    }

    /**
     * @param note
     */
    public void setNote(String note) {
        this.note = note == null ? null : note.trim();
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


    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getCustomValDef() {
        return customValDef;
    }

    public void setCustomValDef(String customValDef) {
        this.customValDef = customValDef;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", csbm=").append(csbm);
        sb.append(", csmc=").append(csmc);
        sb.append(", zbId=").append(zbId);
        sb.append(", datatype=").append(datatype);
        sb.append(", valDef=").append(valDef);
        sb.append(", note=").append(note);
        sb.append(", yxbz=").append(yxbz);
        sb.append(", customValDef=").append(customValDef);
        sb.append(", operation=").append(operation);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}