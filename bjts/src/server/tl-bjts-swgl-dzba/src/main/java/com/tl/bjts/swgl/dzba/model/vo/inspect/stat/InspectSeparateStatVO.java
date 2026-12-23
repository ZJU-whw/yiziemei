package com.tl.bjts.swgl.dzba.model.vo.inspect.stat;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.BigDecimalFormat;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;

/**
 * @描述: 分户核查统计返回对象
 * @作者: likun
 * @时间: 2021/3/30 13:58
 */
public class InspectSeparateStatVO {
    @ExcelSetting(colTitleName = "纳税人识别号",isFirst = true)
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "分类管理")
    private String gllb;
    @ExcelSetting(colTitleName = "退税方式")
    @Dict("js_mode")
    private String tsjsfs;
    @ExcelSetting(colTitleName = "核查次数")
    private Long hccs; //核查次数
    @ExcelSetting(colTitleName = "结论正常")
    private Long jlzc; //	结论正常
    @ExcelSetting(colTitleName = "结论异常")
    private Long jlyc; //结论异常
    @ExcelSetting(colTitleName = "核查业务笔数")
    private Long hcywbs; //核查业务笔数
    @ExcelSetting(colTitleName = "正常笔数")
    private Long zcbs; //正常笔数
    @ExcelSetting(colTitleName = "异常笔数")
    private Long ycbs; //异常笔数

    @ExcelSetting(colTitleName = "退免税额")
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal tmse; //退免税额

    @ExcelSetting(colTitleName = "异常退税额",isLast = true)
    @BigDecimalFormat
    @JsonSerialize(using=ToStringSerializer.class)
    private BigDecimal yctse; //异常退税额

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

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getTsjsfs() {
        return tsjsfs;
    }

    public void setTsjsfs(String tsjsfs) {
        this.tsjsfs = tsjsfs;
    }

    public Long getHccs() {
        return hccs;
    }

    public void setHccs(Long hccs) {
        this.hccs = hccs;
    }

    public Long getJlzc() {
        return jlzc;
    }

    public void setJlzc(Long jlzc) {
        this.jlzc = jlzc;
    }

    public Long getJlyc() {
        return jlyc;
    }

    public void setJlyc(Long jlyc) {
        this.jlyc = jlyc;
    }

    public Long getHcywbs() {
        return hcywbs;
    }

    public void setHcywbs(Long hcywbs) {
        this.hcywbs = hcywbs;
    }

    public Long getZcbs() {
        return zcbs;
    }

    public void setZcbs(Long zcbs) {
        this.zcbs = zcbs;
    }

    public Long getYcbs() {
        return ycbs;
    }

    public void setYcbs(Long ycbs) {
        this.ycbs = ycbs;
    }

    public BigDecimal getTmse() {
        return tmse;
    }

    public void setTmse(BigDecimal tmse) {
        this.tmse = tmse;
    }

    public BigDecimal getYctse() {
        return yctse;
    }

    public void setYctse(BigDecimal yctse) {
        this.yctse = yctse;
    }
}
