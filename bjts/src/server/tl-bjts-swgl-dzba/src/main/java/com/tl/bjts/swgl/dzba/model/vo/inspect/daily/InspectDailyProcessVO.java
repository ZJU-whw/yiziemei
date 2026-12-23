package com.tl.bjts.swgl.dzba.model.vo.inspect.daily;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 日常审单核查-审单核查在办查询返回VO
 * @作者: likun
 * @时间: 2022/1/28 9:55
 */
public class InspectDailyProcessVO {
    private String swjgdm; // 税务机关代码(前端隐藏)
    private String swjgmc; //税务机关
    private String nsrsbh; //纳税人识别号
    private String nsrmc; //企业名称
    private String qyhgdm; //企业海关代码
    private String flglcd; //分类管理等级
    private String balx; //备案类型(前端隐藏)
    @Dict("inspect_balx")
    private String balxName; //备案类型（前端显示，已经从代码转换成了名称）
    private String sbywzl; //申报业务种类
    private String sbywzlName; // 申报业务种类
    private String sbnypc; //退税申报批次
    private Integer ywsTotal; //核查业务数
    private Integer ywsWork; //在办业务数
    private Integer yjTotal; //三新业务数
    private Integer ywsReport; // 已上报业务数
    private BigDecimal je; //出口销售金额（美元
    private BigDecimal se ; //退免税额
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overdule; //逾期日期
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date sbrq; // 申报日期
    /**
     *  申报日期是否在单证备案开通之前标记，Y/N
     */
    private String sbrqBeforeApply;

    /**
     * 退税计算方式变更字段
     */
    private String tsjsfsChg;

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

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getFlglcd() {
        return flglcd;
    }

    public void setFlglcd(String flglcd) {
        this.flglcd = flglcd;
    }

    public String getBalx() {
        return balx;
    }

    public void setBalx(String balx) {
        this.balx = balx;
    }

    public String getBalxName() {
        return balxName;
    }

    public void setBalxName(String balxName) {
        this.balxName = balxName;
    }

    public String getSbywzl() {
        return sbywzl;
    }

    public void setSbywzl(String sbywzl) {
        this.sbywzl = sbywzl;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public Integer getYwsTotal() {
        return ywsTotal;
    }

    public void setYwsTotal(Integer ywsTotal) {
        this.ywsTotal = ywsTotal;
    }

    public Integer getYwsWork() {
        return ywsWork;
    }

    public void setYwsWork(Integer ywsWork) {
        this.ywsWork = ywsWork;
    }

    public Integer getYjTotal() {
        return yjTotal;
    }

    public void setYjTotal(Integer yjTotal) {
        this.yjTotal = yjTotal;
    }

    public BigDecimal getJe() {
        return je;
    }

    public void setJe(BigDecimal je) {
        this.je = je;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public Date getOverdule() {
        return overdule;
    }

    public void setOverdule(Date overdule) {
        this.overdule = overdule;
    }

    public String getSbywzlName() {
        return sbywzlName;
    }

    public void setSbywzlName(String sbywzlName) {
        this.sbywzlName = sbywzlName;
    }

    public String getSbrqBeforeApply() {
        return sbrqBeforeApply;
    }

    public void setSbrqBeforeApply(String sbrqBeforeApply) {
        this.sbrqBeforeApply = sbrqBeforeApply;
    }

    public Date getSbrq() {
        return sbrq;
    }

    public void setSbrq(Date sbrq) {
        this.sbrq = sbrq;
    }

    public Integer getYwsReport() {
        return ywsReport;
    }

    public void setYwsReport(Integer ywsReport) {
        this.ywsReport = ywsReport;
    }

    public String getTsjsfsChg() {
        return tsjsfsChg;
    }

    public void setTsjsfsChg(String tsjsfsChg) {
        this.tsjsfsChg = tsjsfsChg;
    }

    @Override
    public String toString() {
        return "InspectDailyProcessVO{" +
                "swjgdm='" + swjgdm + '\'' +
                ", swjgmc='" + swjgmc + '\'' +
                ", nsrsbh='" + nsrsbh + '\'' +
                ", nsrmc='" + nsrmc + '\'' +
                ", qyhgdm='" + qyhgdm + '\'' +
                ", flglcd='" + flglcd + '\'' +
                ", balx='" + balx + '\'' +
                ", balxName='" + balxName + '\'' +
                ", sbywzl='" + sbywzl + '\'' +
                ", sbywzlName='" + sbywzlName + '\'' +
                ", sbnypc='" + sbnypc + '\'' +
                ", ywsTotal=" + ywsTotal +
                ", ywsWork=" + ywsWork +
                ", yjTotal=" + yjTotal +
                ", ywsReport=" + ywsReport +
                ", je=" + je +
                ", se=" + se +
                ", overdule=" + overdule +
                ", sbrq=" + sbrq +
                ", sbrqBeforeApply='" + sbrqBeforeApply + '\'' +
                ", tsjsfsChg='" + tsjsfsChg + '\'' +
                '}';
    }
}
