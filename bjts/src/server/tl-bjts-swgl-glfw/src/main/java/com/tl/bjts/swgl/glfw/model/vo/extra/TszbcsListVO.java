package com.tl.bjts.swgl.glfw.model.vo.extra;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;
import java.math.BigDecimal;

/**
 * 描述:退税指标测算查询vo
 * 作者 likun
 * 时间 2020-06-04 14:16
 */
public class TszbcsListVO {
    @ExcelSetting(colTitleName = "月份",isFirst=true)
    private String tjyf;
    @ExcelSetting(colTitleName = "社会信用代码")
    private String shxydm;
    @ExcelSetting(colTitleName = "企业名称")
    private String  nsrmc;

    @Dict("zdbz_qy")
    @ExcelSetting(colTitleName = "企业重点标志")
    private String zdbz;
    @Dict("js_mode")
    @ExcelSetting(colTitleName = "退税计算方式")
    private String tsjsfs_dm;
    @Dict("djzclx")
    @ExcelSetting(colTitleName = "经济类型")
    private String  jjlx;

    @ExcelSetting(colTitleName = "去年出口规模")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sndckgm;

    @ExcelSetting(colTitleName = "去年申报出口额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sndsbcke;

    @ExcelSetting(colTitleName = "主要出口国别")
    private String zymyg;
    @ExcelSetting(colTitleName = "主要商品代码")
    private String zyspmc;

    @ExcelSetting(colTitleName = "出口额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal ckxse;

    @ExcelSetting(colTitleName = "免抵额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal mde;

    @ExcelSetting(colTitleName = "退税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal tse;

    @ExcelSetting(colTitleName = "出口额环比")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal ckhblv;

    @ExcelSetting(colTitleName = "退税额环比")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal tshblv;

    @ExcelSetting(colTitleName = "可申报出口额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_ksbcke;

    @ExcelSetting(colTitleName = "申报出口额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_sbcke;

    @ExcelSetting(colTitleName = "申报免抵额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_mde;

    @ExcelSetting(colTitleName = "申报退税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal jdtj_tse;

    @ExcelSetting(colTitleName = "近六个月未申报进项发票税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal wsb_jxfpse;
    @ExcelSetting(colTitleName = "上月开票（专票）销项税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sykp_xxse;
    @ExcelSetting(colTitleName = "上月购货（专票）进项税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sykp_jxse;
    @ExcelSetting(colTitleName = "上期留抵税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal sqldse;
    @ExcelSetting(colTitleName = "免抵退应退税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal mdtytse;
    @ExcelSetting(colTitleName = "期末留底(测算)")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal qmldse;

    @ExcelSetting(colTitleName = "退税额环比波动20%及其以上原因",width = 40,isLast = true)
    private String hbycyy;

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getJjlx() {
        return jjlx;
    }

    public void setJjlx(String jjlx) {
        this.jjlx = jjlx;
    }

    public BigDecimal getSndckgm() {
        return sndckgm;
    }

    public void setSndckgm(BigDecimal sndckgm) {
        this.sndckgm = sndckgm;
    }

    public BigDecimal getSndsbcke() {
        return sndsbcke;
    }

    public void setSndsbcke(BigDecimal sndsbcke) {
        this.sndsbcke = sndsbcke;
    }

    public String getZymyg() {
        return zymyg;
    }

    public void setZymyg(String zymyg) {
        this.zymyg = zymyg;
    }

    public String getZyspmc() {
        return zyspmc;
    }

    public void setZyspmc(String zyspmc) {
        this.zyspmc = zyspmc;
    }

    public String getTjyf() {
        return tjyf;
    }

    public void setTjyf(String tjyf) {
        this.tjyf = tjyf;
    }

    public BigDecimal getCkxse() {
        return ckxse;
    }

    public void setCkxse(BigDecimal ckxse) {
        this.ckxse = ckxse;
    }

    public BigDecimal getMde() {
        return mde;
    }

    public void setMde(BigDecimal mde) {
        this.mde = mde;
    }

    public BigDecimal getTse() {
        return tse;
    }

    public void setTse(BigDecimal tse) {
        this.tse = tse;
    }

    public BigDecimal getCkhblv() {
        return ckhblv;
    }

    public void setCkhblv(BigDecimal ckhblv) {
        this.ckhblv = ckhblv;
    }

    public BigDecimal getTshblv() {
        return tshblv;
    }

    public void setTshblv(BigDecimal tshblv) {
        this.tshblv = tshblv;
    }

    public String getHbycyy() {
        return hbycyy;
    }

    public void setHbycyy(String hbycyy) {
        this.hbycyy = hbycyy;
    }

    public BigDecimal getJdtj_ksbcke() {
        return jdtj_ksbcke;
    }

    public void setJdtj_ksbcke(BigDecimal jdtj_ksbcke) {
        this.jdtj_ksbcke = jdtj_ksbcke;
    }

    public BigDecimal getJdtj_sbcke() {
        return jdtj_sbcke;
    }

    public void setJdtj_sbcke(BigDecimal jdtj_sbcke) {
        this.jdtj_sbcke = jdtj_sbcke;
    }

    public BigDecimal getJdtj_mde() {
        return jdtj_mde;
    }

    public void setJdtj_mde(BigDecimal jdtj_mde) {
        this.jdtj_mde = jdtj_mde;
    }

    public BigDecimal getJdtj_tse() {
        return jdtj_tse;
    }

    public void setJdtj_tse(BigDecimal jdtj_tse) {
        this.jdtj_tse = jdtj_tse;
    }

    public String getTsjsfs_dm() {
        return tsjsfs_dm;
    }

    public void setTsjsfs_dm(String tsjsfs_dm) {
        this.tsjsfs_dm = tsjsfs_dm;
    }

    public BigDecimal getWsb_jxfpse() {
        return wsb_jxfpse;
    }

    public void setWsb_jxfpse(BigDecimal wsb_jxfpse) {
        this.wsb_jxfpse = wsb_jxfpse;
    }

    public BigDecimal getSykp_xxse() {
        return sykp_xxse;
    }

    public void setSykp_xxse(BigDecimal sykp_xxse) {
        this.sykp_xxse = sykp_xxse;
    }

    public BigDecimal getSykp_jxse() {
        return sykp_jxse;
    }

    public void setSykp_jxse(BigDecimal sykp_jxse) {
        this.sykp_jxse = sykp_jxse;
    }

    public BigDecimal getSqldse() {
        return sqldse;
    }

    public void setSqldse(BigDecimal sqldse) {
        this.sqldse = sqldse;
    }

    public BigDecimal getMdtytse() {
        return mdtytse;
    }

    public void setMdtytse(BigDecimal mdtytse) {
        this.mdtytse = mdtytse;
    }

    public BigDecimal getQmldse() {
        return qmldse;
    }

    public void setQmldse(BigDecimal qmldse) {
        this.qmldse = qmldse;
    }

    public String getZdbz() {
        return zdbz;
    }

    public void setZdbz(String zdbz) {
        this.zdbz = zdbz;
    }

    @Override
    public String toString() {
        return "TszbcsListVO{" +
                "tjyf='" + tjyf + '\'' +
                ", shxydm='" + shxydm + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", zdbz='" + zdbz + '\'' +
                ", tsjsfs_dm='" + tsjsfs_dm + '\'' +
                ", jjlx='" + jjlx + '\'' +
                ", sndckgm=" + sndckgm +
                ", sndsbcke=" + sndsbcke +
                ", zymyg='" + zymyg + '\'' +
                ", zyspmc='" + zyspmc + '\'' +
                ", ckxse=" + ckxse +
                ", mde=" + mde +
                ", tse=" + tse +
                ", ckhblv=" + ckhblv +
                ", tshblv=" + tshblv +
                ", jdtj_ksbcke=" + jdtj_ksbcke +
                ", jdtj_sbcke=" + jdtj_sbcke +
                ", jdtj_mde=" + jdtj_mde +
                ", jdtj_tse=" + jdtj_tse +
                ", wsb_jxfpse=" + wsb_jxfpse +
                ", sykp_xxse=" + sykp_xxse +
                ", sykp_jxse=" + sykp_jxse +
                ", sqldse=" + sqldse +
                ", mdtytse=" + mdtytse +
                ", qmldse=" + qmldse +
                ", hbycyy='" + hbycyy + '\'' +
                '}';
    }
}
