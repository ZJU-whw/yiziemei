package com.tl.bjts.swgl.glfw.model.vo.flglpdzb;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：分类管理评定指标-动态变化提醒
 * 作者：李坤
 * 时间：2/11/20
 */
public class FlglpdzbDtbhtxVO {
    private Long id;
    @ExcelSetting(colTitleName = "海关代码",nextColName = "nsrsbh",isFirst = true)
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号",nextColName = "nsrmc")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称",nextColName = "swjgmc")
    private String nsrmc;
    @ExcelSetting(colTitleName = "税务机关",nextColName = "ssny")
    private String swjgmc;
    @ExcelSetting(colTitleName = "查询日期",nextColName = "nsxydj_by")
    private String ssny;
    @ExcelSetting(colTitleName = "纳税信用登记(本月)",nextColName = "nsxydj_sy")
    @Dict("xydj")
    private String nsxydj_by;
    @ExcelSetting(colTitleName = "纳税信用登记(上月)",nextColName = "hgflgl_by")
    @Dict("xydj")
    private String nsxydj_sy;
    @ExcelSetting(colTitleName = "海关管理类别(本月)",nextColName = "hgflgl_sy")
    @Dict("flglcd")
    private String hgflgl_by;
    @ExcelSetting(colTitleName = "海关管理类别(上月)",nextColName = "wgflgl_by")
    @Dict("flglcd")
    private String hgflgl_sy;
    @ExcelSetting(colTitleName = "外管管理类别(本月)",nextColName = "wgflgl_sy")
    @Dict("flglcd")
    private String wgflgl_by;
    @ExcelSetting(colTitleName = "外管管理类别(上月)",nextColName = "sxqy_by")
    @Dict("flglcd")
    private String wgflgl_sy;
    @ExcelSetting(colTitleName = "被列为国家联合惩戒对象的失信企业（本月）",nextColName = "sxqy_by")
    private String sxqy_by;
    @ExcelSetting(colTitleName = "被列为国家联合惩戒对象的失信企业（上月）",nextColName = "jcaj_wh")
    private String sxqy_sy;
    @ExcelSetting(colTitleName = "稽查案件",nextColName = "slqyfr_new")
    private String jcaj_wh;
    @ExcelSetting(colTitleName = "四类出口企业的法定代表人新成立的出口企业",nextColName = "flglcd")
    private String slqyfr_new;
    @ExcelSetting(colTitleName = "分类管理类别",isLast = true)
    @Dict("flglcd")
    private String flglcd;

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

    public String getNsxydj_by() {
        return nsxydj_by;
    }

    public void setNsxydj_by(String nsxydj_by) {
        this.nsxydj_by = nsxydj_by;
    }

    public String getNsxydj_sy() {
        return nsxydj_sy;
    }

    public void setNsxydj_sy(String nsxydj_sy) {
        this.nsxydj_sy = nsxydj_sy;
    }

    public String getHgflgl_by() {
        return hgflgl_by;
    }

    public void setHgflgl_by(String hgflgl_by) {
        this.hgflgl_by = hgflgl_by;
    }

    public String getHgflgl_sy() {
        return hgflgl_sy;
    }

    public void setHgflgl_sy(String hgflgl_sy) {
        this.hgflgl_sy = hgflgl_sy;
    }

    public String getWgflgl_by() {
        return wgflgl_by;
    }

    public void setWgflgl_by(String wgflgl_by) {
        this.wgflgl_by = wgflgl_by;
    }

    public String getWgflgl_sy() {
        return wgflgl_sy;
    }

    public void setWgflgl_sy(String wgflgl_sy) {
        this.wgflgl_sy = wgflgl_sy;
    }

    public String getSxqy_by() {
        return sxqy_by;
    }

    public void setSxqy_by(String sxqy_by) {
        this.sxqy_by = sxqy_by;
    }

    public String getSxqy_sy() {
        return sxqy_sy;
    }

    public void setSxqy_sy(String sxqy_sy) {
        this.sxqy_sy = sxqy_sy;
    }

    public String getJcaj_wh() {
        return jcaj_wh;
    }

    public void setJcaj_wh(String jcaj_wh) {
        this.jcaj_wh = jcaj_wh;
    }

    public String getSlqyfr_new() {
        return slqyfr_new;
    }

    public void setSlqyfr_new(String slqyfr_new) {
        this.slqyfr_new = slqyfr_new;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }
}
