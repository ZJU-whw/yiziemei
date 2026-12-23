package com.tl.bjts.swgl.glfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-10
 * 描述：     收入退还书查询
 */
public class SrthsqdVO {
    @ExcelSetting(colTitleName = "清单类型", isFirst = true)
    @Dict("qdlx")
    private String yjflagCN;
    private String yjflag;
    @ExcelSetting(colTitleName = "海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh;
    @ExcelSetting(colTitleName = "税务机关")
    private String swjgmc;
    @ExcelSetting(colTitleName = "企业名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "企业类型")
    @Dict("qylx_dm")
    private String qylx_dm;
    @ExcelSetting(colTitleName = "管理类别",nextColName = "js_mode")
    @Dict("flglcd")
    private String flglcd;
    @ExcelSetting(colTitleName = "退税计算方法",nextColName = "dzlx")
    @Dict("js_mode")
    private String tsjsfs_dm;
    @ExcelSetting(colTitleName = "单证类型",nextColName = "sbny")
    @Dict("dzlx")
    private String sbywbdm;
    @ExcelSetting(colTitleName = "申报年月",nextColName = "sbpc")
    private String sssq;
    @ExcelSetting(colTitleName = "申报批次",nextColName = "sh_time")
    private String sbpc;

    @ExcelSetting(colTitleName = "清单编号")
    private String qdno;

    @Dict("srthsqd_scbz")
    @ExcelSetting(colTitleName = "清单标志")
    private String qdbz;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "清单生成日期")
    private Date qd_date;

    @ExcelSetting(colTitleName = "增值税退税额")
    private BigDecimal zzsamt;
    @ExcelSetting(colTitleName = "消费税退税额")
    private BigDecimal xfsamt;
    @ExcelSetting(colTitleName = "退还书号码")
    private String no;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "退还书日期")
    private Date op_date;
    @ExcelSetting(colTitleName = "生成人")
    private String op_user;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ExcelSetting(colTitleName = "审批时间")
    private Date sh_time;

    @ExcelSetting(colTitleName = "审批人",isLast = true)
    private String spr;

    private String yjmsg;//暂缓原因

    private String swjg_dm;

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

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getQylx_dm() {
        return qylx_dm;
    }

    public void setQylx_dm(String qylx_dm) {
        this.qylx_dm = qylx_dm;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getTsjsfs_dm() {
        return tsjsfs_dm;
    }

    public void setTsjsfs_dm(String tsjsfs_dm) {
        this.tsjsfs_dm = tsjsfs_dm;
    }

    public String getSbywbdm() {
        return sbywbdm;
    }

    public void setSbywbdm(String sbywbdm) {
        this.sbywbdm = sbywbdm;
    }

    public String getSssq() {
        return sssq;
    }

    public void setSssq(String sssq) {
        this.sssq = sssq;
    }

    public String getSbpc() {
        return sbpc;
    }

    public void setSbpc(String sbpc) {
        this.sbpc = sbpc;
    }

    public String getQdno() {
        return qdno;
    }

    public void setQdno(String qdno) {
        this.qdno = qdno;
    }

    public String getQdbz() {
        return qdbz;
    }

    public void setQdbz(String qdbz) {
        this.qdbz = qdbz;
    }

    public Date getQd_date() {
        return qd_date;
    }

    public void setQd_date(Date qd_date) {
        this.qd_date = qd_date;
    }

    public BigDecimal getZzsamt() {
        return zzsamt;
    }

    public void setZzsamt(BigDecimal zzsamt) {
        this.zzsamt = zzsamt;
    }

    public BigDecimal getXfsamt() {
        return xfsamt;
    }

    public void setXfsamt(BigDecimal xfsamt) {
        this.xfsamt = xfsamt;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public String getOp_user() {
        return op_user;
    }

    public void setOp_user(String op_user) {
        this.op_user = op_user;
    }

    public Date getSh_time() {
        return sh_time;
    }

    public void setSh_time(Date sh_time) {
        this.sh_time = sh_time;
    }

    public String getSpr() {
        return spr;
    }

    public void setSpr(String spr) {
        this.spr = spr;
    }

    public Date getOp_date() {
        return op_date;
    }

    public void setOp_date(Date op_date) {
        this.op_date = op_date;
    }

    public String getYjflag() {
        return yjflag;
    }

    public void setYjflag(String yjflag) {
        this.yjflag = yjflag;
    }

    public String getYjflagCN() {
        return yjflagCN;
    }

    public void setYjflagCN(String yjflagCN) {
        this.yjflagCN = yjflagCN;
    }

    public String getYjmsg() {
        return yjmsg;
    }

    public void setYjmsg(String yjmsg) {
        this.yjmsg = yjmsg;
    }

    public String getSwjg_dm() {
        return swjg_dm;
    }

    public void setSwjg_dm(String swjg_dm) {
        this.swjg_dm = swjg_dm;
    }
}
