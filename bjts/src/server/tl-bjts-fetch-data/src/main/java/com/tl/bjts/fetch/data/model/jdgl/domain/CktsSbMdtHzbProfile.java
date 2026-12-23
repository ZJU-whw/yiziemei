package com.tl.bjts.fetch.data.model.jdgl.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "CKTS_SB_MDT_SBHZ_JGB")
public class CktsSbMdtHzbProfile implements Serializable {
    /**
     *  汇总类型
     */
    private String hzlx;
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

    @Column(name = "BNLJCKHWBDMZHDKSE")
    private BigDecimal bnljckhwbdmzhdkse;

    @Column(name = "BNLJCKHWMDTSE")
    private BigDecimal bnljckhwmdtse;

    @Column(name = "BNLJCKHWXSEMY")
    private BigDecimal bnljckhwxsemy;

    @Column(name = "BNLJJLJGHXYTZBDMZHDKSE")
    private BigDecimal bnljjljghxytzbdmzhdkse;

    @Column(name = "BNLJJLJGHXYTZMDTSE")
    private BigDecimal bnljjljghxytzmdtse;

    @Column(name = "BNLJMDSE")
    private BigDecimal bnljmdse;

    @Column(name = "BNLJMDTCKXSEMY")
    private BigDecimal bnljmdtckxsemy;

    @Column(name = "BNLJMDTCKXSERMB")
    private BigDecimal bnljmdtckxsermb;

    @Column(name = "BNLJMDTSBDMZHDKSE")
    private BigDecimal bnljmdtsbdmzhdkse;

    @Column(name = "BNLJMDTSBDMZHDKSEHJ")
    private BigDecimal bnljmdtsbdmzhdksehj;

    @Column(name = "BNLJMDTSE")
    private BigDecimal bnljmdtse;

    @Column(name = "BNLJMDTSEHJ")
    private BigDecimal bnljmdtsehj;

    @Column(name = "BNLJYSFWBDMZHDKSE")
    private BigDecimal bnljysfwbdmzhdkse;

    @Column(name = "BNLJYSFWMDTSE")
    private BigDecimal bnljysfwmdtse;

    @Column(name = "BNLJYSFWXSEMY")
    private BigDecimal bnljysfwxsemy;

    @Column(name = "BNLJYTSE")
    private BigDecimal bnljytse;

    @Column(name = "CKHWBDMZHDKSE")
    private BigDecimal ckhwbdmzhdkse;

    @Column(name = "CKHWMDTSE")
    private BigDecimal ckhwmdtse;

    @Column(name = "CKHWXSEMY")
    private BigDecimal ckhwxsemy;

    @Column(name = "CKXSEMY")
    private BigDecimal ckxsemy;

    @Column(name = "CKXSERMB")
    private BigDecimal ckxsermb;

    @Column(name = "JLJGHXYTZBDMZHDKSE")
    private BigDecimal jljghxytzbdmzhdkse;

    @Column(name = "JLJGHXYTZMDTSE")
    private BigDecimal jljghxytzmdtse;

    @Column(name = "JZXQMDTSE")
    private BigDecimal jzxqmdtse;

    @Column(name = "MDSE")
    private BigDecimal mdse;

    @Column(name = "MDTSBDMZHDKSE")
    private BigDecimal mdtsbdmzhdkse;

    @Column(name = "MDTSBDMZHDKSEHJ")
    private BigDecimal mdtsbdmzhdksehj;

    @Column(name = "MDTSE")
    private BigDecimal mdtse;

    @Column(name = "MDTSEHJ")
    private BigDecimal mdtsehj;

    @Column(name = "SMRXM")
    private String smrxm;

    @Column(name = "SQJZMDTSE")
    private BigDecimal sqjzmdtse;

    @Column(name = "SQRMC")
    private String sqrmc;

    @Column(name = "YSFWBDMZHDKSE")
    private BigDecimal ysfwbdmzhdkse;

    @Column(name = "YSFWMDTSE")
    private BigDecimal ysfwmdtse;

    @Column(name = "YSFWXSEMY")
    private BigDecimal ysfwxsemy;

    @Column(name = "YTSE")
    private BigDecimal ytse;

    @Column(name = "ZZSNSSBBQMLDSE")
    private BigDecimal zzsnssbbqmldse;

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

