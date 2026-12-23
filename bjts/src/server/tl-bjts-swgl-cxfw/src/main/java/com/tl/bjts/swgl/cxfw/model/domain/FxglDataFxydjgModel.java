package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FXGL_DATA_FXYDJG")
public class FxglDataFxydjgModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "TSSWJG_DM")
    private String tsswjgDm;

    @Column(name = "TBR")
    private String tbr;

    @Column(name = "TBRQ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date tbrq;

    @Column(name = "SSNY")
    private String ssny;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "SHXYNO")
    private String shxyno;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Dict("fxly")
    @Column(name = "FXRWLY_DM")
    private String fxrwlyDm;

    @Column(name = "RWFXQJ_MYCKE")
    private BigDecimal rwfxqjMycke;

    @Column(name = "RWFXQJ_SBMYCKE")
    private BigDecimal rwfxqjSbmycke;

    @Column(name = "RWFXQJ_BLTSE")
    private BigDecimal rwfxqjBltse;

    @Column(name = "FXYDCS_JH")
    private String fxydcsJh;

    @Column(name = "BYTS")
    private BigDecimal byts;

    @Column(name = "YZHTS")
    private BigDecimal yzhts;

    @Column(name = "STNXZS")
    private BigDecimal stnxzs;

    @Column(name = "ZHTS")
    private BigDecimal zhts;

    @Column(name = "JXSEZC")
    private BigDecimal jxsezc;

    @Column(name = "YBJZZS")
    private BigDecimal ybjzzs;

    @Column(name = "YBJSDS")
    private BigDecimal ybjsds;

    @Column(name = "YBJQTSZ")
    private BigDecimal ybjqtsz;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "TSSWJG_MC")
    private String tsswjgMc;

    @Column(name = "SPDM2MC")
    private String spdm2mc;

    @Column(name = "BYTSCKE")
    private BigDecimal bytscke;

    @Column(name = "YZHTSCDFS")
    private BigDecimal yzhtscdfs;

    @Column(name = "PSCKE")
    private BigDecimal pscke;

    @Column(name = "PSTSE")
    private BigDecimal pstse;

    @Column(name = "PSZHTSE")
    private BigDecimal pszhtse;

    @Dict("sf_str")
    @Column(name = "SFYSJC")
    private String sfysjc;

    @Column(name = "JCPSCKE")
    private BigDecimal jcpscke;

    @Column(name = "JCPSTSE")
    private BigDecimal jcpstse;

    @Column(name = "JCQRPSTSE")
    private BigDecimal jcqrpstse;

    @Column(name = "JCRKTSE")
    private BigDecimal jcrktse;

    @Column(name = "JCZHTSE")
    private BigDecimal jczhtse;

    @Dict("sf_str")
    @Column(name = "SFYSGA")
    private String sfysga;

    @Column(name = "FXYDYRKJE")
    private BigDecimal fxydyrkje;

    @Column(name = "FXYDRKJE")
    private BigDecimal fxydrkje;

    @Column(name = "RWYQSJ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date rwyqsj;

    @Column(name = "RWWCSJ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date rwwcsj;

    @Column(name = "FXRWPCMC")
    private String fxrwpcmc;

    @Column(name = "QYLX")
    private String qylx;

    @Column(name = "YBJSDS2")
    private BigDecimal ybjsds2;

    @Dict("sf_num")
    @Column(name = "SFHCYWT")
    private String sfhcywt;

    private static final long serialVersionUID = 1L;

    public String getSfhcywt() {
        return this.sfhcywt;

    }

    public void setSfhcywt(String sfhcywt) {
        this.sfhcywt = sfhcywt;
    }

    public String getFxrwpcmc() {
        return this.fxrwpcmc;

    }

    public void setFxrwpcmc(String fxrwpcmc) {
        this.fxrwpcmc = fxrwpcmc;
    }

    public String getQylx() {
        return this.qylx;

    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public BigDecimal getYbjsds2() {
        return this.ybjsds2;

    }

    public void setYbjsds2(BigDecimal ybjsds2) {
        this.ybjsds2 = ybjsds2;
    }

    /**
     * @return ID
     */
    public BigDecimal getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(BigDecimal id) {
        this.id = id;
    }

    /**
     * @return TSSWJG_DM
     */
    public String getTsswjgDm() {
        return tsswjgDm;
    }

    /**
     * @param tsswjgDm
     */
    public void setTsswjgDm(String tsswjgDm) {
        this.tsswjgDm = tsswjgDm == null ? null : tsswjgDm.trim();
    }

    /**
     * @return TBR
     */
    public String getTbr() {
        return tbr;
    }

    /**
     * @param tbr
     */
    public void setTbr(String tbr) {
        this.tbr = tbr == null ? null : tbr.trim();
    }

    /**
     * @return TBRQ
     */
    public Date getTbrq() {
        return tbrq;
    }

    /**
     * @param tbrq
     */
    public void setTbrq(Date tbrq) {
        this.tbrq = tbrq;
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
     * @return SHXYNO
     */
    public String getShxyno() {
        return shxyno;
    }

    /**
     * @param shxyno
     */
    public void setShxyno(String shxyno) {
        this.shxyno = shxyno == null ? null : shxyno.trim();
    }

    /**
     * @return NSRMC
     */
    public String getNsrmc() {
        return nsrmc;
    }

    /**
     * @param nsrmc
     */
    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc == null ? null : nsrmc.trim();
    }

    /**
     * @return FXRWLY_DM
     */
    public String getFxrwlyDm() {
        return fxrwlyDm;
    }

    /**
     * @param fxrwlyDm
     */
    public void setFxrwlyDm(String fxrwlyDm) {
        this.fxrwlyDm = fxrwlyDm == null ? null : fxrwlyDm.trim();
    }

    /**
     * @return RWFXQJ_MYCKE
     */
    public BigDecimal getRwfxqjMycke() {
        return rwfxqjMycke;
    }

    /**
     * @param rwfxqjMycke
     */
    public void setRwfxqjMycke(BigDecimal rwfxqjMycke) {
        this.rwfxqjMycke = rwfxqjMycke;
    }

    /**
     * @return RWFXQJ_SBMYCKE
     */
    public BigDecimal getRwfxqjSbmycke() {
        return rwfxqjSbmycke;
    }

    /**
     * @param rwfxqjSbmycke
     */
    public void setRwfxqjSbmycke(BigDecimal rwfxqjSbmycke) {
        this.rwfxqjSbmycke = rwfxqjSbmycke;
    }

    /**
     * @return RWFXQJ_BLTSE
     */
    public BigDecimal getRwfxqjBltse() {
        return rwfxqjBltse;
    }

    /**
     * @param rwfxqjBltse
     */
    public void setRwfxqjBltse(BigDecimal rwfxqjBltse) {
        this.rwfxqjBltse = rwfxqjBltse;
    }

    /**
     * @return FXYDCS_JH
     */
    public String getFxydcsJh() {
        return fxydcsJh;
    }

    /**
     * @param fxydcsJh
     */
    public void setFxydcsJh(String fxydcsJh) {
        this.fxydcsJh = fxydcsJh == null ? null : fxydcsJh.trim();
    }

    /**
     * @return BYTS
     */
    public BigDecimal getByts() {
        return byts;
    }

    /**
     * @param byts
     */
    public void setByts(BigDecimal byts) {
        this.byts = byts;
    }

    /**
     * @return YZHTS
     */
    public BigDecimal getYzhts() {
        return yzhts;
    }

    /**
     * @param yzhts
     */
    public void setYzhts(BigDecimal yzhts) {
        this.yzhts = yzhts;
    }

    /**
     * @return STNXZS
     */
    public BigDecimal getStnxzs() {
        return stnxzs;
    }

    /**
     * @param stnxzs
     */
    public void setStnxzs(BigDecimal stnxzs) {
        this.stnxzs = stnxzs;
    }

    /**
     * @return ZHTS
     */
    public BigDecimal getZhts() {
        return zhts;
    }

    /**
     * @param zhts
     */
    public void setZhts(BigDecimal zhts) {
        this.zhts = zhts;
    }

    /**
     * @return JXSEZC
     */
    public BigDecimal getJxsezc() {
        return jxsezc;
    }

    /**
     * @param jxsezc
     */
    public void setJxsezc(BigDecimal jxsezc) {
        this.jxsezc = jxsezc;
    }

    /**
     * @return YBJZZS
     */
    public BigDecimal getYbjzzs() {
        return ybjzzs;
    }

    /**
     * @param ybjzzs
     */
    public void setYbjzzs(BigDecimal ybjzzs) {
        this.ybjzzs = ybjzzs;
    }

    /**
     * @return YBJSDS
     */
    public BigDecimal getYbjsds() {
        return ybjsds;
    }

    /**
     * @param ybjsds
     */
    public void setYbjsds(BigDecimal ybjsds) {
        this.ybjsds = ybjsds;
    }

    /**
     * @return YBJQTSZ
     */
    public BigDecimal getYbjqtsz() {
        return ybjqtsz;
    }

    /**
     * @param ybjqtsz
     */
    public void setYbjqtsz(BigDecimal ybjqtsz) {
        this.ybjqtsz = ybjqtsz;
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
     * @return TSSWJG_MC
     */
    public String getTsswjgMc() {
        return tsswjgMc;
    }

    /**
     * @param tsswjgMc
     */
    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc == null ? null : tsswjgMc.trim();
    }

    /**
     * @return SPDM2MC
     */
    public String getSpdm2mc() {
        return spdm2mc;
    }

    /**
     * @param spdm2mc
     */
    public void setSpdm2mc(String spdm2mc) {
        this.spdm2mc = spdm2mc == null ? null : spdm2mc.trim();
    }

    /**
     * @return BYTSCKE
     */
    public BigDecimal getBytscke() {
        return bytscke;
    }

    /**
     * @param bytscke
     */
    public void setBytscke(BigDecimal bytscke) {
        this.bytscke = bytscke;
    }

    /**
     * @return YZHTSCDFS
     */
    public BigDecimal getYzhtscdfs() {
        return yzhtscdfs;
    }

    /**
     * @param yzhtscdfs
     */
    public void setYzhtscdfs(BigDecimal yzhtscdfs) {
        this.yzhtscdfs = yzhtscdfs;
    }

    /**
     * @return PSCKE
     */
    public BigDecimal getPscke() {
        return pscke;
    }

    /**
     * @param pscke
     */
    public void setPscke(BigDecimal pscke) {
        this.pscke = pscke;
    }

    /**
     * @return PSTSE
     */
    public BigDecimal getPstse() {
        return pstse;
    }

    /**
     * @param pstse
     */
    public void setPstse(BigDecimal pstse) {
        this.pstse = pstse;
    }

    /**
     * @return PSZHTSE
     */
    public BigDecimal getPszhtse() {
        return pszhtse;
    }

    /**
     * @param pszhtse
     */
    public void setPszhtse(BigDecimal pszhtse) {
        this.pszhtse = pszhtse;
    }

    /**
     * @return SFYSJC
     */
    public String getSfysjc() {
        return sfysjc;
    }

    /**
     * @param sfysjc
     */
    public void setSfysjc(String sfysjc) {
        this.sfysjc = sfysjc == null ? null : sfysjc.trim();
    }

    /**
     * @return JCPSCKE
     */
    public BigDecimal getJcpscke() {
        return jcpscke;
    }

    /**
     * @param jcpscke
     */
    public void setJcpscke(BigDecimal jcpscke) {
        this.jcpscke = jcpscke;
    }

    /**
     * @return JCPSTSE
     */
    public BigDecimal getJcpstse() {
        return jcpstse;
    }

    /**
     * @param jcpstse
     */
    public void setJcpstse(BigDecimal jcpstse) {
        this.jcpstse = jcpstse;
    }

    /**
     * @return JCQRPSTSE
     */
    public BigDecimal getJcqrpstse() {
        return jcqrpstse;
    }

    /**
     * @param jcqrpstse
     */
    public void setJcqrpstse(BigDecimal jcqrpstse) {
        this.jcqrpstse = jcqrpstse;
    }

    /**
     * @return JCRKTSE
     */
    public BigDecimal getJcrktse() {
        return jcrktse;
    }

    /**
     * @param jcrktse
     */
    public void setJcrktse(BigDecimal jcrktse) {
        this.jcrktse = jcrktse;
    }

    /**
     * @return JCZHTSE
     */
    public BigDecimal getJczhtse() {
        return jczhtse;
    }

    /**
     * @param jczhtse
     */
    public void setJczhtse(BigDecimal jczhtse) {
        this.jczhtse = jczhtse;
    }

    /**
     * @return SFYSGA
     */
    public String getSfysga() {
        return sfysga;
    }

    /**
     * @param sfysga
     */
    public void setSfysga(String sfysga) {
        this.sfysga = sfysga == null ? null : sfysga.trim();
    }

    /**
     * @return FXYDYRKJE
     */
    public BigDecimal getFxydyrkje() {
        return fxydyrkje;
    }

    /**
     * @param fxydyrkje
     */
    public void setFxydyrkje(BigDecimal fxydyrkje) {
        this.fxydyrkje = fxydyrkje;
    }

    /**
     * @return FXYDRKJE
     */
    public BigDecimal getFxydrkje() {
        return fxydrkje;
    }

    /**
     * @param fxydrkje
     */
    public void setFxydrkje(BigDecimal fxydrkje) {
        this.fxydrkje = fxydrkje;
    }

    /**
     * @return RWYQSJ
     */
    public Date getRwyqsj() {
        return rwyqsj;
    }

    /**
     * @param rwyqsj
     */
    public void setRwyqsj(Date rwyqsj) {
        this.rwyqsj = rwyqsj;
    }

    /**
     * @return RWWCSJ
     */
    public Date getRwwcsj() {
        return rwwcsj;
    }

    /**
     * @param rwwcsj
     */
    public void setRwwcsj(Date rwwcsj) {
        this.rwwcsj = rwwcsj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", tsswjgDm=").append(tsswjgDm);
        sb.append(", tbr=").append(tbr);
        sb.append(", tbrq=").append(tbrq);
        sb.append(", ssny=").append(ssny);
        sb.append(", djxh=").append(djxh);
        sb.append(", shxyno=").append(shxyno);
        sb.append(", nsrmc=").append(nsrmc);
        sb.append(", fxrwlyDm=").append(fxrwlyDm);
        sb.append(", rwfxqjMycke=").append(rwfxqjMycke);
        sb.append(", rwfxqjSbmycke=").append(rwfxqjSbmycke);
        sb.append(", rwfxqjBltse=").append(rwfxqjBltse);
        sb.append(", fxydcsJh=").append(fxydcsJh);
        sb.append(", byts=").append(byts);
        sb.append(", yzhts=").append(yzhts);
        sb.append(", stnxzs=").append(stnxzs);
        sb.append(", zhts=").append(zhts);
        sb.append(", jxsezc=").append(jxsezc);
        sb.append(", ybjzzs=").append(ybjzzs);
        sb.append(", ybjsds=").append(ybjsds);
        sb.append(", ybjqtsz=").append(ybjqtsz);
        sb.append(", bz=").append(bz);
        sb.append(", tsswjgMc=").append(tsswjgMc);
        sb.append(", spdm2mc=").append(spdm2mc);
        sb.append(", bytscke=").append(bytscke);
        sb.append(", yzhtscdfs=").append(yzhtscdfs);
        sb.append(", pscke=").append(pscke);
        sb.append(", pstse=").append(pstse);
        sb.append(", pszhtse=").append(pszhtse);
        sb.append(", sfysjc=").append(sfysjc);
        sb.append(", jcpscke=").append(jcpscke);
        sb.append(", jcpstse=").append(jcpstse);
        sb.append(", jcqrpstse=").append(jcqrpstse);
        sb.append(", jcrktse=").append(jcrktse);
        sb.append(", jczhtse=").append(jczhtse);
        sb.append(", sfysga=").append(sfysga);
        sb.append(", fxydyrkje=").append(fxydyrkje);
        sb.append(", fxydrkje=").append(fxydrkje);
        sb.append(", rwyqsj=").append(rwyqsj);
        sb.append(", rwwcsj=").append(rwwcsj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}