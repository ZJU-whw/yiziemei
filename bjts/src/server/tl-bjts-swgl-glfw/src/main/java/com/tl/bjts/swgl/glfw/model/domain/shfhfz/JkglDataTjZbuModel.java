package com.tl.bjts.swgl.glfw.model.domain.shfhfz;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "JKGL_DATA_TJ_ZBU")
public class JkglDataTjZbuModel implements Serializable {
    @Id
    @Column(name = "BGQID")
    private BigDecimal bgqid;

    @Column(name = "CK_BGDSL")
    private Long ckBgdsl;

    @Column(name = "CK_CKEUSD")
    private BigDecimal ckCkeusd;

    @Column(name = "CK_CKERMB")
    private BigDecimal ckCkermb;

    @Column(name = "CK_SBDW_SL")
    private Long ckSbdwSl;

    @Column(name = "CK_GB_SL")
    private Long ckGbSl;

    @Column(name = "CK_BGDSL_DE")
    private Long ckBgdslDe;

    @Column(name = "CK_CKEUSD_DE")
    private BigDecimal ckCkeusdDe;

    @Column(name = "CK_BGDSL_ST")
    private Long ckBgdslSt;

    @Column(name = "CK_PXBGDSL")
    private Long ckPxbgdsl;

    @Column(name = "CK_ZXBGDSL")
    private BigDecimal ckZxbgdsl;

    @Column(name = "CK_PJDBHGZ")
    private BigDecimal ckPjdbhgz;

    @Column(name = "CK_CKEUSD_LASTYEAR")
    private BigDecimal ckCkeusdLastyear;

    @Column(name = "ZZS_XSE_QB")
    private BigDecimal zzsXseQb;

    @Column(name = "ZZS_XSE_MDT")
    private BigDecimal zzsXseMdt;

    @Column(name = "ZZS_XSE_MS")
    private BigDecimal zzsXseMs;

    @Column(name = "ZZS_XXSE")
    private BigDecimal zzsXxse;

    @Column(name = "ZZS_JXSE")
    private BigDecimal zzsJxse;

    @Column(name = "ZZS_JXSEZC")
    private BigDecimal zzsJxsezc;

    @Column(name = "ZZS_MDTBDDKJXSE")
    private BigDecimal zzsMdtbddkjxse;

    @Column(name = "ZZS_YNSE")
    private BigDecimal zzsYnse;

    @Column(name = "DZ_XXFS_QB")
    private Long dzXxfsQb;

    @Column(name = "DZ_XXJE_QB")
    private BigDecimal dzXxjeQb;

    @Column(name = "DZ_XXSE_QB")
    private BigDecimal dzXxseQb;

    @Column(name = "DZ_XXFS_ZY")
    private Long dzXxfsZy;

    @Column(name = "DZ_XXJE_ZY")
    private BigDecimal dzXxjeZy;

    @Column(name = "DZ_XXSE_ZY")
    private BigDecimal dzXxseZy;

    @Column(name = "DZ_XXFS_PT")
    private Long dzXxfsPt;

    @Column(name = "DZ_XXJE_PT")
    private BigDecimal dzXxjePt;

    @Column(name = "DZ_XXSE_PT")
    private BigDecimal dzXxsePt;

    @Column(name = "DZ_XXFS_CK")
    private Long dzXxfsCk;

    @Column(name = "DZ_XXJE_CK")
    private BigDecimal dzXxjeCk;

    @Column(name = "DZ_JXFS_QB")
    private Long dzJxfsQb;

    @Column(name = "DZ_JXJE_QB")
    private BigDecimal dzJxjeQb;

    @Column(name = "DZ_JXSE_QB")
    private BigDecimal dzJxseQb;

    @Column(name = "DZ_JXFS_ZY")
    private Long dzJxfsZy;

    @Column(name = "DZ_JXJE_ZY")
    private BigDecimal dzJxjeZy;

    @Column(name = "DZ_JXSE_ZY")
    private BigDecimal dzJxseZy;

    @Column(name = "DZ_JXFS_PT")
    private Long dzJxfsPt;

    @Column(name = "DZ_JXJE_PT")
    private BigDecimal dzJxjePt;

    @Column(name = "DZ_JXSE_PT")
    private BigDecimal dzJxsePt;

    @Column(name = "DZ_JXFS_DGKJ")
    private Long dzJxfsDgkj;

    @Column(name = "DZ_JXJE_DGKJ")
    private BigDecimal dzJxjeDgkj;

    @Column(name = "DZ_JXSE_DGKJ")
    private BigDecimal dzJxseDgkj;

    @Column(name = "DZ_JXSE_JKS")
    private BigDecimal dzJxseJks;

    @Column(name = "DZ_JXJE_NCP")
    private BigDecimal dzJxjeNcp;

    @Column(name = "DZ_JXSE_NCP")
    private BigDecimal dzJxseNcp;

    @Column(name = "DZ_DFJE_SR")
    private BigDecimal dzDfjeSr;

    @Column(name = "DZ_DFJE_ZC")
    private BigDecimal dzDfjeZc;

    @Column(name = "DZ_WTJG")
    private BigDecimal dzWtjg;

    @Column(name = "DZ_YFJE")
    private BigDecimal dzYfje;

    @Column(name = "DZ_JXJE_SN")
    private BigDecimal dzJxjeSn;

    @Column(name = "DZ_JXJE_SW")
    private BigDecimal dzJxjeSw;

    @Column(name = "TS_CKEUSD")
    private BigDecimal tsCkeusd;

    @Column(name = "TS_CKERMB")
    private BigDecimal tsCkermb;

