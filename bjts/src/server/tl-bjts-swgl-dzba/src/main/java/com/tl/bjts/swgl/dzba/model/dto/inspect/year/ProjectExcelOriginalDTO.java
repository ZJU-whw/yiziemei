package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.ExcelSetting;
import com.tl.common.ext.annotation.ExcelSheet;
import com.tl.common.ext.annotation.IsNumber;

import java.math.BigDecimal;

/**
 * @描述: 年度单证核查-项目导入原始的excel
 * @作者: likun
 * @时间: 2022/2/28 9:32
 */
@ExcelSheet(name="年度单证核查项目导入")
public class ProjectExcelOriginalDTO {
    // 税号
    @ExcelSetting(colTitleName = "纳税人识别号",notEmpty = true, maxLength=21)
    private String nsrsbh;
    // 企业名称
    @ExcelSetting(colTitleName = "纳税人名称", maxLength=100)
    private String nsrmc;
    // 业务抽查比例
    @IsNumber(msg="列【抽取业务比例(百分比%)】需要为数值型")
    @ExcelSetting(colTitleName = "抽取业务比例", notEmpty = true, isNumber = true)
    private BigDecimal ywccbl;
    // 意向商品代码
    @ExcelSetting(colTitleName = "意向商品代码", maxLength=1000)
    private String spdm;
    // 敏感国家及地区
    @ExcelSetting(colTitleName = "敏感贸易国",  maxLength=1000)
    private String mygjdq;
    // fob起点价
    @IsNumber(msg="列【FOB价起点】需要为数值型")
    @ExcelSetting(colTitleName = "FOB价起点",  isNumber = true)
    private BigDecimal fobqd;
    // 审核人
    @ExcelSetting(colTitleName = "审核人", notEmpty = true, maxLength=30)
    private String inspector;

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

    public BigDecimal getYwccbl() {
        return ywccbl;
    }

    public void setYwccbl(BigDecimal ywccbl) {
        this.ywccbl = ywccbl;
    }

    public String getSpdm() {
        return spdm;
    }

    public void setSpdm(String spdm) {
        this.spdm = spdm;
    }

    public String getMygjdq() {
        return mygjdq;
    }

    public void setMygjdq(String mygjdq) {
        this.mygjdq = mygjdq;
    }

    public BigDecimal getFobqd() {
        return fobqd;
    }

    public void setFobqd(BigDecimal fobqd) {
        this.fobqd = fobqd;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }
}
