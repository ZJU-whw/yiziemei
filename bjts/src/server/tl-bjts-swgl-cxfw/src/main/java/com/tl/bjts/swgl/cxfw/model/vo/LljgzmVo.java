package com.tl.bjts.swgl.cxfw.model.vo;

import com.tl.common.ext.annotation.ExcelSetting;

public class LljgzmVo {
    @ExcelSetting(colTitleName = "海关代码", isFirst = true, nextColName = "nsrdj_no")
    private String qydm  ; //海关代码
    @ExcelSetting(colTitleName = "社会信用代码",  nextColName = "nsrmc")
    private String nsrdj_no ; //社会信用代码
    @ExcelSetting(colTitleName = "纳税人名称",  nextColName = "ss_ym")
    private String nsrmc  ; //纳税人名称
    @ExcelSetting(colTitleName = "申报年月",  nextColName = "sb_no")
    private String ss_ym ; //申报年月
    @ExcelSetting(colTitleName = "序号",  nextColName = "hgdjc_no")
    private String sb_no  ; //序号
    @ExcelSetting(colTitleName = "来料登记册号",  nextColName = "dzsb_no")
    private String hgdjc_no ; //来料登记册号
    @ExcelSetting(colTitleName = "申报证明号",  nextColName = "nsrmc")
    private String dzsb_no  ; //申报证明号
    @ExcelSetting(colTitleName = "编号",  nextColName = "no")
    private String no ; //编号
    @ExcelSetting(colTitleName = "已核销标志", isLast = true)
    private String flag ; //已核销标志

    public String getQydm() {
        return qydm;
    }

    public void setQydm(String qydm) {
        this.qydm = qydm;
    }

    public String getNsrdj_no() {
        return nsrdj_no;
    }

    public void setNsrdj_no(String nsrdj_no) {
        this.nsrdj_no = nsrdj_no;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }


    public String getSs_ym() {
        return ss_ym;
    }

    public void setSs_ym(String ss_ym) {
        this.ss_ym = ss_ym;
    }

    public String getSb_no() {
        return sb_no;
    }

    public void setSb_no(String sb_no) {
        this.sb_no = sb_no;
    }

    public String getHgdjc_no() {
        return hgdjc_no;
    }

    public void setHgdjc_no(String hgdjc_no) {
        this.hgdjc_no = hgdjc_no;
    }

    public String getDzsb_no() {
        return dzsb_no;
    }

    public void setDzsb_no(String dzsb_no) {
        this.dzsb_no = dzsb_no;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
