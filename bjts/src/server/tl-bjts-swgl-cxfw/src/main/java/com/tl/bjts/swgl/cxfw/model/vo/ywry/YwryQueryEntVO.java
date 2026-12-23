package com.tl.bjts.swgl.cxfw.model.vo.ywry;

import com.tl.bjts.swgl.general.annotation.Dict;
import com.tl.common.ext.annotation.ExcelSetting;

/**
 * 说明：备案情况查询 —— 企业视角列表出参（一行一家企业，含 6 个汇总数）
 * 说明：本页不做列配置，导出列固定为 @ExcelSetting 标注的全部 11 列，djxh 不参与导出
 * 作者：Mamf
 * 日期：2026-11-11
 */
public class YwryQueryEntVO {

    @ExcelSetting(colTitleName = "纳税人识别号", isFirst = true, nextColName = "qymc")
    private String nsrsbh;

    @ExcelSetting(colTitleName = "企业名称", nextColName = "swjgmc")
    private String qymc;

    @ExcelSetting(colTitleName = "主管退税机关", nextColName = "flgldj")
    private String swjgmc;

    @ExcelSetting(colTitleName = "分类管理等级", nextColName = "qylx")
    @Dict("flglcd")
    private String flgldj;

    @ExcelSetting(colTitleName = "企业类型", nextColName = "lrs")
    @Dict("qylx_dm")
    private String qylx;

    /**
     * 企业登记序号，下钻业务员视角时带入，不参与导出
     */
    private String djxh;

    @ExcelSetting(colTitleName = "总备案数", nextColName = "ybs")
    private Integer lrs;

    @ExcelSetting(colTitleName = "已备案数", nextColName = "dqr")
    private Integer ybs;

    @ExcelSetting(colTitleName = "待确认数", nextColName = "wbs")
    private Integer dqr;

    @ExcelSetting(colTitleName = "未备案数", nextColName = "lzs")
    private Integer wbs;

    @ExcelSetting(colTitleName = "已离职数", nextColName = "bhs")
    private Integer lzs;

    @ExcelSetting(colTitleName = "被回退数", isLast = true)
    private Integer bhs;

    public String getNsrsbh() {
        return nsrsbh;
    }

    public void setNsrsbh(String nsrsbh) {
        this.nsrsbh = nsrsbh;
    }

    public String getQymc() {
        return qymc;
    }

    public void setQymc(String qymc) {
        this.qymc = qymc;
    }

    public String getSwjgmc() {
        return swjgmc;
    }

    public void setSwjgmc(String swjgmc) {
        this.swjgmc = swjgmc;
    }

    public String getFlgldj() {
        return flgldj;
    }

    public void setFlgldj(String flgldj) {
        this.flgldj = flgldj;
    }

    public String getQylx() {
        return qylx;
    }

    public void setQylx(String qylx) {
        this.qylx = qylx;
    }

    public String getDjxh() {
        return djxh;
    }

    public void setDjxh(String djxh) {
        this.djxh = djxh;
    }

    public Integer getLrs() {
        return lrs;
    }

    public void setLrs(Integer lrs) {
        this.lrs = lrs;
    }

    public Integer getYbs() {
        return ybs;
    }

    public void setYbs(Integer ybs) {
        this.ybs = ybs;
    }

    public Integer getDqr() {
        return dqr;
    }

    public void setDqr(Integer dqr) {
        this.dqr = dqr;
    }

    public Integer getWbs() {
        return wbs;
    }

    public void setWbs(Integer wbs) {
        this.wbs = wbs;
    }

    public Integer getLzs() {
        return lzs;
    }

    public void setLzs(Integer lzs) {
        this.lzs = lzs;
    }

    public Integer getBhs() {
        return bhs;
    }

    public void setBhs(Integer bhs) {
        this.bhs = bhs;
    }
}
