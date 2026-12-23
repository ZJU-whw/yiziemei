package com.tl.bjts.swgl.cxfw.model.vo;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

public class BytsVo {
    @ExcelSetting(colTitleName = "主管税务机关代码", isFirst = true, nextColName = "qydm")
    private String swcode ; //主管税务机关代码  |
    @ExcelSetting(colTitleName = "海关代码",  nextColName = "nsrdj_no")
    private String qydm  ; //海关代码  |
    @ExcelSetting(colTitleName = "社会信用代码",  nextColName = "nsrmc")
    private String nsrdj_no ; //社会信用代码  |
    @ExcelSetting(colTitleName = "纳税人名称",  nextColName = "flglcd")
    private String nsrmc  ; //纳税人名称  |
    @Dict("flglcd")
    @ExcelSetting(colTitleName = "分类管理",  nextColName = "qylx")
    private String flglcd ; //分类管理  |
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型",  nextColName = "sb_ym")
    private String qylx  ; //企业类型  |
    @ExcelSetting(colTitleName = "申报年月",  nextColName = "sb_pc")
    private String sb_ym ; //申报年月 |
    @ExcelSetting(colTitleName = "申报批次",  nextColName = "ldlp_no")
    private String sb_pc  ; //申报批次  |
    @ExcelSetting(colTitleName = "关联号",  nextColName = "ghfns_no")
    private String ldlp_no ; //关联号  |
    @ExcelSetting(colTitleName = "购方识别号",  nextColName = "fpdm")
    private String  ghfns_no; //购方识别号  |
/*    @ExcelSetting(colTitleName = "购方纳税人名称",  nextColName = "Zyfp_No")
    private String xxx ; //购方纳税人名称  |*/
    @ExcelSetting(colTitleName = "发票代码",  nextColName = "fphm")
    private String fpdm  ; //发票代码
    @ExcelSetting(colTitleName = "发票号码",  nextColName = "amt")
    private String fphm  ; //发票号码
    @ExcelSetting(colTitleName = "计税金额",  nextColName = "sl")
    private String amt  ; //计税金额  |
    @ExcelSetting(colTitleName = "征税率",  nextColName = "se")
    private String sl ; //征税率  |
    @ExcelSetting(colTitleName = "征税税额",  nextColName = "tsl")
    private String  se ; //征税税额  |
    @ExcelSetting(colTitleName = "退税率",  nextColName = "ts_amt")
    private String  tsl; //退税率  |
    @ExcelSetting(colTitleName = "不予退税额",isLast = true)
    private String  ts_amt; //不予退税额  |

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

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getSb_ym() {
        return sb_ym;
    }

    public void setSb_ym(String sb_ym) {
        this.sb_ym = sb_ym;
    }

    public String getSb_pc() {
        return sb_pc;
    }

    public void setSb_pc(String sb_pc) {
        this.sb_pc = sb_pc;
    }

    public String getLdlp_no() {
        return ldlp_no;
    }

    public void setLdlp_no(String ldlp_no) {
        this.ldlp_no = ldlp_no;
    }

    public String getGhfns_no() {
        return ghfns_no;
    }

    public void setGhfns_no(String ghfns_no) {
        this.ghfns_no = ghfns_no;
    }

    public String getFpdm() {
        return fpdm;
    }

    public void setFpdm(String fpdm) {
        this.fpdm = fpdm;
    }

    public String getFphm() {
        return fphm;
    }

    public void setFphm(String fphm) {
        this.fphm = fphm;
    }

    public String getAmt() {
        return amt;
    }

    public void setAmt(String amt) {
        this.amt = amt;
    }

    public String getSl() {
        return sl;
    }

    public void setSl(String sl) {
        this.sl = sl;
    }

    public String getSe() {
        return se;
    }

    public void setSe(String se) {
        this.se = se;
    }

    public String getTsl() {
        return tsl;
    }

    public void setTsl(String tsl) {
        this.tsl = tsl;
    }

    public String getTs_amt() {
        return ts_amt;
    }

    public void setTs_amt(String ts_amt) {
        this.ts_amt = ts_amt;
    }
}
