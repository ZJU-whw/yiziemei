package com.tl.bjts.swgl.dzba.model.domain;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Table(name = "TL_TSSH.JKGL_ZLCJ_JGB")
public class JkglZlcjJgbProfile implements Serializable {
    @Id
    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Column(name = "ZCJYDZ")
    private String zcjydz;

    @Column(name = "YBNSR_DJRQ")
    private Date ybnsrDjrq;

    @Column(name = "SBCKYW_FSRQ")
    private Date sbckywFsrq;

    @Column(name = "FDDBR_XM")
    private String fddbrXm;

    @Column(name = "FDDBR_LXDH")
    private String fddbrLxdh;

    @Column(name = "CWFZR_XM")
    private String cwfzrXm;

    @Column(name = "CWFZR_LXDH")
    private String cwfzrLxdh;

    @Column(name = "ZCZB")
    private BigDecimal zczb;

    @Column(name = "ZCHJ")
    private BigDecimal zchj;

    @Column(name = "GDZCZZ")
    private BigDecimal gdzczz;

    @Column(name = "ZGRS")
    private Long zgrs;

    @Column(name = "SBJFRS")
    private Long sbjfrs;

    @Column(name = "MYFS")
    private String myfs;

    @Column(name = "YJNSCNL")
    private BigDecimal yjnscnl;

    @Column(name = "YJBGCS_MJ")
    private Long yjbgcsMj;

    @Column(name = "YJBGCS_CQ")
    private String yjbgcsCq;

    @Column(name = "YJBGCS_ZLQX")
    private Date yjbgcsZlqx;

    @Column(name = "YJBGCS_ZLNF")
    private BigDecimal yjbgcsZlnf;

    @Column(name = "YJBGCS_YWZLFP")
    private String yjbgcsYwzlfp;

    @Column(name = "CKFS")
    private String ckfs;

    @Column(name = "YW_SZCK")
    private String ywSzck;

    @Column(name = "CK_MJ")
    private Long ckMj;

    @Column(name = "YW_WGCPCK")
    private String ywWgcpck;

    @Column(name = "YW_WTJGCPCK")
    private String ywWtjgcpck;

    @Column(name = "YW_SGCYQYCPCK")
    private String ywSgcyqycpck;

    @Column(name = "YW_GNXS")
    private String ywGnxs;

    @Column(name = "YW_AGDSZZC")
    private String ywAgdszzc;

    @Column(name = "YW_AGDDZBA")
    private String ywAgddzba;

    @Column(name = "DZBA_FS")
    private String dzbaFs;

    @Column(name = "SFYZ_CKXS_ZCHW")
    private String sfyzCkxsZchw;

    @Column(name = "SFQDHT_JWDZHGR")
    private String sfqdhtJwdzhgr;

    @Column(name = "SFQDHT_WMZHFW")
    private String sfqdhtWmzhfw;

    @Column(name = "SJJYDZ")
    private String sjjydz;

    @Column(name = "SJJYR_XM")
    private String sjjyrXm;

    @Column(name = "SJJYR_LXDH")
    private String sjjyrLxdh;

    @Column(name = "SJJYR_JG_XZQH")
    private String sjjyrJgXzqh;

    @Column(name = "SJJYR_FDDBR_GX")
    private String sjjyrFddbrGx;

    @Column(name = "BSR_XM")
    private String bsrXm;

    @Column(name = "BSR_LXDH")
    private String bsrLxdh;

    @Column(name = "BSR_SFZH")
    private String bsrSfzh;

    @Column(name = "BSR_ZZJZ")
    private String bsrZzjz;

    @Column(name = "SN_SJWXSR")
    private BigDecimal snSjwxsr;

    @Column(name = "DN_YJWXSR")
    private BigDecimal dnYjwxsr;

    @Column(name = "SFXF_ZMSBYSJ")
    private String sfxfZmsbysj;