    @Column(name = "BDMZDKSEYNSBCE")
    private BigDecimal bdmzdkseynsbce;

    @Column(name = "JBR")
    private String jbr;

    @Column(name = "JBRZJHM")
    private String jbrzjhm;

    @Column(name = "DLJGTYSHXYDM")
    private String dljgtyshxydm;

    @Column(name = "JZXQMDTSBDMZHDKSEDJE")
    private BigDecimal jzxqmdtsbdmzhdksedje;

    @Column(name = "YTZBDMZHDKSEYZZSNSSBBCE")
    private BigDecimal ytzbdmzhdkseyzzsnssbbce;

    @Column(name = "YTSE_1")
    private BigDecimal ytse1;
    @Column(name = "TSSWJG_DM_1")
    private String tsswjgDm1;
    @Column(name = "SJTB_SJ")
    private Date sjtbSj;
    @Column(name = "BQJSDGZDJE")
    private BigDecimal bqjsdgzdje;
    @Column(name = "BQDDZHDGZDJE")
    private BigDecimal bqddzhdgzdje;

    private static final long serialVersionUID = 1L;

    public BigDecimal getYtse1() {
        return ytse1;
    }

    public void setYtse1(BigDecimal ytse1) {
        this.ytse1 = ytse1;
    }

    public String getTsswjgDm1() {
        return tsswjgDm1;
    }

    public void setTsswjgDm1(String tsswjgDm1) {
        this.tsswjgDm1 = tsswjgDm1;
    }

    public Date getSjtbSj() {
        return sjtbSj;
    }

    public void setSjtbSj(Date sjtbSj) {
        this.sjtbSj = sjtbSj;
    }

    public BigDecimal getBqjsdgzdje() {
        return bqjsdgzdje;
    }

    public void setBqjsdgzdje(BigDecimal bqjsdgzdje) {
        this.bqjsdgzdje = bqjsdgzdje;
    }

    public BigDecimal getBqddzhdgzdje() {
        return bqddzhdgzdje;
    }

