package com.tl.bjts.swgl.dzba.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Table(name = "TL_TSSH.RCGL_CQWSB_DATA")
public class RcglCqwsbDataModel implements Serializable {
    @Transient
    private String line;

    @Id
    @Column(name = "DJXH")
    private BigDecimal djxh;

    @Id
    @Column(name = "CKBGDH")
    private String ckbgdh;

    @Column(name = "UUID")
    private String uuid;

    @Column(name = "SWJGDM")
    private String swjgdm;

    @Column(name = "NSRSBH")
    private String nsrsbh;

    @Column(name = "NSRMC")
    private String nsrmc;

    @Column(name = "TSJSFFDM")
    private String tsjsffdm;

    @Column(name = "CKRQ_1")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq1;

    @Column(name = "CKSP_DM")
    private String ckspDm;

    @Column(name = "GFHHGSPMC")
    private String gfhhgspmc;

    @Column(name = "JGFS_DM")
    private String jgfsDm;

    @Transient
    private String jgfsMc;

    @Transient
    private String jldwmc;

    @Column(name = "MYLAJ")
    private BigDecimal mylaj;

    @Column(name = "RMBLAJ")
    private BigDecimal rmblaj;

    @Column(name = "DYJLDW_DM")
    private String dyjldwDm;

    @Column(name = "CKSL")
    private BigDecimal cksl;

    @Column(name = "WSBSL")
    private BigDecimal wsbsl;

    @Column(name = "ZSSL")
    private BigDecimal zssl;

    @Column(name = "TSL")
    private BigDecimal tsl;

    @Column(name = "SJLY")
    private String sjly;

    @Column(name = "CJRQ")
    private Date cjrq;

    @Column(name = "ZMTBZ")
    private String zmtbz;

