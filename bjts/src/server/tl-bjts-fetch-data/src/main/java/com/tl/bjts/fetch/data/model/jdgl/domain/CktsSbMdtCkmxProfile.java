package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CKTS_SB_MDT_TSSB_GCB")
public class CktsSbMdtCkmxProfile implements Serializable {
    @Id
    @Column(name = "UUID")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "oracle")
    private String uuid;

    @Column(name = "LCSLID")
    private String lcslid;

    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "SSQ")
    private String ssq;

    @Column(name = "SBXH")
    private String sbxh;

    @Column(name = "CKFPH")
    private String ckfph;

    @Column(name = "CKBGDH")
    private String ckbgdh;

    @Column(name = "CKRQ_1")
    private Date ckrq1;

    @Column(name = "DLCKHWZMHM")
    private String dlckhwzmhm;

    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "HGJLDWMC")
    private String hgjldwmc;

    @Column(name = "CKSL")
    private BigDecimal cksl;

    @Column(name = "MYLAJ")
    private BigDecimal mylaj;

    @Column(name = "RMBLAJ")
    private BigDecimal rmblaj;

    @Column(name = "ZSSL")
    private BigDecimal zssl;

    @Column(name = "TSL")
    private BigDecimal tsl;

    @Column(name = "TZHJHFPL")
    private BigDecimal tzhjhfpl;

    @Column(name = "JLJGBSJKLJZCJSJG")
    private BigDecimal jljgbsjkljzcjsjg;

    @Column(name = "GNGJMSYCLJG")
    private BigDecimal gngjmsycljg;

    @Column(name = "MDTSBDMZHDKSE")
    private BigDecimal mdtsbdmzhdkse;

    @Column(name = "MDTSE")
    private BigDecimal mdtse;

    @Column(name = "JLJGSZCH")
    private String jljgszch;

    @Column(name = "CKTMSYWLXDMJH")
    private String cktmsywlxdmjh;

    @Column(name = "CKTMSYWLXMCJH")
    private String cktmsywlxmcjh;

    @Column(name = "CKHTH")
    private String ckhth;

    @Column(name = "BZ")
    private String bz;

    @Column(name = "CJHBZM_DM")
    private String cjhbzmDm;

    @Column(name = "CJZJ")
    private BigDecimal cjzj;

    @Column(name = "CJHBHL")
    private BigDecimal cjhbhl;

    @Column(name = "MYHL")
    private BigDecimal myhl;

    @Column(name = "MDTSNY")
    private String mdtsny;

    @Column(name = "YUUID")
    private String yuuid;

    @Column(name = "LRR_DM")
    private String lrrDm;

    @Column(name = "LRRQ")
    private Date lrrq;

    @Column(name = "XGR_DM")
    private String xgrDm;

    @Column(name = "XGRQ")
    private Date xgrq;

    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;

    @Column(name = "SJGSDQ")
    private String sjgsdq;

    @Column(name = "SBHGSPMC")
    private String sbhgspmc;

    @Column(name = "BYBLBZ")
    private String byblbz;

    @Column(name = "BYTSBZ")
    private String bytsbz;

    @Column(name = "BYTSNY")
    private String bytsny;

    @Column(name = "FLLCCLBZ")
    private String fllcclbz;

    @Column(name = "BYBLYY")
    private String byblyy;

    @Column(name = "ZBBLNY")
    private String zbblny;

    @Column(name = "JSFPL")
    private BigDecimal jsfpl;

    @Column(name = "CHBZ")
    private String chbz;

    @Column(name = "ZHBZ_1")
    private String zhbz1;

    @Column(name = "ZBBLBZ")
    private String zbblbz;

    @Column(name = "ZZJCZBBLZYNY")
    private String zzjczbblzyny;

    @Column(name = "SBSP_DM")
    private String sbspDm;

    @Column(name = "SBSPMC")
    private String sbspmc;

    @Column(name = "BYBLNY")
    private String byblny;

    @Column(name = "GNQYFS_DM")
    private String gnqyfsDm;

    @Column(name = "HGZSRZQYLX_DM")
    private String hgzsrzqylxDm;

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
     * @return DLCKHWZMHM
     */
    public String getDlckhwzmhm() {
        return dlckhwzmhm;
    }

    /**
     * @param dlckhwzmhm
     */
    public void setDlckhwzmhm(String dlckhwzmhm) {
        this.dlckhwzmhm = dlckhwzmhm == null ? null : dlckhwzmhm.trim();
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
     * @return TZHJHFPL
     */
    public BigDecimal getTzhjhfpl() {
        return tzhjhfpl;
    }

    /**
     * @param tzhjhfpl
     */
    public void setTzhjhfpl(BigDecimal tzhjhfpl) {
        this.tzhjhfpl = tzhjhfpl;
    }

    /**
     * @return JLJGBSJKLJZCJSJG
     */
    public BigDecimal getJljgbsjkljzcjsjg() {
        return jljgbsjkljzcjsjg;
    }

    /**
     * @param jljgbsjkljzcjsjg
     */
    public void setJljgbsjkljzcjsjg(BigDecimal jljgbsjkljzcjsjg) {
        this.jljgbsjkljzcjsjg = jljgbsjkljzcjsjg;
    }

    /**
     * @return GNGJMSYCLJG
     */
    public BigDecimal getGngjmsycljg() {
        return gngjmsycljg;
    }

    /**
     * @param gngjmsycljg
     */
    public void setGngjmsycljg(BigDecimal gngjmsycljg) {
        this.gngjmsycljg = gngjmsycljg;
    }

    /**
     * @return MDTSBDMZHDKSE
     */
    public BigDecimal getMdtsbdmzhdkse() {
        return mdtsbdmzhdkse;
    }

    /**
     * @param mdtsbdmzhdkse
     */
    public void setMdtsbdmzhdkse(BigDecimal mdtsbdmzhdkse) {
        this.mdtsbdmzhdkse = mdtsbdmzhdkse;
    }

    /**
     * @return MDTSE
     */
    public BigDecimal getMdtse() {
        return mdtse;
    }

    /**
     * @param mdtse
     */
    public void setMdtse(BigDecimal mdtse) {
        this.mdtse = mdtse;
    }

    /**
     * @return JLJGSZCH
     */
    public String getJljgszch() {
        return jljgszch;
    }

    /**
     * @param jljgszch
     */
    public void setJljgszch(String jljgszch) {
        this.jljgszch = jljgszch == null ? null : jljgszch.trim();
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
     * @return CKHTH
     */
    public String getCkhth() {
        return ckhth;
    }

    /**
     * @param ckhth
     */
    public void setCkhth(String ckhth) {
        this.ckhth = ckhth == null ? null : ckhth.trim();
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
     * @return CJHBZM_DM
     */
    public String getCjhbzmDm() {
        return cjhbzmDm;
    }

    /**
     * @param cjhbzmDm
     */
    public void setCjhbzmDm(String cjhbzmDm) {
        this.cjhbzmDm = cjhbzmDm == null ? null : cjhbzmDm.trim();
    }

    /**
     * @return CJZJ
     */
    public BigDecimal getCjzj() {
        return cjzj;
    }

    /**
     * @param cjzj
     */
    public void setCjzj(BigDecimal cjzj) {
        this.cjzj = cjzj;
    }

    /**
     * @return CJHBHL
     */
    public BigDecimal getCjhbhl() {
        return cjhbhl;
    }

    /**
     * @param cjhbhl
     */
    public void setCjhbhl(BigDecimal cjhbhl) {
        this.cjhbhl = cjhbhl;
    }

    /**
     * @return MYHL
     */
    public BigDecimal getMyhl() {
        return myhl;
    }

    /**
     * @param myhl
     */
    public void setMyhl(BigDecimal myhl) {
        this.myhl = myhl;
    }

    /**
     * @return MDTSNY
     */
    public String getMdtsny() {
        return mdtsny;
    }

    /**
     * @param mdtsny
     */
    public void setMdtsny(String mdtsny) {
        this.mdtsny = mdtsny == null ? null : mdtsny.trim();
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
     * @return BYTSNY
     */
    public String getBytsny() {
        return bytsny;
    }

    /**
     * @param bytsny
     */
    public void setBytsny(String bytsny) {
        this.bytsny = bytsny == null ? null : bytsny.trim();
    }

    /**
     * @return FLLCCLBZ
     */
    public String getFllcclbz() {
        return fllcclbz;
    }

    /**
     * @param fllcclbz
     */
    public void setFllcclbz(String fllcclbz) {
        this.fllcclbz = fllcclbz == null ? null : fllcclbz.trim();
    }

    /**
     * @return BYBLYY
     */
    public String getByblyy() {
        return byblyy;
    }

    /**
     * @param byblyy
     */
    public void setByblyy(String byblyy) {
        this.byblyy = byblyy == null ? null : byblyy.trim();
    }

    /**
     * @return ZBBLNY
     */
    public String getZbblny() {
        return zbblny;
    }

    /**
     * @param zbblny
     */
    public void setZbblny(String zbblny) {
        this.zbblny = zbblny == null ? null : zbblny.trim();
    }

    /**
     * @return JSFPL
     */
    public BigDecimal getJsfpl() {
        return jsfpl;
    }

    /**
     * @param jsfpl
     */
    public void setJsfpl(BigDecimal jsfpl) {
        this.jsfpl = jsfpl;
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
     * @return ZHBZ_1
     */
    public String getZhbz1() {
        return zhbz1;
    }

    /**
     * @param zhbz1
     */
    public void setZhbz1(String zhbz1) {
        this.zhbz1 = zhbz1 == null ? null : zhbz1.trim();
    }

    /**
     * @return ZBBLBZ
     */
    public String getZbblbz() {
        return zbblbz;
    }

    /**
     * @param zbblbz
     */
    public void setZbblbz(String zbblbz) {
        this.zbblbz = zbblbz == null ? null : zbblbz.trim();
    }

    /**
     * @return ZZJCZBBLZYNY
     */
    public String getZzjczbblzyny() {
        return zzjczbblzyny;
    }

    /**
     * @param zzjczbblzyny
     */
    public void setZzjczbblzyny(String zzjczbblzyny) {
        this.zzjczbblzyny = zzjczbblzyny == null ? null : zzjczbblzyny.trim();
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
     * @return BYBLNY
     */
    public String getByblny() {
        return byblny;
    }

    /**
     * @param byblny
     */
    public void setByblny(String byblny) {
        this.byblny = byblny == null ? null : byblny.trim();
    }

    /**
     * @return GNQYFS_DM
     */
    public String getGnqyfsDm() {
        return gnqyfsDm;
    }

    /**
     * @param gnqyfsDm
     */
    public void setGnqyfsDm(String gnqyfsDm) {
        this.gnqyfsDm = gnqyfsDm == null ? null : gnqyfsDm.trim();
    }

    /**
     * @return HGZSRZQYLX_DM
     */
    public String getHgzsrzqylxDm() {
        return hgzsrzqylxDm;
    }

    /**
     * @param hgzsrzqylxDm
     */
    public void setHgzsrzqylxDm(String hgzsrzqylxDm) {
        this.hgzsrzqylxDm = hgzsrzqylxDm == null ? null : hgzsrzqylxDm.trim();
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
        sb.append(", ssq=").append(ssq);
        sb.append(", sbxh=").append(sbxh);
        sb.append(", ckfph=").append(ckfph);
        sb.append(", ckbgdh=").append(ckbgdh);
        sb.append(", ckrq1=").append(ckrq1);
        sb.append(", dlckhwzmhm=").append(dlckhwzmhm);
        sb.append(", ckspDm=").append(ckspDm);
        sb.append(", hgjldwmc=").append(hgjldwmc);
        sb.append(", cksl=").append(cksl);
        sb.append(", mylaj=").append(mylaj);
        sb.append(", rmblaj=").append(rmblaj);
        sb.append(", zssl=").append(zssl);
        sb.append(", tsl=").append(tsl);
        sb.append(", tzhjhfpl=").append(tzhjhfpl);
        sb.append(", jljgbsjkljzcjsjg=").append(jljgbsjkljzcjsjg);
        sb.append(", gngjmsycljg=").append(gngjmsycljg);
        sb.append(", mdtsbdmzhdkse=").append(mdtsbdmzhdkse);
        sb.append(", mdtse=").append(mdtse);
        sb.append(", jljgszch=").append(jljgszch);
        sb.append(", cktmsywlxdmjh=").append(cktmsywlxdmjh);
        sb.append(", cktmsywlxmcjh=").append(cktmsywlxmcjh);
        sb.append(", ckhth=").append(ckhth);
        sb.append(", bz=").append(bz);
        sb.append(", cjhbzmDm=").append(cjhbzmDm);
        sb.append(", cjzj=").append(cjzj);
        sb.append(", cjhbhl=").append(cjhbhl);
        sb.append(", myhl=").append(myhl);
        sb.append(", mdtsny=").append(mdtsny);
        sb.append(", yuuid=").append(yuuid);
        sb.append(", lrrDm=").append(lrrDm);
        sb.append(", lrrq=").append(lrrq);
        sb.append(", xgrDm=").append(xgrDm);
        sb.append(", xgrq=").append(xgrq);
        sb.append(", tsswjgDm1=").append(tsswjgDm1);
        sb.append(", sjgsdq=").append(sjgsdq);
        sb.append(", sbhgspmc=").append(sbhgspmc);
        sb.append(", byblbz=").append(byblbz);
        sb.append(", bytsbz=").append(bytsbz);
        sb.append(", bytsny=").append(bytsny);
        sb.append(", fllcclbz=").append(fllcclbz);
        sb.append(", byblyy=").append(byblyy);
        sb.append(", zbblny=").append(zbblny);
        sb.append(", jsfpl=").append(jsfpl);
        sb.append(", chbz=").append(chbz);
        sb.append(", zhbz1=").append(zhbz1);
        sb.append(", zbblbz=").append(zbblbz);
        sb.append(", zzjczbblzyny=").append(zzjczbblzyny);
        sb.append(", sbspDm=").append(sbspDm);
        sb.append(", sbspmc=").append(sbspmc);
        sb.append(", byblny=").append(byblny);
        sb.append(", gnqyfsDm=").append(gnqyfsDm);
        sb.append(", hgzsrzqylxDm=").append(hgzsrzqylxDm);
        sb.append(", sjtbSj=").append(sjtbSj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}