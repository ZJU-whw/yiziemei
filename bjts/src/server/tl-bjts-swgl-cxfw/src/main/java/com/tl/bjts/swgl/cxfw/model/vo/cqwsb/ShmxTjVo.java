package com.tl.bjts.swgl.cxfw.model.vo.cqwsb;

import com.tl.common.ext.annotation.ExcelSetting;

/**
 * @description 审核明细统计数据对象
 * @author: Mamf
 * @date: 2025/1/2 16:27
 */
public class ShmxTjVo {

    @ExcelSetting(colTitleName = "单位代码")
    private String swjgdm;          //税务机关代码

    @ExcelSetting(colTitleName = "单位名称")
    private String swjgjc;          //税务机关

    @ExcelSetting(colTitleName = "（任务发起）企业户数")
    private String rwfqQyhs;          //任务发起（企业户数）
    @ExcelSetting(colTitleName = "（任务发起）业务条数")
    private String rwfqCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（任务发起）美元金额")
    private String rwfqMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（任务发起）人民币金额")
    private String rwfqRmblaj;          //人民币金额
    @ExcelSetting(colTitleName = "（未处理）企业户数")
    private String wclQyhs;          //任务未处理（企业户数）
    @ExcelSetting(colTitleName = "（未处理）业务条数")
    private String wclCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（未处理）美元金额")
    private String wclMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（未处理）人民币金额")
    private String wclRmblaj;          //人民币金额
    @ExcelSetting(colTitleName = "（已处理）企业户数")
    private String yclQyhs;          //任务已处理（企业户数）
    @ExcelSetting(colTitleName = "（已处理）业务条数")
    private String yclCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（已处理）美元金额")
    private String yclMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（已处理）人民币金额")
    private String yclRmblaj;          //人民币金额
    @ExcelSetting(colTitleName = "（适用征税）企业户数")
    private String zsQyhs;          //适用征税（企业户数）
    @ExcelSetting(colTitleName = "（适用征税）业务条数")
    private String zsCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（适用征税）美元金额")
    private String zsMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（适用征税）人民币金额")
    private String zsRmblaj;          //人民币金额
    @ExcelSetting(colTitleName = "（适用征税）应税销售额")
    private String zsYsxse;          //应税销售额
    @ExcelSetting(colTitleName = "（适用征税）计提销项税额")
    private String zsJtxxse;          //计提销项税额
    @ExcelSetting(colTitleName = "（适用免税）企业户数")
    private String msQyhs;          //适用免税（企业户数）
    @ExcelSetting(colTitleName = "（适用免税）业务条数")
    private String msCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（适用免税）美元金额")
    private String msMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（适用免税）人民币金额")
    private String msRmblaj;          //人民币金额
    @ExcelSetting(colTitleName = "（适用免税）免税销售额")
    private String mYsxse;          //应税销售额
    @ExcelSetting(colTitleName = "（适用免税）进项转出额")
    private String msJtxxse;          //计提销项税额
    @ExcelSetting(colTitleName = "（已申报）企业户数")
    private String ysbQyhs;          //已申报（企业户数）
    @ExcelSetting(colTitleName = "（已申报）业务条数")
    private String ysbCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（已申报）美元金额")
    private String ysbMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（已申报）人民币金额")
    private String ysbRmblaj;          //人民币金额

    @ExcelSetting(colTitleName = "（已申报）退税额")
    private String ysbTse;
    @ExcelSetting(colTitleName = "（已申报）免抵额")
    private String ysbMde;

    @ExcelSetting(colTitleName = "（待申报）企业户数")
    private String dsbQyhs;          //待申报（企业户数）
    @ExcelSetting(colTitleName = "（待申报）业务条数")
    private String dsbCnt;          //出口业务条数
    @ExcelSetting(colTitleName = "（待申报）美元金额")
    private String dsbMylaj;          //美元金额
    @ExcelSetting(colTitleName = "（待申报）人民币金额")
    private String dsbRmblaj;          //人民币金额

    public String getYsbTse() {
        return this.ysbTse;

    }

    public void setYsbTse(String ysbTse) {
        this.ysbTse = ysbTse;
    }

    public String getYsbMde() {
        return this.ysbMde;

    }

    public void setYsbMde(String ysbMde) {
        this.ysbMde = ysbMde;
    }

    public String getSwjgdm() {
        return this.swjgdm;

    }

    public void setSwjgdm(String swjgdm) {
        this.swjgdm = swjgdm;
    }

    public String getSwjgjc() {
        return this.swjgjc;

    }

    public void setSwjgjc(String swjgjc) {
        this.swjgjc = swjgjc;
    }

    public String getRwfqQyhs() {
        return this.rwfqQyhs;

    }

    public void setRwfqQyhs(String rwfqQyhs) {
        this.rwfqQyhs = rwfqQyhs;
    }

    public String getRwfqCnt() {
        return this.rwfqCnt;

    }

    public void setRwfqCnt(String rwfqCnt) {
        this.rwfqCnt = rwfqCnt;
    }

    public String getRwfqMylaj() {
        return this.rwfqMylaj;

    }

    public void setRwfqMylaj(String rwfqMylaj) {
        this.rwfqMylaj = rwfqMylaj;
    }

