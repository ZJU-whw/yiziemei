package com.tl.bjts.swgl.cxfw.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.*;

@Table(name = "FXGL_SZ_SPFXCK")
public class FxglSpfxckModel implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "TSSWJG_DM")
    private String tsswjgDm;

    @ExcelSetting(colTitleName = "填报单位",isFirst = true)
    @Column(name = "TSSWJG_MC")
    private String tsswjgMc;

    @ExcelSetting(colTitleName = "填表人")
    @Column(name = "TBR")
    private String tbr;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "填表日期")
    @Column(name = "TBRQ")
    private Date tbrq;

    @ExcelSetting(colTitleName = "适用机关范围")
    @Column(name = "GZ_FW_SWJG")
    private String gzFwSwjg;

    @Dict("syfw")
    @ExcelSetting(colTitleName = "适用业务范围")
    @Column(name = "GZ_FW_DATA")
    private String gzFwData;

    @ExcelSetting(colTitleName = "规则名称")
    @Column(name = "GZ_MC")
    private String gzMc;

    @ExcelSetting(colTitleName = "风险描述")
    @Column(name = "GZ_FXMS")
    private String gzFxms;

    @ExcelSetting(colTitleName = "商品代码")
    @Column(name = "GZ_SPDM")
    private String gzSpdm;

    @ExcelSetting(colTitleName = "商品名称")
    @Column(name = "GZ_SPMC")
    private String gzSpmc;

    @ExcelSetting(colTitleName = "规格型号")
    @Column(name = "GZ_GGXH")
    private String gzGgxh;

    @ExcelSetting(colTitleName = "出口口岸")
    @Column(name = "GZ_CKKA")
    private String gzCkka;

    @ExcelSetting(colTitleName = "出口国别")
    @Column(name = "GZ_CKGB")
    private String gzCkgb;

    @ExcelSetting(colTitleName = "货源地")
    @Column(name = "GZ_HYD")
    private String gzHyd;

    @ExcelSetting(colTitleName = "单价范围起")
    @Column(name = "GZ_DJQ")
    private BigDecimal gzDjq;

    @ExcelSetting(colTitleName = "单价范围止")
    @Column(name = "GZ_DJZ")
    private BigDecimal gzDjz;

    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "有效期止")
    @Column(name = "GZ_YXQZ")
    private Date gzYxqz;

    @ExcelSetting(colTitleName = "生成短信提醒标志")
    @Column(name = "GZ_DXTXBZ")
    private String gzDxtxbz;

    @Column(name = "QYBJ")
    private String qybj;

    @ExcelSetting(colTitleName = "总价范围起")
    @Column(name = "GZ_ZJQ")
    private BigDecimal gzZjq;

    @ExcelSetting(colTitleName = "总价范围止")
    @Column(name = "GZ_ZJZ")
    private BigDecimal gzZjz;

    private static final long serialVersionUID = 1L;

    public BigDecimal getGzZjq() {
        return this.gzZjq;

    }

    public void setGzZjq(BigDecimal gzZjq) {
        this.gzZjq = gzZjq;
    }

    public BigDecimal getGzZjz() {
        return this.gzZjz;

    }

    public void setGzZjz(BigDecimal gzZjz) {
        this.gzZjz = gzZjz;
    }

    public String getTsswjgMc() {
        return this.tsswjgMc;

    }

    public void setTsswjgMc(String tsswjgMc) {
        this.tsswjgMc = tsswjgMc;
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
     * @return GZ_FW_SWJG
     */
    public String getGzFwSwjg() {
        return gzFwSwjg;
    }

    /**
     * @param gzFwSwjg
     */
    public void setGzFwSwjg(String gzFwSwjg) {
        this.gzFwSwjg = gzFwSwjg == null ? null : gzFwSwjg.trim();
    }

    /**
     * @return GZ_FW_DATA
     */
    public String getGzFwData() {
        return gzFwData;
    }

    /**
     * @param gzFwData
     */
    public void setGzFwData(String gzFwData) {
        this.gzFwData = gzFwData == null ? null : gzFwData.trim();
    }

    /**
     * @return GZ_MC
     */
    public String getGzMc() {
        return gzMc;
    }

    /**
     * @param gzMc
     */
    public void setGzMc(String gzMc) {
        this.gzMc = gzMc == null ? null : gzMc.trim();
    }

    /**
     * @return GZ_FXMS
     */
    public String getGzFxms() {
        return gzFxms;
    }

    /**
     * @param gzFxms
     */
    public void setGzFxms(String gzFxms) {
        this.gzFxms = gzFxms == null ? null : gzFxms.trim();
    }

    /**
     * @return GZ_SPDM
     */
    public String getGzSpdm() {
        return gzSpdm;
    }

    /**
     * @param gzSpdm
     */
    public void setGzSpdm(String gzSpdm) {
        this.gzSpdm = gzSpdm == null ? null : gzSpdm.trim();
    }

    /**
     * @return GZ_SPMC
     */
    public String getGzSpmc() {
        return gzSpmc;
    }

    /**
     * @param gzSpmc
     */
    public void setGzSpmc(String gzSpmc) {
        this.gzSpmc = gzSpmc == null ? null : gzSpmc.trim();
    }

    /**
     * @return GZ_GGXH
     */
    public String getGzGgxh() {
        return gzGgxh;
    }

    /**
     * @param gzGgxh
     */
    public void setGzGgxh(String gzGgxh) {
        this.gzGgxh = gzGgxh == null ? null : gzGgxh.trim();
    }

    /**
     * @return GZ_CKKA
     */
    public String getGzCkka() {
        return gzCkka;
    }

    /**
     * @param gzCkka
     */
    public void setGzCkka(String gzCkka) {
        this.gzCkka = gzCkka == null ? null : gzCkka.trim();
    }

    /**
     * @return GZ_CKGB
     */
    public String getGzCkgb() {
        return gzCkgb;
    }

    /**
     * @param gzCkgb
     */
    public void setGzCkgb(String gzCkgb) {
        this.gzCkgb = gzCkgb == null ? null : gzCkgb.trim();
    }

    /**
     * @return GZ_HYD
     */
    public String getGzHyd() {
        return gzHyd;
    }

    /**
     * @param gzHyd
     */
    public void setGzHyd(String gzHyd) {
        this.gzHyd = gzHyd == null ? null : gzHyd.trim();
    }

    /**
     * @return GZ_DJQ
     */
    public BigDecimal getGzDjq() {
        return gzDjq;
    }

    /**
     * @param gzDjq
     */
    public void setGzDjq(BigDecimal gzDjq) {
        this.gzDjq = gzDjq;
    }

    /**
     * @return GZ_DJZ
     */
    public BigDecimal getGzDjz() {
        return gzDjz;
    }

    /**
     * @param gzDjz
     */
    public void setGzDjz(BigDecimal gzDjz) {
        this.gzDjz = gzDjz;
    }

    /**
     * @return GZ_YXQZ
     */
    public Date getGzYxqz() {
        return gzYxqz;
    }

    /**
     * @param gzYxqz
     */
    public void setGzYxqz(Date gzYxqz) {
        this.gzYxqz = gzYxqz;
    }

    /**
     * @return GZ_DXTXBZ
     */
    public String getGzDxtxbz() {
        return gzDxtxbz;
    }

    /**
     * @param gzDxtxbz
     */
    public void setGzDxtxbz(String gzDxtxbz) {
        this.gzDxtxbz = gzDxtxbz == null ? null : gzDxtxbz.trim();
    }

    /**
     * @return QYBJ
     */
    public String getQybj() {
        return qybj;
    }

    /**
     * @param qybj
     */
    public void setQybj(String qybj) {
        this.qybj = qybj == null ? null : qybj.trim();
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
        sb.append(", gzFwSwjg=").append(gzFwSwjg);
        sb.append(", gzFwData=").append(gzFwData);
        sb.append(", gzMc=").append(gzMc);
        sb.append(", gzFxms=").append(gzFxms);
        sb.append(", gzSpdm=").append(gzSpdm);
        sb.append(", gzSpmc=").append(gzSpmc);
        sb.append(", gzGgxh=").append(gzGgxh);
        sb.append(", gzCkka=").append(gzCkka);
        sb.append(", gzCkgb=").append(gzCkgb);
        sb.append(", gzHyd=").append(gzHyd);
        sb.append(", gzDjq=").append(gzDjq);
        sb.append(", gzDjz=").append(gzDjz);
        sb.append(", gzYxqz=").append(gzYxqz);
        sb.append(", gzDxtxbz=").append(gzDxtxbz);
        sb.append(", qybj=").append(qybj);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}