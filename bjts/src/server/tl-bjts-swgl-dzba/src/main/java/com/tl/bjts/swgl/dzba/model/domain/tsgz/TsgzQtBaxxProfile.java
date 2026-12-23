package com.tl.bjts.swgl.dzba.model.domain.tsgz;

import java.io.Serializable;
import javax.persistence.*;

@Table(name = "TSGZ_QT_BAXX")
public class TsgzQtBaxxProfile implements Serializable {
    @Id
    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "CNT_ADD")
    private Long cntAdd;

    @Column(name = "CNT_MODIFY")
    private Long cntModify;

    @Column(name = "CNT_DEL")
    private Long cntDel;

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
     * @return CNT_MODIFY
     */
    public Long getCntModify() {
        return cntModify;
    }

    /**
     * @param cntModify
     */
    public void setCntModify(Long cntModify) {
        this.cntModify = cntModify;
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
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", cntAdd=").append(cntAdd);
        sb.append(", cntModify=").append(cntModify);
        sb.append(", cntDel=").append(cntDel);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}