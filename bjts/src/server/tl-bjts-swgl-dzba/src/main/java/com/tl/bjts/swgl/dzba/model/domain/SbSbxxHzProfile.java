package com.tl.bjts.swgl.dzba.model.domain;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Table(name = "SB_SBXX_HZ")
public class SbSbxxHzProfile implements Serializable {
    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "UUID")
    private String uuid;

    @Column(name = "NSRDZDAH")
    private BigDecimal nsrdzdah;

    @Column(name = "SBYWB_DM")
    private String sbywbDm;

    @Column(name = "SSSQ")
    private String sssq;

    @Column(name = "SBPC")
    private Integer sbpc;

    @Column(name = "SBRQ")
    private Date sbrq;

    @Column(name = "SBZT_DM")
    private String sbztDm;

    @Column(name = "LZHJ")
    private String lzhj;

    @Column(name = "FKRQ")
    private Date fkrq;

    @Column(name = "FKXX")
    private String fkxx;

    @Column(name = "FJSL")
    private Integer fjsl;

    @Column(name = "QYBJ")
    private String qybj;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "CJRQ")
    private Date cjrq;

    @Column(name = "XGRQ")
    private Date xgrq;

    @Column(name = "TQBZ")
    private String tqbz;

    @Column(name = "TQSJ")
    private Date tqsj;

    @Column(name = "TQCS")
    private Integer tqcs;

    @Column(name = "SBYY")
    private String sbyy;

    @Column(name = "YXJ")
    private Integer yxj;

    @Column(name = "SBSJ")
    private Date sbsj;

    @Column(name = "TBSJ")
    private Date tbsj;

    @Column(name = "LCSLID")
    private String lcslid;

    @Column(name = "TBCS")
    private Integer tbcs;

    @Column(name = "SBZL_DM")
    private String sbzlDm;

    @Column(name = "SBTYPE")
    private String sbtype;

    @Column(name = "YSBZ")
    private String ysbz;

    @Column(name = "YSTQSJ")
    private Date ystqsj;

    @Column(name = "YSWCSJ")
    private Date yswcsj;

    @Column(name = "YSTQCS")
    private Integer ystqcs;

    @Column(name = "BWZY")
    private String bwzy;

    @Column(name = "YSJG")
    private String ysjg;

    @Column(name = "SBR")
    private String sbr;

    @Column(name = "SBFS")
    private String sbfs;

    @Column(name = "SBCS")
    private Integer sbcs;

    @Column(name = "ZZSBB")
    private String zzsbb;

    @Column(name = "SBTMSE")
    private BigDecimal sbtmse;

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
     * @return UUID
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * @param uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid == null ? null : uuid.trim();
    }

    /**
     * @return NSRDZDAH
     */
    public BigDecimal getNsrdzdah() {
        return nsrdzdah;
    }

    /**
     * @param nsrdzdah
     */
    public void setNsrdzdah(BigDecimal nsrdzdah) {
        this.nsrdzdah = nsrdzdah;
    }

    /**
     * @return SBYWB_DM
     */
    public String getSbywbDm() {
        return sbywbDm;
    }

    /**
     * @param sbywbDm
     */
    public void setSbywbDm(String sbywbDm) {
        this.sbywbDm = sbywbDm == null ? null : sbywbDm.trim();
    }

    /**
     * @return SSSQ
     */
    public String getSssq() {
        return sssq;
    }

    /**
     * @param sssq
     */
    public void setSssq(String sssq) {
        this.sssq = sssq == null ? null : sssq.trim();
    }

    /**
     * @return SBPC
     */
    public Integer getSbpc() {
        return sbpc;
    }

    /**
     * @param sbpc
     */
    public void setSbpc(Integer sbpc) {
        this.sbpc = sbpc;
    }

    /**
     * @return SBRQ
     */
    public Date getSbrq() {
        return sbrq;
    }

    /**
     * @param sbrq
     */
    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    /**
     * @return SBZT_DM
     */
    public String getSbztDm() {
        return sbztDm;
    }

    /**
     * @param sbztDm
     */
    public void setSbztDm(String sbztDm) {
        this.sbztDm = sbztDm == null ? null : sbztDm.trim();
    }

    /**
     * @return LZHJ
     */
    public String getLzhj() {
        return lzhj;
    }

    /**
     * @param lzhj
     */
    public void setLzhj(String lzhj) {
        this.lzhj = lzhj == null ? null : lzhj.trim();
    }

    /**
     * @return FKRQ
     */
    public Date getFkrq() {
        return fkrq;
    }

    /**
     * @param fkrq
     */
    public void setFkrq(Date fkrq) {
        this.fkrq = fkrq;
    }

    /**
     * @return FKXX
     */
    public String getFkxx() {
        return fkxx;
    }

    /**
     * @param fkxx
     */
    public void setFkxx(String fkxx) {
        this.fkxx = fkxx == null ? null : fkxx.trim();
    }

    /**
     * @return FJSL
     */
    public Integer getFjsl() {
        return fjsl;
    }

    /**
     * @param fjsl
     */
    public void setFjsl(Integer fjsl) {
        this.fjsl = fjsl;
    }

    /**
     * @return QYBJ
     */
    public String getQybj() {
        return qybj;
    }

    /**
     * @param qybj
     */
    public void setQybj(String qybj) {
        this.qybj = qybj == null ? null : qybj.trim();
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

    /**
     * @return CJRQ
     */
    public Date getCjrq() {
        return cjrq;
    }

    /**
     * @param cjrq
     */
    public void setCjrq(Date cjrq) {
        this.cjrq = cjrq;
    }

    /**
     * @return XGRQ
     */
    public Date getXgrq() {
        return xgrq;
    }

    /**
     * @param xgrq
     */
    public void setXgrq(Date xgrq) {
        this.xgrq = xgrq;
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
     * @return TQCS
     */
    public Integer getTqcs() {
        return tqcs;
    }

    /**
     * @param tqcs
     */
    public void setTqcs(Integer tqcs) {
        this.tqcs = tqcs;
    }

    /**
     * @return SBYY
     */
    public String getSbyy() {
        return sbyy;
    }

    /**
     * @param sbyy
     */
    public void setSbyy(String sbyy) {
        this.sbyy = sbyy == null ? null : sbyy.trim();
    }

    /**
     * @return YXJ
     */
    public Integer getYxj() {
        return yxj;
    }

    /**
     * @param yxj
     */
    public void setYxj(Integer yxj) {
        this.yxj = yxj;
    }

    /**
     * @return SBSJ
     */
    public Date getSbsj() {
        return sbsj;
    }

    /**
     * @param sbsj
     */
    public void setSbsj(Date sbsj) {
        this.sbsj = sbsj;
    }

    /**
     * @return TBSJ
     */
    public Date getTbsj() {
        return tbsj;
    }

    /**
     * @param tbsj
     */
    public void setTbsj(Date tbsj) {
        this.tbsj = tbsj;
    }

    /**
     * @return LCSLID
     */
    public String getLcslid() {
        return lcslid;
    }

    /**
     * @param lcslid
     */
    public void setLcslid(String lcslid) {
        this.lcslid = lcslid == null ? null : lcslid.trim();
    }

    /**
     * @return TBCS
     */
    public Integer getTbcs() {
        return tbcs;
    }

    /**
     * @param tbcs
     */
    public void setTbcs(Integer tbcs) {
        this.tbcs = tbcs;
    }

    /**
     * @return SBZL_DM
     */
    public String getSbzlDm() {
        return sbzlDm;
    }

    /**
     * @param sbzlDm
     */
    public void setSbzlDm(String sbzlDm) {
        this.sbzlDm = sbzlDm == null ? null : sbzlDm.trim();
    }

    /**
     * @return SBTYPE
     */
    public String getSbtype() {
        return sbtype;
    }

    /**
     * @param sbtype
     */
    public void setSbtype(String sbtype) {
        this.sbtype = sbtype == null ? null : sbtype.trim();
    }

    /**
     * @return YSBZ
     */
    public String getYsbz() {
        return ysbz;
    }

    /**
     * @param ysbz
     */
    public void setYsbz(String ysbz) {
        this.ysbz = ysbz == null ? null : ysbz.trim();
    }

    /**
     * @return YSTQSJ
     */
    public Date getYstqsj() {
        return ystqsj;
    }

    /**
     * @param ystqsj
     */
    public void setYstqsj(Date ystqsj) {
        this.ystqsj = ystqsj;
    }

    /**
     * @return YSWCSJ
     */
    public Date getYswcsj() {
        return yswcsj;
    }

    /**
     * @param yswcsj
     */
    public void setYswcsj(Date yswcsj) {
        this.yswcsj = yswcsj;
    }

    /**
     * @return YSTQCS
     */
    public Integer getYstqcs() {
        return ystqcs;
    }

    /**
     * @param ystqcs
     */
    public void setYstqcs(Integer ystqcs) {
        this.ystqcs = ystqcs;
    }

    /**
     * @return BWZY
     */
    public String getBwzy() {
        return bwzy;
    }

    /**
     * @param bwzy
     */
    public void setBwzy(String bwzy) {
        this.bwzy = bwzy == null ? null : bwzy.trim();
    }

    /**
     * @return YSJG
     */
    public String getYsjg() {
        return ysjg;
    }

    /**
     * @param ysjg
     */
    public void setYsjg(String ysjg) {
        this.ysjg = ysjg == null ? null : ysjg.trim();
    }

    /**
     * @return SBR
     */
    public String getSbr() {
        return sbr;
    }

    /**
     * @param sbr
     */
    public void setSbr(String sbr) {
        this.sbr = sbr == null ? null : sbr.trim();
    }

    /**
     * @return SBFS
     */
    public String getSbfs() {
        return sbfs;
    }

    /**
     * @param sbfs
     */
    public void setSbfs(String sbfs) {
        this.sbfs = sbfs == null ? null : sbfs.trim();
    }

    /**
     * @return SBCS
     */
    public Integer getSbcs() {
        return sbcs;
    }

    /**
     * @param sbcs
     */
    public void setSbcs(Integer sbcs) {
        this.sbcs = sbcs;
    }

    /**
     * @return ZZSBB
     */
    public String getZzsbb() {
        return zzsbb;
    }

    /**
     * @param zzsbb
     */
    public void setZzsbb(String zzsbb) {
        this.zzsbb = zzsbb == null ? null : zzsbb.trim();
    }

    /**
     * @return SBTMSE
     */
    public BigDecimal getSbtmse() {
        return sbtmse;
    }

    /**
     * @param sbtmse
     */
    public void setSbtmse(BigDecimal sbtmse) {
        this.sbtmse = sbtmse;
    }

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", id=" + id +
                ", uuid=" + uuid +
                ", nsrdzdah=" + nsrdzdah +
                ", sbywbDm=" + sbywbDm +
                ", sssq=" + sssq +
                ", sbpc=" + sbpc +
                ", sbrq=" + sbrq +
                ", sbztDm=" + sbztDm +
                ", lzhj=" + lzhj +
                ", fkrq=" + fkrq +
                ", fkxx=" + fkxx +
                ", fjsl=" + fjsl +
                ", qybj=" + qybj +
                ", bz=" + bz +
                ", cjrq=" + cjrq +
                ", xgrq=" + xgrq +
                ", tqbz=" + tqbz +
                ", tqsj=" + tqsj +
                ", tqcs=" + tqcs +
                ", sbyy=" + sbyy +
                ", yxj=" + yxj +
                ", sbsj=" + sbsj +
                ", tbsj=" + tbsj +
                ", lcslid=" + lcslid +
                ", tbcs=" + tbcs +
                ", sbzlDm=" + sbzlDm +
                ", sbtype=" + sbtype +
                ", ysbz=" + ysbz +
                ", ystqsj=" + ystqsj +
                ", yswcsj=" + yswcsj +
                ", ystqcs=" + ystqcs +
                ", bwzy=" + bwzy +
                ", ysjg=" + ysjg +
                ", sbr=" + sbr +
                ", sbfs=" + sbfs +
                ", sbcs=" + sbcs +
                ", zzsbb=" + zzsbb +
                ", sbtmse=" + sbtmse +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}