package com.tl.bjts.swgl.glfw.model.vo.cdgl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-16
 * 描述：
 */
public class CdsqzhcxVO {
    @ExcelSetting(colTitleName = "海关代码", isFirst = true,nextColName = "nsrsbh")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号", nextColName = "nsrmc")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "企业名称", nextColName = "lc_id")
    private String nsrmc;
    @ExcelSetting(colTitleName = "业务类型", nextColName = "sbym")
    @Dict("dzlx")
    private String lc_id;
    @ExcelSetting(colTitleName = "申报年月", nextColName = "sbpc")
    private String sbym;
    @ExcelSetting(colTitleName = "申报批次", nextColName = "ckamt_usd")
    private String sbpc;
    @ExcelSetting(colTitleName = "申报出口额(美元)", nextColName = "sl_date")
    private BigDecimal ckamt_usd;
    @ExcelSetting(colTitleName = "申报时间", nextColName = "sh_user")
    private String sl_date;
    @ExcelSetting(colTitleName = "审核人员", nextColName = "yjbz")
    private String sh_user;
    @ExcelSetting(colTitleName = "预警标志", nextColName = "sq_date")
    @Dict("sf_num")
    private String yjbz;
    @ExcelSetting(colTitleName = "申请时间", nextColName = "sq_reason")
    private String sq_date;
    @ExcelSetting(colTitleName = "申请原因", nextColName = "cdbz")
    private String sq_reason;
    @ExcelSetting(colTitleName = "撤单标志", nextColName = "sc_user")
    @Dict("sf_num")
    private String cdbz;
    @ExcelSetting(colTitleName = "撤单人", nextColName = "sc_date")
    private String sc_user;
    @ExcelSetting(colTitleName = "撤单时间", nextColName = "sc_reason")
    private String sc_date;
    @ExcelSetting(colTitleName = "撤单原因", nextColName = "tse_zh")
    private String sc_reason;
    @ExcelSetting(colTitleName = "暂缓退税金额", nextColName = "tse_by")
    private BigDecimal tse_zh;
    @ExcelSetting(colTitleName = "不予退税金额", nextColName = "qylx")
    private BigDecimal tse_by;
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型", nextColName = "gllb")
    private String qylx;
    @ExcelSetting(colTitleName = "管理类别", nextColName = "swjgmc")
    @Dict("flglcd")
    private String gllb;
    @ExcelSetting(colTitleName = "税务机关", isLast = true)
    private String swjgmc;

    private String lcslid;

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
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

    public String getLc_id() {
        return lc_id;
    }

    public void setLc_id(String lc_id) {
        this.lc_id = lc_id;
    }

    public String getSbym() {
        return sbym;
    }

    public void setSbym(String sbym) {
        this.sbym = sbym;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public BigDecimal getCkamt_usd() {
        return ckamt_usd;
    }

    public void setCkamt_usd(BigDecimal ckamt_usd) {
        this.ckamt_usd = ckamt_usd;
    }

    public String getSl_date() {
        return sl_date;
    }

    public void setSl_date(String sl_date) {
        this.sl_date = sl_date;
    }

    public String getSh_user() {
        return sh_user;
    }

    public void setSh_user(String sh_user) {
        this.sh_user = sh_user;
    }

    public String getYjbz() {
        return yjbz;
    }

    public void setYjbz(String yjbz) {
        this.yjbz = yjbz;
    }

    public String getSq_date() {
        return sq_date;
    }

    public void setSq_date(String sq_date) {
        this.sq_date = sq_date;
    }

    public String getSq_reason() {
        return sq_reason;
    }

    public void setSq_reason(String sq_reason) {
        this.sq_reason = sq_reason;
    }

    public String getCdbz() {
        return cdbz;
    }

    public void setCdbz(String cdbz) {
        this.cdbz = cdbz;
    }

    public String getSc_user() {
        return sc_user;
    }

    public void setSc_user(String sc_user) {
        this.sc_user = sc_user;
    }

    public String getSc_date() {
        return sc_date;
    }

    public void setSc_date(String sc_date) {
        this.sc_date = sc_date;
    }

    public String getSc_reason() {
        return sc_reason;
    }

    public void setSc_reason(String sc_reason) {
        this.sc_reason = sc_reason;
    }

    public BigDecimal getTse_zh() {
        return tse_zh;
    }

    public void setTse_zh(BigDecimal tse_zh) {
        this.tse_zh = tse_zh;
    }

    public BigDecimal getTse_by() {
        return tse_by;
    }

    public void setTse_by(BigDecimal tse_by) {
        this.tse_by = tse_by;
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

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }
}