    @Column(name = "TS_TSE_SB")
    private BigDecimal tsTseSb;

    @Column(name = "TS_MDE_SB")
    private BigDecimal tsMdeSb;

    @Column(name = "TS_TSE_HZ")
    private BigDecimal tsTseHz;

    @Column(name = "TS_MDE_HZ")
    private BigDecimal tsMdeHz;

    @Column(name = "TS_TSE_BL")
    private BigDecimal tsTseBl;

    @Column(name = "TS_MDE_BL")
    private BigDecimal tsMdeBl;

    @Column(name = "TS_CKERMB_STZC")
    private BigDecimal tsCkermbStzc;

    @Column(name = "TS_JSJE")
    private BigDecimal tsJsje;

    @Column(name = "TS_HHCB")
    private BigDecimal tsHhcb;

    @Column(name = "TS_JHFP_JE_DG")
    private BigDecimal tsJhfpJeDg;

    @Column(name = "TS_JHFP_FS_DG")
    private Long tsJhfpFsDg;

    @Column(name = "TS_JHFP_JE")
    private BigDecimal tsJhfpJe;

    @Column(name = "TS_JHFP_FS")
    private Long tsJhfpFs;

    @Column(name = "TS_JHFP_JE_CQ1")
    private BigDecimal tsJhfpJeCq1;

    @Column(name = "TS_JHFP_FS_CQ1")
    private Long tsJhfpFsCq1;

    @Column(name = "TS_JHFP_JE_CQ2")
    private BigDecimal tsJhfpJeCq2;

    @Column(name = "TS_JHFP_FS_CQ2")
    private Long tsJhfpFsCq2;

    @Column(name = "TS_GHS_NUM")
    private Long tsGhsNum;

    @Column(name = "ZC_YSZK_QC")
    private BigDecimal zcYszkQc;

    @Column(name = "ZC_YSZK_QM")
    private BigDecimal zcYszkQm;

    @Column(name = "ZC_YFZK_QC")
    private BigDecimal zcYfzkQc;

    @Column(name = "ZC_YFZK_QM")
    private BigDecimal zcYfzkQm;

    @Column(name = "ZC_GDZC_QC")
    private BigDecimal zcGdzcQc;

    @Column(name = "ZC_GDZC_QM")
    private BigDecimal zcGdzcQm;

    @Column(name = "ZC_CH_QC")
    private BigDecimal zcChQc;

    @Column(name = "ZC_CH_QM")
    private BigDecimal zcChQm;

    @Column(name = "ZC_ZCZE_QC")
    private BigDecimal zcZczeQc;

    @Column(name = "ZC_ZCZE_QM")
    private BigDecimal zcZczeQm;

    @Column(name = "ZC_FZZE_QC")
    private BigDecimal zcFzzeQc;

    @Column(name = "ZC_FZZE_QM")
    private BigDecimal zcFzzeQm;

    @Column(name = "LR_YYSR")
    private BigDecimal lrYysr;

    @Column(name = "LR_YYCB")
    private BigDecimal lrYycb;

    @Column(name = "LR_XSFY")
    private BigDecimal lrXsfy;

    @Column(name = "LR_GLFY")
    private BigDecimal lrGlfy;

    @Column(name = "LR_LRZE")
    private BigDecimal lrLrze;

    @Column(name = "CW_MLL")
    private BigDecimal cwMll;

    @Column(name = "CW_HYSFL")
    private BigDecimal cwHysfl;

    private static final long serialVersionUID = 1L;

    /**
     * @return BGQID
     */
    public BigDecimal getBgqid() {
        return bgqid;
    }

    /**
     * @param bgqid
     */
    public void setBgqid(BigDecimal bgqid) {
        this.bgqid = bgqid;
    }

    /**
     * @return CK_BGDSL
     */
    public Long getCkBgdsl() {
        return ckBgdsl;
    }

    /**
     * @param ckBgdsl
     */
    public void setCkBgdsl(Long ckBgdsl) {
        this.ckBgdsl = ckBgdsl;
    }

    /**
     * @return CK_CKEUSD
     */
    public BigDecimal getCkCkeusd() {
        return ckCkeusd;
    }

    /**
     * @param ckCkeusd
     */
    public void setCkCkeusd(BigDecimal ckCkeusd) {
        this.ckCkeusd = ckCkeusd;
    }

    /**
     * @return CK_CKERMB
     */
    public BigDecimal getCkCkermb() {
        return ckCkermb;
    }

    /**
     * @param ckCkermb
     */
    public void setCkCkermb(BigDecimal ckCkermb) {
        this.ckCkermb = ckCkermb;
    }

    /**
     * @return CK_SBDW_SL
     */
    public Long getCkSbdwSl() {
        return ckSbdwSl;
    }

    /**
     * @param ckSbdwSl
     */
    public void setCkSbdwSl(Long ckSbdwSl) {
        this.ckSbdwSl = ckSbdwSl;
    }

    /**
     * @return CK_GB_SL
     */
    public Long getCkGbSl() {
        return ckGbSl;
    }

    /**
     * @param ckGbSl
     */
    public void setCkGbSl(Long ckGbSl) {
        this.ckGbSl = ckGbSl;
    }

    /**
     * @return CK_BGDSL_DE
     */
    public Long getCkBgdslDe() {
        return ckBgdslDe;
    }

    /**
     * @param ckBgdslDe
     */
    public void setCkBgdslDe(Long ckBgdslDe) {
        this.ckBgdslDe = ckBgdslDe;
    }

    /**
     * @return CK_CKEUSD_DE
     */
    public BigDecimal getCkCkeusdDe() {
        return ckCkeusdDe;
    }

