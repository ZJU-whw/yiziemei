package com.tl.bjts.swgl.cxfw.model.vo;

import com.tl.common.ext.annotation.ExcelSetting;

public class JljgMxVO {
    @ExcelSetting(colTitleName = "主管税务机关代码")
    private String swcode ; //主管税务机关代码  |
    @ExcelSetting(colTitleName = "海关代码")
    private String qydm  ; //海关代码  |
    @ExcelSetting(colTitleName = "社会信用代码")
    private String nsrdj_no ; //社会信用代码  |
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc  ; //纳税人名称  |
    @ExcelSetting(colTitleName = "申报年月")
    private String sb_ym ; //申报年月  |
    @ExcelSetting(colTitleName = "申报序号")
    private String sb_no  ; //申报序号  |
    @ExcelSetting(colTitleName = "手册号")
    private String hgdjc_no; //手册号 |
    @ExcelSetting(colTitleName = "出口销售额")
    private String rmb_amt  ; //出口销售额  |
    @ExcelSetting(colTitleName = "使用年度")
    private String  fpl_year; //使用年度  |
    @ExcelSetting(colTitleName = "核销时间")
    private String   op_date; //核销时间  |
    @ExcelSetting(colTitleName = "实际分配率")
    private String sjfpl ; //实际分配率  |
    @ExcelSetting(colTitleName = "应调整免抵退税额")
    private String tzmdtdje  ; //应调整免抵退税额  |
    @ExcelSetting(colTitleName = "应调整不得免征和抵扣税额")
    private String tzbmzdkdje ; //应调整不得免征和抵扣税额  |
    @ExcelSetting(colTitleName = "调整所属期")
    private String sy_ym  ; //调整所属期  |


    public String getSwcode() {
        return swcode;
    }

    public void setSwcode(String swcode) {
        this.swcode = swcode;
    }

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

    public String getSb_ym() {
        return sb_ym;
    }

    public void setSb_ym(String sb_ym) {
        this.sb_ym = sb_ym;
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

    public String getRmb_amt() {
        return rmb_amt;
    }

    public void setRmb_amt(String rmb_amt) {
        this.rmb_amt = rmb_amt;
    }

    public String getFpl_year() {
        return fpl_year;
    }

    public void setFpl_year(String fpl_year) {
        this.fpl_year = fpl_year;
    }

    public String getOp_date() {
        return op_date;
    }

    public void setOp_date(String op_date) {
        this.op_date = op_date;
    }

    public String getSjfpl() {
        return sjfpl;
    }

    public void setSjfpl(String sjfpl) {
        this.sjfpl = sjfpl;
    }

    public String getTzmdtdje() {
        return tzmdtdje;
    }

    public void setTzmdtdje(String tzmdtdje) {
        this.tzmdtdje = tzmdtdje;
    }

    public String getTzbmzdkdje() {
        return tzbmzdkdje;
    }

    public void setTzbmzdkdje(String tzbmzdkdje) {
        this.tzbmzdkdje = tzbmzdkdje;
    }

    public String getSy_ym() {
        return sy_ym;
    }

    public void setSy_ym(String sy_ym) {
        this.sy_ym = sy_ym;
    }
}
