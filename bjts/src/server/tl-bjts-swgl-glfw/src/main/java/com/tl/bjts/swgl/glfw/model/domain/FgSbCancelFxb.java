package com.tl.bjts.swgl.glfw.model.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "TL_ADMIN.FG_SB_CANCEL_FXB")
public class FgSbCancelFxb implements Serializable {
    @Id
    @Column(name = "CPCODE")
    private String cpcode;

    @Id
    @Column(name = "PZLX")
    private String pzlx;

    @Id
    @Column(name = "PZHM")
    private String pzhm;

    @Column(name = "FX_FLAG")
    private String fxFlag;

    @Column(name = "OP_USER")
    private String opUser;

    @Column(name = "OP_DATE")
    private Date opDate;

    @Column(name = "BZ")
    private String bz;

    private static final long serialVersionUID = 1L;

    /**
     * @return CPCODE
     */
    public String getCpcode() {
        return cpcode;
    }

    /**
     * @param cpcode
     */
    public void setCpcode(String cpcode) {
        this.cpcode = cpcode == null ? null : cpcode.trim();
    }

    /**
     * @return PZLX
     */
    public String getPzlx() {
        return pzlx;
    }

    /**
     * @param pzlx
     */
    public void setPzlx(String pzlx) {
        this.pzlx = pzlx == null ? null : pzlx.trim();
    }

    /**
     * @return PZHM
     */
    public String getPzhm() {
        return pzhm;
    }

    /**
     * @param pzhm
     */
    public void setPzhm(String pzhm) {
        this.pzhm = pzhm == null ? null : pzhm.trim();
    }

    /**
     * @return FX_FLAG
     */
    public String getFxFlag() {
        return fxFlag;
    }

    /**
     * @param fxFlag
     */
    public void setFxFlag(String fxFlag) {
        this.fxFlag = fxFlag == null ? null : fxFlag.trim();
    }

    /**
     * @return OP_USER
     */
    public String getOpUser() {
        return opUser;
    }

    /**
     * @param opUser
     */
    public void setOpUser(String opUser) {
        this.opUser = opUser == null ? null : opUser.trim();
    }

    /**
     * @return OP_DATE
     */
    public Date getOpDate() {
        return opDate;
    }

    /**
     * @param opDate
     */
    public void setOpDate(Date opDate) {
        this.opDate = opDate;
    }

    /**
     * @return BZ
     */
    public String getBz() {
        return bz;
    }

    /**
     * @param bz
     */
    public void setBz(String bz) {
        this.bz = bz == null ? null : bz.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", cpcode=").append(cpcode);
        sb.append(", pzlx=").append(pzlx);
        sb.append(", pzhm=").append(pzhm);
        sb.append(", fxFlag=").append(fxFlag);
        sb.append(", opUser=").append(opUser);
        sb.append(", opDate=").append(opDate);
        sb.append(", bz=").append(bz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}