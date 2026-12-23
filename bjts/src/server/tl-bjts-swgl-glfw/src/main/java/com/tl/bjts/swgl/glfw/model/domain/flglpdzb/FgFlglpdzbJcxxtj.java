package com.tl.bjts.swgl.glfw.model.domain.flglpdzb;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FG_FLGLPDZB_JCXXTJ")
public class FgFlglpdzbJcxxtj implements Serializable {
    @Id
    @Column(name = "ID")
  //  @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private Long id;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "SSNY")
    private String ssny;

    @Column(name = "SWJG_DM")
    private String swjgDm;

    @Column(name = "QYLX")
    private String qylx;

    @Column(name = "FLGLCD")
    private String flglcd;

    @Column(name = "SND_QMJZC")
    private BigDecimal sndQmjzc;

    @Column(name = "SND_CKTSE")
    private BigDecimal sndCktse;

    @Column(name = "NSXYDJ")
    private String nsxydj;

    @Column(name = "FLGL_HG")
    private String flglHg;

    @Column(name = "FLGL_WG")
    private String flglWg;

    @Column(name = "SCSBZJLJYS")
    private Short scsbzjljys;

    @Column(name = "SWDJRQ")
    private Date swdjrq;

    @Column(name = "JCAJ_NUM")
    private Short jcajNum;

    @Column(name = "JCAJ_WH")
    private String jcajWh;

    @Column(name = "SLQYFR_ALL")
    private String slqyfrAll;

    @Column(name = "SLQYFR_NEW")
    private String slqyfrNew;

    @Column(name = "LHCJSXQY")
    private String lhcjsxqy;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "CLBZ")
    private String clbz;

    @Column(name = "CLRQ")
    private Date clrq;

    @Column(name = "SHXTBAZT")
    private String shxtbazt;

    @Column(name = "JSXTQYZT")
    private String jsxtqyzt;

    @Column(name = "CPCODE")
    private String cpcode;

    @Column(name = "SND_LJLGYWSB")
    private Short sndLjlgywsb;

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
     * @return QYLX
     */
    public String getQylx() {
        return qylx;
    }

    /**
     * @param qylx
     */
    public void setQylx(String qylx) {
        this.qylx = qylx == null ? null : qylx.trim();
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
     * @return SND_QMJZC
     */
    public BigDecimal getSndQmjzc() {
        return sndQmjzc;
    }

    /**
     * @param sndQmjzc
     */
    public void setSndQmjzc(BigDecimal sndQmjzc) {
        this.sndQmjzc = sndQmjzc;
    }

    /**
     * @return SND_CKTSE
     */
    public BigDecimal getSndCktse() {
        return sndCktse;
    }

    /**
     * @param sndCktse
     */
    public void setSndCktse(BigDecimal sndCktse) {
        this.sndCktse = sndCktse;
    }

    /**
     * @return NSXYDJ
     */
    public String getNsxydj() {
        return nsxydj;
    }

    /**
     * @param nsxydj
     */
    public void setNsxydj(String nsxydj) {
        this.nsxydj = nsxydj == null ? null : nsxydj.trim();
    }

    /**
     * @return FLGL_HG
     */
    public String getFlglHg() {
        return flglHg;
    }

    /**
     * @param flglHg
     */
    public void setFlglHg(String flglHg) {
        this.flglHg = flglHg == null ? null : flglHg.trim();
    }

    /**
     * @return FLGL_WG
     */
    public String getFlglWg() {
        return flglWg;
    }

    /**
     * @param flglWg
     */
    public void setFlglWg(String flglWg) {
        this.flglWg = flglWg == null ? null : flglWg.trim();
    }

    /**
     * @return SCSBZJLJYS
     */
    public Short getScsbzjljys() {
        return scsbzjljys;
    }

    /**
     * @param scsbzjljys
     */
    public void setScsbzjljys(Short scsbzjljys) {
        this.scsbzjljys = scsbzjljys;
    }

    /**
     * @return SWDJRQ
     */
    public Date getSwdjrq() {
        return swdjrq;
    }

    /**
     * @param swdjrq
     */
    public void setSwdjrq(Date swdjrq) {
        this.swdjrq = swdjrq;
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
     * @return SLQYFR_ALL
     */
    public String getSlqyfrAll() {
        return slqyfrAll;
    }

    /**
     * @param slqyfrAll
     */
    public void setSlqyfrAll(String slqyfrAll) {
        this.slqyfrAll = slqyfrAll == null ? null : slqyfrAll.trim();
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
     * @return LHCJSXQY
     */
    public String getLhcjsxqy() {
        return lhcjsxqy;
    }

    /**
     * @param lhcjsxqy
     */
    public void setLhcjsxqy(String lhcjsxqy) {
        this.lhcjsxqy = lhcjsxqy == null ? null : lhcjsxqy.trim();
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

    /**
     * @return CLBZ
     */
    public String getClbz() {
        return clbz;
    }

    /**
     * @param clbz
     */
    public void setClbz(String clbz) {
        this.clbz = clbz == null ? null : clbz.trim();
    }

    /**
     * @return CLRQ
     */
    public Date getClrq() {
        return clrq;
    }

    /**
     * @param clrq
     */
    public void setClrq(Date clrq) {
        this.clrq = clrq;
    }

    /**
     * @return SHXTBAZT
     */
    public String getShxtbazt() {
        return shxtbazt;
    }

    /**
     * @param shxtbazt
     */
    public void setShxtbazt(String shxtbazt) {
        this.shxtbazt = shxtbazt == null ? null : shxtbazt.trim();
    }

    /**
     * @return JSXTQYZT
     */
    public String getJsxtqyzt() {
        return jsxtqyzt;
    }

    /**
     * @param jsxtqyzt
     */
    public void setJsxtqyzt(String jsxtqyzt) {
        this.jsxtqyzt = jsxtqyzt == null ? null : jsxtqyzt.trim();
    }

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
     * @return SND_LJLGYWSB
     */
    public Short getSndLjlgywsb() {
        return sndLjlgywsb;
    }

    /**
     * @param sndLjlgywsb
     */
    public void setSndLjlgywsb(Short sndLjlgywsb) {
        this.sndLjlgywsb = sndLjlgywsb;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", nsrsbh=").append(nsrsbh);
        sb.append(", ssny=").append(ssny);
        sb.append(", swjgDm=").append(swjgDm);
        sb.append(", qylx=").append(qylx);
        sb.append(", flglcd=").append(flglcd);
        sb.append(", sndQmjzc=").append(sndQmjzc);
        sb.append(", sndCktse=").append(sndCktse);
        sb.append(", nsxydj=").append(nsxydj);
        sb.append(", flglHg=").append(flglHg);
        sb.append(", flglWg=").append(flglWg);
        sb.append(", scsbzjljys=").append(scsbzjljys);
        sb.append(", swdjrq=").append(swdjrq);
        sb.append(", jcajNum=").append(jcajNum);
        sb.append(", jcajWh=").append(jcajWh);
        sb.append(", slqyfrAll=").append(slqyfrAll);
        sb.append(", slqyfrNew=").append(slqyfrNew);
        sb.append(", lhcjsxqy=").append(lhcjsxqy);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", clbz=").append(clbz);
        sb.append(", clrq=").append(clrq);
        sb.append(", shxtbazt=").append(shxtbazt);
        sb.append(", jsxtqyzt=").append(jsxtqyzt);
        sb.append(", cpcode=").append(cpcode);
        sb.append(", sndLjlgywsb=").append(sndLjlgywsb);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}