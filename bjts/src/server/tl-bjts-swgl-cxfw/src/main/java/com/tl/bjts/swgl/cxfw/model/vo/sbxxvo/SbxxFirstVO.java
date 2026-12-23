package com.tl.bjts.swgl.cxfw.model.vo.sbxxvo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author：likun
 * @Date: 2021/02/03.
 * @Description: 申报信息查询(一级)返回对象
 */
public class SbxxFirstVO implements Serializable{
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgdm;
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc;
    @ExcelSetting(colTitleName = "接单分组")
    private String jdGroup;
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc;
    @ExcelSetting(colTitleName = "海关代码")
    private String qyhgdm;
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String shxyno;
    @Dict("qylx_dm")
    @ExcelSetting(colTitleName = "企业类型")
    private String qylx;
    @Dict("flglcd")
    @ExcelSetting(colTitleName = "管理类别")
    private String flglcd;
    @Dict("ywlx_dm")
    @ExcelSetting(colTitleName = "业务类型")
    private String sbywb_dm;
    @ExcelSetting(colTitleName = "所属期")
    private String sb_ym;
    @ExcelSetting(colTitleName = "批次")
    private String sb_pc;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ExcelSetting(colTitleName = "申报提交日期")
    private Date bjts_date;
    @ExcelSetting(colTitleName = "出口销售额(美元)")
    private BigDecimal usd_amt;
    @ExcelSetting(colTitleName = "出口销售(人民币)")
    private BigDecimal rmb_amt;
    @ExcelSetting(colTitleName = "申报退税额")
    private BigDecimal sb_ts_amt;
    @ExcelSetting(colTitleName = "申报免抵额")
    private BigDecimal sb_md_amt;
    @ExcelSetting(colTitleName = "申报读入时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date sb_date;
    @ExcelSetting(colTitleName = "受理时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date sl_date;
    @ExcelSetting(colTitleName = "受理人")
    private String sl_user;
    @ExcelSetting(colTitleName = "办理截止日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date bljz_date;
    @ExcelSetting(colTitleName = "流程结束日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date lcjsrq;
    @ExcelSetting(colTitleName = "不予办理免抵退税额")
    private BigDecimal bybl_amt;
    @ExcelSetting(colTitleName = "不予退税免抵退税额")
    private BigDecimal byts_amt;
    @ExcelSetting(colTitleName = "暂缓免抵退税额")
    private BigDecimal zh_amt;
    @ExcelSetting(colTitleName = "暂不办理免抵退税额")
    private BigDecimal zbbl_amt;
    @ExcelSetting(colTitleName = "复审通过退税额")
    private BigDecimal fh_ts_amt;
    @ExcelSetting(colTitleName = "复审通过免抵额")
    private BigDecimal fh_md_amt;
    @ExcelSetting(colTitleName = "复审人")
    private String fh_user;
    @ExcelSetting(colTitleName = "复审时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date fh_date;
    @ExcelSetting(colTitleName = "核准退税额")
    private BigDecimal sehz_ts_amt;
    @ExcelSetting(colTitleName = "核准免抵额")
    private BigDecimal sehz_md_amt;
    @ExcelSetting(colTitleName = "不予核准退税额")
    private BigDecimal byhz_ts_amt;
    @ExcelSetting(colTitleName = "不予核准免抵额")
    private BigDecimal byhz_md_amt;
    @ExcelSetting(colTitleName = "暂扣税额")
    private BigDecimal zk_amt;
    @ExcelSetting(colTitleName = "业务核准时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date ywhz_date;
    @ExcelSetting(colTitleName = "业务核准人")
    private String ywhz_user;
    @ExcelSetting(colTitleName = "税额核准时间")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date sehz_date;
    @ExcelSetting(colTitleName = "税额核准人")
    private String sehz_user;
    @ExcelSetting(colTitleName = "开票退税额")
    private BigDecimal kp_ts_amt;
    @ExcelSetting(colTitleName = "开票免抵额")
    private BigDecimal kp_md_amt;
    @ExcelSetting(colTitleName = "开票日期")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    private Date tskp_date;
    @ExcelSetting(colTitleName = "国库办理退税额")
    private BigDecimal tk_ts_amt;
    @ExcelSetting(colTitleName = "国库办理免抵额")
    private BigDecimal tk_md_amt;
    @ExcelSetting(colTitleName = "审核周期")
    private BigDecimal sh_day;
    @ExcelSetting(colTitleName = "核准周期")
    private BigDecimal hz_day;
    @ExcelSetting(colTitleName = "开票周期")
    private BigDecimal kp_day;
    @ExcelSetting(colTitleName = "总办理周期",isLast = true)
    private BigDecimal sum_day;

    private String lcslid;

    public String getSwjgdm() {
        return swjgdm;
    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getShxyno() {
        return shxyno;
    }

    public void setShxyno(String shxyno) {
        this.shxyno = shxyno;
    }

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getSbywb_dm() {
        return sbywb_dm;
    }

    public void setSbywb_dm(String sbywb_dm) {
        this.sbywb_dm = sbywb_dm;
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

    public Date getBjts_date() {
        return bjts_date;
    }

    public void setBjts_date(Date bjts_date) {
        this.bjts_date = bjts_date;
    }

    public BigDecimal getUsd_amt() {
        return usd_amt;
    }

    public void setUsd_amt(BigDecimal usd_amt) {
        this.usd_amt = usd_amt;
    }

    public BigDecimal getRmb_amt() {
        return rmb_amt;
    }

    public void setRmb_amt(BigDecimal rmb_amt) {
        this.rmb_amt = rmb_amt;
    }

    public BigDecimal getSb_ts_amt() {
        return sb_ts_amt;
    }

    public void setSb_ts_amt(BigDecimal sb_ts_amt) {
        this.sb_ts_amt = sb_ts_amt;
    }

    public BigDecimal getSb_md_amt() {
        return sb_md_amt;
    }

    public void setSb_md_amt(BigDecimal sb_md_amt) {
        this.sb_md_amt = sb_md_amt;
    }

    public Date getSb_date() {
        return sb_date;
    }

    public void setSb_date(Date sb_date) {
        this.sb_date = sb_date;
    }

    public Date getSl_date() {
        return sl_date;
    }

    public void setSl_date(Date sl_date) {
        this.sl_date = sl_date;
    }

    public String getSl_user() {
        return sl_user;
    }

    public void setSl_user(String sl_user) {
        this.sl_user = sl_user;
    }

    public Date getBljz_date() {
        return bljz_date;
    }

    public void setBljz_date(Date bljz_date) {
        this.bljz_date = bljz_date;
    }

    public Date getLcjsrq() {
        return lcjsrq;
    }

    public void setLcjsrq(Date lcjsrq) {
        this.lcjsrq = lcjsrq;
    }

    public BigDecimal getBybl_amt() {
        return bybl_amt;
    }

    public void setBybl_amt(BigDecimal bybl_amt) {
        this.bybl_amt = bybl_amt;
    }

    public BigDecimal getByts_amt() {
        return byts_amt;
    }

    public void setByts_amt(BigDecimal byts_amt) {
        this.byts_amt = byts_amt;
    }

    public BigDecimal getZh_amt() {
        return zh_amt;
    }

    public void setZh_amt(BigDecimal zh_amt) {
        this.zh_amt = zh_amt;
    }

    public BigDecimal getZbbl_amt() {
        return zbbl_amt;
    }

    public void setZbbl_amt(BigDecimal zbbl_amt) {
        this.zbbl_amt = zbbl_amt;
    }

    public BigDecimal getFh_ts_amt() {
        return fh_ts_amt;
    }

    public void setFh_ts_amt(BigDecimal fh_ts_amt) {
        this.fh_ts_amt = fh_ts_amt;
    }

    public BigDecimal getFh_md_amt() {
        return fh_md_amt;
    }

    public void setFh_md_amt(BigDecimal fh_md_amt) {
        this.fh_md_amt = fh_md_amt;
    }

    public String getFh_user() {
        return fh_user;
    }

    public void setFh_user(String fh_user) {
        this.fh_user = fh_user;
    }

    public Date getFh_date() {
        return fh_date;
    }

    public void setFh_date(Date fh_date) {
        this.fh_date = fh_date;
    }

    public BigDecimal getSehz_ts_amt() {
        return sehz_ts_amt;
    }

    public void setSehz_ts_amt(BigDecimal sehz_ts_amt) {
        this.sehz_ts_amt = sehz_ts_amt;
    }

    public BigDecimal getSehz_md_amt() {
        return sehz_md_amt;
    }

    public void setSehz_md_amt(BigDecimal sehz_md_amt) {
        this.sehz_md_amt = sehz_md_amt;
    }

    public BigDecimal getByhz_ts_amt() {
        return byhz_ts_amt;
    }

    public void setByhz_ts_amt(BigDecimal byhz_ts_amt) {
        this.byhz_ts_amt = byhz_ts_amt;
    }

    public BigDecimal getByhz_md_amt() {
        return byhz_md_amt;
    }

    public void setByhz_md_amt(BigDecimal byhz_md_amt) {
        this.byhz_md_amt = byhz_md_amt;
    }

    public BigDecimal getZk_amt() {
        return zk_amt;
    }

    public void setZk_amt(BigDecimal zk_amt) {
        this.zk_amt = zk_amt;
    }

    public Date getYwhz_date() {
        return ywhz_date;
    }

    public void setYwhz_date(Date ywhz_date) {
        this.ywhz_date = ywhz_date;
    }

    public String getYwhz_user() {
        return ywhz_user;
    }

    public void setYwhz_user(String ywhz_user) {
        this.ywhz_user = ywhz_user;
    }

    public Date getSehz_date() {
        return sehz_date;
    }

    public void setSehz_date(Date sehz_date) {
        this.sehz_date = sehz_date;
    }

    public String getSehz_user() {
        return sehz_user;
    }

    public void setSehz_user(String sehz_user) {
        this.sehz_user = sehz_user;
    }

    public BigDecimal getKp_ts_amt() {
        return kp_ts_amt;
    }

    public void setKp_ts_amt(BigDecimal kp_ts_amt) {
        this.kp_ts_amt = kp_ts_amt;
    }

    public BigDecimal getKp_md_amt() {
        return kp_md_amt;
    }

    public void setKp_md_amt(BigDecimal kp_md_amt) {
        this.kp_md_amt = kp_md_amt;
    }

    public BigDecimal getTk_ts_amt() {
        return tk_ts_amt;
    }

    public void setTk_ts_amt(BigDecimal tk_ts_amt) {
        this.tk_ts_amt = tk_ts_amt;
    }

    public BigDecimal getTk_md_amt() {
        return tk_md_amt;
    }

    public void setTk_md_amt(BigDecimal tk_md_amt) {
        this.tk_md_amt = tk_md_amt;
    }

    public BigDecimal getSh_day() {
        return sh_day;
    }

    public void setSh_day(BigDecimal sh_day) {
        this.sh_day = sh_day;
    }

    public BigDecimal getHz_day() {
        return hz_day;
    }

    public void setHz_day(BigDecimal hz_day) {
        this.hz_day = hz_day;
    }

    public BigDecimal getKp_day() {
        return kp_day;
    }

    public void setKp_day(BigDecimal kp_day) {
        this.kp_day = kp_day;
    }

    public BigDecimal getSum_day() {
        return sum_day;
    }

    public void setSum_day(BigDecimal sum_day) {
        this.sum_day = sum_day;
    }

    public Date getTskp_date() {
        return tskp_date;
    }

    public void setTskp_date(Date tskp_date) {
        this.tskp_date = tskp_date;
    }

    public String getLcslid() {
        return lcslid;
    }

    public void setLcslid(String lcslid) {
        this.lcslid = lcslid;
    }

    public String getJdGroup() {
        return jdGroup;
    }

    public void setJdGroup(String jdGroup) {
        this.jdGroup = jdGroup;
    }
}