    public String getRwfqRmblaj() {
        return this.rwfqRmblaj;

    }

    public void setRwfqRmblaj(String rwfqRmblaj) {
        this.rwfqRmblaj = rwfqRmblaj;
    }

    public String getWclQyhs() {
        return this.wclQyhs;

    }

    public void setWclQyhs(String wclQyhs) {
        this.wclQyhs = wclQyhs;
    }

    public String getWclCnt() {
        return this.wclCnt;

    }

    public void setWclCnt(String wclCnt) {
        this.wclCnt = wclCnt;
    }

    public String getWclMylaj() {
        return this.wclMylaj;

    }

    public void setWclMylaj(String wclMylaj) {
        this.wclMylaj = wclMylaj;
    }

    public String getWclRmblaj() {
        return this.wclRmblaj;

    }

    public void setWclRmblaj(String wclRmblaj) {
        this.wclRmblaj = wclRmblaj;
    }

    public String getYclQyhs() {
        return this.yclQyhs;

    }

    public void setYclQyhs(String yclQyhs) {
        this.yclQyhs = yclQyhs;
    }

    public String getYclCnt() {
        return this.yclCnt;

    }

    public void setYclCnt(String yclCnt) {
        this.yclCnt = yclCnt;
    }

    public String getYclMylaj() {
        return this.yclMylaj;

    }

    public void setYclMylaj(String yclMylaj) {
        this.yclMylaj = yclMylaj;
    }

    public String getYclRmblaj() {
        return this.yclRmblaj;

    }

    public void setYclRmblaj(String yclRmblaj) {
        this.yclRmblaj = yclRmblaj;
    }

    public String getZsQyhs() {
        return this.zsQyhs;

    }

    public void setZsQyhs(String zsQyhs) {
        this.zsQyhs = zsQyhs;
    }

    public String getZsCnt() {
        return this.zsCnt;

    }

    public void setZsCnt(String zsCnt) {
        this.zsCnt = zsCnt;
    }

    public String getZsMylaj() {
        return this.zsMylaj;

    }

    public void setZsMylaj(String zsMylaj) {
        this.zsMylaj = zsMylaj;
    }

    public String getZsRmblaj() {
        return this.zsRmblaj;

    }

    public void setZsRmblaj(String zsRmblaj) {
        this.zsRmblaj = zsRmblaj;
    }

    public String getZsYsxse() {
        return this.zsYsxse;

    }

    public void setZsYsxse(String zsYsxse) {
        this.zsYsxse = zsYsxse;
    }

    public String getZsJtxxse() {
        return this.zsJtxxse;

    }

    public void setZsJtxxse(String zsJtxxse) {
        this.zsJtxxse = zsJtxxse;
    }

    public String getMsQyhs() {
        return this.msQyhs;

    }

    public void setMsQyhs(String msQyhs) {
        this.msQyhs = msQyhs;
    }

    public String getMsCnt() {
        return this.msCnt;

    }

    public void setMsCnt(String msCnt) {
        this.msCnt = msCnt;
    }

    public String getMsMylaj() {
        return this.msMylaj;

    }

    public void setMsMylaj(String msMylaj) {
        this.msMylaj = msMylaj;
    }

    public String getMsRmblaj() {
        return this.msRmblaj;

    }

    public void setMsRmblaj(String msRmblaj) {
        this.msRmblaj = msRmblaj;
    }

    public String getmYsxse() {
        return this.mYsxse;

    }

    public void setmYsxse(String mYsxse) {
        this.mYsxse = mYsxse;
    }

    public String getMsJtxxse() {
        return this.msJtxxse;

    }

    public void setMsJtxxse(String msJtxxse) {
        this.msJtxxse = msJtxxse;
    }

    public String getYsbQyhs() {
        return this.ysbQyhs;

    }

    public void setYsbQyhs(String ysbQyhs) {
        this.ysbQyhs = ysbQyhs;
    }

    public String getYsbCnt() {
        return this.ysbCnt;

    }

    public void setYsbCnt(String ysbCnt) {
        this.ysbCnt = ysbCnt;
    }

    public String getYsbMylaj() {
        return this.ysbMylaj;

    }

    public void setYsbMylaj(String ysbMylaj) {
        this.ysbMylaj = ysbMylaj;
    }

    public String getYsbRmblaj() {
        return this.ysbRmblaj;

    }

    public void setYsbRmblaj(String ysbRmblaj) {
        this.ysbRmblaj = ysbRmblaj;
    }

    public String getDsbQyhs() {
        return this.dsbQyhs;

    }

    public void setDsbQyhs(String dsbQyhs) {
        this.dsbQyhs = dsbQyhs;
    }

    public String getDsbCnt() {
        return this.dsbCnt;

    }

    public void setDsbCnt(String dsbCnt) {
        this.dsbCnt = dsbCnt;
    }

    public String getDsbMylaj() {
        return this.dsbMylaj;

    }

    public void setDsbMylaj(String dsbMylaj) {
        this.dsbMylaj = dsbMylaj;
    }

    public String getDsbRmblaj() {
        return this.dsbRmblaj;

    }

    public void setDsbRmblaj(String dsbRmblaj) {
        this.dsbRmblaj = dsbRmblaj;
    }
}
