package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-15
 * 描述：
 */
public class Fnxxcx4ckVO {

    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "凭证序号")
    private String pzxh_ckts;
    @ExcelSetting(colTitleName = "征收项目代码")
    private String zsxm_dm;
    @ExcelSetting(colTitleName = "应补缴税额")
    private BigDecimal yt_amt;
    @ExcelSetting(colTitleName = "申报年月")
    private String sb_ym;
    @ExcelSetting(colTitleName = "申报批次")
    private String sb_pc;
    @ExcelSetting(colTitleName = "应追回原因代码")
    private String yzhyy_code;
    @ExcelSetting(colTitleName = "应追回原因")
    private String yzh_reason;
    @Dict("xh_flag")
    @ExcelSetting(colTitleName = "销号标志")
    private String xh_flag;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "销号日期")
    private Date xh_date;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "录入日期")
    private Date op_date;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "数据同步时间")
    private Date sjtb_date;
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;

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

    public String getPzxh_ckts() {
        return pzxh_ckts;
    }

    public void setPzxh_ckts(String pzxh_ckts) {
        this.pzxh_ckts = pzxh_ckts;
    }

    public String getZsxm_dm() {
        return zsxm_dm;
    }

    public void setZsxm_dm(String zsxm_dm) {
        this.zsxm_dm = zsxm_dm;
    }

    public BigDecimal getYt_amt() {
        return yt_amt;
    }

    public void setYt_amt(BigDecimal yt_amt) {
        this.yt_amt = yt_amt;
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

    public String getYzhyy_code() {
        return yzhyy_code;
    }

    public void setYzhyy_code(String yzhyy_code) {
        this.yzhyy_code = yzhyy_code;
    }

    public String getYzh_reason() {
        return yzh_reason;
    }

    public void setYzh_reason(String yzh_reason) {
        this.yzh_reason = yzh_reason;
    }

    public String getXh_flag() {
        return xh_flag;
    }

    public void setXh_flag(String xh_flag) {
        this.xh_flag = xh_flag;
    }

    public Date getXh_date() {
        return xh_date;
    }

    public void setXh_date(Date xh_date) {
        this.xh_date = xh_date;
    }

    public Date getOp_date() {
        return op_date;
    }

    public void setOp_date(Date op_date) {
        this.op_date = op_date;
    }

    public Date getSjtb_date() {
        return sjtb_date;
    }

    public void setSjtb_date(Date sjtb_date) {
        this.sjtb_date = sjtb_date;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }
}