    /**
     * @param ckCkeusdDe
     */
    public void setCkCkeusdDe(BigDecimal ckCkeusdDe) {
        this.ckCkeusdDe = ckCkeusdDe;
    }

    /**
     * @return CK_BGDSL_ST
     */
    public Long getCkBgdslSt() {
        return ckBgdslSt;
    }

    /**
     * @param ckBgdslSt
     */
    public void setCkBgdslSt(Long ckBgdslSt) {
        this.ckBgdslSt = ckBgdslSt;
    }

    /**
     * @return CK_PXBGDSL
     */
    public Long getCkPxbgdsl() {
        return ckPxbgdsl;
    }

    /**
     * @param ckPxbgdsl
     */
    public void setCkPxbgdsl(Long ckPxbgdsl) {
        this.ckPxbgdsl = ckPxbgdsl;
    }

    /**
     * @return CK_ZXBGDSL
     */
    public BigDecimal getCkZxbgdsl() {
        return ckZxbgdsl;
    }

    /**
     * @param ckZxbgdsl
     */
    public void setCkZxbgdsl(BigDecimal ckZxbgdsl) {
        this.ckZxbgdsl = ckZxbgdsl;
    }

    /**
     * @return CK_PJDBHGZ
     */
    public BigDecimal getCkPjdbhgz() {
        return ckPjdbhgz;
    }

    /**
     * @param ckPjdbhgz
     */
    public void setCkPjdbhgz(BigDecimal ckPjdbhgz) {
        this.ckPjdbhgz = ckPjdbhgz;
    }

    /**
     * @return CK_CKEUSD_LASTYEAR
     */
    public BigDecimal getCkCkeusdLastyear() {
        return ckCkeusdLastyear;
    }

    /**
     * @param ckCkeusdLastyear
     */
    public void setCkCkeusdLastyear(BigDecimal ckCkeusdLastyear) {
        this.ckCkeusdLastyear = ckCkeusdLastyear;
    }

    /**
     * @return ZZS_XSE_QB
     */
    public BigDecimal getZzsXseQb() {
        return zzsXseQb;
    }

    /**
     * @param zzsXseQb
     */
    public void setZzsXseQb(BigDecimal zzsXseQb) {
        this.zzsXseQb = zzsXseQb;
    }

    /**
     * @return ZZS_XSE_MDT
     */
    public BigDecimal getZzsXseMdt() {
        return zzsXseMdt;
    }

    /**
     * @param zzsXseMdt
     */
    public void setZzsXseMdt(BigDecimal zzsXseMdt) {
        this.zzsXseMdt = zzsXseMdt;
    }

    /**
     * @return ZZS_XSE_MS
     */
    public BigDecimal getZzsXseMs() {
        return zzsXseMs;
    }

    /**
     * @param zzsXseMs
     */
    public void setZzsXseMs(BigDecimal zzsXseMs) {
        this.zzsXseMs = zzsXseMs;
    }

    /**
     * @return ZZS_XXSE
     */
    public BigDecimal getZzsXxse() {
        return zzsXxse;
    }

    /**
     * @param zzsXxse
     */
    public void setZzsXxse(BigDecimal zzsXxse) {
        this.zzsXxse = zzsXxse;
    }

    /**
     * @return ZZS_JXSE
     */
    public BigDecimal getZzsJxse() {
        return zzsJxse;
    }

    /**
     * @param zzsJxse
     */
    public void setZzsJxse(BigDecimal zzsJxse) {
        this.zzsJxse = zzsJxse;
    }

    /**
     * @return ZZS_JXSEZC
     */
    public BigDecimal getZzsJxsezc() {
        return zzsJxsezc;
    }

    /**
     * @param zzsJxsezc
     */
    public void setZzsJxsezc(BigDecimal zzsJxsezc) {
        this.zzsJxsezc = zzsJxsezc;
    }

    /**
     * @return ZZS_MDTBDDKJXSE
     */
    public BigDecimal getZzsMdtbddkjxse() {
        return zzsMdtbddkjxse;
    }

    /**
     * @param zzsMdtbddkjxse
     */
    public void setZzsMdtbddkjxse(BigDecimal zzsMdtbddkjxse) {
        this.zzsMdtbddkjxse = zzsMdtbddkjxse;
    }

    /**
     * @return ZZS_YNSE
     */
    public BigDecimal getZzsYnse() {
        return zzsYnse;
    }

    /**
     * @param zzsYnse
     */
    public void setZzsYnse(BigDecimal zzsYnse) {
        this.zzsYnse = zzsYnse;
    }

    /**
     * @return DZ_XXFS_QB
     */
    public Long getDzXxfsQb() {
        return dzXxfsQb;
    }

    /**
     * @param dzXxfsQb
     */
    public void setDzXxfsQb(Long dzXxfsQb) {
        this.dzXxfsQb = dzXxfsQb;
    }

    /**
     * @return DZ_XXJE_QB
     */
    public BigDecimal getDzXxjeQb() {
        return dzXxjeQb;
    }

    /**
     * @param dzXxjeQb
     */
    public void setDzXxjeQb(BigDecimal dzXxjeQb) {
        this.dzXxjeQb = dzXxjeQb;
    }

    /**
     * @return DZ_XXSE_QB
     */
    public BigDecimal getDzXxseQb() {
        return dzXxseQb;
    }

    /**
     * @param dzXxseQb
     */
    public void setDzXxseQb(BigDecimal dzXxseQb) {
        this.dzXxseQb = dzXxseQb;
    }

    /**
     * @return DZ_XXFS_ZY
     */
    public Long getDzXxfsZy() {
        return dzXxfsZy;
    }