    @Column(name = "GDFS")
    private String gdfs;

    @Column(name = "HH_ZYDB")
    private String hhZydb;

    @Column(name = "HH_WDDB")
    private String hhWddb;

    @Column(name = "YPJ_MJ")
    private Long ypjMj;

    @Column(name = "PTGS_NSRSBH")
    private String ptgsNsrsbh;

    @Column(name = "PTGS_NSRMC")
    private String ptgsNsrmc;

    @Column(name = "SJGX_SJ")
    private Date sjgxSj;

    @Column(name = "SJJYR_SFZH")
    private String sjjyrSfzh;

    @Column(name = "TSJSFS")
    private String tsjsfs;

    @Column(name = "SJJYR_FDDBR_GX_QT")
    private String sjjyrFddbrGxQt;

    @Column(name = "CJLX")
    private String cjlx;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "SN_LJCKE")
    private BigDecimal snLjcke;

    @Column(name = "BN_LJCKE")
    private BigDecimal bnLjcke;

    @Column(name = "ZYSCSB")
    private String zyscsb;

    private static final long serialVersionUID = 1L;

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
     * @return ZCJYDZ
     */
    public String getZcjydz() {
        return zcjydz;
    }

    /**
     * @param zcjydz
     */
    public void setZcjydz(String zcjydz) {
        this.zcjydz = zcjydz == null ? null : zcjydz.trim();
    }

    /**
     * @return YBNSR_DJRQ
     */
    public Date getYbnsrDjrq() {
        return ybnsrDjrq;
    }

    /**
     * @param ybnsrDjrq
     */
    public void setYbnsrDjrq(Date ybnsrDjrq) {
        this.ybnsrDjrq = ybnsrDjrq;
    }

    /**
     * @return SBCKYW_FSRQ
     */
    public Date getSbckywFsrq() {
        return sbckywFsrq;
    }

    /**
     * @param sbckywFsrq
     */
    public void setSbckywFsrq(Date sbckywFsrq) {
        this.sbckywFsrq = sbckywFsrq;
    }

    /**
     * @return FDDBR_XM
     */
    public String getFddbrXm() {
        return fddbrXm;
    }

    /**
     * @param fddbrXm
     */
    public void setFddbrXm(String fddbrXm) {
        this.fddbrXm = fddbrXm == null ? null : fddbrXm.trim();
    }

    /**
     * @return FDDBR_LXDH
     */
    public String getFddbrLxdh() {
        return fddbrLxdh;
    }

    /**
     * @param fddbrLxdh
     */
    public void setFddbrLxdh(String fddbrLxdh) {
        this.fddbrLxdh = fddbrLxdh == null ? null : fddbrLxdh.trim();
    }

    /**
     * @return CWFZR_XM
     */
    public String getCwfzrXm() {
        return cwfzrXm;
    }

    /**
     * @param cwfzrXm
     */
    public void setCwfzrXm(String cwfzrXm) {
        this.cwfzrXm = cwfzrXm == null ? null : cwfzrXm.trim();
    }

    /**
     * @return CWFZR_LXDH
     */
    public String getCwfzrLxdh() {
        return cwfzrLxdh;
    }

    /**
     * @param cwfzrLxdh
     */
    public void setCwfzrLxdh(String cwfzrLxdh) {
        this.cwfzrLxdh = cwfzrLxdh == null ? null : cwfzrLxdh.trim();
    }

    /**
     * @return ZCZB
     */
    public BigDecimal getZczb() {
        return zczb;
    }

    /**
     * @param zczb
     */
    public void setZczb(BigDecimal zczb) {
        this.zczb = zczb;
    }

    /**
     * @return ZCHJ
     */
    public BigDecimal getZchj() {
        return zchj;
    }

    /**
     * @param zchj
     */
    public void setZchj(BigDecimal zchj) {
        this.zchj = zchj;
    }

    /**
     * @return GDZCZZ
     */
    public BigDecimal getGdzczz() {
        return gdzczz;
    }

    /**
     * @param gdzczz
     */
    public void setGdzczz(BigDecimal gdzczz) {
        this.gdzczz = gdzczz;
    }

    /**
     * @return ZGRS
     */
    public Long getZgrs() {
        return zgrs;
    }

    /**
     * @param zgrs
     */
    public void setZgrs(Long zgrs) {
        this.zgrs = zgrs;
    }

    /**
     * @return SBJFRS
     */
    public Long getSbjfrs() {
        return sbjfrs;
    }

    /**
     * @param sbjfrs
     */
    public void setSbjfrs(Long sbjfrs) {
        this.sbjfrs = sbjfrs;
    }

    /**
     * @return MYFS
     */
    public String getMyfs() {
        return myfs;
    }

    /**
     * @param myfs
     */
    public void setMyfs(String myfs) {
        this.myfs = myfs == null ? null : myfs.trim();
    }

    /**
     * @return YJNSCNL
     */
    public BigDecimal getYjnscnl() {
        return yjnscnl;
    }

    /**
     * @param yjnscnl
     */
    public void setYjnscnl(BigDecimal yjnscnl) {
        this.yjnscnl = yjnscnl;
    }

    /**
     * @return YJBGCS_MJ
     */
    public Long getYjbgcsMj() {
        return yjbgcsMj;
    }

    /**
     * @param yjbgcsMj
     */
    public void setYjbgcsMj(Long yjbgcsMj) {
        this.yjbgcsMj = yjbgcsMj;
    }

    /**
     * @return YJBGCS_CQ
     */
    public String getYjbgcsCq() {
        return yjbgcsCq;
    }

    /**
     * @param yjbgcsCq
     */
    public void setYjbgcsCq(String yjbgcsCq) {
        this.yjbgcsCq = yjbgcsCq == null ? null : yjbgcsCq.trim();
    }

    /**
     * @return YJBGCS_ZLQX
     */
    public Date getYjbgcsZlqx() {
        return yjbgcsZlqx;
    }

    /**
     * @param yjbgcsZlqx
     */
    public void setYjbgcsZlqx(Date yjbgcsZlqx) {
        this.yjbgcsZlqx = yjbgcsZlqx;
    }

    /**
     * @return YJBGCS_ZLNF
     */
    public BigDecimal getYjbgcsZlnf() {
        return yjbgcsZlnf;
    }

    /**
     * @param yjbgcsZlnf
     */
    public void setYjbgcsZlnf(BigDecimal yjbgcsZlnf) {
        this.yjbgcsZlnf = yjbgcsZlnf;
    }

    /**
     * @return YJBGCS_YWZLFP
     */
    public String getYjbgcsYwzlfp() {
        return yjbgcsYwzlfp;
    }

    /**
     * @param yjbgcsYwzlfp
     */
    public void setYjbgcsYwzlfp(String yjbgcsYwzlfp) {
        this.yjbgcsYwzlfp = yjbgcsYwzlfp == null ? null : yjbgcsYwzlfp.trim();
    }

    /**
     * @return CKFS
     */
    public String getCkfs() {
        return ckfs;
    }

    /**
     * @param ckfs
     */
    public void setCkfs(String ckfs) {
        this.ckfs = ckfs == null ? null : ckfs.trim();
    }

    /**
     * @return YW_SZCK
     */
    public String getYwSzck() {
        return ywSzck;
    }

    /**
     * @param ywSzck
     */
    public void setYwSzck(String ywSzck) {
        this.ywSzck = ywSzck == null ? null : ywSzck.trim();
    }

    /**
     * @return CK_MJ
     */
    public Long getCkMj() {
        return ckMj;
    }

    /**
     * @param ckMj
     */
    public void setCkMj(Long ckMj) {
        this.ckMj = ckMj;
    }

    /**
     * @return YW_WGCPCK
     */
    public String getYwWgcpck() {
        return ywWgcpck;
    }

    /**
     * @param ywWgcpck
     */
    public void setYwWgcpck(String ywWgcpck) {
        this.ywWgcpck = ywWgcpck == null ? null : ywWgcpck.trim();
    }

    /**
     * @return YW_WTJGCPCK
     */
    public String getYwWtjgcpck() {
        return ywWtjgcpck;
    }

    /**
     * @param ywWtjgcpck
     */
    public void setYwWtjgcpck(String ywWtjgcpck) {
        this.ywWtjgcpck = ywWtjgcpck == null ? null : ywWtjgcpck.trim();
    }

    /**
     * @return YW_SGCYQYCPCK
     */
    public String getYwSgcyqycpck() {
        return ywSgcyqycpck;
    }

    /**
     * @param ywSgcyqycpck
     */
    public void setYwSgcyqycpck(String ywSgcyqycpck) {
        this.ywSgcyqycpck = ywSgcyqycpck == null ? null : ywSgcyqycpck.trim();
    }

    /**
     * @return YW_GNXS
     */
    public String getYwGnxs() {
        return ywGnxs;
    }

    /**
     * @param ywGnxs
     */
    public void setYwGnxs(String ywGnxs) {
        this.ywGnxs = ywGnxs == null ? null : ywGnxs.trim();
    }

    /**
     * @return YW_AGDSZZC
     */
    public String getYwAgdszzc() {
        return ywAgdszzc;
    }

    /**
     * @param ywAgdszzc
     */
    public void setYwAgdszzc(String ywAgdszzc) {
        this.ywAgdszzc = ywAgdszzc == null ? null : ywAgdszzc.trim();
    }

    /**
     * @return YW_AGDDZBA
     */
    public String getYwAgddzba() {
        return ywAgddzba;
    }

    /**
     * @param ywAgddzba
     */
    public void setYwAgddzba(String ywAgddzba) {
        this.ywAgddzba = ywAgddzba == null ? null : ywAgddzba.trim();
    }

    /**
     * @return DZBA_FS
     */
    public String getDzbaFs() {
        return dzbaFs;
    }

    /**
     * @param dzbaFs
     */
    public void setDzbaFs(String dzbaFs) {
        this.dzbaFs = dzbaFs == null ? null : dzbaFs.trim();
    }

    /**
     * @return SFYZ_CKXS_ZCHW
     */
    public String getSfyzCkxsZchw() {
        return sfyzCkxsZchw;
    }

    /**
     * @param sfyzCkxsZchw
     */
    public void setSfyzCkxsZchw(String sfyzCkxsZchw) {
        this.sfyzCkxsZchw = sfyzCkxsZchw == null ? null : sfyzCkxsZchw.trim();
    }

    /**
     * @return SFQDHT_JWDZHGR
     */
    public String getSfqdhtJwdzhgr() {
        return sfqdhtJwdzhgr;
    }

    /**
     * @param sfqdhtJwdzhgr
     */
    public void setSfqdhtJwdzhgr(String sfqdhtJwdzhgr) {
        this.sfqdhtJwdzhgr = sfqdhtJwdzhgr == null ? null : sfqdhtJwdzhgr.trim();
    }

    /**
     * @return SFQDHT_WMZHFW
     */
    public String getSfqdhtWmzhfw() {
        return sfqdhtWmzhfw;
    }

    /**
     * @param sfqdhtWmzhfw
     */
    public void setSfqdhtWmzhfw(String sfqdhtWmzhfw) {
        this.sfqdhtWmzhfw = sfqdhtWmzhfw == null ? null : sfqdhtWmzhfw.trim();
    }

    /**
     * @return SJJYDZ
     */
    public String getSjjydz() {
        return sjjydz;
    }

    /**
     * @param sjjydz
     */
    public void setSjjydz(String sjjydz) {
        this.sjjydz = sjjydz == null ? null : sjjydz.trim();
    }

    /**
     * @return SJJYR_XM
     */
    public String getSjjyrXm() {
        return sjjyrXm;
    }

    /**
     * @param sjjyrXm
     */
    public void setSjjyrXm(String sjjyrXm) {
        this.sjjyrXm = sjjyrXm == null ? null : sjjyrXm.trim();
    }

    /**
     * @return SJJYR_LXDH
     */
    public String getSjjyrLxdh() {
        return sjjyrLxdh;
    }

    /**
     * @param sjjyrLxdh
     */
    public void setSjjyrLxdh(String sjjyrLxdh) {
        this.sjjyrLxdh = sjjyrLxdh == null ? null : sjjyrLxdh.trim();
    }

    /**
     * @return SJJYR_JG_XZQH
     */
    public String getSjjyrJgXzqh() {
        return sjjyrJgXzqh;
    }

    /**
     * @param sjjyrJgXzqh
     */
    public void setSjjyrJgXzqh(String sjjyrJgXzqh) {
        this.sjjyrJgXzqh = sjjyrJgXzqh == null ? null : sjjyrJgXzqh.trim();
    }

    /**
     * @return SJJYR_FDDBR_GX
     */
    public String getSjjyrFddbrGx() {
        return sjjyrFddbrGx;
    }

    /**
     * @param sjjyrFddbrGx
     */
    public void setSjjyrFddbrGx(String sjjyrFddbrGx) {
        this.sjjyrFddbrGx = sjjyrFddbrGx == null ? null : sjjyrFddbrGx.trim();
    }

    /**
     * @return BSR_XM
     */
    public String getBsrXm() {
        return bsrXm;
    }

    /**
     * @param bsrXm
     */
    public void setBsrXm(String bsrXm) {
        this.bsrXm = bsrXm == null ? null : bsrXm.trim();
    }

    /**
     * @return BSR_LXDH
     */
    public String getBsrLxdh() {
        return bsrLxdh;
    }

    /**
     * @param bsrLxdh
     */
    public void setBsrLxdh(String bsrLxdh) {
        this.bsrLxdh = bsrLxdh == null ? null : bsrLxdh.trim();
    }

    /**
     * @return BSR_SFZH
     */
    public String getBsrSfzh() {
        return bsrSfzh;
    }

    /**
     * @param bsrSfzh
     */
    public void setBsrSfzh(String bsrSfzh) {
        this.bsrSfzh = bsrSfzh == null ? null : bsrSfzh.trim();
    }

    /**
     * @return BSR_ZZJZ
     */
    public String getBsrZzjz() {
        return bsrZzjz;
    }

    /**
     * @param bsrZzjz
     */
    public void setBsrZzjz(String bsrZzjz) {
        this.bsrZzjz = bsrZzjz == null ? null : bsrZzjz.trim();
    }

    /**
     * @return SN_SJWXSR
     */
    public BigDecimal getSnSjwxsr() {
        return snSjwxsr;
    }

    /**
     * @param snSjwxsr
     */
    public void setSnSjwxsr(BigDecimal snSjwxsr) {
        this.snSjwxsr = snSjwxsr;
    }

    /**
     * @return DN_YJWXSR
     */
    public BigDecimal getDnYjwxsr() {
        return dnYjwxsr;
    }

    /**
     * @param dnYjwxsr
     */
    public void setDnYjwxsr(BigDecimal dnYjwxsr) {
        this.dnYjwxsr = dnYjwxsr;
    }

    /**
     * @return SFXF_ZMSBYSJ
     */
    public String getSfxfZmsbysj() {
        return sfxfZmsbysj;
    }

    /**
     * @param sfxfZmsbysj
     */
    public void setSfxfZmsbysj(String sfxfZmsbysj) {
        this.sfxfZmsbysj = sfxfZmsbysj == null ? null : sfxfZmsbysj.trim();
    }

    /**
     * @return GDFS
     */
    public String getGdfs() {
        return gdfs;
    }

    /**
     * @param gdfs
     */
    public void setGdfs(String gdfs) {
        this.gdfs = gdfs == null ? null : gdfs.trim();
    }

    /**
     * @return HH_ZYDB
     */
    public String getHhZydb() {
        return hhZydb;
    }

    /**
     * @param hhZydb
     */
    public void setHhZydb(String hhZydb) {
        this.hhZydb = hhZydb == null ? null : hhZydb.trim();
    }

    /**
     * @return HH_WDDB
     */
    public String getHhWddb() {
        return hhWddb;
    }

    /**
     * @param hhWddb
     */
    public void setHhWddb(String hhWddb) {
        this.hhWddb = hhWddb == null ? null : hhWddb.trim();
    }

    /**
     * @return YPJ_MJ
     */
    public Long getYpjMj() {
        return ypjMj;
    }

    /**
     * @param ypjMj
     */
    public void setYpjMj(Long ypjMj) {
        this.ypjMj = ypjMj;
    }

    /**
     * @return PTGS_NSRSBH
     */
    public String getPtgsNsrsbh() {
        return ptgsNsrsbh;
    }

    /**
     * @param ptgsNsrsbh
     */
    public void setPtgsNsrsbh(String ptgsNsrsbh) {
        this.ptgsNsrsbh = ptgsNsrsbh == null ? null : ptgsNsrsbh.trim();
    }

    /**
     * @return PTGS_NSRMC
     */
    public String getPtgsNsrmc() {
        return ptgsNsrmc;
    }

    /**
     * @param ptgsNsrmc
     */
    public void setPtgsNsrmc(String ptgsNsrmc) {
        this.ptgsNsrmc = ptgsNsrmc == null ? null : ptgsNsrmc.trim();
    }

    /**
     * @return SJGX_SJ
     */
    public Date getSjgxSj() {
        return sjgxSj;
    }

    /**
     * @param sjgxSj
     */
    public void setSjgxSj(Date sjgxSj) {
        this.sjgxSj = sjgxSj;
    }

    /**
     * @return SJJYR_SFZH
     */
    public String getSjjyrSfzh() {
        return sjjyrSfzh;
    }

    /**
     * @param sjjyrSfzh
     */
    public void setSjjyrSfzh(String sjjyrSfzh) {
        this.sjjyrSfzh = sjjyrSfzh == null ? null : sjjyrSfzh.trim();
    }

    /**
     * @return TSJSFS
     */
    public String getTsjsfs() {
        return tsjsfs;
    }

    /**
     * @param tsjsfs
     */
    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs == null ? null : tsjsfs.trim();
    }

    /**
     * @return SJJYR_FDDBR_GX_QT
     */
    public String getSjjyrFddbrGxQt() {
        return sjjyrFddbrGxQt;
    }

    /**
     * @param sjjyrFddbrGxQt
     */
    public void setSjjyrFddbrGxQt(String sjjyrFddbrGxQt) {
        this.sjjyrFddbrGxQt = sjjyrFddbrGxQt == null ? null : sjjyrFddbrGxQt.trim();
    }

    /**
     * @return CJLX
     */
    public String getCjlx() {
        return cjlx;
    }

    /**
     * @param cjlx
     */
    public void setCjlx(String cjlx) {
        this.cjlx = cjlx == null ? null : cjlx.trim();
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
     * @return SN_LJCKE
     */
    public BigDecimal getSnLjcke() {
        return snLjcke;
    }

    /**
     * @param snLjcke
     */
    public void setSnLjcke(BigDecimal snLjcke) {
        this.snLjcke = snLjcke;
    }

    /**
     * @return BN_LJCKE
     */
    public BigDecimal getBnLjcke() {
        return bnLjcke;
    }

    /**
     * @param bnLjcke
     */
    public void setBnLjcke(BigDecimal bnLjcke) {
        this.bnLjcke = bnLjcke;
    }

    /**
     * @return ZYSCSB
     */
    public String getZyscsb() {
        return zyscsb;
    }

    /**
     * @param zyscsb
     */
    public void setZyscsb(String zyscsb) {
        this.zyscsb = zyscsb == null ? null : zyscsb.trim();
    }

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", djxh=" + djxh +
                ", zcjydz=" + zcjydz +
                ", ybnsrDjrq=" + ybnsrDjrq +
                ", sbckywFsrq=" + sbckywFsrq +
                ", fddbrXm=" + fddbrXm +
                ", fddbrLxdh=" + fddbrLxdh +
                ", cwfzrXm=" + cwfzrXm +
                ", cwfzrLxdh=" + cwfzrLxdh +
                ", zczb=" + zczb +
                ", zchj=" + zchj +
                ", gdzczz=" + gdzczz +
                ", zgrs=" + zgrs +
                ", sbjfrs=" + sbjfrs +
                ", myfs=" + myfs +
                ", yjnscnl=" + yjnscnl +
                ", yjbgcsMj=" + yjbgcsMj +
                ", yjbgcsCq=" + yjbgcsCq +
                ", yjbgcsZlqx=" + yjbgcsZlqx +
                ", yjbgcsZlnf=" + yjbgcsZlnf +
                ", yjbgcsYwzlfp=" + yjbgcsYwzlfp +
                ", ckfs=" + ckfs +
                ", ywSzck=" + ywSzck +
                ", ckMj=" + ckMj +
                ", ywWgcpck=" + ywWgcpck +
                ", ywWtjgcpck=" + ywWtjgcpck +
                ", ywSgcyqycpck=" + ywSgcyqycpck +
                ", ywGnxs=" + ywGnxs +
                ", ywAgdszzc=" + ywAgdszzc +
                ", ywAgddzba=" + ywAgddzba +
                ", dzbaFs=" + dzbaFs +
                ", sfyzCkxsZchw=" + sfyzCkxsZchw +
                ", sfqdhtJwdzhgr=" + sfqdhtJwdzhgr +
                ", sfqdhtWmzhfw=" + sfqdhtWmzhfw +
                ", sjjydz=" + sjjydz +
                ", sjjyrXm=" + sjjyrXm +
                ", sjjyrLxdh=" + sjjyrLxdh +
                ", sjjyrJgXzqh=" + sjjyrJgXzqh +
                ", sjjyrFddbrGx=" + sjjyrFddbrGx +
                ", bsrXm=" + bsrXm +
                ", bsrLxdh=" + bsrLxdh +
                ", bsrSfzh=" + bsrSfzh +
                ", bsrZzjz=" + bsrZzjz +
                ", snSjwxsr=" + snSjwxsr +
                ", dnYjwxsr=" + dnYjwxsr +
                ", sfxfZmsbysj=" + sfxfZmsbysj +
                ", gdfs=" + gdfs +
                ", hhZydb=" + hhZydb +
                ", hhWddb=" + hhWddb +
                ", ypjMj=" + ypjMj +
                ", ptgsNsrsbh=" + ptgsNsrsbh +
                ", ptgsNsrmc=" + ptgsNsrmc +
                ", sjgxSj=" + sjgxSj +
                ", sjjyrSfzh=" + sjjyrSfzh +
                ", tsjsfs=" + tsjsfs +
                ", sjjyrFddbrGxQt=" + sjjyrFddbrGxQt +
                ", cjlx=" + cjlx +
                ", nsrsbh=" + nsrsbh +
                ", nsrmc=" + nsrmc +
                ", snLjcke=" + snLjcke +
                ", bnLjcke=" + bnLjcke +
                ", zyscsb=" + zyscsb +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}