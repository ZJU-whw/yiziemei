package com.tl.bjts.swgl.glfw.model.vo.shfhfz.fztsqyqd;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：岗位查询何修改
 * 作者：李坤
 * 时间：3/11/20
 */
public class GwcxxgVO {
    private Long id;
    @ExcelSetting(colTitleName = "海关代码",nextColName = "nsrmc",isFirst = true)
    private String qyhgdm;
    @ExcelSetting(colTitleName = "企业名称",nextColName = "slgMc")
    private String nsrmc;
    private String slg;
    @ExcelSetting(colTitleName = "申报受理岗",nextColName = "shgMc")
    private String slgMc;
    private String shg;
    @ExcelSetting(colTitleName = "审核岗",nextColName = "fhgMc")
    private String shgMc;
    private String fhg;
    @ExcelSetting(colTitleName = "复审岗",nextColName = "hzgMc")
    private String fhgMc;
    private String hzg;
    @ExcelSetting(colTitleName = "核准岗",nextColName = "ffgMc")
    private String hzgMc;
    private String ffg;
    @ExcelSetting(colTitleName = "发放岗",nextColName = "qylx")
    private String ffgMc;
    @ExcelSetting(colTitleName = "企业类型",nextColName = "gllb")
    @Dict("qylx_dm")
    private String qylx;
    @ExcelSetting(colTitleName = "管理类别",nextColName = "wzhqy")
    @Dict("flglcd")
    private String gllb;
    @ExcelSetting(colTitleName = "无纸化标志",nextColName = "bazt")
    @Dict("sf_num")
    private String wzhqy;
    @ExcelSetting(colTitleName = "备案状态",nextColName = "qyzt")
    @Dict("bazt")
    private String bazt;
    @ExcelSetting(colTitleName = "企业状态",nextColName = "jybz")
    @Dict("nsrzt")
    private String qyzt;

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

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSlg() {
        return slg;
    }

    public void setSlg(String slg) {
        this.slg = slg;
    }

    public String getShg() {
        return shg;
    }

    public void setShg(String shg) {
        this.shg = shg;
    }

    public String getFhg() {
        return fhg;
    }

    public void setFhg(String fhg) {
        this.fhg = fhg;
    }

    public String getHzg() {
        return hzg;
    }

    public void setHzg(String hzg) {
        this.hzg = hzg;
    }

    public String getFfg() {
        return ffg;
    }

    public void setFfg(String ffg) {
        this.ffg = ffg;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getWzhqy() {
        return wzhqy;
    }

    public void setWzhqy(String wzhqy) {
        this.wzhqy = wzhqy;
    }

    public String getBazt() {
        return bazt;
    }

    public void setBazt(String bazt) {
        this.bazt = bazt;
    }

    public String getQyzt() {
        return qyzt;
    }

    public void setQyzt(String qyzt) {
        this.qyzt = qyzt;
    }


    public String getSlgMc() {
        return slgMc;
    }

    public void setSlgMc(String slgMc) {
        this.slgMc = slgMc;
    }

    public String getShgMc() {
        return shgMc;
    }

    public void setShgMc(String shgMc) {
        this.shgMc = shgMc;
    }

    public String getFhgMc() {
        return fhgMc;
    }

    public void setFhgMc(String fhgMc) {
        this.fhgMc = fhgMc;
    }

    public String getHzgMc() {
        return hzgMc;
    }

    public void setHzgMc(String hzgMc) {
        this.hzgMc = hzgMc;
    }

    public String getFfgMc() {
        return ffgMc;
    }

    public void setFfgMc(String ffgMc) {
        this.ffgMc = ffgMc;
    }
}