    /**
     * @param dzXxfsZy
     */
    public void setDzXxfsZy(Long dzXxfsZy) {
        this.dzXxfsZy = dzXxfsZy;
    }

    /**
     * @return DZ_XXJE_ZY
     */
    public BigDecimal getDzXxjeZy() {
        return dzXxjeZy;
    }

    /**
     * @param dzXxjeZy
     */
    public void setDzXxjeZy(BigDecimal dzXxjeZy) {
        this.dzXxjeZy = dzXxjeZy;
    }

    /**
     * @return DZ_XXSE_ZY
     */
    public BigDecimal getDzXxseZy() {
        return dzXxseZy;
    }

    /**
     * @param dzXxseZy
     */
    public void setDzXxseZy(BigDecimal dzXxseZy) {
        this.dzXxseZy = dzXxseZy;
    }

    /**
     * @return DZ_XXFS_PT
     */
    public Long getDzXxfsPt() {
        return dzXxfsPt;
    }

    /**
     * @param dzXxfsPt
     */
    public void setDzXxfsPt(Long dzXxfsPt) {
        this.dzXxfsPt = dzXxfsPt;
    }

    /**
     * @return DZ_XXJE_PT
     */
    public BigDecimal getDzXxjePt() {
        return dzXxjePt;
    }

    /**
     * @param dzXxjePt
     */
    public void setDzXxjePt(BigDecimal dzXxjePt) {
        this.dzXxjePt = dzXxjePt;
    }

    /**
     * @return DZ_XXSE_PT
     */
    public BigDecimal getDzXxsePt() {
        return dzXxsePt;
    }

    /**
     * @param dzXxsePt
     */
    public void setDzXxsePt(BigDecimal dzXxsePt) {
        this.dzXxsePt = dzXxsePt;
    }

    /**
     * @return DZ_XXFS_CK
     */
    public Long getDzXxfsCk() {
        return dzXxfsCk;
    }

    /**
     * @param dzXxfsCk
     */
    public void setDzXxfsCk(Long dzXxfsCk) {
        this.dzXxfsCk = dzXxfsCk;
    }

    /**
     * @return DZ_XXJE_CK
     */
    public BigDecimal getDzXxjeCk() {
        return dzXxjeCk;
    }

    /**
     * @param dzXxjeCk
     */
    public void setDzXxjeCk(BigDecimal dzXxjeCk) {
        this.dzXxjeCk = dzXxjeCk;
    }

    /**
     * @return DZ_JXFS_QB
     */
    public Long getDzJxfsQb() {
        return dzJxfsQb;
    }

    /**
     * @param dzJxfsQb
     */
    public void setDzJxfsQb(Long dzJxfsQb) {
        this.dzJxfsQb = dzJxfsQb;
    }

    /**
     * @return DZ_JXJE_QB
     */
    public BigDecimal getDzJxjeQb() {
        return dzJxjeQb;
    }

    /**
     * @param dzJxjeQb
     */
    public void setDzJxjeQb(BigDecimal dzJxjeQb) {
        this.dzJxjeQb = dzJxjeQb;
    }

    /**
     * @return DZ_JXSE_QB
     */
    public BigDecimal getDzJxseQb() {
        return dzJxseQb;
    }

    /**
     * @param dzJxseQb
     */
    public void setDzJxseQb(BigDecimal dzJxseQb) {
        this.dzJxseQb = dzJxseQb;
    }

    /**
     * @return DZ_JXFS_ZY
     */
    public Long getDzJxfsZy() {
        return dzJxfsZy;
    }

    /**
     * @param dzJxfsZy
     */
    public void setDzJxfsZy(Long dzJxfsZy) {
        this.dzJxfsZy = dzJxfsZy;
    }

    /**
     * @return DZ_JXJE_ZY
     */
    public BigDecimal getDzJxjeZy() {
        return dzJxjeZy;
    }

    /**
     * @param dzJxjeZy
     */
    public void setDzJxjeZy(BigDecimal dzJxjeZy) {
        this.dzJxjeZy = dzJxjeZy;
    }

    /**
     * @return DZ_JXSE_ZY
     */
    public BigDecimal getDzJxseZy() {
        return dzJxseZy;
    }

    /**
     * @param dzJxseZy
     */
    public void setDzJxseZy(BigDecimal dzJxseZy) {
        this.dzJxseZy = dzJxseZy;
    }

    /**
     * @return DZ_JXFS_PT
     */
    public Long getDzJxfsPt() {
        return dzJxfsPt;
    }

    /**
     * @param dzJxfsPt
     */
    public void setDzJxfsPt(Long dzJxfsPt) {
        this.dzJxfsPt = dzJxfsPt;
    }

    /**
     * @return DZ_JXJE_PT
     */
    public BigDecimal getDzJxjePt() {
        return dzJxjePt;
    }

    /**
     * @param dzJxjePt
     */
    public void setDzJxjePt(BigDecimal dzJxjePt) {
        this.dzJxjePt = dzJxjePt;
    }

    /**
     * @return DZ_JXSE_PT
     */
    public BigDecimal getDzJxsePt() {
        return dzJxsePt;
    }

    /**
     * @param dzJxsePt
     */
    public void setDzJxsePt(BigDecimal dzJxsePt) {
        this.dzJxsePt = dzJxsePt;
    }

    /**
     * @return DZ_JXFS_DGKJ
     */
    public Long getDzJxfsDgkj() {
        return dzJxfsDgkj;
    }

    /**
     * @param dzJxfsDgkj
     */
    public void setDzJxfsDgkj(Long dzJxfsDgkj) {
        this.dzJxfsDgkj = dzJxfsDgkj;
    }

