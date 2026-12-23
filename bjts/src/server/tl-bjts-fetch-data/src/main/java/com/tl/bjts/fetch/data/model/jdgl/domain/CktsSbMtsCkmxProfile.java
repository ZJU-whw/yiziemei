package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CKTS_SB_MTS_TSSB_GCB")
public class CktsSbMtsCkmxProfile implements Serializable {
    @Id
    @Column(name = "UUID")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private String uuid;

    @Column(name = "LCSLID")
    private String lcslid;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "SWJG_ID")
    private String swjgId;

    @Column(name = "SSQ")
    private String ssq;

    @Column(name = "DLZMH")
    private String dlzmh;

    @Column(name = "GLH")
    private String glh;

    @Column(name = "CKBGDH")
    private String ckbgdh;

    @Column(name = "CKRQ_1")
    private Date ckrq1;

    @Column(name = "CKFPH")
    private String ckfph;

    @Column(name = "CKJHJE")
    private BigDecimal ckjhje;

    @Column(name = "CKRQ")
    private Date ckrq;

    @Column(name = "CKSHHXDH")
    private String ckshhxdh;

    @Column(name = "CKSL")
    private BigDecimal cksl;

    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "CKTMSYWLXDMJH")
    private String cktmsywlxdmjh;

    @Column(name = "CKTMSYWLXMCJH")
    private String cktmsywlxmcjh;

    @Column(name = "DZBQBZ")
    private String dzbqbz;

    @Column(name = "GFHHGSPMC")
    private String gfhhgspmc;

    @Column(name = "HGJLDWMC")
    private String hgjldwmc;

    @Column(name = "HGSPMC")
    private String hgspmc;

    @Column(name = "MYGDQSZ_DM")
    private String mygdqszDm;

    @Column(name = "MYLAJ")
    private BigDecimal mylaj;

    @Column(name = "PJDJ")
    private BigDecimal pjdj;

    @Column(name = "RMBLAJ")
    private BigDecimal rmblaj;

    @Column(name = "SBHGSPMC")
    private String sbhgspmc;

    @Column(name = "SBPC")
    private String sbpc;

    @Column(name = "SBSP_DM")
    private String sbspDm;

    @Column(name = "SBSPMC")
    private String sbspmc;

    @Column(name = "SBXH")
    private String sbxh;

    @Column(name = "STSSL")
    private BigDecimal stssl;

    @Column(name = "TBRQ")
    private Date tbrq;

    @Column(name = "TSL")
    private BigDecimal tsl;

    @Column(name = "XFSTSE")
    private BigDecimal xfstse;

    @Column(name = "YXH")
    private String yxh;

    @Column(name = "ZZSTSE")
    private BigDecimal zzstse;

    @Column(name = "BEIZ")
    private String beiz;

    @Column(name = "LRRSWRY_ID")
    private String lrrswryId;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "XGRSWRY_ID")
    private String xgrswryId;

    @Column(name = "XGRQ")
    private Date xgrq;

    @Column(name = "SJGSDQ")
    private String sjgsdq;

    @Column(name = "SJLYXT")
    private String sjlyxt;

    @Column(name = "SJJCPCH")
    private String sjjcpch;

    @Column(name = "SJJCSJ")
    private Date sjjcsj;

    @Column(name = "SJCZLX")
    private String sjczlx;

    @Column(name = "BYTSBZ")
    private String bytsbz;

    @Column(name = "BYBLBZ")
    private String byblbz;

    @Column(name = "JJHWBAQDH")
    private String jjhwbaqdh;

    @Column(name = "CHBZ")
    private String chbz;

    @Column(name = "BZ")
    private String bz;


    @Column(name = "YUUID")
    private String yuuid;

    @Column(name = "TBRQ_1")
    private Date tbrq1;
    @Column(name = "LRR_DM")
    private String lrrDm;

    @Column(name = "XGR_DM")
    private String xgrDm;
    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;

    @Column(name = "SJTB_SJ")
    private Date sjtbSj;

    @Column(name = "GNQYFS_DM")
    private String gnqyfsDm;

    @Column(name = "HGZSRZQYLX_DM")
    private String hgzsrzqylxDm;


    private static final long serialVersionUID = 1L;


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
     * @return SWJG_ID
     */
    public String getSwjgId() {
        return swjgId;
    }

    /**
     * @param swjgId
     */
    public void setSwjgId(String swjgId) {
        this.swjgId = swjgId == null ? null : swjgId.trim();
    }

    /**
     * @return SSQ
     */
    public String getSsq() {
        return ssq;
    }

    /**
     * @param ssq
     */
    public void setSsq(String ssq) {
        this.ssq = ssq == null ? null : ssq.trim();
    }

    /**
     * @return DLZMH
     */
    public String getDlzmh() {
        return dlzmh;
    }

    /**
     * @param dlzmh
     */
    public void setDlzmh(String dlzmh) {
        this.dlzmh = dlzmh == null ? null : dlzmh.trim();
    }

    /**
     * @return GLH
     */
    public String getGlh() {
        return glh;
    }

    /**
     * @param glh
     */
    public void setGlh(String glh) {
        this.glh = glh == null ? null : glh.trim();
    }

    /**
     * @return CKBGDH
     */
    public String getCkbgdh() {
        return ckbgdh;
    }

    /**
     * @param ckbgdh
     */
    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh == null ? null : ckbgdh.trim();
    }

    /**
     * @return CKFPH
     */
    public String getCkfph() {
        return ckfph;
    }

    /**
     * @param ckfph
     */
    public void setCkfph(String ckfph) {
        this.ckfph = ckfph == null ? null : ckfph.trim();
    }

    /**
     * @return CKJHJE
     */
    public BigDecimal getCkjhje() {
        return ckjhje;
    }

    /**
     * @param ckjhje
     */
    public void setCkjhje(BigDecimal ckjhje) {
        this.ckjhje = ckjhje;
    }

    /**
     * @return CKRQ
     */
    public Date getCkrq() {
        return ckrq;
    }

    /**
     * @param ckrq
     */
    public void setCkrq(Date ckrq) {
        this.ckrq = ckrq;
    }

    /**
     * @return CKSHHXDH
     */
    public String getCkshhxdh() {
        return ckshhxdh;
    }

    /**
     * @param ckshhxdh
     */
    public void setCkshhxdh(String ckshhxdh) {
        this.ckshhxdh = ckshhxdh == null ? null : ckshhxdh.trim();
    }

    /**
     * @return CKSL
     */
    public BigDecimal getCksl() {
        return cksl;
    }

    /**
     * @param cksl
     */
    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    /**
     * @return CKSP_DM
     */
    public String getCkspDm() {
        return ckspDm;
    }

    /**
     * @param ckspDm
     */
    public void setCkspDm(String ckspDm) {
        this.ckspDm = ckspDm == null ? null : ckspDm.trim();
    }

    /**
     * @return CKTMSYWLXDMJH
     */
    public String getCktmsywlxdmjh() {
        return cktmsywlxdmjh;
    }

    /**
     * @param cktmsywlxdmjh
     */
    public void setCktmsywlxdmjh(String cktmsywlxdmjh) {
        this.cktmsywlxdmjh = cktmsywlxdmjh == null ? null : cktmsywlxdmjh.trim();
    }

    /**
     * @return CKTMSYWLXMCJH
     */
    public String getCktmsywlxmcjh() {
        return cktmsywlxmcjh;
    }

    /**
     * @param cktmsywlxmcjh
     */
    public void setCktmsywlxmcjh(String cktmsywlxmcjh) {
        this.cktmsywlxmcjh = cktmsywlxmcjh == null ? null : cktmsywlxmcjh.trim();
    }

    /**
     * @return DZBQBZ
     */
    public String getDzbqbz() {
        return dzbqbz;
    }

    /**
     * @param dzbqbz
     */
    public void setDzbqbz(String dzbqbz) {
        this.dzbqbz = dzbqbz == null ? null : dzbqbz.trim();
    }

    /**
     * @return GFHHGSPMC
     */
    public String getGfhhgspmc() {
        return gfhhgspmc;
    }

    /**
     * @param gfhhgspmc
     */
    public void setGfhhgspmc(String gfhhgspmc) {
        this.gfhhgspmc = gfhhgspmc == null ? null : gfhhgspmc.trim();
    }

    /**
     * @return HGJLDWMC
     */
    public String getHgjldwmc() {
        return hgjldwmc;
    }

    /**
     * @param hgjldwmc
     */
    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc == null ? null : hgjldwmc.trim();
    }

    /**
     * @return HGSPMC
     */
    public String getHgspmc() {
        return hgspmc;
    }

    /**
     * @param hgspmc
     */
    public void setHgspmc(String hgspmc) {
        this.hgspmc = hgspmc == null ? null : hgspmc.trim();
    }

    /**
     * @return MYGDQSZ_DM
     */
    public String getMygdqszDm() {
        return mygdqszDm;
    }

    /**
     * @param mygdqszDm
     */
    public void setMygdqszDm(String mygdqszDm) {
        this.mygdqszDm = mygdqszDm == null ? null : mygdqszDm.trim();
    }

    /**
     * @return MYLAJ
     */
    public BigDecimal getMylaj() {
        return mylaj;
    }

    /**
     * @param mylaj
     */
    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    /**
     * @return PJDJ
     */
    public BigDecimal getPjdj() {
        return pjdj;
    }

    /**
     * @param pjdj
     */
    public void setPjdj(BigDecimal pjdj) {
        this.pjdj = pjdj;
    }

    /**
     * @return RMBLAJ
     */
    public BigDecimal getRmblaj() {
        return rmblaj;
    }

    /**
     * @param rmblaj
     */
    public void setRmblaj(BigDecimal rmblaj) {
        this.rmblaj = rmblaj;
    }

    /**
     * @return SBHGSPMC
     */
    public String getSbhgspmc() {
        return sbhgspmc;
    }

    /**
     * @param sbhgspmc
     */
    public void setSbhgspmc(String sbhgspmc) {
        this.sbhgspmc = sbhgspmc == null ? null : sbhgspmc.trim();
    }

    /**
     * @return SBPC
     */
    public String getSbpc() {
        return sbpc;
    }

    /**
     * @param sbpc
     */
    public void setSbpc(String sbpc) {
        this.sbpc = sbpc == null ? null : sbpc.trim();
    }

    /**
     * @return SBSP_DM
     */
    public String getSbspDm() {
        return sbspDm;
    }

    /**
     * @param sbspDm
     */
    public void setSbspDm(String sbspDm) {
        this.sbspDm = sbspDm == null ? null : sbspDm.trim();
    }

    /**
     * @return SBSPMC
     */
    public String getSbspmc() {
        return sbspmc;
    }

    /**
     * @param sbspmc
     */
    public void setSbspmc(String sbspmc) {
        this.sbspmc = sbspmc == null ? null : sbspmc.trim();
    }

    /**
     * @return SBXH
     */
    public String getSbxh() {
        return sbxh;
    }

    /**
     * @param sbxh
     */
    public void setSbxh(String sbxh) {
        this.sbxh = sbxh == null ? null : sbxh.trim();
    }

    /**
     * @return STSSL
     */
    public BigDecimal getStssl() {
        return stssl;
    }

    /**
     * @param stssl
     */
    public void setStssl(BigDecimal stssl) {
        this.stssl = stssl;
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
     * @return TSL
     */
    public BigDecimal getTsl() {
        return tsl;
    }

    /**
     * @param tsl
     */
    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    /**
     * @return XFSTSE
     */
    public BigDecimal getXfstse() {
        return xfstse;
    }

    /**
     * @param xfstse
     */
    public void setXfstse(BigDecimal xfstse) {
        this.xfstse = xfstse;
    }

    /**
     * @return YXH
     */
    public String getYxh() {
        return yxh;
    }

    public String getTsswjgDm1() {
        return tsswjgDm1;
    }

    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1;
    }

    /**
     * @param yxh
     */
    public void setYxh(String yxh) {
        this.yxh = yxh == null ? null : yxh.trim();
    }

    /**
     * @return ZZSTSE
     */
    public BigDecimal getZzstse() {
        return zzstse;
    }

    /**
     * @param zzstse
     */
    public void setZzstse(BigDecimal zzstse) {
        this.zzstse = zzstse;
    }

    /**
     * @return BEIZ
     */
    public String getBeiz() {
        return beiz;
    }

    /**
     * @param beiz
     */
    public void setBeiz(String beiz) {
        this.beiz = beiz == null ? null : beiz.trim();
    }

    /**
     * @return LRRSWRY_ID
     */
    public String getLrrswryId() {
        return lrrswryId;
    }

    /**
     * @param lrrswryId
     */
    public void setLrrswryId(String lrrswryId) {
        this.lrrswryId = lrrswryId == null ? null : lrrswryId.trim();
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
     * @return XGRSWRY_ID
     */
    public String getXgrswryId() {
        return xgrswryId;
    }

    /**
     * @param xgrswryId
     */
    public void setXgrswryId(String xgrswryId) {
        this.xgrswryId = xgrswryId == null ? null : xgrswryId.trim();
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
     * @return SJGSDQ
     */
    public String getSjgsdq() {
        return sjgsdq;
    }

    /**
     * @param sjgsdq
     */
    public void setSjgsdq(String sjgsdq) {
        this.sjgsdq = sjgsdq == null ? null : sjgsdq.trim();
    }

    /**
     * @return SJLYXT
     */
    public String getSjlyxt() {
        return sjlyxt;
    }

    /**
     * @param sjlyxt
     */
    public void setSjlyxt(String sjlyxt) {
        this.sjlyxt = sjlyxt == null ? null : sjlyxt.trim();
    }

    /**
     * @return SJJCPCH
     */
    public String getSjjcpch() {
        return sjjcpch;
    }

    /**
     * @param sjjcpch
     */
    public void setSjjcpch(String sjjcpch) {
        this.sjjcpch = sjjcpch == null ? null : sjjcpch.trim();
    }

    /**
     * @return SJJCSJ
     */
    public Date getSjjcsj() {
        return sjjcsj;
    }

    /**
     * @param sjjcsj
     */
    public void setSjjcsj(Date sjjcsj) {
        this.sjjcsj = sjjcsj;
    }

    /**
     * @return SJCZLX
     */
    public String getSjczlx() {
        return sjczlx;
    }

    /**
     * @param sjczlx
     */
    public void setSjczlx(String sjczlx) {
        this.sjczlx = sjczlx == null ? null : sjczlx.trim();
    }

    /**
     * @return BYTSBZ
     */
    public String getBytsbz() {
        return bytsbz;
    }

    /**
     * @param bytsbz
     */
    public void setBytsbz(String bytsbz) {
        this.bytsbz = bytsbz == null ? null : bytsbz.trim();
    }

    /**
     * @return BYBLBZ
     */
    public String getByblbz() {
        return byblbz;
    }

    /**
     * @param byblbz
     */
    public void setByblbz(String byblbz) {
        this.byblbz = byblbz == null ? null : byblbz.trim();
    }

    /**
     * @return JJHWBAQDH
     */
    public String getJjhwbaqdh() {
        return jjhwbaqdh;
    }

    /**
     * @param jjhwbaqdh
     */
    public void setJjhwbaqdh(String jjhwbaqdh) {
        this.jjhwbaqdh = jjhwbaqdh == null ? null : jjhwbaqdh.trim();
    }

    /**
     * @return CHBZ
     */
    public String getChbz() {
        return chbz;
    }

    /**
     * @param chbz
     */
    public void setChbz(String chbz) {
        this.chbz = chbz == null ? null : chbz.trim();
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public BigDecimal getDjxh() {
        return djxh;
    }

    public void setDjxh(BigDecimal djxh) {
        this.djxh = djxh;
    }

    public Date getCkrq1() {
        return ckrq1;
    }

    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    public String getBz() {
        return bz;
    }

    public void setBz(String bz) {
        this.bz = bz;
    }

    public String getYuuid() {
        return yuuid;
    }

    public void setYuuid(String yuuid) {
        this.yuuid = yuuid;
    }

    public Date getTbrq1() {
        return tbrq1;
    }

    public void setTbrq1(Date tbrq1) {
        this.tbrq1 = tbrq1;
    }

    public String getLrrDm() {
        return lrrDm;
    }

    public void setLrrDm(String lrrDm) {
        this.lrrDm = lrrDm;
    }

    public String getXgrDm() {
        return xgrDm;
    }

    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm;
    }

    public Date getSjtbSj() {
        return sjtbSj;
    }

    public void setSjtbSj(Date sjtbSj) {
        this.sjtbSj = sjtbSj;
    }

    public String getGnqyfsDm() {
        return gnqyfsDm;
    }

    public void setGnqyfsDm(String gnqyfsDm) {
        this.gnqyfsDm = gnqyfsDm;
    }

    public String getHgzsrzqylxDm() {
        return hgzsrzqylxDm;
    }

    public void setHgzsrzqylxDm(String hgzsrzqylxDm) {
        this.hgzsrzqylxDm = hgzsrzqylxDm;
    }

    @Override
    public String toString() {
        return "CktsSbMtsCkmxProfile{" +
                "uuid='" + uuid + '\'' +
                ", lcslid='" + lcslid + '\'' +
                ", djxh=" + djxh +
                ", swjgId='" + swjgId + '\'' +
                ", ssq='" + ssq + '\'' +
                ", dlzmh='" + dlzmh + '\'' +
                ", glh='" + glh + '\'' +
                ", ckbgdh='" + ckbgdh + '\'' +
                ", ckrq1=" + ckrq1 +
                ", ckfph='" + ckfph + '\'' +
                ", ckjhje=" + ckjhje +
                ", ckrq=" + ckrq +
                ", ckshhxdh='" + ckshhxdh + '\'' +
                ", cksl=" + cksl +
                ", ckspDm='" + ckspDm + '\'' +
                ", cktmsywlxdmjh='" + cktmsywlxdmjh + '\'' +
                ", cktmsywlxmcjh='" + cktmsywlxmcjh + '\'' +
                ", dzbqbz='" + dzbqbz + '\'' +
                ", gfhhgspmc='" + gfhhgspmc + '\'' +
                ", hgjldwmc='" + hgjldwmc + '\'' +
                ", hgspmc='" + hgspmc + '\'' +
                ", mygdqszDm='" + mygdqszDm + '\'' +
                ", mylaj=" + mylaj +
                ", pjdj=" + pjdj +
                ", rmblaj=" + rmblaj +
                ", sbhgspmc='" + sbhgspmc + '\'' +
                ", sbpc='" + sbpc + '\'' +
                ", sbspDm='" + sbspDm + '\'' +
                ", sbspmc='" + sbspmc + '\'' +
                ", sbxh='" + sbxh + '\'' +
                ", stssl=" + stssl +
                ", tbrq=" + tbrq +
                ", tsl=" + tsl +
                ", xfstse=" + xfstse +
                ", yxh='" + yxh + '\'' +
                ", zzstse=" + zzstse +
                ", beiz='" + beiz + '\'' +
                ", lrrswryId='" + lrrswryId + '\'' +
                ", lrrq=" + lrrq +
                ", xgrswryId='" + xgrswryId + '\'' +
                ", xgrq=" + xgrq +
                ", sjgsdq='" + sjgsdq + '\'' +
                ", sjlyxt='" + sjlyxt + '\'' +
                ", sjjcpch='" + sjjcpch + '\'' +
                ", sjjcsj=" + sjjcsj +
                ", sjczlx='" + sjczlx + '\'' +
                ", bytsbz='" + bytsbz + '\'' +
                ", byblbz='" + byblbz + '\'' +
                ", jjhwbaqdh='" + jjhwbaqdh + '\'' +
                ", chbz='" + chbz + '\'' +
                ", bz='" + bz + '\'' +
                ", yuuid='" + yuuid + '\'' +
                ", tbrq1=" + tbrq1 +
                ", lrrDm='" + lrrDm + '\'' +
                ", xgrDm='" + xgrDm + '\'' +
                ", sjtbSj=" + sjtbSj +
                ", gnqyfsDm='" + gnqyfsDm + '\'' +
                ", hgzsrzqylxDm='" + hgzsrzqylxDm + '\'' +
                ", sjtbSj=" + sjtbSj +
                '}';
    }
}