    public void setBqddzhdgzdje(BigDecimal bqddzhdgzdje) {
        this.bqddzhdgzdje = bqddzhdgzdje;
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
     * @return BNLJCKHWBDMZHDKSE
     */
    public BigDecimal getBnljckhwbdmzhdkse() {
        return bnljckhwbdmzhdkse;
    }

    /**
     * @param bnljckhwbdmzhdkse
     */
    public void setBnljckhwbdmzhdkse(BigDecimal bnljckhwbdmzhdkse) {
        this.bnljckhwbdmzhdkse = bnljckhwbdmzhdkse;
    }

    /**
     * @return BNLJCKHWMDTSE
     */
    public BigDecimal getBnljckhwmdtse() {
        return bnljckhwmdtse;
    }

    /**
     * @param bnljckhwmdtse
     */
    public void setBnljckhwmdtse(BigDecimal bnljckhwmdtse) {
        this.bnljckhwmdtse = bnljckhwmdtse;
    }

    /**
     * @return BNLJCKHWXSEMY
     */
    public BigDecimal getBnljckhwxsemy() {
        return bnljckhwxsemy;
    }

    /**
     * @param bnljckhwxsemy
     */
    public void setBnljckhwxsemy(BigDecimal bnljckhwxsemy) {
        this.bnljckhwxsemy = bnljckhwxsemy;
    }

    /**
     * @return BNLJJLJGHXYTZBDMZHDKSE
     */
    public BigDecimal getBnljjljghxytzbdmzhdkse() {
        return bnljjljghxytzbdmzhdkse;
    }

    /**
     * @param bnljjljghxytzbdmzhdkse
     */
    public void setBnljjljghxytzbdmzhdkse(BigDecimal bnljjljghxytzbdmzhdkse) {
        this.bnljjljghxytzbdmzhdkse = bnljjljghxytzbdmzhdkse;
    }

    /**
     * @return BNLJJLJGHXYTZMDTSE
     */
    public BigDecimal getBnljjljghxytzmdtse() {
        return bnljjljghxytzmdtse;
    }

    /**
     * @param bnljjljghxytzmdtse
     */
    public void setBnljjljghxytzmdtse(BigDecimal bnljjljghxytzmdtse) {
        this.bnljjljghxytzmdtse = bnljjljghxytzmdtse;
    }

    /**
     * @return BNLJMDSE
     */
    public BigDecimal getBnljmdse() {
        return bnljmdse;
    }

    /**
     * @param bnljmdse
     */
    public void setBnljmdse(BigDecimal bnljmdse) {
        this.bnljmdse = bnljmdse;
    }

    /**
     * @return BNLJMDTCKXSEMY
     */
    public BigDecimal getBnljmdtckxsemy() {
        return bnljmdtckxsemy;
    }

    /**
     * @param bnljmdtckxsemy
     */
    public void setBnljmdtckxsemy(BigDecimal bnljmdtckxsemy) {
        this.bnljmdtckxsemy = bnljmdtckxsemy;
    }

    /**
     * @return BNLJMDTCKXSERMB
     */
    public BigDecimal getBnljmdtckxsermb() {
        return bnljmdtckxsermb;
    }

    /**
     * @param bnljmdtckxsermb
     */
    public void setBnljmdtckxsermb(BigDecimal bnljmdtckxsermb) {
        this.bnljmdtckxsermb = bnljmdtckxsermb;
    }

    /**
     * @return BNLJMDTSBDMZHDKSE
     */
    public BigDecimal getBnljmdtsbdmzhdkse() {
        return bnljmdtsbdmzhdkse;
    }

    /**
     * @param bnljmdtsbdmzhdkse
     */
    public void setBnljmdtsbdmzhdkse(BigDecimal bnljmdtsbdmzhdkse) {
        this.bnljmdtsbdmzhdkse = bnljmdtsbdmzhdkse;
    }

    /**
     * @return BNLJMDTSBDMZHDKSEHJ
     */
    public BigDecimal getBnljmdtsbdmzhdksehj() {
        return bnljmdtsbdmzhdksehj;
    }

    /**
     * @param bnljmdtsbdmzhdksehj
     */
    public void setBnljmdtsbdmzhdksehj(BigDecimal bnljmdtsbdmzhdksehj) {
        this.bnljmdtsbdmzhdksehj = bnljmdtsbdmzhdksehj;
    }

    /**
     * @return BNLJMDTSE
     */
    public BigDecimal getBnljmdtse() {
        return bnljmdtse;
    }

    /**
     * @param bnljmdtse
     */
    public void setBnljmdtse(BigDecimal bnljmdtse) {
        this.bnljmdtse = bnljmdtse;
    }

    /**
     * @return BNLJMDTSEHJ
     */
    public BigDecimal getBnljmdtsehj() {
        return bnljmdtsehj;
    }

    /**
     * @param bnljmdtsehj
     */
    public void setBnljmdtsehj(BigDecimal bnljmdtsehj) {
        this.bnljmdtsehj = bnljmdtsehj;
    }

    /**
     * @return BNLJYSFWBDMZHDKSE
     */
    public BigDecimal getBnljysfwbdmzhdkse() {
        return bnljysfwbdmzhdkse;
    }

    /**
     * @param bnljysfwbdmzhdkse
     */
    public void setBnljysfwbdmzhdkse(BigDecimal bnljysfwbdmzhdkse) {
        this.bnljysfwbdmzhdkse = bnljysfwbdmzhdkse;
    }

    /**
     * @return BNLJYSFWMDTSE
     */
    public BigDecimal getBnljysfwmdtse() {
        return bnljysfwmdtse;
    }

    /**
     * @param bnljysfwmdtse
     */
    public void setBnljysfwmdtse(BigDecimal bnljysfwmdtse) {
        this.bnljysfwmdtse = bnljysfwmdtse;
    }

    /**
     * @return BNLJYSFWXSEMY
     */
    public BigDecimal getBnljysfwxsemy() {
        return bnljysfwxsemy;
    }

    /**
     * @param bnljysfwxsemy
     */
    public void setBnljysfwxsemy(BigDecimal bnljysfwxsemy) {
        this.bnljysfwxsemy = bnljysfwxsemy;
    }

    /**
     * @return BNLJYTSE
     */
    public BigDecimal getBnljytse() {
        return bnljytse;
    }

    /**
     * @param bnljytse
     */
    public void setBnljytse(BigDecimal bnljytse) {
        this.bnljytse = bnljytse;
    }

    /**
     * @return CKHWBDMZHDKSE
     */
    public BigDecimal getCkhwbdmzhdkse() {
        return ckhwbdmzhdkse;
    }

    /**
     * @param ckhwbdmzhdkse
     */
    public void setCkhwbdmzhdkse(BigDecimal ckhwbdmzhdkse) {
        this.ckhwbdmzhdkse = ckhwbdmzhdkse;
    }

    /**
     * @return CKHWMDTSE
     */
    public BigDecimal getCkhwmdtse() {
        return ckhwmdtse;
    }

    /**
     * @param ckhwmdtse
     */
    public void setCkhwmdtse(BigDecimal ckhwmdtse) {
        this.ckhwmdtse = ckhwmdtse;
    }

    /**
     * @return CKHWXSEMY
     */
    public BigDecimal getCkhwxsemy() {
        return ckhwxsemy;
    }

    /**
     * @param ckhwxsemy
     */
    public void setCkhwxsemy(BigDecimal ckhwxsemy) {
        this.ckhwxsemy = ckhwxsemy;
    }

    /**
     * @return CKXSEMY
     */
    public BigDecimal getCkxsemy() {
        return ckxsemy;
    }

    /**
     * @param ckxsemy
     */
    public void setCkxsemy(BigDecimal ckxsemy) {
        this.ckxsemy = ckxsemy;
    }

    /**
     * @return CKXSERMB
     */
    public BigDecimal getCkxsermb() {
        return ckxsermb;
    }

    /**
     * @param ckxsermb
     */
    public void setCkxsermb(BigDecimal ckxsermb) {
        this.ckxsermb = ckxsermb;
    }

    /**
     * @return JLJGHXYTZBDMZHDKSE
     */
    public BigDecimal getJljghxytzbdmzhdkse() {
        return jljghxytzbdmzhdkse;
    }

    /**
     * @param jljghxytzbdmzhdkse
     */
    public void setJljghxytzbdmzhdkse(BigDecimal jljghxytzbdmzhdkse) {
        this.jljghxytzbdmzhdkse = jljghxytzbdmzhdkse;
    }

    /**
     * @return JLJGHXYTZMDTSE
     */
    public BigDecimal getJljghxytzmdtse() {
        return jljghxytzmdtse;
    }

    /**
     * @param jljghxytzmdtse
     */
    public void setJljghxytzmdtse(BigDecimal jljghxytzmdtse) {
        this.jljghxytzmdtse = jljghxytzmdtse;
    }

    /**
     * @return JZXQMDTSE
     */
    public BigDecimal getJzxqmdtse() {
        return jzxqmdtse;
    }

    /**
     * @param jzxqmdtse
     */
    public void setJzxqmdtse(BigDecimal jzxqmdtse) {
        this.jzxqmdtse = jzxqmdtse;
    }

    /**
     * @return MDSE
     */
    public BigDecimal getMdse() {
        return mdse;
    }

    /**
     * @param mdse
     */
    public void setMdse(BigDecimal mdse) {
        this.mdse = mdse;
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
     * @return MDTSBDMZHDKSEHJ
     */
    public BigDecimal getMdtsbdmzhdksehj() {
        return mdtsbdmzhdksehj;
    }

    /**
     * @param mdtsbdmzhdksehj
     */
    public void setMdtsbdmzhdksehj(BigDecimal mdtsbdmzhdksehj) {
        this.mdtsbdmzhdksehj = mdtsbdmzhdksehj;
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
     * @return MDTSEHJ
     */
    public BigDecimal getMdtsehj() {
        return mdtsehj;
    }

    /**
     * @param mdtsehj
     */
    public void setMdtsehj(BigDecimal mdtsehj) {
        this.mdtsehj = mdtsehj;
    }

    /**
     * @return SMRXM
     */
    public String getSmrxm() {
        return smrxm;
    }

    /**
     * @param smrxm
     */
    public void setSmrxm(String smrxm) {
        this.smrxm = smrxm == null ? null : smrxm.trim();
    }

    /**
     * @return SQJZMDTSE
     */
    public BigDecimal getSqjzmdtse() {
        return sqjzmdtse;
    }

    /**
     * @param sqjzmdtse
     */
    public void setSqjzmdtse(BigDecimal sqjzmdtse) {
        this.sqjzmdtse = sqjzmdtse;
    }

    /**
     * @return SQRMC
     */
    public String getSqrmc() {
        return sqrmc;
    }

    /**
     * @param sqrmc
     */
    public void setSqrmc(String sqrmc) {
        this.sqrmc = sqrmc == null ? null : sqrmc.trim();
    }

    /**
     * @return YSFWBDMZHDKSE
     */
    public BigDecimal getYsfwbdmzhdkse() {
        return ysfwbdmzhdkse;
    }

    /**
     * @param ysfwbdmzhdkse
     */
    public void setYsfwbdmzhdkse(BigDecimal ysfwbdmzhdkse) {
        this.ysfwbdmzhdkse = ysfwbdmzhdkse;
    }

    /**
     * @return YSFWMDTSE
     */
    public BigDecimal getYsfwmdtse() {
        return ysfwmdtse;
    }

    /**
     * @param ysfwmdtse
     */
    public void setYsfwmdtse(BigDecimal ysfwmdtse) {
        this.ysfwmdtse = ysfwmdtse;
    }

    /**
     * @return YSFWXSEMY
     */
    public BigDecimal getYsfwxsemy() {
        return ysfwxsemy;
    }

    /**
     * @param ysfwxsemy
     */
    public void setYsfwxsemy(BigDecimal ysfwxsemy) {
        this.ysfwxsemy = ysfwxsemy;
    }

    /**
     * @return YTSE
     */
    public BigDecimal getYtse() {
        return ytse;
    }

    /**
     * @param ytse
     */
    public void setYtse(BigDecimal ytse) {
        this.ytse = ytse;
    }

    /**
     * @return ZZSNSSBBQMLDSE
     */
    public BigDecimal getZzsnssbbqmldse() {
        return zzsnssbbqmldse;
    }

    /**
     * @param zzsnssbbqmldse
     */
    public void setZzsnssbbqmldse(BigDecimal zzsnssbbqmldse) {
        this.zzsnssbbqmldse = zzsnssbbqmldse;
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
     * @return BDMZDKSEYNSBCE
     */
    public BigDecimal getBdmzdkseynsbce() {
        return bdmzdkseynsbce;
    }

    /**
     * @param bdmzdkseynsbce
     */
    public void setBdmzdkseynsbce(BigDecimal bdmzdkseynsbce) {
        this.bdmzdkseynsbce = bdmzdkseynsbce;
    }

    /**
     * @return JBR
     */
    public String getJbr() {
        return jbr;
    }

    /**
     * @param jbr
     */
    public void setJbr(String jbr) {
        this.jbr = jbr == null ? null : jbr.trim();
    }

    /**
     * @return JBRZJHM
     */
    public String getJbrzjhm() {
        return jbrzjhm;
    }

    /**
     * @param jbrzjhm
     */
    public void setJbrzjhm(String jbrzjhm) {
        this.jbrzjhm = jbrzjhm == null ? null : jbrzjhm.trim();
    }

    /**
     * @return DLJGTYSHXYDM
     */
    public String getDljgtyshxydm() {
        return dljgtyshxydm;
    }

    /**
     * @param dljgtyshxydm
     */
    public void setDljgtyshxydm(String dljgtyshxydm) {
        this.dljgtyshxydm = dljgtyshxydm == null ? null : dljgtyshxydm.trim();
    }

    /**
     * @return JZXQMDTSBDMZHDKSEDJE
     */
    public BigDecimal getJzxqmdtsbdmzhdksedje() {
        return jzxqmdtsbdmzhdksedje;
    }

    /**
     * @param jzxqmdtsbdmzhdksedje
     */
    public void setJzxqmdtsbdmzhdksedje(BigDecimal jzxqmdtsbdmzhdksedje) {
        this.jzxqmdtsbdmzhdksedje = jzxqmdtsbdmzhdksedje;
    }

    /**
     * @return YTZBDMZHDKSEYZZSNSSBBCE
     */
    public BigDecimal getYtzbdmzhdkseyzzsnssbbce() {
        return ytzbdmzhdkseyzzsnssbbce;
    }

    /**
     * @param ytzbdmzhdkseyzzsnssbbce
     */
    public void setYtzbdmzhdkseyzzsnssbbce(BigDecimal ytzbdmzhdkseyzzsnssbbce) {
        this.ytzbdmzhdkseyzzsnssbbce = ytzbdmzhdkseyzzsnssbbce;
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

    public String getHzlx() {
        return hzlx;
    }

    public void setHzlx(String hzlx) {
        this.hzlx = hzlx;
    }

    @Override
    public String toString() {
        return "CktsSbMdtHzbProfile{" +
                "hzlx='" + hzlx + '\'' +
                ", uuid='" + uuid + '\'' +
                ", lcslid='" + lcslid + '\'' +
                ", djxh=" + djxh +
                ", ssq='" + ssq + '\'' +
                ", bnljckhwbdmzhdkse=" + bnljckhwbdmzhdkse +
                ", bnljckhwmdtse=" + bnljckhwmdtse +
                ", bnljckhwxsemy=" + bnljckhwxsemy +
                ", bnljjljghxytzbdmzhdkse=" + bnljjljghxytzbdmzhdkse +
                ", bnljjljghxytzmdtse=" + bnljjljghxytzmdtse +
                ", bnljmdse=" + bnljmdse +
                ", bnljmdtckxsemy=" + bnljmdtckxsemy +
                ", bnljmdtckxsermb=" + bnljmdtckxsermb +
                ", bnljmdtsbdmzhdkse=" + bnljmdtsbdmzhdkse +
                ", bnljmdtsbdmzhdksehj=" + bnljmdtsbdmzhdksehj +
                ", bnljmdtse=" + bnljmdtse +
                ", bnljmdtsehj=" + bnljmdtsehj +
                ", bnljysfwbdmzhdkse=" + bnljysfwbdmzhdkse +
                ", bnljysfwmdtse=" + bnljysfwmdtse +
                ", bnljysfwxsemy=" + bnljysfwxsemy +
                ", bnljytse=" + bnljytse +
                ", ckhwbdmzhdkse=" + ckhwbdmzhdkse +
                ", ckhwmdtse=" + ckhwmdtse +
                ", ckhwxsemy=" + ckhwxsemy +
                ", ckxsemy=" + ckxsemy +
                ", ckxsermb=" + ckxsermb +
                ", jljghxytzbdmzhdkse=" + jljghxytzbdmzhdkse +
                ", jljghxytzmdtse=" + jljghxytzmdtse +
                ", jzxqmdtse=" + jzxqmdtse +
                ", mdse=" + mdse +
                ", mdtsbdmzhdkse=" + mdtsbdmzhdkse +
                ", mdtsbdmzhdksehj=" + mdtsbdmzhdksehj +
                ", mdtse=" + mdtse +
                ", mdtsehj=" + mdtsehj +
                ", smrxm='" + smrxm + '\'' +
                ", sqjzmdtse=" + sqjzmdtse +
                ", sqrmc='" + sqrmc + '\'' +
                ", ysfwbdmzhdkse=" + ysfwbdmzhdkse +
                ", ysfwmdtse=" + ysfwmdtse +
                ", ysfwxsemy=" + ysfwxsemy +
                ", ytse=" + ytse +
                ", zzsnssbbqmldse=" + zzsnssbbqmldse +
                ", lrrswryId='" + lrrswryId + '\'' +
                ", lrrq=" + lrrq +
                ", xgrswryId='" + xgrswryId + '\'' +
                ", xgrq=" + xgrq +
                ", sjgsdq='" + sjgsdq + '\'' +
                ", sjlyxt='" + sjlyxt + '\'' +
                ", sjjcpch='" + sjjcpch + '\'' +
                ", sjjcsj=" + sjjcsj +
                ", sjczlx='" + sjczlx + '\'' +
                ", bdmzdkseynsbce=" + bdmzdkseynsbce +
                ", jbr='" + jbr + '\'' +
                ", jbrzjhm='" + jbrzjhm + '\'' +
                ", dljgtyshxydm='" + dljgtyshxydm + '\'' +
                ", jzxqmdtsbdmzhdksedje=" + jzxqmdtsbdmzhdksedje +
                ", ytzbdmzhdkseyzzsnssbbce=" + ytzbdmzhdkseyzzsnssbbce +
                ", ytse1=" + ytse1 +
                ", tsswjgDm1='" + tsswjgDm1 + '\'' +
                ", sjtbSj=" + sjtbSj +
                ", bqjsdgzdje=" + bqjsdgzdje +
                ", bqddzhdgzdje=" + bqddzhdgzdje +
                '}';
    }
}