    /**
     * @return DZ_JXJE_DGKJ
     */
    public BigDecimal getDzJxjeDgkj() {
        return dzJxjeDgkj;
    }

    /**
     * @param dzJxjeDgkj
     */
    public void setDzJxjeDgkj(BigDecimal dzJxjeDgkj) {
        this.dzJxjeDgkj = dzJxjeDgkj;
    }

    /**
     * @return DZ_JXSE_DGKJ
     */
    public BigDecimal getDzJxseDgkj() {
        return dzJxseDgkj;
    }

    /**
     * @param dzJxseDgkj
     */
    public void setDzJxseDgkj(BigDecimal dzJxseDgkj) {
        this.dzJxseDgkj = dzJxseDgkj;
    }

    /**
     * @return DZ_JXSE_JKS
     */
    public BigDecimal getDzJxseJks() {
        return dzJxseJks;
    }

    /**
     * @param dzJxseJks
     */
    public void setDzJxseJks(BigDecimal dzJxseJks) {
        this.dzJxseJks = dzJxseJks;
    }

    /**
     * @return DZ_JXJE_NCP
     */
    public BigDecimal getDzJxjeNcp() {
        return dzJxjeNcp;
    }

    /**
     * @param dzJxjeNcp
     */
    public void setDzJxjeNcp(BigDecimal dzJxjeNcp) {
        this.dzJxjeNcp = dzJxjeNcp;
    }

    /**
     * @return DZ_JXSE_NCP
     */
    public BigDecimal getDzJxseNcp() {
        return dzJxseNcp;
    }

    /**
     * @param dzJxseNcp
     */
    public void setDzJxseNcp(BigDecimal dzJxseNcp) {
        this.dzJxseNcp = dzJxseNcp;
    }

    /**
     * @return DZ_DFJE_SR
     */
    public BigDecimal getDzDfjeSr() {
        return dzDfjeSr;
    }

    /**
     * @param dzDfjeSr
     */
    public void setDzDfjeSr(BigDecimal dzDfjeSr) {
        this.dzDfjeSr = dzDfjeSr;
    }

    /**
     * @return DZ_DFJE_ZC
     */
    public BigDecimal getDzDfjeZc() {
        return dzDfjeZc;
    }

    /**
     * @param dzDfjeZc
     */
    public void setDzDfjeZc(BigDecimal dzDfjeZc) {
        this.dzDfjeZc = dzDfjeZc;
    }

    /**
     * @return DZ_WTJG
     */
    public BigDecimal getDzWtjg() {
        return dzWtjg;
    }

    /**
     * @param dzWtjg
     */
    public void setDzWtjg(BigDecimal dzWtjg) {
        this.dzWtjg = dzWtjg;
    }

    /**
     * @return DZ_YFJE
     */
    public BigDecimal getDzYfje() {
        return dzYfje;
    }

    /**
     * @param dzYfje
     */
    public void setDzYfje(BigDecimal dzYfje) {
        this.dzYfje = dzYfje;
    }

    /**
     * @return DZ_JXJE_SN
     */
    public BigDecimal getDzJxjeSn() {
        return dzJxjeSn;
    }

    /**
     * @param dzJxjeSn
     */
    public void setDzJxjeSn(BigDecimal dzJxjeSn) {
        this.dzJxjeSn = dzJxjeSn;
    }

    /**
     * @return DZ_JXJE_SW
     */
    public BigDecimal getDzJxjeSw() {
        return dzJxjeSw;
    }

    /**
     * @param dzJxjeSw
     */
    public void setDzJxjeSw(BigDecimal dzJxjeSw) {
        this.dzJxjeSw = dzJxjeSw;
    }

    /**
     * @return TS_CKEUSD
     */
    public BigDecimal getTsCkeusd() {
        return tsCkeusd;
    }

    /**
     * @param tsCkeusd
     */
    public void setTsCkeusd(BigDecimal tsCkeusd) {
        this.tsCkeusd = tsCkeusd;
    }

    /**
     * @return TS_CKERMB
     */
    public BigDecimal getTsCkermb() {
        return tsCkermb;
    }

    /**
     * @param tsCkermb
     */
    public void setTsCkermb(BigDecimal tsCkermb) {
        this.tsCkermb = tsCkermb;
    }

    /**
     * @return TS_TSE_SB
     */
    public BigDecimal getTsTseSb() {
        return tsTseSb;
    }

    /**
     * @param tsTseSb
     */
    public void setTsTseSb(BigDecimal tsTseSb) {
        this.tsTseSb = tsTseSb;
    }

    /**
     * @return TS_MDE_SB
     */
    public BigDecimal getTsMdeSb() {
        return tsMdeSb;
    }

    /**
     * @param tsMdeSb
     */
    public void setTsMdeSb(BigDecimal tsMdeSb) {
        this.tsMdeSb = tsMdeSb;
    }

    /**
     * @return TS_TSE_HZ
     */
    public BigDecimal getTsTseHz() {
        return tsTseHz;
    }

    /**
     * @param tsTseHz
     */
    public void setTsTseHz(BigDecimal tsTseHz) {
        this.tsTseHz = tsTseHz;
    }

    /**
     * @return TS_MDE_HZ
     */
    public BigDecimal getTsMdeHz() {
        return tsMdeHz;
    }

    /**
     * @param tsMdeHz
     */
    public void setTsMdeHz(BigDecimal tsMdeHz) {
        this.tsMdeHz = tsMdeHz;
    }

    /**
     * @return TS_TSE_BL
     */
    public BigDecimal getTsTseBl() {
        return tsTseBl;
    }

