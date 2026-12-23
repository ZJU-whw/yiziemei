package com.tl.bjts.swgl.glfw.model.vo.flglpdzb;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 说明：分类管理评定指标-基础信息统计
 * 作者：李坤
 * 时间：2/11/20
 */
public class FlglpdzbJcxxtjVO {
    private Long id;
    @ExcelSetting(colTitleName = "海关代码",nextColName = "nsrsbh",isFirst = true)
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号",nextColName = "nsrmc")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称",nextColName = "swjgmc")
    private String nsrmc;
    @ExcelSetting(colTitleName = "税务机关",nextColName = "ssny")
    private String swjgmc;
    @ExcelSetting(colTitleName = "分类管理评定年月",nextColName = "qylx")
    private String ssny;
    @ExcelSetting(colTitleName = "企业类型",nextColName = "shxtbazt")
    @Dict("qylx_dm")
    private String qylx;
    @ExcelSetting(colTitleName = "审核系统备案状态",nextColName = "jsxtqyzt")

    @Dict("nsrzt")
    private String shxtbazt;
    @ExcelSetting(colTitleName = "金三系统企业状态",nextColName = "flglcd")
    @Dict("nsrzt")
    private String jsxtqyzt;
    @ExcelSetting(colTitleName = "评定前分类管理类别",nextColName = "snd_qmjzc")
    @Dict("flglcd")
    private String flglcd;
    @ExcelSetting(colTitleName = "上一年度期未净资产",nextColName = "snd_cktse")
    private BigDecimal snd_qmjzc;
    @ExcelSetting(colTitleName = "上一年度已办理出口退税额",nextColName = "nsxydj")
    private BigDecimal snd_cktse;
    @ExcelSetting(colTitleName = "纳税信用等级",nextColName = "flgl_hg")
    @Dict("xydj")
    private String nsxydj;
    @ExcelSetting(colTitleName = "海关企业信用管理类别",nextColName = "flgl_wg")
    @Dict("flglcd")
    private String flgl_hg;
    @ExcelSetting(colTitleName = "外汇管理的分类管理等级",nextColName = "scsbzjljys")
    @Dict("flglcd")
    private String flgl_wg;
    @ExcelSetting(colTitleName = "自首笔申报出口退（免）税之日起至评定时未满12个月",nextColName = "snd_ljlgywsb")
    private Integer scsbzjljys;
    @Dict("sf_str")
    @ExcelSetting(colTitleName = "上一年度累计六个月未申报",nextColName = "swdjrq")
    private String  snd_ljlgywsb;
    @ExcelSetting(colTitleName = "税务登记日期",nextColName = "jcaj_wh")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date swdjrq;
    @ExcelSetting(colTitleName = "近3年稽查案件情况",nextColName = "lhcjsxqy")
    private String jcaj_wh;
    @ExcelSetting(colTitleName = "被列为国家联合惩戒对象的失信企业",nextColName = "slqyfr_new")
    private String lhcjsxqy;
    @ExcelSetting(colTitleName = "四类出口企业的法定代表人新成立的出口企业",isLast = true)
    private String slqyfr_new;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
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

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getSsny() {
        return ssny;
    }

    public void setSsny(String ssny) {
        this.ssny = ssny;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getShxtbazt() {
        return shxtbazt;
    }

    public void setShxtbazt(String shxtbazt) {
        this.shxtbazt = shxtbazt;
    }

    public String getJsxtqyzt() {
        return jsxtqyzt;
    }

    public void setJsxtqyzt(String jsxtqyzt) {
        this.jsxtqyzt = jsxtqyzt;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public BigDecimal getSnd_qmjzc() {
        return snd_qmjzc;
    }

    public void setSnd_qmjzc(BigDecimal snd_qmjzc) {
        this.snd_qmjzc = snd_qmjzc;
    }

    public BigDecimal getSnd_cktse() {
        return snd_cktse;
    }

    public void setSnd_cktse(BigDecimal snd_cktse) {
        this.snd_cktse = snd_cktse;
    }

    public String getNsxydj() {
        return nsxydj;
    }

    public void setNsxydj(String nsxydj) {
        this.nsxydj = nsxydj;
    }

    public String getFlgl_hg() {
        return flgl_hg;
    }

    public void setFlgl_hg(String flgl_hg) {
        this.flgl_hg = flgl_hg;
    }

    public String getFlgl_wg() {
        return flgl_wg;
    }

    public void setFlgl_wg(String flgl_wg) {
        this.flgl_wg = flgl_wg;
    }

    public Integer getScsbzjljys() {
        return scsbzjljys;
    }

    public void setScsbzjljys(Integer scsbzjljys) {
        this.scsbzjljys = scsbzjljys;
    }

    public Date getSwdjrq() {
        return swdjrq;
    }

    public void setSwdjrq(Date swdjrq) {
        this.swdjrq = swdjrq;
    }

    public String getJcaj_wh() {
        return jcaj_wh;
    }

    public void setJcaj_wh(String jcaj_wh) {
        this.jcaj_wh = jcaj_wh;
    }

    public String getLhcjsxqy() {
        return lhcjsxqy;
    }

    public void setLhcjsxqy(String lhcjsxqy) {
        this.lhcjsxqy = lhcjsxqy;
    }

    public String getSlqyfr_new() {
        return slqyfr_new;
    }

    public void setSlqyfr_new(String slqyfr_new) {
        this.slqyfr_new = slqyfr_new;
    }

    public String getSnd_ljlgywsb() {
        return snd_ljlgywsb;
    }

    public void setSnd_ljlgywsb(String snd_ljlgywsb) {
        this.snd_ljlgywsb = snd_ljlgywsb;
    }
}