    @Column(name = "QYQR_RQ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date qyqrRq;

    @Column(name = "QYQR_ZT")
    private String qyqrZt;

    @Column(name = "ZMS_SBSSQ")
    private String zmsSbssq;

    @Column(name = "ZS_YSXSE")
    private BigDecimal zsYsxse;

    @Column(name = "ZS_JTXXSE")
    private BigDecimal zsJtxxse;

    @Column(name = "ZMS_CKFPHM")
    private String zmsCkfphm;

    @Column(name = "MS_MSXSE")
    private BigDecimal msMsxse;

    @Column(name = "MS_JHPZHBZ")
    private String msJhpzhbz;

    @Column(name = "MS_JHPZH")
    private String msJhpzh;

    @Column(name = "MS_JXZCBZ")
    private String msJxzcbz;

    @Column(name = "MS_JXZCSSQ")
    private String msJxzcssq;

    @Column(name = "MS_JXZCJE")
    private BigDecimal msJxzcje;

    @Column(name = "ZMS_FJ")
    private String zmsFj;

    @Column(name = "ZMS_BZ")
    private String zmsBz;

    @Column(name = "WSB_YYLX")
    private String wsbYylx;

    @Column(name = "WSB_YYSM")
    private String wsbYysm;

    @Column(name = "SWSH_RQ")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date swshRq;

    @Column(name = "SWSH_ZT")
    private String swshZt;

    @Column(name = "SWSH_RY")
    private String swshRy;

    @Column(name = "SWSH_HTYJ")
    private String swshHtyj;

    @Column(name = "CYTSSBJL")
    private String cytssbjl;

    @Column(name = "HGCJFS_DM")
    private String hgcjfsDm;

    @Column(name = "ZMS_CKFPBZ")
    private String zmsCkfpbz;

    @Column(name = "JS_RQ")
    private Date jsRq;

    @Column(name = "JS_ZT")
    private String jsZt;

    @Column(name = "JS_YD")
    private String jsYd;

    private static final long serialVersionUID = 1L;

    public String getLine() {
        return this.line;

    }

    public void setLine(String line) {
        this.line = line;
    }

    public Date getJsRq() {
        return this.jsRq;

    }

    public void setJsRq(Date jsRq) {
        this.jsRq = jsRq;
    }

    public String getJsZt() {
        return this.jsZt;

    }

    public void setJsZt(String jsZt) {
        this.jsZt = jsZt;
    }

    public String getJsYd() {
        return this.jsYd;

    }

    public void setJsYd(String jsYd) {
        this.jsYd = jsYd;
    }

    public String getZmsCkfpbz() {
        return this.zmsCkfpbz;

    }

    public void setZmsCkfpbz(String zmsCkfpbz) {
        this.zmsCkfpbz = zmsCkfpbz;
    }

    public String getJgfsMc() {
        return this.jgfsMc;

    }

    public void setJgfsMc(String jgfsMc) {
        this.jgfsMc = jgfsMc;
    }

    public String getJldwmc() {
        return this.jldwmc;

    }

    public void setJldwmc(String jldwmc) {
        this.jldwmc = jldwmc;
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
     * @return SWJGDM
     */
    public String getSwjgdm() {
        return swjgdm;
    }

    /**
     * @param swjgdm
     */
    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm == null ? null : swjgdm.trim();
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
     * @return TSJSFFDM
     */
    public String getTsjsffdm() {
        return tsjsffdm;
    }

    /**
     * @param tsjsffdm
     */
    public void setTsjsffdm(String tsjsffdm) {
        this.tsjsffdm = tsjsffdm == null ? null : tsjsffdm.trim();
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
     * @return JGFS_DM
     */
    public String getJgfsDm() {
        return jgfsDm;
    }

    /**
     * @param jgfsDm
     */
    public void setJgfsDm(String jgfsDm) {
        this.jgfsDm = jgfsDm == null ? null : jgfsDm.trim();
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
     * @return DYJLDW_DM
     */
    public String getDyjldwDm() {
        return dyjldwDm;
    }

    /**
     * @param dyjldwDm
     */
    public void setDyjldwDm(String dyjldwDm) {
        this.dyjldwDm = dyjldwDm == null ? null : dyjldwDm.trim();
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
     * @return WSBSL
     */
    public BigDecimal getWsbsl() {
        return wsbsl;
    }

    /**
     * @param wsbsl
     */
    public void setWsbsl(BigDecimal wsbsl) {
        this.wsbsl = wsbsl;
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
     * @return SJLY
     */
    public String getSjly() {
        return sjly;
    }

    /**
     * @param sjly
     */
    public void setSjly(String sjly) {
        this.sjly = sjly == null ? null : sjly.trim();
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
     * @return ZMTBZ
     */
    public String getZmtbz() {
        return zmtbz;
    }

    /**
     * @param zmtbz
     */
    public void setZmtbz(String zmtbz) {
        this.zmtbz = zmtbz == null ? null : zmtbz.trim();
    }

    /**
     * @return QYQR_RQ
     */
    public Date getQyqrRq() {
        return qyqrRq;
    }

    /**
     * @param qyqrRq
     */
    public void setQyqrRq(Date qyqrRq) {
        this.qyqrRq = qyqrRq;
    }

    /**
     * @return QYQR_ZT
     */
    public String getQyqrZt() {
        return qyqrZt;
    }

    /**
     * @param qyqrZt
     */
    public void setQyqrZt(String qyqrZt) {
        this.qyqrZt = qyqrZt == null ? null : qyqrZt.trim();
    }

    /**
     * @return ZMS_SBSSQ
     */
    public String getZmsSbssq() {
        return zmsSbssq;
    }

    /**
     * @param zmsSbssq
     */
    public void setZmsSbssq(String zmsSbssq) {
        this.zmsSbssq = zmsSbssq == null ? null : zmsSbssq.trim();
    }

    /**
     * @return ZS_YSXSE
     */
    public BigDecimal getZsYsxse() {
        return zsYsxse;
    }

    /**
     * @param zsYsxse
     */
    public void setZsYsxse(BigDecimal zsYsxse) {
        this.zsYsxse = zsYsxse;
    }

    /**
     * @return ZS_JTXXSE
     */
    public BigDecimal getZsJtxxse() {
        return zsJtxxse;
    }

    /**
     * @param zsJtxxse
     */
    public void setZsJtxxse(BigDecimal zsJtxxse) {
        this.zsJtxxse = zsJtxxse;
    }

    /**
     * @return ZMS_CKFPHM
     */
    public String getZmsCkfphm() {
        return zmsCkfphm;
    }

    /**
     * @param zmsCkfphm
     */
    public void setZmsCkfphm(String zmsCkfphm) {
        this.zmsCkfphm = zmsCkfphm == null ? null : zmsCkfphm.trim();
    }

    /**
     * @return MS_MSXSE
     */
    public BigDecimal getMsMsxse() {
        return msMsxse;
    }

    /**
     * @param msMsxse
     */
    public void setMsMsxse(BigDecimal msMsxse) {
        this.msMsxse = msMsxse;
    }

    /**
     * @return MS_JHPZHBZ
     */
    public String getMsJhpzhbz() {
        return msJhpzhbz;
    }

    /**
     * @param msJhpzhbz
     */
    public void setMsJhpzhbz(String msJhpzhbz) {
        this.msJhpzhbz = msJhpzhbz == null ? null : msJhpzhbz.trim();
    }

    /**
     * @return MS_JHPZH
     */
    public String getMsJhpzh() {
        return msJhpzh;
    }

    /**
     * @param msJhpzh
     */
    public void setMsJhpzh(String msJhpzh) {
        this.msJhpzh = msJhpzh == null ? null : msJhpzh.trim();
    }

    /**
     * @return MS_JXZCBZ
     */
    public String getMsJxzcbz() {
        return msJxzcbz;
    }

    /**
     * @param msJxzcbz
     */
    public void setMsJxzcbz(String msJxzcbz) {
        this.msJxzcbz = msJxzcbz == null ? null : msJxzcbz.trim();
    }

    /**
     * @return MS_JXZCSSQ
     */
    public String getMsJxzcssq() {
        return msJxzcssq;
    }

    /**
     * @param msJxzcssq
     */
    public void setMsJxzcssq(String msJxzcssq) {
        this.msJxzcssq = msJxzcssq == null ? null : msJxzcssq.trim();
    }

    /**
     * @return MS_JXZCJE
     */
    public BigDecimal getMsJxzcje() {
        return msJxzcje;
    }

    /**
     * @param msJxzcje
     */
    public void setMsJxzcje(BigDecimal msJxzcje) {
        this.msJxzcje = msJxzcje;
    }

    /**
     * @return ZMS_FJ
     */
    public String getZmsFj() {
        return zmsFj;
    }

    /**
     * @param zmsFj
     */
    public void setZmsFj(String zmsFj) {
        this.zmsFj = zmsFj == null ? null : zmsFj.trim();
    }

    /**
     * @return ZMS_BZ
     */
    public String getZmsBz() {
        return zmsBz;
    }

    /**
     * @param zmsBz
     */
    public void setZmsBz(String zmsBz) {
        this.zmsBz = zmsBz == null ? null : zmsBz.trim();
    }

    /**
     * @return WSB_YYLX
     */
    public String getWsbYylx() {
        return wsbYylx;
    }

    /**
     * @param wsbYylx
     */
    public void setWsbYylx(String wsbYylx) {
        this.wsbYylx = wsbYylx == null ? null : wsbYylx.trim();
    }

    /**
     * @return WSB_YYSM
     */
    public String getWsbYysm() {
        return wsbYysm;
    }

    /**
     * @param wsbYysm
     */
    public void setWsbYysm(String wsbYysm) {
        this.wsbYysm = wsbYysm == null ? null : wsbYysm.trim();
    }

    /**
     * @return SWSH_RQ
     */
    public Date getSwshRq() {
        return swshRq;
    }

    /**
     * @param swshRq
     */
    public void setSwshRq(Date swshRq) {
        this.swshRq = swshRq;
    }

    /**
     * @return SWSH_ZT
     */
    public String getSwshZt() {
        return swshZt;
    }

    /**
     * @param swshZt
     */
    public void setSwshZt(String swshZt) {
        this.swshZt = swshZt == null ? null : swshZt.trim();
    }

    /**
     * @return SWSH_RY
     */
    public String getSwshRy() {
        return swshRy;
    }

    /**
     * @param swshRy
     */
    public void setSwshRy(String swshRy) {
        this.swshRy = swshRy == null ? null : swshRy.trim();
    }

    /**
     * @return SWSH_HTYJ
     */
    public String getSwshHtyj() {
        return swshHtyj;
    }

    /**
     * @param swshHtyj
     */
    public void setSwshHtyj(String swshHtyj) {
        this.swshHtyj = swshHtyj == null ? null : swshHtyj.trim();
    }

    /**
     * @return CYTSSBJL
     */
    public String getCytssbjl() {
        return cytssbjl;
    }

    /**
     * @param cytssbjl
     */
    public void setCytssbjl(String cytssbjl) {
        this.cytssbjl = cytssbjl == null ? null : cytssbjl.trim();
    }

    /**
     * @return HGCJFS_DM
     */
    public String getHgcjfsDm() {
        return hgcjfsDm;
    }

    /**
     * @param hgcjfsDm
     */
    public void setHgcjfsDm(String hgcjfsDm) {
        this.hgcjfsDm = hgcjfsDm == null ? null : hgcjfsDm.trim();
    }

    @Override
    public String toString() {
        String sb = getClass().getSimpleName() +
                " [" +
                "Hash = " + hashCode() +
                ", djxh=" + djxh +
                ", ckbgdh=" + ckbgdh +
                ", uuid=" + uuid +
                ", swjgdm=" + swjgdm +
                ", nsrsbh=" + nsrsbh +
                ", nsrmc=" + nsrmc +
                ", tsjsffdm=" + tsjsffdm +
                ", ckrq1=" + ckrq1 +
                ", ckspDm=" + ckspDm +
                ", gfhhgspmc=" + gfhhgspmc +
                ", jgfsDm=" + jgfsDm +
                ", mylaj=" + mylaj +
                ", rmblaj=" + rmblaj +
                ", dyjldwDm=" + dyjldwDm +
                ", cksl=" + cksl +
                ", wsbsl=" + wsbsl +
                ", zssl=" + zssl +
                ", tsl=" + tsl +
                ", sjly=" + sjly +
                ", cjrq=" + cjrq +
                ", zmtbz=" + zmtbz +
                ", qyqrRq=" + qyqrRq +
                ", qyqrZt=" + qyqrZt +
                ", zmsSbssq=" + zmsSbssq +
                ", zsYsxse=" + zsYsxse +
                ", zsJtxxse=" + zsJtxxse +
                ", zmsCkfphm=" + zmsCkfphm +
                ", msMsxse=" + msMsxse +
                ", msJhpzhbz=" + msJhpzhbz +
                ", msJhpzh=" + msJhpzh +
                ", msJxzcbz=" + msJxzcbz +
                ", msJxzcssq=" + msJxzcssq +
                ", msJxzcje=" + msJxzcje +
                ", zmsFj=" + zmsFj +
                ", zmsBz=" + zmsBz +
                ", wsbYylx=" + wsbYylx +
                ", wsbYysm=" + wsbYysm +
                ", swshRq=" + swshRq +
                ", swshZt=" + swshZt +
                ", swshRy=" + swshRy +
                ", swshHtyj=" + swshHtyj +
                ", cytssbjl=" + cytssbjl +
                ", hgcjfsDm=" + hgcjfsDm +
                ", serialVersionUID=" + serialVersionUID +
                "]";
        return sb;
    }
}