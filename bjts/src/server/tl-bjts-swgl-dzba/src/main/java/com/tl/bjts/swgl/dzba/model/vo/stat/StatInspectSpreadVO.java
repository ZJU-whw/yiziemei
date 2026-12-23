package com.tl.bjts.swgl.dzba.model.vo.stat;

import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 单证备案推广情况统计对象
 * @作者: likun
 * @时间: 2022/3/3 17:00
 */
public class StatInspectSpreadVO {
    private String swjgdm; //税务机关代码(前端隐藏)
    @ExcelSetting(colTitleName = "地区",width = 14,isFirst = true)
    private String district; //地区
    @ExcelSetting(colTitleName = "1,2021年申报户数",width = 20)
    private Integer ckqyhsSnd; //2021年申报户数
    @ExcelSetting(colTitleName = "2,总开通户数",width = 15)
    private Integer szhDjhsZs; //总开通户数
    @ExcelSetting(colTitleName = "3,总开通比例2/1(%)",width = 22)
    private BigDecimal ktbl21; //3、总开通比例(3=2/1)
    @ExcelSetting(colTitleName = "4,已备案户数",width = 18)
    private Integer ybaHs; //4、已备案户数
    @ExcelSetting(colTitleName = "5,已备案户与总开通户占比4/2(%)",width = 33)
    private BigDecimal ktbl42; //已备案户与总开通户占比(4/2)
    @ExcelSetting(colTitleName = "6,统计期内开通户数",width = 22)
    private Integer szhDjhs; //统计期内开通户数
    @ExcelSetting(colTitleName = "7,总申报批次数",width = 20)
    private Integer sbpcZs; //总申报批次数
    @ExcelSetting(colTitleName = "8,应备案批次数",width = 20)
    private Integer dbaPcs; //应备案批次数
    @ExcelSetting(colTitleName = "9,已备案批次数",width = 20)
    private Integer ybaPcs; //9，已备案批次数
    @ExcelSetting(colTitleName = "10,已备案与总申报批次占比10=9/7(%)",width = 36)
    private BigDecimal babl97; //10，已备案与总申报批次占比10=9/7
    @ExcelSetting(colTitleName = "11,已备案与应备案批次占比11=9/8(%)",width = 36)
    private BigDecimal babl98; //11,已备案与应备案批次占比11=9/8
    @ExcelSetting(colTitleName = "12,应备案业务数",width = 18)
    private Integer dbaYws; //12,应备案业务数
    @ExcelSetting(colTitleName = "13,已备案业务数",width = 18)
    private Integer ybaYws; //13,已备案业务数
    @ExcelSetting(colTitleName = "14,已备案业务占比14=13/12(%)",width = 28)
    private BigDecimal ybaYwZb; //已备案业务占比14=13/12
    @ExcelSetting(colTitleName = "15,申报退免税额",width = 18)
    private BigDecimal sbTmse; //备案比例12/9(%)
    @ExcelSetting(colTitleName = "16,应备案退免税额",width = 20)
    private BigDecimal dbaTmse; //应备案退免税额
    @ExcelSetting(colTitleName = "17,已备案退免税额",width = 20)
    private BigDecimal ybaTmse; //17,已备案退免税额
    @ExcelSetting(colTitleName = "18,已备案与总申报退免税额占比18=17/15(%)",width = 40)
    private BigDecimal tmseZb1715; //18,已备案与总申报退免税额占比18=17/15
    @ExcelSetting(colTitleName = "19,已备案与应备案退免税额占比19=17/16(%)",width = 40)
    private BigDecimal tmseZb1716; //19,备案完成税额
    @ExcelSetting(colTitleName = "20,备案单证份数",width = 18,isLast = true)
    private Integer baDzfs; //备案单证份数

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Integer getCkqyhsSnd() {
        return ckqyhsSnd;
    }

    public void setCkqyhsSnd(Integer ckqyhsSnd) {
        this.ckqyhsSnd = ckqyhsSnd;
    }

    public Integer getSzhDjhsZs() {
        return szhDjhsZs;
    }

    public void setSzhDjhsZs(Integer szhDjhsZs) {
        this.szhDjhsZs = szhDjhsZs;
    }

    public BigDecimal getKtbl21() {
        return ktbl21;
    }

    public void setKtbl21(BigDecimal ktbl21) {
        this.ktbl21 = ktbl21;
    }

    public Integer getYbaHs() {
        return ybaHs;
    }

    public void setYbaHs(Integer ybaHs) {
        this.ybaHs = ybaHs;
    }

    public BigDecimal getKtbl42() {
        return ktbl42;
    }

    public void setKtbl42(BigDecimal ktbl42) {
        this.ktbl42 = ktbl42;
    }

    public Integer getSzhDjhs() {
        return szhDjhs;
    }

    public void setSzhDjhs(Integer szhDjhs) {
        this.szhDjhs = szhDjhs;
    }

    public Integer getSbpcZs() {
        return sbpcZs;
    }

    public void setSbpcZs(Integer sbpcZs) {
        this.sbpcZs = sbpcZs;
    }

    public Integer getDbaPcs() {
        return dbaPcs;
    }

    public void setDbaPcs(Integer dbaPcs) {
        this.dbaPcs = dbaPcs;
    }

    public Integer getYbaPcs() {
        return ybaPcs;
    }

    public void setYbaPcs(Integer ybaPcs) {
        this.ybaPcs = ybaPcs;
    }

    public BigDecimal getBabl97() {
        return babl97;
    }

    public void setBabl97(BigDecimal babl97) {
        this.babl97 = babl97;
    }

    public BigDecimal getBabl98() {
        return babl98;
    }

    public void setBabl98(BigDecimal babl98) {
        this.babl98 = babl98;
    }

    public Integer getDbaYws() {
        return dbaYws;
    }

    public void setDbaYws(Integer dbaYws) {
        this.dbaYws = dbaYws;
    }

    public Integer getYbaYws() {
        return ybaYws;
    }

    public void setYbaYws(Integer ybaYws) {
        this.ybaYws = ybaYws;
    }

    public BigDecimal getYbaYwZb() {
        return ybaYwZb;
    }

    public void setYbaYwZb(BigDecimal ybaYwZb) {
        this.ybaYwZb = ybaYwZb;
    }

    public BigDecimal getSbTmse() {
        return sbTmse;
    }

    public void setSbTmse(BigDecimal sbTmse) {
        this.sbTmse = sbTmse;
    }

    public BigDecimal getDbaTmse() {
        return dbaTmse;
    }

    public void setDbaTmse(BigDecimal dbaTmse) {
        this.dbaTmse = dbaTmse;
    }

    public BigDecimal getYbaTmse() {
        return ybaTmse;
    }

    public void setYbaTmse(BigDecimal ybaTmse) {
        this.ybaTmse = ybaTmse;
    }

    public BigDecimal getTmseZb1715() {
        return tmseZb1715;
    }

    public void setTmseZb1715(BigDecimal tmseZb1715) {
        this.tmseZb1715 = tmseZb1715;
    }

    public BigDecimal getTmseZb1716() {
        return tmseZb1716;
    }

    public void setTmseZb1716(BigDecimal tmseZb1716) {
        this.tmseZb1716 = tmseZb1716;
    }

    public Integer getBaDzfs() {
        return baDzfs;
    }

    public void setBaDzfs(Integer baDzfs) {
        this.baDzfs = baDzfs;
    }
}