    /**
     * @param tsTseBl
     */
    public void setTsTseBl(BigDecimal tsTseBl) {
        this.tsTseBl = tsTseBl;
    }

    /**
     * @return TS_MDE_BL
     */
    public BigDecimal getTsMdeBl() {
        return tsMdeBl;
    }

    /**
     * @param tsMdeBl
     */
    public void setTsMdeBl(BigDecimal tsMdeBl) {
        this.tsMdeBl = tsMdeBl;
    }

    /**
     * @return TS_CKERMB_STZC
     */
    public BigDecimal getTsCkermbStzc() {
        return tsCkermbStzc;
    }

    /**
     * @param tsCkermbStzc
     */
    public void setTsCkermbStzc(BigDecimal tsCkermbStzc) {
        this.tsCkermbStzc = tsCkermbStzc;
    }

    /**
     * @return TS_JSJE
     */
    public BigDecimal getTsJsje() {
        return tsJsje;
    }

    /**
     * @param tsJsje
     */
    public void setTsJsje(BigDecimal tsJsje) {
        this.tsJsje = tsJsje;
    }

    /**
     * @return TS_HHCB
     */
    public BigDecimal getTsHhcb() {
        return tsHhcb;
    }

    /**
     * @param tsHhcb
     */
    public void setTsHhcb(BigDecimal tsHhcb) {
        this.tsHhcb = tsHhcb;
    }

    /**
     * @return TS_JHFP_JE_DG
     */
    public BigDecimal getTsJhfpJeDg() {
        return tsJhfpJeDg;
    }

    /**
     * @param tsJhfpJeDg
     */
    public void setTsJhfpJeDg(BigDecimal tsJhfpJeDg) {
        this.tsJhfpJeDg = tsJhfpJeDg;
    }

    /**
     * @return TS_JHFP_FS_DG
     */
    public Long getTsJhfpFsDg() {
        return tsJhfpFsDg;
    }

    /**
     * @param tsJhfpFsDg
     */
    public void setTsJhfpFsDg(Long tsJhfpFsDg) {
        this.tsJhfpFsDg = tsJhfpFsDg;
    }

    /**
     * @return TS_JHFP_JE
     */
    public BigDecimal getTsJhfpJe() {
        return tsJhfpJe;
    }

    /**
     * @param tsJhfpJe
     */
    public void setTsJhfpJe(BigDecimal tsJhfpJe) {
        this.tsJhfpJe = tsJhfpJe;
    }

    /**
     * @return TS_JHFP_FS
     */
    public Long getTsJhfpFs() {
        return tsJhfpFs;
    }

    /**
     * @param tsJhfpFs
     */
    public void setTsJhfpFs(Long tsJhfpFs) {
        this.tsJhfpFs = tsJhfpFs;
    }

    /**
     * @return TS_JHFP_JE_CQ1
     */
    public BigDecimal getTsJhfpJeCq1() {
        return tsJhfpJeCq1;
    }

    /**
     * @param tsJhfpJeCq1
     */
    public void setTsJhfpJeCq1(BigDecimal tsJhfpJeCq1) {
        this.tsJhfpJeCq1 = tsJhfpJeCq1;
    }

    /**
     * @return TS_JHFP_FS_CQ1
     */
    public Long getTsJhfpFsCq1() {
        return tsJhfpFsCq1;
    }

    /**
     * @param tsJhfpFsCq1
     */
    public void setTsJhfpFsCq1(Long tsJhfpFsCq1) {
        this.tsJhfpFsCq1 = tsJhfpFsCq1;
    }

    /**
     * @return TS_JHFP_JE_CQ2
     */
    public BigDecimal getTsJhfpJeCq2() {
        return tsJhfpJeCq2;
    }

    /**
     * @param tsJhfpJeCq2
     */
    public void setTsJhfpJeCq2(BigDecimal tsJhfpJeCq2) {
        this.tsJhfpJeCq2 = tsJhfpJeCq2;
    }

    /**
     * @return TS_JHFP_FS_CQ2
     */
    public Long getTsJhfpFsCq2() {
        return tsJhfpFsCq2;
    }

    /**
     * @param tsJhfpFsCq2
     */
    public void setTsJhfpFsCq2(Long tsJhfpFsCq2) {
        this.tsJhfpFsCq2 = tsJhfpFsCq2;
    }

    /**
     * @return TS_GHS_NUM
     */
    public Long getTsGhsNum() {
        return tsGhsNum;
    }

    /**
     * @param tsGhsNum
     */
    public void setTsGhsNum(Long tsGhsNum) {
        this.tsGhsNum = tsGhsNum;
    }

    /**
     * @return ZC_YSZK_QC
     */
    public BigDecimal getZcYszkQc() {
        return zcYszkQc;
    }

    /**
     * @param zcYszkQc
     */
    public void setZcYszkQc(BigDecimal zcYszkQc) {
        this.zcYszkQc = zcYszkQc;
    }

    /**
     * @return ZC_YSZK_QM
     */
    public BigDecimal getZcYszkQm() {
        return zcYszkQm;
    }

    /**
     * @param zcYszkQm
     */
    public void setZcYszkQm(BigDecimal zcYszkQm) {
        this.zcYszkQm = zcYszkQm;
    }

    /**
     * @return ZC_YFZK_QC
     */
    public BigDecimal getZcYfzkQc() {
        return zcYfzkQc;
    }

    /**
     * @param zcYfzkQc
     */
    public void setZcYfzkQc(BigDecimal zcYfzkQc) {
        this.zcYfzkQc = zcYfzkQc;
    }

