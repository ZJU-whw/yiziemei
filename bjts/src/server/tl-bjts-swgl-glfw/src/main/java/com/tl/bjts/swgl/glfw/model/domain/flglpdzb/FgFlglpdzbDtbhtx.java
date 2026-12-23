package com.tl.bjts.swgl.glfw.model.domain.flglpdzb;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_FLGLPDZB_DTBHTX")
public class FgFlglpdzbDtbhtx implements Serializable {
    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private Long id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "SSNY")
    private String ssny;

    @Column(name = "NSXYDJ_BY")
    private String nsxydjBy;

    @Column(name = "NSXYDJ_SY")
    private String nsxydjSy;

    @Column(name = "HGFLGL_BY")
    private String hgflglBy;

    @Column(name = "HGFLGL_SY")
    private String hgflglSy;

    @Column(name = "WGFLGL_BY")
    private String wgflglBy;

    @Column(name = "WGFLGL_SY")
    private String wgflglSy;

    @Column(name = "SXQY_BY")
    private String sxqyBy;

    @Column(name = "SXQY_SY")
    private String sxqySy;

    @Column(name = "JCAJ_NUM")
    private Short jcajNum;

    @Column(name = "JCAJ_WH")
    private String jcajWh;

    @Column(name = "SLQYFR_NEW")
    private String slqyfrNew;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "CPCODE")
    private String cpcode;

    private static final long serialVersionUID = 1L;

    /**
     * @return ID
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return NSRSBH
     */
    public String getNsrsbh() {
        return nsrsbh;
    }

    /**
     * @param nsrsbh
     */
    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh == null ? null : nsrsbh.trim();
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
     * @return SSNY
     */
    public String getSsny() {
        return ssny;
    }

    /**
     * @param ssny
     */
    public void setSsny(String ssny) {
        this.ssny = ssny == null ? null : ssny.trim();
    }

    /**
     * @return NSXYDJ_BY
     */
    public String getNsxydjBy() {
        return nsxydjBy;
    }

    /**
     * @param nsxydjBy
     */
    public void setNsxydjBy(String nsxydjBy) {
        this.nsxydjBy = nsxydjBy == null ? null : nsxydjBy.trim();
    }

    /**
     * @return NSXYDJ_SY
     */
    public String getNsxydjSy() {
        return nsxydjSy;
    }

    /**
     * @param nsxydjSy
     */
    public void setNsxydjSy(String nsxydjSy) {
        this.nsxydjSy = nsxydjSy == null ? null : nsxydjSy.trim();
    }

    /**
     * @return HGFLGL_BY
     */
    public String getHgflglBy() {
        return hgflglBy;
    }

    /**
     * @param hgflglBy
     */
    public void setHgflglBy(String hgflglBy) {
        this.hgflglBy = hgflglBy == null ? null : hgflglBy.trim();
    }

    /**
     * @return HGFLGL_SY
     */
    public String getHgflglSy() {
        return hgflglSy;
    }

    /**
     * @param hgflglSy
     */
    public void setHgflglSy(String hgflglSy) {
        this.hgflglSy = hgflglSy == null ? null : hgflglSy.trim();
    }

    /**
     * @return WGFLGL_BY
     */
    public String getWgflglBy() {
        return wgflglBy;
    }

    /**
     * @param wgflglBy
     */
    public void setWgflglBy(String wgflglBy) {
        this.wgflglBy = wgflglBy == null ? null : wgflglBy.trim();
    }

    /**
     * @return WGFLGL_SY
     */
    public String getWgflglSy() {
        return wgflglSy;
    }

    /**
     * @param wgflglSy
     */
    public void setWgflglSy(String wgflglSy) {
        this.wgflglSy = wgflglSy == null ? null : wgflglSy.trim();
    }

    /**
     * @return SXQY_BY
     */
    public String getSxqyBy() {
        return sxqyBy;
    }

    /**
     * @param sxqyBy
     */
    public void setSxqyBy(String sxqyBy) {
        this.sxqyBy = sxqyBy == null ? null : sxqyBy.trim();
    }

    /**
     * @return SXQY_SY
     */
    public String getSxqySy() {
        return sxqySy;
    }

    /**
     * @param sxqySy
     */
    public void setSxqySy(String sxqySy) {
        this.sxqySy = sxqySy == null ? null : sxqySy.trim();
    }

    /**
     * @return JCAJ_NUM
     */
    public Short getJcajNum() {
        return jcajNum;
    }

    /**
     * @param jcajNum
     */
    public void setJcajNum(Short jcajNum) {
        this.jcajNum = jcajNum;
    }

    /**
     * @return JCAJ_WH
     */
    public String getJcajWh() {
        return jcajWh;
    }

    /**
     * @param jcajWh
     */
    public void setJcajWh(String jcajWh) {
        this.jcajWh = jcajWh == null ? null : jcajWh.trim();
    }

    /**
     * @return SLQYFR_NEW
     */
    public String getSlqyfrNew() {
        return slqyfrNew;
    }

    /**
     * @param slqyfrNew
     */
    public void setSlqyfrNew(String slqyfrNew) {
        this.slqyfrNew = slqyfrNew == null ? null : slqyfrNew.trim();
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
     * @return LRRQ
     */
    public Date getLrrq() {
        return lrrq;
    }

    /**
     * @param lrrq
     */
    public void setLrrq(Date lrrq) {
        this.lrrq = lrrq;
    }

    public String getCpcode() {
        return cpcode;
    }

    public void setCpcode(String cpcode) {
        this.cpcode = cpcode;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", ssny=").append(ssny);
        sb.append(", nsxydjBy=").append(nsxydjBy);
        sb.append(", nsxydjSy=").append(nsxydjSy);
        sb.append(", hgflglBy=").append(hgflglBy);
        sb.append(", hgflglSy=").append(hgflglSy);
        sb.append(", wgflglBy=").append(wgflglBy);
        sb.append(", wgflglSy=").append(wgflglSy);
        sb.append(", sxqyBy=").append(sxqyBy);
        sb.append(", sxqySy=").append(sxqySy);
        sb.append(", jcajNum=").append(jcajNum);
        sb.append(", jcajWh=").append(jcajWh);
        sb.append(", slqyfrNew=").append(slqyfrNew);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}