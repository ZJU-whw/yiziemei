package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CKTS_SB_MTS_TSJH_GCB")
public class CktsSbMtsJhmxProfile implements Serializable {
    @Id
    @Column(name = "UUID")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private String uuid;

    @Column(name = "LCSLID")
    private String lcslid;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "SBPC")
    private String sbpc;

    @Column(name = "SBXH")
    private String sbxh;

    @Column(name = "GLH")
    private String glh;

    @Column(name = "SZ")
    private String sz;

    @Column(name = "JHPZH")
    private String jhpzh;

    @Column(name = "ZYSPH")
    private String zysph;

    @Column(name = "KPRQ")
    private Date kprq;

    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "SBHGSPMC")
    private String sbhgspmc;

    @Column(name = "HGJLDWMC")
    private String hgjldwmc;

    @Column(name = "SL")
    private BigDecimal sl;

    @Column(name = "JSJE")
    private BigDecimal jsje;

    @Column(name = "ZSSL")
    private BigDecimal zssl;

    @Column(name = "ZSSE")
    private BigDecimal zsse;

    @Column(name = "TSL")
    private BigDecimal tsl;

    @Column(name = "TSE")
    private BigDecimal tse;

    @Column(name = "CKTMSYWLXDMJH")
    private String cktmsywlxdmjh;

    @Column(name = "CKTMSYWLXMCJH")
    private String cktmsywlxmcjh;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "TBRQ_1")
    private Date tbrq1;

    @Column(name = "YUUID")
    private String yuuid;

    @Column(name = "MTSBZ")
    private String mtsbz;

    @Column(name = "CKRQ_1")
    private Date ckrq1;

    @Column(name = "ZHSHCLYJLX_DM")
    private String zhshclyjlxDm;

    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;

    @Column(name = "LRR_DM")
    private String lrrDm;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "XGRQ")
    private Date xgrq;

    @Column(name = "XGR_DM")
    private String xgrDm;

    @Column(name = "SJGSDQ")
    private String sjgsdq;

    @Column(name = "TZHCKSP_DM")
    private String tzhckspDm;

    @Column(name = "SSQ")
    private String ssq;

    @Column(name = "BYTSBZ")
    private String bytsbz;

    @Column(name = "BYBLBZ")
    private String byblbz;

    @Column(name = "GHFNSRSBH_1")
    private String ghfnsrsbh1;

    @Column(name = "CKTMSPZLX_DM")
    private String cktmspzlxDm;

    @Column(name = "CHBZ")
    private String chbz;

    @Column(name = "SJTB_SJ")
    private Date sjtbSj;

    private static final long serialVersionUID = 1L;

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
     * @return SZ
     */
    public String getSz() {
        return sz;
    }

    /**
     * @param sz
     */
    public void setSz(String sz) {
        this.sz = sz == null ? null : sz.trim();
    }

    /**
     * @return JHPZH
     */
    public String getJhpzh() {
        return jhpzh;
    }

    /**
     * @param jhpzh
     */
    public void setJhpzh(String jhpzh) {
        this.jhpzh = jhpzh == null ? null : jhpzh.trim();
    }

    /**
     * @return ZYSPH
     */
    public String getZysph() {
        return zysph;
    }

    /**
     * @param zysph
     */
    public void setZysph(String zysph) {
        this.zysph = zysph == null ? null : zysph.trim();
    }

    /**
     * @return KPRQ
     */
    public Date getKprq() {
        return kprq;
    }

    /**
     * @param kprq
     */
    public void setKprq(Date kprq) {
        this.kprq = kprq;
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
     * @return SL
     */
    public BigDecimal getSl() {
        return sl;
    }

    /**
     * @param sl
     */
    public void setSl(BigDecimal sl) {
        this.sl = sl;
    }

    /**
     * @return JSJE
     */
    public BigDecimal getJsje() {
        return jsje;
    }

    /**
     * @param jsje
     */
    public void setJsje(BigDecimal jsje) {
        this.jsje = jsje;
    }

    /**
     * @return ZSSL
     */
    public BigDecimal getZssl() {
        return zssl;
    }

    /**
     * @param zssl
     */
    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    /**
     * @return ZSSE
     */
    public BigDecimal getZsse() {
        return zsse;
    }

    /**
     * @param zsse
     */
    public void setZsse(BigDecimal zsse) {
        this.zsse = zsse;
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
     * @return TSE
     */
    public BigDecimal getTse() {
        return tse;
    }

    /**
     * @param tse
     */
    public void setTse(BigDecimal tse) {
        this.tse = tse;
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
     * @return TBRQ_1
     */
    public Date getTbrq1() {
        return tbrq1;
    }

    /**
     * @param tbrq1
     */
    public void setTbrq1(Date tbrq1) {
        this.tbrq1 = tbrq1;
    }

    /**
     * @return YUUID
     */
    public String getYuuid() {
        return yuuid;
    }

    /**
     * @param yuuid
     */
    public void setYuuid(String yuuid) {
        this.yuuid = yuuid == null ? null : yuuid.trim();
    }

    /**
     * @return MTSBZ
     */
    public String getMtsbz() {
        return mtsbz;
    }

    /**
     * @param mtsbz
     */
    public void setMtsbz(String mtsbz) {
        this.mtsbz = mtsbz == null ? null : mtsbz.trim();
    }

    /**
     * @return CKRQ_1
     */
    public Date getCkrq1() {
        return ckrq1;
    }

    /**
     * @param ckrq1
     */
    public void setCkrq1(Date ckrq1) {
        this.ckrq1 = ckrq1;
    }

    /**
     * @return ZHSHCLYJLX_DM
     */
    public String getZhshclyjlxDm() {
        return zhshclyjlxDm;
    }

    /**
     * @param zhshclyjlxDm
     */
    public void setZhshclyjlxDm(String zhshclyjlxDm) {
        this.zhshclyjlxDm = zhshclyjlxDm == null ? null : zhshclyjlxDm.trim();
    }

    /**
     * @return TSSWJG_DM_1
     */
    public String getTsswjgDm1() {
        return tsswjgDm1;
    }

    /**
     * @param tsswjgDm1
     */
    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1 == null ? null : tsswjgDm1.trim();
    }

    /**
     * @return LRR_DM
     */
    public String getLrrDm() {
        return lrrDm;
    }

    /**
     * @param lrrDm
     */
    public void setLrrDm(String lrrDm) {
        this.lrrDm = lrrDm == null ? null : lrrDm.trim();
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
     * @return XGR_DM
     */
    public String getXgrDm() {
        return xgrDm;
    }

    /**
     * @param xgrDm
     */
    public void setXgrDm(String xgrDm) {
        this.xgrDm = xgrDm == null ? null : xgrDm.trim();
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
     * @return TZHCKSP_DM
     */
    public String getTzhckspDm() {
        return tzhckspDm;
    }

    /**
     * @param tzhckspDm
     */
    public void setTzhckspDm(String tzhckspDm) {
        this.tzhckspDm = tzhckspDm == null ? null : tzhckspDm.trim();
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
     * @return GHFNSRSBH_1
     */
    public String getGhfnsrsbh1() {
        return ghfnsrsbh1;
    }

    /**
     * @param ghfnsrsbh1
     */
    public void setGhfnsrsbh1(String ghfnsrsbh1) {
        this.ghfnsrsbh1 = ghfnsrsbh1 == null ? null : ghfnsrsbh1.trim();
    }

    /**
     * @return CKTMSPZLX_DM
     */
    public String getCktmspzlxDm() {
        return cktmspzlxDm;
    }

    /**
     * @param cktmspzlxDm
     */
    public void setCktmspzlxDm(String cktmspzlxDm) {
        this.cktmspzlxDm = cktmspzlxDm == null ? null : cktmspzlxDm.trim();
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

    /**
     * @return SJTB_SJ
     */
    public Date getSjtbSj() {
        return sjtbSj;
    }

    /**
     * @param sjtbSj
     */
    public void setSjtbSj(Date sjtbSj) {
        this.sjtbSj = sjtbSj;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", uuid=").append(uuid);
        sb.append(", lcslid=").append(lcslid);
        sb.append(", djxh=").append(djxh);
        sb.append(", sbpc=").append(sbpc);
        sb.append(", sbxh=").append(sbxh);
        sb.append(", glh=").append(glh);
        sb.append(", sz=").append(sz);
        sb.append(", jhpzh=").append(jhpzh);
        sb.append(", zysph=").append(zysph);
        sb.append(", kprq=").append(kprq);
        sb.append(", ckspDm=").append(ckspDm);
        sb.append(", sbhgspmc=").append(sbhgspmc);
        sb.append(", hgjldwmc=").append(hgjldwmc);
        sb.append(", sl=").append(sl);
        sb.append(", jsje=").append(jsje);
        sb.append(", zssl=").append(zssl);
        sb.append(", zsse=").append(zsse);
        sb.append(", tsl=").append(tsl);
        sb.append(", tse=").append(tse);
        sb.append(", cktmsywlxdmjh=").append(cktmsywlxdmjh);
        sb.append(", cktmsywlxmcjh=").append(cktmsywlxmcjh);
        sb.append(", bz=").append(bz);
        sb.append(", tbrq1=").append(tbrq1);
        sb.append(", yuuid=").append(yuuid);
        sb.append(", mtsbz=").append(mtsbz);
        sb.append(", ckrq1=").append(ckrq1);
        sb.append(", zhshclyjlxDm=").append(zhshclyjlxDm);
        sb.append(", tsswjgDm1=").append(tsswjgDm1);
        sb.append(", lrrDm=").append(lrrDm);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", xgrq=").append(xgrq);
        sb.append(", xgrDm=").append(xgrDm);
        sb.append(", sjgsdq=").append(sjgsdq);
        sb.append(", tzhckspDm=").append(tzhckspDm);
        sb.append(", ssq=").append(ssq);
        sb.append(", bytsbz=").append(bytsbz);
        sb.append(", byblbz=").append(byblbz);
        sb.append(", ghfnsrsbh1=").append(ghfnsrsbh1);
        sb.append(", cktmspzlxDm=").append(cktmspzlxDm);
        sb.append(", chbz=").append(chbz);
        sb.append(", sjtbSj=").append(sjtbSj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}