package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-14
 * 描述：
 */
public class Fnxxcx4zgCxVO {
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "电子税票号码")
    private String dzsphm;
    @ExcelSetting(colTitleName = "序号")
    private String dzspmxxh;
    @ExcelSetting(colTitleName = "征收项目代码")
    private String zsxm_dm;
    @ExcelSetting(colTitleName = "税款属性代码")
    private String sksx_dm;
    @ExcelSetting(colTitleName = "预算科目代码")
    private String yskm_dm;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "税款所属期起")
    private Date skssqq;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "税款所属期止")
    private Date skssqz;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "开具日期")
    private Date kjrq;
    @ExcelSetting(colTitleName = "计税依据")
    private BigDecimal jsyj;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "缴款期限")
    private Date jkqx;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "入库日期")
    private Date rkrq;
    @ExcelSetting(colTitleName = "实缴金额")
    private BigDecimal sjje;
    @ExcelSetting(colTitleName = "应征凭证序号")
    private String yzpzxh_ckts;
    @Dict("dzjg")
    @ExcelSetting(colTitleName = "对账结果")
    private String dzjg;
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getDzsphm() {
        return dzsphm;
    }

    public void setDzsphm(String dzsphm) {
        this.dzsphm = dzsphm;
    }

    public String getDzspmxxh() {
        return dzspmxxh;
    }

    public void setDzspmxxh(String dzspmxxh) {
        this.dzspmxxh = dzspmxxh;
    }

    public String getSksx_dm() {
        return sksx_dm;
    }

    public void setSksx_dm(String sksx_dm) {
        this.sksx_dm = sksx_dm;
    }

    public String getYskm_dm() {
        return yskm_dm;
    }

    public void setYskm_dm(String yskm_dm) {
        this.yskm_dm = yskm_dm;
    }

    public Date getSkssqq() {
        return skssqq;
    }

    public void setSkssqq(Date skssqq) {
        this.skssqq = skssqq;
    }

    public Date getSkssqz() {
        return skssqz;
    }

    public void setSkssqz(Date skssqz) {
        this.skssqz = skssqz;
    }

    public Date getKjrq() {
        return kjrq;
    }

    public void setKjrq(Date kjrq) {
        this.kjrq = kjrq;
    }

    public BigDecimal getJsyj() {
        return jsyj;
    }

    public void setJsyj(BigDecimal jsyj) {
        this.jsyj = jsyj;
    }

    public BigDecimal getSjje() {
        return sjje;
    }

    public void setSjje(BigDecimal sjje) {
        this.sjje = sjje;
    }

    public String getYzpzxh_ckts() {
        return yzpzxh_ckts;
    }

    public void setYzpzxh_ckts(String yzpzxh_ckts) {
        this.yzpzxh_ckts = yzpzxh_ckts;
    }

    public String getDzjg() {
        return dzjg;
    }

    public void setDzjg(String dzjg) {
        this.dzjg = dzjg;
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

    public String getZsxm_dm() {
        return zsxm_dm;
    }

    public void setZsxm_dm(String zsxm_dm) {
        this.zsxm_dm = zsxm_dm;
    }


    public Date getJkqx() {
        return jkqx;
    }

    public void setJkqx(Date jkqx) {
        this.jkqx = jkqx;
    }

    public Date getRkrq() {
        return rkrq;
    }

    public void setRkrq(Date rkrq) {
        this.rkrq = rkrq;
    }


    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }
}