    /**
     * @return ZC_YFZK_QM
     */
    public BigDecimal getZcYfzkQm() {
        return zcYfzkQm;
    }

    /**
     * @param zcYfzkQm
     */
    public void setZcYfzkQm(BigDecimal zcYfzkQm) {
        this.zcYfzkQm = zcYfzkQm;
    }

    /**
     * @return ZC_GDZC_QC
     */
    public BigDecimal getZcGdzcQc() {
        return zcGdzcQc;
    }

    /**
     * @param zcGdzcQc
     */
    public void setZcGdzcQc(BigDecimal zcGdzcQc) {
        this.zcGdzcQc = zcGdzcQc;
    }

    /**
     * @return ZC_GDZC_QM
     */
    public BigDecimal getZcGdzcQm() {
        return zcGdzcQm;
    }

    /**
     * @param zcGdzcQm
     */
    public void setZcGdzcQm(BigDecimal zcGdzcQm) {
        this.zcGdzcQm = zcGdzcQm;
    }

    /**
     * @return ZC_CH_QC
     */
    public BigDecimal getZcChQc() {
        return zcChQc;
    }

    /**
     * @param zcChQc
     */
    public void setZcChQc(BigDecimal zcChQc) {
        this.zcChQc = zcChQc;
    }

    /**
     * @return ZC_CH_QM
     */
    public BigDecimal getZcChQm() {
        return zcChQm;
    }

    /**
     * @param zcChQm
     */
    public void setZcChQm(BigDecimal zcChQm) {
        this.zcChQm = zcChQm;
    }

    /**
     * @return ZC_ZCZE_QC
     */
    public BigDecimal getZcZczeQc() {
        return zcZczeQc;
    }

    /**
     * @param zcZczeQc
     */
    public void setZcZczeQc(BigDecimal zcZczeQc) {
        this.zcZczeQc = zcZczeQc;
    }

    /**
     * @return ZC_ZCZE_QM
     */
    public BigDecimal getZcZczeQm() {
        return zcZczeQm;
    }

    /**
     * @param zcZczeQm
     */
    public void setZcZczeQm(BigDecimal zcZczeQm) {
        this.zcZczeQm = zcZczeQm;
    }

    /**
     * @return ZC_FZZE_QC
     */
    public BigDecimal getZcFzzeQc() {
        return zcFzzeQc;
    }

    /**
     * @param zcFzzeQc
     */
    public void setZcFzzeQc(BigDecimal zcFzzeQc) {
        this.zcFzzeQc = zcFzzeQc;
    }

    /**
     * @return ZC_FZZE_QM
     */
    public BigDecimal getZcFzzeQm() {
        return zcFzzeQm;
    }

    /**
     * @param zcFzzeQm
     */
    public void setZcFzzeQm(BigDecimal zcFzzeQm) {
        this.zcFzzeQm = zcFzzeQm;
    }

    /**
     * @return LR_YYSR
     */
    public BigDecimal getLrYysr() {
        return lrYysr;
    }

    /**
     * @param lrYysr
     */
    public void setLrYysr(BigDecimal lrYysr) {
        this.lrYysr = lrYysr;
    }

    /**
     * @return LR_YYCB
     */
    public BigDecimal getLrYycb() {
        return lrYycb;
    }

    /**
     * @param lrYycb
     */
    public void setLrYycb(BigDecimal lrYycb) {
        this.lrYycb = lrYycb;
    }

    /**
     * @return LR_XSFY
     */
    public BigDecimal getLrXsfy() {
        return lrXsfy;
    }

    /**
     * @param lrXsfy
     */
    public void setLrXsfy(BigDecimal lrXsfy) {
        this.lrXsfy = lrXsfy;
    }

    /**
     * @return LR_GLFY
     */
    public BigDecimal getLrGlfy() {
        return lrGlfy;
    }

    /**
     * @param lrGlfy
     */
    public void setLrGlfy(BigDecimal lrGlfy) {
        this.lrGlfy = lrGlfy;
    }

    /**
     * @return LR_LRZE
     */
    public BigDecimal getLrLrze() {
        return lrLrze;
    }

    /**
     * @param lrLrze
     */
    public void setLrLrze(BigDecimal lrLrze) {
        this.lrLrze = lrLrze;
    }

    /**
     * @return CW_MLL
     */
    public BigDecimal getCwMll() {
        return cwMll;
    }

    /**
     * @param cwMll
     */
    public void setCwMll(BigDecimal cwMll) {
        this.cwMll = cwMll;
    }

    /**
     * @return CW_HYSFL
     */
    public BigDecimal getCwHysfl() {
        return cwHysfl;
    }

