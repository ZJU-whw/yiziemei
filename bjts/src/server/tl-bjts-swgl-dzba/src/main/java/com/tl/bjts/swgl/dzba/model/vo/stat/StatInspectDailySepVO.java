package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 日常审单核查情况(分户)统计返回vo
 * @作者: likun
 * @时间: 2022/3/3 9:50
 */
public class StatInspectDailySepVO {
    private String swjgdm; //税务机关代码(前端隐藏)
    @ExcelSetting(colTitleName = "税务机关",width = 20,isFirst = true)
    private String swjgmc; //税务机关(前端显示)
    @ExcelSetting(colTitleName = "纳税人识别号",width = 20)
    private String nsrsbh; // 纳税人识别号
    @ExcelSetting(colTitleName = "纳税人名称",width = 25)
    private String nsrmc; // 纳税人名称
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型",width = 17)
    private String qylx; //企业类型(已转换为中文)
    @ExcelSetting(colTitleName = "登记状态", width = 17)
    private String djzt;    //登记状态：已登记，未登记
    @ExcelSetting(colTitleName = "核查业务笔数",width = 18)
    private Integer hcYwbs; //核查业务笔数
    @ExcelSetting(colTitleName = "核查总出口额(美元)",width = 20)
    private BigDecimal hcZcke; //核查总出口额(美元)
    @ExcelSetting(colTitleName = "核查总退免税额",width = 18)
    private BigDecimal hcZtmse; //核查总退免税额
    @ExcelSetting(colTitleName = "核查问题业务笔数",width = 21)
    private Integer hcYwbsWt; //核查问题业务笔数
    @ExcelSetting(colTitleName = "问题业务出口额(美元)",width = 23)
    private BigDecimal hcCkeWt; //问题业务出口额(美元)
    @ExcelSetting(colTitleName = "问题业务退免税额",width = 21)
    private BigDecimal hcTmseWt; //问题业务退免税额
    @ExcelSetting(colTitleName = "三新预警-核查业务笔数",width = 24)
    private Integer hcYwbsYj; //核查业务笔数-三新预警
    @ExcelSetting(colTitleName = "三新预警-核查总出口额(美元)",width = 30)
    private BigDecimal hcZckeYj; //核查总出口额(美元)-三新预警
    @ExcelSetting(colTitleName = "三新预警-核查总退免税额",width = 26)
    private BigDecimal hcZtmseYj; //核查总退免税额-三新预警
    @ExcelSetting(colTitleName = "三新预警-核查问题业务笔数",width = 26)
    private Integer hcYwbsWtYj; //核查问题业务笔数-三新预警
    @ExcelSetting(colTitleName = "三新预警-问题业务出口额(美元)",width = 30)
    private BigDecimal hcCkeWtYj; //问题业务出口额(美元)-三新预警
    @ExcelSetting(colTitleName = "三新预警-问题业务退免税额",width = 28,isLast = true)
    private BigDecimal hcTmseWtYj; // 问题业务退免税额-三新预警

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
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

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public Integer getHcYwbs() {
        return hcYwbs;
    }

    public void setHcYwbs(Integer hcYwbs) {
        this.hcYwbs = hcYwbs;
    }

    public BigDecimal getHcZcke() {
        return hcZcke;
    }

    public void setHcZcke(BigDecimal hcZcke) {
        this.hcZcke = hcZcke;
    }

    public BigDecimal getHcZtmse() {
        return hcZtmse;
    }

    public void setHcZtmse(BigDecimal hcZtmse) {
        this.hcZtmse = hcZtmse;
    }

    public Integer getHcYwbsWt() {
        return hcYwbsWt;
    }

    public void setHcYwbsWt(Integer hcYwbsWt) {
        this.hcYwbsWt = hcYwbsWt;
    }

    public BigDecimal getHcCkeWt() {
        return hcCkeWt;
    }

    public void setHcCkeWt(BigDecimal hcCkeWt) {
        this.hcCkeWt = hcCkeWt;
    }

    public BigDecimal getHcTmseWt() {
        return hcTmseWt;
    }

    public void setHcTmseWt(BigDecimal hcTmseWt) {
        this.hcTmseWt = hcTmseWt;
    }

    public Integer getHcYwbsYj() {
        return hcYwbsYj;
    }

    public void setHcYwbsYj(Integer hcYwbsYj) {
        this.hcYwbsYj = hcYwbsYj;
    }

    public BigDecimal getHcZckeYj() {
        return hcZckeYj;
    }

    public void setHcZckeYj(BigDecimal hcZckeYj) {
        this.hcZckeYj = hcZckeYj;
    }

    public BigDecimal getHcZtmseYj() {
        return hcZtmseYj;
    }

    public void setHcZtmseYj(BigDecimal hcZtmseYj) {
        this.hcZtmseYj = hcZtmseYj;
    }

    public Integer getHcYwbsWtYj() {
        return hcYwbsWtYj;
    }

    public void setHcYwbsWtYj(Integer hcYwbsWtYj) {
        this.hcYwbsWtYj = hcYwbsWtYj;
    }

    public BigDecimal getHcCkeWtYj() {
        return hcCkeWtYj;
    }

    public void setHcCkeWtYj(BigDecimal hcCkeWtYj) {
        this.hcCkeWtYj = hcCkeWtYj;
    }

    public BigDecimal getHcTmseWtYj() {
        return hcTmseWtYj;
    }

    public void setHcTmseWtYj(BigDecimal hcTmseWtYj) {
        this.hcTmseWtYj = hcTmseWtYj;
    }


    public String getDjzt() {
        return djzt;
    }

    public void setDjzt(String djzt) {
        this.djzt = djzt;
    }

    @Override
    public String toString() {
        return "StatInspectDailySepVO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", qylx='" + qylx + '\'' +
                ", hcYwbs=" + hcYwbs +
                ", hcZcke=" + hcZcke +
                ", hcZtmse=" + hcZtmse +
                ", hcYwbsWt=" + hcYwbsWt +
                ", hcCkeWt=" + hcCkeWt +
                ", hcTmseWt=" + hcTmseWt +
                ", hcYwbsYj=" + hcYwbsYj +
                ", hcZckeYj=" + hcZckeYj +
                ", hcZtmseYj=" + hcZtmseYj +
                ", hcYwbsWtYj=" + hcYwbsWtYj +
                ", hcCkeWtYj=" + hcCkeWtYj +
                ", hcTmseWtYj=" + hcTmseWtYj +
                ", djzt=" + djzt +
                '}';
    }
}
