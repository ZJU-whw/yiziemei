package com.tl.bjts.swgl.glfw.model.vo.tseyc;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @Author whg
 * @create 2024/5/10 16:49
 * @description：
 */
public class TseYcQueryLogVO {

    /**
     * 税务机关代码
     */
    private String swjgDm;

    /**
     * 税务机关名称
     */
    @ExcelSetting(colTitleName = "税务机关名称",isFirst=true)
    private String swjgMc;

    /**
     * 纳税人识别号
     */
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;

    /**
     * 纳税人名称
     */
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;

    /**
     * 退税计算方式
     */
    @ExcelSetting(colTitleName = "退税计算方式")
    private String tsjsfs;

    /**
     * 预测退税额
     */
    @ExcelSetting(colTitleName = "预测退税额")
    private BigDecimal yctse;

    /**
     * 统计年月
     */
    @ExcelSetting(colTitleName = "统计年月")
    private String tjny;

    /**
     * 申报所属期批次
     */
    @ExcelSetting(colTitleName = "申报所属期批次")
    private String sbnypc;

    /**
     * 申报退税额
     */
    @ExcelSetting(colTitleName = "申报退税额")
    private BigDecimal sbtse;

    /**
     * 处理动作
     */
    @ExcelSetting(colTitleName = "处理动作")
    private String cldz;

    /**
     * 原因说明
     */
    @ExcelSetting(colTitleName = "原因说明")
    private String yysm;

    /**
     * 创建时间
     */
    private String crtime;

    public String getSwjgDm() {
        return swjgDm;
    }

    public void setSwjgDm(String swjgDm) {
        this.swjgDm = swjgDm;
    }

    public String getSwjgMc() {
        return swjgMc;
    }

    public void setSwjgMc(String swjgMc) {
        this.swjgMc = swjgMc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public BigDecimal getYctse() {
        return yctse;
    }

    public void setYctse(BigDecimal yctse) {
        this.yctse = yctse;
    }

    public String getTjny() {
        return tjny;
    }

    public void setTjny(String tjny) {
        this.tjny = tjny;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public BigDecimal getSbtse() {
        return sbtse;
    }

    public void setSbtse(BigDecimal sbtse) {
        this.sbtse = sbtse;
    }

    public String getCldz() {
        return cldz;
    }

    public void setCldz(String cldz) {
        this.cldz = cldz;
    }

    public String getYysm() {
        return yysm;
    }

    public void setYysm(String yysm) {
        this.yysm = yysm;
    }

    public String getCrtime() {
        return crtime;
    }

    public void setCrtime(String crtime) {
        this.crtime = crtime;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