    /**
     * @param cwHysfl
     */
    public void setCwHysfl(BigDecimal cwHysfl) {
        this.cwHysfl = cwHysfl;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", bgqid=").append(bgqid);
        sb.append(", ckBgdsl=").append(ckBgdsl);
        sb.append(", ckCkeusd=").append(ckCkeusd);
        sb.append(", ckCkermb=").append(ckCkermb);
        sb.append(", ckSbdwSl=").append(ckSbdwSl);
        sb.append(", ckGbSl=").append(ckGbSl);
        sb.append(", ckBgdslDe=").append(ckBgdslDe);
        sb.append(", ckCkeusdDe=").append(ckCkeusdDe);
        sb.append(", ckBgdslSt=").append(ckBgdslSt);
        sb.append(", ckPxbgdsl=").append(ckPxbgdsl);
        sb.append(", ckZxbgdsl=").append(ckZxbgdsl);
        sb.append(", ckPjdbhgz=").append(ckPjdbhgz);
        sb.append(", ckCkeusdLastyear=").append(ckCkeusdLastyear);
        sb.append(", zzsXseQb=").append(zzsXseQb);
        sb.append(", zzsXseMdt=").append(zzsXseMdt);
        sb.append(", zzsXseMs=").append(zzsXseMs);
        sb.append(", zzsXxse=").append(zzsXxse);
        sb.append(", zzsJxse=").append(zzsJxse);
        sb.append(", zzsJxsezc=").append(zzsJxsezc);
        sb.append(", zzsMdtbddkjxse=").append(zzsMdtbddkjxse);
        sb.append(", zzsYnse=").append(zzsYnse);
        sb.append(", dzXxfsQb=").append(dzXxfsQb);
        sb.append(", dzXxjeQb=").append(dzXxjeQb);
        sb.append(", dzXxseQb=").append(dzXxseQb);
        sb.append(", dzXxfsZy=").append(dzXxfsZy);
        sb.append(", dzXxjeZy=").append(dzXxjeZy);
        sb.append(", dzXxseZy=").append(dzXxseZy);
        sb.append(", dzXxfsPt=").append(dzXxfsPt);
        sb.append(", dzXxjePt=").append(dzXxjePt);
        sb.append(", dzXxsePt=").append(dzXxsePt);
        sb.append(", dzXxfsCk=").append(dzXxfsCk);
        sb.append(", dzXxjeCk=").append(dzXxjeCk);
        sb.append(", dzJxfsQb=").append(dzJxfsQb);
        sb.append(", dzJxjeQb=").append(dzJxjeQb);
        sb.append(", dzJxseQb=").append(dzJxseQb);
        sb.append(", dzJxfsZy=").append(dzJxfsZy);
        sb.append(", dzJxjeZy=").append(dzJxjeZy);
        sb.append(", dzJxseZy=").append(dzJxseZy);
        sb.append(", dzJxfsPt=").append(dzJxfsPt);
        sb.append(", dzJxjePt=").append(dzJxjePt);
        sb.append(", dzJxsePt=").append(dzJxsePt);
        sb.append(", dzJxfsDgkj=").append(dzJxfsDgkj);
        sb.append(", dzJxjeDgkj=").append(dzJxjeDgkj);
        sb.append(", dzJxseDgkj=").append(dzJxseDgkj);
        sb.append(", dzJxseJks=").append(dzJxseJks);
        sb.append(", dzJxjeNcp=").append(dzJxjeNcp);
        sb.append(", dzJxseNcp=").append(dzJxseNcp);
        sb.append(", dzDfjeSr=").append(dzDfjeSr);
        sb.append(", dzDfjeZc=").append(dzDfjeZc);
        sb.append(", dzWtjg=").append(dzWtjg);
        sb.append(", dzYfje=").append(dzYfje);
        sb.append(", dzJxjeSn=").append(dzJxjeSn);
        sb.append(", dzJxjeSw=").append(dzJxjeSw);
        sb.append(", tsCkeusd=").append(tsCkeusd);
        sb.append(", tsCkermb=").append(tsCkermb);
        sb.append(", tsTseSb=").append(tsTseSb);
        sb.append(", tsMdeSb=").append(tsMdeSb);
        sb.append(", tsTseHz=").append(tsTseHz);
        sb.append(", tsMdeHz=").append(tsMdeHz);
        sb.append(", tsTseBl=").append(tsTseBl);
        sb.append(", tsMdeBl=").append(tsMdeBl);
        sb.append(", tsCkermbStzc=").append(tsCkermbStzc);
        sb.append(", tsJsje=").append(tsJsje);
        sb.append(", tsHhcb=").append(tsHhcb);
        sb.append(", tsJhfpJeDg=").append(tsJhfpJeDg);
        sb.append(", tsJhfpFsDg=").append(tsJhfpFsDg);
        sb.append(", tsJhfpJe=").append(tsJhfpJe);
        sb.append(", tsJhfpFs=").append(tsJhfpFs);
        sb.append(", tsJhfpJeCq1=").append(tsJhfpJeCq1);
        sb.append(", tsJhfpFsCq1=").append(tsJhfpFsCq1);
        sb.append(", tsJhfpJeCq2=").append(tsJhfpJeCq2);
        sb.append(", tsJhfpFsCq2=").append(tsJhfpFsCq2);
        sb.append(", tsGhsNum=").append(tsGhsNum);
        sb.append(", zcYszkQc=").append(zcYszkQc);
        sb.append(", zcYszkQm=").append(zcYszkQm);
        sb.append(", zcYfzkQc=").append(zcYfzkQc);
        sb.append(", zcYfzkQm=").append(zcYfzkQm);
        sb.append(", zcGdzcQc=").append(zcGdzcQc);
        sb.append(", zcGdzcQm=").append(zcGdzcQm);
        sb.append(", zcChQc=").append(zcChQc);
        sb.append(", zcChQm=").append(zcChQm);
        sb.append(", zcZczeQc=").append(zcZczeQc);
        sb.append(", zcZczeQm=").append(zcZczeQm);
        sb.append(", zcFzzeQc=").append(zcFzzeQc);
        sb.append(", zcFzzeQm=").append(zcFzzeQm);
        sb.append(", lrYysr=").append(lrYysr);
        sb.append(", lrYycb=").append(lrYycb);
        sb.append(", lrXsfy=").append(lrXsfy);
        sb.append(", lrGlfy=").append(lrGlfy);
        sb.append(", lrLrze=").append(lrLrze);
        sb.append(", cwMll=").append(cwMll);
        sb.append(", cwHysfl=").append(cwHysfl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}