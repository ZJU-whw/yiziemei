package com.tl.bjts.swgl.cxfw.model.vo.sbsjvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述:  生产企业申报数据
 * @作者: likun
 * @时间: 2021/5/20 14:14
 */
public class ScqySbsjVO implements Serializable{
    private static final long serialVersionUID = 758592353670862300L;
    private String  ssq;
    private String  sbxh;
    private String  ckfph;
    private String  ckbgdh;
    private String  dlckhwzmhm;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ckrq_1;
    private String  cksp_dm;
    private String  sbhgspmc;
    private String  hgjldwmc;
    private BigDecimal cksl;
    private BigDecimal  mylaj;
    private BigDecimal  rmblaj;
    private BigDecimal  zssl;
    private BigDecimal  tsl;
    private BigDecimal  tzhjhfpl;
    private BigDecimal  jljgbsjkljzcjsjg;
    private BigDecimal  gngjmsycljg;
    private BigDecimal  mdtsbdmzhdkse;
    private BigDecimal  mdtse;
    private String  jljgszch;
    private String  cktmsywlxmcjh;
    private String  mdtsny;
    @Dict("sf_str")
    private String  byblbz;
    @Dict("sf_str")
    private String  bytsbz;
    @Dict("sf_str")
    private String   chbz;
    @Dict("sbsj_sjly")
    private String  sjly;

    public String getSsq() {
        return ssq;
    }

    public void setSsq(String ssq) {
        this.ssq = ssq;
    }

    public String getSbxh() {
        return sbxh;
    }

    public void setSbxh(String sbxh) {
        this.sbxh = sbxh;
    }

    public String getCkfph() {
        return ckfph;
    }

    public void setCkfph(String ckfph) {
        this.ckfph = ckfph;
    }

    public String getCkbgdh() {
        return ckbgdh;
    }

    public void setCkbgdh(String ckbgdh) {
        this.ckbgdh = ckbgdh;
    }

    public String getDlckhwzmhm() {
        return dlckhwzmhm;
    }

    public void setDlckhwzmhm(String dlckhwzmhm) {
        this.dlckhwzmhm = dlckhwzmhm;
    }

    public Date getCkrq_1() {
        return ckrq_1;
    }

    public void setCkrq_1(Date ckrq_1) {
        this.ckrq_1 = ckrq_1;
    }

    public String getCksp_dm() {
        return cksp_dm;
    }

    public void setCksp_dm(String cksp_dm) {
        this.cksp_dm = cksp_dm;
    }

    public String getSbhgspmc() {
        return sbhgspmc;
    }

    public void setSbhgspmc(String sbhgspmc) {
        this.sbhgspmc = sbhgspmc;
    }

    public String getHgjldwmc() {
        return hgjldwmc;
    }

    public void setHgjldwmc(String hgjldwmc) {
        this.hgjldwmc = hgjldwmc;
    }

    public BigDecimal getCksl() {
        return cksl;
    }

    public void setCksl(BigDecimal cksl) {
        this.cksl = cksl;
    }

    public BigDecimal getMylaj() {
        return mylaj;
    }

    public void setMylaj(BigDecimal mylaj) {
        this.mylaj = mylaj;
    }

    public BigDecimal getRmblaj() {
        return rmblaj;
    }

    public void setRmblaj(BigDecimal rmblaj) {
        this.rmblaj = rmblaj;
    }

    public BigDecimal getZssl() {
        return zssl;
    }

    public void setZssl(BigDecimal zssl) {
        this.zssl = zssl;
    }

    public BigDecimal getTsl() {
        return tsl;
    }

    public void setTsl(BigDecimal tsl) {
        this.tsl = tsl;
    }

    public BigDecimal getTzhjhfpl() {
        return tzhjhfpl;
    }

    public void setTzhjhfpl(BigDecimal tzhjhfpl) {
        this.tzhjhfpl = tzhjhfpl;
    }

    public BigDecimal getJljgbsjkljzcjsjg() {
        return jljgbsjkljzcjsjg;
    }

    public void setJljgbsjkljzcjsjg(BigDecimal jljgbsjkljzcjsjg) {
        this.jljgbsjkljzcjsjg = jljgbsjkljzcjsjg;
    }

    public BigDecimal getGngjmsycljg() {
        return gngjmsycljg;
    }

    public void setGngjmsycljg(BigDecimal gngjmsycljg) {
        this.gngjmsycljg = gngjmsycljg;
    }

    public BigDecimal getMdtsbdmzhdkse() {
        return mdtsbdmzhdkse;
    }

    public void setMdtsbdmzhdkse(BigDecimal mdtsbdmzhdkse) {
        this.mdtsbdmzhdkse = mdtsbdmzhdkse;
    }

    public BigDecimal getMdtse() {
        return mdtse;
    }

    public void setMdtse(BigDecimal mdtse) {
        this.mdtse = mdtse;
    }

    public String getJljgszch() {
        return jljgszch;
    }

    public void setJljgszch(String jljgszch) {
        this.jljgszch = jljgszch;
    }

    public String getCktmsywlxmcjh() {
        return cktmsywlxmcjh;
    }

    public void setCktmsywlxmcjh(String cktmsywlxmcjh) {
        this.cktmsywlxmcjh = cktmsywlxmcjh;
    }

    public String getMdtsny() {
        return mdtsny;
    }

    public void setMdtsny(String mdtsny) {
        this.mdtsny = mdtsny;
    }

    public String getByblbz() {
        return byblbz;
    }

    public void setByblbz(String byblbz) {
        this.byblbz = byblbz;
    }

    public String getBytsbz() {
        return bytsbz;
    }

    public void setBytsbz(String bytsbz) {
        this.bytsbz = bytsbz;
    }

    public String getChbz() {
        return chbz;
    }

    public void setChbz(String chbz) {
        this.chbz = chbz;
    }

    public String getSjly() {
        return sjly;
    }

    public void setSjly(String sjly) {
        this.sjly = sjly;
    }
}
