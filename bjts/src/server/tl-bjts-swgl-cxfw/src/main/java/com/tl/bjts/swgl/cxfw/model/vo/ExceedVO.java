package com.tl.bjts.swgl.cxfw.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @描述: 超期即将超期办理业务数据返回对象
 * @作者: likun
 * @时间: 2021/9/3 13:43
 */
public class ExceedVO {
    @ExcelSetting(colTitleName = "税务机关代码",isFirst = true)
    private String swjgdm;
    @ExcelSetting(colTitleName = "税务机关名称")
    private String swjgmc; //税务机关名称
    @ExcelSetting(colTitleName = "纳税人名称")
    private String nsrmc; //纳税人名称
    @ExcelSetting(colTitleName = "纳税人识别号")
    private String nsrsbh; //纳税人识别号
    @ExcelSetting(colTitleName = "企业海关代码")
    private String qyhgdm; //企业海关代码
    @Dict("ywlx_dm")
    @ExcelSetting(colTitleName = "业务类型")
    private String sbywb; //业务类型
    @ExcelSetting(colTitleName = "申报年月批次")
    private String sbnypc; //申报年月批次
    @ExcelSetting(colTitleName = "主流程退免税额")
    private BigDecimal zlcTmsAmt; //主流程退免税额
    @Dict("flglcd")
    @ExcelSetting(colTitleName = "管理类别")
    private String gllb;//管理类别

    @ExcelSetting(colTitleName = "办理状态")
    private String blzt;//任务状态

    @ExcelSetting(colTitleName = "受理日期")
    private String slDate;//受理日期
    @ExcelSetting(colTitleName = "办理截止日期")
    private String bljzDate;//办理截止日期
    @ExcelSetting(colTitleName = "当前岗位")
    private String dqgw; //当前岗位
    @ExcelSetting(colTitleName = "任务状态",isLast = true)
    private String rwzt;//任务状态


    public String getBlzt() {
        return this.blzt;

    }

    public void setBlzt(String blzt) {
        this.blzt = blzt;
    }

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

    public String getNsrmc() {
        return nsrmc;
    }

    public void setNsrmc(String nsrmc) {
        this.nsrmc = nsrmc;
    }

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQyhgdm() {
        return qyhgdm;
    }

    public void setQyhgdm(String qyhgdm) {
        this.qyhgdm = qyhgdm;
    }

    public String getSbywb() {
        return sbywb;
    }

    public void setSbywb(String sbywb) {
        this.sbywb = sbywb;
    }

    public String getSbnypc() {
        return sbnypc;
    }

    public void setSbnypc(String sbnypc) {
        this.sbnypc = sbnypc;
    }

    public BigDecimal getZlcTmsAmt() {
        return zlcTmsAmt;
    }

    public void setZlcTmsAmt(BigDecimal zlcTmsAmt) {
        this.zlcTmsAmt = zlcTmsAmt;
    }

    public String getGllb() {
        return gllb;
    }

    public void setGllb(String gllb) {
        this.gllb = gllb;
    }

    public String getSlDate() {
        return slDate;
    }

    public void setSlDate(String slDate) {
        this.slDate = slDate;
    }

    public String getBljzDate() {
        return bljzDate;
    }

    public void setBljzDate(String bljzDate) {
        this.bljzDate = bljzDate;
    }

    public String getDqgw() {
        return dqgw;
    }

    public void setDqgw(String dqgw) {
        this.dqgw = dqgw;
    }

    public String getRwzt() {
        return rwzt;
    }

    public void setRwzt(String rwzt) {
        this.rwzt = rwzt;
    }
}
